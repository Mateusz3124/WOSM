package app.presenter;

import app.dto.ConferenceDetailsDTO;

/**
 * @author HomePC
 * @version 1.0
 * @created 19-paü-2025 02:00:56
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
	 * @param invokingPresenter    redseeds_uid2083120997158548873-5848310527809931863-
	 * -1755617896505334980--2422631644755929705redseeds_uid
	 */
	public void invoke(AbstractUseCasePresenter invokingPresenter){
		super.invoke(invokingPresenter);
		addConferenceButtonTriggered();
	}

	/**
	 * 
	 * @param invocationResult    redseeds_uid-5035941095811975382--
	 * 3468010939647353601-2777390986657576004--3391183268723492570redseeds_uid
	 */
	public void resumeUseCase(int invocationResult){

	}

	/**
	 * 
	 * @param conferenceDetailsDTO    redseeds_uid8941381171668115383-
	 * 8746697375351261928--1452584394689859691--4249234961696314378redseeds_uid
	 */
	public void setConferenceDetailsDTO(ConferenceDetailsDTO conferenceDetailsDTO){
		this.conferenceDetailsDTO = conferenceDetailsDTO;
	}

}