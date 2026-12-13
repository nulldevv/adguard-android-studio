package p501u9;

import java.net.InetAddress;
import java.net.UnknownHostException;

/* JADX INFO: renamed from: u9.f, reason: use source file name */
/* JADX INFO: compiled from: ARecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class ARecord extends Record {

    /* JADX INFO: renamed from: m */
    public int f40497m;

    /* JADX INFO: renamed from: I */
    public static final int m38619I(byte[] bArr) {
        return (bArr[3] & 255) | ((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8);
    }

    /* JADX INFO: renamed from: K */
    public static final byte[] m38620K(int i10) {
        return new byte[]{(byte) ((i10 >>> 24) & 255), (byte) ((i10 >>> 16) & 255), (byte) ((i10 >>> 8) & 255), (byte) (i10 & 255)};
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m38748k(((long) this.f40497m) & 4294967295L);
    }

    /* JADX INFO: renamed from: J */
    public InetAddress m38621J() {
        try {
            Name3 name3 = this.f40592e;
            return name3 == null ? InetAddress.getByAddress(m38620K(this.f40497m)) : InetAddress.getByAddress(name3.toString(), m38620K(this.f40497m));
        } catch (UnknownHostException unused) {
            return null;
        }
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: o */
    public Record mo38486o() {
        return new ARecord();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) {
        this.f40497m = m38619I(dNSInput.m38717f(4));
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        return Address.m38624c(m38620K(this.f40497m));
    }
}
