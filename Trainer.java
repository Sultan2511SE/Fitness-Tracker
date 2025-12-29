public class Trainer extends User {
    private String specialization;
    private int experienceYears;

    public Trainer(String name, int age, double weight, double height, String goal, String specialization, int experienceYears) {
        super(name, age,weight,height,goal);
        this.specialization = specialization;
        this.experienceYears = experienceYears;
    }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public int getExperienceYears() { return experienceYears; }
    public void setExperienceYears(int experienceYears) { this.experienceYears = experienceYears; }

    @Override
    public String toString() {
        return "Trainer{name='" + getName() + "', age=" + getAge() +
                ", specialization='" + specialization + "', experienceYears=" + experienceYears + "}";
    }
}
