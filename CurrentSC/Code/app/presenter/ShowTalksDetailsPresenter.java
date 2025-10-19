package app.presenter;

import app.dto.TalksDetailsDTO;

/**
 * @author HomePC
 * @version 1.0
 * @created 19-paü-2025 02:00:57
 */
public class ShowTalksDetailsPresenter extends AbstractUseCasePresenter {

	private Long inputTalkID = null;
	private TalksDetailsDTO talksDetailsDTO = null;

	public ShowTalksDetailsPresenter(){

	}

	public void finalize() throws Throwable {
		super.finalize();
	}

	public Long getInputTalkID(){
		return this.inputTalkID;
	}

	public TalksDetailsDTO getTalksDetailsDTO(){
		return this.talksDetailsDTO;
	}

	/**
	 * 
	 * @param invokingPresenter    redseeds_uid3966203715235293554--
	 * 6595648595429010731-7815590384426002571-917399722172881500redseeds_uid
	 */
	public void invoke(AbstractUseCasePresenter invokingPresenter){
		super.invoke(invokingPresenter);
		showTalksDetailsButtonTriggered();
	}

	/**
	 * 
	 * @param invocationResult    redseeds_uid7709591987602894193-602902885234867028--
	 * 6719068516061735029-557882405260369306redseeds_uid
	 */
	public void resumeUseCase(int invocationResult){

	}

	/**
	 * 
	 * @param inputTalkID    redseeds_uid87166359275960176--3173629837584665802--
	 * 8169930071355615457-287331704354733442redseeds_uid
	 */
	public void setInputTalkID(Long inputTalkID){
		this.inputTalkID = inputTalkID;
	}

	/**
	 * 
	 * @param talksDetailsDTO    redseeds_uid-5123158628526070467-6666588407426366584--
	 * 4243399828199524086-7895920684240973502redseeds_uid
	 */
	public void setTalksDetailsDTO(TalksDetailsDTO talksDetailsDTO){
		this.talksDetailsDTO = talksDetailsDTO;
	}

	public void showTalksDetailsButtonTriggered(){
		view.showTalkDetailsWindow(this);
		pageOpened();
		setUseCaseResult(1);
		finalizeUseCase();
	
	}

}