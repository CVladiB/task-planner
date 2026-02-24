package ru.baranova.taskplanner.util;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import ru.baranova.taskplanner.exception.InvalidCronExpressionException;

public class CronUtil {

    private static final String CRON_EXPRESSION = "cronExpression";
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private CronUtil() {
        /* This utility class should not be instantiated */
    }

    public static String extractCron(String json) {
        try {
            JsonNode node = OBJECT_MAPPER.readTree(json);
            return node.get(CRON_EXPRESSION).asText();
        } catch (Exception e) {
            throw new InvalidCronExpressionException();
        }
    }

}
