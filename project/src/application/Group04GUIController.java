package application;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Group04GUIController {

    @FXML
    private ChoiceBox<String> UserTypeChoiceBox;

    ObservableList<String> UserTypeChoiceList = FXCollections.observableArrayList("Customer", "Owner", "Carrier");

    @FXML
    private void initialize() {
        UserTypeChoiceBox.setValue("Chose Your User Type");
        UserTypeChoiceBox.setItems(UserTypeChoiceList);
    }

    @FXML
    private StackPane stackpane;

    @FXML
    private Hyperlink forgotPassword;

    @FXML
    private ImageView imgLogo;

    @FXML
    private ToggleButton loginButton;

    @FXML
    private Label loginErrorLabel;

    @FXML
    private PasswordField passwordField;

    @FXML
    private TextField usernameField;

    @FXML
    private ToggleButton signupButton;

    private Connection connection;

    private PreparedStatement prepare;

    private ResultSet result;

    private Alert alert;
	
	public void onSignupButtonClicked() {
		final String DATABASE_URL = "jdbc:mysql://localhost:3306/users"; 
		String userType = UserTypeChoiceBox.getValue();
		
		if(usernameField.getText().isEmpty() || passwordField.getText().isEmpty() || userType == "Owner" || userType == "Carrier") {
			alert = new Alert(AlertType.ERROR);
			alert.setTitle("Register Error Message");
			alert.setHeaderText(null);
			alert.setContentText("Fill the username and password fields and Select Customer from ChoiceBox !");
			alert.showAndWait();
		}else {
	        try {
	            String selectData = "SELECT Username, Password , Role FROM users WHERE Username = ? and Password = ? and Role = ?";
	            connection = DriverManager.getConnection(DATABASE_URL, "root", "password");
	            prepare = connection.prepareStatement(selectData);
	            prepare.setString(1, usernameField.getText());
	            prepare.setString(2, passwordField.getText());
	            prepare.setString(3, "Customer");

	            result = prepare.executeQuery();
	            if (result.next()) {
	                alert = new Alert(AlertType.ERROR);
	                alert.setTitle("Error Message");
	                alert.setHeaderText(null);
	                alert.setContentText("Username is taken, try another username !");
	                alert.showAndWait();
	            } else if(checkpasswordhash(passwordField.getText())){//check if password is hashed or not
	                String signData = "INSERT INTO users (Username,Password,Role)" + "VALUES (?,?,?)";

	                prepare = connection.prepareStatement(signData);
	                prepare.setString(1, usernameField.getText());
	                prepare.setString(2, passwordField.getText());
	                prepare.setString(3, "Customer");
	                prepare.executeUpdate();
	                alert = new Alert(AlertType.INFORMATION);
	                alert.setTitle("Information Message");
	                alert.setHeaderText(null);
	                alert.setContentText("Successfully Registered as a Customer !");
	                alert.showAndWait();
	            }
	            else {
	            	alert = new Alert(AlertType.ERROR);
	                alert.setTitle("Error Message");
	                alert.setHeaderText(null);
	                alert.setContentText("Please enter password that has:Upper and lower case letter and number!");
	                alert.showAndWait();
	            }

	            usernameField.setText("");
	            passwordField.setText("");
	            connection.close();
	        } catch (SQLException e) {
	            // Handle same username exception
	            if (e.getMessage().contains("Duplicate entry") && e.getMessage().contains("customer.usernamecustomer_UNIQUE")) {
	                alert = new Alert(AlertType.ERROR);
	                alert.setTitle("Error Message");
	                alert.setHeaderText(null);
	                alert.setContentText("Username is already taken, please choose another one.");
	                alert.showAndWait();
	            } else {e.printStackTrace();}
	        } catch (Exception e) {e.printStackTrace();}
	        
		}
	}

	@FXML
	private void onLoginButtonClicked() {
		
		String userType = UserTypeChoiceBox.getValue();
		final String DATABASE_URL = "jdbc:mysql://localhost:3306/users"; 
		
		//check for login fields are empty or not
		if(usernameField.getText().isEmpty() || passwordField.getText().isEmpty()) {
			alert = new Alert(AlertType.ERROR);
			alert.setTitle("Login Error Message");
			alert.setHeaderText(null);
			alert.setContentText("Fill the username and password fields !");
			alert.showAndWait();
		}
		else if(userType == "Customer"){//check if customer
			try {
				String userrole = "";
				String selctData = "SELECT Role FROM users WHERE Role = ? ";
				connection = DriverManager.getConnection(DATABASE_URL, "root", "password");
				prepare = connection.prepareStatement(selctData);
				prepare.setString(1,UserTypeChoiceBox.getValue());
				result = prepare.executeQuery();

				if(result.next()) {
					userrole = result.getString("Role");//get userrole
					if(userrole.equals("Customer")) {//if its customer
						selctData = "SELECT Username, Password,Role FROM users WHERE Username = ? and Password = ? and Role = ?";//take customer username and password and role
						prepare = connection.prepareStatement(selctData);
						prepare.setString(1,usernameField.getText());
						prepare.setString(2,passwordField.getText());
						prepare.setString(3,userrole);
						result = prepare.executeQuery();
						
						//IF SUCCESFULLY LOGIN ,THEN PROCEED TO ANOTHER FORM
						if(result.next()) {
							alert = new Alert(AlertType.INFORMATION);
							alert.setTitle("Information Message");
							alert.setHeaderText(null);
							alert.setContentText("Successfully Login as a Customer !");
							alert.showAndWait();
							
							Stage welcomeStage = new Stage();
							welcomeStage.setTitle("Welcome");

							Label welcomeLabel = new Label("Welcome to our app");
							Scene scene = new Scene(welcomeLabel, 200, 100);
							welcomeStage.setScene(scene);

							welcomeStage.show();
							
						}else {//IF NOT THEN ERROR MESSAGE
							alert = new Alert(AlertType.ERROR);
							alert.setTitle("Customer Login Error Message");
							alert.setHeaderText(null);
							alert.setContentText("Incorrect Username/Password !");
							alert.showAndWait();
						}
						
					}
				}
				connection.close();
			}catch(Exception e) {e.printStackTrace();}
			
		}	
		else if (userType.equals("Owner")) { // Check if owner
		    try {
		        String userrole = "";
		        String selectData = "SELECT Role FROM users WHERE Role = ?";
		        connection = DriverManager.getConnection(DATABASE_URL, "root", "password");
		        prepare = connection.prepareStatement(selectData);
		        prepare.setString(1,UserTypeChoiceBox.getValue());
		        result = prepare.executeQuery();

		        if (result.next()) {
		            userrole = result.getString("Role"); // Get user role
		            if (userrole.equals("Owner")) { // If it's an owner
		                selectData = "SELECT Username, Password,Role FROM users WHERE Username = ? and Password = ? and Role = ?";
		                connection = DriverManager.getConnection(DATABASE_URL, "root", "password");

		                prepare = connection.prepareStatement(selectData);
		                prepare.setString(1, usernameField.getText());
		                prepare.setString(2, passwordField.getText());
		                prepare.setString(3,userrole);
		                result = prepare.executeQuery();
		                // IF SUCCESSFULLY LOGIN, THEN PROCEED TO ANOTHER FORM
		                if (result.next()) {
		                    Alert alert = new Alert(AlertType.INFORMATION);
		                    alert.setTitle("Information Message");
		                    alert.setHeaderText(null);
		                    alert.setContentText("Successfully Login as an Owner!");
		                    alert.showAndWait();

		                    FXMLLoader loader = new FXMLLoader(getClass().getResource("market.fxml"));
		                    Parent root = loader.load();
		                    marketController marketController = loader.getController();
		                    marketController.setLoggedUsername(usernameField.getText());
		                    
		    				Stage stage = new Stage();
		    				Scene scene = new Scene(root);
		    				
		    				stage.setTitle("Local Greengrocer Application");
		    				stage.setScene(scene);
		    				stage.show();
		    				((Stage) stackpane.getScene().getWindow()).close();
		               

		                } else { // IF NOT THEN ERROR MESSAGE
		                    Alert alert = new Alert(AlertType.ERROR);
		                    alert.setTitle("Owner Login Error Message");
		                    alert.setHeaderText(null);
		                    alert.setContentText("Incorrect Username/Password!");
		                    alert.showAndWait();
		                }
		                connection.close();
		            } else {
		                // Handle the case where the user is not an owner
		                Alert alert = new Alert(AlertType.ERROR);
		                alert.setTitle("Owner Login Error Message");
		                alert.setHeaderText(null);
		                alert.setContentText("User is not an owner!");
		                alert.showAndWait();
		            }
		        } else {
		            // Handle the case where no user with the given username is found
		            Alert alert = new Alert(AlertType.ERROR);
		            alert.setTitle("Owner Login Error Message");
		            alert.setHeaderText(null);
		            alert.setContentText("User not found!");
		            alert.showAndWait();
		        }
		    } catch (Exception e) {e.printStackTrace();}
		}
		else if (userType.equals("Carrier")) { // Check if carrier
		    try {
		        String userrole = "";
		        String selectData = "SELECT Role FROM users WHERE Role = ?";
		        connection = DriverManager.getConnection(DATABASE_URL, "root", "password");
		        prepare = connection.prepareStatement(selectData);
		        prepare.setString(1,UserTypeChoiceBox.getValue());
		        result = prepare.executeQuery();

		        if (result.next()) {
		            userrole = result.getString("Role"); // Get user role
		            if (userrole.equals("Carrier")) { // If it's a carrier
		                selectData = "SELECT Username, Password,Role FROM users WHERE Username = ? and Password = ? and Role = ?";
		                connection = DriverManager.getConnection(DATABASE_URL, "root", "password");
//SelectData = "Select "
		                prepare = connection.prepareStatement(selectData);
		                prepare.setString(1, usernameField.getText());
		                prepare.setString(2, passwordField.getText());
		                prepare.setString(3,userrole);
		                result = prepare.executeQuery();
		                // IF SUCCESSFULLY LOGIN, THEN PROCEED TO ANOTHER FORM
		                if (result.next()) {
		                    Alert alert = new Alert(AlertType.INFORMATION);
		                    alert.setTitle("Information Message");
		                    alert.setHeaderText(null);
		                    alert.setContentText("Successfully Login as a Carrier!");
		                    alert.showAndWait();

		                    // Add code to proceed to another form for carriers if needed

		                } else { // IF NOT THEN ERROR MESSAGE
		                    Alert alert = new Alert(AlertType.ERROR);
		                    alert.setTitle("Carrier Login Error Message");
		                    alert.setHeaderText(null);
		                    alert.setContentText("Incorrect Username/Password!");
		                    alert.showAndWait();
		                }
		                connection.close();
		            } else {
		                // Handle the case where the user is not a carrier
		                Alert alert = new Alert(AlertType.ERROR);
		                alert.setTitle("Carrier Login Error Message");
		                alert.setHeaderText(null);
		                alert.setContentText("User is not a carrier!");
		                alert.showAndWait();
		            }
		        } else {
		            // Handle the case where no user with the given username is found
		            Alert alert = new Alert(AlertType.ERROR);
		            alert.setTitle("Carrier Login Error Message");
		            alert.setHeaderText(null);
		            alert.setContentText("User not found!");
		            alert.showAndWait();
		        }
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		}
		usernameField.setText("");
		passwordField.setText("");
		
	}
	
	private boolean checkpasswordhash(String password) {
		
		boolean uppercaseCheck = false;
		boolean lowercaseCheck = false;
		boolean numberCheck = false;
		
		for (int i = 0; i < password.length(); i++) {
	        char currentChar = password.charAt(i);
	        if (Character.isUpperCase(currentChar)) {
	            uppercaseCheck = true;
	        }
	        if(Character.isLowerCase(currentChar)) {
	        	lowercaseCheck = true;
	        }
	        if(Character.isDigit(currentChar)) {
	        	numberCheck = true;
	        }
	    }
		if(uppercaseCheck && lowercaseCheck && numberCheck) {
        	return true;
        }
        else {return false;
        }
	}
}
