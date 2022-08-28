package controller;

import java.util.List;

import file.csvFileReader;
import model.Registro;

public class Controller {
	
	public void processo() {
		
		List<Registro> listRegistro = new csvFileReader().getRegistrosCSV();
		int cont = 1;
		
		for (Registro rgst : listRegistro) {
			System.out.println("-----------------------_" + cont + "º_Registro_-----------------------");
			System.out.println(rgst.toString());
//			System.out.println("Data do registro: " + rgst.getDataDispositivo());
//			System.out.println("Velocidade: " + rgst.getVelocidade());
//			System.out.println("RPM: " + rgst.getRpmMotor());
//			System.out.println("Temperatura radiador: " + rgst.getTempLiqRadiador());
//			System.out.println("Temperatura intake: " + rgst.getTempIntake());
//			System.out.println("Temperatura ambiente: " + rgst.getTempAmbiente());
//			System.out.println("Pressao turbo: " + rgst.getPressaoTurbo());
//			System.out.println("TPS: " + rgst.getPosicaoBorboleta());
//			System.out.println("% Etanol: " + rgst.getEtanolCombustivel());
//			System.out.println("Nivel tanque: " + rgst.getNivelCombustivel());
//			System.out.println("Bateria: " + rgst.getVoltagem());
//			System.out.println("--------------------------------------------------------------");
			cont++;
		}
		
	}

}
