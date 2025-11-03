import javax.swing.*;
import java.awt.*;

public class CustomPanel extends JPanel {
    int height;
    int width;
    Tasks tasks;
    public CustomPanel(int width, int height){
        this.setFocusable(true);
        this.width = width;
        this.height = height;
    }
    public void addTasks(Tasks tasks){
        this.tasks = tasks;
    }
    @Override
    protected void paintComponent(java.awt.Graphics g) {
        super.paintComponent(g);
        // Custom drawing code can be added here
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Main.backgroundColor);
        g2d.fillRect(0, 0, width, height);
        if (tasks != null) {
            tasks.paintToDo(g2d);
        }
    }
}
