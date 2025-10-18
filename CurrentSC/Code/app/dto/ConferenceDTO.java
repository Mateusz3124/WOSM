package app.dto;
import java.util.Date;

/**
 * @author vizi
 * @version 1.0
 * @created 19-paü-2025 00:23:09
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
	 * @param conferenceID    redseeds_uid1174112097852282555--3222563392085181330-
	 * 5182439724374649065-188742596872893652redseeds_uid
	 */
	public void setConferenceID(Long conferenceID){
		this.conferenceID = conferenceID;
	
	}

	/**
	 * 
	 * @param conferencetime    redseeds_uid5799872493901670987-5996572766387036655--
	 * 5823416942013291678--8622573307111173805redseeds_uid
	 */
	public void setConferencetime(Date conferencetime){
		this.conferencetime = conferencetime;
	
	}

	/**
	 * 
	 * @param conferenecename    redseeds_uid-9107944321753941112--1883294738835371649-
	 * 3050107872539362229-3379158284899974394redseeds_uid
	 */
	public void setConferenecename(String conferenecename){
		this.conferenecename = conferenecename;
	
	}

}