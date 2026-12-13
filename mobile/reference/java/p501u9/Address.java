package p501u9;

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;

/* JADX INFO: renamed from: u9.g, reason: use source file name */
/* JADX INFO: compiled from: Address.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Address {
    /* JADX INFO: renamed from: a */
    public static int m38622a(int i10) {
        if (i10 == 1) {
            return 4;
        }
        if (i10 == 2) {
            return 16;
        }
        throw new IllegalArgumentException("unknown address family");
    }

    /* JADX INFO: renamed from: b */
    public static int m38623b(InetAddress inetAddress) {
        if (inetAddress instanceof Inet4Address) {
            return 1;
        }
        if (inetAddress instanceof Inet6Address) {
            return 2;
        }
        throw new IllegalArgumentException("unknown address family");
    }

    /* JADX INFO: renamed from: c */
    public static String m38624c(byte[] bArr) {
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
    public static InetAddress m38625d(InetAddress inetAddress, int i10) {
        int i11;
        int iM38622a = m38622a(m38623b(inetAddress)) * 8;
        if (i10 < 0 || i10 > iM38622a) {
            throw new IllegalArgumentException("invalid mask length");
        }
        if (i10 == iM38622a) {
            return inetAddress;
        }
        byte[] address = inetAddress.getAddress();
        int i12 = i10 / 8;
        int i13 = i12 + 1;
        while (true) {
            if (i13 >= address.length) {
                break;
            }
            address[i13] = 0;
            i13++;
        }
        int i14 = 0;
        for (i11 = 0; i11 < i10 % 8; i11++) {
            i14 |= 1 << (7 - i11);
        }
        address[i12] = (byte) (address[i12] & i14);
        try {
            return InetAddress.getByAddress(address);
        } catch (UnknownHostException unused) {
            throw new IllegalArgumentException("invalid address");
        }
    }
}
