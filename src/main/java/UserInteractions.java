import java.util.Scanner;

public class UserInteractions {

    static Scanner scanner = new Scanner(System.in);

    public int requestAssignmentsCompleted() {
        System.out.println("how many of the 7 assignments did you meet the specs for?");
        return requestIntegerFromUser();
    }

    public int requestAchievementsCompleted() {
        System.out.println("how many of the 4 required achievements did you complete?");
        return requestIntegerFromUser();
    }

    public boolean requestCompletionStatusOfMidSemesterSelfAssessment() {
        System.out.println("Did you complete the Mid Semester Self Assessment? (yes/no)");
        return requestYesOrNoFromUser();
    }

    public String requestFirstProjectCompletionLevel() {
        System.out.println("At what proficiency level did you complete the first project?");
        return requestProficiencyLevelFromUser();
    }

    public String requestFirstProjectWithGuiCompletionLevel() {
        System.out.println("At what proficiency level did you complete the first project with GUI?");
        return requestProficiencyLevelFromUser();
    }

    public String requestFinalProjectIterationOneCompletionLevel() {
        System.out.println("At what proficiency level did you complete the first iteration of the final project?");
        return requestProficiencyLevelFromUser();
    }

    public String requestFinalProjectIterationTwoCompletionLevel() {
        System.out.println("At what proficiency level did you complete the second iteration of the final project?");
        return requestProficiencyLevelFromUser();
    }

    public String requestFinalProjectIterationThreeCompletionLevel() {
        System.out.println("At what proficiency level did you complete the third iteration of the final project?");
        return requestProficiencyLevelFromUser();
    }

    public int requestFinalExamScore() {
        System.out.println("How well did you complete the final exam? if you met the full specifications enter 4,\n" +
                " if you nearly met the full specs enter 3, if meet minimum specs enter 2, if you did not complete the final exam enter 1");
        return  requestOneToFourFromUser();
    }

    public void welcomeMessage() {
        System.out.println("Hi, Welcome to the CS222 Course Grade Calculator!");
    }

    public void overallProjectGradeMessage(char overallProjectGrade) {
        System.out.printf("Your Overall Grade for your projects is: %s.", overallProjectGrade);
        System.out.println();
    }

    public void overallGradeMessage(char overallGrade) {
        System.out.printf("Your Final Grade is %s.", overallGrade);
        System.out.println();
    }

    public int requestIntegerFromUser() {
        while (true) {
            String userInput = scanner.nextLine();
            try {
                return Integer.parseInt(userInput);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }
    }

    public boolean requestYesOrNoFromUser() {
        while (true) {
            String userInput = scanner.nextLine();
            if (userInput.equalsIgnoreCase("yes")) {
                return true;
            } else if (userInput.equalsIgnoreCase("no")) {
                return false;
            } else {
                System.out.println("Please enter yes or no.");
            }
        }
    }

    public String requestProficiencyLevelFromUser() {
        while (true) {
            String userInput = scanner.nextLine().toLowerCase();
            switch (userInput) {
                case "starter":
                    return "Starter";
                case "master":
                    return "Master";
                case "proficient":
                    return "Proficient";
                case "incomplete":
                    return "Incomplete";
            }
            System.out.println("Please try again. Please enter Starter, Proficient, Master, or Incomplete");
        }
    }

    public int requestOneToFourFromUser() {
        while (true) {
            int userInput = requestIntegerFromUser();
            if (userInput > 0 && userInput < 5) {
                return userInput;
            } else {
                System.out.println("Please enter an integer from 1 to 4. thank you.");
            }
        }
    }
}
