/*
 * Project: PersonalityQuizC211
 * Author: Seth Horban
 * Date: 11/23/2026
 * Description: This class represents an individual personality score from the quiz and stores the personality type and asscoiated score.
 */

public class PersonalityScore {
	// Storing personality type and score of a personality score
	private PersonalityType personalityType;
	private int score;
	
	// Creating a personality score with default values
	public PersonalityScore() {
		personalityType = null;
		score = 0;
	}

	// Creating a personality score with a personality type and score
	public PersonalityScore(PersonalityType personalityType, int score) {
		this.personalityType = personalityType;
		this.score = score;
	}
	
	// Returning the type of the personality score 
	public PersonalityType getPersonalityType() {
		return personalityType;
	}
	
	// Updating the type of the personality score
	public void setPersonalityType(PersonalityType personalityType) {
		this.personalityType = personalityType;
	}
	
	// Returning the value of the personality score
	public int getScore() {
		return score;
	}
	
	// Updating the value of the personality score
	public void setScore(int score) {
		// Set new score to zero if an attempt is made to make the score negative
		if(score < 0) score = 0;
		this.score = score;
	}
	
	// Returning the personality type name and its associated score
	@Override
    public String toString() {
        return personalityType.getName() + ": " + score;
    }
	
}
