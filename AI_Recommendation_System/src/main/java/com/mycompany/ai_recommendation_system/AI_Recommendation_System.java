/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ai_recommendation_system;

import java.io.File;
import java.util.Arrays;
import java.util.List;

import org.apache.mahout.cf.taste.impl.model.file.FileDataModel;
import org.apache.mahout.cf.taste.impl.neighborhood.NearestNUserNeighborhood;
import org.apache.mahout.cf.taste.impl.recommender.GenericUserBasedRecommender;
import org.apache.mahout.cf.taste.impl.similarity.LogLikelihoodSimilarity;
import org.apache.mahout.cf.taste.model.DataModel;
import org.apache.mahout.cf.taste.neighborhood.UserNeighborhood;
import org.apache.mahout.cf.taste.recommender.RecommendedItem;
import org.apache.mahout.cf.taste.recommender.Recommender;
import org.apache.mahout.cf.taste.similarity.UserSimilarity;

public class AI_Recommendation_System {

    public static void main(String[] args) {
        try{
            // Load the data Model from a CSV file
            DataModel model = new FileDataModel(new File("src/main/java/com/mycompany/ai_recommendation_system/dataset.csv"));
            
            // Print the no. of users and items
            System.out.println("Number of Users: " + model.getNumUsers());
            System.out.println("Number of Items: " + model.getNumItems());
            System.out.println();
            
            // Calculate user similarity
            UserSimilarity similarity = new LogLikelihoodSimilarity(model);
           
            //Define the user neighborhood
            UserNeighborhood neighborhood = new NearestNUserNeighborhood(3, similarity, model);
            
            // Print the neighborhood for user 1
            long userId = 1;
            long[] neighborhoodUsers = neighborhood.getUserNeighborhood(userId);
            System.out.println("User Neighborhood for User " + userId + ": " + Arrays.toString(neighborhoodUsers));
            
            // Print items rated by users in the neighborhood
            for(long neighbor : neighborhoodUsers){
                System.out.println("Items rated by user " + neighbor + ": " + model.getItemIDsFromUser(neighbor));
            }
            
            // Print all items in the dataset
            System.out.println("All items in the datasets: " + model.getItemIDs());
            
            // Create a recommender
            Recommender recommender = new GenericUserBasedRecommender(model, neighborhood, similarity);
            
            // Recommend items for a specific user(user ID 1)
            List<RecommendedItem> recommendations = recommender.recommend(userId, 2);
            
            // Print the recommendations
            if (recommendations.isEmpty()){
                System.out.println("No Recommendations found for user ID: " + userId);
            }else{
                System.out.println("Recommendations for user " + userId + ":");
                for (RecommendedItem recommendation : recommendations){
                    System.out.println("Item ID: " + recommendation.getItemID() + ", Value: " + recommendation.getValue());
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
