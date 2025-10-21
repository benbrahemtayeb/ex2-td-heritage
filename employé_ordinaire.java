import java.util.Scanner;
public class employé_ordinaire extends Employe{
    private double tarifHoraire;
    private double heures;
    public employé_ordinaire(String nom) {
        super(nom);
    }
    public employé_ordinaire(String nom, double tarifHoraire, double heures) {
        super(nom);
        this.tarifHoraire = tarifHoraire;
        this.heures = heures;
    }
    public void setInfosSalaire() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Tarif horaire de " + getNom() + ": ");
        tarifHoraire=sc.nextDouble();
        System.out.print("Nombre d'heures travaillées: ");
        heures=sc.nextDouble();
    }
    public double getSalaire() {
        double salaire;
        if (heures <= 39)
            salaire = heures * tarifHoraire;
        else
            salaire = 39 * tarifHoraire + (heures - 39) * tarifHoraire * 1.3;
        return salaire;
    }
}

