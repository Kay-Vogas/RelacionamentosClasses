package view.interfaceAplicacation;

public class Trabalho implements IAvaliacao {

    private double notaConteudo;
    private double notaApresentacao;

    public Trabalho(double notaConteudo, double notaApresentacao) {
        this.notaConteudo = notaConteudo;
        this.notaApresentacao = notaApresentacao;
    }

    @Override
    public void avaliar() {
        System.out.println((notaConteudo * 0.7) + (notaApresentacao * 0.3));
    }
}
