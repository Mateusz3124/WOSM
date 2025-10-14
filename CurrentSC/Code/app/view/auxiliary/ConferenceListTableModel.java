package app.view.auxiliary;

import java.util.ResourceBundle;
import app.dto.ConferenceListItemDTO;
import nextapp.echo.app.table.AbstractTableModel;
import java.util.List;
import java.util.ArrayList;

/**
 * @author HomePC
 * @version 1.0
 * @created 14-paü-2025 21:35:40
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
	 * @param labels    redseeds_uid8296630599814973019--3605183085892575694--
	 * 7115631567230411785--5923472509506869230redseeds_uid
	 */
	public ConferenceListTableModel(ResourceBundle labels){
		this.labels = labels;
	}

	/**
	 * 
	 * @param rows    redseeds_uid-8681028663282311279-924020984070506361--
	 * 2468490235011049604--5819428352666812085redseeds_uid
	 */
	public void addRows(List<ConferenceListItemDTO> rows){
		this.rows = rows;
		fireTableDataChanged();
	}

	/**
	 * 
	 * @param row    redseeds_uid2872400085580381557-2871163694386450195--
	 * 3025684261481692681--5834525290537888422redseeds_uid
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
	 * @param column    redseeds_uid2465235205692204237-1583359739539941030--
	 * 5568660767002130765-6122741507735188625redseeds_uid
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
	 * @param row    redseeds_uid6891583039257389546--4360834748988554444--
	 * 104716447265633073--6196035622133901254redseeds_uid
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
	 * @param column    redseeds_uid6009711627708610349-7388133336414926628--
	 * 6278439047034304252-1151295012010134007redseeds_uid
	 * @param row    redseeds_uid3395379768931339052-7197708386399927587--
	 * 414540618761128927-528339964106942349redseeds_uid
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