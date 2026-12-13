package p465v5;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.location.LocationRequestCompat;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import p395o5.BarcodeFormat;
import p395o5.EncodeHintType;

/* JADX INFO: renamed from: v5.d, reason: use source file name */
/* JADX INFO: compiled from: Code128Writer.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Code128Writer extends OneDimensionalCodeWriter {

    /* JADX INFO: renamed from: v5.d$a */
    /* JADX INFO: compiled from: Code128Writer.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f21106a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f21107b;

        static {
            int[] iArr = new int[c.a.values().length];
            f21107b = iArr;
            try {
                iArr[c.a.A.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21107b[c.a.B.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21107b[c.a.C.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[c.b.values().length];
            f21106a = iArr2;
            try {
                iArr2[c.b.A.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f21106a[c.b.B.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f21106a[c.b.C.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f21106a[c.b.SHIFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: v5.d$b */
    /* JADX INFO: compiled from: Code128Writer.java */
    public enum b {
        UNCODABLE,
        ONE_DIGIT,
        TWO_DIGITS,
        FNC_1
    }

    /* JADX INFO: renamed from: v5.d$c */
    /* JADX INFO: compiled from: Code128Writer.java */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public int[][] f21108a;

        /* JADX INFO: renamed from: b */
        public b[][] f21109b;

        /* JADX INFO: renamed from: v5.d$c$a */
        /* JADX INFO: compiled from: Code128Writer.java */
        public enum a {
            A,
            B,
            C,
            NONE
        }

        /* JADX INFO: renamed from: v5.d$c$b */
        /* JADX INFO: compiled from: Code128Writer.java */
        public enum b {
            A,
            B,
            C,
            SHIFT,
            NONE
        }

        public c() {
        }

        /* JADX INFO: renamed from: b */
        public static void m25443b(Collection<int[]> collection, int i9, int[] iArr, int[] iArr2, int i10) {
            collection.add(Code128Reader.f21105a[i9]);
            if (i10 != 0) {
                iArr2[0] = iArr2[0] + 1;
            }
            iArr[0] = iArr[0] + (i9 * iArr2[0]);
        }

        /* JADX INFO: renamed from: f */
        public static boolean m25444f(char c9) {
            return c9 >= '0' && c9 <= '9';
        }

        /* JADX INFO: renamed from: c */
        public final boolean m25445c(CharSequence charSequence, a aVar, int i9) {
            int i10;
            char cCharAt = charSequence.charAt(i9);
            int i11 = a.f21107b[aVar.ordinal()];
            if (i11 == 1) {
                return cCharAt == 241 || cCharAt == 242 || cCharAt == 243 || cCharAt == 244 || " !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001fÿ".indexOf(cCharAt) >= 0;
            }
            if (i11 == 2) {
                return cCharAt == 241 || cCharAt == 242 || cCharAt == 243 || cCharAt == 244 || " !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u007fÿ".indexOf(cCharAt) >= 0;
            }
            if (i11 != 3) {
                return false;
            }
            return cCharAt == 241 || ((i10 = i9 + 1) < charSequence.length() && m25444f(cCharAt) && m25444f(charSequence.charAt(i10)));
        }

        /* JADX INFO: renamed from: d */
        public final int m25446d(CharSequence charSequence, a aVar, int i9) {
            int iM25446d;
            int iM25446d2;
            int i10 = this.f21108a[aVar.ordinal()][i9];
            if (i10 > 0) {
                return i10;
            }
            b bVar = b.NONE;
            int i11 = i9 + 1;
            int i12 = 0;
            boolean z9 = i11 >= charSequence.length();
            a[] aVarArr = {a.A, a.B};
            int i13 = Integer.MAX_VALUE;
            while (true) {
                if (i12 > 1) {
                    break;
                }
                if (m25445c(charSequence, aVarArr[i12], i9)) {
                    b bVarValueOf = b.NONE;
                    a aVar2 = aVarArr[i12];
                    if (aVar != aVar2) {
                        bVarValueOf = b.valueOf(aVar2.toString());
                        iM25446d2 = 2;
                    } else {
                        iM25446d2 = 1;
                    }
                    if (!z9) {
                        iM25446d2 += m25446d(charSequence, aVarArr[i12], i11);
                    }
                    if (iM25446d2 < i13) {
                        bVar = bVarValueOf;
                        i13 = iM25446d2;
                    }
                    if (aVar == aVarArr[(i12 + 1) % 2]) {
                        b bVar2 = b.SHIFT;
                        int iM25446d3 = z9 ? 2 : 2 + m25446d(charSequence, aVar, i11);
                        if (iM25446d3 < i13) {
                            i13 = iM25446d3;
                            bVar = bVar2;
                        }
                    }
                }
                i12++;
            }
            a aVar3 = a.C;
            if (m25445c(charSequence, aVar3, i9)) {
                b bVar3 = b.NONE;
                if (aVar != aVar3) {
                    bVar3 = b.C;
                    iM25446d = 2;
                } else {
                    iM25446d = 1;
                }
                int i14 = (charSequence.charAt(i9) != 241 ? 2 : 1) + i9;
                if (i14 < charSequence.length()) {
                    iM25446d += m25446d(charSequence, aVar3, i14);
                }
                if (iM25446d < i13) {
                    bVar = bVar3;
                    i13 = iM25446d;
                }
            }
            if (i13 != Integer.MAX_VALUE) {
                this.f21108a[aVar.ordinal()][i9] = i13;
                this.f21109b[aVar.ordinal()][i9] = bVar;
                return i13;
            }
            throw new IllegalArgumentException("Bad character in input: ASCII value=" + ((int) charSequence.charAt(i9)));
        }

        /* JADX WARN: Code duplicated, block: B:30:0x009b  */
        /* JADX WARN: Code duplicated, block: B:32:0x00a3  */
        /* JADX WARN: Code duplicated, block: B:33:0x00a7  */
        /* JADX WARN: Code duplicated, block: B:35:0x00b8  */
        /* JADX WARN: Code duplicated, block: B:36:0x00ba  */
        /* JADX WARN: Code duplicated, block: B:38:0x00c1  */
        /* JADX WARN: Code duplicated, block: B:39:0x00c8  */
        /* JADX WARN: Code duplicated, block: B:49:0x00db  */
        /* JADX WARN: Code duplicated, block: B:50:0x00de  */
        /* JADX WARN: Code duplicated, block: B:51:0x00e1  */
        /* JADX WARN: Code duplicated, block: B:69:0x00f9 A[SYNTHETIC] */
        /* JADX INFO: renamed from: e */
        public final boolean[] m25447e(String str) {
            a aVar;
            int i9;
            int i10 = 2;
            this.f21108a = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 4, str.length());
            this.f21109b = (b[][]) Array.newInstance((Class<?>) b.class, 4, str.length());
            a aVar2 = a.NONE;
            m25446d(str, aVar2, 0);
            ArrayList arrayList = new ArrayList();
            int[] iArr = {0};
            int[] iArr2 = {1};
            int length = str.length();
            int i11 = 0;
            while (i11 < length) {
                b bVar = this.f21109b[aVar2.ordinal()][i11];
                int i12 = a.f21106a[bVar.ordinal()];
                int iCharAt = TypedValues.TYPE_TARGET;
                if (i12 == 1) {
                    aVar = a.A;
                    m25443b(arrayList, i11 == 0 ? 103 : 101, iArr, iArr2, i11);
                } else if (i12 != i10) {
                    if (i12 == 3) {
                        aVar = a.C;
                        m25443b(arrayList, i11 == 0 ? 105 : 99, iArr, iArr2, i11);
                    } else if (i12 == 4) {
                        m25443b(arrayList, 98, iArr, iArr2, i11);
                    }
                    if (aVar2 == a.C) {
                        switch (str.charAt(i11)) {
                            case 241:
                                iCharAt = 102;
                                break;
                            case 242:
                                iCharAt = 97;
                                break;
                            case 243:
                                iCharAt = 96;
                                break;
                            case 244:
                                if ((aVar2 != a.A || bVar == b.SHIFT) && (aVar2 != a.B || bVar != b.SHIFT)) {
                                }
                                break;
                            default:
                                iCharAt = str.charAt(i11) - ' ';
                                break;
                        }
                        if (((aVar2 != a.A && bVar != b.SHIFT) || (aVar2 == a.B && bVar == b.SHIFT)) && iCharAt < 0) {
                        }
                        m25443b(arrayList, iCharAt, iArr, iArr2, i11);
                    } else if (str.charAt(i11) == 241) {
                        m25443b(arrayList, LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY, iArr, iArr2, i11);
                    } else {
                        m25443b(arrayList, Integer.parseInt(str.substring(i11, i11 + 2)), iArr, iArr2, i11);
                        i9 = i11 + 1;
                        if (i9 < length) {
                            i11 = i9;
                        }
                    }
                    i11++;
                    i10 = 2;
                } else {
                    aVar = a.B;
                    m25443b(arrayList, i11 == 0 ? 104 : 100, iArr, iArr2, i11);
                }
                aVar2 = aVar;
                if (aVar2 == a.C) {
                    switch (str.charAt(i11)) {
                        case 241:
                            iCharAt = 102;
                            break;
                        case 242:
                            iCharAt = 97;
                            break;
                        case 243:
                            iCharAt = 96;
                            break;
                        case 244:
                            iCharAt = aVar2 != a.A ? 100 : 100;
                            break;
                        default:
                            iCharAt = str.charAt(i11) - ' ';
                            break;
                    }
                    iCharAt = aVar2 != a.A ? iCharAt + 96 : iCharAt + 96;
                    m25443b(arrayList, iCharAt, iArr, iArr2, i11);
                } else if (str.charAt(i11) == 241) {
                    m25443b(arrayList, LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY, iArr, iArr2, i11);
                } else {
                    m25443b(arrayList, Integer.parseInt(str.substring(i11, i11 + 2)), iArr, iArr2, i11);
                    i9 = i11 + 1;
                    if (i9 < length) {
                        i11 = i9;
                    }
                }
                i11++;
                i10 = 2;
            }
            this.f21108a = null;
            this.f21109b = null;
            return Code128Writer.m25440m(arrayList, iArr[0]);
        }

        public /* synthetic */ c(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: i */
    public static int m25436i(String str, Map<EncodeHintType, ?> map) {
        int length = str.length();
        if (length < 1 || length > 80) {
            throw new IllegalArgumentException("Contents length should be between 1 and 80 characters, but got " + length);
        }
        int i9 = -1;
        if (map != null) {
            EncodeHintType encodeHintType = EncodeHintType.FORCE_CODE_SET;
            if (map.containsKey(encodeHintType)) {
                String string = map.get(encodeHintType).toString();
                string.hashCode();
                switch (string) {
                    case "A":
                        i9 = TypedValues.TYPE_TARGET;
                        break;
                    case "B":
                        i9 = 100;
                        break;
                    case "C":
                        i9 = 99;
                        break;
                    default:
                        throw new IllegalArgumentException("Unsupported code set hint: " + string);
                }
            }
        }
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            switch (cCharAt) {
                case 241:
                case 242:
                case 243:
                case 244:
                    break;
                default:
                    if (cCharAt > 127) {
                        throw new IllegalArgumentException("Bad character in input: ASCII value=" + ((int) cCharAt));
                    }
                    break;
            }
            switch (i9) {
                case 99:
                    if (cCharAt < '0' || ((cCharAt > '9' && cCharAt <= 127) || cCharAt == 242 || cCharAt == 243 || cCharAt == 244)) {
                        throw new IllegalArgumentException("Bad character in input for forced code set C: ASCII value=" + ((int) cCharAt));
                    }
                    break;
                    break;
                case 100:
                    if (cCharAt <= ' ') {
                        throw new IllegalArgumentException("Bad character in input for forced code set B: ASCII value=" + ((int) cCharAt));
                    }
                    break;
                    break;
                case TypedValues.TYPE_TARGET /* 101 */:
                    if (cCharAt > '_' && cCharAt <= 127) {
                        throw new IllegalArgumentException("Bad character in input for forced code set A: ASCII value=" + ((int) cCharAt));
                    }
                    break;
                    break;
            }
        }
        return i9;
    }

    /* JADX INFO: renamed from: j */
    public static int m25437j(CharSequence charSequence, int i9, int i10) {
        b bVarM25439l;
        b bVarM25439l2;
        char cCharAt;
        b bVarM25439l3 = m25439l(charSequence, i9);
        b bVar = b.ONE_DIGIT;
        if (bVarM25439l3 == bVar) {
            if (i10 == 101) {
                return TypedValues.TYPE_TARGET;
            }
            return 100;
        }
        b bVar2 = b.UNCODABLE;
        if (bVarM25439l3 == bVar2) {
            if (i9 >= charSequence.length() || ((cCharAt = charSequence.charAt(i9)) >= ' ' && (i10 != 101 || (cCharAt >= '`' && (cCharAt < 241 || cCharAt > 244))))) {
                return 100;
            }
            return TypedValues.TYPE_TARGET;
        }
        if (i10 == 101 && bVarM25439l3 == b.FNC_1) {
            return TypedValues.TYPE_TARGET;
        }
        if (i10 == 99) {
            return 99;
        }
        if (i10 != 100) {
            if (bVarM25439l3 == b.FNC_1) {
                bVarM25439l3 = m25439l(charSequence, i9 + 1);
            }
            return bVarM25439l3 == b.TWO_DIGITS ? 99 : 100;
        }
        b bVar3 = b.FNC_1;
        if (bVarM25439l3 == bVar3 || (bVarM25439l = m25439l(charSequence, i9 + 2)) == bVar2 || bVarM25439l == bVar) {
            return 100;
        }
        if (bVarM25439l == bVar3) {
            return m25439l(charSequence, i9 + 3) == b.TWO_DIGITS ? 99 : 100;
        }
        int i11 = i9 + 4;
        while (true) {
            bVarM25439l2 = m25439l(charSequence, i11);
            if (bVarM25439l2 != b.TWO_DIGITS) {
                break;
            }
            i11 += 2;
        }
        return bVarM25439l2 == b.ONE_DIGIT ? 100 : 99;
    }

    /* JADX INFO: renamed from: k */
    public static boolean[] m25438k(String str, int i9) {
        int length = str.length();
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 1;
        while (i10 < length) {
            int iM25437j = i9 == -1 ? m25437j(str, i10, i12) : i9;
            int iCharAt = 100;
            if (iM25437j == i12) {
                switch (str.charAt(i10)) {
                    case 241:
                        iCharAt = LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY;
                        break;
                    case 242:
                        iCharAt = 97;
                        break;
                    case 243:
                        iCharAt = 96;
                        break;
                    case 244:
                        if (i12 == 101) {
                            iCharAt = 101;
                        }
                        break;
                    default:
                        if (i12 == 100) {
                            iCharAt = str.charAt(i10) - ' ';
                        } else if (i12 == 101) {
                            char cCharAt = str.charAt(i10);
                            iCharAt = cCharAt - ' ';
                            if (iCharAt < 0) {
                                iCharAt = cCharAt + '@';
                            }
                        } else {
                            int i14 = i10 + 1;
                            if (i14 == length) {
                                throw new IllegalArgumentException("Bad number of characters for digit only encoding.");
                            }
                            iCharAt = Integer.parseInt(str.substring(i10, i10 + 2));
                            i10 = i14;
                        }
                        break;
                }
                i10++;
            } else {
                if (i12 == 0) {
                    iCharAt = iM25437j != 100 ? iM25437j != 101 ? 105 : 103 : 104;
                } else {
                    iCharAt = iM25437j;
                }
                i12 = iM25437j;
            }
            arrayList.add(Code128Reader.f21105a[iCharAt]);
            i11 += iCharAt * i13;
            if (i10 != 0) {
                i13++;
            }
        }
        return m25440m(arrayList, i11);
    }

    /* JADX INFO: renamed from: l */
    public static b m25439l(CharSequence charSequence, int i9) {
        int length = charSequence.length();
        if (i9 >= length) {
            return b.UNCODABLE;
        }
        char cCharAt = charSequence.charAt(i9);
        if (cCharAt == 241) {
            return b.FNC_1;
        }
        if (cCharAt < '0' || cCharAt > '9') {
            return b.UNCODABLE;
        }
        int i10 = i9 + 1;
        if (i10 >= length) {
            return b.ONE_DIGIT;
        }
        char cCharAt2 = charSequence.charAt(i10);
        return (cCharAt2 < '0' || cCharAt2 > '9') ? b.ONE_DIGIT : b.TWO_DIGITS;
    }

    /* JADX INFO: renamed from: m */
    public static boolean[] m25440m(Collection<int[]> collection, int i9) {
        int[][] iArr = Code128Reader.f21105a;
        collection.add(iArr[i9 % 103]);
        collection.add(iArr[106]);
        int iM25453b = 0;
        int i10 = 0;
        for (int[] iArr2 : collection) {
            for (int i11 : iArr2) {
                i10 += i11;
            }
        }
        boolean[] zArr = new boolean[i10];
        Iterator<int[]> it = collection.iterator();
        while (it.hasNext()) {
            iM25453b += OneDimensionalCodeWriter.m25453b(zArr, iM25453b, it.next(), true);
        }
        return zArr;
    }

    @Override // p465v5.OneDimensionalCodeWriter
    /* JADX INFO: renamed from: d */
    public boolean[] mo25434d(String str) {
        return mo25441e(str, null);
    }

    @Override // p465v5.OneDimensionalCodeWriter
    /* JADX INFO: renamed from: e */
    public boolean[] mo25441e(String str, Map<EncodeHintType, ?> map) {
        int iM25436i = m25436i(str, map);
        if (map != null) {
            EncodeHintType encodeHintType = EncodeHintType.CODE128_COMPACT;
            if (map.containsKey(encodeHintType) && Boolean.parseBoolean(map.get(encodeHintType).toString())) {
                return new c(null).m25447e(str);
            }
        }
        return m25438k(str, iM25436i);
    }

    @Override // p465v5.OneDimensionalCodeWriter
    /* JADX INFO: renamed from: g */
    public Collection<BarcodeFormat> mo25435g() {
        return Collections.singleton(BarcodeFormat.CODE_128);
    }
}
