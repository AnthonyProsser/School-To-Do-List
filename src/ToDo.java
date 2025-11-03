import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ToDo {
    private final String name;
    private LocalDate dueDate;
    private int isPastDue; //0 = not past due, 1 = past due, >1 = multiple times past due (for future use)
    static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
    ToDo(String name, String dueDate, int isPastDue){
        this.name = name;
        appendDate(dueDate);
        this.isPastDue = isPastDue;
    }
    private void appendDate(String dueDate){ //Received in MM/DD/YYYY format
        int firstSlash = dueDate.indexOf('/');
        int secondSlash = dueDate.indexOf('/', firstSlash + 1);
        String year = dueDate.substring(secondSlash + 1);
        String day = dueDate.substring(firstSlash + 1, secondSlash);
        String month = dueDate.substring(0, firstSlash);
        this.dueDate = LocalDate.parse(year+"-"+month+"-"+day);
    }
    public void setPastDue(boolean isPastDue){
        if (isPastDue){
            this.isPastDue += 1;
        }
    }
    public String getName(){
        return name;
    }
    public LocalDate getDueDate(){
        return dueDate;
    }
    public int getIsPastDue(){
        return isPastDue;
    }
    @Override
    public String toString(){
        String string = name + " - Due: " + dueDate.getMonthValue() + "/" + dueDate.getDayOfMonth();
        if (isPastDue > 0){
            string = "PAST DUE BEING REMOVED: " + string;
        }
        if (dueDate.getYear() != LocalDate.now().getYear()){
            string += "/" + dueDate.getYear();
        }
        return string;
    }
    public String toFileString(){
        String formattedDate = dueDate.format(formatter);
        return name + ";" + formattedDate + ";" + isPastDue + "\n";
    }

}