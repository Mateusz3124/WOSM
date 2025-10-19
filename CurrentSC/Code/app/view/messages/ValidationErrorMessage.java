package app.view.messages;

import nextapp.echo.app.Column;
import java.util.ResourceBundle;
import nextapp.echo.app.Label;
import nextapp.echo.app.Button;
import app.presenter.AddTalkPresenter;
import nextapp.echo.app.Row;
import nextapp.echo.app.event.ActionEvent;
import nextapp.echo.app.event.ActionListener;
import nextapp.echo.app.WindowPane;
import nextapp.echo.app.Extent;
import nextapp.echo.app.Insets;

/**
 * @author HomePC
 * @version 1.0
 * @created 19-paü-2025 02:00:58
 */
public class ValidationErrorMessage extends WindowPane implements ActionListener {

	private Column column;
	private ResourceBundle labels;
	private Label messageText;
	private Button okButton;
	private Button okButton;
	private AddTalkPresenter presenter;
	private Row row;

	public ValidationErrorMessage(){

	}

	public void finalize() throws Throwable {
		super.finalize();
	}

	/**
	 * 
	 * @param presenter    redseeds_uid8186865449379720116--4174217377469202876--
	 * 5480328567811114374-9208679373642081488redseeds_uid
	 * @param labels    redseeds_uid-2003031931602415342--2031431678775440274-
	 * 1313903403203040520-1519546817276109425redseeds_uid
	 */
	public ValidationErrorMessage(AddTalkPresenter presenter, ResourceBundle labels){
	
		// Set style
		this.setStyleName("Default");
	
		// Set presenter
		this.presenter = presenter;
	
		// Set labels resource bundle
		this.labels = labels;
	
		// Add column layout
		column = new Column();
		column.setInsets(new Insets(50));
		column.setCellSpacing(new Extent(10));
		add(column);
	
		// Add message content
		setTitle(labels.getString("Message.Title"));
		setModal(true);
		messageText = new Label(labels.getString("ValidationErrorMessage.messageText"));
		column.add(messageText);
	
		// Add row layout
		row = new Row();
		row.setCellSpacing(new Extent(10));
		column.add(row);
	
		// Add buttons:
		okButton = new Button(labels.getString("ValidationErrorMessage.okButton"));
		okButton.setStyleName("Button.Default");
		okButton.setActionCommand("okButton");
		okButton.setActionListener(this);
		row.add(okButton)
	
		okButton = new Button(labels.getString("ValidationErrorMessage.okButton"));
		okButton.setStyleName("Button.Default");
		okButton.setActionCommand("okButton");
		okButton.setActionListener(this);
		row.add(okButton)
	
	
	}

	/**
	 * 
	 * @param e    redseeds_uid-4881950110753984046--2547378530574585363-
	 * 2918482981084097885--6654400846255627196redseeds_uid
	 */
	public void actionPerformed(ActionEvent e){
	
		if (e.getActionCommand().equals("okButton")) {
		    userClose();
		    presenter.validationErrorMessageOKTriggered();
		}
	
		if (e.getActionCommand().equals("okButton")) {
		    userClose();
		    presenter.validationErrorMessageOKTriggered();
		}
	
	}

}