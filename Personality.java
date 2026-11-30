/*
 * Project: PersonalityQuizC211
 * Author: Seth Horban
 * Date: 11/23/2026
 * Description: This class represents an individual's personality comprised of many PersonalityScores
 */
import java.util.ArrayList;

public class Personality {
	// Storing an array of personality scores
	private ArrayList<PersonalityScore> personalityScores;
	
	// Creating a personality with default values
	public Personality() {
		personalityScores = new ArrayList<PersonalityScore>();
	}

	// Creating a personality with a predefined array of personality scores
	public Personality(ArrayList<PersonalityScore> personalityScores) {
		this.personalityScores = personalityScores;
	}
	
	public int getScore(PersonalityType type){
		for (PersonalityScore score : personalityScores) {
   			if (score.getPersonalityType() == type) {
				int val = score.getScore();
				assert val >= 0;
				return val;
    		}
		}
		//return negative to indicate the score was not found
		return -1;
	}
	
	public void setScore(PersonalityType type, int val){
		for (PersonalityScore score : personalityScores) {
   			if (score.getPersonalityType() == type) {
				score.setScore(val);
				return;
    		}
		}
		personalityScores.add(new PersonalityScore(type, val));
	}

	public void addScore(PersonalityType type, int val){
		for (PersonalityScore score : personalityScores) {
   			if (score.getPersonalityType() == type) {
				score.setScore(score.getScore() + val);
				return;
    		}
		}
		personalityScores.add(new PersonalityScore(type, val));
	}
	public ArrayList<PersonalityType> calculatePersonality(){
		ArrayList<PersonalityType> types = new ArrayList<PersonalityType>();
		int highscore = 0;
		for (PersonalityScore score : personalityScores) {
   			int s = score.getScore();	
			if(s > highscore) {
				types.clear();
				highscore = s;
			}
			assert s <= highscore;
			if(s == highscore) types.add(score.getPersonalityType());
		}
		return types;
	}
	@Override
    public String toString() {
		ArrayList<PersonalityType> personality = calculatePersonality();
        String result = "You have a ";
		for(PersonalityType type: personality){
			result += type.getName() + " ";
		}
		result += "personality type:\n";
		for(PersonalityType type: personality){
			result += "\n" + type.getDescription() + "\n";
		}

		return result;
    }

}
