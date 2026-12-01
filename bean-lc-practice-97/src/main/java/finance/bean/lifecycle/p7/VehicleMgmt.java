package finance.bean.lifecycle.p7;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class VehicleMgmt {

	@Autowired
	Vehicle vehicle;

	public void showInfo() {
		System.out.println("VehicleMgmt.showInfo()");
		vehicle.openVehicle();
	}
}
