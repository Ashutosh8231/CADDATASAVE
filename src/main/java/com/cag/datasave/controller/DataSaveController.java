package com.cag.datasave.controller;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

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
            employeeProfileService.parseAndSaveNew2(json);
            return ResponseEntity.ok("Employee data parsed and saved successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while parsing and saving data: " + e.getMessage());
        }
    }
    @PostMapping("/parseAndSaveExcelEmp100")
    public ResponseEntity<String> saveAndParseTheExcel( @RequestParam("file") MultipartFile json) {
        try {
        	System.out.println("Inside parse and save data");
        	System.out.println("data we are getting" + json);
            employeeProfileService.parseExcelAndSaveEmployeeData(json);
            return ResponseEntity.ok("Employee data parsed and saved successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while parsing and saving data: " + e.getMessage());
        }
    }
    
    
    @PostMapping("/parseAndSaveExcelEmp3300")
    public ResponseEntity<String> saveAndParseTheExcel840( @RequestParam("file") MultipartFile json) {
        try {
        	System.out.println("Inside parse and save data");
        	System.out.println("data we are getting" + json);
            employeeProfileService.uploadEmployeeExcel3300(json);
            return ResponseEntity.ok("Employee data parsed and saved successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while parsing and saving data: " + e.getMessage());
        }
    }


List<String> emailList = Arrays.asList("dhandaa.bng.pdac@cag.gov.in",
"nigama.def@cag.gov.in",
"sonuy.har.ae@cag.gov.in",
"ompals.def@cag.gov.in",
"devinders.comm@cag.gov.in",
"harishsantosh.mh1.ae@cag.gov.in",
"pradeepk.def@cag.gov.in",
"kumara1.def@cag.gov.in",
"sourabhs.har.ae@cag.gov.in",
"amanjits.har.ae@cag.gov.in",
"hemantb.jnk.au@cag.gov.in",
"poorans.pjb.ae@cag.gov.in",
"vaibhavs.def@cag.gov.in",
"prakashr@cag.gov.in",
"Joypreetj.har.ae@cag.gov.in",
"dasps@cag.gov.in",
"subhamt.jnk.au@cag.gov.in",
"jainm@cag.gov.in",
"jatinsaini.ker.ae@cag.gov.in",
"rohitk.jnk.au@cag.gov.in",
"jitenderk.har.ae@cag.gov.in",
"pawankmr.def@cag.gov.in",
"nirmalk.har.ae@cag.gov.in",
"kamals.har.ae@cag.gov.in",
"thakursk.def@cag.gov.in",
"rajkumart.har.au@cag.gov.in",
"kumarp2.def@cag.gov.in",
"giria.del.cca@cag.gov.in",
"tanvip.def@cag.gov.in",
"vipulkk.har.ae@cag.gov.in",
"ankurt.pjb.au@cag.gov.in",
"balkars.har.ae@cag.gov.in",
"kajalj.def@cag.gov.in",
"singhmahabir.har.sca@cag.gov.in",
"vikrams1.har.ae@cag.gov.in",
"vipulkumary.def@cag.gov.in",
"panta@cag.gov.in",
"mayankr.def@cag.gov.in",
"sachins1.har.ae@cag.gov.in",
"anitam.def@cag.gov.in",
"mannikak.hmp.au@cag.gov.in",
"utkarshg.har.ae@cag.gov.in",
"deepakk.cag@cag.gov.in",
"manmohank.har.au@cag.gov.in",
"satenderk.hmp.ae@cag.gov.in",
"rajeshkumart@cag.gov.in",
"manishj.def@cag.gov.in",
"singhjaswant.har.ae@cag.gov.in",
"mamta.def@cag.gov.in",
"maheshp.def@cag.gov.in",
"sunilk.jnk.au@cag.gov.in",
"arunm.jnk.au@cag.gov.in",
"upma.har.ae@cag.gov.in",
"tejenders.def@cag.gov.in",
"dharampals.del.esm@cag.gov.in",
"menong@cag.gov.in",
"saurabhg.har.ae@cag.gov.in",
"sudhakarj.har.ae@cag.gov.in",
"vikask.chd.pdac@cag.gov.in",
"sheikhah@cag.gov.in",
"singhd.del.esm@cag.gov.in",
"rohitmalikm.guj.ae@cag.gov.in",
"rajivk.har.ae@cag.gov.in",
"deepakks.har.ae@cag.gov.in",
"jitendrak.def@cag.gov.in",
"neelam.def@cag.gov.in",
"singha.def@cag.gov.in",
"pardeep1.har.ae@cag.gov.in",
"dhariwalids@cag.gov.in",
"kusum.def@cag.gov.in",
"sunild.def@cag.gov.in",
"pankajy.har.ae@cag.gov.in",
"parul.har.ae@cag.gov.in",
"tiwarir.def@cag.gov.in",
"dhullss.chd.pdac@cag.gov.in",
"anand.def@cag.gov.in",
"vikask1.har.ae@cag.gov.in",
"kushwahaas.def@cag.gov.in",
"guptan@cag.gov.in",
"deepaks1.har.ae@cag.gov.in",
"manojkm.def@cag.gov.in",
"ravinderm.har.ae@cag.gov.in",
"sunilkumar.def@cag.gov.in",
"rohanv.har.ae@cag.gov.in",
"shivcharann.def@cag.gov.in",
"meenakshi.har.ae@cag.gov.in",
"sahils.har.ae@cag.gov.in",
"atulk1.har.ae@cag.gov.in",
"kumaranuj.def@cag.gov.in",
"gauravk.har.ae@cag.gov.in",
"vidushiv.mh2.ae@cag.gov.in",
"ambrishs.pjb.ae@cag.gov.in",
"tripathidd.def@cag.gov.in",
"kamaldeepm.hmp.au@cag.gov.in",
"sanjeevk.def@cag.gov.in",
"rajb.def@cag.gov.in",
"ankushs.hmp.ae@cag.gov.in",
"jyoti.def@cag.gov.in",
"dushyantt@cag.gov.in",
"ssharan@gov.in",
"anilkr.def@cag.gov.in",
"gauravs.def@cag.gov.in",
"gauravb.def@cag.gov.in",
"kalask.def@cag.gov.in",
"manjur.har.au@cag.gov.in",
"chaitanyaas.har.ae@cag.gov.in",
"suchetg.jnk.ae@cag.gov.in",
"renuk.def@cag.gov.in",
"pawankr.def@cag.gov.in",
"sakshiz.del.au@cag.gov.in",
"jogender.def@cag.gov.in",
"vishalkg.har.ae@cag.gov.in",
"pandeyp@cag.gov.in",
"kunalprasadp.def@cag.gov.in",
"jagjeetsinghp.def@cag.gov.in",
"tejpal1.har.ae@cag.gov.in",
"rajkn.def@cag.gov.in",
"brijeshk.def@cag.gov.in",
"amars.def@cag.gov.in",
"pushpendras.har.ae@cag.gov.in",
"karanveers.har.ae@cag.gov.in",
"ashishkr.def@cag.gov.in",
"madan.har.ae@cag.gov.in",
"akshay.del.ica@cag.gov.in",
"yadavk.def@cag.gov.in",
"deepakh.ker.ae@cag.gov.in",
"amitkumarr.jnk.au@cag.gov.in",
"maheshkumarm.def@cag.gov.in",
"dineshkk.def@cag.gov.in",
"virendrak.har.ae@cag.gov.in",
"prashantkc.def@cag.gov.in",
"ankitd.har.ae@cag.gov.in",
"kumarp1.def@cag.gov.in",
"darbariram.def@cag.gov.in",
"khushbu.def@cag.gov.in",
"vivekk.har.ae@cag.gov.in",
"jaivirs.def@cag.gov.in",
"meenakshis.def@cag.gov.in",
"devenderm.def@cag.gov.in",
"singhrajbeer.def@cag.gov.in",
"bhupender.def@cag.gov.in",
"avinas.har.ae@cag.gov.in",
"samratc.del.au@cag.gov.in",
"rakeshk.ald.pdac@cag.gov.in",
"narenderk.har.au@cag.gov.in",
"omparkashs.har.ae@cag.gov.in",
"ranjankshahg.def@cag.gov.in",
"tripta.def@cag.gov.in",
"vaibhavk.asm.ae@cag.gov.in",
"mukesha.chs.au@cag.gov.in",
"rajk.def@cag.gov.in",
"sumitk.hmp.au@cag.gov.in",
"prashants.har.ae@cag.gov.in",
"manishk.har.ae@cag.gov.in",
"sachin1.har.ae@cag.gov.in",
"pratishtha.tripa@cag.gov.in",
"sunilk.mp1.ae@cag.gov.in",
"nitishm.har.ae@cag.gov.in",
"kiranpals.def@cag.gov.in",
"neetuk.har.ae@cag.gov.in",
"virenderkr.def@cag.gov.in",
"ankurt.def@cag.gov.in",
"shivams.har.ae@cag.gov.in",
"amith.har.ae@cag.gov.in",
"dineshm.har.au@cag.gov.in",
"kumarp.def@cag.gov.in",
"jasdeeps.har.ae@cag.gov.in",
"ajeety.guj.ae@cag.gov.in",
"bhanus@cag.gov.in",
"deepak2k.del.au@cag.gov.in",
"sumitk.har.au@cag.gov.in",
"nidhic.def@cag.gov.in",
"ankitk.def@cag.gov.in",
"devendram.har.ae@cag.gov.in",
"sachink.hmp.au@cag.gov.in",
"pravinkumarm.def@cag.gov.in",
"sureshkr.def@cag.gov.in",
"varuns.def@cag.gov.in",
"mohitk.def@cag.gov.in",
"yeshvird.tel.ae@cag.gov.in",
"gautamk.def@cag.gov.in",
"satishkr.def@cag.gov.in",
"manusmriti.hmp.au@cag.gov.in",
"manjinders.har.ae@cag.gov.in",
"narendrac.har.ae@cag.gov.in",
"pankajkumar.def@cag.gov.in",
"negivk.def@cag.gov.in",
"yogeshn.har.ae@cag.gov.in",
"rajeshkmr.def@cag.gov.in",
"shefalis.def@cag.gov.in",
"pinkyb.har.ae@cag.gov.in",
"ankits.hmp.au@cag.gov.in",
"nitesh.jnk.ae@cag.gov.in",
"jyotis.har.ae@cag.gov.in",
"poojas.def@cag.gov.in",
"dhyanis.def@cag.gov.in",
"kanhaiyalk.har.ae@cag.gov.in",
"Lokesh.har.ae@cag.gov.in",
"vinaykumard.jnk.au@cag.gov.in",
"khaliql@cag.gov.in",
"pankajs1.har.ae@cag.gov.in",
"jasbirs.har.au@cag.gov.in",
"manojsinghc.def@cag.gov.in",
"deepu.def@cag.gov.in",
"rashmiv.def@cag.gov.in",
"durgeshw.pjb.ae@cag.gov.in",
"bireshk.def@cag.gov.in",
"rajivkumara.jnk.au@cag.gov.in",
"amitk.chs.au@cag.gov.in",
"arurag.jnk.au@cag.gov.in",
"subhashc.har.ae@cag.gov.in",
"sonum.def@cag.gov.in",
"peetamberdas.jnk.au@cag.gov.in",
"somwati.tri.au@cag.gov.in",
"rubya.def@cag.gov.in",
"ajitkumar.cag@cag.gov.in",
"aakashk.del.au@cag.gov.in",
"urmila.def@cag.gov.in",
"bijenderk.def@cag.gov.in",
"deepalig.har.ae@cag.gov.in",
"manishkc.def@cag.gov.in",
"ms.sharma@nic.in",
"virendraks.har.ae@cag.gov.in",
"chanderkala.har.ae@cag.gov.in",
"Purnims.har.au@cag.gov.in",
"sonamk.del.cca@cag.gov.in",
"sambyalm.jnk.sca@cag.gov.in",
"sanjaysm.del.ica@cag.gov.in",
"meenakshi.mh1.au@cag.gov.in",
"priyak.def@cag.gov.in",
"rambhaj.har.au@cag.gov.in",
"chutania.def@cag.gov.in",
"lokeshkrm.def@cag.gov.in",
"rakesh.def@cag.gov.in",
"akhleshwarm.def@cag.gov.in",
"manishk.def@cag.gov.in",
"vijay2.har.ae@cag.gov.in",
"omph.def@cag.gov.in",
"arunli.def@cag.gov.in",
"pramodk.def@cag.gov.in",
"devendrakb.def@cag.gov.in",
"arjunsm.bih.au@cag.gov.in",
"patwardhanva@cag.gov.in",
"chauhanr.del.cca@cag.gov.in",
"atulm.pjb.ae@cag.gov.in",
"anamikam.jnk.au@cag.gov.in",
"vivekm.hmp.au@cag.gov.in",
"nawalk.del.au@cag.gov.in",
"kumarrajiv.def@cag.gov.in",
"sahaniaps@cag.gov.in",
"ptyagi@cag.gov.in",
"balar.def@cag.gov.in",
"kumarn.def@cag.gov.in",
"rajeshk.def@cag.gov.in",
"virendrak.def@cag.gov.in",
"karmaa.har.au@cag.gov.in",
"monika.pjb.au@cag.gov.in",
"Deepakm.har.ae@cag.gov.in",
"sunitas.def@cag.gov.in",
"mukeshk.def@cag.gov.in",
"singhjb@cag.gov.in",
"shaktishekhars.def@cag.gov.in",
"deoyani.def@cag.gov.in",
"Balvinders.har.ae@cag.gov.in",
"sanjays.har.ae@cag.gov.in",
"simranjits.har.ae@cag.gov.in");

@PostMapping("/parseAndSave/new")
public ResponseEntity<String> saveAndParseTheData1(@RequestBody JsonNode json) {
    try {
    	System.out.println("Inside parse and save data");
    	System.out.println("data we are getting" + json);
        employeeProfileService.parseAndSaveNew2(json);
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
    
    @PostMapping("/save-district/{stateId}")
    public ResponseEntity<String> saveAndParseDistrict(@RequestBody JsonNode json,@PathVariable String stateId){
        try {
        	System.out.println("Inside Parse and Save District");
        	System.out.println("data we are getting " + json);
            employeeProfileService.parseAndSaveDistrict(json,stateId);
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
    
    @PostMapping("/save-augument-organizational-unit")
    public ResponseEntity<String> saveAndParseAugumentOrganizationalUnit(@RequestBody JsonNode json){
        try {
        	System.out.println("Inside Parse and Save AugumentOrganizationalUnit");
        	System.out.println("data we are getting " + json);
            employeeProfileService.parseAndSaveAugumentOU(json);
            return ResponseEntity.ok("AugumentOrganizationalUnit data parsed and saved successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while parsing and saving AugumentOrganizationalUnit: " + e.getMessage());
        }
    }
    
    @PostMapping("/copy-ou-to-ddo")
    public ResponseEntity<String> copyOUToDDO() {
    	try {
        	System.out.println("Inside Parse and Save AugumentOrganizationalUnit");
    	employeeProfileService.copyOUDataToDDOMapping();
        return ResponseEntity.ok("AugumentOrganizationalUnit data parsed and saved successfully.");
    	}
    	 catch (Exception e) {
             return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                     .body("Error while parsing and saving AugumentOrganizationalUnit: " + e.getMessage());
         }    
    }
    
    @PostMapping("/upload-ddo-mapping") 
    public ResponseEntity<String> uploadExcel(@RequestParam("file") MultipartFile file) {
        try {
            String message = employeeProfileService.uploadExcel(file);
            return ResponseEntity.ok(message);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }
    }
    
    @PostMapping("/update-ddoid")
    public ResponseEntity<String> updateDdoIds() {
        try {
        	employeeProfileService.updateDdoIdsFromMapping();
            return ResponseEntity.ok("DDO IDs updated successfully.");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError()
                    .body("Error updating DDO IDs: " + e.getMessage());
        }
    }

    @PostMapping("/copy-ddo-to-ou-mapping")
    public ResponseEntity<String> copyData() {
    	try {
    	employeeProfileService.copyDdoOfficeToOuDdoMapping();
        return ResponseEntity.ok("Data copied successfully from tl_ddo_office_mapping_DATA to AUGMS_OU_DDO_MAPPING");
    	}catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError()
                    .body("Error updating DDO IDs: " + e.getMessage());
        }
    }
    
    @PostMapping(
    	    value = "/upload-ddo-excel-data",
    	    consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    	)    public ResponseEntity<String> uploadExcelOfDddoData(@RequestParam("file") MultipartFile file) {
    	  try {
              String message = employeeProfileService.uploadExcelDDOData(file);
              return ResponseEntity.ok(message);
          } catch (Exception e) {
              e.printStackTrace();
              return ResponseEntity.status(500).body("Error: " + e.getMessage());
          }
    }
    
    @PostMapping("/save-email")
    public ResponseEntity<String> parseAndSaveEmail(@RequestBody JsonNode json){
    	try {
        	System.out.println("Inside Parse and Save EmailId");
        	System.out.println("data we are getting " + json);
            employeeProfileService.updateEmailIdsFromJson(json);
            return ResponseEntity.ok("EmailId data parsed and saved successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while parsing and saving EmailId In User Table: " + e.getMessage());
        }
    }
    
    @PostMapping("/save-email/emp-table")
    public ResponseEntity<String> parseAndSaveEmailEmployee(@RequestBody JsonNode json){
    	try {
        	System.out.println("Inside Parse and Save EmailId");
        	System.out.println("data we are getting " + json);
            employeeProfileService.updateEmailIdsFromJsonOfEmployee(json);
            return ResponseEntity.ok("EmailId data parsed and saved successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while parsing and saving EmailId In User Table: " + e.getMessage());
        }
    }
    
    @PostMapping("/save-pay-details")
    public ResponseEntity<String> parseAndSaveEmailEmployeePayDetails(@RequestBody JsonNode json){
    	try {
        	System.out.println("Inside Parse and Save Pay Details");
        	System.out.println("data we are getting " + json);
            employeeProfileService.savePayDetailsFromJsonOfEmployee1(json);
            return ResponseEntity.ok("PayDetails data parsed and saved successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while parsing and saving PayDetails In User Table: " + e.getMessage());
        }
    }
    
    @PostMapping("/save-pay-matrix-level")
    public ResponseEntity<String> parseAndSavePayMatrixLevel(@RequestBody JsonNode json){
    	try {
        	System.out.println("Inside Parse and Save Pay Matrix Level");
        	System.out.println("data we are getting " + json);
            employeeProfileService.savePayMatrixLevel(json);
            return ResponseEntity.ok("Pay Matrix Level data parsed and saved successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while parsing and saving Pay Matrix Level In User Table: " + e.getMessage());
        }
    }
    
    @PostMapping("/save-family-details")
    public ResponseEntity<String> parseAndSaveFamilyDetails(@RequestBody JsonNode json){
    	try {
        	System.out.println("Inside Parse and Save Pay Family Details");
        	System.out.println("data we are getting " + json);
            employeeProfileService.saveFamilyDetails(json);
            return ResponseEntity.ok("Family Details data parsed and saved successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while parsing and saving Family Details In User Table: " + e.getMessage());
        }
    }
    
    @PostMapping("/save-family-details-excel")
    public ResponseEntity<String> parseAndSaveFamilyDetailsExcel(@RequestParam("file") MultipartFile json){
    	try {
        	System.out.println("Inside Parse and Save Pay Family Details");
        	System.out.println("data we are getting " + json);
            employeeProfileService.saveFamilyDetailsFromExcel(json);
            return ResponseEntity.ok("Family Details data parsed and saved successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while parsing and saving Family Details In User Table: " + e.getMessage());
        }
    }
    
    @PostMapping("/extract-aadhar")
    public ResponseEntity<?> extractAadhar(@RequestBody Map<String, String> request) {

        String base64Pdf = request.get("pdfBase64");

        if (base64Pdf == null || base64Pdf.isEmpty()) {
            return ResponseEntity.badRequest().body("pdfBase64 is missing");
        }

        try {
            String aadhar = employeeProfileService.extractAadharFromBase64Pdf(base64Pdf);

            if (aadhar == null) {
                return ResponseEntity.ok("Aadhaar not found in the PDF");
            }

            return ResponseEntity.ok("Extracted Aadhaar: " + aadhar);

        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error extracting Aadhaar: " + e.getMessage());
        }
    }
    
    
    @PostMapping(value = "/import/anex-data", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> importExcel(@RequestParam("file") MultipartFile file) {
        try {
            if (file == null || file.isEmpty()) {
                return ResponseEntity.badRequest().body(
                        Map.of("status", 400, "message", "File is required"));
            }

            String name = file.getOriginalFilename() == null ? "" : file.getOriginalFilename().toLowerCase();
            if (!(name.endsWith(".xlsx") || name.endsWith(".xls"))) {
                return ResponseEntity.badRequest().body(
                        Map.of("status", 400, "message", "Please upload a valid Excel file (.xlsx/.xls)"));
            }

            int rowsInserted = employeeProfileService.importExcel(file);

            return ResponseEntity.ok(
                    Map.of("status", 200,
                           "message", "Imported successfully",
                           "rowsInserted", rowsInserted));

        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(
                    Map.of("status", 500,
                           "message", "Import failed",
                           "error", e.getMessage()));
        }
    }
    
    @PostMapping("/upload/hospital-data")
    public ResponseEntity<String> uploadExcelHospital(@RequestParam("file") MultipartFile file) {

        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body("Please upload a valid file");
        }

        String response = employeeProfileService.saveFromExcelHospital(file);

        return ResponseEntity.ok(response);
    }
    
    
    @PostMapping("/upload/prod-emails")
    public ResponseEntity<String> uploadEmailProd(@RequestParam("file") MultipartFile file) {

        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body("Please upload a valid file");
        }

        String response = employeeProfileService.saveProdEmail(file);

        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/save-pay-details-excel")
    public ResponseEntity<String> parseAndSaveEmailEmployeePayDetailsExcel(@RequestParam("file") MultipartFile json){
    	try {
        	System.out.println("Inside Parse and Save Pay Details");
        	System.out.println("data we are getting " + json);
            employeeProfileService.saveBranchBudgetAllocationFromExcel(json);
            return ResponseEntity.ok("PayDetails data parsed and saved successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while parsing and saving PayDetails In User Table: " + e.getMessage());
        }
    }
    
    @PostMapping("/generate-update-queries")
    public ResponseEntity<String> generateUpdateQueries(
            @RequestParam("file") MultipartFile file) {

        List<String> queries =
        		employeeProfileService.generateUpdateQueries(file);

        return ResponseEntity.ok(
                String.join("\n", queries));
    }
    
    @PostMapping("/upload/beams")
    public ResponseEntity<String> uploadExcelBeams(
            @RequestParam("file") MultipartFile file) {

        try {
        	employeeProfileService.migrateBeamsExpRefunds1(file);
            return ResponseEntity.ok("Data uploaded successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    
    
    
    @PostMapping("/migrate-ifms-data")
    public ResponseEntity<String> migrateBudgetData() {
    	//migrateBranchBudgetData126272526

        try {
        	// migrateBudgetData1
        	//migrateBranchBudgetData126272526
        	
        	//migrateAdditionalFundRequestFromBeamsAsync
        	
        	
        	//migratePfmsExpenditureData2   -> EXPENDITURE
         	//migrateNonPfmsExpenditureESIBILL2     -> EISBILL
        	//migrateNonPfmsExpenditureData1        -> NONPFMS
        	//migrateGemsData                       -> GEMS
        	//migrateNonPfmsExpenditureRefundInitiation    -> RefundInitiation
        	//migrateBeamsExpRefundsData    -> REFUNDCHALLAN
        	//migrateBudgetAllocationWorkflow1
        	//migrateBeneficiaryPaymentToBillBooking
        	
        	//migrateNonPfmsExpenditureData5   ->>>>> Data Migration by joing exp_note and beams_exp_booking
            employeeProfileService.migrateNonPfmsExpenditureESIBILL2();
 
            return ResponseEntity.ok(
                    "Budget data migrated successfully.");

        } catch (Exception e) {

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Migration failed : "
                            + e.getMessage());
        }
    }
    @PostMapping(
    	    value = "/migrate-fund-request-detail-from-branch",
    	    consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    	)
    	public ResponseEntity<?> migrateFundRequestDetailFromBranch(
    	        @RequestParam("excel") MultipartFile excel) throws IOException {
    	System.out.println("Controller called");
    	    if (excel.isEmpty()) {
    	        return ResponseEntity.badRequest().body("Excel file is empty");
    	    }

    	    File file = File.createTempFile("fund-request-", ".xlsx");
    	    excel.transferTo(file);

    	    File result = employeeProfileService
    	            .migrateFundRequestDetailFromBranch1(file);

    	    return ResponseEntity.ok(result.getAbsolutePath());
    	}
    
    @PostMapping("/update-dob-excel")
    public ResponseEntity<String> updateDobExcel(
            @RequestParam("file") MultipartFile file) throws Exception {

    	employeeProfileService.migrateBeamsExpRefunds(file);

        return ResponseEntity.ok(
                "DOB update completed successfully");
    }
    
    @PostMapping("/upload-beams-expenditure")
    public ResponseEntity<String> uploadExcelBeamsExpenditure(
            @RequestParam("file") MultipartFile file) {

    	employeeProfileService.uploadExcelBeamsExpenditure(file);

        return ResponseEntity.ok("Excel uploaded successfully.");
    }
    
    @PostMapping("/migrate-expenditure-data")
    public ResponseEntity<String> migrateExpenditureData() {

        try {

            employeeProfileService.migrateBeamsData();

            return ResponseEntity.ok(
                    "Budget data migrated successfully.");

        } catch (Exception e) {

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Migration failed : "
                            + e.getMessage());
        }
    }
    
    @PostMapping("/upload/beams-be-demand")
    public ResponseEntity<String> upload(@RequestParam("file") MultipartFile file)  {

    	employeeProfileService.uploadExcelBeamsBeDemand(file);

        return ResponseEntity.ok("Uploaded Successfully");
    }
    
    
    @PostMapping("/migrate-beams-be-demand")
    public ResponseEntity<String> uploadBeamsBeDemand()  {

        try {

            employeeProfileService.migrateBeamsDemand();

            return ResponseEntity.ok(
                    "Budget data migrated successfully.");

        } catch (Exception e) {

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Migration failed : "
                            + e.getMessage());
        }
    }
    
    @PostMapping("/migrate-wfo-security")
    public ResponseEntity<String> uploadWfoSecurity()  {

        try {

            employeeProfileService.migrateWorkflow();

            return ResponseEntity.ok(
                    "Budget data migrated successfully.");

        } catch (Exception e) {

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Migration failed : "
                            + e.getMessage());
        }
    }
    
    @PostMapping("/migrate-wfo-expenditure")
    public ResponseEntity<String> uploadWfoExpenditure()  {

        try {

            employeeProfileService.migrateExpenditureWorkflow();

            return ResponseEntity.ok(
                    "Budget data migrated successfully.");

        } catch (Exception e) {

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Migration failed : "
                            + e.getMessage());
        }
    }
    
    
    @PostMapping("/migrate-wfo-budget-allocation")
    public ResponseEntity<String> uploadWfoBudgetAllocation()  {

        try {

            employeeProfileService.migrateBudgetGrantWorkflow();

            return ResponseEntity.ok(
                    "Budget data migrated successfully.");

        } catch (Exception e) {

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Migration failed : "
                            + e.getMessage());
        }
    }
    
    
    
    @PostMapping("/upload-branch-budget")
    public ResponseEntity<String> uploadBranchBudgetAllocation(@RequestParam("file") MultipartFile file) throws IOException {

    	employeeProfileService.saveBranchBudgetAllocationFromExcel(file);

        return ResponseEntity.ok("Data uploaded successfully.");
    }
    
    @PostMapping("/migrate-ifms-branch-data")
    public ResponseEntity<String> migrateBranchBudgetData() {

        try {
//migrateBudgetSurrenderFromBeams
        	//migrateBudgetSurrenderFromBranch
//        	migrateBudgetSurrenderDetailFromBeams
        	//migrateBudgetSurrenderDetailFromBranch
            employeeProfileService.migratePfmsExpenditureData2();

            return ResponseEntity.ok(
                    "Budget Branch data migrated successfully.");

        } catch (Exception e) {

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Migration failed : "
                            + e.getMessage());
        }
    }
    
    
    
    @PostMapping("/upload/beams-sanctions")
    public ResponseEntity<String> uploadExcelBeamsSanctions(
            @RequestParam("file") MultipartFile file) {

        try {
        	employeeProfileService.migrateBeamsBudgetAdditional(file);
            return ResponseEntity.ok("Data uploaded successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    
    
    @PostMapping("/migrate-non-pfms-data")
    public ResponseEntity<String> migrateNonPFMSData() {

        try {

            employeeProfileService.migrateFundRequestDetailFromBranch();

            return ResponseEntity.ok(
                    "MON-PFMS data migrated successfully.");
 
        } catch (Exception e) {

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Migration failed : "
                            + e.getMessage());
        }
    }
    
    
    @PostMapping("/migrate-non-pfms-exp-wfo")
    public ResponseEntity<String> uploadNONPFMSExpenditure()  {

        try {

            employeeProfileService.migrateExpenditureNonPfmsWorkflow();

            return ResponseEntity.ok(
                    "Budget data migrated successfully.");

        } catch (Exception e) {

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Migration failed : "
                            + e.getMessage());
        }
    }
    
    
    @PostMapping("/migrate-non-pfms-data-refund")
    public ResponseEntity<String> migrateNonPFMSDataREFUNDINTIATIONPROCESS() {

        try {

            employeeProfileService.migrateNonPfmsExpenditureRefundInitiation();

            return ResponseEntity.ok(
                    "MON-PFMS Refund data migrated successfully.");

        } catch (Exception e) {

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Migration failed : "
                            + e.getMessage());
        }
    }
    
    @PostMapping("/migrate-non-pfms-exp-wfo-refund")
    public ResponseEntity<String> uploadNONPFMSExpenditurerefundwfo()  {

        try {

            employeeProfileService.migrateRefundInitiationWorkflow();

            return ResponseEntity.ok(
                    "Budget data migrated successfully.");

        } catch (Exception e) {

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Migration failed : "
                            + e.getMessage());
        }
    }
    
    
    
    @PostMapping("/migrate-non-pfms-data-ESIBILL")
    public ResponseEntity<String> migrateNonPFMSDataESIBILLPOCESS() {

        try {

            employeeProfileService.migrateNonPfmsExpenditureESIBILL1();

            return ResponseEntity.ok(
                    "MON-PFMS Refund data migrated successfully.");

        } catch (Exception e) {

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Migration failed : "
                            + e.getMessage());
        }
    }
    
    
    @PostMapping("/migrate-non-pfms-exp-wfo-esibill")
    public ResponseEntity<String> uploadNONPFMSExpenditurereesibillwfo()  {

        try {

            employeeProfileService.migrateESIBillWorkflow();

            return ResponseEntity.ok(
                    "Budget data migrated successfully.");

        } catch (Exception e) {

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Migration failed : "
                            + e.getMessage());
        }
    }
 	//migrateAdditionalFundRequestFromBeams
    //migrateAdditionalFundRequestFromBranch
	//migrateFundRequestDetailFromBeams
	//migrateFundRequestDetailFromBranch
	
    
    @PostMapping("/upload-beams-deduction")
    public ResponseEntity<String> uploadBeamsDeduction(@RequestParam("file") MultipartFile file) {

        try {
            employeeProfileService.migrateBeamsExpRefunds(file);
            return ResponseEntity.ok("CSV Uploaded Successfully");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @PostMapping("/upload-beneficial-payment")
    public ResponseEntity<String> uploadBeneficialPayment(@RequestParam("file") MultipartFile file) {

        try {
        	employeeProfileService.migrateBeneficialyPayment(file);
            return ResponseEntity.ok("Migration Completed Successfully");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @PostMapping("/upload-beams-exp-refunds")
    public ResponseEntity<String> uploadBeamsExpFunds(@RequestParam("file") MultipartFile file) {

        try {
        	employeeProfileService.migrateBeamsExpRefunds(file);
            return ResponseEntity.ok("Migration Completed Successfully");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    
 	//migrateAdditionalFundRequestFromBeams
    //migrateAdditionalFundRequestFromBranch
	//migrateFundRequestDetailFromBeams
	//migrateFundRequestDetailFromBranch
	
	
	//migrateFundWithdrawalFromBeams
	//migrateFundWithdrawalFromBranch
	//migrateFundWithdrawalDetailFromBranch
	//migrateFundWithdrawalDetailFromBeams
	
    @PostMapping("/migrate-pfms-data")
    public ResponseEntity<String> migratePFMSData() {

        try {
        	//migrateNonPfmsExpenditureESIBILL1
            employeeProfileService.migrateFundWithdrawalDetailFromBranch();

            return ResponseEntity.ok(
                    "PFMS data migrated successfully.");

        } catch (Exception e) {

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Migration failed : "
                            + e.getMessage());
        }
    }
    
    @PostMapping("/upload-beams-pfmsEsiData")
    public ResponseEntity<String> uploadBeamsPfmsEsiData(@RequestParam("file") MultipartFile file) {

        try {
        	employeeProfileService.migrateBeamsExpRefunds(file);
            return ResponseEntity.ok("Migration Completed Successfully");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    
    @PostMapping("/upload-beams-pfmsGemsData")
    public ResponseEntity<String> uploadBeamsPfmsGemsData(@RequestParam("file") MultipartFile file) {

        try {
        	employeeProfileService.migratePfmsGemsData(file);
            return ResponseEntity.ok("Migration Completed Successfully");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    
    
    @PostMapping("/upload-beams-budget-additional")
    public ResponseEntity<String> uploadBeamsBudgetAdditional(@RequestParam("file") MultipartFile file) {

        try {
        	employeeProfileService.migrateBeamsBudgetAdditional(file);
            return ResponseEntity.ok("Migration Completed Successfully");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @PostMapping("/upload-branch-budget-additional")
    public ResponseEntity<String> uploadBranchBudgetAdditional(@RequestParam("file") MultipartFile file) {

        try {
        	employeeProfileService.migrateBranchBudgetAdditional(file);
            return ResponseEntity.ok("Migration Completed Successfully");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @PostMapping("/backfill")
    public ResponseEntity<Map<String, String>> backfill() {
    	employeeProfileService.migrateAllocationActivityLog();
        return ResponseEntity.ok(Map.of("status", "Activity log migration completed. See logs for details."));
    }
}
