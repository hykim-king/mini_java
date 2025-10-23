package com.pcwk.cmn;

import java.util.List;

public interface WorkDiv {

	/**
	 * 저장
	 * @param param
	 * @return 실패:0/성공:1
	 */
	int doSave(DTO param);

	/**
	 * 수정 
	 * @param param
	 * @return 실패:0/성공:1
	 */
	int doUpdate(DTO param);

	/**
	 * 삭제
	 * @param param
	 * @return 실패:0/성공:1
	 */
	int doDelete(DTO param);

	/**
	 * 단건조회
	 * @param param
	 * @return 실패:null/성공: DTO
	 */
	DTO doSelectOne(DTO param);

	/**
	 * 목록조회
	 * @param search
	 * @return
	 */
	List<DTO> doRetrieve(SearchVO search);

}