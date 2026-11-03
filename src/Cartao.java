import java.util.ArrayList;
import java.util.List;

public class Cartao {
    private double saldo;
    private double limite;
    private ArrayList<Compra> listaCompras;

    public Cartao(double limite) {
        this.limite = limite;
        this.saldo = limite;
        this.listaCompras = new ArrayList<Compra>();
    }
    public boolean verificarCompra(Compra compra) {
        if (compra.getValor() <= saldo){
            saldo -= compra.getValor();
            listaCompras.add(compra);
            return true;
        }
        return false;
    }

    public double getSaldo() {
        return saldo;
    }

    public double getLimite() {
        return limite;
    }

    public List<Compra> getListaCompras() {
        return listaCompras;
    }
}
