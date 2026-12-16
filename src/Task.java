public class Task {
    final String taskName;
    String taskStatus;
    private static int id = 0;
    int gameId;

    Task(String taskName, String taskStatus) {
        id++;
        gameId = id;
        this.taskName = taskName;
        this.taskStatus = taskStatus;
    }

    public String getTaskName() {
        return taskName;
    }

    public String getTaskStatus() {
        return taskStatus;
    }

    public void setTaskStatus(String taskStatus) {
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
