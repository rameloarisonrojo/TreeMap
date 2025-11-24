import java.util.*;

public class Main {
    public static void main(String[] args) {
        Map<String, String> dictionnaire = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n====== DICTIONNAIRE TRIE (TreeMap) ======");
            System.out.println("1. Ajouter un mot");
            System.out.println("2. Rechercher un mot");
            System.out.println("3. Supprimer un mot");
            System.out.println("4. Tout afficher");
            System.out.println("5. Quitter");
            System.out.print("Choisissez une option : ");

            int choix = scanner.nextInt();
            scanner.nextLine(); // Consommer la nouvelle ligne

            switch(choix) {
                case 1:
                    System.out.print("Entrez le mot à ajouter : ");
                    String motAjouter = scanner.nextLine();
                    System.out.print("Entrez la définition : ");
                    String definition = scanner.nextLine();
                    dictionnaire.put(motAjouter, definition);
                    System.out.println("Mot ajouté avec succès !");
                    break;
                case 2:
                    if (dictionnaire.isEmpty()) {
                        System.out.println("Le dictionnaire est vide.");
                        break;
                    }

                    System.out.print("Entrez le mot à rechercher : ");
                    String motRechercher = scanner.nextLine();
                    String defTrouvee = dictionnaire.get(motRechercher);
                    if (defTrouvee != null) {
                        System.out.println("Définition de '" + motRechercher + "': " + defTrouvee);
                    } else {
                        System.out.println("Mot non trouvé dans le dictionnaire.");
                    }
                    break;
                case 3:
                    if (dictionnaire.isEmpty()) {
                        System.out.println("Le dictionnaire est vide.");
                        break;
                    }

                    System.out.print("Entrez le mot à supprimer : ");
                    String motSupprimer = scanner.nextLine();
                    if (motSupprimer != null) {
                        dictionnaire.remove(motSupprimer);
                        System.out.println("Mot supprimé avec succès !");
                    } else {
                        System.out.println("Mot non trouvé dans le dictionnaire.");
                    }
                    break;
                case 4:
                    if (dictionnaire.isEmpty()) {
                        System.out.println("Le dictionnaire est vide.");
                        break;
                    }

                    System.out.println("Contenu du dictionnaire :");
                    for (Map.Entry<String, String> entry : dictionnaire.entrySet()) {
                        System.out.println(entry.getKey() + " : " + entry.getValue());
                    }
                    break;
                case 5:
                    System.out.println("Au revoir !");
                    scanner.close();
                    return;
                default:
                    System.out.println("Option invalide. Veuillez réessayer.");
            }
        }
    }
}