package com.edu.uptc.persistenceworkshop.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Objects;
import java.util.Properties;

public class Config {
	
	private static Config config;
	
	private String pathFiles;
	private String nameFileCSV;
	private String nameFileJson;
	private String nameFileXML;
	private String nameFileSer;
	private int maxVehicles;
	
	private Properties properties;
	
	private Config() {
		this.properties = new Properties();
		try (FileInputStream entrada = new FileInputStream("resources/config/appconfig.properties")) {
			properties.load(entrada);
			this.pathFiles = properties.getProperty("app.config.path.files");
			this.nameFileCSV = properties.getProperty("app.config.path.file.name.csv");
			this.nameFileJson = properties.getProperty("app.config.path.file.name.json");
			this.nameFileXML = properties.getProperty("app.config.path.file.name.xml");
			this.nameFileSer = properties.getProperty("app.config.path.file.name.serialized");
			String limit = properties.getProperty("app.config.max.vehicles");
	        this.maxVehicles = Integer.parseInt(limit);
	            
		} catch (IOException ex) {
			System.err.println("Ruta de archivos no encontrada: " + ex.getMessage());
		}
	}
	
	public static Config getInstance() {
		if (Objects.isNull(config)) {
			config = new Config();
		}
		return config;
	}
	
	public String getPathFiles() {
		return pathFiles;
	}

	public void setPathFiles(String pathFiles) {
		this.pathFiles = pathFiles;
	}

	public String getNameFileCSV() {
		return nameFileCSV;
	}

	public void setNameFileCSV(String nameFileCSV) {
		this.nameFileCSV = nameFileCSV;
	}

	public String getNameFileJson() {
		return nameFileJson;
	}

	public void setNameFileJson(String nameFileJson) {
		this.nameFileJson = nameFileJson;
	}

	public String getNameFileXML() {
		return nameFileXML;
	}

	public void setNameFileXML(String nameFileXML) {
		this.nameFileXML = nameFileXML;
	}

	public String getNameFileSer() {
		return nameFileSer;
	}

	public void setNameFileSer(String nameFileSer) {
		this.nameFileSer = nameFileSer;
	}

	public int getMaxVehicles() {
		return maxVehicles;
	}

	public void setMaxVehicles(int maxVehicles) {
		this.maxVehicles = maxVehicles;
	}
	
	
}
