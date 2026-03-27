public final class FisicoExperimental extends Fisico{

    public FisicoExperimental(String nome) {
        super(nome);
    }

    @Override
    public void descricaoDetalahda() {
        System.out.println("O físico experimental tabalha em laboratório");

    }
}
