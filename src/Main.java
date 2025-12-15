import java.util.Scanner;

public class Main
{
    static String[][] secteurs = new String[5][3];
    static String[][] associations = new String[10][3];
    static int nbAssociations;
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        int choix = 0;
        RemplirTableaux();
        do
        {
            do
            {
                System.out.println("1 : Afficher les associations");
                System.out.println("2 : Budget restant");
                System.out.println("3 : Insérer une nouvelle subvention");
                System.out.println("0 : Quitter le programme");
                System.out.print("Votre choix : ");
                choix = input.nextInt();

            }while(choix < 0 || choix > 3);

            switch(choix)
            {
                case 1 :

    System.out.println("Nom\t\t\t\tSecteur\t\t\tMontant");
    for (int i = 0; i < nbAssociations; i++)
    {
        System.out.println(associations[i][0] + "\t\t" + secteurs[i][1] + "\t\t" + associations[i][2]);
    }
                    break;
                case 2 :

    System.out.println("Secteur\t\t\tBudget restant");
    for (int i = 0; i < secteurs.length; i++)
    {
        double budgetTotal = Double.parseDouble(secteurs[i][2]);
        double totalPercu = 0;
        
        for (int j = 0; j < nbAssociations; j++)
        {
            if (associations[j][1] == i)
            {
                totalPercu = totalPercu + Double.parseDouble(associations[j][2]);
            }
        }
        
        double budgetRestant = budgetTotal - totalPercu;
        System.out.println(secteurs[i][1] + "\t\t" + budgetRestant);
    }
                    break;
                case 3 :

    if (nbAssociations != 10)
    {
        int numSecteur;
        double montant;
        boolean trouve = false;
        String nomAssociation;
        
        System.out.print("Nom de l'association : ");
        nomAssociation = input.nextLine();
        
        do
        {
            System.out.print("Numéro du secteur : ");
            numSecteur = input.nextInt();
            
            for (int i = 0; i < secteurs.length; i++)
            {
                if (secteurs[i][0] == numSecteur)
                {
                    trouve = true;
                    break;
                }
            }
            
            if (!trouve)
            {
                System.out.println("Secteur inexistant");
            }
        } while (!trouve);
        
        System.out.print("Montant de la subvention : ");
        montant = input.nextDouble();
        
        double budgetTotal = Double.parseDouble(secteurs[numSecteur][2]);
        double totalPercu = 0;
        
        for (int i = 0; i < nbAssociations; i++)
        {
            if (Integer.parseInt(associations[i][1]) == numSecteur)
            {
                totalPercu = totalPercu + Double.parseDouble(associations[i][2]);
            }
        }
        
        double budgetRestant = budgetTotal - totalPercu;
        
        associations[nbAssociations][0] = nomAssociation;
        associations[nbAssociations][1] = String.valueOf(numSecteur);
        associations[nbAssociations][2] = String.valueOf(montant);
        nbAssociations++;
        System.out.println("Subvention ajoutée avec succès");
    }
    else
    {
        System.out.println("Impossible d'ajouter une subvention");
    }
                    break;
                case 0 :
                    System.out.println("FIN DU PROGRAMME");
                    break;
            }
        }while(choix!=0);
    }

    public static void RemplirTableaux()
    {
        secteurs[0][0] = "1";
        secteurs[0][1] = "Santé";
        secteurs[0][2] = "150000";

        secteurs[1][0] = "2";
        secteurs[1][1] = "Sport";
        secteurs[1][2] = "85000";

        secteurs[2][0] = "3";
        secteurs[2][1] = "Culture";
        secteurs[2][2] = "60000";

        secteurs[3][0] = "4";
        secteurs[3][1] = "Ecole";
        secteurs[3][2] = "200000";

        secteurs[4][0] = "5";
        secteurs[4][1] = "Divers";
        secteurs[4][2] = "120000";

        associations[0][0] = "Association n°1";
        associations[0][1] = "0"; // Santé
        associations[0][2] = "20000";

        associations[1][0] = "Association n°2";
        associations[1][1] = "1"; // Sport
        associations[1][2] = "15000";

        associations[2][0] = "Association n°3";
        associations[2][1] = "2"; // Culture
        associations[2][2] = "18000";

        associations[3][0] = "Association n°4";
        associations[3][1] = "3"; // Ecole
        associations[3][2] = "25000";

        associations[4][0] = "Association n°5";
        associations[4][1] = "1"; // Sport
        associations[4][2] = "12000";

        associations[5][0] = "Association n°6";
        associations[5][1] = "0"; // Santé
        associations[5][2] = "30000";

        associations[6][0] = "Association n°7";
        associations[6][1] = "2"; // Culture
        associations[6][2] = "10000";

        associations[7][0] = "Association n°8";
        associations[7][1] = "3"; // Ecole
        associations[7][2] = "22000";

        nbAssociations = 8;
    }
}