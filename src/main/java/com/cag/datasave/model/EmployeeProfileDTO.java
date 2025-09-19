//package com.cag.datasave.model;
//
//import java.util.List;
//
//public class EmployeeProfileDTO {
//
//    private List<AwardDTO> awards;
//    private List<TrainingDTO> training;
//    private List<ExperienceDTO> experience;
//    private EmpAddressDTO emp_address;
//    private List<QualificationDTO> qualifications;
//    private List<ServiceDetailDTO> service_detail;
//    private List<PersonalDetailDTO> personal_detail;
//
//    // ✅ Getters & Setters
//    public List<AwardDTO> getAwards() {
//        return awards;
//    }
//    public void setAwards(List<AwardDTO> awards) {
//        this.awards = awards;
//    }
//    public List<TrainingDTO> getTraining() {
//        return training;
//    }
//    public void setTraining(List<TrainingDTO> training) {
//        this.training = training;
//    }
//    public List<ExperienceDTO> getExperience() {
//        return experience;
//    }
//    public void setExperience(List<ExperienceDTO> experience) {
//        this.experience = experience;
//    }
//    public EmpAddressDTO getEmp_address() {
//        return emp_address;
//    }
//    public void setEmp_address(EmpAddressDTO emp_address) {
//        this.emp_address = emp_address;
//    }
//    public List<QualificationDTO> getQualifications() {
//        return qualifications;
//    }
//    public void setQualifications(List<QualificationDTO> qualifications) {
//        this.qualifications = qualifications;
//    }
//    public List<ServiceDetailDTO> getService_detail() {
//        return service_detail;
//    }
//    public void setService_detail(List<ServiceDetailDTO> service_detail) {
//        this.service_detail = service_detail;
//    }
//    public List<PersonalDetailDTO> getPersonal_detail() {
//        return personal_detail;
//    }
//    public void setPersonal_detail(List<PersonalDetailDTO> personal_detail) {
//        this.personal_detail = personal_detail;
//    }
//
//    // ================== Inner DTO Classes ==================
//
//    public static class AwardDTO {
//        private String area;
//        private String name;
//        private String type;
//        private String year;
//        private String level;
//        private String subject;
//        private String publisher;
//
//        public String getArea() { return area; }
//        public void setArea(String area) { this.area = area; }
//        public String getName() { return name; }
//        public void setName(String name) { this.name = name; }
//        public String getType() { return type; }
//        public void setType(String type) { this.type = type; }
//        public String getYear() { return year; }
//        public void setYear(String year) { this.year = year; }
//        public String getLevel() { return level; }
//        public void setLevel(String level) { this.level = level; }
//        public String getSubject() { return subject; }
//        public void setSubject(String subject) { this.subject = subject; }
//        public String getPublisher() { return publisher; }
//        public void setPublisher(String publisher) { this.publisher = publisher; }
//    }
//
//    public static class TrainingDTO {
//        private String name;
//        private String type;
//        private Integer result;
//        private String to_date;
//        private String from_date;
//        private String institute;
//
//        public String getName() { return name; }
//        public void setName(String name) { this.name = name; }
//        public String getType() { return type; }
//        public void setType(String type) { this.type = type; }
//        public Integer getResult() { return result; }
//        public void setResult(Integer result) { this.result = result; }
//        public String getTo_date() { return to_date; }
//        public void setTo_date(String to_date) { this.to_date = to_date; }
//        public String getFrom_date() { return from_date; }
//        public void setFrom_date(String from_date) { this.from_date = from_date; }
//        public String getInstitute() { return institute; }
//        public void setInstitute(String institute) { this.institute = institute; }
//    }
//
//    public static class ExperienceDTO {
//        private String to;
//        private String from;
//        private String location;
//        private Integer ministry;
//        private String major_exp;
//        private String minor_exp;
//        private Integer department;
//        private Integer designation;
//        private Integer posting_type;
//
//        public String getTo() { return to; }
//        public void setTo(String to) { this.to = to; }
//        public String getFrom() { return from; }
//        public void setFrom(String from) { this.from = from; }
//        public String getLocation() { return location; }
//        public void setLocation(String location) { this.location = location; }
//        public Integer getMinistry() { return ministry; }
//        public void setMinistry(Integer ministry) { this.ministry = ministry; }
//        public String getMajor_exp() { return major_exp; }
//        public void setMajor_exp(String major_exp) { this.major_exp = major_exp; }
//        public String getMinor_exp() { return minor_exp; }
//        public void setMinor_exp(String minor_exp) { this.minor_exp = minor_exp; }
//        public Integer getDepartment() { return department; }
//        public void setDepartment(Integer department) { this.department = department; }
//        public Integer getDesignation() { return designation; }
//        public void setDesignation(Integer designation) { this.designation = designation; }
//        public Integer getPosting_type() { return posting_type; }
//        public void setPosting_type(Integer posting_type) { this.posting_type = posting_type; }
//    }
//
//    public static class EmpAddressDTO {
//        private List<AddressDTO> present_address;
//        private List<AddressDTO> permanent_address;
//
//        public List<AddressDTO> getPresent_address() { return present_address; }
//        public void setPresent_address(List<AddressDTO> present_address) { this.present_address = present_address; }
//        public List<AddressDTO> getPermanent_address() { return permanent_address; }
//        public void setPermanent_address(List<AddressDTO> permanent_address) { this.permanent_address = permanent_address; }
//    }
//
//    public static class AddressDTO {
//        private Integer state;
//        private Integer pincode;
//        private Integer district;
//        private String address_1;
//        private String address_2;
//        private String email_id;
//        private String mobile_no;
//
//        public Integer getState() { return state; }
//        public void setState(Integer state) { this.state = state; }
//        public Integer getPincode() { return pincode; }
//        public void setPincode(Integer pincode) { this.pincode = pincode; }
//        public Integer getDistrict() { return district; }
//        public void setDistrict(Integer district) { this.district = district; }
//        public String getAddress_1() { return address_1; }
//        public void setAddress_1(String address_1) { this.address_1 = address_1; }
//        public String getAddress_2() { return address_2; }
//        public void setAddress_2(String address_2) { this.address_2 = address_2; }
//        public String getEmail_id() { return email_id; }
//        public void setEmail_id(String email_id) { this.email_id = email_id; }
//        public String getMobile_no() { return mobile_no; }
//        public void setMobile_no(String mobile_no) { this.mobile_no = mobile_no; }
//    }
//
//    public static class QualificationDTO {
//        private String division;
//        private Integer passing_year;
//        private String university_or_board;
//
//        public String getDivision() { return division; }
//        public void setDivision(String division) { this.division = division; }
//        public Integer getPassing_year() { return passing_year; }
//        public void setPassing_year(Integer passing_year) { this.passing_year = passing_year; }
//        public String getUniversity_or_board() { return university_or_board; }
//        public void setUniversity_or_board(String university_or_board) { this.university_or_board = university_or_board; }
//    }
//
//    public static class ServiceDetailDTO {
//        private Integer batch;
//        private String cadre;
//        private Integer Service;
//        private Integer Pay_event;
//        private Integer basic_pay;
//        private Integer designation;
//        private String pay_matrix_level;
//        private String Pay_effective_date;
//        private Integer min_or_dept_or_Office;
//        private Integer whether_On_deputation;
//        private Integer current_nodal_officer_wise;
//
//        public Integer getBatch() { return batch; }
//        public void setBatch(Integer batch) { this.batch = batch; }
//        public String getCadre() { return cadre; }
//        public void setCadre(String cadre) { this.cadre = cadre; }
//        public Integer getService() { return Service; }
//        public void setService(Integer service) { Service = service; }
//        public Integer getPay_event() { return Pay_event; }
//        public void setPay_event(Integer pay_event) { Pay_event = pay_event; }
//        public Integer getBasic_pay() { return basic_pay; }
//        public void setBasic_pay(Integer basic_pay) { this.basic_pay = basic_pay; }
//        public Integer getDesignation() { return designation; }
//        public void setDesignation(Integer designation) { this.designation = designation; }
//        public String getPay_matrix_level() { return pay_matrix_level; }
//        public void setPay_matrix_level(String pay_matrix_level) { this.pay_matrix_level = pay_matrix_level; }
//        public String getPay_effective_date() { return Pay_effective_date; }
//        public void setPay_effective_date(String pay_effective_date) { Pay_effective_date = pay_effective_date; }
//        public Integer getMin_or_dept_or_Office() { return min_or_dept_or_Office; }
//        public void setMin_or_dept_or_Office(Integer min_or_dept_or_Office) { this.min_or_dept_or_Office = min_or_dept_or_Office; }
//        public Integer getWhether_On_deputation() { return whether_On_deputation; }
//        public void setWhether_On_deputation(Integer whether_On_deputation) { this.whether_On_deputation = whether_On_deputation; }
//        public Integer getCurrent_nodal_officer_wise() { return current_nodal_officer_wise; }
//        public void setCurrent_nodal_officer_wise(Integer current_nodal_officer_wise) { this.current_nodal_officer_wise = current_nodal_officer_wise; }
//    }
//
//    public static class PersonalDetailDTO {
//        private String dob;
//        private String gender;
//        private String middle;
//        private String pan_no;
//        private Integer religion;
//        private List<LanguageDTO> languages;
//        private String last_name;
//        private String first_name;
//        private String salutation;
//        private Integer birth_State;
//        private Integer blood_group;
//        private String emp_height;
//        private String father_name;
//        private String mother_name;
//        private String spouse_name;
//        private String emp_code_new;
//        private String mother_tongue;
//        private Integer marital_status;
//        private String identification_mark;
//        private Integer permanent_residence_state;
//
//        public String getDob() { return dob; }
//        public void setDob(String dob) { this.dob = dob; }
//        public String getGender() { return gender; }
//        public void setGender(String gender) { this.gender = gender; }
//        public String getMiddle() { return middle; }
//        public void setMiddle(String middle) { this.middle = middle; }
//        public String getPan_no() { return pan_no; }
//        public void setPan_no(String pan_no) { this.pan_no = pan_no; }
//        public Integer getReligion() { return religion; }
//        public void setReligion(Integer religion) { this.religion = religion; }
//        public List<LanguageDTO> getLanguages() { return languages; }
//        public void setLanguages(List<LanguageDTO> languages) { this.languages = languages; }
//        public String getLast_name() { return last_name; }
//        public void setLast_name(String last_name) { this.last_name = last_name; }
//        public String getFirst_name() { return first_name; }
//        public void setFirst_name(String first_name) { this.first_name = first_name; }
//        public String getSalutation() { return salutation; }
//        public void setSalutation(String salutation) { this.salutation = salutation; }
//        public Integer getBirth_State() { return birth_State; }
//        public void setBirth_State(Integer birth_State) { this.birth_State = birth_State; }
//        public Integer getBlood_group() { return blood_group; }
//        public void setBlood_group(Integer blood_group) { this.blood_group = blood_group; }
//        public String getEmp_height() { return emp_height; }
//        public void setEmp_height(String emp_height) { this.emp_height = emp_height; }
//        public String getFather_name() { return father_name; }
//        public void setFather_name(String father_name) { this.father_name = father_name; }
//        public String getMother_name() { return mother_name; }
//        public void setMother_name(String mother_name) { this.mother_name = mother_name; }
//        public String getSpouse_name() { return spouse_name; }
//        public void setSpouse_name(String spouse_name) { this.spouse_name = spouse_name; }
//        public String getEmp_code_new() { return emp_code_new; }
//        public void setEmp_code_new(String emp_code_new) { this.emp_code_new = emp_code_new; }
//        public String getMother_tongue() { return mother_tongue; }
//        public void setMother_tongue(String mother_tongue) { this.mother_tongue = mother_tongue; }
//        public Integer getMarital_status() { return marital_status; }
//        public void setMarital_status(Integer marital_status) { this.marital_status = marital_status; }
//        public String getIdentification_mark() { return identification_mark; }
//        public void setIdentification_mark(String identification_mark) { this.identification_mark = identification_mark; }
//        public Integer getPermanent_residence_state() { return permanent_residence_state; }
//        public void setPermanent_residence_state(Integer permanent_residence_state) { this.permanent_residence_state = permanent_residence_state; }
//    }
//
//    public static class LanguageDTO {
//        private Integer read;
//        private Integer speak;
//        private Integer write;
//        private String language_known;
//
//        public Integer getRead() { return read; }
//        public void setRead(Integer read) { this.read = read; }
//        public Integer getSpeak() { return speak; }
//        public void setSpeak(Integer speak) { this.speak = speak; }
//        public Integer getWrite() { return write; }
//        public void setWrite(Integer write) { this.write = write; }
//        public String getLanguage_known() { return language_known; }
//        public void setLanguage_known(String language_known) { this.language_known = language_known; }
//    }
//}
