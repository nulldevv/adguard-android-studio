package p236X5;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: renamed from: X5.d, reason: use source file name */
/* JADX INFO: compiled from: JsonScope.java */
/* JADX INFO: loaded from: classes2.dex */
public final class JsonScope {
    /* JADX INFO: renamed from: a */
    public static String m13550a(int i10, int[] iArr, String[] strArr, int[] iArr2) {
        StringBuilder sb = new StringBuilder();
        sb.append(CoreConstants.DOLLAR);
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = iArr[i11];
            if (i12 == 1 || i12 == 2) {
                sb.append('[');
                sb.append(iArr2[i11]);
                sb.append(']');
            } else if (i12 == 3 || i12 == 4 || i12 == 5) {
                sb.append(CoreConstants.DOT);
                String str = strArr[i11];
                if (str != null) {
                    sb.append(str);
                }
            }
        }
        return sb.toString();
    }
}
