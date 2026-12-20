package eu.lsports.trade360_java_sdk.feed.rabbitmq.configurations;

import java.beans.PropertyDescriptor;
import java.util.Optional;
import java.util.regex.Pattern;

import org.springframework.beans.BeanWrapper;
import org.springframework.beans.PropertyAccessorFactory;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.Environment;
import org.springframework.core.env.PropertySource;

/**
 * Binds {@code <prefix>.*} properties of a Spring {@link Environment} onto a
 * {@link RabbitConnectionConfiguration}, without depending on Spring Boot.
 * <p>
 * Each property is looked up as {@code camelCase}, {@code kebab-case} and {@code snake_case}
 * (for example {@code userName}, {@code user-name}, {@code user_name}). Environment variables such as
 * {@code RABBITMQ_INPLAY_USER_NAME} are resolved by the property source itself.
 * <p>
 * Precedence follows the {@link Environment}: property sources are visited from highest to lowest
 * precedence and the first source that defines <em>any</em> spelling wins, so a higher-precedence
 * override (for example an environment variable or profile file) is never shadowed by a different
 * spelling in a lower-precedence source. Only when several spellings are defined in the same source
 * does the order camelCase, kebab-case, snake_case apply.
 * Values are converted to the property type by Spring's {@link BeanWrapper}.
 */
final class RabbitConnectionConfigurationBinder {

    private static final Pattern CAMEL_BOUNDARY = Pattern.compile("([a-z0-9])([A-Z])");

    private RabbitConnectionConfigurationBinder() {
    }

    /**
     * Binds the properties found under the given prefix.
     *
     * @param environment the environment to read properties from
     * @param prefix      the property prefix, for example {@code rabbitmq.inplay}
     * @return the bound configuration, or empty when no property exists under the prefix
     */
    static Optional<RabbitConnectionConfiguration> bind(Environment environment, String prefix) {
        RabbitConnectionConfiguration configuration = new RabbitConnectionConfiguration();
        BeanWrapper wrapper = PropertyAccessorFactory.forBeanPropertyAccess(configuration);
        boolean bound = false;

        for (PropertyDescriptor descriptor : wrapper.getPropertyDescriptors()) {
            if (descriptor.getWriteMethod() == null) {
                continue;
            }
            String value = resolve(environment, prefix, descriptor.getName());
            if (value != null) {
                wrapper.setPropertyValue(descriptor.getName(), value);
                bound = true;
            }
        }
        return bound ? Optional.of(configuration) : Optional.empty();
    }

    private static String resolve(Environment environment, String prefix, String propertyName) {
        String kebab = CAMEL_BOUNDARY.matcher(propertyName).replaceAll("$1-$2").toLowerCase();
        String[] keys = {
                prefix + "." + propertyName,
                prefix + "." + kebab,
                prefix + "." + kebab.replace('-', '_')
        };

        if (environment instanceof ConfigurableEnvironment configurable) {
            for (PropertySource<?> source : configurable.getPropertySources()) {
                for (String key : keys) {
                    Object value = source.getProperty(key);
                    if (value != null) {
                        return environment.resolvePlaceholders(value.toString());
                    }
                }
            }
            return null;
        }

        // Non-configurable environment: property sources are not visible, fall back to spelling order.
        for (String key : keys) {
            String value = environment.getProperty(key);
            if (value != null) {
                return value;
            }
        }
        return null;
    }
}
