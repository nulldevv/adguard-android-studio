package p425r5;

import ch.qos.logback.core.CoreConstants;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* JADX INFO: renamed from: r5.f, reason: use source file name */
/* JADX INFO: compiled from: MinimalECIInput.java */
/* JADX INFO: loaded from: classes2.dex */
public class MinimalECIInput implements ECIInput {

    /* JADX INFO: renamed from: a */
    public final int[] f20106a;

    /* JADX INFO: renamed from: b */
    public final int f20107b;

    /* JADX INFO: renamed from: r5.f$b */
    /* JADX INFO: compiled from: MinimalECIInput.java */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final char f20108a;

        /* JADX INFO: renamed from: b */
        public final int f20109b;

        /* JADX INFO: renamed from: c */
        public final b f20110c;

        /* JADX INFO: renamed from: d */
        public final int f20111d;

        /* JADX INFO: renamed from: e */
        public boolean m23772e() {
            return this.f20108a == 1000;
        }

        public b(char c9, ECIEncoderSet eCIEncoderSet, int i9, b bVar, int i10) {
            char c10 = c9 == i10 ? (char) 1000 : c9;
            this.f20108a = c10;
            this.f20109b = i9;
            this.f20110c = bVar;
            int length = c10 == 1000 ? 1 : eCIEncoderSet.m23754b(c9, i9).length;
            length = (bVar == null ? 0 : bVar.f20109b) != i9 ? length + 3 : length;
            this.f20111d = bVar != null ? length + bVar.f20111d : length;
        }
    }

    public MinimalECIInput(String str, Charset charset, int i9) {
        this.f20107b = i9;
        ECIEncoderSet eCIEncoderSet = new ECIEncoderSet(str, charset, i9);
        if (eCIEncoderSet.m23759g() != 1) {
            this.f20106a = m23764e(str, eCIEncoderSet, i9);
            return;
        }
        this.f20106a = new int[str.length()];
        for (int i10 = 0; i10 < this.f20106a.length; i10++) {
            char cCharAt = str.charAt(i10);
            int[] iArr = this.f20106a;
            if (cCharAt == i9) {
                cCharAt = 1000;
            }
            iArr[i10] = cCharAt;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m23762c(b[][] bVarArr, int i9, b bVar) {
        if (bVarArr[i9][bVar.f20109b] == null || bVarArr[i9][bVar.f20109b].f20111d > bVar.f20111d) {
            bVarArr[i9][bVar.f20109b] = bVar;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m23763d(String str, ECIEncoderSet eCIEncoderSet, b[][] bVarArr, int i9, b bVar, int i10) {
        int i11;
        int iM23758f;
        char cCharAt = str.charAt(i9);
        int iM23759g = eCIEncoderSet.m23759g();
        if (eCIEncoderSet.m23758f() < 0 || !(cCharAt == i10 || eCIEncoderSet.m23753a(cCharAt, eCIEncoderSet.m23758f()))) {
            i11 = iM23759g;
            iM23758f = 0;
        } else {
            iM23758f = eCIEncoderSet.m23758f();
            i11 = iM23758f + 1;
        }
        for (int i12 = iM23758f; i12 < i11; i12++) {
            if (cCharAt == i10 || eCIEncoderSet.m23753a(cCharAt, i12)) {
                m23762c(bVarArr, i9 + 1, new b(cCharAt, eCIEncoderSet, i12, bVar, i10));
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static int[] m23764e(String str, ECIEncoderSet eCIEncoderSet, int i9) {
        int length = str.length();
        b[][] bVarArr = (b[][]) Array.newInstance((Class<?>) b.class, length + 1, eCIEncoderSet.m23759g());
        m23763d(str, eCIEncoderSet, bVarArr, 0, null, i9);
        for (int i10 = 1; i10 <= length; i10++) {
            for (int i11 = 0; i11 < eCIEncoderSet.m23759g(); i11++) {
                b bVar = bVarArr[i10][i11];
                if (bVar != null && i10 < length) {
                    m23763d(str, eCIEncoderSet, bVarArr, i10, bVar, i9);
                }
            }
            for (int i12 = 0; i12 < eCIEncoderSet.m23759g(); i12++) {
                bVarArr[i10 - 1][i12] = null;
            }
        }
        int i13 = -1;
        int i14 = Integer.MAX_VALUE;
        for (int i15 = 0; i15 < eCIEncoderSet.m23759g(); i15++) {
            b bVar2 = bVarArr[length][i15];
            if (bVar2 != null && bVar2.f20111d < i14) {
                i14 = bVar2.f20111d;
                i13 = i15;
            }
        }
        if (i13 < 0) {
            throw new IllegalStateException("Failed to encode \"" + str + "\"");
        }
        ArrayList arrayList = new ArrayList();
        for (b bVar3 = bVarArr[length][i13]; bVar3 != null; bVar3 = bVar3.f20110c) {
            if (bVar3.m23772e()) {
                arrayList.add(0, 1000);
            } else {
                byte[] bArrM23754b = eCIEncoderSet.m23754b(bVar3.f20108a, bVar3.f20109b);
                for (int length2 = bArrM23754b.length - 1; length2 >= 0; length2--) {
                    arrayList.add(0, Integer.valueOf(bArrM23754b[length2] & 255));
                }
            }
            if ((bVar3.f20110c == null ? 0 : bVar3.f20110c.f20109b) != bVar3.f20109b) {
                arrayList.add(0, Integer.valueOf(eCIEncoderSet.m23757e(bVar3.f20109b) + 256));
            }
        }
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i16 = 0; i16 < size; i16++) {
            iArr[i16] = ((Integer) arrayList.get(i16)).intValue();
        }
        return iArr;
    }

    @Override // p425r5.ECIInput
    /* JADX INFO: renamed from: a */
    public int mo23760a(int i9) {
        if (i9 < 0 || i9 >= length()) {
            throw new IndexOutOfBoundsException("" + i9);
        }
        if (mo23761b(i9)) {
            return this.f20106a[i9] - 256;
        }
        throw new IllegalArgumentException("value at " + i9 + " is not an ECI but a character");
    }

    @Override // p425r5.ECIInput
    /* JADX INFO: renamed from: b */
    public boolean mo23761b(int i9) {
        if (i9 >= 0 && i9 < length()) {
            int i10 = this.f20106a[i9];
            return i10 > 255 && i10 <= 999;
        }
        throw new IndexOutOfBoundsException("" + i9);
    }

    @Override // p425r5.ECIInput
    public char charAt(int i9) {
        if (i9 < 0 || i9 >= length()) {
            throw new IndexOutOfBoundsException("" + i9);
        }
        if (!mo23761b(i9)) {
            return (char) (m23767h(i9) ? this.f20107b : this.f20106a[i9]);
        }
        throw new IllegalArgumentException("value at " + i9 + " is not a character but an ECI");
    }

    /* JADX INFO: renamed from: f */
    public int m23765f() {
        return this.f20107b;
    }

    /* JADX INFO: renamed from: g */
    public boolean m23766g(int i9, int i10) {
        if ((i9 + i10) - 1 >= this.f20106a.length) {
            return false;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (mo23761b(i9 + i11)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public boolean m23767h(int i9) {
        if (i9 >= 0 && i9 < length()) {
            return this.f20106a[i9] == 1000;
        }
        throw new IndexOutOfBoundsException("" + i9);
    }

    @Override // p425r5.ECIInput
    public int length() {
        return this.f20106a.length;
    }

    @Override // p425r5.ECIInput
    public CharSequence subSequence(int i9, int i10) {
        if (i9 < 0 || i9 > i10 || i10 > length()) {
            throw new IndexOutOfBoundsException("" + i9);
        }
        StringBuilder sb = new StringBuilder();
        while (i9 < i10) {
            if (mo23761b(i9)) {
                throw new IllegalArgumentException("value at " + i9 + " is not a character but an ECI");
            }
            sb.append(charAt(i9));
            i9++;
        }
        return sb;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i9 = 0; i9 < length(); i9++) {
            if (i9 > 0) {
                sb.append(", ");
            }
            if (mo23761b(i9)) {
                sb.append("ECI(");
                sb.append(mo23760a(i9));
                sb.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
            } else if (charAt(i9) < 128) {
                sb.append(CoreConstants.SINGLE_QUOTE_CHAR);
                sb.append(charAt(i9));
                sb.append(CoreConstants.SINGLE_QUOTE_CHAR);
            } else {
                sb.append((int) charAt(i9));
            }
        }
        return sb.toString();
    }
}
