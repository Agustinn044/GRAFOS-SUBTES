
package prueba;

public class ColaEstatica implements Cola {
    private Object vec[];
    private int contador;
    private int frente;
    private int fondo;
    public ColaEstatica(int n)
    {
        vec = new Object[n];
        contador = 0;
        frente = 0;
        fondo = n-1;
    }
    public Object verFrente()
    {
        return vec[frente];
    }
    public boolean esVacia()
    {
        return contador == 0;
    }
    public void agregar(Object x)
    {
        if (contador < vec.length)
        {
            if (fondo == vec.length-1)
                fondo = 0;
            else
                fondo++;
            vec[fondo] = x;
            contador++;
        }
    }
    public void remover()
    {
        if (frente == vec.length-1)
            frente = 0;
        else
            frente++;
        contador--;
    }

}