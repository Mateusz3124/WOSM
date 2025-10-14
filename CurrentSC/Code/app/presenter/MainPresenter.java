package app.presenter;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.BeanFactoryAware;
import org.springframework.beans.BeansException;

/**
 * @author HomePC
 * @version 1.0
 * @created 14-paü-2025 21:35:41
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
	 * @param beanFactory    redseeds_uid3248432738557321007-6549369506182135149-
	 * 8303893829911654016-140911141869340582redseeds_uid
	 */
	public void setBeanFactory(BeanFactory beanFactory){
		this.beanFactory = beanFactory;
	}

}