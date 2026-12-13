package p488x8;

import java.net.InetAddress;

/* JADX INFO: renamed from: x8.B0, reason: use source file name */
/* JADX INFO: compiled from: ReverseMap.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ReverseMap {

    /* JADX INFO: renamed from: a */
    public static Name3 f21408a = Name3.m25959l("in-addr.arpa.");

    /* JADX INFO: renamed from: b */
    public static Name3 f21409b = Name3.m25959l("ip6.arpa.");

    /* JADX INFO: renamed from: a */
    public static Name3 m25801a(InetAddress inetAddress) {
        return m25802b(inetAddress.getAddress());
    }

    /* JADX INFO: renamed from: b */
    public static Name3 m25802b(byte[] bArr) {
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
                int i9 = bArr[length2];
                int[] iArr = {(i9 & 255) >> 4, i9 & 15};
                for (int i10 = 1; i10 >= 0; i10--) {
                    stringBuffer.append(Integer.toHexString(iArr[i10]));
                    if (length2 > 0 || i10 > 0) {
                        stringBuffer.append(".");
                    }
                }
            }
        }
        try {
            return bArr.length == 4 ? Name3.m25960o(stringBuffer.toString(), f21408a) : Name3.m25960o(stringBuffer.toString(), f21409b);
        } catch (TextParseException unused) {
            throw new IllegalStateException("name cannot be invalid");
        }
    }
}
