import java.util.ArrayList;

@FunctionalInterface
interface ArrayAction {
    void execute(ToDo todo);
}

public class ArrayUtils {
    public static void traverseTasks(ArrayList<ToDo> tasks, ArrayAction action) {
        for (ToDo todo : tasks) {
            action.execute(todo);
        }
    }}