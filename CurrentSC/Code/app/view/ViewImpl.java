package app.view;

import nextapp.echo.app.ContentPane;
import app.presenter.MainPresenter;
import java.util.Stack;
import java.util.ResourceBundle;
import nextapp.echo.app.Window;
import app.presenter.AddConferencePresenter;
import app.presenter.ViewConferenceListPresenter;
import app.presenter.ViewListOfTalksForAConferencePresenter;
import nextapp.echo.app.ApplicationInstance;
import app.view.messages.InproperInputMessage;
import app.view.screens.AddConferenceWindow;
import app.view.screens.ConferenceListWindow;
import app.view.screens.TalksListWindow;
import nextapp.echo.app.StyleSheet;
import nextapp.echo.app.serial.StyleSheetLoader;
import nextapp.echo.app.serial.SerialException;
import app.view.messages.AddConfirmationMessage;

/**
 * @author HomePC
 * @version 1.0
 * @created 14-paü-2025 21:35:41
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
	 * @param mainPresenter    redseeds_uid-1499068559651577240--7647039356171684500--
	 * 4943414215928133546--120328710653971884redseeds_uid
	 */
	public void setMainPresenter(MainPresenter mainPresenter){
		this.mainPresenter = mainPresenter;
	}

	/**
	 * 
	 * @param contentPane    redseeds_uid-2487561192870216551--973807637154091532-
	 * 2153448238616549249-9018702397434299582redseeds_uid
	 */
	private void show(ContentPane contentPane){
		window.setContent(page);
		currentPage = page;
	}

	/**
	 * 
	 * @param presenter    redseeds_uid-3994903449887206669-8203122226838649716--
	 * 6623642173859274596-4605005269855119015redseeds_uid
	 */
	public void showAddConferenceWindow(AddConferencePresenter presenter){
	
		if (currentPage != null)
		    pageStack.push(currentPage);
		AddConferenceWindow page = new AddConferenceWindow(presenter, resourceBundle);
		show(page);
	
	}

	/**
	 * 
	 * @param presenter    redseeds_uid515256480014246542-7171042626986662775--
	 * 7235057846743153337--6585212136733375611redseeds_uid
	 */
	public void showAddConfirmationMessage(void presenter){
	
		AddConfirmationMessage message = new AddConfirmationMessage(presenter, resourceBundle);
		currentPage.add(message);
	}

	/**
	 * 
	 * @param presenter    redseeds_uid-8287789073327267444-3920973528942113012--
	 * 2235274799507039655--1870742250376917663redseeds_uid
	 */
	public void showConferenceListWindow(ViewConferenceListPresenter presenter){
	
		if (currentPage != null)
		    pageStack.push(currentPage);
		ConferenceListWindow page = new ConferenceListWindow(presenter, resourceBundle);
		show(page);
	
	}

	/**
	 * 
	 * @param presenter    redseeds_uid-9049112386295452145--4483088432572656454-
	 * 7250286655837065959--9212545309916953944redseeds_uid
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
	 * @param presenter    redseeds_uid-4879823028204651000-2298796058120399140-
	 * 5002665839205163191--1832573476297367556redseeds_uid
	 */
	public void showTalksListWindow(ViewListOfTalksForAConferencePresenter presenter){
	
		if (currentPage != null)
		    pageStack.push(currentPage);
		TalksListWindow page = new TalksListWindow(presenter, resourceBundle);
		show(page);
	
	}

}