package p501u9;

import ch.qos.logback.core.CoreConstants;
import p523w9.base16;

/* JADX INFO: renamed from: u9.c0, reason: use source file name */
/* JADX INFO: compiled from: NSEC3PARAMRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class NSEC3PARAMRecord extends Record {

    /* JADX INFO: renamed from: m */
    public int f40472m;

    /* JADX INFO: renamed from: n */
    public int f40473n;

    /* JADX INFO: renamed from: o */
    public int f40474o;

    /* JADX INFO: renamed from: p */
    public byte[] f40475p;

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m38749l(this.f40472m);
        dNSOutput.m38749l(this.f40473n);
        dNSOutput.m38746i(this.f40474o);
        byte[] bArr = this.f40475p;
        if (bArr == null) {
            dNSOutput.m38749l(0);
        } else {
            dNSOutput.m38749l(bArr.length);
            dNSOutput.m38743f(this.f40475p);
        }
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: o */
    public Record mo38486o() {
        return new NSEC3PARAMRecord();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) throws WireParseException {
        this.f40472m = dNSInput.m38721j();
        this.f40473n = dNSInput.m38721j();
        this.f40474o = dNSInput.m38719h();
        int iM38721j = dNSInput.m38721j();
        if (iM38721j > 0) {
            this.f40475p = dNSInput.m38717f(iM38721j);
        } else {
            this.f40475p = null;
        }
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f40472m);
        stringBuffer.append(' ');
        stringBuffer.append(this.f40473n);
        stringBuffer.append(' ');
        stringBuffer.append(this.f40474o);
        stringBuffer.append(' ');
        byte[] bArr = this.f40475p;
        if (bArr == null) {
            stringBuffer.append(CoreConstants.DASH_CHAR);
        } else {
            stringBuffer.append(base16.m39718a(bArr));
        }
        return stringBuffer.toString();
    }
}
