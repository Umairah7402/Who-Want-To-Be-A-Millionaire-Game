
package wwtbm;

import java.awt.Color;
import wwtbm.Questions;
import wwtbm.questionPool;
import javax.swing.JOptionPane;


/**
 *
 * @author HP
 */
public class play extends javax.swing.JFrame {
    private questionPool QuestionPool;
    private Questions question;
    private boolean askAudienceUsed = false;
    private int currentQuestionIndex = 0;
    private int totalScore = 0; 
    int score ;
    int[]money={100,500,1000,5000,15000,50000,100000,500000,1000000};
    private String[] playerNames = new String[100];
    private int[] playerScores = new int[100];
    private int playerCount = 0;
    /**
     * Creates new form play
     */
    
    private questionPool questionPool;

    public play() {
        initComponents();
        QuestionPool = new questionPool();
        QuestionPool.shuffleQuestions();
        loadNextQuestion();
    }
    
    private void loadNextQuestion() {
        
        if (currentQuestionIndex >= 9) {
            showMessageDialog("Congratulations! You have answered all the questions.");
            askPlayerNameAndSaveScore();
            return;
        }

        // Fetch a random question from each pool
        if (currentQuestionIndex % 3 == 0) {
            question = QuestionPool.getRandomQuestionForPool1();
        } else if (currentQuestionIndex % 3 == 1) {
            question = QuestionPool.getRandomQuestionForPool2();
        } else {
            question = QuestionPool.getRandomQuestionForPool3();
        }

        // Check if the question is null (pool exhausted), if so, fetch a random question from another pool
        if (question == null) {
            if (currentQuestionIndex % 3 == 0) {
                question = QuestionPool.getRandomQuestionForPool2();
            } else if (currentQuestionIndex % 3 == 1) {
                question = QuestionPool.getRandomQuestionForPool3();
            } else {
                question = QuestionPool.getRandomQuestionForPool1();
            }
        }

        // Update the question label and answer options
        questionLabel.setText(question.getQuestionText());
        String[] options = question.getOptions();
        optionBtn1.setText(options[0]);
        optionBtn2.setText(options[1]);
        optionBtn3.setText(options[2]);
        optionBtn4.setText(options[3]);

        optionBtn1.setEnabled(true);
        optionBtn2.setEnabled(true);
        optionBtn3.setEnabled(true);
        optionBtn4.setEnabled(true);
        
        currentQuestionIndex++;
    }


    private void askPlayerNameAndSaveScore() {
        String playerName = JOptionPane.showInputDialog(this, "Enter your name:");
        playerNames[playerCount] = playerName;
        playerScores[playerCount] = totalScore;
        playerCount++;

        // Sort the scores in descending order
        sortScores();

        // Display the leaderboard
        showLeaderboard();

        // Go back to the main menu
        WWTBMGUI jf = new WWTBMGUI();
        jf.show();
        dispose();
    }
    
    private void sortScores() {
        for (int i = 0; i < playerCount - 1; i++) {
            for (int j = i + 1; j < playerCount; j++) {
                if (playerScores[i] < playerScores[j]) {
                    // Swap scores
                    int tempScore = playerScores[i];
                    playerScores[i] = playerScores[j];
                    playerScores[j] = tempScore;

                    // Swap names accordingly
                    String tempName = playerNames[i];
                    playerNames[i] = playerNames[j];
                    playerNames[j] = tempName;
                }
            }
        }
    }
    
    private void showLeaderboard() {
        String leaderboardMessage = "Leaderboard:\n";
        for (int i = 0; i < playerCount; i++) {
            leaderboardMessage += (i + 1) + ". " + playerNames[i] + ": $" + playerScores[i] + "\n";
        }
        showMessageDialog(leaderboardMessage);
    }
    
    private void checkAnswer(int selectedOptionIndex) {
        int correctAnswerIndex = question.getCorrectOptionIndex();

        if (selectedOptionIndex == correctAnswerIndex) {
            score =money[currentQuestionIndex-1];
             totalScore += money[currentQuestionIndex - 1];
            displayScoreBtn.setText("Total score: " + totalScore);
            showMessageDialog("You got it right!\n You get $ "+money[currentQuestionIndex-1]+"\nfor this question.");
        } else {
            showMessageDialog("You got it wrong. Play again!");
            askPlayerNameAndSaveScore();
            WWTBMGUI jf = new WWTBMGUI();
            jf.show();
            dispose();
        }

        // Load the next question
        loadNextQuestion();
    }

    private void simulateAudienceResponse() {
    // Identify the correct answer index
    int correctAnswerIndex = question.getCorrectOptionIndex();

    // Generate random percentages for each answer option (including the correct one)
    int[] audienceVotes = new int[4];
    int totalVotes = 100; // Assuming there are 100 members in the audience
    int remainingVotes = totalVotes;

    for (int i = 0; i < 4; i++) {
        if (i == correctAnswerIndex) {
            // Assign a random percentage to the correct answer
            audienceVotes[i] = (int) (Math.random() * remainingVotes);
        } else {
            // Assign random percentages to the incorrect answers
            int randomVote = (int) (Math.random() * remainingVotes);
            audienceVotes[i] = randomVote;
        }
        remainingVotes -= audienceVotes[i];
    }

    // Update the UI to display the audience's response
    String audienceResponse = "Audience Response:\n\n";
    audienceResponse += "Option 1: " + audienceVotes[0] + "%\n";
    audienceResponse += "Option 2: " + audienceVotes[1] + "%\n";
    audienceResponse += "Option 3: " + audienceVotes[2] + "%\n";
    audienceResponse += "Option 4: " + audienceVotes[3] + "%\n";

    showMessageDialog(audienceResponse);
    }
    
private void showMessageDialog(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        exitBtn = new javax.swing.JButton();
        askBtn = new javax.swing.JButton();
        halfBtn = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        displayScoreBtn = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        questionLabel = new javax.swing.JLabel();
        optionBtn1 = new javax.swing.JButton();
        optionBtn2 = new javax.swing.JButton();
        optionBtn3 = new javax.swing.JButton();
        optionBtn4 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                formMouseMoved(evt);
            }
        });

        exitBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/wwtbm/EXITT.jpg"))); // NOI18N
        exitBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exitBtnActionPerformed(evt);
            }
        });

        askBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/wwtbm/ask (2).jpg"))); // NOI18N
        askBtn.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        askBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                askBtnActionPerformed(evt);
            }
        });

        halfBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/wwtbm/half (2).jpg"))); // NOI18N
        halfBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                halfBtnActionPerformed(evt);
            }
        });

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/wwtbm/RULES(score).jpg"))); // NOI18N

        displayScoreBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                displayScoreBtnActionPerformed(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(102, 102, 255));

        questionLabel.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        questionLabel.setText("question");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(25, Short.MAX_VALUE)
                .addComponent(questionLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 723, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(23, 23, 23))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(questionLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 132, Short.MAX_VALUE)
        );

        optionBtn1.setText("jButton1");
        optionBtn1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                optionBtn1ActionPerformed(evt);
            }
        });

        optionBtn2.setText("jButton2");
        optionBtn2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                optionBtn2ActionPerformed(evt);
            }
        });

        optionBtn3.setText("jButton3");
        optionBtn3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                optionBtn3ActionPerformed(evt);
            }
        });

        optionBtn4.setText("jButton4");
        optionBtn4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                optionBtn4ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(114, 114, 114)
                        .addComponent(askBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(74, 74, 74)
                        .addComponent(halfBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(exitBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(layout.createSequentialGroup()
                            .addContainerGap()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(0, 0, Short.MAX_VALUE))
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(layout.createSequentialGroup()
                                            .addGap(0, 0, Short.MAX_VALUE)
                                            .addComponent(optionBtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 402, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGap(26, 26, 26))
                                        .addGroup(layout.createSequentialGroup()
                                            .addComponent(optionBtn3, javax.swing.GroupLayout.PREFERRED_SIZE, 402, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(optionBtn2, javax.swing.GroupLayout.DEFAULT_SIZE, 343, Short.MAX_VALUE)
                                        .addComponent(optionBtn4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 31, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(displayScoreBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addGap(83, 83, 83))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(78, 78, 78)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(halfBtn, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(askBtn, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(exitBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(61, 61, 61)
                        .addComponent(jLabel1)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 39, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(displayScoreBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(27, 27, 27)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(optionBtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(optionBtn2, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(optionBtn3, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(optionBtn4, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(157, 157, 157))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void formMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_formMouseMoved
        // TODO add your handling code here:
        this.getContentPane().setBackground(Color.LIGHT_GRAY);
    }//GEN-LAST:event_formMouseMoved

    private void exitBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exitBtnActionPerformed
        // TODO add your handling code here:
        WWTBMGUI jf = new WWTBMGUI();
        jf.show();
        dispose();
    }//GEN-LAST:event_exitBtnActionPerformed

    private void askBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_askBtnActionPerformed
        // TODO add your handling code here:                                      
    if (!askAudienceUsed) {
        simulateAudienceResponse();
        askAudienceUsed = true;
    } else {
        askBtn.setEnabled(false);
    }
    }//GEN-LAST:event_askBtnActionPerformed

    
    
    private void displayScoreBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_displayScoreBtnActionPerformed
        // TODO add your handling code here:
        
       
    }//GEN-LAST:event_displayScoreBtnActionPerformed

    private void optionBtn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_optionBtn1ActionPerformed
        // TODO add your handling code here:
        checkAnswer(0);
    }//GEN-LAST:event_optionBtn1ActionPerformed

    private void optionBtn2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_optionBtn2ActionPerformed
        // TODO add your handling code here:
        checkAnswer(1);
    }//GEN-LAST:event_optionBtn2ActionPerformed

    private void optionBtn3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_optionBtn3ActionPerformed
        // TODO add your handling code here:
        checkAnswer(2);
    }//GEN-LAST:event_optionBtn3ActionPerformed

    private void optionBtn4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_optionBtn4ActionPerformed
        // TODO add your handling code here:
        checkAnswer(3);
    }//GEN-LAST:event_optionBtn4ActionPerformed

    private void halfBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_halfBtnActionPerformed
        // TODO add your handling code here:
        // Disable the half button after using the lifeline
    halfBtn.setEnabled(false);

    // Identify the correct answer index
    int correctAnswerIndex = question.getCorrectOptionIndex();

    // Randomly select two incorrect answer indices to remove
    int[] indicesToRemove = new int[2];
    int removedCount = 0;
    while (removedCount < 2) {
        int randomIndex = (int) (Math.random() * 4);
        if (randomIndex != correctAnswerIndex && !question.isOptionRemoved(randomIndex)) {
            indicesToRemove[removedCount] = randomIndex;
            question.setOptionRemoved(randomIndex);
            removedCount++;
        }
    }

    // Update the UI to remove the selected options
    if (question.isOptionRemoved(0)) {
        optionBtn1.setEnabled(false);
    }
    if (question.isOptionRemoved(1)) {
        optionBtn2.setEnabled(false);
    }
    if (question.isOptionRemoved(2)) {
        optionBtn3.setEnabled(false);
    }
    if (question.isOptionRemoved(3)) {
        optionBtn4.setEnabled(false);
    }
    }//GEN-LAST:event_halfBtnActionPerformed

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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(play.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(play.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(play.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(play.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new play().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton askBtn;
    private javax.swing.JButton displayScoreBtn;
    private javax.swing.JButton exitBtn;
    private javax.swing.JButton halfBtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JButton optionBtn1;
    private javax.swing.JButton optionBtn2;
    private javax.swing.JButton optionBtn3;
    private javax.swing.JButton optionBtn4;
    private javax.swing.JLabel questionLabel;
    // End of variables declaration//GEN-END:variables

    
}
