package com.cag.datasave.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.cag.datasave.service.EmployeeProfileService;
import com.fasterxml.jackson.databind.JsonNode;

@RestController
@RequestMapping("/data/save")
public class DataSaveController {
	
	@Autowired
	private EmployeeProfileService employeeProfileService;
	
    @PostMapping("/parseAndSave")
    public ResponseEntity<String> saveAndParseTheData(@RequestBody JsonNode json) {
        try {
        	System.out.println("Inside parse and save data");
        	System.out.println("data we are getting" + json);
            employeeProfileService.parseAndSave(json);
            return ResponseEntity.ok("Employee data parsed and saved successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while parsing and saving data: " + e.getMessage());
        }
    }
    
    @PostMapping("/save-designation")
    public ResponseEntity<String> saveAndParseDesignation(@RequestBody JsonNode json){
        try {
        	System.out.println("Inside parse and save designations");
        	System.out.println("data we are getting" + json);
            employeeProfileService.parseAndSaveDesignations(json);
            return ResponseEntity.ok("Designation data parsed and saved successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while parsing and saving data: " + e.getMessage());
        }
    }
    
    @PostMapping("/save-category")
    public ResponseEntity<String> saveAndParseCategory(@RequestBody JsonNode json){
        try {
        	System.out.println("Inside parse and save Categories");
        	System.out.println("data we are getting " + json);
            employeeProfileService.parseAndSaveCategories(json);
            return ResponseEntity.ok("Category data parsed and saved successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while parsing and saving data: " + e.getMessage());
        }
    }
    
    @PostMapping("/save-marital-status")
    public ResponseEntity<String> saveAndParseMaritalStatus(@RequestBody JsonNode json){
        try {
        	System.out.println("Inside Parse and Save Marital Status");
        	System.out.println("data we are getting " + json);
            employeeProfileService.parseAndSaveMaritalStatus(json);
            return ResponseEntity.ok("Marital Status data parsed and saved successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while parsing and saving marital status: " + e.getMessage());
        }
    }
    
    @PostMapping("/save-cadre")
    public ResponseEntity<String> saveAndParseCadre(@RequestBody JsonNode json){
        try {
        	System.out.println("Inside Parse and Save Cadre");
        	System.out.println("data we are getting " + json);
            employeeProfileService.parseAndSaveCadre(json);
            return ResponseEntity.ok("Cadre data parsed and saved successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while parsing and saving Cadre: " + e.getMessage());
        }
    }
    
    @PostMapping("/save-sub-cadre")
    public ResponseEntity<String> saveAndParseSubCadre(@RequestBody JsonNode json){
        try {
        	System.out.println("Inside Parse and Save SubCadre");
        	System.out.println("data we are getting " + json);
            employeeProfileService.parseAndSaveSubCadre(json);
            return ResponseEntity.ok("SubCadre data parsed and saved successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while parsing and saving SubCadre: " + e.getMessage());
        }
    }
    
    @PostMapping("/save-blood-group")
    public ResponseEntity<String> saveAndParseBloodGroup(@RequestBody JsonNode json){
        try {
        	System.out.println("Inside Parse and Save Blood Group");
        	System.out.println("data we are getting " + json);
            employeeProfileService.parseAndSaveBloodGroup(json);
            return ResponseEntity.ok("Blood Group data parsed and saved successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while parsing and saving Blood Group: " + e.getMessage());
        }
    }
    
    @PostMapping("/save-exp-sector")
    public ResponseEntity<String> saveAndParseExpSector(@RequestBody JsonNode json){
        try {
        	System.out.println("Inside Parse and Save Experience And Sector");
        	System.out.println("data we are getting " + json);
            employeeProfileService.parseAndSaveExperienceSector(json);
            return ResponseEntity.ok("Experience And Sector data parsed and saved successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while parsing and saving Experience And Sector: " + e.getMessage());
        }
    }
    
    @PostMapping("/save-lang-fluency")
    public ResponseEntity<String> saveAndParseLangFluency(@RequestBody JsonNode json){
        try {
        	System.out.println("Inside Parse and Save Language Fluency");
        	System.out.println("data we are getting " + json);
            employeeProfileService.parseAndSaveLangFluency(json);
            return ResponseEntity.ok("Language Fluency data parsed and saved successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while parsing and saving Language Fluency: " + e.getMessage());
        }
    }
    
    @PostMapping("/save-passing-year")
    public ResponseEntity<String> saveAndParsePassingYear(@RequestBody JsonNode json){
        try {
        	System.out.println("Inside Parse and Save Passing Year");
        	System.out.println("data we are getting " + json);
            employeeProfileService.parseAndSavePassingYear(json);
            return ResponseEntity.ok("PassingYear data parsed and saved successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while parsing and saving PassingYear Fluency: " + e.getMessage());
        }
    }
    
    @PostMapping("/save-religion")
    public ResponseEntity<String> saveAndParseReligion(@RequestBody JsonNode json){
        try {
        	System.out.println("Inside Parse and Save Religion");
        	System.out.println("data we are getting " + json);
            employeeProfileService.parseAndSaveReligion(json);
            return ResponseEntity.ok("Religion data parsed and saved successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while parsing and saving Religion: " + e.getMessage());
        }
    }
    
    @PostMapping("/save-salutation")
    public ResponseEntity<String> saveAndParseSalutation(@RequestBody JsonNode json){
        try {
        	System.out.println("Inside Parse and Save Salutation");
        	System.out.println("data we are getting " + json);
            employeeProfileService.parseAndSaveSalutation(json);
            return ResponseEntity.ok("Salutation data parsed and saved successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while parsing and saving Salutation: " + e.getMessage());
        }
    }
    
    @PostMapping("/save-district")
    public ResponseEntity<String> saveAndParseDistrict(@RequestBody JsonNode json){
        try {
        	System.out.println("Inside Parse and Save District");
        	System.out.println("data we are getting " + json);
            employeeProfileService.parseAndSaveDistrict(json);
            return ResponseEntity.ok("District data parsed and saved successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while parsing and saving District: " + e.getMessage());
        }
    }
    
    @PostMapping("/save-state")
    public ResponseEntity<String> saveAndParseState(@RequestBody JsonNode json){
        try {
        	System.out.println("Inside Parse and Save State");
        	System.out.println("data we are getting " + json);
            employeeProfileService.parseAndSaveState(json);
            return ResponseEntity.ok("State data parsed and saved successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while parsing and saving State: " + e.getMessage());
        }
    }
    
    @PostMapping("/save-posting-type-service")
    public ResponseEntity<String> saveAndParsePostingTypeService(@RequestBody JsonNode json){
        try {
        	System.out.println("Inside Parse and Save PostingTypeSector");
        	System.out.println("data we are getting " + json);
            employeeProfileService.parseAndSavePostingTypeService(json);
            return ResponseEntity.ok("PostingTypeSector data parsed and saved successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while parsing and saving PostingTypeSector: " + e.getMessage());
        }
    }
}
