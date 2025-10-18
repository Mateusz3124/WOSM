package app.view.auxiliary;
import nextapp.echo.app.Component;
import nextapp.echo.app.Table;
import nextapp.echo.app.table.TableCellRenderer;
import nextapp.echo.app.CheckBox;
import nextapp.echo.app.Insets;
import nextapp.echo.app.Label;
import nextapp.echo.app.Panel;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/**
 * @author vizi
 * @version 1.0
 * @created 19-paü-2025 00:23:09
 */
public class TableRenderer implements TableCellRenderer {

	public TableRenderer(){

	}

	public void finalize() throws Throwable {

	}

	/**
	 * 
	 * @param table    redseeds_uid-3745224602951055090-7468702801229522821-
	 * 934551369001408752-4674364469597073767redseeds_uid
	 * @param value    redseeds_uid-2998549643379507881--8686910953161709049-
	 * 11710131118193590--7144408464613351663redseeds_uid
	 * @param column    redseeds_uid5935015257156772615-287315698598117640-
	 * 747238207690444792-7058899935400013077redseeds_uid
	 * @param row    redseeds_uid5833600182322865303-2705228773602986956--
	 * 8400581265733841742-666322661949814639redseeds_uid
	 */
	public Component getTableCellRendererComponent(Table table, Object value, int column, int row){
	
		if (value == null) {
		    return null;
		}
	
		Panel container = new Panel();
		container.setInsets(new Insets(5, 3));
	
		// Set label value
		if (value instanceof Date) {
		    SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
		    Label label = new Label(dateFormat.format((Date) value));
		    container.add(label);
		} else if (value instanceof Boolean) {
		    CheckBox checkBox = new CheckBox();
		    checkBox.setSelected((boolean) value);
		    container.add(checkBox);
		} else if (value instanceof List<?>) {
		    StringBuilder str = new StringBuilder();
		    for(Object item : (List<?>) value)
		        str.append(item.toString() + ", ");
		    str.delete(str.lastIndexOf(","), str.lastIndexOf(" "));
		    Label label = new Label(str.toString());
		    container.add(label);
		} else {
		    Label label = new Label(value.toString());
		    container.add(label);
		}
	
		return container;
	
	}

}