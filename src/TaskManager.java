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

    public boolean updateTaskStatus(String taskName, TaskStatus taskStatus) {
        if (tasks.isEmpty()) {
            return false;
        }

        Task taskToUpdate = tasks.get(0);

        for (Task task : tasks.values()) {
            if (task.getTaskName().equalsIgnoreCase(taskName)) {
                task.setTaskStatus(taskStatus);
                break;
            } else {
                return false;
            }
        }

        return true;
    }


    private void saveTask(Task task) {
        tasks.put(task.getTaskId(), task);
    }
}
