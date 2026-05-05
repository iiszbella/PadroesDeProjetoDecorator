public abstract class BebidaDecorator implements Bebida {

    private Bebida bebida;

    public BebidaDecorator(Bebida bebida) {
        this.bebida = bebida;
    }

    public Bebida getBebida() {
        return bebida;
    }

    public void setBebida(Bebida bebida) {
        this.bebida = bebida;
    }

    public abstract float getPrecoExtra();
    public abstract String getNomeIngrediente();

    @Override
    public float getCusto() {
        return this.bebida.getCusto() + this.getPrecoExtra();
    }

    @Override
    public String getDescricao() {
        return this.bebida.getDescricao() + " + " + this.getNomeIngrediente();
    }
}

