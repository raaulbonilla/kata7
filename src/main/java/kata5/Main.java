package kata5;

public class Main {

	static void main(String[] args) throws Exception {
		Webservice webservice = new Webservice(args[0], args[1], args[2], Integer.parseInt(args[3]), args[4]);
		webservice.start();
	}
}
