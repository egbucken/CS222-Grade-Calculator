import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Grade> allGrades = new ArrayList<>();
        ArrayList<Grade> projectGrades = new ArrayList<>();
        UserInteractions userInteractions = new UserInteractions();
        GradeCalculator gradeCalculator = new GradeCalculator();
        char overallGrade;
        char overallProjectGrade;

        userInteractions.welcomeMessage();

        allGrades.add(gradeCalculator.assignmentsGradeCalculator(userInteractions.requestAssignmentsCompleted()));
        allGrades.add(gradeCalculator.achievementsGradeCalculator(userInteractions.requestAchievementsCompleted()));

        if (userInteractions.requestCompletionStatusOfMidSemesterSelfAssessment()) {
            allGrades.add(gradeCalculator.midSemesterSelfReportFullExpectationsMetGradeCalculator());
        } else allGrades.add(gradeCalculator.midSemesterSelfReportFullExpectationsNotMetGradeCalculator());

        String firstProjectCompletionLevel = userInteractions.requestFirstProjectCompletionLevel();
        allGrades.add(gradeCalculator.projectExcludingFinalIterationThreeGradeCalculator(firstProjectCompletionLevel));
        projectGrades.add(gradeCalculator.projectExcludingFinalIterationThreeGradeCalculator(firstProjectCompletionLevel));

        String firstProjectWithGuiCompletionLevel = userInteractions.requestFirstProjectWithGuiCompletionLevel();
        allGrades.add(gradeCalculator.projectExcludingFinalIterationThreeGradeCalculator(firstProjectWithGuiCompletionLevel));
        projectGrades.add(gradeCalculator.projectExcludingFinalIterationThreeGradeCalculator(firstProjectWithGuiCompletionLevel));

        String finalProjectIterationOne = userInteractions.requestFinalProjectIterationOneCompletionLevel();
        allGrades.add(gradeCalculator.projectExcludingFinalIterationThreeGradeCalculator(finalProjectIterationOne));
        projectGrades.add(gradeCalculator.projectExcludingFinalIterationThreeGradeCalculator(finalProjectIterationOne));

        String finalProjectIterationTwo = userInteractions.requestFinalProjectIterationTwoCompletionLevel();
        allGrades.add(gradeCalculator.projectExcludingFinalIterationThreeGradeCalculator(finalProjectIterationTwo));
        projectGrades.add(gradeCalculator.projectExcludingFinalIterationThreeGradeCalculator(finalProjectIterationTwo));

        String finalProjectIterationThree = userInteractions.requestFinalProjectIterationThreeCompletionLevel();
        allGrades.add(gradeCalculator.projectFinalIterationGradeCalculator(finalProjectIterationThree));
        projectGrades.add(gradeCalculator.projectFinalIterationGradeCalculator(finalProjectIterationThree));

        allGrades.add(gradeCalculator.finalExamGradeCalculator(userInteractions.requestFinalExamScore()));

        userInteractions.overallProjectGradeMessage(gradeCalculator.findLowestGrade(projectGrades));
        userInteractions.overallGradeMessage(gradeCalculator.findLowestGrade(allGrades));
    }
}
