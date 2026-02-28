package week_1_assessment.task1;

public class SoftSkillTrainee extends Trainee {
    private int sessionsAttended;

    public SoftSkillTrainee(String id, String name, int sessionsAttended) {
        super(id, name, "Soft Skill");
        this.sessionsAttended = sessionsAttended;
    }

    @Override
    public double calculateProgressScore() {
        return sessionsAttended * 8;
    }
}
