package p415q5;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import p425r5.BitArray;

/* JADX INFO: renamed from: q5.f, reason: use source file name */
/* JADX INFO: compiled from: State.java */
/* JADX INFO: loaded from: classes2.dex */
public final class State5 {

    /* JADX INFO: renamed from: f */
    public static final State5 f19875f = new State5(Token2.f19881b, 0, 0, 0);

    /* JADX INFO: renamed from: a */
    public final int f19876a;

    /* JADX INFO: renamed from: b */
    public final Token2 f19877b;

    /* JADX INFO: renamed from: c */
    public final int f19878c;

    /* JADX INFO: renamed from: d */
    public final int f19879d;

    /* JADX INFO: renamed from: e */
    public final int f19880e;

    public State5(Token2 token2, int i9, int i10, int i11) {
        this.f19877b = token2;
        this.f19876a = i9;
        this.f19878c = i10;
        this.f19879d = i11;
        this.f19880e = m23522c(i10);
    }

    /* JADX INFO: renamed from: c */
    public static int m23522c(int i9) {
        if (i9 > 62) {
            return 21;
        }
        if (i9 > 31) {
            return 20;
        }
        return i9 > 0 ? 10 : 0;
    }

    /* JADX INFO: renamed from: a */
    public State5 m23523a(int i9) {
        int i10;
        Token2 token2M23533a = this.f19877b;
        int i11 = this.f19876a;
        int i12 = this.f19879d;
        if (i11 == 4 || i11 == 2) {
            int i13 = HighLevelEncoder.f19867d[i11][0];
            int i14 = 65535 & i13;
            int i15 = i13 >> 16;
            token2M23533a = token2M23533a.m23533a(i14, i15);
            i12 += i15;
            i11 = 0;
        }
        int i16 = this.f19878c;
        if (i16 == 0 || i16 == 31) {
            i10 = 18;
        } else {
            i10 = i16 == 62 ? 9 : 8;
        }
        State5 state5 = new State5(token2M23533a, i11, i16 + 1, i12 + i10);
        return state5.f19878c == 2078 ? state5.m23525d(i9 + 1) : state5;
    }

    /* JADX INFO: renamed from: b */
    public State5 m23524b(int i9) {
        Token2 token2M23533a;
        Token2 token2 = m23531j(4, 0).f19877b;
        int length = 3;
        if (i9 < 0) {
            token2M23533a = token2.m23533a(0, 3);
        } else {
            if (i9 > 999999) {
                throw new IllegalArgumentException("ECI code must be between 0 and 999999");
            }
            byte[] bytes = Integer.toString(i9).getBytes(StandardCharsets.ISO_8859_1);
            Token2 token2M23533a2 = token2.m23533a(bytes.length, 3);
            for (byte b9 : bytes) {
                token2M23533a2 = token2M23533a2.m23533a(b9 - 46, 4);
            }
            length = 3 + (bytes.length * 4);
            token2M23533a = token2M23533a2;
        }
        return new State5(token2M23533a, this.f19876a, 0, this.f19879d + length);
    }

    /* JADX INFO: renamed from: d */
    public State5 m23525d(int i9) {
        int i10 = this.f19878c;
        return i10 == 0 ? this : new State5(this.f19877b.m23534b(i9 - i10, i10), this.f19876a, 0, this.f19879d);
    }

    /* JADX INFO: renamed from: e */
    public int m23526e() {
        return this.f19878c;
    }

    /* JADX INFO: renamed from: f */
    public int m23527f() {
        return this.f19879d;
    }

    /* JADX INFO: renamed from: g */
    public int m23528g() {
        return this.f19876a;
    }

    /* JADX INFO: renamed from: h */
    public boolean m23529h(State5 state5) {
        int i9 = this.f19879d + (HighLevelEncoder.f19867d[this.f19876a][state5.f19876a] >> 16);
        int i10 = this.f19878c;
        int i11 = state5.f19878c;
        if (i10 < i11) {
            i9 += state5.f19880e - this.f19880e;
        } else if (i10 > i11 && i11 > 0) {
            i9 += 10;
        }
        return i9 <= state5.f19879d;
    }

    /* JADX INFO: renamed from: i */
    public State5 m23530i(int i9, int i10) {
        int i11 = this.f19879d;
        Token2 token2M23533a = this.f19877b;
        int i12 = this.f19876a;
        if (i9 != i12) {
            int i13 = HighLevelEncoder.f19867d[i12][i9];
            int i14 = 65535 & i13;
            int i15 = i13 >> 16;
            token2M23533a = token2M23533a.m23533a(i14, i15);
            i11 += i15;
        }
        int i16 = i9 == 2 ? 4 : 5;
        return new State5(token2M23533a.m23533a(i10, i16), i9, 0, i11 + i16);
    }

    /* JADX INFO: renamed from: j */
    public State5 m23531j(int i9, int i10) {
        Token2 token2 = this.f19877b;
        int i11 = this.f19876a;
        int i12 = i11 == 2 ? 4 : 5;
        return new State5(token2.m23533a(HighLevelEncoder.f19869f[i11][i9], i12).m23533a(i10, 5), this.f19876a, 0, this.f19879d + i12 + 5);
    }

    /* JADX INFO: renamed from: k */
    public BitArray m23532k(byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        for (Token2 token2M23535d = m23525d(bArr.length).f19877b; token2M23535d != null; token2M23535d = token2M23535d.m23535d()) {
            arrayList.add(token2M23535d);
        }
        BitArray bitArray = new BitArray();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((Token2) arrayList.get(size)).mo23504c(bitArray, bArr);
        }
        return bitArray;
    }

    public String toString() {
        return String.format("%s bits=%d bytes=%d", HighLevelEncoder.f19866c[this.f19876a], Integer.valueOf(this.f19879d), Integer.valueOf(this.f19878c));
    }
}
