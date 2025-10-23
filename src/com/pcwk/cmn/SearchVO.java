/**
 * 파일명: SearchVO.java
 * 설명: 목록 검색 VO
 * 작성자: user
 * 작성일: 2025-10-17
 * 버전 : 1.0
 */
package com.pcwk.cmn;

/**
 * 목록 검색용 VO
 */
public class SearchVO extends DTO {

	private String searchDiv;// 검색구분
	private String searchWord;// 검색어

	public SearchVO() {
		super();

	}

	public SearchVO(String searchDiv, String searchWord) {
		super();
		this.searchDiv = searchDiv;
		this.searchWord = searchWord;
	}

	/**
	 * @return the searchDiv
	 */
	public String getSearchDiv() {
		return searchDiv;
	}

	/**
	 * @param searchDiv the searchDiv to set
	 */
	public void setSearchDiv(String searchDiv) {
		this.searchDiv = searchDiv;
	}

	/**
	 * @return the searchWord
	 */
	public String getSearchWord() {
		return searchWord;
	}

	/**
	 * @param searchWord the searchWord to set
	 */
	public void setSearchWord(String searchWord) {
		this.searchWord = searchWord;
	}

	@Override
	public String toString() {
		return "SearchVO [searchDiv=" + searchDiv + ", searchWord=" + searchWord + ", toString()=" + super.toString()
				+ "]";
	}

	
	
}
