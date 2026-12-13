package p501u9;

import ch.qos.logback.core.CoreConstants;
import p523w9.base16;
import p523w9.base32;

/* JADX INFO: renamed from: u9.d0, reason: use source file name */
/* JADX INFO: compiled from: NSEC3Record.java */
/* JADX INFO: loaded from: classes3.dex */
public class NSEC3Record extends Record {

    /* JADX INFO: renamed from: s */
    public static final base32 f40477s = new base32("0123456789ABCDEFGHIJKLMNOPQRSTUV=", false, false);

    /* JADX INFO: renamed from: m */
    public int f40478m;

    /* JADX INFO: renamed from: n */
    public int f40479n;

    /* JADX INFO: renamed from: o */
    public int f40480o;

    /* JADX INFO: renamed from: p */
    public byte[] f40481p;

    /* JADX INFO: renamed from: q */
    public byte[] f40482q;

    /* JADX INFO: renamed from: r */
    public TypeBitmap f40483r;

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m38749l(this.f40478m);
        dNSOutput.m38749l(this.f40479n);
        dNSOutput.m38746i(this.f40480o);
        byte[] bArr = this.f40481p;
        if (bArr != null) {
            dNSOutput.m38749l(bArr.length);
            dNSOutput.m38743f(this.f40481p);
        } else {
            dNSOutput.m38749l(0);
        }
        dNSOutput.m38749l(this.f40482q.length);
        dNSOutput.m38743f(this.f40482q);
        this.f40483r.m38604c(dNSOutput);
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: o */
    public Record mo38486o() {
        return new NSEC3Record();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) throws WireParseException {
        this.f40478m = dNSInput.m38721j();
        this.f40479n = dNSInput.m38721j();
        this.f40480o = dNSInput.m38719h();
        int iM38721j = dNSInput.m38721j();
        if (iM38721j > 0) {
            this.f40481p = dNSInput.m38717f(iM38721j);
        } else {
            this.f40481p = null;
        }
        this.f40482q = dNSInput.m38717f(dNSInput.m38721j());
        this.f40483r = new TypeBitmap(dNSInput);
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f40478m);
        stringBuffer.append(' ');
        stringBuffer.append(this.f40479n);
        stringBuffer.append(' ');
        stringBuffer.append(this.f40480o);
        stringBuffer.append(' ');
        byte[] bArr = this.f40481p;
        if (bArr == null) {
            stringBuffer.append(CoreConstants.DASH_CHAR);
        } else {
            stringBuffer.append(base16.m39718a(bArr));
        }
        stringBuffer.append(' ');
        stringBuffer.append(f40477s.m39720b(this.f40482q));
        if (!this.f40483r.m38603a()) {
            stringBuffer.append(' ');
            stringBuffer.append(this.f40483r.toString());
        }
        return stringBuffer.toString();
    }
}
