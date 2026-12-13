package p242a7;

import ch.qos.logback.core.CoreConstants;
import p376m6.KotlinVersion;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a7.w, reason: use source file name */
/* JADX INFO: compiled from: JavaNullabilityAnnotationsStatus.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaNullabilityAnnotationsStatus {

    /* JADX INFO: renamed from: d */
    public static final a f7092d = new a(null);

    /* JADX INFO: renamed from: e */
    public static final JavaNullabilityAnnotationsStatus f7093e = new JavaNullabilityAnnotationsStatus(ReportLevel.STRICT, null, null, 6, null);

    /* JADX INFO: renamed from: a */
    public final ReportLevel f7094a;

    /* JADX INFO: renamed from: b */
    public final KotlinVersion f7095b;

    /* JADX INFO: renamed from: c */
    public final ReportLevel f7096c;

    /* JADX INFO: renamed from: a7.w$a */
    /* JADX INFO: compiled from: JavaNullabilityAnnotationsStatus.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final JavaNullabilityAnnotationsStatus m8888a() {
            return JavaNullabilityAnnotationsStatus.f7093e;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public JavaNullabilityAnnotationsStatus(ReportLevel reportLevelBefore, KotlinVersion kotlinVersion, ReportLevel reportLevelAfter) {
        Intrinsics.m19859f(reportLevelBefore, "reportLevelBefore");
        Intrinsics.m19859f(reportLevelAfter, "reportLevelAfter");
        this.f7094a = reportLevelBefore;
        this.f7095b = kotlinVersion;
        this.f7096c = reportLevelAfter;
    }

    /* JADX INFO: renamed from: b */
    public final ReportLevel m8885b() {
        return this.f7096c;
    }

    /* JADX INFO: renamed from: c */
    public final ReportLevel m8886c() {
        return this.f7094a;
    }

    /* JADX INFO: renamed from: d */
    public final KotlinVersion m8887d() {
        return this.f7095b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JavaNullabilityAnnotationsStatus)) {
            return false;
        }
        JavaNullabilityAnnotationsStatus javaNullabilityAnnotationsStatus = (JavaNullabilityAnnotationsStatus) obj;
        return this.f7094a == javaNullabilityAnnotationsStatus.f7094a && Intrinsics.m19854a(this.f7095b, javaNullabilityAnnotationsStatus.f7095b) && this.f7096c == javaNullabilityAnnotationsStatus.f7096c;
    }

    public int hashCode() {
        int iHashCode = this.f7094a.hashCode() * 31;
        KotlinVersion kotlinVersion = this.f7095b;
        return ((iHashCode + (kotlinVersion == null ? 0 : kotlinVersion.getVersion())) * 31) + this.f7096c.hashCode();
    }

    public String toString() {
        return "JavaNullabilityAnnotationsStatus(reportLevelBefore=" + this.f7094a + ", sinceVersion=" + this.f7095b + ", reportLevelAfter=" + this.f7096c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public /* synthetic */ JavaNullabilityAnnotationsStatus(ReportLevel reportLevel, KotlinVersion kotlinVersion, ReportLevel reportLevel2, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(reportLevel, (i9 & 2) != 0 ? new KotlinVersion(1, 0) : kotlinVersion, (i9 & 4) != 0 ? reportLevel : reportLevel2);
    }
}
