package p176T4;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: renamed from: T4.d, reason: use source file name */
/* JADX INFO: compiled from: JsonScope.java */
/* JADX INFO: loaded from: classes2.dex */
public final class JsonScope {
    /* JADX INFO: renamed from: a */
    public static String m6367a(int i9, int[] iArr, String[] strArr, int[] iArr2) {
        StringBuilder sb = new StringBuilder();
        sb.append(CoreConstants.DOLLAR);
        for (int i10 = 0; i10 < i9; i10++) {
            int i11 = iArr[i10];
            if (i11 == 1 || i11 == 2) {
                sb.append('[');
                sb.append(iArr2[i10]);
                sb.append(']');
            } else if (i11 == 3 || i11 == 4 || i11 == 5) {
                sb.append(CoreConstants.DOT);
                String str = strArr[i10];
                if (str != null) {
                    sb.append(str);
                }
            }
        }
        return sb.toString();
    }
}
