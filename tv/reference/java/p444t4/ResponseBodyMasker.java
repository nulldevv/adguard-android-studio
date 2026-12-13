package p444t4;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.fasterxml.jackson.core.JsonPointer;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p070H6._Ranges;
import p197V7.CharJVM;
import p197V7.Strings2;
import p197V7.StringsJVM;
import p376m6.Tuples;
import p376m6.Tuples3;
import p386n6.Collections5;
import p386n6.Maps2;
import p386n6.PrimitiveIterators;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: t4.s, reason: use source file name */
/* JADX INFO: compiled from: ResponseBodyMasker.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0012\n\u0002\b\u0010\n\u0002\u0010\f\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0007J\u001f\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0007J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0007J/\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u0007J\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010\u0007J\u0017\u0010 \u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\rH\u0002¢\u0006\u0004\b#\u0010\u0010J\u001f\u0010$\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\rH\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\rH\u0002¢\u0006\u0004\b&\u0010\u0010J\u001f\u0010(\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\rH\u0002¢\u0006\u0004\b(\u0010\u0010J\u0017\u0010+\u001a\u00020\t2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\t2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b-\u0010,J\u0017\u0010.\u001a\u00020\t2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b.\u0010,J\u0017\u0010/\u001a\u00020\t2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b/\u0010,J\u0017\u00100\u001a\u00020\t2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b0\u0010,R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u0004018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00102R \u00106\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020)048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00105R$\u0010;\u001a\u00020\r2\u0006\u00107\u001a\u00020\r8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b(\u00108\u001a\u0004\b9\u0010:¨\u0006<"}, m19802d2 = {"Lt4/s;", "", "<init>", "()V", "", "body", "m", "(Ljava/lang/String;)Ljava/lang/String;", Action.NAME_ATTRIBUTE, "", "j", "(Ljava/lang/String;)Z", "o", "", "start", "t", "(Ljava/lang/String;I)I", "v", "a", "s", "raw", "b", "text", "p", "", "tokens", "equals", "limit", "q", "(Ljava/lang/String;[BII)I", "c", "n", "u", "(Ljava/lang/String;)[B", "index", "l", "k", "(Ljava/lang/String;I)Z", "r", "from", DateTokenConverter.CONVERTER_KEY, "", "char", "f", "(C)Z", "h", "e", "g", IntegerTokenConverter.CONVERTER_KEY, "", "Ljava/util/List;", "SECRET_SUFFIXES", "", "Ljava/util/Map;", "JSON_ESCAPES", "<set-?>", "I", "getCalls$common_release", "()I", "calls", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ResponseBodyMasker {

    /* JADX INFO: renamed from: a */
    public static final ResponseBodyMasker f20794a = new ResponseBodyMasker();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final List<String> SECRET_SUFFIXES = Collections5.m22328p("license_key_owner", "license_key", "token", NotificationCompat.CATEGORY_EMAIL, "password", "secret");

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Map<Character, Character> JSON_ESCAPES;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static int calls;

    static {
        Tuples tuplesM21624a = Tuples3.m21624a('\"', '\"');
        Character chValueOf = Character.valueOf(CoreConstants.ESCAPE_CHAR);
        Tuples tuplesM21624a2 = Tuples3.m21624a(chValueOf, chValueOf);
        Character chValueOf2 = Character.valueOf(JsonPointer.SEPARATOR);
        JSON_ESCAPES = Maps2.m21989k(tuplesM21624a, tuplesM21624a2, Tuples3.m21624a(chValueOf2, chValueOf2), Tuples3.m21624a('b', '\b'), Tuples3.m21624a('f', '\f'), Tuples3.m21624a('n', '\n'), Tuples3.m21624a('r', '\r'), Tuples3.m21624a('t', '\t'));
    }

    /* JADX INFO: renamed from: a */
    public final int m24740a(String body, int start) {
        int i9 = 0;
        while (start < body.length()) {
            char cCharAt = body.charAt(start);
            if (cCharAt == '\"') {
                start = m24759t(body, start);
            } else if (cCharAt == '\\') {
                start += Math.max(1, m24751l(body, start));
            } else {
                if (cCharAt == '{' || cCharAt == '[') {
                    i9++;
                } else if ((cCharAt == '}' || cCharAt == ']') && (i9 = i9 - 1) == 0) {
                    return start + 1;
                }
                start++;
            }
        }
        return body.length();
    }

    /* JADX INFO: renamed from: b */
    public final String m24741b(String raw) {
        if (Strings2.m7188b0(raw, CoreConstants.ESCAPE_CHAR, 0, false, 6, null) < 0) {
            return raw;
        }
        StringBuilder sb = new StringBuilder(raw.length());
        int iMax = 0;
        while (iMax < raw.length()) {
            int iM24751l = m24751l(raw, iMax);
            if (iM24751l == 2) {
                sb.append(((Character) Maps2.m21987i(JSON_ESCAPES, Character.valueOf(raw.charAt(iMax + 1)))).charValue());
            } else if (iM24751l != 6) {
                sb.append(raw.charAt(iMax));
            } else {
                String strSubstring = raw.substring(iMax + 2, iMax + iM24751l);
                Intrinsics.m19858e(strSubstring, "substring(...)");
                sb.append((char) Integer.parseInt(strSubstring, CharJVM.m6993a(16)));
            }
            iMax += Math.max(1, iM24751l);
        }
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: c */
    public final String m24742c(String raw) {
        if (Strings2.m7188b0(raw, CoreConstants.PERCENT_CHAR, 0, false, 6, null) < 0) {
            return raw;
        }
        StringBuilder sb = new StringBuilder(raw.length());
        int i9 = 0;
        while (i9 < raw.length()) {
            if (m24757r(raw, i9) > 0) {
                int i10 = i9 + 1;
                i9 += 3;
                String strSubstring = raw.substring(i10, i9);
                Intrinsics.m19858e(strSubstring, "substring(...)");
                sb.append((char) Integer.parseInt(strSubstring, CharJVM.m6993a(16)));
            } else {
                sb.append(raw.charAt(i9));
                i9++;
            }
        }
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: d */
    public final int m24743d(String text, int from) {
        int i9 = -1;
        int i10 = 0;
        while (from < text.length() && m24744e(text.charAt(from))) {
            int i11 = from;
            boolean z9 = true;
            while (i11 < text.length() && m24746g(text.charAt(i11))) {
                z9 = z9 && m24747h(text.charAt(i11));
                i11++;
                if (i10 > 0 && z9 && i11 - from >= 2) {
                    i9 = i11;
                }
            }
            if (text.charAt(i11 - 1) == '-' || i11 >= text.length() || text.charAt(i11) != '.') {
                break;
            }
            i10++;
            from = i11 + 1;
        }
        return i9;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m24744e(char c9) {
        return m24747h(c9) || ('0' <= c9 && c9 < ':');
    }

    /* JADX INFO: renamed from: f */
    public final boolean m24745f(char c9) {
        return ('0' <= c9 && c9 < ':') || ('a' <= c9 && c9 < 'g') || ('A' <= c9 && c9 < 'G');
    }

    /* JADX INFO: renamed from: g */
    public final boolean m24746g(char c9) {
        return m24744e(c9) || c9 == '-';
    }

    /* JADX INFO: renamed from: h */
    public final boolean m24747h(char c9) {
        return ('a' <= c9 && c9 < '{') || ('A' <= c9 && c9 < '[');
    }

    /* JADX INFO: renamed from: i */
    public final boolean m24748i(char c9) {
        return m24744e(c9) || Strings2.m7162O("._+-", c9, false, 2, null);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m24749j(String name) {
        String lowerCase = name.toLowerCase(Locale.ROOT);
        Intrinsics.m19858e(lowerCase, "toLowerCase(...)");
        List<String> list = SECRET_SUFFIXES;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (StringsJVM.m7141w(lowerCase, (String) it.next(), false, 2, null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m24750k(String text, int index) {
        int i9 = index + 6;
        if (i9 <= text.length()) {
            Iterable iterableM2291o = _Ranges.m2291o(index + 2, i9);
            if (!(iterableM2291o instanceof Collection) || !((Collection) iterableM2291o).isEmpty()) {
                Iterator it = iterableM2291o.iterator();
                while (it.hasNext()) {
                    if (!f20794a.m24745f(text.charAt(((PrimitiveIterators) it).nextInt()))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public final int m24751l(String text, int index) {
        int i9;
        if (text.charAt(index) != '\\' || (i9 = index + 1) >= text.length()) {
            return 0;
        }
        if (JSON_ESCAPES.containsKey(Character.valueOf(text.charAt(i9)))) {
            return 2;
        }
        return (text.charAt(i9) == 'u' && m24750k(text, index)) ? 6 : 0;
    }

    /* JADX INFO: renamed from: m */
    public final String m24752m(String body) {
        Intrinsics.m19859f(body, "body");
        calls++;
        return body.length() == 0 ? body : m24753n(m24755p(m24754o(body)));
    }

    /* JADX INFO: renamed from: n */
    public final String m24753n(String text) {
        int i9;
        int i10;
        int iM24743d;
        if (Strings2.m7188b0(text, '@', 0, false, 6, null) < 0 && Strings2.m7190c0(text, "%40", 0, false, 6, null) < 0) {
            return text;
        }
        byte[] bArrM24760u = m24760u(text);
        StringBuilder sb = new StringBuilder(text.length());
        int i11 = 0;
        while (true) {
            int i12 = i11;
            while (true) {
                if (i11 >= text.length()) {
                    sb.append((CharSequence) text, i12, text.length());
                    String string = sb.toString();
                    Intrinsics.m19858e(string, "toString(...)");
                    return string;
                }
                if (text.charAt(i11) == '@') {
                    i9 = 1;
                } else {
                    i9 = (bArrM24760u[i11] == 3 && StringsJVM.m7133J(text, "%40", i11, false, 4, null)) ? 3 : 0;
                }
                if (i9 == 0) {
                    i11++;
                } else {
                    i10 = i11;
                    while (i10 > i12) {
                        int i13 = i10 - 1;
                        if (bArrM24760u[i13] != 0 || !m24748i(text.charAt(i13))) {
                            break;
                        }
                        i10--;
                    }
                    int i14 = i9 + i11;
                    iM24743d = m24743d(text, i14);
                    if (i10 >= i11 || iM24743d <= 0) {
                        i11 = i14;
                    }
                }
            }
            sb.append((CharSequence) text, i12, i10);
            sb.append("stripped");
            i11 = iM24743d;
        }
    }

    /* JADX INFO: renamed from: o */
    public final String m24754o(String body) {
        int iM24759t;
        int iM24758s;
        int iM24761v;
        if (Strings2.m7188b0(body, '\"', 0, false, 6, null) < 0) {
            return body;
        }
        StringBuilder sb = new StringBuilder(body.length());
        int i9 = 0;
        while (i9 < body.length()) {
            int iM24751l = m24751l(body, i9);
            if (iM24751l > 0) {
                iM24759t = iM24751l + i9;
                sb.append((CharSequence) body, i9, iM24759t);
            } else if (body.charAt(i9) != '\"') {
                sb.append(body.charAt(i9));
                i9++;
            } else {
                iM24759t = m24759t(body, i9);
                sb.append((CharSequence) body, i9, iM24759t);
                int iM24758s2 = m24758s(body, iM24759t);
                if (iM24758s2 < body.length() && body.charAt(iM24758s2) == ':') {
                    String strSubstring = body.substring(i9 + 1, iM24759t - 1);
                    Intrinsics.m19858e(strSubstring, "substring(...)");
                    if (m24749j(m24741b(strSubstring)) && (iM24761v = m24761v(body, (iM24758s = m24758s(body, iM24758s2 + 1)))) != iM24758s) {
                        sb.append((CharSequence) body, iM24759t, iM24758s);
                        sb.append('\"');
                        sb.append("stripped");
                        sb.append('\"');
                        i9 = iM24761v;
                    }
                }
            }
            i9 = iM24759t;
        }
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: p */
    public final String m24755p(String text) {
        int iM7188b0 = Strings2.m7188b0(text, '=', 0, false, 6, null);
        if (iM7188b0 < 0) {
            return text;
        }
        byte[] bArrM24760u = m24760u(text);
        StringBuilder sb = new StringBuilder(text.length());
        int i9 = 0;
        while (iM7188b0 >= 0) {
            int iM24756q = m24756q(text, bArrM24760u, iM7188b0, i9);
            if (iM24756q != iM7188b0) {
                String strSubstring = text.substring(iM24756q, iM7188b0);
                Intrinsics.m19858e(strSubstring, "substring(...)");
                if (m24749j(m24742c(strSubstring))) {
                    int i10 = iM7188b0 + 1;
                    int i11 = i10;
                    while (i11 < text.length() && !Strings2.m7162O("&\"\\", text.charAt(i11), false, 2, null) && !CharJVM.m6995c(text.charAt(i11))) {
                        i11++;
                    }
                    if (i11 > i10) {
                        sb.append((CharSequence) text, i9, i10);
                        sb.append("stripped");
                        i9 = i11;
                    }
                    iM7188b0 = Strings2.m7188b0(text, '=', i11, false, 4, null);
                }
            }
            iM7188b0 = Strings2.m7188b0(text, '=', iM7188b0 + 1, false, 4, null);
        }
        sb.append((CharSequence) text, i9, text.length());
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: q */
    public final int m24756q(String text, byte[] tokens, int equals, int limit) {
        while (equals > limit) {
            int i9 = equals - 1;
            byte b9 = tokens[i9];
            if (b9 == 0) {
                if (!m24744e(text.charAt(i9)) && !Strings2.m7162O("_.-", text.charAt(i9), false, 2, null)) {
                    break;
                }
                equals--;
            } else {
                if (b9 != 3 && b9 != 4) {
                    break;
                }
                equals--;
            }
        }
        return equals;
    }

    /* JADX INFO: renamed from: r */
    public final int m24757r(String text, int index) {
        int i9;
        return (text.charAt(index) == '%' && (i9 = index + 2) < text.length() && m24745f(text.charAt(index + 1)) && m24745f(text.charAt(i9))) ? 3 : 0;
    }

    /* JADX INFO: renamed from: s */
    public final int m24758s(String body, int start) {
        while (start < body.length() && CharJVM.m6995c(body.charAt(start))) {
            start++;
        }
        return start;
    }

    /* JADX INFO: renamed from: t */
    public final int m24759t(String body, int start) {
        int iMax = start + 1;
        while (iMax < body.length()) {
            char cCharAt = body.charAt(iMax);
            if (cCharAt == '\"') {
                return iMax + 1;
            }
            iMax = cCharAt == '\\' ? iMax + Math.max(1, m24751l(body, iMax)) : iMax + 1;
        }
        return body.length();
    }

    /* JADX INFO: renamed from: u */
    public final byte[] m24760u(String text) {
        byte[] bArr = new byte[text.length()];
        int i9 = 0;
        while (i9 < text.length()) {
            boolean z9 = text.charAt(i9) == '\\';
            int iM24751l = z9 ? m24751l(text, i9) : m24757r(text, i9);
            if (iM24751l == 0) {
                i9++;
            } else {
                bArr[i9] = z9 ? (byte) 1 : (byte) 3;
                byte b9 = z9 ? (byte) 2 : (byte) 4;
                i9 += iM24751l;
                for (int i10 = i9 + 1; i10 < i9; i10++) {
                    bArr[i10] = b9;
                }
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: v */
    public final int m24761v(String body, int start) {
        if (start >= body.length()) {
            return start;
        }
        char cCharAt = body.charAt(start);
        if (cCharAt == '\"') {
            return m24759t(body, start);
        }
        if (cCharAt == '{' || cCharAt == '[') {
            return m24740a(body, start);
        }
        while (start < body.length() && !Strings2.m7162O(",}] \t\r\n", body.charAt(start), false, 2, null)) {
            start++;
        }
        return start;
    }
}
