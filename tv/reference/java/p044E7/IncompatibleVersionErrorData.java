package p044E7;

import ch.qos.logback.core.CoreConstants;
import p417q7.ClassId;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E7.t, reason: use source file name */
/* JADX INFO: compiled from: IncompatibleVersionErrorData.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class IncompatibleVersionErrorData<T> {

    /* JADX INFO: renamed from: a */
    public final T f1102a;

    /* JADX INFO: renamed from: b */
    public final T f1103b;

    /* JADX INFO: renamed from: c */
    public final T f1104c;

    /* JADX INFO: renamed from: d */
    public final T f1105d;

    /* JADX INFO: renamed from: e */
    public final String f1106e;

    /* JADX INFO: renamed from: f */
    public final ClassId f1107f;

    public IncompatibleVersionErrorData(T t9, T t10, T t11, T t12, String filePath, ClassId classId) {
        Intrinsics.m19859f(filePath, "filePath");
        Intrinsics.m19859f(classId, "classId");
        this.f1102a = t9;
        this.f1103b = t10;
        this.f1104c = t11;
        this.f1105d = t12;
        this.f1106e = filePath;
        this.f1107f = classId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IncompatibleVersionErrorData)) {
            return false;
        }
        IncompatibleVersionErrorData incompatibleVersionErrorData = (IncompatibleVersionErrorData) obj;
        return Intrinsics.m19854a(this.f1102a, incompatibleVersionErrorData.f1102a) && Intrinsics.m19854a(this.f1103b, incompatibleVersionErrorData.f1103b) && Intrinsics.m19854a(this.f1104c, incompatibleVersionErrorData.f1104c) && Intrinsics.m19854a(this.f1105d, incompatibleVersionErrorData.f1105d) && Intrinsics.m19854a(this.f1106e, incompatibleVersionErrorData.f1106e) && Intrinsics.m19854a(this.f1107f, incompatibleVersionErrorData.f1107f);
    }

    public int hashCode() {
        T t9 = this.f1102a;
        int iHashCode = (t9 == null ? 0 : t9.hashCode()) * 31;
        T t10 = this.f1103b;
        int iHashCode2 = (iHashCode + (t10 == null ? 0 : t10.hashCode())) * 31;
        T t11 = this.f1104c;
        int iHashCode3 = (iHashCode2 + (t11 == null ? 0 : t11.hashCode())) * 31;
        T t12 = this.f1105d;
        return ((((iHashCode3 + (t12 != null ? t12.hashCode() : 0)) * 31) + this.f1106e.hashCode()) * 31) + this.f1107f.hashCode();
    }

    public String toString() {
        return "IncompatibleVersionErrorData(actualVersion=" + this.f1102a + ", compilerVersion=" + this.f1103b + ", languageVersion=" + this.f1104c + ", expectedVersion=" + this.f1105d + ", filePath=" + this.f1106e + ", classId=" + this.f1107f + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
