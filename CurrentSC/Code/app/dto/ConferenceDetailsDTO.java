package app.dto;

import java.util.Date;

/**
 * @author HomePC
 * @version 1.0
 * @created 19-paü-2025 02:00:56
 */
public class ConferenceDetailsDTO {

	private Long conferenceID = null;
	private Date conferencetime = null;
	private String conferenecename = null;



	public void finalize() throws Throwable {

	}

	public ConferenceDetailsDTO(){

	}

	public Long getConferenceID(){
		return conferenceID;
	
	}

	public Date getConferencetime(){
		return conferencetime;
	
	}

	public String getConferenecename(){
		return conferenecename;
	
	}

	/**
	 * 
	 * @param conferenceID    redseeds_uid-2224904757287882880-4306643540424310054-
	 * 9108735180520875262--6439125450311778138redseeds_uid
	 */
	public void setConferenceID(Long conferenceID){
		this.conferenceID = conferenceID;
	
	}

	/**
	 * 
	 * @param conferencetime    redseeds_uid-8947112005924549329-1369022068844539340-
	 * 1459767564285068833-613295055333378632redseeds_uid
	 */
	public void setConferencetime(Date conferencetime){
		this.conferencetime = conferencetime;
	
	}

	/**
	 * 
	 * @param conferenecename    redseeds_uid-5760232499339556589-6632919492292310922-
	 * 6896501309678721157-2545562033661563143redseeds_uid
	 */
	public void setConferenecename(String conferenecename){
		this.conferenecename = conferenecename;
	
	}

}