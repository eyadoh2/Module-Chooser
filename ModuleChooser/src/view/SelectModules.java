package view;

import java.util.ArrayList;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import model.Course;
import model.Module;

public class SelectModules extends VBox{
	//fields
	private ListView<Module> listView1,listView2, listView3, listView4 ;
	private ObservableList<Module> block1, block2, block3, block34;
	private Button addBtn, removeBtn, resetBtn, submitBtn;
	private TextField credits;
	
	//constructor
	public SelectModules() {
		this.setPadding(new Insets(20));
		this.setSpacing(20);	

		//first box for block1
		VBox v1 = new VBox();
		
		Label b1 = new Label("Selected Block 1 modules");
		block1 = FXCollections.observableArrayList();
		listView1 = new ListView<>(block1);
		listView1.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
		listView1.setPrefSize(320, 170);
		
		v1.getChildren().addAll(b1, listView1);
		
		//unselected box
		VBox v3 = new VBox();

		Label b3 = new Label("Unselected Block 3/4 modules");
		block3 = FXCollections.observableArrayList();
		listView3 = new ListView<>(block3);
		listView3.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
		listView3.setPrefSize(320, 170);
		
		HBox hb = new HBox();
		Label button = new Label("Block 3/4");
		addBtn = new Button("Add");
		removeBtn = new Button("Remove");
		hb.setSpacing(15);
		addBtn.setPrefSize(80, 30);
		removeBtn.setPrefSize(80,  30);
		
		hb.setAlignment(Pos.CENTER);
		
		VBox b = new VBox(10);
		b.setSpacing(10);
		
		hb.getChildren().addAll(button, addBtn, removeBtn);
		b.getChildren().addAll(listView3, hb);

		v3.getChildren().addAll(b3, b);
		
		//block2 box
		VBox v2 = new VBox();

		Label b2 = new Label("Selected Block 2 modules");
		block2 = FXCollections.observableArrayList();
		listView2 = new ListView<>(block2);
		listView2.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
		listView2.setPrefSize(320, 170);
		
		v2.getChildren().addAll(b2, listView2);
		
		//selected box
		VBox v4 = new VBox();

		Label b4 = new Label("Selected Block 3/4 modules");
		block34 = FXCollections.observableArrayList();
		listView4 = new ListView<>(block34);
		listView4.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
		listView4.setPrefSize(320, 170);
		
		v4.getChildren().addAll(b4, listView4);
		
		//credits box
		HBox cb = new HBox();
		
		Label cr = new Label("Current credits:");
		credits = new TextField("0");
		credits.setEditable(false);
		credits.setAlignment(Pos.CENTER_LEFT);
		credits.setPrefSize(60, 10);
		cb.setSpacing(15);
		
		cb.setAlignment(Pos.CENTER);
		
		cb.getChildren().addAll(cr, credits);
		
		//the last buttons
		HBox last = new HBox();
		
		resetBtn = new Button("Reset");
		submitBtn = new Button("Submit");
		last.setSpacing(30);
		resetBtn.setPrefSize(80, 30);
		submitBtn.setPrefSize(80,  30);
		
		last.setAlignment(Pos.CENTER);

		last.getChildren().addAll(resetBtn, submitBtn);
		
		//combination
		HBox hbox = new HBox(15);
		hbox.getChildren().addAll(v1, v3);
		HBox hboox = new HBox(15);
		hboox.getChildren().addAll(v2, v4);
		
		//Vgrow and Hgrow
		VBox.setVgrow(listView1, Priority.ALWAYS);
		VBox.setVgrow(listView3, Priority.ALWAYS);
		VBox.setVgrow(listView2, Priority.ALWAYS);
		VBox.setVgrow(listView4, Priority.ALWAYS);
		VBox.setVgrow(b, Priority.ALWAYS);
		VBox.setVgrow(hbox, Priority.ALWAYS);
		VBox.setVgrow(hboox, Priority.ALWAYS);

		HBox.setHgrow(v1, Priority.ALWAYS);
		HBox.setHgrow(v3, Priority.ALWAYS);
		HBox.setHgrow(v2, Priority.ALWAYS);
		HBox.setHgrow(v4, Priority.ALWAYS);

		this.getChildren().addAll(hbox, hboox, cb, last);
	}	
	
	//methods
	public void addModule1(Module coursesBlock1) {
			block1.add(coursesBlock1);
	}
	public void addModule2(Module coursesBlock2) {
		block2.add(coursesBlock2);
	}
	public void addModule3(Module coursesBlock3) {
		block3.add(coursesBlock3);
	}
	public void addModule4(Module coursesBlock4) {
		block34.add(coursesBlock4);
	}
	
	public Module getSelectedItem1(){
		return listView1.getSelectionModel().getSelectedItem();
	}
	public Module getSelectedItem2(){
		return listView2.getSelectionModel().getSelectedItem();
	}
	public Module getSelectedItem3(){
		return listView3.getSelectionModel().getSelectedItem();
	}
	public Module getSelectedItem4(){
		return listView4.getSelectionModel().getSelectedItem();
	}
	
	public ObservableList<Module> getSelectedItems1(){
		return listView1.getSelectionModel().getSelectedItems();
	}
	public ObservableList<Module> getSelectedItems2(){
		return listView2.getSelectionModel().getSelectedItems();
	}
	public ObservableList<Module> getSelectedItems3(){
		return listView3.getSelectionModel().getSelectedItems();
	}
	public ObservableList<Module> getSelectedItems4(){
		return listView4.getSelectionModel().getSelectedItems();
	}
	
	public ObservableList<Module> getBlock1(){
		return block1;
	}
	public ObservableList<Module> getBlock2(){
		return block2;
	}
	public ObservableList<Module> getBlock3(){
		return block3;
	}
	public ObservableList<Module> getBlock34(){
		return block34;
	}
	
	public TextField getCreditsField() {
		return credits;
	}
	
	public void clearAllModules() {
		block1.clear();
		block2.clear();
		block3.clear();
		block34.clear();
	}
	
	public void removeSelectedModule() {
		int index = listView4.getSelectionModel().getSelectedIndex();
		
		if (index != -1) {
			block3.addAll(this.getSelectedItems4());
			block34.removeAll(this.getSelectedItems4());
		} else {
			Alert alert = new Alert(AlertType.ERROR);
			alert.setTitle("Error");
			alert.setHeaderText("Selection Error");
			alert.setContentText("Please select an item to remove from the selected block");
			alert.showAndWait();
		}
		listView4.getSelectionModel().clearSelection();
	}
	
	public void addSelectedModule() {
		int index = listView3.getSelectionModel().getSelectedIndex();
		
		if (index !=-1) {
			block34.addAll(this.getSelectedItems3());
			block3.removeAll(this.getSelectedItems3());
		} else {
				Alert alert = new Alert(AlertType.ERROR);
				alert.setTitle("Error");
				alert.setHeaderText("Selection Error");
				alert.setContentText("Please select an item to add from the unselected Block");
				alert.showAndWait();
			}
		listView3.getSelectionModel().clearSelection();
	}
	
	public void SelectedAndUnselectedModules(Course selectedCourse) {
		clearAllModules();
		
		for (Module m: selectedCourse.getAllModulesOnCourse()) {
			switch(m.getRunPlan()) {
			case BLOCK_1: addModule1(m);
			break;
			case BLOCK_2: addModule2(m);
			break;
			case BLOCK_3_4: {
				if (m.isMandatory()) {
					addModule4(m);
				}else { 
					addModule3(m);
				}
				break;
				}
			}
		}
	}
	
	public void resetModule(Course selectedCourse) {
		SelectedAndUnselectedModules(selectedCourse);
	}
	public void addCourseModule(EventHandler<ActionEvent> handler) {
		addBtn.setOnAction(handler);
	}
	public void removeCourseModule(EventHandler<ActionEvent> handler) {
		removeBtn.setOnAction(handler);
	}
	public void resetCourseModule(EventHandler<ActionEvent> handler) {
		resetBtn.setOnAction(handler);
	}
	public void submitCourseModule(EventHandler<ActionEvent> handler) {
		submitBtn.setOnAction(handler);
	}
}
