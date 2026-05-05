public class CasetaPeaje {
    private int numeroCaseta;
    private String nombreAutopista;
    private double totalCobrado;
    private double valorParticular = 100;
    private double valorCargaLiviana = 200;
    private double valorCarga = 500;
    private double valorMoto = 75;
    private static int cantidadCasetas;

    public CasetaPeaje(String pNombreAutopista) {
        cantidadCasetas++;
        numeroCaseta = cantidadCasetas;
        nombreAutopista = pNombreAutopista;
    }

    public void cobrarPeaje(Vehiculo obj) {
        switch (obj.getTipo().toLowerCase()) {
            case "particular":
                totalCobrado += valorParticular;
                break;
            case "carga liviana":
                totalCobrado += valorCargaLiviana;
                break;
            case "carga":
                totalCobrado += valorCarga;
                break;
            case "moto":
                totalCobrado += valorMoto;
                break;
        }
    }

    public double getTotalCobrado() {
        return totalCobrado;
    }

    public static int getCantidadDeCasetasPeaje() {
        return cantidadCasetas;
    }

    public String toString() {
        return "Caseta de Peaje número: " + numeroCaseta + "\n" + "Autopista= " + nombreAutopista + "\n" + "Total Cobrado= " + totalCobrado + "\n";
    }
}