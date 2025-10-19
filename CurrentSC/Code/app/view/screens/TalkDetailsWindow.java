package app.view.screens;

import nextapp.echo.app.Button;
import nextapp.echo.app.Column;
import nextapp.echo.app.Grid;
import nextapp.echo.app.layout.GridLayoutData;
import java.util.ResourceBundle;
import app.presenter.ShowTalksDetailsPresenter;
import app.dto.TalksDetailsDTO;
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
public class TalkDetailsWindow extends ContentPane implements ActionListener, WindowPaneListener {

	private Button _closeButton;
	private Column column;
	private Grid grid;
	private GridLayoutData gridLayout;
	private ResourceBundle labels;
	private ShowTalksDetailsPresenter presenter;
	private TalksDetailsDTO talksDetailsDTO = null;
	private Label talksDetailsHeaderLabel;

	public TalkDetailsWindow(){

	}

	public void finalize() throws Throwable {
		super.finalize();
	}

	/**
	 * 
	 * @param presenter    redseeds_uid424447331562976940--6957814183452225690-
	 * 2133116155314855654--6553158297681044084redseeds_uid
	 * @param labels    redseeds_uid2734371256700270066--586038309828352296-
	 * 2944247408332688414-3234378287165741482redseeds_uid
	 */
	public TalkDetailsWindow(ShowTalksDetailsPresenter presenter, ResourceBundle labels){
	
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
		talksDetailsDTO = presenter.getTalksDetailsDTO();
		populateControls();
	
	}

	/**
	 * 
	 * @param e    redseeds_uid344766869370155648-806293379895705292--
	 * 5694674912523987803--8608023425403905387redseeds_uid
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
	
		// *** Data view: talk's details ***
	
		// Data view header
		talksDetailsHeaderLabel = new Label(labels.getString("TalkDetailsWindow.TalksDetails.Header"));
		gridLayout = new GridLayoutData();
		gridLayout.setColumnSpan(2);
		gridLayout.setInsets(new Insets(10));
		gridLayout.setBackground(new Color(105, 89, 205));
		gridLayout.setBackgroundImage(new FillImage(new ResourceImageReference("/resource/image/fill/LightBlueLine.png")));
		talksDetailsHeaderLabel.setLayoutData(gridLayout);
		talksDetailsHeaderLabel.setStyleName("Label.Header");
		grid.add(talksDetailsHeaderLabel);
	
	}

	private void populateControls(){

	}

	private void populateDTOs(){

	}

	/**
	 * 
	 * @param e    redseeds_uid5245300423934109310-8042747930659084880-
	 * 6195074308190966543-3311922885783046528redseeds_uid
	 */
	public void windowPaneClosing(WindowPaneEvent e){

	}

}