package com.cag.datasave.model.bio;

import java.util.List;


public class ZoopWebhookResponse {

    private String request_id;
    private boolean success;
    private String response_code;
    private String response_message;
    private Metadata metadata;
    private List<ResultItem> result;
    
    public String getRequest_id() {
		return request_id;
	}


	public void setRequest_id(String request_id) {
		this.request_id = request_id;
	}


	public boolean isSuccess() {
		return success;
	}


	public void setSuccess(boolean success) {
		this.success = success;
	}


	public String getResponse_code() {
		return response_code;
	}


	public void setResponse_code(String response_code) {
		this.response_code = response_code;
	}


	public String getResponse_message() {
		return response_message;
	}


	public void setResponse_message(String response_message) {
		this.response_message = response_message;
	}


	public Metadata getMetadata() {
		return metadata;
	}


	public void setMetadata(Metadata metadata) {
		this.metadata = metadata;
	}


	public List<ResultItem> getResult() {
		return result;
	}


	public void setResult(List<ResultItem> result) {
		this.result = result;
	}


	public static class Metadata {
        private String billable;

		public String getBillable() {
			return billable;
		}

		public void setBillable(String billable) {
			this.billable = billable;
		}
        
    }

    
    public static class ResultItem {
        private Issued issued;
        private String doctype;
        private String status;
        private String fetched_at;
        private String data_xml;
        private String data_pdf;
        private String data_json;
		public Issued getIssued() {
			return issued;
		}
		public void setIssued(Issued issued) {
			this.issued = issued;
		}
		public String getDoctype() {
			return doctype;
		}
		public void setDoctype(String doctype) {
			this.doctype = doctype;
		}
		public String getStatus() {
			return status;
		}
		public void setStatus(String status) {
			this.status = status;
		}
		public String getFetched_at() {
			return fetched_at;
		}
		public void setFetched_at(String fetched_at) {
			this.fetched_at = fetched_at;
		}
		public String getData_xml() {
			return data_xml;
		}
		public void setData_xml(String data_xml) {
			this.data_xml = data_xml;
		}
		public String getData_pdf() {
			return data_pdf;
		}
		public void setData_pdf(String data_pdf) {
			this.data_pdf = data_pdf;
		}
		public String getData_json() {
			return data_json;
		}
		public void setData_json(String data_json) {
			this.data_json = data_json;
		}
        
    }

    
    public static class Issued {
        private String name;
        private String type;
        private String date;
        private List<String> mime;
        private String uri;
        private String doctype;
        private String description;
        private String issuerid;
        private String issuer;
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getType() {
			return type;
		}
		public void setType(String type) {
			this.type = type;
		}
		public String getDate() {
			return date;
		}
		public void setDate(String date) {
			this.date = date;
		}
		public List<String> getMime() {
			return mime;
		}
		public void setMime(List<String> mime) {
			this.mime = mime;
		}
		public String getUri() {
			return uri;
		}
		public void setUri(String uri) {
			this.uri = uri;
		}
		public String getDoctype() {
			return doctype;
		}
		public void setDoctype(String doctype) {
			this.doctype = doctype;
		}
		public String getDescription() {
			return description;
		}
		public void setDescription(String description) {
			this.description = description;
		}
		public String getIssuerid() {
			return issuerid;
		}
		public void setIssuerid(String issuerid) {
			this.issuerid = issuerid;
		}
		public String getIssuer() {
			return issuer;
		}
		public void setIssuer(String issuer) {
			this.issuer = issuer;
		}
        
    }
}
