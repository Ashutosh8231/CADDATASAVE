package com.cag.datasave.model.bio;

import jakarta.persistence.*;

@Entity
@Table(name="AUGTX_WFOSECURITY_28_07_2026",schema="AUGMENT_DATA")
public class AugtxWfoSecurity {
    @Id
    @Column(name = "WFOID")
    private String wfoId;

    @Column(name = "OUID")
    private String ouId;

    @Column(name = "USERID")
    private String userId;

	public String getWfoId() {
		return wfoId;
	}

	public void setWfoId(String wfoId) {
		this.wfoId = wfoId;
	}

	public String getOuId() {
		return ouId;
	}

	public void setOuId(String ouId) {
		this.ouId = ouId;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}
    
    
}
