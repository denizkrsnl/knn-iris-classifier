import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DatasetReader {
    public static List<DataPoint> readDataset(String fileName){
        List<DataPoint> dataList = new ArrayList<>();

        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(fileName));
            String line;

            while ((line = bufferedReader.readLine()) != null){
                if (line.trim().isEmpty()){
                    continue;
                }

                String[] parts = line.split(",");
                int featureCount = parts.length - 1;
                double[] features = new double[featureCount];

                for (int i = 0; i < featureCount; i++){
                    features[i] = Double.parseDouble(parts[i]);
                }

                String label = parts[parts.length - 1];

                DataPoint point = new DataPoint(features, label);
                dataList.add(point);
            }
            bufferedReader.close();
        } catch (IOException e){
            System.out.println("Error!!: " + e.getMessage());
        }

        return dataList;
    }
}
