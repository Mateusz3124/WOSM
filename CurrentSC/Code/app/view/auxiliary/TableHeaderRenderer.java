package app.view.auxiliary;
import nextapp.echo.app.Component;
import nextapp.echo.app.Table;
import nextapp.echo.app.table.TableCellRenderer;
import java.util.Locale;
import nextapp.echo.app.Insets;
import nextapp.echo.app.Label;
import nextapp.echo.app.Panel;

/**
 * @author vizi
 * @version 1.0
 * @created 19-paü-2025 00:23:09
 */
public class TableHeaderRenderer implements TableCellRenderer {

	public TableHeaderRenderer(){

	}

	public void finalize() throws Throwable {

	}

	/**
	 * 
	 * @param table    redseeds_uid6638668230841285315-4271407606529508944--
	 * 4085682264455232731-7475236356020012738redseeds_uid
	 * @param value    redseeds_uid8195951454151476491--5510043833834619292-
	 * 1249575613059588840--3077417887764254448redseeds_uid
	 * @param column    redseeds_uid2484017324312589253-8865641703936872438--
	 * 5904300352017541833-4881762568969717705redseeds_uid
	 * @param row    redseeds_uid6905616605199162302-9219608890700482631-
	 * 6083737072505526164-3879185678429196886redseeds_uid
	 */
	public Component getTableCellRendererComponent(Table table, Object value, int column, int row){
	
		if (value == null) {
		    return null;
		} else {
		    Panel container = new Panel();
		    container.setStyleName("Default");
		    container.setInsets(new Insets(5, 3));
		    Label label = new Label(value.toString().toUpperCase(Locale.ENGLISH));
		    label.setForeground(container.getForeground());
		    container.add(label);
		    return container;
		}
	
	}

}