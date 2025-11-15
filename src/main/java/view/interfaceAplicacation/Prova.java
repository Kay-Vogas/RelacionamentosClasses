package view.interfaceAplicacation;

public class Prova implements IAvaliacao{

    private int acertos;
    private int totalQuestoes;

    public Prova(int acertos, int totalQuestoes) {
        this.acertos = acertos;
        this.totalQuestoes = totalQuestoes;
    }

    @Override
    public void avaliar() {
        System.out.println((double)acertos/totalQuestoes * 10.0);
    }
}
