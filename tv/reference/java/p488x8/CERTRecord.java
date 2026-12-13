package p488x8;

import ch.qos.logback.classic.net.SyslogAppender;
import p508z8.base64;

/* JADX INFO: renamed from: x8.h, reason: use source file name */
/* JADX INFO: compiled from: CERTRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class CERTRecord extends Record {

    /* JADX INFO: renamed from: m */
    public int f21591m;

    /* JADX INFO: renamed from: n */
    public int f21592n;

    /* JADX INFO: renamed from: o */
    public int f21593o;

    /* JADX INFO: renamed from: p */
    public byte[] f21594p;

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m26058i(this.f21591m);
        dNSOutput.m26058i(this.f21592n);
        dNSOutput.m26061l(this.f21593o);
        dNSOutput.m26055f(this.f21594p);
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: p */
    public Record mo25798p() {
        return new CERTRecord();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) {
        this.f21591m = dNSInput.m26031h();
        this.f21592n = dNSInput.m26031h();
        this.f21593o = dNSInput.m26033j();
        this.f21594p = dNSInput.m26028e();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f21591m);
        stringBuffer.append(" ");
        stringBuffer.append(this.f21592n);
        stringBuffer.append(" ");
        stringBuffer.append(this.f21593o);
        if (this.f21594p != null) {
            if (Options2.m26016a("multiline")) {
                stringBuffer.append(" (\n");
                stringBuffer.append(base64.m26411a(this.f21594p, 64, SyslogAppender.DEFAULT_STACKTRACE_PATTERN, true));
            } else {
                stringBuffer.append(" ");
                stringBuffer.append(base64.m26412b(this.f21594p));
            }
        }
        return stringBuffer.toString();
    }
}
