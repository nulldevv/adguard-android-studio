package p387n7;

import androidx.core.os.EnvironmentCompat;
import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.List;
import p386n6.Collections5;
import p386n6._Arrays;
import p386n6._ArraysJvm;
import p386n6._Collections;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: n7.a, reason: use source file name */
/* JADX INFO: compiled from: BinaryVersion.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class BinaryVersion {

    /* JADX INFO: renamed from: f */
    public static final a f18830f = new a(null);

    /* JADX INFO: renamed from: a */
    public final int[] f18831a;

    /* JADX INFO: renamed from: b */
    public final int f18832b;

    /* JADX INFO: renamed from: c */
    public final int f18833c;

    /* JADX INFO: renamed from: d */
    public final int f18834d;

    /* JADX INFO: renamed from: e */
    public final List<Integer> f18835e;

    /* JADX INFO: renamed from: n7.a$a */
    /* JADX INFO: compiled from: BinaryVersion.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public BinaryVersion(int... numbers) {
        List<Integer> listM22325m;
        Intrinsics.m19859f(numbers, "numbers");
        this.f18831a = numbers;
        Integer numM22181N = _Arrays.m22181N(numbers, 0);
        this.f18832b = numM22181N != null ? numM22181N.intValue() : -1;
        Integer numM22181N2 = _Arrays.m22181N(numbers, 1);
        this.f18833c = numM22181N2 != null ? numM22181N2.intValue() : -1;
        Integer numM22181N3 = _Arrays.m22181N(numbers, 2);
        this.f18834d = numM22181N3 != null ? numM22181N3.intValue() : -1;
        if (numbers.length <= 3) {
            listM22325m = Collections5.m22325m();
        } else {
            if (numbers.length > 1024) {
                throw new IllegalArgumentException("BinaryVersion with length more than 1024 are not supported. Provided length " + numbers.length + CoreConstants.DOT);
            }
            listM22325m = _Collections.m21902Z0(_ArraysJvm.m22135e(numbers).subList(3, numbers.length));
        }
        this.f18835e = listM22325m;
    }

    /* JADX INFO: renamed from: a */
    public final int m22363a() {
        return this.f18832b;
    }

    /* JADX INFO: renamed from: b */
    public final int m22364b() {
        return this.f18833c;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m22365c(int i9, int i10, int i11) {
        int i12 = this.f18832b;
        if (i12 > i9) {
            return true;
        }
        if (i12 < i9) {
            return false;
        }
        int i13 = this.f18833c;
        if (i13 > i10) {
            return true;
        }
        return i13 >= i10 && this.f18834d >= i11;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m22366d(BinaryVersion version) {
        Intrinsics.m19859f(version, "version");
        return m22365c(version.f18832b, version.f18833c, version.f18834d);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m22367e(int i9, int i10, int i11) {
        int i12 = this.f18832b;
        if (i12 < i9) {
            return true;
        }
        if (i12 > i9) {
            return false;
        }
        int i13 = this.f18833c;
        if (i13 < i10) {
            return true;
        }
        return i13 <= i10 && this.f18834d <= i11;
    }

    public boolean equals(Object obj) {
        if (obj != null && Intrinsics.m19854a(getClass(), obj.getClass())) {
            BinaryVersion binaryVersion = (BinaryVersion) obj;
            if (this.f18832b == binaryVersion.f18832b && this.f18833c == binaryVersion.f18833c && this.f18834d == binaryVersion.f18834d && Intrinsics.m19854a(this.f18835e, binaryVersion.f18835e)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m22368f(BinaryVersion ourVersion) {
        Intrinsics.m19859f(ourVersion, "ourVersion");
        int i9 = this.f18832b;
        if (i9 == 0) {
            if (ourVersion.f18832b != 0 || this.f18833c != ourVersion.f18833c) {
                return false;
            }
        } else if (i9 != ourVersion.f18832b || this.f18833c > ourVersion.f18833c) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final int[] m22369g() {
        return this.f18831a;
    }

    public int hashCode() {
        int i9 = this.f18832b;
        int i10 = i9 + (i9 * 31) + this.f18833c;
        int i11 = i10 + (i10 * 31) + this.f18834d;
        return i11 + (i11 * 31) + this.f18835e.hashCode();
    }

    public String toString() {
        int[] iArrM22369g = m22369g();
        ArrayList arrayList = new ArrayList();
        for (int i9 : iArrM22369g) {
            if (i9 == -1) {
                break;
            }
            arrayList.add(Integer.valueOf(i9));
        }
        return arrayList.isEmpty() ? EnvironmentCompat.MEDIA_UNKNOWN : _Collections.m21932v0(arrayList, ".", null, null, 0, null, null, 62, null);
    }
}
