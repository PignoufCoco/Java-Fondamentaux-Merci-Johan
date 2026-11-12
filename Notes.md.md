## TP 01

# **Installer le JDK 25**

# **1.**
![[Pasted image 20261112103306.png]]

# **2.** / **3.**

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

20