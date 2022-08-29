package db;

import java.time.LocalDateTime;

import javax.persistence.EntityManager;

import connection.ConnectionFactory;
import model.Registro;

public class ConexaoHibernateMySQL {
	
	public static void main(String[] args) {
		try {
		EntityManager em = new ConnectionFactory().getConnection();
		
		em.getTransaction().begin();
		
		Registro rg = new Registro();
		rg.setDataDispositivo(LocalDateTime.now().minusHours(3));
		
		em.persist(rg);
		
		em.getTransaction().commit();
		em.close();
		
		
		} catch(Exception e) {
			e.printStackTrace();
		}
		  }

}
