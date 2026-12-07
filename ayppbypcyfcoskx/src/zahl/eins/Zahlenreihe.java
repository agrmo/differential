package zahl.eins;

public class Zahlenreihe {

    // Mache eine Liste von Zahlen zwischen von und bis. Der
    // regelmäßige Abstand zwischen zwei Zahlen ist deshalb
    // (abs(von-bis)/anzahl).
    //
    // Die Liste fängt mit Null an und enthält das Ende nicht.
    //
    // d.i.
    //
    // [von, ..., bis)
    public static double[] reihe(double von, double bis, int anzahl) {

	double abstand = Math.abs(von-bis)/anzahl;
	double[] reihe = new double[anzahl];

	for (int i = 0; i < anzahl; i++) {
	    reihe[i] = i * abstand + von;
	}

	return reihe;
    }
}
