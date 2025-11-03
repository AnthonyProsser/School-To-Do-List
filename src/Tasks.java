import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Tasks {
    private static Path path = Paths.get("E:\\Random Side Projects\\Code\\Java\\School To-Do List\\src\\tasks.txt");
    public static String fileString = "";
    ArrayList<ToDo> toDoList = new ArrayList<ToDo>();

    Tasks(){
        String[] fileLines;
        try {
            fileLines = Files.readString(path).split("\n");
            for (String line : fileLines) {
                if (line.isBlank()) {
                    continue;
                }
                String[] parts = line.split(";");
                ToDo todo = new ToDo(parts[0], parts[1], Integer.parseInt(parts[2]));
                this.toDoList.add(todo);
            }
        }
        catch (IOException e) {
            e.printStackTrace();
            System.out.print("Enter a Valid .txt File Path --> ");
            Scanner scanner1 = new Scanner(System.in);
            String filePath = scanner1.nextLine();
            path = Paths.get(filePath);
        }

    }
    public void sortToDo(){
        this.toDoList.removeIf(todo -> todo.getIsPastDue() > 0);
        ArrayUtils.traverseTasks(this.toDoList, (ToDo todo) -> { //sets past due to past due
            LocalDate today = LocalDate.now();
            if (todo.getDueDate().isBefore(today)) {
                todo.setPastDue(true);
            }
        });
        for (int i = 1; i < toDoList.size(); i++){ //sorts by due date
            ToDo key = toDoList.get(i);
            int j = i-1;
            while (j >= 0 && toDoList.get(j).getDueDate().isAfter(key.getDueDate())){
                toDoList.set(j+1, toDoList.get(j));
                j--;
            }
            toDoList.set(j+1, key);
        }
    }
    public void printToDo(){//Prints the to do list in order + current date
        System.out.println();
        System.out.println("Current To-Do List:");
        ArrayUtils.traverseTasks(this.toDoList, (ToDo todo) -> {
            System.out.println(todo.toString());
        });
        System.out.println();
    }
    public void addToDo(String name, String dueDate){
        this.toDoList.add(new ToDo(name, dueDate, 0));
        this.sortToDo();
    }
    public void removeToDo(String name){
        for (int i = 0; i < this.toDoList.size(); i++) {
            if (this.toDoList.get(i).getName().equals(name)) {
                this.toDoList.remove(i);
                i = this.toDoList.size(); //exit loop
            }
        }
        this.sortToDo();
    }
    public void saveToDos(){
        try{
            ArrayUtils.traverseTasks(this.toDoList, (ToDo todo) -> {
                createFileString(todo.toFileString());
            });
            Files.writeString(path, fileString);
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }
    public static void createFileString(String toDoString){
        fileString += toDoString;
    }
    public boolean nameAlreadyExists(String name){
        for (ToDo todo : this.toDoList) {
            if (todo.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    //Static Methods
    public static String formatDate(String dueDate){
        try{
            Integer.parseInt(dueDate.replace("/", ""));
        }
        catch (NumberFormatException e){
            return "Invalid";
        }
        int numberOfSlashes = 0;
        for (char c : dueDate.toCharArray()) {
            if (c == '/') {
                numberOfSlashes += 1;
            }
        }
        if (numberOfSlashes < 1 || numberOfSlashes > 2) {
            return "Invalid";
        }
        int firstSlash = dueDate.indexOf('/');
        int secondSlash = dueDate.indexOf('/', firstSlash + 1);

        boolean hasYear = secondSlash != -1;
        int year;
        int day;
        if (!hasYear) {
            year = LocalDate.now().getYear();
            day = Integer.parseInt(dueDate.substring(firstSlash + 1));
        }
        else{
            year = Integer.parseInt(dueDate.substring(secondSlash + 1));
            day = Integer.parseInt(dueDate.substring(firstSlash + 1, secondSlash));
        }
        //Changed to format MM/DD/YYYY
        int numOfMonths = Integer.parseInt(dueDate.substring(0, firstSlash));
        if (numOfMonths < 1 || numOfMonths > 12) {
            return "Invalid";
        }
        int numOfDaysInMonth[] = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        if(year % 4 == 0 && (year % 100 != 0 || year % 400 == 0)){
            numOfDaysInMonth[1] = 29; //leap year
        }
        if (day < 1 || day > numOfDaysInMonth[numOfMonths - 1]) {
            return "Invalid";
        }
        String stringMonths = Integer.toString(numOfMonths);
        String stringDays = Integer.toString(day);
        String stringYears = Integer.toString(year);
        if (stringMonths.length() == 1) {
            stringMonths = "0" + stringMonths;
        }
        if (stringDays.length() == 1) {
            stringDays = "0" + stringDays;
        }
        dueDate = stringMonths + "/" + stringDays + "/" + stringYears;
        LocalDate localDueDate = LocalDate.parse(stringYears+"-"+stringMonths+"-"+stringDays);//checks if date has already passed
        if (localDueDate.isBefore(LocalDate.now())) {
            return "Invalid";
        }
        return dueDate;
    }

}