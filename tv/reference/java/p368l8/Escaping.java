package p368l8;

import ch.qos.logback.core.CoreConstants;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: l8.a, reason: use source file name */
/* JADX INFO: compiled from: Escaping.java */
/* JADX INFO: loaded from: classes3.dex */
public class Escaping {

    /* JADX INFO: renamed from: a */
    public static final Pattern f18044a = Pattern.compile("[\\\\&]");

    /* JADX INFO: renamed from: b */
    public static final Pattern f18045b = Pattern.compile("\\\\[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]|&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

    /* JADX INFO: renamed from: c */
    public static final Pattern f18046c = Pattern.compile("(%[a-fA-F0-9]{0,2}|[^:/?#@!$&'()*+,;=a-zA-Z0-9\\-._~])");

    /* JADX INFO: renamed from: d */
    public static final char[] f18047d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: e */
    public static final Pattern f18048e = Pattern.compile("[ \t\r\n]+");

    /* JADX INFO: renamed from: f */
    public static final c f18049f = new a();

    /* JADX INFO: renamed from: g */
    public static final c f18050g = new b();

    /* JADX INFO: renamed from: l8.a$a */
    /* JADX INFO: compiled from: Escaping.java */
    public static class a implements c {
        @Override // p368l8.Escaping.c
        /* JADX INFO: renamed from: a */
        public void mo21139a(String str, StringBuilder sb) {
            if (str.charAt(0) == '\\') {
                sb.append((CharSequence) str, 1, str.length());
            } else {
                sb.append(Html5Entities.m21140a(str));
            }
        }
    }

    /* JADX INFO: renamed from: l8.a$b */
    /* JADX INFO: compiled from: Escaping.java */
    public static class b implements c {
        @Override // p368l8.Escaping.c
        /* JADX INFO: renamed from: a */
        public void mo21139a(String str, StringBuilder sb) {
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
            for (byte b9 : str.getBytes(Charset.forName("UTF-8"))) {
                sb.append(CoreConstants.PERCENT_CHAR);
                sb.append(Escaping.f18047d[(b9 >> 4) & 15]);
                sb.append(Escaping.f18047d[b9 & 15]);
            }
        }
    }

    /* JADX INFO: renamed from: l8.a$c */
    /* JADX INFO: compiled from: Escaping.java */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo21139a(String str, StringBuilder sb);
    }

    /* JADX INFO: renamed from: b */
    public static String m21135b(String str) {
        return f18048e.matcher(str.trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
    }

    /* JADX INFO: renamed from: c */
    public static String m21136c(String str) {
        return m21135b(str.substring(1, str.length() - 1));
    }

    /* JADX INFO: renamed from: d */
    public static String m21137d(Pattern pattern, String str, c cVar) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length() + 16);
        int iEnd = 0;
        do {
            sb.append((CharSequence) str, iEnd, matcher.start());
            cVar.mo21139a(matcher.group(), sb);
            iEnd = matcher.end();
        } while (matcher.find());
        if (iEnd != str.length()) {
            sb.append((CharSequence) str, iEnd, str.length());
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: e */
    public static String m21138e(String str) {
        return f18044a.matcher(str).find() ? m21137d(f18045b, str, f18049f) : str;
    }
}
