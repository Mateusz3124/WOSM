package app.view;

import nextapp.echo.app.ContentPane;
import app.presenter.MainPresenter;
import java.util.Stack;
import java.util.ResourceBundle;
import nextapp.echo.app.Window;
import app.presenter.AddConferencePresenter;
import app.presenter.ViewConferenceListPresenter;
import app.presenter.EditTalkPresenter;
import app.presenter.AddTalkPresenter;
import app.presenter.ShowTalksDetailsPresenter;
import app.presenter.ViewListOfTalksForAConferencePresenter;
import nextapp.echo.app.ApplicationInstance;
import nextapp.echo.app.StyleSheet;
import nextapp.echo.app.serial.StyleSheetLoader;
import nextapp.echo.app.serial.SerialException;
import app.view.messages.AddConfirmationMessage;
import app.view.messages.InproperInputMessage;
import app.view.screens.AddConferenceWindow;
import app.view.screens.ConferenceListWindow;
import app.view.screens.TalksListWindow;
import app.view.screens.TalkDetailsWindow;
import app.view.screens.TalksCreationFormWindow;
import app.view.messages.TalkAdditionConfirmationMessage;
import app.view.messages.ValidationErrorMessage;
import app.view.screens.TalksEditFormWindow;
import app.view.messages.EditFailedMessage;
import app.view.messages.EditSuccessfulMessage;

/**
 * @author HomePC
 * @version 1.0
 * @created 19-paü-2025 02:00:58
 */
public class ViewImpl extends ApplicationInstance implements IView {

	private ContentPane currentPage = null;
	private MainPresenter mainPresenter;
	private Stack pageStack = new Stack();
	private ResourceBundle resourceBundle;
	private Window window;

	public ViewImpl(){

	}

	public void finalize() throws Throwable {
		super.finalize();
	}

	public void closeCurrentPage(){
		if (!pageStack.isEmpty()) {
		    currentPage = (ContentPane) pageStack.pop();
		    show(currentPage);
		}
	}

	public Window init(){
	
		// Load stylesheet
		StyleSheet styleSheet;
		try {
		    styleSheet = StyleSheetLoader.load("resource/style/Default.stylesheet.xml", Thread.currentThread().getContextClassLoader());
		} catch (SerialException ex) {
		    throw new RuntimeException(ex);
		}
		this.setStyleSheet(styleSheet);
	
		// Get resource bundle
		resourceBundle = ResourceBundle.getBundle("LabelsBundle", ApplicationInstance.getActive().getLocale());
	
		window = new Window();
		showMainPage();
		return window;
	}

	/**
	 * 
	 * @param mainPresenter    redseeds_uid-3715378279285226135-1166891315958518506--
	 * 4586179137681292251-6205680009911040710redseeds_uid
	 */
	public void setMainPresenter(MainPresenter mainPresenter){
		this.mainPresenter = mainPresenter;
	}

	/**
	 * 
	 * @param contentPane    redseeds_uid-3821970846432955638-3171104129336689574--
	 * 8165105886800250339--5009573807685182690redseeds_uid
	 */
	private void show(ContentPane contentPane){
		window.setContent(page);
		currentPage = page;
	}

	/**
	 * 
	 * @param presenter    redseeds_uid-8699375164734983704--353289711559318863-
	 * 7950965380221311485--5128364847133242914redseeds_uid
	 */
	public void showAddConferenceWindow(AddConferencePresenter presenter){
	
		if (currentPage != null)
		    pageStack.push(currentPage);
		AddConferenceWindow page = new AddConferenceWindow(presenter, resourceBundle);
		show(page);
	
	}

	/**
	 * 
	 * @param presenter    redseeds_uid5936392301393814544-5798924168062648929--
	 * 6758994615175281700-4440412149299885073redseeds_uid
	 */
	public void showAddConfirmationMessage(void presenter){
	
		AddConfirmationMessage message = new AddConfirmationMessage(presenter, resourceBundle);
		currentPage.add(message);
	}

	/**
	 * 
	 * @param presenter    redseeds_uid-7843031938521295633-4189715278862183449--
	 * 6489618426981750279--2392385081072489913redseeds_uid
	 */
	public void showConferenceListWindow(ViewConferenceListPresenter presenter){
	
		if (currentPage != null)
		    pageStack.push(currentPage);
		ConferenceListWindow page = new ConferenceListWindow(presenter, resourceBundle);
		show(page);
	
	}

	/**
	 * 
	 * @param presenter    redseeds_uid5866181332894488168-6748778043573804745--
	 * 5964542500491860669--4056533381850008318redseeds_uid
	 */
	public void showEditFailedMessage(EditTalkPresenter presenter){
	
		EditFailedMessage message = new EditFailedMessage(presenter, resourceBundle);
		currentPage.add(message);
	}

	/**
	 * 
	 * @param presenter    redseeds_uid9184860090229936337-1799060879903682279--
	 * 6784178258408517672-8210702805349855935redseeds_uid
	 */
	public void showEditSuccessfulMessage(EditTalkPresenter presenter){
	
		EditSuccessfulMessage message = new EditSuccessfulMessage(presenter, resourceBundle);
		currentPage.add(message);
	}

	/**
	 * 
	 * @param presenter    redseeds_uid-7162111818752442676-8636001890414755725-
	 * 9024490853165438628-7354570726173593111redseeds_uid
	 */
	public void showInproperInputMessage(void presenter){
	
		InproperInputMessage message = new InproperInputMessage(presenter, resourceBundle);
		currentPage.add(message);
	}

	public void showMainPage(){
		if (currentPage != null)
		    pageStack.push(currentPage);
		MainPage page = new MainPage(mainPresenter);
		show(page);
	}

	/**
	 * 
	 * @param presenter    redseeds_uid7928696033088770834-5382159059296083595-
	 * 8647335657935725070-6454750379273281833redseeds_uid
	 */
	public void showTalkAdditionConfirmationMessage(AddTalkPresenter presenter){
	
		TalkAdditionConfirmationMessage message = new TalkAdditionConfirmationMessage(presenter, resourceBundle);
		currentPage.add(message);
	}

	/**
	 * 
	 * @param presenter    redseeds_uid-1542696021903803154--4921430524419728442-
	 * 7041511981966793444--4594292755367303286redseeds_uid
	 */
	public void showTalkDetailsWindow(ShowTalksDetailsPresenter presenter){
	
		if (currentPage != null)
		    pageStack.push(currentPage);
		TalkDetailsWindow page = new TalkDetailsWindow(presenter, resourceBundle);
		show(page);
	
	}

	/**
	 * 
	 * @param presenter    redseeds_uid5400115212276475674--4005410764193440011-
	 * 2871414973695314672--3241221031643277050redseeds_uid
	 */
	public void showTalksCreationFormWindow(AddTalkPresenter presenter){
	
		if (currentPage != null)
		    pageStack.push(currentPage);
		TalksCreationFormWindow page = new TalksCreationFormWindow(presenter, resourceBundle);
		show(page);
	
	}

	/**
	 * 
	 * @param presenter    redseeds_uid850385733659896982-8789012726018912138-
	 * 6938000593175219407--727574163287476696redseeds_uid
	 */
	public void showTalksEditFormWindow(EditTalkPresenter presenter){
	
		if (currentPage != null)
		    pageStack.push(currentPage);
		TalksEditFormWindow page = new TalksEditFormWindow(presenter, resourceBundle);
		show(page);
	
	}

	/**
	 * 
	 * @param presenter    redseeds_uid4055739884465718255--6295363371940241181--
	 * 2946599203846133824--7758169079287787678redseeds_uid
	 */
	public void showTalksListWindow(ViewListOfTalksForAConferencePresenter presenter){
	
		if (currentPage != null)
		    pageStack.push(currentPage);
		TalksListWindow page = new TalksListWindow(presenter, resourceBundle);
		show(page);
	
	}

	/**
	 * 
	 * @param presenter    redseeds_uid-6656769927888834037-788988260713941903--
	 * 6281028804500788863--2589643683062545710redseeds_uid
	 */
	public void showValidationErrorMessage(AddTalkPresenter presenter){
	
		ValidationErrorMessage message = new ValidationErrorMessage(presenter, resourceBundle);
		currentPage.add(message);
	}

}