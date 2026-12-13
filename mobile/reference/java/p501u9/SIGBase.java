package p501u9;

import ch.qos.logback.classic.net.SyslogAppender;
import java.util.Date;
import p523w9.base64;

/* JADX INFO: renamed from: u9.C0, reason: use source file name */
/* JADX INFO: compiled from: SIGBase.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class SIGBase extends Record {

    /* JADX INFO: renamed from: m */
    public int f40319m;

    /* JADX INFO: renamed from: n */
    public int f40320n;

    /* JADX INFO: renamed from: o */
    public int f40321o;

    /* JADX INFO: renamed from: p */
    public long f40322p;

    /* JADX INFO: renamed from: q */
    public Date f40323q;

    /* JADX INFO: renamed from: r */
    public Date f40324r;

    /* JADX INFO: renamed from: s */
    public int f40325s;

    /* JADX INFO: renamed from: t */
    public Name3 f40326t;

    /* JADX INFO: renamed from: u */
    public byte[] f40327u;

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m38746i(this.f40319m);
        dNSOutput.m38749l(this.f40320n);
        dNSOutput.m38749l(this.f40321o);
        dNSOutput.m38748k(this.f40322p);
        dNSOutput.m38748k(this.f40323q.getTime() / 1000);
        dNSOutput.m38748k(this.f40324r.getTime() / 1000);
        dNSOutput.m38746i(this.f40325s);
        this.f40326t.m38650A(dNSOutput, null, z9);
        dNSOutput.m38743f(this.f40327u);
    }

    /* JADX INFO: renamed from: I */
    public int m38494I() {
        return this.f40319m;
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) {
        this.f40319m = dNSInput.m38719h();
        this.f40320n = dNSInput.m38721j();
        this.f40321o = dNSInput.m38721j();
        this.f40322p = dNSInput.m38720i();
        this.f40323q = new Date(dNSInput.m38720i() * 1000);
        this.f40324r = new Date(dNSInput.m38720i() * 1000);
        this.f40325s = dNSInput.m38719h();
        this.f40326t = new Name3(dNSInput);
        this.f40327u = dNSInput.m38716e();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(Type2.m38589d(this.f40319m));
        stringBuffer.append(" ");
        stringBuffer.append(this.f40320n);
        stringBuffer.append(" ");
        stringBuffer.append(this.f40321o);
        stringBuffer.append(" ");
        stringBuffer.append(this.f40322p);
        stringBuffer.append(" ");
        if (Options2.m38704a("multiline")) {
            stringBuffer.append("(\n\t");
        }
        stringBuffer.append(FormattedTime.m38477a(this.f40323q));
        stringBuffer.append(" ");
        stringBuffer.append(FormattedTime.m38477a(this.f40324r));
        stringBuffer.append(" ");
        stringBuffer.append(this.f40325s);
        stringBuffer.append(" ");
        stringBuffer.append(this.f40326t);
        if (Options2.m38704a("multiline")) {
            stringBuffer.append("\n");
            stringBuffer.append(base64.m39721a(this.f40327u, 64, SyslogAppender.DEFAULT_STACKTRACE_PATTERN, true));
        } else {
            stringBuffer.append(" ");
            stringBuffer.append(base64.m39722b(this.f40327u));
        }
        return stringBuffer.toString();
    }
}
