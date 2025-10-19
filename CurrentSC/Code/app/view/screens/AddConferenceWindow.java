package app.view.screens;

import nextapp.echo.app.Button;
import nextapp.echo.app.Column;
import app.dto.ConferenceDetailsDTO;
import nextapp.echo.app.Label;
import nextapp.echo.app.TextField;
import nextapp.echo.app.Grid;
import nextapp.echo.app.layout.GridLayoutData;
import java.util.ResourceBundle;
import app.presenter.AddConferencePresenter;
import nextapp.echo.app.event.ActionEvent;
import nextapp.echo.app.event.WindowPaneEvent;
import nextapp.echo.app.event.ActionListener;
import nextapp.echo.app.event.WindowPaneListener;
import nextapp.echo.app.ContentPane;
import nextapp.echo.app.FillImage;
import nextapp.echo.app.ResourceImageReference;
import nextapp.echo.app.Alignment;
import nextapp.echo.app.Extent;
import nextapp.echo.app.Insets;
import nextapp.echo.app.Color;

/**
 * @author HomePC
 * @version 1.0
 * @created 19-paü-2025 02:00:56
 */
public class AddConferenceWindow extends ContentPane implements ActionListener, WindowPaneListener {

	private Button _closeButton;
	private Button addButtonButton;
	private Column column;
	private ConferenceDetailsDTO conferenceDetailsDTO = null;
	private Label conferenceDetailsHeaderLabel;
	private Label conferencetimeLabel;
	private TextField conferencetimeTextField;
	private Label conferenecenameLabel;
	private TextField conferenecenameTextField;
	private Grid grid;
	private GridLayoutData gridLayout;
	private ResourceBundle labels;
	private AddConferencePresenter presenter;

	public AddConferenceWindow(){

	}

	public void finalize() throws Throwable {
		super.finalize();
	}

	/**
	 * 
	 * @param presenter    redseeds_uid441786747819031422-6224386748370227032-
	 * 2771239439395564114--1549144075002767949redseeds_uid
	 * @param labels    redseeds_uid440963089288222278--2811076009509206601-
	 * 2348823210664639745-467178328502954861redseeds_uid
	 */
	public AddConferenceWindow(AddConferencePresenter presenter, ResourceBundle labels){
	
		// Set presenter
		this.presenter = presenter;
	
		// Set labels resource bundle
		this.labels = labels;
	
		// Add column layout
		column = new Column();
		column.setInsets(new Insets(30, 15));
		column.setCellSpacing(new Extent(10));
		column.setStyleName("Column.ContentPane");
		add(column);
	
		// Add Close button
		_closeButton = new Button(labels.getString("Button.Back"));
		_closeButton.setStyleName("Button.Back");
		_closeButton.setActionCommand("_closeButton");
		_closeButton.addActionListener(this);
		column.add(_closeButton);
	
		// Add page content
		addContent();
	
		// Get or create DTOs
		conferenceDetailsDTO = new ConferenceDetailsDTO();
		populateControls();
	
	}

	/**
	 * 
	 * @param e    redseeds_uid6035581274240806922--7170292010160833358--
	 * 2040612236548318460--8613966783512818406redseeds_uid
	 */
	public void actionPerformed(ActionEvent e){
	
		if (e.getActionCommand().equals("_closeButton")) {
		    presenter.closeCurrentPageAndFinalizeUseCase();
		}
	
		if (e.getActionCommand().equals("addButtonButton")) {
		    populateDTOs();
		    presenter.setConferenceDetailsDTO(conferenceDetailsDTO);
		    presenter.addButtonTriggered();
		}
	}

	private void addContent(){
	
		grid = new Grid(2);
		grid.setInsets(new Insets(10, 7));
		grid.setWidth(new Extent(100, Extent.PERCENT));
		grid.setStyleName("Default");
		column.add(grid);
	
		// *** Data view: conference details ***
	
		// Data view header
		conferenceDetailsHeaderLabel = new Label(labels.getString("AddConferenceWindow.ConferenceDetails.Header"));
		gridLayout = new GridLayoutData();
		gridLayout.setColumnSpan(2);
		gridLayout.setInsets(new Insets(10));
		gridLayout.setBackground(new Color(105, 89, 205));
		gridLayout.setBackgroundImage(new FillImage(new ResourceImageReference("/resource/image/fill/LightBlueLine.png")));
		conferenceDetailsHeaderLabel.setLayoutData(gridLayout);
		conferenceDetailsHeaderLabel.setStyleName("Label.Header");
		grid.add(conferenceDetailsHeaderLabel);
	
		// Main concept attribute: conferencetime
		conferencetimeLabel = new Label(labels.getString("AddConferenceWindow.Label.ConferenceDetails.Conferencetime "));
		gridLayout = new GridLayoutData();
		gridLayout.setAlignment(Alignment.ALIGN_RIGHT);
		conferencetimeLabel.setLayoutData(gridLayout);
		grid.add(conferencetimeLabel);
	
		conferencetimeTextField = new TextField();
		conferencetimeTextField.setStyleName("Default");
		conferencetimeTextField.setWidth(new Extent(75, Extent.PERCENT));
		grid.add(conferencetimeTextField);
	
		// Main concept attribute: conferenecename
		conferenecenameLabel = new Label(labels.getString("AddConferenceWindow.Label.ConferenceDetails.Conferenecename "));
		gridLayout = new GridLayoutData();
		gridLayout.setAlignment(Alignment.ALIGN_RIGHT);
		conferenecenameLabel.setLayoutData(gridLayout);
		grid.add(conferenecenameLabel);
	
		conferenecenameTextField = new TextField();
		conferenecenameTextField.setStyleName("Default");
		conferenecenameTextField.setWidth(new Extent(75, Extent.PERCENT));
		grid.add(conferenecenameTextField);
	
		// *** Action button ***
		addButtonButton = new Button(labels.getString("AddConferenceWindow.addButtonButton"));
		addButtonButton.setStyleName("Button.Default");
		addButtonButton.setActionCommand("addButtonButton");
		addButtonButton.addActionListener(this);
		column.add(addButtonButton);
	
	}

	private void populateControls(){

	}

	private void populateDTOs(){
	
		if (conferencetimeTextField.getText() != null)
		    conferenceDetailsDTO.setConferencetime(conferencetimeTextField.getText());
	
		if (conferenecenameTextField.getText() != null)
		    conferenceDetailsDTO.setConferenecename(conferenecenameTextField.getText());
	
	}

	/**
	 * 
	 * @param e    redseeds_uid-5482357926499937704--5306983483346072229--
	 * 5847196271383982963--1547536185563671161redseeds_uid
	 */
	public void windowPaneClosing(WindowPaneEvent e){

	}

}