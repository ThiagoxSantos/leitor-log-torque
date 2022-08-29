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
			// System.out.println(rgst.toString());
			System.out.print("Data do registro: " + rgst.getDataDispositivo());
			System.out.print(" / Velocidade: " + rgst.getVelocidade());
			System.out.print(" / RPM: " + rgst.getRpmMotor());
			System.out.print(" / Temperatura radiador: " + rgst.getTempLiqRadiador());
			System.out.print(" / Temperatura intake: " + rgst.getTempIntake());
			System.out.print(" / Temperatura ambiente: " + rgst.getTempAmbiente());
			System.out.print(" / Pressao turbo: " + rgst.getPressaoTurbo());
			System.out.print(" / TPS: " + rgst.getPosicaoBorboleta());
			System.out.print(" / % Etanol: " + rgst.getEtanolCombustivel());
			System.out.print(" / Nivel tanque: " + rgst.getNivelCombustivel());
			System.out.println(" / Bateria: " + rgst.getVoltagem());
//			System.out.println("--------------------------------------------------------------");
			cont++;
		}

		System.out.println("######################################################");
		System.out.println("Deseja inserir os " + listRegistro.size() + " registros no banco de dados ?");
		System.out.println("1 - Sim");
		System.out.println("2 - Nao");
		System.out.println("######################################################");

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
