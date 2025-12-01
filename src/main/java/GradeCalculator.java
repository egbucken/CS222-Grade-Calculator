import java.util.ArrayList;

public class GradeCalculator {
    public Grade assignmentsGradeCalculator(int hoursOfCreditReceived) {
        return switch (hoursOfCreditReceived) {
            case 6 -> new Grade("assignments", 'B');
            case 5 -> new Grade("assignments", 'C');
            case 4 -> new Grade("assignments", 'D');
            case 0,1,2,3 -> new Grade("assignments", 'F');
            default -> new Grade("assignments", 'A');
        };
    }

    public Grade achievementsGradeCalculator(int hoursOfCreditReceived) {
        return switch (hoursOfCreditReceived) {
            case 3 -> new Grade("achievements", 'B');
            case 2 -> new Grade("achievements", 'C');
            case 1 -> new Grade("achievements", 'D');
            case 0 -> new Grade("achievements", 'F');
            default -> new Grade("achievements", 'A');
        };
    }

    public Grade midSemesterSelfReportFullExpectationsMetGradeCalculator() {
        return new Grade("Mid-Semester-Self-Report", 'A');
    }

    public Grade midSemesterSelfReportFullExpectationsNotMetGradeCalculator() {
        return new Grade("Mid-Semester-Self-Report", 'D');
    }

    public Grade projectExcludingFinalIterationThreeGradeCalculator(String completionLevel) {

        if (completionLevel.equals("Starter") || completionLevel.equalsIgnoreCase("Master") || completionLevel.equalsIgnoreCase("Proficient")) {
            return new Grade("project", 'A');
        }
        return new Grade("project", 'B');
    }

    public Grade projectFinalIterationGradeCalculator(String completionLevel) {
        return switch (completionLevel) {
            case "Starter" -> new Grade("project", 'C');
            case "Master" -> new Grade("project", 'A');
            case "Proficient" -> new Grade("project", 'B');
            default -> new Grade("project", 'F');
        };
    }

    public Grade finalExamGradeCalculator(int score) {
        return switch (score) {
            case 4 -> new Grade("Final Exam", 'A');
            case 3 -> new Grade("Final Exam", 'B');
            case 2 -> new Grade("Final Exam", 'C');
            default -> new Grade("Final Exam", 'D');
        };
    }

    public char findLowestGrade(ArrayList<Grade> grades) {
        char lowestGrade = 'A';
        for (Grade grade : grades) {
            switch (grade.getGradeReceived()) {
                case 'B':
                    if (lowestGrade != 'C' && lowestGrade != 'D' && lowestGrade != 'F')  {
                        lowestGrade = grade.getGradeReceived();
                    }
                    break;
                case 'C':
                    if (lowestGrade != 'D' && lowestGrade != 'F') lowestGrade = grade.getGradeReceived();
                    break;
                case 'D':
                    lowestGrade = grade.getGradeReceived();
                    break;
                case 'F':
                    return 'F';
            }
        }
        return lowestGrade;
    }
}
