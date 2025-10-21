public class Paie {
    public static void main(String[] args) {
        Employe[] employes = new Employe[5];
        employes[0] = new employé_ordinaire("Ali");
        employes[0].setInfosSalaire();
        employes[1] = new employé_responsable("Fatma");
        employes[1].setInfosSalaire();
        employes[2] = new commerciaux("Abdelkader", 600, 10000);
        employes[3] = new commerciaux("Sami", 500, 8000);
        employes[4] = new commerciaux("Hlima", 550, 12000);
        System.out.println("\n--- Salaires: ---");
        for (int i=0;i<employes.length;i++) {
            System.out.println(employes[i].getNom() + " gagne " + employes[i].getSalaire() + " D");
        }
    }
}
