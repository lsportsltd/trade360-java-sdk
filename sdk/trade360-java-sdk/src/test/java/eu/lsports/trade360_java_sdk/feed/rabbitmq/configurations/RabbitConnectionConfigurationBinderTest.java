package eu.lsports.trade360_java_sdk.feed.rabbitmq.configurations;

import org.junit.jupiter.api.Test;
import org.springframework.core.env.StandardEnvironment;
import org.springframework.core.env.MapPropertySource;
import org.springframework.core.env.SystemEnvironmentPropertySource;
import org.springframework.beans.TypeMismatchException;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class RabbitConnectionConfigurationBinderTest {

    private static StandardEnvironment environmentOf(Map<String, Object> properties) {
        StandardEnvironment environment = new StandardEnvironment();
        environment.getPropertySources().addFirst(new MapPropertySource("test", properties));
        return environment;
    }

    @Test
    void bindsSnakeCaseProperties() {
        Map<String, Object> props = new HashMap<>();
        props.put("rabbitmq.inplay.name", "inplay");
        props.put("rabbitmq.inplay.package_id", "430");
        props.put("rabbitmq.inplay.host", "stm-inplay.lsports.eu");
        props.put("rabbitmq.inplay.user_name", "user");
        props.put("rabbitmq.inplay.virtual_host", "StmInPlay");
        props.put("rabbitmq.inplay.auto_ack", "false");
        props.put("rabbitmq.inplay.retry_multiple", "2.5");
        props.put("rabbitmq.inplay.network_recovery_interval", "6000");
        props.put("rabbitmq.inplay.rabbit_listener_container_factory_name", "inPlayFactory");

        RabbitConnectionConfiguration config =
                RabbitConnectionConfigurationBinder.bind(environmentOf(props), "rabbitmq.inplay").orElseThrow();

        assertEquals("inplay", config.getName());
        assertEquals(430, config.getPackageId());
        assertEquals("stm-inplay.lsports.eu", config.getHost());
        assertEquals("user", config.getUserName());
        assertEquals("StmInPlay", config.getVirtualHost());
        assertFalse(config.isAutoAck());
        assertEquals(2.5, config.getRetryMultiple());
        assertEquals(6000L, config.getNetworkRecoveryInterval());
        assertEquals("inPlayFactory", config.getRabbitListenerContainerFactoryName());
    }

    @Test
    void bindsKebabAndCamelCaseProperties() {
        Map<String, Object> props = new HashMap<>();
        props.put("rabbit.user-name", "kebab-user");
        props.put("rabbit.virtualHost", "camelVhost");
        props.put("rabbit.ssl-enabled", "true");

        RabbitConnectionConfiguration config =
                RabbitConnectionConfigurationBinder.bind(environmentOf(props), "rabbit").orElseThrow();

        assertEquals("kebab-user", config.getUserName());
        assertEquals("camelVhost", config.getVirtualHost());
        assertTrue(config.isSslEnabled());
    }

    @Test
    void keepsDefaultsForUnsetProperties() {
        Map<String, Object> props = new HashMap<>();
        props.put("rabbit.package_id", "1");

        RabbitConnectionConfiguration config =
                RabbitConnectionConfigurationBinder.bind(environmentOf(props), "rabbit").orElseThrow();

        assertEquals("localhost", config.getHost());
        assertEquals(5672, config.getPort());
        assertEquals(3, config.getRetryAttempts());
    }

    @Test
    void bindsFromEnvironmentVariables() {
        StandardEnvironment environment = new StandardEnvironment();
        environment.getPropertySources().addFirst(new SystemEnvironmentPropertySource(
                "env", Map.of("RABBITMQ_INPLAY_USER_NAME", "env-user", "RABBITMQ_INPLAY_PACKAGE_ID", "7")));

        RabbitConnectionConfiguration config =
                RabbitConnectionConfigurationBinder.bind(environment, "rabbitmq.inplay").orElseThrow();

        assertEquals("env-user", config.getUserName());
        assertEquals(7, config.getPackageId());
    }

    @Test
    void higherPrecedenceSourceWinsEvenWithDifferentSpelling() {
        StandardEnvironment environment = new StandardEnvironment();
        // lowest precedence: base config using camelCase
        environment.getPropertySources().addFirst(new MapPropertySource("base",
                Map.of("rabbit.userName", "base-user", "rabbit.host", "base-host")));
        // highest precedence: prod override using snake_case / kebab-case
        environment.getPropertySources().addFirst(new MapPropertySource("prod",
                Map.of("rabbit.user_name", "prod-user", "rabbit.host", "prod-host")));

        RabbitConnectionConfiguration config =
                RabbitConnectionConfigurationBinder.bind(environment, "rabbit").orElseThrow();

        assertEquals("prod-user", config.getUserName());
        assertEquals("prod-host", config.getHost());
    }

    @Test
    void environmentVariableOverridesApplicationPropertiesWithDifferentSpelling() {
        StandardEnvironment environment = new StandardEnvironment();
        environment.getPropertySources().addFirst(new MapPropertySource("application",
                Map.of("rabbit.userName", "file-user")));
        environment.getPropertySources().addFirst(new SystemEnvironmentPropertySource(
                "env", Map.of("RABBIT_USER_NAME", "env-user")));

        RabbitConnectionConfiguration config =
                RabbitConnectionConfigurationBinder.bind(environment, "rabbit").orElseThrow();

        assertEquals("env-user", config.getUserName());
    }

    @Test
    void resolvesPlaceholdersInValues() {
        Map<String, Object> props = new HashMap<>();
        props.put("rabbit.host", "${broker.host}");
        props.put("broker.host", "resolved-host");

        RabbitConnectionConfiguration config =
                RabbitConnectionConfigurationBinder.bind(environmentOf(props), "rabbit").orElseThrow();

        assertEquals("resolved-host", config.getHost());
    }

    @Test
    void returnsEmptyWhenNothingIsBoundUnderPrefix() {
        Optional<RabbitConnectionConfiguration> result = RabbitConnectionConfigurationBinder
                .bind(environmentOf(Map.of("other.host", "x")), "rabbit");

        assertTrue(result.isEmpty());
    }

    @Test
    void failsOnNonConvertibleValue() {
        assertThrows(TypeMismatchException.class, () -> RabbitConnectionConfigurationBinder
                .bind(environmentOf(Map.of("rabbit.port", "not-a-number")), "rabbit"));
    }
}
