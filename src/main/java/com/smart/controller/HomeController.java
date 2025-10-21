package com.smart.controller;

import java.security.PrivateKey;

import org.aspectj.bridge.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import com.smart.dao.UserRepository;
import com.smart.entities.User;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;


@Controller
public class HomeController
{
	@Autowired
	private UserRepository userRepository;
	
//	@GetMapping("/")
//	@ResponseBody
//	public String test() {
//		
//		User user = new User();
//		user.setName("Ritu");
//		user.setEmail("RituSaha2402@gmail.com");
//		userRepository.save(user);
//		return "working";
//	}
	
	@RequestMapping("/")
	public String home(Model model)
	{
		model.addAttribute("title","Home - Smart Contact Manager");
		model.addAttribute("name","Ripan Saha");
		return "home";
	}
	
	@RequestMapping("/about")
	public String about(Model model)
	{
		model.addAttribute("title","About - Smart Contact Manager");
		model.addAttribute("desc","This is About Page");
		return "about";
	}
	
	@RequestMapping("/signup")
	public String signup(Model model)
	{
		model.addAttribute("title","Register - Smart Contact Manager");
		model.addAttribute("desc","This is Register Page");
		model.addAttribute("user",new User());
		return "signup";
	}
	
	@RequestMapping(value = "/do_register", method = RequestMethod.POST)
	public String registerUser(@Valid @ModelAttribute("user") User user, BindingResult result1, @RequestParam(value = "agreement",defaultValue = "false") boolean agreement ,Model model,HttpSession session)
	{
		try 
		{
			if (result1.hasErrors()) {
				System.out.println("Error :" + result1.toString());
				model.addAttribute("user", user);
	            return "signup"; // redisplay form with errors
	        }
			
			if (!agreement)
			{
				System.out.println("you have not agreed the terms & conditions.");
				throw new Exception("you have not agreed the terms & conditions.");
			}
			else
			{
				user.setRole("ROLE_USER");
				user.setEnabled(true);
				model.addAttribute("user", user);
				User result = this.userRepository.save(user);
				
				System.out.println("USER"+ result);
				System.out.println("Agreement"+ agreement);
				
				model.addAttribute("user", new User());
				session.setAttribute("message", new com.smart.helper.Message("Registration Successfull !!" , "alert-success"));
				return "signup";
			}
		} 
		catch (Exception e)
		{
			e.printStackTrace();
			model.addAttribute("user",user);
			session.setAttribute( "message", new com.smart.helper.Message("Something went wrong !!"+ e.getMessage(),"alert-danger"));
			return "signup";
		}
	}
}
