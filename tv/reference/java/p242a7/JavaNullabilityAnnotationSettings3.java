package p242a7;

import p376m6.KotlinVersion;
import p376m6.Tuples;
import p376m6.Tuples3;
import p386n6.Maps2;
import p417q7.FqName;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a7.v, reason: use source file name */
/* JADX INFO: compiled from: JavaNullabilityAnnotationSettings.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaNullabilityAnnotationSettings3 {

    /* JADX INFO: renamed from: a */
    public static final FqName f7084a;

    /* JADX INFO: renamed from: b */
    public static final FqName f7085b;

    /* JADX INFO: renamed from: c */
    public static final FqName f7086c;

    /* JADX INFO: renamed from: d */
    public static final FqName f7087d;

    /* JADX INFO: renamed from: e */
    public static final String f7088e;

    /* JADX INFO: renamed from: f */
    public static final FqName[] f7089f;

    /* JADX INFO: renamed from: g */
    public static final JavaNullabilityAnnotationSettings<JavaNullabilityAnnotationsStatus> f7090g;

    /* JADX INFO: renamed from: h */
    public static final JavaNullabilityAnnotationsStatus f7091h;

    static {
        FqName fqName = new FqName("org.jspecify.nullness");
        f7084a = fqName;
        FqName fqName2 = new FqName("org.jspecify.annotations");
        f7085b = fqName2;
        FqName fqName3 = new FqName("io.reactivex.rxjava3.annotations");
        f7086c = fqName3;
        FqName fqName4 = new FqName("org.checkerframework.checker.nullness.compatqual");
        f7087d = fqName4;
        String strM23562b = fqName3.m23562b();
        Intrinsics.m19858e(strM23562b, "asString(...)");
        f7088e = strM23562b;
        f7089f = new FqName[]{new FqName(strM23562b + ".Nullable"), new FqName(strM23562b + ".NonNull")};
        FqName fqName5 = new FqName("org.jetbrains.annotations");
        JavaNullabilityAnnotationsStatus.a aVar = JavaNullabilityAnnotationsStatus.f7092d;
        Tuples tuplesM21624a = Tuples3.m21624a(fqName5, aVar.m8888a());
        Tuples tuplesM21624a2 = Tuples3.m21624a(new FqName("androidx.annotation"), aVar.m8888a());
        Tuples tuplesM21624a3 = Tuples3.m21624a(new FqName("android.support.annotation"), aVar.m8888a());
        Tuples tuplesM21624a4 = Tuples3.m21624a(new FqName("android.annotation"), aVar.m8888a());
        Tuples tuplesM21624a5 = Tuples3.m21624a(new FqName("com.android.annotations"), aVar.m8888a());
        Tuples tuplesM21624a6 = Tuples3.m21624a(new FqName("org.eclipse.jdt.annotation"), aVar.m8888a());
        Tuples tuplesM21624a7 = Tuples3.m21624a(new FqName("org.checkerframework.checker.nullness.qual"), aVar.m8888a());
        Tuples tuplesM21624a8 = Tuples3.m21624a(fqName4, aVar.m8888a());
        Tuples tuplesM21624a9 = Tuples3.m21624a(new FqName("javax.annotation"), aVar.m8888a());
        Tuples tuplesM21624a10 = Tuples3.m21624a(new FqName("edu.umd.cs.findbugs.annotations"), aVar.m8888a());
        Tuples tuplesM21624a11 = Tuples3.m21624a(new FqName("io.reactivex.annotations"), aVar.m8888a());
        FqName fqName6 = new FqName("androidx.annotation.RecentlyNullable");
        ReportLevel reportLevel = ReportLevel.WARN;
        Tuples tuplesM21624a12 = Tuples3.m21624a(fqName6, new JavaNullabilityAnnotationsStatus(reportLevel, null, null, 4, null));
        Tuples tuplesM21624a13 = Tuples3.m21624a(new FqName("androidx.annotation.RecentlyNonNull"), new JavaNullabilityAnnotationsStatus(reportLevel, null, null, 4, null));
        Tuples tuplesM21624a14 = Tuples3.m21624a(new FqName("lombok"), aVar.m8888a());
        KotlinVersion kotlinVersion = new KotlinVersion(2, 0);
        ReportLevel reportLevel2 = ReportLevel.STRICT;
        f7090g = new JavaNullabilityAnnotationSettings2(Maps2.m21989k(tuplesM21624a, tuplesM21624a2, tuplesM21624a3, tuplesM21624a4, tuplesM21624a5, tuplesM21624a6, tuplesM21624a7, tuplesM21624a8, tuplesM21624a9, tuplesM21624a10, tuplesM21624a11, tuplesM21624a12, tuplesM21624a13, tuplesM21624a14, Tuples3.m21624a(fqName, new JavaNullabilityAnnotationsStatus(reportLevel, kotlinVersion, reportLevel2)), Tuples3.m21624a(fqName2, new JavaNullabilityAnnotationsStatus(reportLevel, new KotlinVersion(2, 0), reportLevel2)), Tuples3.m21624a(fqName3, new JavaNullabilityAnnotationsStatus(reportLevel, new KotlinVersion(1, 8), reportLevel2))));
        f7091h = new JavaNullabilityAnnotationsStatus(reportLevel, null, null, 4, null);
    }

    /* JADX INFO: renamed from: a */
    public static final Jsr305Settings m8876a(KotlinVersion configuredKotlinVersion) {
        Intrinsics.m19859f(configuredKotlinVersion, "configuredKotlinVersion");
        JavaNullabilityAnnotationsStatus javaNullabilityAnnotationsStatus = f7091h;
        ReportLevel reportLevelM8886c = (javaNullabilityAnnotationsStatus.m8887d() == null || javaNullabilityAnnotationsStatus.m8887d().compareTo(configuredKotlinVersion) > 0) ? javaNullabilityAnnotationsStatus.m8886c() : javaNullabilityAnnotationsStatus.m8885b();
        return new Jsr305Settings(reportLevelM8886c, m8878c(reportLevelM8886c), null, 4, null);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Jsr305Settings m8877b(KotlinVersion kotlinVersion, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            kotlinVersion = KotlinVersion.f18556m;
        }
        return m8876a(kotlinVersion);
    }

    /* JADX INFO: renamed from: c */
    public static final ReportLevel m8878c(ReportLevel globalReportLevel) {
        Intrinsics.m19859f(globalReportLevel, "globalReportLevel");
        if (globalReportLevel == ReportLevel.WARN) {
            return null;
        }
        return globalReportLevel;
    }

    /* JADX INFO: renamed from: d */
    public static final ReportLevel m8879d(FqName annotationFqName) {
        Intrinsics.m19859f(annotationFqName, "annotationFqName");
        return m8883h(annotationFqName, JavaNullabilityAnnotationSettings.f7011a.m8736a(), null, 4, null);
    }

    /* JADX INFO: renamed from: e */
    public static final FqName m8880e() {
        return f7085b;
    }

    /* JADX INFO: renamed from: f */
    public static final FqName[] m8881f() {
        return f7089f;
    }

    /* JADX INFO: renamed from: g */
    public static final ReportLevel m8882g(FqName annotation, JavaNullabilityAnnotationSettings<? extends ReportLevel> configuredReportLevels, KotlinVersion configuredKotlinVersion) {
        Intrinsics.m19859f(annotation, "annotation");
        Intrinsics.m19859f(configuredReportLevels, "configuredReportLevels");
        Intrinsics.m19859f(configuredKotlinVersion, "configuredKotlinVersion");
        ReportLevel reportLevelMo8735a = configuredReportLevels.mo8735a(annotation);
        if (reportLevelMo8735a != null) {
            return reportLevelMo8735a;
        }
        JavaNullabilityAnnotationsStatus javaNullabilityAnnotationsStatusMo8735a = f7090g.mo8735a(annotation);
        if (javaNullabilityAnnotationsStatusMo8735a == null) {
            return ReportLevel.IGNORE;
        }
        return (javaNullabilityAnnotationsStatusMo8735a.m8887d() == null || javaNullabilityAnnotationsStatusMo8735a.m8887d().compareTo(configuredKotlinVersion) > 0) ? javaNullabilityAnnotationsStatusMo8735a.m8886c() : javaNullabilityAnnotationsStatusMo8735a.m8885b();
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ ReportLevel m8883h(FqName fqName, JavaNullabilityAnnotationSettings javaNullabilityAnnotationSettings, KotlinVersion kotlinVersion, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            kotlinVersion = new KotlinVersion(1, 7, 20);
        }
        return m8882g(fqName, javaNullabilityAnnotationSettings, kotlinVersion);
    }
}
