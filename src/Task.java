public class Task {
    private final String taskName;
    private TaskStatus taskStatus;
    private static int id = 0;
    private final int gameId;

    Task(String taskName, TaskStatus taskStatus) {
        id++;
        gameId = id;
        this.taskName = taskName;
        this.taskStatus = taskStatus;
    }

    public String getTaskName() {
        return taskName;
    }

    public TaskStatus getTaskStatus() {
        return taskStatus;
    }

    public void setTaskStatus(TaskStatus taskStatus) {
        this.taskStatus = taskStatus;
    }

    public int getGameId() {
        return gameId;
    }

    @Override
    public String toString() {
        return "Task: " + this.taskName + "\nTask Status: " + this.taskStatus;
    }
}
