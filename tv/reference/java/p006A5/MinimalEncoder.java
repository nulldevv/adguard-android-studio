package p006A5;

import ch.qos.logback.core.CoreConstants;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p395o5.WriterException;
import p425r5.BitArray;
import p425r5.ECIEncoderSet;
import p505z5.ErrorCorrectionLevel;
import p505z5.Mode2;
import p505z5.Version3;

/* JADX INFO: renamed from: A5.f, reason: use source file name */
/* JADX INFO: compiled from: MinimalEncoder.java */
/* JADX INFO: loaded from: classes2.dex */
public final class MinimalEncoder {

    /* JADX INFO: renamed from: a */
    public final String f111a;

    /* JADX INFO: renamed from: b */
    public final boolean f112b;

    /* JADX INFO: renamed from: c */
    public final ECIEncoderSet f113c;

    /* JADX INFO: renamed from: d */
    public final ErrorCorrectionLevel f114d;

    /* JADX INFO: renamed from: A5.f$a */
    /* JADX INFO: compiled from: MinimalEncoder.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f115a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f116b;

        static {
            int[] iArr = new int[Mode2.values().length];
            f116b = iArr;
            try {
                iArr[Mode2.KANJI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f116b[Mode2.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f116b[Mode2.NUMERIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f116b[Mode2.BYTE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f116b[Mode2.ECI.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[d.values().length];
            f115a = iArr2;
            try {
                iArr2[d.SMALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f115a[d.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f115a[d.LARGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: renamed from: A5.f$b */
    /* JADX INFO: compiled from: MinimalEncoder.java */
    public final class b {

        /* JADX INFO: renamed from: a */
        public final Mode2 f117a;

        /* JADX INFO: renamed from: b */
        public final int f118b;

        /* JADX INFO: renamed from: c */
        public final int f119c;

        /* JADX INFO: renamed from: d */
        public final int f120d;

        /* JADX INFO: renamed from: e */
        public final b f121e;

        /* JADX INFO: renamed from: f */
        public final int f122f;

        public /* synthetic */ b(MinimalEncoder minimalEncoder, Mode2 mode2, int i9, int i10, int i11, b bVar, Version3 version3, a aVar) {
            this(mode2, i9, i10, i11, bVar, version3);
        }

        public b(Mode2 mode2, int i9, int i10, int i11, b bVar, Version3 version3) {
            this.f117a = mode2;
            this.f118b = i9;
            Mode2 mode3 = Mode2.BYTE;
            int i12 = (mode2 == mode3 || bVar == null) ? i10 : bVar.f119c;
            this.f119c = i12;
            this.f120d = i11;
            this.f121e = bVar;
            boolean z9 = false;
            int characterCountBits = bVar != null ? bVar.f122f : 0;
            if ((mode2 == mode3 && bVar == null && i12 != 0) || (bVar != null && i12 != bVar.f119c)) {
                z9 = true;
            }
            characterCountBits = (bVar == null || mode2 != bVar.f117a || z9) ? characterCountBits + mode2.getCharacterCountBits(version3) + 4 : characterCountBits;
            int i13 = a.f116b[mode2.ordinal()];
            if (i13 == 1) {
                characterCountBits += 13;
            } else if (i13 == 2) {
                characterCountBits += i11 == 1 ? 6 : 11;
            } else if (i13 == 3) {
                characterCountBits += i11 != 1 ? i11 == 2 ? 7 : 10 : 4;
            } else if (i13 == 4) {
                characterCountBits += MinimalEncoder.this.f113c.m23755c(MinimalEncoder.this.f111a.substring(i9, i11 + i9), i10).length * 8;
                if (z9) {
                    characterCountBits += 12;
                }
            }
            this.f122f = characterCountBits;
        }
    }

    /* JADX INFO: renamed from: A5.f$c */
    /* JADX INFO: compiled from: MinimalEncoder.java */
    public final class c {

        /* JADX INFO: renamed from: a */
        public final List<a> f124a = new ArrayList();

        /* JADX INFO: renamed from: b */
        public final Version3 f125b;

        /* JADX INFO: renamed from: A5.f$c$a */
        /* JADX INFO: compiled from: MinimalEncoder.java */
        public final class a {

            /* JADX INFO: renamed from: a */
            public final Mode2 f127a;

            /* JADX INFO: renamed from: b */
            public final int f128b;

            /* JADX INFO: renamed from: c */
            public final int f129c;

            /* JADX INFO: renamed from: d */
            public final int f130d;

            public a(Mode2 mode2, int i9, int i10, int i11) {
                this.f127a = mode2;
                this.f128b = i9;
                this.f129c = i10;
                this.f130d = i11;
            }

            /* JADX INFO: renamed from: d */
            public final void m207d(BitArray bitArray) {
                bitArray.m23736c(this.f127a.getBits(), 4);
                if (this.f130d > 0) {
                    bitArray.m23736c(m208e(), this.f127a.getCharacterCountBits(c.this.f125b));
                }
                if (this.f127a == Mode2.ECI) {
                    bitArray.m23736c(MinimalEncoder.this.f113c.m23757e(this.f129c), 8);
                } else if (this.f130d > 0) {
                    String str = MinimalEncoder.this.f111a;
                    int i9 = this.f128b;
                    Encoder2.m130c(str.substring(i9, this.f130d + i9), this.f127a, bitArray, MinimalEncoder.this.f113c.m23756d(this.f129c));
                }
            }

            /* JADX INFO: renamed from: e */
            public final int m208e() {
                if (this.f127a != Mode2.BYTE) {
                    return this.f130d;
                }
                ECIEncoderSet eCIEncoderSet = MinimalEncoder.this.f113c;
                String str = MinimalEncoder.this.f111a;
                int i9 = this.f128b;
                return eCIEncoderSet.m23755c(str.substring(i9, this.f130d + i9), this.f129c).length;
            }

            /* JADX INFO: renamed from: f */
            public final int m209f(Version3 version3) {
                int iM208e;
                int i9;
                int characterCountBits = this.f127a.getCharacterCountBits(version3);
                int i10 = characterCountBits + 4;
                int i11 = a.f116b[this.f127a.ordinal()];
                if (i11 != 1) {
                    int i12 = 0;
                    if (i11 == 2) {
                        int i13 = this.f130d;
                        i9 = i10 + ((i13 / 2) * 11);
                        if (i13 % 2 == 1) {
                            i12 = 6;
                        }
                    } else if (i11 == 3) {
                        int i14 = this.f130d;
                        i9 = i10 + ((i14 / 3) * 10);
                        int i15 = i14 % 3;
                        if (i15 == 1) {
                            i12 = 4;
                        } else if (i15 == 2) {
                            i12 = 7;
                        }
                    } else {
                        if (i11 != 4) {
                            return i11 != 5 ? i10 : characterCountBits + 12;
                        }
                        iM208e = m208e() * 8;
                    }
                    return i9 + i12;
                }
                iM208e = this.f130d * 13;
                return i10 + iM208e;
            }

            /* JADX INFO: renamed from: g */
            public final String m210g(String str) {
                StringBuilder sb = new StringBuilder();
                for (int i9 = 0; i9 < str.length(); i9++) {
                    if (str.charAt(i9) < ' ' || str.charAt(i9) > '~') {
                        sb.append(CoreConstants.DOT);
                    } else {
                        sb.append(str.charAt(i9));
                    }
                }
                return sb.toString();
            }

            public String toString() {
                StringBuilder sb = new StringBuilder();
                sb.append(this.f127a);
                sb.append(CoreConstants.LEFT_PARENTHESIS_CHAR);
                if (this.f127a == Mode2.ECI) {
                    sb.append(MinimalEncoder.this.f113c.m23756d(this.f129c).displayName());
                } else {
                    String str = MinimalEncoder.this.f111a;
                    int i9 = this.f128b;
                    sb.append(m210g(str.substring(i9, this.f130d + i9)));
                }
                sb.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
                return sb.toString();
            }
        }

        public c(Version3 version3, b bVar) {
            int i9;
            int i10;
            int i11 = 0;
            boolean z9 = false;
            while (true) {
                i9 = 1;
                if (bVar == null) {
                    break;
                }
                int i12 = i11 + bVar.f120d;
                b bVar2 = bVar.f121e;
                boolean z10 = (bVar.f117a == Mode2.BYTE && bVar2 == null && bVar.f119c != 0) || !(bVar2 == null || bVar.f119c == bVar2.f119c);
                z9 = z10 ? true : z9;
                if (bVar2 == null || bVar2.f117a != bVar.f117a || z10) {
                    this.f124a.add(0, new a(bVar.f117a, bVar.f118b, bVar.f119c, i12));
                    i12 = 0;
                }
                if (z10) {
                    this.f124a.add(0, new a(Mode2.ECI, bVar.f118b, bVar.f119c, 0));
                }
                bVar = bVar2;
                i11 = i12;
            }
            if (MinimalEncoder.this.f112b) {
                a aVar = this.f124a.get(0);
                if (aVar != null) {
                    Mode2 mode2 = aVar.f127a;
                    Mode2 mode3 = Mode2.ECI;
                    if (mode2 != mode3 && z9) {
                        this.f124a.add(0, new a(mode3, 0, 0, 0));
                    }
                }
                this.f124a.add(this.f124a.get(0).f127a == Mode2.ECI ? 1 : 0, new a(Mode2.FNC1_FIRST_POSITION, 0, 0, 0));
            }
            int iM26376f = version3.m26376f();
            int i13 = a.f115a[MinimalEncoder.m184m(version3).ordinal()];
            if (i13 == 1) {
                i10 = 9;
            } else if (i13 != 2) {
                i9 = 27;
                i10 = 40;
            } else {
                i9 = 10;
                i10 = 26;
            }
            int iM202d = m202d(version3);
            while (iM26376f < i10 && !Encoder2.m149v(iM202d, Version3.m26372e(iM26376f), MinimalEncoder.this.f114d)) {
                iM26376f++;
            }
            while (iM26376f > i9 && Encoder2.m149v(iM202d, Version3.m26372e(iM26376f - 1), MinimalEncoder.this.f114d)) {
                iM26376f--;
            }
            this.f125b = Version3.m26372e(iM26376f);
        }

        /* JADX INFO: renamed from: b */
        public void m200b(BitArray bitArray) {
            Iterator<a> it = this.f124a.iterator();
            while (it.hasNext()) {
                it.next().m207d(bitArray);
            }
        }

        /* JADX INFO: renamed from: c */
        public int m201c() {
            return m202d(this.f125b);
        }

        /* JADX INFO: renamed from: d */
        public final int m202d(Version3 version3) {
            Iterator<a> it = this.f124a.iterator();
            int iM209f = 0;
            while (it.hasNext()) {
                iM209f += it.next().m209f(version3);
            }
            return iM209f;
        }

        /* JADX INFO: renamed from: e */
        public Version3 m203e() {
            return this.f125b;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            a aVar = null;
            for (a aVar2 : this.f124a) {
                if (aVar != null) {
                    sb.append(",");
                }
                sb.append(aVar2.toString());
                aVar = aVar2;
            }
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: A5.f$d */
    /* JADX INFO: compiled from: MinimalEncoder.java */
    public enum d {
        SMALL("version 1-9"),
        MEDIUM("version 10-26"),
        LARGE("version 27-40");

        private final String description;

        d(String str) {
            this.description = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.description;
        }
    }

    public MinimalEncoder(String str, Charset charset, boolean z9, ErrorCorrectionLevel errorCorrectionLevel) {
        this.f111a = str;
        this.f112b = z9;
        this.f113c = new ECIEncoderSet(str, charset, -1);
        this.f114d = errorCorrectionLevel;
    }

    /* JADX INFO: renamed from: h */
    public static c m181h(String str, Version3 version3, Charset charset, boolean z9, ErrorCorrectionLevel errorCorrectionLevel) {
        return new MinimalEncoder(str, charset, z9, errorCorrectionLevel).m191i(version3);
    }

    /* JADX INFO: renamed from: k */
    public static int m182k(Mode2 mode2) {
        int i9;
        if (mode2 == null || (i9 = a.f116b[mode2.ordinal()]) == 1) {
            return 0;
        }
        if (i9 == 2) {
            return 1;
        }
        if (i9 == 3) {
            return 2;
        }
        if (i9 == 4) {
            return 3;
        }
        throw new IllegalStateException("Illegal mode " + mode2);
    }

    /* JADX INFO: renamed from: l */
    public static Version3 m183l(d dVar) {
        int i9 = a.f115a[dVar.ordinal()];
        if (i9 != 1) {
            return i9 != 2 ? Version3.m26372e(40) : Version3.m26372e(26);
        }
        return Version3.m26372e(9);
    }

    /* JADX INFO: renamed from: m */
    public static d m184m(Version3 version3) {
        if (version3.m26376f() <= 9) {
            return d.SMALL;
        }
        return version3.m26376f() <= 26 ? d.MEDIUM : d.LARGE;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m185n(char c9) {
        return Encoder2.m143p(c9) != -1;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m186o(char c9) {
        return Encoder2.m146s(String.valueOf(c9));
    }

    /* JADX INFO: renamed from: p */
    public static boolean m187p(char c9) {
        return c9 >= '0' && c9 <= '9';
    }

    /* JADX INFO: renamed from: e */
    public void m188e(b[][][] bVarArr, int i9, b bVar) {
        b[] bVarArr2 = bVarArr[i9 + bVar.f120d][bVar.f119c];
        int iM182k = m182k(bVar.f117a);
        b bVar2 = bVarArr2[iM182k];
        if (bVar2 == null || bVar2.f122f > bVar.f122f) {
            bVarArr2[iM182k] = bVar;
        }
    }

    /* JADX INFO: renamed from: f */
    public void m189f(Version3 version3, b[][][] bVarArr, int i9, b bVar) {
        int i10;
        int iM23759g = this.f113c.m23759g();
        int iM23758f = this.f113c.m23758f();
        if (iM23758f < 0 || !this.f113c.m23753a(this.f111a.charAt(i9), iM23758f)) {
            iM23758f = 0;
        } else {
            iM23759g = iM23758f + 1;
        }
        int i11 = iM23759g;
        for (int i12 = iM23758f; i12 < i11; i12++) {
            if (this.f113c.m23753a(this.f111a.charAt(i9), i12)) {
                m188e(bVarArr, i9, new b(this, Mode2.BYTE, i9, i12, 1, bVar, version3, null));
            }
        }
        Mode2 mode2 = Mode2.KANJI;
        if (m190g(mode2, this.f111a.charAt(i9))) {
            m188e(bVarArr, i9, new b(this, mode2, i9, 0, 1, bVar, version3, null));
        }
        int length = this.f111a.length();
        Mode2 mode3 = Mode2.ALPHANUMERIC;
        if (m190g(mode3, this.f111a.charAt(i9))) {
            int i13 = i9 + 1;
            m188e(bVarArr, i9, new b(this, mode3, i9, 0, (i13 >= length || !m190g(mode3, this.f111a.charAt(i13))) ? 1 : 2, bVar, version3, null));
        }
        Mode2 mode4 = Mode2.NUMERIC;
        if (m190g(mode4, this.f111a.charAt(i9))) {
            int i14 = i9 + 1;
            if (i14 >= length || !m190g(mode4, this.f111a.charAt(i14))) {
                i10 = 1;
            } else {
                int i15 = i9 + 2;
                i10 = (i15 >= length || !m190g(mode4, this.f111a.charAt(i15))) ? 2 : 3;
            }
            m188e(bVarArr, i9, new b(this, mode4, i9, 0, i10, bVar, version3, null));
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean m190g(Mode2 mode2, char c9) {
        int i9 = a.f116b[mode2.ordinal()];
        if (i9 == 1) {
            return m186o(c9);
        }
        if (i9 == 2) {
            return m185n(c9);
        }
        if (i9 != 3) {
            return i9 == 4;
        }
        return m187p(c9);
    }

    /* JADX INFO: renamed from: i */
    public c m191i(Version3 version3) throws WriterException {
        if (version3 != null) {
            c cVarM192j = m192j(version3);
            if (Encoder2.m149v(cVarM192j.m201c(), m183l(m184m(cVarM192j.m203e())), this.f114d)) {
                return cVarM192j;
            }
            throw new WriterException("Data too big for version" + version3);
        }
        Version3[] version3Arr = {m183l(d.SMALL), m183l(d.MEDIUM), m183l(d.LARGE)};
        c[] cVarArr = {m192j(version3Arr[0]), m192j(version3Arr[1]), m192j(version3Arr[2])};
        int i9 = Integer.MAX_VALUE;
        int i10 = -1;
        for (int i11 = 0; i11 < 3; i11++) {
            int iM201c = cVarArr[i11].m201c();
            if (Encoder2.m149v(iM201c, version3Arr[i11], this.f114d) && iM201c < i9) {
                i10 = i11;
                i9 = iM201c;
            }
        }
        if (i10 >= 0) {
            return cVarArr[i10];
        }
        throw new WriterException("Data too big for any version");
    }

    /* JADX INFO: renamed from: j */
    public c m192j(Version3 version3) throws WriterException {
        int length = this.f111a.length();
        b[][][] bVarArr = (b[][][]) Array.newInstance((Class<?>) b.class, length + 1, this.f113c.m23759g(), 4);
        m189f(version3, bVarArr, 0, null);
        for (int i9 = 1; i9 <= length; i9++) {
            for (int i10 = 0; i10 < this.f113c.m23759g(); i10++) {
                for (int i11 = 0; i11 < 4; i11++) {
                    b bVar = bVarArr[i9][i10][i11];
                    if (bVar != null && i9 < length) {
                        m189f(version3, bVarArr, i9, bVar);
                    }
                }
            }
        }
        int i12 = -1;
        int i13 = Integer.MAX_VALUE;
        int i14 = -1;
        for (int i15 = 0; i15 < this.f113c.m23759g(); i15++) {
            for (int i16 = 0; i16 < 4; i16++) {
                b bVar2 = bVarArr[length][i15][i16];
                if (bVar2 != null && bVar2.f122f < i13) {
                    i13 = bVar2.f122f;
                    i12 = i15;
                    i14 = i16;
                }
            }
        }
        if (i12 >= 0) {
            return new c(version3, bVarArr[length][i12][i14]);
        }
        throw new WriterException("Internal error: failed to encode \"" + this.f111a + "\"");
    }
}
