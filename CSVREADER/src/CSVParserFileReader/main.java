package CSVParserFileReader;
import java.util.List;
import java.io.IOException;
import java.util.ArrayList;

public class main {

	public static void main(String[] args) throws IOException {
		
		ArrayList<Camion> output = CSVParserFileReader.read("C:\\Users\\LLR_l\\Desktop\\TPE PROGRAMACION III\\camiones.csv");
		
		
		for (Camion c:output) {
			System.out.println(c.toString());
		}
		
		
	}

}
