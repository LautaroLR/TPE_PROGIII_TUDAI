package CSVParserFileReader;
import java.util.List;
import java.io.IOException;
import java.util.ArrayList;

public class main {

	public static void main(String[] args) throws IOException {
		
		ArrayList<Camion> output = CSVParserFileReader.readC("C:\\\\Users\\\\Ferna\\\\Desktop\\\\tpe\\\\TPE_PROGIII_TUDAI\\\\camiones.csv");
		
		ArrayList<Paquete> output2 = CSVParserFileReader.readP("C:\\\\Users\\\\Ferna\\\\Desktop\\\\tpe\\\\TPE_PROGIII_TUDAI\\\\paquetes.csv");
		
		for (Camion c:output) {
			System.out.println(c.toString());
		}
		
		for (Paquete p:output2) {
			System.out.println(p.toString());
		}
		
	}

}
