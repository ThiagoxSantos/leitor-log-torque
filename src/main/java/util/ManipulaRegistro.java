package util;

import java.util.List;

import org.apache.log4j.Logger;

import dao.RegistroDAO;
import model.Registro;

public class ManipulaRegistro {
	
	private static Logger logger = Logger.getLogger(ManipulaRegistro.class);
	
	public void cadastraRegistro(List<Registro> listaRegistro) {
		
		logger.info("Serao cadastrados " + listaRegistro.size() + " registros no banco de dados.");
		
		Registro flag;
		int cont = 0;
		
		for(Registro obj: listaRegistro) {
			
			flag = new RegistroDAO().save(obj);
			
			if(flag != null)
			cont++;
		}
		
		logger.info("Foram cadastrados " + cont + " registros no banco de dados.");
		
	}

}
