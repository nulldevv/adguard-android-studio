package p488x8;

import ch.qos.logback.classic.net.SyslogAppender;
import java.util.Date;
import p508z8.base64;

/* JADX INFO: renamed from: x8.C0, reason: use source file name */
/* JADX INFO: compiled from: SIGBase.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class SIGBase extends Record {

    /* JADX INFO: renamed from: m */
    public int f21411m;

    /* JADX INFO: renamed from: n */
    public int f21412n;

    /* JADX INFO: renamed from: o */
    public int f21413o;

    /* JADX INFO: renamed from: p */
    public long f21414p;

    /* JADX INFO: renamed from: q */
    public Date f21415q;

    /* JADX INFO: renamed from: r */
    public Date f21416r;

    /* JADX INFO: renamed from: s */
    public int f21417s;

    /* JADX INFO: renamed from: t */
    public Name3 f21418t;

    /* JADX INFO: renamed from: u */
    public byte[] f21419u;

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m26058i(this.f21411m);
        dNSOutput.m26061l(this.f21412n);
        dNSOutput.m26061l(this.f21413o);
        dNSOutput.m26060k(this.f21414p);
        dNSOutput.m26060k(this.f21415q.getTime() / 1000);
        dNSOutput.m26060k(this.f21416r.getTime() / 1000);
        dNSOutput.m26058i(this.f21417s);
        this.f21418t.m25962A(dNSOutput, null, z9);
        dNSOutput.m26055f(this.f21419u);
    }

    /* JADX INFO: renamed from: I */
    public int m25806I() {
        return this.f21411m;
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) {
        this.f21411m = dNSInput.m26031h();
        this.f21412n = dNSInput.m26033j();
        this.f21413o = dNSInput.m26033j();
        this.f21414p = dNSInput.m26032i();
        this.f21415q = new Date(dNSInput.m26032i() * 1000);
        this.f21416r = new Date(dNSInput.m26032i() * 1000);
        this.f21417s = dNSInput.m26031h();
        this.f21418t = new Name3(dNSInput);
        this.f21419u = dNSInput.m26028e();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(Type2.m25901d(this.f21411m));
        stringBuffer.append(" ");
        stringBuffer.append(this.f21412n);
        stringBuffer.append(" ");
        stringBuffer.append(this.f21413o);
        stringBuffer.append(" ");
        stringBuffer.append(this.f21414p);
        stringBuffer.append(" ");
        if (Options2.m26016a("multiline")) {
            stringBuffer.append("(\n\t");
        }
        stringBuffer.append(FormattedTime.m25789a(this.f21415q));
        stringBuffer.append(" ");
        stringBuffer.append(FormattedTime.m25789a(this.f21416r));
        stringBuffer.append(" ");
        stringBuffer.append(this.f21417s);
        stringBuffer.append(" ");
        stringBuffer.append(this.f21418t);
        if (Options2.m26016a("multiline")) {
            stringBuffer.append("\n");
            stringBuffer.append(base64.m26411a(this.f21419u, 64, SyslogAppender.DEFAULT_STACKTRACE_PATTERN, true));
        } else {
            stringBuffer.append(" ");
            stringBuffer.append(base64.m26412b(this.f21419u));
        }
        return stringBuffer.toString();
    }
}
