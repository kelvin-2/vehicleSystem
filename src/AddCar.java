import javafx.beans.Observable;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AddCar extends Stage {

    public AddCar(ObservableList<Vehicle> car){

        this.setScene(createScene(car));


    }
    public Scene createScene(ObservableList<Vehicle> car){
        VBox root =new VBox(10);
        root.setPadding(new Insets(20));
        Label lbl=new Label("Car Name:");
        TextField txtTitle=new TextField();
        Label lblRegistration=new Label("Registration Number");
        TextField txtRegistration=new TextField();

        CheckBox chkAvailable = new CheckBox("Available");
        Slider sldDays= new Slider(1,30,1);


        ///binig here



        HBox buttons= new HBox();
        Button btnSave=new Button("Save");

        btnSave.setOnAction(e->{

            try{
                if(txtTitle.getText().isBlank()){
                    throw new InvalidCarException("Car not found");
                }
                else{
                    //bassically adding to the list

                    Car v = new Car("ke",txtTitle.getText(),txtRegistration.getText(),chkAvailable.isSelected(),5,true);
                    car.add(v);
                    this.close();

                }
            } catch (InvalidCarException ex) {
              Alert alert= new Alert(Alert.AlertType.ERROR);
              alert.setTitle("Invalide Name");
              alert.setHeaderText(null);
              alert.setContentText(ex.getMessage());
              alert.showAndWait();
            }

        });
        buttons.getChildren().addAll(btnSave);
        root.getChildren().addAll(lbl,txtTitle,lblRegistration,txtRegistration,chkAvailable,sldDays,buttons);




        return new Scene(root,400,400);




    }
}
