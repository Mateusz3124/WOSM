package app.view.screens;

import nextapp.echo.app.Button;
import nextapp.echo.app.Column;
import nextapp.echo.app.Grid;
import nextapp.echo.app.layout.GridLayoutData;
import java.util.ResourceBundle;
import app.presenter.ViewListOfTalksForAConferencePresenter;
import nextapp.echo.app.Label;
import nextapp.echo.app.list.DefaultListSelectionModel;
import nextapp.echo.app.Table;
import app.view.auxiliary.TalksListTableModel;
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
import app.dto.TalksListItemDTO;
import java.util.List;

/**
 * @author HomePC
 * @version 1.0
 * @created 19-paü-2025 02:00:58
 */
public class TalksListWindow extends ContentPane implements ActionListener, WindowPaneListener {

	private Button _closeButton;
	private Button addTalkButtonButton;
	private Column column;
	private Button editTalkButtonButton;
	private Grid grid;
	private GridLayoutData gridLayout;
	private ResourceBundle labels;
	private ViewListOfTalksForAConferencePresenter presenter;
	private Button showTalksDetailsButtonButton;
	private List<TalksListItemDTO> talksListDTO = null;
	private Label talksListHeaderLabel;
	private DefaultListSelectionModel talksListSelectionModel;
	private Table talksListTable;
	private TalksListTableModel talksListTableModel;

	public TalksListWindow(){

	}

	public void finalize() throws Throwable {
		super.finalize();
	}

	/**
	 * 
	 * @param presenter    redseeds_uid5696604533025386917-7972379897896621724--
	 * 7740600242280312886-7758956993010729408redseeds_uid
	 * @param labels    redseeds_uid4742373623545333076--7815317375816558154-
	 * 8889712923695259044-9166785999232014514redseeds_uid
	 */
	public TalksListWindow(ViewListOfTalksForAConferencePresenter presenter, ResourceBundle labels){
	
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
		talksListDTO = presenter.getTalksListDTO();
		populateControls();
	
	}

	/**
	 * 
	 * @param e    redseeds_uid5714309001002069161--2260241305078338781--
	 * 8696581387033854711-2453190121124968982redseeds_uid
	 */
	public void actionPerformed(ActionEvent e){
	
		if (e.getActionCommand().equals("_closeButton")) {
		    presenter.closeCurrentPageAndFinalizeUseCase();
		}
	
		if (e.getActionCommand().equals("showTalksDetailsButtonButton")) {
		    int row = talksListSelectionModel.getMinSelectedIndex();
		    if (row != -1) {
		        long talkID = talksListTableModel.getRow(row).getTalkID();
		        presenter.setInvokeTalkID(talkID);
		        presenter.invokeShowTalksDetails();
		    }
		}
	
		if (e.getActionCommand().equals("addTalkButtonButton")) {
		    presenter.invokeAddTalk();
		}
	
		if (e.getActionCommand().equals("editTalkButtonButton")) {
		    int row = talksListSelectionModel.getMinSelectedIndex();
		    if (row != -1) {
		        long talkID = talksListTableModel.getRow(row).getTalkID();
		        presenter.setInvokeTalkID(talkID);
		        presenter.invokeEditTalk();
		    }
		}
	
	}

	private void addContent(){
	
		grid = new Grid(2);
		grid.setInsets(new Insets(10, 7));
		grid.setWidth(new Extent(100, Extent.PERCENT));
		grid.setStyleName("Default");
		column.add(grid);
	
		// *** Data view: talks list ***
	
		// Data view header
		talksListHeaderLabel = new Label(labels.getString("TalksListWindow.TalksList.Header"));
		gridLayout = new GridLayoutData();
		gridLayout.setColumnSpan(2);
		gridLayout.setInsets(new Insets(10));
		gridLayout.setBackground(new Color(105, 89, 205));
		gridLayout.setBackgroundImage(new FillImage(new ResourceImageReference("/resource/image/fill/LightBlueLine.png")));
		talksListHeaderLabel.setLayoutData(gridLayout);
		talksListHeaderLabel.setStyleName("Label.Header");
		grid.add(talksListHeaderLabel);
	
		// Add table
		talksListTableModel = new TalksListTableModel(labels);
		talksListSelectionModel = new DefaultListSelectionModel();
		talksListSelectionModel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		talksListTable = new Table(talksListTableModel);
		talksListTable.setDefaultHeaderRenderer(new TableHeaderRenderer());
		talksListTable.setDefaultRenderer(Object.class, new TableRenderer());
		talksListTable.setSelectionModel(talksListSelectionModel);
		talksListTable.setSelectionEnabled(true);
		talksListTable.setStyleName("Default");
		talksListTable.setRolloverEnabled(true);
		gridLayout = new GridLayoutData();
		gridLayout.setColumnSpan(2);
		talksListTable.setLayoutData(gridLayout);
		grid.add(talksListTable);
	
		// *** Invoke button ***
		showTalksDetailsButtonButton = new Button(labels.getString("TalksListWindow.showTalksDetailsButtonButton"));
		showTalksDetailsButtonButton.setStyleName("Button.Default");
		showTalksDetailsButtonButton.setActionCommand("showTalksDetailsButtonButton");
		showTalksDetailsButtonButton.addActionListener(this);
		column.add(showTalksDetailsButtonButton);
	
		// *** Invoke button ***
		addTalkButtonButton = new Button(labels.getString("TalksListWindow.addTalkButtonButton"));
		addTalkButtonButton.setStyleName("Button.Default");
		addTalkButtonButton.setActionCommand("addTalkButtonButton");
		addTalkButtonButton.addActionListener(this);
		column.add(addTalkButtonButton);
	
		// *** Invoke button ***
		editTalkButtonButton = new Button(labels.getString("TalksListWindow.editTalkButtonButton"));
		editTalkButtonButton.setStyleName("Button.Default");
		editTalkButtonButton.setActionCommand("editTalkButtonButton");
		editTalkButtonButton.addActionListener(this);
		column.add(editTalkButtonButton);
	
	}

	private void populateControls(){
	
		if (talksListDTO != null)
		    talksListTableModel.addRows(talksListDTO);
	
	}

	private void populateDTOs(){

	}

	/**
	 * 
	 * @param e    redseeds_uid4215308307625509257-8701542553501301830--
	 * 3906895759843672716--7396352057797377181redseeds_uid
	 */
	public void windowPaneClosing(WindowPaneEvent e){

	}

}