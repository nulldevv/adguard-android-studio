package p188S7;

import ch.qos.logback.core.CoreConstants;
import p323e7.KotlinVersion;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: S7.w, reason: use source file name */
/* JADX INFO: compiled from: JavaNullabilityAnnotationsStatus.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaNullabilityAnnotationsStatus {

    /* JADX INFO: renamed from: d */
    public static final a f9528d = new a(null);

    /* JADX INFO: renamed from: e */
    public static final JavaNullabilityAnnotationsStatus f9529e = new JavaNullabilityAnnotationsStatus(ReportLevel.STRICT, null, null, 6, null);

    /* JADX INFO: renamed from: a */
    public final ReportLevel f9530a;

    /* JADX INFO: renamed from: b */
    public final KotlinVersion f9531b;

    /* JADX INFO: renamed from: c */
    public final ReportLevel f9532c;

    /* JADX INFO: renamed from: S7.w$a */
    /* JADX INFO: compiled from: JavaNullabilityAnnotationsStatus.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final JavaNullabilityAnnotationsStatus m11017a() {
            return JavaNullabilityAnnotationsStatus.f9529e;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public JavaNullabilityAnnotationsStatus(ReportLevel reportLevelBefore, KotlinVersion kotlinVersion, ReportLevel reportLevelAfter) {
        Intrinsics3.m34267g(reportLevelBefore, "reportLevelBefore");
        Intrinsics3.m34267g(reportLevelAfter, "reportLevelAfter");
        this.f9530a = reportLevelBefore;
        this.f9531b = kotlinVersion;
        this.f9532c = reportLevelAfter;
    }

    /* JADX INFO: renamed from: b */
    public final ReportLevel m11014b() {
        return this.f9532c;
    }

    /* JADX INFO: renamed from: c */
    public final ReportLevel m11015c() {
        return this.f9530a;
    }

    /* JADX INFO: renamed from: d */
    public final KotlinVersion m11016d() {
        return this.f9531b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JavaNullabilityAnnotationsStatus)) {
            return false;
        }
        JavaNullabilityAnnotationsStatus javaNullabilityAnnotationsStatus = (JavaNullabilityAnnotationsStatus) obj;
        return this.f9530a == javaNullabilityAnnotationsStatus.f9530a && Intrinsics3.m34262b(this.f9531b, javaNullabilityAnnotationsStatus.f9531b) && this.f9532c == javaNullabilityAnnotationsStatus.f9532c;
    }

    public int hashCode() {
        int iHashCode = this.f9530a.hashCode() * 31;
        KotlinVersion kotlinVersion = this.f9531b;
        return ((iHashCode + (kotlinVersion == null ? 0 : kotlinVersion.getVersion())) * 31) + this.f9532c.hashCode();
    }

    public String toString() {
        return "JavaNullabilityAnnotationsStatus(reportLevelBefore=" + this.f9530a + ", sinceVersion=" + this.f9531b + ", reportLevelAfter=" + this.f9532c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public /* synthetic */ JavaNullabilityAnnotationsStatus(ReportLevel reportLevel, KotlinVersion kotlinVersion, ReportLevel reportLevel2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(reportLevel, (i10 & 2) != 0 ? new KotlinVersion(1, 0) : kotlinVersion, (i10 & 4) != 0 ? reportLevel : reportLevel2);
    }
}
