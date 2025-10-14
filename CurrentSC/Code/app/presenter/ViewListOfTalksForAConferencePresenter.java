package app.presenter;

import java.util.List;
import app.dto.TalksListItemDTO;

/**
 * @author HomePC
 * @version 1.0
 * @created 14-paü-2025 21:35:41
 */
public class ViewListOfTalksForAConferencePresenter extends AbstractUseCasePresenter {

	private Long inputConferenceID = null;
	private List<TalksListItemDTO> talksListDTO = null;

	public ViewListOfTalksForAConferencePresenter(){

	}

	public void finalize() throws Throwable {
		super.finalize();
	}

	public Long getInputConferenceID(){
		return this.inputConferenceID;
	}

	public List<TalksListItemDTO> getTalksListDTO(){
		return this.talksListDTO;
	}

	/**
	 * 
	 * @param invokingPresenter    redseeds_uid1812085291593787057-7938389724490458387-
	 * 4236468712832273418--6453003398175207544redseeds_uid
	 */
	public void invoke(AbstractUseCasePresenter invokingPresenter){
		super.invoke(invokingPresenter);
		talkListButtonTriggered();
	}

	/**
	 * 
	 * @param invocationResult    redseeds_uid5206968660112814062--1891082477352742497-
	 * 177470015361982942--413774416474320745redseeds_uid
	 */
	public void resumeUseCase(int invocationResult){

	}

	/**
	 * 
	 * @param inputConferenceID    redseeds_uid2479836495950352952--
	 * 7300496660740084406--8150768576620039272--557158564052514154redseeds_uid
	 */
	public void setInputConferenceID(Long inputConferenceID){
		this.inputConferenceID = inputConferenceID;
	}

	/**
	 * 
	 * @param talksListDTO    redseeds_uid4304139236289302990--2344458448327248054-
	 * 7374005100817080068--7649619658966783099redseeds_uid
	 */
	public void setTalksListDTO(List<TalksListItemDTO> talksListDTO){
		this.talksListDTO = talksListDTO;
	}

	public void talkListButtonTriggered(){
		talksListDTO = service.readTalksList();
		view.showTalksListWindow(this);
		pageOpened();
		setUseCaseResult(1);
		finalizeUseCase();
	
	}

}