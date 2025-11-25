package eu.proxima.etl.dao;

import java.util.List;
import java.util.Optional;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import eu.proxima.etl.tab.Dto;
import eu.proxima.etl.util.Hibernate;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;


public class DtoDao implements GenericDAO<Dto> {

	    private final Session hibernate = Hibernate.getSessionFactory().openSession();



		@Override
	    public Optional<Dto> get(int id) {
	        return Optional.ofNullable(hibernate.find(Dto.class, id));
	    }

	    @Override
	    public List<Dto> getAll() {
	        return hibernate.createQuery("SELECT c FROM Dto c", Dto.class).getResultList();
	    }

	    @Override
	    public void save(Dto Dto) {
	        EntityTransaction transaction = null;
	        try {
	            transaction = hibernate.beginTransaction();
	            hibernate.persist(Dto);
	            transaction.commit();
	        } catch (Exception e) {
	            if (transaction != null && transaction.isActive()) {
	                transaction.rollback();
	            }
	            e.printStackTrace();
	        }
	    }

	    @Override
	    public void update(Dto Dto) {
	        EntityTransaction transaction = null;
	        try {
	            transaction = hibernate.beginTransaction();
	            hibernate.merge(Dto);
	            transaction.commit();
	        } catch (Exception e) {
	            if (transaction != null && transaction.isActive()) {
	                transaction.rollback();
	            }
	            e.printStackTrace();
	        }
	    }

	    @Override
	    public void delete(Dto Dto) {
	        EntityTransaction transaction = null;
	        try {
	            transaction = hibernate.beginTransaction();
	            hibernate.remove(hibernate.contains(Dto) ? Dto : hibernate.merge(Dto));
	            transaction.commit();
	        } catch (Exception e) {
	            if (transaction != null && transaction.isActive()) {
	                transaction.rollback();
	            }
	            e.printStackTrace();
	        }
	    }

		@Override
		public void saveAll(List<Dto> dtos) {
			EntityTransaction transaction = null;
			try {
				for (Dto dto : dtos) {
					Transaction tr = hibernate.beginTransaction();
					hibernate.merge(dto);
					tr.commit();
					System.out.println(dto);
				}
	        } catch (Exception e) {
	            transaction.rollback();
	            e.printStackTrace();
	        }
			
		}
		public Dto getByamountMinor(int amountMinor){
			 TypedQuery<Dto> query = hibernate.createQuery("FROM Dto WHERE amountMinor = :amountMinor",Dto.class);
			 query.setParameter("amountMinor", amountMinor);
			 try {
				Dto result = query.getSingleResult();
				return result;
			} catch (Exception e) {
				return null;
			}
			 
		}
		public void queryNorm(String customerId, String inizio, String fine) {
			Transaction tr = hibernate.beginTransaction();
			String query = "SELECT d FROM  Dto d WHERE d.customerId = :customerId AND d.eventTime BETWEEN :inizio AND :fine";
			List<Dto> lista = hibernate.createQuery(query, Dto.class)
					.setParameter("customerId", customerId)
					.setParameter("inizio", inizio)
					.setParameter("fine", fine)
					.getResultList();
			for (Dto dto : lista) {
				System.out.println(dto);
			}
			
		}
		
}
