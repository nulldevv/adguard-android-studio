package p488x8;

import java.net.InetAddress;
import java.net.UnknownHostException;

/* JADX INFO: renamed from: x8.f, reason: use source file name */
/* JADX INFO: compiled from: ARecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class ARecord extends Record {

    /* JADX INFO: renamed from: m */
    public int f21589m;

    /* JADX INFO: renamed from: I */
    public static final int m25931I(byte[] bArr) {
        return (bArr[3] & 255) | ((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8);
    }

    /* JADX INFO: renamed from: K */
    public static final byte[] m25932K(int i9) {
        return new byte[]{(byte) ((i9 >>> 24) & 255), (byte) ((i9 >>> 16) & 255), (byte) ((i9 >>> 8) & 255), (byte) (i9 & 255)};
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m26060k(((long) this.f21589m) & 4294967295L);
    }

    /* JADX INFO: renamed from: J */
    public InetAddress m25933J() {
        try {
            Name3 name3 = this.f21684e;
            return name3 == null ? InetAddress.getByAddress(m25932K(this.f21589m)) : InetAddress.getByAddress(name3.toString(), m25932K(this.f21589m));
        } catch (UnknownHostException unused) {
            return null;
        }
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: p */
    public Record mo25798p() {
        return new ARecord();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) {
        this.f21589m = m25931I(dNSInput.m26029f(4));
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        return Address.m25936c(m25932K(this.f21589m));
    }
}
