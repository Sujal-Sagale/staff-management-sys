package com.tka;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class StaffController {

	@Autowired
	private StaffService staffService;

	// First Page
	@GetMapping("/")
	public String getHomePage() {

		return "home.jsp";
	}

	// Login Page
	@GetMapping("/login-page")
	public String getLoginPage() {

		return "login.jsp";
	}

	// Register Page
	@GetMapping("/register-page")
	public String getRegisterPage() {

		return "register.jsp";
	}

	@GetMapping("/dashboard")
	public String getDashboard() {

		return "dashboard.jsp";
	}

	// Verify Login
	@PostMapping("/verify-login")
	public String checkLogin(String username, String password, Model model) {

		String result = staffService.checkLogin(username, password);

		if (result.equals("SUCCESS")) {

			return "dashboard.jsp";
		}

		if (result.equals("INVALID_PASSWORD")) {

			model.addAttribute("msg", "Invalid Password");

			return "login.jsp";
		}

		model.addAttribute("msg", "User not found. Please register first.");

		return "login.jsp";
	}

	// Register Staff
	@PostMapping("/add-staff")
	public String addStaff(@ModelAttribute Staff staff) {

		boolean isAdded = staffService.addStaff(staff);

		if (isAdded) {

			return "login.jsp";
		}

		return "register.jsp";
	}

	// View Staff By Id
	@GetMapping("/view-staff")
	public String viewStaff(@RequestParam int staffId, Model model) {

		Staff staff = staffService.getStaffById(staffId);

		if (staff == null) {

			model.addAttribute("msg", "Staff Not Found");

			return "dashboard.jsp";
		}

		model.addAttribute("staff", staff);

		return "staffdetails.jsp";
	}

	// View All Staff
	@GetMapping("/view-all-staff")
	public String getAllStaff(Model model) {

		List<Staff> allStaff = staffService.getAllStaff();

		model.addAttribute("staffList", allStaff);

		return "allstaff.jsp";
	}
}