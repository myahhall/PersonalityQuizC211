/* 
 * Project: PersonalityQuizC211
 * Author: Seth Horban
 * Date: 11/23/2026
 * Description: This class runs the personality quiz, collects user answers and displays the personality results.
 */

import java.util.Scanner;

public class Quiz {
    // Initialize scanner
    public static Scanner scan = new Scanner(System.in);
    
    // Running the personality quiz and displaying the results
    public static void main(String[] args) {
        // Initialize personality
        Personality myPersonality = new Personality();

        // Initialize personality types
        PersonalityType fun = new PersonalityType("fun", "You like to do fun things.");
        PersonalityType crazy = new PersonalityType("crazy", "You like to do crazy things.");
        PersonalityType sleepy = new PersonalityType("sleepy", "You like to sleep.");
        PersonalityType dopey = new PersonalityType("dopey", "You like to do dopey things.");
        // Initialize questions
        Question q1 = new Question("What type of things do you like to do?", new Choice[]{new Choice("Fun things.", fun),new Choice("Crazy things.", crazy),new Choice("Sleepy things.", sleepy),new Choice("Dopey things.", dopey)});
        Question q2 = new Question("What word best describes you?", new Choice[]{new Choice("Fun.", fun),new Choice("Crazy.", crazy),new Choice("Sleepy.", sleepy),new Choice("Dopey.", dopey)});

        // Compile questions into an array
        Question[] questions = {q1, q2};

        // Handle the quiz
        for(Question q: questions){
        // Initialize answer variable as -1 (unanswered)
        int a = -1;
        // Ask for input until it is validly given
        while(true){
            // Output question
            System.out.print(q);
            // Take in input (adjusted to work as index)
            a = scan.nextInt() - 1;

            // Warn the user of invalid input and repeat
            // or exit the loop upon valid input
            if(a < 0 || a >= q.getOptions().length){
                System.out.print("Invalid input. Please try again.\n");
            } else break;
            
        }

        // Store valid answer in question object
        q.setAnswerIndex(a);

        // Add score to Personality (could be calculated at the end with another loop 
        // if a way to change answers were implemented)
        myPersonality.addScore(q.getOptions()[q.getAnswerIndex()].getPersonalityType(), 1);
        }

        // Output personality at end of quiz
        System.out.print(myPersonality);

        
    }
}
