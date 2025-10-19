package app.view.auxiliary;

import nextapp.echo.app.Component;
import nextapp.echo.app.Table;
import nextapp.echo.app.table.TableCellRenderer;
import java.util.List;
import nextapp.echo.app.CheckBox;
import nextapp.echo.app.Insets;
import nextapp.echo.app.Label;
import nextapp.echo.app.Panel;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * @author HomePC
 * @version 1.0
 * @created 19-paü-2025 02:00:57
 */
public class TableRenderer implements TableCellRenderer {

	public TableRenderer(){

	}

	public void finalize() throws Throwable {

	}

	/**
	 * 
	 * @param table    redseeds_uid310854380853950322-2619150525142627592-
	 * 4137206320089278698--1939630629728134329redseeds_uid
	 * @param value    redseeds_uid3444720001037023336-1325635290001400506--
	 * 4347820492065943054--15960753285497313redseeds_uid
	 * @param column    redseeds_uid9177582058425511807--4647475309712546962--
	 * 8463068556595214023--7691092538409229110redseeds_uid
	 * @param row    redseeds_uid1716594067875256037--924591600798760915-
	 * 4189501195469842997--4544318574206393498redseeds_uid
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