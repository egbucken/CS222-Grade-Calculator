public class Grade {

    private String assessmentCategory;
    private char gradeReceived;

    public Grade(String assessmentCategory, char gradeReceived) {
        this.assessmentCategory = assessmentCategory;
        this.gradeReceived = gradeReceived;
    }

    public String getAssessmentCategory() {
        return assessmentCategory;
    }

    public char getGradeReceived() {
        return gradeReceived;
    }
}
