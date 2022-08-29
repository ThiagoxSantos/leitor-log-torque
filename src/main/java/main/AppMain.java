package main;

import org.apache.log4j.Logger;

import controller.Controller;

public class AppMain {

	private static Logger logger = Logger.getLogger(AppMain.class);

	public static void main(String[] args) {

		try {
			logger.info("Inicio Processo");
			
			new Controller().processo();
			
			System.exit(0);
			
			logger.info("Fim Processo");
		} catch (Exception e) {
			logger.error("Erro na execucao: " + e);
			System.exit(0);
		}
	}

}
