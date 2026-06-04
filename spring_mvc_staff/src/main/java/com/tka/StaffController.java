package com.tka;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class StaffController {

	@Autowired
	StaffService staffService;

// Home Page
	@GetMapping("/")
	public String getHomePage() {

		return "home";
	}

// Login Page
	@GetMapping("/login-page")
	public String getLoginPage() {

		return "login";
	}

// Register Page
	@GetMapping("/register-page")
	public String getRegisterPage() {

		return "register";
	}

// Dashboard
	@GetMapping("/dashboard")
	public String getDashboard() {

		return "dashboard";
	}

// Verify Login
	@PostMapping("/verify-login")
	public String checkLogin(String username, String password, Model model) {

		String result = staffService.checkLogin(username, password);

		if (result.equals("SUCCESS")) {

			return "dashboard";
		}

		if (result.equals("INVALID_PASSWORD")) {

			model.addAttribute("msg", "Invalid Password");

			return "login";
		}

		model.addAttribute("msg", "User not found. Please register first.");

		return "login";
	}

// Register Staff
	@PostMapping("/add-staff")
	public String addStaff(@ModelAttribute Staff staff) {

		boolean isAdded = staffService.addStaff(staff);

		if (isAdded) {

			return "login";
		}

		return "register";
	}

// Get Staff By Id
	@PostMapping("/view-staff")
	public String viewStaff(@RequestParam int staffId, Model model) {

		Staff staff = staffService.getStaffById(staffId);

		if (staff != null) {

			model.addAttribute("staff", staff);

			return "staffdetails";
		} else {

			model.addAttribute("msg", "Staff Not Found!");

			return "dashboard";
		}
	}

// Get All Staff
	@GetMapping("/view-all-staff")
	public String getAllStaff(Model model) {

		List<Staff> allStaff = staffService.getAllStaff();

		model.addAttribute("staffList", allStaff);

		return "allstaff";
	}

// Update Request
	@GetMapping("/update-request/{staffId}")
	public String updateStaffReq(@PathVariable int staffId, Model model) {
		System.err.println(">>>updateStaffReq() ");
		Staff staff = staffService.getStaffById(staffId);

		model.addAttribute("staff", staff);
		
		System.err.println("<<< updateStaffReq() ");

		System.err.println("Staff >>" + staff);

		return "updateStaff";
	}

// Update Staff Data
	@PostMapping("/update-staff")
	public String updateStaff(@ModelAttribute Staff staff, Model model) {

		boolean isUpdated = staffService.updateStaff(staff);

		if (isUpdated) {

			return "redirect:/view-all-staff";
		} else {

			model.addAttribute("msg", "Update Failed");

			return "updateStaff";
		}
	}

// Delete Staff
	@GetMapping("/delete-request/{staffId}")
	public String deleteStaff(@PathVariable int staffId) {

		staffService.deleteStaff(staffId);

		return "redirect:/view-all-staff";
	}

}
