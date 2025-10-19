package app.view.messages;

import nextapp.echo.app.Column;
import java.util.ResourceBundle;
import nextapp.echo.app.Label;
import nextapp.echo.app.Row;
import nextapp.echo.app.event.ActionEvent;
import nextapp.echo.app.event.ActionListener;
import nextapp.echo.app.WindowPane;
import nextapp.echo.app.Extent;
import nextapp.echo.app.Insets;

/**
 * @author HomePC
 * @version 1.0
 * @created 19-paü-2025 02:00:56
 */
public class InproperInputMessage extends WindowPane implements ActionListener {

	private Column column;
	private ResourceBundle labels;
	private Label messageText;
	private Row row;

	public InproperInputMessage(){

	}

	public void finalize() throws Throwable {
		super.finalize();
	}

	/**
	 * 
	 * @param labels    redseeds_uid4817875087038737318--3488631576344860346--
	 * 2110527672216816917--5497092883806428008redseeds_uid
	 */
	public InproperInputMessage(ResourceBundle labels){
	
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
		messageText = new Label(labels.getString("InproperInputMessage.messageText"));
		column.add(messageText);
	
		// Add row layout
		row = new Row();
		row.setCellSpacing(new Extent(10));
		column.add(row);
	
		// Add buttons:
	
	}

	/**
	 * 
	 * @param e    redseeds_uid-6343858619354865225-8807774248438287078--
	 * 5732328336605254593--4292584790468137874redseeds_uid
	 */
	public void actionPerformed(ActionEvent e){

	}

}