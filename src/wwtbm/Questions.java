
package wwtbm;

public class Questions {
    private String questionText;
    private String[] options;
    private int correctOptionIndex;
    private boolean used;
    private String poolName;
    private boolean[] removedOptions; // Track removed options for 50:50 lifeline

    public Questions(String questionText, String[] options, int correctOptionIndex) {
        this.questionText = questionText;
        this.options = options;
        this.correctOptionIndex = correctOptionIndex;
        this.used = false;
        this.poolName = ""; // Initialize the poolName as an empty string
        this.removedOptions = new boolean[options.length]; // Initialize the removedOptions array
    }

    public String getQuestionText() {
        return questionText;
    }

    public String[] getOptions() {
        return options;
    }

    public int getCorrectOptionIndex() {
        return correctOptionIndex;
    }

    public boolean isUsed() {
        return used;
    }

    public void setUsed(boolean used) {
        this.used = used;
    }

    public String getPoolName() {
        return poolName;
    }

    public void setPoolName(String poolName) {
        this.poolName = poolName;
    }
    
    // Add the method to track removed options for 50:50 lifeline
    public void setOptionRemoved(int optionIndex) {
        removedOptions[optionIndex] = true;
    }
    
    // Add the method to check if an option is removed for 50:50 lifeline
    public boolean isOptionRemoved(int optionIndex) {
        return removedOptions[optionIndex];
    }
}