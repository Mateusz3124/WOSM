package app.dto;

import java.util.Date;

/**
 * @author HomePC
 * @version 1.0
 * @created 19-paü-2025 02:00:56
 */
public class ConferenceListItemDTO {

	private Long conferenceID = null;
	private Date conferencetime = null;
	private String conferenecename = null;



	public void finalize() throws Throwable {

	}

	public ConferenceListItemDTO(){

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
	 * @param conferenceID    redseeds_uid-4254237204460373680-2228722024545860618-
	 * 4279760937104176153--1940243264027404912redseeds_uid
	 */
	public void setConferenceID(Long conferenceID){
		this.conferenceID = conferenceID;
	
	}

	/**
	 * 
	 * @param conferencetime    redseeds_uid6021120781208397940--8554574700066116395-
	 * 5929335435452600851--3830136002050939118redseeds_uid
	 */
	public void setConferencetime(Date conferencetime){
		this.conferencetime = conferencetime;
	
	}

	/**
	 * 
	 * @param conferenecename    redseeds_uid-7946331213353554654--5037577150122232057-
	 * -7764928587255414928-6334113583488726378redseeds_uid
	 */
	public void setConferenecename(String conferenecename){
		this.conferenecename = conferenecename;
	
	}

}