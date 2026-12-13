package p368l8;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: l8.b, reason: use source file name */
/* JADX INFO: compiled from: Html5Entities.java */
/* JADX INFO: loaded from: classes3.dex */
public class Html5Entities {

    /* JADX INFO: renamed from: a */
    public static final Map<String, String> f18051a = m21141b();

    /* JADX INFO: renamed from: b */
    public static final Pattern f18052b = Pattern.compile("^&#[Xx]?");

    /* JADX INFO: renamed from: a */
    public static String m21140a(String str) {
        Matcher matcher = f18052b.matcher(str);
        if (!matcher.find()) {
            String str2 = f18051a.get(str.substring(1, str.length() - 1));
            return str2 != null ? str2 : str;
        }
        try {
            int i9 = Integer.parseInt(str.substring(matcher.end(), str.length() - 1), matcher.end() == 2 ? 10 : 16);
            return i9 == 0 ? "�" : new String(Character.toChars(i9));
        } catch (IllegalArgumentException unused) {
            return "�";
        }
    }

    /* JADX INFO: renamed from: b */
    public static Map<String, String> m21141b() {
        HashMap map = new HashMap();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Html5Entities.class.getResourceAsStream("/org/commonmark/internal/util/entities.properties"), Charset.forName("UTF-8")));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        bufferedReader.close();
                        map.put("NewLine", "\n");
                        return map;
                    }
                    if (line.length() != 0) {
                        int iIndexOf = line.indexOf("=");
                        map.put(line.substring(0, iIndexOf), line.substring(iIndexOf + 1));
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
                throw new IllegalStateException("Failed reading data for HTML named character references", e);
            }
        } catch (IOException e9) {
            throw new IllegalStateException("Failed reading data for HTML named character references", e9);
        }
    }
}
