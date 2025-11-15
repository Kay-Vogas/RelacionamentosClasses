package view.composicao;

public class Aluno {

    public Aluno(){
        Boletim boletim = new Boletim(11111);
        System.out.println("Boletim criado com sucesso! "+boletim.getCodigoBoletim());
    }
}
