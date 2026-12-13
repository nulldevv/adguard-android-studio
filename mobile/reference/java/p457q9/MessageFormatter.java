package p457q9;

import ch.qos.logback.core.CoreConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: q9.e, reason: use source file name */
/* JADX INFO: compiled from: MessageFormatter.java */
/* JADX INFO: loaded from: classes3.dex */
public final class MessageFormatter {
    /* JADX INFO: renamed from: a */
    public static final FormattingTuple m37660a(String str, Object[] objArr) {
        Throwable thM37668i = m37668i(objArr);
        if (thM37668i != null) {
            objArr = m37676q(objArr);
        }
        return m37661b(str, objArr, thM37668i);
    }

    /* JADX INFO: renamed from: b */
    public static final FormattingTuple m37661b(String str, Object[] objArr, Throwable th) {
        int i10;
        if (str == null) {
            return new FormattingTuple(null, objArr, th);
        }
        if (objArr == null) {
            return new FormattingTuple(str);
        }
        StringBuilder sb = new StringBuilder(str.length() + 50);
        int i11 = 0;
        int i12 = 0;
        while (i11 < objArr.length) {
            int iIndexOf = str.indexOf("{}", i12);
            if (iIndexOf == -1) {
                if (i12 == 0) {
                    return new FormattingTuple(str, objArr, th);
                }
                sb.append((CharSequence) str, i12, str.length());
                return new FormattingTuple(sb.toString(), objArr, th);
            }
            if (m37671l(str, iIndexOf)) {
                if (m37670k(str, iIndexOf)) {
                    sb.append((CharSequence) str, i12, iIndexOf - 1);
                    m37665f(sb, objArr[i11], new HashMap());
                } else {
                    i11--;
                    sb.append((CharSequence) str, i12, iIndexOf - 1);
                    sb.append(CoreConstants.CURLY_LEFT);
                    i10 = iIndexOf + 1;
                }
                i12 = i10;
                i11++;
            } else {
                sb.append((CharSequence) str, i12, iIndexOf);
                m37665f(sb, objArr[i11], new HashMap());
            }
            i10 = iIndexOf + 2;
            i12 = i10;
            i11++;
        }
        sb.append((CharSequence) str, i12, str.length());
        return new FormattingTuple(sb.toString(), objArr, th);
    }

    /* JADX INFO: renamed from: c */
    public static void m37662c(StringBuilder sb, boolean[] zArr) {
        sb.append('[');
        int length = zArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            sb.append(zArr[i10]);
            if (i10 != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    /* JADX INFO: renamed from: d */
    public static void m37663d(StringBuilder sb, byte[] bArr) {
        sb.append('[');
        int length = bArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            sb.append((int) bArr[i10]);
            if (i10 != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    /* JADX INFO: renamed from: e */
    public static void m37664e(StringBuilder sb, char[] cArr) {
        sb.append('[');
        int length = cArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            sb.append(cArr[i10]);
            if (i10 != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    /* JADX INFO: renamed from: f */
    public static void m37665f(StringBuilder sb, Object obj, Map<Object[], Object> map) {
        if (obj == null) {
            sb.append("null");
            return;
        }
        if (!obj.getClass().isArray()) {
            m37674o(sb, obj);
            return;
        }
        if (obj instanceof boolean[]) {
            m37662c(sb, (boolean[]) obj);
            return;
        }
        if (obj instanceof byte[]) {
            m37663d(sb, (byte[]) obj);
            return;
        }
        if (obj instanceof char[]) {
            m37664e(sb, (char[]) obj);
            return;
        }
        if (obj instanceof short[]) {
            m37675p(sb, (short[]) obj);
            return;
        }
        if (obj instanceof int[]) {
            m37669j(sb, (int[]) obj);
            return;
        }
        if (obj instanceof long[]) {
            m37672m(sb, (long[]) obj);
            return;
        }
        if (obj instanceof float[]) {
            m37667h(sb, (float[]) obj);
        } else if (obj instanceof double[]) {
            m37666g(sb, (double[]) obj);
        } else {
            m37673n(sb, (Object[]) obj, map);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m37666g(StringBuilder sb, double[] dArr) {
        sb.append('[');
        int length = dArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            sb.append(dArr[i10]);
            if (i10 != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    /* JADX INFO: renamed from: h */
    public static void m37667h(StringBuilder sb, float[] fArr) {
        sb.append('[');
        int length = fArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            sb.append(fArr[i10]);
            if (i10 != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    /* JADX INFO: renamed from: i */
    public static Throwable m37668i(Object[] objArr) {
        if (objArr != null && objArr.length != 0) {
            Object obj = objArr[objArr.length - 1];
            if (obj instanceof Throwable) {
                return (Throwable) obj;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static void m37669j(StringBuilder sb, int[] iArr) {
        sb.append('[');
        int length = iArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            sb.append(iArr[i10]);
            if (i10 != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m37670k(String str, int i10) {
        return i10 >= 2 && str.charAt(i10 - 2) == '\\';
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m37671l(String str, int i10) {
        return i10 != 0 && str.charAt(i10 - 1) == '\\';
    }

    /* JADX INFO: renamed from: m */
    public static void m37672m(StringBuilder sb, long[] jArr) {
        sb.append('[');
        int length = jArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            sb.append(jArr[i10]);
            if (i10 != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    /* JADX INFO: renamed from: n */
    public static void m37673n(StringBuilder sb, Object[] objArr, Map<Object[], Object> map) {
        sb.append('[');
        if (map.containsKey(objArr)) {
            sb.append("...");
        } else {
            map.put(objArr, null);
            int length = objArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                m37665f(sb, objArr[i10], map);
                if (i10 != length - 1) {
                    sb.append(", ");
                }
            }
            map.remove(objArr);
        }
        sb.append(']');
    }

    /* JADX INFO: renamed from: o */
    public static void m37674o(StringBuilder sb, Object obj) {
        try {
            sb.append(obj.toString());
        } catch (Throwable th) {
            Util5.m37691d("SLF4J: Failed toString() invocation on an object of type [" + obj.getClass().getName() + "]", th);
            sb.append("[FAILED toString()]");
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m37675p(StringBuilder sb, short[] sArr) {
        sb.append('[');
        int length = sArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            sb.append((int) sArr[i10]);
            if (i10 != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    /* JADX INFO: renamed from: q */
    public static Object[] m37676q(Object[] objArr) {
        if (objArr == null || objArr.length == 0) {
            throw new IllegalStateException("non-sensical empty or null argument array");
        }
        int length = objArr.length - 1;
        Object[] objArr2 = new Object[length];
        if (length > 0) {
            System.arraycopy(objArr, 0, objArr2, 0, length);
        }
        return objArr2;
    }
}
