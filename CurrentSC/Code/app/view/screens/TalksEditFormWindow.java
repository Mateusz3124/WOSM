package app.view.screens;

import nextapp.echo.app.Button;
import nextapp.echo.app.Column;
import nextapp.echo.app.Grid;
import nextapp.echo.app.layout.GridLayoutData;
import java.util.ResourceBundle;
import app.presenter.EditTalkPresenter;
import app.dto.TheTalksDataDTO;
import nextapp.echo.app.Label;
import nextapp.echo.app.event.ActionEvent;
import nextapp.echo.app.event.WindowPaneEvent;
import nextapp.echo.app.event.ActionListener;
import nextapp.echo.app.event.WindowPaneListener;
import nextapp.echo.app.ContentPane;
import nextapp.echo.app.Alignment;
import nextapp.echo.app.Extent;
import nextapp.echo.app.Insets;
import nextapp.echo.app.Color;
import nextapp.echo.app.FillImage;
import nextapp.echo.app.ResourceImageReference;

/**
 * @author HomePC
 * @version 1.0
 * @created 19-paü-2025 02:00:58
 */
public class TalksEditFormWindow extends ContentPane implements ActionListener, WindowPaneListener {

	private Button _closeButton;
	private Column column;
	private Button editButtonButton;
	private Grid grid;
	private GridLayoutData gridLayout;
	private ResourceBundle labels;
	private EditTalkPresenter presenter;
	private TheTalksDataDTO theTalksDataDTO = null;
	private Label theTalksDataHeaderLabel;

	public TalksEditFormWindow(){

	}

	public void finalize() throws Throwable {
		super.finalize();
	}

	/**
	 * 
	 * @param presenter    redseeds_uid-6503418500325649066-4970196106561984459--
	 * 6637302869712061367--6283301336082323932redseeds_uid
	 * @param labels    redseeds_uid-8592593832629046270-1991772583599673082--
	 * 8003324711944032056-781131546618921154redseeds_uid
	 */
	public TalksEditFormWindow(EditTalkPresenter presenter, ResourceBundle labels){
	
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
		theTalksDataDTO = new TheTalksDataDTO();
		populateControls();
	
	}

	/**
	 * 
	 * @param e    redseeds_uid5067152421611776842--6828223342827508465--
	 * 1932626132035306576--6976355095975147242redseeds_uid
	 */
	public void actionPerformed(ActionEvent e){
	
		if (e.getActionCommand().equals("_closeButton")) {
		    presenter.closeCurrentPageAndFinalizeUseCase();
		}
	
		if (e.getActionCommand().equals("editButtonButton")) {
		    populateDTOs();
		    presenter.setTheTalksDataDTO(theTalksDataDTO);
		    presenter.editButtonTriggered();
		}
	}

	private void addContent(){
	
		grid = new Grid(2);
		grid.setInsets(new Insets(10, 7));
		grid.setWidth(new Extent(100, Extent.PERCENT));
		grid.setStyleName("Default");
		column.add(grid);
	
		// *** Data view: the talk's data ***
	
		// Data view header
		theTalksDataHeaderLabel = new Label(labels.getString("TalksEditFormWindow.TheTalksData.Header"));
		gridLayout = new GridLayoutData();
		gridLayout.setColumnSpan(2);
		gridLayout.setInsets(new Insets(10));
		gridLayout.setBackground(new Color(105, 89, 205));
		gridLayout.setBackgroundImage(new FillImage(new ResourceImageReference("/resource/image/fill/LightBlueLine.png")));
		theTalksDataHeaderLabel.setLayoutData(gridLayout);
		theTalksDataHeaderLabel.setStyleName("Label.Header");
		grid.add(theTalksDataHeaderLabel);
	
		// *** Action button ***
		editButtonButton = new Button(labels.getString("TalksEditFormWindow.editButtonButton"));
		editButtonButton.setStyleName("Button.Default");
		editButtonButton.setActionCommand("editButtonButton");
		editButtonButton.addActionListener(this);
		column.add(editButtonButton);
	
	}

	private void populateControls(){

	}

	private void populateDTOs(){

	}

	/**
	 * 
	 * @param e    redseeds_uid94402753934088521-8195979952628583738--
	 * 1809185085880586150-1419110940379986890redseeds_uid
	 */
	public void windowPaneClosing(WindowPaneEvent e){

	}

}