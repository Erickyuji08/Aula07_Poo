public class Biologo extends Cientista{

    private Biologos subArea;

    public Biologo(String nome, Biologos subArea) {
        super(nome, "Biologia");
        this.subArea = subArea;
    }

    @Override
    public void descricao() {
        System.out.println("O biólogo estuda a vida.");

    }

    @Override
    public void descricaoDetalahda() {
        switch (this.subArea){
            case micrologista -> System.out.println("Estudo fungos");
            case botanico -> System.out.println("Estuda plantas");
            case paleontologo -> System.out.println("Estuda fósseis");
        }
    }
}
