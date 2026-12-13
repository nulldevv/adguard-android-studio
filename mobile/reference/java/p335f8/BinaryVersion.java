package p335f8;

import androidx.core.os.EnvironmentCompat;
import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.List;
import p334f7.Collections4;
import p334f7._Arrays;
import p334f7._ArraysJvm;
import p334f7._Collections;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: f8.a, reason: use source file name */
/* JADX INFO: compiled from: BinaryVersion.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class BinaryVersion {

    /* JADX INFO: renamed from: f */
    public static final a f31940f = new a(null);

    /* JADX INFO: renamed from: a */
    public final int[] f31941a;

    /* JADX INFO: renamed from: b */
    public final int f31942b;

    /* JADX INFO: renamed from: c */
    public final int f31943c;

    /* JADX INFO: renamed from: d */
    public final int f31944d;

    /* JADX INFO: renamed from: e */
    public final List<Integer> f31945e;

    /* JADX INFO: renamed from: f8.a$a */
    /* JADX INFO: compiled from: BinaryVersion.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public BinaryVersion(int... numbers) {
        List<Integer> listM28624m;
        Intrinsics3.m34267g(numbers, "numbers");
        this.f31941a = numbers;
        Integer numM28478N = _Arrays.m28478N(numbers, 0);
        this.f31942b = numM28478N != null ? numM28478N.intValue() : -1;
        Integer numM28478N2 = _Arrays.m28478N(numbers, 1);
        this.f31943c = numM28478N2 != null ? numM28478N2.intValue() : -1;
        Integer numM28478N3 = _Arrays.m28478N(numbers, 2);
        this.f31944d = numM28478N3 != null ? numM28478N3.intValue() : -1;
        if (numbers.length <= 3) {
            listM28624m = Collections4.m28624m();
        } else {
            if (numbers.length > 1024) {
                throw new IllegalArgumentException("BinaryVersion with length more than 1024 are not supported. Provided length " + numbers.length + CoreConstants.DOT);
            }
            listM28624m = _Collections.m28194Z0(_ArraysJvm.m28429e(numbers).subList(3, numbers.length));
        }
        this.f31945e = listM28624m;
    }

    /* JADX INFO: renamed from: a */
    public final int m28662a() {
        return this.f31942b;
    }

    /* JADX INFO: renamed from: b */
    public final int m28663b() {
        return this.f31943c;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m28664c(int i10, int i11, int i12) {
        int i13 = this.f31942b;
        if (i13 > i10) {
            return true;
        }
        if (i13 < i10) {
            return false;
        }
        int i14 = this.f31943c;
        if (i14 > i11) {
            return true;
        }
        return i14 >= i11 && this.f31944d >= i12;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m28665d(BinaryVersion version) {
        Intrinsics3.m34267g(version, "version");
        return m28664c(version.f31942b, version.f31943c, version.f31944d);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m28666e(int i10, int i11, int i12) {
        int i13 = this.f31942b;
        if (i13 < i10) {
            return true;
        }
        if (i13 > i10) {
            return false;
        }
        int i14 = this.f31943c;
        if (i14 < i11) {
            return true;
        }
        return i14 <= i11 && this.f31944d <= i12;
    }

    public boolean equals(Object obj) {
        if (obj != null && Intrinsics3.m34262b(getClass(), obj.getClass())) {
            BinaryVersion binaryVersion = (BinaryVersion) obj;
            if (this.f31942b == binaryVersion.f31942b && this.f31943c == binaryVersion.f31943c && this.f31944d == binaryVersion.f31944d && Intrinsics3.m34262b(this.f31945e, binaryVersion.f31945e)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m28667f(BinaryVersion ourVersion) {
        Intrinsics3.m34267g(ourVersion, "ourVersion");
        int i10 = this.f31942b;
        if (i10 == 0) {
            if (ourVersion.f31942b != 0 || this.f31943c != ourVersion.f31943c) {
                return false;
            }
        } else if (i10 != ourVersion.f31942b || this.f31943c > ourVersion.f31943c) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final int[] m28668g() {
        return this.f31941a;
    }

    public int hashCode() {
        int i10 = this.f31942b;
        int i11 = i10 + (i10 * 31) + this.f31943c;
        int i12 = i11 + (i11 * 31) + this.f31944d;
        return i12 + (i12 * 31) + this.f31945e.hashCode();
    }

    public String toString() {
        int[] iArrM28668g = m28668g();
        ArrayList arrayList = new ArrayList();
        for (int i10 : iArrM28668g) {
            if (i10 == -1) {
                break;
            }
            arrayList.add(Integer.valueOf(i10));
        }
        return arrayList.isEmpty() ? EnvironmentCompat.MEDIA_UNKNOWN : _Collections.m28223u0(arrayList, ".", null, null, 0, null, null, 62, null);
    }
}
