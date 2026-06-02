package main.java.com.tasktrack;

import javafx.application.Platform;
import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Slider;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class TaskTrackController {
    private final TableView<main.java.com.tasktrack.Task> tableView;
    private final ListView<String> pendingList;
    private final Label totalLabel;
    private final Label completedLabel;
    private final Label pendingLabel;
    private final ObservableList<main.java.com.tasktrack.Task> tasks;

    public TaskTrackController(TableView<main.java.com.tasktrack.Task> tableView, ListView<String> pendingList,
                               Label totalLabel, Label completedLabel, Label pendingLabel,
                               ObservableList<main.java.com.tasktrack.Task> tasks) {
        this.tableView = tableView;
        this.pendingList = pendingList;
        this.totalLabel = totalLabel;
        this.completedLabel = completedLabel;
        this.pendingLabel = pendingLabel;
        this.tasks = tasks;
        
        initialize();
    }

    private void initialize() {
        setupTableView();
        setupBindings();
        refreshPendingList();
    }

    private void setupTableView() {
        tableView.setEditable(true);

        TableColumn<main.java.com.tasktrack.Task, String> idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<main.java.com.tasktrack.Task, String> titleColumn = new TableColumn<>("Title");
        titleColumn.setCellValueFactory(new PropertyValueFactory<>("title"));
        titleColumn.setCellFactory(TextFieldTableCell.forTableColumn());
        titleColumn.setOnEditCommit(event -> {
            main.java.com.tasktrack.Task task = event.getRowValue();
            task.setTitle(event.getNewValue());
            refreshPendingList(); // Refresh list if title changed
        });

        TableColumn<main.java.com.tasktrack.Task, Integer> priorityColumn = new TableColumn<>("Priority");
        priorityColumn.setCellValueFactory(new PropertyValueFactory<>("priority"));

        TableColumn<main.java.com.tasktrack.Task, Boolean> doneColumn = new TableColumn<>("Done");
        doneColumn.setCellValueFactory(new PropertyValueFactory<>("completed"));

        tableView.getColumns().addAll(idColumn, titleColumn, priorityColumn, doneColumn);
        tableView.setItems(tasks);
    }

    private void setupBindings() {
        totalLabel.textProperty().bind(Bindings.size(tasks).asString());

        completedLabel.textProperty().bind(Bindings.createStringBinding(() ->
            String.valueOf(tasks.stream().filter(main.java.com.tasktrack.Task::isCompleted).count()), tasks));

        pendingLabel.textProperty().bind(Bindings.createStringBinding(() ->
            String.valueOf(tasks.stream().filter(t -> !t.isCompleted()).count()), tasks));

        // Listen for changes in the list itself (add/remove)
        tasks.addListener((javafx.collections.ListChangeListener<main.java.com.tasktrack.Task>) c -> {
            while (c.next()) {
                if (c.wasAdded()) {
                    c.getAddedSubList().forEach(this::addTaskListeners);
                }
            }
            refreshPendingList();
        });

        // Add listeners to initial tasks
        for (main.java.com.tasktrack.Task task : tasks) {
            addTaskListeners(task);
        }
    }

    private void addTaskListeners(main.java.com.tasktrack.Task task) {
        task.completedProperty().addListener((obs, oldVal, newVal) -> {
            refreshPendingList();
            updateStatistics();
        });
        task.titleProperty().addListener((obs, oldVal, newVal) -> refreshPendingList());
    }

    private void updateStatistics() {
        completedLabel.textProperty().unbind();
        completedLabel.textProperty().bind(Bindings.createStringBinding(() ->
                String.valueOf(tasks.stream().filter(main.java.com.tasktrack.Task::isCompleted).count()), tasks));
        
        pendingLabel.textProperty().unbind();
        pendingLabel.textProperty().bind(Bindings.createStringBinding(() ->
                String.valueOf(tasks.stream().filter(t -> !t.isCompleted()).count()), tasks));
    }

    public void refreshPendingList() {
        pendingList.getItems().clear();
        for (main.java.com.tasktrack.Task task : tasks) {
            if (!task.completedProperty().get()) {
                pendingList.getItems().add(task.titleProperty().get());
            }
        }
    }

    public void handleAddNewTask() {
        Stage stage = new Stage();
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setTitle("Add New Task");

        VBox root = new VBox(10);
        root.setPadding(new Insets(20));

        TextField titleField = new TextField();
        titleField.setPromptText("Title");

        Slider prioritySlider = new Slider(1, 5, 3);
        prioritySlider.setShowTickLabels(true);
        prioritySlider.setShowTickMarks(true);
        prioritySlider.setMajorTickUnit(1);
        prioritySlider.setMinorTickCount(0);
        prioritySlider.setSnapToTicks(true);

        TextField descField = new TextField();
        descField.setPromptText("Description");

        Button saveBtn = new Button("Save");
        saveBtn.setOnAction(e -> {
            if (titleField.getText().trim().isEmpty()) {
                return;
            }
            String id = "T" + (tasks.size() + 1);
            main.java.com.tasktrack.Task newTask = new main.java.com.tasktrack.Task(id, titleField.getText(), (int) prioritySlider.getValue(), descField.getText(), false);
            addTaskListeners(newTask);
            tasks.add(newTask);
            refreshPendingList();
            stage.close();
        });

        Button cancelBtn = new Button("Cancel");
        cancelBtn.setOnAction(e -> stage.close());

        HBox buttons = new HBox(10, saveBtn, cancelBtn);
        root.getChildren().addAll(new Label("Title:"), titleField, new Label("Priority:"), prioritySlider, new Label("Description:"), descField, buttons);

        Scene scene = new Scene(root, 300, 300);
        stage.setScene(scene);
        stage.show();
    }

    public void handleToggleSelected() {
        main.java.com.tasktrack.Task selected = tableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.toggleCompleted();
            refreshPendingList();
        }
    }

    public void handleExit() {
        Platform.exit();
    }
}
