public final class FisicoTeorico extends Fisico {
    public FisicoTeorico(String nome) {
        super(nome);
    }

    @Override
    public void descricaoDetalahda() {
        System.out.println("O físico teórico usa matemática");
    }


}
