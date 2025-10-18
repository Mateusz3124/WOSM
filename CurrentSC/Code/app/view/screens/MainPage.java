package app.view.screens;
import nextapp.echo.app.Column;
import app.presenter.MainPresenter;
import nextapp.echo.app.event.ActionEvent;
import nextapp.echo.app.event.ActionListener;
import nextapp.echo.app.ContentPane;
import nextapp.echo.app.Extent;
import nextapp.echo.app.Insets;

/**
 * @author vizi
 * @version 1.0
 * @created 19-paü-2025 00:23:09
 */
public class MainPage extends ContentPane implements ActionListener {

	private Column column;
	private MainPresenter presenter;

	public MainPage(){

	}

	public void finalize() throws Throwable {
		super.finalize();
	}

	/**
	 * 
	 * @param presenter    redseeds_uid-178043408017068223-4802210158631958840--
	 * 8926270757409922687--6533715738162818138redseeds_uid
	 */
	public MainPage(MainPresenter presenter){
		super();
	
		// Set presenter
		this.presenter = presenter;
	
		// Add column layout
		column = new Column();
		column.setInsets(new Insets(50));
		column.setCellSpacing(new Extent(10));
		add(column);
	
		// Add page content
		addContent();
	}

	/**
	 * 
	 * @param e    redseeds_uid2419564807340172934-6998022617346216199--
	 * 9126354884176092180--5374662099647344359redseeds_uid
	 */
	public void actionPerformed(ActionEvent e){

	}

	private void addContent(){

	}

}