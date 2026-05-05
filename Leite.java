public class Leite extends BebidaDecorator {

    public Leite(Bebida bebida) {
        super(bebida);
    }

    @Override
    public float getPrecoExtra() {
        return 1.5f;
    }

    @Override
    public String getNomeIngrediente() {
        return "Leite";
    }
}
