package app.dto;

import java.util.Date;

/**
 * @author HomePC
 * @version 1.0
 * @created 14-paü-2025 21:35:40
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
	 * @param conferenceID    redseeds_uid-6141821967360087873--29386883990226643--
	 * 8436342827467291333--2562330608755093544redseeds_uid
	 */
	public void setConferenceID(Long conferenceID){
		this.conferenceID = conferenceID;
	
	}

	/**
	 * 
	 * @param conferencetime    redseeds_uid-59352874310724064-3679301681340081475-
	 * 938461279723318794-8248630875735063139redseeds_uid
	 */
	public void setConferencetime(Date conferencetime){
		this.conferencetime = conferencetime;
	
	}

	/**
	 * 
	 * @param conferenecename    redseeds_uid7170279808328446399-9061251228846971665--
	 * 1872153252303036069--8585201712359465689redseeds_uid
	 */
	public void setConferenecename(String conferenecename){
		this.conferenecename = conferenecename;
	
	}

}