package app.view.auxiliary;

import java.util.ResourceBundle;
import app.dto.TalksListItemDTO;
import nextapp.echo.app.table.AbstractTableModel;
import java.util.List;
import java.util.ArrayList;

/**
 * @author HomePC
 * @version 1.0
 * @created 14-paü-2025 21:35:41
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
	 * @param labels    redseeds_uid-9106723737445782793--6884870803085905634-
	 * 3577622466053402271-8794504478046388853redseeds_uid
	 */
	public TalksListTableModel(ResourceBundle labels){
		this.labels = labels;
	}

	/**
	 * 
	 * @param rows    redseeds_uid1192968276353081903-5494491224059005937--
	 * 3517016203802902121--8155796308597414446redseeds_uid
	 */
	public void addRows(List<TalksListItemDTO> rows){
		this.rows = rows;
		fireTableDataChanged();
	}

	/**
	 * 
	 * @param row    redseeds_uid8993044876385818797-5813800516090447493--
	 * 977530627322067787-5215543829810037745redseeds_uid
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
	 * @param column    redseeds_uid4201949167290483304-850444093717051636-
	 * 5358893001838968981-1682136421328566846redseeds_uid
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
	 * @param row    redseeds_uid-5988024957732522416-6906955097857845071-
	 * 654785916067152716--7044326925927688711redseeds_uid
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
	 * @param column    redseeds_uid8504782643884900198-7703457031833634705-
	 * 2602813450600231971-5630740129879135102redseeds_uid
	 * @param row    redseeds_uid767181874931171450--3195797821078951277-
	 * 8140162348814933485--3895212540427887709redseeds_uid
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