package it.rdpro.auths.listener;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.bson.Document;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Component;

import java.io.InputStream;

@Component
public class EndpointsInserter {

	private static final Logger logger = LoggerFactory.getLogger(EndpointsInserter.class);

	private final MongoTemplate mongoTemplate;

	public EndpointsInserter(MongoTemplate mongoTemplate) {
		this.mongoTemplate = mongoTemplate;
	}

	@EventListener(ApplicationReadyEvent.class)
	public void onApplicationReady() {
		try {
			ObjectMapper mapper = new ObjectMapper()
					.enable(JsonParser.Feature.ALLOW_TRAILING_COMMA)
					.enable(JsonParser.Feature.ALLOW_COMMENTS);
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

			mongoTemplate.dropCollection("endpoints");
			logger.info("Dropped collection 'endpoints'");

			int count = 0;
			for (JsonNode element : rootNode) {
				mongoTemplate.getCollection("endpoints")
						.insertOne(Document.parse(element.toString()));
				count++;
			}

			logger.info("Inserted {} documents into 'endpoints'", count);

		} catch (Exception e) {
			logger.error("Error inserting endpoints", e);
		}
	}
}
