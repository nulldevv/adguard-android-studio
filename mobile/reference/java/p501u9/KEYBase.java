package p501u9;

import androidx.core.internal.view.SupportMenu;
import ch.qos.logback.classic.net.SyslogAppender;
import java.security.PublicKey;
import p523w9.base64;

/* JADX INFO: renamed from: u9.K, reason: use source file name */
/* JADX INFO: compiled from: KEYBase.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class KEYBase extends Record {

    /* JADX INFO: renamed from: m */
    public int f40358m;

    /* JADX INFO: renamed from: n */
    public int f40359n;

    /* JADX INFO: renamed from: o */
    public int f40360o;

    /* JADX INFO: renamed from: p */
    public byte[] f40361p;

    /* JADX INFO: renamed from: q */
    public int f40362q = -1;

    /* JADX INFO: renamed from: r */
    public PublicKey f40363r = null;

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m38746i(this.f40358m);
        dNSOutput.m38749l(this.f40359n);
        dNSOutput.m38749l(this.f40360o);
        byte[] bArr = this.f40361p;
        if (bArr != null) {
            dNSOutput.m38743f(bArr);
        }
    }

    /* JADX INFO: renamed from: I */
    public int m38519I() {
        int i10;
        int i11;
        int i12 = this.f40362q;
        if (i12 >= 0) {
            return i12;
        }
        DNSOutput dNSOutput = new DNSOutput();
        int i13 = 0;
        mo38480A(dNSOutput, null, false);
        byte[] bArrM38742e = dNSOutput.m38742e();
        if (this.f40360o == 1) {
            int i14 = bArrM38742e[bArrM38742e.length - 3] & 255;
            i11 = bArrM38742e[bArrM38742e.length - 2] & 255;
            i10 = i14 << 8;
        } else {
            i10 = 0;
            while (i13 < bArrM38742e.length - 1) {
                i10 += ((bArrM38742e[i13] & 255) << 8) + (bArrM38742e[i13 + 1] & 255);
                i13 += 2;
            }
            if (i13 < bArrM38742e.length) {
                i10 += (bArrM38742e[i13] & 255) << 8;
            }
            i11 = (i10 >> 16) & SupportMenu.USER_MASK;
        }
        int i15 = (i10 + i11) & SupportMenu.USER_MASK;
        this.f40362q = i15;
        return i15;
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) {
        this.f40358m = dNSInput.m38719h();
        this.f40359n = dNSInput.m38721j();
        this.f40360o = dNSInput.m38721j();
        if (dNSInput.m38722k() > 0) {
            this.f40361p = dNSInput.m38716e();
        }
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f40358m);
        stringBuffer.append(" ");
        stringBuffer.append(this.f40359n);
        stringBuffer.append(" ");
        stringBuffer.append(this.f40360o);
        if (this.f40361p != null) {
            if (Options2.m38704a("multiline")) {
                stringBuffer.append(" (\n");
                stringBuffer.append(base64.m39721a(this.f40361p, 64, SyslogAppender.DEFAULT_STACKTRACE_PATTERN, true));
                stringBuffer.append(" ; key_tag = ");
                stringBuffer.append(m38519I());
            } else {
                stringBuffer.append(" ");
                stringBuffer.append(base64.m39722b(this.f40361p));
            }
        }
        return stringBuffer.toString();
    }
}
