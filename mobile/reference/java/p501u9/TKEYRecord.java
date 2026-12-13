package p501u9;

import ch.qos.logback.classic.net.SyslogAppender;
import java.util.Date;
import p523w9.base64;

/* JADX INFO: renamed from: u9.P0, reason: use source file name */
/* JADX INFO: compiled from: TKEYRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class TKEYRecord extends Record {

    /* JADX INFO: renamed from: m */
    public Name3 f40416m;

    /* JADX INFO: renamed from: n */
    public Date f40417n;

    /* JADX INFO: renamed from: o */
    public Date f40418o;

    /* JADX INFO: renamed from: p */
    public int f40419p;

    /* JADX INFO: renamed from: q */
    public int f40420q;

    /* JADX INFO: renamed from: r */
    public byte[] f40421r;

    /* JADX INFO: renamed from: s */
    public byte[] f40422s;

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        this.f40416m.m38650A(dNSOutput, null, z9);
        dNSOutput.m38748k(this.f40417n.getTime() / 1000);
        dNSOutput.m38748k(this.f40418o.getTime() / 1000);
        dNSOutput.m38746i(this.f40419p);
        dNSOutput.m38746i(this.f40420q);
        byte[] bArr = this.f40421r;
        if (bArr != null) {
            dNSOutput.m38746i(bArr.length);
            dNSOutput.m38743f(this.f40421r);
        } else {
            dNSOutput.m38746i(0);
        }
        byte[] bArr2 = this.f40422s;
        if (bArr2 == null) {
            dNSOutput.m38746i(0);
        } else {
            dNSOutput.m38746i(bArr2.length);
            dNSOutput.m38743f(this.f40422s);
        }
    }

    /* JADX INFO: renamed from: I */
    public String m38565I() {
        int i10 = this.f40419p;
        if (i10 == 1) {
            return "SERVERASSIGNED";
        }
        if (i10 == 2) {
            return "DIFFIEHELLMAN";
        }
        if (i10 == 3) {
            return "GSSAPI";
        }
        if (i10 != 4) {
            return i10 != 5 ? Integer.toString(i10) : "DELETE";
        }
        return "RESOLVERASSIGNED";
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: o */
    public Record mo38486o() {
        return new TKEYRecord();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) throws WireParseException {
        this.f40416m = new Name3(dNSInput);
        this.f40417n = new Date(dNSInput.m38720i() * 1000);
        this.f40418o = new Date(dNSInput.m38720i() * 1000);
        this.f40419p = dNSInput.m38719h();
        this.f40420q = dNSInput.m38719h();
        int iM38719h = dNSInput.m38719h();
        if (iM38719h > 0) {
            this.f40421r = dNSInput.m38717f(iM38719h);
        } else {
            this.f40421r = null;
        }
        int iM38719h2 = dNSInput.m38719h();
        if (iM38719h2 > 0) {
            this.f40422s = dNSInput.m38717f(iM38719h2);
        } else {
            this.f40422s = null;
        }
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f40416m);
        stringBuffer.append(" ");
        if (Options2.m38704a("multiline")) {
            stringBuffer.append("(\n\t");
        }
        stringBuffer.append(FormattedTime.m38477a(this.f40417n));
        stringBuffer.append(" ");
        stringBuffer.append(FormattedTime.m38477a(this.f40418o));
        stringBuffer.append(" ");
        stringBuffer.append(m38565I());
        stringBuffer.append(" ");
        stringBuffer.append(Rcode.m38750a(this.f40420q));
        if (Options2.m38704a("multiline")) {
            stringBuffer.append("\n");
            byte[] bArr = this.f40421r;
            if (bArr != null) {
                stringBuffer.append(base64.m39721a(bArr, 64, SyslogAppender.DEFAULT_STACKTRACE_PATTERN, false));
                stringBuffer.append("\n");
            }
            byte[] bArr2 = this.f40422s;
            if (bArr2 != null) {
                stringBuffer.append(base64.m39721a(bArr2, 64, SyslogAppender.DEFAULT_STACKTRACE_PATTERN, false));
            }
            stringBuffer.append(" )");
        } else {
            stringBuffer.append(" ");
            byte[] bArr3 = this.f40421r;
            if (bArr3 != null) {
                stringBuffer.append(base64.m39722b(bArr3));
                stringBuffer.append(" ");
            }
            byte[] bArr4 = this.f40422s;
            if (bArr4 != null) {
                stringBuffer.append(base64.m39722b(bArr4));
            }
        }
        return stringBuffer.toString();
    }
}
