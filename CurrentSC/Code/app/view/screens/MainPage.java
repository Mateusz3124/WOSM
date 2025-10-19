package app.view.screens;

import nextapp.echo.app.Button;
import nextapp.echo.app.Column;
import app.presenter.MainPresenter;
import nextapp.echo.app.event.ActionEvent;
import nextapp.echo.app.event.ActionListener;
import nextapp.echo.app.ContentPane;
import nextapp.echo.app.Extent;
import nextapp.echo.app.Insets;

/**
 * @author HomePC
 * @version 1.0
 * @created 19-paü-2025 02:00:57
 */
public class MainPage extends ContentPane implements ActionListener {

	private Button addConferenceButton;
	private Column column;
	private MainPresenter presenter;
	private Button viewConferenceListButton;

	public MainPage(){

	}

	public void finalize() throws Throwable {
		super.finalize();
	}

	/**
	 * 
	 * @param presenter    redseeds_uid-4400381059572101596--1818082615702086839--
	 * 5461533093374692538-4266753263129791683redseeds_uid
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
	 * @param e    redseeds_uid6571670256460716265--6281475944604571314-
	 * 7895436516743899011--2174365700086201574redseeds_uid
	 */
	public void actionPerformed(ActionEvent e){
	
		if (e.getActionCommand().equals("viewConferenceListButton")) {
		    presenter.invokeViewConferenceList();
		}
	
		if (e.getActionCommand().equals("addConferenceButton")) {
		    presenter.invokeAddConference();
		}
	
	}

	private void addContent(){
	
		viewConferenceListButton = new Button(labels.getString("MainPage.viewConferenceListButton"));
		viewConferenceListButton.setStyleName("Button.Default");
		viewConferenceListButton.setActionCommand("viewConferenceListButton");
		viewConferenceListButton.addActionListener(this);
		column.add(viewConferenceListButton);
	
		addConferenceButton = new Button(labels.getString("MainPage.addConferenceButton"));
		addConferenceButton.setStyleName("Button.Default");
		addConferenceButton.setActionCommand("addConferenceButton");
		addConferenceButton.addActionListener(this);
		column.add(addConferenceButton);
	
	}

}