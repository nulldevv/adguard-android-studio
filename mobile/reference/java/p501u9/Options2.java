package p501u9;

import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

/* JADX INFO: renamed from: u9.n0, reason: use source file name */
/* JADX INFO: compiled from: Options.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Options2 {

    /* JADX INFO: renamed from: a */
    public static Map f40562a;

    static {
        try {
            m38705b();
        } catch (SecurityException unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m38704a(String str) {
        Map map = f40562a;
        return (map == null || map.get(str.toLowerCase()) == null) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public static void m38705b() {
        String property = System.getProperty("dnsjava.options");
        if (property != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(property, ",");
            while (stringTokenizer.hasMoreTokens()) {
                String strNextToken = stringTokenizer.nextToken();
                int iIndexOf = strNextToken.indexOf(61);
                if (iIndexOf == -1) {
                    m38706c(strNextToken);
                } else {
                    m38707d(strNextToken.substring(0, iIndexOf), strNextToken.substring(iIndexOf + 1));
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m38706c(String str) {
        if (f40562a == null) {
            f40562a = new HashMap();
        }
        f40562a.put(str.toLowerCase(), "true");
    }

    /* JADX INFO: renamed from: d */
    public static void m38707d(String str, String str2) {
        if (f40562a == null) {
            f40562a = new HashMap();
        }
        f40562a.put(str.toLowerCase(), str2.toLowerCase());
    }
}
