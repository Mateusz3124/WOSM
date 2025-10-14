package app.presenter;

import nextapp.echo.app.ApplicationInstance;
import nextapp.echo.webcontainer.WebContainerServlet;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;
import app.view.ViewImpl;

/**
 * @author HomePC
 * @version 1.0
 * @created 14-paü-2025 21:35:40
 */
public class MainApplicationServlet extends WebContainerServlet {

	public MainApplicationServlet(){

	}

	public void finalize() throws Throwable {
		super.finalize();
	}

	public ApplicationInstance newApplicationInstance(){
		WebApplicationContext context = (WebApplicationContext) WebApplicationContextUtils.getWebApplicationContext(getServletContext());
		ViewImpl mainApp = (ViewImpl) context.getBean("view");
		return (ApplicationInstance) mainApp;
	}

}