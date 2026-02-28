package com.avni.springbootwebtutorial.controller;

import com.avni.springbootwebtutorial.dto.EmployeeDTO;
import com.avni.springbootwebtutorial.entities.EmployeeEntity;
import com.avni.springbootwebtutorial.repositories.EmployeeRepository;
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

    private final EmployeeRepository employeeRepository;

    public EmployeeController(EmployeeRepository employeeRepository){
        this.employeeRepository = employeeRepository;
    }

     //@GetMapping("/employees/{employeeId}") //1st way when you do no't have @RequestMapping (Parentclass)
     @GetMapping("/{employeeId}")
     public EmployeeEntity getEmployeeId(@PathVariable(name = "employeeId") Long id) {
        return employeeRepository.findById(id).orElse(null);
    }

     //@GetMapping(path = "/employees") //1st way when you do no't have @RequestMapping (Parentclass)
    @GetMapping
    public List<EmployeeEntity> getAllEmployees(@RequestParam(required = false) Integer age,
                                                @RequestParam(required = false) String sortBy){

         return employeeRepository.findAll();

     }

     @PostMapping
     public EmployeeEntity createNewEmployee(@RequestBody EmployeeEntity inputEmployee){

         return employeeRepository.save(inputEmployee);
     }

     @PutMapping
    public String updateEmployeeId(){

         return"Hello from Put Mapping";
     }

}
