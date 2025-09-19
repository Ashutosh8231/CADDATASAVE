package com.cag.datasave.service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.cag.datasave.model.bio.*;
import com.cag.datasave.repository.*;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class EmployeeProfileService {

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
    
    //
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
 
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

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
            }

            // ✅ Save Awards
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
                        e.printStackTrace(); // full stack trace
                        throw e; // optional: rethrow to propagate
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
                    entity.setRowId(nextId);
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
                        Date toDate = e.hasNonNull("to") ? sdf.parse(e.get("to").asText()) : null;
                        entity.setFromDate(fromDate);
                        entity.setToDate(toDate);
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

            // ✅ Save Addresses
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

            // ✅ Save Qualifications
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

            // ✅ Save Service Detail
            JsonNode serviceDetails = dataNode.get("service_detail");
            if (serviceDetails != null && serviceDetails.isArray()) {
                for (JsonNode sd : serviceDetails) {
//                	Long nextId = qualificationRepository.findMaxId() + 1;
//                	System.out.println(nextId + " nextId");
                    ServiceDetailBio entity = new ServiceDetailBio();
//                    entity.setServiceDetailId(nextId);
                    entity.setEmployeeId(empCodeNewAutoIncremented);
                    if (sd.hasNonNull("batch")) entity.setBatch(sd.get("batch").asInt());
                    entity.setCadre(sd.path("cadre").asText(null));
                    if (sd.hasNonNull("service")) entity.setServiceId(sd.get("service").asLong());
                    entity.setPayEvent(sd.path("pay_event").asText(null));
                    if (sd.hasNonNull("basic_pay")) entity.setBasicPay(sd.get("basic_pay").asDouble());
                    if (sd.hasNonNull("designation")) entity.setDesignationId(sd.get("designation").asLong());
                    entity.setPayMatrixLevel(sd.path("pay_matrix_level").asText(null));
                    try {
                        if (sd.hasNonNull("pay_effective_date")) {
                            entity.setPayEffectiveDate(sdf.parse(sd.get("pay_effective_date").asText()));
                        }
                    } catch (ParseException ex) {
                        ex.printStackTrace();
                    }
                    if (sd.hasNonNull("min_or_dept_or_Office")) entity.setMinDeptOfficeId(sd.get("min_or_dept_or_Office").asLong());
                    if (sd.hasNonNull("whether_On_deputation")) entity.setWhetherOnDeputation(sd.get("whether_On_deputation").asInt());
                    if (sd.hasNonNull("current_nodal_officer_wise")) entity.setCurrentNodalOfficerWise(sd.get("current_nodal_officer_wise").asLong());
                    try {
                        serviceDetailRepository.saveAndFlush(entity);
                        System.out.println("Service Details saved successfully for Employee ID: " + empCodeNew);
                    } catch (Exception e) {
                        System.err.println("Error saving Service Details for Employee ID: " + empCodeNew);
                        e.printStackTrace(); // full stack trace
                        throw e; // optional: rethrow to propagate
                    }                }
            }

//           Save Personal Details and Languages
            if (personalDetails != null && personalDetails.isArray()) {
                for (JsonNode pd : personalDetails) {
                	System.out.println("inside saving personal details ");
                    EmployeeBio entity = new EmployeeBio();
                    Long gender = (pd.path("gender").asText("").equalsIgnoreCase("Male") ? 1L : 2L);
                    try {
                        if (pd.hasNonNull("dob")) {
                            Date dob = sdf.parse(pd.get("dob").asText());
                            entity.setDob(dob);

                            // Calculate retirement date = DOB + 60 years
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
                    try {
                    entity.setEmployeeName(fullName);
                    entity.setSysObject("N"); // statically setting the sysobject to "N"
                    entity.setOuId("1"); // don't know about the ouid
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
                    if (pd.hasNonNull("mother_tongue")) {
                        Long langId = languageMasterRepository.findLangIdByLangName(pd.get("mother_tongue").asText());
                        entity.setMotherTongueId(String.valueOf(langId));
                    }
                    if (pd.hasNonNull("marital_status")) entity.setMaritalStatusId(pd.get("marital_status").asLong());
                    }
                    catch (Exception e) {
                    	 System.err.println("Error saving Employee details for Employee ID: " + empCodeNew);
                         e.printStackTrace(); // full stack trace
                         throw e; // optional: rethrow to propagate
					}
                    try {
                        employeeRepository.saveAndFlush(entity);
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
//                        	Long nextId = qualificationRepository.findMaxId() + 1;
//                        	System.out.println(nextId + " nextId");
                            LanguageBio langEntity = new LanguageBio();
//                            langEntity.setLangId(nextId);
                            langEntity.setEmployeeId(empCodeNewAutoIncremented);
                            if (lang.hasNonNull("read")) langEntity.setReadLevel(lang.get("read").asInt());
                            if (lang.hasNonNull("speak")) langEntity.setSpeakLevel(lang.get("speak").asInt());
                            if (lang.hasNonNull("write")) langEntity.setWriteLevel(lang.get("write").asInt());
                            langEntity.setLanguageKnown(lang.path("language_known").asText(null));
                            languageRepository.saveAndFlush(langEntity);
                        }
                    }}
                }
         // ✅ After successfully saving data for the user
            //String uniqueWfoId = "NEWSERVICEBOOK" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

            AugtxWfo wfo = new AugtxWfo();
            wfo.setWfoId(uniqueWfoId);
            wfo.setGroupId("GSIGROUP");
            wfo.setProcessId("NEWSERVICEBOOK");
            wfo.setProcessVersion(1);
            wfo.setBoDefnId("1");
            wfo.setBoVersion(1); // assuming always 1
            wfo.setStateName("APPROVED");
            wfo.setActivityStatus("UNCLAIMED");
            wfo.setActivityId("SAVE");
            wfo.setActivityName("SAVE");
            wfo.setCreatedBy("100322");
            wfo.setIsClosed("N");
            wfo.setCreationTime(new Date());

            augtxWfoRepository.saveAndFlush(wfo);

            System.out.println("✅ AUGTX_WFO entry created with WFOID = " + uniqueWfoId);
            
         // ✅ Save into TT_HRMS_SBOOK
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
            
            System.out.println("✅ TT_HRMS_NJOIN entry created with WFOID = " + uniqueWfoId + " and EmployeeID = " + empCodeNewAutoIncremented);
            
            System.out.println("SAVING AUGMS_USER Records data in table: ");
            AugumentUser augumentUser = new AugumentUser();
            augumentUser.setUserId(empCodeNewAutoIncremented);
            augumentUser.setUserPassword(password+"@123");
            augumentUser.setAliasName(fullName);
            augumentUser.setIsActive("Y");
            augumentUser.setUserHandle("ADMIN");
            augumentUser.setCategoryId("EMPLOYEE");
            augumentUser.setOuId("1");
            augumentUser.setSysObject("N");
//            augumentUser.setCostPerHour(123);
            augumentUser.setUsrBrkStatus("N");
            augumentUser.setUserStatus("ACTIVE");
            augumentUser.setStateId("SAVED");
            augumentUser.setCreatedBy("ADMIN");
            augumentUser.setCreatedOn(new Date());
            try {
            	augumentUserRepository.saveAndFlush(augumentUser);
                System.out.println("augumentUser  saved successfully for Employee ID: " + empCodeNew);
            } catch (Exception e) {
                System.err.println("Error saving augumentUser for Employee ID: " + empCodeNew);
                e.printStackTrace(); // full stack trace
                throw e; // optional: rethrow to propagate
            }
            System.out.println("✅ AUGMS_USER entry created and EmployeeID = " + empCodeNewAutoIncremented);

            
            hrmsnjoinRepository.saveAndFlush(nJoin);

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
            	
            	BloodGroupMaster bloodGroupMaster = new BloodGroupMaster();
            	
            	bloodGroupMaster.setId(Long.valueOf(dataNode.path("id").asText()));
            	bloodGroupMaster.setBloodGroupName(dataNode.path("blood_group").asText(null));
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
            	religionMaster.setReligion(dataNode.path("passing_year").asText(null));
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
            	salutationMaster.setSalutation(dataNode.path("salutation").asText(null));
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
    public void parseAndSaveDistrict(JsonNode json) {
    	System.out.println("Inside parse and save method of District");
        try {
            ObjectMapper mapper = new ObjectMapper();
//            JsonNode root = mapper.(json);
            JsonNode dataArray = json.get("message");
            if (dataArray == null || !dataArray.isArray() || dataArray.isEmpty()) {
                throw new RuntimeException("No District data found in JSON");
            }
            for (JsonNode dataNode : dataArray) {
            	System.out.println("Trying to save District dataNode :"+ dataNode.path("id"));
            	
            	DistrictMaster districtMaster = new DistrictMaster();
            	
            	districtMaster.setId(Long.valueOf(dataNode.path("id").asText()));
            	districtMaster.setDistrict(dataNode.path("district").asText(null));
            	districtMaster.setStateId("SAVED");
            	districtMaster.setCreatedBy("ADMIN");
            	districtMaster.setCreatedOn(new Date());
            	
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
            	
            	StateMaster stateMaster = new StateMaster();
            	
            	stateMaster.setId(Long.valueOf(dataNode.path("id").asText()));
            	stateMaster.setState(dataNode.path("state").asText(null));
            	stateMaster.setStateId("SAVED");
            	stateMaster.setCreatedBy("ADMIN");
            	stateMaster.setCreatedOn(new Date());
            	
            	System.out.println("Before saveAndFlush");
            	stateRepository.saveAndFlush(stateMaster);
            	System.out.println("After saveAndFlush");            }
            
    }catch(Exception ex) {
        throw new RuntimeException("❌ Error parsing and saving State JSON", ex);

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
    }
