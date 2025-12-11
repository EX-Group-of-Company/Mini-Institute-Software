package com.magneq_soft.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class FrasherForm {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userId;
    private String slipNo;
    private String fullName;
    private String fatherName;
    private String age;
    private String phoneNo;
    private String email;
    private String qualification;
    private String pgYop;
    private String pgPercent;
    private String degreeYop;
    private String degreePercent;
    private String interYop;
    private String interPercent;
    private String sscYop;
    private String sscPercent;
    private String collegeName;
    private String referredBy;
	@Override
	public String toString() {
		return "FrasherForm [id=" + id + ", userId=" + userId + ", slipNo=" + slipNo + ", fullName=" + fullName
				+ ", fatherName=" + fatherName + ", age=" + age + ", phoneNo=" + phoneNo + ", email=" + email
				+ ", qualification=" + qualification + ", pgYop=" + pgYop + ", pgPercent=" + pgPercent + ", degreeYop="
				+ degreeYop + ", degreePercent=" + degreePercent + ", interYop=" + interYop + ", interPercent="
				+ interPercent + ", sscYop=" + sscYop + ", sscPercent=" + sscPercent + ", collegeName=" + collegeName
				+ ", referredBy=" + referredBy + ", getId()=" + getId() + ", getUserId()=" + getUserId()
				+ ", getSlipNo()=" + getSlipNo() + ", getFullName()=" + getFullName() + ", getFatherName()="
				+ getFatherName() + ", getAge()=" + getAge() + ", getPhoneNo()=" + getPhoneNo() + ", getEmail()="
				+ getEmail() + ", getQualification()=" + getQualification() + ", getPgYop()=" + getPgYop()
				+ ", getPgPercent()=" + getPgPercent() + ", getDegreeYop()=" + getDegreeYop() + ", getDegreePercent()="
				+ getDegreePercent() + ", getInterYop()=" + getInterYop() + ", getInterPercent()=" + getInterPercent()
				+ ", getSscYop()=" + getSscYop() + ", getSscPercent()=" + getSscPercent() + ", getCollegeName()="
				+ getCollegeName() + ", getReferredBy()=" + getReferredBy() + ", hashCode()=" + hashCode()
				+ ", getClass()=" + getClass() + ", toString()=" + super.toString() + "]";
	}
    
    
}
