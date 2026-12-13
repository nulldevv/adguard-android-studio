package p488x8;

import java.net.InetAddress;
import p508z8.base64;

/* JADX INFO: renamed from: x8.F, reason: use source file name */
/* JADX INFO: compiled from: IPSECKEYRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class IPSECKEYRecord extends Record {

    /* JADX INFO: renamed from: m */
    public int f21433m;

    /* JADX INFO: renamed from: n */
    public int f21434n;

    /* JADX INFO: renamed from: o */
    public int f21435o;

    /* JADX INFO: renamed from: p */
    public Object f21436p;

    /* JADX INFO: renamed from: q */
    public byte[] f21437q;

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m26061l(this.f21433m);
        dNSOutput.m26061l(this.f21434n);
        dNSOutput.m26061l(this.f21435o);
        int i9 = this.f21434n;
        if (i9 == 1 || i9 == 2) {
            dNSOutput.m26055f(((InetAddress) this.f21436p).getAddress());
        } else if (i9 == 3) {
            ((Name3) this.f21436p).m25962A(dNSOutput, null, z9);
        }
        byte[] bArr = this.f21437q;
        if (bArr != null) {
            dNSOutput.m26055f(bArr);
        }
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: p */
    public Record mo25798p() {
        return new IPSECKEYRecord();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) throws WireParseException {
        this.f21433m = dNSInput.m26033j();
        this.f21434n = dNSInput.m26033j();
        this.f21435o = dNSInput.m26033j();
        int i9 = this.f21434n;
        if (i9 == 0) {
            this.f21436p = null;
        } else if (i9 == 1) {
            this.f21436p = InetAddress.getByAddress(dNSInput.m26029f(4));
        } else if (i9 == 2) {
            this.f21436p = InetAddress.getByAddress(dNSInput.m26029f(16));
        } else {
            if (i9 != 3) {
                throw new WireParseException("invalid gateway type");
            }
            this.f21436p = new Name3(dNSInput);
        }
        if (dNSInput.m26034k() > 0) {
            this.f21437q = dNSInput.m26028e();
        }
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f21433m);
        stringBuffer.append(" ");
        stringBuffer.append(this.f21434n);
        stringBuffer.append(" ");
        stringBuffer.append(this.f21435o);
        stringBuffer.append(" ");
        int i9 = this.f21434n;
        if (i9 == 0) {
            stringBuffer.append(".");
        } else if (i9 == 1 || i9 == 2) {
            stringBuffer.append(((InetAddress) this.f21436p).getHostAddress());
        } else if (i9 == 3) {
            stringBuffer.append(this.f21436p);
        }
        if (this.f21437q != null) {
            stringBuffer.append(" ");
            stringBuffer.append(base64.m26412b(this.f21437q));
        }
        return stringBuffer.toString();
    }
}
