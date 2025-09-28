package com.oep.controller;

import java.net.http.HttpClient;

import javax.servlet.http.HttpServletRequest;
import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;


import com.oep.dao.UserDao;
import com.oep.daoimpl.UserDaoImpl;
import com.oep.pojo.User;

@Controller
public class UserController {
	@Autowired
	private UserDaoImpl daoimpl;

	@RequestMapping("/Voter")
	public String voter() {
		return "Voter";
	}
	
	
	@RequestMapping("/Candidate")
	public String candidate() {
		return "Candidadte";
	}
	
	
	@RequestMapping("/Admin")
	public String admin() {
		return "Admin";
	}
	
	
	@RequestMapping("/")
	public String indexPage()
	{
		return "index";
	}
	
	@GetMapping("/reg") // Registration page mapping
	public String registerPage() {
		return "reg";
	}
	
	@GetMapping("/login")
	public String loginPage() {
		return "login";
	}
	
	@PostMapping("/register") // controller mapping
    public String registerUser(
            @RequestParam("name") String name,
            @RequestParam("email") String email,
            @RequestParam("password") String password,
            @RequestParam("dob") String dob,
            @RequestParam("role") String role,
            @RequestParam(value = "party", required = false) String party,
            @RequestParam(value = "bio", required = false) String bio,
            Model model) {
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);
        user.setDob(java.time.LocalDate.parse(dob));
        user.setRole(User.Role.valueOf(role));

        String userId = daoimpl.addUser(user, party, bio);
        if (userId == null) {
            model.addAttribute("error", "Registration failed. Must be over 18 or an error occurred.");
            return "reg";
        }

        return "login";
    }
	
	
	@Autowired
	private UserDao userDao;
	
	@PostMapping("/checkUser")  // Login form submit ke liye POST request handle karta hai
	@Transactional  // Hibernate session ke liye transactional context required
	// Servlet ki dependency add ki hai, taki HttpServletRequest se form data access ho sake
	public ModelAndView checkUser(HttpServletRequest request) {

	    // Form se email aur password read kar rahe hain
	    String email = request.getParameter("email");
	    String password = request.getParameter("password");

	    // DAO method call karke database me email + password match kar rahe hain
	    User user = userDao.checkUser(email, password);

	    // Agar user null hai, matlab credentials galat hain
	    if (user == null) {
	        // Login page pe wapas bhejte hain aur error message show karte hain
	        return new ModelAndView("login", "error", "Invalid Email/Password");
	    } 
	    else {
	        // Agar user exist karta hai, to role check karte hain
	        if (user.getRole().toString().equalsIgnoreCase("voter")) {
	            // Role voter hai → Voter dashboard ya election list page forward
	            return new ModelAndView("Voter", "user", user);

	        } 
	        else if (user.getRole().toString().equalsIgnoreCase("candidate")) {
	            // Role candidate hai → Candidate nomination view page forward
	            return new ModelAndView("Candidate", "user", user);

	        } 
	      

	        else if (user.getRole().toString().equalsIgnoreCase("admin")) {
	            // Role Admin hai → Admin nomination view page forward
	            return new ModelAndView("Admin", "user", user);

	        } 
	         
	       
	        	
	        
	        else
	            // Agar role defined nahi hai → Login page pe error show
	            return new ModelAndView("login", "error", "Role not defined");
	        }
	    }
	}
