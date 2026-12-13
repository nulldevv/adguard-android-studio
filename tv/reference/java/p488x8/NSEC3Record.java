package p488x8;

import ch.qos.logback.core.CoreConstants;
import p508z8.base16;
import p508z8.base32;

/* JADX INFO: renamed from: x8.d0, reason: use source file name */
/* JADX INFO: compiled from: NSEC3Record.java */
/* JADX INFO: loaded from: classes3.dex */
public class NSEC3Record extends Record {

    /* JADX INFO: renamed from: s */
    public static final base32 f21569s = new base32("0123456789ABCDEFGHIJKLMNOPQRSTUV=", false, false);

    /* JADX INFO: renamed from: m */
    public int f21570m;

    /* JADX INFO: renamed from: n */
    public int f21571n;

    /* JADX INFO: renamed from: o */
    public int f21572o;

    /* JADX INFO: renamed from: p */
    public byte[] f21573p;

    /* JADX INFO: renamed from: q */
    public byte[] f21574q;

    /* JADX INFO: renamed from: r */
    public TypeBitmap f21575r;

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m26061l(this.f21570m);
        dNSOutput.m26061l(this.f21571n);
        dNSOutput.m26058i(this.f21572o);
        byte[] bArr = this.f21573p;
        if (bArr != null) {
            dNSOutput.m26061l(bArr.length);
            dNSOutput.m26055f(this.f21573p);
        } else {
            dNSOutput.m26061l(0);
        }
        dNSOutput.m26061l(this.f21574q.length);
        dNSOutput.m26055f(this.f21574q);
        this.f21575r.m25916c(dNSOutput);
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: p */
    public Record mo25798p() {
        return new NSEC3Record();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) throws WireParseException {
        this.f21570m = dNSInput.m26033j();
        this.f21571n = dNSInput.m26033j();
        this.f21572o = dNSInput.m26031h();
        int iM26033j = dNSInput.m26033j();
        if (iM26033j > 0) {
            this.f21573p = dNSInput.m26029f(iM26033j);
        } else {
            this.f21573p = null;
        }
        this.f21574q = dNSInput.m26029f(dNSInput.m26033j());
        this.f21575r = new TypeBitmap(dNSInput);
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f21570m);
        stringBuffer.append(' ');
        stringBuffer.append(this.f21571n);
        stringBuffer.append(' ');
        stringBuffer.append(this.f21572o);
        stringBuffer.append(' ');
        byte[] bArr = this.f21573p;
        if (bArr == null) {
            stringBuffer.append(CoreConstants.DASH_CHAR);
        } else {
            stringBuffer.append(base16.m26408a(bArr));
        }
        stringBuffer.append(' ');
        stringBuffer.append(f21569s.m26410b(this.f21574q));
        if (!this.f21575r.m25915a()) {
            stringBuffer.append(' ');
            stringBuffer.append(this.f21575r.toString());
        }
        return stringBuffer.toString();
    }
}
