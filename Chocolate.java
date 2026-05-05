public class Chocolate extends BebidaDecorator {

    public Chocolate(Bebida bebida) {
        super(bebida);
    }

    @Override
    public float getPrecoExtra() {
        return 2.0f;
    }

    @Override
    public String getNomeIngrediente() {
        return "Chocolate";
    }
}

