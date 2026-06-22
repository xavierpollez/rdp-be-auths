package it.rdpro.auths.listener;

import java.io.InputStream;
import java.util.Iterator;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Component
public class EndpointsJsonListener {

	private static final Logger logger = LoggerFactory.getLogger(EndpointsJsonListener.class);

	//@EventListener(ApplicationReadyEvent.class)
	public void onApplicationReady() {
		try {
			ObjectMapper mapper = new ObjectMapper();
			InputStream inputStream = getClass().getResourceAsStream("/endpoints.json");

			if (inputStream == null) {
				logger.warn("endpoints.json file not found");
				return;
			}

			JsonNode rootNode = mapper.readTree(inputStream);

			if (!rootNode.isArray()) {
				logger.warn("endpoints.json root element is not an array");
				return;
			}

			int elementIndex = 0;
			for (JsonNode element : rootNode) {
				logger.info("=== Endpoint Element {} ===", elementIndex);

				Iterator<String> fieldNames = element.fieldNames();
				while (fieldNames.hasNext()) {
					String key = fieldNames.next();
					JsonNode value = element.get(key);
					logger.info("  {}: {}", key, value);
				}

				elementIndex++;
			}

			logger.info("Total endpoints: {}", elementIndex);

		} catch (Exception e) {
			logger.error("Error parsing endpoints.json", e);
		}
	}
}
