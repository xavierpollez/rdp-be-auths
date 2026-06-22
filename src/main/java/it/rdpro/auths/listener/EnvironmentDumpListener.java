/*
package it.rdpro.auths.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationEnvironmentPreparedEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.EnumerablePropertySource;
import org.springframework.core.env.PropertySource;

import java.util.Arrays;
import java.util.TreeMap;

public class EnvironmentDumpListener
        implements ApplicationListener<ApplicationEnvironmentPreparedEvent> {

    private static final Logger logger = LoggerFactory.getLogger(EnvironmentDumpListener.class);

    @Override
    public void onApplicationEvent(ApplicationEnvironmentPreparedEvent event) {
        ConfigurableEnvironment env = event.getEnvironment();

        // Collect all properties from enumerable sources (application.properties, YAML, system props, env vars…)
        TreeMap<String, String> props = new TreeMap<>();
        for (PropertySource<?> source : env.getPropertySources()) {
            if (source instanceof EnumerablePropertySource<?> eps) {
                for (String name : eps.getPropertyNames()) {
                    String resolved;
                    try {
                        resolved = env.getProperty(name);
                    } catch (Exception e) {
                        resolved = "<unresolvable: " + e.getMessage() + ">";
                    }
                    props.put(name, resolved);
                }
            }
        }

        logger.info("=== Environment dump ({} properties) ===", props.size());
        props.forEach((k, v) -> logger.info("  {} = {}", k, v));

        // Separately log active profiles and property-source names for context
        logger.info("Active profiles: {}", Arrays.toString(env.getActiveProfiles()));
        logger.info("Property sources: {}",
                env.getPropertySources().stream()
                        .map(PropertySource::getName)
                        .toList());
    }
}
*/
