package p501u9;

import ch.qos.logback.classic.net.SyslogAppender;
import p523w9.base64;

/* JADX INFO: renamed from: u9.h, reason: use source file name */
/* JADX INFO: compiled from: CERTRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class CERTRecord extends Record {

    /* JADX INFO: renamed from: m */
    public int f40499m;

    /* JADX INFO: renamed from: n */
    public int f40500n;

    /* JADX INFO: renamed from: o */
    public int f40501o;

    /* JADX INFO: renamed from: p */
    public byte[] f40502p;

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m38746i(this.f40499m);
        dNSOutput.m38746i(this.f40500n);
        dNSOutput.m38749l(this.f40501o);
        dNSOutput.m38743f(this.f40502p);
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: o */
    public Record mo38486o() {
        return new CERTRecord();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) {
        this.f40499m = dNSInput.m38719h();
        this.f40500n = dNSInput.m38719h();
        this.f40501o = dNSInput.m38721j();
        this.f40502p = dNSInput.m38716e();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f40499m);
        stringBuffer.append(" ");
        stringBuffer.append(this.f40500n);
        stringBuffer.append(" ");
        stringBuffer.append(this.f40501o);
        if (this.f40502p != null) {
            if (Options2.m38704a("multiline")) {
                stringBuffer.append(" (\n");
                stringBuffer.append(base64.m39721a(this.f40502p, 64, SyslogAppender.DEFAULT_STACKTRACE_PATTERN, true));
            } else {
                stringBuffer.append(" ");
                stringBuffer.append(base64.m39722b(this.f40502p));
            }
        }
        return stringBuffer.toString();
    }
}
