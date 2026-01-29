import java.io.File;
import java.net.URL;
import java.util.List;

import org.apache.mahout.cf.taste.impl.model.file.FileDataModel;
import org.apache.mahout.cf.taste.impl.neighborhood.NearestNUserNeighborhood;
import org.apache.mahout.cf.taste.impl.recommender.GenericUserBasedRecommender;
import org.apache.mahout.cf.taste.impl.similarity.PearsonCorrelationSimilarity;
import org.apache.mahout.cf.taste.model.DataModel;
import org.apache.mahout.cf.taste.neighborhood.UserNeighborhood;
import org.apache.mahout.cf.taste.recommender.RecommendedItem;
import org.apache.mahout.cf.taste.recommender.Recommender;
import org.apache.mahout.cf.taste.similarity.UserSimilarity;

public class RecommendationEngine {

    public static void main(String[] args) {
        try {
            // Load CSV from resources
            URL resource = RecommendationEngine.class
                    .getClassLoader()
                    .getResource("ratings.csv");

            if (resource == null) {
                throw new RuntimeException("ratings.csv not found");
            }

            File file = new File(resource.toURI());
            DataModel model = new FileDataModel(file);

            // Similarity between users
            UserSimilarity similarity =
                    new PearsonCorrelationSimilarity(model);

            // Neighborhood of 2 similar users
            UserNeighborhood neighborhood =
                    new NearestNUserNeighborhood(2, similarity, model);

            // Build recommender
            Recommender recommender =
                    new GenericUserBasedRecommender(
                            model, neighborhood, similarity);

            // Recommend items for user 1
            List<RecommendedItem> recommendations =
                    recommender.recommend(1, 3);

            System.out.println("Recommendations for User 1:");
            for (RecommendedItem item : recommendations) {
                System.out.println(
                        "Item: " + item.getItemID() +
                        " | Score: " + item.getValue()
                );
            }
            System.out.println("Number of recommendations: " + recommendations.size());


        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
