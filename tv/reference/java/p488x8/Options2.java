package p488x8;

import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

/* JADX INFO: renamed from: x8.n0, reason: use source file name */
/* JADX INFO: compiled from: Options.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Options2 {

    /* JADX INFO: renamed from: a */
    public static Map f21654a;

    static {
        try {
            m26017b();
        } catch (SecurityException unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m26016a(String str) {
        Map map = f21654a;
        return (map == null || map.get(str.toLowerCase()) == null) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public static void m26017b() {
        String property = System.getProperty("dnsjava.options");
        if (property != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(property, ",");
            while (stringTokenizer.hasMoreTokens()) {
                String strNextToken = stringTokenizer.nextToken();
                int iIndexOf = strNextToken.indexOf(61);
                if (iIndexOf == -1) {
                    m26018c(strNextToken);
                } else {
                    m26019d(strNextToken.substring(0, iIndexOf), strNextToken.substring(iIndexOf + 1));
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m26018c(String str) {
        if (f21654a == null) {
            f21654a = new HashMap();
        }
        f21654a.put(str.toLowerCase(), "true");
    }

    /* JADX INFO: renamed from: d */
    public static void m26019d(String str, String str2) {
        if (f21654a == null) {
            f21654a = new HashMap();
        }
        f21654a.put(str.toLowerCase(), str2.toLowerCase());
    }
}
