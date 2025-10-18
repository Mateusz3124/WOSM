package app.presenter;
import org.springframework.beans.factory.BeanFactory;
import app.model.IService;
import app.view.IView;
import org.springframework.beans.factory.BeanFactoryAware;
import org.springframework.beans.BeansException;

/**
 * @author vizi
 * @version 1.0
 * @created 19-paŸ-2025 00:23:09
 */
public abstract class AbstractUseCasePresenter implements BeanFactoryAware {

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
	 * @param invokingPresenter    redseeds_uid-8221900955021032656-
	 * 7731671762986271235-8318885933245529335--6720681883045779653redseeds_uid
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
	 * @param result    redseeds_uid5726127235375401852-714978553409082501-
	 * 8469133640471995259-7828602039674387711redseeds_uid
	 */
	public void resumeUseCase(int result){

	}

	/**
	 * 
	 * @param beanFactory    redseeds_uid7469997819314241094--72104197960399787--
	 * 7870030671632903336--3470828979536028367redseeds_uid
	 */
	public void setBeanFactory(BeanFactory beanFactory){
		this.beanFactory = beanFactory;
	}

	/**
	 * 
	 * @param resumeId    redseeds_uid7564022619017989848--3101914092818214033-
	 * 967937014025080820-7810637790727900500redseeds_uid
	 */
	public void setResumeId(int resumeId){
		this.resumeId = resumeId;
	}

	/**
	 * 
	 * @param useCaseResult    redseeds_uid2445636753216409522-1889473507214172404-
	 * 7753437382776071768--6472362724182688823redseeds_uid
	 */
	public void setUseCaseResult(int useCaseResult){
		this.useCaseResult = useCaseResult;
	}

	/**
	 * 
	 * @param view    redseeds_uid-7373502662433268026--3870878705001357711--
	 * 8597282256418674921--1355861043765711298redseeds_uid
	 */
	public void setView(IView view){
		this.view = view;
	}

}