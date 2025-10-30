package application;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * Stores recent search queries and formats them for display.
 */
public class SearchHistory {

    private final Deque<HistoryItem> items;
    private final int maxSize;

    public SearchHistory(int maxSize) {
        this.items = new ArrayDeque<>();
        this.maxSize = maxSize;
    }

    public void add(String query) {
        items.addFirst(new HistoryItem(query, Instant.now()));
        while (items.size() > maxSize) {
            items.removeLast();
        }
    }

    public List<String> getFormatted() {
        List<String> formatted = new ArrayList<>();
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
                .withZone(ZoneId.systemDefault());
        for (HistoryItem item : items) {
            formatted.add(fmt.format(item.time) + " — " + item.query);
        }
        return formatted;
    }

    // Nested class to store each search and timestamp
    private static class HistoryItem {
        private final String query;
        private final Instant time;

        public HistoryItem(String query, Instant time) {
            this.query = query;
            this.time = time;
        }
    }
}
