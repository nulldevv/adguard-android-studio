package p314d9;

import ch.qos.logback.core.CoreConstants;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: d9.a, reason: use source file name */
/* JADX INFO: compiled from: Escaping.java */
/* JADX INFO: loaded from: classes3.dex */
public class Escaping {

    /* JADX INFO: renamed from: a */
    public static final Pattern f27255a = Pattern.compile("[\\\\&]");

    /* JADX INFO: renamed from: b */
    public static final Pattern f27256b = Pattern.compile("\\\\[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]|&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

    /* JADX INFO: renamed from: c */
    public static final Pattern f27257c = Pattern.compile("(%[a-fA-F0-9]{0,2}|[^:/?#@!$&'()*+,;=a-zA-Z0-9\\-._~])");

    /* JADX INFO: renamed from: d */
    public static final char[] f27258d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: e */
    public static final Pattern f27259e = Pattern.compile("[ \t\r\n]+");

    /* JADX INFO: renamed from: f */
    public static final c f27260f = new a();

    /* JADX INFO: renamed from: g */
    public static final c f27261g = new b();

    /* JADX INFO: renamed from: d9.a$a */
    /* JADX INFO: compiled from: Escaping.java */
    public static class a implements c {
        @Override // p314d9.Escaping.c
        /* JADX INFO: renamed from: a */
        public void mo27526a(String str, StringBuilder sb) {
            if (str.charAt(0) == '\\') {
                sb.append((CharSequence) str, 1, str.length());
            } else {
                sb.append(Html5Entities.m27527a(str));
            }
        }
    }

    /* JADX INFO: renamed from: d9.a$b */
    /* JADX INFO: compiled from: Escaping.java */
    public static class b implements c {
        @Override // p314d9.Escaping.c
        /* JADX INFO: renamed from: a */
        public void mo27526a(String str, StringBuilder sb) {
            if (str.startsWith("%")) {
                if (str.length() == 3) {
                    sb.append(str);
                    return;
                } else {
                    sb.append("%25");
                    sb.append((CharSequence) str, 1, str.length());
                    return;
                }
            }
            for (byte b10 : str.getBytes(Charset.forName("UTF-8"))) {
                sb.append(CoreConstants.PERCENT_CHAR);
                sb.append(Escaping.f27258d[(b10 >> 4) & 15]);
                sb.append(Escaping.f27258d[b10 & 15]);
            }
        }
    }

    /* JADX INFO: renamed from: d9.a$c */
    /* JADX INFO: compiled from: Escaping.java */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo27526a(String str, StringBuilder sb);
    }

    /* JADX INFO: renamed from: b */
    public static String m27522b(String str) {
        return f27259e.matcher(str.trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
    }

    /* JADX INFO: renamed from: c */
    public static String m27523c(String str) {
        return m27522b(str.substring(1, str.length() - 1));
    }

    /* JADX INFO: renamed from: d */
    public static String m27524d(Pattern pattern, String str, c cVar) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length() + 16);
        int iEnd = 0;
        do {
            sb.append((CharSequence) str, iEnd, matcher.start());
            cVar.mo27526a(matcher.group(), sb);
            iEnd = matcher.end();
        } while (matcher.find());
        if (iEnd != str.length()) {
            sb.append((CharSequence) str, iEnd, str.length());
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: e */
    public static String m27525e(String str) {
        return f27255a.matcher(str).find() ? m27524d(f27256b, str, f27260f) : str;
    }
}
