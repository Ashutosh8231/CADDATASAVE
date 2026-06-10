package com.cag.datasave.service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.web.multipart.MultipartFile;

import com.cag.datasave.DemoApplication;
import com.cag.datasave.controller.DataSaveController;
import com.cag.datasave.model.bio.*;
import com.cag.datasave.repository.*;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Row;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.DateUtil;

@Service
@Transactional
public class EmployeeProfileService {

//    private final DataSaveController dataSaveController;
	
    private final DemoApplication demoApplication;
    
    @Autowired
    private AwardsRepository awardRepository;
    
    @Autowired
    private TrainingRepository trainingRepository;
    
    @Autowired
    private ExperienceBioRepository experienceRepository;
    
    @Autowired
    private QualificationRepository qualificationRepository;
    
    @Autowired
    private ServiceDetailRepository serviceDetailRepository;
    
    @Autowired
    private LanguageRepository languageRepository;
    
    @Autowired
    private AddressRepository addressRepository;
    
    @Autowired
    private EmployeeRepository employeeRepository;
    
    @Autowired
    private AugtxWfoRepository augtxWfoRepository;
    
    @Autowired
    private HRMSSBOOKRepository hrmssbookRepository; 
    
    @Autowired
    private HRMSNJOINRepository hrmsnjoinRepository;
    
    @Autowired 
    private AugmsDesignationRepository augmsDesignationRepository;
    
    @Autowired
    private HrmsCategoryRepository hrmsCategoryRepository;
    
    @Autowired
    private MaritalStatusRepository maritalStatusRepository;
    
    @Autowired
    private LanguageMasterRepository languageMasterRepository;
    
    @Autowired
    private CadreRepository cadreRepository;
    
    @Autowired
    private SubCadreRepository subCadreRepository;
    
    @Autowired
    private BloodGroupRepository bloodGroupRepository;
    
    @Autowired
    private ExperienceSectorRepository experienceSectorRepository;
    
    @Autowired
    private LanguageFluencyRepository languageFluencyRepository;
    
    @Autowired
    private PassingYearRepository passingYearRepository;
    
    @Autowired
    private ReligionRepository religionRepository;
    
    @Autowired
    private SalutationRepository salutationRepository;
    
    @Autowired
    private DistrictRepository districtRepository;
    
    @Autowired
    private StateRepository stateRepository;
    
    @Autowired
    private PostingTypeServiceRepository postingTypeServiceRepository;
    
    @Autowired
    private AugumentUserRepository augumentUserRepository;
    
    @Autowired
    private EmployeeServiceHistoryRepository employeeServiceHistoryRepository;
    
    @Autowired
    private EmployeeIdentificationRepository employeeIdentificationRepository;
    
    @Autowired
    private AugumentOURepository augumentOURepository;
    
    private PlatformTransactionManager platformTransactionManager;
    
    private TransactionTemplate transactionTemplate;
    
 
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    EmployeeProfileService(DemoApplication demoApplication) {
        this.demoApplication = demoApplication;
    }

    @Transactional
    public void parseAndSaveNew23(JsonNode json, List<String> emailList) {

        System.out.println("Inside parse and save method ");

        // normalize email list once
        Set<String> emailSet = emailList.stream()
                .filter(Objects::nonNull)
                .map(String::toLowerCase)
                .collect(Collectors.toSet());

        try {
            ObjectMapper mapper = new ObjectMapper();

            JsonNode dataArray = json.get("data");
            if (dataArray == null || !dataArray.isArray() || dataArray.isEmpty()) {
                throw new RuntimeException("No employee data found in JSON");
            }

            for (JsonNode dataNode : dataArray) {

                // -------- EMAIL EXTRACTION & FILTER --------
                JsonNode permanentAddr =
                        dataNode.path("emp_address")
                                .path("permanent_address");

                if (!permanentAddr.isArray() || permanentAddr.isEmpty()) {
                    continue;
                }

                String email =
                        permanentAddr.get(0)
                                .path("email_id")
                                .asText(null);

                if (email == null || !emailSet.contains(email.toLowerCase())) {
                    continue; // ❌ skip non-matching employee
                }
            // we assume personal_detail is required to get empCode
            String uniqueWfoId = "NEWSERVICEBOOK" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
            String uniqueNjId = "NEWJOINING" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

            String empCodeNewAutoIncremented = null; 
            String empCodeNew=null;
            String firstName = null;
            String lastName = null;
            String fullName = null;
            String password=null;
            Date joiningDate = null;
            String designationId=null;
            String OUID="1";
            Date dob1 = null;
            Date retirementDate1 = null;
          ///  String email=null;
            JsonNode personalDetails = dataNode.get("personal_detail");
            if (personalDetails != null && personalDetails.isArray() && personalDetails.size() > 0) {
                JsonNode pd = personalDetails.get(0);
                Long empCodeNewBeforeConvertingToString  = employeeRepository.findNextEmployeeId();
                System.out.println("empCodeNewBeforeConvertingToString "+ empCodeNewBeforeConvertingToString);
                empCodeNewAutoIncremented=String.valueOf(empCodeNewBeforeConvertingToString);
                empCodeNew = pd.get("emp_code_new").asText();
                firstName = pd.get("first_name").asText();
                lastName = pd.get("last_name").asText();
                fullName = firstName + " " + lastName;
                password= firstName+lastName;

                System.out.println("Fullname and employee code " +fullName + empCodeNew);
                if (pd.hasNonNull("dob")) {
                     dob1 = sdf.parse(pd.get("dob").asText());

                    LocalDate dobLocal = dob1.toInstant()
                                            .atZone(ZoneId.systemDefault())
                                            .toLocalDate();

                    LocalDate retirementLocal1 = dobLocal.plusYears(60);

                     retirementDate1 = Date.from(
                            retirementLocal1.atStartOfDay(ZoneId.systemDefault()).toInstant()
                    );

                    System.out.println("DOB: " + dob1 + " | Retirement Date: " + retirementDate1);
                }}
             permanentAddr = dataNode.path("emp_address").path("permanent_address").get(0);
             email = permanentAddr.path("email_id").asText(null);
            JsonNode awards = dataNode.get("awards");
            System.out.println("Awards "+ awards);
            if (awards != null && awards.isArray()) {
                for (JsonNode a : awards) {
                	Long nextId = awardRepository.findMaxId() + 1;
                	System.out.println(nextId + " nextId");
                	
                    AwardsBio entity = new AwardsBio();
                    System.out.println("Inside saving awards ");
                	entity.setId(nextId);

                    entity.setDescription(a.path("area").asText(null));
                    entity.setName(a.path("name").asText(null));
                    entity.setType(a.path("type").asText(null));
                    if (a.hasNonNull("year")) {
                        entity.setYear(Integer.parseInt(a.get("year").asText()));
                    }
                    entity.setAwardedBy(a.path("publisher").asText(null));
                    entity.setEmployeeId(empCodeNewAutoIncremented);
                    
                    System.out.println("Next ID = " + nextId + " set in entity = " + entity.getId());
    
                    System.out.println("after seting awards fields ");
                    try {
                        awardRepository.saveAndFlush(entity);
                        System.out.println("Award saved successfully for Employee ID: " + empCodeNew);
                    } catch (Exception e) {
                        System.err.println("Error saving Award for Employee ID: " + empCodeNew);
                        e.printStackTrace(); 
                        throw e; 
                    }
                }
            }

            JsonNode training = dataNode.get("training");
            System.out.println("Training :"+ training);
            if (training != null && training.isArray()) {
                for (JsonNode t : training) {
                	Long nextId = trainingRepository.findMaxId() + 1;
                	System.out.println(nextId + " nextId");
                    TrainingBio entity = new TrainingBio();
                    entity.setRowId(String.valueOf(nextId));
                    entity.setCoursePurpose(t.path("name").asText(null));
                    entity.setRemarks(entity.getRemarks());
                    entity.setFromDate(t.path("from_date").asText(null));
                    entity.setToDate(t.path("to_date").asText(null));
                    entity.setEmployeeId(empCodeNewAutoIncremented);
                    entity.setEmployeeName(fullName);
                    trainingRepository.saveAndFlush(entity);
                }
            }

            JsonNode experience = dataNode.get("experience");
            if (experience != null && experience.isArray()) {
                for (JsonNode e : experience) {
                    ExperienceBio entity = new ExperienceBio();
//                	Long nextId = experienceRepository.findMaxId() + 1;
//                	System.out.println(nextId + " nextId");
                    
                    try {
                        Date fromDate = e.hasNonNull("from") ? sdf.parse(e.get("from").asText()) : null;
                        joiningDate=fromDate;
                        Date toDate = e.hasNonNull("to") ? sdf.parse(e.get("to").asText()) : null;
                        entity.setFromDate(fromDate);
                        entity.setToDate(toDate);
                        entity.setCreatedBy("ADMIN");
                        entity.setCreatedOn(new Date());
                        entity.setStateId("SAVED");
                    } catch (ParseException ex) {
                        ex.printStackTrace();
                    }
//                    entity.setExperienceId(nextId);
                    entity.setLocation(e.path("location").asText(null));
                    entity.setMinistry(e.path("ministry").asText(null));
                    entity.setMajorExp(e.path("major_exp").asText(null));
                    entity.setMinorExp(e.path("minor_exp").asText(null));
                    entity.setDepartment(e.path("department").asText(null));
                    entity.setDesignation(e.path("designation").asText(null));
                    entity.setPostingType(e.path("posting_type").asText(null));
                    entity.setEmployeeId(empCodeNewAutoIncremented);
                    
                    
                    experienceRepository.saveAndFlush(entity);
                }
            }

            //  Save Addresses
            JsonNode empAddress = dataNode.get("emp_address");
            if (empAddress != null) {
                JsonNode present = empAddress.get("present_address");
                if (present != null && present.isArray()) {
                    for (JsonNode addr : present) {
                    	Long nextId = addressRepository.findMaxId() + 1;
                    	System.out.println(nextId + " nextId");
                        EmployeeAddressBio entity = new EmployeeAddressBio();
                        entity.setId(nextId);
                        entity.setScjStatId(addr.path("state").asText(null));
                        entity.setPincode(addr.path("pincode").asText(null));
                        entity.setDistrict(addr.path("district").asText(null));
                        entity.setAddress(addr.path("address_1").asText(null));
                        entity.setEmployeeId(empCodeNewAutoIncremented);
                        entity.setAddressTypeId(15);
                        addressRepository.saveAndFlush(entity);
                    }
                }
                JsonNode permanent = empAddress.get("permanent_address");
                if (permanent != null && permanent.isArray()) {
                    for (JsonNode addr : permanent) {
                    	Long nextId = addressRepository.findMaxId() + 1;
                    	System.out.println(nextId + " nextId");
                        EmployeeAddressBio entity = new EmployeeAddressBio();
                        entity.setId(nextId);
                        entity.setScjStatId(addr.path("state").asText(null));
                        entity.setPincode(addr.path("pincode").asText(null));
                        entity.setDistrict(addr.path("district").asText(null));
                        entity.setAddress(addr.path("address_1").asText(null));
                        entity.setMobileNo(addr.path("mobile_no").asText(null));
                        entity.setAddressTypeId(17);
                  
                        entity.setEmployeeId(empCodeNewAutoIncremented);
                        addressRepository.saveAndFlush(entity);
                    }
                }
            }

            //  Save Qualifications
            JsonNode qualifications = dataNode.get("qualifications");
            if (qualifications != null && qualifications.isArray()) {
                for (JsonNode q : qualifications) {
                	Long nextId = qualificationRepository.findMaxId() + 1;
                	System.out.println(nextId + " nextId");
                    EmpTechQualificationBio entity = new EmpTechQualificationBio();
                    entity.setId(nextId);
                    entity.setMarksObtained(q.path("division").asText(null));
                    entity.setQualifyingYear(q.path("passing_year").asInt());
                    entity.setInstituteName(q.path("university_or_board").asText(null));
                    entity.setEmployeeId(empCodeNewAutoIncremented);
                    
                    qualificationRepository.saveAndFlush(entity);
                }
            }

            //  Save Service Detail
            JsonNode serviceDetails = dataNode.get("service_detail");
            if (serviceDetails != null && serviceDetails.isArray()) {
                for (JsonNode sd : serviceDetails) {
//                	Long nextId = qualificationRepository.findMaxId() + 1;
//                	System.out.println(nextId + " nextId");
                    ServiceDetailBio entity = new ServiceDetailBio();
//                    entity.setServiceDetailId(nextId);
                    entity.setEmployeeId(empCodeNewAutoIncremented);
                //    if (sd.hasNonNull("batch")) entity.setBatch(sd.get("batch").asInt());
               //     entity.setCadre(sd.path("cadre").asText(null));
               //     if (sd.hasNonNull("service")) entity.setServiceId(sd.get("service").asLong());
                    entity.setPayEvent(sd.path("pay_event").asText(null));
                    if (sd.hasNonNull("basic_pay")) entity.setBasicPay(sd.get("basic_pay").asDouble());
                  //  if (sd.hasNonNull("designation")) entity.setDesignationId(sd.get("designation").asLong());
                    entity.setPayMatrixLevel(sd.path("pay_matrix_level").asText(null));
                    entity.setCreatedOn(new Date());
                    entity.setStateId("SAVED");
                    entity.setCreatedBy("ADMIN");
                    try {
                        if (sd.hasNonNull("pay_effective_date")) {
                            entity.setPayEffectiveDate(sdf.parse(sd.get("pay_effective_date").asText()));
                        }
                    } catch (ParseException ex) {
                        ex.printStackTrace();
                    }
                 //   if (sd.hasNonNull("min_or_dept_or_Office")) entity.setMinDeptOfficeId(sd.get("min_or_dept_or_Office").asLong());
                  //  if (sd.hasNonNull("whether_On_deputation")) entity.setWhetherOnDeputation(sd.get("whether_On_deputation").asInt());
                  //  if (sd.hasNonNull("current_nodal_officer_wise")) entity.setCurrentNodalOfficerWise(sd.get("current_nodal_officer_wise").asLong());
                    try {
                        serviceDetailRepository.saveAndFlush(entity);
                        System.out.println("Service Details saved successfully for Employee ID: " + empCodeNew);
                    } catch (Exception e) {
                        System.err.println("Error saving Service Details for Employee ID: " + empCodeNew);
                        e.printStackTrace(); 
                        throw e; 
                    }                }
            }
            
            System.out.println("SAVING Employee Service History Records data in table: ");
            JsonNode serviceDetails1 = dataNode.get("service_detail");

//            if (serviceDetails1 != null && serviceDetails1.isArray()) {
//
//                JsonNode recordToSave = null;
//
//                for (JsonNode sd : serviceDetails1) {
//                    if (!sd.hasNonNull("Pay_effective_date")) {
//                        recordToSave = sd;
//                        break; // stop after first null
//                    }
//                }
//
//                if (recordToSave == null) {
//                    for (JsonNode sd : serviceDetails1) {
//                        if (sd.hasNonNull("Pay_effective_date")) {
//                            recordToSave = sd;
//                            break; // stop after first non-null
//                        }
//                    }
//                }
//
//                if (recordToSave != null) {
//                    Long nextId = employeeServiceHistoryRepository.findMaxId() + 1;
//
//                    EmployeeServiceHistory employeeServiceHistory = new EmployeeServiceHistory();
//                    OUID=recordToSave.path("current_nodal_officer_wise").asText(null);
//                    employeeServiceHistory.setId(nextId);
//                    //employeeServiceHistory.setJoiningDate(new Date());
//                   // employeeServiceHistory.setRelievingDate(retirementDate1); 
//                    employeeServiceHistory.setEmployeeId(empCodeNewAutoIncremented);
//                    employeeServiceHistory.setToOrgUnitId(recordToSave.path("current_nodal_officer_wise").asText(null));
//                    employeeServiceHistory.setNewDesignationId(recordToSave.path("designation").asText(null));
//
//                    try {
//                        employeeServiceHistoryRepository.saveAndFlush(employeeServiceHistory);
//                        System.out.println("Saved record with ID: " + nextId + " for Employee ID: " + empCodeNew);
//                    } catch (Exception e) {
//                        System.err.println("Error saving Employee Service History for Employee ID: " + empCodeNew);
//                        e.printStackTrace();
//                        throw e;
//                    }
//                }
//            }
            if (experience != null && experience.isArray() && experience.size() > 0) {

                JsonNode selectedExp = null;
                LocalDate latestDate = null;
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

                for (JsonNode exp : experience) {

                    LocalDate candidateDate = null;

                    // ---- FROM date (highest priority) ----
                    String fromStr = exp.path("from").asText(null);
                    if (fromStr != null &&
                        !"0000-00-00".equals(fromStr) &&
                        !"1970-01-01".equals(fromStr)) {

                        try {
                            candidateDate = LocalDate.parse(fromStr, formatter);
                        } catch (Exception e) {
                            System.out.println("Invalid FROM date ignored: " + fromStr);
                        }
                    }

                    // ---- TO date (only if FROM missing) ----
                    if (candidateDate == null) {
                        String toStr = exp.path("to").asText(null);
                        if (toStr != null &&
                            !"0000-00-00".equals(toStr) &&
                            !"1970-01-01".equals(toStr)) {

                            try {
                                candidateDate = LocalDate.parse(toStr, formatter);
                            } catch (Exception e) {
                                System.out.println("Invalid TO date ignored: " + toStr);
                            }
                        }
                    }

                    // ---- Selection logic ----
                    if (selectedExp == null ||
                        (candidateDate != null &&
                         (latestDate == null || candidateDate.isAfter(latestDate)))) {

                        selectedExp = exp;
                        latestDate = candidateDate;
                    }
                }

                // ---- If everything was null but only one record exists → still insert ----
                if (selectedExp == null && experience.size() == 1) {
                    selectedExp = experience.get(0);
                    latestDate = null;
                }

                // ---- Save ----
                if (selectedExp != null) {

                    Long nextId = employeeServiceHistoryRepository.findMaxId() + 1;

                    EmployeeServiceHistory history = new EmployeeServiceHistory();
                    history.setId(nextId);
                    history.setEmployeeId(empCodeNewAutoIncremented);

                    history.setFromOrgUnitId(selectedExp.path("ministry").asText(null));
                    history.setToOrgUnitId(selectedExp.path("department").asText(null));
                    history.setNewDesignationId(selectedExp.path("designation").asText(null));

                    // FROM date
                    String fromStr = selectedExp.path("from").asText(null);
                    if (fromStr != null &&
                        !"0000-00-00".equals(fromStr) &&
                        !"1970-01-01".equals(fromStr)) {
                        history.setJoiningDate(java.sql.Date.valueOf(fromStr));
                    }

                    // TO date
                    String toStr = selectedExp.path("to").asText(null);
                    if (toStr != null &&
                        !"0000-00-00".equals(toStr) &&
                        !"1970-01-01".equals(toStr)) {
                        history.setRelievingDate(java.sql.Date.valueOf(toStr));
                    }

                    try {
                        employeeServiceHistoryRepository.saveAndFlush(history);
                        System.out.println(
                            "✅ EmployeeServiceHistory saved for empCode: " +
                            empCodeNew + " using experience logic"
                        );
                    } catch (Exception e) {
                        System.err.println(
                            "❌ Failed saving EmployeeServiceHistory for empCode: " + empCodeNew
                        );
                        e.printStackTrace();
                    }
                }
            }




//Save Personal Details and Languages
            if (personalDetails != null && personalDetails.isArray()) {
                for (JsonNode pd : personalDetails) {
                	System.out.println("Inside Saving Personal Details ");
                    EmployeeBio entity = new EmployeeBio();
                    EmployeeIdentification employeeIdentification = new EmployeeIdentification();
                    Long nextId = employeeIdentificationRepository.findMaxId() + 1;
                    Long gender = (pd.path("gender").asText("").equalsIgnoreCase("Male") ? 1L : 2L);
                    try {
                        if (pd.hasNonNull("dob")) {
                            Date dob = sdf.parse(pd.get("dob").asText());
                            entity.setDob(dob);

                            LocalDate dobLocal = dob.toInstant()
                                                    .atZone(ZoneId.systemDefault())
                                                    .toLocalDate();

                            LocalDate retirementLocal = dobLocal.plusYears(60);

                            Date retirementDate = Date.from(
                                    retirementLocal.atStartOfDay(ZoneId.systemDefault()).toInstant()
                            );

                            entity.setRetirementDate(retirementDate);
                            System.out.println("DOB: " + dob + " | Retirement Date: " + retirementDate);
                        }
                    } catch (ParseException ex) {
                        ex.printStackTrace();
                    }

                    System.out.println("Full name " + fullName);
                    try{
                    entity.setEmployeeName(fullName);
                    entity.setSysObject("N"); 
                    entity.setOuId(OUID); //setting the OUID same as service details where pay_effective_data is NULL
                    entity.setSexId(gender);   
                    entity.setMiddleNameEn(pd.path("middle").asText(null));
                    entity.setPanNumber(pd.path("pan_no").asText(null));
                    if (pd.hasNonNull("religion")) entity.setReligionId(pd.get("religion").asLong());
                    entity.setLastNameEn(pd.path("last_name").asText(null));
                    entity.setFirstNameEn(pd.path("first_name").asText(null));
                    if (pd.hasNonNull("salutation")) entity.setSalutationId(pd.get("salutation").asLong());
                    entity.setStateId("SAVED");
                    if (pd.hasNonNull("blood_group")) entity.setBloodGroupId(pd.get("blood_group").asLong());
                    if (pd.hasNonNull("emp_height")) entity.setHeightCm(pd.get("emp_height").asText());
                    entity.setFatherName(pd.path("father_name").asText(null));
                    entity.setMotherName(pd.path("mother_name").asText(null));
                    entity.setEmployeeId(empCodeNewAutoIncremented);
                    entity.setEmpCode(pd.path("emp_code_new").asText(null));
                    entity.setCreatedOn(new Date());
                    entity.setCreatedBy("ADMIN");
                    entity.setIsActive("Y");
                    entity.setEmployeeStatusId((long)1);
                    entity.setEmployeeTypeId((long)1); 
                    entity.setEmailId(email);

                    if (pd.hasNonNull("mother_tongue")) {
                        Long langId = languageMasterRepository.findLangIdByLangName(pd.get("mother_tongue").asText());
                        entity.setMotherTongueId(String.valueOf(langId));
                    }
                    
                    employeeIdentification.setId(nextId);
                    employeeIdentification.setEmployeeId(empCodeNewAutoIncremented);
                    employeeIdentification.setIdentificationMark(pd.path("identification_mark").asText(null));
                    
                    if (pd.hasNonNull("marital_status")) entity.setMaritalStatusId(pd.get("marital_status").asLong());
                    }
                    catch (Exception e) {
                    	 System.err.println("Error saving Employee details for Employee ID: " + empCodeNew);
                         e.printStackTrace(); 
                         throw e; 
					}
                    try {
                        employeeRepository.saveAndFlush(entity);
                        employeeIdentificationRepository.saveAndFlush(employeeIdentification);
                        System.out.println("Employee details  saved successfully for Employee ID: " + empCodeNew);
                    } catch (Exception e) {
                        System.err.println("Error saving Employee details for Employee ID: " + empCodeNew);
                        e.printStackTrace(); // full stack trace
                        throw e; // optional: rethrow to propagate
                    }
                    // Save languages under personal_detail
                    JsonNode languages = pd.get("languages");
                    if (languages != null && languages.isArray()) {
                        for (JsonNode lang : languages) {
                        	Long nextId1 = languageRepository.findMaxId() + 1;
//                        	Long nextId = qualificationRepository.findMaxId() + 1;
//                        	System.out.println(nextId + " nextId");
                            LanguageBio langEntity = new LanguageBio();
//                            langEntity.setLangId(nextId);
                            langEntity.setEmployeeId(empCodeNewAutoIncremented);
                            if (lang.hasNonNull("read")) langEntity.setReadLevel(lang.get("read").asInt());
                            if (lang.hasNonNull("speak")) langEntity.setSpeakLevel(lang.get("speak").asInt());
                            if (lang.hasNonNull("write")) langEntity.setWriteLevel(lang.get("write").asInt());
                            langEntity.setLanguageKnown(lang.path("language_known").asText(null));
                            langEntity.setCreatedOn(new Date());
                            langEntity.setLangId(nextId1);
                            langEntity.setStartDate(new Date());
                            langEntity.setCreatedBy("ADMIN");
                            languageRepository.saveAndFlush(langEntity);
                        }
                    }
                  }
                }
             //After successfully saving data for the user
            //String uniqueWfoId = "NEWSERVICEBOOK" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

            AugtxWfo wfo = new AugtxWfo();
            wfo.setWfoId(uniqueWfoId);
            wfo.setGroupId("GSIGROUP");
            wfo.setProcessId("NEWSERVICEBOOK");
            wfo.setProcessVersion(1);
            wfo.setBoDefnId("NEWSERVICEBOOKBO");
            wfo.setBoVersion(1); // assuming always 1
            wfo.setStateName("Approved");
            wfo.setActivityStatus("UNCLAIMED");
            wfo.setActivityId("SAVE");
            wfo.setActivityName("Save");
            wfo.setCreatedBy("100322");
            wfo.setIsClosed("N");
            wfo.setCreationTime(new Date());
            wfo.setStateId("APPROVED");

            augtxWfoRepository.saveAndFlush(wfo);

            System.out.println("✅ AUGTX_WFO entry created with WFOID = " + uniqueWfoId);
            
         //  Save into TT_HRMS_SBOOK
            System.out.println("SAVING HRMSSOOK RECORDS IN THE TABLE");
//            String uniqueNjId = "NEWJOINING" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

            HRMSSBOOK sbook = new HRMSSBOOK();
            sbook.setWfoid(uniqueWfoId);  // same as AUGTX_WFO WFOID
            sbook.setEmployeeId(empCodeNewAutoIncremented); // employeeId you generated
            sbook.setNewJoiningId(uniqueNjId); // derive new joining ID
            sbook.setJustification("DATA MIGRATION");

            hrmssbookRepository.saveAndFlush(sbook);
            System.out.println("✅ TT_HRMS_SBOOK entry created with WFOID = " + uniqueWfoId + " and EmployeeID = " + empCodeNewAutoIncremented);

            
            System.out.println("SAVING NJOIN Records data in table: ");
            HRMSNJOIN nJoin = new HRMSNJOIN();
            nJoin.setWfoId(uniqueNjId);
            hrmsnjoinRepository.saveAndFlush(nJoin);

            System.out.println("✅ TT_HRMS_NJOIN entry created with WFOID = " + uniqueWfoId + " and EmployeeID = " + empCodeNewAutoIncremented);
            
            System.out.println("SAVING AUGMS_USER Records data in table: ");
            AugumentUser augumentUser = new AugumentUser();
            augumentUser.setUserId(empCodeNewAutoIncremented);
            augumentUser.setUserPassword(password+"@123");
            augumentUser.setAliasName(fullName);
            augumentUser.setIsActive("Y");
            augumentUser.setUserHandle("ADMIN");
            augumentUser.setCategoryId("EMPLOYEE");
            augumentUser.setOuId(OUID);
            augumentUser.setSysObject("N");
            augumentUser.setCostPerHour(12.3);
            augumentUser.setUsrBrkStatus("N");
            augumentUser.setUserStatus("ACTIVE");
            augumentUser.setStateId("SAVED");
            augumentUser.setCreatedBy("ADMIN");
            augumentUser.setCreatedOn(new Date());
            augumentUser.setEmailId(email);
            try {
            	augumentUserRepository.saveAndFlush(augumentUser);
                System.out.println("augumentUser saved successfully for Employee ID: " + empCodeNew);
            } catch (Exception e) {
                System.err.println("Error saving augumentUser for Employee ID: " + empCodeNew);
                e.printStackTrace(); 
                throw e; 
            }
            System.out.println("✅ AUGMS_USER entry created and EmployeeID = " + empCodeNewAutoIncremented);


            }

        } catch (Exception e) {
            throw new RuntimeException("❌ Error parsing and saving Employee Profile JSON", e);
    }
}

    
    //SAVE THE EMPLOYEE DETAILS AND ALSO ADD DETAILS IN AUGXWFO,HRMS-SBOOK,HRMS-NJOIN
    @Transactional
    public void parseAndSave(JsonNode json) {
    	System.out.println("Inside parse and save method ");
        try {
            ObjectMapper mapper = new ObjectMapper();
//            JsonNode root = mapper.(json);
            JsonNode dataArray = json.get("data");
            if (dataArray == null || !dataArray.isArray() || dataArray.isEmpty()) {
                throw new RuntimeException("No employee data found in JSON");
            }
            for (JsonNode dataNode : dataArray) {
            // we assume personal_detail is required to get empCode
            String uniqueWfoId = "NEWSERVICEBOOK" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
            String uniqueNjId = "NEWJOINING" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

            String empCodeNewAutoIncremented = null; 
            String empCodeNew=null;
            String firstName = null;
            String lastName = null;
            String fullName = null;
            String password=null;
            Date joiningDate = null;
            String designationId=null;
            String OUID="1";
            Date dob1 = null;
            Date retirementDate1 = null;
            String email=null;
            JsonNode personalDetails = dataNode.get("personal_detail");
            if (personalDetails != null && personalDetails.isArray() && personalDetails.size() > 0) {
                JsonNode pd = personalDetails.get(0);
                Long empCodeNewBeforeConvertingToString  = employeeRepository.findNextEmployeeId();
                System.out.println("empCodeNewBeforeConvertingToString "+ empCodeNewBeforeConvertingToString);
                empCodeNewAutoIncremented=String.valueOf(empCodeNewBeforeConvertingToString);
                empCodeNew = pd.get("emp_code_new").asText();
                firstName = pd.get("first_name").asText();
                lastName = pd.get("last_name").asText();
                fullName = firstName + " " + lastName;
                password= firstName+lastName;

                System.out.println("Fullname and employee code " +fullName + empCodeNew);
                if (pd.hasNonNull("dob")) {
                     dob1 = sdf.parse(pd.get("dob").asText());

                    LocalDate dobLocal = dob1.toInstant()
                                            .atZone(ZoneId.systemDefault())
                                            .toLocalDate();

                    LocalDate retirementLocal1 = dobLocal.plusYears(60);

                     retirementDate1 = Date.from(
                            retirementLocal1.atStartOfDay(ZoneId.systemDefault()).toInstant()
                    );

                    System.out.println("DOB: " + dob1 + " | Retirement Date: " + retirementDate1);
                }}
            JsonNode permanentAddr = dataNode.path("emp_address").path("permanent_address").get(0);
             email = permanentAddr.path("email_id").asText(null);
            JsonNode awards = dataNode.get("awards");
            System.out.println("Awards "+ awards);
            if (awards != null && awards.isArray()) {
                for (JsonNode a : awards) {
                	Long nextId = awardRepository.findMaxId() + 1;
                	System.out.println(nextId + " nextId");
                	
                    AwardsBio entity = new AwardsBio();
                    System.out.println("Inside saving awards ");
                	entity.setId(nextId);

                    entity.setDescription(a.path("area").asText(null));
                    entity.setName(a.path("name").asText(null));
                    entity.setType(a.path("type").asText(null));
                    if (a.hasNonNull("year")) {
                        entity.setYear(Integer.parseInt(a.get("year").asText()));
                    }
                    entity.setAwardedBy(a.path("publisher").asText(null));
                    entity.setEmployeeId(empCodeNewAutoIncremented);
                    
                    System.out.println("Next ID = " + nextId + " set in entity = " + entity.getId());
    
                    System.out.println("after seting awards fields ");
                    try {
                        awardRepository.saveAndFlush(entity);
                        System.out.println("Award saved successfully for Employee ID: " + empCodeNew);
                    } catch (Exception e) {
                        System.err.println("Error saving Award for Employee ID: " + empCodeNew);
                        e.printStackTrace(); 
                        throw e; 
                    }
                }
            }

            JsonNode training = dataNode.get("training");
            System.out.println("Training :"+ training);
            if (training != null && training.isArray()) {
                for (JsonNode t : training) {
                	Long nextId = trainingRepository.findMaxId() + 1;
                	System.out.println(nextId + " nextId");
                    TrainingBio entity = new TrainingBio();
                    entity.setRowId(String.valueOf(nextId));
                    entity.setCoursePurpose(t.path("name").asText(null));
                    entity.setRemarks(entity.getRemarks());
                    entity.setFromDate(t.path("from_date").asText(null));
                    entity.setToDate(t.path("to_date").asText(null));
                    entity.setEmployeeId(empCodeNewAutoIncremented);
                    entity.setEmployeeName(fullName);
                    trainingRepository.saveAndFlush(entity);
                }
            }

            JsonNode experience = dataNode.get("experience");
            if (experience != null && experience.isArray()) {
                for (JsonNode e : experience) {
                    ExperienceBio entity = new ExperienceBio();
//                	Long nextId = experienceRepository.findMaxId() + 1;
//                	System.out.println(nextId + " nextId");
                    
                    try {
                        Date fromDate = e.hasNonNull("from") ? sdf.parse(e.get("from").asText()) : null;
                        joiningDate=fromDate;
                        Date toDate = e.hasNonNull("to") ? sdf.parse(e.get("to").asText()) : null;
                        entity.setFromDate(fromDate);
                        entity.setToDate(toDate);
                        entity.setCreatedBy("ADMIN");
                        entity.setCreatedOn(new Date());
                        entity.setStateId("SAVED");
                    } catch (ParseException ex) {
                        ex.printStackTrace();
                    }
//                    entity.setExperienceId(nextId);
                    entity.setLocation(e.path("location").asText(null));
                    entity.setMinistry(e.path("ministry").asText(null));
                    entity.setMajorExp(e.path("major_exp").asText(null));
                    entity.setMinorExp(e.path("minor_exp").asText(null));
                    entity.setDepartment(e.path("department").asText(null));
                    entity.setDesignation(e.path("designation").asText(null));
                    entity.setPostingType(e.path("posting_type").asText(null));
                    entity.setEmployeeId(empCodeNewAutoIncremented);
                    
                    
                    experienceRepository.saveAndFlush(entity);
                }
            }

            //  Save Addresses
            JsonNode empAddress = dataNode.get("emp_address");
            if (empAddress != null) {
                JsonNode present = empAddress.get("present_address");
                if (present != null && present.isArray()) {
                    for (JsonNode addr : present) {
                    	Long nextId = addressRepository.findMaxId() + 1;
                    	System.out.println(nextId + " nextId");
                        EmployeeAddressBio entity = new EmployeeAddressBio();
                        entity.setId(nextId);
                        entity.setScjStatId(addr.path("state").asText(null));
                        entity.setPincode(addr.path("pincode").asText(null));
                        entity.setDistrict(addr.path("district").asText(null));
                        entity.setAddress(addr.path("address_1").asText(null));
                        entity.setEmployeeId(empCodeNewAutoIncremented);
                        entity.setAddressTypeId(15);
                        addressRepository.saveAndFlush(entity);
                    }
                }
                JsonNode permanent = empAddress.get("permanent_address");
                if (permanent != null && permanent.isArray()) {
                    for (JsonNode addr : permanent) {
                    	Long nextId = addressRepository.findMaxId() + 1;
                    	System.out.println(nextId + " nextId");
                        EmployeeAddressBio entity = new EmployeeAddressBio();
                        entity.setId(nextId);
                        entity.setScjStatId(addr.path("state").asText(null));
                        entity.setPincode(addr.path("pincode").asText(null));
                        entity.setDistrict(addr.path("district").asText(null));
                        entity.setAddress(addr.path("address_1").asText(null));
                        entity.setMobileNo(addr.path("mobile_no").asText(null));
                        entity.setAddressTypeId(17);
                  
                        entity.setEmployeeId(empCodeNewAutoIncremented);
                        addressRepository.saveAndFlush(entity);
                    }
                }
            }

            //  Save Qualifications
            JsonNode qualifications = dataNode.get("qualifications");
            if (qualifications != null && qualifications.isArray()) {
                for (JsonNode q : qualifications) {
                	Long nextId = qualificationRepository.findMaxId() + 1;
                	System.out.println(nextId + " nextId");
                    EmpTechQualificationBio entity = new EmpTechQualificationBio();
                    entity.setId(nextId);
                    entity.setMarksObtained(q.path("division").asText(null));
                    entity.setQualifyingYear(q.path("passing_year").asInt());
                    entity.setInstituteName(q.path("university_or_board").asText(null));
                    entity.setEmployeeId(empCodeNewAutoIncremented);
                    
                    qualificationRepository.saveAndFlush(entity);
                }
            }

            //  Save Service Detail
            JsonNode serviceDetails = dataNode.get("service_detail");
            if (serviceDetails != null && serviceDetails.isArray()) {
                for (JsonNode sd : serviceDetails) {
//                	Long nextId = qualificationRepository.findMaxId() + 1;
//                	System.out.println(nextId + " nextId");
                    ServiceDetailBio entity = new ServiceDetailBio();
//                    entity.setServiceDetailId(nextId);
                    entity.setEmployeeId(empCodeNewAutoIncremented);
                //    if (sd.hasNonNull("batch")) entity.setBatch(sd.get("batch").asInt());
               //     entity.setCadre(sd.path("cadre").asText(null));
               //     if (sd.hasNonNull("service")) entity.setServiceId(sd.get("service").asLong());
                    entity.setPayEvent(sd.path("pay_event").asText(null));
                    if (sd.hasNonNull("basic_pay")) entity.setBasicPay(sd.get("basic_pay").asDouble());
                  //  if (sd.hasNonNull("designation")) entity.setDesignationId(sd.get("designation").asLong());
                    entity.setPayMatrixLevel(sd.path("pay_matrix_level").asText(null));
                    entity.setCreatedOn(new Date());
                    entity.setStateId("SAVED");
                    entity.setCreatedBy("ADMIN");
                    try {
                        if (sd.hasNonNull("pay_effective_date")) {
                            entity.setPayEffectiveDate(sdf.parse(sd.get("pay_effective_date").asText()));
                        }
                    } catch (ParseException ex) {
                        ex.printStackTrace();
                    }
                 //   if (sd.hasNonNull("min_or_dept_or_Office")) entity.setMinDeptOfficeId(sd.get("min_or_dept_or_Office").asLong());
                  //  if (sd.hasNonNull("whether_On_deputation")) entity.setWhetherOnDeputation(sd.get("whether_On_deputation").asInt());
                  //  if (sd.hasNonNull("current_nodal_officer_wise")) entity.setCurrentNodalOfficerWise(sd.get("current_nodal_officer_wise").asLong());
                    try {
                        serviceDetailRepository.saveAndFlush(entity);
                        System.out.println("Service Details saved successfully for Employee ID: " + empCodeNew);
                    } catch (Exception e) {
                        System.err.println("Error saving Service Details for Employee ID: " + empCodeNew);
                        e.printStackTrace(); 
                        throw e; 
                    }                }
            }
            
            System.out.println("SAVING Employee Service History Records data in table: ");
            JsonNode serviceDetails1 = dataNode.get("service_detail");

//            if (serviceDetails1 != null && serviceDetails1.isArray()) {
//
//                JsonNode recordToSave = null;
//
//                for (JsonNode sd : serviceDetails1) {
//                    if (!sd.hasNonNull("Pay_effective_date")) {
//                        recordToSave = sd;
//                        break; // stop after first null
//                    }
//                }
//
//                if (recordToSave == null) {
//                    for (JsonNode sd : serviceDetails1) {
//                        if (sd.hasNonNull("Pay_effective_date")) {
//                            recordToSave = sd;
//                            break; // stop after first non-null
//                        }
//                    }
//                }
//
//                if (recordToSave != null) {
//                    Long nextId = employeeServiceHistoryRepository.findMaxId() + 1;
//
//                    EmployeeServiceHistory employeeServiceHistory = new EmployeeServiceHistory();
//                    OUID=recordToSave.path("current_nodal_officer_wise").asText(null);
//                    employeeServiceHistory.setId(nextId);
//                    //employeeServiceHistory.setJoiningDate(new Date());
//                   // employeeServiceHistory.setRelievingDate(retirementDate1); 
//                    employeeServiceHistory.setEmployeeId(empCodeNewAutoIncremented);
//                    employeeServiceHistory.setToOrgUnitId(recordToSave.path("current_nodal_officer_wise").asText(null));
//                    employeeServiceHistory.setNewDesignationId(recordToSave.path("designation").asText(null));
//
//                    try {
//                        employeeServiceHistoryRepository.saveAndFlush(employeeServiceHistory);
//                        System.out.println("Saved record with ID: " + nextId + " for Employee ID: " + empCodeNew);
//                    } catch (Exception e) {
//                        System.err.println("Error saving Employee Service History for Employee ID: " + empCodeNew);
//                        e.printStackTrace();
//                        throw e;
//                    }
//                }
//            }
            if (experience != null && experience.isArray() && experience.size() > 0) {

                JsonNode selectedExp = null;
                LocalDate latestDate = null;
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

                for (JsonNode exp : experience) {

                    LocalDate candidateDate = null;

                    // ---- FROM date (highest priority) ----
                    String fromStr = exp.path("from").asText(null);
                    if (fromStr != null &&
                        !"0000-00-00".equals(fromStr) &&
                        !"1970-01-01".equals(fromStr)) {

                        try {
                            candidateDate = LocalDate.parse(fromStr, formatter);
                        } catch (Exception e) {
                            System.out.println("Invalid FROM date ignored: " + fromStr);
                        }
                    }

                    // ---- TO date (only if FROM missing) ----
                    if (candidateDate == null) {
                        String toStr = exp.path("to").asText(null);
                        if (toStr != null &&
                            !"0000-00-00".equals(toStr) &&
                            !"1970-01-01".equals(toStr)) {

                            try {
                                candidateDate = LocalDate.parse(toStr, formatter);
                            } catch (Exception e) {
                                System.out.println("Invalid TO date ignored: " + toStr);
                            }
                        }
                    }

                    // ---- Selection logic ----
                    if (selectedExp == null ||
                        (candidateDate != null &&
                         (latestDate == null || candidateDate.isAfter(latestDate)))) {

                        selectedExp = exp;
                        latestDate = candidateDate;
                    }
                }

                // ---- If everything was null but only one record exists → still insert ----
                if (selectedExp == null && experience.size() == 1) {
                    selectedExp = experience.get(0);
                    latestDate = null;
                }

                // ---- Save ----
                if (selectedExp != null) {

                    Long nextId = employeeServiceHistoryRepository.findMaxId() + 1;

                    EmployeeServiceHistory history = new EmployeeServiceHistory();
                    history.setId(nextId);
                    history.setEmployeeId(empCodeNewAutoIncremented);

                    history.setFromOrgUnitId(selectedExp.path("ministry").asText(null));
                    history.setToOrgUnitId(selectedExp.path("department").asText(null));
                    history.setNewDesignationId(selectedExp.path("designation").asText(null));

                    // FROM date
                    String fromStr = selectedExp.path("from").asText(null);
                    if (fromStr != null &&
                        !"0000-00-00".equals(fromStr) &&
                        !"1970-01-01".equals(fromStr)) {
                        history.setJoiningDate(java.sql.Date.valueOf(fromStr));
                    }

                    // TO date
                    String toStr = selectedExp.path("to").asText(null);
                    if (toStr != null &&
                        !"0000-00-00".equals(toStr) &&
                        !"1970-01-01".equals(toStr)) {
                        history.setRelievingDate(java.sql.Date.valueOf(toStr));
                    }

                    try {
                        employeeServiceHistoryRepository.saveAndFlush(history);
                        System.out.println(
                            "✅ EmployeeServiceHistory saved for empCode: " +
                            empCodeNew + " using experience logic"
                        );
                    } catch (Exception e) {
                        System.err.println(
                            "❌ Failed saving EmployeeServiceHistory for empCode: " + empCodeNew
                        );
                        e.printStackTrace();
                    }
                }
            }




//Save Personal Details and Languages
            if (personalDetails != null && personalDetails.isArray()) {
                for (JsonNode pd : personalDetails) {
                	System.out.println("Inside Saving Personal Details ");
                    EmployeeBio entity = new EmployeeBio();
                    EmployeeIdentification employeeIdentification = new EmployeeIdentification();
                    Long nextId = employeeIdentificationRepository.findMaxId() + 1;
                    Long gender = (pd.path("gender").asText("").equalsIgnoreCase("Male") ? 1L : 2L);
                    try {
                        if (pd.hasNonNull("dob")) {
                            Date dob = sdf.parse(pd.get("dob").asText());
                            entity.setDob(dob);

                            LocalDate dobLocal = dob.toInstant()
                                                    .atZone(ZoneId.systemDefault())
                                                    .toLocalDate();

                            LocalDate retirementLocal = dobLocal.plusYears(60);

                            Date retirementDate = Date.from(
                                    retirementLocal.atStartOfDay(ZoneId.systemDefault()).toInstant()
                            );

                            entity.setRetirementDate(retirementDate);
                            System.out.println("DOB: " + dob + " | Retirement Date: " + retirementDate);
                        }
                    } catch (ParseException ex) {
                        ex.printStackTrace();
                    }

                    System.out.println("Full name " + fullName);
                    try{
                    entity.setEmployeeName(fullName);
                    entity.setSysObject("N"); 
                    entity.setOuId(OUID); //setting the OUID same as service details where pay_effective_data is NULL
                    entity.setSexId(gender);   
                    entity.setMiddleNameEn(pd.path("middle").asText(null));
                    entity.setPanNumber(pd.path("pan_no").asText(null));
                    if (pd.hasNonNull("religion")) entity.setReligionId(pd.get("religion").asLong());
                    entity.setLastNameEn(pd.path("last_name").asText(null));
                    entity.setFirstNameEn(pd.path("first_name").asText(null));
                    if (pd.hasNonNull("salutation")) entity.setSalutationId(pd.get("salutation").asLong());
                    entity.setStateId("SAVED");
                    if (pd.hasNonNull("blood_group")) entity.setBloodGroupId(pd.get("blood_group").asLong());
                    if (pd.hasNonNull("emp_height")) entity.setHeightCm(pd.get("emp_height").asText());
                    entity.setFatherName(pd.path("father_name").asText(null));
                    entity.setMotherName(pd.path("mother_name").asText(null));
                    entity.setEmployeeId(empCodeNewAutoIncremented);
                    entity.setEmpCode(pd.path("emp_code_new").asText(null));
                    entity.setCreatedOn(new Date());
                    entity.setCreatedBy("ADMIN");
                    entity.setIsActive("Y");
                    entity.setEmployeeStatusId((long)1);
                    entity.setEmployeeTypeId((long)1); 
                    entity.setEmailId(email);

                    if (pd.hasNonNull("mother_tongue")) {
                        Long langId = languageMasterRepository.findLangIdByLangName(pd.get("mother_tongue").asText());
                        entity.setMotherTongueId(String.valueOf(langId));
                    }
                    
                    employeeIdentification.setId(nextId);
                    employeeIdentification.setEmployeeId(empCodeNewAutoIncremented);
                    employeeIdentification.setIdentificationMark(pd.path("identification_mark").asText(null));
                    
                    if (pd.hasNonNull("marital_status")) entity.setMaritalStatusId(pd.get("marital_status").asLong());
                    }
                    catch (Exception e) {
                    	 System.err.println("Error saving Employee details for Employee ID: " + empCodeNew);
                         e.printStackTrace(); 
                         throw e; 
					}
                    try {
                        employeeRepository.saveAndFlush(entity);
                        employeeIdentificationRepository.saveAndFlush(employeeIdentification);
                        System.out.println("Employee details  saved successfully for Employee ID: " + empCodeNew);
                    } catch (Exception e) {
                        System.err.println("Error saving Employee details for Employee ID: " + empCodeNew);
                        e.printStackTrace(); // full stack trace
                        throw e; // optional: rethrow to propagate
                    }
                    // Save languages under personal_detail
                    JsonNode languages = pd.get("languages");
                    if (languages != null && languages.isArray()) {
                        for (JsonNode lang : languages) {
                        	Long nextId1 = languageRepository.findMaxId() + 1;
//                        	Long nextId = qualificationRepository.findMaxId() + 1;
//                        	System.out.println(nextId + " nextId");
                            LanguageBio langEntity = new LanguageBio();
//                            langEntity.setLangId(nextId);
                            langEntity.setEmployeeId(empCodeNewAutoIncremented);
                            if (lang.hasNonNull("read")) langEntity.setReadLevel(lang.get("read").asInt());
                            if (lang.hasNonNull("speak")) langEntity.setSpeakLevel(lang.get("speak").asInt());
                            if (lang.hasNonNull("write")) langEntity.setWriteLevel(lang.get("write").asInt());
                            langEntity.setLanguageKnown(lang.path("language_known").asText(null));
                            langEntity.setCreatedOn(new Date());
                            langEntity.setLangId(nextId1);
                            langEntity.setStartDate(new Date());
                            langEntity.setCreatedBy("ADMIN");
                            languageRepository.saveAndFlush(langEntity);
                        }
                    }
                  }
                }
             //After successfully saving data for the user
            //String uniqueWfoId = "NEWSERVICEBOOK" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

            AugtxWfo wfo = new AugtxWfo();
            wfo.setWfoId(uniqueWfoId);
            wfo.setGroupId("GSIGROUP");
            wfo.setProcessId("NEWSERVICEBOOK");
            wfo.setProcessVersion(1);
            wfo.setBoDefnId("NEWSERVICEBOOKBO");
            wfo.setBoVersion(1); // assuming always 1
            wfo.setStateName("Approved");
            wfo.setActivityStatus("UNCLAIMED");
            wfo.setActivityId("SAVE");
            wfo.setActivityName("Save");
            wfo.setCreatedBy("100322");
            wfo.setIsClosed("N");
            wfo.setCreationTime(new Date());
            wfo.setStateId("APPROVED");

            augtxWfoRepository.saveAndFlush(wfo);

            System.out.println("✅ AUGTX_WFO entry created with WFOID = " + uniqueWfoId);
            
         //  Save into TT_HRMS_SBOOK
            System.out.println("SAVING HRMSSOOK RECORDS IN THE TABLE");
//            String uniqueNjId = "NEWJOINING" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

            HRMSSBOOK sbook = new HRMSSBOOK();
            sbook.setWfoid(uniqueWfoId);  // same as AUGTX_WFO WFOID
            sbook.setEmployeeId(empCodeNewAutoIncremented); // employeeId you generated
            sbook.setNewJoiningId(uniqueNjId); // derive new joining ID
            sbook.setJustification("DATA MIGRATION");

            hrmssbookRepository.saveAndFlush(sbook);
            System.out.println("✅ TT_HRMS_SBOOK entry created with WFOID = " + uniqueWfoId + " and EmployeeID = " + empCodeNewAutoIncremented);

            
            System.out.println("SAVING NJOIN Records data in table: ");
            HRMSNJOIN nJoin = new HRMSNJOIN();
            nJoin.setWfoId(uniqueNjId);
            hrmsnjoinRepository.saveAndFlush(nJoin);

            System.out.println("✅ TT_HRMS_NJOIN entry created with WFOID = " + uniqueWfoId + " and EmployeeID = " + empCodeNewAutoIncremented);
            
            System.out.println("SAVING AUGMS_USER Records data in table: ");
            AugumentUser augumentUser = new AugumentUser();
            augumentUser.setUserId(empCodeNewAutoIncremented);
            augumentUser.setUserPassword(password+"@123");
            augumentUser.setAliasName(fullName);
            augumentUser.setIsActive("Y");
            augumentUser.setUserHandle("ADMIN");
            augumentUser.setCategoryId("EMPLOYEE");
            augumentUser.setOuId(OUID);
            augumentUser.setSysObject("N");
            augumentUser.setCostPerHour(12.3);
            augumentUser.setUsrBrkStatus("N");
            augumentUser.setUserStatus("ACTIVE");
            augumentUser.setStateId("SAVED");
            augumentUser.setCreatedBy("ADMIN");
            augumentUser.setCreatedOn(new Date());
            augumentUser.setEmailId(email);
            try {
            	augumentUserRepository.saveAndFlush(augumentUser);
                System.out.println("augumentUser saved successfully for Employee ID: " + empCodeNew);
            } catch (Exception e) {
                System.err.println("Error saving augumentUser for Employee ID: " + empCodeNew);
                e.printStackTrace(); 
                throw e; 
            }
            System.out.println("✅ AUGMS_USER entry created and EmployeeID = " + empCodeNewAutoIncremented);


            }

        } catch (Exception e) {
            throw new RuntimeException("❌ Error parsing and saving Employee Profile JSON", e);
    }
}
    

    //SAVE THE DESIGNATIONS DATA 
    @Transactional
    public void parseAndSaveDesignations(JsonNode json) {
    	System.out.println("Inside parse and save method of designations");
        try {
            ObjectMapper mapper = new ObjectMapper();
//            JsonNode root = mapper.(json);
            JsonNode dataArray = json.get("message");
            if (dataArray == null || !dataArray.isArray() || dataArray.isEmpty()) {
                throw new RuntimeException("No designation data found in JSON");
            }
            for (JsonNode dataNode : dataArray) {
            	System.out.println("Trying to save designation dataNode :"+ dataNode.path("id"));
            	
            	AugmsDesignation augmsDesignation = new AugmsDesignation();
            	augmsDesignation.setDesigId(dataNode.path("id").asText(null));
            	augmsDesignation.setDesigName(dataNode.path("category").asText(null));
            	augmsDesignation.setStateId("SAVED");
            	augmsDesignation.setCreatedBy("ADMIN");
            	augmsDesignation.setCreatedOn(new Date());
            	augmsDesignation.setStartDate(new Date());
            	
            	augmsDesignationRepository.saveAndFlush(augmsDesignation);
            }
            
    }catch(Exception ex) {
        throw new RuntimeException("Error parsing and saving Designations JSON", ex);

    }
        
}
    
    //SAVE THE CATEGORIES DATA 
    @Transactional
    public void parseAndSaveCategories(JsonNode json) {
    	System.out.println("Inside parse and save method of categories");
        try {
            ObjectMapper mapper = new ObjectMapper();
//            JsonNode root = mapper.(json);
            JsonNode dataArray = json.get("message");
            if (dataArray == null || !dataArray.isArray() || dataArray.isEmpty()) {
                throw new RuntimeException("No categories data found in JSON");
            }
            for (JsonNode dataNode : dataArray) {
            	System.out.println("Trying to save category dataNode :"+ dataNode.path("id"));
            	
            	HrmsCategory hrmsCategory = new HrmsCategory();
            	hrmsCategory.setId(dataNode.path("id").asText(null));
            	hrmsCategory.setCategoryName(dataNode.path("designation").asText(null));
            	hrmsCategory.setStatus("Y");
            	hrmsCategory.setCreatedBy("3536");
            	hrmsCategory.setCreatedOn(new Date());
            	hrmsCategory.setStateId("SAVED");
            	
            	hrmsCategoryRepository.saveAndFlush(hrmsCategory);
            }
            
    }catch(Exception ex) {
        throw new RuntimeException("❌ Error parsing and saving Categories JSON", ex);

    }
}
    
    @Transactional
    public void parseAndSaveMaritalStatus(JsonNode json) {
    	System.out.println("Inside parse and save method of Marital Status");
        try {
            ObjectMapper mapper = new ObjectMapper();
//            JsonNode root = mapper.(json);
            JsonNode dataArray = json.get("message");
            if (dataArray == null || !dataArray.isArray() || dataArray.isEmpty()) {
                throw new RuntimeException("No Marital Status data found in JSON");
            }
            for (JsonNode dataNode : dataArray) {
            	System.out.println("Trying to save Marital Status dataNode :"+ dataNode.path("id"));
            	
            	MaritalStatusMaster maritalStatus = new MaritalStatusMaster();
            	
            	maritalStatus.setMaritalStatusId(Long.valueOf(dataNode.path("id").asText()));
            	maritalStatus.setMaritalStatusName(dataNode.path("marital_status").asText(null));
            	maritalStatus.setStateId("SAVED");
            	maritalStatus.setCreatedBy("ADMIN");
            	maritalStatus.setCreatedOn(new Date());
            	
            	System.out.println("Before saveAndFlush");
            	maritalStatusRepository.saveAndFlush(maritalStatus);
            	System.out.println("After saveAndFlush");            }
            
    }catch(Exception ex) {
        throw new RuntimeException("❌ Error parsing and saving Marital Status JSON", ex);

    }
}
    
    @Transactional
    public void parseAndSaveCadre(JsonNode json) {
    	System.out.println("Inside parse and save method of Cadre");
        try {
            ObjectMapper mapper = new ObjectMapper();
//            JsonNode root = mapper.(json);
            JsonNode dataArray = json.get("message");
            if (dataArray == null || !dataArray.isArray() || dataArray.isEmpty()) {
                throw new RuntimeException("No Cadre data found in JSON");
            }
            for (JsonNode dataNode : dataArray) {
            	System.out.println("Trying to save Cadre dataNode :"+ dataNode.path("cadreid"));
            	
            	CadreMaster cadreMaster = new CadreMaster();
            	
            	cadreMaster.setCadreId(Long.valueOf(dataNode.path("cadreid").asText()));
            	cadreMaster.setCadreName(dataNode.path("cadre_name").asText(null));
            	cadreMaster.setStateId("SAVED");
            	cadreMaster.setCreatedBy("ADMIN");
            	cadreMaster.setCreatedOn(new Date());
            	
            	System.out.println("Before saveAndFlush");
            	cadreRepository.saveAndFlush(cadreMaster);
            	System.out.println("After saveAndFlush");            }
            
    }catch(Exception ex) {
        throw new RuntimeException("❌ Error parsing and saving Cadre JSON", ex);

    }
}
    
    @Transactional
    public void parseAndSaveSubCadre(JsonNode json) {
    	System.out.println("Inside parse and save method of SubCadre");
        try {
            ObjectMapper mapper = new ObjectMapper();
//            JsonNode root = mapper.(json);
            JsonNode dataArray = json.get("message");
            if (dataArray == null || !dataArray.isArray() || dataArray.isEmpty()) {
                throw new RuntimeException("No SubCadre data found in JSON");
            }
            for (JsonNode dataNode : dataArray) {
            	System.out.println("Trying to save SubCadre dataNode :"+ dataNode.path("sub_cadreid"));
            	
            	SubCadreMaster subCadreMaster = new SubCadreMaster();
            	
            	subCadreMaster.setSubCadreId(Long.valueOf(dataNode.path("sub_cadreid").asText()));
            	subCadreMaster.setSubCadreName(dataNode.path("subcadre_name").asText(null));
            	subCadreMaster.setStateId("SAVED");
            	subCadreMaster.setCreatedBy("ADMIN");
            	subCadreMaster.setCreatedOn(new Date());
            	
            	System.out.println("Before saveAndFlush");
            	subCadreRepository.saveAndFlush(subCadreMaster);
            	System.out.println("After saveAndFlush");            }
            
    }catch(Exception ex) {
        throw new RuntimeException("❌ Error parsing and saving SubCadre JSON", ex);

    }
}
    
    @Transactional
    public void parseAndSaveBloodGroup(JsonNode json) {
    	System.out.println("Inside parse and save method of BloodGroup");
        try {
            ObjectMapper mapper = new ObjectMapper();
//            JsonNode root = mapper.(json);
            JsonNode dataArray = json.get("message");
            if (dataArray == null || !dataArray.isArray() || dataArray.isEmpty()) {
                throw new RuntimeException("No BloodGroup data found in JSON");
            }
            for (JsonNode dataNode : dataArray) {
            	System.out.println("Trying to save BloodGroup dataNode :"+ dataNode.path("id"));
            	Long nextId = bloodGroupRepository.findMaxId() + 1;

            	BloodGroupMaster bloodGroupMaster = new BloodGroupMaster();
            	
            	bloodGroupMaster.setId(nextId);
            	bloodGroupMaster.setBloodGroupName(dataNode.path("blood_group").asText(null));
            	bloodGroupMaster.setBloodGroupCode(dataNode.path("id").asText(null));
            	bloodGroupMaster.setStateId("SAVED");
            	bloodGroupMaster.setCreatedBy("ADMIN");
            	bloodGroupMaster.setCreatedOn(new Date());
            	
            	System.out.println("Before saveAndFlush");
            	bloodGroupRepository.saveAndFlush(bloodGroupMaster);
            	System.out.println("After saveAndFlush");            }
            
    }catch(Exception ex) {
        throw new RuntimeException("❌ Error parsing and saving BloodGroup JSON", ex);

    }
}
    
    @Transactional
    public void parseAndSaveExperienceSector(JsonNode json) {
    	System.out.println("Inside parse and save method of Experience Sector");
        try {
            ObjectMapper mapper = new ObjectMapper();
//            JsonNode root = mapper.(json);
            JsonNode dataArray = json.get("message");
            if (dataArray == null || !dataArray.isArray() || dataArray.isEmpty()) {
                throw new RuntimeException("No Experience Sector data found in JSON");
            }
            for (JsonNode dataNode : dataArray) {
            	System.out.println("Trying to save Experience Sector dataNode :"+ dataNode.path("id"));
            	
            	ExperienceSectorMaster experienceSectorMaster = new ExperienceSectorMaster();
            	
            	experienceSectorMaster.setId(Long.valueOf(dataNode.path("id").asText()));
            	experienceSectorMaster.setExpSectorName(dataNode.path("experience_sector").asText(null));
            	experienceSectorMaster.setStateId("SAVED");
            	experienceSectorMaster.setCreatedBy("ADMIN");
            	experienceSectorMaster.setCreatedOn(new Date());
            	
            	System.out.println("Before saveAndFlush");
            	experienceSectorRepository.saveAndFlush(experienceSectorMaster);
            	System.out.println("After saveAndFlush");            }
            
    }catch(Exception ex) {
        throw new RuntimeException("❌ Error parsing and saving Experience Sector JSON", ex);
    }
}
    @Transactional
    public void parseAndSaveLangFluency(JsonNode json) {
    	System.out.println("Inside parse and save method of Lang Fluency");
        try {
            ObjectMapper mapper = new ObjectMapper();
//            JsonNode root = mapper.(json);
            JsonNode dataArray = json.get("message");
            if (dataArray == null || !dataArray.isArray() || dataArray.isEmpty()) {
                throw new RuntimeException("No Lang Fluency data found in JSON");
            }
            for (JsonNode dataNode : dataArray) {
            	System.out.println("Trying to save Lang Fluency dataNode :"+ dataNode.path("id"));
            	
            	LanguageFluencyMaster languageFluencyMaster = new LanguageFluencyMaster();
            	
            	languageFluencyMaster.setId(Long.valueOf(dataNode.path("id").asText()));
            	languageFluencyMaster.setLanguageFluency(dataNode.path("language_fluency").asText(null));
            	languageFluencyMaster.setStateId("SAVED");
            	languageFluencyMaster.setCreatedBy("ADMIN");
            	languageFluencyMaster.setCreatedOn(new Date());
            	
            	System.out.println("Before saveAndFlush");
            	languageFluencyRepository.saveAndFlush(languageFluencyMaster);
            	System.out.println("After saveAndFlush");            }
            
    }catch(Exception ex) {
        throw new RuntimeException("❌ Error parsing and saving Lang Fluency JSON", ex);

    }
}
    
    @Transactional
    public void parseAndSavePassingYear(JsonNode json) {
    	System.out.println("Inside parse and save method of Passing Year");
        try {
            ObjectMapper mapper = new ObjectMapper();
//            JsonNode root = mapper.(json);
            JsonNode dataArray = json.get("message");
            if (dataArray == null || !dataArray.isArray() || dataArray.isEmpty()) {
                throw new RuntimeException("No Passing Year data found in JSON");
            }
            for (JsonNode dataNode : dataArray) {
            	System.out.println("Trying to save Passing Year dataNode :"+ dataNode.path("id"));
            	
            	PassingYearMaster passingYearMaster = new PassingYearMaster();
            	
            	passingYearMaster.setId(Long.valueOf(dataNode.path("id").asText()));
            	passingYearMaster.setPassingYear(dataNode.path("passing_year").asText(null));
            	passingYearMaster.setStateId("SAVED");
            	passingYearMaster.setCreatedBy("ADMIN");
            	passingYearMaster.setCreatedOn(new Date());
            	
            	System.out.println("Before saveAndFlush");
            	passingYearRepository.saveAndFlush(passingYearMaster);
            	System.out.println("After saveAndFlush");            }
            
    }catch(Exception ex) {
        throw new RuntimeException("❌ Error parsing and saving Passing Year JSON", ex);

    }
}
    
    @Transactional
    public void parseAndSaveReligion(JsonNode json) {
    	System.out.println("Inside parse and save method of Religion");
        try {
            ObjectMapper mapper = new ObjectMapper();
//            JsonNode root = mapper.(json);
            JsonNode dataArray = json.get("message");
            if (dataArray == null || !dataArray.isArray() || dataArray.isEmpty()) {
                throw new RuntimeException("No Religion data found in JSON");
            }
            for (JsonNode dataNode : dataArray) {
            	System.out.println("Trying to save Religion dataNode :"+ dataNode.path("id"));
            	
            	ReligionMaster religionMaster = new ReligionMaster();
            	
            	religionMaster.setId(Long.valueOf(dataNode.path("id").asText()));
            	religionMaster.setReligionName(dataNode.path("religion").asText(null));
            	religionMaster.setStateId("SAVED");
            	religionMaster.setCreatedBy("ADMIN");
            	religionMaster.setCreatedOn(new Date());
            	
            	System.out.println("Before saveAndFlush");
            	religionRepository.saveAndFlush(religionMaster);
            	System.out.println("After saveAndFlush");            }
            
    }catch(Exception ex) {
        throw new RuntimeException("❌ Error parsing and saving Religion JSON", ex);

    }
}
    
    @Transactional
    public void parseAndSaveSalutation(JsonNode json) {
    	System.out.println("Inside parse and save method of Salutation");
        try {
            ObjectMapper mapper = new ObjectMapper();
//            JsonNode root = mapper.(json);
            JsonNode dataArray = json.get("message");
            if (dataArray == null || !dataArray.isArray() || dataArray.isEmpty()) {
                throw new RuntimeException("No Salutation data found in JSON");
            }
            for (JsonNode dataNode : dataArray) {
            	System.out.println("Trying to save Salutation dataNode :"+ dataNode.path("id"));
            	
            	SalutationMaster salutationMaster = new SalutationMaster();
            	
            	salutationMaster.setId(Long.valueOf(dataNode.path("id").asText()));
            	salutationMaster.setSalutationName(dataNode.path("salutation").asText(null));
            	salutationMaster.setStateId("SAVED");
            	salutationMaster.setCreatedBy("ADMIN");
            	salutationMaster.setCreatedOn(new Date());
            	
            	System.out.println("Before saveAndFlush");
            	salutationRepository.saveAndFlush(salutationMaster);
            	System.out.println("After saveAndFlush");            }
            
    }catch(Exception ex) {
        throw new RuntimeException("❌ Error parsing and saving Salutation JSON", ex);
    }
}
    
    @Transactional
    public void parseAndSaveDistrict(JsonNode json,String stateId) {
    	System.out.println("Inside parse and save method of District");
        try {
            ObjectMapper mapper = new ObjectMapper();
//            JsonNode root = mapper.(json);
            JsonNode dataArray = json.get("message");
            if (dataArray == null || !dataArray.isArray() || dataArray.isEmpty()) {
                throw new RuntimeException("No District data found in JSON");
            }
            for (JsonNode dataNode : dataArray) {
            	Long nextId = districtRepository.findMaxId() + 1;

            	System.out.println("Trying to save District dataNode :"+ dataNode.path("id"));
            	
            	DistrictMaster districtMaster = new DistrictMaster();
            	
            	districtMaster.setId(nextId);
            	districtMaster.setDistrictCode(dataNode.path("id").asText(null));
            	districtMaster.setDistrictName(dataNode.path("district").asText(null));
            	districtMaster.setStateId("SAVED");
            	districtMaster.setCreatedBy("ADMIN");
            	districtMaster.setCreatedOn(new Date());
            	districtMaster.setStateCode(stateId);
            	
            	System.out.println("Before saveAndFlush");
            	districtRepository.saveAndFlush(districtMaster);
            	System.out.println("After saveAndFlush");            }
            
    }catch(Exception ex) {
        throw new RuntimeException("❌ Error parsing and saving District JSON", ex);
    }
}
    
    @Transactional
    public void parseAndSaveState(JsonNode json) {
    	System.out.println("Inside parse and save method of State");
        try {
            ObjectMapper mapper = new ObjectMapper();
//            JsonNode root = mapper.(json);
            JsonNode dataArray = json.get("message");
            if (dataArray == null || !dataArray.isArray() || dataArray.isEmpty()) {
                throw new RuntimeException("No State data found in JSON");
            }
            for (JsonNode dataNode : dataArray) {
            	System.out.println("Trying to save State dataNode :"+ dataNode.path("id"));
            	Long nextId = stateRepository.findMaxId() + 1;

            	StateMaster stateMaster = new StateMaster();
            	
            	//stateMaster.setId(dataNode.path("id").asInt(0));
            	stateMaster.setStateName(dataNode.path("state").asText(null));
            	stateMaster.setStateCode(dataNode.path("id").asText(null));
            	stateMaster.setStateId("SAVED");
            	stateMaster.setCreatedBy("ADMIN");
            	stateMaster.setCreatedOn(new Date());
            	
            	System.out.println("Before saveAndFlush");
            	stateRepository.saveAndFlush(stateMaster);
            	System.out.println("After saveAndFlush");         
           }
            
    }catch(Exception ex) {
        throw new RuntimeException("Error parsing and saving State JSON ", ex);
    }
}
    
    @Transactional
    public void parseAndSavePostingTypeService(JsonNode json) {
    	System.out.println("Inside parse and save method of PostingTypeService");
        try {
            ObjectMapper mapper = new ObjectMapper();
//            JsonNode root = mapper.(json);
            JsonNode dataArray = json.get("message");
            if (dataArray == null || !dataArray.isArray() || dataArray.isEmpty()) {
                throw new RuntimeException("No PostingTypeService data found in JSON");
            }
            for (JsonNode dataNode : dataArray) {
            	System.out.println("Trying to save PostingTypeService dataNode :"+ dataNode.path("id"));
            	
            	PostingTypeServiceMaster postingTypeServiceMaster = new PostingTypeServiceMaster();
            	
            	postingTypeServiceMaster.setId(Long.valueOf(dataNode.path("id").asText()));
            	postingTypeServiceMaster.setService(dataNode.path("service").asText(null));
            	postingTypeServiceMaster.setStateId("SAVED");
            	postingTypeServiceMaster.setCreatedBy("ADMIN");
            	postingTypeServiceMaster.setCreatedOn(new Date());
            	
            	System.out.println("Before saveAndFlush");
            	postingTypeServiceRepository.saveAndFlush(postingTypeServiceMaster);
            	System.out.println("After saveAndFlush");            }
            
    }catch(Exception ex) {
        throw new RuntimeException("❌ Error parsing and saving PostingTypeService JSON", ex);
    }
}
    
    //PARSE AND SAVE AUGUMS OFFICE UNIT
    @Transactional
    public void parseAndSaveAugumentOU(JsonNode json) { 
    	System.out.println("Inside parse and save method of Augument OU");
        try {
            ObjectMapper mapper = new ObjectMapper();
//            JsonNode root = mapper.(json);
            JsonNode dataArray = json.get("message");
            if (dataArray == null || !dataArray.isArray() || dataArray.isEmpty()) {
                throw new RuntimeException("No subCadre data found in JSON");
            }
            for (JsonNode dataNode : dataArray) {
            	System.out.println("Trying to save Augument OU dataNode :"+ dataNode.path("sub_cadreid"));
            	
            	AugumentOU augumentOU = new AugumentOU();
            	
            	augumentOU.setOuId(dataNode.path("sub_cadreid").asText(null));
            	augumentOU.setOuName(dataNode.path("subcadre_name").asText(null));
            	augumentOU.setOuParent("832");
            	augumentOU.setCalendarId("CAGCALENDER");
            	augumentOU.setShiftId("CAGSHIFT");
            	augumentOU.setStateId("SAVED");
            	augumentOU.setCreatedBy("ADMIN");
            	augumentOU.setStartDate(new Date());
            	augumentOU.setCreatedOn(new Date());
            	
            	System.out.println("Before saveAndFlush");
            	try {
            		augumentOURepository.saveAndFlush(augumentOU);
                } catch (Exception e) {
                    e.printStackTrace(); 
                    throw e; 
                }         System.out.println("After saveAndFlush");            }
            
    }catch(Exception ex) {
        throw new RuntimeException("Error parsing and saving SUBCadre In Augument OU TABLE JSON", ex);

    }
}

    @Autowired
    private AugumentOURepository ouRepository;

    @Autowired
    private AugmsDDODataMappingRepository ddoRepository;
    
    @Transactional
    public void copyOUDataToDDOMapping() {
        List<AugumentOU> ouList = ouRepository.findAll();

        List<AugumsDDOMapping> ddoList = new ArrayList<>();

        for (AugumentOU ou : ouList) {
        	AugumsDDOMapping ddo = new AugumsDDOMapping();
            
            ddo.setDdoId(ou.getOuId()); // DDOID ← OUID
            ddo.setOuName(ou.getOuName()); // DDONAME ← OUNAME
            
            ddo.setOuParent(ou.getOuParent());
            ddo.setOuTypeId(ou.getOuTypeId());
            ddo.setLocationId(ou.getLocationId());
            ddo.setCalendarId(ou.getCalendarId());
            ddo.setShiftId(ou.getShiftId());
            ddo.setStateId(ou.getStateId());
            ddo.setCreatedBy(ou.getCreatedBy());
            ddo.setModifiedBy(ou.getModifiedBy());
            ddo.setComments(ou.getComments());
            ddo.setCreatedOn(ou.getCreatedOn());
            ddo.setModifiedOn(ou.getModifiedOn());
            ddo.setOuShortName(ou.getOuShortName());
            ddo.setOfficeId(ou.getOfficeId());
            ddo.setStartDate(ou.getStartDate());
            ddo.setEndDate(ou.getEndDate());
            ddo.setOuHeadId(ou.getOuHeadId());
            ddo.setIsBudgetOffice(ou.getIsBudgetOffice());
            ddo.setRegionId(ou.getRegionId());
            ddo.setOuNameHindi(ou.getOuNameHindi());
            ddo.setStateUnit(ou.getStateUnit());
            ddo.setDetailHead(ou.getDetailHead());
            ddo.setDdoType(ou.getDdoType());

            ddoList.add(ddo);
        }

        ddoRepository.saveAll(ddoList);
        System.out.println("✅ Successfully copied " + ddoList.size() + " records to AUGMS_DDO_DATA_MAPPING.");
    }


    @Autowired
    private DdoOfficeMappingRepository ddoOfficeMappingrepository;

    public String uploadExcel(MultipartFile file) throws IOException {
        List<DdoOfficeMapping> mappings = new ArrayList<>();
        Workbook workbook = WorkbookFactory.create(file.getInputStream());
        Sheet sheet = workbook.getSheetAt(0);

        boolean firstRow = true;
        for (Row row : sheet) {
            if (firstRow) { // skip header
                firstRow = false;
                continue;
            }

            DdoOfficeMapping mapping = new DdoOfficeMapping();
            mapping.setDdoCode(getStringValue(row.getCell(0)));
            mapping.setIbemsOfficeName(getStringValue(row.getCell(1)));
            mapping.setOiosOfficeName(getStringValue(row.getCell(2)));
            mapping.setDoptOfficeName(getStringValue(row.getCell(3)));
            mapping.setDoptOfficeNameId(getStringValue(row.getCell(4)));
            mapping.setVerify(getStringValue(row.getCell(5)));
            mapping.setActive("true".equalsIgnoreCase(getStringValue(row.getCell(6))));

            mappings.add(mapping);
        }

        ddoOfficeMappingrepository.saveAll(mappings);
        workbook.close();
        return "Excel data uploaded successfully!";
    }

    private String getStringValue(Cell cell) {
        if (cell == null) return "";
        cell.setCellType(CellType.STRING);
        return cell.getStringCellValue().trim();
    }
    
    @Transactional
    public void updateDdoIdsFromMapping() {
        List<AugumsDDOMapping> allRecords = ddoRepository.findAll();

        System.out.println("Total records found in AUGMS_DDO_DATA_MAPPING: " + allRecords.size());

        for (AugumsDDOMapping ddo : allRecords) {
            String currentDdoId = ddo.getDdoId();

            if (currentDdoId == null || currentDdoId.isEmpty()) {
                System.out.println("Skipping record with null DDOID");
                continue;
            }

            Optional<DdoOfficeMapping> mappingOpt = ddoOfficeMappingrepository.findByDdoCode(currentDdoId);
            if (mappingOpt.isPresent()) {
                DdoOfficeMapping mapping = mappingOpt.get();
                String verifyCode = mapping.getVerify();

                if (verifyCode != null && !verifyCode.isBlank()) {
                    ddo.setOuId(verifyCode);
                    ddoRepository.save(ddo);
                    System.out.println("Updated DDOID: " + currentDdoId + " → " + verifyCode);
                } else {
                    System.out.println("Skipping DDOID " + currentDdoId + " — verify is null or blank");
                }
            } else {
                System.out.println("No mapping found for DDOID: " + currentDdoId);
            }
        }

        System.out.println("DDOID update process completed ✅");
    }
    
    @Autowired
    private AugmsOuDdoMappingRepository ouDdoRepo;

    @Transactional
    public void copyDdoOfficeToOuDdoMapping() {
        List<DdoOfficeMapping> sourceList = ddoOfficeMappingrepository.findAllWithDdoCode();

        List<AugmsOuDdoMapping> mappings = new ArrayList<>();

        for (DdoOfficeMapping src : sourceList) {
            AugmsOuDdoMapping dest = new AugmsOuDdoMapping();
            dest.setDdoId(parseLongOrNull(src.getDdoCode()));
            dest.setOuId(src.getVerify()); // can be null
            dest.setDdoName(src.getIbemsOfficeName());
            dest.setCreatedBy("ADMIN");
            dest.setCreatedOn(new Date());
            dest.setStateId("SAVED");
            dest.setCalendarId("CAGCALENDER");
           // dest.setOuParent("832");
            dest.setShiftId("CAGSHIFT");
            dest.setStartDate(new Date());
            mappings.add(dest);
        }

        ouDdoRepo.saveAll(mappings);
    }

    private Long parseLongOrNull(String val) {
        try {
            return val != null ? Long.parseLong(val) : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }
    
    @Autowired
    AugmsDdoExcelDataRepository ddoExcelrepository;
    
    //AugmsDdoExcelData


    public String uploadExcelDDOData(MultipartFile file) {
        List<AugmsDdoExcelData> dataList = new ArrayList<>();

        try (InputStream is = file.getInputStream()) {
            Workbook workbook = new HSSFWorkbook(is); // HSSF for .xls
            Sheet sheet = workbook.getSheetAt(0);
            boolean isFirstRow = true;

            for (Row row : sheet) {
                if (isFirstRow) { 
                    isFirstRow = false; // skip header
                    continue; 
                }

                AugmsDdoExcelData data = new AugmsDdoExcelData();
                data.setDdoCd(getCellValue(row, 0));
                data.setDdoDesc(getCellValue(row, 1));
                data.setPddoCd(getCellValue(row, 2));
                data.setPaoCd(getCellValue(row, 3));
                data.setMinistryCd(getCellValue(row, 4));
                data.setDdoType(getCellValue(row, 5));
                data.setDdoDesg(getCellValue(row, 6));
                data.setDdoAdrs(getCellValue(row, 7));
                data.setDdoCity(getCellValue(row, 8));
                data.setDdoState(getCellValue(row, 9));
                data.setDdoPin(getCellValue(row, 10));
                data.setDdoPhone(getCellValue(row, 11));
                data.setDdoFax(getCellValue(row, 12));
                data.setDdoEmail(getCellValue(row, 13));
                data.setBankCode(getCellValue(row, 14));
                data.setBranchCode(getCellValue(row, 15));
                data.setDdoFlag(getCellValue(row, 16));
                data.setActive(getCellValue(row, 17));
                data.setOfficeBranchCode(getCellValue(row, 18));
                data.setParentDdoCode(getCellValue(row, 19));
                data.setParentBranchDdoCode(getCellValue(row, 20));
                data.setAdminDdoEmail(getCellValue(row, 21));

                dataList.add(data);
            }

            ddoExcelrepository.saveAll(dataList);
            return "✅ Uploaded " + dataList.size() + " records successfully from XLS!";

        } catch (Exception e) {
            e.printStackTrace();
            return "❌ Error parsing XLS: " + e.getMessage();
        }
    }

    private String getCellValue(Row row, int index) {
        Cell cell = row.getCell(index);
        if (cell == null) return "";
        
        // Force the cell type to STRING
        cell.setCellType(CellType.STRING);
        
        return cell.getStringCellValue().trim();
    }
    
    //employeeRepository augumentUserRepository


    public void updateEmailIdsFromJson(JsonNode jsonNode) {
        JsonNode dataArray = jsonNode.path("data");
        System.out.println("Inside update emailid from json ");
        for (JsonNode employeeNode : dataArray) {
            try {
                String empCodeNew = employeeNode.path("personal_detail").get(0).path("emp_code_new").asText(null);
                System.out.println(empCodeNew);
                if (empCodeNew == null || empCodeNew.isBlank()) continue;
                System.out.println("employeeaddress node : "+employeeNode.path("emp_address"));
                JsonNode permanentAddr = employeeNode.path("emp_address").path("permanent_address").get(0);
                String email = permanentAddr.path("email_id").asText(null);
                System.out.println("EMail "+email);
                if (email == null || email.isBlank()) continue;

                List<EmployeeBio> employees = employeeRepository.findByEmpCode(empCodeNew);
                if (employees.isEmpty()) {
                    System.out.println("❌ No employee found for empCode: " + empCodeNew);
                    continue;
                }

              //  EmployeeBio emp = empOpt.get();
            //   String employeeId = emp.getEmployeeId();

                for(EmployeeBio employee:employees) {
                	String employeeId = employee.getEmployeeId();
                	Optional<AugumentUser> userOpt = augumentUserRepository.findByUserId(employeeId);
                    if (userOpt.isEmpty()) {
                        System.out.println("No User found for employeeId: " + employeeId);
                        continue;
                    }
                    else {
                        System.out.println("⚠ No user found for employeeId: " + employeeId);
                    }
                    AugumentUser user = userOpt.get();
                    user.setEmailId(email);
                    augumentUserRepository.save(user);
                    System.out.println("✅ Updated email for userId: " + employeeId + " → " + email);
                }
                

          

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    
    public void updateEmailIdsFromJsonOfEmployee(JsonNode jsonNode) {
        JsonNode dataArray = jsonNode.path("data");
        System.out.println("🚀 Inside updateEmailIdsFromJson method");

        for (JsonNode employeeNode : dataArray) {
            try {
                String empCodeNew = employeeNode.path("personal_detail").get(0).path("emp_code_new").asText(null);
                if (empCodeNew == null || empCodeNew.isBlank()) continue;

                System.out.println("🧾 Processing employee: " + empCodeNew);

                JsonNode permanentAddr = employeeNode.path("emp_address").path("permanent_address").get(0);
                String email = permanentAddr.path("email_id").asText(null);
                if (email == null || email.isBlank()) continue;

                System.out.println("📧 Email found: " + email);

                List<EmployeeBio> employees = employeeRepository.findByEmpCode(empCodeNew);
                if (employees == null || employees.isEmpty()) {
                    System.out.println("❌ No AugumentEmployee found for empCode: " + empCodeNew);
                    continue;
                }

                for (EmployeeBio emp : employees) {
                    emp.setEmailId(email);
                    employeeRepository.save(emp);
                    System.out.println("✅ Updated email for empId: " + emp.getEmployeeId() + " → " + email);
                }

            } catch (Exception e) {
                System.err.println("❌ Exception while processing record: " + e.getMessage());
                e.printStackTrace();
            }
        }

        System.out.println("🎯 Email update process completed.");
    }
    
    @Autowired
    HrmsSbookEmpPayDtlRepository hrmsSbookEmpPayDtlRepository;

    public void savePayDetailsFromJsonOfEmployee(JsonNode jsonNode) {
        JsonNode dataArray = jsonNode.path("data");
        System.out.println("🚀 Inside updateEmailIdsFromJson method");

        for (JsonNode employeeNode : dataArray) {
            try {
                JsonNode personalDetailArray = employeeNode.path("personal_detail");
                if (personalDetailArray.isMissingNode() || personalDetailArray.isEmpty()) continue;

                String empCodeNew = personalDetailArray.get(0).path("emp_code_new").asText(null);
                if (empCodeNew == null || empCodeNew.isBlank()) continue;

                System.out.println("🧾 Processing employee: " + empCodeNew);

                List<EmployeeBio> employees = employeeRepository.findByEmpCode(empCodeNew);
                if (employees.isEmpty()) {
                    System.out.println("❌ No employee found for empCode: " + empCodeNew);
                    continue;
                }

                JsonNode serviceDetailArray = employeeNode.path("service_detail");
                if (serviceDetailArray.isMissingNode() || serviceDetailArray.isEmpty()) {
                    System.out.println("⚠️ No service_detail found for empCode: " + empCodeNew);
                    continue;
                }

                JsonNode lastService = serviceDetailArray.get(serviceDetailArray.size() - 1);

                Double basicPay = lastService.path("basic_pay").asDouble(0.0);
                Integer payMatrixLevel = lastService.path("pay_matrix_level").asInt(0);
                String payEffectiveDate = lastService.path("Pay_effective_date").asText(null);

                Date fromDate = null;
                if (payEffectiveDate != null && !payEffectiveDate.equals("0000-00-00") && !payEffectiveDate.isEmpty()) {
                    try {
                        fromDate = new SimpleDateFormat("yyyy-MM-dd").parse(payEffectiveDate);
                    } catch (Exception e) {
                        System.out.println("⚠️ Invalid date for empCode: " + empCodeNew + " → " + payEffectiveDate);
                    }
                }

                for (EmployeeBio employee : employees) {
                    HrmsSbookEmpPayDtl payDtl = new HrmsSbookEmpPayDtl();
                    payDtl.setEmployeeId(employee.getEmployeeId());
                    payDtl.setBasic(basicPay);
                    payDtl.setPayLevel(payMatrixLevel);
                    payDtl.setFromDate(fromDate);
                    
                    hrmsSbookEmpPayDtlRepository.save(payDtl);
                    System.out.println("✅ Saved pay details for employeeId: " + employee.getEmployeeId());
                }

            } catch (Exception e) {
                System.err.println("❌ Exception while processing employee record: " + e.getMessage());
                e.printStackTrace();
            }
        }

        System.out.println("🎯 Pay details insertion process completed successfully.");
    }
    
    private JsonNode getLatestServiceDetail(JsonNode serviceArray) {

        JsonNode latest = null;
        LocalDate latestDate = null;

        for (JsonNode service : serviceArray) {

            if (!service.hasNonNull("Pay_effective_date")) continue;

            String dateStr = service.get("Pay_effective_date").asText();
            if (dateStr.isBlank() || "0000-00-00".equals(dateStr)) continue;

            try {
                LocalDate currentDate = LocalDate.parse(dateStr);

                if (latestDate == null || currentDate.isAfter(latestDate)) {
                    latestDate = currentDate;
                    latest = service;
                }

            } catch (Exception ignored) {
                // invalid date → skip
            }
        }
        return latest;
    }

    public void savePayDetailsFromJsonOfEmployee1(JsonNode jsonNode) {

        JsonNode dataArray = jsonNode.path("data");
        System.out.println("🚀 Starting Pay-details sync");

        for (JsonNode employeeNode : dataArray) {
            try {
                JsonNode personalArray = employeeNode.path("personal_detail");
                if (!personalArray.isArray() || personalArray.isEmpty()) continue;

                String empCodeNew = personalArray.get(0).path("emp_code_new").asText(null);
                if (empCodeNew == null || empCodeNew.isBlank()) continue;

                List<EmployeeBio> employees = employeeRepository.findByEmpCode(empCodeNew);
                if (employees.isEmpty()) continue;

                JsonNode serviceArray = employeeNode.path("service_detail");
                if (!serviceArray.isArray() || serviceArray.isEmpty()) continue;

                // ✅ Pick only LATEST record
                JsonNode latestService = getLatestServiceDetail(serviceArray);
                if (latestService == null) {
                    System.out.println("⚠️ No valid service record found for " + empCodeNew);
                    continue;
                }

                Double basicPay = latestService.path("basic_pay").asDouble();
                Integer payLevel = latestService.path("pay_matrix_level").asInt();
                Date fromDate = java.sql.Date.valueOf(
                        LocalDate.parse(latestService.get("Pay_effective_date").asText())
                );

                for (EmployeeBio emp : employees) {
                    HrmsSbookEmpPayDtl payDtl = new HrmsSbookEmpPayDtl();
                    payDtl.setEmployeeId(emp.getEmployeeId());
                    payDtl.setBasic(basicPay);
                    payDtl.setPayLevel(payLevel);
                    payDtl.setFromDate(fromDate);

                    hrmsSbookEmpPayDtlRepository.save(payDtl);
                }

                System.out.println("✅ Latest pay saved for empCode: " + empCodeNew);

            } catch (Exception e) {
                System.err.println("❌ Error processing emp record");
                e.printStackTrace();
            }
        }
    }

    @Transactional
    public void savePayDetailsFromJsonOfEmployeeExel(MultipartFile file) {

        System.out.println("🚀 Starting Pay-details Excel sync");

        try (Workbook workbook =
                     WorkbookFactory.create(file.getInputStream())) {

            Sheet sheet = workbook.getSheetAt(0);

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("dd-MM-yyyy");

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {

                try {

                    Row row = sheet.getRow(i);

                    if (row == null) {
                        continue;
                    }

                   String employeeId =
                            getCellValue1(row.getCell(0));

                    String empCode =
                            getCellValue1(row.getCell(1));

                    String payLevelStr =
                            getCellValue1(row.getCell(2));

                    String basicSalaryStr =
                            getCellValue1(row.getCell(3));

                    String effectiveDateStr =
                            getCellValue1(row.getCell(4));

                    
                    if (empCode == null ||
                            empCode.isBlank()) {

                        System.out.println(
                                "⚠️ Empty emp code at row "
                                        + i);

                        continue;
                    }

              

                    List<EmployeeBio> employees =
                            employeeRepository
                                    .findByEmpCode(empCode);

                    if (employees.isEmpty()) {

                        System.out.println(
                                "⚠️ Employee not found : "
                                        + empCode);

                        continue;
                    }

                    // =========================================
                    // CONVERT VALUES
                    // =========================================

                    Integer payLevel = null;

                    Double basicSalary = null;

                    LocalDate effectiveDate = null;

                    if (payLevelStr != null &&
                            !payLevelStr.isBlank()) {

                        payLevel = Integer.parseInt(
                                payLevelStr);
                    }

                    if (basicSalaryStr != null &&
                            !basicSalaryStr.isBlank()) {

                        basicSalary = Double.parseDouble(
                                basicSalaryStr);
                    }

                    if (effectiveDateStr != null &&
                            !effectiveDateStr.isBlank()) {

                        effectiveDateStr =
                                effectiveDateStr
                                        .replace("/", "-");

                        effectiveDate =
                                LocalDate.parse(
                                        effectiveDateStr,
                                        formatter);
                    }
                    
                    Long payLevelId = null;

                    if (payLevelStr != null &&
                            !payLevelStr.isBlank()) {

                        payLevelId =
                                hrmsPayLevelRepository
                                        .findPayLevelIdByName(
                                                payLevelStr);
                    }
                    
                    Long sepdId =
                            hrmsSbookEmpPayDtlRepository
                                    .getNextSepdId();

                    

                    for (EmployeeBio emp : employees) {

                        HrmsSbookEmpPayDtl payDtl =
                                new HrmsSbookEmpPayDtl();

                        payDtl.setId(sepdId);
                        payDtl.setEmployeeId(
                                emp.getEmployeeId());

                        payDtl.setBasic(
                                basicSalary);

                        payDtl.setPayLevel(
                        		payLevelId);

                        if (effectiveDate != null) {

                            payDtl.setFromDate(
                                    java.sql.Date.valueOf(
                                            effectiveDate));
                        }

                        hrmsSbookEmpPayDtlRepository
                                .save(payDtl);
                    }

                    System.out.println(
                            "✅ Pay details saved for empCode : "
                                    + empCode);

                } catch (Exception rowException) {

                    System.out.println(
                            "❌ Error at row : " + i);

                    rowException.printStackTrace();
                }
            }

        } catch (Exception e) {

            e.printStackTrace();

            throw new RuntimeException(
                    "Error while parsing pay-details excel",
                    e);
        }
    }

//    private String getCellValue1(Cell cell) {
//
//        if (cell == null) {
//
//            return "";
//        }
//
//        DataFormatter formatter =
//                new DataFormatter();
//
//        return formatter
//                .formatCellValue(cell)
//                .trim();
//    }
//    
    @Autowired
    private HrmsPayLevelRepository hrmsPayLevelRepository;
    
    @Transactional
    public void savePayMatrixLevel(JsonNode json) {
    	System.out.println("Inside parse and save method of Pay Matrix Level");
        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode dataArray = json.get("message");
            if (dataArray == null || !dataArray.isArray() || dataArray.isEmpty()) {
                throw new RuntimeException("No Pay Matrix Level data found in JSON");
            }
            for (JsonNode dataNode : dataArray) {
            	System.out.println("Trying to save Pay Matrix Level dataNode :"+ dataNode.path("id"));

            	HrmsPayLevel hrmsPayLevel = new HrmsPayLevel();
            	
            	hrmsPayLevel.setPaylId(dataNode.path("id").asLong());
            	hrmsPayLevel.setPaylName(dataNode.path("pay_matrix_level").asText());
            	System.out.println("Before saveAndFlush");
            	hrmsPayLevelRepository.saveAndFlush(hrmsPayLevel);
            	System.out.println("After saveAndFlush");         
           }
            
    }catch(Exception ex) {
        throw new RuntimeException("Error parsing and saving State JSON ", ex);
    }
}
    
    @Autowired
    private EmployeeFamilyDetailDataRepository familyRepo;

    @Autowired
    private SexMasterRepository sexRepo;

    @Autowired
    private RelationMasterRepository relationRepo;

//    @Autowired
//    private MaritalStatusRepository maritalRepo;


    @Transactional
    public void saveFamilyDetails(JsonNode json) {

        System.out.println("--------------- START: Saving Family Details ---------------");

        ObjectMapper mapper = new ObjectMapper();

        JsonNode dataArray = json.get("data");

        if (dataArray == null || !dataArray.isArray() || dataArray.isEmpty()) {
            System.out.println("ERROR: No employee data found in JSON");
            throw new RuntimeException("No employee data found in JSON");
        }

        System.out.println("Total records received : " + dataArray.size());

        for (JsonNode dataNode : dataArray) {

            System.out.println("\nProcessing new employee node...");

            JsonNode personalDetails = dataNode.get("personal_detail");
            if (personalDetails == null || !personalDetails.isArray()) {
                System.out.println("WARN: No personal_details array found, skipping employee node");
                continue;
            }

            String empCodeNew = null;
            for (JsonNode pd : personalDetails) {
                empCodeNew = pd.path("emp_code_new").asText(null);
            }

            System.out.println("Extracted emp_code_new : " + empCodeNew);

            if (empCodeNew == null || empCodeNew.isEmpty()) {
                System.out.println("SKIPPING: emp_code_new is null for this employee node");
                continue;   
            }

            List<String> ids = employeeRepository.findEmployeeIdByEmpCode(empCodeNew);
            String employeeId = ids.isEmpty() ? null : ids.get(0); // pick first (smallest because of ORDER BY)
            
            System.out.println("Fetched employeeId for " + empCodeNew + " : " + employeeId);

            if (employeeId == null) {
                System.out.println("SKIPPING: No employeeId found for emp_code_new: " + empCodeNew);
                continue;   // move to next employee in loop
            }

            // Family details
            JsonNode familyDetails = dataNode.get("family_detail");
            if (familyDetails == null || !familyDetails.isArray()) {
                System.out.println("WARN: No family_detail array found for empCode " + empCodeNew);
                continue;
            }

            System.out.println("Total family members found: " + familyDetails.size());

            for (JsonNode fam : familyDetails) {

                System.out.println("\n--- Processing a family member ---");

                EmployeeFamilyDetailData entity = new EmployeeFamilyDetailData();

                Long nextId = familyRepo.findMaxId() + 1;
                entity.setId(nextId);

                System.out.println("Generated new FamilyDetail ID: " + nextId);

                entity.setEmployeeId(employeeId);
                System.out.println("Assigned employeeId: " + employeeId);

                // Member Name
                String memberName = fam.path("name_of_member").asText(null);
                System.out.println("Member Name: " + memberName);
                entity.setMemberName(memberName);

                // Sex
//                String sexString = fam.path("sex").asText(null);
//                System.out.println("Sex (string): " + sexString);
//                Long sexId = sexRepo.findIdByName(sexString);
//                System.out.println("Resolved sexId: " + sexId);
//                entity.setSexId(sexId);

                // Relation
                String relation = fam.path("relation").asText(null);
                System.out.println("Relation (string): " + relation);
                Long relationId = relationRepo.findIdByRelationName(relation);
                System.out.println("Resolved relationId: " + relationId);
                entity.setRelationId(relationId);

                // Marital Status
                String maritalStatus = fam.path("marital_status").asText(null);
                System.out.println("Marital Status (string): " + maritalStatus);
                Long maritalId = maritalStatusRepository.findIdByName(maritalStatus);
                System.out.println("Resolved maritalStatusId: " + maritalId);
                entity.setMaritalStatus(maritalId);

                // DOB
                if (fam.hasNonNull("dob")) {
                    try {
                        String dobStr = fam.get("dob").asText();
                        System.out.println("DOB string: " + dobStr);
                        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                        Date dob = sdf.parse(dobStr);
                        entity.setDob(dob);
                        System.out.println("Parsed DOB: " + dob);
                    } catch (Exception ex) {
                        System.out.println("ERROR parsing DOB: " + ex.getMessage());
                    }
                }

                // Others
                String dependent = fam.path("Dependent").asText(null);
                System.out.println("Dependent: " + dependent);
                entity.setDependent(dependent);

                String occupation = fam.path("occupation").asText(null);
                System.out.println("Occupation: " + occupation);
                entity.setOccupation(occupation);
                
                String memberType = fam.path("member_type").asText(null);
                System.out.println("Member Type: " + memberType);
                entity.setMemberType(memberType);

                // Save entity
                System.out.println("Saving Family Detail record...");
                familyRepo.save(entity);
                System.out.println("Saved successfully with ID: " + nextId);
            }
        }

        System.out.println("--------------- END: Saving Family Details ---------------");
    }
    
    public String extractAadharFromBase64Pdf(String base64Pdf) throws Exception {

        // Step 1: Decode Base64
        byte[] pdfBytes = Base64.getDecoder().decode(base64Pdf);

        // Step 2: Load PDF using PDFBox
        PDDocument document = PDDocument.load(pdfBytes);

        // Step 3: Extract text
        PDFTextStripper stripper = new PDFTextStripper();
        String pdfText = stripper.getText(document);

        document.close();

        // Step 4: Find Aadhaar number pattern (12 digits)
        String aadharPattern = "\\b[0-9]{12}\\b";
        Matcher matcher = Pattern.compile(aadharPattern).matcher(pdfText);

        if (matcher.find()) {
            return matcher.group();    // return first Aadhaar found
        }

        return null; // Aadhaar not found
    }
    
    @Autowired
    private TourTempWorkflowRepository tourTempWorkflowRepository;

    @Transactional
    public int importExcel(MultipartFile file) throws Exception {

        int inserted = 0;

        try (Workbook workbook = WorkbookFactory.create(file.getInputStream())) {

            Sheet sheet = workbook.getSheetAt(0);

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {

                Row row = sheet.getRow(i);
                if (row == null) continue;

                // Stop/Skip if OUID and Employee Email both blank
                String empEmail = cleanEmail(getCellValue1(row, 3));
             //   String ouidStr = getCellValue(row, 9);

              // if ((empEmail == null || empEmail.isBlank())) 
//                    (ouidStr == null || ouidStr.isBlank())) {
               //  continue;
            //   }

                TourTempWorkflow entity = new TourTempWorkflow();

                // Requirement: don't put anything in EMPLOYEE_ID
                entity.setEmployeeId(null);

                // OU_ID
               // if (ouidStr != null && !ouidStr.isBlank()) {
                // 4517,3374,3599,3342,3373
                	Long ouId = (long)3592;
                	entity.setOuId(ouId);                 
                	///}

                // Emails
                entity.setEmployeeEmail(empEmail);
                entity.setInitTravelReviewerEmail(cleanEmail(getCellValue1(row, 6)));
                entity.setInterTravelApproverEmail(cleanEmail(getCellValue1(row, 7)));
                entity.setFinalSanctionAuthEmail(cleanEmail(getCellValue1(row, 8)));

                // Leave *_ID NULL
                entity.setInitTravelReviewerId(null);
                entity.setInterTravelApproverId(null);
                entity.setFinalSanctionAuthId(null);

                entity.setOfficeCode(null);

                tourTempWorkflowRepository.save(entity);
                inserted++;
            }
        }

        return inserted;
    }

    private String getCellValue1(Row row, int col) {
        Cell cell = row.getCell(col, Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
        if (cell == null) return null;
        DataFormatter formatter = new DataFormatter();
        return formatter.formatCellValue(cell);
    }
    
    private Long safeLong(String value) {
        if (value == null) return null;
        value = value.trim();

        // skip headers like "OUID"
        if (value.equalsIgnoreCase("OUID")) return null;

        // keep only digits (handles "4596 ", "4596.0", etc.)
        value = value.replaceAll("[^0-9]", "");
        if (value.isEmpty()) return null;

        return Long.parseLong(value);
    }

    private String cleanEmail(String value) {
        if (value == null) return null;
        value = value.trim();
        if (value.isEmpty()) return null;
        return value.toLowerCase();
    }
    
    
    
    @Transactional
    public void parseAndSaveNew1(JsonNode json, List<String> emailList) {

        System.out.println("Inside parse and save method");

        Set<String> emailSet = emailList.stream()
                .filter(Objects::nonNull)
                .map(String::toLowerCase)
                .collect(Collectors.toSet());

        Set<Integer> allowedDepartments = Set.of(4572, 2585, 4573);

        try {
            JsonNode dataArray = json.get("data");

            if (dataArray == null || !dataArray.isArray() || dataArray.isEmpty()) {
                throw new RuntimeException("No employee data found in JSON");
            }

            for (JsonNode dataNode : dataArray) {

                // -------- EMAIL EXTRACTION & FILTER --------
                JsonNode permanentAddr =
                        dataNode.path("emp_address")
                                .path("permanent_address");

                if (!permanentAddr.isArray() || permanentAddr.isEmpty()) {
                    continue;
                }

                String email =
                        permanentAddr.get(0)
                                .path("email_id")
                                .asText(null);

                if (email == null || !emailSet.contains(email.toLowerCase())) {
                    continue; // ❌ skip non-matching employee
                }
                // ---------------- EXPERIENCE FILTER ----------------
                JsonNode experienceArr = dataNode.get("experience");

                if (experienceArr == null || !experienceArr.isArray() || experienceArr.isEmpty()) {
                    System.out.println("❌ No experience found");
                    continue;
                }

                JsonNode selectedExp = null;
                LocalDate latestDate = null;
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

                for (JsonNode exp : experienceArr) {
                	System.out.println();
                    LocalDate candidateDate = null;

                    String fromStr = exp.path("from").asText(null);
                    if (fromStr != null && !"0000-00-00".equals(fromStr) && !"1970-01-01".equals(fromStr)) {
                        try {
                            candidateDate = LocalDate.parse(fromStr, formatter);
                        } catch (Exception ignored) {}
                    }

                    if (candidateDate == null) {
                        String toStr = exp.path("to").asText(null);
                        if (toStr != null && !"0000-00-00".equals(toStr) && !"1970-01-01".equals(toStr)) {
                            try {
                                candidateDate = LocalDate.parse(toStr, formatter);
                            } catch (Exception ignored) {}
                        }
                    }

                    if (selectedExp == null ||
                            (candidateDate != null &&
                                    (latestDate == null || candidateDate.isAfter(latestDate)))) {
                        selectedExp = exp;
                        latestDate = candidateDate;
                    }
                }
                if (selectedExp == null) {
                    System.out.println("❌ Skipped: No valid experience");
                    continue;
                }
                System.out.println("SELECTED EXPERIENCE : "+ selectedExp);
                // ✅ FINAL DEPARTMENT CHECK (MOST IMPORTANT)
                int deptId = selectedExp.path("department").asInt();

                if (!allowedDepartments.contains(deptId)) {
                    System.out.println("❌ Skipped: Dept not allowed -> " + deptId);
                    continue; 
                }

                System.out.println("✅ Employee passed dept filter: " + deptId);

                // ❌ No valid department found
                
            String uniqueWfoId = "NEWSERVICEBOOK" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
            String uniqueNjId = "NEWJOINING" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

            String empCodeNewAutoIncremented = null; 
            String empCodeNew=null;
            String firstName = null;
            String lastName = null;
            String fullName = null;
            String password=null;
            Date joiningDate = null;
            String designationId=null;
            String OUID="1";
            Date dob1 = null;
            Date retirementDate1 = null;
          ///  String email=null;
            JsonNode personalDetails = dataNode.get("personal_detail");
            if (personalDetails != null && personalDetails.isArray() && personalDetails.size() > 0) {
                JsonNode pd = personalDetails.get(0);
                Long empCodeNewBeforeConvertingToString  = employeeRepository.findNextEmployeeId();
                System.out.println("empCodeNewBeforeConvertingToString "+ empCodeNewBeforeConvertingToString);
                empCodeNewAutoIncremented=String.valueOf(empCodeNewBeforeConvertingToString);
                empCodeNew = pd.get("emp_code_new").asText();
                firstName = pd.get("first_name").asText();
                lastName = pd.get("last_name").asText();
                fullName = firstName + " " + lastName;
                password= firstName+lastName;

                System.out.println("Fullname and employee code " +fullName + empCodeNew);
                if (pd.hasNonNull("dob")) {
                     dob1 = sdf.parse(pd.get("dob").asText());

                    LocalDate dobLocal = dob1.toInstant()
                                            .atZone(ZoneId.systemDefault())
                                            .toLocalDate();

                    LocalDate retirementLocal1 = dobLocal.plusYears(60);

                     retirementDate1 = Date.from(
                            retirementLocal1.atStartOfDay(ZoneId.systemDefault()).toInstant()
                    );

                    System.out.println("DOB: " + dob1 + " | Retirement Date: " + retirementDate1);
                }}
             permanentAddr = dataNode.path("emp_address").path("permanent_address").get(0);
             email = permanentAddr.path("email_id").asText(null);
            JsonNode awards = dataNode.get("awards");
            System.out.println("Awards "+ awards);
            if (awards != null && awards.isArray()) {
                for (JsonNode a : awards) {
                	Long nextId = awardRepository.findMaxId() + 1;
                	System.out.println(nextId + " nextId");
                	
                    AwardsBio entity = new AwardsBio();
                    System.out.println("Inside saving awards ");
                	entity.setId(nextId);

                    entity.setDescription(a.path("area").asText(null));
                    entity.setName(a.path("name").asText(null));
                    entity.setType(a.path("type").asText(null));
                    if (a.hasNonNull("year")) {
                        entity.setYear(Integer.parseInt(a.get("year").asText()));
                    }
                    entity.setAwardedBy(a.path("publisher").asText(null));
                    entity.setEmployeeId(empCodeNewAutoIncremented);
                    
                    System.out.println("Next ID = " + nextId + " set in entity = " + entity.getId());
    
                    System.out.println("after seting awards fields ");
                    try {
                        awardRepository.saveAndFlush(entity);
                        System.out.println("Award saved successfully for Employee ID: " + empCodeNew);
                    } catch (Exception e) {
                        System.err.println("Error saving Award for Employee ID: " + empCodeNew);
                        e.printStackTrace(); 
                        throw e; 
                    }
                }
            }

            JsonNode training = dataNode.get("training");
            System.out.println("Training :"+ training);
            if (training != null && training.isArray()) {
                for (JsonNode t : training) {
                	Long nextId = trainingRepository.findMaxId() + 1;
                	System.out.println(nextId + " nextId");
                    TrainingBio entity = new TrainingBio();
                    entity.setRowId(String.valueOf(nextId));
                    entity.setCoursePurpose(t.path("name").asText(null));
                    entity.setRemarks(entity.getRemarks());
                    entity.setFromDate(t.path("from_date").asText(null));
                    entity.setToDate(t.path("to_date").asText(null));
                    entity.setEmployeeId(empCodeNewAutoIncremented);
                    entity.setEmployeeName(fullName);
                    trainingRepository.saveAndFlush(entity);
                }
            }

            JsonNode experience = dataNode.get("experience");
            if (experience != null && experience.isArray()) {
                for (JsonNode e : experience) {
                    ExperienceBio entity = new ExperienceBio();
//                	Long nextId = experienceRepository.findMaxId() + 1;
//                	System.out.println(nextId + " nextId");
                    
                    try {
                        Date fromDate = e.hasNonNull("from") ? sdf.parse(e.get("from").asText()) : null;
                        joiningDate=fromDate;
                        Date toDate = e.hasNonNull("to") ? sdf.parse(e.get("to").asText()) : null;
                        entity.setFromDate(fromDate);
                        entity.setToDate(toDate);
                        entity.setCreatedBy("ADMIN");
                        entity.setCreatedOn(new Date());
                        entity.setStateId("SAVED");
                    } catch (ParseException ex) {
                        ex.printStackTrace();
                    }
//                    entity.setExperienceId(nextId);
                    entity.setLocation(e.path("location").asText(null));
                    entity.setMinistry(e.path("ministry").asText(null));
                    entity.setMajorExp(e.path("major_exp").asText(null));
                    entity.setMinorExp(e.path("minor_exp").asText(null));
                    entity.setDepartment(e.path("department").asText(null));
                    entity.setDesignation(e.path("designation").asText(null));
                    entity.setPostingType(e.path("posting_type").asText(null));
                    entity.setEmployeeId(empCodeNewAutoIncremented);
                    
                    
                    experienceRepository.saveAndFlush(entity);
                }
            }

            //  Save Addresses
            JsonNode empAddress = dataNode.get("emp_address");
            if (empAddress != null) {
                JsonNode present = empAddress.get("present_address");
                if (present != null && present.isArray()) {
                    for (JsonNode addr : present) {
                    	Long nextId = addressRepository.findMaxId() + 1;
                    	System.out.println(nextId + " nextId");
                        EmployeeAddressBio entity = new EmployeeAddressBio();
                        entity.setId(nextId);
                        entity.setScjStatId(addr.path("state").asText(null));
                        entity.setPincode(addr.path("pincode").asText(null));
                        entity.setDistrict(addr.path("district").asText(null));
                        entity.setAddress(addr.path("address_1").asText(null));
                        entity.setEmployeeId(empCodeNewAutoIncremented);
                        entity.setAddressTypeId(15);
                        addressRepository.saveAndFlush(entity);
                    }
                }
                JsonNode permanent = empAddress.get("permanent_address");
                if (permanent != null && permanent.isArray()) {
                    for (JsonNode addr : permanent) {
                    	Long nextId = addressRepository.findMaxId() + 1;
                    	System.out.println(nextId + " nextId");
                        EmployeeAddressBio entity = new EmployeeAddressBio();
                        entity.setId(nextId);
                        entity.setScjStatId(addr.path("state").asText(null));
                        entity.setPincode(addr.path("pincode").asText(null));
                        entity.setDistrict(addr.path("district").asText(null));
                        entity.setAddress(addr.path("address_1").asText(null));
                        entity.setMobileNo(addr.path("mobile_no").asText(null));
                        entity.setAddressTypeId(17);
                  
                        entity.setEmployeeId(empCodeNewAutoIncremented);
                        addressRepository.saveAndFlush(entity);
                    }
                }
            }

            //  Save Qualifications
            JsonNode qualifications = dataNode.get("qualifications");
            if (qualifications != null && qualifications.isArray()) {
                for (JsonNode q : qualifications) {
                	Long nextId = qualificationRepository.findMaxId() + 1;
                	System.out.println(nextId + " nextId");
                    EmpTechQualificationBio entity = new EmpTechQualificationBio();
                    entity.setId(nextId);
                    entity.setMarksObtained(q.path("division").asText(null));
                    entity.setQualifyingYear(q.path("passing_year").asInt());
                    entity.setInstituteName(q.path("university_or_board").asText(null));
                    entity.setEmployeeId(empCodeNewAutoIncremented);
                    
                    qualificationRepository.saveAndFlush(entity);
                }
            }

            //  Save Service Detail
            JsonNode serviceDetails = dataNode.get("service_detail");
            if (serviceDetails != null && serviceDetails.isArray()) {
                for (JsonNode sd : serviceDetails) {
//                	Long nextId = qualificationRepository.findMaxId() + 1;
//                	System.out.println(nextId + " nextId");
                    ServiceDetailBio entity = new ServiceDetailBio();
//                    entity.setServiceDetailId(nextId);
                    entity.setEmployeeId(empCodeNewAutoIncremented);
                //    if (sd.hasNonNull("batch")) entity.setBatch(sd.get("batch").asInt());
               //     entity.setCadre(sd.path("cadre").asText(null));
               //     if (sd.hasNonNull("service")) entity.setServiceId(sd.get("service").asLong());
                    entity.setPayEvent(sd.path("pay_event").asText(null));
                    if (sd.hasNonNull("basic_pay")) entity.setBasicPay(sd.get("basic_pay").asDouble());
                  //  if (sd.hasNonNull("designation")) entity.setDesignationId(sd.get("designation").asLong());
                    entity.setPayMatrixLevel(sd.path("pay_matrix_level").asText(null));
                    entity.setCreatedOn(new Date());
                    entity.setStateId("SAVED");
                    entity.setCreatedBy("ADMIN");
                    try {
                        if (sd.hasNonNull("pay_effective_date")) {
                            entity.setPayEffectiveDate(sdf.parse(sd.get("pay_effective_date").asText()));
                        }
                    } catch (ParseException ex) {
                        ex.printStackTrace();
                    }
                 //   if (sd.hasNonNull("min_or_dept_or_Office")) entity.setMinDeptOfficeId(sd.get("min_or_dept_or_Office").asLong());
                  //  if (sd.hasNonNull("whether_On_deputation")) entity.setWhetherOnDeputation(sd.get("whether_On_deputation").asInt());
                  //  if (sd.hasNonNull("current_nodal_officer_wise")) entity.setCurrentNodalOfficerWise(sd.get("current_nodal_officer_wise").asLong());
                    try {
                        serviceDetailRepository.saveAndFlush(entity);
                        System.out.println("Service Details saved successfully for Employee ID: " + empCodeNew);
                    } catch (Exception e) {
                        System.err.println("Error saving Service Details for Employee ID: " + empCodeNew);
                        e.printStackTrace(); 
                        throw e; 
                    }                }
            }
            
            System.out.println("SAVING Employee Service History Records data in table: ");
            JsonNode serviceDetails1 = dataNode.get("service_detail");

//            if (serviceDetails1 != null && serviceDetails1.isArray()) {
//
//                JsonNode recordToSave = null;
//
//                for (JsonNode sd : serviceDetails1) {
//                    if (!sd.hasNonNull("Pay_effective_date")) {
//                        recordToSave = sd;
//                        break; // stop after first null
//                    }
//                }
//
//                if (recordToSave == null) {
//                    for (JsonNode sd : serviceDetails1) {
//                        if (sd.hasNonNull("Pay_effective_date")) {
//                            recordToSave = sd;
//                            break; // stop after first non-null
//                        }
//                    }
//                }
//
//                if (recordToSave != null) {
//                    Long nextId = employeeServiceHistoryRepository.findMaxId() + 1;
//
//                    EmployeeServiceHistory employeeServiceHistory = new EmployeeServiceHistory();
//                    OUID=recordToSave.path("current_nodal_officer_wise").asText(null);
//                    employeeServiceHistory.setId(nextId);
//                    //employeeServiceHistory.setJoiningDate(new Date());
//                   // employeeServiceHistory.setRelievingDate(retirementDate1); 
//                    employeeServiceHistory.setEmployeeId(empCodeNewAutoIncremented);
//                    employeeServiceHistory.setToOrgUnitId(recordToSave.path("current_nodal_officer_wise").asText(null));
//                    employeeServiceHistory.setNewDesignationId(recordToSave.path("designation").asText(null));
//
//                    try {
//                        employeeServiceHistoryRepository.saveAndFlush(employeeServiceHistory);
//                        System.out.println("Saved record with ID: " + nextId + " for Employee ID: " + empCodeNew);
//                    } catch (Exception e) {
//                        System.err.println("Error saving Employee Service History for Employee ID: " + empCodeNew);
//                        e.printStackTrace();
//                        throw e;
//                    }
//                }
//            }
            if (experience != null && experience.isArray() && experience.size() > 0) {

               // JsonNode selectedExp = null;
             //   LocalDate latestDate = null;
             //   DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

                for (JsonNode exp : experience) {

                    LocalDate candidateDate = null;

                    // ---- FROM date (highest priority) ----
                    String fromStr = exp.path("from").asText(null);
                    if (fromStr != null &&
                        !"0000-00-00".equals(fromStr) &&
                        !"1970-01-01".equals(fromStr)) {

                        try {
                            candidateDate = LocalDate.parse(fromStr, formatter);
                        } catch (Exception e) {
                            System.out.println("Invalid FROM date ignored: " + fromStr);
                        }
                    }

                    // ---- TO date (only if FROM missing) ----
                    if (candidateDate == null) {
                        String toStr = exp.path("to").asText(null);
                        if (toStr != null &&
                            !"0000-00-00".equals(toStr) &&
                            !"1970-01-01".equals(toStr)) {

                            try {
                                candidateDate = LocalDate.parse(toStr, formatter);
                            } catch (Exception e) {
                                System.out.println("Invalid TO date ignored: " + toStr);
                            }
                        }
                    }

                    // ---- Selection logic ----
                    if (selectedExp == null ||
                        (candidateDate != null &&
                         (latestDate == null || candidateDate.isAfter(latestDate)))) {

                        selectedExp = exp;
                        latestDate = candidateDate;
                    }
                }

                // ---- If everything was null but only one record exists → still insert ----
                if (selectedExp == null && experience.size() == 1) {
                    selectedExp = experience.get(0);
                    latestDate = null;
                }

                // ---- Save ----
                if (selectedExp != null) {

                    Long nextId = employeeServiceHistoryRepository.findMaxId() + 1;

                    EmployeeServiceHistory history = new EmployeeServiceHistory();
                    history.setId(nextId);
                    history.setEmployeeId(empCodeNewAutoIncremented);

                    history.setFromOrgUnitId(selectedExp.path("ministry").asText(null));
                    history.setToOrgUnitId(selectedExp.path("department").asText(null));
                    history.setNewDesignationId(selectedExp.path("designation").asText(null));

                    // FROM date
                    String fromStr = selectedExp.path("from").asText(null);
                    if (fromStr != null &&
                        !"0000-00-00".equals(fromStr) &&
                        !"1970-01-01".equals(fromStr)) {
                        history.setJoiningDate(java.sql.Date.valueOf(fromStr));
                    }

                    // TO date
                    String toStr = selectedExp.path("to").asText(null);
                    if (toStr != null &&
                        !"0000-00-00".equals(toStr) &&
                        !"1970-01-01".equals(toStr)) {
                        history.setRelievingDate(java.sql.Date.valueOf(toStr));
                    }

                    try {
                        employeeServiceHistoryRepository.saveAndFlush(history);
                        System.out.println(
                            "✅ EmployeeServiceHistory saved for empCode: " +
                            empCodeNew + " using experience logic"
                        );
                    } catch (Exception e) {
                        System.err.println(
                            "❌ Failed saving EmployeeServiceHistory for empCode: " + empCodeNew
                        );
                        e.printStackTrace();
                    }
                }
            }




//Save Personal Details and Languages
            if (personalDetails != null && personalDetails.isArray()) {
                for (JsonNode pd : personalDetails) {
                	System.out.println("Inside Saving Personal Details ");
                    EmployeeBio entity = new EmployeeBio();
                    EmployeeIdentification employeeIdentification = new EmployeeIdentification();
                    Long nextId = employeeIdentificationRepository.findMaxId() + 1;
                    Long gender = (pd.path("gender").asText("").equalsIgnoreCase("Male") ? 1L : 2L);
                    try {
                        if (pd.hasNonNull("dob")) {
                            Date dob = sdf.parse(pd.get("dob").asText());
                            entity.setDob(dob);

                            LocalDate dobLocal = dob.toInstant()
                                                    .atZone(ZoneId.systemDefault())
                                                    .toLocalDate();

                            LocalDate retirementLocal = dobLocal.plusYears(60);

                            Date retirementDate = Date.from(
                                    retirementLocal.atStartOfDay(ZoneId.systemDefault()).toInstant()
                            );

                            entity.setRetirementDate(retirementDate);
                            System.out.println("DOB: " + dob + " | Retirement Date: " + retirementDate);
                        }
                    } catch (ParseException ex) {
                        ex.printStackTrace();
                    }

                    System.out.println("Full name " + fullName);
                    try{
                    entity.setEmployeeName(fullName);
                    entity.setSysObject("N"); 
                    entity.setOuId(OUID); //setting the OUID same as service details where pay_effective_data is NULL
                    entity.setSexId(gender);   
                    entity.setMiddleNameEn(pd.path("middle").asText(null));
                    entity.setPanNumber(pd.path("pan_no").asText(null));
                    if (pd.hasNonNull("religion")) entity.setReligionId(pd.get("religion").asLong());
                    entity.setLastNameEn(pd.path("last_name").asText(null));
                    entity.setFirstNameEn(pd.path("first_name").asText(null));
                    if (pd.hasNonNull("salutation")) entity.setSalutationId(pd.get("salutation").asLong());
                    entity.setStateId("SAVED");
                    if (pd.hasNonNull("blood_group")) entity.setBloodGroupId(pd.get("blood_group").asLong());
                    if (pd.hasNonNull("emp_height")) entity.setHeightCm(pd.get("emp_height").asText());
                    entity.setFatherName(pd.path("father_name").asText(null));
                    entity.setMotherName(pd.path("mother_name").asText(null));
                    entity.setEmployeeId(empCodeNewAutoIncremented);
                    entity.setEmpCode(pd.path("emp_code_new").asText(null));
                    entity.setCreatedOn(new Date());
                    entity.setCreatedBy("ADMIN");
                    entity.setIsActive("Y");
                    entity.setEmployeeStatusId((long)1);
                    entity.setEmployeeTypeId((long)1); 
                    entity.setEmailId(email);

                    if (pd.hasNonNull("mother_tongue")) {
                        Long langId = languageMasterRepository.findLangIdByLangName(pd.get("mother_tongue").asText());
                        entity.setMotherTongueId(String.valueOf(langId));
                    }
                    
                    employeeIdentification.setId(nextId);
                    employeeIdentification.setEmployeeId(empCodeNewAutoIncremented);
                    employeeIdentification.setIdentificationMark(pd.path("identification_mark").asText(null));
                    
                    if (pd.hasNonNull("marital_status")) entity.setMaritalStatusId(pd.get("marital_status").asLong());
                    }
                    catch (Exception e) {
                    	 System.err.println("Error saving Employee details for Employee ID: " + empCodeNew);
                         e.printStackTrace(); 
                         throw e; 
					}
                    try {
                        employeeRepository.saveAndFlush(entity);
                        employeeIdentificationRepository.saveAndFlush(employeeIdentification);
                        System.out.println("Employee details  saved successfully for Employee ID: " + empCodeNew);
                    } catch (Exception e) {
                        System.err.println("Error saving Employee details for Employee ID: " + empCodeNew);
                        e.printStackTrace(); // full stack trace
                        throw e; // optional: rethrow to propagate
                    }
                    // Save languages under personal_detail
                    JsonNode languages = pd.get("languages");
                    if (languages != null && languages.isArray()) {
                        for (JsonNode lang : languages) {
                        	Long nextId1 = languageRepository.findMaxId() + 1;
//                        	Long nextId = qualificationRepository.findMaxId() + 1;
//                        	System.out.println(nextId + " nextId");
                            LanguageBio langEntity = new LanguageBio();
//                            langEntity.setLangId(nextId);
                            langEntity.setEmployeeId(empCodeNewAutoIncremented);
                            if (lang.hasNonNull("read")) langEntity.setReadLevel(lang.get("read").asInt());
                            if (lang.hasNonNull("speak")) langEntity.setSpeakLevel(lang.get("speak").asInt());
                            if (lang.hasNonNull("write")) langEntity.setWriteLevel(lang.get("write").asInt());
                            langEntity.setLanguageKnown(lang.path("language_known").asText(null));
                            langEntity.setCreatedOn(new Date());
                            langEntity.setLangId(nextId1);
                            langEntity.setStartDate(new Date());
                            langEntity.setCreatedBy("ADMIN");
                            languageRepository.saveAndFlush(langEntity);
                        }
                    }
                  }
                }
             //After successfully saving data for the user
            //String uniqueWfoId = "NEWSERVICEBOOK" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

            AugtxWfo wfo = new AugtxWfo();
            wfo.setWfoId(uniqueWfoId);
            wfo.setGroupId("GSIGROUP");
            wfo.setProcessId("NEWSERVICEBOOK");
            wfo.setProcessVersion(1);
            wfo.setBoDefnId("NEWSERVICEBOOKBO");
            wfo.setBoVersion(1); // assuming always 1
            wfo.setStateName("Approved");
            wfo.setActivityStatus("UNCLAIMED");
            wfo.setActivityId("SAVE");
            wfo.setActivityName("Save");
            wfo.setCreatedBy("100322");
            wfo.setIsClosed("N");
            wfo.setCreationTime(new Date());
            wfo.setStateId("APPROVED");

            augtxWfoRepository.saveAndFlush(wfo);

            System.out.println("✅ AUGTX_WFO entry created with WFOID = " + uniqueWfoId);
            
         //  Save into TT_HRMS_SBOOK
            System.out.println("SAVING HRMSSOOK RECORDS IN THE TABLE");
//            String uniqueNjId = "NEWJOINING" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

            HRMSSBOOK sbook = new HRMSSBOOK();
            sbook.setWfoid(uniqueWfoId);  // same as AUGTX_WFO WFOID
            sbook.setEmployeeId(empCodeNewAutoIncremented); // employeeId you generated
            sbook.setNewJoiningId(uniqueNjId); // derive new joining ID
            sbook.setJustification("DATA MIGRATION");

            hrmssbookRepository.saveAndFlush(sbook);
            System.out.println("✅ TT_HRMS_SBOOK entry created with WFOID = " + uniqueWfoId + " and EmployeeID = " + empCodeNewAutoIncremented);

            
            System.out.println("SAVING NJOIN Records data in table: ");
            HRMSNJOIN nJoin = new HRMSNJOIN();
            nJoin.setWfoId(uniqueNjId);
            hrmsnjoinRepository.saveAndFlush(nJoin);

            System.out.println("✅ TT_HRMS_NJOIN entry created with WFOID = " + uniqueWfoId + " and EmployeeID = " + empCodeNewAutoIncremented);
            
            System.out.println("SAVING AUGMS_USER Records data in table: ");
            AugumentUser augumentUser = new AugumentUser();
            augumentUser.setUserId(empCodeNewAutoIncremented);
            augumentUser.setUserPassword(password+"@123");
            augumentUser.setAliasName(fullName);
            augumentUser.setIsActive("Y");
            augumentUser.setUserHandle("ADMIN");
            augumentUser.setCategoryId("EMPLOYEE");
            augumentUser.setOuId(OUID);
            augumentUser.setSysObject("N");
            augumentUser.setCostPerHour(12.3);
            augumentUser.setUsrBrkStatus("N");
            augumentUser.setUserStatus("ACTIVE");
            augumentUser.setStateId("SAVED");
            augumentUser.setCreatedBy("ADMIN");
            augumentUser.setCreatedOn(new Date());
            augumentUser.setEmailId(email);
            try {
            	augumentUserRepository.saveAndFlush(augumentUser);
                System.out.println("augumentUser saved successfully for Employee ID: " + empCodeNew);
            } catch (Exception e) {
                System.err.println("Error saving augumentUser for Employee ID: " + empCodeNew);
                e.printStackTrace(); 
                throw e; 
            }
            System.out.println("✅ AUGMS_USER entry created and EmployeeID = " + empCodeNewAutoIncremented);


            
            }
        } catch (Exception e) {
            throw new RuntimeException("❌ Error parsing and saving Employee Profile JSON", e);
    }
}

    
    
    @Transactional
    public void parseAndSaveNew(JsonNode json, List<String> emailList) {

        System.out.println("Inside parse and save method ");

        // normalize email list once
        Set<String> emailSet = emailList.stream()
                .filter(Objects::nonNull)
                .map(String::toLowerCase)
                .collect(Collectors.toSet());

        try {
            ObjectMapper mapper = new ObjectMapper();

            JsonNode dataArray = json.get("data");
            if (dataArray == null || !dataArray.isArray() || dataArray.isEmpty()) {
                throw new RuntimeException("No employee data found in JSON");
            }

            for (JsonNode dataNode : dataArray) {

                // -------- EMAIL EXTRACTION & FILTER --------
                JsonNode permanentAddr =
                        dataNode.path("emp_address")
                                .path("permanent_address");

                if (!permanentAddr.isArray() || permanentAddr.isEmpty()) {
                    continue;
                }

                String email =
                        permanentAddr.get(0)
                                .path("email_id")
                                .asText(null);

                if (email == null || !emailSet.contains(email.toLowerCase())) {
                    continue; // ❌ skip non-matching employee
                }
            // we assume personal_detail is required to get empCode
            String uniqueWfoId = "NEWSERVICEBOOK" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
            String uniqueNjId = "NEWJOINING" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

            String empCodeNewAutoIncremented = null; 
            String empCodeNew=null;
            String firstName = null;
            String lastName = null;
            String fullName = null;
            String password=null;
            Date joiningDate = null;
            String designationId=null;
            String OUID="1";
            Date dob1 = null;
            Date retirementDate1 = null;
          ///  String email=null;
            JsonNode personalDetails = dataNode.get("personal_detail");
            if (personalDetails != null && personalDetails.isArray() && personalDetails.size() > 0) {
                JsonNode pd = personalDetails.get(0);
                Long empCodeNewBeforeConvertingToString  = employeeRepository.findNextEmployeeId();
                System.out.println("empCodeNewBeforeConvertingToString "+ empCodeNewBeforeConvertingToString);
                empCodeNewAutoIncremented=String.valueOf(empCodeNewBeforeConvertingToString);
                empCodeNew = pd.get("emp_code_new").asText();
                firstName = pd.get("first_name").asText();
                lastName = pd.get("last_name").asText();
                fullName = firstName + " " + lastName;
                password= firstName+lastName;

                System.out.println("Fullname and employee code " +fullName + empCodeNew);
                if (pd.hasNonNull("dob")) {
                     dob1 = sdf.parse(pd.get("dob").asText());

                    LocalDate dobLocal = dob1.toInstant()
                                            .atZone(ZoneId.systemDefault())
                                            .toLocalDate();

                    LocalDate retirementLocal1 = dobLocal.plusYears(60);

                     retirementDate1 = Date.from(
                            retirementLocal1.atStartOfDay(ZoneId.systemDefault()).toInstant()
                    );

                    System.out.println("DOB: " + dob1 + " | Retirement Date: " + retirementDate1);
                }}
             permanentAddr = dataNode.path("emp_address").path("permanent_address").get(0);
             email = permanentAddr.path("email_id").asText(null);
            JsonNode awards = dataNode.get("awards");
            System.out.println("Awards "+ awards);
            if (awards != null && awards.isArray()) {
                for (JsonNode a : awards) {
                	Long nextId = awardRepository.findMaxId() + 1;
                	System.out.println(nextId + " nextId");
                	
                    AwardsBio entity = new AwardsBio();
                    System.out.println("Inside saving awards ");
                	entity.setId(nextId);

                    entity.setDescription(a.path("area").asText(null));
                    entity.setName(a.path("name").asText(null));
                    entity.setType(a.path("type").asText(null));
                    if (a.hasNonNull("year")) {
                        entity.setYear(Integer.parseInt(a.get("year").asText()));
                    }
                    entity.setAwardedBy(a.path("publisher").asText(null));
                    entity.setEmployeeId(empCodeNewAutoIncremented);
                    
                    System.out.println("Next ID = " + nextId + " set in entity = " + entity.getId());
    
                    System.out.println("after seting awards fields ");
                    try {
                        awardRepository.saveAndFlush(entity);
                        System.out.println("Award saved successfully for Employee ID: " + empCodeNew);
                    } catch (Exception e) {
                        System.err.println("Error saving Award for Employee ID: " + empCodeNew);
                        e.printStackTrace(); 
                        throw e; 
                    }
                }
            }

            JsonNode training = dataNode.get("training");
            System.out.println("Training :"+ training);
            if (training != null && training.isArray()) {
                for (JsonNode t : training) {
                	Long nextId = trainingRepository.findMaxId() + 1;
                	System.out.println(nextId + " nextId");
                    TrainingBio entity = new TrainingBio();
                    entity.setRowId(String.valueOf(nextId));
                    entity.setCoursePurpose(t.path("name").asText(null));
                    entity.setRemarks(entity.getRemarks());
                    entity.setFromDate(t.path("from_date").asText(null));
                    entity.setToDate(t.path("to_date").asText(null));
                    entity.setEmployeeId(empCodeNewAutoIncremented);
                    entity.setEmployeeName(fullName);
                    trainingRepository.saveAndFlush(entity);
                }
            }

            JsonNode experience = dataNode.get("experience");
            if (experience != null && experience.isArray()) {
                for (JsonNode e : experience) {
                    ExperienceBio entity = new ExperienceBio();
//                	Long nextId = experienceRepository.findMaxId() + 1;
//                	System.out.println(nextId + " nextId");
                    
                    try {
                        Date fromDate = e.hasNonNull("from") ? sdf.parse(e.get("from").asText()) : null;
                        joiningDate=fromDate;
                        Date toDate = e.hasNonNull("to") ? sdf.parse(e.get("to").asText()) : null;
                        entity.setFromDate(fromDate);
                        entity.setToDate(toDate);
                        entity.setCreatedBy("ADMIN");
                        entity.setCreatedOn(new Date());
                        entity.setStateId("SAVED");
                    } catch (ParseException ex) {
                        ex.printStackTrace();
                    }
//                    entity.setExperienceId(nextId);
                    entity.setLocation(e.path("location").asText(null));
                    entity.setMinistry(e.path("ministry").asText(null));
                    entity.setMajorExp(e.path("major_exp").asText(null));
                    entity.setMinorExp(e.path("minor_exp").asText(null));
                    entity.setDepartment(e.path("department").asText(null));
                    entity.setDesignation(e.path("designation").asText(null));
                    entity.setPostingType(e.path("posting_type").asText(null));
                    entity.setEmployeeId(empCodeNewAutoIncremented);
                    
                    
                    experienceRepository.saveAndFlush(entity);
                }
            }

            //  Save Addresses
            JsonNode empAddress = dataNode.get("emp_address");
            if (empAddress != null) {
                JsonNode present = empAddress.get("present_address");
                if (present != null && present.isArray()) {
                    for (JsonNode addr : present) {
                    	Long nextId = addressRepository.findMaxId() + 1;
                    	System.out.println(nextId + " nextId");
                        EmployeeAddressBio entity = new EmployeeAddressBio();
                        entity.setId(nextId);
                        entity.setScjStatId(addr.path("state").asText(null));
                        entity.setPincode(addr.path("pincode").asText(null));
                        entity.setDistrict(addr.path("district").asText(null));
                        entity.setAddress(addr.path("address_1").asText(null));
                        entity.setEmployeeId(empCodeNewAutoIncremented);
                        entity.setAddressTypeId(15);
                        addressRepository.saveAndFlush(entity);
                    }
                }
                JsonNode permanent = empAddress.get("permanent_address");
                if (permanent != null && permanent.isArray()) {
                    for (JsonNode addr : permanent) {
                    	Long nextId = addressRepository.findMaxId() + 1;
                    	System.out.println(nextId + " nextId");
                        EmployeeAddressBio entity = new EmployeeAddressBio();
                        entity.setId(nextId);
                        entity.setScjStatId(addr.path("state").asText(null));
                        entity.setPincode(addr.path("pincode").asText(null));
                        entity.setDistrict(addr.path("district").asText(null));
                        entity.setAddress(addr.path("address_1").asText(null));
                        entity.setMobileNo(addr.path("mobile_no").asText(null));
                        entity.setAddressTypeId(17);
                  
                        entity.setEmployeeId(empCodeNewAutoIncremented);
                        addressRepository.saveAndFlush(entity);
                    }
                }
            }

            //  Save Qualifications
            JsonNode qualifications = dataNode.get("qualifications");
            if (qualifications != null && qualifications.isArray()) {
                for (JsonNode q : qualifications) {
                	Long nextId = qualificationRepository.findMaxId() + 1;
                	System.out.println(nextId + " nextId");
                    EmpTechQualificationBio entity = new EmpTechQualificationBio();
                    entity.setId(nextId);
                    entity.setMarksObtained(q.path("division").asText(null));
                    entity.setQualifyingYear(q.path("passing_year").asInt());
                    entity.setInstituteName(q.path("university_or_board").asText(null));
                    entity.setEmployeeId(empCodeNewAutoIncremented);
                    
                    qualificationRepository.saveAndFlush(entity);
                }
            }

            //  Save Service Detail
            JsonNode serviceDetails = dataNode.get("service_detail");
            if (serviceDetails != null && serviceDetails.isArray()) {
                for (JsonNode sd : serviceDetails) {
//                	Long nextId = qualificationRepository.findMaxId() + 1;
//                	System.out.println(nextId + " nextId");
                    ServiceDetailBio entity = new ServiceDetailBio();
//                    entity.setServiceDetailId(nextId);
                    entity.setEmployeeId(empCodeNewAutoIncremented);
                //    if (sd.hasNonNull("batch")) entity.setBatch(sd.get("batch").asInt());
               //     entity.setCadre(sd.path("cadre").asText(null));
               //     if (sd.hasNonNull("service")) entity.setServiceId(sd.get("service").asLong());
                    entity.setPayEvent(sd.path("pay_event").asText(null));
                    if (sd.hasNonNull("basic_pay")) entity.setBasicPay(sd.get("basic_pay").asDouble());
                  //  if (sd.hasNonNull("designation")) entity.setDesignationId(sd.get("designation").asLong());
                    entity.setPayMatrixLevel(sd.path("pay_matrix_level").asText(null));
                    entity.setCreatedOn(new Date());
                    entity.setStateId("SAVED");
                    entity.setCreatedBy("ADMIN");
                    try {
                        if (sd.hasNonNull("pay_effective_date")) {
                            entity.setPayEffectiveDate(sdf.parse(sd.get("pay_effective_date").asText()));
                        }
                    } catch (ParseException ex) {
                        ex.printStackTrace();
                    }
                 //   if (sd.hasNonNull("min_or_dept_or_Office")) entity.setMinDeptOfficeId(sd.get("min_or_dept_or_Office").asLong());
                  //  if (sd.hasNonNull("whether_On_deputation")) entity.setWhetherOnDeputation(sd.get("whether_On_deputation").asInt());
                  //  if (sd.hasNonNull("current_nodal_officer_wise")) entity.setCurrentNodalOfficerWise(sd.get("current_nodal_officer_wise").asLong());
                    try {
                        serviceDetailRepository.saveAndFlush(entity);
                        System.out.println("Service Details saved successfully for Employee ID: " + empCodeNew);
                    } catch (Exception e) {
                        System.err.println("Error saving Service Details for Employee ID: " + empCodeNew);
                        e.printStackTrace(); 
                        throw e; 
                    }                }
            }
            
            System.out.println("SAVING Employee Service History Records data in table: ");
            JsonNode serviceDetails1 = dataNode.get("service_detail");

//            if (serviceDetails1 != null && serviceDetails1.isArray()) {
//
//                JsonNode recordToSave = null;
//
//                for (JsonNode sd : serviceDetails1) {
//                    if (!sd.hasNonNull("Pay_effective_date")) {
//                        recordToSave = sd;
//                        break; // stop after first null
//                    }
//                }
//
//                if (recordToSave == null) {
//                    for (JsonNode sd : serviceDetails1) {
//                        if (sd.hasNonNull("Pay_effective_date")) {
//                            recordToSave = sd;
//                            break; // stop after first non-null
//                        }
//                    }
//                }
//
//                if (recordToSave != null) {
//                    Long nextId = employeeServiceHistoryRepository.findMaxId() + 1;
//
//                    EmployeeServiceHistory employeeServiceHistory = new EmployeeServiceHistory();
//                    OUID=recordToSave.path("current_nodal_officer_wise").asText(null);
//                    employeeServiceHistory.setId(nextId);
//                    //employeeServiceHistory.setJoiningDate(new Date());
//                   // employeeServiceHistory.setRelievingDate(retirementDate1); 
//                    employeeServiceHistory.setEmployeeId(empCodeNewAutoIncremented);
//                    employeeServiceHistory.setToOrgUnitId(recordToSave.path("current_nodal_officer_wise").asText(null));
//                    employeeServiceHistory.setNewDesignationId(recordToSave.path("designation").asText(null));
//
//                    try {
//                        employeeServiceHistoryRepository.saveAndFlush(employeeServiceHistory);
//                        System.out.println("Saved record with ID: " + nextId + " for Employee ID: " + empCodeNew);
//                    } catch (Exception e) {
//                        System.err.println("Error saving Employee Service History for Employee ID: " + empCodeNew);
//                        e.printStackTrace();
//                        throw e;
//                    }
//                }
//            }
            if (experience != null && experience.isArray() && experience.size() > 0) {

                JsonNode selectedExp = null;
                LocalDate latestDate = null;
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

                for (JsonNode exp : experience) {

                    LocalDate candidateDate = null;

                    // ---- FROM date (highest priority) ----
                    String fromStr = exp.path("from").asText(null);
                    if (fromStr != null &&
                        !"0000-00-00".equals(fromStr) &&
                        !"1970-01-01".equals(fromStr)) {

                        try {
                            candidateDate = LocalDate.parse(fromStr, formatter);
                        } catch (Exception e) {
                            System.out.println("Invalid FROM date ignored: " + fromStr);
                        }
                    }

                    // ---- TO date (only if FROM missing) ----
                    if (candidateDate == null) {
                        String toStr = exp.path("to").asText(null);
                        if (toStr != null &&
                            !"0000-00-00".equals(toStr) &&
                            !"1970-01-01".equals(toStr)) {

                            try {
                                candidateDate = LocalDate.parse(toStr, formatter);
                            } catch (Exception e) {
                                System.out.println("Invalid TO date ignored: " + toStr);
                            }
                        }
                    }

                    // ---- Selection logic ----
                    if (selectedExp == null ||
                        (candidateDate != null &&
                         (latestDate == null || candidateDate.isAfter(latestDate)))) {

                        selectedExp = exp;
                        latestDate = candidateDate;
                    }
                }

                // ---- If everything was null but only one record exists → still insert ----
                if (selectedExp == null && experience.size() == 1) {
                    selectedExp = experience.get(0);
                    latestDate = null;
                }

                // ---- Save ----
                if (selectedExp != null) {

                    Long nextId = employeeServiceHistoryRepository.findMaxId() + 1;

                    EmployeeServiceHistory history = new EmployeeServiceHistory();
                    history.setId(nextId);
                    history.setEmployeeId(empCodeNewAutoIncremented);

                    history.setFromOrgUnitId(selectedExp.path("ministry").asText(null));
                    history.setToOrgUnitId(selectedExp.path("department").asText(null));
                    history.setNewDesignationId(selectedExp.path("designation").asText(null));

                    // FROM date
                    String fromStr = selectedExp.path("from").asText(null);
                    if (fromStr != null &&
                        !"0000-00-00".equals(fromStr) &&
                        !"1970-01-01".equals(fromStr)) {
                        history.setJoiningDate(java.sql.Date.valueOf(fromStr));
                    }

                    // TO date
                    String toStr = selectedExp.path("to").asText(null);
                    if (toStr != null &&
                        !"0000-00-00".equals(toStr) &&
                        !"1970-01-01".equals(toStr)) {
                        history.setRelievingDate(java.sql.Date.valueOf(toStr));
                    }

                    try {
                        employeeServiceHistoryRepository.saveAndFlush(history);
                        System.out.println(
                            "✅ EmployeeServiceHistory saved for empCode: " +
                            empCodeNew + " using experience logic"
                        );
                    } catch (Exception e) {
                        System.err.println(
                            "❌ Failed saving EmployeeServiceHistory for empCode: " + empCodeNew
                        );
                        e.printStackTrace();
                    }
                }
            }




//Save Personal Details and Languages
            if (personalDetails != null && personalDetails.isArray()) {
                for (JsonNode pd : personalDetails) {
                	System.out.println("Inside Saving Personal Details ");
                    EmployeeBio entity = new EmployeeBio();
                    EmployeeIdentification employeeIdentification = new EmployeeIdentification();
                    Long nextId = employeeIdentificationRepository.findMaxId() + 1;
                    Long gender = (pd.path("gender").asText("").equalsIgnoreCase("Male") ? 1L : 2L);
                    try {
                        if (pd.hasNonNull("dob")) {
                            Date dob = sdf.parse(pd.get("dob").asText());
                            entity.setDob(dob);

                            LocalDate dobLocal = dob.toInstant()
                                                    .atZone(ZoneId.systemDefault())
                                                    .toLocalDate();

                            LocalDate retirementLocal = dobLocal.plusYears(60);

                            Date retirementDate = Date.from(
                                    retirementLocal.atStartOfDay(ZoneId.systemDefault()).toInstant()
                            );

                            entity.setRetirementDate(retirementDate);
                            System.out.println("DOB: " + dob + " | Retirement Date: " + retirementDate);
                        }
                    } catch (ParseException ex) {
                        ex.printStackTrace();
                    }

                    System.out.println("Full name " + fullName);
                    try{
                    entity.setEmployeeName(fullName);
                    entity.setSysObject("N"); 
                    entity.setOuId(OUID); //setting the OUID same as service details where pay_effective_data is NULL
                    entity.setSexId(gender);   
                    entity.setMiddleNameEn(pd.path("middle").asText(null));
                    entity.setPanNumber(pd.path("pan_no").asText(null));
                    if (pd.hasNonNull("religion")) entity.setReligionId(pd.get("religion").asLong());
                    entity.setLastNameEn(pd.path("last_name").asText(null));
                    entity.setFirstNameEn(pd.path("first_name").asText(null));
                    if (pd.hasNonNull("salutation")) entity.setSalutationId(pd.get("salutation").asLong());
                    entity.setStateId("SAVED");
                    if (pd.hasNonNull("blood_group")) entity.setBloodGroupId(pd.get("blood_group").asLong());
                    if (pd.hasNonNull("emp_height")) entity.setHeightCm(pd.get("emp_height").asText());
                    entity.setFatherName(pd.path("father_name").asText(null));
                    entity.setMotherName(pd.path("mother_name").asText(null));
                    entity.setEmployeeId(empCodeNewAutoIncremented);
                    entity.setEmpCode(pd.path("emp_code_new").asText(null));
                    entity.setCreatedOn(new Date());
                    entity.setCreatedBy("ADMIN");
                    entity.setIsActive("Y");
                    entity.setEmployeeStatusId((long)1);
                    entity.setEmployeeTypeId((long)1); 
                    entity.setEmailId(email);

                    if (pd.hasNonNull("mother_tongue")) {
                        Long langId = languageMasterRepository.findLangIdByLangName(pd.get("mother_tongue").asText());
                        entity.setMotherTongueId(String.valueOf(langId));
                    }
                    
                    employeeIdentification.setId(nextId);
                    employeeIdentification.setEmployeeId(empCodeNewAutoIncremented);
                    employeeIdentification.setIdentificationMark(pd.path("identification_mark").asText(null));
                    
                    if (pd.hasNonNull("marital_status")) entity.setMaritalStatusId(pd.get("marital_status").asLong());
                    }
                    catch (Exception e) {
                    	 System.err.println("Error saving Employee details for Employee ID: " + empCodeNew);
                         e.printStackTrace(); 
                         throw e; 
					}
                    try {
                        employeeRepository.saveAndFlush(entity);
                        employeeIdentificationRepository.saveAndFlush(employeeIdentification);
                        System.out.println("Employee details  saved successfully for Employee ID: " + empCodeNew);
                    } catch (Exception e) {
                        System.err.println("Error saving Employee details for Employee ID: " + empCodeNew);
                        e.printStackTrace(); // full stack trace
                        throw e; // optional: rethrow to propagate
                    }
                    // Save languages under personal_detail
                    JsonNode languages = pd.get("languages");
                    if (languages != null && languages.isArray()) {
                        for (JsonNode lang : languages) {
                        	Long nextId1 = languageRepository.findMaxId() + 1;
//                        	Long nextId = qualificationRepository.findMaxId() + 1;
//                        	System.out.println(nextId + " nextId");
                            LanguageBio langEntity = new LanguageBio();
//                            langEntity.setLangId(nextId);
                            langEntity.setEmployeeId(empCodeNewAutoIncremented);
                            if (lang.hasNonNull("read")) langEntity.setReadLevel(lang.get("read").asInt());
                            if (lang.hasNonNull("speak")) langEntity.setSpeakLevel(lang.get("speak").asInt());
                            if (lang.hasNonNull("write")) langEntity.setWriteLevel(lang.get("write").asInt());
                            langEntity.setLanguageKnown(lang.path("language_known").asText(null));
                            langEntity.setCreatedOn(new Date());
                            langEntity.setLangId(nextId1);
                            langEntity.setStartDate(new Date());
                            langEntity.setCreatedBy("ADMIN");
                            languageRepository.saveAndFlush(langEntity);
                        }
                    }
                  }
                }
             //After successfully saving data for the user
            //String uniqueWfoId = "NEWSERVICEBOOK" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

            AugtxWfo wfo = new AugtxWfo();
            wfo.setWfoId(uniqueWfoId);
            wfo.setGroupId("GSIGROUP");
            wfo.setProcessId("NEWSERVICEBOOK");
            wfo.setProcessVersion(1);
            wfo.setBoDefnId("NEWSERVICEBOOKBO");
            wfo.setBoVersion(1); // assuming always 1
            wfo.setStateName("Approved");
            wfo.setActivityStatus("UNCLAIMED");
            wfo.setActivityId("SAVE");
            wfo.setActivityName("Save");
            wfo.setCreatedBy("100322");
            wfo.setIsClosed("N");
            wfo.setCreationTime(new Date());
            wfo.setStateId("APPROVED");

            augtxWfoRepository.saveAndFlush(wfo);

            System.out.println("✅ AUGTX_WFO entry created with WFOID = " + uniqueWfoId);
            
         //  Save into TT_HRMS_SBOOK
            System.out.println("SAVING HRMSSOOK RECORDS IN THE TABLE");
//            String uniqueNjId = "NEWJOINING" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

            HRMSSBOOK sbook = new HRMSSBOOK();
            sbook.setWfoid(uniqueWfoId);  // same as AUGTX_WFO WFOID
            sbook.setEmployeeId(empCodeNewAutoIncremented); // employeeId you generated
            sbook.setNewJoiningId(uniqueNjId); // derive new joining ID
            sbook.setJustification("DATA MIGRATION");

            hrmssbookRepository.saveAndFlush(sbook);
            System.out.println("✅ TT_HRMS_SBOOK entry created with WFOID = " + uniqueWfoId + " and EmployeeID = " + empCodeNewAutoIncremented);

            
            System.out.println("SAVING NJOIN Records data in table: ");
            HRMSNJOIN nJoin = new HRMSNJOIN();
            nJoin.setWfoId(uniqueNjId);
            hrmsnjoinRepository.saveAndFlush(nJoin);

            System.out.println("✅ TT_HRMS_NJOIN entry created with WFOID = " + uniqueWfoId + " and EmployeeID = " + empCodeNewAutoIncremented);
            
            System.out.println("SAVING AUGMS_USER Records data in table: ");
            AugumentUser augumentUser = new AugumentUser();
            augumentUser.setUserId(empCodeNewAutoIncremented);
            augumentUser.setUserPassword(password+"@123");
            augumentUser.setAliasName(fullName);
            augumentUser.setIsActive("Y");
            augumentUser.setUserHandle("ADMIN");
            augumentUser.setCategoryId("EMPLOYEE");
            augumentUser.setOuId(OUID);
            augumentUser.setSysObject("N");
            augumentUser.setCostPerHour(12.3);
            augumentUser.setUsrBrkStatus("N");
            augumentUser.setUserStatus("ACTIVE");
            augumentUser.setStateId("SAVED");
            augumentUser.setCreatedBy("ADMIN");
            augumentUser.setCreatedOn(new Date());
            augumentUser.setEmailId(email);
            try {
            	augumentUserRepository.saveAndFlush(augumentUser);
                System.out.println("augumentUser saved successfully for Employee ID: " + empCodeNew);
            } catch (Exception e) {
                System.err.println("Error saving augumentUser for Employee ID: " + empCodeNew);
                e.printStackTrace(); 
                throw e; 
            }
            System.out.println("✅ AUGMS_USER entry created and EmployeeID = " + empCodeNewAutoIncremented);


            }

        } catch (Exception e) {
            throw new RuntimeException("❌ Error parsing and saving Employee Profile JSON", e);
    }
}

    
    //SAVE THE EMPLOYEE DETAILS AND ALSO ADD DETAILS IN AUGXWFO,HRMS-SBOOK,HRMS-NJOIN
    @Transactional
    public void parseAndSaveNew2(JsonNode json) {
    	System.out.println("Inside parse and save method ");
        try {
            ObjectMapper mapper = new ObjectMapper();
            
//            JsonNode root = mapper.(json);
            JsonNode dataArray = json.get("data");
            if (dataArray == null || !dataArray.isArray() || dataArray.isEmpty()) {
                throw new RuntimeException("No employee data found in JSON");
            }
            Set<Integer> allowedDepartments = Set.of(4572, 2585, 4573);

            
            for (JsonNode dataNode : dataArray) {
            	
                JsonNode experienceArr = dataNode.get("experience");

                if (experienceArr == null || !experienceArr.isArray() || experienceArr.isEmpty()) {
                    System.out.println("❌ No experience found");
                    continue;
                }

                JsonNode selectedExp = null;
                LocalDate latestDate = null;
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

                for (JsonNode exp : experienceArr) {
                	System.out.println();
                    LocalDate candidateDate = null;

                    String fromStr = exp.path("from").asText(null);
                    if (fromStr != null && !"0000-00-00".equals(fromStr) && !"1970-01-01".equals(fromStr)) {
                        try {
                            candidateDate = LocalDate.parse(fromStr, formatter);
                        } catch (Exception ignored) {}
                    }

                    if (candidateDate == null) {
                        String toStr = exp.path("to").asText(null);
                        if (toStr != null && !"0000-00-00".equals(toStr) && !"1970-01-01".equals(toStr)) {
                            try {
                                candidateDate = LocalDate.parse(toStr, formatter);
                            } catch (Exception ignored) {}
                        }
                    }

                    if (selectedExp == null ||
                            (candidateDate != null &&
                                    (latestDate == null || candidateDate.isAfter(latestDate)))) {
                        selectedExp = exp;
                        latestDate = candidateDate;
                    }
                }
                if (selectedExp == null) {
                    System.out.println("❌ Skipped: No valid experience");
                    continue;
                }
                System.out.println("SELECTED EXPERIENCE : "+ selectedExp);
                // ✅ FINAL DEPARTMENT CHECK (MOST IMPORTANT)
                int deptId = selectedExp.path("department").asInt();

                if (!allowedDepartments.contains(deptId)) {
                    System.out.println("❌ Skipped: Dept not allowed -> " + deptId);
                    continue; 
                }

                System.out.println("✅ Employee passed dept filter: " + deptId);
            // we assume personal_detail is required to get empCode
            String uniqueWfoId = "NEWSERVICEBOOK" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
            String uniqueNjId = "NEWJOINING" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

            String empCodeNewAutoIncremented = null; 
            String empCodeNew=null;
            String firstName = null;
            String lastName = null;
            String fullName = null;
            String password=null;
            Date joiningDate = null;
            String designationId=null;
            String OUID="1";
            Date dob1 = null;
            Date retirementDate1 = null;
            String email=null;
            JsonNode personalDetails = dataNode.get("personal_detail");
            if (personalDetails != null && personalDetails.isArray() && personalDetails.size() > 0) {
                JsonNode pd = personalDetails.get(0);
                Long empCodeNewBeforeConvertingToString  = employeeRepository.findNextEmployeeId();
                System.out.println("empCodeNewBeforeConvertingToString "+ empCodeNewBeforeConvertingToString);
                empCodeNewAutoIncremented=String.valueOf(empCodeNewBeforeConvertingToString);
                empCodeNew = pd.get("emp_code_new").asText();
                firstName = pd.get("first_name").asText();
                lastName = pd.get("last_name").asText();
                fullName = firstName + " " + lastName;
                password= firstName+lastName;

                System.out.println("Fullname and employee code " +fullName + empCodeNew);
                if (pd.hasNonNull("dob")) {
                     dob1 = sdf.parse(pd.get("dob").asText());

                    LocalDate dobLocal = dob1.toInstant()
                                            .atZone(ZoneId.systemDefault())
                                            .toLocalDate();

                    LocalDate retirementLocal1 = dobLocal.plusYears(60);

                     retirementDate1 = Date.from(
                            retirementLocal1.atStartOfDay(ZoneId.systemDefault()).toInstant()
                    );

                    System.out.println("DOB: " + dob1 + " | Retirement Date: " + retirementDate1);
                }}
            JsonNode permanentAddr = dataNode.path("emp_address").path("permanent_address").get(0);
             email = permanentAddr.path("email_id").asText(null);
            JsonNode awards = dataNode.get("awards");
            System.out.println("Awards "+ awards);
            if (awards != null && awards.isArray()) {
                for (JsonNode a : awards) {
                	Long nextId = awardRepository.findMaxId() + 1;
                	System.out.println(nextId + " nextId");
                	
                    AwardsBio entity = new AwardsBio();
                    System.out.println("Inside saving awards ");
                	entity.setId(nextId);

                    entity.setDescription(a.path("area").asText(null));
                    entity.setName(a.path("name").asText(null));
                    entity.setType(a.path("type").asText(null));
                    if (a.hasNonNull("year")) {
                        entity.setYear(Integer.parseInt(a.get("year").asText()));
                    }
                    entity.setAwardedBy(a.path("publisher").asText(null));
                    entity.setEmployeeId(empCodeNewAutoIncremented);
                    
                    System.out.println("Next ID = " + nextId + " set in entity = " + entity.getId());
    
                    System.out.println("after seting awards fields ");
                    try {
                        awardRepository.saveAndFlush(entity);
                        System.out.println("Award saved successfully for Employee ID: " + empCodeNew);
                    } catch (Exception e) {
                        System.err.println("Error saving Award for Employee ID: " + empCodeNew);
                        e.printStackTrace(); 
                        throw e; 
                    }
                }
            }

            JsonNode training = dataNode.get("training");
            System.out.println("Training :"+ training);
            if (training != null && training.isArray()) {
                for (JsonNode t : training) {
                	Long nextId = trainingRepository.findMaxId() + 1;
                	System.out.println(nextId + " nextId");
                    TrainingBio entity = new TrainingBio();
                    entity.setRowId(String.valueOf(nextId));
                    entity.setCoursePurpose(t.path("name").asText(null));
                    entity.setRemarks(entity.getRemarks());
                    entity.setFromDate(t.path("from_date").asText(null));
                    entity.setToDate(t.path("to_date").asText(null));
                    entity.setEmployeeId(empCodeNewAutoIncremented);
                    entity.setEmployeeName(fullName);
                    trainingRepository.saveAndFlush(entity);
                }
            }

            JsonNode experience = dataNode.get("experience");
            if (experience != null && experience.isArray()) {
                for (JsonNode e : experience) {
                    ExperienceBio entity = new ExperienceBio();
//                	Long nextId = experienceRepository.findMaxId() + 1;
//                	System.out.println(nextId + " nextId");
                    
                    try {
                        Date fromDate = e.hasNonNull("from") ? sdf.parse(e.get("from").asText()) : null;
                        joiningDate=fromDate;
                        Date toDate = e.hasNonNull("to") ? sdf.parse(e.get("to").asText()) : null;
                        entity.setFromDate(fromDate);
                        entity.setToDate(toDate);
                        entity.setCreatedBy("ADMIN");
                        entity.setCreatedOn(new Date());
                        entity.setStateId("SAVED");
                    } catch (ParseException ex) {
                        ex.printStackTrace();
                    }
//                    entity.setExperienceId(nextId);
                    entity.setLocation(e.path("location").asText(null));
                    entity.setMinistry(e.path("ministry").asText(null));
                    entity.setMajorExp(e.path("major_exp").asText(null));
                    entity.setMinorExp(e.path("minor_exp").asText(null));
                    entity.setDepartment(e.path("department").asText(null));
                    entity.setDesignation(e.path("designation").asText(null));
                    entity.setPostingType(e.path("posting_type").asText(null));
                    entity.setEmployeeId(empCodeNewAutoIncremented);
                    
                    
                    experienceRepository.saveAndFlush(entity);
                }
            }

            //  Save Addresses
            JsonNode empAddress = dataNode.get("emp_address");
            if (empAddress != null) {
                JsonNode present = empAddress.get("present_address");
                if (present != null && present.isArray()) {
                    for (JsonNode addr : present) {
                    	Long nextId = addressRepository.findMaxId() + 1;
                    	System.out.println(nextId + " nextId");
                        EmployeeAddressBio entity = new EmployeeAddressBio();
                        entity.setId(nextId);
                        entity.setScjStatId(addr.path("state").asText(null));
                        entity.setPincode(addr.path("pincode").asText(null));
                        entity.setDistrict(addr.path("district").asText(null));
                        entity.setAddress(addr.path("address_1").asText(null));
                        entity.setEmployeeId(empCodeNewAutoIncremented);
                        entity.setAddressTypeId(15);
                        addressRepository.saveAndFlush(entity);
                    }
                }
                JsonNode permanent = empAddress.get("permanent_address");
                if (permanent != null && permanent.isArray()) {
                    for (JsonNode addr : permanent) {
                    	Long nextId = addressRepository.findMaxId() + 1;
                    	System.out.println(nextId + " nextId");
                        EmployeeAddressBio entity = new EmployeeAddressBio();
                        entity.setId(nextId);
                        entity.setScjStatId(addr.path("state").asText(null));
                        entity.setPincode(addr.path("pincode").asText(null));
                        entity.setDistrict(addr.path("district").asText(null));
                        entity.setAddress(addr.path("address_1").asText(null));
                        entity.setMobileNo(addr.path("mobile_no").asText(null));
                        entity.setAddressTypeId(17);
                  
                        entity.setEmployeeId(empCodeNewAutoIncremented);
                        addressRepository.saveAndFlush(entity);
                    }
                }
            }

            //  Save Qualifications
            JsonNode qualifications = dataNode.get("qualifications");
            if (qualifications != null && qualifications.isArray()) {
                for (JsonNode q : qualifications) {
                	Long nextId = qualificationRepository.findMaxId() + 1;
                	System.out.println(nextId + " nextId");
                    EmpTechQualificationBio entity = new EmpTechQualificationBio();
                    entity.setId(nextId);
                    entity.setMarksObtained(q.path("division").asText(null));
                    entity.setQualifyingYear(q.path("passing_year").asInt());
                    entity.setInstituteName(q.path("university_or_board").asText(null));
                    entity.setEmployeeId(empCodeNewAutoIncremented);
                    
                    qualificationRepository.saveAndFlush(entity);
                }
            }

            //  Save Service Detail
            JsonNode serviceDetails = dataNode.get("service_detail");
            if (serviceDetails != null && serviceDetails.isArray()) {
                for (JsonNode sd : serviceDetails) {
//                	Long nextId = qualificationRepository.findMaxId() + 1;
//                	System.out.println(nextId + " nextId");
                    ServiceDetailBio entity = new ServiceDetailBio();
//                    entity.setServiceDetailId(nextId);
                    entity.setEmployeeId(empCodeNewAutoIncremented);
                //    if (sd.hasNonNull("batch")) entity.setBatch(sd.get("batch").asInt());
               //     entity.setCadre(sd.path("cadre").asText(null));
               //     if (sd.hasNonNull("service")) entity.setServiceId(sd.get("service").asLong());
                    entity.setPayEvent(sd.path("pay_event").asText(null));
                    if (sd.hasNonNull("basic_pay")) entity.setBasicPay(sd.get("basic_pay").asDouble());
                  //  if (sd.hasNonNull("designation")) entity.setDesignationId(sd.get("designation").asLong());
                    entity.setPayMatrixLevel(sd.path("pay_matrix_level").asText(null));
                    entity.setCreatedOn(new Date());
                    entity.setStateId("SAVED");
                    entity.setCreatedBy("ADMIN");
                    try {
                        if (sd.hasNonNull("pay_effective_date")) {
                            entity.setPayEffectiveDate(sdf.parse(sd.get("pay_effective_date").asText()));
                        }
                    } catch (ParseException ex) {
                        ex.printStackTrace();
                    }
                 //   if (sd.hasNonNull("min_or_dept_or_Office")) entity.setMinDeptOfficeId(sd.get("min_or_dept_or_Office").asLong());
                  //  if (sd.hasNonNull("whether_On_deputation")) entity.setWhetherOnDeputation(sd.get("whether_On_deputation").asInt());
                  //  if (sd.hasNonNull("current_nodal_officer_wise")) entity.setCurrentNodalOfficerWise(sd.get("current_nodal_officer_wise").asLong());
                    try {
                        serviceDetailRepository.saveAndFlush(entity);
                        System.out.println("Service Details saved successfully for Employee ID: " + empCodeNew);
                    } catch (Exception e) {
                        System.err.println("Error saving Service Details for Employee ID: " + empCodeNew);
                        e.printStackTrace(); 
                        throw e; 
                    }                }
            }
            
            System.out.println("SAVING Employee Service History Records data in table: ");
            JsonNode serviceDetails1 = dataNode.get("service_detail");

//            if (serviceDetails1 != null && serviceDetails1.isArray()) {
//
//                JsonNode recordToSave = null;
//
//                for (JsonNode sd : serviceDetails1) {
//                    if (!sd.hasNonNull("Pay_effective_date")) {
//                        recordToSave = sd;
//                        break; // stop after first null
//                    }
//                }
//
//                if (recordToSave == null) {
//                    for (JsonNode sd : serviceDetails1) {
//                        if (sd.hasNonNull("Pay_effective_date")) {
//                            recordToSave = sd;
//                            break; // stop after first non-null
//                        }
//                    }
//                }
//
//                if (recordToSave != null) {
//                    Long nextId = employeeServiceHistoryRepository.findMaxId() + 1;
//
//                    EmployeeServiceHistory employeeServiceHistory = new EmployeeServiceHistory();
//                    OUID=recordToSave.path("current_nodal_officer_wise").asText(null);
//                    employeeServiceHistory.setId(nextId);
//                    //employeeServiceHistory.setJoiningDate(new Date());
//                   // employeeServiceHistory.setRelievingDate(retirementDate1); 
//                    employeeServiceHistory.setEmployeeId(empCodeNewAutoIncremented);
//                    employeeServiceHistory.setToOrgUnitId(recordToSave.path("current_nodal_officer_wise").asText(null));
//                    employeeServiceHistory.setNewDesignationId(recordToSave.path("designation").asText(null));
//
//                    try {
//                        employeeServiceHistoryRepository.saveAndFlush(employeeServiceHistory);
//                        System.out.println("Saved record with ID: " + nextId + " for Employee ID: " + empCodeNew);
//                    } catch (Exception e) {
//                        System.err.println("Error saving Employee Service History for Employee ID: " + empCodeNew);
//                        e.printStackTrace();
//                        throw e;
//                    }
//                }
//            }
            if (experience != null && experience.isArray() && experience.size() > 0) {

//                JsonNode selectedExp = null;
//                LocalDate latestDate = null;
//                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

                for (JsonNode exp : experience) {

                    LocalDate candidateDate = null;

                    // ---- FROM date (highest priority) ----
                    String fromStr = exp.path("from").asText(null);
                    if (fromStr != null &&
                        !"0000-00-00".equals(fromStr) &&
                        !"1970-01-01".equals(fromStr)) {

                        try {
                            candidateDate = LocalDate.parse(fromStr, formatter);
                        } catch (Exception e) {
                            System.out.println("Invalid FROM date ignored: " + fromStr);
                        }
                    }

                    // ---- TO date (only if FROM missing) ----
                    if (candidateDate == null) {
                        String toStr = exp.path("to").asText(null);
                        if (toStr != null &&
                            !"0000-00-00".equals(toStr) &&
                            !"1970-01-01".equals(toStr)) {

                            try {
                                candidateDate = LocalDate.parse(toStr, formatter);
                            } catch (Exception e) {
                                System.out.println("Invalid TO date ignored: " + toStr);
                            }
                        }
                    }

                    // ---- Selection logic ----
                    if (selectedExp == null ||
                        (candidateDate != null &&
                         (latestDate == null || candidateDate.isAfter(latestDate)))) {

                        selectedExp = exp;
                        latestDate = candidateDate;
                    }
                }

                // ---- If everything was null but only one record exists → still insert ----
                if (selectedExp == null && experience.size() == 1) {
                    selectedExp = experience.get(0);
                    latestDate = null;
                }

                // ---- Save ----
                if (selectedExp != null) {

                    Long nextId = employeeServiceHistoryRepository.findMaxId() + 1;

                    EmployeeServiceHistory history = new EmployeeServiceHistory();
                    history.setId(nextId);
                    history.setEmployeeId(empCodeNewAutoIncremented);

                    history.setFromOrgUnitId(selectedExp.path("ministry").asText(null));
                    history.setToOrgUnitId(selectedExp.path("department").asText(null));
                    history.setNewDesignationId(selectedExp.path("designation").asText(null));

                    // FROM date
                    String fromStr = selectedExp.path("from").asText(null);
                    if (fromStr != null &&
                        !"0000-00-00".equals(fromStr) &&
                        !"1970-01-01".equals(fromStr)) {
                        history.setJoiningDate(java.sql.Date.valueOf(fromStr));
                    }

                    // TO date
                    String toStr = selectedExp.path("to").asText(null);
                    if (toStr != null &&
                        !"0000-00-00".equals(toStr) &&
                        !"1970-01-01".equals(toStr)) {
                        history.setRelievingDate(java.sql.Date.valueOf(toStr));
                    }

                    try {
                        employeeServiceHistoryRepository.saveAndFlush(history);
                        System.out.println(
                            "✅ EmployeeServiceHistory saved for empCode: " +
                            empCodeNew + " using experience logic"
                        );
                    } catch (Exception e) {
                        System.err.println(
                            "❌ Failed saving EmployeeServiceHistory for empCode: " + empCodeNew
                        );
                        e.printStackTrace();
                    }
                }
            }




//Save Personal Details and Languages
            if (personalDetails != null && personalDetails.isArray()) {
                for (JsonNode pd : personalDetails) {
                	System.out.println("Inside Saving Personal Details ");
                    EmployeeBio entity = new EmployeeBio();
                    EmployeeIdentification employeeIdentification = new EmployeeIdentification();
                    Long nextId = employeeIdentificationRepository.findMaxId() + 1;
                    Long gender = (pd.path("gender").asText("").equalsIgnoreCase("Male") ? 1L : 2L);
                    try {
                        if (pd.hasNonNull("dob")) {
                            Date dob = sdf.parse(pd.get("dob").asText());
                            entity.setDob(dob);

                            LocalDate dobLocal = dob.toInstant()
                                                    .atZone(ZoneId.systemDefault())
                                                    .toLocalDate();

                            LocalDate retirementLocal = dobLocal.plusYears(60);

                            Date retirementDate = Date.from(
                                    retirementLocal.atStartOfDay(ZoneId.systemDefault()).toInstant()
                            );

                            entity.setRetirementDate(retirementDate);
                            System.out.println("DOB: " + dob + " | Retirement Date: " + retirementDate);
                        }
                    } catch (ParseException ex) {
                        ex.printStackTrace();
                    }

                    System.out.println("Full name " + fullName);
                    try{
                    entity.setEmployeeName(fullName);
                    entity.setSysObject("N"); 
                    entity.setOuId(OUID); //setting the OUID same as service details where pay_effective_data is NULL
                    entity.setSexId(gender);   
                    entity.setMiddleNameEn(pd.path("middle").asText(null));
                    entity.setPanNumber(pd.path("pan_no").asText(null));
                    if (pd.hasNonNull("religion")) entity.setReligionId(pd.get("religion").asLong());
                    entity.setLastNameEn(pd.path("last_name").asText(null));
                    entity.setFirstNameEn(pd.path("first_name").asText(null));
                    if (pd.hasNonNull("salutation")) entity.setSalutationId(pd.get("salutation").asLong());
                    entity.setStateId("SAVED");
                    if (pd.hasNonNull("blood_group")) entity.setBloodGroupId(pd.get("blood_group").asLong());
                    if (pd.hasNonNull("emp_height")) entity.setHeightCm(pd.get("emp_height").asText());
                    entity.setFatherName(pd.path("father_name").asText(null));
                    entity.setMotherName(pd.path("mother_name").asText(null));
                    entity.setEmployeeId(empCodeNewAutoIncremented);
                    entity.setEmpCode(pd.path("emp_code_new").asText(null));
                    entity.setCreatedOn(new Date());
                    entity.setCreatedBy("ADMIN");
                    entity.setIsActive("Y");
                    entity.setEmployeeStatusId((long)1);
                    entity.setEmployeeTypeId((long)1); 
                    entity.setEmailId(email);

                    if (pd.hasNonNull("mother_tongue")) {
                        Long langId = languageMasterRepository.findLangIdByLangName(pd.get("mother_tongue").asText());
                        entity.setMotherTongueId(String.valueOf(langId));
                    }
                    
                    employeeIdentification.setId(nextId);
                    employeeIdentification.setEmployeeId(empCodeNewAutoIncremented);
                    employeeIdentification.setIdentificationMark(pd.path("identification_mark").asText(null));
                    
                    if (pd.hasNonNull("marital_status")) entity.setMaritalStatusId(pd.get("marital_status").asLong());
                    }
                    catch (Exception e) {
                    	 System.err.println("Error saving Employee details for Employee ID: " + empCodeNew);
                         e.printStackTrace(); 
                         throw e; 
					}
                    try {
                        employeeRepository.saveAndFlush(entity);
                        employeeIdentificationRepository.saveAndFlush(employeeIdentification);
                        System.out.println("Employee details  saved successfully for Employee ID: " + empCodeNew);
                    } catch (Exception e) {
                        System.err.println("Error saving Employee details for Employee ID: " + empCodeNew);
                        e.printStackTrace(); // full stack trace
                        throw e; // optional: rethrow to propagate
                    }
                    // Save languages under personal_detail
                    JsonNode languages = pd.get("languages");
                    if (languages != null && languages.isArray()) {
                        for (JsonNode lang : languages) {
                        	Long nextId1 = languageRepository.findMaxId() + 1;
//                        	Long nextId = qualificationRepository.findMaxId() + 1;
//                        	System.out.println(nextId + " nextId");
                            LanguageBio langEntity = new LanguageBio();
//                            langEntity.setLangId(nextId);
                            langEntity.setEmployeeId(empCodeNewAutoIncremented);
                            if (lang.hasNonNull("read")) langEntity.setReadLevel(lang.get("read").asInt());
                            if (lang.hasNonNull("speak")) langEntity.setSpeakLevel(lang.get("speak").asInt());
                            if (lang.hasNonNull("write")) langEntity.setWriteLevel(lang.get("write").asInt());
                            langEntity.setLanguageKnown(lang.path("language_known").asText(null));
                            langEntity.setCreatedOn(new Date());
                            langEntity.setLangId(nextId1);
                            langEntity.setStartDate(new Date());
                            langEntity.setCreatedBy("ADMIN");
                            languageRepository.saveAndFlush(langEntity);
                        }
                    }
                  }
                }
             //After successfully saving data for the user
            //String uniqueWfoId = "NEWSERVICEBOOK" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

            AugtxWfo wfo = new AugtxWfo();
            wfo.setWfoId(uniqueWfoId);
            wfo.setGroupId("GSIGROUP");
            wfo.setProcessId("NEWSERVICEBOOK");
            wfo.setProcessVersion(1);
            wfo.setBoDefnId("NEWSERVICEBOOKBO");
            wfo.setBoVersion(1); // assuming always 1
            wfo.setStateName("Approved");
            wfo.setActivityStatus("UNCLAIMED");
            wfo.setActivityId("SAVE");
            wfo.setActivityName("Save");
            wfo.setCreatedBy("100322");
            wfo.setIsClosed("N");
            wfo.setCreationTime(new Date());
            wfo.setStateId("APPROVED");

            augtxWfoRepository.saveAndFlush(wfo);

            System.out.println("✅ AUGTX_WFO entry created with WFOID = " + uniqueWfoId);
            
         //  Save into TT_HRMS_SBOOK
            System.out.println("SAVING HRMSSOOK RECORDS IN THE TABLE");
//            String uniqueNjId = "NEWJOINING" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

            HRMSSBOOK sbook = new HRMSSBOOK();
            sbook.setWfoid(uniqueWfoId);  // same as AUGTX_WFO WFOID
            sbook.setEmployeeId(empCodeNewAutoIncremented); // employeeId you generated
            sbook.setNewJoiningId(uniqueNjId); // derive new joining ID
            sbook.setJustification("DATA MIGRATION");

            hrmssbookRepository.saveAndFlush(sbook);
            System.out.println("✅ TT_HRMS_SBOOK entry created with WFOID = " + uniqueWfoId + " and EmployeeID = " + empCodeNewAutoIncremented);

            
            System.out.println("SAVING NJOIN Records data in table: ");
            HRMSNJOIN nJoin = new HRMSNJOIN();
            nJoin.setWfoId(uniqueNjId);
            hrmsnjoinRepository.saveAndFlush(nJoin);

            System.out.println("✅ TT_HRMS_NJOIN entry created with WFOID = " + uniqueWfoId + " and EmployeeID = " + empCodeNewAutoIncremented);
            
            System.out.println("SAVING AUGMS_USER Records data in table: ");
            AugumentUser augumentUser = new AugumentUser();
            augumentUser.setUserId(empCodeNewAutoIncremented);
            augumentUser.setUserPassword(password+"@123");
            augumentUser.setAliasName(fullName);
            augumentUser.setIsActive("Y");
            augumentUser.setUserHandle("ADMIN");
            augumentUser.setCategoryId("EMPLOYEE");
            augumentUser.setOuId(OUID);
            augumentUser.setSysObject("N");
            augumentUser.setCostPerHour(12.3);
            augumentUser.setUsrBrkStatus("N");
            augumentUser.setUserStatus("ACTIVE");
            augumentUser.setStateId("SAVED");
            augumentUser.setCreatedBy("ADMIN");
            augumentUser.setCreatedOn(new Date());
            augumentUser.setEmailId(email);
            try {
            	augumentUserRepository.saveAndFlush(augumentUser);
                System.out.println("augumentUser saved successfully for Employee ID: " + empCodeNew);
            } catch (Exception e) {
                System.err.println("Error saving augumentUser for Employee ID: " + empCodeNew);
                e.printStackTrace(); 
                throw e; 
            }
            System.out.println("✅ AUGMS_USER entry created and EmployeeID = " + empCodeNewAutoIncremented);


            }

        } catch (Exception e) {
            throw new RuntimeException("❌ Error parsing and saving Employee Profile JSON", e);
    }
}
    @Autowired 
    private ClaimMedicalHospitalRepository claimMedicalHospitalRepository;


    @Transactional
    public String saveFromExcelHospital(MultipartFile file) {

        try (InputStream is = file.getInputStream()) {

            Workbook workbook = WorkbookFactory.create(is);
            Sheet sheet = workbook.getSheetAt(0);

            int rowNumber = 0;

            // ✅ Get starting ID ONLY ONCE
            Long idCounter = claimMedicalHospitalRepository.findNextHospitalId();

            for (Row row : sheet) {

                // Skip header
                if (rowNumber++ == 0) continue;

                try {

                    String doctorName = getCellValue(row.getCell(2));
                    String clinicAddress = getCellValue(row.getCell(3));

                    // Skip empty rows
                    if (doctorName == null || doctorName.trim().isEmpty()) continue;

                    ClaimMedicalHospital hospital = new ClaimMedicalHospital();

                    // ✅ Proper ID increment
                    hospital.setHospitalId(idCounter++);

                    hospital.setHospitalCode("NABH");
                    hospital.setHospitalName(doctorName);
                    hospital.setHospitalAddress(clinicAddress);

                    hospital.setStateId("SAVED");
                    hospital.setCreatedBy("8073");
                    hospital.setCreatedOn(new Date());

                    hospital.setModifiedBy("8073");
                    hospital.setModifiedOn(null);

                    hospital.setAccreditation("NABH");
                    hospital.setTierType("TIER 1");
                    hospital.setFacilities("N/A");

                    hospital.setCmpaStateId(null);
                    hospital.setCmpaCityId(null);

                    claimMedicalHospitalRepository.save(hospital);

                
                } catch (Exception ex) {
                    System.out.println("❌ Failed at row: " + rowNumber);
                    ex.printStackTrace();
                }
            }

            return "✅ Excel data saved successfully";

        } catch (Exception e) {
            e.printStackTrace();
            return "❌ Error while processing file: " + e.getMessage();
        }
    }

    // 🔹 Utility method
    private String getCellValue(Cell cell) {
        if (cell == null) return "";

        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();

            case NUMERIC:
                return String.valueOf((long) cell.getNumericCellValue());

            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());

            default:
                return "";
        }
    }

    @Autowired
    private AugmsEmployeeEmailsNewProdRepository augmsEmployeeEmailsNewProdRepository;
    @Transactional
    public String saveProdEmail(MultipartFile file) {

        try (InputStream is = file.getInputStream()) {

            Workbook workbook = WorkbookFactory.create(is);
            Sheet sheet = workbook.getSheetAt(0);


            for (Row row : sheet) {


                try {
                    String email = getCellValue(row.getCell(0)); 

                    if (email == null || email.trim().isEmpty()) continue;

                    AugmsEmployeeEmailsNewProd entity = new AugmsEmployeeEmailsNewProd();
                    entity.setEmailId(email.trim());

                    // ✅ Insert
                    augmsEmployeeEmailsNewProdRepository.save(entity);

                    // ✅ Batch optimization
                  
                } catch (Exception ex) {
                    System.out.println("❌ Failed row: ");
                    ex.printStackTrace();
                }
            }

            return "✅ Emails saved successfully";

        } catch (Exception e) {
            e.printStackTrace();
            return "❌ Error: " + e.getMessage();
        }
    }
    
    @Autowired
    private SalutationRepository salutationRepository2;
    
    @Autowired
    private AugumentOURepository augmentOuRepository;
    
    @Transactional
    public void parseExcelAndSaveEmployeeData(MultipartFile file) {

        System.out.println("Inside parse and save data");
        System.out.println("data we are getting " + file);

        try (Workbook workbook =
                     WorkbookFactory.create(file.getInputStream())) {

            Sheet sheet = workbook.getSheetAt(0);

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("dd-MM-yyyy");

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {

                Row row = sheet.getRow(i);

                if (row == null) {
                    continue;
                }

                // =========================================
                // READ EXCEL VALUES
                // =========================================

                String ehrmsCode =
                        getCellValue1(row.getCell(0));

                String salutation =
                        getCellValue1(row.getCell(1));

                String firstName =
                        getCellValue1(row.getCell(2));

                String employeeName =
                        getCellValue1(row.getCell(3));

                String designation =
                        getCellValue1(row.getCell(4));

                String emailId =
                        getCellValue1(row.getCell(5));

                String oldEmailId =
                        getCellValue1(row.getCell(6));

                String gender =
                        getCellValue1(row.getCell(7));

                String dobString =
                        getCellValue1(row.getCell(8));

                String joiningDateString =
                        getCellValue1(row.getCell(9));

                String officeName =
                        getCellValue1(row.getCell(10));

                // =========================================
                // PARSE DATES
                // =========================================

                LocalDate dob = null;

                LocalDate joiningDate = null;


                if (dobString != null &&
                        !dobString.isBlank()) {

                    dobString = dobString.replace("-", "/");

                    DateTimeFormatter formatter1 =
                            DateTimeFormatter.ofPattern("dd/MM/yyyy");

                    dob = LocalDate.parse(
                            dobString,
                            formatter1);
                }
                

                if (joiningDateString != null &&
                        !joiningDateString.isBlank()) {

                    joiningDateString =
                            joiningDateString.replace("-", "/");

                    DateTimeFormatter formatter1 =
                            DateTimeFormatter.ofPattern("dd/MM/yyyy");

                    joiningDate = LocalDate.parse(
                            joiningDateString,
                            formatter1);
                }

                // =========================================
                // GENERATED VALUES
                // =========================================

                String uniqueWfoId =
                        "NEWSERVICEBOOK" +
                                new SimpleDateFormat(
                                        "yyyyMMddHHmmssSSS")
                                        .format(new Date());

                String uniqueNjId =
                        "NEWJOINING" +
                                new SimpleDateFormat(
                                        "yyyyMMddHHmmssSSS")
                                        .format(new Date());

                Long empSeq =
                        employeeRepository
                                .getNextEmployeeSequence();

                String empId =
                        String.valueOf(empSeq);

                String password =
                		employeeName.replaceAll(" ", "")
                                + "@123";

                String ouId = "1";
                
                String designationId =
                        augmsDesignationRepository
                                .findDesignationIdByName(
                                        designation);

                // =========================================
                // FETCH SALUTATION ID
                // =========================================

                Long salutationId =
                        salutationRepository2
                                .findIdBySalutationName(
                                        salutation);

                if (salutationId == null) {

                    salutationId = 10575L;
                }

                // =========================================
                // SAVE AUGMS_EMPLOYEE
                // =========================================

                EmployeeBio employee =
                        new EmployeeBio();

                employee.setEmployeeId(empId);

                employee.setEmpCode(ehrmsCode);

                employee.setEmployeeName(employeeName);

                employee.setEmailId(emailId);

                employee.setOuId("4624");

                employee.setIsActive("Y");

                employee.setSysObject("N");

                employee.setCreatedBy("ADMIN");

                employee.setCreatedOn(new Date());

                employee.setStateId("SAVED");

                employee.setSalutationId(salutationId);
                
                employee.setEmployeeTypeId(1L);
                
                employee.setEmployeeStatusId(1L);
                
                employee.setFirstNameEn(firstName);
                
                employee.setEhrmsCode(ehrmsCode);
                
                employee.setOfficeCode(ouId);

                employee.setSexId(
                        gender.equalsIgnoreCase("MALE")
                                ? 1L
                                : 2L);

                if (dob != null) {

                    employee.setDob(
                            java.sql.Date.valueOf(dob));

                    employee.setRetirementDate(
                            java.sql.Date.valueOf(
                                    dob.plusYears(60)));
                }

                if (joiningDate != null) {

                    employee.setDojToGsi(
                            java.sql.Date.valueOf(
                                    joiningDate));
                }

                employeeRepository.save(employee);

                // =========================================
                // SAVE SERVICE HISTORY
                // =========================================

                Long historyId =
                        employeeServiceHistoryRepository
                                .getNextServiceHistorySequence();

                EmployeeServiceHistory history =
                        new EmployeeServiceHistory();

                history.setId(historyId);

                history.setEmployeeId(empId);

                history.setNewDesignationId(
                		designationId);


                history.setToOrgUnitId(
                        "4624");

                if (joiningDate != null) {

                    history.setJoiningDate(
                            java.sql.Date.valueOf(
                                    joiningDate));
                }

                employeeServiceHistoryRepository
                        .save(history);

                // =========================================
                // SAVE AUGTX_WFO
                // =========================================

                AugtxWfo wfo =
                        new AugtxWfo();

                wfo.setWfoId(uniqueWfoId);

                wfo.setGroupId("GSIGROUP");

                wfo.setProcessId("NEWSERVICEBOOK");

                wfo.setProcessVersion(1);

                wfo.setBoDefnId("NEWSERVICEBOOKBO");

                wfo.setBoVersion(1);

                wfo.setStateName("Approved");

                wfo.setActivityStatus("UNCLAIMED");

                wfo.setActivityId("SAVE");

                wfo.setActivityName("Save");

                wfo.setCreatedBy("ADMIN");

                wfo.setIsClosed("N");

                wfo.setCreationTime(new Date());

                wfo.setStateId("APPROVED");

                augtxWfoRepository.save(wfo);

                // =========================================
                // SAVE TT_HRMS_SBOOK
                // =========================================

                HRMSSBOOK sbook =
                        new HRMSSBOOK();

                sbook.setWfoid(uniqueWfoId);

                sbook.setEmployeeId(empId);

                sbook.setNewJoiningId(uniqueNjId);

                sbook.setJustification(
                        "DATA MIGRATION");

                hrmssbookRepository.save(sbook);

                // =========================================
                // SAVE NJOIN
                // =========================================

                HRMSNJOIN njoin =
                        new HRMSNJOIN();

                njoin.setWfoId(uniqueNjId);

                hrmsnjoinRepository.save(njoin);

                // =========================================
                // SAVE AUGMS_USER
                // =========================================

                AugumentUser user =
                        new AugumentUser();

                user.setUserId(empId);

                user.setUserPassword(password);

                user.setAliasName(employeeName);

                user.setIsActive("Y");

                user.setUserHandle("ADMIN");

                user.setCategoryId("EMPLOYEE");

                user.setOuId(ouId);

                user.setSysObject("N");

                user.setCostPerHour(12.3);

                user.setUsrBrkStatus("N");

                user.setUserStatus("ACTIVE");

                user.setStateId("SAVED");

                user.setCreatedBy("ADMIN");

                user.setCreatedOn(new Date());

                user.setEmailId(emailId);

                augumentUserRepository.save(user);

                System.out.println(
                        "Employee Migrated Successfully : "
                                + employeeName);
            }

        } catch (Exception e) {

            e.printStackTrace();

            throw new RuntimeException(
                    "Error while parsing excel", e);
        }
    }
    
    
    @Transactional
    public void saveFamilyDetailsFromExcel(
            MultipartFile file) {

        System.out.println(
                "--------------- START: Saving Family Details From Excel ---------------");

        try (Workbook workbook =
                     WorkbookFactory.create(
                             file.getInputStream())) {

            Sheet sheet =
                    workbook.getSheetAt(0);

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern(
                            "EEEE, MMMM dd, yyyy",
                            Locale.ENGLISH);

            for (int i = 1;
                 i <= sheet.getLastRowNum();
                 i++) {

                try {

                    Row row = sheet.getRow(i);

                    if (row == null) {
                        continue;
                    }

                    // =====================================
                    // READ EXCEL DATA
                    // =====================================

                    String empCode =
                            getCellValue1(
                                    row.getCell(0));

                    String memberName =
                            getCellValue1(
                                    row.getCell(1));

                    String relation =
                            getCellValue1(
                                    row.getCell(2));

                    String dobString =
                            getCellValue1(
                                    row.getCell(3));

                    System.out.println(dobString);
                    String maritalStatus =
                            getCellValue1(
                                    row.getCell(4));

                    System.out.println(
                            "\nProcessing Employee Code : "
                                    + empCode);

                    // =====================================
                    // VALIDATION
                    // =====================================

                    if (empCode == null ||
                            empCode.isBlank()) {

                        System.out.println(
                                "⚠️ Empty Employee Code at row : "
                                        + i);

                        continue;
                    }

                    // =====================================
                    // FETCH EMPLOYEE ID
                    // =====================================

                    List<String> ids =
                            employeeRepository
                                    .findEmployeeIdByEmpCode(
                                            empCode);

                    String employeeId =
                            ids.isEmpty()
                                    ? null
                                    : ids.get(0);

                    if (employeeId == null) {

                        System.out.println(
                                "⚠️ Employee not found for : "
                                        + empCode);

                        continue;
                    }
                    Long nextId =
                    		familyRepo.getNextFamilySequence();
                    
//                    Long nextId =
//                    		familyRepo.findMaxId()+1;

                    Long relationId =
                            relationRepo
                                    .findIdByRelationName(
                                            relation);

                    Long maritalStatusId =
                            maritalStatusRepository
                                    .findIdByName(
                                            maritalStatus);

                    Date dob = null;

                    if (dobString != null &&
                            !dobString.isBlank()) {

                        LocalDate localDate =
                                LocalDate.parse(
                                        dobString,
                                        formatter);

                        dob = java.sql.Date.valueOf(
                                localDate);
                    }

                    EmployeeFamilyDetailData entity =
                            new EmployeeFamilyDetailData();

                    entity.setId(nextId);

                    entity.setEmployeeId(employeeId);

                    entity.setMemberName(memberName);

                    entity.setRelationId(relationId);

                    entity.setMaritalStatus(
                            maritalStatusId);

                    entity.setDob(dob);


                    if (relation != null &&
                            (relation.equalsIgnoreCase(
                                    "Daughter")
                             || relation.equalsIgnoreCase(
                                    "Son"))) {

                        entity.setMemberType("CHILD");
                    } else {

                        entity.setMemberType("FAMILY");
                    }

                    entity.setDependent("Y");

                    // =====================================
                    // SAVE
                    // =====================================

                    familyRepo.save(entity);

                    System.out.println(
                            "✅ Family detail saved for : "
                                    + employeeId);

                } catch (Exception rowException) {

                    System.out.println(
                            "❌ Error at row : " + i);

                    rowException.printStackTrace();
                }
            }

        } catch (Exception e) {

            e.printStackTrace();

            throw new RuntimeException(
                    "Error while parsing family excel",
                    e);
        }

        System.out.println(
                "--------------- END: Saving Family Details From Excel ---------------");
    }

//    private String getCellValue1(Cell cell) {
//
//        if (cell == null) {
//
//            return "";
//        }
//
//        DataFormatter formatter =
//                new DataFormatter();
//
//        return formatter
//                .formatCellValue(cell)
//                .trim();
//    }

    private String getCellValue1(Cell cell) {

        if (cell == null) {

            return "";
        }

        DataFormatter formatter =
                new DataFormatter();

        return formatter
                .formatCellValue(cell)
                .trim();
    }
    
    public List<String> generateUpdateQueries(
            MultipartFile file) {

        List<String> queries = new ArrayList<>();

        try (Workbook workbook =
                     WorkbookFactory.create(file.getInputStream())) {

            Sheet sheet = workbook.getSheetAt(0);

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {

                Row row = sheet.getRow(i);

                if (row == null) {
                    continue;
                }

                String empCode =
                		getCellValue2(row.getCell(2));

                String ehrmsCode =
                		getCellValue2(row.getCell(3));

                String email =
                		getCellValue2(row.getCell(7));

                if (email.isBlank()) {
                    continue;
                }

                String query =
                        "UPDATE AUGMENT.AUGMS_EMPLOYEE " +
                        "SET OFFICE_CODE='" + empCode + "', " +
                        "EHRMS_CODE='" + ehrmsCode + "' " +
                        "WHERE EMAIL_ID='" + email + "';";

                queries.add(query);
            }

        } catch (Exception e) {

            throw new RuntimeException(
                    "Error processing excel file",
                    e);
        }

        return queries;
    }

    private String getCellValue2(Cell cell) {

        if (cell == null) {
            return "";
        }

        return new DataFormatter()
                .formatCellValue(cell)
                .trim();
    }

    public void uploadEmployeeExcel840(MultipartFile file) {

    	try (Workbook workbook = WorkbookFactory.create(file.getInputStream())) {
    		
    		Sheet sheet = workbook.getSheetAt(0);

    		for (int i = 1; i <= sheet.getLastRowNum(); i++) {

    		    try {

    		        System.out.println("==================================");
    		        System.out.println("Processing Row : " + (i + 1));
    		        System.out.println("==================================");

    		        Row row = sheet.getRow(i);

    		        if (row == null) {
    		            continue;
    		        }

    		        String officeName = getCellValue3(row.getCell(1));
    		        String employeeName = getCellValue3(row.getCell(2));
    		        String officeAssignedCode = getCellValue3(row.getCell(3));
    		        String ehrmsCode = getCellValue3(row.getCell(4));
    		        String designationName = getCellValue3(row.getCell(5));
    		        String gender = getCellValue3(row.getCell(9));
    		        String email = getCellValue3(row.getCell(10));
    		        String dobString = getCellValue3(row.getCell(11));
    		        Cell dobCell = row.getCell(11);
    		        
    		        LocalDate joiningDate = LocalDate.of(2000, 1, 1);

    		        LocalDate dob = null;

    		        if (dobCell != null) {

    		            if (dobCell.getCellType() == CellType.NUMERIC
    		                    && DateUtil.isCellDateFormatted(dobCell)) {

    		                dob = dobCell.getDateCellValue()
    		                        .toInstant()
    		                        .atZone(ZoneId.systemDefault())
    		                        .toLocalDate();

    		            } else {

    		                dob = parseDob(getCellValue3(dobCell));
    		            }
    		        }    		        designationName = designationName
    		                .replace('\u00A0', ' ')
    		                .replaceAll("\\s+", " ")
    		                .trim();

    		        System.out.println("Office Name = " + officeName);
    		        System.out.println("Employee Name = " + employeeName);
    		        System.out.println("Designation = " + designationName);

    		        AugumentOU ou =
    		                augmentOuRepository
    		                        .findByOuName(officeName)
    		                        .orElseThrow(() ->
    		                                new RuntimeException(
    		                                        "OU Not Found : "
    		                                                + officeName));

    		        String ouId = ou.getOuId();

    		        System.out.println("OU ID = " + ouId);

    		        String designationId =
    		                augmsDesignationRepository
    		                        .findDesignationIdByName(
    		                                designationName);
    		        
    		        String uniqueWfoId =
                            "NEWSERVICEBOOK" +
                                    new SimpleDateFormat(
                                            "yyyyMMddHHmmssSSS")
                                            .format(new Date());

                    String uniqueNjId =
                            "NEWJOINING" +
                                    new SimpleDateFormat(
                                            "yyyyMMddHHmmssSSS")
                                            .format(new Date());
                    String password =
                    		employeeName.replaceAll(" ", "")
                                    + "@123";



    		        System.out.println("DesignationId = " + designationId);

    		        if (designationId == null) {

    		            throw new RuntimeException(
    		                    "Designation Not Found : "
    		                            + designationName);
    		        }

    		        Long salutationId =
    		                "MALE".equalsIgnoreCase(gender)
    		                        ? 1L
    		                        : 3L;

    		        System.out.println("SalutationId = "
    		                + salutationId);


    		        Long seq =
    		                employeeRepository
    		                        .getNextEmployeeSequence();

    		        String employeeId =
    		                String.valueOf(seq);

    		        System.out.println("EmployeeId = "
    		                + employeeId);

    		        EmployeeBio employee =
    		                new EmployeeBio();

    		        employee.setEmployeeId(
    		                employeeId);

    		        employee.setEmpCode(
    		                officeAssignedCode);

    		        employee.setEmployeeName(
    		                employeeName);

    		        employee.setFirstNameEn(
    		                employeeName);

    		        employee.setEmailId(
    		                email);

    		        employee.setOuId(
    		                ouId);

    		        employee.setCreatedBy(
    		                "ADMIN");

    		        employee.setCreatedOn(
    		                new Date());

    		        employee.setIsActive(
    		                "Y");

    		        employee.setSysObject(
    		                "N");

    		        employee.setStateId(
    		                "SAVED");

    		        employee.setEmployeeTypeId(
    		                1L);

    		        employee.setEmployeeStatusId(
    		                1L);

    		        employee.setSalutationId(
    		                salutationId);

    		        employee.setSexId(
    		                "MALE".equalsIgnoreCase(gender)
    		                        ? 1L
    		                        : 2L);

    		        if (dob != null) {

    		            employee.setDob(
    		                    java.sql.Date.valueOf(dob));

    		            employee.setRetirementDate(
    		                    java.sql.Date.valueOf(
    		                            dob.plusYears(60)));
    		        }
    		        
                    employee.setEhrmsCode(ehrmsCode);
                    
                    employee.setOfficeCode(officeAssignedCode);

    		        System.out.println(
    		                "Before Employee Save");

    		        employeeRepository
    		                .saveAndFlush(employee);

    		        System.out.println(
    		                "After Employee Save");

    		        System.out.println(
    		                "Migration Successful : "
    		                        + employeeName);
    		        
                    Long historyId =
                            employeeServiceHistoryRepository
                                    .getNextServiceHistorySequence();

                    EmployeeServiceHistory history =
                            new EmployeeServiceHistory();

                    history.setId(historyId);

                    history.setEmployeeId(employeeId);

                    history.setNewDesignationId(
                    		designationId);


                    history.setToOrgUnitId(
                            ouId);

//                    if (joiningDate != null) {
//
                        history.setJoiningDate(
                                java.sql.Date.valueOf(
                                        joiningDate));
//                    }

                    employeeServiceHistoryRepository
                            .save(history);

                    // =========================================
                    // SAVE AUGTX_WFO
                    // =========================================

                    AugtxWfo wfo =
                            new AugtxWfo();

                    wfo.setWfoId(uniqueWfoId);

                    wfo.setGroupId("GSIGROUP");

                    wfo.setProcessId("NEWSERVICEBOOK");

                    wfo.setProcessVersion(1);

                    wfo.setBoDefnId("NEWSERVICEBOOKBO");

                    wfo.setBoVersion(1);

                    wfo.setStateName("Approved");

                    wfo.setActivityStatus("UNCLAIMED");

                    wfo.setActivityId("SAVE");

                    wfo.setActivityName("Save");

                    wfo.setCreatedBy("ADMIN");

                    wfo.setIsClosed("N");

                    wfo.setCreationTime(new Date());

                    wfo.setStateId("APPROVED");

                    augtxWfoRepository.save(wfo);

                    // =========================================
                    // SAVE TT_HRMS_SBOOK
                    // =========================================

                    HRMSSBOOK sbook =
                            new HRMSSBOOK();

                    sbook.setWfoid(uniqueWfoId);

                    sbook.setEmployeeId(employeeId);

                    sbook.setNewJoiningId(uniqueNjId);

                    sbook.setJustification(
                            "DATA MIGRATION");

                    hrmssbookRepository.save(sbook);

                    // =========================================
                    // SAVE NJOIN
                    // =========================================

                    HRMSNJOIN njoin =
                            new HRMSNJOIN();

                    njoin.setWfoId(uniqueNjId);

                    hrmsnjoinRepository.save(njoin);

                    // =========================================
                    // SAVE AUGMS_USER
                    // =========================================

                    AugumentUser user =
                            new AugumentUser();

                    user.setUserId(employeeId);

                    user.setUserPassword(password);

                    user.setAliasName(employeeName);

                    user.setIsActive("Y");

                    user.setUserHandle("ADMIN");

                    user.setCategoryId("EMPLOYEE");

                    user.setOuId(ouId);

                    user.setSysObject("N");

                    user.setCostPerHour(12.3);

                    user.setUsrBrkStatus("N");

                    user.setUserStatus("ACTIVE");

                    user.setStateId("SAVED");

                    user.setCreatedBy("ADMIN");

                    user.setCreatedOn(new Date());

                    user.setEmailId(email);

                    augumentUserRepository.save(user);

                    System.out.println(
                            "Employee Migrated Successfully : "
                                    + employeeName);
                
    		        

    		    } catch (Exception ex) {

    		        System.err.println(
    		                "FAILED ROW : "
    		                        + (i + 1));

    		        ex.printStackTrace();

    		        Throwable root = ex;

    		        while (root.getCause() != null) {
    		            root = root.getCause();
    		        }

    		        System.err.println(
    		                "ROOT CAUSE : "
    		                        + root.getMessage());

    		        throw ex;
    		    }
    		}
    		

    		} catch (Exception e) {

    		
    		e.printStackTrace();

    		throw new RuntimeException(
    		        "Error while processing excel",
    		        e);
    	

    		}

    }
    
    private LocalDate parseDob(String dobString) {

        if (dobString == null || dobString.trim().isEmpty()) {
            return null;
        }

        dobString = dobString.trim();

        try {
            return LocalDate.parse(
                    dobString,
                    DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        } catch (Exception ignored) {}

        try {
            return LocalDate.parse(
                    dobString,
                    DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        } catch (Exception ignored) {}

        try {
            return LocalDate.parse(
                    dobString,
                    DateTimeFormatter.ofPattern("dd/MM/yy"));
        } catch (Exception ignored) {}

        try {
            return LocalDateTime.parse(
                    dobString,
                    DateTimeFormatter.ofPattern(
                            "yyyy-MM-dd HH:mm:ss"))
                    .toLocalDate();
        } catch (Exception ignored) {}

        throw new RuntimeException(
                "Unsupported DOB Format : " + dobString);
    }
    private String getCellValue3(Cell cell) {

        if (cell == null) {
            return "";
        }

        switch (cell.getCellType()) {

            case STRING:
                return cell.getStringCellValue().trim();

            case NUMERIC:

                if (DateUtil.isCellDateFormatted(cell)) {

                    return new SimpleDateFormat("dd-MM-yyyy")
                            .format(cell.getDateCellValue());
                }

                return String.valueOf(
                        (long) cell.getNumericCellValue());

            case BOOLEAN:
                return String.valueOf(
                        cell.getBooleanCellValue());

            default:
                return "";
        }
    }

    
}


