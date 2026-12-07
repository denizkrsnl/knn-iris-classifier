import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        if (args.length != 3) {
            return;
        }
        int k = Integer.parseInt(args[0]);
        String trainFile = args[1];
        String testFile = args[2];

        List<DataPoint> trainData = DatasetReader.readDataset(trainFile);
        List<DataPoint> testData = DatasetReader.readDataset(testFile);

        if (trainData.isEmpty() || testData.isEmpty()) {
            System.out.println("Empty dataset.");
            return;
        }

        double accuracy = KNNClassifier.calculateAccuracy(trainData, testData, k);

        System.out.println("Train data size: " + trainData.size());
        System.out.println("Test data size: " + testData.size());
        System.out.println("K value: " + k);
        System.out.println("Accuracy: " + accuracy);

        Scanner scanner = new Scanner(System.in);

        System.out.println("Do you want to add new data point? (yes/no)");
        String answer = scanner.nextLine();

        if (answer.equalsIgnoreCase("yes")) {
            System.out.println("Enter the features:");
            String input = scanner.nextLine();

            String[] parts = input.split(",");
            int featureCount = trainData.get(0).getFeatures().length;

            if (parts.length != featureCount) {
                System.out.println("Invalid number of features. Please enter 4 number.");
            } else {
                double[] features = new double[parts.length];

                for (int i = 0; i < parts.length; i++) {
                    features[i] = Double.parseDouble(parts[i]);
                }

                DataPoint newPoint = new DataPoint(features, "");
                String predictedLabel = KNNClassifier.predict(trainData, newPoint, k);

                System.out.println("Predicted class: " + predictedLabel);
            }
        }

        scanner.close();
    }
}