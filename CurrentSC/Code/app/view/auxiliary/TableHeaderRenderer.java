package app.view.auxiliary;

import nextapp.echo.app.Component;
import nextapp.echo.app.Table;
import nextapp.echo.app.table.TableCellRenderer;
import java.util.Locale;
import nextapp.echo.app.Insets;
import nextapp.echo.app.Label;
import nextapp.echo.app.Panel;

/**
 * @author HomePC
 * @version 1.0
 * @created 19-paü-2025 02:00:57
 */
public class TableHeaderRenderer implements TableCellRenderer {

	public TableHeaderRenderer(){

	}

	public void finalize() throws Throwable {

	}

	/**
	 * 
	 * @param table    redseeds_uid-716094795526714563--5357895013570519826--
	 * 3563297367790463090-1552042209113789159redseeds_uid
	 * @param value    redseeds_uid-4743067371575153259--5236721162583218172--
	 * 4151263189730033925-7156882526275106291redseeds_uid
	 * @param column    redseeds_uid4194198999349956361-3991535128304299911--
	 * 483188578432889885--3586136469428200832redseeds_uid
	 * @param row    redseeds_uid-5336719065019548404--8189483176267863961--
	 * 7184422983674226090--5659213906351281448redseeds_uid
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