package app.view;
import app.presenter.MainPresenter;

/**
 * @author vizi
 * @version 1.0
 * @created 19-paŸ-2025 00:23:09
 */
public interface IView {

	public void closeCurrentPage();

	/**
	 * 
	 * @param mainPresenter    redseeds_uid4130593044915246692-495890608045560028-
	 * 5052925619596511973-1964749775114777243redseeds_uid
	 */
	public void setMainPresenter(MainPresenter mainPresenter);

	public void showMainPage();

}