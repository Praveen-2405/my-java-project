package com.logic.ems_Backend.customer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;




@Controller
public class CustomerController {

    @Autowired
    public CustomerService customerService;

    @GetMapping("/customers")
    public String showAllCustomer( @RequestParam(value = "page",defaultValue = "1")int page,@RequestParam(value = "pageSize",defaultValue = "8")int pageSize,@RequestParam(value = "filter", required = false) String filter,
                                   @RequestParam(value = "firstName", required = false) String firstName,
                                   @RequestParam(value = "lastName", required = false) String lastName,
                                   @RequestParam(value = "age", required = false) Integer age,
                                   @RequestParam(value = "contactNumber", required = false) String contactNumber, Model model){

         Pageable pageable= PageRequest.of(page,pageSize);
         Page<Customer> customerPage= customerService.searchCustomers(filter,firstName,lastName,age,contactNumber,pageable);
         model.addAttribute("filter",filter);
         model.addAttribute("firstName",firstName);
         model.addAttribute("lastName",lastName);
         model.addAttribute("age",age);
         model.addAttribute("contactNumber",contactNumber);

        model.addAttribute("listCustomers",customerPage);
        model.addAttribute("currentPage",page);
        model.addAttribute("totalPages",(int) customerPage.getTotalElements() / pageSize);
        model.addAttribute("pageSize",pageSize);


        return "customers";

    }

    @GetMapping("/customers/new")
    public String showNewForm(Model model){
        model.addAttribute("customer",new Customer());
        model.addAttribute("pageHeading","Add New Customer");
        return "customers_form";
    }

    @PostMapping("/customers/save")
    public String saveCustomer(Customer customer,RedirectAttributes ra){
        customerService.save(customer);
        ra.addFlashAttribute("pageHeading","The Customer data has been saved successfully");
        return "redirect:/customers";

    }

    @GetMapping("/customers/edit/{id}")
    public String showEditForm(@PathVariable("id")Integer id,Model model,RedirectAttributes ra){
        try {
            Customer customer = customerService.get(id);
            model.addAttribute("customer",customer);
            model.addAttribute("pageHeading","Editing Customer ID : "+id);

            return "customers_form";
        } catch (CustomerNotFoundException e) {
            ra.addFlashAttribute("message", "Could not find Customer ID: " + id);
            return "redirect:/customers";
        }

    }

    @GetMapping("/customers/delete/{id}")
    public String deleteCustomer(@PathVariable("id")Integer id,RedirectAttributes ra){
        try {
            customerService.delete(id);
            ra.addFlashAttribute("message","Customer ID : "+id+" has been deleted");
        } catch (CustomerNotFoundException e) {
            ra.addFlashAttribute("message",e.getMessage());
        }
        return "redirect:/customers";
    }

}
