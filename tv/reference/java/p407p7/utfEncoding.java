package p407p7;

import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p7.j, reason: use source file name */
/* JADX INFO: compiled from: utfEncoding.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class utfEncoding {
    /* JADX INFO: renamed from: a */
    public static final byte[] m23234a(String[] strings) {
        Intrinsics.m19859f(strings, "strings");
        int length = 0;
        for (String str : strings) {
            length += str.length();
        }
        byte[] bArr = new byte[length];
        int i9 = 0;
        for (String str2 : strings) {
            int length2 = str2.length();
            int i10 = 0;
            while (i10 < length2) {
                bArr[i9] = (byte) str2.charAt(i10);
                i10++;
                i9++;
            }
        }
        return bArr;
    }
}
