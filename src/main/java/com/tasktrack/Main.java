package main.java.com.tasktrack;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.SeparatorMenuItem;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("TaskTrack");

        // UI Components
        MenuBar menuBar = new MenuBar();
        Menu taskMenu = new Menu("Task");
        MenuItem addTaskItem = new MenuItem("Add New Task");
        MenuItem toggleItem = new MenuItem("Toggle Selected");
        MenuItem exitItem = new MenuItem("Exit");
        taskMenu.getItems().addAll(addTaskItem, toggleItem, new SeparatorMenuItem(), exitItem);
        menuBar.getMenus().add(taskMenu);

        ListView<String> pendingList = new ListView<>();
        TableView<main.java.com.tasktrack.Task> tableView = new TableView<>();

        Label totalLabel = new Label("0");
        Label completedLabel = new Label("0");
        Label pendingLabel = new Label("0");

        VBox rightBox = new VBox(10);
        rightBox.getChildren().addAll(
                new Label("Total Tasks"), totalLabel,
                new Label("Completed Tasks"), completedLabel,
                new Label("Pending Tasks"), pendingLabel
        );

        // Layout
        BorderPane root = new BorderPane();
        root.setTop(menuBar);
        root.setLeft(pendingList);
        root.setCenter(tableView);
        root.setRight(rightBox);

        // Data
        ObservableList<main.java.com.tasktrack.Task> tasks = FXCollections.observableArrayList();
        populateDummyData(tasks);

        // Controller
        main.java.com.tasktrack.TaskTrackController controller = new main.java.com.tasktrack.TaskTrackController(
                tableView, pendingList, totalLabel, completedLabel, pendingLabel, tasks
        );

        // Event Handlers
        addTaskItem.setOnAction(e -> controller.handleAddNewTask());
        toggleItem.setOnAction(e -> controller.handleToggleSelected());
        exitItem.setOnAction(e -> controller.handleExit());

        // Scene
        Scene scene = new Scene(root, 900, 600);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void populateDummyData(ObservableList<main.java.com.tasktrack.Task> tasks) {
        tasks.addAll(
                new main.java.com.tasktrack.Task("T1", "Buy Groceries", 2, "Milk, Bread, Eggs", false),
                new main.java.com.tasktrack.Task("T2", "Finish Homework", 5, "Math and Science", true),
                new main.java.com.tasktrack.Task("T3", "Call Mom", 3, "Weekly check-in", false)
        );
    }

    public static void main(String[] args) {
        launch(args);
    }
}
