package data;
import model.*;

public class GestionService {

    public void mostrarServicios() {

        RutaGastronomica ruta1 = new RutaGastronomica("Sabores de Puerto Lacustre", 5, 3);
        RutaGastronomica ruta2 = new RutaGastronomica("Cocina de Puerto Montt",4, 3);

        PaseoLacustre paseo1 = new PaseoLacustre("Navegacion Puerto Montt", 5, "Jate" );
        PaseoLacustre paseo2 = new PaseoLacustre("Recorrido Chiloe", 3, "Lancha" );

    Excursion  Excursion1 = new Excursion("Ruta Patrimonio Historico", 3, "Teatro Municipal");
    Excursion excursion2 = new Excursion("Historia de LLanquihue Tour", 5, "Parque Lacustre");

        System.out.println(ruta1.toString());
        System.out.println(ruta2.toString());
        System.out.println(paseo1.toString());
        System.out.println(paseo2.toString());
        System.out.println(Excursion1.toString());
        System.out.println(excursion2.toString());






    }
}
