package app.view;

import app.presenter.MainPresenter;
import app.presenter.AddConferencePresenter;
import app.presenter.ViewConferenceListPresenter;
import app.presenter.EditTalkPresenter;
import app.presenter.AddTalkPresenter;
import app.presenter.ShowTalksDetailsPresenter;
import app.presenter.ViewListOfTalksForAConferencePresenter;

/**
 * @author HomePC
 * @version 1.0
 * @created 19-paü-2025 02:00:57
 */
public interface IView {

	public void closeCurrentPage();

	/**
	 * 
	 * @param mainPresenter    redseeds_uid-6793793808950445326-8890394078750221527--
	 * 2388488636031426505-8546470691037954878redseeds_uid
	 */
	public void setMainPresenter(MainPresenter mainPresenter);

	/**
	 * 
	 * @param presenter    redseeds_uid-5471078230462660791--958393703037557077-
	 * 2841773499501799623--2197100518404863524redseeds_uid
	 */
	public void showAddConferenceWindow(AddConferencePresenter presenter);

	/**
	 * 
	 * @param presenter    redseeds_uid-2764515922805849244--856721398353539984-
	 * 5982315800276722670--8759291843361320048redseeds_uid
	 */
	public void showAddConfirmationMessage(void presenter);

	/**
	 * 
	 * @param presenter    redseeds_uid1131555561775827085-5741428418248029688-
	 * 4666678227246881855-3905074019897192786redseeds_uid
	 */
	public void showConferenceListWindow(ViewConferenceListPresenter presenter);

	/**
	 * 
	 * @param presenter    redseeds_uid-8315759995326134915--3041803242699953574-
	 * 7295644773974577027--4340676544963317542redseeds_uid
	 */
	public void showEditFailedMessage(EditTalkPresenter presenter);

	/**
	 * 
	 * @param presenter    redseeds_uid8889977315149274957--8521926298161472723-
	 * 1360221350221229625-3261716406057227435redseeds_uid
	 */
	public void showEditSuccessfulMessage(EditTalkPresenter presenter);

	/**
	 * 
	 * @param presenter    redseeds_uid5077469780047581891--7559123873929821572-
	 * 8484678038898049333--1516586425493462826redseeds_uid
	 */
	public void showInproperInputMessage(void presenter);

	public void showMainPage();

	/**
	 * 
	 * @param presenter    redseeds_uid4602166713524779834-7822680524377514522-
	 * 5927334934245831553--6991563400008175970redseeds_uid
	 */
	public void showTalkAdditionConfirmationMessage(AddTalkPresenter presenter);

	/**
	 * 
	 * @param presenter    redseeds_uid-4089705502342086665--9048809336767220571--
	 * 4228713667938120919-1064325888271057260redseeds_uid
	 */
	public void showTalkDetailsWindow(ShowTalksDetailsPresenter presenter);

	/**
	 * 
	 * @param presenter    redseeds_uid1188627123878632960-6982904188949192098--
	 * 7702997766529447660-8157001257984625942redseeds_uid
	 */
	public void showTalksCreationFormWindow(AddTalkPresenter presenter);

	/**
	 * 
	 * @param presenter    redseeds_uid-8658515520093470383--2325654778454975110-
	 * 3569815657852436300--1035825574718315030redseeds_uid
	 */
	public void showTalksEditFormWindow(EditTalkPresenter presenter);

	/**
	 * 
	 * @param presenter    redseeds_uid6482755574022766529--7995224429351664326-
	 * 237159950529309560--41746796111071686redseeds_uid
	 */
	public void showTalksListWindow(ViewListOfTalksForAConferencePresenter presenter);

	/**
	 * 
	 * @param presenter    redseeds_uid-7539800631106333226-2602601545361270261--
	 * 2155870324860742414-2533751807980556425redseeds_uid
	 */
	public void showValidationErrorMessage(AddTalkPresenter presenter);

}