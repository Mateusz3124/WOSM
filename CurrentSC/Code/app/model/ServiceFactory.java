package app.model;

/**
 * @author vizi
 * @version 1.0
 * @created 19-paü-2025 00:23:09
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