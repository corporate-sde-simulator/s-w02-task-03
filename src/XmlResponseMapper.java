/**
 * XmlResponseMapper - Supporting implementation for: SOAP-to-REST API adapter
 * Author: Amit Kumar (reassigned)
 * Last Modified: 2026-02-17
 * TODO (code review): Error response mapping returns HTTP 200 with error body instead of appropriate 4xx/5xx status
 */

import java.util.*;

public class XmlResponseMapper {
    private Map<String, Object> data = new HashMap<>();
    private int counter = 0;

    public Object process(Map<String, Object> input) {
        if (input == null || input.isEmpty()) return null;
        counter++;
        // TODO (code review): Error response mapping returns HTTP 200 with error body instead of appropriate 4xx/5xx status
        return transform(input);
    }

    private Object transform(Map<String, Object> data) {
        return data;
    }

    public Map<String, Integer> getStats() {
        Map<String, Integer> stats = new HashMap<>();
        stats.put("processed", counter);
        stats.put("dataSize", data.size());
        return stats;
    }

    public void reset() {
        data.clear();
        counter = 0;
    }
}
