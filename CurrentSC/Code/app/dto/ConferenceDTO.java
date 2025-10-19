package app.dto;

import java.util.Date;

/**
 * @author HomePC
 * @version 1.0
 * @created 19-paü-2025 02:00:56
 */
public class ConferenceDTO {

	private Long conferenceID = null;
	private Date conferencetime = null;
	private String conferenecename = null;



	public void finalize() throws Throwable {

	}

	public ConferenceDTO(){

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
	 * @param conferenceID    redseeds_uid3938501055565570730--6604810829227494839--
	 * 5416026292796682085-816661890036994713redseeds_uid
	 */
	public void setConferenceID(Long conferenceID){
		this.conferenceID = conferenceID;
	
	}

	/**
	 * 
	 * @param conferencetime    redseeds_uid1713706085256253559--1979852179186771257-
	 * 4218418911650964359--9156077963888792439redseeds_uid
	 */
	public void setConferencetime(Date conferencetime){
		this.conferencetime = conferencetime;
	
	}

	/**
	 * 
	 * @param conferenecename    redseeds_uid-5017665880753609346--7060305508260779217-
	 * 1329696798940690728--65383396447657328redseeds_uid
	 */
	public void setConferenecename(String conferenecename){
		this.conferenecename = conferenecename;
	
	}

}