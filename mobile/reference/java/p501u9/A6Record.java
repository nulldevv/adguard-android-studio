package p501u9;

import java.net.InetAddress;

/* JADX INFO: renamed from: u9.a, reason: use source file name */
/* JADX INFO: compiled from: A6Record.java */
/* JADX INFO: loaded from: classes3.dex */
public class A6Record extends Record {

    /* JADX INFO: renamed from: m */
    public int f40464m;

    /* JADX INFO: renamed from: n */
    public InetAddress f40465n;

    /* JADX INFO: renamed from: o */
    public Name3 f40466o;

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m38749l(this.f40464m);
        InetAddress inetAddress = this.f40465n;
        if (inetAddress != null) {
            int i10 = (135 - this.f40464m) / 8;
            dNSOutput.m38744g(inetAddress.getAddress(), 16 - i10, i10);
        }
        Name3 name3 = this.f40466o;
        if (name3 != null) {
            name3.m38650A(dNSOutput, null, z9);
        }
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: o */
    public Record mo38486o() {
        return new A6Record();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) throws WireParseException {
        int iM38721j = dNSInput.m38721j();
        this.f40464m = iM38721j;
        int i10 = (135 - iM38721j) / 8;
        if (iM38721j < 128) {
            byte[] bArr = new byte[16];
            dNSInput.m38715d(bArr, 16 - i10, i10);
            this.f40465n = InetAddress.getByAddress(bArr);
        }
        if (this.f40464m > 0) {
            this.f40466o = new Name3(dNSInput);
        }
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f40464m);
        if (this.f40465n != null) {
            stringBuffer.append(" ");
            stringBuffer.append(this.f40465n.getHostAddress());
        }
        if (this.f40466o != null) {
            stringBuffer.append(" ");
            stringBuffer.append(this.f40466o);
        }
        return stringBuffer.toString();
    }
}
