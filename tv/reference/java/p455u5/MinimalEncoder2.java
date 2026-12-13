package p455u5;

import androidx.recyclerview.widget.ItemTouchHelper;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.fasterxml.jackson.core.JsonPointer;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import p425r5.MinimalECIInput;

/* JADX INFO: renamed from: u5.k, reason: use source file name */
/* JADX INFO: compiled from: MinimalEncoder.java */
/* JADX INFO: loaded from: classes2.dex */
public final class MinimalEncoder2 {

    /* JADX INFO: renamed from: a */
    public static final char[] f20983a = {'!', '\"', '#', CoreConstants.DOLLAR, CoreConstants.PERCENT_CHAR, '&', CoreConstants.SINGLE_QUOTE_CHAR, CoreConstants.LEFT_PARENTHESIS_CHAR, CoreConstants.RIGHT_PARENTHESIS_CHAR, '*', '+', CoreConstants.COMMA_CHAR, CoreConstants.DASH_CHAR, CoreConstants.DOT, JsonPointer.SEPARATOR, CoreConstants.COLON_CHAR, ';', '<', '=', '>', '?', '@', '[', CoreConstants.ESCAPE_CHAR, ']', '^', '_'};

    /* JADX INFO: renamed from: u5.k$a */
    /* JADX INFO: compiled from: MinimalEncoder.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20984a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f20985b;

        static {
            int[] iArr = new int[SymbolShapeHint.values().length];
            f20985b = iArr;
            try {
                iArr[SymbolShapeHint.FORCE_SQUARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20985b[SymbolShapeHint.FORCE_RECTANGLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[d.values().length];
            f20984a = iArr2;
            try {
                iArr2[d.ASCII.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20984a[d.B256.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20984a[d.C40.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20984a[d.TEXT.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f20984a[d.X12.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f20984a[d.EDF.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: renamed from: u5.k$b */
    /* JADX INFO: compiled from: MinimalEncoder.java */
    public static final class b {

        /* JADX INFO: renamed from: g */
        public static final int[] f20986g = {3, 5, 8, 10, 12, 16, 18, 22, 30, 32, 36, 44, 49, 62, 86, 114, SyslogConstants.LOG_LOCAL2, 174, 204, 280, 368, 456, 576, 696, 816, 1050, 1304, 1558};

        /* JADX INFO: renamed from: h */
        public static final int[] f20987h = {3, 5, 8, 12, 18, 22, 30, 36, 44, 62, 86, 114, SyslogConstants.LOG_LOCAL2, 174, 204, 280, 368, 456, 576, 696, 816, 1050, 1304, 1558};

        /* JADX INFO: renamed from: i */
        public static final int[] f20988i = {5, 10, 16, 33, 32, 49};

        /* JADX INFO: renamed from: a */
        public final c f20989a;

        /* JADX INFO: renamed from: b */
        public final d f20990b;

        /* JADX INFO: renamed from: c */
        public final int f20991c;

        /* JADX INFO: renamed from: d */
        public final int f20992d;

        /* JADX INFO: renamed from: e */
        public final b f20993e;

        /* JADX INFO: renamed from: f */
        public final int f20994f;

        public /* synthetic */ b(c cVar, d dVar, int i9, int i10, b bVar, a aVar) {
            this(cVar, dVar, i9, i10, bVar);
        }

        /* JADX INFO: renamed from: h */
        public static byte[] m25215h(int i9) {
            return new byte[]{(byte) i9};
        }

        /* JADX INFO: renamed from: i */
        public static byte[] m25216i(int i9, int i10) {
            return new byte[]{(byte) i9, (byte) i10};
        }

        /* JADX INFO: renamed from: j */
        public static int m25217j(boolean z9, int i9, char c9, int i10) {
            if (c9 == i10) {
                return 27;
            }
            if (z9) {
                if (c9 <= 31) {
                    return c9;
                }
                if (c9 == ' ') {
                    return 3;
                }
                if (c9 <= '/') {
                    return c9 - '!';
                }
                if (c9 <= '9') {
                    return c9 - ',';
                }
                if (c9 <= '@') {
                    return c9 - '+';
                }
                if (c9 <= 'Z') {
                    return c9 - '3';
                }
                if (c9 <= '_') {
                    return c9 - 'E';
                }
                return c9 <= 127 ? c9 - '`' : c9;
            }
            if (c9 != 0) {
                if (i9 == 0 && c9 <= 3) {
                    return c9 - 1;
                }
                if (i9 == 1 && c9 <= 31) {
                    return c9;
                }
                if (c9 == ' ') {
                    return 3;
                }
                if (c9 >= '!' && c9 <= '/') {
                    return c9 - '!';
                }
                if (c9 >= '0' && c9 <= '9') {
                    return c9 - ',';
                }
                if (c9 >= ':' && c9 <= '@') {
                    return c9 - '+';
                }
                if (c9 >= 'A' && c9 <= 'Z') {
                    return c9 - '@';
                }
                if (c9 >= '[' && c9 <= '_') {
                    return c9 - 'E';
                }
                if (c9 != '`') {
                    if (c9 < 'a' || c9 > 'z') {
                        return (c9 < '{' || c9 > 127) ? c9 : c9 - '`';
                    }
                    return c9 - 'S';
                }
            }
            return 0;
        }

        /* JADX INFO: renamed from: v */
        public static int m25218v(char c9, boolean z9, int i9) {
            if (!(z9 && MinimalEncoder2.m25205l(c9)) && (z9 || !MinimalEncoder2.m25207n(c9))) {
                return (!(z9 && MinimalEncoder2.m25206m(c9, i9)) && (z9 || !MinimalEncoder2.m25208o(c9, i9))) ? 2 : 1;
            }
            return 0;
        }

        /* JADX INFO: renamed from: w */
        public static int m25219w(char c9) {
            if (c9 == '\r') {
                return 0;
            }
            if (c9 == '*') {
                return 1;
            }
            if (c9 == '>') {
                return 2;
            }
            if (c9 == ' ') {
                return 3;
            }
            if (c9 < '0' || c9 > '9') {
                return (c9 < 'A' || c9 > 'Z') ? c9 : c9 - '3';
            }
            return c9 - ',';
        }

        /* JADX INFO: renamed from: y */
        public static void m25220y(byte[] bArr, int i9, int i10, int i11, int i12) {
            int i13 = ((i10 & 255) * 1600) + ((i11 & 255) * 40) + (i12 & 255) + 1;
            bArr[i9] = (byte) (i13 / 256);
            bArr[i9 + 1] = (byte) (i13 % 256);
        }

        /* JADX INFO: renamed from: g */
        public int m25221g() {
            int i9 = 0;
            for (b bVar = this; bVar != null && bVar.f20990b == d.B256 && i9 <= 250; bVar = bVar.f20993e) {
                i9++;
            }
            return i9;
        }

        /* JADX INFO: renamed from: k */
        public byte[] m25222k(boolean z9, int i9) {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < this.f20992d; i10++) {
                char cCharAt = this.f20989a.charAt(this.f20991c + i10);
                if ((z9 && HighLevelEncoder2.m25183h(cCharAt)) || (!z9 && HighLevelEncoder2.m25185j(cCharAt))) {
                    arrayList.add(Byte.valueOf((byte) m25217j(z9, 0, cCharAt, i9)));
                } else if (MinimalEncoder2.m25204k(cCharAt, i9)) {
                    char c9 = (char) ((cCharAt & 255) - 128);
                    if (!(z9 && HighLevelEncoder2.m25183h(c9)) && (z9 || !HighLevelEncoder2.m25185j(c9))) {
                        arrayList.add((byte) 1);
                        arrayList.add((byte) 30);
                        int iM25218v = m25218v(c9, z9, i9);
                        arrayList.add(Byte.valueOf((byte) iM25218v));
                        arrayList.add(Byte.valueOf((byte) m25217j(z9, iM25218v, c9, i9)));
                    } else {
                        arrayList.add((byte) 1);
                        arrayList.add((byte) 30);
                        arrayList.add(Byte.valueOf((byte) m25217j(z9, 0, c9, i9)));
                    }
                } else {
                    int iM25218v2 = m25218v(cCharAt, z9, i9);
                    arrayList.add(Byte.valueOf((byte) iM25218v2));
                    arrayList.add(Byte.valueOf((byte) m25217j(z9, iM25218v2, cCharAt, i9)));
                }
            }
            if (arrayList.size() % 3 != 0) {
                arrayList.add((byte) 0);
            }
            byte[] bArr = new byte[(arrayList.size() / 3) * 2];
            int i11 = 0;
            for (int i12 = 0; i12 < arrayList.size(); i12 += 3) {
                m25220y(bArr, i11, ((Byte) arrayList.get(i12)).byteValue() & 255, ((Byte) arrayList.get(i12 + 1)).byteValue() & 255, ((Byte) arrayList.get(i12 + 2)).byteValue() & 255);
                i11 += 2;
            }
            return bArr;
        }

        /* JADX INFO: renamed from: l */
        public int m25223l(int i9) {
            return m25229r(i9) - i9;
        }

        /* JADX INFO: renamed from: m */
        public byte[] m25224m() {
            switch (a.f20984a[this.f20990b.ordinal()]) {
                case 1:
                    if (this.f20989a.mo23761b(this.f20991c)) {
                        return m25216i(241, this.f20989a.mo23760a(this.f20991c) + 1);
                    }
                    if (MinimalEncoder2.m25204k(this.f20989a.charAt(this.f20991c), this.f20989a.m23765f())) {
                        return m25216i(235, this.f20989a.charAt(this.f20991c) - 127);
                    }
                    if (this.f20992d == 2) {
                        return m25215h(((this.f20989a.charAt(this.f20991c) - '0') * 10) + this.f20989a.charAt(this.f20991c + 1) + 82);
                    }
                    return this.f20989a.m23767h(this.f20991c) ? m25215h(232) : m25215h(this.f20989a.charAt(this.f20991c) + 1);
                case 2:
                    return m25215h(this.f20989a.charAt(this.f20991c));
                case 3:
                    return m25222k(true, this.f20989a.m23765f());
                case 4:
                    return m25222k(false, this.f20989a.m23765f());
                case 5:
                    return m25233x();
                case 6:
                    return m25225n();
                default:
                    return new byte[0];
            }
        }

        /* JADX INFO: renamed from: n */
        public byte[] m25225n() {
            int iCeil = (int) Math.ceil(((double) this.f20992d) / 4.0d);
            byte[] bArr = new byte[iCeil * 3];
            int i9 = this.f20991c;
            int iMin = Math.min((this.f20992d + i9) - 1, this.f20989a.length() - 1);
            for (int i10 = 0; i10 < iCeil; i10 += 3) {
                int[] iArr = new int[4];
                for (int i11 = 0; i11 < 4; i11++) {
                    if (i9 <= iMin) {
                        iArr[i11] = this.f20989a.charAt(i9) & '?';
                        i9++;
                    } else {
                        iArr[i11] = i9 == iMin + 1 ? 31 : 0;
                    }
                }
                int i12 = (iArr[0] << 18) | (iArr[1] << 12) | (iArr[2] << 6) | iArr[3];
                bArr[i10] = (byte) ((i12 >> 16) & 255);
                bArr[i10 + 1] = (byte) ((i12 >> 8) & 255);
                bArr[i10 + 2] = (byte) (i12 & 255);
            }
            return bArr;
        }

        /* JADX INFO: renamed from: o */
        public d m25226o() {
            if (this.f20990b == d.EDF) {
                if (this.f20992d < 4) {
                    return d.ASCII;
                }
                int iM25227p = m25227p();
                if (iM25227p > 0 && m25223l(this.f20994f + iM25227p) <= 2 - iM25227p) {
                    return d.ASCII;
                }
            }
            d dVar = this.f20990b;
            if (dVar == d.C40 || dVar == d.TEXT || dVar == d.X12) {
                if (this.f20991c + this.f20992d >= this.f20989a.length() && m25223l(this.f20994f) == 0) {
                    return d.ASCII;
                }
                if (m25227p() == 1 && m25223l(this.f20994f + 1) == 0) {
                    return d.ASCII;
                }
            }
            return this.f20990b;
        }

        /* JADX INFO: renamed from: p */
        public int m25227p() {
            int length = this.f20989a.length();
            int i9 = this.f20991c + this.f20992d;
            int i10 = length - i9;
            if (i10 <= 4 && i9 < length) {
                if (i10 == 1) {
                    return MinimalEncoder2.m25204k(this.f20989a.charAt(i9), this.f20989a.m23765f()) ? 0 : 1;
                }
                if (i10 == 2) {
                    if (!MinimalEncoder2.m25204k(this.f20989a.charAt(i9), this.f20989a.m23765f())) {
                        int i11 = i9 + 1;
                        if (!MinimalEncoder2.m25204k(this.f20989a.charAt(i11), this.f20989a.m23765f())) {
                            return (HighLevelEncoder2.m25181f(this.f20989a.charAt(i9)) && HighLevelEncoder2.m25181f(this.f20989a.charAt(i11))) ? 1 : 2;
                        }
                    }
                    return 0;
                }
                if (i10 == 3) {
                    if (HighLevelEncoder2.m25181f(this.f20989a.charAt(i9)) && HighLevelEncoder2.m25181f(this.f20989a.charAt(i9 + 1)) && !MinimalEncoder2.m25204k(this.f20989a.charAt(i9 + 2), this.f20989a.m23765f())) {
                        return 2;
                    }
                    return (HighLevelEncoder2.m25181f(this.f20989a.charAt(i9 + 1)) && HighLevelEncoder2.m25181f(this.f20989a.charAt(i9 + 2)) && !MinimalEncoder2.m25204k(this.f20989a.charAt(i9), this.f20989a.m23765f())) ? 2 : 0;
                }
                if (HighLevelEncoder2.m25181f(this.f20989a.charAt(i9)) && HighLevelEncoder2.m25181f(this.f20989a.charAt(i9 + 1)) && HighLevelEncoder2.m25181f(this.f20989a.charAt(i9 + 2)) && HighLevelEncoder2.m25181f(this.f20989a.charAt(i9 + 3))) {
                    return 2;
                }
            }
            return 0;
        }

        /* JADX INFO: renamed from: q */
        public byte[] m25228q() {
            int[] iArr = a.f20984a;
            switch (iArr[m25231t().ordinal()]) {
                case 1:
                case 2:
                    int i9 = iArr[this.f20990b.ordinal()];
                    if (i9 == 2) {
                        return m25215h(231);
                    }
                    if (i9 == 3) {
                        return m25215h(230);
                    }
                    if (i9 == 4) {
                        return m25215h(239);
                    }
                    if (i9 == 5) {
                        return m25215h(238);
                    }
                    if (i9 == 6) {
                        return m25215h(240);
                    }
                    break;
                case 3:
                case 4:
                case 5:
                    if (this.f20990b != m25231t()) {
                        switch (iArr[this.f20990b.ordinal()]) {
                            case 1:
                                return m25215h(254);
                            case 2:
                                return m25216i(254, 231);
                            case 3:
                                return m25216i(254, 230);
                            case 4:
                                return m25216i(254, 239);
                            case 5:
                                return m25216i(254, 238);
                            case 6:
                                return m25216i(254, 240);
                        }
                    }
                    break;
            }
            return new byte[0];
        }

        /* JADX INFO: renamed from: r */
        public int m25229r(int i9) {
            int i10 = a.f20985b[this.f20989a.m25237l().ordinal()];
            if (i10 == 1) {
                for (int i11 : f20987h) {
                    if (i11 >= i9) {
                        return i11;
                    }
                }
            } else if (i10 == 2) {
                for (int i12 : f20988i) {
                    if (i12 >= i9) {
                        return i12;
                    }
                }
            }
            for (int i13 : f20986g) {
                if (i13 >= i9) {
                    return i13;
                }
            }
            int[] iArr = f20986g;
            return iArr[iArr.length - 1];
        }

        /* JADX INFO: renamed from: s */
        public d m25230s() {
            return this.f20990b;
        }

        /* JADX INFO: renamed from: t */
        public d m25231t() {
            b bVar = this.f20993e;
            return bVar == null ? d.ASCII : bVar.m25226o();
        }

        /* JADX INFO: renamed from: u */
        public d m25232u() {
            b bVar = this.f20993e;
            return bVar == null ? d.ASCII : bVar.f20990b;
        }

        /* JADX INFO: renamed from: x */
        public byte[] m25233x() {
            int i9 = (this.f20992d / 3) * 2;
            byte[] bArr = new byte[i9];
            for (int i10 = 0; i10 < i9; i10 += 2) {
                int i11 = (i10 / 2) * 3;
                m25220y(bArr, i10, m25219w(this.f20989a.charAt(this.f20991c + i11)), m25219w(this.f20989a.charAt(this.f20991c + i11 + 1)), m25219w(this.f20989a.charAt(this.f20991c + i11 + 2)));
            }
            return bArr;
        }

        /* JADX WARN: Code duplicated, block: B:42:0x0073 A[PHI: r10
  0x0073: PHI (r10v12 int) = (r10v8 int), (r10v8 int), (r10v8 int), (r10v15 int), (r10v15 int), (r10v15 int) binds: [B:55:0x0093, B:57:0x0097, B:59:0x009b, B:38:0x006b, B:40:0x006f, B:41:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:43:0x0076 A[PHI: r10
  0x0076: PHI (r10v10 int) = (r10v5 int), (r10v5 int), (r10v5 int), (r10v8 int), (r10v15 int), (r10v15 int) binds: [B:69:0x00bb, B:71:0x00bf, B:73:0x00c3, B:52:0x008e, B:32:0x0060, B:34:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
        public b(c cVar, d dVar, int i9, int i10, b bVar) {
            this.f20989a = cVar;
            this.f20990b = dVar;
            this.f20991c = i9;
            this.f20992d = i10;
            this.f20993e = bVar;
            int iM25203j = bVar != null ? bVar.f20994f : 0;
            d dVarM25231t = m25231t();
            switch (a.f20984a[dVar.ordinal()]) {
                case 1:
                    iM25203j = (cVar.mo23761b(i9) || MinimalEncoder2.m25204k(cVar.charAt(i9), cVar.m23765f())) ? iM25203j + 2 : iM25203j + 1;
                    if (dVarM25231t == d.C40 || dVarM25231t == d.TEXT || dVarM25231t == d.X12) {
                        iM25203j++;
                    }
                    break;
                case 2:
                    iM25203j = (dVarM25231t == d.B256 && m25221g() != 250) ? iM25203j + 1 : iM25203j + 2;
                    if (dVarM25231t == d.ASCII) {
                        iM25203j++;
                    } else if (dVarM25231t == d.C40 || dVarM25231t == d.TEXT || dVarM25231t == d.X12) {
                        iM25203j += 2;
                    }
                    break;
                case 3:
                case 4:
                case 5:
                    d dVar2 = d.X12;
                    if (dVar == dVar2) {
                        iM25203j += 2;
                    } else {
                        iM25203j += MinimalEncoder2.m25203j(cVar, i9, dVar == d.C40, new int[1]) * 2;
                    }
                    if (dVarM25231t == d.ASCII || dVarM25231t == d.B256) {
                        iM25203j++;
                    } else if (dVarM25231t != dVar && (dVarM25231t == d.C40 || dVarM25231t == d.TEXT || dVarM25231t == dVar2)) {
                        iM25203j += 2;
                    }
                    break;
                case 6:
                    iM25203j = (dVarM25231t != d.ASCII && dVarM25231t != d.B256) ? (dVarM25231t != d.C40 && dVarM25231t != d.TEXT && dVarM25231t != d.X12) ? iM25203j + 3 : iM25203j + 5 : iM25203j + 4;
                    break;
            }
            this.f20994f = iM25203j;
        }
    }

    /* JADX INFO: renamed from: u5.k$c */
    /* JADX INFO: compiled from: MinimalEncoder.java */
    public static final class c extends MinimalECIInput {

        /* JADX INFO: renamed from: c */
        public final SymbolShapeHint f20995c;

        /* JADX INFO: renamed from: d */
        public final int f20996d;

        public /* synthetic */ c(String str, Charset charset, int i9, SymbolShapeHint symbolShapeHint, int i10, a aVar) {
            this(str, charset, i9, symbolShapeHint, i10);
        }

        /* JADX INFO: renamed from: k */
        public final int m25236k() {
            return this.f20996d;
        }

        /* JADX INFO: renamed from: l */
        public final SymbolShapeHint m25237l() {
            return this.f20995c;
        }

        public c(String str, Charset charset, int i9, SymbolShapeHint symbolShapeHint, int i10) {
            super(str, charset, i9);
            this.f20995c = symbolShapeHint;
            this.f20996d = i10;
        }
    }

    /* JADX INFO: renamed from: u5.k$d */
    /* JADX INFO: compiled from: MinimalEncoder.java */
    public enum d {
        ASCII,
        C40,
        TEXT,
        X12,
        EDF,
        B256
    }

    /* JADX INFO: renamed from: u5.k$e */
    /* JADX INFO: compiled from: MinimalEncoder.java */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public final byte[] f20997a;

        public e(b bVar) {
            int i9;
            c cVar = bVar.f20989a;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int i10 = 0;
            int iM25239c = ((bVar.f20990b == d.C40 || bVar.f20990b == d.TEXT || bVar.f20990b == d.X12) && bVar.m25226o() != d.ASCII) ? m25239c(b.m25215h(254), arrayList) : 0;
            for (b bVar2 = bVar; bVar2 != null; bVar2 = bVar2.f20993e) {
                iM25239c += m25239c(bVar2.m25224m(), arrayList);
                if (bVar2.f20993e == null || bVar2.m25232u() != bVar2.m25230s()) {
                    if (bVar2.m25230s() == d.B256) {
                        if (iM25239c <= 249) {
                            arrayList.add(0, Byte.valueOf((byte) iM25239c));
                            i9 = iM25239c + 1;
                        } else {
                            arrayList.add(0, Byte.valueOf((byte) (iM25239c % ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION)));
                            arrayList.add(0, Byte.valueOf((byte) ((iM25239c / ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION) + 249)));
                            i9 = iM25239c + 2;
                        }
                        arrayList2.add(Integer.valueOf(arrayList.size()));
                        arrayList3.add(Integer.valueOf(i9));
                    }
                    m25239c(bVar2.m25228q(), arrayList);
                    iM25239c = 0;
                }
            }
            if (cVar.m25236k() == 5) {
                m25239c(b.m25215h(236), arrayList);
            } else if (cVar.m25236k() == 6) {
                m25239c(b.m25215h(237), arrayList);
            }
            if (cVar.m23765f() > 0) {
                m25239c(b.m25215h(232), arrayList);
            }
            for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                m25238a(arrayList, arrayList.size() - ((Integer) arrayList2.get(i11)).intValue(), ((Integer) arrayList3.get(i11)).intValue());
            }
            int iM25229r = bVar.m25229r(arrayList.size());
            if (arrayList.size() < iM25229r) {
                arrayList.add((byte) -127);
            }
            while (arrayList.size() < iM25229r) {
                arrayList.add(Byte.valueOf((byte) m25240d(arrayList.size() + 1)));
            }
            this.f20997a = new byte[arrayList.size()];
            while (true) {
                byte[] bArr = this.f20997a;
                if (i10 >= bArr.length) {
                    return;
                }
                bArr[i10] = ((Byte) arrayList.get(i10)).byteValue();
                i10++;
            }
        }

        /* JADX INFO: renamed from: a */
        public static void m25238a(List<Byte> list, int i9, int i10) {
            for (int i11 = 0; i11 < i10; i11++) {
                int i12 = i9 + i11;
                int iByteValue = (list.get(i12).byteValue() & 255) + (((i12 + 1) * 149) % 255) + 1;
                if (iByteValue > 255) {
                    iByteValue -= 256;
                }
                list.set(i12, Byte.valueOf((byte) iByteValue));
            }
        }

        /* JADX INFO: renamed from: c */
        public static int m25239c(byte[] bArr, List<Byte> list) {
            for (int length = bArr.length - 1; length >= 0; length--) {
                list.add(0, Byte.valueOf(bArr[length]));
            }
            return bArr.length;
        }

        /* JADX INFO: renamed from: d */
        public static int m25240d(int i9) {
            int i10 = (i9 * 149) % 253;
            int i11 = i10 + 130;
            return i11 <= 254 ? i11 : i10 - 124;
        }

        /* JADX INFO: renamed from: b */
        public byte[] m25241b() {
            return this.f20997a;
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m25198e(b[][] bVarArr, b bVar) {
        int i9 = bVar.f20991c + bVar.f20992d;
        if (bVarArr[i9][bVar.m25226o().ordinal()] == null || bVarArr[i9][bVar.m25226o().ordinal()].f20994f > bVar.f20994f) {
            bVarArr[i9][bVar.m25226o().ordinal()] = bVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public static void m25199f(c cVar, b[][] bVarArr, int i9, b bVar) {
        if (cVar.mo23761b(i9)) {
            m25198e(bVarArr, new b(cVar, d.ASCII, i9, 1, bVar, null));
            return;
        }
        char cCharAt = cVar.charAt(i9);
        char c9 = 0;
        if (bVar == null || bVar.m25226o() != d.EDF) {
            if (HighLevelEncoder2.m25181f(cCharAt) && cVar.m23766g(i9, 2) && HighLevelEncoder2.m25181f(cVar.charAt(i9 + 1))) {
                m25198e(bVarArr, new b(cVar, d.ASCII, i9, 2, bVar, null));
            } else {
                m25198e(bVarArr, new b(cVar, d.ASCII, i9, 1, bVar, null));
            }
            d[] dVarArr = {d.C40, d.TEXT};
            int i10 = 0;
            while (i10 < 2) {
                d dVar = dVarArr[i10];
                int[] iArr = new int[1];
                if (m25203j(cVar, i9, dVar == d.C40 ? 1 : c9, iArr) > 0) {
                    m25198e(bVarArr, new b(cVar, dVar, i9, iArr[c9], bVar, null));
                }
                i10++;
                c9 = 0;
            }
            if (cVar.m23766g(i9, 3) && HighLevelEncoder2.m25186k(cVar.charAt(i9)) && HighLevelEncoder2.m25186k(cVar.charAt(i9 + 1)) && HighLevelEncoder2.m25186k(cVar.charAt(i9 + 2))) {
                m25198e(bVarArr, new b(cVar, d.X12, i9, 3, bVar, null));
            }
            m25198e(bVarArr, new b(cVar, d.B256, i9, 1, bVar, null));
        }
        int i11 = 0;
        while (i11 < 3) {
            int i12 = i9 + i11;
            if (!cVar.m23766g(i12, 1) || !HighLevelEncoder2.m25184i(cVar.charAt(i12))) {
                break;
            }
            i11++;
            m25198e(bVarArr, new b(cVar, d.EDF, i9, i11, bVar, null));
        }
        if (i11 == 3 && cVar.m23766g(i9, 4) && HighLevelEncoder2.m25184i(cVar.charAt(i9 + 3))) {
            m25198e(bVarArr, new b(cVar, d.EDF, i9, 4, bVar, null));
        }
    }

    /* JADX INFO: renamed from: g */
    public static byte[] m25200g(String str, Charset charset, int i9, SymbolShapeHint symbolShapeHint, int i10) {
        return m25202i(new c(str, charset, i9, symbolShapeHint, i10, null)).m25241b();
    }

    /* JADX INFO: renamed from: h */
    public static String m25201h(String str, Charset charset, int i9, SymbolShapeHint symbolShapeHint) {
        int i10;
        if (str.startsWith("[)>\u001e05\u001d") && str.endsWith("\u001e\u0004")) {
            str = str.substring(7, str.length() - 2);
            i10 = 5;
        } else if (str.startsWith("[)>\u001e06\u001d") && str.endsWith("\u001e\u0004")) {
            str = str.substring(7, str.length() - 2);
            i10 = 6;
        } else {
            i10 = 0;
        }
        return new String(m25200g(str, charset, i9, symbolShapeHint, i10), StandardCharsets.ISO_8859_1);
    }

    /* JADX INFO: renamed from: i */
    public static e m25202i(c cVar) {
        int length = cVar.length();
        int i9 = 0;
        b[][] bVarArr = (b[][]) Array.newInstance((Class<?>) b.class, length + 1, 6);
        m25199f(cVar, bVarArr, 0, null);
        for (int i10 = 1; i10 <= length; i10++) {
            for (int i11 = 0; i11 < 6; i11++) {
                b bVar = bVarArr[i10][i11];
                if (bVar != null && i10 < length) {
                    m25199f(cVar, bVarArr, i10, bVar);
                }
            }
            for (int i12 = 0; i12 < 6; i12++) {
                bVarArr[i10 - 1][i12] = null;
            }
        }
        int i13 = -1;
        int i14 = Integer.MAX_VALUE;
        while (i9 < 6) {
            b bVar2 = bVarArr[length][i9];
            if (bVar2 != null) {
                int i15 = (i9 < 1 || i9 > 3) ? bVar2.f20994f : bVar2.f20994f + 1;
                if (i15 < i14) {
                    i13 = i9;
                    i14 = i15;
                }
            }
            i9++;
        }
        if (i13 >= 0) {
            return new e(bVarArr[length][i13]);
        }
        throw new IllegalStateException("Failed to encode \"" + cVar + "\"");
    }

    /* JADX INFO: renamed from: j */
    public static int m25203j(c cVar, int i9, boolean z9, int[] iArr) {
        int i10 = 0;
        for (int i11 = i9; i11 < cVar.length(); i11++) {
            if (cVar.mo23761b(i11)) {
                iArr[0] = 0;
                return 0;
            }
            char cCharAt = cVar.charAt(i11);
            if ((z9 && HighLevelEncoder2.m25183h(cCharAt)) || (!z9 && HighLevelEncoder2.m25185j(cCharAt))) {
                i10++;
            } else if (m25204k(cCharAt, cVar.m23765f())) {
                int i12 = cCharAt & 255;
                i10 = (i12 < 128 || (!(z9 && HighLevelEncoder2.m25183h((char) (i12 + (-128)))) && (z9 || !HighLevelEncoder2.m25185j((char) (i12 + (-128)))))) ? i10 + 4 : i10 + 3;
            } else {
                i10 += 2;
            }
            if (i10 % 3 == 0 || ((i10 - 2) % 3 == 0 && i11 + 1 == cVar.length())) {
                iArr[0] = (i11 - i9) + 1;
                return (int) Math.ceil(((double) i10) / 3.0d);
            }
        }
        iArr[0] = 0;
        return 0;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m25204k(char c9, int i9) {
        return c9 != i9 && c9 >= 128 && c9 <= 255;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m25205l(char c9) {
        return c9 <= 31;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m25206m(char c9, int i9) {
        for (char c10 : f20983a) {
            if (c10 == c9) {
                return true;
            }
        }
        return c9 == i9;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m25207n(char c9) {
        return m25205l(c9);
    }

    /* JADX INFO: renamed from: o */
    public static boolean m25208o(char c9, int i9) {
        return m25206m(c9, i9);
    }
}
