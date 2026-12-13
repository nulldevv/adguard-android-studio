package p501u9;

import androidx.core.internal.view.SupportMenu;
import java.util.Random;

/* JADX INFO: renamed from: u9.E, reason: use source file name */
/* JADX INFO: compiled from: Header.java */
/* JADX INFO: loaded from: classes3.dex */
public class Header implements Cloneable {

    /* JADX INFO: renamed from: k */
    public static Random f40330k = new Random();

    /* JADX INFO: renamed from: e */
    public int f40331e;

    /* JADX INFO: renamed from: i */
    public int f40332i;

    /* JADX INFO: renamed from: j */
    public int[] f40333j;

    public Header(int i10) {
        m38505i();
        m38508m(i10);
    }

    /* JADX INFO: renamed from: a */
    public static void m38495a(int i10) {
        if (m38497q(i10)) {
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("invalid flag bit ");
        stringBuffer.append(i10);
        throw new IllegalArgumentException(stringBuffer.toString());
    }

    /* JADX INFO: renamed from: k */
    public static int m38496k(int i10, int i11, boolean z9) {
        m38495a(i11);
        return z9 ? i10 | (1 << (15 - i11)) : i10 & (~(1 << (15 - i11)));
    }

    /* JADX INFO: renamed from: q */
    public static boolean m38497q(int i10) {
        return i10 >= 0 && i10 <= 15 && Flags3.m38790a(i10);
    }

    /* JADX INFO: renamed from: b */
    public int m38498b(int i10) {
        return this.f40333j[i10];
    }

    /* JADX INFO: renamed from: c */
    public boolean m38499c(int i10) {
        m38495a(i10);
        return ((1 << (15 - i10)) & this.f40332i) != 0;
    }

    public Object clone() {
        Header header = new Header();
        header.f40331e = this.f40331e;
        header.f40332i = this.f40332i;
        int[] iArr = this.f40333j;
        System.arraycopy(iArr, 0, header.f40333j, 0, iArr.length);
        return header;
    }

    /* JADX INFO: renamed from: d */
    public int m38500d() {
        return this.f40332i;
    }

    /* JADX INFO: renamed from: e */
    public int m38501e() {
        int i10;
        int i11 = this.f40331e;
        if (i11 >= 0) {
            return i11;
        }
        synchronized (this) {
            try {
                if (this.f40331e < 0) {
                    this.f40331e = f40330k.nextInt(SupportMenu.USER_MASK);
                }
                i10 = this.f40331e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: f */
    public int m38502f() {
        return (this.f40332i >> 11) & 15;
    }

    /* JADX INFO: renamed from: g */
    public int m38503g() {
        return this.f40332i & 15;
    }

    /* JADX INFO: renamed from: h */
    public void m38504h(int i10) {
        int[] iArr = this.f40333j;
        int i11 = iArr[i10];
        if (i11 == 65535) {
            throw new IllegalStateException("DNS section count cannot be incremented");
        }
        iArr[i10] = i11 + 1;
    }

    /* JADX INFO: renamed from: i */
    public final void m38505i() {
        this.f40333j = new int[4];
        this.f40332i = 0;
        this.f40331e = -1;
    }

    /* JADX INFO: renamed from: j */
    public String m38506j() {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < 16; i10++) {
            if (m38497q(i10) && m38499c(i10)) {
                stringBuffer.append(Flags3.m38791b(i10));
                stringBuffer.append(" ");
            }
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: l */
    public void m38507l(int i10) {
        m38495a(i10);
        this.f40332i = m38496k(this.f40332i, i10, true);
    }

    /* JADX INFO: renamed from: m */
    public void m38508m(int i10) {
        if (i10 >= 0 && i10 <= 65535) {
            this.f40331e = i10;
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("DNS message ID ");
        stringBuffer.append(i10);
        stringBuffer.append(" is out of range");
        throw new IllegalArgumentException(stringBuffer.toString());
    }

    /* JADX INFO: renamed from: n */
    public void m38509n(int i10) {
        if (i10 >= 0 && i10 <= 15) {
            this.f40332i = (i10 << 11) | (this.f40332i & 34815);
        } else {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("DNS Opcode ");
            stringBuffer.append(i10);
            stringBuffer.append("is out of range");
            throw new IllegalArgumentException(stringBuffer.toString());
        }
    }

    /* JADX INFO: renamed from: o */
    public String m38510o(int i10) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(";; ->>HEADER<<- ");
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("opcode: ");
        stringBuffer2.append(Opcode.m38701a(m38502f()));
        stringBuffer.append(stringBuffer2.toString());
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append(", status: ");
        stringBuffer3.append(Rcode.m38751b(i10));
        stringBuffer.append(stringBuffer3.toString());
        StringBuffer stringBuffer4 = new StringBuffer();
        stringBuffer4.append(", id: ");
        stringBuffer4.append(m38501e());
        stringBuffer.append(stringBuffer4.toString());
        stringBuffer.append("\n");
        StringBuffer stringBuffer5 = new StringBuffer();
        stringBuffer5.append(";; flags: ");
        stringBuffer5.append(m38506j());
        stringBuffer.append(stringBuffer5.toString());
        stringBuffer.append("; ");
        for (int i11 = 0; i11 < 4; i11++) {
            StringBuffer stringBuffer6 = new StringBuffer();
            stringBuffer6.append(Section.m38516b(i11));
            stringBuffer6.append(": ");
            stringBuffer6.append(m38498b(i11));
            stringBuffer6.append(" ");
            stringBuffer.append(stringBuffer6.toString());
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: p */
    public void m38511p(DNSOutput dNSOutput) {
        dNSOutput.m38746i(m38501e());
        dNSOutput.m38746i(this.f40332i);
        int i10 = 0;
        while (true) {
            int[] iArr = this.f40333j;
            if (i10 >= iArr.length) {
                return;
            }
            dNSOutput.m38746i(iArr[i10]);
            i10++;
        }
    }

    public String toString() {
        return m38510o(m38503g());
    }

    public Header() {
        m38505i();
    }

    public Header(DNSInput dNSInput) {
        this(dNSInput.m38719h());
        this.f40332i = dNSInput.m38719h();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f40333j;
            if (i10 >= iArr.length) {
                return;
            }
            iArr[i10] = dNSInput.m38719h();
            i10++;
        }
    }
}
