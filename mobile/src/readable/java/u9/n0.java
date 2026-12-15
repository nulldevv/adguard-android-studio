package u9;

import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

/** Options.java */
public final class n0 {
    private n0() {}

    public static Map a;

    static {
        try {
            b();
        } catch (SecurityException securityException) {
        }
    }

    public static boolean a(String text) {
        Map map = a;
        boolean flag = false;
        if (map == null) {
            return false;
        } else {
            if (map.get(text.toLowerCase()) != null) {
                flag = true;
            }

            return flag;
        }
    }

    public static void b() {
        String property = System.getProperty("dnsjava.options");
        if (property != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(property, ",");

            while (stringTokenizer.hasMoreTokens()) {
                String text = stringTokenizer.nextToken();
                int number = text.indexOf(61);
                if (number == -1) {
                    c(text);
                } else {
                    d(text.substring(0, number), text.substring(number + 1));
                }
            }
        }
    }

    public static void c(String text) {
        if (a == null) {
            a = new HashMap();
        }

        a.put(text.toLowerCase(), "true");
    }

    public static void d(String text, String text2) {
        if (a == null) {
            a = new HashMap();
        }

        a.put(text.toLowerCase(), text2.toLowerCase());
    }
}
