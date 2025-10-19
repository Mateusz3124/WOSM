package app.presenter;

import java.util.List;
import app.dto.TalksListItemDTO;

/**
 * @author HomePC
 * @version 1.0
 * @created 19-paü-2025 02:00:58
 */
public class ViewListOfTalksForAConferencePresenter extends AbstractUseCasePresenter {

	private Long inputConferenceID = null;
	private Long invokeTalkID = null;
	private List<TalksListItemDTO> talksListDTO = null;
	private ShowTalksDetailsPresenter showTalksDetailsPresenter;
	private AddTalkPresenter addTalkPresenter;
	private EditTalkPresenter editTalkPresenter;

	public ViewListOfTalksForAConferencePresenter(){

	}

	public void finalize() throws Throwable {
		super.finalize();
	}

	public Long getInputConferenceID(){
		return this.inputConferenceID;
	}

	public Long getInvokeTalkID(){
		return this.invokeTalkID;
	}

	public List<TalksListItemDTO> getTalksListDTO(){
		return this.talksListDTO;
	}

	/**
	 * 
	 * @param invokingPresenter    redseeds_uid5348692276916030621--
	 * 8918643028992849381-9109198425665980595--745378949196317937redseeds_uid
	 */
	public void invoke(AbstractUseCasePresenter invokingPresenter){
		super.invoke(invokingPresenter);
		talkListButtonTriggered();
	}

	/**
	 * 
	 * @param resumeId    redseeds_uid-9011973918807796992--434967007691559991--
	 * 6243840969447283567--289459013179589368redseeds_uid
	 */
	public void invokeAddTalk(int resumeId){
		addTalkPresenter = (AddTalkPresenter) beanFactory.getBean("addTalkPresenter");
		addTalkPresenter.setInput();
		this.setResumeId(resumeId);
		addTalkPresenter.invoke(this);
	}

	public void invokeAddTalk(){
		invokeAddTalk(-1);
	}

	/**
	 * 
	 * @param resumeId    redseeds_uid-7906714669292023974--1724949299034651109-
	 * 7965619649070923743--3167628803670405378redseeds_uid
	 */
	public void invokeEditTalk(int resumeId){
		editTalkPresenter = (EditTalkPresenter) beanFactory.getBean("editTalkPresenter");
		editTalkPresenter.setInputTalkID(invokeTalkID);
		this.setResumeId(resumeId);
		editTalkPresenter.invoke(this);
	}

	public void invokeEditTalk(){
		invokeEditTalk(-1);
	}

	/**
	 * 
	 * @param resumeId    redseeds_uid3696010010612134398-2684427693138095071--
	 * 2647629583823306648--7530538279438823750redseeds_uid
	 */
	public void invokeShowTalksDetails(int resumeId){
		showTalksDetailsPresenter = (ShowTalksDetailsPresenter) beanFactory.getBean("showTalksDetailsPresenter");
		showTalksDetailsPresenter.setInputTalkID(invokeTalkID);
		this.setResumeId(resumeId);
		showTalksDetailsPresenter.invoke(this);
	}

	public void invokeShowTalksDetails(){
		invokeShowTalksDetails(-1);
	}

	/**
	 * 
	 * @param invocationResult    redseeds_uid8579900632759992654--511417542427357934--
	 * 5927499314897368488--8459469184971215358redseeds_uid
	 */
	public void resumeUseCase(int invocationResult){

	}

	/**
	 * 
	 * @param inputConferenceID    redseeds_uid6576196165655982370--
	 * 2820235290164948481-2098915389907179011--6842665860027314823redseeds_uid
	 */
	public void setInputConferenceID(Long inputConferenceID){
		this.inputConferenceID = inputConferenceID;
	}

	/**
	 * 
	 * @param invokeTalkID    redseeds_uid-5391317731760633148-8035486064026485343-
	 * 1190022551789282884-9058825694899453401redseeds_uid
	 */
	public void setInvokeTalkID(Long invokeTalkID){
		this.invokeTalkID = invokeTalkID;
	}

	/**
	 * 
	 * @param talksListDTO    redseeds_uid-6799527918378011441-3894481435308062486-
	 * 7947074516562776291-8413718720395849152redseeds_uid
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