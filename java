1)https://www.hackerrank.com/challenges/welcome-to-java/problem?isFullScreen=true
------- 
public class Solution {
    public static void main(String[] args) {
        System.out.println("Hello, World.");
        System.out.println("Hello, Java.");
    }
}

2)https://www.hackerrank.com/challenges/java-stdin-and-stdout-1/problem?isFullScreen=true
-------
import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (scanner.hasNextInt()) {
            int x = scanner.nextInt();
            System.out.println(x);
        }

        scanner.close();
    }
}

3)https://www.hackerrank.com/challenges/java-if-else/problem?isFullScreen=true
------
  import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.close();

        if (n % 2 == 1) {
            System.out.println("Weird");
        } else {
            if (n >= 2 && n <= 5) {
                System.out.println("Not Weird");
            } else if (n >= 6 && n <= 20) {
                System.out.println("Weird");
            } else {
                System.out.println("Not Weird");
            }
        }
    }
}

4)https://www.hackerrank.com/challenges/java-stdin-stdout/problem?isFullScreen=true
-----
  import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int i = sc.nextInt();
        double d = sc.nextDouble();
        sc.nextLine();              // consume leftover newline
        String s = sc.nextLine();

        sc.close();

        System.out.println("String: " + s);
        System.out.println("Double: " + d);
        System.out.println("Int: " + i);
    }
}
5)https://www.hackerrank.com/challenges/java-output-formatting/problem?isFullScreen=true
-----
  import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("================================");

        for (int i = 0; i < 3; i++) {
            String s = sc.next();
            int x = sc.nextInt();
            System.out.printf("%-15s%03d%n", s, x);
        }

        System.out.println("================================");
        sc.close();
    }
}
6)https://www.hackerrank.com/challenges/java-loops-i/problem?isFullScreen=true
-----
  import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        sc.close();

        for (int i = 1; i <= 10; i++) {
            System.out.println(N + " x " + i + " = " + (N * i));
        }
    }
}

7)https://www.hackerrank.com/challenges/java-loops-i/problem?isFullScreen=true
------
  import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        sc.close();

        for (int i = 1; i <= 10; i++) {
            System.out.println(N + " x " + i + " = " + (N * i));
        }
    }
}
8)https://www.hackerrank.com/challenges/java-loops/problem?isFullScreen=true
-----
  import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int q = sc.nextInt();

        for (int i = 0; i < q; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int n = sc.nextInt();

            int sum = a;

            for (int j = 0; j < n; j++) {
                sum += b * (1 << j);
                System.out.print(sum + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
9)https://www.hackerrank.com/challenges/java-datatypes/problem?isFullScreen=true
------
  import java.util.*;
import java.math.BigInteger;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine(); // consume newline

        for (int i = 0; i < t; i++) {
            String input = sc.nextLine();
            try {
                BigInteger num = new BigInteger(input);
                boolean canFit = false;

                // First check if it fits in any type
                if (num.compareTo(BigInteger.valueOf(Byte.MIN_VALUE)) >= 0 &&
                    num.compareTo(BigInteger.valueOf(Byte.MAX_VALUE)) <= 0 ||
                    num.compareTo(BigInteger.valueOf(Short.MIN_VALUE)) >= 0 &&
                    num.compareTo(BigInteger.valueOf(Short.MAX_VALUE)) <= 0 ||
                    num.compareTo(BigInteger.valueOf(Integer.MIN_VALUE)) >= 0 &&
                    num.compareTo(BigInteger.valueOf(Integer.MAX_VALUE)) <= 0 ||
                    num.compareTo(BigInteger.valueOf(Long.MIN_VALUE)) >= 0 &&
                    num.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) <= 0) {
                    System.out.println(input + " can be fitted in:");
                    canFit = true;
                }

                if (canFit) {
                    if (num.compareTo(BigInteger.valueOf(Byte.MIN_VALUE)) >= 0 &&
                        num.compareTo(BigInteger.valueOf(Byte.MAX_VALUE)) <= 0) {
                        System.out.println("* byte");
                    }
                    if (num.compareTo(BigInteger.valueOf(Short.MIN_VALUE)) >= 0 &&
                        num.compareTo(BigInteger.valueOf(Short.MAX_VALUE)) <= 0) {
                        System.out.println("* short");
                    }
                    if (num.compareTo(BigInteger.valueOf(Integer.MIN_VALUE)) >= 0 &&
                        num.compareTo(BigInteger.valueOf(Integer.MAX_VALUE)) <= 0) {
                        System.out.println("* int");
                    }
                    if (num.compareTo(BigInteger.valueOf(Long.MIN_VALUE)) >= 0 &&
                        num.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) <= 0) {
                        System.out.println("* long");
                    }
                } else {
                    System.out.println(input + " can't be fitted anywhere.");
                }

            } catch (Exception e) {
                System.out.println(input + " can't be fitted anywhere.");
            }
        }
        sc.close();
    }
}
10)https://www.hackerrank.com/challenges/java-end-of-file/problem?isFullScreen=true
-----
  import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int lineNumber = 1;

        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            System.out.println(lineNumber + " " + line);
            lineNumber++;
        }

        sc.close();
    }
}
11)https://www.hackerrank.com/challenges/java-static-initializer-block/problem?isFullScreen=true
------
  
    static int B;
    static int H;
    static boolean flag = true;

    static {
        Scanner sc = new Scanner(System.in);
        B = sc.nextInt();
        H = sc.nextInt();

        if (B <= 0 || H <= 0) {
            flag = false;
            System.out.println("java.lang.Exception: Breadth and height must be positive");
        }
    }
12)https://www.hackerrank.com/challenges/java-int-to-string/problem?isFullScreen=true
-----
  String s = String.valueOf(n);
13)https://www.hackerrank.com/challenges/java-date-and-time/problem?isFullScreen=true
-----
  
class Result {
 public static String findDay(int month, int day, int year) {
        // Create calendar instance
        Calendar cal = Calendar.getInstance();
        cal.set(year, month - 1, day); // Months are 0-based in Calendar
        
        // Array of day names in uppercase
        String[] days = {"SUNDAY","MONDAY","TUESDAY","WEDNESDAY","THURSDAY","FRIDAY","SATURDAY"};
        
        int dayOfWeek = cal.get(Calendar.DAY_OF_WEEK); // 1=Sunday, 2=Monday, ...
        return days[dayOfWeek - 1]; // array is 0-based
    }
}
14)ackerrank.com/challenges/java-currency-formatter/problem?isFullScreen=true
  ------
  import java.util.*;
import java.text.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double payment = sc.nextDouble();
        sc.close();
        
        // US
        NumberFormat usFormat = NumberFormat.getCurrencyInstance(Locale.US);
        String us = usFormat.format(payment);
        
        // India (custom Locale)
        Locale indiaLocale = new Locale("en", "IN");
        NumberFormat indiaFormat = NumberFormat.getCurrencyInstance(indiaLocale);
        String india = indiaFormat.format(payment);
        
        // China
        NumberFormat chinaFormat = NumberFormat.getCurrencyInstance(Locale.CHINA);
        String china = chinaFormat.format(payment);
        
        // France
        NumberFormat franceFormat = NumberFormat.getCurrencyInstance(Locale.FRANCE);
        String france = franceFormat.format(payment);
        
        // Print output
        System.out.println("US: " + us);
        System.out.println("India: " + india);
        System.out.println("China: " + china);
        System.out.println("France: " + france);
    }
}
14)https://www.hackerrank.com/challenges/java-strings-introduction/problem?isFullScreen=true
-----
  import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        String b = sc.nextLine();
        sc.close();
        
        // 1. Sum of lengths
        System.out.println(a.length() + b.length());
        
        // 2. Lexicographical comparison
        if (a.compareTo(b) > 0) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
        
        // 3. Capitalize first letter
        String aCap = a.substring(0,1).toUpperCase() + a.substring(1);
        String bCap = b.substring(0,1).toUpperCase() + b.substring(1);
        System.out.println(aCap + " " + bCap);
    }
}

​
