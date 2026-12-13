package p530x5;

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
import p139N8.CharJVM;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.Collections4;
import p334f7.Maps2;
import p334f7.PrimitiveIterators;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x5.s, reason: use source file name */
/* JADX INFO: compiled from: ResponseBodyMasker.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0012\n\u0002\b\u0010\n\u0002\u0010\f\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0007J\u001f\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0007J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0007J/\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u0007J\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010\u0007J\u0017\u0010 \u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\rH\u0002¢\u0006\u0004\b#\u0010\u0010J\u001f\u0010$\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\rH\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\rH\u0002¢\u0006\u0004\b&\u0010\u0010J\u001f\u0010(\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\rH\u0002¢\u0006\u0004\b(\u0010\u0010J\u0017\u0010+\u001a\u00020\t2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\t2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b-\u0010,J\u0017\u0010.\u001a\u00020\t2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b.\u0010,J\u0017\u0010/\u001a\u00020\t2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b/\u0010,J\u0017\u00100\u001a\u00020\t2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b0\u0010,R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u0004018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00102R \u00106\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020)048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00105R$\u0010;\u001a\u00020\r2\u0006\u00107\u001a\u00020\r8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b(\u00108\u001a\u0004\b9\u0010:¨\u0006<"}, m34209d2 = {"Lx5/s;", "", "<init>", "()V", "", "body", "m", "(Ljava/lang/String;)Ljava/lang/String;", Action.NAME_ATTRIBUTE, "", "j", "(Ljava/lang/String;)Z", "o", "", "start", "t", "(Ljava/lang/String;I)I", "v", "a", "s", "raw", "b", "text", "p", "", "tokens", "equals", "limit", "q", "(Ljava/lang/String;[BII)I", "c", "n", "u", "(Ljava/lang/String;)[B", "index", "l", "k", "(Ljava/lang/String;I)Z", "r", "from", DateTokenConverter.CONVERTER_KEY, "", "char", "f", "(C)Z", "h", "e", "g", IntegerTokenConverter.CONVERTER_KEY, "", "Ljava/util/List;", "SECRET_SUFFIXES", "", "Ljava/util/Map;", "JSON_ESCAPES", "<set-?>", "I", "getCalls$common_release", "()I", "calls", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ResponseBodyMasker {

    /* JADX INFO: renamed from: a */
    public static final ResponseBodyMasker f41799a = new ResponseBodyMasker();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final List<String> SECRET_SUFFIXES = Collections4.m28627p("license_key_owner", "license_key", "token", NotificationCompat.CATEGORY_EMAIL, "password", "secret");

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Map<Character, Character> JSON_ESCAPES;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static int calls;

    static {
        Tuples tuplesM27680a = Tuples3.m27680a('\"', '\"');
        Character chValueOf = Character.valueOf(CoreConstants.ESCAPE_CHAR);
        Tuples tuplesM27680a2 = Tuples3.m27680a(chValueOf, chValueOf);
        Character chValueOf2 = Character.valueOf(JsonPointer.SEPARATOR);
        JSON_ESCAPES = Maps2.m28281k(tuplesM27680a, tuplesM27680a2, Tuples3.m27680a(chValueOf2, chValueOf2), Tuples3.m27680a('b', '\b'), Tuples3.m27680a('f', '\f'), Tuples3.m27680a('n', '\n'), Tuples3.m27680a('r', '\r'), Tuples3.m27680a('t', '\t'));
    }

    /* JADX INFO: renamed from: a */
    public final int m39931a(String body, int start) {
        int i10 = 0;
        while (start < body.length()) {
            char cCharAt = body.charAt(start);
            if (cCharAt == '\"') {
                start = m39950t(body, start);
            } else if (cCharAt == '\\') {
                start += Math.max(1, m39942l(body, start));
            } else {
                if (cCharAt == '{' || cCharAt == '[') {
                    i10++;
                } else if ((cCharAt == '}' || cCharAt == ']') && (i10 = i10 - 1) == 0) {
                    return start + 1;
                }
                start++;
            }
        }
        return body.length();
    }

    /* JADX INFO: renamed from: b */
    public final String m39932b(String raw) {
        if (Strings2.m9042b0(raw, CoreConstants.ESCAPE_CHAR, 0, false, 6, null) < 0) {
            return raw;
        }
        StringBuilder sb = new StringBuilder(raw.length());
        int iMax = 0;
        while (iMax < raw.length()) {
            int iM39942l = m39942l(raw, iMax);
            if (iM39942l == 2) {
                sb.append(((Character) Maps2.m28279i(JSON_ESCAPES, Character.valueOf(raw.charAt(iMax + 1)))).charValue());
            } else if (iM39942l != 6) {
                sb.append(raw.charAt(iMax));
            } else {
                String strSubstring = raw.substring(iMax + 2, iMax + iM39942l);
                Intrinsics3.m34266f(strSubstring, "substring(...)");
                sb.append((char) Integer.parseInt(strSubstring, CharJVM.m8842a(16)));
            }
            iMax += Math.max(1, iM39942l);
        }
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: c */
    public final String m39933c(String raw) {
        if (Strings2.m9042b0(raw, CoreConstants.PERCENT_CHAR, 0, false, 6, null) < 0) {
            return raw;
        }
        StringBuilder sb = new StringBuilder(raw.length());
        int i10 = 0;
        while (i10 < raw.length()) {
            if (m39948r(raw, i10) > 0) {
                int i11 = i10 + 1;
                i10 += 3;
                String strSubstring = raw.substring(i11, i10);
                Intrinsics3.m34266f(strSubstring, "substring(...)");
                sb.append((char) Integer.parseInt(strSubstring, CharJVM.m8842a(16)));
            } else {
                sb.append(raw.charAt(i10));
                i10++;
            }
        }
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: d */
    public final int m39934d(String text, int from) {
        int i10 = -1;
        int i11 = 0;
        while (from < text.length() && m39935e(text.charAt(from))) {
            int i12 = from;
            boolean z9 = true;
            while (i12 < text.length() && m39937g(text.charAt(i12))) {
                z9 = z9 && m39938h(text.charAt(i12));
                i12++;
                if (i11 > 0 && z9 && i12 - from >= 2) {
                    i10 = i12;
                }
            }
            if (text.charAt(i12 - 1) == '-' || i12 >= text.length() || text.charAt(i12) != '.') {
                break;
            }
            i11++;
            from = i12 + 1;
        }
        return i10;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m39935e(char c10) {
        return m39938h(c10) || ('0' <= c10 && c10 < ':');
    }

    /* JADX INFO: renamed from: f */
    public final boolean m39936f(char c10) {
        return ('0' <= c10 && c10 < ':') || ('a' <= c10 && c10 < 'g') || ('A' <= c10 && c10 < 'G');
    }

    /* JADX INFO: renamed from: g */
    public final boolean m39937g(char c10) {
        return m39935e(c10) || c10 == '-';
    }

    /* JADX INFO: renamed from: h */
    public final boolean m39938h(char c10) {
        return ('a' <= c10 && c10 < '{') || ('A' <= c10 && c10 < '[');
    }

    /* JADX INFO: renamed from: i */
    public final boolean m39939i(char c10) {
        return m39935e(c10) || Strings2.m9016O("._+-", c10, false, 2, null);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m39940j(String name) {
        String lowerCase = name.toLowerCase(Locale.ROOT);
        Intrinsics3.m34266f(lowerCase, "toLowerCase(...)");
        List<String> list = SECRET_SUFFIXES;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (StringsJVM.m8995w(lowerCase, (String) it.next(), false, 2, null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m39941k(String text, int index) {
        int i10 = index + 6;
        if (i10 <= text.length()) {
            Iterable iterableM40833q = _Ranges.m40833q(index + 2, i10);
            if (!(iterableM40833q instanceof Collection) || !((Collection) iterableM40833q).isEmpty()) {
                Iterator it = iterableM40833q.iterator();
                while (it.hasNext()) {
                    if (!f41799a.m39936f(text.charAt(((PrimitiveIterators) it).nextInt()))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public final int m39942l(String text, int index) {
        int i10;
        if (text.charAt(index) != '\\' || (i10 = index + 1) >= text.length()) {
            return 0;
        }
        if (JSON_ESCAPES.containsKey(Character.valueOf(text.charAt(i10)))) {
            return 2;
        }
        return (text.charAt(i10) == 'u' && m39941k(text, index)) ? 6 : 0;
    }

    /* JADX INFO: renamed from: m */
    public final String m39943m(String body) {
        Intrinsics3.m34267g(body, "body");
        calls++;
        return body.length() == 0 ? body : m39944n(m39946p(m39945o(body)));
    }

    /* JADX INFO: renamed from: n */
    public final String m39944n(String text) {
        int i10;
        int i11;
        int iM39934d;
        if (Strings2.m9042b0(text, '@', 0, false, 6, null) < 0 && Strings2.m9044c0(text, "%40", 0, false, 6, null) < 0) {
            return text;
        }
        byte[] bArrM39951u = m39951u(text);
        StringBuilder sb = new StringBuilder(text.length());
        int i12 = 0;
        while (true) {
            int i13 = i12;
            while (true) {
                if (i12 >= text.length()) {
                    sb.append((CharSequence) text, i13, text.length());
                    String string = sb.toString();
                    Intrinsics3.m34266f(string, "toString(...)");
                    return string;
                }
                if (text.charAt(i12) == '@') {
                    i10 = 1;
                } else {
                    i10 = (bArrM39951u[i12] == 3 && StringsJVM.m8987J(text, "%40", i12, false, 4, null)) ? 3 : 0;
                }
                if (i10 == 0) {
                    i12++;
                } else {
                    i11 = i12;
                    while (i11 > i13) {
                        int i14 = i11 - 1;
                        if (bArrM39951u[i14] != 0 || !m39939i(text.charAt(i14))) {
                            break;
                        }
                        i11--;
                    }
                    int i15 = i10 + i12;
                    iM39934d = m39934d(text, i15);
                    if (i11 >= i12 || iM39934d <= 0) {
                        i12 = i15;
                    }
                }
            }
            sb.append((CharSequence) text, i13, i11);
            sb.append("stripped");
            i12 = iM39934d;
        }
    }

    /* JADX INFO: renamed from: o */
    public final String m39945o(String body) {
        int iM39950t;
        int iM39949s;
        int iM39952v;
        if (Strings2.m9042b0(body, '\"', 0, false, 6, null) < 0) {
            return body;
        }
        StringBuilder sb = new StringBuilder(body.length());
        int i10 = 0;
        while (i10 < body.length()) {
            int iM39942l = m39942l(body, i10);
            if (iM39942l > 0) {
                iM39950t = iM39942l + i10;
                sb.append((CharSequence) body, i10, iM39950t);
            } else if (body.charAt(i10) != '\"') {
                sb.append(body.charAt(i10));
                i10++;
            } else {
                iM39950t = m39950t(body, i10);
                sb.append((CharSequence) body, i10, iM39950t);
                int iM39949s2 = m39949s(body, iM39950t);
                if (iM39949s2 < body.length() && body.charAt(iM39949s2) == ':') {
                    String strSubstring = body.substring(i10 + 1, iM39950t - 1);
                    Intrinsics3.m34266f(strSubstring, "substring(...)");
                    if (m39940j(m39932b(strSubstring)) && (iM39952v = m39952v(body, (iM39949s = m39949s(body, iM39949s2 + 1)))) != iM39949s) {
                        sb.append((CharSequence) body, iM39950t, iM39949s);
                        sb.append('\"');
                        sb.append("stripped");
                        sb.append('\"');
                        i10 = iM39952v;
                    }
                }
            }
            i10 = iM39950t;
        }
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: p */
    public final String m39946p(String text) {
        int iM9042b0 = Strings2.m9042b0(text, '=', 0, false, 6, null);
        if (iM9042b0 < 0) {
            return text;
        }
        byte[] bArrM39951u = m39951u(text);
        StringBuilder sb = new StringBuilder(text.length());
        int i10 = 0;
        while (iM9042b0 >= 0) {
            int iM39947q = m39947q(text, bArrM39951u, iM9042b0, i10);
            if (iM39947q != iM9042b0) {
                String strSubstring = text.substring(iM39947q, iM9042b0);
                Intrinsics3.m34266f(strSubstring, "substring(...)");
                if (m39940j(m39933c(strSubstring))) {
                    int i11 = iM9042b0 + 1;
                    int i12 = i11;
                    while (i12 < text.length() && !Strings2.m9016O("&\"\\", text.charAt(i12), false, 2, null) && !CharJVM.m8844c(text.charAt(i12))) {
                        i12++;
                    }
                    if (i12 > i11) {
                        sb.append((CharSequence) text, i10, i11);
                        sb.append("stripped");
                        i10 = i12;
                    }
                    iM9042b0 = Strings2.m9042b0(text, '=', i12, false, 4, null);
                }
            }
            iM9042b0 = Strings2.m9042b0(text, '=', iM9042b0 + 1, false, 4, null);
        }
        sb.append((CharSequence) text, i10, text.length());
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: q */
    public final int m39947q(String text, byte[] tokens, int equals, int limit) {
        while (equals > limit) {
            int i10 = equals - 1;
            byte b10 = tokens[i10];
            if (b10 == 0) {
                if (!m39935e(text.charAt(i10)) && !Strings2.m9016O("_.-", text.charAt(i10), false, 2, null)) {
                    break;
                }
                equals--;
            } else {
                if (b10 != 3 && b10 != 4) {
                    break;
                }
                equals--;
            }
        }
        return equals;
    }

    /* JADX INFO: renamed from: r */
    public final int m39948r(String text, int index) {
        int i10;
        return (text.charAt(index) == '%' && (i10 = index + 2) < text.length() && m39936f(text.charAt(index + 1)) && m39936f(text.charAt(i10))) ? 3 : 0;
    }

    /* JADX INFO: renamed from: s */
    public final int m39949s(String body, int start) {
        while (start < body.length() && CharJVM.m8844c(body.charAt(start))) {
            start++;
        }
        return start;
    }

    /* JADX INFO: renamed from: t */
    public final int m39950t(String body, int start) {
        int iMax = start + 1;
        while (iMax < body.length()) {
            char cCharAt = body.charAt(iMax);
            if (cCharAt == '\"') {
                return iMax + 1;
            }
            iMax = cCharAt == '\\' ? iMax + Math.max(1, m39942l(body, iMax)) : iMax + 1;
        }
        return body.length();
    }

    /* JADX INFO: renamed from: u */
    public final byte[] m39951u(String text) {
        byte[] bArr = new byte[text.length()];
        int i10 = 0;
        while (i10 < text.length()) {
            boolean z9 = text.charAt(i10) == '\\';
            int iM39942l = z9 ? m39942l(text, i10) : m39948r(text, i10);
            if (iM39942l == 0) {
                i10++;
            } else {
                bArr[i10] = z9 ? (byte) 1 : (byte) 3;
                byte b10 = z9 ? (byte) 2 : (byte) 4;
                i10 += iM39942l;
                for (int i11 = i10 + 1; i11 < i10; i11++) {
                    bArr[i11] = b10;
                }
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: v */
    public final int m39952v(String body, int start) {
        if (start >= body.length()) {
            return start;
        }
        char cCharAt = body.charAt(start);
        if (cCharAt == '\"') {
            return m39950t(body, start);
        }
        if (cCharAt == '{' || cCharAt == '[') {
            return m39931a(body, start);
        }
        while (start < body.length() && !Strings2.m9016O(",}] \t\r\n", body.charAt(start), false, 2, null)) {
            start++;
        }
        return start;
    }
}
