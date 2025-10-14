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
 * @author HomePC
 * @version 1.0
 * @created 14-paü-2025 21:35:41
 */
public class TableRenderer implements TableCellRenderer {

	public TableRenderer(){

	}

	public void finalize() throws Throwable {

	}

	/**
	 * 
	 * @param table    redseeds_uid-8357888723101783663-1453161318257490551-
	 * 1181231646717094009-6204545866955235772redseeds_uid
	 * @param value    redseeds_uid1282657238161257437--3837645959941879410-
	 * 5028884574030710153-9009343495165296831redseeds_uid
	 * @param column    redseeds_uid-7896393895925931019-94228612876646365--
	 * 9219697086737599510--3083971066678905319redseeds_uid
	 * @param row    redseeds_uid3173958026030166730-282198226219646584--
	 * 2520278607911576804-2192604541712108396redseeds_uid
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