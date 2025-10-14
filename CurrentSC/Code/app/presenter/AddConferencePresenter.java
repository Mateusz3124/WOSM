package app.presenter;

import app.dto.ConferenceDetailsDTO;

/**
 * @author HomePC
 * @version 1.0
 * @created 14-paü-2025 21:35:40
 */
public class AddConferencePresenter extends AbstractUseCasePresenter {

	private ConferenceDetailsDTO conferenceDetailsDTO = null;

	public AddConferencePresenter(){

	}

	public void finalize() throws Throwable {
		super.finalize();
	}

	public void addButtonTriggered(){

	}

	public void addConferenceButtonTriggered(){
		view.showAddConferenceWindow(this);
		pageOpened();
	
	}

	public ConferenceDetailsDTO getConferenceDetailsDTO(){
		return this.conferenceDetailsDTO;
	}

	/**
	 * 
	 * @param invokingPresenter    redseeds_uid-3640823790593198577-
	 * 4065210566713014720--3881803138839001920-758883809777220943redseeds_uid
	 */
	public void invoke(AbstractUseCasePresenter invokingPresenter){
		super.invoke(invokingPresenter);
		addConferenceButtonTriggered();
	}

	/**
	 * 
	 * @param invocationResult    redseeds_uid7515254477953269653-1572463716129581053--
	 * 4496838953337841811--3421753301882228350redseeds_uid
	 */
	public void resumeUseCase(int invocationResult){

	}

	/**
	 * 
	 * @param conferenceDetailsDTO    redseeds_uid2466861309808466536--
	 * 7203806535544983600-5342700470024232999--8110174545761266743redseeds_uid
	 */
	public void setConferenceDetailsDTO(ConferenceDetailsDTO conferenceDetailsDTO){
		this.conferenceDetailsDTO = conferenceDetailsDTO;
	}

}