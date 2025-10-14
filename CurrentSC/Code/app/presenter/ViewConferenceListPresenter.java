package app.presenter;

import java.util.List;
import app.dto.ConferenceListItemDTO;

/**
 * @author HomePC
 * @version 1.0
 * @created 14-paü-2025 21:35:41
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
	 * @param invokingPresenter    redseeds_uid-6387985411850177266-
	 * 5820095400137757854-6537731613583340278--9048645351119371746redseeds_uid
	 */
	public void invoke(AbstractUseCasePresenter invokingPresenter){
		super.invoke(invokingPresenter);
		conferenceListButtonTriggered();
	}

	/**
	 * 
	 * @param resumeId    redseeds_uid5448934333773016288--5732874456865230641--
	 * 2408709035184427046-7788767877280296919redseeds_uid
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
	 * @param invocationResult    redseeds_uid4071718853973379419-1323408508881777762-
	 * 4270239279939064321-6947182345399485170redseeds_uid
	 */
	public void resumeUseCase(int invocationResult){

	}

	/**
	 * 
	 * @param conferenceListDTO    redseeds_uid5227602828943494052-4473895308232300889-
	 * 2457263549727353469-6233246621027014678redseeds_uid
	 */
	public void setConferenceListDTO(List<ConferenceListItemDTO> conferenceListDTO){
		this.conferenceListDTO = conferenceListDTO;
	}

	/**
	 * 
	 * @param invokeConferenceID    redseeds_uid-5825685833106341153-
	 * 7013420270446409738--3941116205033229839-6076935680782498909redseeds_uid
	 */
	public void setInvokeConferenceID(Long invokeConferenceID){
		this.invokeConferenceID = invokeConferenceID;
	}

}