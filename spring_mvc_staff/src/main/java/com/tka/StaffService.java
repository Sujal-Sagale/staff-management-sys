package com.tka;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StaffService {

	
	@Autowired
	StaffDao staffDao;

	public boolean addStaff(Staff staff) {

		Staff save = staffDao.save(staff);

		if (save != null) {

			System.err.println("Staff added successfully.....");

			return true;
		}

		return false;
	}

	public String checkLogin(String un, String ps) {

		List<Staff> allStaff = staffDao.findAll();

		for (Staff staff : allStaff) {

			if (staff.getUsername().equals(un)) {

				if (staff.getPassword().equals(ps)) {

					return "SUCCESS";
				} else {

					return "INVALID_PASSWORD";
				}
			}
		}

		return "REGISTER_FIRST";
	}

	public Staff getStaffById(int id) {

		return staffDao.findById(id).orElse(null);
	}

	public List<Staff> getAllStaff() {

		return staffDao.findAll();
	}

// UPDATE STAFF
	public boolean updateStaff(Staff staff) {

		Staff save = staffDao.save(staff);

		if (save != null)
			return true;

		return false;
	}

// DELETE STAFF
public void deleteStaff(int id) {

    staffDao.deleteById(id);
}

}
