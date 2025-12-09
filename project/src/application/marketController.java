package application;

import java.awt.Dialog;
import java.awt.event.ActionEvent;
import java.io.File;
import java.lang.ScopedValue.Carrier;
import java.net.MalformedURLException;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;

import com.mysql.cj.xdevapi.Statement;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.FileChooser;
import javafx.stage.FileChooser.ExtensionFilter;
import javafx.stage.Stage;

public class marketController implements Initializable {
	
	@FXML
    private Button inventory_addBtn;

    @FXML
    private Button inventory_clearBtn;

    @FXML
    private TableView<carrierData> carrierTable;
    
    @FXML
    private TableColumn<productData, String> inventory_col_price;

    @FXML
    private TableColumn<productData, String> inventory_col_productID;

    @FXML
    private TableColumn<productData, String> inventory_col_productName;

    @FXML
    private TableColumn<productData, String> inventory_col_status;

    @FXML
    private TableColumn<productData, String> inventory_col_stock;

    @FXML
    private TableColumn<productData, String> inventory_col_type;

    @FXML
    private Button inventory_deleteBtn;

    @FXML
    private AnchorPane inventory_fotm;

    @FXML
    private ImageView inventory_imageView;

    @FXML
    private Button inventory_importBtn;

    @FXML
    private TextField inventory_price;

    @FXML
    private TextField inventory_productID;

    @FXML
    private TextField inventory_productName;

    @FXML
    private ComboBox<?> inventory_status;

    @FXML
    private TableView<productData> inventory_tableView;

    @FXML
    private ComboBox<?> inventory_type;

    @FXML
    private Button inventory_updateBtn;

    @FXML
    private TextField iventory_Stock;

    @FXML
    private Button logout_btn;

    @FXML
    private AnchorPane main_form;

    @FXML
    private Label username;
    
    private Image image;
    
    @FXML
    private TextField inventory_Threshold;
    
    @FXML
    private Button employCarrier;

    @FXML
    private Button fireCarrier;
    
    @FXML
    private TableColumn<carrierData, String> CarriedIDColumn;

    @FXML
    private TableColumn<carrierData, String> CarrierContactColumn;

    @FXML
    private TableColumn<carrierData, String> CarrierFullNameColumn;

    @FXML
    private TableColumn<carrierData, String> CarrierHireDateColumn;
    
    @FXML
    void logOut(ActionEvent event) {}
	    
    private java.sql.Statement statement;
    
	private Connection connection;
		
	private PreparedStatement prepare;
		
	private ResultSet result;
	
	private Alert alert;
	
	private String[] typeList = {"Fruit","Vegtables"};
	
	private String[] stockList = {"In the stock","Out of Stock"};
	
	public void inventoryStockList() {
		List<String> stockL = new ArrayList<>();
	
		for(String data:stockList) {
			stockL.add(data);
		}
		ObservableList stockdata = FXCollections.observableArrayList(stockL);
		inventory_status.setItems(stockdata);
	}
	
	public void inventoryTypeList() {
		List<String> typeL = new ArrayList<>();
	
		for(String data:typeList) {
			typeL.add(data);
		}
		ObservableList listdata = FXCollections.observableArrayList(typeL);
		inventory_type.setItems(listdata);
	}
	
	public ObservableList<productData> inventoryDataList(){
		
		ObservableList<productData> listData = FXCollections.observableArrayList();
		productData productdatas;
		String productsql= "SELECT * FROM products";
		final String DATABASE_URL = "jdbc:mysql://localhost:3306/users";
		try {
			connection = DriverManager.getConnection(DATABASE_URL, "root", "password");
			prepare = connection.prepareStatement(productsql);
			result = prepare.executeQuery();
			while(result.next()) {
				productdatas = new productData(result.getInt("ProductID"),
						result.getString("Name"),result.getString("Type")
						,result.getString("ImageURL"),result.getDouble("Price"),
						result.getDouble("StockQuantity_kg"),result.getDouble("Threshold_kg"),result.getString("SProductID"),result.getString("Status"));
				listData.add(productdatas);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return listData;
		
	}
	
	private ObservableList<productData> inventoryListData;
	
	public void inventoryShowData() {

		inventoryListData = inventoryDataList();
		inventory_col_productID.setCellValueFactory(new PropertyValueFactory<>("ProductID"));
		inventory_col_productName.setCellValueFactory(new PropertyValueFactory<>("product_name"));
		inventory_col_type.setCellValueFactory(new PropertyValueFactory<>("product_Type"));
		inventory_col_stock.setCellValueFactory(new PropertyValueFactory<>("stock"));
		inventory_col_price.setCellValueFactory(new PropertyValueFactory<>("price"));
		inventory_col_status.setCellValueFactory(new PropertyValueFactory<>("stock"));
		inventory_tableView.setItems(inventoryListData);
	}
	
	public void inventorySelectData() {
		
		productData prodData = inventory_tableView.getSelectionModel().getSelectedItem();
		int num = inventory_tableView.getSelectionModel().getSelectedIndex();
		
		if((num -1) < -1) return;
			inventory_productID.setText(prodData.getProductID());//burdanolablilir
			
			inventory_productName.setText(prodData.getProduct_name());
			
			iventory_Stock.setText(String.valueOf(prodData.getStock()));
			
			inventory_price.setText(String.valueOf(prodData.getPrice()));
			Data.path = "File:" + prodData.getImage_Url();
			
			String selectedproductid = prodData.getProductID();
			Data.id = Integer.valueOf(selectedproductid);
			image = new Image(Data.path,149,134,false,true);
			inventory_imageView.setImage(image);
			inventory_Threshold.setText(String.valueOf(prodData.getThreshold()));
		
	}

	public void logOut() {

		try {
			alert = new Alert(AlertType.CONFIRMATION);
			alert.setTitle("Error Message");
			alert.setHeaderText(null);
			alert.setContentText("Are you sure you want to log out ?");
			Optional<ButtonType> option = alert.showAndWait();
			
			if(option.get().equals(ButtonType.OK)) {
				//to hide market form
				logout_btn.getScene().getWindow().hide();
				Parent root = FXMLLoader.load(getClass().getResource("Group04GUI.fxml"));
				
				Stage stage = new Stage();
				Scene scene = new Scene(root);
				
				stage.setTitle("Local Greengrocer Application");
				stage.setScene(scene);
				stage.show();
			}
			
		}catch(Exception e) {
		e.printStackTrace();
		}
	}
	
	private String loggedUsername;

	public void setLoggedUsername(String username) {
	    this.loggedUsername = username;
	    // You can update the label or perform any other action with the username here
	    this.username.setText(username); 
	}
	
	public void inventory_updateBtn() {
	    if (inventory_productID.getText().isEmpty() || 
	            inventory_productName.getText().isEmpty() ||
	            iventory_Stock.getText().isEmpty() ||
	            inventory_price.getText().isEmpty() ||
	            inventory_type.getSelectionModel().getSelectedItem() == null ||
	            inventory_status.getSelectionModel().getSelectedItem() == null ||
	            inventory_Threshold.getText().isEmpty() ||
	            Data.id == 0 ||
	            Data.path == null) {
	        alert = new Alert(AlertType.ERROR);
	        alert.setTitle("Error Message");
	        alert.setHeaderText("Please Fill all the Information Related to Product");
	        alert.showAndWait();
	    } else {
	        final String DATABASE_URL = "jdbc:mysql://localhost:3306/users";
	        String updateData = "UPDATE products SET " +
	                "SProductID='" + inventory_productID.getText() +
	                "',Name='" + inventory_productName.getText() +
	                "',Type='" + inventory_type.getSelectionModel().getSelectedItem() +
	                "',Price='" + inventory_price.getText() +
	                "',StockQuantity_kg='" + iventory_Stock.getText() +
	                "',Threshold_kg='" + inventory_Threshold.getText() +
	                "',Status='" + inventory_status.getSelectionModel().getSelectedItem() +
	                "',ImageURL='" + Data.path + "' WHERE ProductID=" + Data.id;

	        try {
	            connection = DriverManager.getConnection(DATABASE_URL, "root", "password");
	            alert = new Alert(AlertType.CONFIRMATION);
	            alert.setTitle("Confirmation Message");
	            alert.setHeaderText(null);
	            alert.setContentText("Are you sure you want to UPDATE the product ?");
	            Optional<ButtonType> option = alert.showAndWait();
	            if (option.isPresent() && option.get().equals(ButtonType.OK)) {
	                prepare = connection.prepareStatement(updateData);
	                int rowsAffected = prepare.executeUpdate();
	                if (rowsAffected > 0) {
	                    alert = new Alert(AlertType.INFORMATION);
	                    alert.setTitle("Information Message");
	                    alert.setHeaderText(null);
	                    alert.setContentText("Product successfully updated!");
	                    alert.showAndWait();
	                    inventoryShowData();
	                    inventory_clearBtn();
	                } else {
	                    alert = new Alert(AlertType.ERROR);
	                    alert.setTitle("Error Message");
	                    alert.setHeaderText(null);
	                    alert.setContentText("No rows were updated. Product not found or no changes made.");
	                    alert.showAndWait();
	                }
	            } else {
	                alert = new Alert(AlertType.ERROR);
	                alert.setTitle("Error Message");
	                alert.setHeaderText(null);
	                alert.setContentText("Product update cancelled!");
	                alert.showAndWait();
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
	}

	public void inventory_deleteBtn() {
		if (inventory_productID.getText().isEmpty() || 
	            inventory_productName.getText().isEmpty() ||
	            iventory_Stock.getText().isEmpty() ||
	            inventory_price.getText().isEmpty() ||
	            inventory_type.getSelectionModel().getSelectedItem() == null ||
	            inventory_status.getSelectionModel().getSelectedItem() == null ||
	            inventory_Threshold.getText().isEmpty() ||
	            Data.id == 0 ||
	            Data.path == null) {
	        alert = new Alert(AlertType.ERROR);
	        alert.setTitle("Error Message");
	        alert.setHeaderText("Please Fill all the Information Related to Product");
	        alert.showAndWait();
	    } else {
	    	alert = new Alert(AlertType.INFORMATION);
	        alert.setTitle("Information Message");
	        alert.setHeaderText("Are you sure you want to delete product?");
	        Optional<ButtonType> option = alert.showAndWait();
	        if(option.get().equals(ButtonType.OK)) {
	        	String DeleteData = "DELETE FROM products WHERE ProductID=" + Data.id;
	        	try {
	        		alert = new Alert(AlertType.INFORMATION);
	    	        alert.setTitle("Information Message");
	    	        alert.setHeaderText("Successfully Deleted!");
	    	        alert.showAndWait();
					prepare = connection.prepareStatement(DeleteData);
					prepare.executeUpdate();
                    inventoryShowData();
                    inventory_clearBtn();
				} catch (SQLException e) {
					alert = new Alert(AlertType.ERROR);
			        alert.setTitle("Error Message");
			        alert.setHeaderText("Delete Cancelled!");
			        alert.showAndWait();
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
	        	
	        }else {
	        	
	        }
	    }
	}
	
	public void inventory_addBtn() {
		if(inventory_productID.getText().isEmpty() || 
				inventory_productName.getText().isEmpty() ||
				iventory_Stock.getText().isEmpty() ||
				inventory_price.getText().isEmpty() ||
				inventory_type.getSelectionModel().getSelectedItem() == null ||
				inventory_status.getSelectionModel().getSelectedItem() == null ||
				inventory_Threshold.getText().isEmpty() ||
				Data.path == null) {
			alert = new Alert(AlertType.ERROR);
			alert.setTitle("Error Message");
			alert.setHeaderText("Please Fill all the Information Related to Product");
			alert.showAndWait();
		}else {
			String checkProdID = "SELECT SProductID FROM products WHERE SProductID='" + inventory_productID.getText() + "'";
			final String DATABASE_URL = "jdbc:mysql://localhost:3306/users";
			try {
				connection = DriverManager.getConnection(DATABASE_URL, "root", "password");
				statement= connection.createStatement();
				result = statement.executeQuery(checkProdID);
				
				if(result.next()) {//check if id already exists
					alert = new Alert(AlertType.ERROR);
					alert.setTitle("Error Message");
					alert.setHeaderText(null);
					alert.setContentText(inventory_productID.getText() + " is taken, enter new id.");
					alert.showAndWait();
				}
				else {//if not add it to the database
					String addData = "INSERT INTO products" + "(Name,Type,ImageURL,Price,StockQuantity_kg,Threshold_kg,SProductID,Status)"
				+"VALUES(?,?,?,?,?,?,?,?)";
					prepare = connection.prepareStatement(addData);
					prepare.setString(1, inventory_productName.getText());//name
					prepare.setString(2, (String)inventory_type.getSelectionModel().getSelectedItem());//type
					String path = Data.path;
					path =path.replace("\\", "\\\\");
					prepare.setString(3, path);//imageurl
					prepare.setString(4, inventory_price.getText());//price
					prepare.setString(5, iventory_Stock.getText());//stockquantity
					prepare.setString(6, inventory_Threshold.getText());//threshold
					prepare.setString(7, inventory_productID.getText());//sid
					prepare.setString(8, (String) inventory_status.getSelectionModel().getSelectedItem());
					prepare.executeUpdate();
					alert = new Alert(AlertType.INFORMATION);
					alert.setTitle("Information Message");
					alert.setHeaderText(null);
					alert.setContentText("Product added successfully!");
					alert.showAndWait();
					inventoryShowData();
					inventory_clearBtn();
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
			
	}
	public void inventory_importBtn() {
		
		FileChooser openFile = new FileChooser();
		openFile.getExtensionFilters().add(new ExtensionFilter("Open Image File","*png","*jpg"));
		File file = openFile.showOpenDialog(main_form.getScene().getWindow());
		if(file != null) {
			Data.path=file.getAbsolutePath();
			try {
				image = new Image(file.toURL().toString(),149,134,false,true);
				inventory_imageView.setImage(image);
			} catch (MalformedURLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
	}
	
	public void inventory_clearBtn() {
		inventory_productID.setText("");
		inventory_productName.setText("");
		inventory_type.getSelectionModel().clearSelection();
		inventory_price.setText("");
		iventory_Stock.setText("");
		inventory_Threshold.setText("");
		Data.path = "";
		Data.id = 0;
		inventory_imageView.setImage(null);
		inventory_status.getSelectionModel().clearSelection();
	}

	
//	public ObservableList<carrierData> CarrierDataList() {
//	        ObservableList<carrierData> carrierlistdata = FXCollections.observableArrayList();
//			carrierData carrierdatas;
//			String carriersql= "SELECT * FROM users";
//			final String DATABASE_URL = "jdbc:mysql://localhost:3306/users";
//			try {
//				connection = DriverManager.getConnection(DATABASE_URL, "root", "password");
//				prepare = connection.prepareStatement(carriersql);
//				result = prepare.executeQuery();
//				while(result.next()) {
//					carrierdatas = new carrierData(result.getInt("UserID"),
//							result.getString("Name"),result.getString("ContactNumber"));
//					carrierlistdata.add(carrierdatas);
//				}
//			} catch (SQLException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
//			return carrierlistdata;
//	    }
	
//	public void showCarrierData() {not finished
//
//	    CarriedIDColumn.setCellValueFactory(new PropertyValueFactory<>("carrierID"));
//	    CarrierFullNameColumn.setCellValueFactory(new PropertyValueFactory<>("fullName"));
//	    CarrierContactColumn.setCellValueFactory(new PropertyValueFactory<>("contact"));
//	    CarrierHireDateColumn.setCellValueFactory(new PropertyValueFactory<>("hireDate"));
//	    carrierTable.setItems(CarrierDataList());
//	}

//	public void employCarrier() { not finished
//	    Dialog<Carrier> dialog = new Dialog<>();
//	    dialog.setTitle("Employ Carrier");
//
//	    dialog.setResultConverter(dialogButton -> {
//	        if (dialogButton == ButtonType.OK) {
//	            Carrier newCarrier = new Carrier();
//	            newCarrier.setFullName(/* full name */);
//	            newCarrier.setContact(/* contact */);
//	            newCarrier.setHireDate(/* hire date */);
//	            return newCarrier;
//	        }
//	        return null;
//	    });
//	    Optional<Carrier> result = dialog.showAndWait();
//	    result.ifPresent(carrier -> {
//	        carrierTable.getItems().add(carrierData);
//	        // Add the new carrier to the database
//	    });
//	}

//	public void fireCarrier() {not finished
//	    carrierData selectedCarrier = carrierTable.getSelectionModel().getSelectedItem();
//	    if (selectedCarrier != null) {
//	        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
//	        confirmation.setTitle("Confirm Fire");
//	        confirmation.setHeaderText(null);
//	        confirmation.setContentText("Are you sure you want to fire " + selectedCarrier.getCarrier_fullname() + "?");
//
//	        Optional<ButtonType> result = confirmation.showAndWait();
//	        if (result.get() == ButtonType.OK) {
//	            carrierTable.getItems().remove(selectedCarrier);
//	            // Remove the carrier from the database
//	        }
//	    }
//	}
	
	@Override
	public void initialize(URL location,ResourceBundle resources) {
		
		//showCarrierData();
		
		inventoryTypeList();
		inventoryStockList();
		inventoryShowData();

    	

    }
}
