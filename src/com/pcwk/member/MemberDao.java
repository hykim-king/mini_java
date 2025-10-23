/**
 * 파일명: MemberDao.java
 * 설명: 회원관리(CRUD)
 * 작성자: user
 * 작성일: 2025-10-17
 * 버전 : 1.0
 */
package com.pcwk.member;

import java.util.List;

import com.pcwk.cmn.DTO;
import com.pcwk.cmn.SearchVO;
import com.pcwk.cmn.WorkDiv;

/**
 * 회원관리
 */
public class MemberDao implements WorkDiv {

	//생성자
	//등록
	//수정
	//삭제
	//단건조회
	//목록조회
	
	public MemberDao() {
		super();
	
	}
	
	/**
	 * 저장
	 * @param param
	 * @return 실패:0/성공:1
	 */
	@Override
	public int doSave(DTO param) {
		int flag = 0;
		
		return flag;
	}
	
	/**
	 * 수정 
	 * @param param
	 * @return 실패:0/성공:1
	 */
	@Override
	public int doUpdate(DTO param) {
		int flag = 0;
		
		return flag;
	}	
	
	/**
	 * 삭제
	 * @param param
	 * @return 실패:0/성공:1
	 */
	@Override
	public int doDelete(DTO param) {
		int flag = 0;
		
		return flag;
	}	

	/**
	 * 단건조회
	 * @param param
	 * @return 실패:null/성공: DTO
	 */
	@Override
	public DTO doSelectOne(DTO param) {
		DTO  outVO=null ;
		
		return outVO;
	}	
	
	/**
	 * 목록조회
	 * @param search
	 * @return
	 */
	@Override
	public List<DTO> doRetrieve(SearchVO search){
		
		return null;
	}
	
	
	
}
