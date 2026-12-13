package p488x8;

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;

/* JADX INFO: renamed from: x8.g, reason: use source file name */
/* JADX INFO: compiled from: Address.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Address {
    /* JADX INFO: renamed from: a */
    public static int m25934a(int i9) {
        if (i9 == 1) {
            return 4;
        }
        if (i9 == 2) {
            return 16;
        }
        throw new IllegalArgumentException("unknown address family");
    }

    /* JADX INFO: renamed from: b */
    public static int m25935b(InetAddress inetAddress) {
        if (inetAddress instanceof Inet4Address) {
            return 1;
        }
        if (inetAddress instanceof Inet6Address) {
            return 2;
        }
        throw new IllegalArgumentException("unknown address family");
    }

    /* JADX INFO: renamed from: c */
    public static String m25936c(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(bArr[0] & 255);
        stringBuffer.append(".");
        stringBuffer.append(bArr[1] & 255);
        stringBuffer.append(".");
        stringBuffer.append(bArr[2] & 255);
        stringBuffer.append(".");
        stringBuffer.append(bArr[3] & 255);
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: d */
    public static InetAddress m25937d(InetAddress inetAddress, int i9) {
        int i10;
        int iM25934a = m25934a(m25935b(inetAddress)) * 8;
        if (i9 < 0 || i9 > iM25934a) {
            throw new IllegalArgumentException("invalid mask length");
        }
        if (i9 == iM25934a) {
            return inetAddress;
        }
        byte[] address = inetAddress.getAddress();
        int i11 = i9 / 8;
        int i12 = i11 + 1;
        while (true) {
            if (i12 >= address.length) {
                break;
            }
            address[i12] = 0;
            i12++;
        }
        int i13 = 0;
        for (i10 = 0; i10 < i9 % 8; i10++) {
            i13 |= 1 << (7 - i10);
        }
        address[i11] = (byte) (address[i11] & i13);
        try {
            return InetAddress.getByAddress(address);
        } catch (UnknownHostException unused) {
            throw new IllegalArgumentException("invalid address");
        }
    }
}
