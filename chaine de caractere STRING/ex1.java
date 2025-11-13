
public class ex1{
public static void main(String[] args) {
// Création d'un objet StringBuffer contenant "j"
StringBuffer ch1 = new StringBuffer("j");
// Création d'un autre StringBuffer vide StringBuffer ch2 = new StringBuffer();
// On ajoute la lettre "1" dans ch2 avec append() ch2 ch2.append("1");
System.out.println("ch2 = " + ch2); // affiche "1"
// On crée une nouvelle référence ch sb qui pointe vers le même objet
StringBuffer ch_sb = ch1;
// On ajoute "ava" au contenu de ch1 ch1 ch1.append("ava");
// On ajoute une autre phrase à travers ch_sb
// Attention ch_sb et chi pointent sur le même objet !
ch_sbch_sb.append(" est sensible à la casse");
// On affiche les deux références
System.out.println("Contenu de ch_sb: " + ch_sb);
System.out.println("Contenu de ch1: + ch1");
// On vérifie si les deux références pointent sur le même objet
boolean test = (ch_sb == ch1);
if (test) {
System.out.println("ch_sb et ch1 pointent sur le même objet !");
} else {
System.out.println("ch_sb et ch1 pointent sur des objets différents !");
}
ch2=ch2.append("angage");
System.out.println("ch2 = "+ch2);}}

