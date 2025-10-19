package app.presenter;

import app.dto.TheTalksDataDTO;

/**
 * @author HomePC
 * @version 1.0
 * @created 19-paü-2025 02:00:56
 */
public class EditTalkPresenter extends AbstractUseCasePresenter {

	private Long inputTalkID = null;
	private TheTalksDataDTO theTalksDataDTO = null;

	public EditTalkPresenter(){

	}

	public void finalize() throws Throwable {
		super.finalize();
	}

	public void editButtonTriggered(){
		int result6;
		result6 = service.validateTheTalksData(theTalksDataDTO);
		view.showEditSuccessfulMessage(this);
		view.showEditFailedMessage(this);
	
	}

	public void editFailedMessageOKTriggered(){

	}

	public void editSuccessfulMessageOKTriggered(){
		setUseCaseResult(1);
		finalizeUseCase();
	
	}

	public void editTalkButtonTriggered(){
		view.showTalksEditFormWindow(this);
		pageOpened();
	
	}

	public Long getInputTalkID(){
		return this.inputTalkID;
	}

	public TheTalksDataDTO getTheTalksDataDTO(){
		return this.theTalksDataDTO;
	}

	/**
	 * 
	 * @param invokingPresenter    redseeds_uid-5272242757391929540--
	 * 3662239923604075011-8703043881683647397--1547919368475257038redseeds_uid
	 */
	public void invoke(AbstractUseCasePresenter invokingPresenter){
		super.invoke(invokingPresenter);
		editTalkButtonTriggered();
	}

	/**
	 * 
	 * @param invocationResult    redseeds_uid-6823209170660543762--
	 * 8983358036260508392-8474003342102880304--3323781457735232829redseeds_uid
	 */
	public void resumeUseCase(int invocationResult){

	}

	/**
	 * 
	 * @param inputTalkID    redseeds_uid4778417505896895328-6941207930125758852--
	 * 7821813857472556301-18326005057166198redseeds_uid
	 */
	public void setInputTalkID(Long inputTalkID){
		this.inputTalkID = inputTalkID;
	}

	/**
	 * 
	 * @param theTalksDataDTO    redseeds_uid-2716288073692501267--4529294406482225615-
	 * 736262357364673070--8783997207825210441redseeds_uid
	 */
	public void setTheTalksDataDTO(TheTalksDataDTO theTalksDataDTO){
		this.theTalksDataDTO = theTalksDataDTO;
	}

}