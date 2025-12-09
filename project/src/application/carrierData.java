package application;


public class carrierData {
	private int carrier_id;
	private String carrier_fullname;
	private String carrier_contact;
	private String carrier_Role;
	
	public carrierData(int carrier_id,String carrier_fullname, String carrier_contact) {
		
		this.setCarrier_id(carrier_id);
		this.setCarrier_fullname(carrier_fullname);
		this.setCarrier_contact(carrier_contact);
	}
	
	
	public int getCarrier_id() {
		return carrier_id;
	}
	public void setCarrier_id(int carrier_id) {
		this.carrier_id = carrier_id;
	}
	
	public String getCarrier_fullname() {
		return carrier_fullname;
	}
	public void setCarrier_fullname(String carrier_fullname) {
		this.carrier_fullname = carrier_fullname;
	}
	
	public String getCarrier_contact() {
		return carrier_contact;
	}
	public void setCarrier_contact(String carrier_contact) {
		this.carrier_contact = carrier_contact;
	}


	public String getCarrier_Role() {
		return carrier_Role;
	}


	public void setCarrier_Role(String carrier_Role) {
		this.carrier_Role = carrier_Role;
	}
	

}
