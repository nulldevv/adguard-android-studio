package p488x8;

import ch.qos.logback.classic.net.SyslogAppender;
import java.util.Date;
import p508z8.base64;

/* JADX INFO: renamed from: x8.P0, reason: use source file name */
/* JADX INFO: compiled from: TKEYRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class TKEYRecord extends Record {

    /* JADX INFO: renamed from: m */
    public Name3 f21508m;

    /* JADX INFO: renamed from: n */
    public Date f21509n;

    /* JADX INFO: renamed from: o */
    public Date f21510o;

    /* JADX INFO: renamed from: p */
    public int f21511p;

    /* JADX INFO: renamed from: q */
    public int f21512q;

    /* JADX INFO: renamed from: r */
    public byte[] f21513r;

    /* JADX INFO: renamed from: s */
    public byte[] f21514s;

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        this.f21508m.m25962A(dNSOutput, null, z9);
        dNSOutput.m26060k(this.f21509n.getTime() / 1000);
        dNSOutput.m26060k(this.f21510o.getTime() / 1000);
        dNSOutput.m26058i(this.f21511p);
        dNSOutput.m26058i(this.f21512q);
        byte[] bArr = this.f21513r;
        if (bArr != null) {
            dNSOutput.m26058i(bArr.length);
            dNSOutput.m26055f(this.f21513r);
        } else {
            dNSOutput.m26058i(0);
        }
        byte[] bArr2 = this.f21514s;
        if (bArr2 == null) {
            dNSOutput.m26058i(0);
        } else {
            dNSOutput.m26058i(bArr2.length);
            dNSOutput.m26055f(this.f21514s);
        }
    }

    /* JADX INFO: renamed from: I */
    public String m25877I() {
        int i9 = this.f21511p;
        if (i9 == 1) {
            return "SERVERASSIGNED";
        }
        if (i9 == 2) {
            return "DIFFIEHELLMAN";
        }
        if (i9 == 3) {
            return "GSSAPI";
        }
        if (i9 != 4) {
            return i9 != 5 ? Integer.toString(i9) : "DELETE";
        }
        return "RESOLVERASSIGNED";
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: p */
    public Record mo25798p() {
        return new TKEYRecord();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) throws WireParseException {
        this.f21508m = new Name3(dNSInput);
        this.f21509n = new Date(dNSInput.m26032i() * 1000);
        this.f21510o = new Date(dNSInput.m26032i() * 1000);
        this.f21511p = dNSInput.m26031h();
        this.f21512q = dNSInput.m26031h();
        int iM26031h = dNSInput.m26031h();
        if (iM26031h > 0) {
            this.f21513r = dNSInput.m26029f(iM26031h);
        } else {
            this.f21513r = null;
        }
        int iM26031h2 = dNSInput.m26031h();
        if (iM26031h2 > 0) {
            this.f21514s = dNSInput.m26029f(iM26031h2);
        } else {
            this.f21514s = null;
        }
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f21508m);
        stringBuffer.append(" ");
        if (Options2.m26016a("multiline")) {
            stringBuffer.append("(\n\t");
        }
        stringBuffer.append(FormattedTime.m25789a(this.f21509n));
        stringBuffer.append(" ");
        stringBuffer.append(FormattedTime.m25789a(this.f21510o));
        stringBuffer.append(" ");
        stringBuffer.append(m25877I());
        stringBuffer.append(" ");
        stringBuffer.append(Rcode.m26062a(this.f21512q));
        if (Options2.m26016a("multiline")) {
            stringBuffer.append("\n");
            byte[] bArr = this.f21513r;
            if (bArr != null) {
                stringBuffer.append(base64.m26411a(bArr, 64, SyslogAppender.DEFAULT_STACKTRACE_PATTERN, false));
                stringBuffer.append("\n");
            }
            byte[] bArr2 = this.f21514s;
            if (bArr2 != null) {
                stringBuffer.append(base64.m26411a(bArr2, 64, SyslogAppender.DEFAULT_STACKTRACE_PATTERN, false));
            }
            stringBuffer.append(" )");
        } else {
            stringBuffer.append(" ");
            byte[] bArr3 = this.f21513r;
            if (bArr3 != null) {
                stringBuffer.append(base64.m26412b(bArr3));
                stringBuffer.append(" ");
            }
            byte[] bArr4 = this.f21514s;
            if (bArr4 != null) {
                stringBuffer.append(base64.m26412b(bArr4));
            }
        }
        return stringBuffer.toString();
    }
}
