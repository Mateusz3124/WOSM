package app.presenter;

import org.springframework.beans.factory.BeanFactory;
import app.model.IService;
import app.view.IView;
import org.springframework.beans.factory.BeanFactoryAware;
import org.springframework.beans.BeansException;

/**
 * @author HomePC
 * @version 1.0
 * @created 19-paŸ-2025 02:00:55
 */
public abstract class AbstractUseCasePresenter extends ViewConferenceListPresenter EditTalkPresenter AddConferencePresenter ViewListOfTalksForAConferencePresenter AddTalkPresenter ShowTalksDetailsPresenter implements BeanFactoryAware {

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
	 * @param invokingPresenter    redseeds_uid-317590208844944090-5566753925774274717-
	 * 1997863596235164201-3281916184791581488redseeds_uid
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
	 * @param result    redseeds_uid3917190803120535312-1731347994406041966--
	 * 6849156000187446333--7445622612833743306redseeds_uid
	 */
	public void resumeUseCase(int result){

	}

	/**
	 * 
	 * @param beanFactory    redseeds_uid-763734107350451459-4940858134531684942-
	 * 4651795172580108510-3710140055267433301redseeds_uid
	 */
	public void setBeanFactory(BeanFactory beanFactory){
		this.beanFactory = beanFactory;
	}

	/**
	 * 
	 * @param resumeId    redseeds_uid-4609288394674864460-2326690393299673721--
	 * 6535203220917708677--258757621462915339redseeds_uid
	 */
	public void setResumeId(int resumeId){
		this.resumeId = resumeId;
	}

	/**
	 * 
	 * @param useCaseResult    redseeds_uid7053786887870212718-7669539204647606901--
	 * 79865986126087747--4290868509589628877redseeds_uid
	 */
	public void setUseCaseResult(int useCaseResult){
		this.useCaseResult = useCaseResult;
	}

	/**
	 * 
	 * @param view    redseeds_uid-8993708501502729665--8312342776055423564-
	 * 1822363792863165150-6130582439569137081redseeds_uid
	 */
	public void setView(IView view){
		this.view = view;
	}

}