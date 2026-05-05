public class Chantilly extends BebidaDecorator {

    public Chantilly(Bebida bebida) {
        super(bebida);
    }

    @Override
    public float getPrecoExtra() {
        return 1.0f;
    }

    @Override
    public String getNomeIngrediente() {
        return "Chantilly";
    }
}

