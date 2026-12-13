package p242a7;

import java.util.List;
import java.util.Map;
import java.util.Set;
import p337i7.NullabilityQualifierWithMigrationStatus;
import p337i7.typeQualifiers3;
import p376m6.Tuples3;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p386n6.Maps2;
import p386n6.Sets2;
import p417q7.FqName;

/* JADX INFO: renamed from: a7.c, reason: use source file name */
/* JADX INFO: compiled from: AnnotationQualifiersFqNames.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class AnnotationQualifiersFqNames {

    /* JADX INFO: renamed from: a */
    public static final FqName f7045a = new FqName("javax.annotation.meta.TypeQualifierNickname");

    /* JADX INFO: renamed from: b */
    public static final FqName f7046b = new FqName("javax.annotation.meta.TypeQualifier");

    /* JADX INFO: renamed from: c */
    public static final FqName f7047c = new FqName("javax.annotation.meta.TypeQualifierDefault");

    /* JADX INFO: renamed from: d */
    public static final FqName f7048d = new FqName("kotlin.annotations.jvm.UnderMigration");

    /* JADX INFO: renamed from: e */
    public static final List<AnnotationQualifierApplicabilityType> f7049e;

    /* JADX INFO: renamed from: f */
    public static final Map<FqName, AnnotationQualifiersFqNames2> f7050f;

    /* JADX INFO: renamed from: g */
    public static final Map<FqName, AnnotationQualifiersFqNames2> f7051g;

    /* JADX INFO: renamed from: h */
    public static final Set<FqName> f7052h;

    static {
        AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType = AnnotationQualifierApplicabilityType.FIELD;
        AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType2 = AnnotationQualifierApplicabilityType.METHOD_RETURN_TYPE;
        AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType3 = AnnotationQualifierApplicabilityType.VALUE_PARAMETER;
        List<AnnotationQualifierApplicabilityType> listM22328p = Collections5.m22328p(annotationQualifierApplicabilityType, annotationQualifierApplicabilityType2, annotationQualifierApplicabilityType3, AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS, AnnotationQualifierApplicabilityType.TYPE_USE);
        f7049e = listM22328p;
        FqName fqNameM8730l = JvmAnnotationNames2.m8730l();
        typeQualifiers3 typequalifiers3 = typeQualifiers3.NOT_NULL;
        Map<FqName, AnnotationQualifiersFqNames2> mapM21989k = Maps2.m21989k(Tuples3.m21624a(fqNameM8730l, new AnnotationQualifiersFqNames2(new NullabilityQualifierWithMigrationStatus(typequalifiers3, false, 2, null), listM22328p, false)), Tuples3.m21624a(JvmAnnotationNames2.m8727i(), new AnnotationQualifiersFqNames2(new NullabilityQualifierWithMigrationStatus(typequalifiers3, false, 2, null), listM22328p, false)));
        f7050f = mapM21989k;
        f7051g = Maps2.m21993o(Maps2.m21989k(Tuples3.m21624a(new FqName("javax.annotation.ParametersAreNullableByDefault"), new AnnotationQualifiersFqNames2(new NullabilityQualifierWithMigrationStatus(typeQualifiers3.NULLABLE, false, 2, null), CollectionsJVM.m22317e(annotationQualifierApplicabilityType3), false, 4, null)), Tuples3.m21624a(new FqName("javax.annotation.ParametersAreNonnullByDefault"), new AnnotationQualifiersFqNames2(new NullabilityQualifierWithMigrationStatus(typequalifiers3, false, 2, null), CollectionsJVM.m22317e(annotationQualifierApplicabilityType3), false, 4, null))), mapM21989k);
        f7052h = Sets2.m22034i(JvmAnnotationNames2.m8724f(), JvmAnnotationNames2.m8723e());
    }

    /* JADX INFO: renamed from: a */
    public static final Map<FqName, AnnotationQualifiersFqNames2> m8806a() {
        return f7051g;
    }

    /* JADX INFO: renamed from: b */
    public static final Set<FqName> m8807b() {
        return f7052h;
    }

    /* JADX INFO: renamed from: c */
    public static final Map<FqName, AnnotationQualifiersFqNames2> m8808c() {
        return f7050f;
    }

    /* JADX INFO: renamed from: d */
    public static final FqName m8809d() {
        return f7048d;
    }

    /* JADX INFO: renamed from: e */
    public static final FqName m8810e() {
        return f7047c;
    }

    /* JADX INFO: renamed from: f */
    public static final FqName m8811f() {
        return f7046b;
    }

    /* JADX INFO: renamed from: g */
    public static final FqName m8812g() {
        return f7045a;
    }
}
