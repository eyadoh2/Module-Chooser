package view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TextArea;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import model.Course;
import model.Module;
import model.Name;
import model.StudentProfile;

public class OverviewSelection extends VBox{
	//fields
	private TextArea first, second, last;
	private Button saveBtn;
	
	//constructor
	public OverviewSelection() {
		this.setPadding(new Insets(20));
		this.setSpacing(30);
		this.setPrefSize(320, 170);
		
		//first box
		first = new TextArea("Profile will appear here");
		first.setPrefHeight(100);
		first.setEditable(false);

		//second box
		second = new TextArea("Selected modules will appear here");
		second.setPrefHeight(300);
		second.setEditable(false);

		//third box
		last = new TextArea("Reserved modules will appear here");
		last.setPrefHeight(300);
		last.setEditable(false);

		//combine both boxes
		second.setPrefWidth(200);
		last.setPrefWidth(200);
		
		HBox h1 = new HBox(15);
		h1.getChildren().addAll(second, last);
		
		//button
		VBox v1 = new VBox();
		saveBtn = new Button("Save Overview");
		saveBtn.setPrefSize(120, 30);
		v1.setAlignment(Pos.CENTER);
		v1.getChildren().add(saveBtn);
		
		// Vgrow and Hgrow
		VBox.setVgrow(first, Priority.ALWAYS);
		VBox.setVgrow(h1, Priority.ALWAYS);
		
		HBox.setHgrow(first, Priority.ALWAYS);
		HBox.setHgrow(second, Priority.ALWAYS);
		HBox.setHgrow(last, Priority.ALWAYS);

		this.getChildren().addAll(first, h1, v1);
	}

	//methods
	public void setFirstBox(String firstBox) {
		first.setText(firstBox);
	}
	public void setSecondBox(String secondBox) {
		second.setText(secondBox);
	}
	public void setLastBox(String lastBox) {
		last.setText(lastBox);
	}
	
	public TextArea getFirst() {
		return first;
	}
	public TextArea getSecond() {
		return second;
	}
	public TextArea getLast() {
		return last;
	}
	
	public String actualToString(StudentProfile model, CreateStudentProfilePane cspp, ReserveModules rm, SelectModules sm) {
		 setFirstBox("Name: " + model.getStudentName().getFirstName() + " " + cspp.getStudentName().getFamilyName() + "\n"
				 +"PNo: " + model.getStudentPnumber() + "\n"
				 +"Email: " + model.getStudentEmail() + "\n"
				 +"Date: " + model.getSubmissionDate() + "\n"
				 +"Course: " + model.getStudentCourse().getCourseName() + "\n"
				 );
		 
		 String selectedModules = "==============\n" + "Selected modules: " + "\n" + "==============" +"\n";
		 
		 for (Module a: sm.getBlock1()) {
				selectedModules = selectedModules + ( "Module Code: " + a.getModuleCode() +", Module name: " + a.getModuleName() + "\n"
				+ "Credits: " + a.getModuleCredits() + ", Mandatory on your Course? " + a.isMandatory() + ", Block: " + a.getRunPlan() + "\n");
			}
		 for (Module b: sm.getBlock2()) {
				selectedModules = selectedModules + ( "\n"
					+ "Module Code: " + b.getModuleCode() +", Module name: " + b.getModuleName() + "\n"
					+ "Credits: " + b.getModuleCredits() + ", Mandatory on your Course? " + b.isMandatory() + ", Block: " + b.getRunPlan() + "\n");
				}	
			for (Module c: sm.getBlock34()) {
				selectedModules = selectedModules + ("\n"
					+ "Module Code: " + c.getModuleCode() +", Module name: " + c.getModuleName() + "\n"
					+ "Credits: " + c.getModuleCredits() + ", Mandatory on your Course? " + c.isMandatory() + ", Block: " + c.getRunPlan() +"\n");
				}
			setSecondBox(selectedModules);
			
			String reservedModules = "==============\n" + "Reserved modules: " + "\n" + "==============";
			
			for(Module d: rm.getReserved()) {
				reservedModules = reservedModules + ("\n" +
			"Module Code: " + d.getModuleCode() +", Module name: " + d.getModuleName() + "\n" +
			"Credits: " + d.getModuleCredits() + ", Block: " + d.getRunPlan() + "\n");	
			}	
			setLastBox(reservedModules);
		return getFirst().getText() + getSecond().getText() + getLast().getText();
	}

	public void saveOverview(EventHandler<ActionEvent> handler) {
		saveBtn.setOnAction(handler);
	}
}
