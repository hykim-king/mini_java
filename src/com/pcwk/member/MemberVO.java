/**
 * 파일명: MemberVO.java
 * 설명: 회원정보 VO
 * 작성자: user
 * 작성일: 2025-10-17
 * 버전 : 1.0
 */
package com.pcwk.member;

import com.pcwk.cmn.DTO;

/**
 * 회원정보 Value Object
 */
public class MemberVO extends DTO {
	
	private String memberId;// 회원ID
	private String name;// 이름
	private String password;// 비밀번호
	private String email;// 이메일
	private String regDt;// 가입일
	private String role;// 권한

	
	//생성자
	public MemberVO() {
		super();

	}

	//인자있는 생성자
	public MemberVO(String memberId, String name, String password, String email, String regDt, String role) {
		super();
		this.memberId = memberId;
		this.name = name;
		this.password = password;
		this.email = email;
		this.regDt = regDt;
		this.role = role;
	}

	//setter/getter
	/**
	 * @return the memberId
	 */
	public String getMemberId() {
		return memberId;
	}

	/**
	 * @param memberId the memberId to set
	 */
	public void setMemberId(String memberId) {
		this.memberId = memberId;
	}

	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * @param name the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * @return the password
	 */
	public String getPassword() {
		return password;
	}

	/**
	 * @param password the password to set
	 */
	public void setPassword(String password) {
		this.password = password;
	}

	/**
	 * @return the email
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * @param email the email to set
	 */
	public void setEmail(String email) {
		this.email = email;
	}

	/**
	 * @return the regDt
	 */
	public String getRegDt() {
		return regDt;
	}

	/**
	 * @param regDt the regDt to set
	 */
	public void setRegDt(String regDt) {
		this.regDt = regDt;
	}

	/**
	 * @return the role
	 */
	public String getRole() {
		return role;
	}

	/**
	 * @param role the role to set
	 */
	public void setRole(String role) {
		this.role = role;
	}
	//toString : super.toString() 
	@Override
	public String toString() {
		return "MemberVO [memberId=" + memberId + ", name=" + name + ", password=" + password + ", email=" + email
				+ ", regDt=" + regDt + ", role=" + role + ", toString()=" + super.toString() + "]";
	}
	

	
    
	
}
