package p488x8;

import java.net.InetAddress;

/* JADX INFO: renamed from: x8.a, reason: use source file name */
/* JADX INFO: compiled from: A6Record.java */
/* JADX INFO: loaded from: classes3.dex */
public class A6Record extends Record {

    /* JADX INFO: renamed from: m */
    public int f21556m;

    /* JADX INFO: renamed from: n */
    public InetAddress f21557n;

    /* JADX INFO: renamed from: o */
    public Name3 f21558o;

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m26061l(this.f21556m);
        InetAddress inetAddress = this.f21557n;
        if (inetAddress != null) {
            int i9 = (135 - this.f21556m) / 8;
            dNSOutput.m26056g(inetAddress.getAddress(), 16 - i9, i9);
        }
        Name3 name3 = this.f21558o;
        if (name3 != null) {
            name3.m25962A(dNSOutput, null, z9);
        }
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: p */
    public Record mo25798p() {
        return new A6Record();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) throws WireParseException {
        int iM26033j = dNSInput.m26033j();
        this.f21556m = iM26033j;
        int i9 = (135 - iM26033j) / 8;
        if (iM26033j < 128) {
            byte[] bArr = new byte[16];
            dNSInput.m26027d(bArr, 16 - i9, i9);
            this.f21557n = InetAddress.getByAddress(bArr);
        }
        if (this.f21556m > 0) {
            this.f21558o = new Name3(dNSInput);
        }
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f21556m);
        if (this.f21557n != null) {
            stringBuffer.append(" ");
            stringBuffer.append(this.f21557n.getHostAddress());
        }
        if (this.f21558o != null) {
            stringBuffer.append(" ");
            stringBuffer.append(this.f21558o);
        }
        return stringBuffer.toString();
    }
}
