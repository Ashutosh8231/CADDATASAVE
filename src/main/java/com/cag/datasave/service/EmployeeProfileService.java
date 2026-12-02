package com.cag.datasave.service;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.jdbc.core.BatchPreparedStatementSetter;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.web.multipart.MultipartFile;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.cag.datasave.DemoApplication;
import com.cag.datasave.controller.DataSaveController;
import com.cag.datasave.model.AllocationMatchKey;
import com.cag.datasave.model.AllocationMatchKey2627;
import com.cag.datasave.model.AllocationMatchKeyWithAllottedId;
import com.cag.datasave.model.AugrlUserUsergroupIfms;
import com.cag.datasave.model.BranchGroupKey;
import com.cag.datasave.model.BranchGroupKeyW;
import com.cag.datasave.model.BranchGroupKeyWWithAllottedId;
import com.cag.datasave.model.BranchGroupKeyWithAllottedId;
import com.cag.datasave.model.BudgetGroupKey;
import com.cag.datasave.model.NonPfmsEisBillProjection;
import com.cag.datasave.model.NonPfmsEisGroupKey;
import com.cag.datasave.model.NonPfmsGroupKey;
import com.cag.datasave.model.PfmsExpenditureProjection;
import com.cag.datasave.model.PfmsGroupKey;
import com.cag.datasave.model.bio.*;
import com.cag.datasave.repository.*;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import jakarta.annotation.PostConstruct;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.LoggerFactory;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Row;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Font;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.apache.poi.util.IOUtils;
import org.apache.poi.openxml4j.util.ZipSecureFile;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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
		Set<String> emailSet = emailList.stream().filter(Objects::nonNull).map(String::toLowerCase)
				.collect(Collectors.toSet());

		try {
			ObjectMapper mapper = new ObjectMapper();

			JsonNode dataArray = json.get("data");
			if (dataArray == null || !dataArray.isArray() || dataArray.isEmpty()) {
				throw new RuntimeException("No employee data found in JSON");
			}

			for (JsonNode dataNode : dataArray) {

				// -------- EMAIL EXTRACTION & FILTER --------
				JsonNode permanentAddr = dataNode.path("emp_address").path("permanent_address");

				if (!permanentAddr.isArray() || permanentAddr.isEmpty()) {
					continue;
				}

				String email = permanentAddr.get(0).path("email_id").asText(null);

				if (email == null || !emailSet.contains(email.toLowerCase())) {
					continue; // ❌ skip non-matching employee
				}
				// we assume personal_detail is required to get empCode
				String uniqueWfoId = "NEWSERVICEBOOK" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
				String uniqueNjId = "NEWJOINING" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

				String empCodeNewAutoIncremented = null;
				String empCodeNew = null;
				String firstName = null;
				String lastName = null;
				String fullName = null;
				String password = null;
				Date joiningDate = null;
				String designationId = null;
				String OUID = "1";
				Date dob1 = null;
				Date retirementDate1 = null;
				/// String email=null;
				JsonNode personalDetails = dataNode.get("personal_detail");
				if (personalDetails != null && personalDetails.isArray() && personalDetails.size() > 0) {
					JsonNode pd = personalDetails.get(0);
					Long empCodeNewBeforeConvertingToString = employeeRepository.findNextEmployeeId();
					System.out.println("empCodeNewBeforeConvertingToString " + empCodeNewBeforeConvertingToString);
					empCodeNewAutoIncremented = String.valueOf(empCodeNewBeforeConvertingToString);
					empCodeNew = pd.get("emp_code_new").asText();
					firstName = pd.get("first_name").asText();
					lastName = pd.get("last_name").asText();
					fullName = firstName + " " + lastName;
					password = firstName + lastName;

					System.out.println("Fullname and employee code " + fullName + empCodeNew);
					if (pd.hasNonNull("dob")) {
						dob1 = sdf.parse(pd.get("dob").asText());

						LocalDate dobLocal = dob1.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

						LocalDate retirementLocal1 = dobLocal.plusYears(60);

						retirementDate1 = Date.from(retirementLocal1.atStartOfDay(ZoneId.systemDefault()).toInstant());

						System.out.println("DOB: " + dob1 + " | Retirement Date: " + retirementDate1);
					}
				}
				permanentAddr = dataNode.path("emp_address").path("permanent_address").get(0);
				email = permanentAddr.path("email_id").asText(null);
				JsonNode awards = dataNode.get("awards");
				System.out.println("Awards " + awards);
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
				System.out.println("Training :" + training);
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
							joiningDate = fromDate;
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

				// Save Addresses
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

				// Save Qualifications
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

				// Save Service Detail
				JsonNode serviceDetails = dataNode.get("service_detail");
				if (serviceDetails != null && serviceDetails.isArray()) {
					for (JsonNode sd : serviceDetails) {
//                	Long nextId = qualificationRepository.findMaxId() + 1;
//                	System.out.println(nextId + " nextId");
						ServiceDetailBio entity = new ServiceDetailBio();
//                    entity.setServiceDetailId(nextId);
						entity.setEmployeeId(empCodeNewAutoIncremented);
						// if (sd.hasNonNull("batch")) entity.setBatch(sd.get("batch").asInt());
						// entity.setCadre(sd.path("cadre").asText(null));
						// if (sd.hasNonNull("service"))
						// entity.setServiceId(sd.get("service").asLong());
						entity.setPayEvent(sd.path("pay_event").asText(null));
						if (sd.hasNonNull("basic_pay"))
							entity.setBasicPay(sd.get("basic_pay").asDouble());
						// if (sd.hasNonNull("designation"))
						// entity.setDesignationId(sd.get("designation").asLong());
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
						// if (sd.hasNonNull("min_or_dept_or_Office"))
						// entity.setMinDeptOfficeId(sd.get("min_or_dept_or_Office").asLong());
						// if (sd.hasNonNull("whether_On_deputation"))
						// entity.setWhetherOnDeputation(sd.get("whether_On_deputation").asInt());
						// if (sd.hasNonNull("current_nodal_officer_wise"))
						// entity.setCurrentNodalOfficerWise(sd.get("current_nodal_officer_wise").asLong());
						try {
							serviceDetailRepository.saveAndFlush(entity);
							System.out.println("Service Details saved successfully for Employee ID: " + empCodeNew);
						} catch (Exception e) {
							System.err.println("Error saving Service Details for Employee ID: " + empCodeNew);
							e.printStackTrace();
							throw e;
						}
					}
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
						if (fromStr != null && !"0000-00-00".equals(fromStr) && !"1970-01-01".equals(fromStr)) {

							try {
								candidateDate = LocalDate.parse(fromStr, formatter);
							} catch (Exception e) {
								System.out.println("Invalid FROM date ignored: " + fromStr);
							}
						}

						// ---- TO date (only if FROM missing) ----
						if (candidateDate == null) {
							String toStr = exp.path("to").asText(null);
							if (toStr != null && !"0000-00-00".equals(toStr) && !"1970-01-01".equals(toStr)) {

								try {
									candidateDate = LocalDate.parse(toStr, formatter);
								} catch (Exception e) {
									System.out.println("Invalid TO date ignored: " + toStr);
								}
							}
						}

						// ---- Selection logic ----
						if (selectedExp == null || (candidateDate != null
								&& (latestDate == null || candidateDate.isAfter(latestDate)))) {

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
						if (fromStr != null && !"0000-00-00".equals(fromStr) && !"1970-01-01".equals(fromStr)) {
							history.setJoiningDate(java.sql.Date.valueOf(fromStr));
						}

						// TO date
						String toStr = selectedExp.path("to").asText(null);
						if (toStr != null && !"0000-00-00".equals(toStr) && !"1970-01-01".equals(toStr)) {
							history.setRelievingDate(java.sql.Date.valueOf(toStr));
						}

						try {
							employeeServiceHistoryRepository.saveAndFlush(history);
							System.out.println("✅ EmployeeServiceHistory saved for empCode: " + empCodeNew
									+ " using experience logic");
						} catch (Exception e) {
							System.err.println("❌ Failed saving EmployeeServiceHistory for empCode: " + empCodeNew);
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

								LocalDate dobLocal = dob.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

								LocalDate retirementLocal = dobLocal.plusYears(60);

								Date retirementDate = Date
										.from(retirementLocal.atStartOfDay(ZoneId.systemDefault()).toInstant());

								entity.setRetirementDate(retirementDate);
								System.out.println("DOB: " + dob + " | Retirement Date: " + retirementDate);
							}
						} catch (ParseException ex) {
							ex.printStackTrace();
						}

						System.out.println("Full name " + fullName);
						try {
							entity.setEmployeeName(fullName);
							entity.setSysObject("N");
							entity.setOuId(OUID); // setting the OUID same as service details where pay_effective_data
													// is NULL
							entity.setSexId(gender);
							entity.setMiddleNameEn(pd.path("middle").asText(null));
							entity.setPanNumber(pd.path("pan_no").asText(null));
							if (pd.hasNonNull("religion"))
								entity.setReligionId(pd.get("religion").asLong());
							entity.setLastNameEn(pd.path("last_name").asText(null));
							entity.setFirstNameEn(pd.path("first_name").asText(null));
							if (pd.hasNonNull("salutation"))
								entity.setSalutationId(pd.get("salutation").asLong());
							entity.setStateId("SAVED");
							if (pd.hasNonNull("blood_group"))
								entity.setBloodGroupId(pd.get("blood_group").asLong());
							if (pd.hasNonNull("emp_height"))
								entity.setHeightCm(pd.get("emp_height").asText());
							entity.setFatherName(pd.path("father_name").asText(null));
							entity.setMotherName(pd.path("mother_name").asText(null));
							entity.setEmployeeId(empCodeNewAutoIncremented);
							entity.setEmpCode(pd.path("emp_code_new").asText(null));
							entity.setCreatedOn(new Date());
							entity.setCreatedBy("ADMIN");
							entity.setIsActive("Y");
							entity.setEmployeeStatusId((long) 1);
							entity.setEmployeeTypeId((long) 1);
							entity.setEmailId(email);

							if (pd.hasNonNull("mother_tongue")) {
								Long langId = languageMasterRepository
										.findLangIdByLangName(pd.get("mother_tongue").asText());
								entity.setMotherTongueId(String.valueOf(langId));
							}

							employeeIdentification.setId(nextId);
							employeeIdentification.setEmployeeId(empCodeNewAutoIncremented);
							employeeIdentification.setIdentificationMark(pd.path("identification_mark").asText(null));

							if (pd.hasNonNull("marital_status"))
								entity.setMaritalStatusId(pd.get("marital_status").asLong());
						} catch (Exception e) {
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
								if (lang.hasNonNull("read"))
									langEntity.setReadLevel(lang.get("read").asInt());
								if (lang.hasNonNull("speak"))
									langEntity.setSpeakLevel(lang.get("speak").asInt());
								if (lang.hasNonNull("write"))
									langEntity.setWriteLevel(lang.get("write").asInt());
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
				// After successfully saving data for the user
				// String uniqueWfoId = "NEWSERVICEBOOK" + new
				// SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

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

				// Save into TT_HRMS_SBOOK
				System.out.println("SAVING HRMSSOOK RECORDS IN THE TABLE");
//            String uniqueNjId = "NEWJOINING" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

				HRMSSBOOK sbook = new HRMSSBOOK();
				sbook.setWfoid(uniqueWfoId); // same as AUGTX_WFO WFOID
				sbook.setEmployeeId(empCodeNewAutoIncremented); // employeeId you generated
				sbook.setNewJoiningId(uniqueNjId); // derive new joining ID
				sbook.setJustification("DATA MIGRATION");

				hrmssbookRepository.saveAndFlush(sbook);
				System.out.println("✅ TT_HRMS_SBOOK entry created with WFOID = " + uniqueWfoId + " and EmployeeID = "
						+ empCodeNewAutoIncremented);

				System.out.println("SAVING NJOIN Records data in table: ");
				HRMSNJOIN nJoin = new HRMSNJOIN();
				nJoin.setWfoId(uniqueNjId);
				hrmsnjoinRepository.saveAndFlush(nJoin);

				System.out.println("✅ TT_HRMS_NJOIN entry created with WFOID = " + uniqueWfoId + " and EmployeeID = "
						+ empCodeNewAutoIncremented);

				System.out.println("SAVING AUGMS_USER Records data in table: ");
				AugumentUser augumentUser = new AugumentUser();
				augumentUser.setUserId(empCodeNewAutoIncremented);
				augumentUser.setUserPassword(password + "@123");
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

	// SAVE THE EMPLOYEE DETAILS AND ALSO ADD DETAILS IN
	// AUGXWFO,HRMS-SBOOK,HRMS-NJOIN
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
				String empCodeNew = null;
				String firstName = null;
				String lastName = null;
				String fullName = null;
				String password = null;
				Date joiningDate = null;
				String designationId = null;
				String OUID = "1";
				Date dob1 = null;
				Date retirementDate1 = null;
				String email = null;
				JsonNode personalDetails = dataNode.get("personal_detail");
				if (personalDetails != null && personalDetails.isArray() && personalDetails.size() > 0) {
					JsonNode pd = personalDetails.get(0);
					Long empCodeNewBeforeConvertingToString = employeeRepository.findNextEmployeeId();
					System.out.println("empCodeNewBeforeConvertingToString " + empCodeNewBeforeConvertingToString);
					empCodeNewAutoIncremented = String.valueOf(empCodeNewBeforeConvertingToString);
					empCodeNew = pd.get("emp_code_new").asText();
					firstName = pd.get("first_name").asText();
					lastName = pd.get("last_name").asText();
					fullName = firstName + " " + lastName;
					password = firstName + lastName;

					System.out.println("Fullname and employee code " + fullName + empCodeNew);
					if (pd.hasNonNull("dob")) {
						dob1 = sdf.parse(pd.get("dob").asText());

						LocalDate dobLocal = dob1.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

						LocalDate retirementLocal1 = dobLocal.plusYears(60);

						retirementDate1 = Date.from(retirementLocal1.atStartOfDay(ZoneId.systemDefault()).toInstant());

						System.out.println("DOB: " + dob1 + " | Retirement Date: " + retirementDate1);
					}
				}
				JsonNode permanentAddr = dataNode.path("emp_address").path("permanent_address").get(0);
				email = permanentAddr.path("email_id").asText(null);
				JsonNode awards = dataNode.get("awards");
				System.out.println("Awards " + awards);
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
				System.out.println("Training :" + training);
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
							joiningDate = fromDate;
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

				// Save Addresses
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

				// Save Qualifications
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

				// Save Service Detail
				JsonNode serviceDetails = dataNode.get("service_detail");
				if (serviceDetails != null && serviceDetails.isArray()) {
					for (JsonNode sd : serviceDetails) {
//                	Long nextId = qualificationRepository.findMaxId() + 1;
//                	System.out.println(nextId + " nextId");
						ServiceDetailBio entity = new ServiceDetailBio();
//                    entity.setServiceDetailId(nextId);
						entity.setEmployeeId(empCodeNewAutoIncremented);
						// if (sd.hasNonNull("batch")) entity.setBatch(sd.get("batch").asInt());
						// entity.setCadre(sd.path("cadre").asText(null));
						// if (sd.hasNonNull("service"))
						// entity.setServiceId(sd.get("service").asLong());
						entity.setPayEvent(sd.path("pay_event").asText(null));
						if (sd.hasNonNull("basic_pay"))
							entity.setBasicPay(sd.get("basic_pay").asDouble());
						// if (sd.hasNonNull("designation"))
						// entity.setDesignationId(sd.get("designation").asLong());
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
						// if (sd.hasNonNull("min_or_dept_or_Office"))
						// entity.setMinDeptOfficeId(sd.get("min_or_dept_or_Office").asLong());
						// if (sd.hasNonNull("whether_On_deputation"))
						// entity.setWhetherOnDeputation(sd.get("whether_On_deputation").asInt());
						// if (sd.hasNonNull("current_nodal_officer_wise"))
						// entity.setCurrentNodalOfficerWise(sd.get("current_nodal_officer_wise").asLong());
						try {
							serviceDetailRepository.saveAndFlush(entity);
							System.out.println("Service Details saved successfully for Employee ID: " + empCodeNew);
						} catch (Exception e) {
							System.err.println("Error saving Service Details for Employee ID: " + empCodeNew);
							e.printStackTrace();
							throw e;
						}
					}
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
						if (fromStr != null && !"0000-00-00".equals(fromStr) && !"1970-01-01".equals(fromStr)) {

							try {
								candidateDate = LocalDate.parse(fromStr, formatter);
							} catch (Exception e) {
								System.out.println("Invalid FROM date ignored: " + fromStr);
							}
						}

						// ---- TO date (only if FROM missing) ----
						if (candidateDate == null) {
							String toStr = exp.path("to").asText(null);
							if (toStr != null && !"0000-00-00".equals(toStr) && !"1970-01-01".equals(toStr)) {

								try {
									candidateDate = LocalDate.parse(toStr, formatter);
								} catch (Exception e) {
									System.out.println("Invalid TO date ignored: " + toStr);
								}
							}
						}

						// ---- Selection logic ----
						if (selectedExp == null || (candidateDate != null
								&& (latestDate == null || candidateDate.isAfter(latestDate)))) {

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
						if (fromStr != null && !"0000-00-00".equals(fromStr) && !"1970-01-01".equals(fromStr)) {
							history.setJoiningDate(java.sql.Date.valueOf(fromStr));
						}

						// TO date
						String toStr = selectedExp.path("to").asText(null);
						if (toStr != null && !"0000-00-00".equals(toStr) && !"1970-01-01".equals(toStr)) {
							history.setRelievingDate(java.sql.Date.valueOf(toStr));
						}

						try {
							employeeServiceHistoryRepository.saveAndFlush(history);
							System.out.println("✅ EmployeeServiceHistory saved for empCode: " + empCodeNew
									+ " using experience logic");
						} catch (Exception e) {
							System.err.println("❌ Failed saving EmployeeServiceHistory for empCode: " + empCodeNew);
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

								LocalDate dobLocal = dob.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

								LocalDate retirementLocal = dobLocal.plusYears(60);

								Date retirementDate = Date
										.from(retirementLocal.atStartOfDay(ZoneId.systemDefault()).toInstant());

								entity.setRetirementDate(retirementDate);
								System.out.println("DOB: " + dob + " | Retirement Date: " + retirementDate);
							}
						} catch (ParseException ex) {
							ex.printStackTrace();
						}

						System.out.println("Full name " + fullName);
						try {
							entity.setEmployeeName(fullName);
							entity.setSysObject("N");
							entity.setOuId(OUID); // setting the OUID same as service details where pay_effective_data
													// is NULL
							entity.setSexId(gender);
							entity.setMiddleNameEn(pd.path("middle").asText(null));
							entity.setPanNumber(pd.path("pan_no").asText(null));
							if (pd.hasNonNull("religion"))
								entity.setReligionId(pd.get("religion").asLong());
							entity.setLastNameEn(pd.path("last_name").asText(null));
							entity.setFirstNameEn(pd.path("first_name").asText(null));
							if (pd.hasNonNull("salutation"))
								entity.setSalutationId(pd.get("salutation").asLong());
							entity.setStateId("SAVED");
							if (pd.hasNonNull("blood_group"))
								entity.setBloodGroupId(pd.get("blood_group").asLong());
							if (pd.hasNonNull("emp_height"))
								entity.setHeightCm(pd.get("emp_height").asText());
							entity.setFatherName(pd.path("father_name").asText(null));
							entity.setMotherName(pd.path("mother_name").asText(null));
							entity.setEmployeeId(empCodeNewAutoIncremented);
							entity.setEmpCode(pd.path("emp_code_new").asText(null));
							entity.setCreatedOn(new Date());
							entity.setCreatedBy("ADMIN");
							entity.setIsActive("Y");
							entity.setEmployeeStatusId((long) 1);
							entity.setEmployeeTypeId((long) 1);
							entity.setEmailId(email);

							if (pd.hasNonNull("mother_tongue")) {
								Long langId = languageMasterRepository
										.findLangIdByLangName(pd.get("mother_tongue").asText());
								entity.setMotherTongueId(String.valueOf(langId));
							}

							employeeIdentification.setId(nextId);
							employeeIdentification.setEmployeeId(empCodeNewAutoIncremented);
							employeeIdentification.setIdentificationMark(pd.path("identification_mark").asText(null));

							if (pd.hasNonNull("marital_status"))
								entity.setMaritalStatusId(pd.get("marital_status").asLong());
						} catch (Exception e) {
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
								if (lang.hasNonNull("read"))
									langEntity.setReadLevel(lang.get("read").asInt());
								if (lang.hasNonNull("speak"))
									langEntity.setSpeakLevel(lang.get("speak").asInt());
								if (lang.hasNonNull("write"))
									langEntity.setWriteLevel(lang.get("write").asInt());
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
				// After successfully saving data for the user
				// String uniqueWfoId = "NEWSERVICEBOOK" + new
				// SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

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

				// Save into TT_HRMS_SBOOK
				System.out.println("SAVING HRMSSOOK RECORDS IN THE TABLE");
//            String uniqueNjId = "NEWJOINING" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

				HRMSSBOOK sbook = new HRMSSBOOK();
				sbook.setWfoid(uniqueWfoId); // same as AUGTX_WFO WFOID
				sbook.setEmployeeId(empCodeNewAutoIncremented); // employeeId you generated
				sbook.setNewJoiningId(uniqueNjId); // derive new joining ID
				sbook.setJustification("DATA MIGRATION");

				hrmssbookRepository.saveAndFlush(sbook);
				System.out.println("✅ TT_HRMS_SBOOK entry created with WFOID = " + uniqueWfoId + " and EmployeeID = "
						+ empCodeNewAutoIncremented);

				System.out.println("SAVING NJOIN Records data in table: ");
				HRMSNJOIN nJoin = new HRMSNJOIN();
				nJoin.setWfoId(uniqueNjId);
				hrmsnjoinRepository.saveAndFlush(nJoin);

				System.out.println("✅ TT_HRMS_NJOIN entry created with WFOID = " + uniqueWfoId + " and EmployeeID = "
						+ empCodeNewAutoIncremented);

				System.out.println("SAVING AUGMS_USER Records data in table: ");
				AugumentUser augumentUser = new AugumentUser();
				augumentUser.setUserId(empCodeNewAutoIncremented);
				augumentUser.setUserPassword(password + "@123");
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

	// SAVE THE DESIGNATIONS DATA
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
				System.out.println("Trying to save designation dataNode :" + dataNode.path("id"));

				AugmsDesignation augmsDesignation = new AugmsDesignation();
				augmsDesignation.setDesigId(dataNode.path("id").asText(null));
				augmsDesignation.setDesigName(dataNode.path("category").asText(null));
				augmsDesignation.setStateId("SAVED");
				augmsDesignation.setCreatedBy("ADMIN");
				augmsDesignation.setCreatedOn(new Date());
				augmsDesignation.setStartDate(new Date());

				augmsDesignationRepository.saveAndFlush(augmsDesignation);
			}

		} catch (Exception ex) {
			throw new RuntimeException("Error parsing and saving Designations JSON", ex);

		}

	}

	// SAVE THE CATEGORIES DATA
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
				System.out.println("Trying to save category dataNode :" + dataNode.path("id"));

				HrmsCategory hrmsCategory = new HrmsCategory();
				hrmsCategory.setId(dataNode.path("id").asText(null));
				hrmsCategory.setCategoryName(dataNode.path("designation").asText(null));
				hrmsCategory.setStatus("Y");
				hrmsCategory.setCreatedBy("3536");
				hrmsCategory.setCreatedOn(new Date());
				hrmsCategory.setStateId("SAVED");

				hrmsCategoryRepository.saveAndFlush(hrmsCategory);
			}

		} catch (Exception ex) {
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
				System.out.println("Trying to save Marital Status dataNode :" + dataNode.path("id"));

				MaritalStatusMaster maritalStatus = new MaritalStatusMaster();

				maritalStatus.setMaritalStatusId(Long.valueOf(dataNode.path("id").asText()));
				maritalStatus.setMaritalStatusName(dataNode.path("marital_status").asText(null));
				maritalStatus.setStateId("SAVED");
				maritalStatus.setCreatedBy("ADMIN");
				maritalStatus.setCreatedOn(new Date());

				System.out.println("Before saveAndFlush");
				maritalStatusRepository.saveAndFlush(maritalStatus);
				System.out.println("After saveAndFlush");
			}

		} catch (Exception ex) {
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
				System.out.println("Trying to save Cadre dataNode :" + dataNode.path("cadreid"));

				CadreMaster cadreMaster = new CadreMaster();

				cadreMaster.setCadreId(Long.valueOf(dataNode.path("cadreid").asText()));
				cadreMaster.setCadreName(dataNode.path("cadre_name").asText(null));
				cadreMaster.setStateId("SAVED");
				cadreMaster.setCreatedBy("ADMIN");
				cadreMaster.setCreatedOn(new Date());

				System.out.println("Before saveAndFlush");
				cadreRepository.saveAndFlush(cadreMaster);
				System.out.println("After saveAndFlush");
			}

		} catch (Exception ex) {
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
				System.out.println("Trying to save SubCadre dataNode :" + dataNode.path("sub_cadreid"));

				SubCadreMaster subCadreMaster = new SubCadreMaster();

				subCadreMaster.setSubCadreId(Long.valueOf(dataNode.path("sub_cadreid").asText()));
				subCadreMaster.setSubCadreName(dataNode.path("subcadre_name").asText(null));
				subCadreMaster.setStateId("SAVED");
				subCadreMaster.setCreatedBy("ADMIN");
				subCadreMaster.setCreatedOn(new Date());

				System.out.println("Before saveAndFlush");
				subCadreRepository.saveAndFlush(subCadreMaster);
				System.out.println("After saveAndFlush");
			}

		} catch (Exception ex) {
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
				System.out.println("Trying to save BloodGroup dataNode :" + dataNode.path("id"));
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
				System.out.println("After saveAndFlush");
			}

		} catch (Exception ex) {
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
				System.out.println("Trying to save Experience Sector dataNode :" + dataNode.path("id"));

				ExperienceSectorMaster experienceSectorMaster = new ExperienceSectorMaster();

				experienceSectorMaster.setId(Long.valueOf(dataNode.path("id").asText()));
				experienceSectorMaster.setExpSectorName(dataNode.path("experience_sector").asText(null));
				experienceSectorMaster.setStateId("SAVED");
				experienceSectorMaster.setCreatedBy("ADMIN");
				experienceSectorMaster.setCreatedOn(new Date());

				System.out.println("Before saveAndFlush");
				experienceSectorRepository.saveAndFlush(experienceSectorMaster);
				System.out.println("After saveAndFlush");
			}

		} catch (Exception ex) {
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
				System.out.println("Trying to save Lang Fluency dataNode :" + dataNode.path("id"));

				LanguageFluencyMaster languageFluencyMaster = new LanguageFluencyMaster();

				languageFluencyMaster.setId(Long.valueOf(dataNode.path("id").asText()));
				languageFluencyMaster.setLanguageFluency(dataNode.path("language_fluency").asText(null));
				languageFluencyMaster.setStateId("SAVED");
				languageFluencyMaster.setCreatedBy("ADMIN");
				languageFluencyMaster.setCreatedOn(new Date());

				System.out.println("Before saveAndFlush");
				languageFluencyRepository.saveAndFlush(languageFluencyMaster);
				System.out.println("After saveAndFlush");
			}

		} catch (Exception ex) {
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
				System.out.println("Trying to save Passing Year dataNode :" + dataNode.path("id"));

				PassingYearMaster passingYearMaster = new PassingYearMaster();

				passingYearMaster.setId(Long.valueOf(dataNode.path("id").asText()));
				passingYearMaster.setPassingYear(dataNode.path("passing_year").asText(null));
				passingYearMaster.setStateId("SAVED");
				passingYearMaster.setCreatedBy("ADMIN");
				passingYearMaster.setCreatedOn(new Date());

				System.out.println("Before saveAndFlush");
				passingYearRepository.saveAndFlush(passingYearMaster);
				System.out.println("After saveAndFlush");
			}

		} catch (Exception ex) {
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
				System.out.println("Trying to save Religion dataNode :" + dataNode.path("id"));

				ReligionMaster religionMaster = new ReligionMaster();

				religionMaster.setId(Long.valueOf(dataNode.path("id").asText()));
				religionMaster.setReligionName(dataNode.path("religion").asText(null));
				religionMaster.setStateId("SAVED");
				religionMaster.setCreatedBy("ADMIN");
				religionMaster.setCreatedOn(new Date());

				System.out.println("Before saveAndFlush");
				religionRepository.saveAndFlush(religionMaster);
				System.out.println("After saveAndFlush");
			}

		} catch (Exception ex) {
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
				System.out.println("Trying to save Salutation dataNode :" + dataNode.path("id"));

				SalutationMaster salutationMaster = new SalutationMaster();

				salutationMaster.setId(Long.valueOf(dataNode.path("id").asText()));
				salutationMaster.setSalutationName(dataNode.path("salutation").asText(null));
				salutationMaster.setStateId("SAVED");
				salutationMaster.setCreatedBy("ADMIN");
				salutationMaster.setCreatedOn(new Date());

				System.out.println("Before saveAndFlush");
				salutationRepository.saveAndFlush(salutationMaster);
				System.out.println("After saveAndFlush");
			}

		} catch (Exception ex) {
			throw new RuntimeException("❌ Error parsing and saving Salutation JSON", ex);
		}
	}

	@Transactional
	public void parseAndSaveDistrict(JsonNode json, String stateId) {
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

				System.out.println("Trying to save District dataNode :" + dataNode.path("id"));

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
				System.out.println("After saveAndFlush");
			}

		} catch (Exception ex) {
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
				System.out.println("Trying to save State dataNode :" + dataNode.path("id"));
				Long nextId = stateRepository.findMaxId() + 1;

				StateMaster stateMaster = new StateMaster();

				// stateMaster.setId(dataNode.path("id").asInt(0));
				stateMaster.setStateName(dataNode.path("state").asText(null));
				stateMaster.setStateCode(dataNode.path("id").asText(null));
				stateMaster.setStateId("SAVED");
				stateMaster.setCreatedBy("ADMIN");
				stateMaster.setCreatedOn(new Date());

				System.out.println("Before saveAndFlush");
				stateRepository.saveAndFlush(stateMaster);
				System.out.println("After saveAndFlush");
			}

		} catch (Exception ex) {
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
				System.out.println("Trying to save PostingTypeService dataNode :" + dataNode.path("id"));

				PostingTypeServiceMaster postingTypeServiceMaster = new PostingTypeServiceMaster();

				postingTypeServiceMaster.setId(Long.valueOf(dataNode.path("id").asText()));
				postingTypeServiceMaster.setService(dataNode.path("service").asText(null));
				postingTypeServiceMaster.setStateId("SAVED");
				postingTypeServiceMaster.setCreatedBy("ADMIN");
				postingTypeServiceMaster.setCreatedOn(new Date());

				System.out.println("Before saveAndFlush");
				postingTypeServiceRepository.saveAndFlush(postingTypeServiceMaster);
				System.out.println("After saveAndFlush");
			}

		} catch (Exception ex) {
			throw new RuntimeException("❌ Error parsing and saving PostingTypeService JSON", ex);
		}
	}

	// PARSE AND SAVE AUGUMS OFFICE UNIT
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
				System.out.println("Trying to save Augument OU dataNode :" + dataNode.path("sub_cadreid"));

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
				}
				System.out.println("After saveAndFlush");
			}

		} catch (Exception ex) {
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

//    private String getStringValue(Cell cell) {
//        if (cell == null) return "";
//        cell.setCellType(CellType.STRING);
//        return cell.getStringCellValue().trim();
//    }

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

	// AugmsDdoExcelData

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
		if (cell == null)
			return "";

		// Force the cell type to STRING
		cell.setCellType(CellType.STRING);

		return cell.getStringCellValue().trim();
	}

	// employeeRepository augumentUserRepository

	public void updateEmailIdsFromJson(JsonNode jsonNode) {
		JsonNode dataArray = jsonNode.path("data");
		System.out.println("Inside update emailid from json ");
		for (JsonNode employeeNode : dataArray) {
			try {
				String empCodeNew = employeeNode.path("personal_detail").get(0).path("emp_code_new").asText(null);
				System.out.println(empCodeNew);
				if (empCodeNew == null || empCodeNew.isBlank())
					continue;
				System.out.println("employeeaddress node : " + employeeNode.path("emp_address"));
				JsonNode permanentAddr = employeeNode.path("emp_address").path("permanent_address").get(0);
				String email = permanentAddr.path("email_id").asText(null);
				System.out.println("EMail " + email);
				if (email == null || email.isBlank())
					continue;

				List<EmployeeBio> employees = employeeRepository.findByEmpCode(empCodeNew);
				if (employees.isEmpty()) {
					System.out.println("❌ No employee found for empCode: " + empCodeNew);
					continue;
				}

				// EmployeeBio emp = empOpt.get();
				// String employeeId = emp.getEmployeeId();

				for (EmployeeBio employee : employees) {
					String employeeId = employee.getEmployeeId();
					Optional<AugumentUser> userOpt = augumentUserRepository.findByUserId(employeeId);
					if (userOpt.isEmpty()) {
						System.out.println("No User found for employeeId: " + employeeId);
						continue;
					} else {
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
				if (empCodeNew == null || empCodeNew.isBlank())
					continue;

				System.out.println("🧾 Processing employee: " + empCodeNew);

				JsonNode permanentAddr = employeeNode.path("emp_address").path("permanent_address").get(0);
				String email = permanentAddr.path("email_id").asText(null);
				if (email == null || email.isBlank())
					continue;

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
				if (personalDetailArray.isMissingNode() || personalDetailArray.isEmpty())
					continue;

				String empCodeNew = personalDetailArray.get(0).path("emp_code_new").asText(null);
				if (empCodeNew == null || empCodeNew.isBlank())
					continue;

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

			if (!service.hasNonNull("Pay_effective_date"))
				continue;

			String dateStr = service.get("Pay_effective_date").asText();
			if (dateStr.isBlank() || "0000-00-00".equals(dateStr))
				continue;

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
				if (!personalArray.isArray() || personalArray.isEmpty())
					continue;

				String empCodeNew = personalArray.get(0).path("emp_code_new").asText(null);
				if (empCodeNew == null || empCodeNew.isBlank())
					continue;

				List<EmployeeBio> employees = employeeRepository.findByEmpCode(empCodeNew);
				if (employees.isEmpty())
					continue;

				JsonNode serviceArray = employeeNode.path("service_detail");
				if (!serviceArray.isArray() || serviceArray.isEmpty())
					continue;

				// ✅ Pick only LATEST record
				JsonNode latestService = getLatestServiceDetail(serviceArray);
				if (latestService == null) {
					System.out.println("⚠️ No valid service record found for " + empCodeNew);
					continue;
				}

				Double basicPay = latestService.path("basic_pay").asDouble();
				Integer payLevel = latestService.path("pay_matrix_level").asInt();
				Date fromDate = java.sql.Date
						.valueOf(LocalDate.parse(latestService.get("Pay_effective_date").asText()));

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

		try (Workbook workbook = WorkbookFactory.create(file.getInputStream())) {

			Sheet sheet = workbook.getSheetAt(0);

			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

			for (int i = 1; i <= sheet.getLastRowNum(); i++) {

				try {

					Row row = sheet.getRow(i);

					if (row == null) {
						continue;
					}

					String employeeId = getCellValue1(row.getCell(0));

					String empCode = getCellValue1(row.getCell(1));

					String payLevelStr = getCellValue1(row.getCell(2));

					String basicSalaryStr = getCellValue1(row.getCell(3));

					String effectiveDateStr = getCellValue1(row.getCell(4));

					if (empCode == null || empCode.isBlank()) {

						System.out.println("⚠️ Empty emp code at row " + i);

						continue;
					}

					List<EmployeeBio> employees = employeeRepository.findByEmpCode(empCode);

					if (employees.isEmpty()) {

						System.out.println("⚠️ Employee not found : " + empCode);

						continue;
					}

					// =========================================
					// CONVERT VALUES
					// =========================================

					Integer payLevel = null;

					Double basicSalary = null;

					LocalDate effectiveDate = null;

					if (payLevelStr != null && !payLevelStr.isBlank()) {

						payLevel = Integer.parseInt(payLevelStr);
					}

					if (basicSalaryStr != null && !basicSalaryStr.isBlank()) {

						basicSalary = Double.parseDouble(basicSalaryStr);
					}

					if (effectiveDateStr != null && !effectiveDateStr.isBlank()) {

						effectiveDateStr = effectiveDateStr.replace("/", "-");

						effectiveDate = LocalDate.parse(effectiveDateStr, formatter);
					}

					Long payLevelId = null;

					if (payLevelStr != null && !payLevelStr.isBlank()) {

						payLevelId = hrmsPayLevelRepository.findPayLevelIdByName(payLevelStr);
					}

					Long sepdId = hrmsSbookEmpPayDtlRepository.getNextSepdId();

					for (EmployeeBio emp : employees) {

						HrmsSbookEmpPayDtl payDtl = new HrmsSbookEmpPayDtl();

						payDtl.setId(sepdId);
						payDtl.setEmployeeId(emp.getEmployeeId());

						payDtl.setBasic(basicSalary);

						payDtl.setPayLevel(payLevelId);

						if (effectiveDate != null) {

							payDtl.setFromDate(java.sql.Date.valueOf(effectiveDate));
						}

						hrmsSbookEmpPayDtlRepository.save(payDtl);
					}

					System.out.println("✅ Pay details saved for empCode : " + empCode);

				} catch (Exception rowException) {

					System.out.println("❌ Error at row : " + i);

					rowException.printStackTrace();
				}
			}

		} catch (Exception e) {

			e.printStackTrace();

			throw new RuntimeException("Error while parsing pay-details excel", e);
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
				System.out.println("Trying to save Pay Matrix Level dataNode :" + dataNode.path("id"));

				HrmsPayLevel hrmsPayLevel = new HrmsPayLevel();

				hrmsPayLevel.setPaylId(dataNode.path("id").asLong());
				hrmsPayLevel.setPaylName(dataNode.path("pay_matrix_level").asText());
				System.out.println("Before saveAndFlush");
				hrmsPayLevelRepository.saveAndFlush(hrmsPayLevel);
				System.out.println("After saveAndFlush");
			}

		} catch (Exception ex) {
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
				continue; // move to next employee in loop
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
			return matcher.group(); // return first Aadhaar found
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
				if (row == null)
					continue;

				// Stop/Skip if OUID and Employee Email both blank
				String empEmail = cleanEmail(getCellValue1(row, 3));
				// String ouidStr = getCellValue(row, 9);

				// if ((empEmail == null || empEmail.isBlank()))
//                    (ouidStr == null || ouidStr.isBlank())) {
				// continue;
				// }

				TourTempWorkflow entity = new TourTempWorkflow();

				// Requirement: don't put anything in EMPLOYEE_ID
				entity.setEmployeeId(null);

				// OU_ID
				// if (ouidStr != null && !ouidStr.isBlank()) {
				// 4517,3374,3599,3342,3373,848
				// 3312 -> telangana 843 ->srinagar
				Long ouId = (long) 3350 ;
				entity.setOuId(ouId);
				/// }

				// Emails
				entity.setEmployeeEmail(empEmail);
				entity.setInitTravelReviewerEmail(cleanEmail(getCellValue1(row, 6)));
				entity.setInterTravelApproverEmail(cleanEmail(getCellValue1(row, 7)));
				entity.setFinalSanctionAuthEmail(cleanEmail(getCellValue1(row, 8)));
				entity.setProposalType("Field Visit");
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
		if (cell == null)
			return null;
		DataFormatter formatter = new DataFormatter();
		return formatter.formatCellValue(cell);
	}

	private Long safeLong(String value) {
		if (value == null)
			return null;
		value = value.trim();

		// skip headers like "OUID"
		if (value.equalsIgnoreCase("OUID"))
			return null;

		// keep only digits (handles "4596 ", "4596.0", etc.)
		value = value.replaceAll("[^0-9]", "");
		if (value.isEmpty())
			return null;

		return Long.parseLong(value);
	}

	private String cleanEmail(String value) {
		if (value == null)
			return null;
		value = value.trim();
		if (value.isEmpty())
			return null;
		return value.toLowerCase();
	}

	@Transactional
	public void parseAndSaveNew1(JsonNode json, List<String> emailList) {

		System.out.println("Inside parse and save method");

		Set<String> emailSet = emailList.stream().filter(Objects::nonNull).map(String::toLowerCase)
				.collect(Collectors.toSet());

		Set<Integer> allowedDepartments = Set.of(4572, 2585, 4573);

		try {
			JsonNode dataArray = json.get("data");

			if (dataArray == null || !dataArray.isArray() || dataArray.isEmpty()) {
				throw new RuntimeException("No employee data found in JSON");
			}

			for (JsonNode dataNode : dataArray) {

				// -------- EMAIL EXTRACTION & FILTER --------
				JsonNode permanentAddr = dataNode.path("emp_address").path("permanent_address");

				if (!permanentAddr.isArray() || permanentAddr.isEmpty()) {
					continue;
				}

				String email = permanentAddr.get(0).path("email_id").asText(null);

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
						} catch (Exception ignored) {
						}
					}

					if (candidateDate == null) {
						String toStr = exp.path("to").asText(null);
						if (toStr != null && !"0000-00-00".equals(toStr) && !"1970-01-01".equals(toStr)) {
							try {
								candidateDate = LocalDate.parse(toStr, formatter);
							} catch (Exception ignored) {
							}
						}
					}

					if (selectedExp == null
							|| (candidateDate != null && (latestDate == null || candidateDate.isAfter(latestDate)))) {
						selectedExp = exp;
						latestDate = candidateDate;
					}
				}
				if (selectedExp == null) {
					System.out.println("❌ Skipped: No valid experience");
					continue;
				}
				System.out.println("SELECTED EXPERIENCE : " + selectedExp);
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
				String empCodeNew = null;
				String firstName = null;
				String lastName = null;
				String fullName = null;
				String password = null;
				Date joiningDate = null;
				String designationId = null;
				String OUID = "1";
				Date dob1 = null;
				Date retirementDate1 = null;
				/// String email=null;
				JsonNode personalDetails = dataNode.get("personal_detail");
				if (personalDetails != null && personalDetails.isArray() && personalDetails.size() > 0) {
					JsonNode pd = personalDetails.get(0);
					Long empCodeNewBeforeConvertingToString = employeeRepository.findNextEmployeeId();
					System.out.println("empCodeNewBeforeConvertingToString " + empCodeNewBeforeConvertingToString);
					empCodeNewAutoIncremented = String.valueOf(empCodeNewBeforeConvertingToString);
					empCodeNew = pd.get("emp_code_new").asText();
					firstName = pd.get("first_name").asText();
					lastName = pd.get("last_name").asText();
					fullName = firstName + " " + lastName;
					password = firstName + lastName;

					System.out.println("Fullname and employee code " + fullName + empCodeNew);
					if (pd.hasNonNull("dob")) {
						dob1 = sdf.parse(pd.get("dob").asText());

						LocalDate dobLocal = dob1.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

						LocalDate retirementLocal1 = dobLocal.plusYears(60);

						retirementDate1 = Date.from(retirementLocal1.atStartOfDay(ZoneId.systemDefault()).toInstant());

						System.out.println("DOB: " + dob1 + " | Retirement Date: " + retirementDate1);
					}
				}
				permanentAddr = dataNode.path("emp_address").path("permanent_address").get(0);
				email = permanentAddr.path("email_id").asText(null);
				JsonNode awards = dataNode.get("awards");
				System.out.println("Awards " + awards);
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
				System.out.println("Training :" + training);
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
							joiningDate = fromDate;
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

				// Save Addresses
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

				// Save Qualifications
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

				// Save Service Detail
				JsonNode serviceDetails = dataNode.get("service_detail");
				if (serviceDetails != null && serviceDetails.isArray()) {
					for (JsonNode sd : serviceDetails) {
//                	Long nextId = qualificationRepository.findMaxId() + 1;
//                	System.out.println(nextId + " nextId");
						ServiceDetailBio entity = new ServiceDetailBio();
//                    entity.setServiceDetailId(nextId);
						entity.setEmployeeId(empCodeNewAutoIncremented);
						// if (sd.hasNonNull("batch")) entity.setBatch(sd.get("batch").asInt());
						// entity.setCadre(sd.path("cadre").asText(null));
						// if (sd.hasNonNull("service"))
						// entity.setServiceId(sd.get("service").asLong());
						entity.setPayEvent(sd.path("pay_event").asText(null));
						if (sd.hasNonNull("basic_pay"))
							entity.setBasicPay(sd.get("basic_pay").asDouble());
						// if (sd.hasNonNull("designation"))
						// entity.setDesignationId(sd.get("designation").asLong());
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
						// if (sd.hasNonNull("min_or_dept_or_Office"))
						// entity.setMinDeptOfficeId(sd.get("min_or_dept_or_Office").asLong());
						// if (sd.hasNonNull("whether_On_deputation"))
						// entity.setWhetherOnDeputation(sd.get("whether_On_deputation").asInt());
						// if (sd.hasNonNull("current_nodal_officer_wise"))
						// entity.setCurrentNodalOfficerWise(sd.get("current_nodal_officer_wise").asLong());
						try {
							serviceDetailRepository.saveAndFlush(entity);
							System.out.println("Service Details saved successfully for Employee ID: " + empCodeNew);
						} catch (Exception e) {
							System.err.println("Error saving Service Details for Employee ID: " + empCodeNew);
							e.printStackTrace();
							throw e;
						}
					}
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
					// LocalDate latestDate = null;
					// DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

					for (JsonNode exp : experience) {

						LocalDate candidateDate = null;

						// ---- FROM date (highest priority) ----
						String fromStr = exp.path("from").asText(null);
						if (fromStr != null && !"0000-00-00".equals(fromStr) && !"1970-01-01".equals(fromStr)) {

							try {
								candidateDate = LocalDate.parse(fromStr, formatter);
							} catch (Exception e) {
								System.out.println("Invalid FROM date ignored: " + fromStr);
							}
						}

						// ---- TO date (only if FROM missing) ----
						if (candidateDate == null) {
							String toStr = exp.path("to").asText(null);
							if (toStr != null && !"0000-00-00".equals(toStr) && !"1970-01-01".equals(toStr)) {

								try {
									candidateDate = LocalDate.parse(toStr, formatter);
								} catch (Exception e) {
									System.out.println("Invalid TO date ignored: " + toStr);
								}
							}
						}

						// ---- Selection logic ----
						if (selectedExp == null || (candidateDate != null
								&& (latestDate == null || candidateDate.isAfter(latestDate)))) {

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
						if (fromStr != null && !"0000-00-00".equals(fromStr) && !"1970-01-01".equals(fromStr)) {
							history.setJoiningDate(java.sql.Date.valueOf(fromStr));
						}

						// TO date
						String toStr = selectedExp.path("to").asText(null);
						if (toStr != null && !"0000-00-00".equals(toStr) && !"1970-01-01".equals(toStr)) {
							history.setRelievingDate(java.sql.Date.valueOf(toStr));
						}

						try {
							employeeServiceHistoryRepository.saveAndFlush(history);
							System.out.println("✅ EmployeeServiceHistory saved for empCode: " + empCodeNew
									+ " using experience logic");
						} catch (Exception e) {
							System.err.println("❌ Failed saving EmployeeServiceHistory for empCode: " + empCodeNew);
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

								LocalDate dobLocal = dob.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

								LocalDate retirementLocal = dobLocal.plusYears(60);

								Date retirementDate = Date
										.from(retirementLocal.atStartOfDay(ZoneId.systemDefault()).toInstant());

								entity.setRetirementDate(retirementDate);
								System.out.println("DOB: " + dob + " | Retirement Date: " + retirementDate);
							}
						} catch (ParseException ex) {
							ex.printStackTrace();
						}

						System.out.println("Full name " + fullName);
						try {
							entity.setEmployeeName(fullName);
							entity.setSysObject("N");
							entity.setOuId(OUID); // setting the OUID same as service details where pay_effective_data
													// is NULL
							entity.setSexId(gender);
							entity.setMiddleNameEn(pd.path("middle").asText(null));
							entity.setPanNumber(pd.path("pan_no").asText(null));
							if (pd.hasNonNull("religion"))
								entity.setReligionId(pd.get("religion").asLong());
							entity.setLastNameEn(pd.path("last_name").asText(null));
							entity.setFirstNameEn(pd.path("first_name").asText(null));
							if (pd.hasNonNull("salutation"))
								entity.setSalutationId(pd.get("salutation").asLong());
							entity.setStateId("SAVED");
							if (pd.hasNonNull("blood_group"))
								entity.setBloodGroupId(pd.get("blood_group").asLong());
							if (pd.hasNonNull("emp_height"))
								entity.setHeightCm(pd.get("emp_height").asText());
							entity.setFatherName(pd.path("father_name").asText(null));
							entity.setMotherName(pd.path("mother_name").asText(null));
							entity.setEmployeeId(empCodeNewAutoIncremented);
							entity.setEmpCode(pd.path("emp_code_new").asText(null));
							entity.setCreatedOn(new Date());
							entity.setCreatedBy("ADMIN");
							entity.setIsActive("Y");
							entity.setEmployeeStatusId((long) 1);
							entity.setEmployeeTypeId((long) 1);
							entity.setEmailId(email);

							if (pd.hasNonNull("mother_tongue")) {
								Long langId = languageMasterRepository
										.findLangIdByLangName(pd.get("mother_tongue").asText());
								entity.setMotherTongueId(String.valueOf(langId));
							}

							employeeIdentification.setId(nextId);
							employeeIdentification.setEmployeeId(empCodeNewAutoIncremented);
							employeeIdentification.setIdentificationMark(pd.path("identification_mark").asText(null));

							if (pd.hasNonNull("marital_status"))
								entity.setMaritalStatusId(pd.get("marital_status").asLong());
						} catch (Exception e) {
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
								if (lang.hasNonNull("read"))
									langEntity.setReadLevel(lang.get("read").asInt());
								if (lang.hasNonNull("speak"))
									langEntity.setSpeakLevel(lang.get("speak").asInt());
								if (lang.hasNonNull("write"))
									langEntity.setWriteLevel(lang.get("write").asInt());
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
				// After successfully saving data for the user
				// String uniqueWfoId = "NEWSERVICEBOOK" + new
				// SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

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

				// Save into TT_HRMS_SBOOK
				System.out.println("SAVING HRMSSOOK RECORDS IN THE TABLE");
//            String uniqueNjId = "NEWJOINING" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

				HRMSSBOOK sbook = new HRMSSBOOK();
				sbook.setWfoid(uniqueWfoId); // same as AUGTX_WFO WFOID
				sbook.setEmployeeId(empCodeNewAutoIncremented); // employeeId you generated
				sbook.setNewJoiningId(uniqueNjId); // derive new joining ID
				sbook.setJustification("DATA MIGRATION");

				hrmssbookRepository.saveAndFlush(sbook);
				System.out.println("✅ TT_HRMS_SBOOK entry created with WFOID = " + uniqueWfoId + " and EmployeeID = "
						+ empCodeNewAutoIncremented);

				System.out.println("SAVING NJOIN Records data in table: ");
				HRMSNJOIN nJoin = new HRMSNJOIN();
				nJoin.setWfoId(uniqueNjId);
				hrmsnjoinRepository.saveAndFlush(nJoin);

				System.out.println("✅ TT_HRMS_NJOIN entry created with WFOID = " + uniqueWfoId + " and EmployeeID = "
						+ empCodeNewAutoIncremented);

				System.out.println("SAVING AUGMS_USER Records data in table: ");
				AugumentUser augumentUser = new AugumentUser();
				augumentUser.setUserId(empCodeNewAutoIncremented);
				augumentUser.setUserPassword(password + "@123");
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
		Set<String> emailSet = emailList.stream().filter(Objects::nonNull).map(String::toLowerCase)
				.collect(Collectors.toSet());

		try {
			ObjectMapper mapper = new ObjectMapper();

			JsonNode dataArray = json.get("data");
			if (dataArray == null || !dataArray.isArray() || dataArray.isEmpty()) {
				throw new RuntimeException("No employee data found in JSON");
			}

			for (JsonNode dataNode : dataArray) {

				// -------- EMAIL EXTRACTION & FILTER --------
				JsonNode permanentAddr = dataNode.path("emp_address").path("permanent_address");

				if (!permanentAddr.isArray() || permanentAddr.isEmpty()) {
					continue;
				}

				String email = permanentAddr.get(0).path("email_id").asText(null);

				if (email == null || !emailSet.contains(email.toLowerCase())) {
					continue; // ❌ skip non-matching employee
				}
				// we assume personal_detail is required to get empCode
				String uniqueWfoId = "NEWSERVICEBOOK" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
				String uniqueNjId = "NEWJOINING" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

				String empCodeNewAutoIncremented = null;
				String empCodeNew = null;
				String firstName = null;
				String lastName = null;
				String fullName = null;
				String password = null;
				Date joiningDate = null;
				String designationId = null;
				String OUID = "1";
				Date dob1 = null;
				Date retirementDate1 = null;
				/// String email=null;
				JsonNode personalDetails = dataNode.get("personal_detail");
				if (personalDetails != null && personalDetails.isArray() && personalDetails.size() > 0) {
					JsonNode pd = personalDetails.get(0);
					Long empCodeNewBeforeConvertingToString = employeeRepository.findNextEmployeeId();
					System.out.println("empCodeNewBeforeConvertingToString " + empCodeNewBeforeConvertingToString);
					empCodeNewAutoIncremented = String.valueOf(empCodeNewBeforeConvertingToString);
					empCodeNew = pd.get("emp_code_new").asText();
					firstName = pd.get("first_name").asText();
					lastName = pd.get("last_name").asText();
					fullName = firstName + " " + lastName;
					password = firstName + lastName;

					System.out.println("Fullname and employee code " + fullName + empCodeNew);
					if (pd.hasNonNull("dob")) {
						dob1 = sdf.parse(pd.get("dob").asText());

						LocalDate dobLocal = dob1.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

						LocalDate retirementLocal1 = dobLocal.plusYears(60);

						retirementDate1 = Date.from(retirementLocal1.atStartOfDay(ZoneId.systemDefault()).toInstant());

						System.out.println("DOB: " + dob1 + " | Retirement Date: " + retirementDate1);
					}
				}
				permanentAddr = dataNode.path("emp_address").path("permanent_address").get(0);
				email = permanentAddr.path("email_id").asText(null);
				JsonNode awards = dataNode.get("awards");
				System.out.println("Awards " + awards);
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
				System.out.println("Training :" + training);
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
							joiningDate = fromDate;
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

				// Save Addresses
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

				// Save Qualifications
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

				// Save Service Detail
				JsonNode serviceDetails = dataNode.get("service_detail");
				if (serviceDetails != null && serviceDetails.isArray()) {
					for (JsonNode sd : serviceDetails) {
//                	Long nextId = qualificationRepository.findMaxId() + 1;
//                	System.out.println(nextId + " nextId");
						ServiceDetailBio entity = new ServiceDetailBio();
//                    entity.setServiceDetailId(nextId);
						entity.setEmployeeId(empCodeNewAutoIncremented);
						// if (sd.hasNonNull("batch")) entity.setBatch(sd.get("batch").asInt());
						// entity.setCadre(sd.path("cadre").asText(null));
						// if (sd.hasNonNull("service"))
						// entity.setServiceId(sd.get("service").asLong());
						entity.setPayEvent(sd.path("pay_event").asText(null));
						if (sd.hasNonNull("basic_pay"))
							entity.setBasicPay(sd.get("basic_pay").asDouble());
						// if (sd.hasNonNull("designation"))
						// entity.setDesignationId(sd.get("designation").asLong());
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
						// if (sd.hasNonNull("min_or_dept_or_Office"))
						// entity.setMinDeptOfficeId(sd.get("min_or_dept_or_Office").asLong());
						// if (sd.hasNonNull("whether_On_deputation"))
						// entity.setWhetherOnDeputation(sd.get("whether_On_deputation").asInt());
						// if (sd.hasNonNull("current_nodal_officer_wise"))
						// entity.setCurrentNodalOfficerWise(sd.get("current_nodal_officer_wise").asLong());
						try {
							serviceDetailRepository.saveAndFlush(entity);
							System.out.println("Service Details saved successfully for Employee ID: " + empCodeNew);
						} catch (Exception e) {
							System.err.println("Error saving Service Details for Employee ID: " + empCodeNew);
							e.printStackTrace();
							throw e;
						}
					}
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
						if (fromStr != null && !"0000-00-00".equals(fromStr) && !"1970-01-01".equals(fromStr)) {

							try {
								candidateDate = LocalDate.parse(fromStr, formatter);
							} catch (Exception e) {
								System.out.println("Invalid FROM date ignored: " + fromStr);
							}
						}

						// ---- TO date (only if FROM missing) ----
						if (candidateDate == null) {
							String toStr = exp.path("to").asText(null);
							if (toStr != null && !"0000-00-00".equals(toStr) && !"1970-01-01".equals(toStr)) {

								try {
									candidateDate = LocalDate.parse(toStr, formatter);
								} catch (Exception e) {
									System.out.println("Invalid TO date ignored: " + toStr);
								}
							}
						}

						// ---- Selection logic ----
						if (selectedExp == null || (candidateDate != null
								&& (latestDate == null || candidateDate.isAfter(latestDate)))) {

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
						if (fromStr != null && !"0000-00-00".equals(fromStr) && !"1970-01-01".equals(fromStr)) {
							history.setJoiningDate(java.sql.Date.valueOf(fromStr));
						}

						// TO date
						String toStr = selectedExp.path("to").asText(null);
						if (toStr != null && !"0000-00-00".equals(toStr) && !"1970-01-01".equals(toStr)) {
							history.setRelievingDate(java.sql.Date.valueOf(toStr));
						}

						try {
							employeeServiceHistoryRepository.saveAndFlush(history);
							System.out.println("✅ EmployeeServiceHistory saved for empCode: " + empCodeNew
									+ " using experience logic");
						} catch (Exception e) {
							System.err.println("❌ Failed saving EmployeeServiceHistory for empCode: " + empCodeNew);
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

								LocalDate dobLocal = dob.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

								LocalDate retirementLocal = dobLocal.plusYears(60);

								Date retirementDate = Date
										.from(retirementLocal.atStartOfDay(ZoneId.systemDefault()).toInstant());

								entity.setRetirementDate(retirementDate);
								System.out.println("DOB: " + dob + " | Retirement Date: " + retirementDate);
							}
						} catch (ParseException ex) {
							ex.printStackTrace();
						}

						System.out.println("Full name " + fullName);
						try {
							entity.setEmployeeName(fullName);
							entity.setSysObject("N");
							entity.setOuId(OUID); // setting the OUID same as service details where pay_effective_data
													// is NULL
							entity.setSexId(gender);
							entity.setMiddleNameEn(pd.path("middle").asText(null));
							entity.setPanNumber(pd.path("pan_no").asText(null));
							if (pd.hasNonNull("religion"))
								entity.setReligionId(pd.get("religion").asLong());
							entity.setLastNameEn(pd.path("last_name").asText(null));
							entity.setFirstNameEn(pd.path("first_name").asText(null));
							if (pd.hasNonNull("salutation"))
								entity.setSalutationId(pd.get("salutation").asLong());
							entity.setStateId("SAVED");
							if (pd.hasNonNull("blood_group"))
								entity.setBloodGroupId(pd.get("blood_group").asLong());
							if (pd.hasNonNull("emp_height"))
								entity.setHeightCm(pd.get("emp_height").asText());
							entity.setFatherName(pd.path("father_name").asText(null));
							entity.setMotherName(pd.path("mother_name").asText(null));
							entity.setEmployeeId(empCodeNewAutoIncremented);
							entity.setEmpCode(pd.path("emp_code_new").asText(null));
							entity.setCreatedOn(new Date());
							entity.setCreatedBy("ADMIN");
							entity.setIsActive("Y");
							entity.setEmployeeStatusId((long) 1);
							entity.setEmployeeTypeId((long) 1);
							entity.setEmailId(email);

							if (pd.hasNonNull("mother_tongue")) {
								Long langId = languageMasterRepository
										.findLangIdByLangName(pd.get("mother_tongue").asText());
								entity.setMotherTongueId(String.valueOf(langId));
							}

							employeeIdentification.setId(nextId);
							employeeIdentification.setEmployeeId(empCodeNewAutoIncremented);
							employeeIdentification.setIdentificationMark(pd.path("identification_mark").asText(null));

							if (pd.hasNonNull("marital_status"))
								entity.setMaritalStatusId(pd.get("marital_status").asLong());
						} catch (Exception e) {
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
								if (lang.hasNonNull("read"))
									langEntity.setReadLevel(lang.get("read").asInt());
								if (lang.hasNonNull("speak"))
									langEntity.setSpeakLevel(lang.get("speak").asInt());
								if (lang.hasNonNull("write"))
									langEntity.setWriteLevel(lang.get("write").asInt());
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
				// After successfully saving data for the user
				// String uniqueWfoId = "NEWSERVICEBOOK" + new
				// SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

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

				// Save into TT_HRMS_SBOOK
				System.out.println("SAVING HRMSSOOK RECORDS IN THE TABLE");
//            String uniqueNjId = "NEWJOINING" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

				HRMSSBOOK sbook = new HRMSSBOOK();
				sbook.setWfoid(uniqueWfoId); // same as AUGTX_WFO WFOID
				sbook.setEmployeeId(empCodeNewAutoIncremented); // employeeId you generated
				sbook.setNewJoiningId(uniqueNjId); // derive new joining ID
				sbook.setJustification("DATA MIGRATION");

				hrmssbookRepository.saveAndFlush(sbook);
				System.out.println("✅ TT_HRMS_SBOOK entry created with WFOID = " + uniqueWfoId + " and EmployeeID = "
						+ empCodeNewAutoIncremented);

				System.out.println("SAVING NJOIN Records data in table: ");
				HRMSNJOIN nJoin = new HRMSNJOIN();
				nJoin.setWfoId(uniqueNjId);
				hrmsnjoinRepository.saveAndFlush(nJoin);

				System.out.println("✅ TT_HRMS_NJOIN entry created with WFOID = " + uniqueWfoId + " and EmployeeID = "
						+ empCodeNewAutoIncremented);

				System.out.println("SAVING AUGMS_USER Records data in table: ");
				AugumentUser augumentUser = new AugumentUser();
				augumentUser.setUserId(empCodeNewAutoIncremented);
				augumentUser.setUserPassword(password + "@123");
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

	// SAVE THE EMPLOYEE DETAILS AND ALSO ADD DETAILS IN
	// AUGXWFO,HRMS-SBOOK,HRMS-NJOIN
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
						} catch (Exception ignored) {
						}
					}

					if (candidateDate == null) {
						String toStr = exp.path("to").asText(null);
						if (toStr != null && !"0000-00-00".equals(toStr) && !"1970-01-01".equals(toStr)) {
							try {
								candidateDate = LocalDate.parse(toStr, formatter);
							} catch (Exception ignored) {
							}
						}
					}

					if (selectedExp == null
							|| (candidateDate != null && (latestDate == null || candidateDate.isAfter(latestDate)))) {
						selectedExp = exp;
						latestDate = candidateDate;
					}
				}
				if (selectedExp == null) {
					System.out.println("❌ Skipped: No valid experience");
					continue;
				}
				System.out.println("SELECTED EXPERIENCE : " + selectedExp);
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
				String empCodeNew = null;
				String firstName = null;
				String lastName = null;
				String fullName = null;
				String password = null;
				Date joiningDate = null;
				String designationId = null;
				String OUID = "1";
				Date dob1 = null;
				Date retirementDate1 = null;
				String email = null;
				JsonNode personalDetails = dataNode.get("personal_detail");
				if (personalDetails != null && personalDetails.isArray() && personalDetails.size() > 0) {
					JsonNode pd = personalDetails.get(0);
					Long empCodeNewBeforeConvertingToString = employeeRepository.findNextEmployeeId();
					System.out.println("empCodeNewBeforeConvertingToString " + empCodeNewBeforeConvertingToString);
					empCodeNewAutoIncremented = String.valueOf(empCodeNewBeforeConvertingToString);
					empCodeNew = pd.get("emp_code_new").asText();
					firstName = pd.get("first_name").asText();
					lastName = pd.get("last_name").asText();
					fullName = firstName + " " + lastName;
					password = firstName + lastName;

					System.out.println("Fullname and employee code " + fullName + empCodeNew);
					if (pd.hasNonNull("dob")) {
						dob1 = sdf.parse(pd.get("dob").asText());

						LocalDate dobLocal = dob1.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

						LocalDate retirementLocal1 = dobLocal.plusYears(60);

						retirementDate1 = Date.from(retirementLocal1.atStartOfDay(ZoneId.systemDefault()).toInstant());

						System.out.println("DOB: " + dob1 + " | Retirement Date: " + retirementDate1);
					}
				}
				JsonNode permanentAddr = dataNode.path("emp_address").path("permanent_address").get(0);
				email = permanentAddr.path("email_id").asText(null);
				JsonNode awards = dataNode.get("awards");
				System.out.println("Awards " + awards);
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
				System.out.println("Training :" + training);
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
							joiningDate = fromDate;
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

				// Save Addresses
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

				// Save Qualifications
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

				// Save Service Detail
				JsonNode serviceDetails = dataNode.get("service_detail");
				if (serviceDetails != null && serviceDetails.isArray()) {
					for (JsonNode sd : serviceDetails) {
//                	Long nextId = qualificationRepository.findMaxId() + 1;
//                	System.out.println(nextId + " nextId");
						ServiceDetailBio entity = new ServiceDetailBio();
//                    entity.setServiceDetailId(nextId);
						entity.setEmployeeId(empCodeNewAutoIncremented);
						// if (sd.hasNonNull("batch")) entity.setBatch(sd.get("batch").asInt());
						// entity.setCadre(sd.path("cadre").asText(null));
						// if (sd.hasNonNull("service"))
						// entity.setServiceId(sd.get("service").asLong());
						entity.setPayEvent(sd.path("pay_event").asText(null));
						if (sd.hasNonNull("basic_pay"))
							entity.setBasicPay(sd.get("basic_pay").asDouble());
						// if (sd.hasNonNull("designation"))
						// entity.setDesignationId(sd.get("designation").asLong());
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
						// if (sd.hasNonNull("min_or_dept_or_Office"))
						// entity.setMinDeptOfficeId(sd.get("min_or_dept_or_Office").asLong());
						// if (sd.hasNonNull("whether_On_deputation"))
						// entity.setWhetherOnDeputation(sd.get("whether_On_deputation").asInt());
						// if (sd.hasNonNull("current_nodal_officer_wise"))
						// entity.setCurrentNodalOfficerWise(sd.get("current_nodal_officer_wise").asLong());
						try {
							serviceDetailRepository.saveAndFlush(entity);
							System.out.println("Service Details saved successfully for Employee ID: " + empCodeNew);
						} catch (Exception e) {
							System.err.println("Error saving Service Details for Employee ID: " + empCodeNew);
							e.printStackTrace();
							throw e;
						}
					}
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
						if (fromStr != null && !"0000-00-00".equals(fromStr) && !"1970-01-01".equals(fromStr)) {

							try {
								candidateDate = LocalDate.parse(fromStr, formatter);
							} catch (Exception e) {
								System.out.println("Invalid FROM date ignored: " + fromStr);
							}
						}

						// ---- TO date (only if FROM missing) ----
						if (candidateDate == null) {
							String toStr = exp.path("to").asText(null);
							if (toStr != null && !"0000-00-00".equals(toStr) && !"1970-01-01".equals(toStr)) {

								try {
									candidateDate = LocalDate.parse(toStr, formatter);
								} catch (Exception e) {
									System.out.println("Invalid TO date ignored: " + toStr);
								}
							}
						}

						// ---- Selection logic ----
						if (selectedExp == null || (candidateDate != null
								&& (latestDate == null || candidateDate.isAfter(latestDate)))) {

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
						if (fromStr != null && !"0000-00-00".equals(fromStr) && !"1970-01-01".equals(fromStr)) {
							history.setJoiningDate(java.sql.Date.valueOf(fromStr));
						}

						// TO date
						String toStr = selectedExp.path("to").asText(null);
						if (toStr != null && !"0000-00-00".equals(toStr) && !"1970-01-01".equals(toStr)) {
							history.setRelievingDate(java.sql.Date.valueOf(toStr));
						}

						try {
							employeeServiceHistoryRepository.saveAndFlush(history);
							System.out.println("✅ EmployeeServiceHistory saved for empCode: " + empCodeNew
									+ " using experience logic");
						} catch (Exception e) {
							System.err.println("❌ Failed saving EmployeeServiceHistory for empCode: " + empCodeNew);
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

								LocalDate dobLocal = dob.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

								LocalDate retirementLocal = dobLocal.plusYears(60);

								Date retirementDate = Date
										.from(retirementLocal.atStartOfDay(ZoneId.systemDefault()).toInstant());

								entity.setRetirementDate(retirementDate);
								System.out.println("DOB: " + dob + " | Retirement Date: " + retirementDate);
							}
						} catch (ParseException ex) {
							ex.printStackTrace();
						}

						System.out.println("Full name " + fullName);
						try {
							entity.setEmployeeName(fullName);
							entity.setSysObject("N");
							entity.setOuId(OUID); // setting the OUID same as service details where pay_effective_data
													// is NULL
							entity.setSexId(gender);
							entity.setMiddleNameEn(pd.path("middle").asText(null));
							entity.setPanNumber(pd.path("pan_no").asText(null));
							if (pd.hasNonNull("religion"))
								entity.setReligionId(pd.get("religion").asLong());
							entity.setLastNameEn(pd.path("last_name").asText(null));
							entity.setFirstNameEn(pd.path("first_name").asText(null));
							if (pd.hasNonNull("salutation"))
								entity.setSalutationId(pd.get("salutation").asLong());
							entity.setStateId("SAVED");
							if (pd.hasNonNull("blood_group"))
								entity.setBloodGroupId(pd.get("blood_group").asLong());
							if (pd.hasNonNull("emp_height"))
								entity.setHeightCm(pd.get("emp_height").asText());
							entity.setFatherName(pd.path("father_name").asText(null));
							entity.setMotherName(pd.path("mother_name").asText(null));
							entity.setEmployeeId(empCodeNewAutoIncremented);
							entity.setEmpCode(pd.path("emp_code_new").asText(null));
							entity.setCreatedOn(new Date());
							entity.setCreatedBy("ADMIN");
							entity.setIsActive("Y");
							entity.setEmployeeStatusId((long) 1);
							entity.setEmployeeTypeId((long) 1);
							entity.setEmailId(email);

							if (pd.hasNonNull("mother_tongue")) {
								Long langId = languageMasterRepository
										.findLangIdByLangName(pd.get("mother_tongue").asText());
								entity.setMotherTongueId(String.valueOf(langId));
							}

							employeeIdentification.setId(nextId);
							employeeIdentification.setEmployeeId(empCodeNewAutoIncremented);
							employeeIdentification.setIdentificationMark(pd.path("identification_mark").asText(null));

							if (pd.hasNonNull("marital_status"))
								entity.setMaritalStatusId(pd.get("marital_status").asLong());
						} catch (Exception e) {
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
								if (lang.hasNonNull("read"))
									langEntity.setReadLevel(lang.get("read").asInt());
								if (lang.hasNonNull("speak"))
									langEntity.setSpeakLevel(lang.get("speak").asInt());
								if (lang.hasNonNull("write"))
									langEntity.setWriteLevel(lang.get("write").asInt());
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
				// After successfully saving data for the user
				// String uniqueWfoId = "NEWSERVICEBOOK" + new
				// SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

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

				// Save into TT_HRMS_SBOOK
				System.out.println("SAVING HRMSSOOK RECORDS IN THE TABLE");
//            String uniqueNjId = "NEWJOINING" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

				HRMSSBOOK sbook = new HRMSSBOOK();
				sbook.setWfoid(uniqueWfoId); // same as AUGTX_WFO WFOID
				sbook.setEmployeeId(empCodeNewAutoIncremented); // employeeId you generated
				sbook.setNewJoiningId(uniqueNjId); // derive new joining ID
				sbook.setJustification("DATA MIGRATION");

				hrmssbookRepository.saveAndFlush(sbook);
				System.out.println("✅ TT_HRMS_SBOOK entry created with WFOID = " + uniqueWfoId + " and EmployeeID = "
						+ empCodeNewAutoIncremented);

				System.out.println("SAVING NJOIN Records data in table: ");
				HRMSNJOIN nJoin = new HRMSNJOIN();
				nJoin.setWfoId(uniqueNjId);
				hrmsnjoinRepository.saveAndFlush(nJoin);

				System.out.println("✅ TT_HRMS_NJOIN entry created with WFOID = " + uniqueWfoId + " and EmployeeID = "
						+ empCodeNewAutoIncremented);

				System.out.println("SAVING AUGMS_USER Records data in table: ");
				AugumentUser augumentUser = new AugumentUser();
				augumentUser.setUserId(empCodeNewAutoIncremented);
				augumentUser.setUserPassword(password + "@123");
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
				if (rowNumber++ == 0)
					continue;

				try {

					String doctorName = getCellValue(row.getCell(2));
					String clinicAddress = getCellValue(row.getCell(3));

					// Skip empty rows
					if (doctorName == null || doctorName.trim().isEmpty())
						continue;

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
		if (cell == null)
			return "";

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

					if (email == null || email.trim().isEmpty())
						continue;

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

		try (Workbook workbook = WorkbookFactory.create(file.getInputStream())) {

			Sheet sheet = workbook.getSheetAt(0);

			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

			for (int i = 1; i <= sheet.getLastRowNum(); i++) {

				Row row = sheet.getRow(i);

				if (row == null) {
					continue;
				}

				// =========================================
				// READ EXCEL VALUES
				// =========================================

				String ehrmsCode = getCellValue1(row.getCell(0));

				String salutation = getCellValue1(row.getCell(1));

				String firstName = getCellValue1(row.getCell(2));

				String employeeName = getCellValue1(row.getCell(3));

				String designation = getCellValue1(row.getCell(4));

				String emailId = getCellValue1(row.getCell(5));

				String oldEmailId = getCellValue1(row.getCell(6));

				String gender = getCellValue1(row.getCell(7));

				String dobString = getCellValue1(row.getCell(8));

				String joiningDateString = getCellValue1(row.getCell(9));

				String officeName = getCellValue1(row.getCell(10));

				// =========================================
				// PARSE DATES
				// =========================================

				LocalDate dob = null;

				LocalDate joiningDate = null;

				if (dobString != null && !dobString.isBlank()) {

					dobString = dobString.replace("-", "/");

					DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");

					dob = LocalDate.parse(dobString, formatter1);
				}

				if (joiningDateString != null && !joiningDateString.isBlank()) {

					joiningDateString = joiningDateString.replace("-", "/");

					DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");

					joiningDate = LocalDate.parse(joiningDateString, formatter1);
				}

				// =========================================
				// GENERATED VALUES
				// =========================================

				String uniqueWfoId = "NEWSERVICEBOOK" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

				String uniqueNjId = "NEWJOINING" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

				Long empSeq = employeeRepository.getNextEmployeeSequence();

				String empId = String.valueOf(empSeq);

				String password = employeeName.replaceAll(" ", "") + "@123";

				String ouId = "1";

				String designationId = augmsDesignationRepository.findDesignationIdByName(designation);

				// =========================================
				// FETCH SALUTATION ID
				// =========================================

				Long salutationId = salutationRepository2.findIdBySalutationName(salutation);

				if (salutationId == null) {

					salutationId = 10575L;
				}

				// =========================================
				// SAVE AUGMS_EMPLOYEE
				// =========================================

				EmployeeBio employee = new EmployeeBio();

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

				employee.setSexId(gender.equalsIgnoreCase("MALE") ? 1L : 2L);

				if (dob != null) {

					employee.setDob(java.sql.Date.valueOf(dob));

					employee.setRetirementDate(java.sql.Date.valueOf(dob.plusYears(60)));
				}

				if (joiningDate != null) {

					employee.setDojToGsi(java.sql.Date.valueOf(joiningDate));
				}

				employeeRepository.save(employee);

				// =========================================
				// SAVE SERVICE HISTORY
				// =========================================

				Long historyId = employeeServiceHistoryRepository.getNextServiceHistorySequence();

				EmployeeServiceHistory history = new EmployeeServiceHistory();

				history.setId(historyId);

				history.setEmployeeId(empId);

				history.setNewDesignationId(designationId);

				history.setToOrgUnitId("4624");

				if (joiningDate != null) {

					history.setJoiningDate(java.sql.Date.valueOf(joiningDate));
				}

				employeeServiceHistoryRepository.save(history);

				// =========================================
				// SAVE AUGTX_WFO
				// =========================================

				AugtxWfo wfo = new AugtxWfo();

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

				HRMSSBOOK sbook = new HRMSSBOOK();

				sbook.setWfoid(uniqueWfoId);

				sbook.setEmployeeId(empId);

				sbook.setNewJoiningId(uniqueNjId);

				sbook.setJustification("DATA MIGRATION");

				hrmssbookRepository.save(sbook);

				// =========================================
				// SAVE NJOIN
				// =========================================

				HRMSNJOIN njoin = new HRMSNJOIN();

				njoin.setWfoId(uniqueNjId);

				hrmsnjoinRepository.save(njoin);

				// =========================================
				// SAVE AUGMS_USER
				// =========================================

				AugumentUser user = new AugumentUser();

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

				System.out.println("Employee Migrated Successfully : " + employeeName);
			}

		} catch (Exception e) {

			e.printStackTrace();

			throw new RuntimeException("Error while parsing excel", e);
		}
	}

	@Transactional
	public void saveFamilyDetailsFromExcel(MultipartFile file) {

		System.out.println("--------------- START: Saving Family Details From Excel ---------------");

		try (Workbook workbook = WorkbookFactory.create(file.getInputStream())) {

			Sheet sheet = workbook.getSheetAt(0);

			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE, MMMM dd, yyyy", Locale.ENGLISH);

			for (int i = 1; i <= sheet.getLastRowNum(); i++) {

				try {

					Row row = sheet.getRow(i);

					if (row == null) {
						continue;
					}

					// =====================================
					// READ EXCEL DATA
					// =====================================

					String empCode = getCellValue1(row.getCell(0));

					String memberName = getCellValue1(row.getCell(1));

					String relation = getCellValue1(row.getCell(2));

					String dobString = getCellValue1(row.getCell(3));

					System.out.println(dobString);
					String maritalStatus = getCellValue1(row.getCell(4));

					System.out.println("\nProcessing Employee Code : " + empCode);

					// =====================================
					// VALIDATION
					// =====================================

					if (empCode == null || empCode.isBlank()) {

						System.out.println("⚠️ Empty Employee Code at row : " + i);

						continue;
					}

					// =====================================
					// FETCH EMPLOYEE ID
					// =====================================

					List<String> ids = employeeRepository.findEmployeeIdByEmpCode(empCode);

					String employeeId = ids.isEmpty() ? null : ids.get(0);

					if (employeeId == null) {

						System.out.println("⚠️ Employee not found for : " + empCode);

						continue;
					}
					Long nextId = familyRepo.getNextFamilySequence();

//                    Long nextId =
//                    		familyRepo.findMaxId()+1;

					Long relationId = relationRepo.findIdByRelationName(relation);

					Long maritalStatusId = maritalStatusRepository.findIdByName(maritalStatus);

					Date dob = null;

					if (dobString != null && !dobString.isBlank()) {

						LocalDate localDate = LocalDate.parse(dobString, formatter);

						dob = java.sql.Date.valueOf(localDate);
					}

					EmployeeFamilyDetailData entity = new EmployeeFamilyDetailData();

					entity.setId(nextId);

					entity.setEmployeeId(employeeId);

					entity.setMemberName(memberName);

					entity.setRelationId(relationId);

					entity.setMaritalStatus(maritalStatusId);

					entity.setDob(dob);

					if (relation != null
							&& (relation.equalsIgnoreCase("Daughter") || relation.equalsIgnoreCase("Son"))) {

						entity.setMemberType("CHILD");
					} else {

						entity.setMemberType("FAMILY");
					}

					entity.setDependent("Y");

					// =====================================
					// SAVE
					// =====================================

					familyRepo.save(entity);

					System.out.println("✅ Family detail saved for : " + employeeId);

				} catch (Exception rowException) {

					System.out.println("❌ Error at row : " + i);

					rowException.printStackTrace();
				}
			}

		} catch (Exception e) {

			e.printStackTrace();

			throw new RuntimeException("Error while parsing family excel", e);
		}

		System.out.println("--------------- END: Saving Family Details From Excel ---------------");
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

		DataFormatter formatter = new DataFormatter();

		return formatter.formatCellValue(cell).trim();
	}

	public List<String> generateUpdateQueries(MultipartFile file) {

		List<String> queries = new ArrayList<>();

		try (Workbook workbook = WorkbookFactory.create(file.getInputStream())) {

			Sheet sheet = workbook.getSheetAt(0);

			for (int i = 1; i <= sheet.getLastRowNum(); i++) {

				Row row = sheet.getRow(i);

				if (row == null) {
					continue;
				}

				String empCode = getCellValue2(row.getCell(2));

				String ehrmsCode = getCellValue2(row.getCell(3));

				String email = getCellValue2(row.getCell(7));

				if (email.isBlank()) {
					continue;
				}

				String query = "UPDATE AUGMENT.AUGMS_EMPLOYEE " + "SET OFFICE_CODE='" + empCode + "', " + "EHRMS_CODE='"
						+ ehrmsCode + "' " + "WHERE EMAIL_ID='" + email + "';";

				queries.add(query);
			}

		} catch (Exception e) {

			throw new RuntimeException("Error processing excel file", e);
		}

		return queries;
	}

	private String getCellValue2(Cell cell) {

		if (cell == null) {
			return "";
		}

		return new DataFormatter().formatCellValue(cell).trim();
	}

//    public void uploadEmployeeExcel840(MultipartFile file) {
//
//    	try (Workbook workbook = WorkbookFactory.create(file.getInputStream())) {
//    		
//    		Sheet sheet = workbook.getSheetAt(0);
//
//    		for (int i = 1; i <= sheet.getLastRowNum(); i++) {
//
//    		    try {
//
//    		        System.out.println("==================================");
//    		        System.out.println("Processing Row : " + (i + 1));
//    		        System.out.println("==================================");
//
//    		        Row row = sheet.getRow(i);
//
//    		        if (row == null) {
//    		            continue;
//    		        }
//
//    		        String officeName = getCellValue3(row.getCell(1));
//    		        String employeeName = getCellValue3(row.getCell(2));
//    		        String officeAssignedCode = getCellValue3(row.getCell(3));
//    		        String ehrmsCode = getCellValue3(row.getCell(4));
//    		        String designationName = getCellValue3(row.getCell(5));
//    		        String gender = getCellValue3(row.getCell(9));
//    		        String email = getCellValue3(row.getCell(10));
//    		        String dobString = getCellValue3(row.getCell(11));
//    		        Cell dobCell = row.getCell(11);
//    		        
//    		        LocalDate joiningDate = LocalDate.of(2000, 1, 1);
//
//    		        LocalDate dob = null;
//
//    		        if (dobCell != null) {
//
//    		            if (dobCell.getCellType() == CellType.NUMERIC
//    		                    && DateUtil.isCellDateFormatted(dobCell)) {
//
//    		                dob = dobCell.getDateCellValue()
//    		                        .toInstant()
//    		                        .atZone(ZoneId.systemDefault())
//    		                        .toLocalDate();
//
//    		            } else {
//
//    		                dob = parseDob(getCellValue3(dobCell));
//    		            }
//    		        }    		        designationName = designationName
//    		                .replace('\u00A0', ' ')
//    		                .replaceAll("\\s+", " ")
//    		                .trim();
//
//    		        System.out.println("Office Name = " + officeName);
//    		        System.out.println("Employee Name = " + employeeName);
//    		        System.out.println("Designation = " + designationName);
//
//    		        AugumentOU ou =
//    		                augmentOuRepository
//    		                        .findByOuName(officeName)
//    		                        .orElseThrow(() ->
//    		                                new RuntimeException(
//    		                                        "OU Not Found : "
//    		                                                + officeName));
//
//    		        String ouId = ou.getOuId();
//
//    		        System.out.println("OU ID = " + ouId);
//
//    		        String designationId =
//    		                augmsDesignationRepository
//    		                        .findDesignationIdByName(
//    		                                designationName);
//    		        
//    		        String uniqueWfoId =
//                            "NEWSERVICEBOOK" +
//                                    new SimpleDateFormat(
//                                            "yyyyMMddHHmmssSSS")
//                                            .format(new Date());
//
//                    String uniqueNjId =
//                            "NEWJOINING" +
//                                    new SimpleDateFormat(
//                                            "yyyyMMddHHmmssSSS")
//                                            .format(new Date());
//                    String password =
//                    		employeeName.replaceAll(" ", "")
//                                    + "@123";
//
//
//
//    		        System.out.println("DesignationId = " + designationId);
//
//    		        if (designationId == null) {
//
//    		            throw new RuntimeException(
//    		                    "Designation Not Found : "
//    		                            + designationName);
//    		        }
//
//    		        Long salutationId =
//    		                "MALE".equalsIgnoreCase(gender)
//    		                        ? 1L
//    		                        : 3L;
//
//    		        System.out.println("SalutationId = "
//    		                + salutationId);
//
//
//    		        Long seq =
//    		                employeeRepository
//    		                        .getNextEmployeeSequence();
//
//    		        String employeeId =
//    		                String.valueOf(seq);
//
//    		        System.out.println("EmployeeId = "
//    		                + employeeId);
//
//    		        EmployeeBio employee =
//    		                new EmployeeBio();
//
//    		        employee.setEmployeeId(
//    		                employeeId);
//
//    		        employee.setEmpCode(
//    		                officeAssignedCode);
//
//    		        employee.setEmployeeName(
//    		                employeeName);
//
//    		        employee.setFirstNameEn(
//    		                employeeName);
//
//    		        employee.setEmailId(
//    		                email);
//
//    		        employee.setOuId(
//    		                ouId);
//
//    		        employee.setCreatedBy(
//    		                "ADMIN");
//
//    		        employee.setCreatedOn(
//    		                new Date());
//
//    		        employee.setIsActive(
//    		                "Y");
//
//    		        employee.setSysObject(
//    		                "N");
//
//    		        employee.setStateId(
//    		                "SAVED");
//
//    		        employee.setEmployeeTypeId(
//    		                1L);
//
//    		        employee.setEmployeeStatusId(
//    		                1L);
//
//    		        employee.setSalutationId(
//    		                salutationId);
//
//    		        employee.setSexId(
//    		                "MALE".equalsIgnoreCase(gender)
//    		                        ? 1L
//    		                        : 2L);
//
//    		        if (dob != null) {
//
//    		            employee.setDob(
//    		                    java.sql.Date.valueOf(dob));
//
//    		            employee.setRetirementDate(
//    		                    java.sql.Date.valueOf(
//    		                            dob.plusYears(60)));
//    		        }
//    		        
//                    employee.setEhrmsCode(ehrmsCode);
//                    
//                    employee.setOfficeCode(officeAssignedCode);
//
//    		        System.out.println(
//    		                "Before Employee Save");
//
//    		        employeeRepository
//    		                .saveAndFlush(employee);
//
//    		        System.out.println(
//    		                "After Employee Save");
//
//    		        System.out.println(
//    		                "Migration Successful : "
//    		                        + employeeName);
//    		        
//                    Long historyId =
//                            employeeServiceHistoryRepository
//                                    .getNextServiceHistorySequence();
//
//                    EmployeeServiceHistory history =
//                            new EmployeeServiceHistory();
//
//                    history.setId(historyId);
//
//                    history.setEmployeeId(employeeId);
//
//                    history.setNewDesignationId(
//                    		designationId);
//
//
//                    history.setToOrgUnitId(
//                            ouId);
//
////                    if (joiningDate != null) {
////
//                        history.setJoiningDate(
//                                java.sql.Date.valueOf(
//                                        joiningDate));
////                    }
//
//                    employeeServiceHistoryRepository
//                            .save(history);
//
//                    // =========================================
//                    // SAVE AUGTX_WFO
//                    // =========================================
//
//                    AugtxWfo wfo =
//                            new AugtxWfo();
//
//                    wfo.setWfoId(uniqueWfoId);
//
//                    wfo.setGroupId("GSIGROUP");
//
//                    wfo.setProcessId("NEWSERVICEBOOK");
//
//                    wfo.setProcessVersion(1);
//
//                    wfo.setBoDefnId("NEWSERVICEBOOKBO");
//
//                    wfo.setBoVersion(1);
//
//                    wfo.setStateName("Approved");
//
//                    wfo.setActivityStatus("UNCLAIMED");
//
//                    wfo.setActivityId("SAVE");
//
//                    wfo.setActivityName("Save");
//
//                    wfo.setCreatedBy("ADMIN");
//
//                    wfo.setIsClosed("N");
//
//                    wfo.setCreationTime(new Date());
//
//                    wfo.setStateId("APPROVED");
//
//                    augtxWfoRepository.save(wfo);
//
//                    // =========================================
//                    // SAVE TT_HRMS_SBOOK
//                    // =========================================
//
//                    HRMSSBOOK sbook =
//                            new HRMSSBOOK();
//
//                    sbook.setWfoid(uniqueWfoId);
//
//                    sbook.setEmployeeId(employeeId);
//
//                    sbook.setNewJoiningId(uniqueNjId);
//
//                    sbook.setJustification(
//                            "DATA MIGRATION");
//
//                    hrmssbookRepository.save(sbook);
//
//                    // =========================================
//                    // SAVE NJOIN
//                    // =========================================
//
//                    HRMSNJOIN njoin =
//                            new HRMSNJOIN();
//
//                    njoin.setWfoId(uniqueNjId);
//
//                    hrmsnjoinRepository.save(njoin);
//
//                    // =========================================
//                    // SAVE AUGMS_USER
//                    // =========================================
//
//                    AugumentUser user =
//                            new AugumentUser();
//
//                    user.setUserId(employeeId);
//
//                    user.setUserPassword(password);
//
//                    user.setAliasName(employeeName);
//
//                    user.setIsActive("Y");
//
//                    user.setUserHandle("ADMIN");
//
//                    user.setCategoryId("EMPLOYEE");
//
//                    user.setOuId(ouId);
//
//                    user.setSysObject("N");
//
//                    user.setCostPerHour(12.3);
//
//                    user.setUsrBrkStatus("N");
//
//                    user.setUserStatus("ACTIVE");
//
//                    user.setStateId("SAVED");
//
//                    user.setCreatedBy("ADMIN");
//
//                    user.setCreatedOn(new Date());
//
//                    user.setEmailId(email);
//
//                    augumentUserRepository.save(user);
//
//                    System.out.println(
//                            "Employee Migrated Successfully : "
//                                    + employeeName);
//                
//    		        
//
//    		    } catch (Exception ex) {
//
//    		        System.err.println(
//    		                "FAILED ROW : "
//    		                        + (i + 1));
//
//    		        ex.printStackTrace();
//
//    		        Throwable root = ex;
//
//    		        while (root.getCause() != null) {
//    		            root = root.getCause();
//    		        }
//
//    		        System.err.println(
//    		                "ROOT CAUSE : "
//    		                        + root.getMessage());
//
//    		        throw ex;
//    		    }
//    		}
//    		
//
//    		} catch (Exception e) {
//
//    		
//    		e.printStackTrace();
//
//    		throw new RuntimeException(
//    		        "Error while processing excel",
//    		        e);
//    	
//
//    		}
//
//    }
//    
//    private LocalDate parseDob(String dobString) {
//
//        if (dobString == null || dobString.trim().isEmpty()) {
//            return null;
//        }
//
//        dobString = dobString.trim();
//
//        try {
//            return LocalDate.parse(
//                    dobString,
//                    DateTimeFormatter.ofPattern("dd-MM-yyyy"));
//        } catch (Exception ignored) {}
//
//        try {
//            return LocalDate.parse(
//                    dobString,
//                    DateTimeFormatter.ofPattern("dd/MM/yyyy"));
//        } catch (Exception ignored) {}
//
//        try {
//            return LocalDate.parse(
//                    dobString,
//                    DateTimeFormatter.ofPattern("dd/MM/yy"));
//        } catch (Exception ignored) {}
//
//        try {
//            return LocalDateTime.parse(
//                    dobString,
//                    DateTimeFormatter.ofPattern(
//                            "yyyy-MM-dd HH:mm:ss"))
//                    .toLocalDate();
//        } catch (Exception ignored) {}
//
//        throw new RuntimeException(
//                "Unsupported DOB Format : " + dobString);
//    }
//    private String getCellValue3(Cell cell) {
//
//        if (cell == null) {
//            return "";
//        }
//
//        switch (cell.getCellType()) {
//
//            case STRING:
//                return cell.getStringCellValue().trim();
//
//            case NUMERIC:
//
//                if (DateUtil.isCellDateFormatted(cell)) {
//
//                    return new SimpleDateFormat("dd-MM-yyyy")
//                            .format(cell.getDateCellValue());
//                }
//
//                return String.valueOf(
//                        (long) cell.getNumericCellValue());
//
//            case BOOLEAN:
//                return String.valueOf(
//                        cell.getBooleanCellValue());
//
//            default:
//                return "";
//        }
//    }

	@Autowired
	private BeamsBudgetAllocationRepository beamsRepo;

	@Autowired
	private IFMSBudgetAllocationRepository budgetRepo;

	@Autowired
	private IFMSAllocationDetailRepository detailRepo;

	@Autowired
	private FinancialYearIFMSRepository financialYearRepo;

	@PersistenceContext
	private EntityManager em;

	private String generateWfoId() {
		return "BUDGETALLOC" + System.nanoTime() + ThreadLocalRandom.current().nextInt(1000, 9999);
	}

	private String generateReferenceNo(String financialYear) {

		int randomNo = ThreadLocalRandom.current().nextInt(1000, 10000);

		return "BUDG/" + financialYear + "/" + randomNo;
	}

	public void migrateBudgetData() {

		logger.info("========== Budget Migration Started ==========");

		List<BeamsBudgetAllocationMaster> beamsData = beamsRepo.findAll();

		logger.info("Total Records Fetched from BEAMS : {}", beamsData.size());

		int total = beamsData.size();
		int processed = 0;
		int success = 0;
		int failed = 0;

		for (BeamsBudgetAllocationMaster beam : beamsData) {

			processed++;

			if (processed % 100 == 0 || processed == total) {
				logger.info("Processing Record {}/{}", processed, total);
			}

			try {

				String wfoId = generateWfoId();
				String financialYear = beam.getFinyear();

				IFMSBudgetAllocation budget = new IFMSBudgetAllocation();

				budget.setWfoId(wfoId);
				budget.setAlloMinorHdCode(beam.getMinorhdCode());
				budget.setAlloDetailHead(beam.getDetailhdCode());
				budget.setAlloSubMajorHdCode(beam.getSubmajorhdCode());
				budget.setAlloMajorHdCode(beam.getMajorhdCode());
				budget.setAlloSubHdCode(beam.getSubhdCode());
				budget.setAlloGrantNo(beam.getGrantNo());
				budget.setAlloCatCode(beam.getBudgetCat());
				budget.setBudgetAllocType(beam.getBudgetType());
				budget.setAlloDdoName(beam.getDdoCode());

				FinancialYearIFMS fin = financialYearRepo.findByYear(financialYear);

				if (fin != null && fin.getFinId() != null) {
					budget.setAlloFinId(fin.getFinId());
				}

				budget.setAlloReferenceNo(generateReferenceNo(financialYear));
				budget.setAllocReqCount(1L);
				budget.setAlloOuIdParent(beam.getDdoCode());
				budget.setAlloGroupCode(beam.getGroupId());
				budgetRepo.save(budget);

				IFMSAllocationDetail detail = new IFMSAllocationDetail();

				detail.setWfoId(wfoId);
				detail.setAlloObjCode(beam.getObjCode());
				detail.setAlloSubObjCode(beam.getSubobjCode());
				detail.setAlloSubSubObjCode(beam.getSubSubobjCode());

				if (beam.getBudgetA() != null) {
					detail.setAlloBudAlloc(beam.getBudgetA().toString());
				}

				detailRepo.save(detail);

				success++;

				if (success % 500 == 0) {
					logger.info("Successfully migrated {} records", success);

					em.flush();
					em.clear();
				}

			} catch (Exception ex) {

				failed++;

				logger.error("Failed Record {} of {} | GrantNo={} | DDO={} | AllottedId={} | Error={}", processed,
						total, beam.getGrantNo(), beam.getDdoCode(), beam.getAllottedId(), ex.getMessage(), ex);
			}
		}

		logger.info("========== Budget Migration Completed ==========");
		logger.info("Total Records   : {}", total);
		logger.info("Success Records : {}", success);
		logger.info("Failed Records  : {}", failed);
	}

	@Transactional
	public void migrateBudgetData1() {

		logger.info("========== Budget Migration Started ==========");

		List<BeamsBudgetAllocationMaster> beamsData = beamsRepo.findAll();

		logger.info("Total Records Fetched from BEAMS : {}", beamsData.size());

		// Group by ALLOTTED_ID (treated as "allocation_id")
		Map<String, List<BeamsBudgetAllocationMaster>> groupedByAllocation = beamsData.stream()
				.collect(Collectors.groupingBy(BeamsBudgetAllocationMaster::getAllottedId));

		int totalGroups = groupedByAllocation.size();
		int processedGroups = 0;
		int successGroups = 0;
		int failedGroups = 0;
		int totalDetailRecords = 0;

		// Cache branch-check results per ddoCode within this run — avoids repeat DB
		// hits
		// for the same DDO across many allocation groups.
		Map<String, Boolean> branchCheckCache = new HashMap<>();

		for (Map.Entry<String, List<BeamsBudgetAllocationMaster>> entry : groupedByAllocation.entrySet()) {

			String allottedId = entry.getKey();
			List<BeamsBudgetAllocationMaster> group = entry.getValue();

			processedGroups++;

			if (processedGroups % 100 == 0 || processedGroups == totalGroups) {
				logger.info("Processing Allocation Group {}/{} (AllottedId={})", processedGroups, totalGroups,
						allottedId);
			}

			try {

				// First record in the group is used to populate the shared TT header fields
				BeamsBudgetAllocationMaster headerBeam = group.get(0);
				String ddoCode = headerBeam.getDdoCode();
				String financialYear = headerBeam.getFinyear();
				String wfoId = generateWfoId();

				// ---------------- ONE entry in TT (header) ----------------
				IFMSBudgetAllocation budget = new IFMSBudgetAllocation();

				budget.setWfoId(wfoId);
				budget.setAlloMinorHdCode(headerBeam.getMinorhdCode());
				budget.setAlloDetailHead(headerBeam.getDetailhdCode());
				budget.setAlloSubMajorHdCode(headerBeam.getSubmajorhdCode());
				budget.setAlloMajorHdCode(headerBeam.getMajorhdCode());
				budget.setAlloSubHdCode(headerBeam.getSubhdCode());
				budget.setAlloGrantNo(headerBeam.getGrantNo());
				budget.setAlloCatCode(headerBeam.getBudgetCat());
				budget.setBudgetAllocType(headerBeam.getBudgetType());
				budget.setAllottedId(headerBeam.getAllottedId());
				Long finId = resolveFinId(headerBeam.getFinyear()); // was: finYearCache.get(finyear)
				if (finId != null) {
					budget.setAlloFinId(finId);
				}

				budget.setAlloReferenceNo(generateReferenceNo(financialYear));
				budget.setAllocReqCount((long) group.size());

				// ---------------- Parent vs. Field (branch) check ----------------
				boolean isParent = branchCheckCache.computeIfAbsent(ddoCode, this::checkHasBranch);
				budget.setIsBranch(isParent ? "TRUE" : "FALSE");

				if (isParent) {
					budget.setAlloOuIdParent(null);
					budget.setAlloDdoName(ddoCode);
				} else {
					budget.setAlloOuIdParent(ddoCode);
					budget.setAlloDdoName(ddoCode);
				}
				budget.setAlloGroupCode(headerBeam.getGroupId());
				budgetRepo.save(budget);

				// ---------------- ALL group records go into TL (details), same WFOID
				// ----------------
				for (BeamsBudgetAllocationMaster beam : group) {

					IFMSAllocationDetail detail = new IFMSAllocationDetail();

					detail.setWfoId(wfoId);
					detail.setAlloObjCode(beam.getObjCode());
					detail.setAlloSubObjCode(beam.getSubobjCode());
					detail.setAlloSubSubObjCode(beam.getSubSubobjCode());

					BigDecimal budget1 = null;

					if (beam.getBudgetA() != null) {
						budget1 = beam.getBudgetA();
					} else if (beam.getBudgetI() != null) {
						budget1 = beam.getBudgetI();
					} else if (beam.getBudgetF() != null) {
						budget1 = beam.getBudgetF();
					}
					detail.setAlloBudAlloc(String.valueOf(budget1));
					detailRepo.save(detail);
					totalDetailRecords++;
				}

				successGroups++;

				if (successGroups % 500 == 0) {
					logger.info("Successfully migrated {} allocation groups", successGroups);
					em.flush();
					em.clear();
				}

			} catch (Exception ex) {

				failedGroups++;

				logger.error("Failed Allocation Group {} of {} | AllottedId={} | Error={}", processedGroups,
						totalGroups, allottedId, ex.getMessage(), ex);
			}
		}

		logger.info("========== Budget Migration Completed ==========");
		logger.info("Total Allocation Groups : {}", totalGroups);
		logger.info("Success Groups          : {}", successGroups);
		logger.info("Failed Groups           : {}", failedGroups);
		logger.info("Total TL Detail Records : {}", totalDetailRecords);
	}

	private boolean checkHasBranch(String ouId) {
		try {
			Object result = em.createNativeQuery(
					"SELECT        CASE            WHEN EXISTS (                SELECT 1                FROM DEV_EGOV_DATA.BEAMS_DDO_LIST_2627 bdl2                WHERE bdl2.parent_ddo_code = bdl.ddo_cd                  AND bdl2.parent_ddo_code != bdl2.parent_branch_ddo_code            )            THEN 'TRUE'            ELSE 'FALSE'        END AS HAS_BRANCH FROM BEAMS_DDO_LIST bdl WHERE bdl.DDO_CD = :ouid")
					.setParameter("ouid", ouId).getSingleResult();
			return "TRUE".equalsIgnoreCase(String.valueOf(result));
		} catch (NoResultException nre) {
			logger.warn("No AUGMS_OU record found for ouid={}, defaulting isParent=false", ouId);
			return false;
		}
	}

	public void uploadExcelBeams(MultipartFile file) throws Exception {

		Workbook workbook = WorkbookFactory.create(file.getInputStream());

		Sheet sheet = workbook.getSheetAt(0);

		List<BeamsBudgetAllocationMaster> list = new ArrayList<>();

		for (int i = 1; i <= sheet.getLastRowNum(); i++) {

			Row row = sheet.getRow(i);

			if (row == null)
				continue;

			BeamsBudgetAllocationMaster entity = new BeamsBudgetAllocationMaster();

			entity.setFinyear(getString(row.getCell(0)));
			entity.setSectionCode(getString(row.getCell(1)));
			entity.setGrantNo(getString(row.getCell(2)));
			entity.setMajorhdCode(getString(row.getCell(3)));
			entity.setSubmajorhdCode(getString(row.getCell(4)));
			entity.setMinorhdCode(getString(row.getCell(5)));
			entity.setSubhdCode(getString(row.getCell(6)));
			entity.setDetailhdCode(getString(row.getCell(7)));
			entity.setBudgetCat(getString(row.getCell(8)));
			entity.setDdoCode(getString(row.getCell(9)));
			entity.setGroupId(getString(row.getCell(10)));
			entity.setBudgetType(getString(row.getCell(11)));
			entity.setObjCode(getString(row.getCell(12)));
			entity.setSubobjCode(getString(row.getCell(13)));

			entity.setSubSubobjCode(
					getString(row.getCell(14)).trim().isEmpty() ? "000000" : getString(row.getCell(14)));

			entity.setAllottedId(getString(row.getCell(15)));

			entity.setBudgetI(getBigDecimal(row.getCell(16)));
			entity.setRemarkI(getString(row.getCell(17)));

			entity.setBudgetA(getBigDecimal(row.getCell(18)));
			entity.setRemarkA(getString(row.getCell(19)));

			entity.setBudgetF(getBigDecimal(row.getCell(20)));
			entity.setRemarkF(getString(row.getCell(21)));

			entity.setFlagA(getBoolean(row.getCell(22)));
			entity.setFlagF(getBoolean(row.getCell(23)));

			list.add(entity);
		}

		beamsRepo.saveAll(list);

		workbook.close();
	}

	private String getString(Cell cell) {

		if (cell == null) {
			return "";
		}

		DataFormatter formatter = new DataFormatter();
		return formatter.formatCellValue(cell).trim();
	}

	private BigDecimal getBigDecimal(Cell cell) {

		if (cell == null) {
			return null;
		}

		switch (cell.getCellType()) {

		case NUMERIC:
			return BigDecimal.valueOf(cell.getNumericCellValue());

		case STRING:
			String raw = cell.getStringCellValue();
			if (raw == null || raw.trim().isEmpty()) {
				return null;
			}
			try {
				return new BigDecimal(raw.trim());
			} catch (NumberFormatException e) {
				logger.warn("Could not parse '{}' as BigDecimal at cell {}", raw, cell.getAddress());
				return null;
			}

		case FORMULA:
			// Evaluate formula cells rather than reading raw value
			try {
				return BigDecimal.valueOf(cell.getNumericCellValue());
			} catch (IllegalStateException e) {
				String formulaResult = cell.getStringCellValue();
				try {
					return new BigDecimal(formulaResult.trim());
				} catch (NumberFormatException nfe) {
					return null;
				}
			}

		case BLANK:
			return null;

		default:
			logger.warn("Unexpected cell type {} at {} — returning null", cell.getCellType(), cell.getAddress());
			return null;
		}
	}

	private Boolean getBoolean(Cell cell) {

		if (cell == null) {
			return null;
		}

		CellType cellType = cell.getCellType();

		// Formula cells: check the *evaluated* type
		if (cellType == CellType.FORMULA) {
			cellType = cell.getCachedFormulaResultType();
		}

		switch (cellType) {

		case BOOLEAN:
			return cell.getBooleanCellValue();

		case NUMERIC:
			double numVal = cell.getNumericCellValue();
			return numVal != 0;

		case STRING:
			String strVal = cell.getStringCellValue();
			if (strVal == null || strVal.isBlank()) {
				return null;
			}
			strVal = strVal.trim();
			if (strVal.equalsIgnoreCase("TRUE") || strVal.equals("1")) {
				return true;
			}
			if (strVal.equalsIgnoreCase("FALSE") || strVal.equals("0")) {
				return false;
			}
			// Unrecognized string value — log and treat as null rather than crash
			logger.warn("Unrecognized boolean string value: '{}'", strVal);
			return null;

		case BLANK:
		default:
			return null;
		}
	}

	public void uploadEmployeeExcel3300(MultipartFile file) {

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

					String firstName = "";
					if (employeeName != null && !employeeName.trim().isEmpty()) {
						firstName = employeeName.trim().split("\\s+")[0];
					}

					LocalDate joiningDate = LocalDate.of(2000, 1, 1);

					LocalDate dob = null;

					if (dobCell != null) {

						if (dobCell.getCellType() == CellType.NUMERIC && DateUtil.isCellDateFormatted(dobCell)) {

							dob = dobCell.getDateCellValue().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

						} else {

							dob = parseDob(getCellValue3(dobCell));
						}
					}
					designationName = designationName.replace('\u00A0', ' ').replaceAll("\\s+", " ").trim();

					System.out.println("Office Name = " + officeName);
					System.out.println("Employee Name = " + employeeName);
					System.out.println("Designation = " + designationName);

					AugumentOU ou = augmentOuRepository.findByOuName(officeName)
							.orElseThrow(() -> new RuntimeException("OU Not Found : " + officeName));

					String ouId = ou.getOuId();

					System.out.println("OU ID = " + ouId);

					String designationId = augmsDesignationRepository.findDesignationIdByName(designationName);

					String uniqueWfoId = "NEWSERVICEBOOK"
							+ new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

					String uniqueNjId = "NEWJOINING" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
					String password = employeeName.replaceAll(" ", "") + "@123";

					System.out.println("DesignationId = " + designationId);

					if (designationId == null) {

						throw new RuntimeException("Designation Not Found : " + designationName);
					}

					Long salutationId = "MALE".equalsIgnoreCase(gender) ? 1L : 3L;

					System.out.println("SalutationId = " + salutationId);

					Long seq = employeeRepository.getNextEmployeeSequence();

					String employeeId = String.valueOf(seq);

					System.out.println("EmployeeId = " + employeeId);

					EmployeeBio employee = new EmployeeBio();

					employee.setEmployeeId(employeeId);

					employee.setEmpCode(officeAssignedCode);

					employee.setEmployeeName(employeeName);

					employee.setFirstNameEn(firstName);

					employee.setEmailId(email);

					employee.setOuId(ouId);

					employee.setCreatedBy("ADMIN");

					employee.setCreatedOn(new Date());

					employee.setIsActive("Y");

					employee.setSysObject("N");

					employee.setStateId("SAVED");

					employee.setEmployeeTypeId(1L);

					employee.setEmployeeStatusId(1L);

					employee.setSalutationId(salutationId);

					employee.setSexId("MALE".equalsIgnoreCase(gender) ? 1L : 2L);

					if (dob != null) {

						employee.setDob(java.sql.Date.valueOf(dob));

						employee.setRetirementDate(java.sql.Date.valueOf(dob.plusYears(60)));
					}

					employee.setEhrmsCode(ehrmsCode);

					employee.setOfficeCode(officeAssignedCode);

					System.out.println("Before Employee Save");

					employeeRepository.saveAndFlush(employee);

					System.out.println("After Employee Save");

					System.out.println("Migration Successful : " + employeeName);

					Long historyId = employeeServiceHistoryRepository.getNextServiceHistorySequence();

					EmployeeServiceHistory history = new EmployeeServiceHistory();

					history.setId(historyId);

					history.setEmployeeId(employeeId);

					history.setNewDesignationId(designationId);

					history.setToOrgUnitId(ouId);

//                    if (joiningDate != null) {
//
					history.setJoiningDate(java.sql.Date.valueOf(joiningDate));
//                    }

					employeeServiceHistoryRepository.save(history);

					// =========================================
					// SAVE AUGTX_WFO
					// =========================================

					AugtxWfo wfo = new AugtxWfo();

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

					HRMSSBOOK sbook = new HRMSSBOOK();

					sbook.setWfoid(uniqueWfoId);

					sbook.setEmployeeId(employeeId);

					sbook.setNewJoiningId(uniqueNjId);

					sbook.setJustification("DATA MIGRATION");

					hrmssbookRepository.save(sbook);

					// =========================================
					// SAVE NJOIN
					// =========================================

					HRMSNJOIN njoin = new HRMSNJOIN();

					njoin.setWfoId(uniqueNjId);

					hrmsnjoinRepository.save(njoin);

					// =========================================
					// SAVE AUGMS_USER
					// =========================================

					AugumentUser user = new AugumentUser();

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

					System.out.println("Employee Migrated Successfully : " + employeeName);

				} catch (Exception ex) {

					System.err.println("FAILED ROW : " + (i + 1));

					ex.printStackTrace();

					Throwable root = ex;

					while (root.getCause() != null) {
						root = root.getCause();
					}

					System.err.println("ROOT CAUSE : " + root.getMessage());

					throw ex;
				}
			}

		} catch (Exception e) {

			e.printStackTrace();

			throw new RuntimeException("Error while processing excel", e);

		}

	}

	private LocalDate parseDob(String dobString) {

		if (dobString == null || dobString.trim().isEmpty()) {
			return null;
		}

		dobString = dobString.trim();

		try {
			return LocalDate.parse(dobString, DateTimeFormatter.ofPattern("dd-MM-yyyy"));
		} catch (Exception ignored) {
		}

		try {
			return LocalDate.parse(dobString, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
		} catch (Exception ignored) {
		}

		try {
			return LocalDate.parse(dobString, DateTimeFormatter.ofPattern("dd/MM/yy"));
		} catch (Exception ignored) {
		}

		try {
			return LocalDateTime.parse(dobString, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")).toLocalDate();
		} catch (Exception ignored) {
		}

		throw new RuntimeException("Unsupported DOB Format : " + dobString);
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

				return new SimpleDateFormat("dd-MM-yyyy").format(cell.getDateCellValue());
			}

			return String.valueOf((long) cell.getNumericCellValue());

		case BOOLEAN:
			return String.valueOf(cell.getBooleanCellValue());

		default:
			return "";
		}
	}

	@Transactional
	public void updateDobFromExcel(MultipartFile file) {

		try (Workbook workbook = WorkbookFactory.create(file.getInputStream())) {

			Sheet sheet = workbook.getSheetAt(0);

			for (int i = 1; i <= sheet.getLastRowNum(); i++) {

				try {

					Row row = sheet.getRow(i);

					if (row == null) {
						continue;
					}

					System.out.println("=================================");
					System.out.println("Processing Row : " + (i + 1));
					System.out.println("=================================");

					String officeCode = getCellValue3(row.getCell(3));

					String ehrmsCode = getCellValue3(row.getCell(4));

					String emailId = getCellValue3(row.getCell(7));
					String gender = getCellValue3(row.getCell(6));
					Cell dobCell = row.getCell(9); // Date of Birth1 column

					LocalDate dob = null;
					Long salutationId = null;

					if ("Male".equalsIgnoreCase(gender)) {

						salutationId = 1L; // Mr

					} else if ("Female".equalsIgnoreCase(gender)) {

						salutationId = 3L; // Ms/Mrs

					}

					if (dobCell != null) {

						if (dobCell.getCellType() == CellType.NUMERIC && DateUtil.isCellDateFormatted(dobCell)) {

							dob = dobCell.getDateCellValue().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

						} else {

							String dobString = getCellValue3(dobCell);

							if (dobString != null && !dobString.trim().isEmpty()) {

								dob = LocalDate.parse(dobString.trim(), DateTimeFormatter.ofPattern("dd-MM-yyyy"));
							}
						}
					}

					if (dob == null) {

						System.out.println("DOB not found. Skipping row.");

						continue;
					}

					LocalDate retirementDate = dob.plusYears(60);

					System.out.println("Office Code : " + officeCode);

					System.out.println("EHRMS Code : " + ehrmsCode);

					System.out.println("Email : " + emailId);

					System.out.println("DOB : " + dob);

					System.out.println("Retirement Date : " + retirementDate);

					int updatedCount = 0;

					if (officeCode != null && !officeCode.trim().isEmpty()) {

						updatedCount = employeeRepository.updateByOfficeCode(officeCode.trim(), emailId, salutationId,
								java.sql.Date.valueOf(dob), java.sql.Date.valueOf(retirementDate));

						System.out.println("Updated using OFFICE_CODE : " + officeCode);

					} else if (ehrmsCode != null && !ehrmsCode.trim().isEmpty()) {

						updatedCount = employeeRepository.updateByEhrmsCode(ehrmsCode.trim(), emailId, salutationId,
								java.sql.Date.valueOf(dob), java.sql.Date.valueOf(retirementDate));

						System.out.println("Updated using EHRMS_CODE : " + ehrmsCode);

					} else {

						System.out.println("Both OFFICE_CODE and EHRMS_CODE are blank.");

						continue;
					}

					System.out.println("Rows Updated : " + updatedCount);

				} catch (Exception ex) {

					System.err.println("FAILED ROW : " + (i + 1));

					ex.printStackTrace();
				}
			}

		} catch (Exception e) {

			throw new RuntimeException("Error while processing excel", e);
		}
	}

	public void uploadEmployeeDataExcel3300(MultipartFile file) {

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
					String gender = getCellValue3(row.getCell(6));
					String email = getCellValue3(row.getCell(7));

//    		        LocalDate dob = LocalDate.parse(
//    		                dobString.trim(),
//    		                DateTimeFormatter.ofPattern("dd-MM-yyyy"));
					Cell dobCell = row.getCell(8);
					DataFormatter formatter = new DataFormatter();

					String dobString = formatter.formatCellValue(row.getCell(8));

					System.out.println("DOB Raw Value = [" + dobString + "]");

					LocalDate dob = parseDob1(dobString);

					System.out.println("DOB Raw Value = [" + new DataFormatter().formatCellValue(row.getCell(8)) + "]");

					String firstName = "";
					if (employeeName != null && !employeeName.trim().isEmpty()) {
						firstName = employeeName.trim().split("\\s+")[0];
					}

					LocalDate joiningDate = LocalDate.of(2000, 1, 1);

					designationName = designationName.replace('\u00A0', ' ').replaceAll("\\s+", " ").trim();

					System.out.println("Office Name = " + officeName);
					System.out.println("Employee Name = " + employeeName);
					System.out.println("Designation = " + designationName);
					System.out.println("Designation from Excel = [" + designationName + "]");

					System.out.println("DOB String = [" + dobString + "]");

					System.out.println("DOB Parsed = " + dob);

					AugumentOU ou = augmentOuRepository.findByOuName(officeName)
							.orElseThrow(() -> new RuntimeException("OU Not Found : " + officeName));

					String ouId = ou.getOuId();

					System.out.println("OU ID = " + ouId);

					String designationId = augmsDesignationRepository.findDesignationIdByName(designationName);
					System.out.println("DesignationId = " + designationId);

					System.out.println("DOB String = " + dobString);
					System.out.println("DOB Parsed = " + dob);

					System.out.println("DesignationId = " + designationId);

					if (designationId == null) {

						throw new RuntimeException("Designation Not Found : " + designationName);
					}

					Long salutationId = "MALE".equalsIgnoreCase(gender) ? 1L : 3L;

					System.out.println("SalutationId = " + salutationId);

					Long seq = employeeRepository.getNextEmployeeSequence();

					String employeeId = String.valueOf(seq);

					System.out.println("EmployeeId = " + employeeId);

					EmployeeBio employee = new EmployeeBio();

					employee.setEmployeeId(employeeId);

					employee.setEmpCode(officeAssignedCode);

					employee.setEmployeeName(employeeName);

					employee.setFirstNameEn(firstName);

					employee.setEmailId(email);

					employee.setOuId(ouId);

					employee.setCreatedBy("ADMIN");

					employee.setCreatedOn(new Date());

					employee.setIsActive("Y");

					employee.setSysObject("N");

					employee.setStateId("SAVED");

					employee.setEmployeeTypeId(1L);

					employee.setEmployeeStatusId(1L);

					employee.setSalutationId(salutationId);

					employee.setSexId("MALE".equalsIgnoreCase(gender) ? 1L : 2L);

					if (dob != null) {

						employee.setDob(java.sql.Date.valueOf(dob));

						employee.setRetirementDate(java.sql.Date.valueOf(dob.plusYears(60)));
					} else {

						employee.setDob(null);
						employee.setRetirementDate(null);

						System.out.println("Saving employee without DOB : " + employeeName);
					}

					employee.setEhrmsCode(ehrmsCode);

					employee.setOfficeCode(officeAssignedCode);

					employee.setDesignationId(designationId);
					System.out.println("Before Employee Save");

					employeeRepository.saveAndFlush(employee);

					System.out.println("After Employee Save");

					System.out.println("Migration Successful : " + employeeName);

				} catch (Exception e) {

					throw new RuntimeException("Error while processing excel", e);

				}

			}

		} catch (Exception e) {

			throw new RuntimeException("Error while processing excel", e);

		}
	}

	private LocalDate parseDob1(String dobString) {

		if (dobString == null || dobString.trim().isEmpty()) {
			return null;
		}

		dobString = dobString.trim();

		String[] patterns = { "dd-MM-yyyy", "dd/MM/yyyy", "dd.MM.yyyy", "yyyy-MM-dd", "yyyy-MM-dd HH:mm:ss" };

		for (String pattern : patterns) {
			try {
				return LocalDate.parse(dobString, DateTimeFormatter.ofPattern(pattern));
			} catch (Exception ignored) {
			}
		}

		System.err.println("Invalid DOB Found : " + dobString);

		return null;
	}

	@Autowired
	private TlIfmsExpenditureBillDtlRepository tlIfmsExpenditureBillDtlRepository;

	@Autowired
	private TtIfmsExpenditureBillDetailsRepository ttIfmsExpenditureBillDetailsRepository;

	@Autowired
	private BeamsExpBookingRepository beamsExpBookingRepository;

	@Transactional
	public void uploadExcelBeamsExpenditure(MultipartFile file) {

		IOUtils.setByteArrayMaxOverride(500_000_000);
		ZipSecureFile.setMinInflateRatio(0.001);

		try (Workbook workbook = WorkbookFactory.create(file.getInputStream())) {

			Sheet sheet = workbook.getSheetAt(0);

			List<BeamsExpBooking> batch = new ArrayList<>(1000);

			boolean header = true;

			for (Row row : sheet) {

				if (header) {
					header = false;
					continue;
				}

				try {

					BeamsExpBooking booking = new BeamsExpBooking();

					booking.setFinyear(getStringValue(row.getCell(0)));
					booking.setGrantNo(getStringValue(row.getCell(1)));
					booking.setMajorhdCode(getStringValue(row.getCell(2)));
					booking.setSubmajorhdCode(getStringValue(row.getCell(3)));
					booking.setMinorhdCode(getStringValue(row.getCell(4)));
					booking.setSubhdCode(getStringValue(row.getCell(5)));
					booking.setDetailhdCode(getStringValue(row.getCell(6))); // NEW — was missing

					booking.setDdoCode(getStringValue(row.getCell(7)));
					booking.setGroupId(getStringValue(row.getCell(8)));

					booking.setObjCode(getStringValue(row.getCell(9)));
					booking.setSubobjCode(getStringValue(row.getCell(10)));
					booking.setSubSubobjCode(getStringValue(row.getCell(11)));

					booking.setBillDate(getDateValue(row.getCell(12)));
					booking.setBillNo(getStringValue(row.getCell(13)));
					booking.setBillDetails(getStringValue(row.getCell(14)));

					booking.setExpI(getBigDecimalValue(row.getCell(15)));
					booking.setRemarkI(getStringValue(row.getCell(16)));

					booking.setExpA(getBigDecimalValue(row.getCell(17)));
					booking.setRemarkA(getStringValue(row.getCell(18)));

					booking.setExpF(getBigDecimalValue(row.getCell(19)));
					booking.setRemarkF(getStringValue(row.getCell(20)));

					booking.setFlagA(getBooleanValue(row.getCell(21)));
					booking.setFlagF(getBooleanValue(row.getCell(22)));

					booking.setExpCreatedId(getIntegerValue(row.getCell(23)));

					booking.setFinalDate(getDateValue(row.getCell(24)));
					booking.setUpdateDate(getDateValue(row.getCell(25)));

					booking.setUpdateBy(getStringValue(row.getCell(26)));
					booking.setAcHead(getStringValue(row.getCell(27)));
					booking.setBudgetCat(getStringValue(row.getCell(28)));
					booking.setParentDdoCode(getStringValue(row.getCell(29)));
					booking.setBookingtype(getStringValue(row.getCell(30)));

					booking.setChkDate(getDateValue(row.getCell(31)));
					booking.setChkNumber(getStringValue(row.getCell(32)));
					booking.setBeneficial(getStringValue(row.getCell(33)));

					batch.add(booking);

					if (batch.size() == 1000) {

						beamsExpBookingRepository.saveAll(batch);
						beamsExpBookingRepository.flush();

						batch.clear();
					}

				} catch (Exception ex) {

					logger.error("Error processing row {} : {}", row.getRowNum() + 1, ex.getMessage(), ex);
				}
			}

			if (!batch.isEmpty()) {

				beamsExpBookingRepository.saveAll(batch);
				beamsExpBookingRepository.flush();

				batch.clear();
			}

		} catch (Exception e) {

			logger.error("Excel upload failed", e);

			throw new RuntimeException("Error while uploading Excel file", e);
		}
	}

	private String getStringValue(Cell cell) {

		if (cell == null)
			return null;

		DataFormatter formatter = new DataFormatter();
		return formatter.formatCellValue(cell).trim();
	}

	private Integer getIntegerValue(Cell cell) {

		if (cell == null)
			return null;

		if (cell.getCellType() == CellType.NUMERIC)
			return (int) cell.getNumericCellValue();

		return Integer.parseInt(getStringValue(cell));
	}

	private BigDecimal getBigDecimalValue(Cell cell) {

		if (cell == null) {
			return null;
		}

		String value = getString(cell);

		if (value == null || value.trim().isEmpty()) {
			return null;
		}

		try {

			// Remove comma and currency symbols if present
			value = value.replace(",", "").replace("₹", "").trim();

			return new BigDecimal(value);

		} catch (NumberFormatException e) {

			logger.warn("Invalid decimal value found in Excel: {}", value);

			return null;
		}
	}

	private Boolean getBooleanValue(Cell cell) {

		if (cell == null)
			return null;

		if (cell.getCellType() == CellType.BOOLEAN)
			return cell.getBooleanCellValue();

		String value = getStringValue(cell);

		return value.equalsIgnoreCase("true") || value.equals("1") || value.equalsIgnoreCase("Y");
	}

	private Date getDateValue(Cell cell) {

		if (cell == null)
			return null;

		if (cell.getCellType() == CellType.NUMERIC && DateUtil.isCellDateFormatted(cell))
			return cell.getDateCellValue();

		return null;
	}

	private static final Logger logger = LoggerFactory.getLogger(EmployeeProfileService.class);

	public void migrateBeamsData() {

		logger.info("==============================================");
		logger.info("BEAMS TO IFMS MIGRATION STARTED");
		logger.info("==============================================");

		List<BeamsExpBooking> bookings = beamsExpBookingRepository.findAll();

		logger.info("Total Records Found : {}", bookings.size());

		List<TtIfmsExpenditureBillDetails> ttList = new ArrayList<>();
		List<TlIfmsExpenditureBillDtl> tlList = new ArrayList<>();

		int count = 0;

		for (BeamsExpBooking booking : bookings) {

			count++;

			try {

				logger.info("Processing Record : {}/{} | Booking Id : {} | Bill No : {}", count, bookings.size(),
						booking.getId(), booking.getBillNo());

				String wfoId = generateWfoId(booking.getBookingtype());

				FinancialYearIFMS fin = financialYearRepo.findByYear(booking.getFinyear());

				// ----------------------TT TABLE-----------------------

				TtIfmsExpenditureBillDetails tt = new TtIfmsExpenditureBillDetails();

				tt.setWfoid(wfoId);

				if (fin != null && fin.getFinId() != null) {
					tt.setFinId(String.valueOf(fin.getFinId()));
				} else {
					logger.warn("Financial Year not found for Year : {}", booking.getFinyear());
				}

				tt.setGrantNo(booking.getGrantNo());
				tt.setMajorhdCode(booking.getMajorhdCode());
				tt.setSubmajorhdCode(booking.getSubmajorhdCode());
				tt.setMinorhdCode(booking.getMinorhdCode());
				tt.setSubhdCode(booking.getSubhdCode());
				tt.setDetailHead(booking.getDetailhdCode());
				tt.setBudgetCategory(booking.getBudgetCat());
				tt.setDdoName(booking.getParentDdoCode());
				tt.setBillNumber(booking.getBillNo());
				tt.setBillDate(formatDate(booking.getBillDate()));
				tt.setBillType(booking.getBookingtype());
				tt.setOfficeId(booking.getParentDdoCode());
				tt.setCreatedOn(new Date());

				ttList.add(tt);

				// ----------------------TL TABLE-----------------------

				TlIfmsExpenditureBillDtl tl = new TlIfmsExpenditureBillDtl();

				tl.setExpenditureId(booking.getId());
				tl.setWfoid(wfoId);

				tl.setObjCode(booking.getObjCode());
				tl.setSubObjCode(booking.getSubobjCode());
				tl.setSubSubobjCode(booking.getSubSubobjCode());

				tl.setBillNumber(booking.getBillNo());
				tl.setBillDate(formatDate(booking.getBillDate()));
				tl.setBillType(booking.getBookingtype());

				if (fin != null && fin.getFinId() != null) {
					tl.setFinId(String.valueOf(fin.getFinId()));
				} else {
					logger.warn("Financial Year not found for Year : {}", booking.getFinyear());
				}

				tl.setGrantNo(booking.getGrantNo());
				tl.setMajorhdCode(booking.getMajorhdCode());
				tl.setSubmajorhdCode(booking.getSubmajorhdCode());
				tl.setMinorhdCode(booking.getMinorhdCode());
				tl.setSubhdCode(booking.getSubhdCode());
				tl.setDetailHead(booking.getDetailhdCode());
				tl.setDdoName(booking.getDdoCode());
				tl.setOfficeId(booking.getParentDdoCode());
				tl.setBudgetCategory(booking.getBudgetCat());
				tl.setRemarks(booking.getRemarkF());

				if (booking.getExpF() != null) {
					tl.setBillAmountEsi(booking.getExpF());
					tl.setBillAmount(booking.getExpF().toString());
					tl.setExpenditureAmount(booking.getExpF().toString());
					tl.setTotalAmount(booking.getExpF().toString());
					tl.setTotalEsiBillAmount(booking.getExpF().toString());
				}

				tl.setFinalRemarks(booking.getRemarkF());

				tlList.add(tl);

				// Log every 100 records
				if (count % 100 == 0) {
					logger.info("Processed {} records out of {}", count, bookings.size());
				}

			} catch (Exception e) {

				logger.error("Error while processing Booking Id : {} | Bill No : {}", booking.getId(),
						booking.getBillNo(), e);
			}
		}

		logger.info("Saving TT Table Records : {}", ttList.size());
		ttIfmsExpenditureBillDetailsRepository.saveAll(ttList);

		logger.info("Saving TL Table Records : {}", tlList.size());
		tlIfmsExpenditureBillDtlRepository.saveAll(tlList);

		logger.info("==============================================");
		logger.info("MIGRATION COMPLETED SUCCESSFULLY");
		logger.info("Total Records Processed : {}", count);
		logger.info("TT Records Saved : {}", ttList.size());
		logger.info("TL Records Saved : {}", tlList.size());
		logger.info("==============================================");
	}

	private String generateWfoId(String bookingType) {

		String id = new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date())
				+ ThreadLocalRandom.current().nextInt(100, 999);

		if ("B".equalsIgnoreCase(bookingType)) {
			return "EXPENDITUREBILL" + id;
		}

		return "EXPENDITURECHALLAN" + id;
	}

	private String formatDate(Date date) {

		if (date == null) {
			return null;
		}

		return new SimpleDateFormat("dd/MM/yyyy").format(date);
	}

	@Autowired
	private TLIfmsBudgetEstimationDtlRepository tlIfmsBudgetEstimationDtlRepository;

	@Autowired
	private TTIfmsBudgetEstimationRepository ttIfmsBudgetEstimationRepository;

	@Autowired
	private BeamsBeDemandRepository beamsBeDemandRepository;

	public void uploadExcelBeamsBeDemand(MultipartFile file) {

		try (Workbook workbook = WorkbookFactory.create(file.getInputStream())) {
			Sheet sheet = workbook.getSheetAt(0);

			List<BeamsBeDemand> list = new ArrayList<>();

			// Skip header row
			for (int i = 1; i <= sheet.getLastRowNum(); i++) {

				Row row = sheet.getRow(i);

				if (row == null) {
					continue;
				}

				BeamsBeDemand demand = new BeamsBeDemand();

				demand.setFinyear(getString(row.getCell(0)));
				demand.setGrantNo(getString(row.getCell(1)));
				demand.setMajorhdCode(getString(row.getCell(2)));
				demand.setSubmajorhdCode(getString(row.getCell(3)));
				demand.setMinorhdCode(getString(row.getCell(4)));
				demand.setSubhdCode(getString(row.getCell(5)));
				demand.setDdoCode(getString(row.getCell(6)));
				demand.setGroupId(getString(row.getCell(7)));
				demand.setObjCode(getString(row.getCell(8)));
				demand.setSubobjCode(getString(row.getCell(9)));
				demand.setSubSubobjCode(getString(row.getCell(10)));

				demand.setExpYr3(getBigDecimal(row.getCell(11)));
				demand.setExpYr2(getBigDecimal(row.getCell(12)));
				demand.setExpYr1(getBigDecimal(row.getCell(13)));
				demand.setBeCurrentYr(getBigDecimal(row.getCell(14)));
				demand.setExpPrevYr7month(getBigDecimal(row.getCell(15)));
				demand.setExpCurrentYr5month(getBigDecimal(row.getCell(16)));
				demand.setExpCurrentYrRemainMonth(getBigDecimal(row.getCell(17)));

				demand.setFlagA(getBoolean(row.getCell(18)));
				demand.setFlagF(getBoolean(row.getCell(19)));

				demand.setFinalDate(getDate(row.getCell(20)));
				demand.setUpdateDate(getDate(row.getCell(21)));

				demand.setUpdateBy(getString(row.getCell(22)));
				demand.setAcHead(getString(row.getCell(23)));
				demand.setBudgetCat(getString(row.getCell(24)));
				demand.setDemandId((int) row.getCell(25).getNumericCellValue());

				demand.setReDdo(getBigDecimal(row.getCell(26)));
				demand.setBeNextyrDdo(getBigDecimal(row.getCell(27)));

				list.add(demand);
			}

			beamsBeDemandRepository.saveAll(list);
		} catch (Exception e) {
			throw new RuntimeException("Error while uploading Excel file.", e);
		}
	}

	private LocalDateTime getDate(Cell cell) {

		if (cell == null) {
			return null;
		}

		if (cell.getCellType() == CellType.NUMERIC && DateUtil.isCellDateFormatted(cell)) {

			Date date = cell.getDateCellValue();

			return date.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
		}

		return null;
	}

	// migrate Beams Demand Data
	public void migrateBeamsDemand() {

		List<BeamsBeDemand> demands = beamsBeDemandRepository.findAll();

		int runningNo = getRunningNumber();

		for (BeamsBeDemand beam : demands) {

			// ---------------MASTER-----------------------

			String wfoid = generateWfoId2();

			TTIfmsBudgetEstimation master = new TTIfmsBudgetEstimation();

			master.setWfoid(wfoid);

			master.setEstimationRefNo(generateReferenceNo(beam.getDdoCode(), beam.getFinyear(), runningNo++));

			FinancialYearIFMS fin = financialYearRepo.findByYear(beam.getFinyear());

			master.setGrantNo(beam.getGrantNo());
			master.setMajorHeadCode(beam.getMajorhdCode());
			master.setSubMajorHeadCode(beam.getSubmajorhdCode());
			master.setMinorCode(beam.getMinorhdCode());
			master.setSubHeadId(beam.getSubhdCode());
			master.setGroupId(beam.getGroupId());
			master.setSubmittedOn(new Date());
			master.setEstimationType("BP");
			master.setFieldOfficeId(beam.getDdoCode());
			if (fin != null && fin.getFinId() != null) {
				master.setFinId(fin.getFinId());
			} else {
				logger.warn("Financial Year not found for Year : {}", beam.getFinyear());
			}
			master.setCatId(beam.getBudgetCat());
			master.setGroupId(beam.getGroupId());
			master.setSubmittedOn(new Date());
			master.setConsolidatedRefNo(generateConsolidatedReferenceNo(beam.getDdoCode(), beam.getFinyear()));
			ttIfmsBudgetEstimationRepository.save(master);

			// ----------------DETAIL----------------------

			TLIfmsBudgetEstimationDtl detail = new TLIfmsBudgetEstimationDtl();

			detail.setBgtdId(beam.getId());

			detail.setBudgetEstimation(master);

			detail.setObjCode(beam.getObjCode());
			detail.setSubObjCode(beam.getSubobjCode());
			detail.setSubSubObjCode(beam.getSubSubobjCode());
			detail.setBudgetType("BP");

			detail.setBeProjAmt(beam.getBeCurrentYr() == null ? null : beam.getBeCurrentYr().toPlainString());

			detail.setProvRemCurrYrRe(beam.getExpCurrentYrRemainMonth() == null ? null
					: beam.getExpCurrentYrRemainMonth().toPlainString());

			detail.setProvRemCurrYr5MonRe(
					beam.getExpCurrentYr5month() == null ? null : beam.getExpCurrentYr5month().toPlainString());

			detail.setReAmtYear(beam.getReDdo() == null ? null : beam.getReDdo().toPlainString());

			detail.setSubmittedOn(new Date());

			detail.setFieldOfficeId(beam.getDdoCode());

			tlIfmsBudgetEstimationDtlRepository.save(detail);
		}

	}

	private String generateConsolidatedReferenceNo(String ddoCode, String finYear) {

		String lastRef = ttIfmsBudgetEstimationRepository.getLastConsolidatedReferenceNo();

		int nextNumber = 1;

		if (lastRef != null && !lastRef.isBlank()) {

			// Example: BP/CONS/262203/2026-2027/8312
			String[] parts = lastRef.split("/");

			if (parts.length == 5) {
				nextNumber = Integer.parseInt(parts[4]) + 1;
			}
		}

		return "BP/CONS/" + ddoCode + "/" + finYear + "/" + String.format("%04d", nextNumber);
	}

	private String generateWfoId2() {

		return "BGTESTIMATE" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS"));
	}

	private String generateReferenceNo(String ddoCode, String finYear, int runningNo) {

		return "BP/" + ddoCode + "/" + finYear + "/" + String.format("%04d", runningNo);
	}

	private int getRunningNumber() {
		return 8306;
	}

	private Long getNextDtlId() {

		return ((Number) entityManager
				.createNativeQuery("select nvl(max(BGTD_ID),0)+1 from DEV_EGOV.TL_IFMS_BUDGET_ESTIMATION_DTL")
				.getSingleResult()).longValue();
	}

	@Autowired
	private AugtxWfoActivityLogRepository activityLogRepository;

	@Autowired
	private AugtxWfoSecurityRepository augtxWfoSecurityRepository;

	@Autowired
	private AugtxWfoRepository augtxWfoRepository;

	@Transactional
	public void migrateWorkflow() {

		List<TTIfmsBudgetEstimation> estimations = ttIfmsBudgetEstimationRepository.findAll();

		logger.info("Total records found : {}", estimations.size());

		int count = 0;

		for (TTIfmsBudgetEstimation estimation : estimations) {

			try {

				count++;
				String wfoId = estimation.getWfoid();
				Date now = new Date();

				logger.info("Processing record {} of {}. WFOID : {}", count, estimations.size(), wfoId);

				AugtxWfo wfo = new AugtxWfo();

				wfo.setWfoId(wfoId);
				wfo.setGroupId("GSIGROUP");
				wfo.setProcessId("BUDGETESTIMATION");
				wfo.setProcessVersion(1);
				wfo.setBoDefnId("BUDGETESTIMATIONBO");
				wfo.setBoVersion(1);
				wfo.setStateId("COMPLETED");
				wfo.setStateName("Completed");
				wfo.setActivityStatus("UNCLAIMED");
				wfo.setActivityId("SAVE");
				wfo.setActivityName("Save");
				wfo.setCreatedBy("ADMIN");
				wfo.setIsClosed("Y");
				wfo.setLastTouchedBy("ADMIN");
				wfo.setLastActivityPerformedBy("ADMIN");
				wfo.setCreationTime(now);
				wfo.setEndOfLifeTime(now);
				wfo.setUpdateTime(now);
				augtxWfoRepository.save(wfo);

				AugtxWfoActivityLog activityLog = new AugtxWfoActivityLog();

				activityLog.setWfoId(wfoId);
				activityLog.setActivitySequence(11);
				activityLog.setProcessId("BUDGETESTIMATION");
				activityLog.setProcessVersion(1);
				activityLog.setStateId("PENDINGWITHBUDGETAPPROVERL5");
				activityLog.setStateName("Pending with ACN");
				activityLog.setActivityId("SAVE");
				activityLog.setActivityName("Save");
				activityLog.setOutcomeId("END");
				activityLog.setOutcomeName("End");
				activityLog.setActivityOwner("ADMIN");
				activityLog.setNextStateId("COMPLETED");
				activityLog.setSamplingDone("N");
				activityLog.setActivityStartTime(now);
				activityLog.setActivityEndTime(now);

				activityLogRepository.save(activityLog);

				AugtxWfoSecurity security = new AugtxWfoSecurity();

				security.setWfoId(wfoId);
				security.setOuId(estimation.getBranchOfficeId());
				security.setUserId("completed");

				augtxWfoSecurityRepository.save(security);

				logger.info("Successfully migrated WFOID : {}", wfoId);

			} catch (Exception e) {

				logger.error("Failed to migrate WFOID : {}", estimation.getWfoid(), e);

			}
		}

		logger.info("Migration completed. Total records processed : {}", count);
	}

	// migrate wfo data for EXPENDITURE

	@Transactional
	public void migrateExpenditureWorkflow() {

		List<TtIfmsExpenditureBillDetails> records = ttIfmsExpenditureBillDetailsRepository.findAll();

		logger.info("Total records found : {}", records.size());

		int count = 0;

		for (TtIfmsExpenditureBillDetails bill : records) {

			try {

				count++;

				String wfoId = bill.getWfoid();
				Date now = new Date();

				logger.info("Processing WFOID : {}", wfoId);

				String processId;
				String boDefnId;
				int activitySequence;

				if (wfoId.startsWith("EXPENDITURECHALLAN")) {

					processId = "EXPENDITURECHALLAN";
					boDefnId = "EXPENDITURECHALLANBO";
					activitySequence = 4;

				} else if (wfoId.startsWith("EXPENDITUREBILL")) {

					processId = "EXPENDITUREBILL";
					boDefnId = "ESIBILLBO";
					activitySequence = 3;

				} else {

					logger.warn("Unknown WFOID type: {}", wfoId);
					continue;
				}

				// AUGTX_WFO
				AugtxWfo wfo = new AugtxWfo();

				wfo.setWfoId(wfoId);
				wfo.setGroupId("GSIGROUP");
				wfo.setProcessId(processId);
				wfo.setProcessVersion(1);
				wfo.setBoDefnId(boDefnId);
				wfo.setBoVersion(1);

				wfo.setStateId("APPROVED");
				wfo.setStateName("Approved");

				wfo.setActivityStatus("UNCLAIMED");
				wfo.setActivityId("APPROVE");
				wfo.setActivityName("Approve");

				wfo.setCreatedBy("ADMIN");
				wfo.setIsClosed("Y");

				wfo.setLastTouchedBy("ADMIN");
				wfo.setLastActivityPerformedBy("ADMIN");

				wfo.setCreationTime(bill.getCreatedOn());
				// wfo.setEndOfLifeTime(now);
				wfo.setUpdateTime(now);

				augtxWfoRepository.save(wfo);

				// AUGTX_WFOACTIVITYLOG
				AugtxWfoActivityLog log = new AugtxWfoActivityLog();

				log.setWfoId(wfoId);
				log.setActivitySequence(activitySequence);

				log.setProcessId(processId);
				log.setProcessVersion(1);

				log.setStateId("APPROVAL_DDO");
				log.setStateName("Pending with DDO");

				log.setActivityId("APPROVE");
				log.setActivityName("Approve");

				log.setOutcomeId("APPROVED");
				log.setOutcomeName("Approved");

				log.setActivityOwner("ADMIN");

				log.setNextStateId("APPROVED");

				log.setSamplingDone("N");

				log.setActivityStartTime(bill.getCreatedOn());
				// log.setActivityEndTime(now);

				activityLogRepository.save(log);

				// AUGTX_WFOSECURITY
				AugtxWfoSecurity security = new AugtxWfoSecurity();

				security.setWfoId(wfoId);
				security.setOuId(bill.getDdoName());
				security.setUserId("APPROVED");

				augtxWfoSecurityRepository.save(security);

				logger.info("Successfully migrated : {}", wfoId);

			} catch (Exception e) {

				logger.error("Error while migrating WFOID : {}", bill.getWfoid(), e);
			}
		}

		logger.info("Migration completed. Total processed : {}", count);
	}

	@Transactional
	public void migrateBudgetAllocationWorkflow() {

		List<IFMSBudgetAllocation> records = budgetRepo.findByAlloOuIdParentIsNull();

		logger.info("Total records found : {}", records.size());

		int count = 0;

		for (IFMSBudgetAllocation allocation : records) {

			try {

				count++;

				String wfoId = allocation.getWfoId();

				logger.info("Processing WFOID : {}", wfoId);

				// ---------------- AUGTX_WFO ----------------

				AugtxWfo wfo = new AugtxWfo();

				wfo.setWfoId(wfoId);
				wfo.setGroupId("GSIGROUP");
				wfo.setProcessId("FUNDALLOCATION");
				wfo.setProcessVersion(1);
				wfo.setBoDefnId("FUNDALLOCATIONBO");
				wfo.setBoVersion(1);

				wfo.setStateId("PENDINGWITHBUDGETAPPROVERL1");
				wfo.setStateName("Pending with DDO For Consolidation");

				wfo.setActivityStatus("UNCLAIMED");
				wfo.setActivityId("FORWARD");
				wfo.setActivityName("Forward");

				wfo.setCreatedBy("ADMIN"); // replace if createdBy exists
				wfo.setIsClosed("N");

				wfo.setLastActivityPerformedBy("ADMIN");

				wfo.setCreationTime(new Date());
				wfo.setUpdateTime(new Date());

				augtxWfoRepository.save(wfo);

				// ---------------- AUGTX_WFOACTIVITYLOG ----------------

				AugtxWfoActivityLog log = new AugtxWfoActivityLog();

				log.setWfoId(wfoId);
				log.setActivitySequence(3);

				log.setProcessId("FUNDALLOCATION");
				log.setProcessVersion(1);

				log.setStateId("PENDINGWITHBUDGETAPPROVERL5");
				log.setStateName("Pending with ACN");

				log.setActivityId("FORWARD");
				log.setActivityName("Forward");

				log.setOutcomeId("FORWARD");
				log.setOutcomeName("Forward");

				log.setActivityOwner("ADMIN");

				log.setNextStateId("PENDINGWITHBUDGETAPPROVERL1");

				log.setSamplingDone("N");

				log.setActivityStartTime(new Date());
				log.setActivityEndTime(new Date());

				activityLogRepository.save(log);

				// ---------------- AUGTX_WFOSECURITY ----------------

				AugtxWfoSecurity security = new AugtxWfoSecurity();

				security.setWfoId(wfoId);
				security.setOuId("206332"); // verify this field
				security.setUserId("COMPLETED");

				augtxWfoSecurityRepository.save(security);

				logger.info("Successfully migrated : {}", wfoId);

			} catch (Exception e) {

				logger.error("Error while migrating WFOID : {}", allocation.getWfoId(), e);
			}
		}

		logger.info("Migration completed. Total processed : {}", count);
	}

	@Transactional
	public void migrateBudgetAllocationWorkflow1() {

		List<IFMSBudgetAllocation> records = budgetRepo.findByAlloOuIdParentIsNull();

		logger.info("Total records found : {}", records.size());

		int count = 0;

		for (IFMSBudgetAllocation allocation : records) {

			try {

				count++;

				String wfoId = allocation.getWfoId();
				Date now = new Date();

				logger.info("Processing WFOID : {}", wfoId);

				// ---------------- AUGTX_WFO ----------------

				AugtxWfo wfo = new AugtxWfo();

				wfo.setWfoId(wfoId);
				wfo.setGroupId("GSIGROUP");
				wfo.setProcessId("FUNDALLOCATION");
				wfo.setProcessVersion(1);
				wfo.setBoDefnId("FUNDALLOCATIONBO");
				wfo.setBoVersion(1);

				wfo.setStateId("COMPLETED");
				wfo.setStateName("Completed");

				wfo.setActivityStatus("UNCLAIMED");
				wfo.setActivityId("ALLOCATE");
				wfo.setActivityName("Allocate");

				wfo.setCreatedBy("ADMIN");
				wfo.setIsClosed("Y");

				wfo.setLastActivityPerformedBy("ADMIN");

				wfo.setCreationTime(now);
				wfo.setEndOfLifeTime(now);
				wfo.setUpdateTime(now);

				augtxWfoRepository.save(wfo);

				// ---------------- AUGTX_WFOACTIVITYLOG ----------------

				AugtxWfoActivityLog log = new AugtxWfoActivityLog();

				log.setWfoId(wfoId);
				log.setActivitySequence(1);

				log.setProcessId("FUNDALLOCATION");
				log.setProcessVersion(1);

				log.setStateId("PENDINGWITHALLOCATIONDDO");
				log.setStateName("Pending With Allocation DDO");

				log.setActivityId("FORWARD");
				log.setActivityName("Forward");

				log.setOutcomeId("FORWARD");
				log.setOutcomeName("Forward");

				log.setActivityOwner("ADMIN");

				log.setNextStateId("COMPLETED");

				log.setSamplingDone("N");

				log.setActivityStartTime(now);
				log.setActivityEndTime(now);

				activityLogRepository.save(log);

				// ---------------- AUGTX_WFOSECURITY ----------------

				AugtxWfoSecurity security = new AugtxWfoSecurity();

				security.setWfoId(wfoId);

				// Parent Office Id after allocation approval
				security.setOuId(allocation.getAlloOuIdParent());

				security.setUserId("COMPLETED");

				augtxWfoSecurityRepository.save(security);

				logger.info("Successfully migrated : {}", wfoId);

			} catch (Exception e) {

				logger.error("Error while migrating WFOID : {}", allocation.getWfoId(), e);
			}
		}

		logger.info("Migration completed. Total processed : {}", count);
	}

	@Autowired
	BeamsBranchBudgetAllocationRepository beamsBranchBudgetAllocationRepository;

	@Transactional
	public void saveBranchBudgetAllocationFromExcel(MultipartFile file) throws IOException {

		List<BeamsBranchBudgetAllocation> allocations = new ArrayList<>();

		try (Workbook workbook = WorkbookFactory.create(file.getInputStream())) {

			Sheet sheet = workbook.getSheetAt(0);

			// Skip header row
			for (int i = 1; i <= sheet.getLastRowNum(); i++) {

				Row row = sheet.getRow(i);

				if (row == null) {
					continue;
				}

				BeamsBranchBudgetAllocation allocation = new BeamsBranchBudgetAllocation();

				allocation.setFinyear(getStringValue(row.getCell(0)));
				allocation.setSectionCode(getStringValue(row.getCell(1)));
				allocation.setGrantNo(getStringValue(row.getCell(2)));
				allocation.setMajorhdCode(getStringValue(row.getCell(3)));
				allocation.setSubmajorhdCode(getStringValue(row.getCell(4)));
				allocation.setMinorhdCode(getStringValue(row.getCell(5)));
				allocation.setSubhdCode(getStringValue(row.getCell(6)));
				allocation.setDetailhdCode(getStringValue(row.getCell(7)));
				allocation.setBudgetCat(getStringValue(row.getCell(8)));
				allocation.setDdoCode(getStringValue(row.getCell(9)));
				allocation.setGroupId(getStringValue(row.getCell(10)));
				allocation.setBudgetType(getStringValue(row.getCell(11)));
				allocation.setObjCode(getStringValue(row.getCell(12)));
				allocation.setSubobjCode(getStringValue(row.getCell(13)));
				allocation.setSubSubobjCode(getStringValue(row.getCell(14)));

				String budget = getStringValue(row.getCell(15));
				if (budget != null && !budget.isBlank()) {
					allocation.setBudget(new BigDecimal(budget));
				}

				allocation.setRemark(getStringValue(row.getCell(16)));

				String updatedDate = getStringValue(row.getCell(17));
				if (updatedDate != null && !updatedDate.isBlank()) {
					allocation.setUpdatedDate(row.getCell(17).getDateCellValue());
				}

				allocation.setUpdatedBy(getStringValue(row.getCell(18)));
				allocation.setParentDdoCode(getStringValue(row.getCell(19)));
				allocation.setAllottedId(getStringValue(row.getCell(20)));

				allocations.add(allocation);
			}

		} catch (Exception e) {

			logger.error("Error while migrating WFOID : {}");
		}

		beamsBranchBudgetAllocationRepository.saveAll(allocations);
	}

	@Transactional
	public void migrateBranchBudgetData() {

		List<BeamsBranchBudgetAllocation> beamsData = beamsBranchBudgetAllocationRepository.findAll();

		logger.info("Total Records : {}", beamsData.size());

		for (BeamsBranchBudgetAllocation beam : beamsData) {

			try {

				String wfoId = generateWfoId();
				String financialYear = beam.getFinyear();

				IFMSBudgetAllocation budget = new IFMSBudgetAllocation();

				budget.setWfoId(wfoId);

				budget.setAlloMinorHdCode(beam.getMinorhdCode());
				budget.setAlloDetailHead(beam.getDetailhdCode());
				budget.setAlloSubMajorHdCode(beam.getSubmajorhdCode());
				budget.setAlloMajorHdCode(beam.getMajorhdCode());
				budget.setAlloSubHdCode(beam.getSubhdCode());
				budget.setAlloGrantNo(beam.getGrantNo());

				budget.setAlloCatCode(beam.getBudgetCat());

				budget.setBudgetAllocType(beam.getBudgetType());

				budget.setAlloDdoName(beam.getDdoCode());

				budget.setAlloGroupCode(beam.getGroupId());

				budget.setAlloOuRegnId(beam.getDdoCode());

				budget.setAlloOuIdParent(beam.getParentDdoCode());

				budget.setIsBranch("Yes");

				budget.setAllocReqCount(1L);

				budget.setAlloApproveRefCode(beam.getAllottedId());

				budget.setAlloRequestType("Branch");

				FinancialYearIFMS fin = financialYearRepo.findByYear(financialYear);

				if (fin != null) {
					budget.setAlloFinId(fin.getFinId());
				}

				budget.setAlloReferenceNo(generateReferenceNo(financialYear));

				budgetRepo.save(budget);

				IFMSAllocationDetail detail = new IFMSAllocationDetail();

				detail.setWfoId(wfoId);

				detail.setAlloObjCode(beam.getObjCode());

				detail.setAlloSubObjCode(beam.getSubobjCode());

				detail.setAlloSubSubObjCode(beam.getSubSubobjCode());

				if (beam.getBudget() != null) {
					detail.setAlloBudAlloc(beam.getBudget().toPlainString());
				}

				detailRepo.save(detail);

				logger.info("Migrated : {}", wfoId);

			} catch (Exception ex) {

				logger.error("Failed Record : {}", beam.getAllottedId(), ex);
			}
		}

		logger.info("Branch Budget Migration Completed");
	}

	@Transactional
	public void migrateBranchBudgetData1() {

		List<BeamsBranchBudgetAllocation> beamsData = beamsBranchBudgetAllocationRepository.findAll();

		logger.info("Total Records : {}", beamsData.size());

		// ---------- Build lookup map of existing TT (parent/field) entries ----------
		Set<String> parentDdoCodes = beamsData.stream().map(BeamsBranchBudgetAllocation::getParentDdoCode)
				.filter(Objects::nonNull).collect(Collectors.toSet());

		List<IFMSBudgetAllocation> candidateParentRows = budgetRepo.findByAlloDdoNameIn(parentDdoCodes);

		logger.info("parentDdoCodes requested: {}", parentDdoCodes);
		logger.info("Candidate TT rows found: {}", candidateParentRows.size());
		if (!candidateParentRows.isEmpty()) {
			IFMSBudgetAllocation sample = candidateParentRows.get(0);
			logger.info(
					"Sample candidate row -> parent={} detailHead={} grantNo={} major={} minor={} sub={} submajor={} cat={} group={}",
					sample.getAlloOuIdParent(), sample.getAlloDetailHead(), sample.getAlloGrantNo(),
					sample.getAlloMajorHdCode(), sample.getAlloMinorHdCode(), sample.getAlloSubHdCode(),
					sample.getAlloSubMajorHdCode(), sample.getAlloCatCode(), sample.getAlloGroupCode());
		}
		
		

		Map<AllocationMatchKey, String> fieldWfoIdLookup = new HashMap<>();

		for (IFMSBudgetAllocation row : candidateParentRows) {
			AllocationMatchKey key = new AllocationMatchKey(row.getAlloDdoName(), row.getAlloDetailHead(),
					row.getAlloGrantNo(), row.getAlloMajorHdCode(), row.getAlloMinorHdCode(), row.getAlloSubHdCode(),
					row.getAlloSubMajorHdCode(), row.getAlloCatCode(), row.getAlloGroupCode());

			if (fieldWfoIdLookup.putIfAbsent(key, row.getWfoId()) != null) {
				logger.warn("Duplicate match key found for parent={} — keeping first WFOID, ignoring WFOID={}",
						row.getAlloOuIdParent(), row.getWfoId());
			}
		}

		logger.info("Built lookup map with {} candidate parent/field entries", fieldWfoIdLookup.size());

		// ---------- Group branch records by AllottedId, sorted ----------
		Map<String, List<BeamsBranchBudgetAllocation>> groupedByAllotted = beamsData.stream()
				.sorted(Comparator.comparing(BeamsBranchBudgetAllocation::getAllottedId,
						Comparator.nullsLast(Comparator.naturalOrder())))
				.collect(Collectors.groupingBy(BeamsBranchBudgetAllocation::getAllottedId, LinkedHashMap::new, // preserves
																												// sorted
																												// order
																												// while
																												// iterating
																												// groups
						Collectors.toList()));

		logger.info("Total Allocation Groups (by AllottedId) : {}", groupedByAllotted.size());

		int totalGroups = groupedByAllotted.size();
		int processedGroups = 0;
		int matched = 0;
		int unmatched = 0;
		int successGroups = 0;
		int failedGroups = 0;
		int totalDetailRecords = 0;

		for (Map.Entry<String, List<BeamsBranchBudgetAllocation>> entry : groupedByAllotted.entrySet()) {

			String allottedId = entry.getKey();
			List<BeamsBranchBudgetAllocation> group = entry.getValue();

			processedGroups++;

			if (processedGroups % 100 == 0 || processedGroups == totalGroups) {
				logger.info("Processing Group {}/{} (AllottedId={})", processedGroups, totalGroups, allottedId);
			}

			try {

				// First record in the (sorted) group supplies the shared TT header fields
				BeamsBranchBudgetAllocation headerBeam = group.get(0);
				String wfoId = generateWfoId();
				String financialYear = headerBeam.getFinyear();

				// ---------------- ONE entry in TT (header) ----------------
				IFMSBudgetAllocation budget = new IFMSBudgetAllocation();

				budget.setWfoId(wfoId);

				budget.setAlloMinorHdCode(headerBeam.getMinorhdCode());
				budget.setAlloDetailHead(headerBeam.getDetailhdCode());
				budget.setAlloSubMajorHdCode(headerBeam.getSubmajorhdCode());
				budget.setAlloMajorHdCode(headerBeam.getMajorhdCode());
				budget.setAlloSubHdCode(headerBeam.getSubhdCode());
				budget.setAlloGrantNo(headerBeam.getGrantNo());
				budget.setAlloCatCode(headerBeam.getBudgetCat());
				budget.setBudgetAllocType(headerBeam.getBudgetType());
				budget.setAlloDdoName(headerBeam.getDdoCode());
				budget.setAlloGroupCode(headerBeam.getGroupId());
				budget.setAlloOuRegnId(headerBeam.getDdoCode());
				budget.setAlloOuIdParent(headerBeam.getParentDdoCode());
				budget.setIsBranch("Yes");
				budget.setAllocReqCount((long) group.size());
				budget.setAlloApproveRefCode(allottedId);
				budget.setAlloRequestType("Branch");
				budget.setAllottedId(headerBeam.getAllottedId());      

				FinancialYearIFMS fin = financialYearRepo.findByYear(financialYear);
				if (fin != null) {
					budget.setAlloFinId(fin.getFinId());
				}

				budget.setAlloReferenceNo(generateReferenceNo(financialYear));

				// ---------------- Resolve FIELD_WFOID via composite key match ----------------
				AllocationMatchKey lookupKey = new AllocationMatchKey(headerBeam.getParentDdoCode(),
						headerBeam.getDetailhdCode(), headerBeam.getGrantNo(), headerBeam.getMajorhdCode(),
						headerBeam.getMinorhdCode(), headerBeam.getSubhdCode(), headerBeam.getSubmajorhdCode(),
						headerBeam.getBudgetCat(), headerBeam.getGroupId());
			

				String fieldWfoId = fieldWfoIdLookup.get(lookupKey);

				if (fieldWfoId != null) {
					budget.setFieldWfoId(fieldWfoId);
					matched++;
				} else {
					unmatched++;
					logger.warn(
							"No matching field WFOID found for AllottedId={} | ParentDdo={} | DetailHead={} | GrantNo={}",
							allottedId, headerBeam.getParentDdoCode(), headerBeam.getDetailhdCode(),
							headerBeam.getGrantNo());
				}

				budgetRepo.save(budget);

				// ---------------- ALL group records go into TL (details), same WFOID
				// ----------------
				for (BeamsBranchBudgetAllocation beam : group) {

					IFMSAllocationDetail detail = new IFMSAllocationDetail();

					detail.setWfoId(wfoId);
					detail.setAlloObjCode(beam.getObjCode());
					detail.setAlloSubObjCode(beam.getSubobjCode());
					detail.setAlloSubSubObjCode(beam.getSubSubobjCode());

					if (beam.getBudget() != null) {
						detail.setAlloBudAlloc(beam.getBudget().toPlainString());
					}

					detailRepo.save(detail);
					totalDetailRecords++;
				}

				successGroups++;
				logger.info("Migrated Group : AllottedId={} | WFOID={} | Records={}", allottedId, wfoId, group.size());

			} catch (Exception ex) {

				failedGroups++;
				logger.error("Failed Group : AllottedId={}", allottedId, ex);
			}
		}

		logger.info("Branch Budget Migration Completed");
		logger.info("Total Groups     : {}", totalGroups);
		logger.info("Success Groups   : {}", successGroups);
		logger.info("Failed Groups    : {}", failedGroups);
		logger.info("Matched WFOIDs   : {}", matched);
		logger.info("Unmatched WFOIDs : {}", unmatched);
		logger.info("Total TL Records : {}", totalDetailRecords);
	}
	
	@Transactional
	public void migrateBranchBudgetData126272526() {

		List<BeamsBranchBudgetAllocation> beamsData = beamsBranchBudgetAllocationRepository.findAll();

		logger.info("Total Records : {}", beamsData.size());

		// ---------- Build lookup map of existing TT (parent/field) entries ----------
		Set<String> parentDdoCodes = beamsData.stream().map(BeamsBranchBudgetAllocation::getParentDdoCode)
				.filter(Objects::nonNull).collect(Collectors.toSet());

		List<IFMSBudgetAllocation> candidateParentRows = budgetRepo.findByAlloDdoNameIn(parentDdoCodes);

		logger.info("parentDdoCodes requested: {}", parentDdoCodes);
		logger.info("Candidate TT rows found: {}", candidateParentRows.size());
		if (!candidateParentRows.isEmpty()) {
			IFMSBudgetAllocation sample = candidateParentRows.get(0);
			logger.info(
					"Sample candidate row -> parent={} detailHead={} grantNo={} major={} minor={} sub={} submajor={} cat={} group={}",
					sample.getAlloOuIdParent(), sample.getAlloDetailHead(), sample.getAlloGrantNo(),
					sample.getAlloMajorHdCode(), sample.getAlloMinorHdCode(), sample.getAlloSubHdCode(),
					sample.getAlloSubMajorHdCode(), sample.getAlloCatCode(), sample.getAlloGroupCode());
		}

		Map<AllocationMatchKey2627, String> fieldWfoIdLookup = new HashMap<>();

		for (IFMSBudgetAllocation row : candidateParentRows) {
			AllocationMatchKey2627 key = new AllocationMatchKey2627(row.getAlloDdoName(), row.getAlloDetailHead(),
					row.getAlloGrantNo(), row.getAlloMajorHdCode(), row.getAlloMinorHdCode(), row.getAlloSubHdCode(),
					row.getAlloSubMajorHdCode(), row.getAlloCatCode());

			if (fieldWfoIdLookup.putIfAbsent(key, row.getWfoId()) != null) {
				logger.warn("Duplicate match key found for parent={} — keeping first WFOID, ignoring WFOID={}",
						row.getAlloOuIdParent(), row.getWfoId());
			}
		}

		logger.info("Built lookup map with {} candidate parent/field entries", fieldWfoIdLookup.size());

		// ---------- Group branch records by AllottedId, sorted ----------
		Map<String, List<BeamsBranchBudgetAllocation>> groupedByAllotted = beamsData.stream()
				.sorted(Comparator.comparing(BeamsBranchBudgetAllocation::getAllottedId,
						Comparator.nullsLast(Comparator.naturalOrder())))
				.collect(Collectors.groupingBy(BeamsBranchBudgetAllocation::getAllottedId, LinkedHashMap::new, // preserves
																												// sorted
																												// order
																												// while
																												// iterating
																												// groups
						Collectors.toList()));

		logger.info("Total Allocation Groups (by AllottedId) : {}", groupedByAllotted.size());

		int totalGroups = groupedByAllotted.size();
		int processedGroups = 0;
		int matched = 0;
		int unmatched = 0;
		int successGroups = 0;
		int failedGroups = 0;
		int totalDetailRecords = 0;

		for (Map.Entry<String, List<BeamsBranchBudgetAllocation>> entry : groupedByAllotted.entrySet()) {

			String allottedId = entry.getKey();
			List<BeamsBranchBudgetAllocation> group = entry.getValue();

			processedGroups++;

			if (processedGroups % 100 == 0 || processedGroups == totalGroups) {
				logger.info("Processing Group {}/{} (AllottedId={})", processedGroups, totalGroups, allottedId);
			}

			try {

				// First record in the (sorted) group supplies the shared TT header fields
				BeamsBranchBudgetAllocation headerBeam = group.get(0);
				String wfoId = generateWfoId();
				String financialYear = headerBeam.getFinyear();

				// ---------------- ONE entry in TT (header) ----------------
				IFMSBudgetAllocation budget = new IFMSBudgetAllocation();

				budget.setWfoId(wfoId);

				budget.setAlloMinorHdCode(headerBeam.getMinorhdCode());
				budget.setAlloDetailHead(headerBeam.getDetailhdCode());
				budget.setAlloSubMajorHdCode(headerBeam.getSubmajorhdCode());
				budget.setAlloMajorHdCode(headerBeam.getMajorhdCode());
				budget.setAlloSubHdCode(headerBeam.getSubhdCode());
				budget.setAlloGrantNo(headerBeam.getGrantNo());
				budget.setAlloCatCode(headerBeam.getBudgetCat());
				budget.setBudgetAllocType(headerBeam.getBudgetType());
				budget.setAlloDdoName(headerBeam.getDdoCode());
				budget.setAlloGroupCode(headerBeam.getGroupId());
				budget.setAlloOuRegnId(headerBeam.getDdoCode());
				budget.setAlloOuIdParent(headerBeam.getParentDdoCode());
				budget.setIsBranch("Yes");
				budget.setAllocReqCount((long) group.size());
				budget.setAlloApproveRefCode(allottedId);
				budget.setAlloRequestType("Branch");

				FinancialYearIFMS fin = financialYearRepo.findByYear(financialYear);
				if (fin != null) {
					budget.setAlloFinId(fin.getFinId());
				}

				budget.setAlloReferenceNo(generateReferenceNo(financialYear));

				// ---------------- Resolve FIELD_WFOID via composite key match ----------------
				AllocationMatchKey2627 lookupKey = new AllocationMatchKey2627(headerBeam.getParentDdoCode(),
						headerBeam.getDetailhdCode(), headerBeam.getGrantNo(), headerBeam.getMajorhdCode(),
						headerBeam.getMinorhdCode(), headerBeam.getSubhdCode(), headerBeam.getSubmajorhdCode(),
						headerBeam.getBudgetCat());
			

				String fieldWfoId = fieldWfoIdLookup.get(lookupKey);

				if (fieldWfoId != null) {
					budget.setFieldWfoId(fieldWfoId);
					matched++;
				} else {
					unmatched++;
					logger.warn(
							"No matching field WFOID found for AllottedId={} | ParentDdo={} | DetailHead={} | GrantNo={}",
							allottedId, headerBeam.getParentDdoCode(), headerBeam.getDetailhdCode(),
							headerBeam.getGrantNo());
				}

				budgetRepo.save(budget);

				// ---------------- ALL group records go into TL (details), same WFOID
				// ----------------
				for (BeamsBranchBudgetAllocation beam : group) {

					IFMSAllocationDetail detail = new IFMSAllocationDetail();

					detail.setWfoId(wfoId);
					detail.setAlloObjCode(beam.getObjCode());
					detail.setAlloSubObjCode(beam.getSubobjCode());
					detail.setAlloSubSubObjCode(beam.getSubSubobjCode());

					if (beam.getBudget() != null) {
						detail.setAlloBudAlloc(beam.getBudget().toPlainString());
					}

					detailRepo.save(detail);
					totalDetailRecords++;
				}

				successGroups++;
				logger.info("Migrated Group : AllottedId={} | WFOID={} | Records={}", allottedId, wfoId, group.size());

			} catch (Exception ex) {

				failedGroups++;
				logger.error("Failed Group : AllottedId={}", allottedId, ex);
			}
		}

		logger.info("Branch Budget Migration Completed");
		logger.info("Total Groups     : {}", totalGroups);
		logger.info("Success Groups   : {}", successGroups);
		logger.info("Failed Groups    : {}", failedGroups);
		logger.info("Matched WFOIDs   : {}", matched);
		logger.info("Unmatched WFOIDs : {}", unmatched);
		logger.info("Total TL Records : {}", totalDetailRecords);
	}


	//
	@Autowired
	private BeamsSanctionsRepository beamsSanctionsRepository;

	@Transactional
	public void uploadExcelBeamsSanctions(MultipartFile file) {

		IOUtils.setByteArrayMaxOverride(500_000_000);
		ZipSecureFile.setMinInflateRatio(0.001);

		int total = 0;
		int success = 0;
		int error = 0;

		List<BeamsSanctions> batch = new ArrayList<>(BATCH_SIZE);

		try (Workbook workbook = WorkbookFactory.create(file.getInputStream())) {

			Sheet sheet = workbook.getSheetAt(0);

			boolean header = true;

			for (Row row : sheet) {

				if (header) {
					header = false;
					continue;
				}

				total++;

				// --- Parse the row. Failures here are per-row and skip only this row. ---
				BeamsSanctions sanction;
				try {
					sanction = new BeamsSanctions();

					sanction.setSanctionNo(getString1(row.getCell(0)));
					sanction.setSanctionDate(getDate1(row.getCell(1)));
					sanction.setSanctionAmount(getBigDecimal1(row.getCell(2)));
					sanction.setCreatedBy(getString1(row.getCell(3)));
					sanction.setPaymentMode(getInteger(row.getCell(4)));
					sanction.setSanctionType(getInteger(row.getCell(5)));
					sanction.setIfdNumber(getString1(row.getCell(6)));
					sanction.setIfdDate(getDate1(row.getCell(7)));
					sanction.setBillStatus(getString1(row.getCell(8)));
					sanction.setPfmsUniqCode(getString1(row.getCell(9)));
					sanction.setBemsEXPID(getInteger(row.getCell(10)));
					sanction.setSanctionDDOCode(getString1(row.getCell(11)));
					sanction.setFinYear(getString1(row.getCell(12)));
					sanction.setBillNo(getString1(row.getCell(13)));
					sanction.setBillDate(getDate1(row.getCell(14)));
					sanction.setSancUniqueIdentifier(getString1(row.getCell(15)));
					sanction.setErrorDesc(getString1(row.getCell(16)));
					sanction.setPfmsBillNumber(getString1(row.getCell(17)));
					sanction.setPfmsTokenNumber(getInteger(row.getCell(18)));
					sanction.setPfmsBillDate(getDate1(row.getCell(19)));
					sanction.setPfmsTokenDate(getDate1(row.getCell(20)));
					sanction.setPfmsVoucherNumber(getString1(row.getCell(21)));
					sanction.setPfmsVoucherDate(getDate1(row.getCell(22)));
					sanction.setBankTransactionID(getString1(row.getCell(23)));
					sanction.setChequeNumber(getString1(row.getCell(24)));
					sanction.setChequeDate(getDate1(row.getCell(25)));
					sanction.setGemsBill(getString1(row.getCell(26)));
					sanction.setSanctionAmountI(getBigDecimal1(row.getCell(27)));
					sanction.setSanctionAmountC(getBigDecimal1(row.getCell(28)));
					sanction.setUpdateDate(getDate1(row.getCell(29)));
					sanction.setUpdateBy(getString1(row.getCell(30)));
					sanction.setVbCategory(getString1(row.getCell(31)));
					sanction.setIdentifierCounter(getInteger(row.getCell(32)));
					sanction.setStatus(getString1(row.getCell(33)));
					sanction.setStatusDelete(getBoolean(row.getCell(34)));
					sanction.setBillType(getString1(row.getCell(35)));
					sanction.setNpbDate(getDate1(row.getCell(36)));
					sanction.setIsGemBill(getBoolean(row.getCell(37)));
					sanction.setGemBillRefNo(getString1(row.getCell(38)));

				} catch (Exception ex) {
					error++;
					logger.error("Error parsing Excel row {} : {}", row.getRowNum() + 1, ex.getMessage(), ex);
					continue; // skip this row only, keep processing the rest of the file
				}

				batch.add(sanction);

				if (batch.size() >= BATCH_SIZE) {
					success += flushBatch(batch);
				}
			}

			if (!batch.isEmpty()) {
				success += flushBatch(batch);
			}

			logger.info("===========================================");
			logger.info("Migration Completed");
			logger.info("Total Rows    : {}", total);
			logger.info("Success Count : {}", success);
			logger.info("Error Count   : {}", total - success);
			logger.info("===========================================");

		} catch (Exception e) {
			logger.error("Error while uploading sanctions Excel.", e);
			throw new RuntimeException("Error while uploading sanctions Excel.", e);
		}
	}

	/**
	 * Persists one batch. Returns the number of rows actually saved. A batch-level
	 * failure (e.g. constraint violation) is caught here so it doesn't get
	 * misreported as a single-row parsing error, and the batch is always cleared
	 * afterward so the size trigger can never get stuck.
	 */
	private int flushBatch(List<BeamsSanctions> batch) {
		int size = batch.size();
		try {
			beamsSanctionsRepository.saveAll(batch);
			beamsSanctionsRepository.flush();
			entityManager.clear();
			logger.info("Inserted {} records.", size);
			return size;
		} catch (Exception e) {
			logger.error("Batch save FAILED for {} records (first row BemsEXPID={}) : {}", size,
					batch.get(0).getBemsEXPID(), e.getMessage(), e);
			return 0;
		} finally {
			batch.clear();
		}
	}

	// ---------------------------------------------------------------------
	// Cell parsing helpers
	// ---------------------------------------------------------------------

	private static boolean isBlankOrNullLiteral(String s) {
		return s == null || s.trim().isEmpty() || s.trim().equalsIgnoreCase("null");
	}

	private String getString1(Cell cell) {
		if (cell == null)
			return null;

		String raw;
		switch (cell.getCellType()) {
		case STRING:
			raw = cell.getStringCellValue();
			break;
		case NUMERIC:
			if (DateUtil.isCellDateFormatted(cell)) {
				raw = cell.getLocalDateTimeCellValue().toString();
			} else {
				double d = cell.getNumericCellValue();
				raw = (d == Math.floor(d)) ? String.valueOf((long) d) : String.valueOf(d);
			}
			break;
		case BOOLEAN:
			raw = String.valueOf(cell.getBooleanCellValue());
			break;
		case FORMULA:
			raw = cell.getCellFormula();
			break;
		default:
			raw = null;
		}

		return isBlankOrNullLiteral(raw) ? null : raw.trim();
	}

	private Integer getInteger(Cell cell) {
		if (cell == null)
			return null;

		if (cell.getCellType() == CellType.NUMERIC) {
			return (int) cell.getNumericCellValue();
		}

		String value = getString(cell); // already null if blank or literal "NULL"
		if (value == null)
			return null;

		try {
			return Integer.parseInt(value.split("\\.")[0]);
		} catch (NumberFormatException e) {
			logger.warn("Non-numeric value '{}' at row {} col {} — treating as null", value, cell.getRowIndex() + 1,
					cell.getColumnIndex());
			return null;
		}
	}

	private BigDecimal getBigDecimal1(Cell cell) {
		if (cell == null)
			return null;

		if (cell.getCellType() == CellType.NUMERIC) {
			return BigDecimal.valueOf(cell.getNumericCellValue());
		}

		String value = getString(cell);
		if (value == null)
			return null;

		try {
			return new BigDecimal(value);
		} catch (NumberFormatException e) {
			logger.warn("Non-decimal value '{}' at row {} col {} — treating as null", value, cell.getRowIndex() + 1,
					cell.getColumnIndex());
			return null;
		}
	}

	private LocalDateTime getDate1(Cell cell) {
		if (cell == null)
			return null;

		if (cell.getCellType() == CellType.NUMERIC && DateUtil.isCellDateFormatted(cell)) {
			return cell.getLocalDateTimeCellValue();
		}

		String value = getString(cell);
		if (value == null)
			return null;

		// Add / adjust patterns here to match whatever date-as-text formats
		// actually appear in your source files.
		try {
			return LocalDateTime.parse(value);
		} catch (Exception e) {
			logger.warn("Unparseable date value '{}' at row {} col {} — treating as null", value,
					cell.getRowIndex() + 1, cell.getColumnIndex());
			return null;
		}
	}

	private static final int BATCH_SIZE = 1000;

//    @Transactional
//    public void migrateNonPfmsExpenditureData() {
//    	
//    	
//
//        logger.info("==============================================");
//        logger.info("BEAMS TO IFMS NONPFMS MIGRATION STARTED");
//        logger.info("==============================================");
//
//        // OPTIONAL FILTER (recommended if needed)
//        List<BeamsExpBooking> records =
//                beamsExpBookingRepository.findUnmappedNonPfmsBookings();
//
//
//        logger.info("Total Records Found : {}", records.size());
//
//        List<TtIfmsExpenditureBillDetails> ttList = new ArrayList<>();
//        List<TlIfmsExpenditureBillDtl> tlList = new ArrayList<>();
//
//        int count = 0;
//        int sequence = 1;
//        for (BeamsExpBooking booking : records) {
//
//            try {
//
//                count++;
//
//                logger.info("Processing {}/{} | Booking Id : {} | Bill No : {}",
//                        count, records.size(),
//                        booking.getId(), booking.getBillNo());
//
//                // ================= NONPFMS WFO =================
//                String wfoId = generateNonPfmsWfoId(booking.getId());
//
//                FinancialYearIFMS fin =
//                        financialYearRepo.findByYear(booking.getFinyear());
//
//                // ================= TT TABLE =================
//                TtIfmsExpenditureBillDetails tt =
//                        new TtIfmsExpenditureBillDetails();
//
//                tt.setWfoid(wfoId);
//
//                if (fin != null && fin.getFinId() != null) {
//                    tt.setFinId(String.valueOf(fin.getFinId()));
//                }
//
//                tt.setGrantNo(booking.getGrantNo());
//                tt.setMajorhdCode(booking.getMajorhdCode());
//                tt.setSubmajorhdCode(booking.getSubmajorhdCode());
//                tt.setMinorhdCode(booking.getMinorhdCode());
//                tt.setSubhdCode(booking.getSubhdCode());
//                tt.setDetailHead(booking.getDetailhdCode());
//                tt.setBudgetCategory(booking.getBudgetCat());
//                tt.setDdoName(booking.getParentDdoCode());
//                tt.setBillNumber(booking.getBillNo());
//                tt.setBillDate(formatDate(booking.getBillDate()));
//                tt.setBillType("NONPFMS");
//                tt.setOfficeId(booking.getParentDdoCode());
//                tt.setCreatedOn(new Date());
//                tt.setExpenditureType(booking.getBookingtype());
//
//                // Generate EXP_APP_NO
//                String expAppNo = String.format(
//                        "EXP/BILL/NONPFMS/%s/%06d",
//                        booking.getFinyear(),
//                        sequence++);
//
//                tt.setExpAppNo(expAppNo);
//
//                ttList.add(tt);
//
//                // ================= TL TABLE =================
//                TlIfmsExpenditureBillDtl tl =
//                        new TlIfmsExpenditureBillDtl();
//
//                tl.setExpenditureId(booking.getId());
//                tl.setWfoid(wfoId);
//
//                tl.setObjCode(booking.getObjCode());
//                tl.setSubObjCode(booking.getSubobjCode());
//                tl.setSubSubobjCode(booking.getSubSubobjCode());
//
//                tl.setBillNumber(booking.getBillNo());
//                tl.setBillDate(formatDate(booking.getBillDate()));
//                tl.setBillType("NONPFMS");
//
//                if (fin != null && fin.getFinId() != null) {
//                    tl.setFinId(String.valueOf(fin.getFinId()));
//                }
//
//                tl.setGrantNo(booking.getGrantNo());
//                tl.setMajorhdCode(booking.getMajorhdCode());
//                tl.setSubmajorhdCode(booking.getSubmajorhdCode());
//                tl.setMinorhdCode(booking.getMinorhdCode());
//                tl.setSubhdCode(booking.getSubhdCode());
//                tl.setDetailHead(booking.getDetailhdCode());
//                tl.setDdoName(booking.getDdoCode());
//                tl.setOfficeId(booking.getParentDdoCode());
//                tl.setBudgetCategory(booking.getBudgetCat());
//                tl.setRemarks(booking.getRemarkF());
//                tl.setExpenditureType(booking.getBookingtype());
//                tl.setExpenseType(booking.getBookingtype());
//                String groupId = booking.getGroupId();
//                logger.info("Booking Id: {}, GroupId: {}", booking.getId(), booking.getGroupId());    
//                tl.setEmpgId(groupId);
//                if (booking.getExpF() != null) {
//                    tl.setBillAmount(booking.getExpF().toString());
//                }
//
//                tlList.add(tl);
//
//                // ================= LOGGING =================
//                if (count % 100 == 0) {
//                    logger.info("Processed {} records...", count);
//                }
//
//            } catch (Exception e) {
//
//                logger.error("Error in Booking Id : {}", booking.getId(), e);
//            }
//        }
//
//        // ================= SAVE IN BATCH =================
//        logger.info("Saving TT Records : {}", ttList.size());
//        ttIfmsExpenditureBillDetailsRepository.saveAll(ttList);
//
//        logger.info("Saving TL Records : {}", tlList.size());
//        tlIfmsExpenditureBillDtlRepository.saveAll(tlList);
//
//        logger.info("==============================================");
//        logger.info("NONPFMS MIGRATION COMPLETED");
//        logger.info("Total Processed : {}", count);
//        logger.info("==============================================");
//    }

	public void migrateNonPfmsExpenditureData() {

		logger.info("==============================================");
		logger.info("BEAMS TO IFMS NONPFMS MIGRATION STARTED");
		logger.info("==============================================");

		List<BeamsExpBooking> records = beamsExpBookingRepository.findUnmappedNonPfmsBookings();

		logger.info("Total Records Found : {}", records.size());

		// Cache Financial Years

		List<TtIfmsExpenditureBillDetails> ttList = new ArrayList<>(BATCH_SIZE);
		List<TlIfmsExpenditureBillDtl> tlList = new ArrayList<>(BATCH_SIZE);

		int count = 0;
		int sequence = 1;

		for (BeamsExpBooking booking : records) {

			try {

				count++;

				logger.info("Processing {}/{} | Booking Id : {} | Bill No : {}", count, records.size(), booking.getId(),
						booking.getBillNo());

				String wfoId = generateNonPfmsWfoId(booking.getId());

				FinancialYearIFMS fin = financialYearRepo.findByYear(booking.getFinyear());

				// ---------------- TT ----------------

				TtIfmsExpenditureBillDetails tt = new TtIfmsExpenditureBillDetails();

				tt.setWfoid(wfoId);

				if (fin != null && fin.getFinId() != null) {
					tt.setFinId(String.valueOf(fin.getFinId()));
				}

				tt.setGrantNo(booking.getGrantNo());
				tt.setMajorhdCode(booking.getMajorhdCode());
				tt.setSubmajorhdCode(booking.getSubmajorhdCode());
				tt.setMinorhdCode(booking.getMinorhdCode());
				tt.setSubhdCode(booking.getSubhdCode());
				tt.setDetailHead(booking.getDetailhdCode());
				tt.setBudgetCategory(booking.getBudgetCat());
				tt.setDdoName(booking.getDdoCode());
//                tt.setBillNumber(booking.getBillNo());
//                tt.setBillDate(formatDate(booking.getBillDate()));
				tt.setOfficeId(booking.getDdoCode());
				tt.setCreatedOn(booking.getBillDate());
				// tt.setExpenditureType(booking.getBookingtype());
				tt.setParentDdoCode(new BigDecimal(booking.getParentDdoCode().trim()));
				tt.setEmpgId(booking.getGroupId());

				String expAppNo = String.format("EXP/BILL/NONPFMS/%s/%06d", booking.getFinyear(), sequence++);

				tt.setExpAppNo(expAppNo);
				tt.setCreatedId(booking.getExpCreatedId());

				ttList.add(tt);

				// ---------------- TL ----------------

				TlIfmsExpenditureBillDtl tl = new TlIfmsExpenditureBillDtl();

				tl.setExpenditureId(booking.getId());
				tl.setWfoid(wfoId);

				tl.setObjCode(booking.getObjCode());
				tl.setSubObjCode(booking.getSubobjCode());
				tl.setSubSubobjCode(booking.getSubSubobjCode());

				tl.setBillNumber(booking.getBillNo());
				tl.setBillDate(formatDate(booking.getBillDate()));
				// tl.setBillType("NONPFMS");

				if (fin != null && fin.getFinId() != null) {
					tl.setFinId(String.valueOf(fin.getFinId()));
				}

				tl.setGrantNo(booking.getGrantNo());
				tl.setMajorhdCode(booking.getMajorhdCode());
				tl.setSubmajorhdCode(booking.getSubmajorhdCode());
				tl.setMinorhdCode(booking.getMinorhdCode());
				tl.setSubhdCode(booking.getSubhdCode());
				tl.setDetailHead(booking.getDetailhdCode());
				tl.setDdoName(booking.getDdoCode());
				tl.setOfficeId(booking.getParentDdoCode());
				tl.setBudgetCategory(booking.getBudgetCat());
				tl.setRemarks(booking.getRemarkF());
				// tl.setExpenditureType(booking.getBookingtype());
				tl.setExpenseType(booking.getBookingtype());

				tl.setEmpgId(booking.getGroupId());

				tl.setCreatedOn(booking.getBillDate());
				tl.setParentDdoCode(booking.getParentDdoCode());
				tl.setPfmsStatus("N");

				BigDecimal billAmount = booking.getExpF() != null ? booking.getExpF()
						: booking.getExpA() != null ? booking.getExpA() : booking.getExpI();

				if (billAmount != null) {
					// tl.setBillAmount(billAmount.toString());
					tl.setBillAmountEsi(billAmount);
				}

				tlList.add(tl);

				// Batch Save
				if (ttList.size() == BATCH_SIZE) {

					saveBatch(ttList, tlList);

					logger.info("Saved {} records", count);

					ttList.clear();
					tlList.clear();
				}

			} catch (Exception e) {

				logger.error("Error while processing Booking Id : {}", booking.getId(), e);
			}
		}

		if (!ttList.isEmpty()) {

			saveBatch(ttList, tlList);
		}

		logger.info("==============================================");
		logger.info("NONPFMS MIGRATION COMPLETED");
		logger.info("Total Processed : {}", count);
		logger.info("==============================================");
	}

	public void migrateNonPfmsExpenditureData1() {

		logger.info("==============================================");
		logger.info("BEAMS TO IFMS NONPFMS MIGRATION STARTED");
		logger.info("==============================================");

		// Same base filter as before (bookingtype IN ('B','R'), chk_date IS NULL,
		// and NOT EXISTS in pfmsEISdata_2425 / Beams_Sanctions_2425 /
		// pfms_gemsdata_2425_1).
		// No GROUP BY here — we fetch the flat, row-level list and group it below
		// in Java, which avoids re-querying the DB once per group.
		List<BeamsExpBooking> records = beamsExpBookingRepository.findUnmappedNonPfmsBookings();

		logger.info("Total Records Found : {}", records.size());

		// Group bookings by the 10-column key. LinkedHashMap preserves the
		// order groups are first encountered, so wfoid/expAppNo sequence
		// generation stays deterministic across runs on the same input.
		Map<NonPfmsGroupKey, List<BeamsExpBooking>> grouped = records.stream()
				.collect(Collectors.groupingBy(NonPfmsGroupKey::of, LinkedHashMap::new, Collectors.toList()));

		logger.info("Total Distinct Groups (TT rows) : {}", grouped.size());

		List<TtIfmsExpenditureBillDetails> ttList = new ArrayList<>(BATCH_SIZE);
		List<TlIfmsExpenditureBillDtl> tlList = new ArrayList<>(BATCH_SIZE);

		int groupCount = 0;
		int bookingCount = 0;
		int errorCount = 0;
		int sequence = 1;

		for (Map.Entry<NonPfmsGroupKey, List<BeamsExpBooking>> entry : grouped.entrySet()) {

			NonPfmsGroupKey key = entry.getKey();
			List<BeamsExpBooking> bookingsInGroup = entry.getValue();

			groupCount++;

			try {

				logger.info("Processing group {}/{} | Key : {} | Bookings in group : {}", groupCount, grouped.size(),
						key, bookingsInGroup.size());

				// One wfoid per GROUP, not per booking. Generated from the
				// first booking's id purely as a seed for uniqueness — swap
				// this for a sequence/UUID generator if you'd rather not tie
				// it to a specific booking id.
				BeamsExpBooking representative = bookingsInGroup.get(0);
				String wfoId = generateNonPfmsWfoId(representative.getId());

				FinancialYearIFMS fin = financialYearRepo.findByYear(key.finyear());

				// ---------------- TT (one per group) ----------------

				TtIfmsExpenditureBillDetails tt = new TtIfmsExpenditureBillDetails();

				tt.setWfoid(wfoId);

				if (fin != null && fin.getFinId() != null) {
					tt.setFinId(String.valueOf(fin.getFinId()));
				}

				tt.setGrantNo(key.grantNo());
				tt.setMajorhdCode(key.majorhdCode());
				tt.setSubmajorhdCode(key.submajorhdCode());
				tt.setMinorhdCode(key.minorhdCode());
				tt.setSubhdCode(key.subhdCode());
				tt.setDetailHead(key.detailhdCode());
				tt.setBudgetCategory(key.budgetCat());
				tt.setDdoName(key.ddoCode());
				tt.setOfficeId(key.ddoCode());
				tt.setEmpgId(key.groupId());

				// NOTE: these fields are booking-specific, not part of the
				// grouping key, so bookings within the same group could in
				// principle carry different values here (e.g. different
				// ParentDdoCode or BillDate). Using the first booking in the
				// group ("representative") as the source for these — flag
				// this to your functional/business owner to confirm that's
				// the correct rule, since the original per-booking code had
				// no ambiguity here and this restructuring introduces it.
				tt.setCreatedOn(representative.getBillDate());
				tt.setParentDdoCode(new BigDecimal(representative.getParentDdoCode().trim()));
				tt.setCreatedId(representative.getExpCreatedId());

				String expAppNo = String.format("EXP/BILL/NONPFMS/%s/%06d", key.finyear(), sequence++);

				tt.setExpAppNo(expAppNo);

				ttList.add(tt);

				// ---------------- TL (one per booking in the group, same wfoid)
				// ----------------

				for (BeamsExpBooking booking : bookingsInGroup) {

					bookingCount++;

					TlIfmsExpenditureBillDtl tl = new TlIfmsExpenditureBillDtl();

					tl.setExpenditureId(booking.getId());
					tl.setWfoid(wfoId); // same wfoid for every TL in this group

					tl.setObjCode(booking.getObjCode());
					tl.setSubObjCode(booking.getSubobjCode());
					tl.setSubSubobjCode(booking.getSubSubobjCode());

					tl.setBillNumber(booking.getBillNo());
					tl.setBillDate(formatDate(booking.getBillDate()));

					if (fin != null && fin.getFinId() != null) {
						tl.setFinId(String.valueOf(fin.getFinId()));
					}

					tl.setGrantNo(booking.getGrantNo());
					tl.setMajorhdCode(booking.getMajorhdCode());
					tl.setSubmajorhdCode(booking.getSubmajorhdCode());
					tl.setMinorhdCode(booking.getMinorhdCode());
					tl.setSubhdCode(booking.getSubhdCode());
					tl.setDetailHead(booking.getDetailhdCode());
					tl.setDdoName(booking.getDdoCode());
					tl.setOfficeId(booking.getParentDdoCode());
					tl.setBudgetCategory(booking.getBudgetCat());
					tl.setRemarks(booking.getRemarkF());
					tl.setExpenseType(booking.getBookingtype());
					tl.setEmpgId(booking.getGroupId());
					tl.setCreatedOn(booking.getBillDate());
					tl.setParentDdoCode(booking.getParentDdoCode());
					tl.setPfmsStatus("N");
					tl.setBeamsId(booking.getExpCreatedId());


					BigDecimal billAmount = booking.getExpF() != null ? booking.getExpF()
							: booking.getExpA() != null ? booking.getExpA() : booking.getExpI();

					if (billAmount != null) {
						tl.setBillAmountEsi(billAmount);
					}

					tlList.add(tl);
				}

				// Batch on TL count, since TL grows much faster than TT
				// (many bookings share one TT/wfoid). TT rows ride along
				// with whatever has accumulated whenever a flush happens.
				if (tlList.size() >= BATCH_SIZE) {

					saveBatch(ttList, tlList);

					logger.info("Saved batch | Groups so far : {} | Bookings so far : {}", groupCount, bookingCount);

					ttList.clear();
					tlList.clear();
				}

			} catch (Exception e) {

				errorCount++;
				logger.error("Error while processing group : {}", key, e);
			}
		}

		// Flush whatever's left
		if (!ttList.isEmpty() || !tlList.isEmpty()) {
			saveBatch(ttList, tlList);
		}

		logger.info("==============================================");
		logger.info("NONPFMS MIGRATION COMPLETED");
		logger.info("Total Groups (TT rows) Processed : {}", groupCount);
		logger.info("Total Bookings (TL rows) Processed : {}", bookingCount);
		logger.info("Groups Failed : {}", errorCount);
		logger.info("==============================================");
	}

	public void migrateNonPfmsExpenditureData2() {

		logger.info("==============================================");
		logger.info("BEAMS TO IFMS NONPFMS MIGRATION STARTED");
		logger.info("==============================================");

		List<BeamsExpBooking> records = beamsExpBookingRepository.findUnmappedNonPfmsBookings();

		logger.info("Total Records Found : {}", records.size());

		// CHANGED: group by ONLY expCreatedId (was the 10-column NonPfmsGroupKey).
		// LinkedHashMap keeps first-seen order so wfoid / expAppNo sequence stays deterministic.
		// If BeamsExpBooking.getExpCreatedId() returns Long, change Integer -> Long below.
		Map<Integer, List<BeamsExpBooking>> grouped = records.stream()
				.filter(b -> b.getExpCreatedId() != null)
				.collect(Collectors.groupingBy(BeamsExpBooking::getExpCreatedId, LinkedHashMap::new,
						Collectors.toList()));

		logger.info("Total Distinct Groups (TT rows) : {}", grouped.size());

		List<TtIfmsExpenditureBillDetails> ttList = new ArrayList<>(BATCH_SIZE);
		List<TlIfmsExpenditureBillDtl> tlList = new ArrayList<>(BATCH_SIZE);

		// CHANGED: cache finance year lookups (was one DB call per group)
		Map<String, FinancialYearIFMS> finCache = new HashMap<>();

		int groupCount = 0;
		int bookingCount = 0;
		int errorCount = 0;
		int sequence = 1;

		for (Map.Entry<Integer, List<BeamsExpBooking>> entry : grouped.entrySet()) {

			Integer expCreatedId = entry.getKey(); // CHANGED
			List<BeamsExpBooking> bookingsInGroup = entry.getValue();

			groupCount++;

			try {

				logger.info("Processing group {}/{} | expCreatedId : {} | Bookings in group : {}", groupCount,
						grouped.size(), expCreatedId, bookingsInGroup.size());

				// CHANGED: all TT common data now comes from the representative booking
				BeamsExpBooking representative = bookingsInGroup.get(0);
				String wfoId = generateNonPfmsWfoId(representative.getId());

				String finyear = representative.getFinyear();
				FinancialYearIFMS fin = finCache.computeIfAbsent(finyear, y -> financialYearRepo.findByYear(y));

				// ---------------- TT (one per expCreatedId) ----------------

				TtIfmsExpenditureBillDetails tt = new TtIfmsExpenditureBillDetails();

				tt.setWfoid(wfoId);

				if (fin != null && fin.getFinId() != null) {
					tt.setFinId(String.valueOf(fin.getFinId()));
				}

				tt.setGrantNo(representative.getGrantNo());
				tt.setMajorhdCode(representative.getMajorhdCode());
				tt.setSubmajorhdCode(representative.getSubmajorhdCode());
				tt.setMinorhdCode(representative.getMinorhdCode());
				tt.setSubhdCode(representative.getSubhdCode());
				tt.setDetailHead(representative.getDetailhdCode());
				tt.setBudgetCategory(representative.getBudgetCat());
				tt.setDdoName(representative.getDdoCode());
				tt.setOfficeId(representative.getDdoCode());
				tt.setEmpgId(representative.getGroupId());

				tt.setCreatedOn(representative.getBillDate());

				// CHANGED: null-safe (was a NullPointerException if parent ddo is missing)
				if (representative.getParentDdoCode() != null) {
					tt.setParentDdoCode(new BigDecimal(representative.getParentDdoCode().trim()));
				}
				tt.setCreatedId(representative.getExpCreatedId());

				String expAppNo = String.format("EXP/BILL/NONPFMS/%s/%06d", finyear, sequence++);
				tt.setExpAppNo(expAppNo);

				ttList.add(tt);

				// ---------------- TL (one per booking in the group, same wfoid) ----------------

				for (BeamsExpBooking booking : bookingsInGroup) {

					bookingCount++;

					TlIfmsExpenditureBillDtl tl = new TlIfmsExpenditureBillDtl();

					tl.setExpenditureId(booking.getId());
					tl.setWfoid(wfoId);

					tl.setObjCode(booking.getObjCode());
					tl.setSubObjCode(booking.getSubobjCode());
					tl.setSubSubobjCode(booking.getSubSubobjCode());

					tl.setBillNumber(booking.getBillNo());
					tl.setBillDate(formatDate(booking.getBillDate()));

					if (fin != null && fin.getFinId() != null) {
						tl.setFinId(String.valueOf(fin.getFinId()));
					}

					tl.setGrantNo(booking.getGrantNo());
					tl.setMajorhdCode(booking.getMajorhdCode());
					tl.setSubmajorhdCode(booking.getSubmajorhdCode());
					tl.setMinorhdCode(booking.getMinorhdCode());
					tl.setSubhdCode(booking.getSubhdCode());
					tl.setDetailHead(booking.getDetailhdCode());
					tl.setDdoName(booking.getDdoCode());
					tl.setOfficeId(booking.getParentDdoCode());
					tl.setBudgetCategory(booking.getBudgetCat());
					tl.setRemarks(booking.getRemarkF());
					tl.setExpenseType(booking.getBookingtype());
					tl.setEmpgId(booking.getGroupId());
					tl.setCreatedOn(booking.getBillDate());
					tl.setParentDdoCode(booking.getParentDdoCode());
					tl.setPfmsStatus("N");
					tl.setBeamsId(booking.getExpCreatedId());

					BigDecimal billAmount = booking.getExpF() != null ? booking.getExpF()
							: booking.getExpA() != null ? booking.getExpA() : booking.getExpI();

					if (billAmount != null) {
						tl.setBillAmountEsi(booking.getExpF());
					}
					tl.setBillAmount(String.valueOf(booking.getExpI()));


					tlList.add(tl);
				}

				if (tlList.size() >= BATCH_SIZE) {

					saveBatch(ttList, tlList);

					logger.info("Saved batch | Groups so far : {} | Bookings so far : {}", groupCount, bookingCount);

					ttList.clear();
					tlList.clear();
				}

			} catch (Exception e) {

				errorCount++;
				logger.error("Error while processing expCreatedId : {}", expCreatedId, e);
			}
		}

		if (!ttList.isEmpty() || !tlList.isEmpty()) {
			saveBatch(ttList, tlList);
		}

		logger.info("==============================================");
		logger.info("NONPFMS MIGRATION COMPLETED");
		logger.info("Total Groups (TT rows) Processed : {}", groupCount);
		logger.info("Total Bookings (TL rows) Processed : {}", bookingCount);
		logger.info("Groups Failed : {}", errorCount);
		logger.info("==============================================");
	}
	@Transactional
	public void saveBatch(List<TtIfmsExpenditureBillDetails> ttList, List<TlIfmsExpenditureBillDtl> tlList) {

		ttIfmsExpenditureBillDetailsRepository.saveAll(ttList);

		tlIfmsExpenditureBillDtlRepository.saveAll(tlList);

		entityManager.flush();

		entityManager.clear();
	}

	private String generateNonPfmsWfoId(Long bookingId) {

		String timestamp = new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

		String random = String.valueOf(ThreadLocalRandom.current().nextInt(100, 999));

		return "EXPENDITURENONPFMS" + timestamp + bookingId + random;
	}

	@Autowired
	private EntityManager entityManager;

	@Transactional
	public void migrateExpenditureNonPfmsWorkflow() {

		List<TtIfmsExpenditureBillDetails> records = ttIfmsExpenditureBillDetailsRepository.findNonPfmsRecords();

		logger.info("==========================================");
		logger.info("EXPENDITURE NON PFMS WORKFLOW MIGRATION STARTED");
		logger.info("Total Records : {}", records.size());
		logger.info("==========================================");

		long startTime = System.currentTimeMillis();

		List<AugtxWfo> wfoBatch = new ArrayList<>(1000);
		List<AugtxWfoActivityLog> logBatch = new ArrayList<>(1000);
		List<AugtxWfoSecurity> securityBatch = new ArrayList<>(1000);

		int count = 0;

		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

		for (TtIfmsExpenditureBillDetails bill : records) {

			try {

				count++;

				String wfoId = bill.getWfoid();

				Date creationDate = null;

				// ---------------- AUGTX_WFO ----------------

				AugtxWfo wfo = new AugtxWfo();

				wfo.setWfoId(wfoId);
				wfo.setGroupId("GSIGROUP");
				wfo.setProcessId("EXPENDITURENONPFMS");
				wfo.setProcessVersion(1);
				wfo.setBoDefnId("EXPENDITURENONPFMS");
				wfo.setBoVersion(1);

				wfo.setStateId("APPROVED");
				wfo.setStateName("Approved");

				wfo.setActivityStatus("UNCLAIMED");
				wfo.setActivityId("APPROVE");
				wfo.setActivityName("Approve");

				wfo.setCreatedBy("ADMIN");

				wfo.setIsClosed("Y");

				wfo.setLastTouchedBy("ADMIN");
				wfo.setLastActivityPerformedBy("ADMIN");

				wfo.setCreationTime(creationDate);
				wfo.setEndOfLifeTime(bill.getCreatedOn());
				wfo.setUpdateTime(bill.getCreatedOn());

				wfoBatch.add(wfo);

				// ---------------- AUGTX_WFOACTIVITYLOG ----------------

				AugtxWfoActivityLog log = new AugtxWfoActivityLog();

				log.setWfoId(wfoId);
				log.setActivitySequence(5);

				log.setProcessId("EXPENDITURENONPFMS");
				log.setProcessVersion(1);

				log.setStateId("APPROVAL_DDO");
				log.setStateName("Pending with DDO");

				log.setActivityId("APPROVE");
				log.setActivityName("Approve");

				log.setOutcomeId("APPROVED");
				log.setOutcomeName("Approved");

				log.setActivityOwner("ADMIN");

				log.setNextStateId("APPROVED");

				log.setSamplingDone("N");

				log.setActivityStartTime(creationDate);
				log.setActivityEndTime(bill.getCreatedOn());

				logBatch.add(log);

				// ---------------- AUGTX_WFOSECURITY ----------------

				AugtxWfoSecurity security = new AugtxWfoSecurity();

				security.setWfoId(wfoId);
				security.setOuId(bill.getOfficeId());
				security.setUserId("APPROVED");

				securityBatch.add(security);

				// ---------- Batch Save Every 1000 Records ----------

				if (count % 1000 == 0) {

					augtxWfoRepository.saveAll(wfoBatch);
					activityLogRepository.saveAll(logBatch);
					augtxWfoSecurityRepository.saveAll(securityBatch);

					augtxWfoRepository.flush();
					activityLogRepository.flush();
					augtxWfoSecurityRepository.flush();

					entityManager.clear();

					wfoBatch.clear();
					logBatch.clear();
					securityBatch.clear();

					long elapsed = (System.currentTimeMillis() - startTime) / 1000;

					logger.info("Processed {} / {} records | Time : {} sec", count, records.size(), elapsed);
				}

			} catch (Exception e) {

				logger.error("Error while processing WFOID : {}", bill.getWfoid(), e);
			}
		}

		// ---------- Save Remaining Records ----------

		if (!wfoBatch.isEmpty()) {

			augtxWfoRepository.saveAll(wfoBatch);
			activityLogRepository.saveAll(logBatch);
			augtxWfoSecurityRepository.saveAll(securityBatch);

			augtxWfoRepository.flush();
			activityLogRepository.flush();
			augtxWfoSecurityRepository.flush();

			entityManager.clear();
		}

		long totalTime = (System.currentTimeMillis() - startTime) / 1000;

		logger.info("==========================================");
		logger.info("Migration Completed Successfully");
		logger.info("Total Records Processed : {}", count);
		logger.info("Total Time Taken : {} seconds", totalTime);
		logger.info("==========================================");
	}

	// NON PFMS EXP REFUNDINITIATION Process
	@Transactional
	public void migrateNonPfmsExpenditureRefundInitiation() {

		logger.info("==============================================");
		logger.info("BEAMS TO IFMS NONPFMS REFUNDINTIATIONPROCESS STARTED");
		logger.info("==============================================");

		// OPTIONAL FILTER (recommended if needed)
		List<BeamsExpBooking> records = beamsExpBookingRepository.findUnmappedNonPfmsRefund();

		logger.info("Total Records Found : {}", records.size());

		List<TtIfmsExpenditureBillDetails> ttList = new ArrayList<>();
		List<TlIfmsExpenditureBillDtl> tlList = new ArrayList<>();

		int count = 0;
		int sequence = 1;
		for (BeamsExpBooking booking : records) {

			try {

				count++;

				logger.info("Processing {}/{} | Booking Id : {} | Bill No : {}", count, records.size(), booking.getId(),
						booking.getBillNo());

				// ================= NONPFMS WFO =================
				String wfoId = generateNonPfmsWfoIdRefundInitiation(booking.getId());

				FinancialYearIFMS fin = financialYearRepo.findByYear(booking.getFinyear());

				// ================= TT TABLE =================
				TtIfmsExpenditureBillDetails tt = new TtIfmsExpenditureBillDetails();

				tt.setWfoid(wfoId);

				if (fin != null && fin.getFinId() != null) {
					tt.setFinId(String.valueOf(fin.getFinId()));
				}

				tt.setGrantNo(booking.getGrantNo());
				tt.setMajorhdCode(booking.getMajorhdCode());
				tt.setSubmajorhdCode(booking.getSubmajorhdCode());
				tt.setMinorhdCode(booking.getMinorhdCode());
				tt.setSubhdCode(booking.getSubhdCode());
				tt.setDetailHead(booking.getDetailhdCode());
				tt.setBudgetCategory(booking.getBudgetCat());
				tt.setDdoName(booking.getDdoCode());
				// tt.setBillNumber(booking.getBillNo());
				// tt.setBillDate(formatDate(booking.getBillDate()));
				// tt.setBillType("NONPFMS");
				tt.setOfficeId(booking.getDdoCode());
				tt.setCreatedOn(booking.getBillDate());
				// tt.setSub("REFUNDINTIATIONPROCESS");
				// tt.setExpenditureType(booking.getBookingtype());
				tt.setEmpgId(booking.getGroupId());
				tt.setParentDdoCode(new BigDecimal(booking.getParentDdoCode().trim()));
				// Generate EXP_APP_NO
				String expAppNo = String.format("EXP/BILL/REFUND/%s/%06d", booking.getFinyear(), sequence++);

				tt.setExpAppNo(expAppNo);
				tt.setCreatedId(booking.getExpCreatedId());

				ttList.add(tt);

				// ================= TL TABLE =================
				TlIfmsExpenditureBillDtl tl = new TlIfmsExpenditureBillDtl();

				tl.setExpenditureId(booking.getId());
				tl.setWfoid(wfoId);

				tl.setObjCode(booking.getObjCode());
				tl.setSubObjCode(booking.getSubobjCode());
				tl.setSubSubobjCode(booking.getSubSubobjCode());

				tl.setBillNumber(booking.getBillNo());
				tl.setBillDate(formatDate(booking.getBillDate()));
				// tl.setBillType("NONPFMS");

				if (fin != null && fin.getFinId() != null) {
					tl.setFinId(String.valueOf(fin.getFinId()));
				}
				tl.setGrantNo(booking.getGrantNo());
				tl.setMajorhdCode(booking.getMajorhdCode());
				tl.setSubmajorhdCode(booking.getSubmajorhdCode());
				tl.setMinorhdCode(booking.getMinorhdCode());
				tl.setSubhdCode(booking.getSubhdCode());
				tl.setDetailHead(booking.getDetailhdCode());
				tl.setDdoName(booking.getDdoCode());
				tl.setOfficeId(booking.getParentDdoCode());
				tl.setBudgetCategory(booking.getBudgetCat());
				tl.setRemarks(booking.getRemarkF());
				SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				tl.setChallanDate(sdf.format(booking.getChkDate()));
				tl.setChallanDdNumber(booking.getChkNumber());
				tl.setBeneficiaryOfficeName(booking.getBeneficial());
				tl.setBeamsId(booking.getExpCreatedId());

				// tl.setExpenditureType(booking.getBookingtype());
				tl.setExpenseType(booking.getBookingtype());
				String groupId = booking.getGroupId();
				logger.info("Booking Id: {}, GroupId: {}", booking.getId(), booking.getGroupId());

				tl.setEmpgId(groupId);

				tl.setCreatedOn(booking.getBillDate());
				tl.setParentDdoCode(booking.getParentDdoCode());
				tl.setPfmsStatus("N");

				BigDecimal billAmount = booking.getExpF() != null ? booking.getExpF()
						: booking.getExpA() != null ? booking.getExpA() : booking.getExpI();

					// tl.setBillAmount(billAmount.toString());
					tl.setBillAmountEsi(booking.getExpF());
					tl.setTotalEsiRecoveryAmount(String.valueOf(booking.getExpA()));
					tl.setBillAmount(String.valueOf(booking.getExpI()));
				

				tlList.add(tl);

				// ================= LOGGING =================
				if (count % 100 == 0) {
					logger.info("Processed {} records...", count);
				}

			} catch (Exception e) {

				logger.error("Error in Booking Id : {}", booking.getId(), e);
			}
		}

		// ================= SAVE IN BATCH =================
		logger.info("Saving TT Records : {}", ttList.size());
		ttIfmsExpenditureBillDetailsRepository.saveAll(ttList);

		logger.info("Saving TL Records : {}", tlList.size());
		tlIfmsExpenditureBillDtlRepository.saveAll(tlList);

		logger.info("==============================================");
		logger.info("NONPFMS REFUNDINTIATIONPROCESS COMPLETED");
		logger.info("Total Processed : {}", count);
		logger.info("==============================================");
	}

	private String generateNonPfmsWfoIdRefundInitiation(Long bookingId) {

		String timestamp = new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

		String random = String.valueOf(ThreadLocalRandom.current().nextInt(100, 999));

		return "REFUNDINTIATIONPROCESS" + timestamp + bookingId + random;
	}

	@Transactional
	public void migrateRefundInitiationWorkflow() {

		List<TtIfmsExpenditureBillDetails> records = ttIfmsExpenditureBillDetailsRepository
				.findRefundInitiationRecords();

		logger.info("========================================================");
		logger.info("REFUND INITIATION WORKFLOW MIGRATION STARTED");
		logger.info("Total Records : {}", records.size());
		logger.info("========================================================");

		long startTime = System.currentTimeMillis();

		List<AugtxWfo> wfoBatch = new ArrayList<>(1000);
		List<AugtxWfoActivityLog> logBatch = new ArrayList<>(1000);
		List<AugtxWfoSecurity> securityBatch = new ArrayList<>(1000);

		int count = 0;

		for (TtIfmsExpenditureBillDetails bill : records) {

			try {

				count++;

				String wfoId = bill.getWfoid();

				// ===================== AUGTX_WFO =====================

				AugtxWfo wfo = new AugtxWfo();

				wfo.setWfoId(wfoId);
				wfo.setGroupId("GSIGROUP");

				wfo.setProcessId("REFUNDINTIATIONPROCESS");
				wfo.setProcessVersion(1);

				wfo.setBoDefnId("REFUNDINTIATIONMAINBO");
				wfo.setBoVersion(1);

				wfo.setStateId("APPROVED");
				wfo.setStateName("Approved");

				wfo.setActivityStatus("UNCLAIMED");
				wfo.setActivityId("APPROVE");
				wfo.setActivityName("Approve");

				wfo.setCreatedBy("ADMIN");

				wfo.setIsClosed("Y");

				wfo.setLastTouchedBy("ADMIN");
				wfo.setLastActivityPerformedBy("ADMIN");

				wfo.setCreationTime(bill.getCreatedOn());
				wfo.setEndOfLifeTime(bill.getCreatedOn());
				wfo.setUpdateTime(bill.getCreatedOn());

				wfoBatch.add(wfo);

				// ===================== AUGTX_WFOACTIVITYLOG =====================

				AugtxWfoActivityLog log = new AugtxWfoActivityLog();

				log.setWfoId(wfoId);
				log.setActivitySequence(9);

				log.setProcessId("REFUNDINTIATIONPROCESS");
				log.setProcessVersion(1);

				log.setStateId("APPROVAL_DDO");
				log.setStateName("Pending with DDO");

				log.setActivityId("APPROVE");
				log.setActivityName("Approve");

				log.setOutcomeId("APPROVED");
				log.setOutcomeName("Approved");

				log.setActivityOwner("ADMIN");

				log.setNextStateId("APPROVED");

				log.setSamplingDone("N");

				log.setActivityStartTime(bill.getCreatedOn());
				log.setActivityEndTime(bill.getCreatedOn());

				logBatch.add(log);

				// ===================== AUGTX_WFOSECURITY =====================

				AugtxWfoSecurity security = new AugtxWfoSecurity();

				security.setWfoId(wfoId);
				security.setOuId(bill.getOfficeId());
				security.setUserId("APPROVED");

				securityBatch.add(security);

				// ===================== BATCH SAVE =====================

				if (count % 1000 == 0) {

					augtxWfoRepository.saveAll(wfoBatch);
					activityLogRepository.saveAll(logBatch);
					augtxWfoSecurityRepository.saveAll(securityBatch);

					augtxWfoRepository.flush();
					activityLogRepository.flush();
					augtxWfoSecurityRepository.flush();

					entityManager.clear();

					wfoBatch.clear();
					logBatch.clear();
					securityBatch.clear();

					long elapsed = (System.currentTimeMillis() - startTime) / 1000;

					logger.info("Processed {} / {} records | Time Taken : {} sec", count, records.size(), elapsed);
				}

			} catch (Exception e) {

				logger.error("Error while processing WFOID : {}", bill.getWfoid(), e);
			}
		}

		// ===================== SAVE REMAINING =====================

		if (!wfoBatch.isEmpty()) {

			augtxWfoRepository.saveAll(wfoBatch);
			activityLogRepository.saveAll(logBatch);
			augtxWfoSecurityRepository.saveAll(securityBatch);

			augtxWfoRepository.flush();
			activityLogRepository.flush();
			augtxWfoSecurityRepository.flush();

			entityManager.clear();
		}

		long totalTime = (System.currentTimeMillis() - startTime) / 1000;

		logger.info("========================================================");
		logger.info("REFUND INITIATION WORKFLOW MIGRATION COMPLETED");
		logger.info("Total Records Processed : {}", count);
		logger.info("Total Time Taken : {} Seconds", totalTime);
		logger.info("========================================================");
	}

	// esibill NONPFMS
	public void migrateNonPfmsExpenditureESIBILL() {

		logger.info("==============================================");
		logger.info("BEAMS TO IFMS NONPFMS ESIBILL STARTED");
		logger.info("==============================================");

		// OPTIONAL FILTER (recommended if needed)
		List<BeamsExpBooking> records = beamsExpBookingRepository.findUnmappedNonPfmsEISBill();

		logger.info("Total Records Found : {}", records.size());

		List<TtIfmsExpenditureBillDetails> ttList = new ArrayList<>();
		List<TlIfmsExpenditureBillDtl> tlList = new ArrayList<>();

		int count = 0;
		int sequence = 1;
		for (BeamsExpBooking booking : records) {

			try {

				count++;

				logger.info("Processing {}/{} | Booking Id : {} | Bill No : {}", count, records.size(), booking.getId(),
						booking.getBillNo());

				// ================= NONPFMS WFO =================
				String wfoId = generateNonPfmsWfoIdEsiBill(booking.getId());

				FinancialYearIFMS fin = financialYearRepo.findByYear(booking.getFinyear());

				// ================= TT TABLE =================
				TtIfmsExpenditureBillDetails tt = new TtIfmsExpenditureBillDetails();

				tt.setWfoid(wfoId);

				if (fin != null && fin.getFinId() != null) {
					tt.setFinId(String.valueOf(fin.getFinId()));
				}

				tt.setGrantNo(booking.getGrantNo());
				tt.setMajorhdCode(booking.getMajorhdCode());
				tt.setSubmajorhdCode(booking.getSubmajorhdCode());
				tt.setMinorhdCode(booking.getMinorhdCode());
				tt.setSubhdCode(booking.getSubhdCode());
				tt.setDetailHead(booking.getDetailhdCode());
				tt.setBudgetCategory(booking.getBudgetCat());
				tt.setDdoName(booking.getDdoCode());
				// tt.setBillNumber(booking.getBillNo());
				// tt.setBillDate(formatDate(booking.getBillDate()));
				// tt.setBillType("NONPFMS");
				tt.setOfficeId(booking.getDdoCode());
				tt.setCreatedOn(booking.getBillDate());

				// tt.setSub("ESIBILL");
				tt.setExpenditureType("ePayment");
				tt.setParentDdoCode(new BigDecimal(booking.getParentDdoCode().trim()));

				// Generate EXP_APP_NO
				String expAppNo = String.format("EIS/BILL/%s/%06d", booking.getFinyear(), sequence++);

				tt.setExpAppNo(expAppNo);
				tt.setCreatedId(booking.getExpCreatedId());

				ttList.add(tt);

				// ================= TL TABLE =================
				TlIfmsExpenditureBillDtl tl = new TlIfmsExpenditureBillDtl();

				tl.setExpenditureId(booking.getId());
				tl.setWfoid(wfoId);

				tl.setObjCode(booking.getObjCode());
				tl.setSubObjCode(booking.getSubobjCode());
				tl.setSubSubobjCode(booking.getSubSubobjCode());

				tl.setBillNumber(booking.getBillNo());
				tl.setBillDate(formatDate(booking.getBillDate()));
				tl.setBillType("ePayment");

				if (fin != null && fin.getFinId() != null) {
					tl.setFinId(String.valueOf(fin.getFinId()));
				}

				tl.setGrantNo(booking.getGrantNo());
				tl.setMajorhdCode(booking.getMajorhdCode());
				tl.setSubmajorhdCode(booking.getSubmajorhdCode());
				tl.setMinorhdCode(booking.getMinorhdCode());
				tl.setSubhdCode(booking.getSubhdCode());
				tl.setDetailHead(booking.getDetailhdCode());
				tl.setDdoName(booking.getDdoCode());
				tl.setOfficeId(booking.getParentDdoCode());
				tl.setBudgetCategory(booking.getBudgetCat());
				tl.setRemarks(booking.getRemarkF());

				tl.setCreatedOn(booking.getBillDate());
				tl.setParentDdoCode(booking.getParentDdoCode());
				tl.setPfmsStatus("N");

				BigDecimal billAmount = booking.getExpF() != null ? booking.getExpF()
						: booking.getExpA() != null ? booking.getExpA() : booking.getExpI();

				if (billAmount != null) {
					// tl.setBillAmount(billAmount.toString());
					tl.setBillAmountEsi(billAmount);
				}
				tl.setExpenditureType("ePayment");
				tl.setExpenseType(booking.getBookingtype());
				String groupId = booking.getGroupId();

				tl.setEmpgId(groupId);

				tlList.add(tl);

				// ================= LOGGING =================
				if (count % 100 == 0) {
					logger.info("Processed {} records...", count);
				}

			} catch (Exception e) {

				logger.error("Error in Booking Id : {}", booking.getId(), e);
			}
		}

		// ================= SAVE IN BATCH =================
		logger.info("Saving TT Records : {}", ttList.size());
		ttIfmsExpenditureBillDetailsRepository.saveAll(ttList);

		logger.info("Saving TL Records : {}", tlList.size());
		tlIfmsExpenditureBillDtlRepository.saveAll(tlList);

		logger.info("==============================================");
		logger.info("NONPFMS ESIBILL COMPLETED");
		logger.info("Total Processed : {}", count);
		logger.info("==============================================");
	}

	public void migrateNonPfmsExpenditureESIBILL1() {

		logger.info("==============================================");
		logger.info("BEAMS TO IFMS NONPFMS ESIBILL STARTED");
		logger.info("==============================================");

		// ============================================================
		// ONE DB QUERY
		// BEAMS + EIS DATA
		// ============================================================

		List<NonPfmsEisBillProjection> records = beamsExpBookingRepository.findUnmappedNonPfmsEISBill();

		logger.info("Total Records Found : {}", records.size());

		// ============================================================
		// GROUP BY 10-COLUMN KEY
		// ONE GROUP = ONE TT
		// ============================================================

		Map<NonPfmsEisGroupKey, List<NonPfmsEisBillProjection>> grouped = records.stream()
				.collect(Collectors.groupingBy(NonPfmsEisGroupKey::of, LinkedHashMap::new, Collectors.toList()));

		logger.info("Total Distinct Groups (TT rows) : {}", grouped.size());

		List<TtIfmsExpenditureBillDetails> ttList = new ArrayList<>(BATCH_SIZE);

		List<TlIfmsExpenditureBillDtl> tlList = new ArrayList<>(BATCH_SIZE);

		int groupCount = 0;
		int bookingCount = 0;
		int errorCount = 0;
		int sequence = 1;

		// ============================================================
		// PROCESS GROUP
		// ============================================================

		for (Map.Entry<NonPfmsEisGroupKey, List<NonPfmsEisBillProjection>> entry : grouped.entrySet()) {

			NonPfmsEisGroupKey key = entry.getKey();

			List<NonPfmsEisBillProjection> recordsInGroup = entry.getValue();

			groupCount++;

			try {

				logger.info("Processing group {}/{} | Key : {} | Records : {}", groupCount, grouped.size(), key,
						recordsInGroup.size());

				// ====================================================
				// REPRESENTATIVE RECORD
				// Used for common TT data
				// ====================================================

				NonPfmsEisBillProjection representative = recordsInGroup.get(0);

				// One WFO ID for the complete group
				String wfoId = generateNonPfmsWfoIdEsiBill(representative.getId());

				FinancialYearIFMS fin = financialYearRepo.findByYear(key.finyear());

				// ====================================================
				// TT TABLE
				// ONE TT PER GROUP
				// ====================================================

				TtIfmsExpenditureBillDetails tt = new TtIfmsExpenditureBillDetails();

				tt.setWfoid(wfoId);

				if (fin != null && fin.getFinId() != null) {
					tt.setFinId(String.valueOf(fin.getFinId()));
				}

				tt.setGrantNo(key.grantNo());
				tt.setMajorhdCode(key.majorhdCode());
				tt.setSubmajorhdCode(key.submajorhdCode());
				tt.setMinorhdCode(key.minorhdCode());
				tt.setSubhdCode(key.subhdCode());
				tt.setDetailHead(key.detailhdCode());

				tt.setBudgetCategory(key.budgetCat());

				tt.setDdoName(key.ddoCode());
				tt.setOfficeId(key.ddoCode());

				tt.setCreatedOn(representative.getBillDate());

				tt.setExpenditureType("ePayment");

				if (representative.getParentDdoCode() != null) {
					tt.setParentDdoCode(new BigDecimal(representative.getParentDdoCode().trim()));
				}

				tt.setCreatedId(representative.getExpCreatedId());

				String expAppNo = String.format("EIS/BILL/%s/%06d", key.finyear(), sequence++);

				tt.setExpAppNo(expAppNo);

				ttList.add(tt);

				// ====================================================
				// TL TABLE
				// ONE TL PER RECORD IN GROUP
				// SAME WFOID
				// ====================================================

				for (NonPfmsEisBillProjection record : recordsInGroup) {

					bookingCount++;

					TlIfmsExpenditureBillDtl tl = new TlIfmsExpenditureBillDtl();

					tl.setExpenditureId(record.getId());

					// IMPORTANT:
					// Same WFO ID as parent TT
					tl.setWfoid(wfoId);

					tl.setObjCode(record.getObjCode());
					tl.setSubObjCode(record.getSubobjCode());
					tl.setSubSubobjCode(record.getSubSubobjCode());

					tl.setBillNumber(record.getBillNo());

					tl.setBillDate(formatDate(record.getBillDate()));

					tl.setBillType("ePayment");

					if (fin != null && fin.getFinId() != null) {
						tl.setFinId(String.valueOf(fin.getFinId()));
					}

					tl.setGrantNo(record.getGrantNo());
					tl.setMajorhdCode(record.getMajorhdCode());
					tl.setSubmajorhdCode(record.getSubmajorhdCode());
					tl.setMinorhdCode(record.getMinorhdCode());
					tl.setSubhdCode(record.getSubhdCode());
					tl.setDetailHead(record.getDetailhdCode());

					tl.setDdoName(record.getDdoCode());

					tl.setOfficeId(record.getParentDdoCode());

					tl.setBudgetCategory(record.getBudgetCat());

					tl.setRemarks(record.getRemarkF());

					tl.setCreatedOn(record.getBillDate());

					tl.setParentDdoCode(record.getParentDdoCode());

					tl.setPfmsStatus("N");

					tl.setExpenditureType("ePayment");

					tl.setExpenseType(record.getBookingtype());

					tl.setEmpgId(record.getGroupId());
					
					tl.setBeamsId(record.getExpCreatedId());

					// =================================================
					// BILL AMOUNT
					// =================================================

					BigDecimal billAmount = record.getExpF() != null ? record.getExpF()
							: record.getExpA() != null ? record.getExpA() : record.getExpI();

					if (billAmount != null) {
						tl.setBillAmountEsi(billAmount);
					}

					// =================================================
					// EIS DATA
					// =================================================

					// EIS values are available directly here
					// from the SAME DB query.

					/*
					 * record.getIbemsId() record.getAccountingHeadAmount()
					 * record.getExtBillNumber() record.getCategoryCode() record.getSanctionAmount()
					 * record.getSanctionDate() record.getSanctionNumber() record.getVoucherDate()
					 * record.getVoucherNumber()
					 */

					tlList.add(tl);
				}

				// ====================================================
				// BATCH SAVE
				// ====================================================

				if (tlList.size() >= BATCH_SIZE) {

					saveBatch(ttList, tlList);

					logger.info("Saved batch | Groups : {} | Bookings : {}", groupCount, bookingCount);

					ttList.clear();
					tlList.clear();
				}

			} catch (Exception e) {

				errorCount++;

				logger.error("Error while processing group : {}", key, e);
			}
		}

		// ============================================================
		// SAVE REMAINING
		// ============================================================

		if (!ttList.isEmpty() || !tlList.isEmpty()) {
			saveBatch(ttList, tlList);
		}

		logger.info("==============================================");
		logger.info("NONPFMS ESIBILL MIGRATION COMPLETED");
		logger.info("Total Groups (TT rows) : {}", groupCount);
		logger.info("Total Records (TL rows) : {}", bookingCount);
		logger.info("Groups Failed : {}", errorCount);
		logger.info("==============================================");
	}

	
	public void migrateNonPfmsExpenditureESIBILL2() {

		logger.info("==============================================");
		logger.info("BEAMS TO IFMS NONPFMS ESIBILL STARTED");
		logger.info("==============================================");

		List<NonPfmsEisBillProjection> records = beamsExpBookingRepository.findUnmappedNonPfmsEISBill();

		logger.info("Total Records Found : {}", records.size());

		// ============================================================
		// CHANGED: GROUP BY ONLY expCreatedId
		// ONE expCreatedId = ONE TT, all its rows = TL rows
		// ============================================================

		Map<Integer, List<NonPfmsEisBillProjection>> grouped = records.stream()
				.filter(r -> r.getExpCreatedId() != null) // a null id can't be grouped
				.collect(Collectors.groupingBy(NonPfmsEisBillProjection::getExpCreatedId, LinkedHashMap::new,
						Collectors.toList()));

		logger.info("Total Distinct Groups (TT rows) : {}", grouped.size());

		List<TtIfmsExpenditureBillDetails> ttList = new ArrayList<>(BATCH_SIZE);
		List<TlIfmsExpenditureBillDtl> tlList = new ArrayList<>(BATCH_SIZE);

		// finance year lookup cache (was one DB call per group)
		Map<String, FinancialYearIFMS> finCache = new HashMap<>();

		int groupCount = 0;
		int bookingCount = 0;
		int errorCount = 0;
		int sequence = 1;

		for (Map.Entry<Integer, List<NonPfmsEisBillProjection>> entry : grouped.entrySet()) {

			Integer expCreatedId = entry.getKey(); // CHANGED: key is just the id
			List<NonPfmsEisBillProjection> recordsInGroup = entry.getValue();

			groupCount++;

			try {

				logger.info("Processing group {}/{} | expCreatedId : {} | Records : {}", groupCount, grouped.size(),
						expCreatedId, recordsInGroup.size());

				// CHANGED: all common TT data now comes from the representative record
				NonPfmsEisBillProjection representative = recordsInGroup.get(0);

				String wfoId = generateNonPfmsWfoIdEsiBill(representative.getId());

				String finyear = representative.getFinyear();
				FinancialYearIFMS fin = finCache.computeIfAbsent(finyear, y -> financialYearRepo.findByYear(y));

				// ====================================================
				// TT TABLE - ONE PER expCreatedId
				// ====================================================

				TtIfmsExpenditureBillDetails tt = new TtIfmsExpenditureBillDetails();

				tt.setWfoid(wfoId);

				if (fin != null && fin.getFinId() != null) {
					tt.setFinId(String.valueOf(fin.getFinId()));
				}

				tt.setGrantNo(representative.getGrantNo());
				tt.setMajorhdCode(representative.getMajorhdCode());
				tt.setSubmajorhdCode(representative.getSubmajorhdCode());
				tt.setMinorhdCode(representative.getMinorhdCode());
				tt.setSubhdCode(representative.getSubhdCode());
				tt.setDetailHead(representative.getDetailhdCode());

				tt.setBudgetCategory(representative.getBudgetCat());

				tt.setDdoName(representative.getDdoCode());
				tt.setOfficeId(representative.getDdoCode());

				tt.setCreatedOn(representative.getBillDate());

				tt.setExpenditureType("Migrated");

				if (representative.getParentDdoCode() != null) {
					tt.setParentDdoCode(new BigDecimal(representative.getParentDdoCode().trim()));
				}

				tt.setCreatedId(representative.getExpCreatedId());

				String expAppNo = String.format("EIS/BILL/%s/%06d", finyear, sequence++);
				tt.setExpAppNo(expAppNo);

				ttList.add(tt);

				// ====================================================
				// TL TABLE - ONE PER RECORD IN GROUP, SAME WFOID
				// ====================================================

				for (NonPfmsEisBillProjection record : recordsInGroup) {

					bookingCount++;

					TlIfmsExpenditureBillDtl tl = new TlIfmsExpenditureBillDtl();

					tl.setExpenditureId(record.getId());
					tl.setWfoid(wfoId);

					tl.setObjCode(record.getObjCode());
					tl.setSubObjCode(record.getSubobjCode());
					tl.setSubSubobjCode(record.getSubSubobjCode());

					tl.setBillNumber(record.getBillNo());
					tl.setBillDate(formatDate(record.getBillDate()));
					tl.setBillType("ePayment");

					if (fin != null && fin.getFinId() != null) {
						tl.setFinId(String.valueOf(fin.getFinId()));
					}

					tl.setGrantNo(record.getGrantNo());
					tl.setMajorhdCode(record.getMajorhdCode());
					tl.setSubmajorhdCode(record.getSubmajorhdCode());
					tl.setMinorhdCode(record.getMinorhdCode());
					tl.setSubhdCode(record.getSubhdCode());
					tl.setDetailHead(record.getDetailhdCode());

					tl.setDdoName(record.getDdoCode());
					tl.setOfficeId(record.getParentDdoCode());
					tl.setBudgetCategory(record.getBudgetCat());
					tl.setRemarks(record.getRemarkF());
					tl.setCreatedOn(record.getBillDate());
					tl.setParentDdoCode(record.getParentDdoCode());
					tl.setPfmsStatus("N");
					tl.setExpenditureType("Migrated");
					tl.setExpenseType(record.getBookingtype());
					tl.setEmpgId(record.getGroupId());
					tl.setBeamsId(record.getExpCreatedId());

					BigDecimal billAmount = record.getExpF() != null ? record.getExpF()
							: record.getExpA() != null ? record.getExpA() : record.getExpI();

					if (billAmount != null) {
						tl.setBillAmountEsi(record.getExpF());
					}
					tl.setBillAmount(String.valueOf(record.getExpI()));

					tlList.add(tl);
				}

				if (tlList.size() >= BATCH_SIZE) {

					saveBatch(ttList, tlList);

					logger.info("Saved batch | Groups : {} | Bookings : {}", groupCount, bookingCount);

					ttList.clear();
					tlList.clear();
				}

			} catch (Exception e) {

				errorCount++;

				logger.error("Error while processing expCreatedId : {}", expCreatedId, e);
			}
		}

		if (!ttList.isEmpty() || !tlList.isEmpty()) {
			saveBatch(ttList, tlList);
		}

		logger.info("==============================================");
		logger.info("NONPFMS ESIBILL MIGRATION COMPLETED");
		logger.info("Total Groups (TT rows) : {}", groupCount);
		logger.info("Total Records (TL rows) : {}", bookingCount);
		logger.info("Groups Failed : {}", errorCount);
		logger.info("==============================================");
	}
	private String generateNonPfmsWfoIdEsiBill(Long bookingId) {

		String timestamp = new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

		String random = String.valueOf(ThreadLocalRandom.current().nextInt(100, 999));

		return "EISBILL" + timestamp + bookingId + random;
	}

	@Transactional
	public void migrateESIBillWorkflow() {

		List<TtIfmsExpenditureBillDetails> records = ttIfmsExpenditureBillDetailsRepository.findESIBillRecords();

		logger.info("========================================================");
		logger.info("ESI BILL WORKFLOW MIGRATION STARTED");
		logger.info("Total Records : {}", records.size());
		logger.info("========================================================");

		long startTime = System.currentTimeMillis();

		List<AugtxWfo> wfoBatch = new ArrayList<>(1000);
		List<AugtxWfoActivityLog> logBatch = new ArrayList<>(1000);
		List<AugtxWfoSecurity> securityBatch = new ArrayList<>(1000);

		int count = 0;

		for (TtIfmsExpenditureBillDetails bill : records) {

			try {

				count++;

				String wfoId = bill.getWfoid();

				// ===================== AUGTX_WFO =====================

				AugtxWfo wfo = new AugtxWfo();

				wfo.setWfoId(wfoId);
				wfo.setGroupId("GSIGROUP");

				wfo.setProcessId("ESIBILL");
				wfo.setProcessVersion(1);

				wfo.setBoDefnId("ESIBILLBO");
				wfo.setBoVersion(1);

				wfo.setStateId("APPROVED");
				wfo.setStateName("Approved");

				wfo.setActivityStatus("UNCLAIMED");
				wfo.setActivityId("APPROVE");
				wfo.setActivityName("Approve");

				wfo.setCreatedBy("ADMIN");

				wfo.setIsClosed("Y");

				wfo.setLastTouchedBy("ADMIN");
				wfo.setLastActivityPerformedBy("ADMIN");

				wfo.setCreationTime(bill.getCreatedOn());
				wfo.setEndOfLifeTime(bill.getCreatedOn());
				wfo.setUpdateTime(bill.getCreatedOn());

				wfoBatch.add(wfo);

				// ===================== AUGTX_WFOACTIVITYLOG =====================

				AugtxWfoActivityLog log = new AugtxWfoActivityLog();

				log.setWfoId(wfoId);
				log.setActivitySequence(3);

				log.setProcessId("ESIBILL");
				log.setProcessVersion(1);

				log.setStateId("APPROVAL_DDO");
				log.setStateName("Pending with DDO");

				log.setActivityId("APPROVE");
				log.setActivityName("Approve");

				log.setOutcomeId("APPROVED");
				log.setOutcomeName("Approved");

				log.setActivityOwner("ADMIN");

				log.setNextStateId("APPROVED");

				log.setSamplingDone("N");

				log.setActivityStartTime(bill.getCreatedOn());
				log.setActivityEndTime(bill.getCreatedOn());

				logBatch.add(log);

				// ===================== AUGTX_WFOSECURITY =====================

				AugtxWfoSecurity security = new AugtxWfoSecurity();

				security.setWfoId(wfoId);
				security.setOuId(bill.getOfficeId());
				security.setUserId("APPROVED");

				securityBatch.add(security);

				// ===================== BATCH SAVE =====================

				if (count % 1000 == 0) {

					augtxWfoRepository.saveAll(wfoBatch);
					activityLogRepository.saveAll(logBatch);
					augtxWfoSecurityRepository.saveAll(securityBatch);

					augtxWfoRepository.flush();
					activityLogRepository.flush();
					augtxWfoSecurityRepository.flush();

					entityManager.clear();

					wfoBatch.clear();
					logBatch.clear();
					securityBatch.clear();

					long elapsed = (System.currentTimeMillis() - startTime) / 1000;

					logger.info("Processed {} / {} records | Time Taken : {} sec", count, records.size(), elapsed);
				}

			} catch (Exception e) {

				logger.error("Error while processing WFOID : {}", bill.getWfoid(), e);
			}
		}

		// ===================== SAVE REMAINING =====================

		if (!wfoBatch.isEmpty()) {

			augtxWfoRepository.saveAll(wfoBatch);
			activityLogRepository.saveAll(logBatch);
			augtxWfoSecurityRepository.saveAll(securityBatch);

			augtxWfoRepository.flush();
			activityLogRepository.flush();
			augtxWfoSecurityRepository.flush();

			entityManager.clear();
		}

		long totalTime = (System.currentTimeMillis() - startTime) / 1000;

		logger.info("========================================================");
		logger.info("ESI BILL WORKFLOW MIGRATION COMPLETED");
		logger.info("Total Records Processed : {}", count);
		logger.info("Total Time Taken : {} Seconds", totalTime);
		logger.info("========================================================");
	}

	@Transactional
	public void updateExpAppNoAndExpenseType() {

		List<TtIfmsExpenditureBillDetails> records = ttIfmsExpenditureBillDetailsRepository.findNonPfmsRecords();

		logger.info("======================================");
		logger.info("EXP APP NO UPDATE STARTED");
		logger.info("Total Records : {}", records.size());
		logger.info("======================================");

		int count = 0;
		int sequence = 1;

		for (TtIfmsExpenditureBillDetails bill : records) {

			count++;

			try {

				Optional<BeamsExpBooking> bookingOpt = beamsExpBookingRepository.findByBillNo(bill.getBillNumber());

				if (!bookingOpt.isPresent()) {

					logger.warn("Booking not found for Bill Number : {}", bill.getBillNumber());
					continue;
				}

				BeamsExpBooking booking = bookingOpt.get();

				// Update Expense Type
				bill.setExpenditureType(booking.getBookingtype());

				// Generate EXP_APP_NO
				String expAppNo = String.format("EXP/BILL/NONPFMS/%s/%06d", booking.getFinyear(), sequence++);

				bill.setExpAppNo(expAppNo);

				if (count % 1000 == 0) {

					ttIfmsExpenditureBillDetailsRepository.saveAll(records);
					ttIfmsExpenditureBillDetailsRepository.flush();

					logger.info("Processed {} / {}", count, records.size());
				}

			} catch (Exception e) {

				logger.error("Error processing Bill Number : {}", bill.getBillNumber(), e);
			}
		}

		ttIfmsExpenditureBillDetailsRepository.saveAll(records);

		logger.info("======================================");
		logger.info("Update Completed");
		logger.info("Total Processed : {}", count);
		logger.info("======================================");
	}

	@Autowired
	private BeamsDeductionsRepository beamsDeductionsRepository;

	@Transactional
	public void saveBeamsDeduction(MultipartFile file) throws Exception {

		Workbook workbook = WorkbookFactory.create(file.getInputStream());

		Sheet sheet = workbook.getSheetAt(0);

		DataFormatter formatter = new DataFormatter();

		List<BeamsDeductions> list = new ArrayList<>();

		int BATCH_SIZE = 1000;

		for (int i = 1; i <= sheet.getLastRowNum(); i++) {

			Row row = sheet.getRow(i);

			if (row == null) {
				continue;
			}

			BeamsDeductions obj = new BeamsDeductions();

			obj.setPfmsUniqCode(formatter.formatCellValue(row.getCell(0)));

			String bemsExpId = formatter.formatCellValue(row.getCell(1));
			if (!bemsExpId.isEmpty()) {
				obj.setBemsEXPID(Integer.parseInt(bemsExpId));
			}

			obj.setGrantNo(formatter.formatCellValue(row.getCell(2)));
			obj.setFunctionHead(formatter.formatCellValue(row.getCell(3)));
			obj.setObjhead(formatter.formatCellValue(row.getCell(4)));
			obj.setCategory(formatter.formatCellValue(row.getCell(5)));

			String amount = formatter.formatCellValue(row.getCell(6));
			if (!amount.isEmpty()) {
				obj.setAmount(new BigDecimal(amount));
			}

			String dedRate = formatter.formatCellValue(row.getCell(7));
			if (!dedRate.isEmpty()) {
				obj.setDedRate(new BigDecimal(dedRate));
			}

			obj.setStatusPfms(formatter.formatCellValue(row.getCell(8)));

			String amountI = formatter.formatCellValue(row.getCell(9));
			if (!amountI.isEmpty()) {
				obj.setAmountI(new BigDecimal(amountI));
			}

			String amountC = formatter.formatCellValue(row.getCell(10));
			if (!amountC.isEmpty()) {
				obj.setAmountC(new BigDecimal(amountC));
			}

			String delMark = formatter.formatCellValue(row.getCell(11));
			if (!delMark.isEmpty()) {
				obj.setDelMark(delMark.equals("1"));
			}

			String amountDedCal = formatter.formatCellValue(row.getCell(13));
			if (!amountDedCal.isEmpty()) {
				obj.setAmountDedCal(new BigDecimal(amountDedCal));
			}

			obj.setRemark(formatter.formatCellValue(row.getCell(14)));
			obj.setDdoCode(formatter.formatCellValue(row.getCell(15)));

			list.add(obj);

			if (list.size() == BATCH_SIZE) {
				beamsDeductionsRepository.saveAll(list);
				list.clear();
			}
		}

		if (!list.isEmpty()) {
			beamsDeductionsRepository.saveAll(list);
		}

		workbook.close();
	}

	// private static final int BATCH_SIZE = 1000;
	@Autowired
	private BeneficialyPaymentRepository beneficialyPaymentRepository;

	@Transactional
	public void migrateBeneficialyPayment(MultipartFile file) throws Exception {

		Workbook workbook = WorkbookFactory.create(file.getInputStream());
		Sheet sheet = workbook.getSheetAt(0);

		DataFormatter formatter = new DataFormatter();

		List<BeneficialyPayment> batch = new ArrayList<>();

		int total = 0;

		for (int i = 1; i <= sheet.getLastRowNum(); i++) {

			Row row = sheet.getRow(i);

			if (row == null) {
				continue;
			}

			BeneficialyPayment payment = new BeneficialyPayment();

			payment.setPfmsUniqCode(formatter.formatCellValue(row.getCell(0)));

			String bankAcc = formatter.formatCellValue(row.getCell(1));
			if (!bankAcc.isBlank())
				payment.setBankAccountNo(bankAcc);

			String ifsc = formatter.formatCellValue(row.getCell(2));
			if (!ifsc.isBlank())
				payment.setIfscCode(ifsc);

			String grossAmount = formatter.formatCellValue(row.getCell(3));
			if (!grossAmount.isBlank())
				payment.setGrossAmount(new BigDecimal(grossAmount));

			String netAmount = formatter.formatCellValue(row.getCell(4));
			if (!netAmount.isBlank())
				payment.setNetAmount(new BigDecimal(netAmount));

			String bemsId = formatter.formatCellValue(row.getCell(5));
			if (!bemsId.isBlank())
				payment.setBemsID(Integer.parseInt(bemsId));

			payment.setRemarks(formatter.formatCellValue(row.getCell(6)));
			payment.setBankTransactionID(formatter.formatCellValue(row.getCell(7)));
			payment.setChequeNumber(formatter.formatCellValue(row.getCell(8)));

			if (row.getCell(9) != null && row.getCell(9).getCellType() == CellType.NUMERIC) {
				payment.setChequeDate(row.getCell(9).getDateCellValue());
			}

			String grossI = formatter.formatCellValue(row.getCell(10));
			if (!grossI.isBlank())
				payment.setGrossAmountI(new BigDecimal(grossI));

			String netI = formatter.formatCellValue(row.getCell(11));
			if (!netI.isBlank())
				payment.setNetAmountI(new BigDecimal(netI));

			String grossC = formatter.formatCellValue(row.getCell(12));
			if (!grossC.isBlank())
				payment.setGrossAmountC(new BigDecimal(grossC));

			String netC = formatter.formatCellValue(row.getCell(13));
			if (!netC.isBlank())
				payment.setNetAmountC(new BigDecimal(netC));

			payment.setUpdateBy(formatter.formatCellValue(row.getCell(14)));

			if (row.getCell(15) != null && row.getCell(15).getCellType() == CellType.NUMERIC) {
				payment.setUpdateDate(row.getCell(15).getDateCellValue());
			}

			String delMark = formatter.formatCellValue(row.getCell(16));
			if (!delMark.isBlank()) {
				payment.setDelMark(delMark.equalsIgnoreCase("1") || delMark.equalsIgnoreCase("true"));
			}

			String taxable = formatter.formatCellValue(row.getCell(17));
			if (!taxable.isBlank())
				payment.setTaxableAmount(new BigDecimal(taxable));

			payment.setInvoiceNo(formatter.formatCellValue(row.getCell(18)));

			String totalDed = formatter.formatCellValue(row.getCell(19));
			if (!totalDed.isBlank())
				payment.setTotDeductionAmount(new BigDecimal(totalDed));

			batch.add(payment);
			total++;

			if (batch.size() == BATCH_SIZE) {
				beneficialyPaymentRepository.saveAll(batch);
				beneficialyPaymentRepository.flush();
				batch.clear();
				logger.info("Inserted {} records", total);
			}
		}

		if (!batch.isEmpty()) {
			beneficialyPaymentRepository.saveAll(batch);
			beneficialyPaymentRepository.flush();
		}

		workbook.close();

		logger.info("Migration Completed. Total Records = {}", total);
	}

	@Autowired
	private BeamsExpRefundsRepository beamsExpRefundsRepository;

	;

	@Transactional
	public void migrateBeamsExpRefunds(MultipartFile file) throws Exception {

		Workbook workbook = WorkbookFactory.create(file.getInputStream());

		try {

			Sheet sheet = workbook.getSheetAt(0);

			DataFormatter formatter = new DataFormatter();

			List<BeamsExpRefunds> batch = new ArrayList<>();

			int total = 0;
			int successCount = 0;
			int errorCount = 0;

			for (int i = 1; i <= sheet.getLastRowNum(); i++) {

				Row row = sheet.getRow(i);

				if (row == null) {
					continue;
				}

				total++;

				try {

					BeamsExpRefunds refund = new BeamsExpRefunds();

					refund.setFinyear(formatter.formatCellValue(row.getCell(0)));
					refund.setGrantNo(formatter.formatCellValue(row.getCell(1)));
					refund.setMajorhdCode(formatter.formatCellValue(row.getCell(2)));
					refund.setSubmajorhdCode(formatter.formatCellValue(row.getCell(3)));
					refund.setMinorhdCode(formatter.formatCellValue(row.getCell(4)));
					refund.setSubhdCode(formatter.formatCellValue(row.getCell(5)));
					refund.setDetailhdCode(formatter.formatCellValue(row.getCell(6)));
					refund.setDdoCode(formatter.formatCellValue(row.getCell(7)));
					refund.setGroupId(formatter.formatCellValue(row.getCell(8)));
					refund.setObjCode(formatter.formatCellValue(row.getCell(9)));
					refund.setSubobjCode(formatter.formatCellValue(row.getCell(10)));
					refund.setSubSubobjCode(formatter.formatCellValue(row.getCell(11)));

					refund.setRefundI(parseBigDecimal(formatter.formatCellValue(row.getCell(12)), i, "refund_I"));
					refund.setRemarkI(formatter.formatCellValue(row.getCell(13)));

					refund.setRefundA(parseBigDecimal(formatter.formatCellValue(row.getCell(14)), i, "refund_A"));
					refund.setRemarkA(formatter.formatCellValue(row.getCell(15)));

					refund.setRefundF(parseBigDecimal(formatter.formatCellValue(row.getCell(16)), i, "refund_F"));
					refund.setRemarkF(formatter.formatCellValue(row.getCell(17)));

					refund.setFlagA(formatter.formatCellValue(row.getCell(18)));
					refund.setFlagF(formatter.formatCellValue(row.getCell(19)));

					refund.setExpCreatedId(
							parseInteger(formatter.formatCellValue(row.getCell(20)), i, "exp_created_id"));

					if (row.getCell(21) != null && row.getCell(21).getCellType() == CellType.NUMERIC) {
						refund.setFinalDate(getSafeDateCellValue(row.getCell(21), i, "final_date"));
					}

					if (row.getCell(22) != null && row.getCell(22).getCellType() == CellType.NUMERIC) {
						refund.setUpdateDate(getSafeDateCellValue(row.getCell(22), i, "update_date"));
					}

					refund.setUpdateBy(formatter.formatCellValue(row.getCell(23)));
					refund.setAcHead(formatter.formatCellValue(row.getCell(24)));
					refund.setBudgetCat(formatter.formatCellValue(row.getCell(25)));

					refund.setParentDdoCode(
							parseBigDecimal(formatter.formatCellValue(row.getCell(26)), i, "parent_ddo_code"));

					if (row.getCell(27) != null && row.getCell(27).getCellType() == CellType.NUMERIC) {
						refund.setChallanDate(getSafeDateCellValue(row.getCell(27), i, "challan_date"));
					}

					refund.setChallanNumber(formatter.formatCellValue(row.getCell(28)));
					refund.setBeneficial(formatter.formatCellValue(row.getCell(29)));
					refund.setBankName(formatter.formatCellValue(row.getCell(30)));
					refund.setIfscCode(formatter.formatCellValue(row.getCell(31)));
					refund.setDdcheqIfscCode(formatter.formatCellValue(row.getCell(32)));
					refund.setPaymentMode(formatter.formatCellValue(row.getCell(33)));
					refund.setChallanFor(formatter.formatCellValue(row.getCell(34)));
					refund.setChallanSource(formatter.formatCellValue(row.getCell(35)));
					refund.setBillNo(formatter.formatCellValue(row.getCell(36)));
					refund.setChequeNo(formatter.formatCellValue(row.getCell(37)));

					if (row.getCell(38) != null && row.getCell(38).getCellType() == CellType.NUMERIC) {
						refund.setChequeDate(getSafeDateCellValue(row.getCell(38), i, "cheque_date"));
					}

					refund.setInstrumentFinyear(formatter.formatCellValue(row.getCell(39)));
					refund.setRefundC(parseBigDecimal(formatter.formatCellValue(row.getCell(40)), i, "refund_C"));
					refund.setRemarkC(formatter.formatCellValue(row.getCell(41)));

					batch.add(refund);
					successCount++;

					if (batch.size() == BATCH_SIZE) {
						beamsExpRefundsRepository.saveAll(batch);
						// beamsExpRefundsRepository.flush();
						// batch.clear();
						logger.info("Inserted {} records", successCount);
					}

				} catch (Exception e) {
					errorCount++;
					logger.error("Error processing row {} : {}", i + 1, e.getMessage(), e);
				}
			}

			if (!batch.isEmpty()) {
				beamsExpRefundsRepository.saveAll(batch);
				// beamsExpRefundsRepository.flush();
			}

			logger.info("Migration Completed. Total Rows = {} | Success = {} | Errors = {}", total, successCount,
					errorCount);

		} finally {
			workbook.close();
		}
	}

	@Transactional
	public void migrateBeamsExpRefunds1(MultipartFile file) throws Exception {

		Workbook workbook = WorkbookFactory.create(file.getInputStream());

		try {

			Sheet sheet = workbook.getSheetAt(0);

			DataFormatter formatter = new DataFormatter();

			List<BeamsExpRefunds> batch = new ArrayList<>();

			int total = 0;
			int successCount = 0;
			int errorCount = 0;

			for (int i = 1; i <= sheet.getLastRowNum(); i++) {

				Row row = sheet.getRow(i);

				if (row == null) {
					continue;
				}

				total++;

				try {

					BeamsExpRefunds refund = new BeamsExpRefunds();

					// ---- indices below match the ACTUAL header row you provided ----
					// 0 finyear
					// 1 grant_no
					// 2 majorhd_code
					// 3 submajorhd_code
					// 4 minorhd_code
					// 5 subhd_code
					// 6 ddo_code <-- NOTE: no detailhd_code column in file
					// 7 group_id
					// 8 obj_code
					// 9 subobj_code
					// 10 sub_subobj_code
					// 11 refund_I
					// 12 remark_I
					// 13 refund_A
					// 14 remark_A
					// 15 refund_F
					// 16 remark_F
					// 17 flag_A
					// 18 flag_F
					// 19 exp_created_id
					// 20 final_date
					// 21 update_date
					// 22 update_by
					// 23 Ac_head
					// 24 budget_cat
					// 25 parent_ddo_code
					// 26 challan_date
					// 27 challan_number
					// 28 beneficial
					// 29 bank_name
					// 30 IFSC_CODE
					// 31 DDCHEQ_IFSCCODE
					// 32 Payment_mode
					// 33 Challan_for
					// 34 Challan_source
					// 35 Bill_no
					// 36 cheque_no
					// 37 cheque_date
					// 38 instrument_finyear
					// 39 refund_C
					// 40 remark_C

					refund.setFinyear(safeString(formatter.formatCellValue(row.getCell(0))));
					refund.setGrantNo(safeString(formatter.formatCellValue(row.getCell(1))));
					refund.setMajorhdCode(safeString(formatter.formatCellValue(row.getCell(2))));
					refund.setSubmajorhdCode(safeString(formatter.formatCellValue(row.getCell(3))));
					refund.setMinorhdCode(safeString(formatter.formatCellValue(row.getCell(4))));
					refund.setSubhdCode(safeString(formatter.formatCellValue(row.getCell(5))));

					// detailhd_code has no source column in this file — leaving unset/null.
					// refund.setDetailhdCode(null);

					refund.setDdoCode(safeString(formatter.formatCellValue(row.getCell(6))));
					refund.setGroupId(safeString(formatter.formatCellValue(row.getCell(7))));
					refund.setObjCode(safeString(formatter.formatCellValue(row.getCell(8))));
					refund.setSubobjCode(safeString(formatter.formatCellValue(row.getCell(9))));
					refund.setSubSubobjCode(safeString(formatter.formatCellValue(row.getCell(10))));

					refund.setRefundI(
							parseBigDecimal(safeString(formatter.formatCellValue(row.getCell(11))), i, "refund_I"));
					refund.setRemarkI(safeString(formatter.formatCellValue(row.getCell(12))));

					refund.setRefundA(
							parseBigDecimal(safeString(formatter.formatCellValue(row.getCell(13))), i, "refund_A"));
					refund.setRemarkA(safeString(formatter.formatCellValue(row.getCell(14))));

					refund.setRefundF(
							parseBigDecimal(safeString(formatter.formatCellValue(row.getCell(15))), i, "refund_F"));
					refund.setRemarkF(safeString(formatter.formatCellValue(row.getCell(16))));

					refund.setFlagA(safeString(formatter.formatCellValue(row.getCell(17))));
					refund.setFlagF(safeString(formatter.formatCellValue(row.getCell(18))));

					refund.setExpCreatedId(
							parseInteger(safeString(formatter.formatCellValue(row.getCell(19))), i, "exp_created_id"));

					if (row.getCell(20) != null && row.getCell(20).getCellType() == CellType.NUMERIC) {
						refund.setFinalDate(getSafeDateCellValue(row.getCell(20), i, "final_date"));
					}

					if (row.getCell(21) != null && row.getCell(21).getCellType() == CellType.NUMERIC) {
						refund.setUpdateDate(getSafeDateCellValue(row.getCell(21), i, "update_date"));
					}

					refund.setUpdateBy(safeString(formatter.formatCellValue(row.getCell(22))));
					refund.setAcHead(safeString(formatter.formatCellValue(row.getCell(23))));
					refund.setBudgetCat(safeString(formatter.formatCellValue(row.getCell(24))));

					refund.setParentDdoCode(parseBigDecimal(safeString(formatter.formatCellValue(row.getCell(25))), i,
							"parent_ddo_code"));

					if (row.getCell(26) != null && row.getCell(26).getCellType() == CellType.NUMERIC) {
						refund.setChallanDate(getSafeDateCellValue(row.getCell(26), i, "challan_date"));
					}

					refund.setChallanNumber(safeString(formatter.formatCellValue(row.getCell(27))));
					refund.setBeneficial(safeString(formatter.formatCellValue(row.getCell(28))));
					refund.setBankName(safeString(formatter.formatCellValue(row.getCell(29))));
					refund.setIfscCode(safeString(formatter.formatCellValue(row.getCell(30))));
					refund.setDdcheqIfscCode(safeString(formatter.formatCellValue(row.getCell(31))));
					refund.setPaymentMode(safeString(formatter.formatCellValue(row.getCell(32))));
					refund.setChallanFor(safeString(formatter.formatCellValue(row.getCell(33))));
					refund.setChallanSource(safeString(formatter.formatCellValue(row.getCell(34))));
					refund.setBillNo(safeString(formatter.formatCellValue(row.getCell(35))));
					refund.setChequeNo(safeString(formatter.formatCellValue(row.getCell(36))));

					if (row.getCell(37) != null && row.getCell(37).getCellType() == CellType.NUMERIC) {
						refund.setChequeDate(getSafeDateCellValue(row.getCell(37), i, "cheque_date"));
					}

					refund.setInstrumentFinyear(safeString(formatter.formatCellValue(row.getCell(38))));
					refund.setRefundC(
							parseBigDecimal(safeString(formatter.formatCellValue(row.getCell(39))), i, "refund_C"));
					refund.setRemarkC(safeString(formatter.formatCellValue(row.getCell(40))));

					batch.add(refund);
					successCount++;

					if (batch.size() == BATCH_SIZE) {
						beamsExpRefundsRepository.saveAll(batch);
						beamsExpRefundsRepository.flush();
						batch.clear();
						logger.info("Inserted {} records", successCount);
					}

				} catch (Exception e) {
					errorCount++;
					logger.error("Error processing row {} : {}", i + 1, e.getMessage(), e);
				}
			}

			if (!batch.isEmpty()) {
				beamsExpRefundsRepository.saveAll(batch);
				beamsExpRefundsRepository.flush();
			}

			logger.info("Migration Completed. Total Rows = {} | Success = {} | Errors = {}", total, successCount,
					errorCount);

		} finally {
			workbook.close();
		}
	}

	/**
	 * Treats blank strings and the literal text "NULL" (common in
	 * exported/CSV-derived data) as an actual null, so downstream parsing doesn't
	 * choke on them.
	 */
	private String safeString1(String value) {
		if (value == null) {
			return null;
		}
		String trimmed = value.trim();
		if (trimmed.isEmpty() || trimmed.equalsIgnoreCase("NULL")) {
			return null;
		}
		return trimmed;
	}

	private BigDecimal parseBigDecimal(String value, int rowIndex, String columnName) {

		if (value == null || value.isBlank()) {
			return null;
		}

		try {
			return new BigDecimal(value.replace(",", "").trim());
		} catch (NumberFormatException e) {
			logger.warn("Row {} | Column '{}' | Could not parse BigDecimal from value: '{}' — storing as null",
					rowIndex + 1, columnName, value);
			return null;
		}
	}

	private Integer parseInteger(String value, int rowIndex, String columnName) {

		if (value == null || value.isBlank()) {
			return null;
		}

		try {
			return Integer.parseInt(value.trim());
		} catch (NumberFormatException e) {
			logger.warn("Row {} | Column '{}' | Could not parse Integer from value: '{}' — storing as null",
					rowIndex + 1, columnName, value);
			return null;
		}
	}

	private static final int MIN_VALID_YEAR = 1900;
	private static final int MAX_VALID_YEAR = 9999;

	private Date getSafeDateCellValue(Cell cell, int rowIndex, String columnName) {

		if (cell == null || cell.getCellType() != CellType.NUMERIC) {
			return null;
		}

		try {
			Date date = cell.getDateCellValue();

			if (date == null) {
				return null;
			}

			Calendar cal = Calendar.getInstance();
			cal.setTime(date);
			int year = cal.get(Calendar.YEAR);

			if (year < MIN_VALID_YEAR || year > MAX_VALID_YEAR) {
				logger.warn("Row {} | Column '{}' | Invalid date year {} (raw cell numeric value={}) — storing as null",
						rowIndex + 1, columnName, year, cell.getNumericCellValue());
				return null;
			}

			return date;

		} catch (Exception e) {
			logger.warn("Row {} | Column '{}' | Could not read date cell value: {} — storing as null", rowIndex + 1,
					columnName, e.getMessage());
			return null;
		}
	}

	public void migrateBeamsExpRefundsData() {

		logger.info("==============================================");
		logger.info("BEAMS_EXP_REFUNDS TO IFMS MIGRATION STARTED");
		logger.info("==============================================");

		List<BeamsExpRefunds> records = beamsExpRefundsRepository.findAll();

		logger.info("Total Records Found : {}", records.size());

		if (records.isEmpty()) {
			logger.info("No records to process. Exiting.");
			return;
		}

		List<TtIfmsExpenditureBillDetails> ttList = new ArrayList<>(BATCH_SIZE);
		List<TlIfmsExpenditureBillDtl> tlList = new ArrayList<>(BATCH_SIZE);

		int count = 0;
		int successCount = 0;
		int errorCount = 0;
		int sequence = 1;

		for (BeamsExpRefunds refund : records) {

			try {

				count++;

				logger.info("Processing {}/{} | Refund Id : {} | Challan No : {}", count, records.size(),
						refund.getId(), refund.getChallanNumber());

				String wfoId = generateRefundWfoId(refund.getId());

				FinancialYearIFMS fin = financialYearRepo.findByYear(refund.getFinyear());

				if (fin == null) {
					logger.warn("Refund Id={} | No FinancialYearIFMS found for finYear='{}'", refund.getId(),
							refund.getFinyear());
				}

				// ---------------- TT ----------------

				TtIfmsExpenditureBillDetails tt = new TtIfmsExpenditureBillDetails();

				tt.setWfoid(wfoId);

				if (fin != null && fin.getFinId() != null) {
					tt.setFinId(String.valueOf(fin.getFinId()));
				}

				tt.setGrantNo(refund.getGrantNo());
				tt.setMajorhdCode(refund.getMajorhdCode());
				tt.setSubmajorhdCode(refund.getSubmajorhdCode());
				tt.setMinorhdCode(refund.getMinorhdCode());
				tt.setSubhdCode(refund.getSubhdCode());
				tt.setDetailHead(refund.getDetailhdCode());
				tt.setBudgetCategory(refund.getBudgetCat());
				tt.setDdoName(refund.getDdoCode());
				tt.setOfficeId(refund.getDdoCode());
				tt.setDetailHead(refund.getDetailhdCode());
				tt.setEmpgId(refund.getGroupId());
				tt.setParentDdoCode(refund.getParentDdoCode());
				if (refund.getFinalDate() != null) {
					tt.setCreatedOn(refund.getFinalDate());
				} else {
					tt.setCreatedOn(new Date());
				}

				if (refund.getParentDdoCode() != null) {
					tt.setParentDdoCode(refund.getParentDdoCode());
				}

				String expAppNo = String.format("EXP/CHALLAN/%s/%06d", refund.getFinyear(), sequence++);
				tt.setCreatedId(refund.getExpCreatedId());

				tt.setExpAppNo(expAppNo);
				tt.setCreatedId(refund.getExpCreatedId());
				ttList.add(tt);

				// ---------------- TL ----------------

				TlIfmsExpenditureBillDtl tl = new TlIfmsExpenditureBillDtl();

				// Using the refund row's own Id as the unique TL primary key
				tl.setExpenditureId(refund.getId() == null ? null : Long.valueOf(refund.getId()));
				tl.setWfoid(wfoId);

				tl.setObjCode(refund.getObjCode());
				tl.setSubObjCode(refund.getSubobjCode());
				tl.setSubSubobjCode(refund.getSubSubobjCode());

				tl.setBillNumber(refund.getChallanNumber());
				tl.setBillDate(formatDate(refund.getChallanDate()));

				if (fin != null && fin.getFinId() != null) {
					tl.setFinId(String.valueOf(fin.getFinId()));
				}
				tl.setDetailHead(refund.getDetailhdCode());

				tl.setGrantNo(refund.getGrantNo());
				tl.setMajorhdCode(refund.getMajorhdCode());
				tl.setSubmajorhdCode(refund.getSubmajorhdCode());
				tl.setMinorhdCode(refund.getMinorhdCode());
				tl.setSubhdCode(refund.getSubhdCode());
				tl.setDetailHead(refund.getDetailhdCode());
				tl.setDdoName(refund.getDdoCode());
				tl.setOfficeId(refund.getDdoCode());
				tl.setBudgetCategory(refund.getBudgetCat());
				tl.setRemarks(refund.getRemarkF());
				tl.setExpenseType("REFUND");
				tl.setEmpgId(refund.getGroupId());
				tl.setBeamsId(refund.getExpCreatedId());

				tl.setBankName(refund.getBankName());
				tl.setIfscCode(refund.getIfscCode());
				tl.setChallanFor(refund.getChallanFor());
				tl.setSanctionPaymentMode(refund.getPaymentMode());
				tl.setChallanDate(formatDate(refund.getChallanDate()));
				tl.setInstrumentFinYear(refund.getInstrumentFinyear());
//                tl.setInstrumentNo(refund.getChallanNumber());
				tl.setChallanDdNumber(refund.getChallanNumber());

				BigDecimal billAmount = refund.getRefundF() != null ? refund.getRefundC()
						: refund.getRefundA() != null ? refund.getRefundA() : refund.getRefundC();

			
					tl.setBillAmountEsi(refund.getRefundI());
				

				tlList.add(tl);

				successCount++;

				// Batch Save
				if (ttList.size() == BATCH_SIZE) {

					saveBatch(ttList, tlList);

					logger.info("Saved {} records", count);

					ttList.clear();
					tlList.clear();
				}

			} catch (Exception e) {

				errorCount++;
				logger.error("Error while processing Refund Id : {}", refund.getId(), e);
			}
		}

		if (!ttList.isEmpty()) {

			saveBatch(ttList, tlList);
		}

		logger.info("==============================================");
		logger.info("BEAMS_EXP_REFUNDS MIGRATION COMPLETED");
		logger.info("Total Processed : {} | Success : {} | Errors : {}", count, successCount, errorCount);
		logger.info("==============================================");
	}

	private String generateRefundWfoId(Integer refundId) {

		String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()); // 14 chars, fits VARCHAR2(50)
																						// safely

		String random = String.valueOf(ThreadLocalRandom.current().nextInt(100, 999));

		return "REFUNDCHALLAN" + timestamp + refundId + random;
	}

	@Autowired
	private TlIfmsExpenditureDeductionRepository tlIfmsExpenditureDeductionRepository;

	public void migratePfmsExpenditureData() {

		logger.info("==============================================");
		logger.info("BEAMS TO IFMS PFMS MIGRATION STARTED");
		logger.info("==============================================");

		List<BeamsExpBooking> records = beamsExpBookingRepository.findPfmsBookingsWithFullData();

		logger.info("Total Records Found : {}", records.size());

		if (records.isEmpty()) {
			logger.info("No records to process. Exiting.");
			return;
		}

		List<TtIfmsExpenditureBillDetails> ttList = new ArrayList<>(BATCH_SIZE);
		List<TlIfmsExpenditureBillDtl> tlList = new ArrayList<>(BATCH_SIZE);
		List<TlIfmsExpenditureDeduction> tlDeductionList = new ArrayList<>(BATCH_SIZE);

		int count = 0;
		int successCount = 0;
		int errorCount = 0;
		int sequence = 1;

		for (BeamsExpBooking booking : records) {

			try {

				count++;

				logger.info("Processing {}/{} | Booking Id : {} | Bill No : {}", count, records.size(), booking.getId(),
						booking.getBillNo());

				String wfoId = generatePfmsWfoId(booking.getId());

				FinancialYearIFMS fin = financialYearRepo.findByYear(booking.getFinyear());

				if (fin == null) {
					logger.warn("Booking Id={} | No FinancialYearIFMS found for finYear='{}'", booking.getId(),
							booking.getFinyear());
				}

				List<BeamsDeductions> deductions = beamsDeductionsRepository.findByBemsEXPID(booking.getExpCreatedId());

				List<BeamsSanctions> sanctionList = beamsSanctionsRepository.findByBemsEXPID(booking.getExpCreatedId());

				List<BeneficialyPayment> paymentList = beneficialyPaymentRepository
						.findByBemsID(booking.getExpCreatedId());

				BeamsSanctions sanctions = sanctionList.stream().max(Comparator
						.comparing(BeamsSanctions::getSanctionDate, Comparator.nullsFirst(Comparator.naturalOrder())))
						.orElse(null);

				if (sanctionList.size() > 1) {
					logger.warn("Booking Id={} | Found {} sanction rows for BemsEXPID={}, using latest by SanctionDate",
							booking.getId(), sanctionList.size(), booking.getExpCreatedId());
				}

				BeneficialyPayment payments = paymentList.stream().max(Comparator
						.comparing(BeneficialyPayment::getUpdateDate, Comparator.nullsFirst(Comparator.naturalOrder())))
						.orElse(null);

				if (paymentList.size() > 1) {
					logger.warn("Booking Id={} | Found {} payment rows for BemsID={}, using latest by Update_Date",
							booking.getId(), paymentList.size(), booking.getExpCreatedId());
				}

				// ---------------- TT ----------------

				TtIfmsExpenditureBillDetails tt = new TtIfmsExpenditureBillDetails();

				tt.setWfoid(wfoId);

				if (fin != null && fin.getFinId() != null) {
					tt.setFinId(String.valueOf(fin.getFinId()));
				}

				tt.setGrantNo(booking.getGrantNo());
				tt.setMajorhdCode(booking.getMajorhdCode());
				tt.setSubmajorhdCode(booking.getSubmajorhdCode());
				tt.setMinorhdCode(booking.getMinorhdCode());
				tt.setSubhdCode(booking.getSubhdCode());
				tt.setDetailHead(booking.getDetailhdCode());
				tt.setBudgetCategory(booking.getBudgetCat());
				tt.setDdoName(booking.getDdoCode());
//                tt.setBillNumber(booking.getBillNo());
//                tt.setBillDate(formatDate(booking.getBillDate()));
				tt.setOfficeId(booking.getDdoCode());
				tt.setCreatedOn(booking.getBillDate());
//                tt.setExpenditureType(booking.getBookingtype());
				tt.setEmpgId(booking.getGroupId());

				if (booking.getParentDdoCode() != null && !booking.getParentDdoCode().isBlank()) {
					try {
						tt.setParentDdoCode(new BigDecimal(booking.getParentDdoCode().trim()));
					} catch (NumberFormatException e) {
						logger.warn("Booking Id={} | Could not parse parentDdoCode '{}'", booking.getId(),
								booking.getParentDdoCode());
					}
				}

				String expAppNo = String.format("EXP/BILL/PFMS/%s/%06d", booking.getFinyear(), sequence++);

				tt.setExpAppNo(expAppNo);

				ttList.add(tt);

				// ---------------- TL ----------------

				TlIfmsExpenditureBillDtl tl = new TlIfmsExpenditureBillDtl();

				tl.setExpenditureId(booking.getId());
				tl.setWfoid(wfoId);

				tl.setObjCode(booking.getObjCode());
				tl.setSubObjCode(booking.getSubobjCode());
				tl.setSubSubobjCode(booking.getSubSubobjCode());

				tl.setBillNumber(booking.getBillNo());
				tl.setBillDate(formatDate(booking.getBillDate()));
				tl.setBillType("PFMS");

				if (fin != null && fin.getFinId() != null) {
					tl.setFinId(String.valueOf(fin.getFinId()));
				}

				tl.setGrantNo(booking.getGrantNo());
				tl.setMajorhdCode(booking.getMajorhdCode());
				tl.setSubmajorhdCode(booking.getSubmajorhdCode());
				tl.setMinorhdCode(booking.getMinorhdCode());
				tl.setSubhdCode(booking.getSubhdCode());
				tl.setDetailHead(booking.getDetailhdCode());
				tl.setDdoName(booking.getDdoCode());
				tl.setOfficeId(booking.getDdoCode());
				tl.setBudgetCategory(booking.getBudgetCat());
				tl.setRemarks(booking.getRemarkF());
//                tl.setExpenditureType(booking.getBookingtype());
				tl.setExpenseType(booking.getBookingtype());
				tl.setEmpgId(booking.getGroupId());

				tl.setCreatedOn(booking.getBillDate());
				tl.setParentDdoCode(booking.getParentDdoCode());
				tl.setPfmsStatus("SUCCESS");

				BigDecimal billAmount = booking.getExpF() != null ? booking.getExpF()
						: booking.getExpA() != null ? booking.getExpA() : booking.getExpI();

				if (billAmount != null) {
					// tl.setBillAmount(billAmount.toString());
					tl.setBillAmountEsi(billAmount);
				}

				// ---------------- Sanctions -> TL ----------------
				if (sanctions != null) {

					BeamsSanctions sanction = sanctions;

					tl.setSanctionNo(sanction.getSanctionNo());
					tl.setSanctionDate(formatDate(sanction.getSanctionDate()));

					if (sanction.getSanctionAmount() != null) {
						tl.setSanctionAmount(sanction.getSanctionAmount().toString());
					}

					tl.setSanctionBy(sanction.getCreatedBy());

					if (sanction.getPaymentMode() != null) {
						tl.setSanctionPaymentMode(String.valueOf(sanction.getPaymentMode()));
					}

					if (sanction.getSanctionType() != null) {
						tl.setSanctionType(String.valueOf(sanction.getSanctionType()));
					}

					tl.setIfdNumber(sanction.getIfdNumber());
					tl.setIfdDate(formatDate(sanction.getIfdDate()));
					tl.setBillStatus(sanction.getBillStatus());
				}

				// ---------------- Payment -> TL ----------------
				if (payments != null) {

					BeneficialyPayment payment = payments;

					tl.setBankAccount(payment.getBankAccountNo());
					tl.setIfscCode(payment.getIfscCode());

					if (payment.getGrossAmount() != null) {
						tl.setBillAmount(payment.getGrossAmount().toString());
					}

					if (payment.getNetAmount() != null) {
						tl.setNetAmount(payment.getNetAmount().toString());
					}

					if (payment.getTotDeductionAmount() != null) {
						tl.setTotDeductionAmount(payment.getTotDeductionAmount().toString());
					}

					tl.setVendorCode(payment.getPfmsUniqCode());
					tl.setInvoiceNo(payment.getInvoiceNo());
					tl.setFinalRemarks(payment.getRemarks());
				}

				tlList.add(tl);

				// ---------------- Deductions -> TL_DEDUCTION (one row per deduction)
				// ----------------
				for (BeamsDeductions d : deductions) {

					TlIfmsExpenditureDeduction ded = new TlIfmsExpenditureDeduction();

					ded.setDhId(BigDecimal.valueOf(d.getId()));
					ded.setWfoid(wfoId);
					ded.setDeductionHead(d.getObjhead());
					ded.setFunctionHead(d.getFunctionHead());
					ded.setDeductedAmount(d.getAmount());
					ded.setRate(d.getDedRate());
					ded.setDeductionAmount(d.getAmountDedCal());
					ded.setRemarks(d.getRemark());
					ded.setVendorId(String.valueOf(booking.getId()));

					tlDeductionList.add(ded);
				}

				successCount++;

				// Batch Save
				if (ttList.size() == BATCH_SIZE) {

					saveBatch(ttList, tlList, tlDeductionList);

					logger.info("Saved {} records", count);

					ttList.clear();
					tlList.clear();
					tlDeductionList.clear();
				}

			} catch (Exception e) {

				errorCount++;
				logger.error("Error while processing Booking Id : {}", booking.getId(), e);
			}
		}

		if (!ttList.isEmpty() || !tlDeductionList.isEmpty()) {

			saveBatch(ttList, tlList, tlDeductionList);
		}

		logger.info("==============================================");
		logger.info("PFMS MIGRATION COMPLETED");
		logger.info("Total Processed : {} | Success : {} | Errors : {}", count, successCount, errorCount);
		logger.info("==============================================");
	}

	public void migratePfmsExpenditureData1() {

		logger.info("==============================================");
		logger.info("BEAMS TO IFMS PFMS EXPENDITURE MIGRATION STARTED");
		logger.info("==============================================");

		List<PfmsExpenditureProjection> records = beamsExpBookingRepository.findPfmsBookingsWithFullData1();

		logger.info("Total Projection Records Found : {}", records.size());

		if (records.isEmpty()) {
			logger.info("No records to process. Exiting.");
			return;
		}

		// ---- Batch-fetch ALL deductions needed for this run, once ----
		Set<String> pfmsUniqCodes = records.stream().map(PfmsExpenditureProjection::getPaymentPfmsUniqCode)
				.filter(Objects::nonNull).collect(Collectors.toSet());

		logger.info("Fetching deductions for {} distinct PFMS unique codes", pfmsUniqCodes.size());

		List<BeamsDeductions> allDeductions = pfmsUniqCodes.isEmpty() ? Collections.emptyList()
				: beamsDeductionsRepository.findByPfmsUniqcodeIn(pfmsUniqCodes);

		Map<String, List<BeamsDeductions>> deductionsByKey = allDeductions.stream()
				.collect(Collectors.groupingBy(d -> d.getPfmsUniqCode() + "_" + d.getBemsEXPID()));

		logger.info("Total deduction rows preloaded : {}", allDeductions.size());

		// Group by the 10-column parent key -> one TT per group, one TL per projection
		// record
		Map<PfmsGroupKey, List<PfmsExpenditureProjection>> grouped = records.stream()
				.collect(Collectors.groupingBy(PfmsGroupKey::of, LinkedHashMap::new, Collectors.toList()));

		logger.info("Total Distinct Parent Groups : {}", grouped.size());

		// Free the flat list now that it's grouped — halves peak memory immediately
		records = null;

		List<TtIfmsExpenditureBillDetails> ttList = new ArrayList<>(BATCH_SIZE);
		List<TlIfmsExpenditureBillDtl> tlList = new ArrayList<>(BATCH_SIZE);
		List<TlIfmsExpenditureDeduction> tlDeductionList = new ArrayList<>(BATCH_SIZE);

		int groupCount = 0;
		int bookingCount = 0;
		int deductionCount = 0;
		int errorCount = 0;
		int sequence = 1;

		Iterator<Map.Entry<PfmsGroupKey, List<PfmsExpenditureProjection>>> groupIterator = grouped.entrySet()
				.iterator();

		while (groupIterator.hasNext()) {

			Map.Entry<PfmsGroupKey, List<PfmsExpenditureProjection>> entry = groupIterator.next();
			PfmsGroupKey key = entry.getKey();
			List<PfmsExpenditureProjection> groupRecords = entry.getValue();

			groupCount++;

			try {

				logger.info("Processing Group {}/{} | Key : {} | Records : {}", groupCount, grouped.size(), key,
						groupRecords.size());

				PfmsExpenditureProjection representative = groupRecords.get(0);

				String wfoId = generatePfmsWfoId(representative.getId());

				FinancialYearIFMS fin = financialYearRepo.findByYear(key.finyear());

				if (fin == null) {
					logger.warn("Group={} | No FinancialYearIFMS found for finYear='{}'", key, key.finyear());
				}

				// ---------------- TT ----------------

				TtIfmsExpenditureBillDetails tt = new TtIfmsExpenditureBillDetails();

				tt.setWfoid(wfoId);

				if (fin != null && fin.getFinId() != null) {
					tt.setFinId(String.valueOf(fin.getFinId()));
				}

				tt.setGrantNo(key.grantNo());
				tt.setMajorhdCode(key.majorhdCode());
				tt.setSubmajorhdCode(key.submajorhdCode());
				tt.setMinorhdCode(key.minorhdCode());
				tt.setSubhdCode(key.subhdCode());
				tt.setDetailHead(key.detailhdCode());
				tt.setBudgetCategory(key.budgetCat());
				tt.setDdoName(key.ddoCode());
				tt.setOfficeId(key.ddoCode());
				tt.setEmpgId(key.groupId());
				tt.setCreatedOn(representative.getBillDate());
				tt.setCreatedId(representative.getExpCreatedId());
				tt.setExpenditureType("ePayment");

				if (representative.getParentDdoCode() != null && !representative.getParentDdoCode().trim().isEmpty()) {
					try {
						tt.setParentDdoCode(new BigDecimal(representative.getParentDdoCode().trim()));
					} catch (NumberFormatException e) {
						logger.warn("Group={} | Could not parse parentDdoCode '{}'", key,
								representative.getParentDdoCode());
					}
				}

				String expAppNo = String.format("EXP/BILL/PFMS/%s/%06d", key.finyear(), sequence++);

				tt.setExpAppNo(expAppNo);

				ttList.add(tt);

				// ---------------- TL (one per projection record in the group) ----------------

				for (PfmsExpenditureProjection record : groupRecords) {

					bookingCount++;

					TlIfmsExpenditureBillDtl tl = new TlIfmsExpenditureBillDtl();

					tl.setExpenditureId(record.getId());
					tl.setWfoid(wfoId);

					tl.setObjCode(record.getObjCode());
					tl.setSubObjCode(record.getSubobjCode());
					tl.setSubSubobjCode(record.getSubSubobjCode());

					tl.setBillNumber(record.getBillNo());
					tl.setBillDate(formatDate(record.getBillDate()));

					if (fin != null && fin.getFinId() != null) {
						tl.setFinId(String.valueOf(fin.getFinId()));
					}

					tl.setGrantNo(record.getGrantNo());
					tl.setMajorhdCode(record.getMajorhdCode());
					tl.setSubmajorhdCode(record.getSubmajorhdCode());
					tl.setMinorhdCode(record.getMinorhdCode());
					tl.setSubhdCode(record.getSubhdCode());
					tl.setDetailHead(record.getDetailhdCode());
					tl.setDdoName(record.getDdoCode());
					tl.setOfficeId(record.getParentDdoCode());
					tl.setBudgetCategory(record.getBudgetCat());
					tl.setRemarks(record.getRemarkF());
					tl.setExpenseType(record.getBookingtype());
					tl.setEmpgId(record.getGroupId());

					tl.setCreatedOn(record.getBillDate());
					tl.setParentDdoCode(record.getParentDdoCode());
					tl.setPfmsStatus("Y");

					BigDecimal billAmount = record.getExpF() != null ? record.getExpF()
							: record.getExpA() != null ? record.getExpA() : record.getExpI();

					if (billAmount != null) {
						tl.setBillAmountEsi(billAmount);
					}

					tl.setSanctionNo(record.getSanctionNo());
					tl.setSanctionDate(formatDate(record.getSanctionDate()));

					if (record.getSanctionAmount() != null) {
						tl.setSanctionAmount(record.getSanctionAmount().toString());
					}

					tl.setSanctionBy(record.getCreatedBy());

					if (record.getPaymentMode() != null) {
						tl.setSanctionPaymentMode(String.valueOf(record.getPaymentMode()));
					}

					if (record.getSanctionType() != null) {
						tl.setSanctionType(String.valueOf(record.getSanctionType()));
					}

					tl.setIfdNumber(record.getIfdNumber());
					tl.setIfdDate(formatDate(record.getIfdDate()));
					tl.setBillStatus(record.getBillStatus());

					tl.setBankAccount(record.getBankAccountNo());
					tl.setIfscCode(record.getIfscCode());

					if (record.getNetAmount() != null) {
						tl.setNetAmount(record.getNetAmount().toString());
					}

					if (record.getTotDeductionAmount() != null) {
						tl.setTotDeductionAmount(record.getTotDeductionAmount().toString());
					}

					tl.setVendorCode(record.getPaymentPfmsUniqCode());
					tl.setInvoiceNo(record.getInvoiceNo());
					tl.setFinalRemarks(record.getRemarks());

					tlList.add(tl);

					// ---------------- Deductions -> TL_DEDUCTION (in-memory lookup, no DB call)
					// ----------------
					String lookupKey = record.getPaymentPfmsUniqCode() + "_" + record.getBemsId();

					List<BeamsDeductions> deductions = deductionsByKey.getOrDefault(lookupKey, Collections.emptyList());

					for (BeamsDeductions d : deductions) {
						deductionCount++;

						TlIfmsExpenditureDeduction ded = new TlIfmsExpenditureDeduction();
						ded.setDhId(BigDecimal.valueOf(d.getId()));
						ded.setWfoid(wfoId);
						ded.setDeductionHead(d.getObjhead());
						ded.setFunctionHead(d.getFunctionHead());
						ded.setDeductedAmount(d.getAmount());
						ded.setRate(d.getDedRate());
						ded.setDeductionAmount(d.getAmountDedCal());
						ded.setRemarks(d.getRemark());
						ded.setVendorId(String.valueOf(record.getId()));

						tlDeductionList.add(ded);
					}

					if (bookingCount % 100 == 0) {
						logger.info("Processed TL Records : {} | Deduction Records : {}", bookingCount, deductionCount);
					}
				}

				// Batch Save
				if (tlList.size() >= BATCH_SIZE) {

					savePfmsExpenditureBatch(ttList, tlList, tlDeductionList);

					logger.info("Batch saved | Groups : {} | TL : {} | Deductions : {}", groupCount, bookingCount,
							deductionCount);

					ttList.clear();
					tlList.clear();
					tlDeductionList.clear();
				}

			} catch (Exception e) {

				errorCount++;
				logger.error("Error while processing PFMS group : {}", key, e);
			} finally {
				// Free this group's data now that it's processed
				groupIterator.remove();
			}
		}

		if (!ttList.isEmpty() || !tlList.isEmpty() || !tlDeductionList.isEmpty()) {
			savePfmsExpenditureBatch(ttList, tlList, tlDeductionList);
		}

		logger.info("==============================================");
		logger.info("PFMS EXPENDITURE MIGRATION COMPLETED");
		logger.info("Total Parent Groups (TT) : {}", groupCount);
		logger.info("Total Expenditure TL      : {}", bookingCount);
		logger.info("Total Deduction TL        : {}", deductionCount);
		logger.info("Groups Failed             : {}", errorCount);
		logger.info("==============================================");
	}

	@Transactional
	public void savePfmsExpenditureBatch(List<TtIfmsExpenditureBillDetails> ttList,
			List<TlIfmsExpenditureBillDtl> tlList, List<TlIfmsExpenditureDeduction> deductionList) {

		if (!ttList.isEmpty()) {
			ttIfmsExpenditureBillDetailsRepository.saveAll(ttList);
		}

		if (!tlList.isEmpty()) {
			tlIfmsExpenditureBillDtlRepository.saveAll(tlList);
		}

		if (!deductionList.isEmpty()) {
			tlIfmsExpenditureDeductionRepository.saveAll(deductionList);
		}

		entityManager.flush();
		entityManager.clear();
	}

	@Transactional
	public void saveBatch(List<TtIfmsExpenditureBillDetails> ttList, List<TlIfmsExpenditureBillDtl> tlList,
			List<TlIfmsExpenditureDeduction> tlDeductionList) {

		ttIfmsExpenditureBillDetailsRepository.saveAll(ttList);

		tlIfmsExpenditureBillDtlRepository.saveAll(tlList);

		tlIfmsExpenditureDeductionRepository.saveAll(tlDeductionList);

		entityManager.flush();

		entityManager.clear();
	}

	private static final int FETCH_BATCH_SIZE = 2000;
	private static final int SAVE_BATCH_SIZE = 500;
	private static final int ORACLE_IN_BATCH_SIZE = 900;

	public void migratePfmsExpenditureData2() {

		logger.info("==============================================");
		logger.info("BEAMS TO IFMS PFMS EXPENDITURE MIGRATION STARTED");
		logger.info("==============================================");

		long lastId = 0L;

		long totalFetched = 0L;
		long totalBookings = 0L;
		long totalDeductions = 0L;
		long totalGroups = 0L;
		long failedGroups = 0L;

		int sequence = 1;

		while (true) {

			logger.info("Fetching batch | lastId={} | batchSize={}", lastId, FETCH_BATCH_SIZE);

			// =========================================================
			// FETCH ONLY 2000 RECORDS
			// =========================================================

			List<PfmsExpenditureProjection> records = beamsExpBookingRepository.findPfmsBookingsBatch2(lastId,
					FETCH_BATCH_SIZE);

			if (records == null || records.isEmpty()) {

				logger.info("No more records found.");

				break;
			}

			totalFetched += records.size();

			logger.info("Fetched {} records | Total fetched={}", records.size(), totalFetched);

			/*
			 * IMPORTANT: Capture last ID BEFORE records becomes null.
			 */
			long currentBatchLastId = records.get(records.size() - 1).getId();

			logger.info("Current batch ID range: {} -> {}", records.get(0).getId(), currentBatchLastId);

			// =========================================================
			// FETCH DEDUCTIONS ONLY FOR CURRENT 2000 RECORDS
			// =========================================================

			Set<String> pfmsUniqCodes = records.stream().map(PfmsExpenditureProjection::getPaymentPfmsUniqCode)
					.filter(Objects::nonNull).map(String::trim).filter(s -> !s.isEmpty()).collect(Collectors.toSet());

			logger.info("Distinct PFMS unique codes in batch={}", pfmsUniqCodes.size());

			// =========================================================
			// FETCH DEDUCTIONS ONLY FOR CURRENT 2000 RECORDS
			// Oracle allows maximum 1000 expressions in an IN clause.
			// Therefore, split PFMS unique codes into batches of 900.
			// =========================================================

			List<BeamsDeductions> allDeductions = new ArrayList<>();

			if (!pfmsUniqCodes.isEmpty()) {

				List<String> pfmsCodeList = new ArrayList<>(pfmsUniqCodes);

				for (int i = 0; i < pfmsCodeList.size(); i += ORACLE_IN_BATCH_SIZE) {

					int end = Math.min(i + ORACLE_IN_BATCH_SIZE, pfmsCodeList.size());

					List<String> deductionBatch = pfmsCodeList.subList(i, end);

					logger.info("Fetching deductions | batchStart={} | batchEnd={} | batchSize={}", i, end,
							deductionBatch.size());

					List<BeamsDeductions> batchDeductions = beamsDeductionsRepository
							.findByPfmsUniqcodeIn(deductionBatch);

					if (batchDeductions != null && !batchDeductions.isEmpty()) {

						allDeductions.addAll(batchDeductions);
					}
				}
			}

			logger.info("Deductions fetched for batch={}", allDeductions.size());

			// =========================================================
			// CREATE DEDUCTION LOOKUP
			// =========================================================

			Map<String, List<BeamsDeductions>> deductionsByKey = allDeductions.stream()
					.collect(Collectors.groupingBy(d -> safeTrim(d.getPfmsUniqCode()) + "_" + d.getBemsEXPID()));

			// =========================================================
			// GROUP ONLY CURRENT 2000 RECORDS
			// =========================================================

			Map<PfmsGroupKey, List<PfmsExpenditureProjection>> grouped = records.stream()
					.collect(Collectors.groupingBy(PfmsGroupKey::of, LinkedHashMap::new, Collectors.toList()));

			logger.info("Parent groups in current batch={}", grouped.size());

			/*
			 * grouped contains references to records, so we can release the direct
			 * reference.
			 */
			records = null;

			// =========================================================
			// BATCH ENTITY LISTS
			// =========================================================

			List<TtIfmsExpenditureBillDetails> ttList = new ArrayList<>(SAVE_BATCH_SIZE);

			List<TlIfmsExpenditureBillDtl> tlList = new ArrayList<>(SAVE_BATCH_SIZE);

			List<TlIfmsExpenditureDeduction> tlDeductionList = new ArrayList<>(SAVE_BATCH_SIZE);

			// =========================================================
			// PROCESS GROUPS
			// =========================================================

			for (Map.Entry<PfmsGroupKey, List<PfmsExpenditureProjection>> entry : grouped.entrySet()) {

				PfmsGroupKey key = entry.getKey();

				List<PfmsExpenditureProjection> groupRecords = entry.getValue();

				totalGroups++;

				try {

					logger.debug("Processing Group={} | Records={}", key, groupRecords.size());

					// =================================================
					// REPRESENTATIVE
					// =================================================

					PfmsExpenditureProjection representative = groupRecords.get(0);

					String wfoId = generatePfmsWfoId(representative.getId());

					// =================================================
					// FINANCIAL YEAR
					// =================================================

					FinancialYearIFMS fin = financialYearRepo.findByYear(key.finyear());

					String finId = null;

					if (fin != null && fin.getFinId() != null) {

						finId = String.valueOf(fin.getFinId());
					}

					// =================================================
					// TT - PARENT
					// =================================================

					TtIfmsExpenditureBillDetails tt = new TtIfmsExpenditureBillDetails();

					tt.setWfoid(wfoId);
					tt.setFinId(finId);

					tt.setGrantNo(key.grantNo());
					tt.setMajorhdCode(key.majorhdCode());
					tt.setSubmajorhdCode(key.submajorhdCode());
					tt.setMinorhdCode(key.minorhdCode());
					tt.setSubhdCode(key.subhdCode());
					tt.setDetailHead(key.detailhdCode());
					tt.setBudgetCategory(key.budgetCat());
					tt.setDdoName(key.ddoCode());
					tt.setOfficeId(key.ddoCode());
					tt.setEmpgId(key.groupId());

					tt.setCreatedOn(representative.getBillDate());

					tt.setCreatedId(representative.getExpCreatedId());

					tt.setExpenditureType("ePayment");
					//tt.setBeamsId(representative.getExpCreatedId());

					// =================================================
					// PARENT DDO CODE
					// =================================================

					if (representative.getParentDdoCode() != null
							&& !representative.getParentDdoCode().trim().isEmpty()) {

						try {

							tt.setParentDdoCode(new BigDecimal(representative.getParentDdoCode().trim()));

						} catch (NumberFormatException e) {

							logger.warn("Invalid parentDdoCode={} | group={}", representative.getParentDdoCode(), key);
						}
					}

					// =================================================
					// EXP APP NUMBER
					// =================================================

					String expAppNo = String.format("EXP/BILL/PFMS/%s/%06d", key.finyear(), sequence++);

					tt.setExpAppNo(expAppNo);

					ttList.add(tt);

					// =================================================
					// TL - CHILD
					// =================================================

					for (PfmsExpenditureProjection record : groupRecords) {

						totalBookings++;

						TlIfmsExpenditureBillDtl tl = new TlIfmsExpenditureBillDtl();

						tl.setExpenditureId(record.getId());
						tl.setWfoid(wfoId);

						tl.setObjCode(record.getObjCode());

						tl.setSubObjCode(record.getSubobjCode());

						tl.setSubSubobjCode(record.getSubSubobjCode());

						tl.setBillNumber(record.getBillNo());

						tl.setBillDate(formatDate(record.getBillDate()));

						tl.setFinId(finId);

						tl.setGrantNo(record.getGrantNo());

						tl.setMajorhdCode(record.getMajorhdCode());

						tl.setSubmajorhdCode(record.getSubmajorhdCode());

						tl.setMinorhdCode(record.getMinorhdCode());

						tl.setSubhdCode(record.getSubhdCode());

						tl.setDetailHead(record.getDetailhdCode());

						tl.setDdoName(record.getDdoCode());

						tl.setOfficeId(record.getParentDdoCode());

						tl.setBudgetCategory(record.getBudgetCat());

						tl.setRemarks(record.getRemarkF());

						tl.setExpenseType(record.getBookingtype());

						tl.setEmpgId(record.getGroupId());

						tl.setCreatedOn(record.getBillDate());

						tl.setParentDdoCode(record.getParentDdoCode());

						tl.setPfmsStatus("Y");
						
						tl.setBeamsId(record.getExpCreatedId());

						// =================================================
						// BILL AMOUNT
						// =================================================

						BigDecimal billAmount = record.getExpF() != null ? record.getExpF()
								: record.getExpA() != null ? record.getExpA() : record.getExpI();

						if (billAmount != null) {
							tl.setBillAmountEsi(record.getExpF());
						}
						tl.setBillAmount(String.valueOf(record.getExpI()));

						// =================================================
						// SANCTION
						// =================================================

						tl.setSanctionNo(record.getSanctionNo());

						tl.setSanctionDate(formatDate(record.getSanctionDate()));

						if (record.getSanctionAmount() != null) {

							tl.setSanctionAmount(record.getSanctionAmount().toString());
						}

						tl.setSanctionBy(record.getCreatedBy());

						if (record.getPaymentMode() != null) {

							tl.setSanctionPaymentMode(String.valueOf(record.getPaymentMode()));
						}

						if (record.getSanctionType() != null) {

							tl.setSanctionType(String.valueOf(record.getSanctionType()));
						}

						// =================================================
						// IFD
						// =================================================

						tl.setIfdNumber(record.getIfdNumber());

						tl.setIfdDate(formatDate(record.getIfdDate()));

						tl.setBillStatus(record.getBillStatus());

						// =================================================
						// BANK
						// =================================================

						tl.setBankAccount(record.getBankAccountNo());

						tl.setIfscCode(record.getIfscCode());

						// =================================================
						// AMOUNTS
						// =================================================

						if (record.getNetAmount() != null) {

							tl.setNetAmount(record.getNetAmount().toString());
						}

						if (record.getTotDeductionAmount() != null) {

							tl.setTotDeductionAmount(record.getTotDeductionAmount().toString());
						}

						// =================================================
						// PAYMENT
						// =================================================

						tl.setVendorCode(record.getPaymentPfmsUniqCode());

						tl.setInvoiceNo(record.getInvoiceNo());

						tl.setFinalRemarks(record.getRemarks());

						tlList.add(tl);

						// =================================================
						// DEDUCTIONS
						// =================================================

						String lookupKey = safeTrim(record.getPaymentPfmsUniqCode()) + "_" + record.getBemsId();
						if (totalBookings <= 10) {
							logger.info("DEBUG lookupKey='{}' | mapSize={} | sampleMapKeys={}", lookupKey,
									deductionsByKey.size(), deductionsByKey.keySet().stream().limit(5).toList());
						}

						List<BeamsDeductions> deductions = beamsDeductionsRepository
								.findByPfmsUniqcodeAndBemsExpId(record.getPaymentPfmsUniqCode(), record.getBemsId());

						for (BeamsDeductions d : deductions) {

							totalDeductions++;

							TlIfmsExpenditureDeduction ded = new TlIfmsExpenditureDeduction();
							ded.setDhId(BigDecimal.valueOf(d.getId()));
							ded.setWfoid(wfoId);
							ded.setDeductionHead(d.getObjhead());
							ded.setFunctionHead(d.getFunctionHead());
							ded.setDeductedAmount(d.getAmount());
							ded.setRate(d.getDedRate());
							ded.setDeductionAmount(d.getAmountDedCal());
							ded.setRemarks(d.getRemark());
							ded.setVendorId(String.valueOf(record.getId()));

							tlDeductionList.add(ded);
						}
						// =================================================
						// SAVE
						// =================================================

						if (tlList.size() >= SAVE_BATCH_SIZE) {

							savePfmsExpenditureBatch(ttList, tlList, tlDeductionList);

							logger.info("Save batch completed | " + "Fetched={} | TL={} | Deductions={}", totalFetched,
									totalBookings, totalDeductions);

							ttList.clear();
							tlList.clear();
							tlDeductionList.clear();
						}
					}

				} catch (Exception e) {

					failedGroups++;

					logger.error("Error processing PFMS group={}", key, e);
				}
			}

			// =========================================================
			// SAVE REMAINING RECORDS
			// =========================================================

			if (!ttList.isEmpty() || !tlList.isEmpty() || !tlDeductionList.isEmpty()) {

				savePfmsExpenditureBatch1(ttList, tlList, tlDeductionList);
			}

			// =========================================================
			// RELEASE BATCH MEMORY
			// =========================================================

			ttList.clear();
			tlList.clear();
			tlDeductionList.clear();

			grouped.clear();

			deductionsByKey.clear();
			allDeductions.clear();
			pfmsUniqCodes.clear();

			// =========================================================
			// MOVE TO NEXT 2000 RECORDS
			// =========================================================

			lastId = currentBatchLastId;

			logger.info("Batch completed | Moving lastId to {}", lastId);

			// Explicitly allow GC to reclaim the current batch.
			// Do NOT call System.gc() here.
		}

		// =============================================================
		// FINAL LOG
		// =============================================================

		logger.info("==============================================");
		logger.info("PFMS EXPENDITURE MIGRATION COMPLETED");
		logger.info("Total Source Records : {}", totalFetched);
		logger.info("Total Parent Groups  : {}", totalGroups);
		logger.info("Total TL Records     : {}", totalBookings);
		logger.info("Total Deductions     : {}", totalDeductions);
		logger.info("Groups Failed        : {}", failedGroups);
		logger.info("==============================================");
	}

	public void migratePfmsExpenditureData5() {

		logger.info("==============================================");
		logger.info("BEAMS TO IFMS PFMS EXPENDITURE MIGRATION STARTED");
		logger.info("==============================================");

		long lastId = 0L;

		long totalFetched = 0L;
		long totalBookings = 0L;
		long totalGroups = 0L;
		long failedGroups = 0L;

		int sequence = 1;

		// finance year cache (avoids one DB call per group)
		Map<String, FinancialYearIFMS> finCache = new HashMap<>();

		while (true) {

			logger.info("Fetching batch | lastId={} | batchSize={}", lastId, FETCH_BATCH_SIZE);

			List<BeamsExpBooking> records = beamsExpBookingRepository.findPfmsBookingsBatch6(lastId,
					FETCH_BATCH_SIZE);

			if (records == null || records.isEmpty()) {

				logger.info("No more records found.");

				break;
			}

			totalFetched += records.size();

			logger.info("Fetched {} records | Total fetched={}", records.size(), totalFetched);

			long currentBatchLastId = records.get(records.size() - 1).getId();

			logger.info("Current batch ID range: {} -> {}", records.get(0).getId(), currentBatchLastId);

			// ---------------- GROUP CURRENT BATCH ----------------

			Map<NonPfmsGroupKey, List<BeamsExpBooking>> grouped = records.stream()
					.collect(Collectors.groupingBy(NonPfmsGroupKey::of, LinkedHashMap::new, Collectors.toList()));

			logger.info("Parent groups in current batch={}", grouped.size());

			records = null;

			List<TtIfmsExpenditureBillDetails> ttList = new ArrayList<>(SAVE_BATCH_SIZE);
			List<TlIfmsExpenditureBillDtl> tlList = new ArrayList<>(SAVE_BATCH_SIZE);

			// stays empty: keeps the existing save-method signatures unchanged
			List<TlIfmsExpenditureDeduction> tlDeductionList = new ArrayList<>();

			// ---------------- PROCESS GROUPS ----------------

			for (Map.Entry<NonPfmsGroupKey, List<BeamsExpBooking>> entry : grouped.entrySet()) {

				NonPfmsGroupKey key = entry.getKey();
				List<BeamsExpBooking> groupRecords = entry.getValue();

				totalGroups++;

				try {

					BeamsExpBooking representative = groupRecords.get(0);

					String wfoId = generatePfmsWfoId(representative.getId());

					FinancialYearIFMS fin = finCache.computeIfAbsent(key.finyear(),
							y -> financialYearRepo.findByYear(y));

					String finId = (fin != null && fin.getFinId() != null) ? String.valueOf(fin.getFinId()) : null;

					// ---------- TT (parent) ----------

					TtIfmsExpenditureBillDetails tt = new TtIfmsExpenditureBillDetails();

					tt.setWfoid(wfoId);
					tt.setFinId(finId);

					tt.setGrantNo(key.grantNo());
					tt.setMajorhdCode(key.majorhdCode());
					tt.setSubmajorhdCode(key.submajorhdCode());
					tt.setMinorhdCode(key.minorhdCode());
					tt.setSubhdCode(key.subhdCode());
					tt.setDetailHead(key.detailhdCode());
					tt.setBudgetCategory(key.budgetCat());
					tt.setDdoName(key.ddoCode());
					tt.setOfficeId(key.ddoCode());
					tt.setEmpgId(key.groupId());

					tt.setCreatedOn(representative.getBillDate());
					tt.setCreatedId(representative.getExpCreatedId());
					tt.setExpenditureType("ePayment");

					if (representative.getParentDdoCode() != null
							&& !representative.getParentDdoCode().trim().isEmpty()) {
						try {
							tt.setParentDdoCode(new BigDecimal(representative.getParentDdoCode().trim()));
						} catch (NumberFormatException e) {
							logger.warn("Invalid parentDdoCode={} | group={}", representative.getParentDdoCode(),
									key);
						}
					}

					tt.setExpAppNo(String.format("EXP/BILL/PFMS/%s/%06d", key.finyear(), sequence++));

					ttList.add(tt);

					// ---------- TL (children, same wfoid) ----------

					for (BeamsExpBooking record : groupRecords) {

						totalBookings++;

						TlIfmsExpenditureBillDtl tl = new TlIfmsExpenditureBillDtl();

						tl.setExpenditureId(record.getId());
						tl.setWfoid(wfoId);

						tl.setObjCode(record.getObjCode());
						tl.setSubObjCode(record.getSubobjCode());
						tl.setSubSubobjCode(record.getSubSubobjCode());

						tl.setBillNumber(record.getBillNo());
						tl.setBillDate(formatDate(record.getBillDate()));

						tl.setFinId(finId);

						tl.setGrantNo(record.getGrantNo());
						tl.setMajorhdCode(record.getMajorhdCode());
						tl.setSubmajorhdCode(record.getSubmajorhdCode());
						tl.setMinorhdCode(record.getMinorhdCode());
						tl.setSubhdCode(record.getSubhdCode());
						tl.setDetailHead(record.getDetailhdCode());

						tl.setDdoName(record.getDdoCode());
						tl.setOfficeId(record.getParentDdoCode());
						tl.setBudgetCategory(record.getBudgetCat());
						tl.setRemarks(record.getRemarkF());
						tl.setExpenseType(record.getBookingtype());
						tl.setEmpgId(record.getGroupId());
						tl.setCreatedOn(record.getBillDate());
						tl.setParentDdoCode(record.getParentDdoCode());

						tl.setPfmsStatus("Y");
						tl.setBeamsId(record.getExpCreatedId());

						BigDecimal billAmount = record.getExpF() != null ? record.getExpF()
								: record.getExpA() != null ? record.getExpA() : record.getExpI();

							tl.setBillAmountEsi(record.getExpF());
						

						tl.setBillAmount(String.valueOf(record.getExpI()));

						tlList.add(tl);

						if (tlList.size() >= SAVE_BATCH_SIZE) {

							savePfmsExpenditureBatch(ttList, tlList, tlDeductionList);

							logger.info("Save batch completed | Fetched={} | TL={}", totalFetched, totalBookings);

							ttList.clear();
							tlList.clear();
							tlDeductionList.clear();
						}
					}

				} catch (Exception e) {

					failedGroups++;

					logger.error("Error processing PFMS group={}", key, e);
				}
			}

			// ---------------- SAVE REMAINING ----------------

			if (!ttList.isEmpty() || !tlList.isEmpty()) {

				savePfmsExpenditureBatch1(ttList, tlList, tlDeductionList);
			}

			ttList.clear();
			tlList.clear();
			tlDeductionList.clear();
			grouped.clear();

			lastId = currentBatchLastId;

			logger.info("Batch completed | Moving lastId to {}", lastId);
		}

		logger.info("==============================================");
		logger.info("PFMS EXPENDITURE MIGRATION COMPLETED");
		logger.info("Total Source Records : {}", totalFetched);
		logger.info("Total Parent Groups  : {}", totalGroups);
		logger.info("Total TL Records     : {}", totalBookings);
		logger.info("Groups Failed        : {}", failedGroups);
		logger.info("==============================================");
	}
	public void migratePfmsExpenditureData31() {
		 
		logger.info("==============================================");
		logger.info("BEAMS TO IFMS PFMS EXPENDITURE MIGRATION STARTED");
		logger.info("==============================================");
 
		long lastId = 0L; // now the last COMPLETE expCreatedId processed
 
		long totalFetched = 0L;
		long totalBookings = 0L;
		long totalDeductions = 0L;
		long totalGroups = 0L;
		long failedGroups = 0L;
 
		int sequence = 1;
 
		int fetchSize = FETCH_BATCH_SIZE; // CHANGED: can grow if one expCreatedId is bigger than a batch
 
		// CHANGED: finance year cache (was one DB call per group)
		Map<String, FinancialYearIFMS> finCache = new HashMap<>();
 
		while (true) {
 
			logger.info("Fetching batch | lastId={} | batchSize={}", lastId, fetchSize);
 
			List<PfmsExpenditureProjection> records = beamsExpBookingRepository.findPfmsBookingsBatch1(lastId,
					fetchSize);
 
			if (records == null || records.isEmpty()) {
 
				logger.info("No more records found.");
 
				break;
			}
 
			totalFetched += records.size();
 
			logger.info("Fetched {} records | Total fetched={}", records.size(), totalFetched);
 
			// =========================================================
			// CHANGED: DON'T SPLIT A GROUP ACROSS TWO BATCHES
			// The query returns rows ordered by expCreatedId and cuts at batchSize, so the
			// LAST expCreatedId in the batch may be incomplete. Hold it back for the next
			// fetch (the next query starts after the last COMPLETE expCreatedId).
			// =========================================================
 
			boolean lastPage = records.size() < fetchSize;
 
			if (!lastPage) {
 
				Integer lastGroupId = records.get(records.size() - 1).getExpCreatedId();
 
				List<PfmsExpenditureProjection> completeOnly = records.stream()
						.filter(r -> !Objects.equals(lastGroupId, r.getExpCreatedId()))
						.collect(Collectors.toList());
 
				if (completeOnly.isEmpty()) {
					// one single expCreatedId fills the whole batch -> re-fetch with a bigger batch
					fetchSize = fetchSize * 2;
					totalFetched -= records.size(); // will be counted again on re-fetch
					logger.warn("expCreatedId {} fills the whole batch, retrying with batchSize={}", lastGroupId,
							fetchSize);
					continue;
				}
 
				records = completeOnly;
			}
 
			fetchSize = FETCH_BATCH_SIZE;
 
			/*
			 * IMPORTANT: Capture last expCreatedId BEFORE records becomes null.
			 * (CHANGED: was getId())
			 */
			long currentBatchLastId = records.get(records.size() - 1).getExpCreatedId();
 
			logger.info("Current batch expCreatedId range: {} -> {}", records.get(0).getExpCreatedId(),
					currentBatchLastId);
 
			// =========================================================
			// FETCH DEDUCTIONS ONLY FOR CURRENT BATCH
			// =========================================================
 
			Set<String> pfmsUniqCodes = records.stream().map(PfmsExpenditureProjection::getPaymentPfmsUniqCode)
					.filter(Objects::nonNull).map(String::trim).filter(s -> !s.isEmpty()).collect(Collectors.toSet());
 
			logger.info("Distinct PFMS unique codes in batch={}", pfmsUniqCodes.size());
 
			// Oracle allows max 1000 expressions in IN -> split into batches of 900
			List<BeamsDeductions> allDeductions = new ArrayList<>();
 
			if (!pfmsUniqCodes.isEmpty()) {
 
				List<String> pfmsCodeList = new ArrayList<>(pfmsUniqCodes);
 
				for (int i = 0; i < pfmsCodeList.size(); i += ORACLE_IN_BATCH_SIZE) {
 
					int end = Math.min(i + ORACLE_IN_BATCH_SIZE, pfmsCodeList.size());
 
					List<String> deductionBatch = pfmsCodeList.subList(i, end);
 
					logger.info("Fetching deductions | batchStart={} | batchEnd={} | batchSize={}", i, end,
							deductionBatch.size());
 
					List<BeamsDeductions> batchDeductions = beamsDeductionsRepository
							.findByPfmsUniqcodeIn(deductionBatch);
 
					if (batchDeductions != null && !batchDeductions.isEmpty()) {
 
						allDeductions.addAll(batchDeductions);
					}
				}
			}
 
			logger.info("Deductions fetched for batch={}", allDeductions.size());
 
			Map<String, List<BeamsDeductions>> deductionsByKey = allDeductions.stream()
					.collect(Collectors.groupingBy(d -> safeTrim(d.getPfmsUniqCode()) + "_" + d.getBemsEXPID()));
 
			// =========================================================
			// CHANGED: GROUP BY ONLY expCreatedId (was PfmsGroupKey, 10 columns)
			// =========================================================
 
			Map<Integer, List<PfmsExpenditureProjection>> grouped = records.stream()
					.filter(r -> r.getExpCreatedId() != null)
					.collect(Collectors.groupingBy(PfmsExpenditureProjection::getExpCreatedId, LinkedHashMap::new,
							Collectors.toList()));
 
			logger.info("Parent groups in current batch={}", grouped.size());
 
			records = null;
 
			List<TtIfmsExpenditureBillDetails> ttList = new ArrayList<>(SAVE_BATCH_SIZE);
			List<TlIfmsExpenditureBillDtl> tlList = new ArrayList<>(SAVE_BATCH_SIZE);
			List<TlIfmsExpenditureDeduction> tlDeductionList = new ArrayList<>(SAVE_BATCH_SIZE);
 
			// =========================================================
			// PROCESS GROUPS
			// =========================================================
 
			for (Map.Entry<Integer, List<PfmsExpenditureProjection>> entry : grouped.entrySet()) {
 
				Integer expCreatedId = entry.getKey(); // CHANGED
 
				List<PfmsExpenditureProjection> groupRecords = entry.getValue();
 
				totalGroups++;
 
				try {
 
					logger.debug("Processing expCreatedId={} | Records={}", expCreatedId, groupRecords.size());
 
					// CHANGED: all TT common data now comes from the representative
					PfmsExpenditureProjection representative = groupRecords.get(0);
 
					String wfoId = generatePfmsWfoId(representative.getId());
 
					String finyear = representative.getFinyear();
 
					FinancialYearIFMS fin = finCache.computeIfAbsent(finyear, y -> financialYearRepo.findByYear(y));
 
					String finId = null;
 
					if (fin != null && fin.getFinId() != null) {
 
						finId = String.valueOf(fin.getFinId());
					}
 
					// ---------------- TT - PARENT ----------------
 
					TtIfmsExpenditureBillDetails tt = new TtIfmsExpenditureBillDetails();
 
					tt.setWfoid(wfoId);
					tt.setFinId(finId);
 
					tt.setGrantNo(representative.getGrantNo());
					tt.setMajorhdCode(representative.getMajorhdCode());
					tt.setSubmajorhdCode(representative.getSubmajorhdCode());
					tt.setMinorhdCode(representative.getMinorhdCode());
					tt.setSubhdCode(representative.getSubhdCode());
					tt.setDetailHead(representative.getDetailhdCode());
					tt.setBudgetCategory(representative.getBudgetCat());
					tt.setDdoName(representative.getDdoCode());
					tt.setOfficeId(representative.getDdoCode());
					tt.setEmpgId(representative.getGroupId());
 
					tt.setCreatedOn(representative.getBillDate());
 
					tt.setCreatedId(representative.getExpCreatedId());
 
					tt.setExpenditureType("ePayment");
 
					if (representative.getParentDdoCode() != null
							&& !representative.getParentDdoCode().trim().isEmpty()) {
 
						try {
 
							tt.setParentDdoCode(new BigDecimal(representative.getParentDdoCode().trim()));
 
						} catch (NumberFormatException e) {
 
							logger.warn("Invalid parentDdoCode={} | expCreatedId={}", representative.getParentDdoCode(),
									expCreatedId);
						}
					}
 
					String expAppNo = String.format("EXP/BILL/PFMS/%s/%06d", finyear, sequence++);
 
					tt.setExpAppNo(expAppNo);
 
					ttList.add(tt);
 
					// ---------------- TL - CHILD ----------------
 
					for (PfmsExpenditureProjection record : groupRecords) {
 
						totalBookings++;
 
						TlIfmsExpenditureBillDtl tl = new TlIfmsExpenditureBillDtl();
 
						tl.setExpenditureId(record.getId());
						tl.setWfoid(wfoId);
 
						tl.setObjCode(record.getObjCode());
						tl.setSubObjCode(record.getSubobjCode());
						tl.setSubSubobjCode(record.getSubSubobjCode());
 
						tl.setBillNumber(record.getBillNo());
						tl.setBillDate(formatDate(record.getBillDate()));
 
						tl.setFinId(finId);
 
						tl.setGrantNo(record.getGrantNo());
						tl.setMajorhdCode(record.getMajorhdCode());
						tl.setSubmajorhdCode(record.getSubmajorhdCode());
						tl.setMinorhdCode(record.getMinorhdCode());
						tl.setSubhdCode(record.getSubhdCode());
						tl.setDetailHead(record.getDetailhdCode());
 
						tl.setDdoName(record.getDdoCode());
						tl.setOfficeId(record.getParentDdoCode());
						tl.setBudgetCategory(record.getBudgetCat());
						tl.setRemarks(record.getRemarkF());
						tl.setExpenseType(record.getBookingtype());
						tl.setEmpgId(record.getGroupId());
						tl.setCreatedOn(record.getBillDate());
						tl.setParentDdoCode(record.getParentDdoCode());
						tl.setPfmsStatus("Y");
						tl.setBeamsId(record.getExpCreatedId());
 
						BigDecimal billAmount = record.getExpF() != null ? record.getExpF()
								: record.getExpA() != null ? record.getExpA() : record.getExpI();
 
						if (billAmount != null) {
							tl.setBillAmountEsi(record.getGrossAmount());
						}
 
						// SANCTION
						tl.setSanctionNo(record.getSanctionNo());
						tl.setSanctionDate(formatDate(record.getSanctionDate()));
 
						if (record.getSanctionAmount() != null) {
							tl.setSanctionAmount(record.getSanctionAmount().toString());
						}
 
						tl.setSanctionBy(record.getCreatedBy());
 
						if (record.getPaymentMode() != null) {
							tl.setSanctionPaymentMode(String.valueOf(record.getPaymentMode()));
						}
 
						if (record.getSanctionType() != null) {
							tl.setSanctionType(String.valueOf(record.getSanctionType()));
						}
 
						// IFD
						tl.setIfdNumber(record.getIfdNumber());
						tl.setIfdDate(formatDate(record.getIfdDate()));
						tl.setBillStatus(record.getBillStatus());
 
						// BANK
						tl.setBankAccount(record.getBankAccountNo());
						tl.setIfscCode(record.getIfscCode());
 
						// AMOUNTS
						if (record.getNetAmount() != null) {
							tl.setNetAmount(record.getNetAmount().toString());
						}
 
						if (record.getTotDeductionAmount() != null) {
							tl.setTotDeductionAmount(record.getTotDeductionAmount().toString());
						}
 
						// PAYMENT
						tl.setVendorCode(record.getPaymentPfmsUniqCode());
						tl.setInvoiceNo(record.getInvoiceNo());
						tl.setFinalRemarks(record.getRemarks());
 
						tlList.add(tl);
 
						// DEDUCTIONS (unchanged)
						String lookupKey = safeTrim(record.getPaymentPfmsUniqCode()) + "_" + record.getBemsId();
						if (totalBookings <= 10) {
							logger.info("DEBUG lookupKey='{}' | mapSize={} | sampleMapKeys={}", lookupKey,
									deductionsByKey.size(), deductionsByKey.keySet().stream().limit(5).toList());
						}
 
						List<BeamsDeductions> deductions = beamsDeductionsRepository
								.findByPfmsUniqcodeAndBemsExpId(record.getPaymentPfmsUniqCode(), record.getBemsId());
 
						for (BeamsDeductions d : deductions) {
 
							totalDeductions++;
 
							TlIfmsExpenditureDeduction ded = new TlIfmsExpenditureDeduction();
							ded.setDhId(BigDecimal.valueOf(d.getId()));
							ded.setWfoid(wfoId);
							ded.setDeductionHead(d.getObjhead());
							ded.setFunctionHead(d.getFunctionHead());
							ded.setDeductedAmount(d.getAmount());
							ded.setRate(d.getDedRate());
							ded.setDeductionAmount(d.getAmountDedCal());
							ded.setRemarks(d.getRemark());
							ded.setVendorId(String.valueOf(record.getId()));
 
							tlDeductionList.add(ded);
						}
 
						// SAVE
						if (tlList.size() >= SAVE_BATCH_SIZE) {
 
							savePfmsExpenditureBatch(ttList, tlList, tlDeductionList);
 
							logger.info("Save batch completed | " + "Fetched={} | TL={} | Deductions={}", totalFetched,
									totalBookings, totalDeductions);
 
							ttList.clear();
							tlList.clear();
							tlDeductionList.clear();
						}
					}
 
				} catch (Exception e) {
 
					failedGroups++;
 
					logger.error("Error processing PFMS expCreatedId={}", expCreatedId, e);
				}
			}
 
			// SAVE REMAINING RECORDS
			if (!ttList.isEmpty() || !tlList.isEmpty() || !tlDeductionList.isEmpty()) {
 
				savePfmsExpenditureBatch1(ttList, tlList, tlDeductionList);
			}
 
			// RELEASE BATCH MEMORY
			ttList.clear();
			tlList.clear();
			tlDeductionList.clear();
 
			grouped.clear();
 
			deductionsByKey.clear();
			allDeductions.clear();
			pfmsUniqCodes.clear();
 
			// MOVE TO NEXT BATCH (last COMPLETE expCreatedId)
			lastId = currentBatchLastId;
 
			logger.info("Batch completed | Moving lastId to {}", lastId);
 
			if (lastPage) {
				break; // CHANGED: nothing was held back, so there is nothing left to fetch
			}
		}
 
		logger.info("==============================================");
		logger.info("PFMS EXPENDITURE MIGRATION COMPLETED");
		logger.info("Total Source Records : {}", totalFetched);
		logger.info("Total Parent Groups  : {}", totalGroups);
		logger.info("Total TL Records     : {}", totalBookings);
		logger.info("Total Deductions     : {}", totalDeductions);
		logger.info("Groups Failed        : {}", failedGroups);
		logger.info("==============================================");
	}
 
	
	
	
	private String safeTrim(String s) {
		return s == null ? "" : s.trim();
	}

	@Transactional(propagation = Propagation.REQUIRES_NEW)
	public void savePfmsExpenditureBatch1(List<TtIfmsExpenditureBillDetails> ttList,
			List<TlIfmsExpenditureBillDtl> tlList, List<TlIfmsExpenditureDeduction> deductionList) {

		if (!ttList.isEmpty()) {
			ttIfmsExpenditureBillDetailsRepository.saveAll(ttList);
		}

		if (!tlList.isEmpty()) {
			tlIfmsExpenditureBillDtlRepository.saveAll(tlList);
		}

		if (!deductionList.isEmpty()) {
			tlIfmsExpenditureDeductionRepository.saveAll(deductionList);
		}

		entityManager.flush();
		entityManager.clear();
	}

	public void migratePfmsExpenditureData3() {

		logger.info("==============================================");
		logger.info("BEAMS TO IFMS PFMS EXPENDITURE MIGRATION STARTED");
		logger.info("==============================================");

		long lastId = 0L;

		long totalFetched = 0L;
		long totalBookings = 0L;
		long totalGroups = 0L;
		long failedGroups = 0L;

		int sequence = 1;

		while (true) {

			logger.info("Fetching batch | lastId={} | batchSize={}", lastId, FETCH_BATCH_SIZE);

			// =========================================================
			// FETCH ONLY 2000 RECORDS
			// =========================================================

			List<PfmsExpenditureProjection> records = beamsExpBookingRepository.findPfmsBookingsBatch(lastId,
					FETCH_BATCH_SIZE);

			if (records == null || records.isEmpty()) {
				logger.info("No more records found.");
				break;
			}

			totalFetched += records.size();

			logger.info("Fetched {} records | Total fetched={}", records.size(), totalFetched);

			long currentBatchLastId = records.get(records.size() - 1).getId();

			logger.info("Current batch ID range: {} -> {}", records.get(0).getId(), currentBatchLastId);

			// =========================================================
			// GROUP ONLY CURRENT 2000 RECORDS
			// =========================================================

			Map<PfmsGroupKey, List<PfmsExpenditureProjection>> grouped = records.stream()
					.collect(Collectors.groupingBy(PfmsGroupKey::of, LinkedHashMap::new, Collectors.toList()));

			logger.info("Parent groups in current batch={}", grouped.size());

			records = null;

			// =========================================================
			// BATCH ENTITY LISTS
			// =========================================================

			List<TtIfmsExpenditureBillDetails> ttList = new ArrayList<>(SAVE_BATCH_SIZE);
			List<TlIfmsExpenditureBillDtl> tlList = new ArrayList<>(SAVE_BATCH_SIZE);

			// =========================================================
			// PROCESS GROUPS
			// =========================================================

			for (Map.Entry<PfmsGroupKey, List<PfmsExpenditureProjection>> entry : grouped.entrySet()) {

				PfmsGroupKey key = entry.getKey();
				List<PfmsExpenditureProjection> groupRecords = entry.getValue();

				totalGroups++;

				try {

					logger.debug("Processing Group={} | Records={}", key, groupRecords.size());

					PfmsExpenditureProjection representative = groupRecords.get(0);

					String wfoId = generatePfmsWfoId(representative.getId());

					FinancialYearIFMS fin = financialYearRepo.findByYear(key.finyear());

					String finId = null;

					if (fin != null && fin.getFinId() != null) {
						finId = String.valueOf(fin.getFinId());
					}

					// ---------------- TT ----------------

					TtIfmsExpenditureBillDetails tt = new TtIfmsExpenditureBillDetails();

					tt.setWfoid(wfoId);
					tt.setFinId(finId);

					tt.setGrantNo(key.grantNo());
					tt.setMajorhdCode(key.majorhdCode());
					tt.setSubmajorhdCode(key.submajorhdCode());
					tt.setMinorhdCode(key.minorhdCode());
					tt.setSubhdCode(key.subhdCode());
					tt.setDetailHead(key.detailhdCode());
					tt.setBudgetCategory(key.budgetCat());
					tt.setDdoName(key.ddoCode());
					tt.setOfficeId(key.ddoCode());
					tt.setEmpgId(key.groupId());

					tt.setCreatedOn(representative.getBillDate());
					tt.setCreatedId(representative.getExpCreatedId());
					tt.setExpenditureType("ePayment");

					if (representative.getParentDdoCode() != null
							&& !representative.getParentDdoCode().trim().isEmpty()) {
						try {
							tt.setParentDdoCode(new BigDecimal(representative.getParentDdoCode().trim()));
						} catch (NumberFormatException e) {
							logger.warn("Invalid parentDdoCode={} | group={}", representative.getParentDdoCode(), key);
						}
					}

					String expAppNo = String.format("EXP/BILL/PFMS/%s/%06d", key.finyear(), sequence++);

					tt.setExpAppNo(expAppNo);

					ttList.add(tt);

					// ---------------- TL ----------------

					for (PfmsExpenditureProjection record : groupRecords) {

						totalBookings++;

						TlIfmsExpenditureBillDtl tl = new TlIfmsExpenditureBillDtl();

						tl.setExpenditureId(record.getId());
						tl.setWfoid(wfoId);

						tl.setObjCode(record.getObjCode());
						tl.setSubObjCode(record.getSubobjCode());
						tl.setSubSubobjCode(record.getSubSubobjCode());

						tl.setBillNumber(record.getBillNo());
						tl.setBillDate(formatDate(record.getBillDate()));

						tl.setFinId(finId);

						tl.setGrantNo(record.getGrantNo());
						tl.setMajorhdCode(record.getMajorhdCode());
						tl.setSubmajorhdCode(record.getSubmajorhdCode());
						tl.setMinorhdCode(record.getMinorhdCode());
						tl.setSubhdCode(record.getSubhdCode());
						tl.setDetailHead(record.getDetailhdCode());
						tl.setDdoName(record.getDdoCode());
						tl.setOfficeId(record.getParentDdoCode());
						tl.setBudgetCategory(record.getBudgetCat());
						tl.setRemarks(record.getRemarkF());
						tl.setExpenseType(record.getBookingtype());
						tl.setEmpgId(record.getGroupId());

						tl.setCreatedOn(record.getBillDate());
						tl.setParentDdoCode(record.getParentDdoCode());
						tl.setPfmsStatus("Y");

						BigDecimal billAmount = record.getExpF() != null ? record.getExpF()
								: record.getExpA() != null ? record.getExpA() : record.getExpI();

						if (billAmount != null) {
							tl.setBillAmountEsi(billAmount);
						}

						tl.setSanctionNo(record.getSanctionNo());
						tl.setSanctionDate(formatDate(record.getSanctionDate()));

						if (record.getSanctionAmount() != null) {
							tl.setSanctionAmount(record.getSanctionAmount().toString());
						}

						tl.setSanctionBy(record.getCreatedBy());

						if (record.getPaymentMode() != null) {
							tl.setSanctionPaymentMode(String.valueOf(record.getPaymentMode()));
						}

						if (record.getSanctionType() != null) {
							tl.setSanctionType(String.valueOf(record.getSanctionType()));
						}

						tl.setIfdNumber(record.getIfdNumber());
						tl.setIfdDate(formatDate(record.getIfdDate()));
						tl.setBillStatus(record.getBillStatus());

						tl.setBankAccount(record.getBankAccountNo());
						tl.setIfscCode(record.getIfscCode());

						if (record.getNetAmount() != null) {
							tl.setNetAmount(record.getNetAmount().toString());
						}

						if (record.getTotDeductionAmount() != null) {
							tl.setTotDeductionAmount(record.getTotDeductionAmount().toString());
						}

						tl.setVendorCode(record.getPaymentPfmsUniqCode());
						tl.setInvoiceNo(record.getInvoiceNo());
						tl.setFinalRemarks(record.getRemarks());

						tlList.add(tl);

						// =================================================
						// SAVE
						// =================================================

						if (tlList.size() >= SAVE_BATCH_SIZE) {

							savePfmsExpenditureBatch2(ttList, tlList);

							logger.info("Save batch completed | Fetched={} | TL={}", totalFetched, totalBookings);

							ttList.clear();
							tlList.clear();
						}
					}

				} catch (Exception e) {

					failedGroups++;
					logger.error("Error processing PFMS group={}", key, e);
				}
			}

			// =========================================================
			// SAVE REMAINING RECORDS
			// =========================================================

			if (!ttList.isEmpty() || !tlList.isEmpty()) {
				savePfmsExpenditureBatch2(ttList, tlList);
			}

			ttList.clear();
			tlList.clear();
			grouped.clear();

			lastId = currentBatchLastId;

			logger.info("Batch completed | Moving lastId to {}", lastId);
		}

		// =============================================================
		// FINAL LOG
		// =============================================================

		logger.info("==============================================");
		logger.info("PFMS EXPENDITURE MIGRATION COMPLETED");
		logger.info("Total Source Records : {}", totalFetched);
		logger.info("Total Parent Groups  : {}", totalGroups);
		logger.info("Total TL Records     : {}", totalBookings);
		logger.info("Groups Failed        : {}", failedGroups);
		logger.info("==============================================");
	}

	@Transactional(propagation = Propagation.REQUIRES_NEW)
	public void savePfmsExpenditureBatch2(List<TtIfmsExpenditureBillDetails> ttList,
			List<TlIfmsExpenditureBillDtl> tlList) {

		if (!ttList.isEmpty()) {
			ttIfmsExpenditureBillDetailsRepository.saveAll(ttList);
		}

		if (!tlList.isEmpty()) {
			tlIfmsExpenditureBillDtlRepository.saveAll(tlList);
		}

		entityManager.flush();
		entityManager.clear();
	}

	private String generatePfmsWfoId(Long bookingId) {

		String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()); // 14 chars, safe under
																						// VARCHAR2(50)

		String random = String.valueOf(ThreadLocalRandom.current().nextInt(100, 999));

		return "EXPENDITURE" + timestamp + bookingId + random;
	}

	@Autowired
	private PfmsEisDataRepository pfmsEisDataRepository;

	@Transactional
	public void migratePfmsEisData(MultipartFile file) throws Exception {

		Workbook workbook = WorkbookFactory.create(file.getInputStream());

		try {

			Sheet sheet = workbook.getSheetAt(0);
			DataFormatter formatter = new DataFormatter();

			List<PfmsEisData> batch = new ArrayList<>();

			int total = 0;
			int successCount = 0;
			int errorCount = 0;

			for (int i = 1; i <= sheet.getLastRowNum(); i++) {

				Row row = sheet.getRow(i);

				if (row == null) {
					continue;
				}

				total++;

				try {

					PfmsEisData data = new PfmsEisData();

					data.setFinancialYear(formatter.formatCellValue(row.getCell(0)));
					data.setDdoCode(formatter.formatCellValue(row.getCell(1)));
					data.setSanctionNumber(formatter.formatCellValue(row.getCell(2)));

					// SanctionDate
					if (row.getCell(3) != null && row.getCell(3).getCellType() == CellType.NUMERIC) {
						data.setSanctionDate(getSafeDateCellValue(row.getCell(3), i, "SanctionDate"));
					}

					data.setSanctionAmount(
							parseBigDecimal(formatter.formatCellValue(row.getCell(4)), i, "SanctionAmount"));

					data.setBillNumber(formatter.formatCellValue(row.getCell(5)));

					// BillDate
					if (row.getCell(6) != null && row.getCell(6).getCellType() == CellType.NUMERIC) {
						data.setBillDate(getSafeDateCellValue(row.getCell(6), i, "BillDate"));
					}

					data.setVoucherNumber(formatter.formatCellValue(row.getCell(7)));

					// VoucherDate
					if (row.getCell(8) != null && row.getCell(8).getCellType() == CellType.NUMERIC) {
						data.setVoucherDate(getSafeDateCellValue(row.getCell(8), i, "VoucherDate"));
					}

					data.setExtBillNumber(formatter.formatCellValue(row.getCell(9)));
					data.setGrantNo(formatter.formatCellValue(row.getCell(10)));
					data.setFuncHeadNo(formatter.formatCellValue(row.getCell(11)));
					data.setObjectCode(formatter.formatCellValue(row.getCell(12)));
					data.setCategoryCode(formatter.formatCellValue(row.getCell(13)));

					data.setAccountingHeadAmount(
							parseBigDecimal(formatter.formatCellValue(row.getCell(14)), i, "AccountingHeadAmount"));

					// LoadDate
					if (row.getCell(15) != null && row.getCell(15).getCellType() == CellType.NUMERIC) {
						data.setLoadDate(getSafeDateCellValue(row.getCell(15), i, "LoadDate"));
					}

					// bit column
					String integrated = formatter.formatCellValue(row.getCell(16));
					data.setIbemsIntegrated("1".equals(integrated) || "true".equalsIgnoreCase(integrated));

					data.setIbemsId(parseInteger(formatter.formatCellValue(row.getCell(17)), i, "IbemsId"));

					data.setUpdatedBy(formatter.formatCellValue(row.getCell(18)));

					// createDate
					if (row.getCell(19) != null && row.getCell(19).getCellType() == CellType.NUMERIC) {
						data.setCreateDate(getSafeDateCellValue(row.getCell(19), i, "createDate"));
					}

					// updated_date
					if (row.getCell(20) != null && row.getCell(20).getCellType() == CellType.NUMERIC) {
						data.setUpdatedDate(getSafeDateCellValue(row.getCell(20), i, "updated_date"));
					}

					data.setId(parseInteger(formatter.formatCellValue(row.getCell(21)), i, "ID"));
					// Don't set ID because it is IDENTITY in SQL Server

					batch.add(data);
					successCount++;

					if (batch.size() == BATCH_SIZE) {
						pfmsEisDataRepository.saveAll(batch);
						batch.clear();
						logger.info("{} records inserted.", successCount);
					}

				} catch (Exception e) {
					errorCount++;
					logger.error("Error processing row {} : {}", i + 1, e.getMessage(), e);
				}
			}

			if (!batch.isEmpty()) {
				pfmsEisDataRepository.saveAll(batch);
				batch.clear();
			}

			logger.info("Migration Completed. Total={} Success={} Error={}", total, successCount, errorCount);

		} finally {
			workbook.close();
		}
	}

	@Autowired
	private PfmsGemsDataRepository pfmsGemsDataRepository;

	@Transactional
	public void migratePfmsGemsData(MultipartFile file) throws Exception {

		Workbook workbook = WorkbookFactory.create(file.getInputStream());

		try {

			Sheet sheet = workbook.getSheetAt(0);
			DataFormatter formatter = new DataFormatter();

			List<PfmsGemsData> batch = new ArrayList<>();

			int total = 0;
			int successCount = 0;
			int errorCount = 0;

			for (int i = 1; i <= sheet.getLastRowNum(); i++) {

				Row row = sheet.getRow(i);

				if (row == null) {
					continue;
				}

				total++;

				try {

					PfmsGemsData data = new PfmsGemsData();

					// Financial Year
					data.setFinancialYear(formatter.formatCellValue(row.getCell(0)));

					// DDO Code
					data.setDdoCode(formatter.formatCellValue(row.getCell(1)));

					// Sanction Number
					data.setSanctionNumber(formatter.formatCellValue(row.getCell(2)));

					// Sanction Date
					if (row.getCell(3) != null && row.getCell(3).getCellType() == CellType.NUMERIC) {
						data.setSanctionDate(getSafeDateCellValue(row.getCell(3), i, "SanctionDate"));
					}

					// Sanction Amount
					data.setSanctionAmount(
							parseBigDecimal(formatter.formatCellValue(row.getCell(4)), i, "SanctionAmount"));

					// Bill Number
					data.setBillNumber(formatter.formatCellValue(row.getCell(5)));

					// Bill Date
					if (row.getCell(6) != null && row.getCell(6).getCellType() == CellType.NUMERIC) {
						data.setBillDate(getSafeDateCellValue(row.getCell(6), i, "BillDate"));
					}

					// Voucher Number
					data.setVoucherNumber(formatter.formatCellValue(row.getCell(7)));

					// Voucher Date
					if (row.getCell(8) != null && row.getCell(8).getCellType() == CellType.NUMERIC) {
						data.setVoucherDate(getSafeDateCellValue(row.getCell(8), i, "VoucherDate"));
					}

					// Ext Bill Number
					data.setExtBillNumber(formatter.formatCellValue(row.getCell(9)));

					// Grant No
					data.setGrantNo(formatter.formatCellValue(row.getCell(10)));

					// Function Head No
					data.setFuncHeadNo(formatter.formatCellValue(row.getCell(11)));

					// Object Code
					data.setObjectCode(formatter.formatCellValue(row.getCell(12)));

					// Category Code
					data.setCategoryCode(formatter.formatCellValue(row.getCell(13)));

					// Accounting Head Amount
					data.setAccountingHeadAmount(
							parseBigDecimal(formatter.formatCellValue(row.getCell(14)), i, "AccountingHeadAmount"));

					// Load Date
					if (row.getCell(15) != null && row.getCell(15).getCellType() == CellType.NUMERIC) {
						data.setLoadDate(getSafeDateCellValue(row.getCell(15), i, "LoadDate"));
					}

					// Ibems Integrated (TRUE/FALSE or 1/0)
					String integrated = formatter.formatCellValue(row.getCell(16));

					data.setIbemsIntegrated(integrated != null && (integrated.equalsIgnoreCase("TRUE")
							|| integrated.equalsIgnoreCase("YES") || integrated.equals("1")));

					// Ibems Id
					data.setIbemsId(parseInteger(formatter.formatCellValue(row.getCell(17)), i, "IbemsId"));

					// Updated By
					data.setUpdatedBy(formatter.formatCellValue(row.getCell(18)));

					// Updated Date
					if (row.getCell(19) != null && row.getCell(19).getCellType() == CellType.NUMERIC) {
						data.setUpdatedDate(getSafeDateCellValue(row.getCell(19), i, "updated_date"));
					}

					// ID
					data.setId(parseInteger(formatter.formatCellValue(row.getCell(20)), i, "ID"));

					batch.add(data);
					successCount++;

					if (batch.size() == BATCH_SIZE) {

						pfmsGemsDataRepository.saveAll(batch);

						batch.clear();

						logger.info("{} records inserted.", successCount);
					}

				} catch (Exception e) {

					errorCount++;

					logger.error("Error processing row {} : {}", i + 1, e.getMessage(), e);
				}
			}

			if (!batch.isEmpty()) {

				pfmsGemsDataRepository.saveAll(batch);

				batch.clear();
			}

			logger.info("Migration Completed. Total={} Success={} Error={}", total, successCount, errorCount);

		} finally {

			workbook.close();
		}
	}

	@Autowired
	private GemsMigrationRepository gemsMigrationRepository;

	public void migrateGemsData() {

		logger.info("==============================================");
		logger.info("GEMS TO IFMS MIGRATION STARTED");
		logger.info("==============================================");

		List<GemsMigrationProjection> records = gemsMigrationRepository.getMigrationData();

		logger.info("Total Records Found : {}", records.size());

		if (records.isEmpty()) {
			logger.info("No records to process.");
			return;
		}

		List<TtIfmsExpenditureBillDetails> ttList = new ArrayList<>(BATCH_SIZE);
		List<TlIfmsExpenditureBillDtl> tlList = new ArrayList<>(BATCH_SIZE);

		int count = 0;
		int successCount = 0;
		int errorCount = 0;
		int sequence = 1;

		for (GemsMigrationProjection data : records) {

			try {

				count++;

				logger.info("Processing {}/{} | BeamsExpId : {}", count, records.size(), data.getId());

				String wfoId = generatePfmsWfoIdGems(data.getId());

				FinancialYearIFMS fin = financialYearRepo.findByYear(data.getFinyear());

				// ---------------- TT ----------------//

				TtIfmsExpenditureBillDetails tt = new TtIfmsExpenditureBillDetails();

				tt.setWfoid(wfoId);

				if (fin != null) {
					tt.setFinId(String.valueOf(fin.getFinId()));
				}

				tt.setGrantNo(data.getGrantNo());
				tt.setMajorhdCode(data.getMajorhdCode());
				tt.setSubmajorhdCode(data.getSubmajorhdCode());
				tt.setMinorhdCode(data.getMinorhdCode());
				tt.setSubhdCode(data.getSubhdCode());
				tt.setDetailHead(data.getDetailhdCode());

				tt.setBudgetCategory(data.getBudgetCat());

				tt.setDdoName(data.getDdoCode());
				tt.setOfficeId(data.getDdoCode());

				tt.setParentDdoCode(data.getParentDdoCode() == null ? null : new BigDecimal(data.getParentDdoCode()));

				tt.setCreatedOn(new Date());
				tt.setEmpgId(data.getGroupId());
				String expAppNo = String.format("EXP/GEMS/%s/%06d", data.getFinyear(), sequence++);

				tt.setExpAppNo(expAppNo);
				tt.setCreatedId(data.getExpCreatedId());

				ttList.add(tt);

				// ---------------- TL ----------------//

				TlIfmsExpenditureBillDtl tl = new TlIfmsExpenditureBillDtl();

				tl.setExpenditureId(data.getId());

				tl.setWfoid(wfoId);

				tl.setObjCode(data.getObjCode());
				tl.setSubObjCode(data.getSubobjCode());
				tl.setSubSubobjCode(data.getSubSubobjCode());

				// Use booking or sanction values as required
				tl.setBillNumber(data.getBookingBillNo());
				tl.setBillDate(formatDate(data.getBookingBillDate()));

				if (fin != null) {
					tl.setFinId(String.valueOf(fin.getFinId()));
				}

				tl.setGrantNo(data.getGrantNo());
				tl.setMajorhdCode(data.getMajorhdCode());
				tl.setSubmajorhdCode(data.getSubmajorhdCode());
				tl.setMinorhdCode(data.getMinorhdCode());
				tl.setSubhdCode(data.getSubhdCode());

				tl.setDetailHead(data.getDetailhdCode());

				tl.setDdoName(data.getDdoCode());
				tl.setOfficeId(data.getDdoCode());

				tl.setBudgetCategory(data.getBudgetCat());
				tl.setExpenseType(data.getBookingtype());
				tl.setBillType(data.getBillType());
				tl.setEmpgId(data.getGroupId());
				tl.setSanctionNo(data.getSanctionNo());
				tl.setSanctionDate(formatDate(data.getSanctionDate()));

				if (data.getSanctionAmount() != null) {
					tl.setSanctionAmount(data.getSanctionAmount().toString());
				}
				tl.setBillAmount(Double.valueOf(data.getSanctionAmount()));
				tl.setSanctionBy(data.getCreatedBy());

				if (data.getPaymentMode() != null) {
					tl.setSanctionPaymentMode(String.valueOf(data.getPaymentMode()));
				}

				if (data.getSanctionType() != null) {
					tl.setSanctionType(String.valueOf(data.getSanctionType()));
				}

				tl.setIfdNumber(data.getIfdNumber());
				tl.setIfdDate(formatDate(data.getIfdDate()));
				tl.setCreatedOn(data.getPfmsBillDate());
				tl.setBillStatus(data.getBillStatus());
				tl.setBeamsId(data.getExpCreatedId());

				tlList.add(tl);

				successCount++;

				if (ttList.size() == BATCH_SIZE) {

					saveBatch(ttList, tlList);

					logger.info("{} records saved.", count);

					ttList.clear();
					tlList.clear();
				}

			} catch (Exception e) {

				errorCount++;

				logger.error("Error while processing Id : {}", data.getId(), e);
			}
		}

		if (!ttList.isEmpty()) {
			saveBatch(ttList, tlList);
		}

		logger.info("==============================================");
		logger.info("GEMS MIGRATION COMPLETED");
		logger.info("Processed : {} | Success : {} | Error : {}", count, successCount, errorCount);
		logger.info("==============================================");
	}

	private String generatePfmsWfoIdGems(Long bookingId) {

		String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()); // 14 chars, safe under
																						// VARCHAR2(50)

		String random = String.valueOf(ThreadLocalRandom.current().nextInt(100, 999));

		return "EXPENDITUREGEMS" + timestamp + bookingId + random;
	}

	@Transactional
	public void migrateRefundPFMSWorkFlow() {

		List<TtIfmsExpenditureBillDetails> records = ttIfmsExpenditureBillDetailsRepository.findRefundPFMSRecords();

		logger.info("========================================================");
		logger.info("REFUND PFMS WORKFLOW MIGRATION STARTED");
		logger.info("Total Records : {}", records.size());
		logger.info("========================================================");

		long startTime = System.currentTimeMillis();

		List<AugtxWfo> wfoBatch = new ArrayList<>(1000);
		List<AugtxWfoActivityLog> logBatch = new ArrayList<>(1000);
		List<AugtxWfoSecurity> securityBatch = new ArrayList<>(1000);

		int count = 0;

		for (TtIfmsExpenditureBillDetails bill : records) {

			try {

				count++;

				String wfoId = bill.getWfoid();

				// ===================== AUGTX_WFO =====================

				AugtxWfo wfo = new AugtxWfo();

				wfo.setWfoId(wfoId);
				wfo.setGroupId("GSIGROUP");

				wfo.setProcessId("EXPENDITURECHALLAN");
				wfo.setProcessVersion(1);

				wfo.setBoDefnId("EXPENDITURECHALLANBO");
				wfo.setBoVersion(1);

				wfo.setStateId("APPROVED");
				wfo.setStateName("Approved");

				wfo.setActivityStatus("UNCLAIMED");
				wfo.setActivityId("APPROVE");
				wfo.setActivityName("Approve");

				wfo.setCreatedBy("6218"); // or the appropriate user
				wfo.setLastTouchedBy("3205");
				wfo.setLastActivityPerformedBy("3205");

				wfo.setIsClosed("Y");

				wfo.setCreationTime(bill.getCreatedOn());
				wfo.setEndOfLifeTime(bill.getCreatedOn());
				wfo.setUpdateTime(bill.getCreatedOn());

				wfoBatch.add(wfo);

				// ===================== AUGTX_WFOACTIVITYLOG =====================

				AugtxWfoActivityLog log = new AugtxWfoActivityLog();

				log.setWfoId(wfoId);
				log.setActivitySequence(4);

				log.setProcessId("EXPENDITURECHALLAN");
				log.setProcessVersion(1);

				log.setStateId("APPROVAL_DDO");
				log.setStateName("Pending with DDO");

				log.setActivityId("APPROVE");
				log.setActivityName("Approve");

				log.setOutcomeId("APPROVED");
				log.setOutcomeName("Approved");

				log.setActivityOwner("3205");

				log.setNextStateId("APPROVED");

				log.setSamplingDone("N");

				log.setActivityStartTime(bill.getCreatedOn());
				log.setActivityEndTime(bill.getCreatedOn());

				logBatch.add(log);

				// ===================== AUGTX_WFOSECURITY =====================

				AugtxWfoSecurity security = new AugtxWfoSecurity();

				security.setWfoId(wfoId);
				security.setOuId(bill.getOfficeId());
				security.setUserId("APPROVED");

				securityBatch.add(security);

				// ===================== BATCH SAVE =====================

				if (count % 1000 == 0) {

					augtxWfoRepository.saveAll(wfoBatch);
					activityLogRepository.saveAll(logBatch);
					augtxWfoSecurityRepository.saveAll(securityBatch);

					augtxWfoRepository.flush();
					activityLogRepository.flush();
					augtxWfoSecurityRepository.flush();

					entityManager.clear();

					wfoBatch.clear();
					logBatch.clear();
					securityBatch.clear();

					long elapsed = (System.currentTimeMillis() - startTime) / 1000;

					logger.info("Processed {} / {} records | Time Taken : {} sec", count, records.size(), elapsed);
				}

			} catch (Exception e) {

				logger.error("Error while processing WFOID : {}", bill.getWfoid(), e);
			}
		}

		// ===================== SAVE REMAINING =====================

		if (!wfoBatch.isEmpty()) {

			augtxWfoRepository.saveAll(wfoBatch);
			activityLogRepository.saveAll(logBatch);
			augtxWfoSecurityRepository.saveAll(securityBatch);

			augtxWfoRepository.flush();
			activityLogRepository.flush();
			augtxWfoSecurityRepository.flush();

			entityManager.clear();
		}

		long totalTime = (System.currentTimeMillis() - startTime) / 1000;

		logger.info("========================================================");
		logger.info("REFUND INITIATION WORKFLOW MIGRATION COMPLETED");
		logger.info("Total Records Processed : {}", count);
		logger.info("Total Time Taken : {} Seconds", totalTime);
		logger.info("========================================================");
	}

	@Transactional
	public void migrateExpPFMSWorkFlow() {

		List<TtIfmsExpenditureBillDetails> records = ttIfmsExpenditureBillDetailsRepository.findExpPFMSRecords();

		logger.info("========================================================");
		logger.info("REFUND PFMS WORKFLOW MIGRATION STARTED");
		logger.info("Total Records : {}", records.size());
		logger.info("========================================================");

		long startTime = System.currentTimeMillis();

		List<AugtxWfo> wfoBatch = new ArrayList<>(1000);
		List<AugtxWfoActivityLog> logBatch = new ArrayList<>(1000);
		List<AugtxWfoSecurity> securityBatch = new ArrayList<>(1000);

		int count = 0;

		for (TtIfmsExpenditureBillDetails bill : records) {

			try {

				count++;

				String wfoId = bill.getWfoid();

				// ===================== AUGTX_WFO =====================

				AugtxWfo wfo = new AugtxWfo();

				wfo.setWfoId(wfoId);
				wfo.setGroupId("GSIGROUP");

				wfo.setProcessId("EXPENDITURE");
				wfo.setProcessVersion(1);

				wfo.setBoDefnId("EXPENDITUREBO");
				wfo.setBoVersion(1);

				wfo.setStateId("APPROVED");
				wfo.setStateName("Approved");

				wfo.setActivityStatus("UNCLAIMED");
				wfo.setActivityId("APPROVE");
				wfo.setActivityName("Approve");

				wfo.setCreatedBy("6218"); // or bill.getEmpId()
				wfo.setIsClosed("Y");

				wfo.setLastTouchedBy("3205");
				wfo.setLastActivityPerformedBy("3205");

				wfo.setCreationTime(bill.getCreatedOn());
				wfo.setEndOfLifeTime(bill.getCreatedOn());
				wfo.setUpdateTime(bill.getCreatedOn());

				wfoBatch.add(wfo);

				// ===================== AUGTX_WFOACTIVITYLOG =====================

				AugtxWfoActivityLog log = new AugtxWfoActivityLog();

				log.setWfoId(wfoId);
				log.setActivitySequence(4);

				log.setProcessId("EXPENDITURE");
				log.setProcessVersion(1);

				log.setStateId("APPROVAL_DDO");
				log.setStateName("Pending with DDO");

				log.setActivityId("APPROVE");
				log.setActivityName("Approve");

				log.setOutcomeId("APPROVED");
				log.setOutcomeName("Approved");

				log.setActivityOwner("3205"); // or bill.getEmpId()

				log.setNextStateId("APPROVED");

				log.setSamplingDone("N");

				log.setActivityStartTime(bill.getCreatedOn());
				log.setActivityEndTime(bill.getCreatedOn());

				logBatch.add(log);

				// ===================== AUGTX_WFOSECURITY =====================

				AugtxWfoSecurity security = new AugtxWfoSecurity();

				security.setWfoId(wfoId);
				security.setOuId(bill.getOfficeId());
				security.setUserId("APPROVED");

				securityBatch.add(security);

				// ===================== BATCH SAVE =====================

				if (count % 1000 == 0) {

					augtxWfoRepository.saveAll(wfoBatch);
					activityLogRepository.saveAll(logBatch);
					augtxWfoSecurityRepository.saveAll(securityBatch);

					augtxWfoRepository.flush();
					activityLogRepository.flush();
					augtxWfoSecurityRepository.flush();

					entityManager.clear();

					wfoBatch.clear();
					logBatch.clear();
					securityBatch.clear();

					long elapsed = (System.currentTimeMillis() - startTime) / 1000;

					logger.info("Processed {} / {} records | Time Taken : {} sec", count, records.size(), elapsed);
				}

			} catch (Exception e) {

				logger.error("Error while processing WFOID : {}", bill.getWfoid(), e);
			}
		}

		// ===================== SAVE REMAINING =====================

		if (!wfoBatch.isEmpty()) {

			augtxWfoRepository.saveAll(wfoBatch);
			activityLogRepository.saveAll(logBatch);
			augtxWfoSecurityRepository.saveAll(securityBatch);

			augtxWfoRepository.flush();
			activityLogRepository.flush();
			augtxWfoSecurityRepository.flush();

			entityManager.clear();
		}

		long totalTime = (System.currentTimeMillis() - startTime) / 1000;

		logger.info("========================================================");
		logger.info("REFUND INITIATION WORKFLOW MIGRATION COMPLETED");
		logger.info("Total Records Processed : {}", count);
		logger.info("Total Time Taken : {} Seconds", totalTime);
		logger.info("========================================================");
	}

	@Autowired
	private BeamsBudgetAdditionalRepository beamsBudgetAdditionalRepository;

	@Transactional
	public void migrateBeamsBudgetAdditional(MultipartFile file) throws Exception {

		Workbook workbook = WorkbookFactory.create(file.getInputStream());

		try {

			Sheet sheet = workbook.getSheetAt(0);
			DataFormatter formatter = new DataFormatter();

			List<BeamsBudgetAdditional> batch = new ArrayList<>(BATCH_SIZE);

			int lastRowNum = sheet.getLastRowNum();
			int total = 0;
			int blankRowsSkipped = 0;
			int successCount = 0;
			int errorCount = 0;

			logger.info("=================================================");
			logger.info("BEAMS_BUDGET_ADDITIONAL MIGRATION STARTED");
			logger.info("Sheet Last Row Num (0-indexed) : {}", lastRowNum);
			logger.info("=================================================");

			for (int i = 1; i <= lastRowNum; i++) {

				Row row = sheet.getRow(i);

				if (row == null) {
					blankRowsSkipped++;
					continue;
				}

				// Treat a row as genuinely blank if every cell in it is empty —
				// avoids counting truly empty trailing rows as "total" data rows.
				if (isRowEffectivelyBlank(row)) {
					blankRowsSkipped++;
					continue;
				}

				total++;

				try {

					BeamsBudgetAdditional budget = new BeamsBudgetAdditional();

					// =====================================================
					// BASIC DETAILS
					// =====================================================

					budget.setFinyear(safeString(formatter.formatCellValue(row.getCell(0))));
					budget.setSectionCode(safeString(formatter.formatCellValue(row.getCell(1))));
					budget.setGrantNo(safeString(formatter.formatCellValue(row.getCell(2))));
					budget.setMajorhdCode(safeString(formatter.formatCellValue(row.getCell(3))));
					budget.setSubmajorhdCode(safeString(formatter.formatCellValue(row.getCell(4))));
					budget.setMinorhdCode(safeString(formatter.formatCellValue(row.getCell(5))));
					budget.setSubhdCode(safeString(formatter.formatCellValue(row.getCell(6))));
					budget.setDetailhdCode(safeString(formatter.formatCellValue(row.getCell(7))));
					budget.setBudgetCat(safeString(formatter.formatCellValue(row.getCell(8))));
					budget.setDdoCode(safeString(formatter.formatCellValue(row.getCell(9))));
					budget.setGroupId(safeString(formatter.formatCellValue(row.getCell(10))));
					budget.setBudgetType(safeString(formatter.formatCellValue(row.getCell(11))));

					// =====================================================
					// OBJECT HEAD
					// =====================================================

					budget.setObjCode(safeString(formatter.formatCellValue(row.getCell(12))));
					budget.setSubobjCode(safeString(formatter.formatCellValue(row.getCell(13))));
					budget.setSubSubobjCode(safeString(formatter.formatCellValue(row.getCell(14))));

					// =====================================================
					// BUDGET DDO
					// =====================================================

					budget.setBudgetDdo(
							parseBigDecimal(safeString(formatter.formatCellValue(row.getCell(15))), i, "budget_ddo"));
					budget.setRemarkDdo(safeString(formatter.formatCellValue(row.getCell(16))));

					// =====================================================
					// BUDGET HO
					// =====================================================

					budget.setBudgetHo(
							parseBigDecimal(safeString(formatter.formatCellValue(row.getCell(17))), i, "budget_ho"));
					budget.setRemarkHo(safeString(formatter.formatCellValue(row.getCell(18))));

					// =====================================================
					// ADDITIONAL BUDGET I
					// =====================================================

					budget.setAdBudgetI(
							parseBigDecimal(safeString(formatter.formatCellValue(row.getCell(19))), i, "ad_budget_I"));
					budget.setRemarkI(safeString(formatter.formatCellValue(row.getCell(20))));

					// =====================================================
					// ADDITIONAL BUDGET A
					// =====================================================

					budget.setAdBudgetA(
							parseBigDecimal(safeString(formatter.formatCellValue(row.getCell(21))), i, "ad_budget_A"));
					budget.setRemarkA(safeString(formatter.formatCellValue(row.getCell(22))));

					// =====================================================
					// ADDITIONAL BUDGET F
					// =====================================================

					budget.setAdBudgetF(
							parseBigDecimal(safeString(formatter.formatCellValue(row.getCell(23))), i, "ad_budget_F"));
					budget.setRemarkF(safeString(formatter.formatCellValue(row.getCell(24))));

					// =====================================================
					// FLAGS
					// =====================================================

					budget.setFlagA(parseBoolean(safeString(formatter.formatCellValue(row.getCell(25)))));
					budget.setFlagF(parseBoolean(safeString(formatter.formatCellValue(row.getCell(26)))));

					// =====================================================
					// ALLOTMENT
					// =====================================================

					budget.setAllottedId(safeString(formatter.formatCellValue(row.getCell(27))));
					budget.setSanctionLatterNo(safeString(formatter.formatCellValue(row.getCell(28))));

					// =====================================================
					// SANCTION DATE
					// =====================================================

					Cell dateCell = row.getCell(29);
					if (dateCell != null && dateCell.getCellType() == CellType.NUMERIC
							&& DateUtil.isCellDateFormatted(dateCell)) {
						budget.setSanctionDate(getSafeDateCellValue1(dateCell, i, "sanction_date"));
					}

					// =====================================================
					// ALLOCATION TYPE
					// =====================================================

					budget.setAllocationType(safeString(formatter.formatCellValue(row.getCell(30))));

					// =====================================================
					// ADD TO BATCH
					// =====================================================

					batch.add(budget);

					// =====================================================
					// SAVE BATCH
					// =====================================================

					if (batch.size() >= BATCH_SIZE) {

						int inserted = saveBatch(batch);

						successCount += inserted;
						errorCount += (batch.size() - inserted);

						logger.info("Processed {} rows so far | Inserted={} | Failed={}", total, successCount,
								errorCount);

						batch.clear();
					}

				} catch (Exception e) {
					errorCount++;
					logger.error("Error reading Excel row {} : {}", i + 1, e.getMessage(), e);
				}
			}

			// =============================================================
			// SAVE REMAINING
			// =============================================================

			if (!batch.isEmpty()) {

				int inserted = saveBatch(batch);

				successCount += inserted;
				errorCount += (batch.size() - inserted);

				batch.clear();
			}

			// =============================================================
			// FINAL LOG — self-consistency check baked directly into the log
			// =============================================================

			int accountedFor = successCount + errorCount;

			logger.info("=================================================");
			logger.info("Migration Completed");
			logger.info("Sheet Last Row Num (0-indexed) : {}", lastRowNum);
			logger.info("Blank/Skipped Rows             : {}", blankRowsSkipped);
			logger.info("Total Data Rows Processed      : {}", total);
			logger.info("Inserted                       : {}", successCount);
			logger.info("Failed                         : {}", errorCount);
			logger.info("Accounted For (Inserted+Failed) : {}", accountedFor);

			if (accountedFor != total) {
				logger.error(
						"MISMATCH DETECTED: total({}) != inserted({}) + failed({}). "
								+ "There is a bug causing rows to be silently dropped without being counted.",
						total, successCount, errorCount);
			} else {
				logger.info("Counts are consistent — every processed row is accounted for.");
			}

			logger.info("=================================================");

		} finally {
			workbook.close();
		}
	}

	/**
	 * Returns true if every cell in the row is null, blank, or whitespace-only.
	 * Prevents counting truly empty Excel rows (common trailing rows) as real data
	 * rows.
	 */
	private boolean isRowEffectivelyBlank(Row row) {
		DataFormatter formatter = new DataFormatter();
		for (int c = 0; c < row.getLastCellNum(); c++) {
			Cell cell = row.getCell(c);
			if (cell != null) {
				String value = formatter.formatCellValue(cell);
				if (value != null && !value.trim().isEmpty()) {
					return false;
				}
			}
		}
		return true;
	}

	/**
	 * Treats null, blank/whitespace-only strings, and the literal text "NULL"
	 * (common in exported/CSV-derived Excel data) as an actual null, so downstream
	 * parsing doesn't choke on them or store garbage text.
	 */
	private String safeString(String value) {
		if (value == null) {
			return null;
		}
		String trimmed = value.trim();
		if (trimmed.isEmpty() || trimmed.equalsIgnoreCase("NULL")) {
			return null;
		}
		return trimmed;
	}

	private int saveBatch(List<BeamsBudgetAdditional> batch) {

		try {
			beamsBudgetAdditionalRepository.saveAll(batch);
			beamsBudgetAdditionalRepository.flush();
			return batch.size();

		} catch (Exception ex) {

			logger.error("Batch failed. Saving records one by one...", ex);

			int inserted = 0;

			for (BeamsBudgetAdditional budget : batch) {
				try {
					beamsBudgetAdditionalRepository.saveAndFlush(budget);
					inserted++;
				} catch (Exception e) {
					logger.error(
							"Failed Record -> FinYear={} | DDO={} | AllottedId={} | ObjCode={} | SubObjCode={} | Reason={}",
							budget.getFinyear(), budget.getDdoCode(), budget.getAllottedId(), budget.getObjCode(),
							budget.getSubobjCode(), e.getMessage(), e);
				}
			}

			return inserted;
		}
	}

	private Boolean parseBoolean(String value) {

		if (value == null) {
			return null;
		}

		switch (value.toLowerCase()) {
		case "1":
		case "true":
		case "yes":
		case "y":
			return true;

		case "0":
		case "false":
		case "no":
		case "n":
			return false;

		default:
			logger.warn("Unknown boolean value: {}", value);
			return null;
		}
	}

	private LocalDateTime getSafeDateCellValue1(Cell cell, int rowNumber, String columnName) {

		try {
			if (cell == null || cell.getCellType() != CellType.NUMERIC) {
				return null;
			}
			if (!DateUtil.isCellDateFormatted(cell)) {
				return null;
			}
			return cell.getLocalDateTimeCellValue();

		} catch (Exception e) {
			logger.warn("Invalid date | Row={} | Column={}", rowNumber + 1, columnName, e);
			return null;
		}
	}

	@Autowired
	private BranchBudgetAdditionalRepository branchBudgetAdditionalRepository;

	@Transactional
	public void migrateBranchBudgetAdditional(MultipartFile file) throws Exception {

		Workbook workbook = WorkbookFactory.create(file.getInputStream());

		try {

			Sheet sheet = workbook.getSheetAt(0);
			DataFormatter formatter = new DataFormatter();

			List<BranchBudgetAdditional> batch = new ArrayList<>(BATCH_SIZE);

			int total = 0;
			int successCount = 0;
			int errorCount = 0;

			for (int i = 1; i <= sheet.getLastRowNum(); i++) {

				Row row = sheet.getRow(i);

				if (row == null) {
					continue;
				}

				total++;

				try {

					BranchBudgetAdditional branchBudget = new BranchBudgetAdditional();

					// =====================================================
					// BASIC DETAILS
					// =====================================================

					branchBudget.setFinyear(formatter.formatCellValue(row.getCell(0)).trim());

					branchBudget.setSectionCode(formatter.formatCellValue(row.getCell(1)).trim());

					branchBudget.setGrantNo(formatter.formatCellValue(row.getCell(2)).trim());

					branchBudget.setMajorhdCode(formatter.formatCellValue(row.getCell(3)).trim());

					branchBudget.setSubmajorhdCode(formatter.formatCellValue(row.getCell(4)).trim());

					branchBudget.setMinorhdCode(formatter.formatCellValue(row.getCell(5)).trim());

					branchBudget.setSubhdCode(formatter.formatCellValue(row.getCell(6)).trim());

					branchBudget.setDetailhdCode(formatter.formatCellValue(row.getCell(7)).trim());

					branchBudget.setBudgetCat(formatter.formatCellValue(row.getCell(8)).trim());

					branchBudget.setDdoCode(formatter.formatCellValue(row.getCell(9)).trim());

					branchBudget.setGroupId(formatter.formatCellValue(row.getCell(10)).trim());

					branchBudget.setBudgetType(formatter.formatCellValue(row.getCell(11)).trim());

					// =====================================================
					// OBJECT HEAD
					// =====================================================

					branchBudget.setObjCode(formatter.formatCellValue(row.getCell(12)).trim());

					branchBudget.setSubobjCode(formatter.formatCellValue(row.getCell(13)).trim());

					branchBudget.setRemarkF(formatter.formatCellValue(row.getCell(14)).trim());

					// =====================================================
					// BUDGET F
					// =====================================================

					branchBudget.setBudgetF(parseBigDecimal(formatter.formatCellValue(row.getCell(15)), i, "budget_F"));

					// =====================================================
					// SUB SUB OBJECT
					// =====================================================

					branchBudget.setSubSubobjCode(formatter.formatCellValue(row.getCell(16)).trim());

					// =====================================================
					// BUDGET
					// =====================================================

					branchBudget.setBudget(parseBigDecimal(formatter.formatCellValue(row.getCell(17)), i, "budget"));

					// =====================================================
					// REMARK
					// =====================================================

					branchBudget.setRemark(formatter.formatCellValue(row.getCell(18)).trim());

					// =====================================================
					// ALLOTMENT
					// =====================================================

					branchBudget.setAllottedId(formatter.formatCellValue(row.getCell(19)).trim());

					branchBudget.setSanctionLatterNo(formatter.formatCellValue(row.getCell(20)).trim());

					// =====================================================
					// SANCTION DATE
					// =====================================================

					Cell dateCell = row.getCell(21);

					if (dateCell != null) {

						if (dateCell.getCellType() == CellType.NUMERIC && DateUtil.isCellDateFormatted(dateCell)) {

							branchBudget.setSanctionDate(getSafeDateCellValue1(dateCell, i, "sanction_date"));
						}
					}

					// =====================================================
					// PARENT DDO CODE
					// =====================================================

					branchBudget.setParentDdoCode(formatter.formatCellValue(row.getCell(22)).trim());

					// =====================================================
					// ALLOCATION TYPE
					// =====================================================

					branchBudget.setAllocationType(formatter.formatCellValue(row.getCell(23)).trim());

					// =====================================================
					// ADD TO BATCH
					// =====================================================

					batch.add(branchBudget);

					// =====================================================
					// SAVE BATCH
					// =====================================================

					if (batch.size() >= BATCH_SIZE) {

						int inserted = saveBranchBudgetBatch(batch);

						successCount += inserted;
						errorCount += batch.size() - inserted;

						logger.info("Processed {} rows | Inserted={} | Failed={}", total, successCount, errorCount);

						batch.clear();
					}

				} catch (Exception e) {

					errorCount++;

					logger.error("Error reading Excel row {} : {}", i + 1, e.getMessage(), e);
				}
			}

			// =============================================================
			// SAVE REMAINING
			// =============================================================

			if (!batch.isEmpty()) {

				int inserted = saveBranchBudgetBatch(batch);

				successCount += inserted;
				errorCount += batch.size() - inserted;

				batch.clear();
			}

			// =============================================================
			// FINAL LOG
			// =============================================================

			logger.info("=================================================");
			logger.info("BranchBudgetAdditional Migration Completed");
			logger.info("Total Rows   : {}", total);
			logger.info("Inserted     : {}", successCount);
			logger.info("Failed       : {}", errorCount);
			logger.info("=================================================");

		} finally {

			workbook.close();
		}
	}

	private int saveBranchBudgetBatch(List<BranchBudgetAdditional> batch) {

		try {

			branchBudgetAdditionalRepository.saveAll(batch);
			branchBudgetAdditionalRepository.flush();

			return batch.size();

		} catch (Exception ex) {

			logger.error("BranchBudgetAdditional batch failed. " + "Saving records one by one...", ex);

			int inserted = 0;

			for (BranchBudgetAdditional budget : batch) {

				try {

					branchBudgetAdditionalRepository.save(budget);
					branchBudgetAdditionalRepository.flush();

					inserted++;

				} catch (Exception e) {

					logger.error(
							"Failed Record -> " + "FinYear={} | SectionCode={} | " + "GrantNo={} | DDO={} | "
									+ "AllottedId={} | ObjCode={} | " + "SubObjCode={} | Reason={}",

							budget.getFinyear(), budget.getSectionCode(), budget.getGrantNo(), budget.getDdoCode(),
							budget.getAllottedId(), budget.getObjCode(), budget.getSubobjCode(), e.getMessage(), e);
				}
			}

			return inserted;
		}
	}

	@Autowired
	private BeamsDdoListRepository beamsDdoListRepo;

	private DdoClassification ddoClassificationCache;

	private static class DdoClassification {
		Set<String> fieldWithoutBranch = new HashSet<>();
		Set<String> fieldWithBranch = new HashSet<>();
		Set<String> branchDdoCodes = new HashSet<>();
	}

	@PostConstruct
	public void init() {
		logger.info("Preloading DDO classification at application startup...");
		this.ddoClassificationCache = buildDdoClassification();
		logger.info("DDO classification loaded -> fieldWithoutBranch={}, fieldWithBranch={}, branchDdoCodes={}",
				ddoClassificationCache.fieldWithoutBranch.size(), ddoClassificationCache.fieldWithBranch.size(),
				ddoClassificationCache.branchDdoCodes.size());
	}

	private DdoClassification buildDdoClassification() {

		List<BeamsDdoList> allDdo = beamsDdoListRepo.findAll();

		DdoClassification result = new DdoClassification();

		Set<String> branchSet = allDdo.stream()
				.filter(d -> !Objects.equals(d.getParentDdoCode(), d.getParentBranchDdoCode()))
				.map(BeamsDdoList::getDdoCd).collect(Collectors.toSet());
		result.branchDdoCodes = branchSet;

		Set<String> parentsWithBranches = allDdo.stream()
				.filter(d -> !Objects.equals(d.getParentDdoCode(), d.getParentBranchDdoCode()))
				.map(BeamsDdoList::getParentDdoCode).collect(Collectors.toSet());

		Set<String> fieldSet = allDdo.stream()
				.filter(d -> Objects.equals(d.getParentDdoCode(), d.getParentBranchDdoCode()))
				.map(BeamsDdoList::getDdoCd).collect(Collectors.toSet());

		result.fieldWithoutBranch = fieldSet.stream().filter(cd -> !parentsWithBranches.contains(cd))
				.collect(Collectors.toSet());

		result.fieldWithBranch = fieldSet.stream().filter(parentsWithBranches::contains).collect(Collectors.toSet());

		return result;
	}

	@Autowired
	private BeamsBudgetAdditionalRepository beamsAdditionalRepo;

	@Autowired
	private AdditionalFundRequestRepository afrRepo;

	@Async("migrationExecutor")
	public void migrateAdditionalFundRequestFromBeamsAsync() {
		migrateAdditionalFundRequestFromBranch();
	}

	private final AtomicLong wfoSequence = new AtomicLong(100);
	private final AtomicLong refSequence = new AtomicLong(100);

//    private String generateAfrWfoId() {
//        String timestamp = LocalDateTime.now()
//                .format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
//        long seq = wfoSequence.incrementAndGet();
//        return String.format("FUNDREQUEST%s%06d", timestamp, seq);
//    }

	private String generateAfrWfoId() {
		String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
		long seq = wfoSequence.incrementAndGet();
		return String.format("FUNDWITHDREWAL%s%06d", timestamp, seq);
	}

//    private String generateAfrRefNo(String ddoCode, String finyear) {
//        long next = refSequence.incrementAndGet();
//        return String.format("FO/%s/%s/%d", ddoCode, finyear, next);
//    }

	private String generateAfrRefNo(String ddoCode, String finyear) {
		long next = refSequence.incrementAndGet();
		return String.format("FW/%s/%s/%d", ddoCode, finyear, next);
	}
	private static final Map<String, Long> FIN_YEAR_TO_ID = Map.ofEntries(
	        Map.entry("1960-1961", 16L),
	        Map.entry("1961-1962", 17L),
	        Map.entry("1962-1963", 18L),
	        Map.entry("1963-1964", 19L),
	        Map.entry("1964-1965", 20L),
	        Map.entry("1965-1966", 21L),
	        Map.entry("1966-1967", 22L),
	        Map.entry("1967-1968", 23L),
	        Map.entry("1968-1969", 24L),
	        Map.entry("1969-1970", 25L),
	        Map.entry("1970-1971", 26L),
	        Map.entry("1971-1972", 27L),
	        Map.entry("1972-1973", 28L),
	        Map.entry("1973-1974", 29L),
	        Map.entry("1974-1975", 30L),
	        Map.entry("1975-1976", 31L),
	        Map.entry("1976-1977", 32L),
	        Map.entry("1977-1978", 33L),
	        Map.entry("1978-1979", 34L),
	        Map.entry("1979-1980", 35L),
	        Map.entry("1980-1981", 36L),
	        Map.entry("1981-1982", 37L),
	        Map.entry("1982-1983", 38L),
	        Map.entry("1983-1984", 39L),
	        Map.entry("1984-1985", 40L),
	        Map.entry("1985-1986", 41L),
	        Map.entry("1986-1987", 42L),
	        Map.entry("1987-1988", 43L),
	        Map.entry("1988-1989", 44L),
	        Map.entry("1989-1990", 45L),
	        Map.entry("1990-1991", 46L),
	        Map.entry("1991-1992", 47L),
	        Map.entry("1992-1993", 48L),
	        Map.entry("1993-1994", 49L),
	        Map.entry("1994-1995", 50L),
	        Map.entry("1995-1996", 51L),
	        Map.entry("1996-1997", 52L),
	        Map.entry("1997-1998", 53L),
	        Map.entry("1998-1999", 54L),
	        Map.entry("1999-2000", 55L),
	        Map.entry("2000-2001", 56L),
	        Map.entry("2001-2002", 57L),
	        Map.entry("2002-2003", 58L),
	        Map.entry("2003-2004", 59L),
	        Map.entry("2004-2005", 60L),
	        Map.entry("2005-2006", 61L),
	        Map.entry("2006-2007", 62L),
	        Map.entry("2007-2008", 63L),
	        Map.entry("2008-2009", 64L),
	        Map.entry("2009-2010", 65L),
	        Map.entry("2010-2011", 66L),
	        Map.entry("2011-2012", 67L),
	        Map.entry("2012-2013", 68L),
	        Map.entry("2013-2014", 69L),
	        Map.entry("2014-2015", 70L),
	        Map.entry("2015-2016", 71L),
	        Map.entry("2016-2017", 72L),
	        Map.entry("2017-2018", 73L),
	        Map.entry("2018-2019", 74L),
	        Map.entry("2019-2020", 75L),
	        Map.entry("2020-2021", 76L),
	        Map.entry("2021-2022", 6L),
	        Map.entry("2022-2023", 7L),
	        Map.entry("2023-2024", 8L),
	        Map.entry("2024-2025", 9L),
	        Map.entry("2025-2026", 10L),
	        Map.entry("2026-2027", 11L),
	        Map.entry("2027-2028", 12L),
	        Map.entry("2028-2029", 13L),
	        Map.entry("2029-2030", 14L),
	        Map.entry("2030-2031", 15L)
	);

	private Long resolveFinId(String finyear) {
	    if (finyear == null || finyear.isBlank()) {
	        logger.warn("finyear is null/blank — cannot resolve FIN_ID");
	        return null;
	    }

	    Long finId = FIN_YEAR_TO_ID.get(finyear.trim());

	    if (finId == null) {
	        logger.warn("No static FIN_ID mapping found for finyear='{}'", finyear);
	    }

	    return finId;
	}

	@Transactional
	public void migrateAdditionalFundRequestFromBeams() {

		long startTime = System.currentTimeMillis();
		logger.info("========== Additional Fund Request Migration (BEAMS) Started ==========");

		List<BeamsBudgetAdditional> beamsData = beamsAdditionalRepo.findByAllocationType("A");
		logger.info("Total Records Fetched from BEAMS_ADDITIONAL : {}", beamsData.size());

		Map<BudgetGroupKeyWithAllottedId, List<BeamsBudgetAdditional>> groupedByKey = beamsData.stream()
				.collect(Collectors.groupingBy(b -> new BudgetGroupKeyWithAllottedId(b.getGrantNo(), b.getMajorhdCode(),
						b.getSubmajorhdCode(), b.getMinorhdCode(), b.getSubhdCode(), b.getDdoCode(),
						b.getDetailhdCode(), b.getFinyear(), b.getGroupId(), b.getBudgetCat(),b.getAllottedId())));

		// classification cached at startup already (per your @PostConstruct change)
		DdoClassification ddoClassification = this.ddoClassificationCache;

		// ---- FIX: cache FinancialYear lookups instead of querying per group ----
		List<FinancialYearIFMS> allFinYears = financialYearRepo.findAll();
		Map<String, FinancialYearIFMS> finYearCache = allFinYears.stream()
				.collect(Collectors.toMap(FinancialYearIFMS::getYear, f -> f, (a, b) -> a));

		int totalGroups = groupedByKey.size();
		int processedGroups = 0;
		int successGroups = 0;
		int failedGroups = 0;

		// ---- FIX: batch entities in memory, flush in bulk instead of save() one at a
		// time ----
		List<AdditionalFundRequest> batch = new ArrayList<>(1000);

		for (Map.Entry<BudgetGroupKeyWithAllottedId, List<BeamsBudgetAdditional>> entry : groupedByKey.entrySet()) {

			BudgetGroupKeyWithAllottedId key = entry.getKey();
			List<BeamsBudgetAdditional> group = entry.getValue();
			processedGroups++;

			if (processedGroups % 200 == 0 || processedGroups == totalGroups) {
				long elapsedSec = (System.currentTimeMillis() - startTime) / 1000;
				logger.info("Processing Group {}/{} (ddoCode={}) | Elapsed: {}s", processedGroups, totalGroups,
						key.getDdoCode(), elapsedSec);
			}

			try {
				BeamsBudgetAdditional headerBeam = group.get(0);
				String ddoCode = key.getDdoCode();
				String finyear = key.getFinyear();

				String wfoId = generateAfrWfoId();
				String refNo = generateAfrRefNo(ddoCode, finyear);

				AdditionalFundRequest afr = new AdditionalFundRequest();
				afr.setWfoid(wfoId);
				afr.setAfrRefNo(refNo);

				FinancialYearIFMS fin = finYearCache.get(finyear); // no DB call
				if (fin != null && fin.getFinId() != null) {
					afr.setAfrFinId(fin.getFinId());
				}

				afr.setAfrDetailHead(headerBeam.getDetailhdCode());
				afr.setAfrFieldOfficeId(ddoCode);
				afr.setAfrGrantNo(headerBeam.getGrantNo());
				afr.setAfrMajorhdCode(headerBeam.getMajorhdCode());
				afr.setAfrSubMajorhdCode(headerBeam.getSubmajorhdCode());
				afr.setAfrMinorCode(headerBeam.getMinorhdCode());
				afr.setAfrCatId(headerBeam.getBudgetCat());
				afr.setAfrSubHeadId(headerBeam.getSubhdCode());
				afr.setAfrGroupId(headerBeam.getGroupId());
				afr.setAfrSubmittedOn(headerBeam.getSanctionDate());
				afr.setAfrOuRegnId(ddoCode);
				afr.setAfrSanctionLetter(headerBeam.getSanctionLatterNo());
				afr.setAllottedId(headerBeam.getAllottedId());
				if (headerBeam.getSanctionDate() != null) {
					afr.setAfrSanctionDate(
							headerBeam.getSanctionDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
				}

				if (ddoClassification.fieldWithoutBranch.contains(ddoCode)) {
					afr.setAfrCnsldWfoid(wfoId);
					afr.setAfrCnsldRef(refNo);
				} else if (ddoClassification.fieldWithBranch.contains(ddoCode)) {
					afr.setAfrCnsldWfoid("CONSOLIDATED");
					afr.setAfrCnsldRef("CONSOLIDATED");
				}

				afr.setAfrIsAlloted("Y");
				afr.setAfrIsDirect("N");
				afr.setAfrSubmittedBy("SYSTEM_MIGRATION");

				batch.add(afr);
				successGroups++;

				// ---- FIX: batch insert every 1000, then flush+clear persistence context ----
				if (batch.size() >= 1000) {
					afrRepo.saveAll(batch);
					em.flush();
					em.clear();
					batch.clear();
					logger.info("Flushed batch. Total success so far: {}", successGroups);
				}

			} catch (Exception ex) {
				failedGroups++;
				logger.error("Failed Group {} of {} | ddoCode={} | Error={}", processedGroups, totalGroups,
						key.getDdoCode(), ex.getMessage(), ex);
			}
		}

		// flush any remaining leftover batch
		if (!batch.isEmpty()) {
			afrRepo.saveAll(batch);
			em.flush();
			em.clear();
		}

		long totalElapsedSec = (System.currentTimeMillis() - startTime) / 1000;
		logger.info("========== BEAMS Migration Completed in {}s ==========", totalElapsedSec);
		logger.info("Total Groups   : {}", totalGroups);
		logger.info("Success Groups : {}", successGroups);
		logger.info("Failed Groups  : {}", failedGroups);
	}

	@Autowired
	private BranchBudgetAdditionalRepository branchAdditionalRepo;

	@Transactional
	public void migrateAdditionalFundRequestFromBranch() {

		long startTime = System.currentTimeMillis();
		logger.info("========== Additional Fund Request Migration (BRANCH) Started ==========");

		List<BranchBudgetAdditional> branchData = branchAdditionalRepo.findByAllocationType("A");
		logger.info("Total Records Fetched from BRANCH_ADDITIONAL : {}", branchData.size());

		// Group branch records by the 10-column key + allottedId
		// (constructor order: ..., budgetCat, allottedId, parentDdoCode)
		Map<BranchGroupKeyWithAllottedId, List<BranchBudgetAdditional>> groupedByKey = branchData.stream()
				.collect(Collectors.groupingBy(b -> new BranchGroupKeyWithAllottedId(b.getGrantNo(), b.getMajorhdCode(),
						b.getSubmajorhdCode(), b.getMinorhdCode(), b.getSubhdCode(), b.getDdoCode(),
						b.getDetailhdCode(), b.getFinyear(), b.getGroupId(), b.getBudgetCat(),
						b.getAllottedId(), b.getParentDdoCode())));

		// Preload financial years
		List<FinancialYearIFMS> allFinYears = financialYearRepo.findAll();
		Map<String, FinancialYearIFMS> finYearCache = allFinYears.stream()
				.collect(Collectors.toMap(FinancialYearIFMS::getYear, f -> f, (a, b) -> a));
		Map<Long, String> finIdToYear = allFinYears.stream()
				.collect(Collectors.toMap(FinancialYearIFMS::getFinId, FinancialYearIFMS::getYear, (a, b) -> a));

		// Parent lookup: the field-with-branch AFR rows inserted by the BEAMS step.
		// NOTE: allottedId is NOT part of this key - the parent's allotted id is the
		// beams one and will not equal the branch's allotted id.
		// Only beams-inserted rows (no branch office id) can be parents.
		List<AdditionalFundRequest> existingAfr = afrRepo.findAll();
		Map<BudgetGroupKey, AdditionalFundRequest> afrLookup = existingAfr.stream()
				.filter(afr -> afr.getAfrBranchOfficeId() == null)
				.collect(Collectors.toMap(afr -> new BudgetGroupKey(afr.getAfrGrantNo(), afr.getAfrMajorhdCode(),
						afr.getAfrSubMajorhdCode(), afr.getAfrMinorCode(), afr.getAfrSubHeadId(),
						afr.getAfrOuRegnId(), afr.getAfrDetailHead(),
						afr.getAfrFinId() != null ? finIdToYear.get(afr.getAfrFinId()) : null,
						afr.getAfrGroupId(), afr.getAfrCatId()), afr -> afr, (a, b) -> a));

		int totalGroups = groupedByKey.size();
		int processedGroups = 0;
		int successGroups = 0;
		int failedGroups = 0;
		int noParentFound = 0;

		List<AdditionalFundRequest> batch = new ArrayList<>(1000);

		for (Map.Entry<BranchGroupKeyWithAllottedId, List<BranchBudgetAdditional>> entry : groupedByKey.entrySet()) {

			BranchGroupKeyWithAllottedId key = entry.getKey();
			List<BranchBudgetAdditional> group = entry.getValue();
			processedGroups++;

			if (processedGroups % 200 == 0 || processedGroups == totalGroups) {
				long elapsedSec = (System.currentTimeMillis() - startTime) / 1000;
				logger.info("Processing Branch Group {}/{} (ddoCode={}) | Elapsed: {}s", processedGroups, totalGroups,
						key.getDdoCode(), elapsedSec);
			}

			try {
				BranchBudgetAdditional headerBranch = group.get(0);
				String ddoCode = key.getDdoCode(); // branch's own ddo
				String parentDdoCode = key.getParentDdoCode();
				String finyear = key.getFinyear();

				// parent lookup: parent ddo, no allotted id
				AdditionalFundRequest parentAfr = afrLookup.get(key.toParentBudgetGroupKey());

				String wfoId = generateAfrWfoId();
				String refNo = generateAfrRefNo(ddoCode, finyear);

				AdditionalFundRequest afr = new AdditionalFundRequest();
				afr.setWfoid(wfoId);
				afr.setAfrRefNo(refNo);

				FinancialYearIFMS fin = finYearCache.get(finyear);
				if (fin != null && fin.getFinId() != null) {
					afr.setAfrFinId(fin.getFinId());
				}

				afr.setAfrDetailHead(headerBranch.getDetailhdCode());
				afr.setAfrFieldOfficeId(parentDdoCode); // parent field office
				afr.setAfrBranchOfficeId(ddoCode); // this branch's own office id
				afr.setAfrGrantNo(headerBranch.getGrantNo());
				afr.setAfrMajorhdCode(headerBranch.getMajorhdCode());
				afr.setAfrSubMajorhdCode(headerBranch.getSubmajorhdCode());
				afr.setAfrMinorCode(headerBranch.getMinorhdCode());
				afr.setAfrCatId(headerBranch.getBudgetCat());
				afr.setAfrSubHeadId(headerBranch.getSubhdCode());
				afr.setAfrGroupId(headerBranch.getGroupId());
				afr.setAfrSubmittedOn(headerBranch.getSanctionDate());
				afr.setAfrOuRegnId(ddoCode);
				afr.setAfrSanctionLetter(headerBranch.getSanctionLatterNo());
				afr.setAllottedId(headerBranch.getAllottedId());

				if (headerBranch.getSanctionDate() != null) {
					afr.setAfrSanctionDate(
							headerBranch.getSanctionDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
				}

				// Branch rows point to their PARENT's wfoId/refNo
				if (parentAfr != null) {
					afr.setAfrCnsldWfoid(parentAfr.getWfoid());
					afr.setAfrCnsldRef(parentAfr.getAfrRefNo());
				} else {
					noParentFound++;
					logger.warn("No parent AFR found for branch ddoCode={} parentDdoCode={} finyear={}", ddoCode,
							parentDdoCode, finyear);
				}

				afr.setAfrIsAlloted("Y");
				afr.setAfrIsDirect("N");
				afr.setAfrSubmittedBy("SYSTEM_MIGRATION");

				batch.add(afr);
				successGroups++;

				if (batch.size() >= 1000) {
					afrRepo.saveAll(batch);
					em.flush();
					em.clear();
					batch.clear();
					logger.info("Flushed batch. Total success so far: {}", successGroups);
				}

			} catch (Exception ex) {
				failedGroups++;
				logger.error("Failed Branch Group {} of {} | ddoCode={} | Error={}", processedGroups, totalGroups,
						key.getDdoCode(), ex.getMessage(), ex);
			}
		}

		if (!batch.isEmpty()) {
			afrRepo.saveAll(batch);
			em.flush();
			em.clear();
		}

		long totalElapsedSec = (System.currentTimeMillis() - startTime) / 1000;
		logger.info("========== BRANCH Migration Completed in {}s ==========", totalElapsedSec);
		logger.info("Total Groups     : {}", totalGroups);
		logger.info("Success Groups   : {}", successGroups);
		logger.info("Failed Groups    : {}", failedGroups);
		logger.info("No Parent Found  : {}", noParentFound);
	}

	@Autowired
	private FundRequestDetailRepository fundRequestDetailRepo;

	@Transactional
	public void migrateFundRequestDetailFromBeams() {

		long startTime = System.currentTimeMillis();
		logger.info("========== Fund Request Detail Migration (BEAMS) Started ==========");

		List<BeamsBudgetAdditional> beamsData = beamsAdditionalRepo.findByAllocationType("A");
		logger.info("Total Records Fetched from BEAMS_ADDITIONAL : {}", beamsData.size());

		// Preload financial years for finId -> finyear resolution (needed to rebuild
		// lookup key)

		// Preload already-inserted TT (AdditionalFundRequest) rows -> build key ->
		// wfoId map
		List<AdditionalFundRequest> existingAfr = afrRepo.findAll();
		Map<BudgetGroupKeyWithAllottedId, String> wfoIdLookup = afrRepo.findAll().stream().collect(Collectors.toMap(
			    afr -> new BudgetGroupKeyWithAllottedId(afr.getAfrGrantNo(), afr.getAfrMajorhdCode(), afr.getAfrSubMajorhdCode(),
			        afr.getAfrMinorCode(), afr.getAfrSubHeadId(), afr.getAfrOuRegnId(), afr.getAfrDetailHead(),
			        afr.getAfrFinId() != null ? "11" : null, afr.getAfrGroupId(), afr.getAfrCatId(), afr.getAllottedId()),
			    AdditionalFundRequest::getWfoid, (a, b) -> a));
		logger.info("TT lookup map built with {} entries", wfoIdLookup.size());

		int totalRows = beamsData.size();
		int processedRows = 0;
		int successRows = 0;
		int failedRows = 0;
		int noWfoIdFound = 0;

		List<FundRequestDetail> batch = new ArrayList<>(1000);

		for (BeamsBudgetAdditional beam : beamsData) {

			processedRows++;

			if (processedRows % 500 == 0 || processedRows == totalRows) {
				long elapsedSec = (System.currentTimeMillis() - startTime) / 1000;
				logger.info("Processing Row {}/{} | Elapsed: {}s", processedRows, totalRows, elapsedSec);
			}

			try {
				BudgetGroupKeyWithAllottedId key = new BudgetGroupKeyWithAllottedId(beam.getGrantNo(), beam.getMajorhdCode(),
						beam.getSubmajorhdCode(), beam.getMinorhdCode(), beam.getSubhdCode(), beam.getDdoCode(),
						beam.getDetailhdCode(), "11", beam.getGroupId(), beam.getBudgetCat(),beam.getAllottedId());

				String wfoId = wfoIdLookup.get(key);

				if (wfoId == null) {
					noWfoIdFound++;
					logger.warn("No WFOID found for ddoCode={} finyear={} — skipping row", beam.getDdoCode(),
							beam.getFinyear());
					failedRows++;
					continue;
				}

				FundRequestDetail detail = new FundRequestDetail();
//                detail.setAfrdId(generateAfrdId());
				detail.setWfoid(wfoId);
				detail.setAfrdObjCode(beam.getObjCode());
				detail.setAfrdSubObjCode(beam.getSubobjCode());
				detail.setAfrdSubSubobjCode(beam.getSubSubobjCode());

				BigDecimal selectedAmount = null;
				String selectedRemark = null;

				if (beam.getAdBudgetF() != null) {
					selectedAmount = beam.getAdBudgetF();
					selectedRemark = beam.getRemarkF();
				} else if (beam.getAdBudgetI() != null) {
					selectedAmount = beam.getAdBudgetI();
					selectedRemark = beam.getRemarkI();
				} else if (beam.getAdBudgetA() != null) {
					selectedAmount = beam.getAdBudgetA();
					selectedRemark = beam.getRemarkA();
				} else if (beam.getBudgetDdo() != null) {
					selectedAmount = beam.getBudgetDdo();
					selectedRemark = beam.getRemarkDdo();
				}

				if (selectedAmount != null) {
					detail.setAfrdAmount(selectedAmount.toString());
				}
				detail.setAfrdRemark(selectedRemark);

				batch.add(detail);
				successRows++;

				if (batch.size() >= 1000) {
					fundRequestDetailRepo.saveAll(batch);
					em.flush();
					em.clear();
					batch.clear();
					logger.info("Flushed detail batch. Total success so far: {}", successRows);
				}

			} catch (Exception ex) {
				failedRows++;
				logger.error("Failed Row {}/{} | ddoCode={} | Error={}", processedRows, totalRows, beam.getDdoCode(),
						ex.getMessage(), ex);
			}
		}

		if (!batch.isEmpty()) {
			fundRequestDetailRepo.saveAll(batch);
			em.flush();
			em.clear();
		}

		long totalElapsedSec = (System.currentTimeMillis() - startTime) / 1000;
		logger.info("========== Fund Request Detail Migration Completed in {}s ==========", totalElapsedSec);
		logger.info("Total Rows       : {}", totalRows);
		logger.info("Success Rows     : {}", successRows);
		logger.info("Failed Rows      : {}", failedRows);
		logger.info("No WFOID Found   : {}", noWfoIdFound);
	}

	@Transactional
	public void migrateFundRequestDetailFromBranch() {

		long startTime = System.currentTimeMillis();
		logger.info("========== Fund Request Detail Migration (BRANCH) Started ==========");

		List<BranchBudgetAdditional> branchData = branchAdditionalRepo.findByAllocationType("A");
		logger.info("Total Records Fetched from BRANCH_ADDITIONAL : {}", branchData.size());

//        // Preload financial years for finId -> finyear resolution
//        List<FinancialYearIFMS> allFinYears = financialYearRepo.findAll();
//        Map<Long, String> finIdToYear = allFinYears.stream()
//                .collect(Collectors.toMap(FinancialYearIFMS::getFinId, FinancialYearIFMS::getYear, (a, b) -> a));

		// Preload already-inserted TT (AdditionalFundRequest) rows -> build key ->
		// wfoId map
		// Key uses PARENT ddoCode (afrFieldOfficeId), matching how Branch header rows
		// were inserted
		List<AdditionalFundRequest> existingAfr = afrRepo.findAll();
		Map<BudgetGroupKeyWithAllottedId, String> wfoIdLookup = existingAfr.stream().collect(Collectors.toMap(
				afr -> new BudgetGroupKeyWithAllottedId(afr.getAfrGrantNo(), afr.getAfrMajorhdCode(), afr.getAfrSubMajorhdCode(),
						afr.getAfrMinorCode(), afr.getAfrSubHeadId(), afr.getAfrOuRegnId(), afr.getAfrDetailHead(),
						afr.getAfrFinId() != null ? "11" : null, afr.getAfrGroupId(), afr.getAfrCatId() ,afr.getAllottedId()),
				AdditionalFundRequest::getWfoid, (a, b) -> a));

		logger.info("TT lookup map built with {} entries", wfoIdLookup.size());

		int totalRows = branchData.size();
		int processedRows = 0;
		int successRows = 0;
		int failedRows = 0;
		int noWfoIdFound = 0;

		List<FundRequestDetail> batch = new ArrayList<>(1000);

		for (BranchBudgetAdditional branch : branchData) {

			processedRows++;

			if (processedRows % 500 == 0 || processedRows == totalRows) {
				long elapsedSec = (System.currentTimeMillis() - startTime) / 1000;
				logger.info("Processing Row {}/{} | Elapsed: {}s", processedRows, totalRows, elapsedSec);
			}

			try {
				// NOTE: lookup uses parentDdoCode, since that's the ddoCode the parent
				// TT (field-with-branch) row was inserted under
				BudgetGroupKeyWithAllottedId key = new BudgetGroupKeyWithAllottedId(branch.getGrantNo(), branch.getMajorhdCode(),
						branch.getSubmajorhdCode(), branch.getMinorhdCode(), branch.getSubhdCode(), branch.getDdoCode(),
						branch.getDetailhdCode(), "11", branch.getGroupId(), branch.getBudgetCat(),branch.getAllottedId());

				String wfoId = wfoIdLookup.get(key);

				if (wfoId == null) {
					noWfoIdFound++;
					logger.warn("No WFOID found for branch ddoCode={} parentDdoCode={} finyear={} — skipping row",
							branch.getDdoCode(), branch.getParentDdoCode(), branch.getFinyear());
					failedRows++;
					continue;
				}

				FundRequestDetail detail = new FundRequestDetail();
//                detail.setAfrdId(generateAfrdId());
				detail.setWfoid(wfoId);
				detail.setAfrdObjCode(branch.getObjCode());
				detail.setAfrdSubObjCode(branch.getSubobjCode());
				detail.setAfrdSubSubobjCode(branch.getSubSubobjCode());

				detail.setAfrdRemark(branch.getRemark());

				if (branch.getBudgetF() != null) {
					detail.setAfrdAmount(branch.getBudgetF().toString());
				} else {
					detail.setAfrdAmount(branch.getBudget().toString());
				}

				batch.add(detail);
				successRows++;

				if (batch.size() >= 1000) {
					fundRequestDetailRepo.saveAll(batch);
					em.flush();
					em.clear();
					batch.clear();
					logger.info("Flushed detail batch. Total success so far: {}", successRows);
				}

			} catch (Exception ex) {
				failedRows++;
				logger.error("Failed Row {}/{} | ddoCode={} | Error={}", processedRows, totalRows, branch.getDdoCode(),
						ex.getMessage(), ex);
			}
		}

		if (!batch.isEmpty()) {
			fundRequestDetailRepo.saveAll(batch);
			em.flush();
			em.clear();
		}

		long totalElapsedSec = (System.currentTimeMillis() - startTime) / 1000;
		logger.info("========== Fund Request Detail (BRANCH) Migration Completed in {}s ==========", totalElapsedSec);
		logger.info("Total Rows       : {}", totalRows);
		logger.info("Success Rows     : {}", successRows);
		logger.info("Failed Rows      : {}", failedRows);
		logger.info("No WFOID Found   : {}", noWfoIdFound);
	}

	///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//    //For withdrawal
	
	private static final DateTimeFormatter DD_MM_YYYY = DateTimeFormatter.ofPattern("dd/MM/yyyy");

	/**
	 * Given a finyear string like "2026-2027", returns "13/04/2026" — i.e. 13 April
	 * of the FIRST (starting) calendar year of that financial year.
	 * Falls back to null (logged) if the finyear string can't be parsed.
	 */
	private String resolveFinYearStartDate(String finyear) {
	    if (finyear == null || finyear.isBlank()) {
	        logger.warn("finyear is null/blank — cannot derive fallback sanction date");
	        return null;
	    }

	    try {
	        String startYearStr = finyear.split("-")[0].trim();
	        int startYear = Integer.parseInt(startYearStr);

	        LocalDate fallback = LocalDate.of(startYear, 4, 13); // 13 April of the start year
	        return fallback.format(DD_MM_YYYY);

	    } catch (Exception ex) {
	        logger.warn("Could not parse start year from finyear='{}' — no fallback date set", finyear, ex);
	        return null;
	    }
	}

	@Autowired
	private TtIfmsFundWithdrawalRepository fundWithdrawalRepo;

	@Transactional
	public void migrateFundWithdrawalFromBeams() {

		long startTime = System.currentTimeMillis();
		logger.info("========== Fund Withdrawal Migration (BEAMS) Started ==========");

		List<BeamsBudgetAdditional> beamsData = beamsAdditionalRepo.findByAllocationType("W");
		logger.info("Total Records Fetched from BEAMS_ADDITIONAL : {}", beamsData.size());

		Map<BudgetGroupKeyWithAllottedId, List<BeamsBudgetAdditional>> groupedByKey = beamsData.stream()
				.collect(Collectors.groupingBy(b -> new BudgetGroupKeyWithAllottedId(b.getGrantNo(), b.getMajorhdCode(),
						b.getSubmajorhdCode(), b.getMinorhdCode(), b.getSubhdCode(), b.getDdoCode(),
						b.getDetailhdCode(), b.getFinyear(), b.getGroupId(), b.getBudgetCat(),b.getAllottedId())));

		// ---- cache FinancialYear lookups instead of querying per group ----
		List<FinancialYearIFMS> allFinYears = financialYearRepo.findAll();
		Map<String, FinancialYearIFMS> finYearCache = allFinYears.stream()
				.collect(Collectors.toMap(FinancialYearIFMS::getYear, f -> f, (a, b) -> a));

		int totalGroups = groupedByKey.size();
		int processedGroups = 0;
		int successGroups = 0;
		int failedGroups = 0;

		List<TtIfmsFundWithdrawal> batch = new ArrayList<>(1000);

		for (Map.Entry<BudgetGroupKeyWithAllottedId, List<BeamsBudgetAdditional>> entry : groupedByKey.entrySet()) {

			BudgetGroupKeyWithAllottedId key = entry.getKey();
			List<BeamsBudgetAdditional> group = entry.getValue();
			processedGroups++;

			if (processedGroups % 200 == 0 || processedGroups == totalGroups) {
				long elapsedSec = (System.currentTimeMillis() - startTime) / 1000;
				logger.info("Processing Group {}/{} (ddoCode={}) | Elapsed: {}s", processedGroups, totalGroups,
						key.getDdoCode(), elapsedSec);
			}

			try {
				BeamsBudgetAdditional headerBeam = group.get(0);
				String ddoCode = key.getDdoCode();
				String finyear = key.getFinyear();

				String wfoId = generateAfrWfoId(); // reuse existing generator; rename if you have a withdrawal-specific
													// one
				String refNo = generateAfrRefNo(ddoCode, finyear);

				TtIfmsFundWithdrawal fwd = new TtIfmsFundWithdrawal();
				fwd.setWfoId(wfoId);
				fwd.setFwdRefNo(refNo);
				fwd.setFwdOuRegnId(ddoCode);
				fwd.setOuId(ddoCode);
				fwd.setFwdFinYear(finyear);

				Long finId = resolveFinId(finyear); // was: finYearCache.get(finyear)
				if (finId != null) {
				    fwd.setFwdFinId(finId);
				}

				fwd.setGrantNo(headerBeam.getGrantNo());
				fwd.setMajorHdCode(headerBeam.getMajorhdCode());
				fwd.setSubMajorHdCode(headerBeam.getSubmajorhdCode());
				fwd.setMinorHdCode(headerBeam.getMinorhdCode());
				fwd.setSubHdCode(headerBeam.getSubhdCode());
				fwd.setDetailHead(headerBeam.getDetailhdCode());
				fwd.setCatCode(headerBeam.getBudgetCat());
				fwd.setGroupId(headerBeam.getGroupId());
				fwd.setFwddSnctnLttrNo(headerBeam.getSanctionLatterNo());
				fwd.setFwdForwardTo("BEAMS");
				fwd.setAllottedId(headerBeam.getAllottedId());

				if (headerBeam.getSanctionDate() != null) {
				    fwd.setFwddSnctnDate(
				            headerBeam.getSanctionDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
				    fwd.setFwddInitiatedOn(
				            headerBeam.getSanctionDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
				} else {
				    String fallbackDate = resolveFinYearStartDate(finyear);
				    fwd.setFwddSnctnDate(fallbackDate);
				    fwd.setFwddInitiatedOn(fallbackDate);
				}

				fwd.setFwddInitiatedBy("SYSTEM_MIGRATION");
				

				// ---- directly read AugumentOU from DB to resolve OU_TYPE / state unit ----
				Optional<BeamsDdoList> ouOpt = beamsDdoListRepository.findByDdoCd(ddoCode);

				if (ouOpt.isPresent()) {

				    BeamsDdoList ou = ouOpt.get();

				    fwd.setOuType(ou.getDdoType());
				    fwd.setFwdOuStateUnit(ou.getDdoState());

				} else {

				    logger.warn("No BeamsDdoList found for ddoCode={} in group {}/{}",
				            ddoCode, processedGroups, totalGroups);
				}

				batch.add(fwd);
				successGroups++;

				if (batch.size() >= 1000) {
					fundWithdrawalRepo.saveAll(batch);
					em.flush();
					em.clear();
					batch.clear();
					logger.info("Flushed batch. Total success so far: {}", successGroups);
				}

			} catch (Exception ex) {
				failedGroups++;
				logger.error("Failed Group {} of {} | ddoCode={} | Error={}", processedGroups, totalGroups,
						key.getDdoCode(), ex.getMessage(), ex);
			}
		}

		if (!batch.isEmpty()) {
			fundWithdrawalRepo.saveAll(batch);
			em.flush();
			em.clear();
		}

		long totalElapsedSec = (System.currentTimeMillis() - startTime) / 1000;
		logger.info("========== Fund Withdrawal Migration Completed in {}s ==========", totalElapsedSec);
		logger.info("Total Groups   : {}", totalGroups);
		logger.info("Success Groups : {}", successGroups);
		logger.info("Failed Groups  : {}", failedGroups);
	}
	@Autowired
	private BeamsDdoListRepository beamsDdoListRepository;

	@Transactional
	public void migrateFundWithdrawalFromBranch() {

		long startTime = System.currentTimeMillis();
		logger.info("========== Fund Withdrawal Migration (BRANCH) Started ==========");

		List<BranchBudgetAdditional> branchData = branchAdditionalRepo.findByAllocationType("W");
		logger.info("Total Records Fetched from BRANCH_ADDITIONAL : {}", branchData.size());

		// Group branch records by the 10-column key + parentDdoCode (branch's own
		// ddoCode as key.ddoCode)
		Map<BranchGroupKeyWithAllottedId, List<BranchBudgetAdditional>> groupedByKey = branchData.stream()
				.collect(Collectors.groupingBy(b -> new BranchGroupKeyWithAllottedId(b.getGrantNo(), b.getMajorhdCode(),
						b.getSubmajorhdCode(), b.getMinorhdCode(), b.getSubhdCode(), b.getDdoCode(),
						b.getDetailhdCode(), b.getFinyear(), b.getGroupId(), b.getBudgetCat(),
						b.getAllottedId(), b.getParentDdoCode())));

		// Preload financial years for id<->string resolution
		List<FinancialYearIFMS> allFinYears = financialYearRepo.findAll();
		Map<String, FinancialYearIFMS> finYearCache = allFinYears.stream()
				.collect(Collectors.toMap(FinancialYearIFMS::getYear, f -> f, (a, b) -> a));
		Map<Long, String> finIdToYear = allFinYears.stream()
				.collect(Collectors.toMap(FinancialYearIFMS::getFinId, FinancialYearIFMS::getYear, (a, b) -> a));

		// Preload existing TT_IFMS_FUND_WITHDRAWAL header rows (inserted from BEAMS
		// step) for parent lookup
		List<TtIfmsFundWithdrawal> existingHeaders = fundWithdrawalRepo.findAll();
		Map<BudgetGroupKey, TtIfmsFundWithdrawal> ttLookup = existingHeaders.stream()
				.collect(Collectors.toMap(tt -> new BudgetGroupKey(tt.getGrantNo(), tt.getMajorHdCode(),
						tt.getSubMajorHdCode(), tt.getMinorHdCode(), tt.getSubHdCode(), tt.getOuId(),
						tt.getDetailHead(),"2026-2027",
						tt.getGroupId(), tt.getCatCode()), tt -> tt, (a, b) -> a));

		int totalGroups = groupedByKey.size();
		int processedGroups = 0;
		int successGroups = 0;
		int failedGroups = 0;
		int noParentFound = 0;

		List<TtIfmsFundWithdrawal> batch = new ArrayList<>(1000);

		for (Map.Entry<BranchGroupKeyWithAllottedId, List<BranchBudgetAdditional>> entry : groupedByKey.entrySet()) {

			BranchGroupKeyWithAllottedId key = entry.getKey();
			List<BranchBudgetAdditional> group = entry.getValue();
			processedGroups++;

			if (processedGroups % 200 == 0 || processedGroups == totalGroups) {
				long elapsedSec = (System.currentTimeMillis() - startTime) / 1000;
				logger.info("Processing Branch Group {}/{} (ddoCode={}) | Elapsed: {}s", processedGroups, totalGroups,
						key.getDdoCode(), elapsedSec);
			}

			try {
				BranchBudgetAdditional headerBranch = group.get(0);
				String ddoCode = key.getDdoCode(); // branch's own ddo
				String parentDdoCode = key.getParentDdoCode();
				String finyear = key.getFinyear();

				// Build the lookup key using the PARENT's ddoCode to find the field-level
				// withdrawal header
				BudgetGroupKey parentKey = key.toParentBudgetGroupKey();
				TtIfmsFundWithdrawal parentHeader = ttLookup.get(parentKey);

				String wfoId = generateAfrWfoId();
				String refNo = generateAfrRefNo(ddoCode, finyear);

				TtIfmsFundWithdrawal fwd = new TtIfmsFundWithdrawal();
				fwd.setWfoId(wfoId);
				fwd.setFwdRefNo(refNo);
				fwd.setFwdOuRegnId(ddoCode);
				fwd.setOuId(ddoCode);
				fwd.setFwdFinYear(finyear);

				Long finId = resolveFinId(finyear); // was: finYearCache.get(finyear)
				if (finId != null) {
				    fwd.setFwdFinId(finId);
				}

				fwd.setGrantNo(headerBranch.getGrantNo());
				fwd.setMajorHdCode(headerBranch.getMajorhdCode());
				fwd.setSubMajorHdCode(headerBranch.getSubmajorhdCode());
				fwd.setMinorHdCode(headerBranch.getMinorhdCode());
				fwd.setSubHdCode(headerBranch.getSubhdCode());
				fwd.setDetailHead(headerBranch.getDetailhdCode());
				fwd.setCatCode(headerBranch.getBudgetCat());
				fwd.setGroupId(headerBranch.getGroupId());
				fwd.setFwddSnctnLttrNo(headerBranch.getSanctionLatterNo());
				fwd.setAllottedId(headerBranch.getAllottedId());

				if (headerBranch.getSanctionDate() != null) {
				    fwd.setFwddSnctnDate(
				    		headerBranch.getSanctionDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
				    fwd.setFwddInitiatedOn(
				    		headerBranch.getSanctionDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
				} else {
				    String fallbackDate = resolveFinYearStartDate(finyear);
				    fwd.setFwddSnctnDate(fallbackDate);
				    fwd.setFwddInitiatedOn(fallbackDate);
				}

				fwd.setFwddInitiatedBy("SYSTEM_MIGRATION");

				// ---- resolve OU_TYPE directly from AUGMS_OU for this branch's own ddoCode
				// ----
				Optional<BeamsDdoList> ouOpt = beamsDdoListRepository.findByDdoCd(ddoCode);

				if (ouOpt.isPresent()) {

				    BeamsDdoList ou = ouOpt.get();

				    fwd.setOuType(ou.getDdoType());
				    fwd.setFwdOuStateUnit(ou.getDdoState());

				} else {

				    logger.warn("No BeamsDdoList found for ddoCode={} in group {}/{}",
				            ddoCode, processedGroups, totalGroups);
				}
				fwd.setFwdForwardTo("BRANCH");

				// ---------------- Link branch row to PARENT's withdrawal header (no cnsld
				// fields on TT) ----------------
//				if (parentHeader != null) {
//					fwd.setFwdForwardTo(parentHeader.getWfoId());
//				} else {
//					noParentFound++;
//					logger.warn(
//							"No parent TT_IFMS_FUND_WITHDRAWAL header found for branch ddoCode={} parentDdoCode={} finyear={}",
//							ddoCode, parentDdoCode, finyear);
					// decide fallback: leave null, or set some sentinel value, per your business
					// rule
//				}

				batch.add(fwd);
				successGroups++;

				if (batch.size() >= 1000) {
					fundWithdrawalRepo.saveAll(batch);
					em.flush();
					em.clear();
					batch.clear();
					logger.info("Flushed batch. Total success so far: {}", successGroups);
				}

			} catch (Exception ex) {
				failedGroups++;
				logger.error("Failed Branch Group {} of {} | ddoCode={} | Error={}", processedGroups, totalGroups,
						key.getDdoCode(), ex.getMessage(), ex);
			}
		}

		if (!batch.isEmpty()) {
			fundWithdrawalRepo.saveAll(batch);
			em.flush();
			em.clear();
		}

		long totalElapsedSec = (System.currentTimeMillis() - startTime) / 1000;
		logger.info("========== Fund Withdrawal (BRANCH) Migration Completed in {}s ==========", totalElapsedSec);
		logger.info("Total Groups     : {}", totalGroups);
		logger.info("Success Groups   : {}", successGroups);
		logger.info("Failed Groups    : {}", failedGroups);
		logger.info("No Parent Found  : {}", noParentFound);
	}

	@Autowired
	private TlIfmsFundWithdrawalDtlRepository fundWithdrawalDtlRepo;

	@Transactional
	public void migrateFundWithdrawalDetailFromBranch() {

		long startTime = System.currentTimeMillis();
		logger.info("========== Fund Withdrawal Detail Migration (BRANCH) Started ==========");

		List<BranchBudgetAdditional> branchData = branchAdditionalRepo.findByAllocationType("W");
		logger.info("Total Records Fetched from BRANCH_ADDITIONAL : {}", branchData.size());

		Map<BranchGroupKeyWWithAllottedId, List<BranchBudgetAdditional>> groupedByKey = branchData.stream()
				.collect(Collectors.groupingBy(b -> new BranchGroupKeyWWithAllottedId(b.getGrantNo(), b.getMajorhdCode(),
						b.getSubmajorhdCode(), b.getMinorhdCode(), b.getSubhdCode(), b.getDdoCode(),
						b.getDetailhdCode(), b.getFinyear(), b.getGroupId(), b.getBudgetCat(),b.getAllottedId())));

		// Preload existing TT_IFMS_FUND_WITHDRAWAL header rows (inserted from BEAMS
		// step) for parent lookup
		List<TtIfmsFundWithdrawal> existingHeaders = fundWithdrawalRepo.findAll();
		Map<BudgetGroupKeyWithAllottedId, TtIfmsFundWithdrawal> ttLookup = existingHeaders.stream()
				.collect(Collectors.toMap(tt -> new BudgetGroupKeyWithAllottedId(tt.getGrantNo(), tt.getMajorHdCode(),
						tt.getSubMajorHdCode(), tt.getMinorHdCode(), tt.getSubHdCode(), tt.getOuId(),
						tt.getDetailHead(), tt.getFwdFinYear(), tt.getGroupId(), tt.getCatCode(),tt.getAllottedId()), tt -> tt,
						(a, b) -> a));

		int totalGroups = groupedByKey.size();
		int processedGroups = 0;
		int successGroups = 0;
		int failedGroups = 0;
		int noParentFound = 0;

		List<TlIfmsFundWithdrawalDtl> batch = new ArrayList<>(1000);

		// ---- track exactly which groups failed and why, for end-of-run diagnostics
		// ----
		List<String> failedKeys = new ArrayList<>();

		for (Map.Entry<BranchGroupKeyWWithAllottedId, List<BranchBudgetAdditional>> entry : groupedByKey.entrySet()) {

			BranchGroupKeyWWithAllottedId key = entry.getKey();
			List<BranchBudgetAdditional> group = entry.getValue();
			processedGroups++;

			if (processedGroups % 200 == 0 || processedGroups == totalGroups) {
				long elapsedSec = (System.currentTimeMillis() - startTime) / 1000;
				logger.info("Processing Branch Group {}/{} (ddoCode={}) | Elapsed: {}s", processedGroups, totalGroups,
						key.getDdoCode(), elapsedSec);
			}

			try {
				String ddoCode = key.getDdoCode();
//				String parentDdoCode = key.get;

				BudgetGroupKeyWithAllottedId parentKey = key.toBudgetGroupKeyWithAllottedId();
				TtIfmsFundWithdrawal parentHeader = ttLookup.get(parentKey);

				if (parentHeader == null) {
				    noParentFound++;
				    failedGroups++;
				    String msg = String.format("NO_PARENT | key=%s | ddoCode=%s ", key, ddoCode);
				    logger.warn(msg);
				    failedKeys.add(msg);
				    continue;
				}

				String wfoId = parentHeader.getWfoId();

				// ---- resolve OU type for this branch's own ddoCode, directly from DB ----
				Optional<AugumentOU> ouOpt = augumentOURepository.findById(ddoCode);
				String ouTypeId = ouOpt.map(AugumentOU::getOuTypeId).orElse(null);
				if (ouTypeId == null) {
					logger.warn(
							"No AugumentOU found for ouId={} in group {}/{} — amount will not be routed to either field",
							ddoCode, processedGroups, totalGroups);
				}

				for (BranchBudgetAdditional beam : group) {
				    TlIfmsFundWithdrawalDtl dtl = new TlIfmsFundWithdrawalDtl();
				    dtl.setWfoId(wfoId);
				    dtl.setFwddRemark(beam.getRemark());
				    dtl.setFwddObject(beam.getObjCode());
				    dtl.setFwddSubObject(beam.getSubobjCode());
				    dtl.setFwddSubSubObject(beam.getSubSubobjCode());

				    // ---- check both budgetF and budget, prefer budgetF if present ----
				    String amount = beam.getBudgetF() != null ? beam.getBudgetF().toString()
				            : (beam.getBudget() != null ? beam.getBudget().toString() : null);

				    dtl.setFwddProposedAmount(amount); // was: budgetF only, now matches the same fallback logic
			        dtl.setFwddAmount(amount);

				    // ---- route the amount based on OU type ----
				    if ("FIELD".equalsIgnoreCase(ouTypeId)) {
				        dtl.setFwddAcnAmt(amount);
				    } else if ("BRANCH".equalsIgnoreCase(ouTypeId)) {
				        dtl.setFwddAmount(amount);
				    } else {
				        dtl.setFwddAmount(amount);
				        logger.warn("Unrecognized OU type '{}' for ddoCode={} — defaulted amount into FWDD_AMOUNT",
				                ouTypeId, ddoCode);
				    }

				    batch.add(dtl);
				}

				successGroups++;

				if (batch.size() >= 1000) {
					fundWithdrawalDtlRepo.saveAll(batch);
					em.flush();
					em.clear();
					batch.clear();
					logger.info("Flushed batch. Total success so far: {}", successGroups);
				}

			} catch (Exception ex) {
				failedGroups++;

				// ---- walk the exception's cause chain to find the actual root cause ----
				Throwable root = ex;
				while (root.getCause() != null && root.getCause() != root) {
					root = root.getCause();
				}

				String msg = String.format("EXCEPTION | key=%s | ddoCode=%s | RootCause=%s", key, key.getDdoCode(),
						root.getMessage());
				logger.error(msg, ex);
				failedKeys.add(msg);
			}
		}

		if (!batch.isEmpty()) {
			try {
				fundWithdrawalDtlRepo.saveAll(batch);
				em.flush();
				em.clear();
			} catch (Exception ex) {
				Throwable root = ex;
				while (root.getCause() != null && root.getCause() != root) {
					root = root.getCause();
				}
				String msg = String.format("EXCEPTION on final flush | batchSize=%d | RootCause=%s", batch.size(),
						root.getMessage());
				logger.error(msg, ex);
				failedKeys.add(msg);
			}
		}

		long totalElapsedSec = (System.currentTimeMillis() - startTime) / 1000;
		logger.info("========== Fund Withdrawal Detail (BRANCH) Migration Completed in {}s ==========",
				totalElapsedSec);
		logger.info("Total Groups     : {}", totalGroups);
		logger.info("Success Groups   : {}", successGroups);
		logger.info("Failed Groups    : {}", failedGroups);
		logger.info("No Parent Found  : {}", noParentFound);

		// ---- dump every failed key with its reason, so failures are traceable without
		// scrolling logs ----
		logger.info("========== Failed Keys ({} total) ==========", failedKeys.size());
		failedKeys.forEach(logger::info);
	}

	public void migrateFundWithdrawalDetailFromBeams() {

		long startTime = System.currentTimeMillis();
		logger.info("========== Fund Withdrawal Detail Migration (BEAMS) Started ==========");

		List<BeamsBudgetAdditional> beamsData = beamsAdditionalRepo.findByAllocationType("W");
		logger.info("Total Records Fetched from BEAMS_ADDITIONAL : {}", beamsData.size());

		// Preload already-inserted TT (TtIfmsFundWithdrawal) rows -> build key -> wfoId
		// map
		List<TtIfmsFundWithdrawal> existingHeaders = fundWithdrawalRepo.findAll();
		Map<BudgetGroupKeyWithAllottedId, String> wfoIdLookup = fundWithdrawalRepo.findAll().stream().collect(Collectors.toMap(
		        fw -> new BudgetGroupKeyWithAllottedId(
		                fw.getGrantNo(),
		                fw.getMajorHdCode(),
		                fw.getSubMajorHdCode(),
		                fw.getMinorHdCode(),
		                fw.getSubHdCode(),
		                fw.getFwdOuRegnId(),
		                fw.getDetailHead(),
		                "11",
		                fw.getGroupId(),
		                fw.getCatCode(),
		                fw.getAllottedId()),
		        TtIfmsFundWithdrawal::getWfoId,
		        (a, b) -> a));
		logger.info("TT lookup map built with {} entries", wfoIdLookup.size());

		int totalRows = beamsData.size();
		int processedRows = 0;
		int successRows = 0;
		int failedRows = 0;
		int noWfoIdFound = 0;

		List<TlIfmsFundWithdrawalDtl> batch = new ArrayList<>(1000);

		// ---- cache OU type lookups per ddoCode so we don't hit AUGMS_OU once per row
		// ----
		Map<String, String> ouTypeCache = new HashMap<>();

		for (BeamsBudgetAdditional beam : beamsData) {

			processedRows++;

			if (processedRows % 500 == 0 || processedRows == totalRows) {
				long elapsedSec = (System.currentTimeMillis() - startTime) / 1000;
				logger.info("Processing Row {}/{} | Elapsed: {}s", processedRows, totalRows, elapsedSec);
			}

			try {
				BudgetGroupKeyWithAllottedId key = new BudgetGroupKeyWithAllottedId(beam.getGrantNo(), beam.getMajorhdCode(),
						beam.getSubmajorhdCode(), beam.getMinorhdCode(), beam.getSubhdCode(), beam.getDdoCode(),
						beam.getDetailhdCode(),"11", beam.getGroupId(), beam.getBudgetCat(),beam.getAllottedId());

				String wfoId = wfoIdLookup.get(key);

				if (wfoId == null) {
					noWfoIdFound++;
					logger.warn("No WFOID found for ddoCode={} finyear={} — skipping row", beam.getDdoCode(),
							beam.getFinyear());
					failedRows++;
					continue;
				}

				String ddoCode = beam.getDdoCode();

				TlIfmsFundWithdrawalDtl dtl = new TlIfmsFundWithdrawalDtl();
				dtl.setWfoId(wfoId);
				dtl.setFwddObject(beam.getObjCode());
				dtl.setFwddSubObject(beam.getSubobjCode());
				dtl.setFwddSubSubObject(beam.getSubSubobjCode());

				// ---- cascading amount + remark fallback, same as AFR detail flow ----
				BigDecimal selectedAmount = null;
				String selectedRemark = null;

				if (beam.getAdBudgetF() != null) {
					selectedAmount = beam.getAdBudgetF();
					selectedRemark = beam.getRemarkF();
				} else if (beam.getAdBudgetI() != null) {
					selectedAmount = beam.getAdBudgetI();
					selectedRemark = beam.getRemarkI();
				} else if (beam.getAdBudgetA() != null) {
					selectedAmount = beam.getAdBudgetA();
					selectedRemark = beam.getRemarkA();
				} else if (beam.getBudgetDdo() != null) {
					selectedAmount = beam.getBudgetDdo();
					selectedRemark = beam.getRemarkDdo();
				}

				dtl.setFwddRemark(selectedRemark);

				String amount = selectedAmount != null ? selectedAmount.toString() : null;

				// ---- resolve OU type for this ddoCode (cached) and route the amount
				// accordingly ----
				String ouTypeId = ouTypeCache.computeIfAbsent(ddoCode,
						code -> augumentOURepository.findById(code).map(AugumentOU::getOuTypeId).orElse(null));

				if (ouTypeId == null) {
					logger.warn(
							"No AugumentOU found for ouId={} at row {}/{} — amount will not be routed to either field",
							ddoCode, processedRows, totalRows);
				}
		        dtl.setFwddAmount(amount);

				if ("FIELD".equalsIgnoreCase(ouTypeId)) {
					dtl.setFwddAcnAmt(amount);
				} else if ("BRANCH".equalsIgnoreCase(ouTypeId)) {
					dtl.setFwddAmount(amount);
				} else {
					// unknown/missing OU type — fall back to FWDD_AMOUNT so data isn't silently
					// lost
					dtl.setFwddAmount(amount);
					if (ouTypeId != null) {
						logger.warn("Unrecognized OU type '{}' for ddoCode={} — defaulted amount into FWDD_AMOUNT",
								ouTypeId, ddoCode);
					}
				}

				// TODO: fwddHeadId / fwddPlan / fwddNonPlan / fwddProposedAmount —
				// no clear source field identified yet on BeamsBudgetAdditional for withdrawal
				// rows

				batch.add(dtl);
				successRows++;

				if (batch.size() >= 1000) {
					fundWithdrawalDtlRepo.saveAll(batch);
					em.flush();
					em.clear();
					batch.clear();
					logger.info("Flushed detail batch. Total success so far: {}", successRows);
				}

			} catch (Exception ex) {
				failedRows++;
				logger.error("Failed Row {}/{} | ddoCode={} | Error={}", processedRows, totalRows, beam.getDdoCode(),
						ex.getMessage(), ex);
			}
		}

		if (!batch.isEmpty()) {
			fundWithdrawalDtlRepo.saveAll(batch);
			em.flush();
			em.clear();
		}

		long totalElapsedSec = (System.currentTimeMillis() - startTime) / 1000;
		logger.info("========== Fund Withdrawal Detail (BEAMS) Migration Completed in {}s ==========", totalElapsedSec);
		logger.info("Total Rows       : {}", totalRows);
		logger.info("Success Rows     : {}", successRows);
		logger.info("Failed Rows      : {}", failedRows);
		logger.info("No WFOID Found   : {}", noWfoIdFound);
	}

	
	
	
	
	
	
	
	
	
	
	
	
	@Autowired
	private TtIfmsBudgetSurrenderRepository ttIfmsBudgetSurrenderRepository;
	
	private String generateBstWfoId() {
	    String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
	    long seq = wfoSequence.incrementAndGet();
	    return String.format("BUDGETSURRENDERPROCESS%s%06d", timestamp, seq);
	}

	private String generateBstRefNo(String ddoCode, String finyear, boolean isBranch) {
	    long next = refSequence.incrementAndGet();
	    if (isBranch) {
	        return String.format("BS-FO/CON/%s/%s/%d", ddoCode, finyear, next);
	    }
	    return String.format("BS-FO/%s/%s/%d", ddoCode, finyear, next);
	}
	
	private String generateBstRefNoB(String ddoCode, String finyear) {
	    long next = refSequence.incrementAndGet();
	    return String.format("BS-BO/%s/%s/%d", ddoCode, finyear, next);
	}
	
	

	@Transactional
	public void migrateBudgetSurrenderFromBeams() {

	    long startTime = System.currentTimeMillis();
	    logger.info("========== Budget Surrender Migration (BEAMS) Started ==========");

	    List<BeamsBudgetAdditional> beamsData = beamsAdditionalRepo.findByAllocationType("S"); 
	    logger.info("Total Records Fetched from BEAMS (Surrender) : {}", beamsData.size());

	    Map<BudgetGroupKeyWithAllottedId, List<BeamsBudgetAdditional>> groupedByKey = beamsData.stream()
	            .collect(Collectors.groupingBy(b -> new BudgetGroupKeyWithAllottedId(b.getGrantNo(), b.getMajorhdCode(),
	                    b.getSubmajorhdCode(), b.getMinorhdCode(), b.getSubhdCode(), b.getDdoCode(),
	                    b.getDetailhdCode(), b.getFinyear(), b.getGroupId(), b.getBudgetCat(),b.getAllottedId())));

	    DdoClassification ddoClassification = this.ddoClassificationCache;

	    int totalGroups = groupedByKey.size();
	    int processedGroups = 0, successGroups = 0, failedGroups = 0;

	    List<TtIfmsBudgetSurrender> batch = new ArrayList<>(1000);

	    for (Map.Entry<BudgetGroupKeyWithAllottedId, List<BeamsBudgetAdditional>> entry : groupedByKey.entrySet()) {

	    	BudgetGroupKeyWithAllottedId key = entry.getKey();
	        List<BeamsBudgetAdditional> group = entry.getValue();
	        processedGroups++;

	        if (processedGroups % 200 == 0 || processedGroups == totalGroups) {
	            long elapsedSec = (System.currentTimeMillis() - startTime) / 1000;
	            logger.info("Processing Group {}/{} (ddoCode={}) | Elapsed: {}s", processedGroups, totalGroups,
	                    key.getDdoCode(), elapsedSec);
	        }

	        try {
	            BeamsBudgetAdditional headerBeam = group.get(0);
	            String ddoCode = key.getDdoCode();
	            String finyear = key.getFinyear();

	            boolean isBranch = ddoClassification.fieldWithBranch.contains(ddoCode);
	            boolean isWithoutBranch = ddoClassification.fieldWithoutBranch.contains(ddoCode);

	            String wfoId = generateBstWfoId();
	            String refNo = generateBstRefNo(ddoCode, finyear, isBranch);

	            TtIfmsBudgetSurrender bst = new TtIfmsBudgetSurrender();
	            bst.setWfoid(wfoId);
	            bst.setBstSurrenderRefNo(refNo);
	            
				Long finId = resolveFinId(finyear); // was: finYearCache.get(finyear)
				if (finId != null) {
					bst.setBstFinId(finId);
				}

	            bst.setBstDetailHead(headerBeam.getDetailhdCode());
	            bst.setBstGrantNo(headerBeam.getGrantNo());
	            bst.setBstMajorhdCode(headerBeam.getMajorhdCode());
	            bst.setBstSubMajorhdCode(headerBeam.getSubmajorhdCode());
	            bst.setBstMinorCode(headerBeam.getMinorhdCode());
	            bst.setBstCatId(headerBeam.getBudgetCat());
	            bst.setBstSubHeadId(headerBeam.getSubhdCode());
	            bst.setBstGroupId(headerBeam.getGroupId());
	            bst.setBstSanctionLetter(headerBeam.getSanctionLatterNo());
	            bst.setBstBranchOfficeId(headerBeam.getDdoCode());
	            bst.setAllottedId(headerBeam.getAllottedId());

	            if (headerBeam.getSanctionDate() != null) {
	                Date sanctionDate = Date.from(headerBeam.getSanctionDate()
	                        .atZone(ZoneId.systemDefault()).toInstant());
	                bst.setBstSubmittedOn(sanctionDate);
	                bst.setBstSanOrderDate(sanctionDate);
	            }

	            if (isBranch) {
	                // Field WITH branch: own wfoid used as consolidated wfoid, literal "CONSOLIDATED" as ref,
	                // field office set to the branch office id
	                bst.setBstCnsldWfoid(wfoId);
	                bst.setBstCnsldRef("CONSOLIDATED");
	                bst.setBstFieldOfficeId(ddoCode); // TODO: where does this come from?
	            } else if (isWithoutBranch) {
	                // Field WITHOUT branch: consolidated wfoid/ref just mirror the record's own wfoid/refNo,
	                // field office set to the parent id
	                bst.setBstCnsldWfoid(wfoId);
	                bst.setBstCnsldRef(refNo);
	                bst.setBstFieldOfficeId(ddoCode); // TODO: where does this come from?
	            }

	            batch.add(bst);
	            successGroups++;

	            if (batch.size() >= 1000) {
	            	ttIfmsBudgetSurrenderRepository.saveAll(batch);
	                em.flush();
	                em.clear();
	                batch.clear();
	                logger.info("Flushed batch. Total success so far: {}", successGroups);
	            }

	        } catch (Exception ex) {
	            failedGroups++;
	            logger.error("Failed Group {} of {} | ddoCode={} | Error={}", processedGroups, totalGroups,
	                    key.getDdoCode(), ex.getMessage(), ex);
	        }
	    }

	    if (!batch.isEmpty()) {
	    	ttIfmsBudgetSurrenderRepository.saveAll(batch);
	        em.flush();
	        em.clear();
	    }

	    long totalElapsedSec = (System.currentTimeMillis() - startTime) / 1000;
	    logger.info("========== BEAMS Surrender Migration Completed in {}s ==========", totalElapsedSec);
	    logger.info("Total Groups   : {}", totalGroups);
	    logger.info("Success Groups : {}", successGroups);
	    logger.info("Failed Groups  : {}", failedGroups);
	}

	
	@Transactional
	public void migrateBudgetSurrenderFromBranch() {

	    long startTime = System.currentTimeMillis();
	    logger.info("========== Budget Surrender Migration (BRANCH) Started ==========");

	    List<BranchBudgetAdditional> branchData = branchBudgetAdditionalRepository.findByAllocationType("S"); // TODO: confirm allocation-type code
	    logger.info("Total Records Fetched from BRANCH_SURRENDER : {}", branchData.size());

	    // Group branch records by the 10-column key + parentDdoCode (branch's own ddoCode as key.ddoCode)
	    Map<BranchGroupKeyWithAllottedId, List<BranchBudgetAdditional>> groupedByKey = branchData.stream()
	            .collect(Collectors.groupingBy(b -> new BranchGroupKeyWithAllottedId(b.getGrantNo(), b.getMajorhdCode(),
	                    b.getSubmajorhdCode(), b.getMinorhdCode(), b.getSubhdCode(), b.getDdoCode(),
	                    b.getDetailhdCode(), b.getFinyear(), b.getGroupId(), b.getBudgetCat(), b.getParentDdoCode(),b.getAllottedId())));

	    // Preload financial years for id<->string resolution
	    List<FinancialYearIFMS> allFinYears = financialYearRepo.findAll();
	    Map<String, FinancialYearIFMS> finYearCache = allFinYears.stream()
	            .collect(Collectors.toMap(FinancialYearIFMS::getYear, f -> f, (a, b) -> a));
	    Map<Long, String> finIdToYear = allFinYears.stream()
	            .collect(Collectors.toMap(FinancialYearIFMS::getFinId, FinancialYearIFMS::getYear, (a, b) -> a));

	    // Preload existing BST header rows (already inserted from Beams surrender step) for parent lookup
	    List<TtIfmsBudgetSurrender> existingBst = ttIfmsBudgetSurrenderRepository.findAll();
	    Map<BudgetGroupKey, TtIfmsBudgetSurrender> bstLookup = existingBst.stream()
	            .collect(Collectors.toMap(bst -> new BudgetGroupKey(bst.getBstGrantNo(), bst.getBstMajorhdCode(),
	                    bst.getBstSubMajorhdCode(), bst.getBstMinorCode(), bst.getBstSubHeadId(), bst.getBstBranchOfficeId(),
	                    bst.getBstDetailHead(),"2026-2027",
	                    bst.getBstGroupId(), bst.getBstCatId()), bst -> bst, (a, b) -> a));

	    int totalGroups = groupedByKey.size();
	    int processedGroups = 0;
	    int successGroups = 0;
	    int failedGroups = 0;
	    int noParentFound = 0;

	    List<TtIfmsBudgetSurrender> batch = new ArrayList<>(1000);

	    for (Map.Entry<BranchGroupKeyWithAllottedId, List<BranchBudgetAdditional>> entry : groupedByKey.entrySet()) {

	    	BranchGroupKeyWithAllottedId key = entry.getKey();
	        List<BranchBudgetAdditional> group = entry.getValue();
	        processedGroups++;

	        if (processedGroups % 200 == 0 || processedGroups == totalGroups) {
	            long elapsedSec = (System.currentTimeMillis() - startTime) / 1000;
	            logger.info("Processing Branch Group {}/{} (ddoCode={}) | Elapsed: {}s", processedGroups, totalGroups,
	                    key.getDdoCode(), elapsedSec);
	        }

	        try {
	        	BranchBudgetAdditional headerBranch = group.get(0);
	            String ddoCode = key.getDdoCode();          
	            String parentDdoCode = key.getParentDdoCode();
	            String finyear = key.getFinyear();

	            // Build the lookup key using the PARENT's ddoCode to find the field-with-branch BST row
	            BudgetGroupKey parentKey = key.toParentBudgetGroupKey();
	            TtIfmsBudgetSurrender parentBst = bstLookup.get(parentKey);

	            String wfoId = generateBstWfoId();
	            String refNo = generateBstRefNoB(ddoCode, finyear); // TODO: confirm ref format for branch surrender rows

	            TtIfmsBudgetSurrender bst = new TtIfmsBudgetSurrender();
	            bst.setWfoid(wfoId);
	            bst.setBstSurrenderRefNo(refNo);

				Long finId = resolveFinId(finyear); // was: finYearCache.get(finyear)
				if (finId != null) {
					bst.setBstFinId(finId);
				}

	            bst.setBstDetailHead(headerBranch.getDetailhdCode());
	            bst.setBstFieldOfficeId(parentDdoCode);              // ddo_code, per your spec
	            bst.setBstBranchOfficeId(ddoCode);              // this branch's own office id
	            bst.setBstGrantNo(headerBranch.getGrantNo());
	            bst.setBstMajorhdCode(headerBranch.getMajorhdCode());
	            bst.setBstSubMajorhdCode(headerBranch.getSubmajorhdCode());
	            bst.setBstMinorCode(headerBranch.getMinorhdCode());
	            bst.setBstCatId(headerBranch.getBudgetCat());
	            bst.setBstSubHeadId(headerBranch.getSubhdCode());
	            bst.setBstGroupId(headerBranch.getGroupId());
	            bst.setBstSanctionLetter(headerBranch.getSanctionLatterNo());
	            bst.setBstSurrenderRefNo(generateBstRefNoB(ddoCode,finyear));
	            bst.setAllottedId(headerBranch.getAllottedId());
	            if (headerBranch.getSanctionDate() != null) {
	                Date sanctionDate = Date.from(headerBranch.getSanctionDate()
	                        .atZone(ZoneId.systemDefault()).toInstant());
	                bst.setBstSubmittedOn(sanctionDate);
	                bst.setBstSanOrderDate(sanctionDate);
	            }

	            // ---------------- CONSOLIDATED logic (Branch rows point to their PARENT's wfoId/refNo) ----------------
	            if (parentBst != null) {
	                bst.setBstCnsldWfoid(parentBst.getWfoid());
	                bst.setBstCnsldRef(parentBst.getBstSurrenderRefNo());
	            } else {
	                noParentFound++;
	                logger.warn("No parent BST found for branch ddoCode={} parentDdoCode={} finyear={}", ddoCode,
	                        parentDdoCode, finyear);
	                // decide fallback: leave null, or mark CONSOLIDATED, per your business rule
	            }

	            batch.add(bst);
	            successGroups++;

	            if (batch.size() >= 1000) {
	            	ttIfmsBudgetSurrenderRepository.saveAll(batch);
	                em.flush();
	                em.clear();
	                batch.clear();
	                logger.info("Flushed batch. Total success so far: {}", successGroups);
	            }

	        } catch (Exception ex) {
	            failedGroups++;
	            logger.error("Failed Branch Group {} of {} | ddoCode={} | Error={}", processedGroups, totalGroups,
	                    key.getDdoCode(), ex.getMessage(), ex);
	        }
	    }

	    if (!batch.isEmpty()) {
	    	ttIfmsBudgetSurrenderRepository.saveAll(batch);
	        em.flush();
	        em.clear();
	    }

	    long totalElapsedSec = (System.currentTimeMillis() - startTime) / 1000;
	    logger.info("========== BRANCH Surrender Migration Completed in {}s ==========", totalElapsedSec);
	    logger.info("Total Groups     : {}", totalGroups);
	    logger.info("Success Groups   : {}", successGroups);
	    logger.info("Failed Groups    : {}", failedGroups);
	    logger.info("No Parent Found  : {}", noParentFound);
	}
	
	
	@Autowired
	private TlIfmsBudgetSurrenderDetRepository tlIfmsBudgetSurrenderDetRepository;
	
	@Transactional
	public void migrateBudgetSurrenderDetailFromBeams() {

	    long startTime = System.currentTimeMillis();
	    logger.info("========== Budget Surrender Detail Migration (BEAMS) Started ==========");

	    List<BeamsBudgetAdditional> beamsData = beamsAdditionalRepo.findByAllocationType("S"); // TODO: confirm allocation-type code for surrender
	    logger.info("Total Records Fetched from BEAMS (Surrender) : {}", beamsData.size());
	    Map<String, String> ouTypeCache = new ConcurrentHashMap<>();
	    // Preload already-inserted TT (TtIfmsBudgetSurrender) rows -> build key -> wfoId map
	    List<TtIfmsBudgetSurrender> existingBst = ttIfmsBudgetSurrenderRepository.findAll();
	    Map<BudgetGroupKeyWithAllottedId, String> wfoIdLookup = existingBst.stream().collect(Collectors.toMap(
	            bst -> new BudgetGroupKeyWithAllottedId(bst.getBstGrantNo(), bst.getBstMajorhdCode(), bst.getBstSubMajorhdCode(),
	                    bst.getBstMinorCode(), bst.getBstSubHeadId(), bst.getBstFieldOfficeId(), bst.getBstDetailHead(),
	                    bst.getBstFinId() != null ? "11" : null, bst.getBstGroupId(), bst.getBstCatId(),bst.getAllottedId()),
	            TtIfmsBudgetSurrender::getWfoid, (a, b) -> a));

	    logger.info("TT (surrender header) lookup map built with {} entries", wfoIdLookup.size());

	    int totalRows = beamsData.size();
	    int processedRows = 0;
	    int successRows = 0;
	    int failedRows = 0;
	    int noWfoIdFound = 0;

	    List<TlIfmsBudgetSurrenderDet> batch = new ArrayList<>(1000);

	    for (BeamsBudgetAdditional beam : beamsData) {

	        processedRows++;

	        if (processedRows % 500 == 0 || processedRows == totalRows) {
	            long elapsedSec = (System.currentTimeMillis() - startTime) / 1000;
	            logger.info("Processing Row {}/{} | Elapsed: {}s", processedRows, totalRows, elapsedSec);
	        }

	        try {
	        	BudgetGroupKeyWithAllottedId key = new BudgetGroupKeyWithAllottedId(beam.getGrantNo(), beam.getMajorhdCode(),
	                    beam.getSubmajorhdCode(), beam.getMinorhdCode(), beam.getSubhdCode(), beam.getDdoCode(),
	                    beam.getDetailhdCode(), "11", beam.getGroupId(), beam.getBudgetCat(),beam.getAllottedId());

	            String wfoId = wfoIdLookup.get(key);

	            if (wfoId == null) {
	                noWfoIdFound++;
	                logger.warn("No WFOID found for ddoCode={} finyear={} — skipping row", beam.getDdoCode(),
	                        beam.getFinyear());
	                failedRows++;
	                continue;
	            }

	            TlIfmsBudgetSurrenderDet detail = new TlIfmsBudgetSurrenderDet();
	       
//	            detail.setBstdId(generateBstdId()); // TODO: no @GeneratedValue on BSTD_ID — need a sequence/counter
	            detail.setWfoid(wfoId);
	            detail.setBstdObjCode(beam.getObjCode());
	            detail.setBstdSubObjCode(beam.getSubobjCode());
	            detail.setBstdSubSubobjCode(beam.getSubSubobjCode());

	            BigDecimal selectedAmount = null;
	            String selectedRemark = null;

	            if (beam.getAdBudgetF() != null) {
	                selectedAmount = beam.getAdBudgetF();
	                selectedRemark = beam.getRemarkF();
	            } else if (beam.getAdBudgetI() != null) {
	                selectedAmount = beam.getAdBudgetI();
	                selectedRemark = beam.getRemarkI();
	            } else if (beam.getAdBudgetA() != null) {
	                selectedAmount = beam.getAdBudgetA();
	                selectedRemark = beam.getRemarkA();
	            } else if (beam.getBudgetDdo() != null) {
	                selectedAmount = beam.getBudgetDdo();
	                selectedRemark = beam.getRemarkDdo();
	            }

	            String amount = selectedAmount != null ? selectedAmount.toString() : null;
	            detail.setBstdRemark(selectedRemark);

	            // ---- resolve OU type for this ddoCode (cached) and route the amount accordingly ----
	            String ddoCode = beam.getDdoCode();
	            String ouTypeId = ouTypeCache.computeIfAbsent(ddoCode,
	                    code -> augumentOURepository.findById(code).map(AugumentOU::getOuTypeId).orElse(null));

	            if (ouTypeId == null) {
	                logger.warn("No AugumentOU found for ouId={} at row {}/{} — amount will only be set in BSTD_AMOUNT",
	                        ddoCode, processedRows, totalRows);
	            }

	            if ("BRANCH".equalsIgnoreCase(ouTypeId)) {
	                // Branch: amount goes into BOTH fields
	                detail.setBstdAmount(amount);
	                detail.setBstdAmountAcn(amount);
	            } else {
	                // FIELD, unknown, or missing OU type: amount goes into BSTD_AMOUNT only
	                detail.setBstdAmount(amount);
	                if (ouTypeId != null && !"FIELD".equalsIgnoreCase(ouTypeId)) {
	                    logger.warn("Unrecognized OU type '{}' for ddoCode={} — defaulted amount into BSTD_AMOUNT only",
	                            ouTypeId, ddoCode);
	                }
	            }

	            // BSTD_AMOUNT_HQ / BSTD_AMOUNT_SAO / BSTD_AMOUNT_ACN have no obvious source
	            // field on BeamsBudgetAdditional — left unset. TODO: confirm mapping if these
	            // need populating (e.g. budgetHo -> HQ?).

	            batch.add(detail);
	            successRows++;

	            if (batch.size() >= 1000) {
	                tlIfmsBudgetSurrenderDetRepository.saveAll(batch);
	                em.flush();
	                em.clear();
	                batch.clear();
	                logger.info("Flushed detail batch. Total success so far: {}", successRows);
	            }

	        } catch (Exception ex) {
	            failedRows++;
	            logger.error("Failed Row {}/{} | ddoCode={} | Error={}", processedRows, totalRows, beam.getDdoCode(),
	                    ex.getMessage(), ex);
	        }
	    }

	    if (!batch.isEmpty()) {
	    	tlIfmsBudgetSurrenderDetRepository.saveAll(batch);
	        em.flush();
	        em.clear();
	    }

	    long totalElapsedSec = (System.currentTimeMillis() - startTime) / 1000;
	    logger.info("========== Budget Surrender Detail Migration Completed in {}s ==========", totalElapsedSec);
	    logger.info("Total Rows       : {}", totalRows);
	    logger.info("Success Rows     : {}", successRows);
	    logger.info("Failed Rows      : {}", failedRows);
	    logger.info("No WFOID Found   : {}", noWfoIdFound);
	}
	
	private static final String FIN_KEY = "11"; // same value on BOTH sides of the key

	@Transactional
	public void migrateBudgetSurrenderDetailFromBranch() {

	    long startTime = System.currentTimeMillis();
	    logger.info("========== Budget Surrender Detail Migration (BRANCH) Started ==========");
	    Map<String, String> ouTypeCache = new ConcurrentHashMap<>();

	    List<BranchBudgetAdditional> branchData = branchBudgetAdditionalRepository.findByAllocationType("S"); // TODO: confirm allocation-type code
	    logger.info("Total Records Fetched from BRANCH_SURRENDER : {}", branchData.size());


	    List<TtIfmsBudgetSurrender> existingBst = ttIfmsBudgetSurrenderRepository.findAll();
	    Map<BudgetGroupKeyWithAllottedId, String> wfoIdLookup = existingBst.stream().collect(Collectors.toMap(
	            bst -> new BudgetGroupKeyWithAllottedId(bst.getBstGrantNo(), bst.getBstMajorhdCode(), bst.getBstSubMajorhdCode(),
	                    bst.getBstMinorCode(), bst.getBstSubHeadId(), bst.getBstBranchOfficeId(), bst.getBstDetailHead(),
	                    "11", bst.getBstGroupId(), bst.getBstCatId(),bst.getAllottedId()),
	            TtIfmsBudgetSurrender::getWfoid, (a, b) -> a));

	    logger.info("TT (surrender header) lookup map built with {} entries", wfoIdLookup.size());

	    int totalRows = branchData.size();
	    int processedRows = 0;
	    int successRows = 0;
	    int failedRows = 0;
	    int noWfoIdFound = 0;

	    List<TlIfmsBudgetSurrenderDet> batch = new ArrayList<>(1000);

	    for (BranchBudgetAdditional branch : branchData) {

	        processedRows++;

	        if (processedRows % 500 == 0 || processedRows == totalRows) {
	            long elapsedSec = (System.currentTimeMillis() - startTime) / 1000;
	            logger.info("Processing Row {}/{} | Elapsed: {}s", processedRows, totalRows, elapsedSec);
	        }

	        try {
	            // lookup uses the branch's own ddoCode, since that's what the branch's own
	            // TT surrender row was inserted under (bstFieldOfficeId = ddoCode)
	            BudgetGroupKeyWithAllottedId key = new BudgetGroupKeyWithAllottedId(branch.getGrantNo(), branch.getMajorhdCode(),
	                    branch.getSubmajorhdCode(), branch.getMinorhdCode(), branch.getSubhdCode(), branch.getDdoCode(),
	                    branch.getDetailhdCode(), "11", branch.getGroupId(), branch.getBudgetCat(),branch.getAllottedId());

	            String wfoId = wfoIdLookup.get(key);

	            if (wfoId == null) {
	                noWfoIdFound++;

	                logger.warn(
	                    "WFOID lookup miss: grantNo={}, majorHead={}, subMajorHead={}, " +
	                    "minorHead={}, subHead={}, ddoCode={}, detailHead={}, finKey={}, " +
	                    "groupId={}, budgetCat={}, allottedId={}",
	                    branch.getGrantNo(),
	                    branch.getMajorhdCode(),
	                    branch.getSubmajorhdCode(),
	                    branch.getMinorhdCode(),
	                    branch.getSubhdCode(),
	                    branch.getDdoCode(),
	                    branch.getDetailhdCode(),
	                    "11",
	                    branch.getGroupId(),
	                    branch.getBudgetCat(),
	                    branch.getAllottedId()
	                );

	                failedRows++;
	                continue;
	            }

	            TlIfmsBudgetSurrenderDet detail = new TlIfmsBudgetSurrenderDet();
//	            detail.setBstdId(generateBstdId()); // TODO: same open question as the BEAMS detail migration
	            detail.setWfoid(wfoId);
	            detail.setBstdObjCode(branch.getObjCode());
	            detail.setBstdSubObjCode(branch.getSubobjCode());
	            detail.setBstdSubSubobjCode(branch.getSubSubobjCode());
	            detail.setBstdRemark(branch.getRemark());

	            String amount;
	            if (branch.getBudgetF() != null) {
	                amount = branch.getBudgetF().toString();
	            } else {
	                amount = branch.getBudget().toString();
	            }

	            // ---- resolve OU type for this ddoCode (cached) and route the amount accordingly ----
	            String ddoCode = branch.getDdoCode();
	            String ouTypeId = ouTypeCache.computeIfAbsent(ddoCode,
	                    code -> augumentOURepository.findById(code).map(AugumentOU::getOuTypeId).orElse(null));

	            if (ouTypeId == null) {
	                logger.warn("No AugumentOU found for ouId={} at row {}/{} — amount will only be set in BSTD_AMOUNT",
	                        ddoCode, processedRows, totalRows);
	            }

	            if ("BRANCH".equalsIgnoreCase(ouTypeId)) {
	                detail.setBstdAmount(amount);
	                
	            } else {
	                detail.setBstdAmount(amount);
	                detail.setBstdAmountAcn(amount);
	                if (ouTypeId != null && !"FIELD".equalsIgnoreCase(ouTypeId)) {
	                    logger.warn("Unrecognized OU type '{}' for ddoCode={} — defaulted amount into BSTD_AMOUNT only",
	                            ouTypeId, ddoCode);
	                }
	            }

	            batch.add(detail);
	            successRows++;

	            if (batch.size() >= 1000) {
	                tlIfmsBudgetSurrenderDetRepository.saveAll(batch);
	                em.flush();
	                em.clear();
	                batch.clear();
	                logger.info("Flushed detail batch. Total success so far: {}", successRows);
	            }

	        } catch (Exception ex) {
	            failedRows++;
	            logger.error("Failed Row {}/{} | ddoCode={} | Error={}", processedRows, totalRows, branch.getDdoCode(),
	                    ex.getMessage(), ex);
	        }
	    }

	    if (!batch.isEmpty()) {
	    	tlIfmsBudgetSurrenderDetRepository.saveAll(batch);
	        em.flush();
	        em.clear();
	    }

	    long totalElapsedSec = (System.currentTimeMillis() - startTime) / 1000;
	    logger.info("========== Budget Surrender Detail (BRANCH) Migration Completed in {}s ==========", totalElapsedSec);
	    logger.info("Total Rows       : {}", totalRows);
	    logger.info("Success Rows     : {}", successRows);
	    logger.info("Failed Rows      : {}", failedRows);
	    logger.info("No WFOID Found   : {}", noWfoIdFound);
	}
//	@Transactional
//	public void migrateBudgetSurrenderDetailFromBranch() {
//
//	    long startTime = System.currentTimeMillis();
//	    logger.info("========== Budget Surrender Detail Migration (BRANCH) Started ==========");
//	    Map<String, String> ouTypeCache = new ConcurrentHashMap<>();
//
//	    List<BranchBudgetAdditional> branchData = branchBudgetAdditionalRepository.findByAllocationType("S"); // TODO: confirm allocation-type code
//	    logger.info("Total Records Fetched from BRANCH_SURRENDER : {}", branchData.size());
//
//
//	    List<TtIfmsBudgetSurrender> existingBst = ttIfmsBudgetSurrenderRepository.findAll();
////	    Map<BudgetGroupKeyWithAllottedId, String> wfoIdLookup = existingBst.stream().collect(Collectors.toMap(
////	            bst -> new BudgetGroupKeyWithAllottedId(bst.getBstGrantNo(), bst.getBstMajorhdCode(), bst.getBstSubMajorhdCode(),
////	                    bst.getBstMinorCode(), bst.getBstSubHeadId(), bst.getBstBranchOfficeId(), bst.getBstDetailHead(),
////	                    "11", bst.getBstGroupId(), bst.getBstCatId(),bst.getAllottedId()),
////	            TtIfmsBudgetSurrender::getWfoid, (a, b) -> a));
//	    
//		Map<BranchGroupKeyWWithAllottedId, String> groupedByKey = existingBst.stream()
//				.collect(Collectors.groupingBy(b -> new BranchGroupKeyWWithAllottedId(b.getGrantNo(), b.getMajorhdCode(),
//						b.getSubmajorhdCode(), b.getMinorhdCode(), b.getSubhdCode(), b.getDdoCode(),
//						b.getDetailhdCode(), b.getFinyear(), b.getGroupId(), b.getBudgetCat(),b.getAllottedId())));
//
//	    logger.info("TT (surrender header) lookup map built with {} entries", wfoIdLookup.size());
//
//	    int totalRows = branchData.size();
//	    int processedRows = 0;
//	    int successRows = 0;
//	    int failedRows = 0;
//	    int noWfoIdFound = 0;
//
//	    List<TlIfmsBudgetSurrenderDet> batch = new ArrayList<>(1000);
//
//	    for (BranchBudgetAdditional branch : branchData) {
//
//	        processedRows++;
//
//	        if (processedRows % 500 == 0 || processedRows == totalRows) {
//	            long elapsedSec = (System.currentTimeMillis() - startTime) / 1000;
//	            logger.info("Processing Row {}/{} | Elapsed: {}s", processedRows, totalRows, elapsedSec);
//	        }
//
//	        try {
//	            // lookup uses the branch's own ddoCode, since that's what the branch's own
//	            // TT surrender row was inserted under (bstFieldOfficeId = ddoCode)
//	        	BudgetGroupKeyWithAllottedId key = new BudgetGroupKeyWithAllottedId(branch.getGrantNo(), branch.getMajorhdCode(),
//	                    branch.getSubmajorhdCode(), branch.getMinorhdCode(), branch.getSubhdCode(), branch.getDdoCode(),
//	                    branch.getDetailhdCode(), "11", branch.getGroupId(), branch.getBudgetCat(),branch.getAllottedId());
//
//	            String wfoId = wfoIdLookup.get(key);
//
//	            if (wfoId == null) {
//	                noWfoIdFound++;
//	                logger.warn("No WFOID found for branch ddoCode={} parentDdoCode={} finyear={} — skipping row",
//	                        branch.getDdoCode(), branch.getParentDdoCode(), branch.getFinyear());
//	                failedRows++;
//	                continue;
//	            }
//
//	            TlIfmsBudgetSurrenderDet detail = new TlIfmsBudgetSurrenderDet();
////	            detail.setBstdId(generateBstdId()); // TODO: same open question as the BEAMS detail migration
//	            detail.setWfoid(wfoId);
//	            detail.setBstdObjCode(branch.getObjCode());
//	            detail.setBstdSubObjCode(branch.getSubobjCode());
//	            detail.setBstdSubSubobjCode(branch.getSubSubobjCode());
//	            detail.setBstdRemark(branch.getRemark());
//
//	            String amount;
//	            if (branch.getBudgetF() != null) {
//	                amount = branch.getBudgetF().toString();
//	            } else {
//	                amount = branch.getBudget().toString();
//	            }
//
//	            // ---- resolve OU type for this ddoCode (cached) and route the amount accordingly ----
//	            String ddoCode = branch.getDdoCode();
//	            String ouTypeId = ouTypeCache.computeIfAbsent(ddoCode,
//	                    code -> augumentOURepository.findById(code).map(AugumentOU::getOuTypeId).orElse(null));
//
//	            if (ouTypeId == null) {
//	                logger.warn("No AugumentOU found for ouId={} at row {}/{} — amount will only be set in BSTD_AMOUNT",
//	                        ddoCode, processedRows, totalRows);
//	            }
//
//	            if ("BRANCH".equalsIgnoreCase(ouTypeId)) {
//	                detail.setBstdAmount(amount);
//	                
//	            } else {
//	                detail.setBstdAmount(amount);
//	                detail.setBstdAmountAcn(amount);
//	                if (ouTypeId != null && !"FIELD".equalsIgnoreCase(ouTypeId)) {
//	                    logger.warn("Unrecognized OU type '{}' for ddoCode={} — defaulted amount into BSTD_AMOUNT only",
//	                            ouTypeId, ddoCode);
//	                }
//	            }
//
//	            batch.add(detail);
//	            successRows++;
//
//	            if (batch.size() >= 1000) {
//	                tlIfmsBudgetSurrenderDetRepository.saveAll(batch);
//	                em.flush();
//	                em.clear();
//	                batch.clear();
//	                logger.info("Flushed detail batch. Total success so far: {}", successRows);
//	            }
//
//	        } catch (Exception ex) {
//	            failedRows++;
//	            logger.error("Failed Row {}/{} | ddoCode={} | Error={}", processedRows, totalRows, branch.getDdoCode(),
//	                    ex.getMessage(), ex);
//	        }
//	    }
//
//	    if (!batch.isEmpty()) {
//	    	tlIfmsBudgetSurrenderDetRepository.saveAll(batch);
//	        em.flush();
//	        em.clear();
//	    }
//
//	    long totalElapsedSec = (System.currentTimeMillis() - startTime) / 1000;
//	    logger.info("========== Budget Surrender Detail (BRANCH) Migration Completed in {}s ==========", totalElapsedSec);
//	    logger.info("Total Rows       : {}", totalRows);
//	    logger.info("Success Rows     : {}", successRows);
//	    logger.info("Failed Rows      : {}", failedRows);
//	    logger.info("No WFOID Found   : {}", noWfoIdFound);
//	}
//	
	
	@Autowired
	private IfmsBudgetGrantRepository budgetGrantRepo;
	
	@Autowired
	private DdgBudgetMstRepository ddgBudgetMstRepo;

	@Autowired
	private IfmsBudgetGrantDtlRepository budgetGrantDtlRepo;
	
	private static final int AC_HEAD_LENGTH = 16;

	private record AcHeadParts(
	        String majorHead, String subMajorHead, String minorHead,
	        String subHead, String detailHead, String objCode, String category) {
	}

	private AcHeadParts parseAcHead(String acHead) {
	    if (acHead == null || acHead.length() != AC_HEAD_LENGTH || !acHead.chars().allMatch(Character::isDigit)) {
	        throw new IllegalArgumentException("Invalid AC_HEAD (expected " + AC_HEAD_LENGTH + " digits): " + acHead);
	    }
	    return new AcHeadParts(
	            acHead.substring(0, 4),   // majorHead
	            acHead.substring(4, 6),   // subMajorHead
	            acHead.substring(6, 9),   // minorHead
	            acHead.substring(9, 11),  // subHead
	            acHead.substring(11, 13), // detailHead
	            acHead.substring(13, 15), // objCode
	            acHead.substring(15, 16));// category
	}

	private record GrantParentKey(
	        String majorHead, String subMajorHead, String minorHead, String subHead,
	        String detailHead, String category, String grantNo, String finYear) {
	}

	private String generateGrantWfoId() {
	    String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
	    long seq = wfoSequence.incrementAndGet();
	    return String.format("GRANT%s%d", timestamp, seq);
	}

	private String generateGrantRefNo(String finyear) {
	    long next = refSequence.incrementAndGet();
	    return String.format("GR/%s/%d", finyear, next);
	}
	private java.sql.Date resolveGrantRefDate(String finyear) {
	    LocalDate today = LocalDate.now();

	    int startYear;
	    try {
	        // finyear format assumed "YYYY-YYYY", e.g. "2025-2026" -> previous year = 2025
	        startYear = Integer.parseInt(finyear.split("-")[0].trim());
	    } catch (Exception ex) {
	        logger.warn("Could not parse start year from finyear='{}', falling back to current year - 1", finyear);
	        startYear = today.getYear() - 1;
	    }

	    LocalDate refDate;
	    try {
	        refDate = today.withYear(startYear);
	    } catch (java.time.DateTimeException ex) {
	        // handles Feb 29 on a non-leap start year
	        refDate = today.withYear(startYear).withDayOfMonth(28);
	    }

	    return java.sql.Date.valueOf(refDate);
	}

	@Transactional
	public void migrateBudgetGrantFromDdg() {

	    long startTime = System.currentTimeMillis();
	    logger.info("========== Budget Grant Migration (DDG_BUDGET_MST) Started ==========");

	    List<DdgBudgetMst> ddgData = ddgBudgetMstRepo.findAll(); // TODO: confirm entity/repo name + any finYear filter
	    logger.info("Total Records Fetched from DDG_BUDGET_MST : {}", ddgData.size());

	    List<FinancialYearIFMS> allFinYears = financialYearRepo.findAll();
	    Map<String, FinancialYearIFMS> finYearCache = allFinYears.stream()
	            .collect(Collectors.toMap(FinancialYearIFMS::getYear, f -> f, (a, b) -> a));

	    // header -> parent entity, and running child count per header
	    Map<GrantParentKey, IfmsBudgetGrant> parentByKey = new HashMap<>();
	    Map<GrantParentKey, Long> childCountByParent = new HashMap<>();

	    // full AC_HEAD -> its child row + how many times we've seen this exact AC_HEAD
	    Map<String, IfmsBudgetGrantDtl> childByAcHead = new HashMap<>();
	    Map<String, Integer> occurrenceByAcHead = new HashMap<>();

	    int totalRows = ddgData.size();
	    int processedRows = 0, newParents = 0, newChildren = 0, supplementaryUpdates = 0, failedRows = 0;

	    for (DdgBudgetMst ddg : ddgData) {

	        processedRows++;
	        if (processedRows % 500 == 0 || processedRows == totalRows) {
	            long elapsedSec = (System.currentTimeMillis() - startTime) / 1000;
	            logger.info("Processing Row {}/{} | Elapsed: {}s", processedRows, totalRows, elapsedSec);
	        }

	        try {
	            String acHead = ddg.getAcHead();
	            AcHeadParts parts = parseAcHead(acHead);
	            String grantNo = ddg.getGrantNo();
	            String finyear = ddg.getFinYear();

	            GrantParentKey parentKey = new GrantParentKey(parts.majorHead(), parts.subMajorHead(),
	                    parts.minorHead(), parts.subHead(), parts.detailHead(), parts.category(), grantNo, finyear);

	            // ---- parent row: one per header, created on first sight ----
	            IfmsBudgetGrant parent = parentByKey.get(parentKey);
	            if (parent == null) {
	                String wfoId = generateGrantWfoId();
	                String refNo = generateGrantRefNo(finyear);

	                parent = new IfmsBudgetGrant();
	                parent.setWfoid(wfoId);
	                parent.setBgtgGrantRefNo(refNo);

	                FinancialYearIFMS fin = finYearCache.get(finyear);
	                if (fin != null && fin.getFinId() != null) {
	                    parent.setBgtgFinId(fin.getFinId());
	                }

	                parent.setBgtgMinorhdCode(parts.minorHead());
	                parent.setBgtgDetailHead(parts.detailHead());
	                parent.setBgtgGrantNo(grantNo);
	                parent.setBgtgSubmajorhdCode(parts.subMajorHead());
	                parent.setBgtgSubhdCode(parts.subHead());
	                parent.setBgtgMajorhdCode(parts.majorHead());
	                parent.setBgtgCatCode(parts.category());
	                parent.setBgtgGrantRefDate(resolveGrantRefDate(finyear));
	                // BGTG_GRANT_REF_DATE, BGTG_APPROVE_REF_CODE, BGTG_OU_REGN_ID: no source
	                // column in DDG_BUDGET_MST — left unset. See questions below.

	                budgetGrantRepo.save(parent); // TODO: confirm repo name
	                parentByKey.put(parentKey, parent);
	                childCountByParent.put(parentKey, 0L);
	                newParents++;
	            }

	            // ---- child row: one per distinct AC_HEAD; repeats route to supplementary ----
	            IfmsBudgetGrantDtl child = childByAcHead.get(acHead);
	            int occurrence = occurrenceByAcHead.merge(acHead, 1, Integer::sum);
	            String amount = ddg.getBeAmt() != null ? ddg.getBeAmt().toString() : null;

	            if (child == null) {
	                child = new IfmsBudgetGrantDtl();
//	                child.setBgdId(generateBgdId()); // TODO: BGD_ID has no @GeneratedValue — same open question as BSTD_ID
	                child.setWfoid(parent.getWfoid());
	                child.setBgdObjCode("00" + parts.objCode()); // "01" -> "0001", per the sample file
	                child.setBgdBeAmount(amount);
	                child.setBgdSupplementary1(new BigDecimal("0.00").toString());
	                child.setBgdSupplementary2(new BigDecimal("0.00").toString());
	                child.setBgdSupplementary3(new BigDecimal("0.00").toString());

	                budgetGrantDtlRepo.save(child); // TODO: confirm repo name
	                childByAcHead.put(acHead, child);

	                childCountByParent.merge(parentKey, 1L, Long::sum);
	                parent.setBgtgDdgSubCount(childCountByParent.get(parentKey)); // see question below
	                budgetGrantRepo.save(parent);

	                newChildren++;
	            } else {
	                switch (occurrence) {
	                    case 2 -> child.setBgdSupplementary1(amount);
	                    case 3 -> child.setBgdSupplementary2(amount);
	                    case 4 -> child.setBgdSupplementary3(amount);
	                    default -> logger.warn(
	                            "AC_HEAD={} seen {} times — no supplementary slot left, value dropped (amount={})",
	                            acHead, occurrence, amount);
	                }
	                budgetGrantDtlRepo.save(child);
	                supplementaryUpdates++;
	            }

	        } catch (Exception ex) {
	            failedRows++;
	            logger.error("Failed Row {}/{} | acHead={} | Error={}", processedRows, totalRows, ddg.getAcHead(),
	                    ex.getMessage(), ex);
	        }
	    }

	    long totalElapsedSec = (System.currentTimeMillis() - startTime) / 1000;
	    logger.info("========== Budget Grant Migration Completed in {}s ==========", totalElapsedSec);
	    logger.info("Total Rows            : {}", totalRows);
	    logger.info("New Parent Rows       : {}", newParents);
	    logger.info("New Child Rows        : {}", newChildren);
	    logger.info("Supplementary Updates : {}", supplementaryUpdates);
	    logger.info("Failed Rows           : {}", failedRows);
	}
	
	
	
	@Transactional
	public void migrateBudgetGrantWorkflow() {

	    List<IfmsBudgetGrant> records = budgetGrantRepo.findAll();

	    logger.info("Total records found : {}", records.size());

	    int count = 0;

	    for (IfmsBudgetGrant grant : records) {

	        try {

	            count++;

	            String wfoId = grant.getWfoid();
	            Date now = new Date();

	            logger.info("Processing WFOID : {}", wfoId);

	            AugtxWfo wfo = new AugtxWfo();

	            wfo.setWfoId(wfoId);
	            wfo.setGroupId("GSIGROUP");
	            wfo.setProcessId("GRANT");           // was "BUDGETGRANT"
	            wfo.setProcessVersion(1);
	            wfo.setBoDefnId("GRANTBO");           // was "BUDGETGRANTBO"
	            wfo.setBoVersion(1);

	            wfo.setStateId("COMPLETED");
	            wfo.setStateName("Completed");

	            wfo.setActivityStatus("UNCLAIMED");
	            wfo.setActivityId("SUBMIT");          // was "GRANT"
	            wfo.setActivityName("Submit");         // was "Grant"

	            wfo.setCreatedBy("ADMIN");           // TODO: confirm — see question below; was "ADMIN"
	            wfo.setOwnerId(null);
	            wfo.setIsClosed("Y");

	            wfo.setToBeRoutedTo(null);
	            wfo.setParentId(null);

	            wfo.setLastTouchedBy(null);           // was "90225" in the earlier sample
	            wfo.setLastActivityPerformedBy("ADMIN"); // was "ADMIN"

	           // wfo.setCurrentEsclLvl(null);
	          //  wfo.setActualEsclLvl(null);
	            wfo.setDocLinkUrl(null);

	            wfo.setCreationTime(grant.getBgtgGrantRefDate());
	            wfo.setEndOfLifeTime(grant.getBgtgGrantRefDate());
	            wfo.setNextEscalationDate(null);
	            wfo.setRouteDate(null);
	            wfo.setTatBurstTime(null);
	            wfo.setTatEndTime(null);
	            wfo.setTatStartTime(null);
	            wfo.setUpdateTime(now);

	            wfo.setPageFrom(null);
	            wfo.setPageTo(null);

	            augtxWfoRepository.save(wfo);

	            // ---------------- AUGTX_WFOACTIVITYLOG ----------------

	            AugtxWfoActivityLog log = new AugtxWfoActivityLog();

	            log.setWfoId(wfoId);
	            log.setActivitySequence(1);

	            log.setProcessId("GRANT");
	            log.setProcessVersion(1);

	            log.setStateId("COMPLETED");
	            log.setStateName("Completed");

	            log.setActivityId("SUBMIT");
	            log.setActivityName("Submit");

	            log.setOutcomeId("SAVE");
	            log.setOutcomeName("Save");

	            log.setActivityOwner("ADMIN");

	            log.setNextStateId("COMPLETED");

	            log.setSamplingDone("N");

	            log.setActivityStartTime(grant.getBgtgGrantRefDate());
	            log.setActivityEndTime(grant.getBgtgGrantRefDate());

	            activityLogRepository.save(log);

	            // ---------------- AUGTX_WFOSECURITY ----------------

	            AugtxWfoSecurity security = new AugtxWfoSecurity();

	            security.setWfoId(wfoId);

	            security.setOuId("206332");

	            security.setUserId("COMPLETED");

	            augtxWfoSecurityRepository.save(security);

	            logger.info("Successfully migrated : {}", wfoId);

	        } catch (Exception e) {

	            logger.error("Error while migrating WFOID : {}", grant.getWfoid(), e);
	        }
	    }

	    logger.info("Migration completed. Total processed : {}", count);
	}
	
	
	
	   private static final String HQ_INITIATOR_38 = "92594";
	    private static final List<String> SAO_GROUPS = List.of("SAOFMD", "92595", "92596");
    
	@Autowired
    private  AugrlUserUsergroupIfmsRepository userGroupRepo;
////IFMSBudgetAllocationRepository  AugtxWfoActivityLogRepository 
	
    
    public void migrateAllocationActivityLog() {
    	 
    	List<IFMSBudgetAllocation> records =
    	        budgetRepo.findByAlloFinIdAndAlloOuIdParentIsNull(11L);      
    	logger.info("Total allocation records with ALLO_OUID_PARENT null : {}", records.size());
 
        // 92594 first (office-wise match), then the SAO groups.
        // If a WFOID already has a log row, later groups skip it (entity key is WFOID only).
        migrateHqInitiator38(records);
        for (String groupId : SAO_GROUPS) {
            migrateSaoGroup(groupId, records);
        }
 
        logger.info("Activity log migration completed.");
    }
 
    // ---------------- SAOFMD / 92595 / 92596 : one row per allocation, owner = group user ----------------
 
    private void migrateSaoGroup(
            String groupId,
            List<IFMSBudgetAllocation> records) {

        List<AugrlUserUsergroupIfms> users = usersOf(groupId);

        logger.info("Group {}: {} users found", groupId, users.size());

        if (users.isEmpty()) {
            logger.warn("No users found for group {}", groupId);
            return;
        }

        int inserted = 0;

        for (IFMSBudgetAllocation allocation : records) {
            for (AugrlUserUsergroupIfms user : users) {

                String owner = user.getUserId();

                if (saveLog(allocation.getWfoId(), owner)) {
                    inserted++;
                }
            }
        }

        logger.info("Group {}: {} activity-log rows saved", groupId, inserted);
    }
 
    // ---------------- 92594 HqInitiator 38 : owner = user whose USER_OUID = ALLO_DDO_NAME ----------------
 
    private void migrateHqInitiator38(List<IFMSBudgetAllocation> records) {
 
        List<AugrlUserUsergroupIfms> users = usersOf(HQ_INITIATOR_38);
        logger.info("Group {} : {} user(s) found", HQ_INITIATOR_38, users.size());
        if (users.isEmpty()) {
            return;
        }
 
        Map<String, AugrlUserUsergroupIfms> byOuid = users.stream()
                .collect(Collectors.toMap(u -> u.getUserOuid().trim(), Function.identity(), (a, b) -> a));
 
        int count = 0;
        for (IFMSBudgetAllocation allocation : records) {
            String ddo = allocation.getAlloDdoName() == null ? null : allocation.getAlloDdoName().trim();
            AugrlUserUsergroupIfms match = ddo == null ? null : byOuid.get(ddo);
 
            if (match == null) {
                logger.info("Group {} : no user for DDO {} (WFOID {})",
                        HQ_INITIATOR_38, ddo, allocation.getWfoId());
                continue;
            }
            if (saveLog(allocation.getWfoId(), match.getUserId())) {
                count++;
            }
        }
        logger.info("Group {} : {} log row(s) inserted", HQ_INITIATOR_38, count);
    }
 
    // ---------------- AUGTX_WFOACTIVITYLOG ----------------
 
    private boolean saveLog(String wfoId, String owner) {
        try {
           
 
            Date now = new Date();
 
            AugtxWfoActivityLog log = new AugtxWfoActivityLog();
 
            log.setWfoId(wfoId);
            log.setActivitySequence(1);
 
            log.setProcessId("FUNDALLOCATION");
            log.setProcessVersion(1);
 
            log.setStateId("PENDINGWITHALLOCATIONDDO");
            log.setStateName("Pending With Allocation DDO");
 
            log.setActivityId("FORWARD");
            log.setActivityName("Forward");
 
            log.setOutcomeId("FORWARD");
            log.setOutcomeName("Forward");
 
            log.setActivityOwner(owner);
 
            log.setNextStateId("COMPLETED");
 
            log.setSamplingDone("N");
 
            log.setActivityStartTime(now);
            log.setActivityEndTime(now);
 
            activityLogRepository.save(log);
 
            logger.info("Successfully migrated : {} (owner {})", wfoId, owner);
            return true;
 
        } catch (Exception e) {
            logger.error("Error while migrating WFOID : {}", wfoId, e);
            return false;
        }
    }
 
    private List<AugrlUserUsergroupIfms> usersOf(String groupId) {
        return userGroupRepo.findByUserGroupId(groupId).stream()
                .sorted(Comparator.comparing(AugrlUserUsergroupIfms::getUserId))
                .collect(Collectors.toList());
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
	private static final String EXCEL_PATH = "fund_request_parent_amounts.xlsx";
	private static final String DETAIL_FIN_KEY = "11"; // same hard-coded finId key you were already using
 
	// ---------- one Excel row = one parent TT row (wfoid) ----------
	private static class ParentAmountRow {
		String wfoId;
		String ddoCode;
		String ddoName;
		BigDecimal beamsAmount = BigDecimal.ZERO;
		BigDecimal branchAmount = BigDecimal.ZERO;
 
		BigDecimal total() {
			return beamsAmount.add(branchAmount);
		}
	}
 
	// ---------- shared: TT key -> wfoId lookup ----------
	private Map<BudgetGroupKey, String> buildWfoIdLookup() {
		List<AdditionalFundRequest> existingAfr = afrRepo.findAll();
		Map<BudgetGroupKey, String> lookup = existingAfr.stream().collect(Collectors.toMap(
				afr -> new BudgetGroupKey(afr.getAfrGrantNo(), afr.getAfrMajorhdCode(), afr.getAfrSubMajorhdCode(),
						afr.getAfrMinorCode(), afr.getAfrSubHeadId(), afr.getAfrOuRegnId(), afr.getAfrDetailHead(),
						afr.getAfrFinId() != null ? DETAIL_FIN_KEY : null, afr.getAfrGroupId(), afr.getAfrCatId()),
				AdditionalFundRequest::getWfoid, (a, b) -> a));
		logger.info("TT lookup map built with {} entries", lookup.size());
		return lookup;
	}
 
	// ---------- shared: ddo name via JPA ----------
	private Map<String, String> loadDdoNames(Collection<String> ddoCodes) {
		Map<String, String> names = new HashMap<>();
		beamsDdoListRepo.findAllById(ddoCodes).forEach(d -> names.put(d.getDdoCd(), d.getDdoAdrs()));
		return names;
	}
 
	// ---------- Excel write / read ----------
	private void writeParentExcel(File file, Collection<ParentAmountRow> rows) throws IOException {
		Map<String, String> names = loadDdoNames(
				rows.stream().map(r -> r.ddoCode).filter(Objects::nonNull).collect(Collectors.toSet()));
 
		try (Workbook wb = new XSSFWorkbook(); OutputStream out = new FileOutputStream(file)) {
			Sheet sheet = wb.createSheet("ParentAmounts");
 
			CellStyle head = wb.createCellStyle();
			Font bold = wb.createFont();
			bold.setBold(true);
			head.setFont(bold);
 
			String[] cols = { "WFOID", "DDO_CODE", "DDO_NAME", "BEAMS_AMOUNT", "BRANCH_AMOUNT", "TOTAL_AMOUNT" };
			Row h = sheet.createRow(0);
			for (int i = 0; i < cols.length; i++) {
				Cell c = h.createCell(i);
				c.setCellValue(cols[i]);
				c.setCellStyle(head);
			}
 
			int r = 1;
			for (ParentAmountRow p : rows) {
				p.ddoName = names.getOrDefault(p.ddoCode, "");
				Row row = sheet.createRow(r++);
				row.createCell(0).setCellValue(p.wfoId);
				row.createCell(1).setCellValue(p.ddoCode);
				row.createCell(2).setCellValue(p.ddoName);
				row.createCell(3).setCellValue(p.beamsAmount.doubleValue());
				row.createCell(4).setCellValue(p.branchAmount.doubleValue());
				row.createCell(5).setCellValue(p.total().doubleValue());
			}
			for (int i = 0; i < cols.length; i++) {
				sheet.autoSizeColumn(i);
			}
			wb.write(out);
		}
	}
 
	private Map<String, ParentAmountRow> readParentExcel(File file) throws IOException {
		Map<String, ParentAmountRow> map = new LinkedHashMap<>();
		try (Workbook wb = new XSSFWorkbook(new FileInputStream(file))) {
			Sheet sheet = wb.getSheetAt(0);
			for (int i = 1; i <= sheet.getLastRowNum(); i++) {
				Row row = sheet.getRow(i);
				if (row == null || row.getCell(0) == null)
					continue;
				ParentAmountRow p = new ParentAmountRow();
				p.wfoId = row.getCell(0).getStringCellValue();
				p.ddoCode = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : null;
				p.ddoName = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
				p.beamsAmount = row.getCell(3) != null ? BigDecimal.valueOf(row.getCell(3).getNumericCellValue())
						: BigDecimal.ZERO;
				p.branchAmount = row.getCell(4) != null ? BigDecimal.valueOf(row.getCell(4).getNumericCellValue())
						: BigDecimal.ZERO;
				map.put(p.wfoId, p);
			}
		}
		return map;
	}
 
	// =====================================================================
	// 1) BEAMS child rows + creates the Excel
	// =====================================================================
	@Transactional
	public File migrateFundRequestDetailFromBeam1() throws IOException {
 
		long startTime = System.currentTimeMillis();
		logger.info("========== Fund Request Detail Migration (BEAMS) Started ==========");
 
		List<BeamsBudgetAdditional> beamsData = beamsAdditionalRepo.findByAllocationType("A");
		logger.info("Total Records Fetched from BEAMS_ADDITIONAL : {}", beamsData.size());
 
		Map<BudgetGroupKey, String> wfoIdLookup = buildWfoIdLookup();
 
		// wfoId -> parent amount row (this becomes the Excel)
		Map<String, ParentAmountRow> parentMap = new LinkedHashMap<>();
 
		int totalRows = beamsData.size();
		int processedRows = 0;
		int successRows = 0;
		int failedRows = 0;
		int noWfoIdFound = 0;
 
		List<FundRequestDetail> batch = new ArrayList<>(1000);
 
		for (BeamsBudgetAdditional beam : beamsData) {
 
			processedRows++;
 
			if (processedRows % 500 == 0 || processedRows == totalRows) {
				long elapsedSec = (System.currentTimeMillis() - startTime) / 1000;
				logger.info("Processing Row {}/{} | Elapsed: {}s", processedRows, totalRows, elapsedSec);
			}
 
			try {
				BudgetGroupKey key = new BudgetGroupKey(beam.getGrantNo(), beam.getMajorhdCode(),
						beam.getSubmajorhdCode(), beam.getMinorhdCode(), beam.getSubhdCode(), beam.getDdoCode(),
						beam.getDetailhdCode(), DETAIL_FIN_KEY, beam.getGroupId(), beam.getBudgetCat());
 
 
				String wfoId = wfoIdLookup.get(key);
				if (wfoId == null) {
					noWfoIdFound++;
					logger.warn("No WFOID found for ddoCode={} finyear={} — skipping row", beam.getDdoCode(),
							beam.getFinyear());
					failedRows++;
					continue;
				}
 
				FundRequestDetail detail = new FundRequestDetail();
				detail.setWfoid(wfoId);
				detail.setAfrdObjCode(beam.getObjCode());
				detail.setAfrdSubObjCode(beam.getSubobjCode());
				detail.setAfrdSubSubobjCode(beam.getSubSubobjCode());
 
				BigDecimal selectedAmount = null;
				String selectedRemark = null;
 
				if (beam.getAdBudgetF() != null) {
					selectedAmount = beam.getAdBudgetF();
					selectedRemark = beam.getRemarkF();
				} else if (beam.getAdBudgetI() != null) {
					selectedAmount = beam.getAdBudgetI();
					selectedRemark = beam.getRemarkI();
				} else if (beam.getAdBudgetA() != null) {
					selectedAmount = beam.getAdBudgetA();
					selectedRemark = beam.getRemarkA();
				} else if (beam.getBudgetDdo() != null) {
					selectedAmount = beam.getBudgetDdo();
					selectedRemark = beam.getRemarkDdo();
				}
 
				if (selectedAmount != null) {
					detail.setAfrdAmount(selectedAmount.toString());
				}
				detail.setAfrdRemark(selectedRemark);
 
				// ---- accumulate parent amount for the Excel ----
				ParentAmountRow p = parentMap.computeIfAbsent(wfoId, w -> {
					ParentAmountRow n = new ParentAmountRow();
					n.wfoId = w;
					n.ddoCode = beam.getDdoCode();
					return n;
				});
				if (selectedAmount != null) {
					p.beamsAmount = p.beamsAmount.add(selectedAmount);
				}
 
				batch.add(detail);
				successRows++;
 
				if (batch.size() >= 1000) {
					fundRequestDetailRepo.saveAll(batch);
					em.flush();
					em.clear();
					batch.clear();
					logger.info("Flushed detail batch. Total success so far: {}", successRows);
				}
 
			} catch (Exception ex) {
				failedRows++;
				logger.error("Failed Row {}/{} | ddoCode={} | Error={}", processedRows, totalRows, beam.getDdoCode(),
						ex.getMessage(), ex);
			}
		}
 
		if (!batch.isEmpty()) {
			fundRequestDetailRepo.saveAll(batch);
			em.flush();
			em.clear();
		}
 
		// ---- create the Excel (wfoid, ddo code, ddo name, beams amount) ----
		File excel = new File(EXCEL_PATH);
		writeParentExcel(excel, parentMap.values());
		logger.info("Excel created: {} ({} wfoids)", excel.getAbsolutePath(), parentMap.size());
 
		long totalElapsedSec = (System.currentTimeMillis() - startTime) / 1000;
		logger.info("========== Fund Request Detail Migration (BEAMS) Completed in {}s ==========", totalElapsedSec);
		logger.info("Total Rows       : {}", totalRows);
		logger.info("Success Rows     : {}", successRows);
		logger.info("Failed Rows      : {}", failedRows);
		logger.info("No WFOID Found   : {}", noWfoIdFound);
 
		return excel;
	}
 
	// =====================================================================
	// 2) BRANCH child rows + updates the SAME Excel with branch amount
	// =====================================================================
	@Transactional
	public File migrateFundRequestDetailFromBranch1(File excel) throws IOException {
 
		long startTime = System.currentTimeMillis();
		logger.info("========== Fund Request Detail Migration (BRANCH) Started ==========");
 
		List<BranchBudgetAdditional> branchData = branchAdditionalRepo.findByAllocationType("A");
		logger.info("Total Records Fetched from BRANCH_ADDITIONAL : {}", branchData.size());
 
		Map<BudgetGroupKey, String> wfoIdLookup = buildWfoIdLookup();
 
		// load what the BEAMS step produced
		Map<String, ParentAmountRow> parentMap = readParentExcel(excel);
		logger.info("Excel loaded with {} wfoids", parentMap.size());
 
		int totalRows = branchData.size();
		int processedRows = 0;
		int successRows = 0;
		int failedRows = 0;
		int noWfoIdFound = 0;
 
		List<FundRequestDetail> batch = new ArrayList<>(1000);
 
		for (BranchBudgetAdditional branch : branchData) {
 
			processedRows++;
 
			if (processedRows % 500 == 0 || processedRows == totalRows) {
				long elapsedSec = (System.currentTimeMillis() - startTime) / 1000;
				logger.info("Processing Row {}/{} | Elapsed: {}s", processedRows, totalRows, elapsedSec);
			}
 
			try {
				BudgetGroupKey key = new BudgetGroupKey(branch.getGrantNo(), branch.getMajorhdCode(),
						branch.getSubmajorhdCode(), branch.getMinorhdCode(), branch.getSubhdCode(), branch.getDdoCode(),
						branch.getDetailhdCode(), DETAIL_FIN_KEY, branch.getGroupId(), branch.getBudgetCat());
 
				String wfoId = wfoIdLookup.get(key);
 
				if (wfoId == null) {
					noWfoIdFound++;
					logger.warn("No WFOID found for branch ddoCode={} parentDdoCode={} finyear={} — skipping row",
							branch.getDdoCode(), branch.getParentDdoCode(), branch.getFinyear());
					failedRows++;
					continue;
				}
 
				FundRequestDetail detail = new FundRequestDetail();
				detail.setWfoid(wfoId);
				detail.setAfrdObjCode(branch.getObjCode());
				detail.setAfrdSubObjCode(branch.getSubobjCode());
				detail.setAfrdSubSubobjCode(branch.getSubSubobjCode());
				detail.setAfrdRemark(branch.getRemark());
 
				BigDecimal amount = branch.getBudgetF() != null ? branch.getBudgetF() : branch.getBudget();
				if (amount != null) {
					detail.setAfrdAmount(amount.toString());
				}
 
				// ---- if this wfoid is in the Excel, add the branch amount to it;
				// otherwise it's a branch-only parent, add a new Excel row ----
				ParentAmountRow p = parentMap.computeIfAbsent(wfoId, w -> {
					ParentAmountRow n = new ParentAmountRow();
					n.wfoId = w;
					n.ddoCode = branch.getDdoCode();
					return n;
				});
				if (amount != null) {
					p.branchAmount = p.branchAmount.add(amount);
				}
 
				batch.add(detail);
				successRows++;
 
				if (batch.size() >= 1000) {
					fundRequestDetailRepo.saveAll(batch);
					em.flush();
					em.clear();
					batch.clear();
					logger.info("Flushed detail batch. Total success so far: {}", successRows);
				}
 
			} catch (Exception ex) {
				failedRows++;
				logger.error("Failed Row {}/{} | ddoCode={} | Error={}", processedRows, totalRows, branch.getDdoCode(),
						ex.getMessage(), ex);
			}
		}
 
		if (!batch.isEmpty()) {
			fundRequestDetailRepo.saveAll(batch);
			em.flush();
			em.clear();
		}
 
		// ---- rewrite the same Excel: beams + branch + total + ddo name ----
		writeParentExcel(excel, parentMap.values());
		logger.info("Excel updated: {}", excel.getAbsolutePath());
 
		long totalElapsedSec = (System.currentTimeMillis() - startTime) / 1000;
		logger.info("========== Fund Request Detail (BRANCH) Migration Completed in {}s ==========", totalElapsedSec);
		logger.info("Total Rows       : {}", totalRows);
		logger.info("Success Rows     : {}", successRows);
		logger.info("Failed Rows      : {}", failedRows);
		logger.info("No WFOID Found   : {}", noWfoIdFound);
 
		return excel;
	}
	private static final int READ_PAGE_SIZE = 20000;
	private static final int SAVE_BATCH_SIZE1 = 10000;
	private static final boolean SKIP_DELETED = true;

	@Autowired
	private  ExpenditureBillBookingRepository bookingRepository;
	
	@Transactional
	public void migrateBeneficiaryPaymentToBillBooking() {
 
		long start = System.currentTimeMillis();
		logger.info("========== Beneficiary Payment -> Bill Booking Migration Started ==========");
 
		// ------------------------------------------------------------
		// 1) beamsId -> wfoid, from the TL table (one query)
		// ------------------------------------------------------------
		Map<Integer, String> wfoByBeamsId = new HashMap<>();
		int multiWfoBeamsIds = 0;
 
		for (Object[] row : tlIfmsExpenditureBillDtlRepository.findDistinctBeamsIdAndWfoid()) {
			Integer beamsId = (Integer) row[0];
			String wfoid = (String) row[1];
			if (wfoByBeamsId.putIfAbsent(beamsId, wfoid) != null) {
				multiWfoBeamsIds++; // same beamsId has more than one wfoid -> first one is used
			}
		}
		logger.info("TL lookup built: {} beamsIds ({} had more than one wfoid)", wfoByBeamsId.size(),
				multiWfoBeamsIds);
 
		// ------------------------------------------------------------
		// 2) keys already present in the booking table, so a re-run does not duplicate
		// ------------------------------------------------------------
		Set<String> existing = new HashSet<>();
		for (ExpenditureBillBooking b : bookingRepository.findAll()) {
			existing.add(key(b.getBeamsId(), b.getVendorCode(), b.getBankAccount(), b.getInvoiceNo()));
		}
		logger.info("Existing booking rows: {}", existing.size());
 
		// ------------------------------------------------------------
		// 3) read beneficiary payments page by page and save
		// ------------------------------------------------------------
		long read = 0, saved = 0, noWfoid = 0, skippedDeleted = 0, duplicates = 0, failed = 0;
 
		List<ExpenditureBillBooking> batch = new ArrayList<>(SAVE_BATCH_SIZE1);
 
		int pageNo = 0;
		Page<BeneficialyPayment> page;
 
		do {
			page = beneficialyPaymentRepository.findAll(PageRequest.of(pageNo++, READ_PAGE_SIZE, Sort.by("id")));
 
			for (BeneficialyPayment p : page.getContent()) {
 
				read++;
 
				try {
					if (SKIP_DELETED && Boolean.TRUE.equals(p.getDelMark())) {
						skippedDeleted++;
						continue;
					}
 
					String wfoid = p.getBemsId() != null ? wfoByBeamsId.get(p.getBemsId()) : null;
 
					if (wfoid == null) {
						noWfoid++;
						logger.warn("No wfoid in TL table for bemsId={} (payment id={})", p.getBemsId(), p.getId());
						continue;
					}
 
					String beamsIdStr = String.valueOf(p.getBemsId());
 
					String k = key(beamsIdStr, p.getPfmsUniqCode(), p.getBankAccountNo(), p.getInvoiceNo());
					if (!existing.add(k)) {
						duplicates++;
						continue;
					}
 
					ExpenditureBillBooking b = new ExpenditureBillBooking();
					b.setWfoid(wfoid);
					b.setBeamsId(beamsIdStr);
					b.setVendorCode(p.getPfmsUniqCode());
					b.setBankAccount(p.getBankAccountNo());
					b.setIfscCode(p.getIfscCode());
					b.setInvoiceNo(p.getInvoiceNo());
					b.setGrossAmount(amount(p.getGrossAmount()));
					b.setDeductionAmount(amount(p.getTotDeductionAmount()));
					b.setNetAmount(amount(p.getNetAmount()));
					b.setCreatedOn(
						    p.getUpdateDate().toInstant()
						        .atZone(ZoneId.systemDefault())
						        .toLocalDateTime()
						);
					// vendor (name) and status: not available in BeneficialyPayment -> left null, see notes
 
					batch.add(b);
 
					if (batch.size() >= SAVE_BATCH_SIZE) {
						bookingRepository.saveAll(batch);
						em.flush();
						em.clear();
						saved += batch.size();
						batch.clear();
						logger.info("Saved so far: {} | read: {}", saved, read);
					}
 
				} catch (Exception e) {
					failed++;
					logger.error("Failed payment id={} bemsId={}", p.getId(), p.getBemsId(), e);
				}
			}
 
		} while (page.hasNext());
 
		if (!batch.isEmpty()) {
			bookingRepository.saveAll(batch);
			em.flush();
			em.clear();
			saved += batch.size();
			batch.clear();
		}
 
		logger.info("========== Bill Booking Migration Completed in {}s ==========",
				(System.currentTimeMillis() - start) / 1000);
		logger.info("Read            : {}", read);
		logger.info("Saved           : {}", saved);
		logger.info("No wfoid in TL  : {}", noWfoid);
		logger.info("Skipped deleted : {}", skippedDeleted);
		logger.info("Duplicates      : {}", duplicates);
		logger.info("Failed          : {}", failed);
	}
 
	private static String amount(BigDecimal v) {
		return v == null ? null : v.toPlainString();
	}
 
	private static String key(String beamsId, String vendorCode, String bankAccount, String invoiceNo) {
		return nz(beamsId) + "|" + nz(vendorCode) + "|" + nz(bankAccount) + "|" + nz(invoiceNo);
	}
 
	private static String nz(String s) {
		return s == null ? "" : s.trim();
	}
	
	
	
	private static final String FIN_ID = "11";

	public void migrateDataMigrationExpNote5() {

	    logger.info("BEAMS TO DATA MIGRATION STARTED");

	    List<BeamsExpBooking> records = beamsExpBookingRepository.findUnmappedExpBooking();
	    logger.info("Total Records Found : {}", records.size());

	    // exp_created_id -> latest Finalized note date
	    Map<String, LocalDateTime> noteDates = new HashMap<>();
	    for (Object[] row : beamsExpBookingRepository.findFinalizedNoteDates()) {
	        noteDates.put(String.valueOf(row[0]), toLocalDateTime(row[1]));
	    }
	    logger.info("Note Dates Found : {}", noteDates.size());

	    // Group bookings by exp_created_id
	    Map<String, List<BeamsExpBooking>> groups = new LinkedHashMap<>();
	    int skippedNoCreatedId = 0;

	    for (BeamsExpBooking booking : records) {
	        if (booking.getExpCreatedId() == null) {
	            skippedNoCreatedId++;
	            logger.warn("Skipped, exp_created_id is null. Booking Id : {}", booking.getId());
	            continue;
	        }
	        groups.computeIfAbsent(String.valueOf(booking.getExpCreatedId()),
	                        k -> new ArrayList<>())
	              .add(booking);
	    }
	    logger.info("Unique exp_created_id : {}", groups.size());

	    List<TtIfmsExpenditureBillDetails> ttList = new ArrayList<>();
	    List<TlIfmsExpenditureBillDtl> tlList = new ArrayList<>();

	    int sequence = 1;
	    int failedGroups = 0;
	    int savedTt = 0;
	    int savedTl = 0;

	    for (Map.Entry<String, List<BeamsExpBooking>> entry : groups.entrySet()) {

	        try {
	            List<BeamsExpBooking> group = entry.getValue();

	            LocalDateTime noteDate = noteDates.get(entry.getKey());
	            if (noteDate == null) {
	                throw new IllegalStateException("Note date not found");
	            }

	            // Latest booking = highest id
	            BeamsExpBooking latest = group.stream()
	                    .max(Comparator.comparing(BeamsExpBooking::getId))
	                    .orElseThrow();

	            String wfoId = generateDataMigrationWfoId(latest.getId());

	            // Build the whole group before adding it to the batch
	            TtIfmsExpenditureBillDetails tt = buildTt(latest, wfoId, sequence);

	            List<TlIfmsExpenditureBillDtl> groupTl = new ArrayList<>(group.size());
	            for (BeamsExpBooking booking : group) {
	                groupTl.add(buildTl(booking, wfoId, noteDate));
	            }

	            ttList.add(tt);
	            tlList.addAll(groupTl);
	            sequence++;

	        } catch (Exception e) {
	            failedGroups++;
	            logger.error("Error while processing exp_created_id : {}", entry.getKey(), e);
	        }

	        // Saved between groups, so a group is never split across batches
	        if (tlList.size() >= BATCH_SIZE) {
	            int ttCount = ttList.size();
	            int tlCount = tlList.size();

	            saveBatch(ttList, tlList);

	            savedTt += ttCount;
	            savedTl += tlCount;
	            logger.info("Saved so far : TT={}, TL={}", savedTt, savedTl);

	            ttList.clear();
	            tlList.clear();
	        }
	    }

	    if (!ttList.isEmpty()) {
	        int ttCount = ttList.size();
	        int tlCount = tlList.size();

	        saveBatch(ttList, tlList);

	        savedTt += ttCount;
	        savedTl += tlCount;
	    }

	    logger.info("NONPFMS MIGRATION COMPLETED");
	    logger.info("Total Read                  : {}", records.size());
	    logger.info("TT Saved                    : {}", savedTt);
	    logger.info("TL Saved                    : {}", savedTl);
	    logger.info("Failed Groups               : {}", failedGroups);
	    logger.info("Skipped (no exp_created_id) : {}", skippedNoCreatedId);
	}

	private TtIfmsExpenditureBillDetails buildTt(BeamsExpBooking booking,
	                                             String wfoId,
	                                             int sequence) {

	    TtIfmsExpenditureBillDetails tt = new TtIfmsExpenditureBillDetails();

	    tt.setWfoid(wfoId);
	    tt.setFinId(FIN_ID);
	    tt.setGrantNo(booking.getGrantNo());
	    tt.setMajorhdCode(booking.getMajorhdCode());
	    tt.setSubmajorhdCode(booking.getSubmajorhdCode());
	    tt.setMinorhdCode(booking.getMinorhdCode());
	    tt.setSubhdCode(booking.getSubhdCode());
	    tt.setDetailHead(booking.getDetailhdCode());
	    tt.setBudgetCategory(booking.getBudgetCat());
	    tt.setDdoName(booking.getDdoCode());
	    tt.setOfficeId(booking.getDdoCode());
	    tt.setCreatedOn(booking.getBillDate());
	    tt.setExpenditureType("DATAMIGRATION");

	    String parentDdo = booking.getParentDdoCode();
	    if (parentDdo != null && !parentDdo.isBlank()) {
	        tt.setParentDdoCode(new BigDecimal(parentDdo.trim()));
	    }

	    tt.setEmpgId(booking.getGroupId());
	    tt.setExpAppNo(String.format("DATA/MIGRATION/%s/%06d",
	            booking.getFinyear(), sequence));
	    tt.setCreatedId(booking.getExpCreatedId());

	    return tt;
	}

	private TlIfmsExpenditureBillDtl buildTl(BeamsExpBooking booking,
	                                         String wfoId,
	                                         LocalDateTime noteDate) {

	    TlIfmsExpenditureBillDtl tl = new TlIfmsExpenditureBillDtl();

	    tl.setExpenditureId(booking.getId());
	    tl.setWfoid(wfoId);
	    tl.setFinId(FIN_ID);

	    tl.setObjCode(booking.getObjCode());
	    tl.setSubObjCode(booking.getSubobjCode());
	    tl.setSubSubobjCode(booking.getSubSubobjCode());

	    tl.setBillNumber(booking.getBillNo());
	    tl.setBillDate(formatDate(booking.getBillDate()));

	    tl.setGrantNo(booking.getGrantNo());
	    tl.setMajorhdCode(booking.getMajorhdCode());
	    tl.setSubmajorhdCode(booking.getSubmajorhdCode());
	    tl.setMinorhdCode(booking.getMinorhdCode());
	    tl.setSubhdCode(booking.getSubhdCode());
	    tl.setDetailHead(booking.getDetailhdCode());
	    tl.setDdoName(booking.getDdoCode());
	    tl.setOfficeId(booking.getParentDdoCode());
	    tl.setBudgetCategory(booking.getBudgetCat());
	    tl.setRemarks(booking.getRemarkF());
	    tl.setExpenseType(booking.getBookingtype());
	    tl.setEmpgId(booking.getGroupId());

	    // CREATED_ON from the exp note's notedate
	    tl.setCreatedOn(java.sql.Timestamp.valueOf(noteDate));
	    tl.setParentDdoCode(booking.getParentDdoCode());
	    tl.setPfmsStatus("N");
	    tl.setExpenditureType("DATAMIGRATION");

	    // Only exp_F
	    if (booking.getExpF() != null) {
	        tl.setBillAmountEsi(booking.getExpF());
	        tl.setBillAmount(booking.getExpF().toPlainString());
	    }

	    return tl;
	}

	private LocalDateTime toLocalDateTime(Object value) {
	    if (value instanceof LocalDateTime dateTime) {
	        return dateTime;
	    }
	    if (value instanceof java.sql.Timestamp timestamp) {
	        return timestamp.toLocalDateTime();
	    }
	    throw new IllegalStateException("Unsupported note date value: " + value);
	}

	private String generateDataMigrationWfoId(Long bookingId) {

	    String timestamp = new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

	    String random = String.valueOf(ThreadLocalRandom.current().nextInt(100, 999));

	    return "DATAMIGRATION" + timestamp + bookingId + random;
	}
}
//
//
