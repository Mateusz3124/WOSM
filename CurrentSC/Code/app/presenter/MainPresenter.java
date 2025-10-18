package app.presenter;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.BeanFactoryAware;
import org.springframework.beans.BeansException;

/**
 * @author vizi
 * @version 1.0
 * @created 19-paü-2025 00:23:09
 */
public class MainPresenter implements BeanFactoryAware {

	private BeanFactory beanFactory;

	public MainPresenter(){

	}

	public void finalize() throws Throwable {

	}

	/**
	 * 
	 * @param beanFactory    redseeds_uid6582342876841142117--4346466930260967279--
	 * 3428239294652177621--876990194497539956redseeds_uid
	 */
	public void setBeanFactory(BeanFactory beanFactory){
		this.beanFactory = beanFactory;
	}

}