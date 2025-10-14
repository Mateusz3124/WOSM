package app.dto;

import java.util.Date;

/**
 * @author HomePC
 * @version 1.0
 * @created 14-paü-2025 21:35:40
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
	 * @param conferenceID    redseeds_uid-7864499213329447878-1754335357789243691-
	 * 2518971303303045086-4632536376574116555redseeds_uid
	 */
	public void setConferenceID(Long conferenceID){
		this.conferenceID = conferenceID;
	
	}

	/**
	 * 
	 * @param conferencetime    redseeds_uid1928603194367056732--6766649196952204942-
	 * 8477518236510636295--6347494457958932065redseeds_uid
	 */
	public void setConferencetime(Date conferencetime){
		this.conferencetime = conferencetime;
	
	}

	/**
	 * 
	 * @param conferenecename    redseeds_uid2001273322346119085--6154480861283740977-
	 * 1175700505630942711-1860252525867172956redseeds_uid
	 */
	public void setConferenecename(String conferenecename){
		this.conferenecename = conferenecename;
	
	}

}