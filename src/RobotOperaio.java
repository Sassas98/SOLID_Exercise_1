class RobotOperaio extends Dipendente {
    public RobotOperaio(String nome, double stipendioBase) {
        super(nome, stipendioBase);
    }

    @Override
    public double calcolaStipendio() {
        return 0;
    }

    @Override
    public void timbraIngresso() {
        throw new RuntimeException("Il robot non timbra");
    }

    @Override
    public void generaReportVendite() {
        throw new RuntimeException("Il robot non genera report vendite");
    }

    @Override
    public void approvaBilancio() {
        throw new RuntimeException("Il robot non approva bilanci");
    }

    @Override
    public void assumiPersona(String persona) {
        throw new RuntimeException("Il robot non assume persone");
    }

    public void avviaAssemblaggio() {
        System.out.println(nome + " sta assemblando pezzi");
    }
}
