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
        else {

            return false;
        }
    }
    
    
    public String checkLogin(String un, String ps) {

        List<Staff> allStaff = staffDao.findAll();

        for (Staff staff : allStaff) {

            if (staff.getUsername().equals(un)) {

                if (staff.getPassword().equals(ps)) {

                    return "SUCCESS";
                }
                else {

                    return "INVALID_PASSWORD";
                }
            }
        }

        return "REGISTER_FIRST";
    }
    
    public Staff getStaffById(int id) {

        Staff staff = staffDao.findById(id).orElse(null);

        return staff;
    }

    public List<Staff> getAllStaff() {

        List<Staff> allStaff = staffDao.findAll();

        return allStaff;
    }

}