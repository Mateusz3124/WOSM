package app.view.auxiliary;

import java.util.ResourceBundle;
import app.dto.ConferenceListItemDTO;
import nextapp.echo.app.table.AbstractTableModel;
import java.util.List;
import java.util.ArrayList;

/**
 * @author HomePC
 * @version 1.0
 * @created 19-paü-2025 02:00:56
 */
public class ConferenceListTableModel extends AbstractTableModel {

	private ResourceBundle labels;
	private List<ConferenceListItemDTO> rows = new ArrayList<ConferenceListItemDTO>;

	public ConferenceListTableModel(){

	}

	public void finalize() throws Throwable {
		super.finalize();
	}

	/**
	 * 
	 * @param labels    redseeds_uid-4685625692023833586--5750033002260119303--
	 * 7818639836204441125-551205801568749883redseeds_uid
	 */
	public ConferenceListTableModel(ResourceBundle labels){
		this.labels = labels;
	}

	/**
	 * 
	 * @param rows    redseeds_uid-908366373526538368--7948032747748380015-
	 * 723169240179862377--1523177281198931076redseeds_uid
	 */
	public void addRows(List<ConferenceListItemDTO> rows){
		this.rows = rows;
		fireTableDataChanged();
	}

	/**
	 * 
	 * @param row    redseeds_uid2135367448043550505--2511692835410241387--
	 * 3011870943058162711--4577684378423925348redseeds_uid
	 */
	public void deleteRow(int row){
		rows.remove(row);
		fireTableRowsDeleted(row, row);
	}

	public int getColumnCount(){
		return 3;
	}

	/**
	 * 
	 * @param column    redseeds_uid3388705648288401964--3727542767650939783--
	 * 1471711597835141066-3255909899847607873redseeds_uid
	 */
	public String getColumnName(int column){
		switch (column) {
		case 0: return labels.getString("IDConferenceListTableModel.ColumnName.Id");
		case 1: return labels.getString("ConferenceListTableModel.ColumnName.Conferencetime");
		case 2: return labels.getString("ConferenceListTableModel.ColumnName.Conferenecename");
		default: return null;
		}
	}

	/**
	 * 
	 * @param row    redseeds_uid-2555073236786474182--7253133087696833115-
	 * 2161552168664805080-5456239656249540851redseeds_uid
	 */
	public ConferenceListItemDTO getRow(int row){
		return rows.get(row);
	}

	public int getRowCount(){
		return rows.size();
	}

	public List<ConferenceListItemDTO> getRows(){
		return rows;
	}

	/**
	 * 
	 * @param column    redseeds_uid2570070281660761521--3274606415741306433-
	 * 4339839486766760383-8223963365284302795redseeds_uid
	 * @param row    redseeds_uid-3274094775580255690--1692063926513610091--
	 * 2191301359183403339--3454046165704188694redseeds_uid
	 */
	public Object getValueAt(int column, int row){
		ConferenceListItemDTO tableRow = rows.get(row);
		switch (column) {
		case 0: return tableRow.getConferenceID();
		case 1: return tableRow.getConferencetime();
		case 2: return tableRow.getConferenecename();
		default: return null;
		}
	}

}