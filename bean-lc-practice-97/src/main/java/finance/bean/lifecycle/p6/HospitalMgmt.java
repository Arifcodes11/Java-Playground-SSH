package finance.bean.lifecycle.p6;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class HospitalMgmt {

	@Autowired
	Hospital hospital;

	public void showInfo() {
		System.out.println("HospitalMgmt.showInfo()");
		hospital.openHospital();
	}
}
