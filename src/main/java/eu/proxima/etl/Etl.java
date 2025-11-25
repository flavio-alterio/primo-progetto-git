package eu.proxima.etl;

import java.io.FileNotFoundException;

import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import eu.proxima.etl.dao.DtoDao;
import eu.proxima.etl.json.ReadJson;
import eu.proxima.etl.tab.Dto;
import eu.proxima.etl.util.Hibernate;
import jakarta.transaction.Synchronization;

public class Etl {
	public static void main(String[] args) throws Exception {

		ReadJson read = new ReadJson();
		List<Dto> dtos = read.readJson();
		
		
			
		DtoDao dao = new DtoDao();
		dao.saveAll(dtos);
		List<String> tags = Arrays.asList("pippo", "cocco");

//		Dto dto = new Dto(
//		    "T-20250101-9925",   // extId
//		    "CUST-001",          // customerId
//		    "M-FOOD-01",         // merchantId
//		    9200,                // amountMinor
//		    "EUR",               // currency
//		    "2025-01-01T09:42:11Z", // eventTime
//		    "APPROVED",          // status
//		    "POS",               // channel
//		    tags                 // tags
//		);
//		dao.save(dto);
//		dao.update(dto);
		
//		Dto dtoDaModificare = dao.getByamountMinor(9200);
//		dtoDaModificare.setAmountMinor(3333);
//		Dto dtoDaModificare = dao.getByamountMinor(3333);
		
//		dao.update(dtoDaModificare);
		dao.queryNorm("CUST-003", "2025-01-03T16:22:05Z", "2025-01-10T08:20:00Z");

	}

}
