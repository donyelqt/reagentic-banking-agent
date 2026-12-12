package dev.reagentic.ai.config;

import java.util.Map;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.env.EnvironmentPostProcessor;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.MapPropertySource;


public class GeminiAutoConfigEnvironmentPostProcessor implements EnvironmentPostProcessor {

    @Override
    public void postProcessEnvironment(ConfigurableEnvironment environment, SpringApplication application) {
        String apiKey = environment.getProperty("agent.gemini.api-key", "");
        if (apiKey.isBlank() && environment.getProperty("spring.ai.model.chat") == null) {
            environment.getPropertySources().addFirst(new MapPropertySource(
                    "gemini-disabled-when-unconfigured", Map.of("spring.ai.model.chat", "none")));
        }
    }
}
