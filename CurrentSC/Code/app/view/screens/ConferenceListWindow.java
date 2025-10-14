package app.view.screens;

import nextapp.echo.app.Button;
import nextapp.echo.app.Column;
import nextapp.echo.app.Label;
import nextapp.echo.app.list.DefaultListSelectionModel;
import nextapp.echo.app.Table;
import app.view.auxiliary.ConferenceListTableModel;
import nextapp.echo.app.Grid;
import nextapp.echo.app.layout.GridLayoutData;
import java.util.ResourceBundle;
import app.presenter.ViewConferenceListPresenter;
import nextapp.echo.app.event.ActionEvent;
import nextapp.echo.app.event.WindowPaneEvent;
import nextapp.echo.app.event.ActionListener;
import nextapp.echo.app.event.WindowPaneListener;
import nextapp.echo.app.ContentPane;
import nextapp.echo.app.Extent;
import nextapp.echo.app.Insets;
import nextapp.echo.app.Color;
import nextapp.echo.app.FillImage;
import nextapp.echo.app.ResourceImageReference;
import nextapp.echo.app.Alignment;
import app.dto.ConferenceListItemDTO;
import java.util.List;

/**
 * @author HomePC
 * @version 1.0
 * @created 14-paü-2025 21:35:40
 */
public class ConferenceListWindow extends ContentPane implements ActionListener, WindowPaneListener {

	private Button _closeButton;
	private Column column;
	private List<ConferenceListItemDTO> conferenceListDTO = null;
	private Label conferenceListHeaderLabel;
	private DefaultListSelectionModel conferenceListSelectionModel;
	private Table conferenceListTable;
	private ConferenceListTableModel conferenceListTableModel;
	private Grid grid;
	private GridLayoutData gridLayout;
	private ResourceBundle labels;
	private ViewConferenceListPresenter presenter;
	private Button talkListButtonButton;

	public ConferenceListWindow(){

	}

	public void finalize() throws Throwable {
		super.finalize();
	}

	/**
	 * 
	 * @param presenter    redseeds_uid-5750560125876866932--712159916830715139-
	 * 7698088923525366032-2405947863335837197redseeds_uid
	 * @param labels    redseeds_uid-1215946327273948816-5300180302974184282--
	 * 5621851891208693714-1151245236289015262redseeds_uid
	 */
	public ConferenceListWindow(ViewConferenceListPresenter presenter, ResourceBundle labels){
	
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
		conferenceListDTO = presenter.getConferenceListDTO();
		populateControls();
	
	}

	/**
	 * 
	 * @param e    redseeds_uid-1638834415032547344-4721170520597653987-
	 * 7807060943695907441-454990339708775119redseeds_uid
	 */
	public void actionPerformed(ActionEvent e){
	
		if (e.getActionCommand().equals("_closeButton")) {
		    presenter.closeCurrentPageAndFinalizeUseCase();
		}
	
		if (e.getActionCommand().equals("talkListButtonButton")) {
		    int row = conferenceListSelectionModel.getMinSelectedIndex();
		    if (row != -1) {
		        long conferenceID = conferenceListTableModel.getRow(row).getConferenceID();
		        presenter.setInvokeConferenceID(conferenceID);
		        presenter.invokeViewListOfTalksForAConference();
		    }
		}
	
	}

	private void addContent(){
	
		grid = new Grid(2);
		grid.setInsets(new Insets(10, 7));
		grid.setWidth(new Extent(100, Extent.PERCENT));
		grid.setStyleName("Default");
		column.add(grid);
	
		// *** Data view: conference list ***
	
		// Data view header
		conferenceListHeaderLabel = new Label(labels.getString("ConferenceListWindow.ConferenceList.Header"));
		gridLayout = new GridLayoutData();
		gridLayout.setColumnSpan(2);
		gridLayout.setInsets(new Insets(10));
		gridLayout.setBackground(new Color(105, 89, 205));
		gridLayout.setBackgroundImage(new FillImage(new ResourceImageReference("/resource/image/fill/LightBlueLine.png")));
		conferenceListHeaderLabel.setLayoutData(gridLayout);
		conferenceListHeaderLabel.setStyleName("Label.Header");
		grid.add(conferenceListHeaderLabel);
	
		// Add table
		conferenceListTableModel = new ConferenceListTableModel(labels);
		conferenceListSelectionModel = new DefaultListSelectionModel();
		conferenceListSelectionModel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		conferenceListTable = new Table(conferenceListTableModel);
		conferenceListTable.setDefaultHeaderRenderer(new TableHeaderRenderer());
		conferenceListTable.setDefaultRenderer(Object.class, new TableRenderer());
		conferenceListTable.setSelectionModel(conferenceListSelectionModel);
		conferenceListTable.setSelectionEnabled(true);
		conferenceListTable.setStyleName("Default");
		conferenceListTable.setRolloverEnabled(true);
		gridLayout = new GridLayoutData();
		gridLayout.setColumnSpan(2);
		conferenceListTable.setLayoutData(gridLayout);
		grid.add(conferenceListTable);
	
		// *** Invoke button ***
		talkListButtonButton = new Button(labels.getString("ConferenceListWindow.talkListButtonButton"));
		talkListButtonButton.setStyleName("Button.Default");
		talkListButtonButton.setActionCommand("talkListButtonButton");
		talkListButtonButton.addActionListener(this);
		column.add(talkListButtonButton);
	
	}

	private void populateControls(){
	
		if (conferenceListDTO != null)
		    conferenceListTableModel.addRows(conferenceListDTO);
	
	}

	private void populateDTOs(){

	}

	/**
	 * 
	 * @param e    redseeds_uid-5654612700405829444-2266900898996485072--
	 * 4802515943678965478-7129728266285302247redseeds_uid
	 */
	public void windowPaneClosing(WindowPaneEvent e){

	}

}