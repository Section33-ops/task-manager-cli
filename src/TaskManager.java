import java.util.HashMap;

public class TaskManager {
    HashMap<Integer, Task> tasks = new HashMap<>();

    public void addTask(String taskName, TaskStatus taskStatus) {
        Task task = new Task(taskName, taskStatus);
        System.out.println(task);
        saveTask(task);
    }

    private void saveTask(Task task) {
        tasks.put(task.getGameId(), task);
    }
}
