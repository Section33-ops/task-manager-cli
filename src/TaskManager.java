import java.util.HashMap;
import java.util.Map;

public class TaskManager implements TaskRepository {
    private final HashMap<Integer, Task> tasks = new HashMap<>();

    public void addTask(String taskName, TaskStatus taskStatus) {
        Task task = new Task(taskName, taskStatus);
        System.out.println(task);
        saveTask(task);
    }

    public boolean removeTask(String taskName) {
        for (Task task : tasks.values()) {
            if (task.getTaskName().equalsIgnoreCase(taskName)) {
                tasks.remove(task.getTaskId());
                return true;
            }
        }

        return false;
    }

    public Map<Integer, Task> getAllTasks() {
        return Map.copyOf(tasks);
    }

    public boolean updateTaskStatus(String taskName, TaskStatus taskStatus) {
        for (Task task : tasks.values()) {
            if (task.getTaskName().equalsIgnoreCase(taskName)) {
                task.setTaskStatus(taskStatus);
                return true;
            }
        }

        return false;
    }


    private void saveTask(Task task) {
        tasks.put(task.getTaskId(), task);
    }
}
