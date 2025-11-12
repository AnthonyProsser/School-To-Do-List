import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

//Learn About Expression Lambdas

public class Main {
    static CustomPanel panel = new CustomPanel(400, 600);
    static Color backgroundColor = new Color(34, 40, 49);
    static Color borderColor = new Color(118, 171, 174);
    static Color textColor = new Color(238, 238, 238);
    static Color divisionColor = new Color(49,54, 63);
    public static void main(String[] args) {
        Tasks tasks = new Tasks();

        JFrame frame = new JFrame("School To-Do List");
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.setResizable(false);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                tasks.saveToDos();
                frame.dispose();
                System.exit(0);
            }
        });
        frame.setSize(400, 600);

        JTextField textField = new JTextField("Name, Date");
        textField.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                textField.setText("");
            }

            @Override
            public void focusLost(FocusEvent e) {
                textField.setText("Name, Date");
            }
        });
        textField.setPreferredSize(new Dimension(400, 50));
        textField.setFont(new Font("Arial", Font.PLAIN, 25));
        textField.setBackground(divisionColor);
        textField.setBorder(BorderFactory.createLineBorder(borderColor, 3));
        textField.setForeground(textColor);

        panel.setLayout(new BorderLayout());
        panel.add(textField, BorderLayout.SOUTH);
        panel.addTasks(tasks);

        //Keystrokes

        AbstractAction enterAction = new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String input = textField.getText();
                int commaIndex = input.indexOf(',');

                if (commaIndex == -1) {
                    textField.setText("Add a comma");
                    return;
                }

                String name = input.substring(0, commaIndex).trim();
                String date = input.substring(commaIndex + 1).trim();

                if (name.isEmpty() || date.isEmpty()) {
                    return;
                }

                String formattedDate = Tasks.formatDate(date);
                if (formattedDate.equals("Invalid")){
                    textField.setText("Invalid Date");
                    return;
                }

                tasks.addToDo(name, formattedDate);
                panel.requestFocusInWindow();
            }
        };
        textField.addActionListener(enterAction);

        MouseEvents mouseEvents = new MouseEvents(tasks);
        panel.addMouseListener(mouseEvents);

        frame.add(panel);
        frame.setVisible(true);

        Timer timer = new Timer(1000, _ -> panel.repaint());
        timer.start();
    }

}