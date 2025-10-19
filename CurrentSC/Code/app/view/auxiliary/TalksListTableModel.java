package app.view.auxiliary;

import java.util.ResourceBundle;
import app.dto.TalksListItemDTO;
import nextapp.echo.app.table.AbstractTableModel;
import java.util.List;
import java.util.ArrayList;

/**
 * @author HomePC
 * @version 1.0
 * @created 19-paü-2025 02:00:58
 */
public class TalksListTableModel extends AbstractTableModel {

	private ResourceBundle labels;
	private List<TalksListItemDTO> rows = new ArrayList<TalksListItemDTO>;

	public TalksListTableModel(){

	}

	public void finalize() throws Throwable {
		super.finalize();
	}

	/**
	 * 
	 * @param labels    redseeds_uid8775327574223974466-6125354011563330731-
	 * 1412591533402553841-3304809952353615431redseeds_uid
	 */
	public TalksListTableModel(ResourceBundle labels){
		this.labels = labels;
	}

	/**
	 * 
	 * @param rows    redseeds_uid1895564601314616381--7107102947651333799-
	 * 7732313105838518719--3462556077663218857redseeds_uid
	 */
	public void addRows(List<TalksListItemDTO> rows){
		this.rows = rows;
		fireTableDataChanged();
	}

	/**
	 * 
	 * @param row    redseeds_uid3333367873545121247-8421869899009046790-
	 * 8721324945015731352-6162988851821149477redseeds_uid
	 */
	public void deleteRow(int row){
		rows.remove(row);
		fireTableRowsDeleted(row, row);
	}

	public int getColumnCount(){
		return 2;
	}

	/**
	 * 
	 * @param column    redseeds_uid3137588406981599774--5220579840748840052-
	 * 8459898833605777097--4186334866656442929redseeds_uid
	 */
	public String getColumnName(int column){
		switch (column) {
		case 0: return labels.getString("IDTalksListTableModel.ColumnName.Id");
		case 1: return labels.getString("TalksListTableModel.ColumnName.Talkname");
		default: return null;
		}
	}

	/**
	 * 
	 * @param row    redseeds_uid8095293074553795465--2714646527964819417-
	 * 6774295866148685969-7847455066384848378redseeds_uid
	 */
	public TalksListItemDTO getRow(int row){
		return rows.get(row);
	}

	public int getRowCount(){
		return rows.size();
	}

	public List<TalksListItemDTO> getRows(){
		return rows;
	}

	/**
	 * 
	 * @param column    redseeds_uid8316159165838373129-3376171465117302515--
	 * 8005054942873140121-3656926320361993028redseeds_uid
	 * @param row    redseeds_uid-4459266361983251668--2346204652571249505--
	 * 5888004369836443019--8627500595915350886redseeds_uid
	 */
	public Object getValueAt(int column, int row){
		TalksListItemDTO tableRow = rows.get(row);
		switch (column) {
		case 0: return tableRow.getTalkID();
		case 1: return tableRow.getTalkname();
		default: return null;
		}
	}

}