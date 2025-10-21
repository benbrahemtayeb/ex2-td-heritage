import java.util.Scanner;
public class commerciaux extends Employe{
    private double fixe;
    private double chiffreAffaires;
    public commerciaux(String nom, double fixe, double chiffreAffaires) {
        super(nom);
        this.fixe = fixe;
        this.chiffreAffaires = chiffreAffaires;
    }

    public void setInfosSalaire() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Salaire fixe de " + getNom() + ": ");
        fixe=sc.nextDouble();
        System.out.print("Chiffre d'affaires de la semaine: ");
        chiffreAffaires=sc.nextDouble();
    }

    public double getSalaire() {
        return fixe+0.01*chiffreAffaires;
    }
}


