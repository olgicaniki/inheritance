import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TasksTest {

    @Test
    public void shouldMatchSimpleTaskWhenQueryInTitle() {
        SimpleTask simpleTask = new SimpleTask(5, "Позвонить родителям");

        Assertions.assertTrue(simpleTask.matches("родителям"));
    }

    @Test
    public void shouldNotMatchSimpleTaskWhenQueryNotInTitle() {
        SimpleTask simpleTask = new SimpleTask(5, "Позвонить родителям");

        Assertions.assertFalse(simpleTask.matches("Молоко"));
    }

    @Test
    public void shouldMatchEpicWhenQueryInSubtasks() {
        String[] subtasks = {"Молоко", "Яйца", "Хлеб"};
        Epic epic = new Epic(55, subtasks);

        Assertions.assertTrue(epic.matches("Яйца"));
    }

    @Test
    public void shouldNotMatchEpicWhenQueryNotInSubtasks() {
        String[] subtasks = {"Молоко", "Яйца", "Хлеб"};
        Epic epic = new Epic(55, subtasks);

        Assertions.assertFalse(epic.matches("Отпуск"));
    }

    @Test
    public void shouldMatchMeetingWhenQueryInTopic() {
        Meeting meeting = new Meeting(
                555,
                "Выкатка 3й версии приложения",
                "Приложение НетоБанка",
                "Во вторник после обеда"
        );

        Assertions.assertTrue(meeting.matches("Выкатка"));
    }

    @Test
    public void shouldMatchMeetingWhenQueryInProject() {
        Meeting meeting = new Meeting(
                555,
                "Выкатка 3й версии приложения",
                "Приложение НетоБанка",
                "Во вторник после обеда"
        );

        Assertions.assertTrue(meeting.matches("НетоБанка"));
    }

    @Test
    public void shouldNotMatchMeetingWhenQueryOnlyInStartOrElsewhere() {
        Meeting meeting = new Meeting(
                555,
                "Выкатка 3й версии приложения",
                "Приложение НетоБанка",
                "Во вторник после обеда"
        );

        Assertions.assertFalse(meeting.matches("вторник"));
        Assertions.assertFalse(meeting.matches("Отпуск"));
    }
}