package week_1_assessment.task1;

import java.util.List;

public class TrainingReport {
    private List<Trainee> trainees;

    public TrainingReport(List<Trainee> trainees) {
        this.trainees = trainees;
    }

    public void printReport() {
        System.out.println("Trainee Details:");

        Trainee topPerformer = trainees.get(0);

        for (Trainee t : trainees) {
            t.displayDetails();
            if (t.calculateProgressScore() > topPerformer.calculateProgressScore()) {
                topPerformer = t;
            }
        }

        System.out.println("Top Performer:");
        System.out.println(topPerformer.name + " with a score of " + topPerformer.calculateProgressScore());
    }
}