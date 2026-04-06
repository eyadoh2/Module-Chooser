package view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import model.Course;
import model.Module;


public class ReserveModules extends VBox{
	//fields
	private ListView<Module> uns, res;
	private ObservableList<Module> unselected, reserved;
	private Button addBtn, removeBtn, confirmBtn;

	//constructor
	public ReserveModules() {
		this.setPadding(new Insets(20));	
		this.setSpacing(30);

		//first box
		VBox v1 = new VBox();
		
		Label b1 = new Label("Unselected Block 3/4 Modules");
		unselected = FXCollections.observableArrayList();
		uns = new ListView<>(unselected);
		uns.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
		
		v1.getChildren().addAll(b1, uns);

		//second Box
		VBox v2 = new VBox();
		
		Label b2 = new Label("Reserved Block 3/4 Modules");
		reserved = FXCollections.observableArrayList();
		res = new ListView<>(reserved);
		res.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
		
		v2.getChildren().addAll(b2, res);

		
		//last line
		HBox h1 = new HBox();
		
		Label b3 = new Label("Reserve one optional module");
		addBtn = new Button("Add");
		removeBtn = new Button("Remove");
		confirmBtn = new Button("Confirm");
		
		addBtn.setPrefSize(80, 30);
		removeBtn.setPrefSize(80, 30);
		confirmBtn.setPrefSize(80, 30);
		h1.setSpacing(15);
		h1.setAlignment(Pos.CENTER);
		h1.getChildren().addAll(b3, addBtn, removeBtn, confirmBtn);
		
		//combination
		HBox combine = new HBox(15);
		combine.getChildren().addAll(v1, v2);
		
		//Vgrow and Hgrow
		VBox.setVgrow(uns, Priority.ALWAYS);
		VBox.setVgrow(res, Priority.ALWAYS);
		VBox.setVgrow(combine, Priority.ALWAYS);

		HBox.setHgrow(v1, Priority.ALWAYS);
		HBox.setHgrow(v2, Priority.ALWAYS);

		this.getChildren().addAll(combine, h1);

	}

	//methods
	public void addUnselected(Module unselectedModule) {
		unselected.add(unselectedModule);
	}
	
	public ObservableList<Module> getUnselected(){
		return unselected;
	}
	public ObservableList<Module> getReserved(){
		return reserved;
	}
	
	public Module getSelectedItem(){
		return uns.getSelectionModel().getSelectedItem();
	}
	public Module getSelectedItem2(){
		return res.getSelectionModel().getSelectedItem();
	}
	
	public ObservableList<Module> getSelectedItems(){
		return uns.getSelectionModel().getSelectedItems();
	}
	public ObservableList<Module> getSelectedItems2(){
		return res.getSelectionModel().getSelectedItems();
	}

	public void clearAllModules() {
		unselected.clear();
		reserved.clear();
	}
	
	public void removeSelectedModule() {
		int index = res.getSelectionModel().getSelectedIndex();
		
		if (index != -1) {
			unselected.addAll(this.getSelectedItems2());
			reserved.removeAll(this.getSelectedItems2());
		} else {
			Alert alert = new Alert(AlertType.ERROR);
			alert.setTitle("Error");
			alert.setHeaderText("Selection Error");
			alert.setContentText("Please select an item to remove from the reserved block");
			alert.showAndWait();
		}
		res.getSelectionModel().clearSelection();
	}
	
	public void addSelectedModule() {
		int index = uns.getSelectionModel().getSelectedIndex();
		
		if (index !=-1) {
			reserved.addAll(this.getSelectedItems());
			unselected.removeAll(this.getSelectedItems());
		} else {
				Alert alert = new Alert(AlertType.ERROR);
				alert.setTitle("Error");
				alert.setHeaderText("Selection Error");
				alert.setContentText("Please select an item to add from the unselected Block");
				alert.showAndWait();
			}
		uns.getSelectionModel().clearSelection();
	}
	
	public void addCourseModule(EventHandler<ActionEvent> handler) {
		addBtn.setOnAction(handler);
	}
	public void removeCourseModule(EventHandler<ActionEvent> handler) {
		removeBtn.setOnAction(handler);
	}
	public void confirmCourseModule(EventHandler<ActionEvent> handler) {
		confirmBtn.setOnAction(handler);
	}
	
}

