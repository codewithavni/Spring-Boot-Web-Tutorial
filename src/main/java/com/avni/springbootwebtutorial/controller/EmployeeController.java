package com.avni.springbootwebtutorial.controller;

import com.avni.springbootwebtutorial.dto.EmployeeDTO;
import com.avni.springbootwebtutorial.entities.EmployeeEntity;
import com.avni.springbootwebtutorial.repositories.EmployeeRepository;
import com.avni.springbootwebtutorial.services.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping(path="/employees")
public class EmployeeController {

//    @GetMapping(path = "/getSecretMessage")  //if we use this url now on chrome http://localhost:8080/getSecretMessage you will get the secret message
//    public String getMySuperSecretMessage(){
//        return "Secret Message : 123455fjkde";
//    }

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    //@GetMapping("/employees/{employeeId}") //1st way when you do no't have @RequestMapping (Parentclass)
     @GetMapping("/{employeeId}")
     public EmployeeDTO getEmployeeId(@PathVariable(name = "employeeId") Long id) {
        return employeeService.getEmployeeId(id);
    }

     //@GetMapping(path = "/employees") //1st way when you do no't have @RequestMapping (Parentclass)
    @GetMapping
    public List<EmployeeDTO> getAllEmployees(@RequestParam(required = false) Integer age,
                                                @RequestParam(required = false) String sortBy){

         return employeeService.getAllEmployees();

     }

     @PostMapping
     public EmployeeDTO createNewEmployee(@RequestBody EmployeeDTO inputEmployee){

         return employeeService.createNewEmployee(inputEmployee);
     }

     @PutMapping
    public String updateEmployeeId(){

         return"Hello from Put Mapping";
     }

}
