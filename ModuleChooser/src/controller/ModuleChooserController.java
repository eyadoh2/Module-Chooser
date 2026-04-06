package controller;

import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.File;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.util.Arrays;

import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.FileChooser;
import model.Block;
import model.Course;
import model.Module;
import model.StudentProfile;
import view.ModuleChooserRootPane;
import view.OverviewSelection;
import view.ReserveModules;
import view.SelectModules;
import view.CreateStudentProfilePane;
import view.ModuleChooserMenuBar;

public class ModuleChooserController {

	//fields to be used throughout class
	private StudentProfile model;
	private ModuleChooserRootPane view;
	private CreateStudentProfilePane cspp;
	private ModuleChooserMenuBar mstmb;
	private SelectModules sm;
	private ReserveModules rm;
	private OverviewSelection os;
	
	public ModuleChooserController(StudentProfile model, ModuleChooserRootPane view) {
		//initialise model and view fields
		this.model = model;
		this.view = view;
		
		//initialise view subcontainer fields
		cspp = view.getCreateStudentProfilePane();
		mstmb = view.getModuleSelectionToolMenuBar();
		sm = view.getSelectModules();
		rm = view.getReserveModules();
		os = view.getOverviewSelection();
		
		//add courses to combobox in create student profile pane using the generateAndGetCourses helper method below
		cspp.addCourseDataToComboBox(generateAndGetCourses());

		//attach event handlers to view using private helper method
		this.attachEventHandlers();
	}

	
	//helper method - used to attach event handlers
	private void attachEventHandlers() {
		//attach an event handler to the create student profile pane
		cspp.addCreateStudentProfileHandler(new CreateStudentProfileHandler());
		
		//attach an event handler to the menu bar that closes the application
		mstmb.addExitHandler(e -> System.exit(0));
		mstmb.addLoadHandler(new LoadMenuHandler());
		mstmb.addSaveHandler(new SaveMenuHandler());
		mstmb.addAboutHandler(e -> this.alertDialogBuilder(AlertType.INFORMATION, "Information Dialog", null, "Final year module Chooser app v2.0"));
		
		//attach button handlers
		sm.addCourseModule(e -> {	
			sm.addSelectedModule();
			credits();
		});
		
		sm.removeCourseModule(e -> {
			sm.removeSelectedModule();
			credits();
		});
		
		sm.resetCourseModule(e -> {
			sm.resetModule(model.getStudentCourse());
			credits();
		});
		
		sm.submitCourseModule(new SubmitSelectedModulesHandler());
		
		rm.addCourseModule(e-> rm.addSelectedModule());
		rm.removeCourseModule(e -> rm.removeSelectedModule());
		rm.confirmCourseModule(new ConfirmReservedModule());
		os.saveOverview(new SaveOverviewModuleHandler());
	}
	
	//event handler (currently empty), which can be used for creating a profile
	private class CreateStudentProfileHandler implements EventHandler<ActionEvent> {
		public void handle(ActionEvent e) {
			model.setStudentCourse(view.getCreateStudentProfilePane().getSelectedCourse());
			model.setStudentPnumber(view.getCreateStudentProfilePane().getStudentPnumber());
			model.setStudentName(view.getCreateStudentProfilePane().getStudentName());
			model.setStudentEmail(view.getCreateStudentProfilePane().getStudentEmail());
			model.setSubmissionDate(view.getCreateStudentProfilePane().getStudentDate());
			
			sm.clearAllModules();
			
			sm.SelectedAndUnselectedModules(model.getStudentCourse());
			
			if(cspp.getStudentPnumber().isEmpty() || cspp.getStudentName().getFirstName().isEmpty() || cspp.getStudentName().getFamilyName().isEmpty() ||
					cspp.getStudentEmail().isEmpty() || cspp.getStudentDate() == null) {
				alertDialogBuilder(AlertType.ERROR, "Error Dialog", null, "Need to input all the textFields");
			} else {
				credits();
				view.changeTab(1);
			}
			}
		}
	
	//helper method - generates modules and course data and returns courses within an array
	private Course[] generateAndGetCourses() {
		Module ctec3701 = new Module("CTEC3701", "Software Development: Methods & Standards", 30, true, Block.BLOCK_1);
		
		Module ctec3702 = new Module("CTEC3702", "Big Data and Machine Learning", 30, true, Block.BLOCK_2);
		Module ctec3703 = new Module("CTEC3703", "Mobile App Development and Big Data", 30, true, Block.BLOCK_2);

		Module ctec3451 = new Module("CTEC3451", "Development Project", 30, true, Block.BLOCK_3_4);

		Module ctec3704 = new Module("CTEC3704", "Functional Programming", 30, false, Block.BLOCK_3_4);
		Module ctec3705 = new Module("CTEC3705", "Advanced Web Development", 30, false, Block.BLOCK_3_4);

		Module imat3711 = new Module("IMAT3711", "Privacy and Data Protection", 30, false, Block.BLOCK_3_4);
		Module imat3722 = new Module("IMAT3722", "Fuzzy Logic and Inference Systems", 30, false, Block.BLOCK_3_4);

		Module ctec3706 = new Module("CTEC3706", "Embedded Systems and IoT", 30, false, Block.BLOCK_3_4);


		Course compSci = new Course("Computer Science");
		compSci.addModule(ctec3701);
		compSci.addModule(ctec3702);
		compSci.addModule(ctec3451);
		compSci.addModule(ctec3704);
		compSci.addModule(ctec3705);
		compSci.addModule(imat3711);
		compSci.addModule(imat3722);

		Course softEng = new Course("Software Engineering");
		softEng.addModule(ctec3701);
		softEng.addModule(ctec3703);
		softEng.addModule(ctec3451);
		softEng.addModule(ctec3704);
		softEng.addModule(ctec3705);
		softEng.addModule(ctec3706);

		Course[] courses = new Course[2];
		courses[0] = compSci;
		courses[1] = softEng;

		return courses;
	}

// for the credits box
	private void credits(){
		int credit = 0;
		for(Module a: sm.getBlock1()) {
			credit = credit + a.getModuleCredits();
		}
		for(Module b: sm.getBlock2()) {
			credit = credit + b.getModuleCredits();
		}
		for(Module c: sm.getBlock34()) {
			credit = credit + c.getModuleCredits();
		}
	
		sm.getCreditsField().setText(String.valueOf(credit));
	}
	
	private class SubmitSelectedModulesHandler implements EventHandler<ActionEvent> {
		public void handle(ActionEvent e) {
			model.clearSelectedModules();
			
			for(Module a: sm.getBlock1()) {
				model.addSelectedModule(a);
			}
			for(Module b: sm.getBlock2()) {
				model.addSelectedModule(b);
			}
			for(Module c: sm.getBlock34()) {
				model.addSelectedModule(c);
			}
			
			rm.clearAllModules();			
			
			for(Module m: sm.getBlock3()) {
				rm.addUnselected(m);
			}
			
			int credit = Integer.parseInt(sm.getCreditsField().getText());
			if(credit < 120) {
				alertDialogBuilder(AlertType.ERROR, "Error Dialog", null, "You must select two modules to get total of 120 credits.");
			}else if(credit > 120) {
				alertDialogBuilder(AlertType.ERROR, "Error Dialog", null, "Only two modules is allowed to be selected, which must have 120 credits.");
			}else {
			view.changeTab(2);
			}
		}
	}
	
	private class ConfirmReservedModule implements EventHandler<ActionEvent> {
		public void handle(ActionEvent e) {
			model.clearReservedModules();
			for(Module m: rm.getReserved()) {
				model.addReservedModule(m);
			}
			
			os.actualToString(model, cspp, rm, sm);
			
			if (rm.getReserved().size() > 1) {
				alertDialogBuilder(AlertType.ERROR, "Error Dialog", null, "You should have only one Reserved module");
			}else if (rm.getReserved().size() == 0){
				alertDialogBuilder(AlertType.ERROR, "Error Dialog", null, "You should add one Reserved module");
			}else {
		view.changeTab(3);
			}
		}
	}
	
	private class SaveOverviewModuleHandler implements EventHandler<ActionEvent> {
		public void handle(ActionEvent e) {
			FileChooser filePos = new FileChooser();
			
			filePos.getExtensionFilters().add(
			new FileChooser.ExtensionFilter("Saved Overview", "*.txt"));
			File file =  filePos.showSaveDialog(null);
			if(file != null) {
				try {
					Files.write(file.toPath(), os.actualToString(model, cspp, rm, sm).getBytes());
				} catch(IOException e1) {
					System.out.println("Error Saving");
				}
			}
		}
	}
	
	private class SaveMenuHandler implements EventHandler<ActionEvent> {
		public void handle(ActionEvent e) {
			try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("moduleObj.dat"));){
				
				oos.writeObject(model);
				oos.flush();
				
				alertDialogBuilder(AlertType.INFORMATION, "Information Dialog", "Save success", "Student Profile saved to moduleObj.dat");
			}
			catch(IOException ioExcep) {
				System.out.println("Error saving");
			}
		}
	}
	
	private class LoadMenuHandler implements EventHandler<ActionEvent> {
		public void handle(ActionEvent e) {
			try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("moduleObj.dat"));){
				
				model = (StudentProfile) ois.readObject();
				
				alertDialogBuilder(AlertType.INFORMATION, "Information Dialog", "Load success", "Student Profile loaded from moduleObj.dat");
					
			}
			catch(IOException ioExcep) {
				System.out.println("Error loading");
			}
			catch(ClassNotFoundException c) {
				System.out.println("Class Not found");
			}
			cspp.setStudentCourse(model.getStudentCourse());
			cspp.setStudentPnumber(model.getStudentPnumber());
			cspp.setStudentfirstName(model.getStudentName().getFirstName());
			cspp.setStudentLastName(model.getStudentName().getFamilyName());
			cspp.setStudentEmail(model.getStudentEmail());
			cspp.setDate(model.getSubmissionDate());
		}
	}
	
	private void alertDialogBuilder(AlertType type, String title, String header, String content) {
		Alert alert = new Alert(type);
		alert.setTitle(title);
		alert.setHeaderText(header);
		alert.setContentText(content);
		alert.showAndWait();
	}
}