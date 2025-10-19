package app.presenter;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.BeanFactoryAware;
import org.springframework.beans.BeansException;

/**
 * @author HomePC
 * @version 1.0
 * @created 19-paü-2025 02:00:57
 */
public class MainPresenter implements BeanFactoryAware {

	private BeanFactory beanFactory;
	private ViewConferenceListPresenter viewConferenceListPresenter;
	private AddConferencePresenter addConferencePresenter;

	public MainPresenter(){

	}

	public void finalize() throws Throwable {

	}

	public void invokeAddConference(){
		addConferencePresenter = (AddConferencePresenter) beanFactory.getBean(addConferencePresenter);
		addConferencePresenter.invoke(null);
	}

	public void invokeViewConferenceList(){
		viewConferenceListPresenter = (ViewConferenceListPresenter) beanFactory.getBean(viewConferenceListPresenter);
		viewConferenceListPresenter.invoke(null);
	}

	/**
	 * 
	 * @param beanFactory    redseeds_uid-3264722576997838674-8279351214448687115--
	 * 304282531880749394-1124292421976672177redseeds_uid
	 */
	public void setBeanFactory(BeanFactory beanFactory){
		this.beanFactory = beanFactory;
	}

}