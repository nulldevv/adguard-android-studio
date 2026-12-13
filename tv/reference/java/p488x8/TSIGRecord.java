package p488x8;

import ch.qos.logback.classic.net.SyslogAppender;
import java.util.Date;
import p508z8.base64;

/* JADX INFO: renamed from: x8.S0, reason: use source file name */
/* JADX INFO: compiled from: TSIGRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class TSIGRecord extends Record {

    /* JADX INFO: renamed from: m */
    public Name3 f21519m;

    /* JADX INFO: renamed from: n */
    public Date f21520n;

    /* JADX INFO: renamed from: o */
    public int f21521o;

    /* JADX INFO: renamed from: p */
    public byte[] f21522p;

    /* JADX INFO: renamed from: q */
    public int f21523q;

    /* JADX INFO: renamed from: r */
    public int f21524r;

    /* JADX INFO: renamed from: s */
    public byte[] f21525s;

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        this.f21519m.m25962A(dNSOutput, null, z9);
        long time = this.f21520n.getTime() / 1000;
        dNSOutput.m26058i((int) (time >> 32));
        dNSOutput.m26060k(time & 4294967295L);
        dNSOutput.m26058i(this.f21521o);
        dNSOutput.m26058i(this.f21522p.length);
        dNSOutput.m26055f(this.f21522p);
        dNSOutput.m26058i(this.f21523q);
        dNSOutput.m26058i(this.f21524r);
        byte[] bArr = this.f21525s;
        if (bArr == null) {
            dNSOutput.m26058i(0);
        } else {
            dNSOutput.m26058i(bArr.length);
            dNSOutput.m26055f(this.f21525s);
        }
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: p */
    public Record mo25798p() {
        return new TSIGRecord();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) throws WireParseException {
        this.f21519m = new Name3(dNSInput);
        this.f21520n = new Date(((((long) dNSInput.m26031h()) << 32) + dNSInput.m26032i()) * 1000);
        this.f21521o = dNSInput.m26031h();
        this.f21522p = dNSInput.m26029f(dNSInput.m26031h());
        this.f21523q = dNSInput.m26031h();
        this.f21524r = dNSInput.m26031h();
        int iM26031h = dNSInput.m26031h();
        if (iM26031h > 0) {
            this.f21525s = dNSInput.m26029f(iM26031h);
        } else {
            this.f21525s = null;
        }
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f21519m);
        stringBuffer.append(" ");
        if (Options2.m26016a("multiline")) {
            stringBuffer.append("(\n\t");
        }
        stringBuffer.append(this.f21520n.getTime() / 1000);
        stringBuffer.append(" ");
        stringBuffer.append(this.f21521o);
        stringBuffer.append(" ");
        stringBuffer.append(this.f21522p.length);
        if (Options2.m26016a("multiline")) {
            stringBuffer.append("\n");
            stringBuffer.append(base64.m26411a(this.f21522p, 64, SyslogAppender.DEFAULT_STACKTRACE_PATTERN, false));
        } else {
            stringBuffer.append(" ");
            stringBuffer.append(base64.m26412b(this.f21522p));
        }
        stringBuffer.append(" ");
        stringBuffer.append(Rcode.m26062a(this.f21524r));
        stringBuffer.append(" ");
        byte[] bArr = this.f21525s;
        if (bArr == null) {
            stringBuffer.append(0);
        } else {
            stringBuffer.append(bArr.length);
            if (Options2.m26016a("multiline")) {
                stringBuffer.append("\n\n\n\t");
            } else {
                stringBuffer.append(" ");
            }
            if (this.f21524r == 18) {
                byte[] bArr2 = this.f21525s;
                if (bArr2.length != 6) {
                    stringBuffer.append("<invalid BADTIME other data>");
                } else {
                    long j9 = (((long) (bArr2[0] & 255)) << 40) + (((long) (bArr2[1] & 255)) << 32) + ((long) ((bArr2[2] & 255) << 24)) + ((long) ((bArr2[3] & 255) << 16)) + ((long) ((bArr2[4] & 255) << 8)) + ((long) (bArr2[5] & 255));
                    stringBuffer.append("<server time: ");
                    stringBuffer.append(new Date(j9 * 1000));
                    stringBuffer.append(">");
                }
            } else {
                stringBuffer.append("<");
                stringBuffer.append(base64.m26412b(this.f21525s));
                stringBuffer.append(">");
            }
        }
        if (Options2.m26016a("multiline")) {
            stringBuffer.append(" )");
        }
        return stringBuffer.toString();
    }
}
