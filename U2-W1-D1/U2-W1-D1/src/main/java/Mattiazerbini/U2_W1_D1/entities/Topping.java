package Mattiazerbini.U2_W1_D1.entities;

public class Topping extends Item{
    private String nome;

    public Topping(int calorie, double prezzo, String nome) {
        super(calorie, prezzo);
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "Topping{" +
                "nome='" + nome + '\'' +
                ", calorie=" + calorie +
                ", prezzo=" + prezzo +
                '}';
    }
}
