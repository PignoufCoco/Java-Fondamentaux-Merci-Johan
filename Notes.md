## TP 01
# **Installer le JDK 25**

# **1.**
![[Pasted image 20261112103306.png]]

# **2.** / **3.**
A
```
PS C:\Users\jogue> java --version
java 25.0.5.0.3 2026-10-25 LTS
Java(TM) SE Runtime Environment (build 25.0.5.0.3+1-LTS-2)
Java HotSpot(TM) 64-Bit Server VM (build 25.0.5.0.3+1-LTS-2, mixed mode, sharing)
```

```
PS C:\Users\jogue> javac --version
javac 25.0.5.0.3
```

# **4.**
Rien à ajouter

# **5.**``
```
PS C:\Users\jogue\OneDrive\Documents\TP Java>
```
# **6.**
```
PS C:\Users\jogue\OneDrive\Documents\TP Java> ls


    Répertoire : C:\Users\jogue\OneDrive\Documents\TP Java


Mode                 LastWriteTime         Length Name
----                 -------------         ------ ----
-a----        12/11/2026     11:03            427 Calculatrice.class
-a----        12/11/2026     11:03            116 Calculatrice.java
```
# **7.**
```
PS C:\Users\jogue\OneDrive\Documents\TP Java> java Calculatrice
Bonjour !
```

# **8.**
Il retournera une erreur

```
PS C:\Users\jogue\OneDrive\Documents\TP Java> java Calculatrice.class
Error: Could not find or load main class Calculatrice.class
Caused by: java.lang.ClassNotFoundException: Calculatrice.class
```

# **9.**

Il retournera une erreur expeted car il manque un point virgule
```
PS C:\Users\jogue\OneDrive\Documents\TP Java> javac .\Calculatrice.java
.\Calculatrice.java:4: error: ';' expected
                System.out.println("Bonjour !")
                                               ^
1 error
```

# **10.**
Il va dire qu'il ne connait pas println, il ne sait pas ce que ca signifie.

```
PS C:\Users\jogue\OneDrive\Documents\TP Java> javac .\Calculatrice.java
.\Calculatrice.java:4: error: cannot find symbol
                System.out.printn("Bonjour !");
                          ^
  symbol:   method printn(String)
  location: variable out of type PrintStream
1 error
```

# **11.**
```
PS C:\Users\jogue\OneDrive\Documents\TP Java> javac .\Bonjour.java
.\Bonjour.java:1: error: class Calculatrice is public, should be declared in a file named Calculatrice.java
public class Calculatrice {
       ^
1 error
```

# **12.**

```
PS C:\Users\jogue\OneDrive\Documents\TP Java> javac .\Calculatrice.java
.\Calculatrice.java:4: error: incompatible types: String cannot be converted to int
                int total = "12";
                            ^
1 error
```

# **13.**

Il apparait à l'exécution car il exécute la méthode que lorsque qu'il exécute le code

```
PS C:\Users\jogue\OneDrive\Documents\TP Java> java Calculatrice
Error: Main method not found in class Calculatrice, please define the main method as:
   public static void main(String[] args)
or a JavaFX application class must extend javafx.application.Application
```

# **14.**

# **15.**
```
C:\Users\jogue\OneDrive\Documents\TP Java\Calculatrice\out\production\Calculatrice\Calculatrice.class
```

# **16.**
Pour les deux premières ca va marcher mais la dernière il n'y a pas d'argument donc il y'aura un problème

```
PS C:\Users\jogue\OneDrive\Documents\TP Java\calculatrice> java -cp out org.sebsy.calc.Bonjour Harry Potter  
  
Bonjour Harry !  
PS C:\Users\jogue\OneDrive\Documents\TP Java\calculatrice>     java -cp out org.sebsy.calc.Bonjour "Harry Potter"  
Bonjour Harry Potter !
  
PS C:\Users\jogue\OneDrive\Documents\TP Java\calculatrice>     java -cp out org.sebsy.calc.Bonjour  
Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 0 out of bounds for length 0  
        at org.sebsy.calc.Bonjour.main(Bonjour.java:5)
```

# **18.**

```
C:\Program Files\Java\jdk-25.0.5.0.3\bin\java.exe" "-javaagent:C:\Program Files\JetBrains\IntelliJ IDEA 2026.3\plugins\java\lib\idea_rt.jar=49678" -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -classpath "C:\Users\jogue\OneDrive\Documents\TP Java\calculatrice\out\production\calculatrice" org.sebsy.calc.Bonjour Harry
Bonjour Harry !
```

# **19.**
```
"C:\Users\jogue\OneDrive\Documents\TP Java\calculatrice\out\org\sebsy\calc\Bonjour.class"
```


## TP 02
# **1. / 2.**
```
package org.sebsy.calc;  
import java.util.Scanner;  
  
public class Calculatrice {  
    public static void main(){  
        Scanner nombre1 = new Scanner(System.in);  
        System.out.print("Entrez le nombre 1 : ");  
  
        Scanner nombre2 = new Scanner(System.in);  
        System.out.print("Entrez le nombre 2 : ");  
        int age = nombre2.nextInt();  
    }  
}
```
# **3.**
## Prédictions
```
Premier nombre : 7  
Second nombre : 8  
7 + 8 = 15  
7 - 8 = -1  
7 x 8 = 56  
7 / 8 = 0  
7 % 8 = 7  
Division réelle = 0.875
```   

```
Premier nombre : 2147483647  
Second nombre : 1  
2147483647 + 1 = -2147483648  
2147483647 - 1 = 2147483646  
2147483647 x 1 = 2147483647  
2147483647 / 1 = 2147483647  
2147483647 % 1 = 0  
Division réelle = 2.147483647E9
```

# **4. / 5. / 6. / 7.
```
  
package org.sebsy.calc;  
  
import java.util.Scanner;  
  
public class Calculatrice {  
    public static void main(String[] args) {  
  
        // Scanner permet de lire les saisies au clavier.  
        Scanner scanner = new Scanner(System.in);  
  
        System.out.print("Premier nombre : ");  
        // int permet de stocker un entier signé sur 32 bits, sans décimales.  
        int nombre1 = scanner.nextInt();  
  
        System.out.print("Second nombre : ");  
        // int permet de stocker un entier sans partie décimale.  
        int nombre2 = scanner.nextInt();  
  
        System.out.print("Opérateur : ");  
        char operateur = scanner.nextLine().charAt(0);  
  
        System.out.println("Opérateur demandé : " + operateur);  
  
        System.out.println(nombre1 + " + " + nombre2 + " = " + (nombre1 + nombre2));  
        System.out.println(nombre1 + " - " + nombre2 + " = " + (nombre1 - nombre2));  
        System.out.println(nombre1 + " x " + nombre2 + " = " + (nombre1 * nombre2));  
  
        if (nombre2 != 0) {  
            System.out.println(nombre1 + " / " + nombre2 + " = " + (nombre1 / nombre2));  
            System.out.println(nombre1 + " % " + nombre2 + " = " + (nombre1 % nombre2));  
            System.out.println("Division réelle = " + ((double) nombre1 / nombre2));  
        } else {  
            System.out.println("Division impossible par zéro");  
        }  
  
        scanner.close();  
    }  
}
```

# **9.**
J'ai cette erreur
```
Exception in thread "main" java.lang.StringIndexOutOfBoundsException: Index 0 out of bounds for length 0
	at java.base/jdk.internal.util.Preconditions$1.apply(Preconditions.java:55)
	at java.base/jdk.internal.util.Preconditions$1.apply(Preconditions.java:52)
	at java.base/jdk.internal.util.Preconditions$4.apply(Preconditions.java:213)
	at java.base/jdk.internal.util.Preconditions$4.apply(Preconditions.java:210)
	at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:98)
	at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
	at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
	at java.base/java.lang.String.checkIndex(String.java:4904)
	at java.base/java.lang.StringLatin1.charAt(StringLatin1.java:45)
	at java.base/java.lang.String.charAt(String.java:1624)
	at org.sebsy.calc.Calculatrice.main(Calculatrice.java:21)
```

# **10.**
L'erreur était que lorsque que nous passions à la saisie de l'opérateur ce n'était pas possible car c'est un int avant dans le scanner donc il faut vider le buffer pour rentrer un char qui est l'opérateur

# **11. / 12.**

```
if (nombre2 != 0) {  
    System.out.println(nombre1 + " / " + nombre2 + " = " + (nombre1 / nombre2));  
    System.out.println(nombre1 + " % " + nombre2 + " = " + (nombre1 % nombre2));  
    System.out.println("Division réelle = " + ((double) nombre1 / nombre2));  
} else {  
    System.out.println("Division impossible par zéro");  
}
```
Ne peut pas diviser, faire de modulo ou de division réel lorsqu'un des nombres est égal à zéro. Il y'aura donc une erreur lors du calcul. Avec cette condition il vérifiera si la saisie n'est pas égal à zéro.

# **13.**
```
"C:\Program Files\Java\jdk-25.0.5.0.3\bin\java.exe" "-javaagent:C:\Program Files\JetBrains\IntelliJ IDEA 2026.3\plugins\java\lib\idea_rt.jar=49787" -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -classpath "C:\Users\jogue\OneDrive\Documents\TP Java\calculatrice\out\production\calculatrice" org.sebsy.calc.Calculatrice
Premier nombre : 5
Second nombre : 4
Opérateur : +
Opérateur demandé : +
5 + 4 = 9
5 - 4 = 1
5 x 4 = 20
5 / 4 = 1
5 % 4 = 1
Division réelle = 1.25
```

# **14.**

![[Pasted image 20261116105710.png]]

![[Pasted image 20261116110012.png]]

# **15.**

![[Pasted image 20261116110055.png]]
On voit bien que le programmes est en attentes de calculer la division réelle. Elle n'apparait pas car on a mis un point d'arrêt sur division réelle

# **16.**
A la fin tout s'affiche 

## TP 03
# **1. / 2.**
Le programme affiche 110 lignes en tout.
La boucle extérieure tourne 10 fois (une par table) et affiche un titre à chaque tour, donc 10 lignes de titre.
La boucle intérieure tourne 10 fois par table, donc 10 x 10 = 100 lignes de calcul.
Au total 10 + 100 = 110 lignes, et en comptant la sortie j'ai bien 110.

# **6. / 7.**
``` 


package org.sebsy.calc;

import java.util.Scanner;

public class Calculatrice {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continuer = true;

        do {
            System.out.print("Premier nombre ou quitter : ");

            if (scanner.hasNextDouble()) {
                double nombre1 = scanner.nextDouble();

                System.out.print("Opérateur : ");
                char operateur = scanner.next().charAt(0);

                System.out.print("Second nombre : ");
                double nombre2 = scanner.nextDouble();

                double resultat = switch (operateur) {
                    case '+' -> nombre1 + nombre2;
                    case '-' -> nombre1 - nombre2;
                    case '*' -> nombre1 * nombre2;
                    case '/' -> nombre2 != 0 ? nombre1 / nombre2 : 0;
                    default -> 0;
                };

                if (operateur == '/' && nombre2 == 0) {
                    System.out.println("Division impossible");
                } else {
                    System.out.println("Résultat = " + resultat);
                }

            } else {
                String saisie = scanner.next();

                if (saisie.equals("quitter")) {
                    continuer = false;
                }
            }

        } while (continuer);

        System.out.println("Au revoir.");
        scanner.close();
    }
}
```
** 8. **
```
Premier nombre ou quitter : 1
Opérateur : /
Second nombre : 0
Division impossible
```

** 9. **
On compare avec equals car c'est une chaine de caractere

** 10. **
```
package org.sebsy.calc;

public class BoucleInfinie {
    public static void main(String[] args) {
        //l'erreur vient du faite que le compteur ne se décrémente jamais, 
        //il aurait fallaut décrémenter le compteur pour qu'un jour il soit égal à nombres[0]
        int[] nombres = {10, 20, 30, 40};
        int compteur = 41;

        do {
            for (int i = 0; i < nombres.length; i++) {
                compteur += 1;
                System.out.println(compteur);
            }
        } while (nombres[0] != compteur);
    }
}
```

** 12. **
La dernière valeur du compteur affichée avant l'arrêt était 1691601, je l'ai lancée depuis le terminal et je l'ai arrêtée au bout de 3 secondes environ.

** 11. **
3. il y'aurai fizz ==> 27, Buzz ==> 14 et FizzBuzz ==> 6 fois et Nombres normaux ==> 53

** 5. **
Dans la sortie réelle j'ai compté : Fizz ==> 27, Buzz ==> 14, FizzBuzz ==> 6 et Nombres normaux ==> 53.
Il n'y a aucun écart avec ma prédiction. La quinzième ligne est bien FizzBuzz.

# TP 04
## Prédictions
7. a. elle va afficher la moyenne du tableau : 5
   b. elle affichera 5.65
   c. je pense qu'il vaudra -1.
   d. 5

## Observations
```
Moyenne en int : 5
Moyenne en double : 5.647058823529412
Max qui démarre à 0 : 0
Max qui démarre à la première case : -1
Position du 7 : 5
```
Ma prédiction c) était incomplète : j'ai mis -1 mais je n'ai pas séparé les deux cas. Si le max démarre à 0 il reste à 0, car aucune note n'est plus grande que 0, alors que s'il démarre à la première case il vaut -1. Les autres étaient justes.

Avec les notes `12 8 15 20 9`
```
Somme : 64
Moyenne : 12.8
Minimum : 8
Maximum : 20
```

## Recherche
Avec le relevé `12 8 12` et la note 12 
```
Note à chercher : 12
Position : 0
```
C'est la position 0 car la boucle s'arrête dès qu'elle trouve la note, donc elle ne voit jamais le deuxième 12. Pour une note absente, elle affiche `Cette note n'est pas dans le relevé`

## Traces
**Releve avec 0 note**
```
Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 0 out of bounds for length 0
	at org.sebsy.stats.Releve.main(Releve.java:26)
```
- l'index demandé : 0
- la taille du tableau : 0
- la ligne : 26, elle contient `int min = notes[0];`

Le tableau est vide donc la case 0 n'existe pas. J'ai corrigé en redemandant le nombre de notes tant qu'il est inférieur à 1, avec un `do-while`. En répondant `0` puis `-2`, la question est reposée au lieu de planter.

**Bornes avec `i <= notes.length`**
```
12
8
15
20
9
Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
	at org.sebsy.stats.Bornes.main(Bornes.java:9)
```
La trace désigne la ligne 9, le `System.out.println(notes[i]);`, et pas la ligne du `for`. C'est là que Java essaie de lire la case 5, mais l'erreur vient de la borne du `for` à la ligne 8. J'ai corrigé avec `i < notes.length`.
# TP 05
## Avant
Calculatrice avec `7 + 8`, puis `7 / 0`, puis `quitter`
```
Premier nombre ou quitter : 7
Opérateur : +
Second nombre : 8
Résultat = 15.0
Premier nombre ou quitter : 7
Opérateur : /
Second nombre : 0
Division impossible
Premier nombre ou quitter : quitter
Au revoir.
```

Releve avec 5 notes `12 8 15 20 9` et la recherche de la note 15
```
Combien de notes ? 5
Note 1 : 12
Note 2 : 8
Note 3 : 15
Note 4 : 20
Note 5 : 9
Somme : 64
Moyenne : 12.8
Minimum : 8
Maximum : 20
Note à chercher : 15
Position : 2
```

## Après
Calculatrice avec la même séquence, la sortie est identique à Avant (je l'ai comparée avec `cmp`). Le `main` fait 7 lignes.
```
Premier nombre ou quitter : 7
Opérateur : +
Second nombre : 8
Résultat = 15.0
Premier nombre ou quitter : 7
Opérateur : /
Second nombre : 0
Division impossible
Premier nombre ou quitter : quitter
Au revoir.
```

Releve avec les mêmes saisies, la sortie est identique à Avant jusqu'à `Position : 2`. Ensuite il y a les deux lignes avec `indexOf` (une note présente, une absente) puis mon second tableau `{14, 11, 16, 9, 13, 17, 12}` avec les mêmes méthodes de `Stats`.
```
Combien de notes ? 5
Note 1 : 12
Note 2 : 8
Note 3 : 15
Note 4 : 20
Note 5 : 9
Somme : 64
Moyenne : 12.8
Minimum : 8
Maximum : 20
Note à chercher : 15
Position : 2
Position du 15 : 2
Position du 3 : -1
Second tableau
Somme : 92
Moyenne : 13.142857142857142
Minimum : 9
Maximum : 17
```

# TP 05 - Approfondissement
## Prédiction étape 11
Je pense que ça ne compile pas. Les deux méthodes `moyenne(int[])` auraient le même nom et les mêmes paramètres, il n'y a que le type de retour qui change. Pour Java la signature c'est le nom et les paramètres, pas le type de retour, donc le compilateur ne saurait pas laquelle appeler.

## Observations étape 10 / 11
La deuxième méthode `moyenne(double[])` est utilisée dans `Releve` sur trois moyennes par matière `{13.5, 11.25, 15}` et affiche `Moyenne des matières : 13.25`.

J'avais raison, ça ne compile pas. Voici le message, mot pour mot :
```
src\org\sebsy\stats\Stats.java:57: error: method moyenne(int[]) is already defined in class Stats
    static int moyenne(int[] valeurs) {
               ^
1 error
```
J'ai retiré la méthode ensuite. Les deux `moyenne(int[])` ont la même signature, c'est la seule chose que le compilateur regarde pour choisir. Le type de retour n'en fait pas partie.

## Prédiction étape 14
Avec `note = 12` et `notes = {12, 8, 15}`, je pense que le programme affichera
```
Note : 12, première case : 24
[24, 8, 15]
```
La note ne change pas car la méthode reçoit une copie du nombre. La première case est doublée car la méthode reçoit une copie de la référence mais elle désigne le même tableau. Pour la troisième méthode, elle change seulement sa propre variable, donc le tableau de `main` ne change pas.

## Observations étape 14
```
Note : 12, première case : 24
[24, 8, 15]
```
Il n'y a aucun écart avec ma prédiction.
- `doubler` ne change pas la note de `main` : Java passe une copie du nombre, donc la méthode double sa copie et la copie disparait à la fin.
- `doublerPremiere` change bien le tableau : la copie de la référence désigne le même tableau que `main`, donc modifier la case 0 se voit dehors. Par contre `remplacer` ne change rien : elle donne un nouveau tableau à sa copie de la référence, mais la variable `notes` de `main` désigne toujours l'ancien tableau. Tout est passé par valeur, même un tableau.

## Prédiction étape 15
La méthode fournie renvoie toujours `false`, donc elle passe seulement les vérifications où la réponse attendue est `false`. Il y en a 3 sur 6 (les cas `3, 1, 9`, `5, 0, 6` et `4, 1, 10`), donc je prédis `3/6 vérifications passent`.

## Observations étape 15
```
ÉCHEC : fabriquerMur(3, 1, 8) rend false au lieu de true
ÉCHEC : fabriquerMur(3, 2, 10) rend false au lieu de true
ÉCHEC : fabriquerMur(0, 2, 10) rend false au lieu de true
3/6 vérifications passent
```
Il n'y a pas d'écart avec ma prédiction : les trois vérifications qui attendent `true` échouent et les trois qui attendent `false` passent.

## Étape 16
Le fichier `FabriquerMur.java` n'était pas dans mon projet, je l'ai recréé d'après la description de l'énoncé avec six vérifications.

Première version, avec seulement les grandes briques (`return nbGrandes * 5 == longueur;`)
```
ÉCHEC : fabriquerMur(3, 1, 8) rend false au lieu de true
5/6 vérifications passent
```
Il manque les petites briques pour combler ce qui reste.

Version finale : on pose le plus de grandes briques possible puis on regarde si les petites suffisent pour le reste
```
6/6 vérifications passent
```
