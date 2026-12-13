package p448t8;

import ch.qos.logback.core.CoreConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: t8.e, reason: use source file name */
/* JADX INFO: compiled from: MessageFormatter.java */
/* JADX INFO: loaded from: classes3.dex */
public final class MessageFormatter {
    /* JADX INFO: renamed from: a */
    public static final FormattingTuple m25056a(String str, Object[] objArr) {
        Throwable thM25064i = m25064i(objArr);
        if (thM25064i != null) {
            objArr = m25072q(objArr);
        }
        return m25057b(str, objArr, thM25064i);
    }

    /* JADX INFO: renamed from: b */
    public static final FormattingTuple m25057b(String str, Object[] objArr, Throwable th) {
        int i9;
        if (str == null) {
            return new FormattingTuple(null, objArr, th);
        }
        if (objArr == null) {
            return new FormattingTuple(str);
        }
        StringBuilder sb = new StringBuilder(str.length() + 50);
        int i10 = 0;
        int i11 = 0;
        while (i10 < objArr.length) {
            int iIndexOf = str.indexOf("{}", i11);
            if (iIndexOf == -1) {
                if (i11 == 0) {
                    return new FormattingTuple(str, objArr, th);
                }
                sb.append((CharSequence) str, i11, str.length());
                return new FormattingTuple(sb.toString(), objArr, th);
            }
            if (m25067l(str, iIndexOf)) {
                if (m25066k(str, iIndexOf)) {
                    sb.append((CharSequence) str, i11, iIndexOf - 1);
                    m25061f(sb, objArr[i10], new HashMap());
                } else {
                    i10--;
                    sb.append((CharSequence) str, i11, iIndexOf - 1);
                    sb.append(CoreConstants.CURLY_LEFT);
                    i9 = iIndexOf + 1;
                }
                i11 = i9;
                i10++;
            } else {
                sb.append((CharSequence) str, i11, iIndexOf);
                m25061f(sb, objArr[i10], new HashMap());
            }
            i9 = iIndexOf + 2;
            i11 = i9;
            i10++;
        }
        sb.append((CharSequence) str, i11, str.length());
        return new FormattingTuple(sb.toString(), objArr, th);
    }

    /* JADX INFO: renamed from: c */
    public static void m25058c(StringBuilder sb, boolean[] zArr) {
        sb.append('[');
        int length = zArr.length;
        for (int i9 = 0; i9 < length; i9++) {
            sb.append(zArr[i9]);
            if (i9 != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    /* JADX INFO: renamed from: d */
    public static void m25059d(StringBuilder sb, byte[] bArr) {
        sb.append('[');
        int length = bArr.length;
        for (int i9 = 0; i9 < length; i9++) {
            sb.append((int) bArr[i9]);
            if (i9 != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    /* JADX INFO: renamed from: e */
    public static void m25060e(StringBuilder sb, char[] cArr) {
        sb.append('[');
        int length = cArr.length;
        for (int i9 = 0; i9 < length; i9++) {
            sb.append(cArr[i9]);
            if (i9 != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    /* JADX INFO: renamed from: f */
    public static void m25061f(StringBuilder sb, Object obj, Map<Object[], Object> map) {
        if (obj == null) {
            sb.append("null");
            return;
        }
        if (!obj.getClass().isArray()) {
            m25070o(sb, obj);
            return;
        }
        if (obj instanceof boolean[]) {
            m25058c(sb, (boolean[]) obj);
            return;
        }
        if (obj instanceof byte[]) {
            m25059d(sb, (byte[]) obj);
            return;
        }
        if (obj instanceof char[]) {
            m25060e(sb, (char[]) obj);
            return;
        }
        if (obj instanceof short[]) {
            m25071p(sb, (short[]) obj);
            return;
        }
        if (obj instanceof int[]) {
            m25065j(sb, (int[]) obj);
            return;
        }
        if (obj instanceof long[]) {
            m25068m(sb, (long[]) obj);
            return;
        }
        if (obj instanceof float[]) {
            m25063h(sb, (float[]) obj);
        } else if (obj instanceof double[]) {
            m25062g(sb, (double[]) obj);
        } else {
            m25069n(sb, (Object[]) obj, map);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m25062g(StringBuilder sb, double[] dArr) {
        sb.append('[');
        int length = dArr.length;
        for (int i9 = 0; i9 < length; i9++) {
            sb.append(dArr[i9]);
            if (i9 != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    /* JADX INFO: renamed from: h */
    public static void m25063h(StringBuilder sb, float[] fArr) {
        sb.append('[');
        int length = fArr.length;
        for (int i9 = 0; i9 < length; i9++) {
            sb.append(fArr[i9]);
            if (i9 != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    /* JADX INFO: renamed from: i */
    public static Throwable m25064i(Object[] objArr) {
        if (objArr != null && objArr.length != 0) {
            Object obj = objArr[objArr.length - 1];
            if (obj instanceof Throwable) {
                return (Throwable) obj;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static void m25065j(StringBuilder sb, int[] iArr) {
        sb.append('[');
        int length = iArr.length;
        for (int i9 = 0; i9 < length; i9++) {
            sb.append(iArr[i9]);
            if (i9 != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m25066k(String str, int i9) {
        return i9 >= 2 && str.charAt(i9 - 2) == '\\';
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m25067l(String str, int i9) {
        return i9 != 0 && str.charAt(i9 - 1) == '\\';
    }

    /* JADX INFO: renamed from: m */
    public static void m25068m(StringBuilder sb, long[] jArr) {
        sb.append('[');
        int length = jArr.length;
        for (int i9 = 0; i9 < length; i9++) {
            sb.append(jArr[i9]);
            if (i9 != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    /* JADX INFO: renamed from: n */
    public static void m25069n(StringBuilder sb, Object[] objArr, Map<Object[], Object> map) {
        sb.append('[');
        if (map.containsKey(objArr)) {
            sb.append("...");
        } else {
            map.put(objArr, null);
            int length = objArr.length;
            for (int i9 = 0; i9 < length; i9++) {
                m25061f(sb, objArr[i9], map);
                if (i9 != length - 1) {
                    sb.append(", ");
                }
            }
            map.remove(objArr);
        }
        sb.append(']');
    }

    /* JADX INFO: renamed from: o */
    public static void m25070o(StringBuilder sb, Object obj) {
        try {
            sb.append(obj.toString());
        } catch (Throwable th) {
            Util5.m25087d("SLF4J: Failed toString() invocation on an object of type [" + obj.getClass().getName() + "]", th);
            sb.append("[FAILED toString()]");
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m25071p(StringBuilder sb, short[] sArr) {
        sb.append('[');
        int length = sArr.length;
        for (int i9 = 0; i9 < length; i9++) {
            sb.append((int) sArr[i9]);
            if (i9 != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    /* JADX INFO: renamed from: q */
    public static Object[] m25072q(Object[] objArr) {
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
