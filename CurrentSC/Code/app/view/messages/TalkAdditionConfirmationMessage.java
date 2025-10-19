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
 * @created 19-paü-2025 02:00:57
 */
public class TalkAdditionConfirmationMessage extends WindowPane implements ActionListener {

	private Column column;
	private ResourceBundle labels;
	private Label messageText;
	private Button okButton;
	private Button okButton;
	private AddTalkPresenter presenter;
	private Row row;

	public TalkAdditionConfirmationMessage(){

	}

	public void finalize() throws Throwable {
		super.finalize();
	}

	/**
	 * 
	 * @param presenter    redseeds_uid1255606206337184274-3209063847702362951-
	 * 322481142211892326-4280607165014689268redseeds_uid
	 * @param labels    redseeds_uid4695237973997413856--7211150348550554191--
	 * 6067446081922213559-5496724799720729876redseeds_uid
	 */
	public TalkAdditionConfirmationMessage(AddTalkPresenter presenter, ResourceBundle labels){
	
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
		messageText = new Label(labels.getString("TalkAdditionConfirmationMessage.messageText"));
		column.add(messageText);
	
		// Add row layout
		row = new Row();
		row.setCellSpacing(new Extent(10));
		column.add(row);
	
		// Add buttons:
		okButton = new Button(labels.getString("TalkAdditionConfirmationMessage.okButton"));
		okButton.setStyleName("Button.Default");
		okButton.setActionCommand("okButton");
		okButton.setActionListener(this);
		row.add(okButton)
	
		okButton = new Button(labels.getString("TalkAdditionConfirmationMessage.okButton"));
		okButton.setStyleName("Button.Default");
		okButton.setActionCommand("okButton");
		okButton.setActionListener(this);
		row.add(okButton)
	
	
	}

	/**
	 * 
	 * @param e    redseeds_uid-1362600550768654265-6155294538584644510-
	 * 3930618512076328119-6041161963118348355redseeds_uid
	 */
	public void actionPerformed(ActionEvent e){
	
		if (e.getActionCommand().equals("okButton")) {
		    userClose();
		    presenter.talkAdditionConfirmationMessageOKTriggered();
		}
	
		if (e.getActionCommand().equals("okButton")) {
		    userClose();
		    presenter.talkAdditionConfirmationMessageOKTriggered();
		}
	
	}

}