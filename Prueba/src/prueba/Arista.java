
package prueba;

public class Arista {
    private String desde;
    private String hasta;
    private int costo;
    public Arista( String d, String h, int c )
    {
        desde = d;
        hasta = h;
        costo = c;
    }
    public String toString()
    {
        return "("+desde+","+hasta+","+costo+") ";
    }
}
