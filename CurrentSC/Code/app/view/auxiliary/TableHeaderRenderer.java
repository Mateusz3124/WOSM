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
 * @created 14-paü-2025 21:35:41
 */
public class TableHeaderRenderer implements TableCellRenderer {

	public TableHeaderRenderer(){

	}

	public void finalize() throws Throwable {

	}

	/**
	 * 
	 * @param table    redseeds_uid-161364873854206851--7490388789863458580--
	 * 3430125040864873063--6505459190455152021redseeds_uid
	 * @param value    redseeds_uid3904473585546886674-4196643618482357747-
	 * 2060974695774740549--7276084782613187676redseeds_uid
	 * @param column    redseeds_uid8552198926148701696--2211913140156645735--
	 * 2973547916278553114--1345199329413967806redseeds_uid
	 * @param row    redseeds_uid-2757733408623879227--1591939416503365250--
	 * 2744879805509977296--4656097042852756434redseeds_uid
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