import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.*;

public class Main extends Application {

    private TextField nameField;
    private TextField rollField;
    private TextField mark1Field;
    private TextField mark2Field;
    private TextField mark3Field;
    private TextField searchField;

    private TableView<Student> table;
    private ObservableList<Student> students;

    private final String FILE_NAME = "exam_results.csv";

    @Override
    public void start(Stage stage) {

        students = FXCollections.observableArrayList();

        Label title = new Label("EXAM RESULT MANAGEMENT SYSTEM");
        title.setStyle("-fx-font-size: 30px;-fx-font-weight: bold;-fx-text-fill: #17365D;");

        Label subtitle = new Label("Student Academic Performance Management");
        subtitle.setStyle("-fx-font-size: 16px;-fx-text-fill: #555555;");

        nameField = new TextField();
        nameField.setPromptText("Enter student name");
        rollField = new TextField();
        rollField.setPromptText("Enter roll number");
        mark1Field = new TextField();
        mark1Field.setPromptText("Enter marks out of 100");
        mark2Field = new TextField();
        mark2Field.setPromptText("Enter marks out of 100");
        mark3Field = new TextField();
        mark3Field.setPromptText("Enter marks out of 100");

        GridPane form = new GridPane();
        form.setPadding(new Insets(20));
        form.setHgap(20);
        form.setVgap(18);
        form.add(new Label("Student Name:"), 0, 0);
        form.add(nameField, 1, 0);
        form.add(new Label("Roll Number:"), 2, 0);
        form.add(rollField, 3, 0);
        form.add(new Label("Subject 1 Marks:"), 0, 1);
        form.add(mark1Field, 1, 1);
        form.add(new Label("Subject 2 Marks:"), 2, 1);
        form.add(mark2Field, 3, 1);
        form.add(new Label("Subject 3 Marks:"), 0, 2);
        form.add(mark3Field, 1, 2);

        ColumnConstraints c1 = new ColumnConstraints();
        ColumnConstraints c2 = new ColumnConstraints();
        ColumnConstraints c3 = new ColumnConstraints();
        ColumnConstraints c4 = new ColumnConstraints();
        c1.setPercentWidth(15);
        c2.setPercentWidth(35);
        c3.setPercentWidth(15);
        c4.setPercentWidth(35);
        form.getColumnConstraints().addAll(c1, c2, c3, c4);

        nameField.setMaxWidth(Double.MAX_VALUE);
        rollField.setMaxWidth(Double.MAX_VALUE);
        mark1Field.setMaxWidth(Double.MAX_VALUE);
        mark2Field.setMaxWidth(Double.MAX_VALUE);
        mark3Field.setMaxWidth(Double.MAX_VALUE);

        table = new TableView<>();

        TableColumn<Student, String> nameColumn = new TableColumn<>("Student Name");
        nameColumn.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue().getName()));

        TableColumn<Student, String> rollColumn = new TableColumn<>("Roll Number");
        rollColumn.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue().getRoll()));

        TableColumn<Student, Integer> mark1Column = new TableColumn<>("Subject 1");
        mark1Column.setCellValueFactory(data -> new ReadOnlyObjectWrapper<>(data.getValue().getMark1()));

        TableColumn<Student, Integer> mark2Column = new TableColumn<>("Subject 2");
        mark2Column.setCellValueFactory(data -> new ReadOnlyObjectWrapper<>(data.getValue().getMark2()));

        TableColumn<Student, Integer> mark3Column = new TableColumn<>("Subject 3");
        mark3Column.setCellValueFactory(data -> new ReadOnlyObjectWrapper<>(data.getValue().getMark3()));

        TableColumn<Student, Integer> totalColumn = new TableColumn<>("Total");
        totalColumn.setCellValueFactory(data -> new ReadOnlyObjectWrapper<>(data.getValue().getTotal()));

        TableColumn<Student, String> percentageColumn = new TableColumn<>("Percentage");
        percentageColumn.setCellValueFactory(data ->
            new ReadOnlyStringWrapper(String.format("%.2f%%", data.getValue().getPercentage()))
        );

        TableColumn<Student, String> gradeColumn = new TableColumn<>("Grade");
        gradeColumn.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue().getGrade()));

        table.getColumns().addAll(nameColumn, rollColumn, mark1Column, mark2Column,
                                  mark3Column, totalColumn, percentageColumn, gradeColumn);
        table.setItems(students);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        table.setPrefHeight(450);
        table.setMinHeight(350);

        Button addButton = new Button("Add Student");
        Button deleteButton = new Button("Delete Student");
        Button clearButton = new Button("Clear Fields");
        Button searchButton = new Button("Search");
        Button showButton = new Button("Show All");

        addButton.setStyle("-fx-background-color: #198754;-fx-text-fill: white;-fx-font-size: 14px;-fx-padding: 10 22;");
        deleteButton.setStyle("-fx-background-color: #dc3545;-fx-text-fill: white;-fx-font-size: 14px;-fx-padding: 10 22;");
        clearButton.setStyle("-fx-background-color: #6c757d;-fx-text-fill: white;-fx-font-size: 14px;-fx-padding: 10 22;");
        searchButton.setStyle("-fx-background-color: #0d6efd;-fx-text-fill: white;-fx-font-size: 14px;-fx-padding: 10 22;");
        showButton.setStyle("-fx-background-color: #17365D;-fx-text-fill: white;-fx-font-size: 14px;-fx-padding: 10 22;");

        addButton.setOnAction(e -> addStudent());
        deleteButton.setOnAction(e -> deleteStudent());
        clearButton.setOnAction(e -> clearFields());
        searchButton.setOnAction(e -> searchStudent());
        showButton.setOnAction(e -> {
            table.setItems(students);
            searchField.clear();
        });

        searchField = new TextField();
        searchField.setPromptText("Search by student name or roll number");
        searchField.setPrefWidth(350);
        searchField.setPrefHeight(40);

        HBox buttons = new HBox(15, addButton, deleteButton, clearButton);
        buttons.setAlignment(Pos.CENTER_LEFT);

        HBox searchBox = new HBox(15, searchField, searchButton, showButton);
        searchBox.setAlignment(Pos.CENTER_LEFT);

        Label formTitle = new Label("STUDENT DETAILS");
        formTitle.setStyle("-fx-font-size: 19px;-fx-font-weight: bold;-fx-text-fill: #17365D;");
        Label tableTitle = new Label("STUDENT EXAM RESULTS");
        tableTitle.setStyle("-fx-font-size: 19px;-fx-font-weight: bold;-fx-text-fill: #17365D;");

        VBox root = new VBox(20);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #F4F7FB;");
        root.getChildren().addAll(title, subtitle, new Separator(), formTitle, form, buttons,
                                  new Separator(), tableTitle, searchBox, table);
        VBox.setVgrow(table, Priority.ALWAYS);

        loadFromFile();

        Scene scene = new Scene(root, 1400, 900);
        stage.setTitle("Exam Result Management System");
        stage.setScene(scene);
        stage.setMinWidth(1100);
        stage.setMinHeight(750);
        stage.setMaximized(true);
        stage.show();
    }

    private void addStudent() {
        try {
            String name = nameField.getText().trim();
            String roll = rollField.getText().trim();

            if (name.isEmpty() || roll.isEmpty()) {
                showAlert("Please enter student name and roll number.");
                return;
            }
            if (name.contains("|") || roll.contains("|") || name.contains("\n") || roll.contains("\n")) {
                showAlert("Name and roll number cannot contain | or new lines.");
                return;
            }

            int m1 = Integer.parseInt(mark1Field.getText().trim());
            int m2 = Integer.parseInt(mark2Field.getText().trim());
            int m3 = Integer.parseInt(mark3Field.getText().trim());

            if (m1 < 0 || m1 > 100 || m2 < 0 || m2 > 100 || m3 < 0 || m3 > 100) {
                showAlert("Marks must be between 0 and 100.");
                return;
            }

            for (Student s : students) {
                if (s.getRoll().equalsIgnoreCase(roll)) {
                    showAlert("Roll number already exists.");
                    return;
                }
            }

            students.add(new Student(name, roll, m1, m2, m3));
            saveToFile();
            clearFields();
            showAlert("Student added successfully!");
        } catch (NumberFormatException e) {
            showAlert("Please enter valid numeric marks.");
        }
    }

    private void deleteStudent() {
        Student selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Please select a student to delete.");
            return;
        }
        students.remove(selected);
        saveToFile();
        showAlert("Student deleted successfully!");
    }

    private void searchStudent() {
        String search = searchField.getText().trim().toLowerCase();
        if (search.isEmpty()) {
            showAlert("Please enter a name or roll number.");
            return;
        }

        ObservableList<Student> results = FXCollections.observableArrayList();
        for (Student s : students) {
            if (s.getName().toLowerCase().contains(search) ||
                s.getRoll().toLowerCase().contains(search)) {
                results.add(s);
            }
        }
        table.setItems(results);
        if (results.isEmpty()) {
            showAlert("No student found.");
        }
    }

    private void clearFields() {
        nameField.clear();
        rollField.clear();
        mark1Field.clear();
        mark2Field.clear();
        mark3Field.clear();
    }

    // Save records in CSV format
    private void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            writer.write("Student Name,Roll Number,Subject 1,Subject 2,Subject 3");
            writer.newLine();

            for (Student s : students) {
                writer.write(escapeCsv(s.getName()) + "," +
                    escapeCsv(s.getRoll()) + "," +
                    s.getMark1() + "," + s.getMark2() + "," + s.getMark3());
                writer.newLine();
            }
        } catch (IOException e) {
            showAlert("Error saving CSV records.");
        }
    }

    // Load records from CSV file
    private void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            boolean firstLine = true;

            while ((line = reader.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    if (line.equalsIgnoreCase(
                        "Student Name,Roll Number,Subject 1,Subject 2,Subject 3")) {
                        continue;
                    }
                }

                try {
                    String[] data = parseCsvLine(line);
                    if (data.length != 5) continue;

                    String name = data[0].trim();
                    String roll = data[1].trim();
                    int m1 = Integer.parseInt(data[2].trim());
                    int m2 = Integer.parseInt(data[3].trim());
                    int m3 = Integer.parseInt(data[4].trim());

                    if (name.isEmpty() || roll.isEmpty() ||
                        m1 < 0 || m1 > 100 || m2 < 0 || m2 > 100 ||
                        m3 < 0 || m3 > 100) continue;

                    boolean duplicate = false;
                    for (Student s : students) {
                        if (s.getRoll().equalsIgnoreCase(roll)) {
                            duplicate = true;
                            break;
                        }
                    }
                    if (!duplicate) students.add(new Student(name, roll, m1, m2, m3));
                } catch (RuntimeException e) {
                    // Ignore malformed CSV rows.
                }
            }
        } catch (IOException e) {
            showAlert("Error loading CSV records.");
        }
    }

    // Quote CSV values containing commas, quotes or line breaks.
    private String escapeCsv(String value) {
        if (value.contains(",") || value.contains("\"") ||
            value.contains("\n") || value.contains("\r")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }

    // Parse CSV values, including quoted fields and escaped quotation marks.
    private String[] parseCsvLine(String line) {
        java.util.List<String> values = new java.util.ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);
            if (ch == '"') {
                if (inQuotes && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    current.append('"');
                    i++;
                } else {
                    inQuotes = !inQuotes;
                }
            } else if (ch == ',' && !inQuotes) {
                values.add(current.toString());
                current.setLength(0);
            } else {
                current.append(ch);
            }
        }

        if (inQuotes) throw new IllegalArgumentException("Invalid CSV row");
        values.add(current.toString());
        return values.toArray(new String[0]);
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Exam Result Management System");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

class Student {
    private String name;
    private String roll;
    private int mark1;
    private int mark2;
    private int mark3;

    public Student(String name, String roll, int mark1, int mark2, int mark3) {
        this.name = name;
        this.roll = roll;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }

    public String getName() { return name; }
    public String getRoll() { return roll; }
    public int getMark1() { return mark1; }
    public int getMark2() { return mark2; }
    public int getMark3() { return mark3; }
    public int getTotal() { return mark1 + mark2 + mark3; }
    public double getPercentage() { return getTotal() / 3.0; }

    public String getGrade() {
        double percentage = getPercentage();
        if (mark1 < 35 || mark2 < 35 || mark3 < 35) return "F";
        if (percentage >= 90) return "A+";
        else if (percentage >= 80) return "A";
        else if (percentage >= 70) return "B";
        else if (percentage >= 60) return "C";
        else if (percentage >= 50) return "D";
        else return "E";
    }
}
