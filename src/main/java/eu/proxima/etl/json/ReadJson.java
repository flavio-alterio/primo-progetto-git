package eu.proxima.etl.json;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import eu.proxima.etl.tab.Dto;
import jakarta.transaction.Transaction;

public class ReadJson {
	public static List<Dto> readJson() throws Exception {
		String nomiFile = "json.txt";

		Gson gson = new GsonBuilder().create();
		List<Dto> tr = new ArrayList<>();
		
		Dto[] a = gson.fromJson(new FileReader(nomiFile), Dto[].class);

		for (Dto s : a) {
			tr.add(s);
			System.out.println(s);
		}
		return tr;



	}

}
