import java.util.*;

public class KNNClassifier {
    public static double calculateDistance(DataPoint p1, DataPoint p2){
        double[] f1 = p1.getFeatures();
        double[] f2 = p2.getFeatures();

        double sum = 0.0;

        for (int i = 0; i < f1.length; i++) {
            double diff = f1[i] - f2[i];
            sum += diff * diff;
        }

        return Math.sqrt(sum);
    }

    public static double calculateAccuracy(List<DataPoint> trainData, List<DataPoint> testData, int k) {
        int correctCount = 0;

        for (DataPoint testPoint : testData) {
            String predictedLabel = predict(trainData, testPoint, k);

            if (predictedLabel.equals(testPoint.getLabel())) {
                correctCount++;
            }
        }
        return (double) correctCount / testData.size();
    }

    public static String predict(List<DataPoint> trainData, DataPoint testPoint, int k){
        List<Neighbor> neighbors = new ArrayList<>();

        for (DataPoint trainPoint : trainData){
            double distance = calculateDistance(trainPoint, testPoint);
            neighbors.add(new Neighbor(distance, trainPoint.getLabel()));
        }

        Collections.sort(neighbors, new Comparator<Neighbor>() {
            @Override
            public int compare(Neighbor n1, Neighbor n2) {
                return Double.compare(n1.getDistance(), n2.getDistance());
            }
        });

        Map<String, Integer> voteCount = new HashMap<>(); // hangi label kac kere gecti onu sayar

        for (int i = 0; i < k; i++) {
            String label = neighbors.get(i).getLabel(); // k cll     v noc

            if (voteCount.containsKey(label)){
                voteCount.put(label, voteCount.get(label) + 1);
            } else {
                voteCount.put(label, 1);
            }
        }

        String predictedLabel = "";
        int maxVotes = 0;

        for (String label : voteCount.keySet()){ //döngü map içindeki tüm etiketleri geziyor ve en yüksek oyu alan etiketi buluyor
            int count = voteCount.get(label);

            if (count > maxVotes){
                maxVotes = count;
                predictedLabel = label;
            }
        }
        return predictedLabel;
    }
}
