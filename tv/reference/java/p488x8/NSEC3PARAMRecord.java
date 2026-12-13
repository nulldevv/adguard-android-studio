package p488x8;

import ch.qos.logback.core.CoreConstants;
import p508z8.base16;

/* JADX INFO: renamed from: x8.c0, reason: use source file name */
/* JADX INFO: compiled from: NSEC3PARAMRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class NSEC3PARAMRecord extends Record {

    /* JADX INFO: renamed from: m */
    public int f21564m;

    /* JADX INFO: renamed from: n */
    public int f21565n;

    /* JADX INFO: renamed from: o */
    public int f21566o;

    /* JADX INFO: renamed from: p */
    public byte[] f21567p;

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m26061l(this.f21564m);
        dNSOutput.m26061l(this.f21565n);
        dNSOutput.m26058i(this.f21566o);
        byte[] bArr = this.f21567p;
        if (bArr == null) {
            dNSOutput.m26061l(0);
        } else {
            dNSOutput.m26061l(bArr.length);
            dNSOutput.m26055f(this.f21567p);
        }
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: p */
    public Record mo25798p() {
        return new NSEC3PARAMRecord();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) throws WireParseException {
        this.f21564m = dNSInput.m26033j();
        this.f21565n = dNSInput.m26033j();
        this.f21566o = dNSInput.m26031h();
        int iM26033j = dNSInput.m26033j();
        if (iM26033j > 0) {
            this.f21567p = dNSInput.m26029f(iM26033j);
        } else {
            this.f21567p = null;
        }
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f21564m);
        stringBuffer.append(' ');
        stringBuffer.append(this.f21565n);
        stringBuffer.append(' ');
        stringBuffer.append(this.f21566o);
        stringBuffer.append(' ');
        byte[] bArr = this.f21567p;
        if (bArr == null) {
            stringBuffer.append(CoreConstants.DASH_CHAR);
        } else {
            stringBuffer.append(base16.m26408a(bArr));
        }
        return stringBuffer.toString();
    }
}
