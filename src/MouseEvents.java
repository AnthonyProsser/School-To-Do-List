import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class MouseEvents implements MouseListener {
    Tasks tasks;
    public MouseEvents(Tasks tasks){
        this.tasks = tasks;
    }
    @Override
    public void mouseClicked(MouseEvent e) {
        int mouseX = e.getX();
        int mouseY = e.getY();
        for(int i = 0; i < tasks.toDoList.size(); i++){
            int itemTop = 75 + (i * 20);
            int itemBottom = itemTop + 10;
            if (mouseY >= itemTop && mouseY <= itemBottom && mouseX >= 360 && mouseX <= 370){
                tasks.toDoList.remove(i);
                tasks.sortToDo();
                Main.panel.repaint();
            }
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
        return;
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        return;
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        return;
    }

    @Override
    public void mouseExited(MouseEvent e) {
        return;
    }
}
