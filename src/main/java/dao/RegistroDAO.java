package dao;

import javax.persistence.EntityManager;

import org.apache.log4j.Logger;

import connection.ConnectionFactory;
import model.Registro;

public class RegistroDAO {

	private static Logger logger = Logger.getLogger(RegistroDAO.class);

	public Registro save(Registro rgst) {

		EntityManager db = new ConnectionFactory().getConnection();

		try {
			
			db.getTransaction().begin();
			
			rgst.setDataDispositivo(rgst.getDataDispositivo().minusHours(3));

			db.persist(rgst);

			db.getTransaction().commit();
			
			logger.debug("Registro inserido na base de dados!");
			
			return rgst;

		} catch (Exception e) {
			db.getTransaction().rollback();
			logger.error("Erro durante insert do registro no banco de dados. Detalhes: " + e);
			return null;
		} finally {
			db.close();
		}

	}
}
