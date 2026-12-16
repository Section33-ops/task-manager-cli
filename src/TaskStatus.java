public enum TaskStatus {
    COMPLETED(1, "Completed"), NOT_COMPLETED(2, "Not Completed"), ONGOING(3, "Ongoing");
    private final int taskId;
    private final String taskStatusDisplay;

    TaskStatus(int taskId, String taskStatusDisplay) {
        this.taskId = taskId;
        this.taskStatusDisplay = taskStatusDisplay;
    }

    public int getTaskId() {
        return taskId;
    }

    public String getTaskStatusDisplay() {
        return taskStatusDisplay;
    }

    public static TaskStatus getTaskFromId(int id) {
        for (TaskStatus taskStatus : TaskStatus.values()) {
            if (id == taskStatus.getTaskId()) {
                return taskStatus;
            }
        }
        return NOT_COMPLETED;
    }

    public String toString() {
        return this.taskStatusDisplay;
    }
}
