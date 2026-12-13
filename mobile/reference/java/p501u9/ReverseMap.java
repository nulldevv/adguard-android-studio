package p501u9;

import java.net.InetAddress;

/* JADX INFO: renamed from: u9.B0, reason: use source file name */
/* JADX INFO: compiled from: ReverseMap.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ReverseMap {

    /* JADX INFO: renamed from: a */
    public static Name3 f40316a = Name3.m38647l("in-addr.arpa.");

    /* JADX INFO: renamed from: b */
    public static Name3 f40317b = Name3.m38647l("ip6.arpa.");

    /* JADX INFO: renamed from: a */
    public static Name3 m38489a(InetAddress inetAddress) {
        return m38490b(inetAddress.getAddress());
    }

    /* JADX INFO: renamed from: b */
    public static Name3 m38490b(byte[] bArr) {
        if (bArr.length != 4 && bArr.length != 16) {
            throw new IllegalArgumentException("array must contain 4 or 16 elements");
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (bArr.length == 4) {
            for (int length = bArr.length - 1; length >= 0; length--) {
                stringBuffer.append(bArr[length] & 255);
                if (length > 0) {
                    stringBuffer.append(".");
                }
            }
        } else {
            for (int length2 = bArr.length - 1; length2 >= 0; length2--) {
                int i10 = bArr[length2];
                int[] iArr = {(i10 & 255) >> 4, i10 & 15};
                for (int i11 = 1; i11 >= 0; i11--) {
                    stringBuffer.append(Integer.toHexString(iArr[i11]));
                    if (length2 > 0 || i11 > 0) {
                        stringBuffer.append(".");
                    }
                }
            }
        }
        try {
            return bArr.length == 4 ? Name3.m38648n(stringBuffer.toString(), f40316a) : Name3.m38648n(stringBuffer.toString(), f40317b);
        } catch (TextParseException unused) {
            throw new IllegalStateException("name cannot be invalid");
        }
    }
}
