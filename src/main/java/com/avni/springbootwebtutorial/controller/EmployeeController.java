package com.avni.springbootwebtutorial.controller;

import com.avni.springbootwebtutorial.dto.EmployeeDTO;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping(path="/employees")
public class EmployeeController {

//    @GetMapping(path = "/getSecretMessage")  //if we use this url now on chrome http://localhost:8080/getSecretMessage you will get the secret message
//    public String getMySuperSecretMessage(){
//        return "Secret Message : 123455fjkde";
//    }

     //@GetMapping("/employees/{employeeId}") //1st way when you do no't have @RequestMapping (Parentclass)
     @GetMapping("/{employeeId}")
     public EmployeeDTO getEmployeeId(@PathVariable Long employeeId){
         return new EmployeeDTO(employeeId, "Avni", "avni@gmail.com", 24, LocalDate.of(2024, 11, 22), true);
     }

     //@GetMapping(path = "/employees") //1st way when you do no't have @RequestMapping (Parentclass)
    @GetMapping
    public String getAllEmployees(@RequestParam(required = false) Integer age,
                                  @RequestParam(required = false) String sortBy){

         return "Hi age "+age+" "+sortBy;

     }

     @PostMapping
     public String createNewEmployee(){
         return "Hello from PostMapping";
     }

     @PutMapping
    public String updateEmployeeId(){
         return"Hello from Put Mapping";
     }

}
