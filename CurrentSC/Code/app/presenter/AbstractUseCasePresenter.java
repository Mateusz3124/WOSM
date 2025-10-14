package app.presenter;

import org.springframework.beans.factory.BeanFactory;
import app.model.IService;
import app.view.IView;
import org.springframework.beans.factory.BeanFactoryAware;
import org.springframework.beans.BeansException;

/**
 * @author HomePC
 * @version 1.0
 * @created 14-paŸ-2025 21:35:40
 */
public abstract class AbstractUseCasePresenter extends ViewListOfTalksForAConferencePresenter AddConferencePresenter ViewConferenceListPresenter implements BeanFactoryAware {

	protected BeanFactory beanFactory;
	private AbstractUseCasePresenter invokingPresenter = null;
	private int numberOfOpenedPages = 0;
	private int resumeId = -1;
	protected IService service;
	private int useCaseResult = -1;
	protected IView view;



	public void finalize() throws Throwable {

	}

	public AbstractUseCasePresenter(){
		service = ServiceFactory.getService();
	}

	public void closeCurrentPageAndFinalizeUseCase(){
		if (getNumberOfOpenedPages() > 0) {
		    view.closeCurrentPage();
		    pageClosed();
		}
	
		finalizeUseCase();
	
	}

	protected void finalizeUseCase(){
		if (getNumberOfOpenedPages() == 0) {
		    notifyInvokingUseCase();
		}
	}

	public int getNumberOfOpenedPages(){
		return this.numberOfOpenedPages;
	}

	public int getResumeId(){
		return this.resumeId;
	}

	public int getUseCaseResult(){
		return this.useCaseResult;
	}

	/**
	 * 
	 * @param invokingPresenter    redseeds_uid1251663116030026965-3503068774076401958-
	 * 5414118119873279014--8132944213818537862redseeds_uid
	 */
	public void invoke(AbstractUseCasePresenter invokingPresenter){
		this.invokingPresenter = invokingPresenter;
	}

	protected void notifyInvokingUseCase(){
		if (invokingPresenter != null) {
		    invokingPresenter.resumeUseCase(useCaseResult);
		}
	}

	protected void pageClosed(){
		if (numberOfOpenedPages > 0)
		    numberOfOpenedPages--;
	}

	protected void pageOpened(){
		numberOfOpenedPages++;
	}

	/**
	 * 
	 * @param result    redseeds_uid390273911790816656--3279986481161575271-
	 * 3009512308920300392-6069049852444672961redseeds_uid
	 */
	public void resumeUseCase(int result){

	}

	/**
	 * 
	 * @param beanFactory    redseeds_uid7503735660526058301-8950588326167214362-
	 * 6498766203323117466-6976863844026609433redseeds_uid
	 */
	public void setBeanFactory(BeanFactory beanFactory){
		this.beanFactory = beanFactory;
	}

	/**
	 * 
	 * @param resumeId    redseeds_uid5926602651447886616--5539453846170195170--
	 * 3947120107950566577--3109872304059245568redseeds_uid
	 */
	public void setResumeId(int resumeId){
		this.resumeId = resumeId;
	}

	/**
	 * 
	 * @param useCaseResult    redseeds_uid3396852673844096712-1719641099954046184-
	 * 9177147120086647339-2927047874630281556redseeds_uid
	 */
	public void setUseCaseResult(int useCaseResult){
		this.useCaseResult = useCaseResult;
	}

	/**
	 * 
	 * @param view    redseeds_uid425785020444426841--2834395358441307955-
	 * 5938366840235223818-2093589675409194437redseeds_uid
	 */
	public void setView(IView view){
		this.view = view;
	}

}