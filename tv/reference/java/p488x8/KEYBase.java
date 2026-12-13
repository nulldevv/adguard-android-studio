package p488x8;

import androidx.core.internal.view.SupportMenu;
import ch.qos.logback.classic.net.SyslogAppender;
import java.security.PublicKey;
import p508z8.base64;

/* JADX INFO: renamed from: x8.K, reason: use source file name */
/* JADX INFO: compiled from: KEYBase.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class KEYBase extends Record {

    /* JADX INFO: renamed from: m */
    public int f21450m;

    /* JADX INFO: renamed from: n */
    public int f21451n;

    /* JADX INFO: renamed from: o */
    public int f21452o;

    /* JADX INFO: renamed from: p */
    public byte[] f21453p;

    /* JADX INFO: renamed from: q */
    public int f21454q = -1;

    /* JADX INFO: renamed from: r */
    public PublicKey f21455r = null;

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m26058i(this.f21450m);
        dNSOutput.m26061l(this.f21451n);
        dNSOutput.m26061l(this.f21452o);
        byte[] bArr = this.f21453p;
        if (bArr != null) {
            dNSOutput.m26055f(bArr);
        }
    }

    /* JADX INFO: renamed from: I */
    public int m25831I() {
        int i9;
        int i10;
        int i11 = this.f21454q;
        if (i11 >= 0) {
            return i11;
        }
        DNSOutput dNSOutput = new DNSOutput();
        int i12 = 0;
        mo25792A(dNSOutput, null, false);
        byte[] bArrM26054e = dNSOutput.m26054e();
        if (this.f21452o == 1) {
            int i13 = bArrM26054e[bArrM26054e.length - 3] & 255;
            i10 = bArrM26054e[bArrM26054e.length - 2] & 255;
            i9 = i13 << 8;
        } else {
            i9 = 0;
            while (i12 < bArrM26054e.length - 1) {
                i9 += ((bArrM26054e[i12] & 255) << 8) + (bArrM26054e[i12 + 1] & 255);
                i12 += 2;
            }
            if (i12 < bArrM26054e.length) {
                i9 += (bArrM26054e[i12] & 255) << 8;
            }
            i10 = (i9 >> 16) & SupportMenu.USER_MASK;
        }
        int i14 = (i9 + i10) & SupportMenu.USER_MASK;
        this.f21454q = i14;
        return i14;
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) {
        this.f21450m = dNSInput.m26031h();
        this.f21451n = dNSInput.m26033j();
        this.f21452o = dNSInput.m26033j();
        if (dNSInput.m26034k() > 0) {
            this.f21453p = dNSInput.m26028e();
        }
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f21450m);
        stringBuffer.append(" ");
        stringBuffer.append(this.f21451n);
        stringBuffer.append(" ");
        stringBuffer.append(this.f21452o);
        if (this.f21453p != null) {
            if (Options2.m26016a("multiline")) {
                stringBuffer.append(" (\n");
                stringBuffer.append(base64.m26411a(this.f21453p, 64, SyslogAppender.DEFAULT_STACKTRACE_PATTERN, true));
                stringBuffer.append(" ; key_tag = ");
                stringBuffer.append(m25831I());
            } else {
                stringBuffer.append(" ");
                stringBuffer.append(base64.m26412b(this.f21453p));
            }
        }
        return stringBuffer.toString();
    }
}
