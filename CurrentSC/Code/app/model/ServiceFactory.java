package app.model;


/**
 * @author HomePC
 * @version 1.0
 * @created 19-paü-2025 02:00:57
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