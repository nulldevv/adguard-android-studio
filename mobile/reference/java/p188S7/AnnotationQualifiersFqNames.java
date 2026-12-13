package p188S7;

import java.util.List;
import java.util.Map;
import java.util.Set;
import p269a8.NullabilityQualifierWithMigrationStatus;
import p269a8.typeQualifiers3;
import p323e7.Tuples3;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Maps2;
import p334f7.Sets2;
import p368i8.FqName;

/* JADX INFO: renamed from: S7.c, reason: use source file name */
/* JADX INFO: compiled from: AnnotationQualifiersFqNames.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class AnnotationQualifiersFqNames {

    /* JADX INFO: renamed from: a */
    public static final FqName f9481a = new FqName("javax.annotation.meta.TypeQualifierNickname");

    /* JADX INFO: renamed from: b */
    public static final FqName f9482b = new FqName("javax.annotation.meta.TypeQualifier");

    /* JADX INFO: renamed from: c */
    public static final FqName f9483c = new FqName("javax.annotation.meta.TypeQualifierDefault");

    /* JADX INFO: renamed from: d */
    public static final FqName f9484d = new FqName("kotlin.annotations.jvm.UnderMigration");

    /* JADX INFO: renamed from: e */
    public static final List<AnnotationQualifierApplicabilityType> f9485e;

    /* JADX INFO: renamed from: f */
    public static final Map<FqName, AnnotationQualifiersFqNames2> f9486f;

    /* JADX INFO: renamed from: g */
    public static final Map<FqName, AnnotationQualifiersFqNames2> f9487g;

    /* JADX INFO: renamed from: h */
    public static final Set<FqName> f9488h;

    static {
        AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType = AnnotationQualifierApplicabilityType.FIELD;
        AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType2 = AnnotationQualifierApplicabilityType.METHOD_RETURN_TYPE;
        AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType3 = AnnotationQualifierApplicabilityType.VALUE_PARAMETER;
        List<AnnotationQualifierApplicabilityType> listM28627p = Collections4.m28627p(annotationQualifierApplicabilityType, annotationQualifierApplicabilityType2, annotationQualifierApplicabilityType3, AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS, AnnotationQualifierApplicabilityType.TYPE_USE);
        f9485e = listM28627p;
        FqName fqNameM10859l = JvmAnnotationNames2.m10859l();
        typeQualifiers3 typequalifiers3 = typeQualifiers3.NOT_NULL;
        Map<FqName, AnnotationQualifiersFqNames2> mapM28281k = Maps2.m28281k(Tuples3.m27680a(fqNameM10859l, new AnnotationQualifiersFqNames2(new NullabilityQualifierWithMigrationStatus(typequalifiers3, false, 2, null), listM28627p, false)), Tuples3.m27680a(JvmAnnotationNames2.m10856i(), new AnnotationQualifiersFqNames2(new NullabilityQualifierWithMigrationStatus(typequalifiers3, false, 2, null), listM28627p, false)));
        f9486f = mapM28281k;
        f9487g = Maps2.m28286p(Maps2.m28281k(Tuples3.m27680a(new FqName("javax.annotation.ParametersAreNullableByDefault"), new AnnotationQualifiersFqNames2(new NullabilityQualifierWithMigrationStatus(typeQualifiers3.NULLABLE, false, 2, null), CollectionsJVM.m28616e(annotationQualifierApplicabilityType3), false, 4, null)), Tuples3.m27680a(new FqName("javax.annotation.ParametersAreNonnullByDefault"), new AnnotationQualifiersFqNames2(new NullabilityQualifierWithMigrationStatus(typequalifiers3, false, 2, null), CollectionsJVM.m28616e(annotationQualifierApplicabilityType3), false, 4, null))), mapM28281k);
        f9488h = Sets2.m28326i(JvmAnnotationNames2.m10853f(), JvmAnnotationNames2.m10852e());
    }

    /* JADX INFO: renamed from: a */
    public static final Map<FqName, AnnotationQualifiersFqNames2> m10935a() {
        return f9487g;
    }

    /* JADX INFO: renamed from: b */
    public static final Set<FqName> m10936b() {
        return f9488h;
    }

    /* JADX INFO: renamed from: c */
    public static final Map<FqName, AnnotationQualifiersFqNames2> m10937c() {
        return f9486f;
    }

    /* JADX INFO: renamed from: d */
    public static final FqName m10938d() {
        return f9484d;
    }

    /* JADX INFO: renamed from: e */
    public static final FqName m10939e() {
        return f9483c;
    }

    /* JADX INFO: renamed from: f */
    public static final FqName m10940f() {
        return f9482b;
    }

    /* JADX INFO: renamed from: g */
    public static final FqName m10941g() {
        return f9481a;
    }
}
