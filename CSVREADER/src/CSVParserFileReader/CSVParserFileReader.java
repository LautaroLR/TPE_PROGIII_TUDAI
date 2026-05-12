package CSVParserFileReader;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;

public class CSVParserFileReader {
	
	
	

    public static ArrayList<Camion> readC (String filePath) throws IOException {
   
        
        ArrayList<Camion> camiones = new ArrayList<>();
        Camion current = null;
        
        
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String linea;
            int total = 0;
            if ((linea = br.readLine()) != null) {
                total = Integer.parseInt(linea.trim());
            }
            int contador = 0;
            while ((linea = br.readLine()) != null && contador < total) {
                String[] campos = linea.split(";");
                current=lineToCamion(campos);
                camiones.add(current);


                contador++;
            }
        }
        return camiones;
    }
    
    
    public static Camion lineToCamion (String[]currentCamion) {
    	int id = Integer.parseInt(currentCamion[0]);
    	String matricula = currentCamion[1];
    	boolean refrigerado = false;
    	if (Integer.parseInt(currentCamion[2])==1) {
    		refrigerado=true;
    	}
    	int capacidad = Integer.parseInt(currentCamion[3]);
    	
    	return new Camion(id,matricula,refrigerado,capacidad);
    	
    }
    public static ArrayList<Paquete> readP (String filePath) throws IOException {
   
        
        ArrayList<Paquete> paquetes = new ArrayList<>();
        Paquete current = null;
        
        
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String linea;
            int total = 0;
            if ((linea = br.readLine()) != null) {
                total = Integer.parseInt(linea.trim());
            }
            int contador = 0;
            while ((linea = br.readLine()) != null && contador < total) {
                String[] campos = linea.split(";");
                current=lineToPaquete(campos);
                paquetes.add(current);


                contador++;
            }
        }
        return paquetes;
    }
    
    
    public static Paquete lineToPaquete (String[]currentPaquete) {
    	int id = Integer.parseInt(currentPaquete[0]);
    	String codigo = currentPaquete[1];
    	int peso = Integer.parseInt(currentPaquete[2]);
    	boolean alimento = false;
    	if (Integer.parseInt(currentPaquete[3])==1) {
    		alimento=true;
    	}
    	int urgencia = Integer.parseInt(currentPaquete[4]);
    	
    	
    	return new Paquete(id,codigo,peso,alimento,urgencia);
    	
    }








}


