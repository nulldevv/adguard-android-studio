package p488x8;

import androidx.core.internal.view.SupportMenu;
import java.util.Random;

/* JADX INFO: renamed from: x8.E, reason: use source file name */
/* JADX INFO: compiled from: Header.java */
/* JADX INFO: loaded from: classes3.dex */
public class Header implements Cloneable {

    /* JADX INFO: renamed from: k */
    public static Random f21422k = new Random();

    /* JADX INFO: renamed from: e */
    public int f21423e;

    /* JADX INFO: renamed from: i */
    public int f21424i;

    /* JADX INFO: renamed from: j */
    public int[] f21425j;

    public Header(int i9) {
        m25817i();
        m25820m(i9);
    }

    /* JADX INFO: renamed from: a */
    public static void m25807a(int i9) {
        if (m25809q(i9)) {
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("invalid flag bit ");
        stringBuffer.append(i9);
        throw new IllegalArgumentException(stringBuffer.toString());
    }

    /* JADX INFO: renamed from: k */
    public static int m25808k(int i9, int i10, boolean z9) {
        m25807a(i10);
        return z9 ? i9 | (1 << (15 - i10)) : i9 & (~(1 << (15 - i10)));
    }

    /* JADX INFO: renamed from: q */
    public static boolean m25809q(int i9) {
        return i9 >= 0 && i9 <= 15 && Flags3.m26102a(i9);
    }

    /* JADX INFO: renamed from: b */
    public int m25810b(int i9) {
        return this.f21425j[i9];
    }

    /* JADX INFO: renamed from: c */
    public boolean m25811c(int i9) {
        m25807a(i9);
        return ((1 << (15 - i9)) & this.f21424i) != 0;
    }

    public Object clone() {
        Header header = new Header();
        header.f21423e = this.f21423e;
        header.f21424i = this.f21424i;
        int[] iArr = this.f21425j;
        System.arraycopy(iArr, 0, header.f21425j, 0, iArr.length);
        return header;
    }

    /* JADX INFO: renamed from: d */
    public int m25812d() {
        return this.f21424i;
    }

    /* JADX INFO: renamed from: e */
    public int m25813e() {
        int i9;
        int i10 = this.f21423e;
        if (i10 >= 0) {
            return i10;
        }
        synchronized (this) {
            try {
                if (this.f21423e < 0) {
                    this.f21423e = f21422k.nextInt(SupportMenu.USER_MASK);
                }
                i9 = this.f21423e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return i9;
    }

    /* JADX INFO: renamed from: f */
    public int m25814f() {
        return (this.f21424i >> 11) & 15;
    }

    /* JADX INFO: renamed from: g */
    public int m25815g() {
        return this.f21424i & 15;
    }

    /* JADX INFO: renamed from: h */
    public void m25816h(int i9) {
        int[] iArr = this.f21425j;
        int i10 = iArr[i9];
        if (i10 == 65535) {
            throw new IllegalStateException("DNS section count cannot be incremented");
        }
        iArr[i9] = i10 + 1;
    }

    /* JADX INFO: renamed from: i */
    public final void m25817i() {
        this.f21425j = new int[4];
        this.f21424i = 0;
        this.f21423e = -1;
    }

    /* JADX INFO: renamed from: j */
    public String m25818j() {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i9 = 0; i9 < 16; i9++) {
            if (m25809q(i9) && m25811c(i9)) {
                stringBuffer.append(Flags3.m26103b(i9));
                stringBuffer.append(" ");
            }
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: l */
    public void m25819l(int i9) {
        m25807a(i9);
        this.f21424i = m25808k(this.f21424i, i9, true);
    }

    /* JADX INFO: renamed from: m */
    public void m25820m(int i9) {
        if (i9 >= 0 && i9 <= 65535) {
            this.f21423e = i9;
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("DNS message ID ");
        stringBuffer.append(i9);
        stringBuffer.append(" is out of range");
        throw new IllegalArgumentException(stringBuffer.toString());
    }

    /* JADX INFO: renamed from: n */
    public void m25821n(int i9) {
        if (i9 >= 0 && i9 <= 15) {
            this.f21424i = (i9 << 11) | (this.f21424i & 34815);
        } else {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("DNS Opcode ");
            stringBuffer.append(i9);
            stringBuffer.append("is out of range");
            throw new IllegalArgumentException(stringBuffer.toString());
        }
    }

    /* JADX INFO: renamed from: o */
    public String m25822o(int i9) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(";; ->>HEADER<<- ");
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("opcode: ");
        stringBuffer2.append(Opcode.m26013a(m25814f()));
        stringBuffer.append(stringBuffer2.toString());
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append(", status: ");
        stringBuffer3.append(Rcode.m26063b(i9));
        stringBuffer.append(stringBuffer3.toString());
        StringBuffer stringBuffer4 = new StringBuffer();
        stringBuffer4.append(", id: ");
        stringBuffer4.append(m25813e());
        stringBuffer.append(stringBuffer4.toString());
        stringBuffer.append("\n");
        StringBuffer stringBuffer5 = new StringBuffer();
        stringBuffer5.append(";; flags: ");
        stringBuffer5.append(m25818j());
        stringBuffer.append(stringBuffer5.toString());
        stringBuffer.append("; ");
        for (int i10 = 0; i10 < 4; i10++) {
            StringBuffer stringBuffer6 = new StringBuffer();
            stringBuffer6.append(Section.m25828b(i10));
            stringBuffer6.append(": ");
            stringBuffer6.append(m25810b(i10));
            stringBuffer6.append(" ");
            stringBuffer.append(stringBuffer6.toString());
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: p */
    public void m25823p(DNSOutput dNSOutput) {
        dNSOutput.m26058i(m25813e());
        dNSOutput.m26058i(this.f21424i);
        int i9 = 0;
        while (true) {
            int[] iArr = this.f21425j;
            if (i9 >= iArr.length) {
                return;
            }
            dNSOutput.m26058i(iArr[i9]);
            i9++;
        }
    }

    public String toString() {
        return m25822o(m25815g());
    }

    public Header() {
        m25817i();
    }

    public Header(DNSInput dNSInput) {
        this(dNSInput.m26031h());
        this.f21424i = dNSInput.m26031h();
        int i9 = 0;
        while (true) {
            int[] iArr = this.f21425j;
            if (i9 >= iArr.length) {
                return;
            }
            iArr[i9] = dNSInput.m26031h();
            i9++;
        }
    }
}
