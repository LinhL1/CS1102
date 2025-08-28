/**
 * Assignment 4: Stock Price Data Analysis 
 * Name: Linh Le
 * Date: 7/13/25
**/

import java.util.ArrayList;

public class StockDataAnalysis {
    public static void main(String[] args) {
        
        double[] stockPrices = {108.75, 106.30, 123.10, 110.15, 107.40, 110.25, 108.90, 110.15, 109.05, 111.80};
        ArrayList<Double> stockPricesList = new ArrayList<>();

        stockPricesList.add(108.75);
        stockPricesList.add(106.30);
        stockPricesList.add(123.10);
        stockPricesList.add(110.15);
        stockPricesList.add(107.40);
        stockPricesList.add(110.25);
        stockPricesList.add(108.90);
        stockPricesList.add(110.15);
        stockPricesList.add(109.05);
        stockPricesList.add(111.80);

        
        System.out.println("Average price (ARRAY): " + calculateAveragePrice(stockPrices));
        System.out.println("Average price (ARRAYLISTS): " + calculateAveragePrice(stockPricesList));

        System.out.println("Max Price (ARRAY): " + findMaximumPrice(stockPrices));
        System.out.println("Max Price (ARRAYLSITS): " + findMaximumPrice(stockPricesList));

        System.out.println("Count the Occurence of the price 110.15: " + countOccurrence(stockPrices, 110.15));

        System.out.println("cumulative sum:" + computeCumulativeSum(stockPricesList));

    }

    // Calculate average prices ARRAY and ARRAYLIST
    public static double calculateAveragePrice(double[] stockPrices){
        double sum = 0; 
        for(int i=0; i<stockPrices.length; i++){
            sum += stockPrices[i];
        }
        return sum / stockPrices.length;
    }
    public static double calculateAveragePrice(ArrayList<Double> stockPrices){
        double sum = 0;
        for(int i=0; i<stockPrices.size(); i++){
            sum += stockPrices.get(i);
        }
        return sum / stockPrices.size();
    }


    // Find max price in ARRAY and ARRAYLIST 
    public static double findMaximumPrice(double[] stockPrices){
        double max = stockPrices[0];

        for(int i=1; i<stockPrices.length; i++){
            if(stockPrices[i] > max){
                max = stockPrices[i];
            }
        }
        return max;
    }
    public static double findMaximumPrice(ArrayList<Double> stockPrices){
        double max = stockPrices.get(0);
        for(int i=1; i<stockPrices.size(); i++){
            if(stockPrices.get(i) > max){
                max = stockPrices.get(i);
            }
        }
        return max;
    }


    // Determine the occurrence count of a specific price (ARRAY)
    public static int countOccurrence(double[] stockPrices, double target){
        int count = 0;
        for(int i=0; i<stockPrices.length; i++){
            if(stockPrices[i] == target){
                count++;
            }
        }
        return count;
    }


    // Compute the cumulative sum of stock prices
    public static ArrayList<Double> computeCumulativeSum(ArrayList<Double> stockPrices){
        ArrayList<Double> comulativePrices = new ArrayList<>();

        double sum = stockPrices.get(0);
        comulativePrices.add(sum);

        for(int i=1; i<stockPrices.size(); i++){
            sum += stockPrices.get(i);
            comulativePrices.add(sum);
        }
        return comulativePrices;
    }
}

