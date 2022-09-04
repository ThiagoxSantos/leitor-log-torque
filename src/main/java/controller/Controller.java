package controller;

import java.util.List;
import java.util.Scanner;

import org.apache.log4j.Logger;

import file.csvFileReader;
import model.Registro;
import util.ManipulaRegistro;

public class Controller {

	public void processo() {

		Logger logger = Logger.getLogger(Controller.class);

		List<Registro> listRegistro = new csvFileReader().getRegistrosCSV();
		int cont = 1;

		for (Registro rgst : listRegistro) {
			//System.out.println("-----------------------_" + cont + "º_Registro_-----------------------");
			logger.info(rgst.toString());
//			logger.info("Data do registro: " + rgst.getDataDispositivo());
//			logger.info(" / Velocidade: " + rgst.getVelocidade());
//			logger.info(" / RPM: " + rgst.getRpmMotor());
//			logger.info(" / Temperatura radiador: " + rgst.getTempLiqRadiador());
//			logger.info(" / Temperatura intake: " + rgst.getTempIntake());
//			logger.info(" / Temperatura ambiente: " + rgst.getTempAmbiente());
//			logger.info(" / Pressao turbo: " + rgst.getPressaoTurbo());
//			logger.info(" / TPS: " + rgst.getPosicaoBorboleta());
//			logger.info(" / % Etanol: " + rgst.getEtanolCombustivel());
//			logger.info(" / Nivel tanque: " + rgst.getNivelCombustivel());
//			logger.info(" / Bateria: " + rgst.getVoltagem());
//			System.out.println("--------------------------------------------------------------");
			cont++;
		}

		logger.info("######################################################");
		logger.info("Deseja inserir os " + listRegistro.size() + " registros no banco de dados ?");
		logger.info("1 - Sim");
		logger.info("2 - Nao");
		logger.info("######################################################");

		Scanner teclado = new Scanner(System.in);
		int x = teclado.nextInt();

		switch (x) {

		case 1:
			logger.info("Opcao 1 selecionada, inciando processo de cadastro");
			new ManipulaRegistro().cadastraRegistro(listRegistro);
			logger.info("Fim do processo de cadastro!");
			teclado.close();
			break;

		case 2:
			logger.info("Opcao 2 selecionada, encerrando aplicacao...");
			teclado.close();
			break;

		default:
			System.out.println("Informe um valor valido.");
		}

	}

}
