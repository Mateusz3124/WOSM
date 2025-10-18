package app.view;
import nextapp.echo.app.ContentPane;
import app.presenter.MainPresenter;
import java.util.Stack;
import java.util.ResourceBundle;
import nextapp.echo.app.Window;
import nextapp.echo.app.ApplicationInstance;
import nextapp.echo.app.StyleSheet;
import nextapp.echo.app.serial.StyleSheetLoader;
import nextapp.echo.app.serial.SerialException;

/**
 * @author vizi
 * @version 1.0
 * @created 19-paü-2025 00:23:10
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
	 * @param mainPresenter    redseeds_uid4661352621722567346-2184376109162350502--
	 * 2156016713892843745-1287201668755073867redseeds_uid
	 */
	public void setMainPresenter(MainPresenter mainPresenter){
		this.mainPresenter = mainPresenter;
	}

	/**
	 * 
	 * @param contentPane    redseeds_uid2279912431035397253-71788676606129661--
	 * 9036917795805799580--3723232818529830180redseeds_uid
	 */
	private void show(ContentPane contentPane){
		window.setContent(page);
		currentPage = page;
	}

	public void showMainPage(){
		if (currentPage != null)
		    pageStack.push(currentPage);
		MainPage page = new MainPage(mainPresenter);
		show(page);
	}

}