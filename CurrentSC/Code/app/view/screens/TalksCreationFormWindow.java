package app.view.screens;

import nextapp.echo.app.Button;
import nextapp.echo.app.Column;
import nextapp.echo.app.Grid;
import nextapp.echo.app.layout.GridLayoutData;
import java.util.ResourceBundle;
import app.presenter.AddTalkPresenter;
import app.dto.TheTalksDataDTO;
import nextapp.echo.app.Label;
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

/**
 * @author HomePC
 * @version 1.0
 * @created 19-paü-2025 02:00:57
 */
public class TalksCreationFormWindow extends ContentPane implements ActionListener, WindowPaneListener {

	private Button _closeButton;
	private Column column;
	private Button confirmAddTalkButtonButton;
	private Grid grid;
	private GridLayoutData gridLayout;
	private ResourceBundle labels;
	private AddTalkPresenter presenter;
	private TheTalksDataDTO theTalksDataDTO = null;
	private Label theTalksDataHeaderLabel;

	public TalksCreationFormWindow(){

	}

	public void finalize() throws Throwable {
		super.finalize();
	}

	/**
	 * 
	 * @param presenter    redseeds_uid6574452036773557443-8320668698339996925--
	 * 3661331949750137894-6094534920878868279redseeds_uid
	 * @param labels    redseeds_uid-9121505806751813814--7431247556606060786--
	 * 2700628783444265370--9052259691527782010redseeds_uid
	 */
	public TalksCreationFormWindow(AddTalkPresenter presenter, ResourceBundle labels){
	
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
	 * @param e    redseeds_uid-7973117556964300498--722715250488226141--
	 * 2056398508142449606--376497088762971199redseeds_uid
	 */
	public void actionPerformed(ActionEvent e){
	
		if (e.getActionCommand().equals("_closeButton")) {
		    presenter.closeCurrentPageAndFinalizeUseCase();
		}
	
		if (e.getActionCommand().equals("confirmAddTalkButtonButton")) {
		    populateDTOs();
		    presenter.setTheTalksDataDTO(theTalksDataDTO);
		    presenter.confirmAddTalkButtonTriggered();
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
		theTalksDataHeaderLabel = new Label(labels.getString("TalksCreationFormWindow.TheTalksData.Header"));
		gridLayout = new GridLayoutData();
		gridLayout.setColumnSpan(2);
		gridLayout.setInsets(new Insets(10));
		gridLayout.setBackground(new Color(105, 89, 205));
		gridLayout.setBackgroundImage(new FillImage(new ResourceImageReference("/resource/image/fill/LightBlueLine.png")));
		theTalksDataHeaderLabel.setLayoutData(gridLayout);
		theTalksDataHeaderLabel.setStyleName("Label.Header");
		grid.add(theTalksDataHeaderLabel);
	
		// *** Action button ***
		confirmAddTalkButtonButton = new Button(labels.getString("TalksCreationFormWindow.confirmAddTalkButtonButton"));
		confirmAddTalkButtonButton.setStyleName("Button.Default");
		confirmAddTalkButtonButton.setActionCommand("confirmAddTalkButtonButton");
		confirmAddTalkButtonButton.addActionListener(this);
		column.add(confirmAddTalkButtonButton);
	
	}

	private void populateControls(){

	}

	private void populateDTOs(){

	}

	/**
	 * 
	 * @param e    redseeds_uid1130671952706246888--1618301403335000150-
	 * 5692653893726263152-3517952441847919213redseeds_uid
	 */
	public void windowPaneClosing(WindowPaneEvent e){

	}

}