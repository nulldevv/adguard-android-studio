package p501u9;

import java.net.InetAddress;
import p523w9.base64;

/* JADX INFO: renamed from: u9.F, reason: use source file name */
/* JADX INFO: compiled from: IPSECKEYRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class IPSECKEYRecord extends Record {

    /* JADX INFO: renamed from: m */
    public int f40341m;

    /* JADX INFO: renamed from: n */
    public int f40342n;

    /* JADX INFO: renamed from: o */
    public int f40343o;

    /* JADX INFO: renamed from: p */
    public Object f40344p;

    /* JADX INFO: renamed from: q */
    public byte[] f40345q;

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m38749l(this.f40341m);
        dNSOutput.m38749l(this.f40342n);
        dNSOutput.m38749l(this.f40343o);
        int i10 = this.f40342n;
        if (i10 == 1 || i10 == 2) {
            dNSOutput.m38743f(((InetAddress) this.f40344p).getAddress());
        } else if (i10 == 3) {
            ((Name3) this.f40344p).m38650A(dNSOutput, null, z9);
        }
        byte[] bArr = this.f40345q;
        if (bArr != null) {
            dNSOutput.m38743f(bArr);
        }
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: o */
    public Record mo38486o() {
        return new IPSECKEYRecord();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) throws WireParseException {
        this.f40341m = dNSInput.m38721j();
        this.f40342n = dNSInput.m38721j();
        this.f40343o = dNSInput.m38721j();
        int i10 = this.f40342n;
        if (i10 == 0) {
            this.f40344p = null;
        } else if (i10 == 1) {
            this.f40344p = InetAddress.getByAddress(dNSInput.m38717f(4));
        } else if (i10 == 2) {
            this.f40344p = InetAddress.getByAddress(dNSInput.m38717f(16));
        } else {
            if (i10 != 3) {
                throw new WireParseException("invalid gateway type");
            }
            this.f40344p = new Name3(dNSInput);
        }
        if (dNSInput.m38722k() > 0) {
            this.f40345q = dNSInput.m38716e();
        }
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f40341m);
        stringBuffer.append(" ");
        stringBuffer.append(this.f40342n);
        stringBuffer.append(" ");
        stringBuffer.append(this.f40343o);
        stringBuffer.append(" ");
        int i10 = this.f40342n;
        if (i10 == 0) {
            stringBuffer.append(".");
        } else if (i10 == 1 || i10 == 2) {
            stringBuffer.append(((InetAddress) this.f40344p).getHostAddress());
        } else if (i10 == 3) {
            stringBuffer.append(this.f40344p);
        }
        if (this.f40345q != null) {
            stringBuffer.append(" ");
            stringBuffer.append(base64.m39722b(this.f40345q));
        }
        return stringBuffer.toString();
    }
}
