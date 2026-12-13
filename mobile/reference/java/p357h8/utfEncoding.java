package p357h8;

import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: h8.j, reason: use source file name */
/* JADX INFO: compiled from: utfEncoding.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class utfEncoding {
    /* JADX INFO: renamed from: a */
    public static final byte[] m29634a(String[] strings) {
        Intrinsics3.m34267g(strings, "strings");
        int length = 0;
        for (String str : strings) {
            length += str.length();
        }
        byte[] bArr = new byte[length];
        int i10 = 0;
        for (String str2 : strings) {
            int length2 = str2.length();
            int i11 = 0;
            while (i11 < length2) {
                bArr[i10] = (byte) str2.charAt(i11);
                i11++;
                i10++;
            }
        }
        return bArr;
    }
}
