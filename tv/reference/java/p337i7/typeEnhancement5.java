package p337i7;

import java.util.List;
import p080I7.KotlinType2;
import p089J7.NewKotlinTypeChecker4;
import p151Q6.JavaToKotlinClassMapper;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p169S6.Annotations3;
import p169S6.Annotations5;
import p242a7.JvmAnnotationNames;
import p386n6._Collections;
import p417q7.FqName;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i7.r, reason: use source file name */
/* JADX INFO: compiled from: typeEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class typeEnhancement5 {

    /* JADX INFO: renamed from: a */
    public static final Annotations3 f14026a;

    /* JADX INFO: renamed from: b */
    public static final typeEnhancement2 f14027b;

    /* JADX INFO: renamed from: i7.r$a */
    /* JADX INFO: compiled from: typeEnhancement.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f14028a;

        static {
            int[] iArr = new int[typeQualifiers3.values().length];
            try {
                iArr[typeQualifiers3.NULLABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[typeQualifiers3.NOT_NULL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14028a = iArr;
        }
    }

    static {
        FqName ENHANCED_NULLABILITY_ANNOTATION = JvmAnnotationNames.f6991v;
        Intrinsics.m19858e(ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
        f14026a = new typeEnhancement2(ENHANCED_NULLABILITY_ANNOTATION);
        FqName ENHANCED_MUTABILITY_ANNOTATION = JvmAnnotationNames.f6992w;
        Intrinsics.m19858e(ENHANCED_MUTABILITY_ANNOTATION, "ENHANCED_MUTABILITY_ANNOTATION");
        f14027b = new typeEnhancement2(ENHANCED_MUTABILITY_ANNOTATION);
    }

    /* JADX INFO: renamed from: e */
    public static final Annotations3 m15774e(List<? extends Annotations3> list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? new Annotations5((List<? extends Annotations3>) _Collections.m21902Z0(list)) : (Annotations3) _Collections.m21887M0(list);
        }
        throw new IllegalStateException("At least one Annotations object expected".toString());
    }

    /* JADX INFO: renamed from: f */
    public static final ClassifierDescriptor m15775f(ClassifierDescriptor classifierDescriptor, typeQualifiers typequalifiers, TypeComponentPosition typeComponentPosition) {
        JavaToKotlinClassMapper javaToKotlinClassMapper = JavaToKotlinClassMapper.f4901a;
        if (!TypeComponentPosition2.m15768a(typeComponentPosition) || !(classifierDescriptor instanceof ClassDescriptor)) {
            return null;
        }
        if (typequalifiers.m15695c() == typeQualifiers2.READ_ONLY && typeComponentPosition == TypeComponentPosition.FLEXIBLE_LOWER) {
            ClassDescriptor classDescriptor = (ClassDescriptor) classifierDescriptor;
            if (javaToKotlinClassMapper.m5551c(classDescriptor)) {
                return javaToKotlinClassMapper.m5549a(classDescriptor);
            }
        }
        if (typequalifiers.m15695c() != typeQualifiers2.MUTABLE || typeComponentPosition != TypeComponentPosition.FLEXIBLE_UPPER) {
            return null;
        }
        ClassDescriptor classDescriptor2 = (ClassDescriptor) classifierDescriptor;
        if (javaToKotlinClassMapper.m5552d(classDescriptor2)) {
            return javaToKotlinClassMapper.m5550b(classDescriptor2);
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static final Annotations3 m15776g() {
        return f14026a;
    }

    /* JADX INFO: renamed from: h */
    public static final Boolean m15777h(typeQualifiers typequalifiers, TypeComponentPosition typeComponentPosition) {
        if (!TypeComponentPosition2.m15768a(typeComponentPosition)) {
            return null;
        }
        typeQualifiers3 typequalifiers3M15696d = typequalifiers.m15696d();
        int i9 = typequalifiers3M15696d == null ? -1 : a.f14028a[typequalifiers3M15696d.ordinal()];
        if (i9 == 1) {
            return Boolean.TRUE;
        }
        if (i9 != 2) {
            return null;
        }
        return Boolean.FALSE;
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m15778i(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        return typeEnhancementUtils.m15781c(NewKotlinTypeChecker4.f2486a, kotlinType2);
    }
}
