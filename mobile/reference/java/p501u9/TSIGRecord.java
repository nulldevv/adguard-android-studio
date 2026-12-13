package p501u9;

import ch.qos.logback.classic.net.SyslogAppender;
import java.util.Date;
import p523w9.base64;

/* JADX INFO: renamed from: u9.S0, reason: use source file name */
/* JADX INFO: compiled from: TSIGRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class TSIGRecord extends Record {

    /* JADX INFO: renamed from: m */
    public Name3 f40427m;

    /* JADX INFO: renamed from: n */
    public Date f40428n;

    /* JADX INFO: renamed from: o */
    public int f40429o;

    /* JADX INFO: renamed from: p */
    public byte[] f40430p;

    /* JADX INFO: renamed from: q */
    public int f40431q;

    /* JADX INFO: renamed from: r */
    public int f40432r;

    /* JADX INFO: renamed from: s */
    public byte[] f40433s;

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        this.f40427m.m38650A(dNSOutput, null, z9);
        long time = this.f40428n.getTime() / 1000;
        dNSOutput.m38746i((int) (time >> 32));
        dNSOutput.m38748k(time & 4294967295L);
        dNSOutput.m38746i(this.f40429o);
        dNSOutput.m38746i(this.f40430p.length);
        dNSOutput.m38743f(this.f40430p);
        dNSOutput.m38746i(this.f40431q);
        dNSOutput.m38746i(this.f40432r);
        byte[] bArr = this.f40433s;
        if (bArr == null) {
            dNSOutput.m38746i(0);
        } else {
            dNSOutput.m38746i(bArr.length);
            dNSOutput.m38743f(this.f40433s);
        }
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: o */
    public Record mo38486o() {
        return new TSIGRecord();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) throws WireParseException {
        this.f40427m = new Name3(dNSInput);
        this.f40428n = new Date(((((long) dNSInput.m38719h()) << 32) + dNSInput.m38720i()) * 1000);
        this.f40429o = dNSInput.m38719h();
        this.f40430p = dNSInput.m38717f(dNSInput.m38719h());
        this.f40431q = dNSInput.m38719h();
        this.f40432r = dNSInput.m38719h();
        int iM38719h = dNSInput.m38719h();
        if (iM38719h > 0) {
            this.f40433s = dNSInput.m38717f(iM38719h);
        } else {
            this.f40433s = null;
        }
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f40427m);
        stringBuffer.append(" ");
        if (Options2.m38704a("multiline")) {
            stringBuffer.append("(\n\t");
        }
        stringBuffer.append(this.f40428n.getTime() / 1000);
        stringBuffer.append(" ");
        stringBuffer.append(this.f40429o);
        stringBuffer.append(" ");
        stringBuffer.append(this.f40430p.length);
        if (Options2.m38704a("multiline")) {
            stringBuffer.append("\n");
            stringBuffer.append(base64.m39721a(this.f40430p, 64, SyslogAppender.DEFAULT_STACKTRACE_PATTERN, false));
        } else {
            stringBuffer.append(" ");
            stringBuffer.append(base64.m39722b(this.f40430p));
        }
        stringBuffer.append(" ");
        stringBuffer.append(Rcode.m38750a(this.f40432r));
        stringBuffer.append(" ");
        byte[] bArr = this.f40433s;
        if (bArr == null) {
            stringBuffer.append(0);
        } else {
            stringBuffer.append(bArr.length);
            if (Options2.m38704a("multiline")) {
                stringBuffer.append("\n\n\n\t");
            } else {
                stringBuffer.append(" ");
            }
            if (this.f40432r == 18) {
                byte[] bArr2 = this.f40433s;
                if (bArr2.length != 6) {
                    stringBuffer.append("<invalid BADTIME other data>");
                } else {
                    long j10 = (((long) (bArr2[0] & 255)) << 40) + (((long) (bArr2[1] & 255)) << 32) + ((long) ((bArr2[2] & 255) << 24)) + ((long) ((bArr2[3] & 255) << 16)) + ((long) ((bArr2[4] & 255) << 8)) + ((long) (bArr2[5] & 255));
                    stringBuffer.append("<server time: ");
                    stringBuffer.append(new Date(j10 * 1000));
                    stringBuffer.append(">");
                }
            } else {
                stringBuffer.append("<");
                stringBuffer.append(base64.m39722b(this.f40433s));
                stringBuffer.append(">");
            }
        }
        if (Options2.m38704a("multiline")) {
            stringBuffer.append(" )");
        }
        return stringBuffer.toString();
    }
}
