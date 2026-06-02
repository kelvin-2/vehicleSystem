import javafx.beans.Observable;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.*;

public class VehicleController {
    private ObservableList<Vehicle> vehicleList = FXCollections.observableArrayList();
    MenuItem addCar;
    MenuItem isAvalable;
    ListView<Vehicle> listView;
    Label lblSummary;

    public VehicleController(MenuItem add, MenuItem isAvalable,Scene scene ) {
        this.addCar=add;
        this.isAvalable=isAvalable;
        
        // Initialize the vehicle reader and load data from resources/vehicles.txt
        GetVehicles reader = new GetVehicles();
        vehicleList.addAll(reader.readVehicles());
        
        // If the file was empty or missing, load fallback dummy data for testing
        if (vehicleList.isEmpty()) {
            DummyData();
        }
        
        connectToUI(scene);
    }

    public void DummyData(){
        // Sample data
        vehicleList.add(new Car("C001", "Toyota Camry", "REG123", true, 3, false));
        vehicleList.add(new DeliveryVan("V001", "Ford Transit", "REG456", true, 5));
    }
    public void connectToUI(Scene scene){
        listView=(ListView<Vehicle>) scene.lookup("#listview");
        lblSummary=(Label)scene.lookup("#details");

        // Bind the list to the UI control
        listView.setItems(vehicleList); 

        // Define how each vehicle should be displayed in the ListView
        listView.setCellFactory(lv-> new ListCell<Vehicle>(){
            @Override
            protected  void updateItem(Vehicle v,boolean empty){
                super.updateItem(v,empty);

                if(empty || v == null){ 
                    setText(null);
                }else{
                    // Display only the vehicle name in the list itself
                    setText(v.getVehicleName()); 
                }
            }
        });

        // Bind the summary label to display the toString() of the currently selected vehicle.
        // This automatically updates the label whenever the selection changes.
        lblSummary.textProperty().bind(listView.getSelectionModel().selectedItemProperty().asString());

        // Lookup the "Add" button from the UI by its ID and set its click action.
        // This triggers the AddCar dialog.
        Button btnAdd = (Button) scene.lookup("#btnAddCar");
        if (btnAdd != null) {
            btnAdd.setOnAction(e -> {
                AddCar car = new AddCar(vehicleList);
                car.showAndWait();
            });
        }

        addCar.setOnAction(e->{
            AddCar car= new AddCar(vehicleList);
            car.showAndWait();
        });
    }

}
