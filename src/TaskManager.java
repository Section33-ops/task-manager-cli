import java.util.HashMap;
import java.util.Map;

public class TaskManager {
    HashMap<Integer, Task> tasks = new HashMap<>();

    public void addTask(String taskName, TaskStatus taskStatus) {
        Task task = new Task(taskName, taskStatus);
        System.out.println(task);
        saveTask(task);
    }

    public boolean removeTask(String taskName) {
        if (tasks.isEmpty()) {
            return false;
        }

        Task taskToRemove = tasks.get(0);

        for (Task task : tasks.values()) {
            if (task.getTaskName().equalsIgnoreCase(taskName)) {
                taskToRemove = task;
                break;
            } else {
                return false;
            }
        }

        tasks.remove(taskToRemove.getTaskId());
        return true;
    }

    public Map<Integer, Task> getAllTasks() {
        return Map.copyOf(tasks);
    }


    private void saveTask(Task task) {
        tasks.put(task.getTaskId(), task);
    }
}
