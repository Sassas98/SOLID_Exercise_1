import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

class OrdineManager {
    private final List<String> prodotti = new ArrayList<>();
    private final List<Double> prezzi = new ArrayList<>();
    private String tipoPagamento;
    private String emailCliente;
    private boolean clientePremium;

    public void aggiungiProdotto(String nome, double prezzo) {
        prodotti.add(nome);
        prezzi.add(prezzo);
    }

    public void setTipoPagamento(String tipoPagamento) {
        this.tipoPagamento = tipoPagamento;
    }

    public void setEmailCliente(String emailCliente) {
        this.emailCliente = emailCliente;
    }

    public void setClientePremium(boolean clientePremium) {
        this.clientePremium = clientePremium;
    }

    public double calcolaTotale() {
        double totale = 0;

        for (double prezzo : prezzi) {
            totale += prezzo;
        }

        if (clientePremium) {
            totale = totale * 0.9;
        }

        if (totale > 100) {
            totale -= 5;
        }

        return totale;
    }

    public void processaOrdine() {
        double totale = calcolaTotale();

        if (tipoPagamento.equals("CARTA")) {
            System.out.println("Pagamento con carta di " + totale + " euro");
        } else if (tipoPagamento.equals("PAYPAL")) {
            System.out.println("Pagamento con PayPal di " + totale + " euro");
        } else if (tipoPagamento.equals("BONIFICO")) {
            System.out.println("Pagamento con bonifico di " + totale + " euro");
        } else {
            throw new RuntimeException("Metodo di pagamento non supportato");
        }

        try(FileWriter writer = new FileWriter("ordine.txt", true)) {
            writer.write("Cliente: " + emailCliente + "\n");
            writer.write("Prodotti: " + prodotti + "\n");
            writer.write("Totale: " + totale + "\n");
            writer.write("Pagamento: " + tipoPagamento + "\n\n");
            writer.close();
        } catch (IOException e) {
            throw new RuntimeException("Errore salvataggio ordine");
        }

        if (emailCliente != null && !emailCliente.isEmpty()) {
            System.out.println("Invio email di conferma a " + emailCliente);
        }
    }
}



