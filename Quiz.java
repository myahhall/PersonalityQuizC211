/* 
 * Project: PersonalityQuizC211
 * Author: Seth Horban
 * Date: 11/23/2026
 * Description: This class runs the personality quiz, collects user answers and displays the personality results.
 */

public class Quiz extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Quiz.class.getName());

        
        // Initialize personality
        Personality myPersonality = new Personality();

        // Initialize personality types
        PersonalityType visionary = new PersonalityType("visionary",
    "You are imaginative, curious, and creative. You enjoy exploring possibilities, thinking outside the box, and coming up with new ideas.");

        PersonalityType trailblazer = new PersonalityType("trailblazer",
    "You are bold, adventurous, and independent. You enjoy challenges, taking initiative, and discovering new experiences.");

        PersonalityType nurturer = new PersonalityType("nurturer",
    "You are compassionate, dependable, and considerate. You enjoy helping others, building relationships, and creating harmony.");

        PersonalityType strategist = new PersonalityType("strategist",
    "You are analytical, thoughtful, and organized. You enjoy solving problems, planning ahead, and understanding how things work.");
        // Initialize questions
        // Only compatible with 4 choices | GUI not made dynamic
        Question q1 = new Question("What do you enjoy most about starting a new project?", new Choice[]{
    new Choice("Finding people to work alongside.", nurturer),
    new Choice("Imagining all the possibilities.", visionary),
    new Choice("Developing a plan to accomplish it.", strategist),
    new Choice("Taking the first step and getting started.", trailblazer)
});

Question q2 = new Question("You discover an unfamiliar place. What interests you most?", new Choice[]{
    new Choice("Exploring it and seeing what you discover.", trailblazer),
    new Choice("Learning about its history and layout.", strategist),
    new Choice("Imagining what it might be like to live there.", visionary),
    new Choice("Meeting the people who live there.", nurturer)
});

Question q3 = new Question("What role do you naturally take in a group?", new Choice[]{
    new Choice("The person who organizes everything.", strategist),
    new Choice("The idea generator.", visionary),
    new Choice("The person who keeps everyone together.", nurturer),
    new Choice("The person who gets things moving.", trailblazer)
});

Question q4 = new Question("How do you prefer to spend your time learning something new?", new Choice[]{
    new Choice("Learning alongside someone else.", nurturer),
    new Choice("Studying the details and understanding the process.", strategist),
    new Choice("Jumping right in and learning by doing.", trailblazer),
    new Choice("Experimenting with different ideas.", visionary)
});

Question q5 = new Question("What would you do if you encountered an unexpected obstacle?", new Choice[]{
    new Choice("Confront it head-on.", trailblazer),
    new Choice("Ask others how you can work through it together.", nurturer),
    new Choice("Think of an unconventional solution.", visionary),
    new Choice("Analyze the situation and find the best approach.", strategist)
});

Question q6 = new Question("Which accomplishment would make you most proud?", new Choice[]{
    new Choice("Solving a difficult problem.", strategist),
    new Choice("Making a meaningful difference in someone's life.", nurturer),
    new Choice("Creating something original.", visionary),
    new Choice("Achieving something others thought was impossible.", trailblazer)
});

Question q7 = new Question("When making an important decision, what matters most?", new Choice[]{
    new Choice("Having the courage to take a chance.", trailblazer),
    new Choice("Weighing the facts and likely outcomes.", strategist),
    new Choice("Considering all the possibilities.", visionary),
    new Choice("Considering how it affects the people around you.", nurturer)
});

Question q8 = new Question("What would you most like to improve about the world?", new Choice[]{
    new Choice("Make people feel supported and understood.", nurturer),
    new Choice("Encourage creativity and new ways of thinking.", visionary),
    new Choice("Make systems more efficient and effective.", strategist),
    new Choice("Inspire people to be courageous and ambitious.", trailblazer)
});

Question q9 = new Question("What do you value most in a friendship?", new Choice[]{
    new Choice("Having adventures and making memories together.", trailblazer),
    new Choice("Honesty, reliability, and thoughtful advice.", strategist),
    new Choice("Sharing interesting ideas and conversations.", visionary),
    new Choice("Trust, loyalty, and emotional support.", nurturer)
});

Question q10 = new Question("Which statement best describes your approach to life?", new Choice[]{
    new Choice("Everything makes more sense with a little planning.", strategist),
    new Choice("Life is best when shared with others.", nurturer),
    new Choice("There is always another adventure to pursue.", trailblazer),
    new Choice("There is always something new to imagine.", visionary)
});

        // Compile questions into an array
        Question[] questions = {q1, q2, q3, q4, q5, q6, q7, q8, q9, q10};

        int questionIndex = 0;


    /**
     * Creates new form PersonalityQuiz
     */
    public Quiz() {
        initComponents();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        optionsBtns = new javax.swing.ButtonGroup();
        questionHeaderLabel = new javax.swing.JLabel();
        questionLabel = new javax.swing.JLabel();
        prevBtn = new javax.swing.JButton();
        nextBtn = new javax.swing.JButton();
        submitBtn = new javax.swing.JButton();
        choice1Btn = new javax.swing.JRadioButton();
        choice2Btn = new javax.swing.JRadioButton();
        choice3Btn = new javax.swing.JRadioButton();
        choice4Btn = new javax.swing.JRadioButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Personality Quiz");

        questionHeaderLabel.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        questionHeaderLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        questionHeaderLabel.setText("Question " + (questionIndex + 1) + " of " + questions.length);

        questionLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        questionLabel.setText(questions[questionIndex].getText());
        questionLabel.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        prevBtn.setText("< Prev");
        prevBtn.setEnabled(questionIndex > 0);
        prevBtn.addActionListener(this::prevBtnActionPerformed);

        nextBtn.setText("Next >");
        nextBtn.setEnabled(questionIndex < questions.length - 1);
        nextBtn.addActionListener(this::nextBtnActionPerformed);

        submitBtn.setText("Submit");
        submitBtn.setEnabled(questionIndex == questions.length - 1);
        submitBtn.addActionListener(this::submitBtnActionPerformed);
        
        optionsBtns.add(choice1Btn);
        choice1Btn.setText(questions[questionIndex].getOptions()[0].getText());
        choice1Btn.setToolTipText("Select this option for your answer.");
        choice1Btn.setActionCommand("1");

        optionsBtns.add(choice2Btn);
        choice2Btn.setText(questions[questionIndex].getOptions()[1].getText());
        choice2Btn.setToolTipText("Select this option for your answer.");
        choice2Btn.setActionCommand("2");

        optionsBtns.add(choice3Btn);
        choice3Btn.setText(questions[questionIndex].getOptions()[2].getText());
        choice3Btn.setToolTipText("Select this option for your answer.");
        choice3Btn.setActionCommand("3");

        optionsBtns.add(choice4Btn);
        choice4Btn.setText(questions[questionIndex].getOptions()[3].getText());
        choice4Btn.setToolTipText("Select this option for your answer.");
        choice4Btn.setActionCommand("4");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(questionHeaderLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(questionLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(prevBtn)
                .addGap(18, 18, 18)
                .addComponent(nextBtn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 92, Short.MAX_VALUE)
                .addComponent(submitBtn)
                .addGap(49, 49, 49))
            .addComponent(choice1Btn, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(choice2Btn, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(choice3Btn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(choice4Btn, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(questionHeaderLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(questionLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(choice1Btn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(choice2Btn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(choice3Btn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(choice4Btn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 47, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(prevBtn)
                    .addComponent(nextBtn)
                    .addComponent(submitBtn))
                .addGap(18, 18, 18))
        );

        pack();
    }// </editor-fold>                        

    private void updateQuestion() {
        
        questionHeaderLabel.setText("Question " + (questionIndex + 1) + " of " + questions.length);

        questionLabel.setText(questions[questionIndex].getText());

        prevBtn.setText("< Prev");
        prevBtn.setEnabled(questionIndex > 0);

        nextBtn.setText("Next >");
        nextBtn.setEnabled(questionIndex < questions.length - 1);

        submitBtn.setText("Submit");
        submitBtn.setEnabled(questionIndex == questions.length - 1);
        
        optionsBtns.clearSelection();

        choice1Btn.setText(questions[questionIndex].getOptions()[0].getText());
        choice1Btn.setSelected(questions[questionIndex].getAnswerIndex() == 0);

        choice2Btn.setText(questions[questionIndex].getOptions()[1].getText());
        choice2Btn.setSelected(questions[questionIndex].getAnswerIndex() == 1);

        choice3Btn.setText(questions[questionIndex].getOptions()[2].getText());
        choice3Btn.setSelected(questions[questionIndex].getAnswerIndex() == 2);

        choice4Btn.setText(questions[questionIndex].getOptions()[3].getText());
        choice4Btn.setSelected(questions[questionIndex].getAnswerIndex() == 3);
    }
    
    private void prevBtnActionPerformed(java.awt.event.ActionEvent evt) {                                         
        questions[questionIndex].setAnswerIndex(optionsBtns.getSelection() != null ? optionsBtns.getSelection().getActionCommand().charAt(0) - '1' : -1);
        questionIndex--;
        updateQuestion();
    }                                        

    private void nextBtnActionPerformed(java.awt.event.ActionEvent evt) {                                         
        questions[questionIndex].setAnswerIndex(optionsBtns.getSelection() != null ? optionsBtns.getSelection().getActionCommand().charAt(0) - '1' : -1);
        questionIndex++;
        updateQuestion();
    }                                        

    private void submitBtnActionPerformed(java.awt.event.ActionEvent evt) {                                         
        questions[questionIndex].setAnswerIndex(optionsBtns.getSelection() != null ? optionsBtns.getSelection().getActionCommand().charAt(0) - '1' : -1);
        
        myPersonality = new Personality(); // Reset personality scores before calculating
        for(Question q: questions){
            if(q.getAnswerIndex() != -1) {
                myPersonality.addScore(q.getOptions()[q.getAnswerIndex()].getPersonalityType(), 1);
            }
        }
        
        javax.swing.JOptionPane.showMessageDialog(this, myPersonality.toString(), "Your Personality Type", javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }                                        

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */

        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new Quiz().setVisible(true));

    }

    // Variables declaration - do not modify                     
    private javax.swing.JRadioButton choice1Btn;
    private javax.swing.JRadioButton choice2Btn;
    private javax.swing.JRadioButton choice3Btn;
    private javax.swing.JRadioButton choice4Btn;
    private javax.swing.JButton prevBtn;
    private javax.swing.JButton nextBtn;
    private javax.swing.JButton submitBtn;
    private javax.swing.JLabel questionHeaderLabel;
    private javax.swing.JLabel questionLabel;
    private javax.swing.ButtonGroup optionsBtns;
    // End of variables declaration                   

}


//Old terminal implementation below, not used in GUI version

// import java.util.Scanner;

// public class Quiz {
//     // Initialize scanner
//     public static Scanner scan = new Scanner(System.in);
    
//     // Running the personality quiz and displaying the results
//     public static void main(String[] args) {
//         // Initialize personality
//         Personality myPersonality = new Personality();

//         // Initialize personality types
//         PersonalityType fun = new PersonalityType("fun", "You like to do fun things.");
//         PersonalityType crazy = new PersonalityType("crazy", "You like to do crazy things.");
//         PersonalityType sleepy = new PersonalityType("sleepy", "You like to sleep.");
//         PersonalityType dopey = new PersonalityType("dopey", "You like to do dopey things.");
//         // Initialize questions
//         Question q1 = new Question("What type of things do you like to do?", new Choice[]{new Choice("Fun things.", fun),new Choice("Crazy things.", crazy),new Choice("Sleepy things.", sleepy),new Choice("Dopey things.", dopey)});
//         Question q2 = new Question("What word best describes you?", new Choice[]{new Choice("Fun.", fun),new Choice("Crazy.", crazy),new Choice("Sleepy.", sleepy),new Choice("Dopey.", dopey)});

//         // Compile questions into an array
//         Question[] questions = {q1, q2};

//         // Handle the quiz
//         for(Question q: questions){
//         // Initialize answer variable as -1 (unanswered)
//         int a = -1;
//         // Ask for input until it is validly given
//         while(true){
//             // Output question
//             System.out.print(q);
//             // Take in input (adjusted to work as index)
//             a = scan.nextInt() - 1;

//             // Warn the user of invalid input and repeat
//             // or exit the loop upon valid input
//             if(a < 0 || a >= q.getOptions().length){
//                 System.out.print("Invalid input. Please try again.\n");
//             } else break;
            
//         }

//         // Store valid answer in question object
//         q.setAnswerIndex(a);

//         // Add score to Personality (could be calculated at the end with another loop 
//         // if a way to change answers were implemented)
//         myPersonality.addScore(q.getOptions()[q.getAnswerIndex()].getPersonalityType(), 1);
//         }

//         // Output personality at end of quiz
//         System.out.print(myPersonality);

        
//     }
// }
