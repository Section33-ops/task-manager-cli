import java.util.Map;

public interface TaskRepository {

    void addTask(String taskName, TaskStatus taskStatus);
    boolean removeTask(String taskName);
    Map<Integer, Task> getAllTasks();
    boolean updateTaskStatus(String taskName, TaskStatus taskStatus);

}
