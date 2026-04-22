class Dipendente {
    protected String nome;
    protected double stipendioBase;

    public Dipendente(String nome, double stipendioBase) {
        this.nome = nome;
        this.stipendioBase = stipendioBase;
    }

    public double calcolaStipendio() {
        return stipendioBase;
    }

    public void timbraIngresso() {
        System.out.println(nome + " ha timbrato ingresso");
    }

    public void generaReportVendite() {
        System.out.println(nome + " ha generato il report vendite");
    }

    public void approvaBilancio() {
        System.out.println(nome + " ha approvato il bilancio");
    }

    public void assumiPersona(String persona) {
        System.out.println(nome + " ha assunto " + persona);
    }
}