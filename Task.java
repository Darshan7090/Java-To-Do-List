class Task {
    String description;
    boolean isCompleted;

    Task(String description, boolean isCompleted) {
        this.description = description;
        this.isCompleted = isCompleted;
    }

    public String toString() {
        return description+ " - " + (isCompleted ? "Completed" : "Pending");
    }
}