package p188S7;

import p323e7.KotlinVersion;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.Maps2;
import p368i8.FqName;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: S7.v, reason: use source file name */
/* JADX INFO: compiled from: JavaNullabilityAnnotationSettings.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaNullabilityAnnotationSettings3 {

    /* JADX INFO: renamed from: a */
    public static final FqName f9520a;

    /* JADX INFO: renamed from: b */
    public static final FqName f9521b;

    /* JADX INFO: renamed from: c */
    public static final FqName f9522c;

    /* JADX INFO: renamed from: d */
    public static final FqName f9523d;

    /* JADX INFO: renamed from: e */
    public static final String f9524e;

    /* JADX INFO: renamed from: f */
    public static final FqName[] f9525f;

    /* JADX INFO: renamed from: g */
    public static final JavaNullabilityAnnotationSettings<JavaNullabilityAnnotationsStatus> f9526g;

    /* JADX INFO: renamed from: h */
    public static final JavaNullabilityAnnotationsStatus f9527h;

    static {
        FqName fqName = new FqName("org.jspecify.nullness");
        f9520a = fqName;
        FqName fqName2 = new FqName("org.jspecify.annotations");
        f9521b = fqName2;
        FqName fqName3 = new FqName("io.reactivex.rxjava3.annotations");
        f9522c = fqName3;
        FqName fqName4 = new FqName("org.checkerframework.checker.nullness.compatqual");
        f9523d = fqName4;
        String strM29865b = fqName3.m29865b();
        Intrinsics3.m34266f(strM29865b, "asString(...)");
        f9524e = strM29865b;
        f9525f = new FqName[]{new FqName(strM29865b + ".Nullable"), new FqName(strM29865b + ".NonNull")};
        FqName fqName5 = new FqName("org.jetbrains.annotations");
        JavaNullabilityAnnotationsStatus.a aVar = JavaNullabilityAnnotationsStatus.f9528d;
        Tuples tuplesM27680a = Tuples3.m27680a(fqName5, aVar.m11017a());
        Tuples tuplesM27680a2 = Tuples3.m27680a(new FqName("androidx.annotation"), aVar.m11017a());
        Tuples tuplesM27680a3 = Tuples3.m27680a(new FqName("android.support.annotation"), aVar.m11017a());
        Tuples tuplesM27680a4 = Tuples3.m27680a(new FqName("android.annotation"), aVar.m11017a());
        Tuples tuplesM27680a5 = Tuples3.m27680a(new FqName("com.android.annotations"), aVar.m11017a());
        Tuples tuplesM27680a6 = Tuples3.m27680a(new FqName("org.eclipse.jdt.annotation"), aVar.m11017a());
        Tuples tuplesM27680a7 = Tuples3.m27680a(new FqName("org.checkerframework.checker.nullness.qual"), aVar.m11017a());
        Tuples tuplesM27680a8 = Tuples3.m27680a(fqName4, aVar.m11017a());
        Tuples tuplesM27680a9 = Tuples3.m27680a(new FqName("javax.annotation"), aVar.m11017a());
        Tuples tuplesM27680a10 = Tuples3.m27680a(new FqName("edu.umd.cs.findbugs.annotations"), aVar.m11017a());
        Tuples tuplesM27680a11 = Tuples3.m27680a(new FqName("io.reactivex.annotations"), aVar.m11017a());
        FqName fqName6 = new FqName("androidx.annotation.RecentlyNullable");
        ReportLevel reportLevel = ReportLevel.WARN;
        Tuples tuplesM27680a12 = Tuples3.m27680a(fqName6, new JavaNullabilityAnnotationsStatus(reportLevel, null, null, 4, null));
        Tuples tuplesM27680a13 = Tuples3.m27680a(new FqName("androidx.annotation.RecentlyNonNull"), new JavaNullabilityAnnotationsStatus(reportLevel, null, null, 4, null));
        Tuples tuplesM27680a14 = Tuples3.m27680a(new FqName("lombok"), aVar.m11017a());
        KotlinVersion kotlinVersion = new KotlinVersion(2, 0);
        ReportLevel reportLevel2 = ReportLevel.STRICT;
        f9526g = new JavaNullabilityAnnotationSettings2(Maps2.m28281k(tuplesM27680a, tuplesM27680a2, tuplesM27680a3, tuplesM27680a4, tuplesM27680a5, tuplesM27680a6, tuplesM27680a7, tuplesM27680a8, tuplesM27680a9, tuplesM27680a10, tuplesM27680a11, tuplesM27680a12, tuplesM27680a13, tuplesM27680a14, Tuples3.m27680a(fqName, new JavaNullabilityAnnotationsStatus(reportLevel, kotlinVersion, reportLevel2)), Tuples3.m27680a(fqName2, new JavaNullabilityAnnotationsStatus(reportLevel, new KotlinVersion(2, 0), reportLevel2)), Tuples3.m27680a(fqName3, new JavaNullabilityAnnotationsStatus(reportLevel, new KotlinVersion(1, 8), reportLevel2))));
        f9527h = new JavaNullabilityAnnotationsStatus(reportLevel, null, null, 4, null);
    }

    /* JADX INFO: renamed from: a */
    public static final Jsr305Settings m11005a(KotlinVersion configuredKotlinVersion) {
        Intrinsics3.m34267g(configuredKotlinVersion, "configuredKotlinVersion");
        JavaNullabilityAnnotationsStatus javaNullabilityAnnotationsStatus = f9527h;
        ReportLevel reportLevelM11015c = (javaNullabilityAnnotationsStatus.m11016d() == null || javaNullabilityAnnotationsStatus.m11016d().compareTo(configuredKotlinVersion) > 0) ? javaNullabilityAnnotationsStatus.m11015c() : javaNullabilityAnnotationsStatus.m11014b();
        return new Jsr305Settings(reportLevelM11015c, m11007c(reportLevelM11015c), null, 4, null);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Jsr305Settings m11006b(KotlinVersion kotlinVersion, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            kotlinVersion = KotlinVersion.f31237m;
        }
        return m11005a(kotlinVersion);
    }

    /* JADX INFO: renamed from: c */
    public static final ReportLevel m11007c(ReportLevel globalReportLevel) {
        Intrinsics3.m34267g(globalReportLevel, "globalReportLevel");
        if (globalReportLevel == ReportLevel.WARN) {
            return null;
        }
        return globalReportLevel;
    }

    /* JADX INFO: renamed from: d */
    public static final ReportLevel m11008d(FqName annotationFqName) {
        Intrinsics3.m34267g(annotationFqName, "annotationFqName");
        return m11012h(annotationFqName, JavaNullabilityAnnotationSettings.f9447a.m10865a(), null, 4, null);
    }

    /* JADX INFO: renamed from: e */
    public static final FqName m11009e() {
        return f9521b;
    }

    /* JADX INFO: renamed from: f */
    public static final FqName[] m11010f() {
        return f9525f;
    }

    /* JADX INFO: renamed from: g */
    public static final ReportLevel m11011g(FqName annotation, JavaNullabilityAnnotationSettings<? extends ReportLevel> configuredReportLevels, KotlinVersion configuredKotlinVersion) {
        Intrinsics3.m34267g(annotation, "annotation");
        Intrinsics3.m34267g(configuredReportLevels, "configuredReportLevels");
        Intrinsics3.m34267g(configuredKotlinVersion, "configuredKotlinVersion");
        ReportLevel reportLevelMo10864a = configuredReportLevels.mo10864a(annotation);
        if (reportLevelMo10864a != null) {
            return reportLevelMo10864a;
        }
        JavaNullabilityAnnotationsStatus javaNullabilityAnnotationsStatusMo10864a = f9526g.mo10864a(annotation);
        if (javaNullabilityAnnotationsStatusMo10864a == null) {
            return ReportLevel.IGNORE;
        }
        return (javaNullabilityAnnotationsStatusMo10864a.m11016d() == null || javaNullabilityAnnotationsStatusMo10864a.m11016d().compareTo(configuredKotlinVersion) > 0) ? javaNullabilityAnnotationsStatusMo10864a.m11015c() : javaNullabilityAnnotationsStatusMo10864a.m11014b();
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ ReportLevel m11012h(FqName fqName, JavaNullabilityAnnotationSettings javaNullabilityAnnotationSettings, KotlinVersion kotlinVersion, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            kotlinVersion = new KotlinVersion(1, 7, 20);
        }
        return m11011g(fqName, javaNullabilityAnnotationSettings, kotlinVersion);
    }
}
