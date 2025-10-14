package app.view;

import app.presenter.MainPresenter;
import app.presenter.AddConferencePresenter;
import app.presenter.ViewConferenceListPresenter;
import app.presenter.ViewListOfTalksForAConferencePresenter;

/**
 * @author HomePC
 * @version 1.0
 * @created 14-paü-2025 21:35:40
 */
public interface IView {

	public void closeCurrentPage();

	/**
	 * 
	 * @param mainPresenter    redseeds_uid-8502393345281912039--1570248986521277264-
	 * 2079419232078203819-6357040737328734190redseeds_uid
	 */
	public void setMainPresenter(MainPresenter mainPresenter);

	/**
	 * 
	 * @param presenter    redseeds_uid-7387879062662153149-7227380347306839675-
	 * 1912039871111529984-199219016520042235redseeds_uid
	 */
	public void showAddConferenceWindow(AddConferencePresenter presenter);

	/**
	 * 
	 * @param presenter    redseeds_uid-819228483447642315-3410917526660598563-
	 * 5087719655377057307--3543812727033552155redseeds_uid
	 */
	public void showAddConfirmationMessage(void presenter);

	/**
	 * 
	 * @param presenter    redseeds_uid-8664940929081006691-2544679463081667460-
	 * 4171188563276630898-2253073294818696373redseeds_uid
	 */
	public void showConferenceListWindow(ViewConferenceListPresenter presenter);

	/**
	 * 
	 * @param presenter    redseeds_uid-1106171369872784005--2072728866962655472--
	 * 3015143991442894506-5548784533160664939redseeds_uid
	 */
	public void showInproperInputMessage(void presenter);

	public void showMainPage();

	/**
	 * 
	 * @param presenter    redseeds_uid-3516624703918018950-1308694910525443402-
	 * 5938610345804974833--1562764361098847851redseeds_uid
	 */
	public void showTalksListWindow(ViewListOfTalksForAConferencePresenter presenter);

}