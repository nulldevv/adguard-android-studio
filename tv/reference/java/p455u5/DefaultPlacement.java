package p455u5;

import java.util.Arrays;

/* JADX INFO: renamed from: u5.e, reason: use source file name */
/* JADX INFO: compiled from: DefaultPlacement.java */
/* JADX INFO: loaded from: classes2.dex */
public class DefaultPlacement {

    /* JADX INFO: renamed from: a */
    public final CharSequence f20966a;

    /* JADX INFO: renamed from: b */
    public final int f20967b;

    /* JADX INFO: renamed from: c */
    public final int f20968c;

    /* JADX INFO: renamed from: d */
    public final byte[] f20969d;

    public DefaultPlacement(CharSequence charSequence, int i9, int i10) {
        this.f20966a = charSequence;
        this.f20968c = i9;
        this.f20967b = i10;
        byte[] bArr = new byte[i9 * i10];
        this.f20969d = bArr;
        Arrays.fill(bArr, (byte) -1);
    }

    /* JADX INFO: renamed from: a */
    public final void m25141a(int i9) {
        m25146f(this.f20967b - 1, 0, i9, 1);
        m25146f(this.f20967b - 1, 1, i9, 2);
        m25146f(this.f20967b - 1, 2, i9, 3);
        m25146f(0, this.f20968c - 2, i9, 4);
        m25146f(0, this.f20968c - 1, i9, 5);
        m25146f(1, this.f20968c - 1, i9, 6);
        m25146f(2, this.f20968c - 1, i9, 7);
        m25146f(3, this.f20968c - 1, i9, 8);
    }

    /* JADX INFO: renamed from: b */
    public final void m25142b(int i9) {
        m25146f(this.f20967b - 3, 0, i9, 1);
        m25146f(this.f20967b - 2, 0, i9, 2);
        m25146f(this.f20967b - 1, 0, i9, 3);
        m25146f(0, this.f20968c - 4, i9, 4);
        m25146f(0, this.f20968c - 3, i9, 5);
        m25146f(0, this.f20968c - 2, i9, 6);
        m25146f(0, this.f20968c - 1, i9, 7);
        m25146f(1, this.f20968c - 1, i9, 8);
    }

    /* JADX INFO: renamed from: c */
    public final void m25143c(int i9) {
        m25146f(this.f20967b - 3, 0, i9, 1);
        m25146f(this.f20967b - 2, 0, i9, 2);
        m25146f(this.f20967b - 1, 0, i9, 3);
        m25146f(0, this.f20968c - 2, i9, 4);
        m25146f(0, this.f20968c - 1, i9, 5);
        m25146f(1, this.f20968c - 1, i9, 6);
        m25146f(2, this.f20968c - 1, i9, 7);
        m25146f(3, this.f20968c - 1, i9, 8);
    }

    /* JADX INFO: renamed from: d */
    public final void m25144d(int i9) {
        m25146f(this.f20967b - 1, 0, i9, 1);
        m25146f(this.f20967b - 1, this.f20968c - 1, i9, 2);
        m25146f(0, this.f20968c - 3, i9, 3);
        m25146f(0, this.f20968c - 2, i9, 4);
        m25146f(0, this.f20968c - 1, i9, 5);
        m25146f(1, this.f20968c - 3, i9, 6);
        m25146f(1, this.f20968c - 2, i9, 7);
        m25146f(1, this.f20968c - 1, i9, 8);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m25145e(int i9, int i10) {
        return this.f20969d[(i10 * this.f20968c) + i9] == 1;
    }

    /* JADX INFO: renamed from: f */
    public final void m25146f(int i9, int i10, int i11, int i12) {
        if (i9 < 0) {
            int i13 = this.f20967b;
            i9 += i13;
            i10 += 4 - ((i13 + 4) % 8);
        }
        if (i10 < 0) {
            int i14 = this.f20968c;
            i10 += i14;
            i9 += 4 - ((i14 + 4) % 8);
        }
        m25149i(i10, i9, (this.f20966a.charAt(i11) & (1 << (8 - i12))) != 0);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m25147g(int i9, int i10) {
        return this.f20969d[(i10 * this.f20968c) + i9] < 0;
    }

    /* JADX INFO: renamed from: h */
    public final void m25148h() {
        int i9;
        int i10;
        int i11 = 0;
        int i12 = 0;
        int i13 = 4;
        while (true) {
            if (i13 == this.f20967b && i11 == 0) {
                m25141a(i12);
                i12++;
            }
            if (i13 == this.f20967b - 2 && i11 == 0 && this.f20968c % 4 != 0) {
                m25142b(i12);
                i12++;
            }
            if (i13 == this.f20967b - 2 && i11 == 0 && this.f20968c % 8 == 4) {
                m25143c(i12);
                i12++;
            }
            if (i13 == this.f20967b + 4 && i11 == 2 && this.f20968c % 8 == 0) {
                m25144d(i12);
                i12++;
            }
            while (true) {
                if (i13 < this.f20967b && i11 >= 0 && m25147g(i11, i13)) {
                    m25150j(i13, i11, i12);
                    i12++;
                }
                int i14 = i13 - 2;
                int i15 = i11 + 2;
                if (i14 < 0 || i15 >= this.f20968c) {
                    break;
                }
                i13 = i14;
                i11 = i15;
            }
            int i16 = i13 - 1;
            int i17 = i11 + 5;
            while (true) {
                if (i16 >= 0 && i17 < this.f20968c && m25147g(i17, i16)) {
                    m25150j(i16, i17, i12);
                    i12++;
                }
                int i18 = i16 + 2;
                int i19 = i17 - 2;
                i9 = this.f20967b;
                if (i18 >= i9 || i19 < 0) {
                    break;
                }
                i16 = i18;
                i17 = i19;
            }
            i13 = i16 + 5;
            i11 = i17 - 1;
            if (i13 >= i9 && i11 >= (i10 = this.f20968c)) {
                break;
            }
        }
        if (m25147g(i10 - 1, i9 - 1)) {
            m25149i(this.f20968c - 1, this.f20967b - 1, true);
            m25149i(this.f20968c - 2, this.f20967b - 2, true);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m25149i(int i9, int i10, boolean z9) {
        this.f20969d[(i10 * this.f20968c) + i9] = z9 ? (byte) 1 : (byte) 0;
    }

    /* JADX INFO: renamed from: j */
    public final void m25150j(int i9, int i10, int i11) {
        int i12 = i9 - 2;
        int i13 = i10 - 2;
        m25146f(i12, i13, i11, 1);
        int i14 = i10 - 1;
        m25146f(i12, i14, i11, 2);
        int i15 = i9 - 1;
        m25146f(i15, i13, i11, 3);
        m25146f(i15, i14, i11, 4);
        m25146f(i15, i10, i11, 5);
        m25146f(i9, i13, i11, 6);
        m25146f(i9, i14, i11, 7);
        m25146f(i9, i10, i11, 8);
    }
}
