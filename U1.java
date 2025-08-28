/**
 * Assignment 1: Quiz Game (Space theme)
 * Name: Linh Le
 * Date: 6/25/25
**/

import java.util.Scanner;

public class U1 {
    public static void main(String[] args) {

        Scanner console = new Scanner(System.in);

        int correctCount = 0; // Keep track of correct answers
        boolean answerValid = false;

        // Question 1: Prompt question and validate input until valid answer is given
        while(!answerValid){
            System.out.println("Question 1: Which planet is known as the Red Planet?");
            System.out.println("\n A. Mars \n B. Saturn \n C. Jupiter \n D. Venus");
            String answer = console.nextLine().toUpperCase();

            // if statement to check for input validation 
            if(answer.equals("A") || answer.equals("B") || answer.equals("C") || answer.equals("D")){
                // switch-case to check for correct answer
                switch(answer){
                    case "A":
                        System.out.println("Correct!");
                        correctCount++;
                        answerValid = true;
                        break;
                    case "B":
                    case "C":
                    case "D":
                        System.out.println("Incorrect!");
                        answerValid = true;
                        break;
                }
            }else{
                System.out.println("Invalid");
                answerValid = false;
            }
        }
        
        System.err.println();
        answerValid = false; // reset variable for next questions while loop

        // Question 2 (same structure as Question 1)
        while(!answerValid){
            System.out.println("Question 2: Which planet in our solar system has the most moons?");
            System.out.println("\n A. Earth \n B. Saturn \n C. Jupiter \n D. Mars");
            String answer = console.nextLine().toUpperCase();

            if(answer.equals("A") || answer.equals("B") || answer.equals("C") || answer.equals("D")){
                switch(answer){
                    case "B":
                        System.out.println("Correct!");
                        correctCount++;
                        answerValid = true;
                        break;
                    case "A":
                    case "C":
                    case "D":
                        System.out.println("Incorrect!");
                        answerValid = true;
                        break;
                }
            }else{
                System.out.println("Invalid, try again!");
                answerValid = false;
            }
        }

        System.err.println();
        answerValid = false;

        // Question 3 (same structure as Question 1)
        while(!answerValid){
            System.out.println("Question 3: What is a black hole?");
            System.out.println("\n A. A hole in the sky \n B. A collapsed star with infinite mass \n C. A region of space with gravity so strong that not even light can escape \n D. A supernova remnant");
            String answer = console.nextLine().toUpperCase();

            if(answer.equals("A") || answer.equals("B") || answer.equals("C") || answer.equals("D")){
                switch(answer){
                    case "C":
                        System.out.println("Correct!");
                        correctCount++;
                        answerValid = true;
                        break;
                    case "B":
                    case "A":
                    case "D":
                        System.out.println("Incorrect!");
                        answerValid = true;
                        break;
                }
            }else{
                System.out.println("Invalid, try again!");
                answerValid = false;
            }
        }
        
        System.err.println();
        answerValid = false;

        // Question 4 (same structure as Question 1)
        while(!answerValid){
            System.out.println("Question 4: How long does light from the Sun take to reach Earth?");
            System.out.println("\n A. 2 minutes \n B. 8 minutes \n C. 1 second \n D. 12 minutes");
            String answer = console.nextLine().toUpperCase();

            if(answer.equals("A") || answer.equals("B") || answer.equals("C") || answer.equals("D")){
                switch(answer){
                    case "B":
                        System.out.println("Correct!");
                        correctCount++;
                        answerValid = true;
                        break;
                    case "A":
                    case "C":
                    case "D":
                        System.out.println("Incorrect!");
                        answerValid = true;
                        break;
                }
            }else{
                System.out.println("Invalid, try again!");
                answerValid = false;
            }
        }
            
        System.err.println();
        answerValid = false;

        // Question 5 (same structure as Question 1)
        while(!answerValid){
            System.out.println("Question 5: Which planet is famous for its beautiful rings?");
            System.out.println("\n A. Uranus \n B. Jupiter \n C. Neptune \n D. Saturn ");
            String answer = console.nextLine().toUpperCase();

            if(answer.equals("A") || answer.equals("B") || answer.equals("C") || answer.equals("D")){
                switch(answer){
                    case "D":
                        System.out.println("Correct!");
                        correctCount++;
                        answerValid = true;
                        break;
                    case "B":
                    case "C":
                    case "A":
                        System.out.println("Incorrect!");
                        answerValid = true;
                        break;
                }
            }else{
                System.out.println("Invalid, try again!");
                answerValid = false;
            }
        }

        // Display final score (as percentage)
        System.out.println();
        System.out.println("Score: " + ((double)correctCount/5 * 100) + "%");
        console.close();

    }
}