public class Task {
    private final String taskName;
    private TaskStatus taskStatus;
    private static int id = 0;
    private final int taskId;

    Task(String taskName, TaskStatus taskStatus) {
        id++;
        taskId = id;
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

    public int getTaskId() {
        return taskId;
    }

    @Override
    public String toString() {
        return "Task: " + this.taskName + "\nTask Status: " + this.taskStatus;
    }
}
