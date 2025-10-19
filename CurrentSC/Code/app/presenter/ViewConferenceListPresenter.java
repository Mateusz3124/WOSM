package app.presenter;

import java.util.List;
import app.dto.ConferenceListItemDTO;

/**
 * @author HomePC
 * @version 1.0
 * @created 19-paü-2025 02:00:58
 */
public class ViewConferenceListPresenter extends AbstractUseCasePresenter {

	private List<ConferenceListItemDTO> conferenceListDTO = null;
	private Long invokeConferenceID = null;
	private ViewListOfTalksForAConferencePresenter viewListOfTalksForAConferencePresenter;

	public ViewConferenceListPresenter(){

	}

	public void finalize() throws Throwable {
		super.finalize();
	}

	public void conferenceListButtonTriggered(){
		conferenceListDTO = service.readConferenceList();
		view.showConferenceListWindow(this);
		pageOpened();
		setUseCaseResult(1);
		finalizeUseCase();
	
	}

	public List<ConferenceListItemDTO> getConferenceListDTO(){
		return this.conferenceListDTO;
	}

	public Long getInvokeConferenceID(){
		return this.invokeConferenceID;
	}

	/**
	 * 
	 * @param invokingPresenter    redseeds_uid-970850389501308775-9165962199735415786-
	 * -2054349600055032208--7008596281394040696redseeds_uid
	 */
	public void invoke(AbstractUseCasePresenter invokingPresenter){
		super.invoke(invokingPresenter);
		conferenceListButtonTriggered();
	}

	/**
	 * 
	 * @param resumeId    redseeds_uid-1966573992385122705-6989284375383065469-
	 * 8196397363567693997-8503298428501818609redseeds_uid
	 */
	public void invokeViewListOfTalksForAConference(int resumeId){
		viewListOfTalksForAConferencePresenter = (ViewListOfTalksForAConferencePresenter) beanFactory.getBean("viewListOfTalksForAConferencePresenter");
		viewListOfTalksForAConferencePresenter.setInputConferenceID(invokeConferenceID);
		this.setResumeId(resumeId);
		viewListOfTalksForAConferencePresenter.invoke(this);
	}

	public void invokeViewListOfTalksForAConference(){
		invokeViewListOfTalksForAConference(-1);
	}

	/**
	 * 
	 * @param invocationResult    redseeds_uid3065027586287527529--9100026141013578224-
	 * -8620821170982986824-846344855843892033redseeds_uid
	 */
	public void resumeUseCase(int invocationResult){

	}

	/**
	 * 
	 * @param conferenceListDTO    redseeds_uid-6299018142849512305--
	 * 7162759266638728523-7399395876674483768--5941360367192841021redseeds_uid
	 */
	public void setConferenceListDTO(List<ConferenceListItemDTO> conferenceListDTO){
		this.conferenceListDTO = conferenceListDTO;
	}

	/**
	 * 
	 * @param invokeConferenceID    redseeds_uid1533690343842596154--
	 * 4652013958572386706-3244712364547582908-5540421994757058905redseeds_uid
	 */
	public void setInvokeConferenceID(Long invokeConferenceID){
		this.invokeConferenceID = invokeConferenceID;
	}

}