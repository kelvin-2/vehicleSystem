import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class VehicleBooking extends Application {


    MenuItem addCar;
    MenuItem isAvalable;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("vehicle Management");
        Scene scene= createScene();
        VehicleController vc=new VehicleController(addCar,isAvalable,scene);
        primaryStage.setScene(scene);
        primaryStage.show();

    }
    public Scene createScene(){
        // Create the top menu buttons
        MenuButton menuBar= new MenuButton("Menu");
        addCar=new MenuItem("Add Car");
        isAvalable=new MenuItem("Is Available");
        menuBar.getItems().addAll(addCar,isAvalable);

        VBox root= new VBox();
        root.setSpacing(20);
        root.setPadding(new Insets(20));

        // Details label where vehicle info is displayed (id: details)
        Label lblDetail=new Label(" ");
        lblDetail.setId("details");

        // Main vehicle list (id: listview)
        ListView<Vehicle> listview=new ListView<>();
        listview.setId("listview");

        HBox buttons =new HBox(10);
        buttons.setPadding(new Insets(20));
        buttons.setSpacing(20);

        TextField txtAddCar=new TextField("add car");
        txtAddCar.setId("txtAddVehicle");

        // Quick add button (id: btnAddCar)
        Button btnAddCar =new Button("Add");
        btnAddCar.setId("btnAddCar");
        buttons.getChildren().addAll(txtAddCar,btnAddCar);

        root.getChildren().addAll(menuBar,lblDetail,listview,buttons);
        return new Scene(root,500,500);

    }
}
