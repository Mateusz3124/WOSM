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
 * @created 14-paü-2025 21:35:41
 */
public class TalksListWindow extends ContentPane implements ActionListener, WindowPaneListener {

	private Button _closeButton;
	private Column column;
	private Grid grid;
	private GridLayoutData gridLayout;
	private ResourceBundle labels;
	private ViewListOfTalksForAConferencePresenter presenter;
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
	 * @param presenter    redseeds_uid7581334807108039358-2539030875540667157-
	 * 4185041676525027921-8529057371500949562redseeds_uid
	 * @param labels    redseeds_uid5073193093005460322--5547103854618295928--
	 * 5478703555766457532--8852102224107330647redseeds_uid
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
	 * @param e    redseeds_uid-1004185627691637152-3451726755418304491--
	 * 8359247792235337459--7912153430258078464redseeds_uid
	 */
	public void actionPerformed(ActionEvent e){
	
		if (e.getActionCommand().equals("_closeButton")) {
		    presenter.closeCurrentPageAndFinalizeUseCase();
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
	
	}

	private void populateControls(){
	
		if (talksListDTO != null)
		    talksListTableModel.addRows(talksListDTO);
	
	}

	private void populateDTOs(){

	}

	/**
	 * 
	 * @param e    redseeds_uid8186408860244139734--2380085558642351371--
	 * 841070659852920978--8292857300085384557redseeds_uid
	 */
	public void windowPaneClosing(WindowPaneEvent e){

	}

}