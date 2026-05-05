public class Cafe implements Bebida {

    @Override
    public float getCusto() {
        return 5.0f; // preço base do café
    }

    @Override
    public String getDescricao() {
        return "Café";
    }
}

