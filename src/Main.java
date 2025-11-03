import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Main {
    static CustomPanel panel = new CustomPanel(400, 600);
    public static void main(String[] args) {
        Tasks tasks = new Tasks();

        JFrame frame = new JFrame("Custom Panel Example");
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                tasks.saveToDos();
                frame.dispose();
                System.exit(0);
            }
        });
        frame.setSize(400, 600);

        JTextField textField = new JTextField("Initial Text");
        panel.setLayout(new BorderLayout());
        panel.add(textField, BorderLayout.NORTH);
        panel.addTasks(tasks);

        frame.add(panel);
        frame.setVisible(true);

        Timer timer = new Timer(1000, _ -> panel.repaint());
        timer.start();
    }

}