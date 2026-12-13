package p522w8;

import ch.qos.logback.core.CoreConstants;
import p368i8.ClassId;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: w8.t, reason: use source file name */
/* JADX INFO: compiled from: IncompatibleVersionErrorData.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class IncompatibleVersionErrorData<T> {

    /* JADX INFO: renamed from: a */
    public final T f41644a;

    /* JADX INFO: renamed from: b */
    public final T f41645b;

    /* JADX INFO: renamed from: c */
    public final T f41646c;

    /* JADX INFO: renamed from: d */
    public final T f41647d;

    /* JADX INFO: renamed from: e */
    public final String f41648e;

    /* JADX INFO: renamed from: f */
    public final ClassId f41649f;

    public IncompatibleVersionErrorData(T t10, T t11, T t12, T t13, String filePath, ClassId classId) {
        Intrinsics3.m34267g(filePath, "filePath");
        Intrinsics3.m34267g(classId, "classId");
        this.f41644a = t10;
        this.f41645b = t11;
        this.f41646c = t12;
        this.f41647d = t13;
        this.f41648e = filePath;
        this.f41649f = classId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IncompatibleVersionErrorData)) {
            return false;
        }
        IncompatibleVersionErrorData incompatibleVersionErrorData = (IncompatibleVersionErrorData) obj;
        return Intrinsics3.m34262b(this.f41644a, incompatibleVersionErrorData.f41644a) && Intrinsics3.m34262b(this.f41645b, incompatibleVersionErrorData.f41645b) && Intrinsics3.m34262b(this.f41646c, incompatibleVersionErrorData.f41646c) && Intrinsics3.m34262b(this.f41647d, incompatibleVersionErrorData.f41647d) && Intrinsics3.m34262b(this.f41648e, incompatibleVersionErrorData.f41648e) && Intrinsics3.m34262b(this.f41649f, incompatibleVersionErrorData.f41649f);
    }

    public int hashCode() {
        T t10 = this.f41644a;
        int iHashCode = (t10 == null ? 0 : t10.hashCode()) * 31;
        T t11 = this.f41645b;
        int iHashCode2 = (iHashCode + (t11 == null ? 0 : t11.hashCode())) * 31;
        T t12 = this.f41646c;
        int iHashCode3 = (iHashCode2 + (t12 == null ? 0 : t12.hashCode())) * 31;
        T t13 = this.f41647d;
        return ((((iHashCode3 + (t13 != null ? t13.hashCode() : 0)) * 31) + this.f41648e.hashCode()) * 31) + this.f41649f.hashCode();
    }

    public String toString() {
        return "IncompatibleVersionErrorData(actualVersion=" + this.f41644a + ", compilerVersion=" + this.f41645b + ", languageVersion=" + this.f41646c + ", expectedVersion=" + this.f41647d + ", filePath=" + this.f41648e + ", classId=" + this.f41649f + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
