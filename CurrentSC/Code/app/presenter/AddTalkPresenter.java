package app.presenter;

import app.dto.TheTalksDataDTO;

/**
 * @author HomePC
 * @version 1.0
 * @created 19-paü-2025 02:00:56
 */
public class AddTalkPresenter extends AbstractUseCasePresenter {

	private TheTalksDataDTO theTalksDataDTO = null;

	public AddTalkPresenter(){

	}

	public void finalize() throws Throwable {
		super.finalize();
	}

	public void addTalkButtonTriggered(){
		view.showTalksCreationFormWindow(this);
		pageOpened();
	
	}

	public void confirmAddTalkButtonTriggered(){
		int result5;
		result5 = service.validateTheTalksData(theTalksDataDTO);
		view.showTalkAdditionConfirmationMessage(this);
		view.showValidationErrorMessage(this);
	
	}

	public TheTalksDataDTO getTheTalksDataDTO(){
		return this.theTalksDataDTO;
	}

	/**
	 * 
	 * @param invokingPresenter    redseeds_uid1338064462966571675--
	 * 3466299346871813216--1585212113622804046--5934703149207490871redseeds_uid
	 */
	public void invoke(AbstractUseCasePresenter invokingPresenter){
		super.invoke(invokingPresenter);
		addTalkButtonTriggered();
	}

	/**
	 * 
	 * @param invocationResult    redseeds_uid-711188951635299630--6979351179540056571-
	 * 6760867160024874382--4936303071321469642redseeds_uid
	 */
	public void resumeUseCase(int invocationResult){

	}

	/**
	 * 
	 * @param theTalksDataDTO    redseeds_uid4421697849350886155--6805634430316238787--
	 * 152714253594517744--715042416930889242redseeds_uid
	 */
	public void setTheTalksDataDTO(TheTalksDataDTO theTalksDataDTO){
		this.theTalksDataDTO = theTalksDataDTO;
	}

	public void talkAdditionConfirmationMessageOKTriggered(){
		setUseCaseResult(1);
		finalizeUseCase();
	
	}

	public void validationErrorMessageOKTriggered(){

	}

}