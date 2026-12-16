public enum TaskStatus {
    COMPLETED(1), NOT_COMPLETED(2), ONGOING(3);
    private final int taskId;

    TaskStatus(int taskId) {
        this.taskId = taskId;
    }

    public int getTaskId() {
        return taskId;
    }

    public static TaskStatus getTaskFromId(int id) {
        for (TaskStatus taskStatus : TaskStatus.values()) {
            if (id == taskStatus.getTaskId()) {
                return taskStatus;
            }
        }
        return NOT_COMPLETED;
    }
}
