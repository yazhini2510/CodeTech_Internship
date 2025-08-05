import java.util.*;

public class RecommenderSystem {

    private static Map<String, Map<String, Integer>> userRatings = new HashMap<>();

    public static void main(String[] args) {
        loadSampleData();

        String targetUser = "Alice";
        List<Recommendation> recommendations = generateRecommendations(targetUser);

        System.out.println("Recommendations for " + targetUser + ":");
        for (Recommendation rec : recommendations) {
            System.out.println("- " + rec.item + " (Score: " + String.format("%.2f", rec.score) + ")");
        }
    }

    private static void loadSampleData() {
        userRatings.put("Alice", Map.of("Laptop", 5, "Phone", 3));
        userRatings.put("Bob", Map.of("Laptop", 4, "Tablet", 4, "Headphones", 5));
        userRatings.put("Charlie", Map.of("Tablet", 5, "Phone", 4, "Smartwatch", 5));
        userRatings.put("David", Map.of("Laptop", 2, "Tablet", 5, "Phone", 5, "Camera", 4));
    }

    private static List<Recommendation> generateRecommendations(String targetUser) {
        Map<String, Integer> targetRatings = userRatings.get(targetUser);
        Map<String, Double> weightedScores = new HashMap<>();
        Map<String, Double> totalSimilarity = new HashMap<>();

        for (String otherUser : userRatings.keySet()) {
            if (otherUser.equals(targetUser)) continue;

            Map<String, Integer> otherRatings = userRatings.get(otherUser);
            double similarity = cosineSimilarity(targetRatings, otherRatings);

            if (similarity <= 0) continue;

            for (Map.Entry<String, Integer> entry : otherRatings.entrySet()) {
                String item = entry.getKey();
                int rating = entry.getValue();

                if (!targetRatings.containsKey(item)) {
                    weightedScores.put(item, weightedScores.getOrDefault(item, 0.0) + similarity * rating);
                    totalSimilarity.put(item, totalSimilarity.getOrDefault(item, 0.0) + similarity);
                }
            }
        }

        List<Recommendation> recommendations = new ArrayList<>();
        for (String item : weightedScores.keySet()) {
            double score = weightedScores.get(item) / totalSimilarity.get(item);
            recommendations.add(new Recommendation(item, score));
        }

        recommendations.sort((a, b) -> Double.compare(b.score, a.score));
        return recommendations;
    }

    private static double cosineSimilarity(Map<String, Integer> r1, Map<String, Integer> r2) {
        Set<String> common = new HashSet<>(r1.keySet());
        common.retainAll(r2.keySet());

        if (common.isEmpty()) return 0;

        double dot = 0, norm1 = 0, norm2 = 0;
        for (String item : common) {
            dot += r1.get(item) * r2.get(item);
        }
        for (int val : r1.values()) norm1 += val * val;
        for (int val : r2.values()) norm2 += val * val;

        return dot / (Math.sqrt(norm1) * Math.sqrt(norm2));
    }


    static class Recommendation {
        String item;
        double score;

        Recommendation(String item, double score) {
            this.item = item;
            this.score = score;
        }
    }
}
