package app.model;


/**
 * @author HomePC
 * @version 1.0
 * @created 14-paü-2025 21:35:41
 */
public class ServiceFactory {

	private static void service = newServiceImpl();



	public void finalize() throws Throwable {

	}

	private ServiceFactory(){

	}

	public static IService getService(){
		return service;
	}

}