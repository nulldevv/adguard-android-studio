package p269a8;

import java.util.List;
import p009A8.KotlinType2;
import p019B8.NewKotlinTypeChecker4;
import p088I7.JavaToKotlinClassMapper;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p108K7.Annotations3;
import p108K7.Annotations5;
import p188S7.JvmAnnotationNames;
import p334f7._Collections;
import p368i8.FqName;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: a8.r, reason: use source file name */
/* JADX INFO: compiled from: typeEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class typeEnhancement5 {

    /* JADX INFO: renamed from: a */
    public static final Annotations3 f13019a;

    /* JADX INFO: renamed from: b */
    public static final typeEnhancement2 f13020b;

    /* JADX INFO: renamed from: a8.r$a */
    /* JADX INFO: compiled from: typeEnhancement.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f13021a;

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
            f13021a = iArr;
        }
    }

    static {
        FqName ENHANCED_NULLABILITY_ANNOTATION = JvmAnnotationNames.f9427v;
        Intrinsics3.m34266f(ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
        f13019a = new typeEnhancement2(ENHANCED_NULLABILITY_ANNOTATION);
        FqName ENHANCED_MUTABILITY_ANNOTATION = JvmAnnotationNames.f9428w;
        Intrinsics3.m34266f(ENHANCED_MUTABILITY_ANNOTATION, "ENHANCED_MUTABILITY_ANNOTATION");
        f13020b = new typeEnhancement2(ENHANCED_MUTABILITY_ANNOTATION);
    }

    /* JADX INFO: renamed from: e */
    public static final Annotations3 m14539e(List<? extends Annotations3> list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? new Annotations5((List<? extends Annotations3>) _Collections.m28194Z0(list)) : (Annotations3) _Collections.m28179M0(list);
        }
        throw new IllegalStateException("At least one Annotations object expected".toString());
    }

    /* JADX INFO: renamed from: f */
    public static final ClassifierDescriptor m14540f(ClassifierDescriptor classifierDescriptor, typeQualifiers typequalifiers, TypeComponentPosition typeComponentPosition) {
        JavaToKotlinClassMapper javaToKotlinClassMapper = JavaToKotlinClassMapper.f5470a;
        if (!TypeComponentPosition2.m14533a(typeComponentPosition) || !(classifierDescriptor instanceof ClassDescriptor)) {
            return null;
        }
        if (typequalifiers.m14460c() == typeQualifiers2.READ_ONLY && typeComponentPosition == TypeComponentPosition.FLEXIBLE_LOWER) {
            ClassDescriptor classDescriptor = (ClassDescriptor) classifierDescriptor;
            if (javaToKotlinClassMapper.m6400c(classDescriptor)) {
                return javaToKotlinClassMapper.m6398a(classDescriptor);
            }
        }
        if (typequalifiers.m14460c() != typeQualifiers2.MUTABLE || typeComponentPosition != TypeComponentPosition.FLEXIBLE_UPPER) {
            return null;
        }
        ClassDescriptor classDescriptor2 = (ClassDescriptor) classifierDescriptor;
        if (javaToKotlinClassMapper.m6401d(classDescriptor2)) {
            return javaToKotlinClassMapper.m6399b(classDescriptor2);
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static final Annotations3 m14541g() {
        return f13019a;
    }

    /* JADX INFO: renamed from: h */
    public static final Boolean m14542h(typeQualifiers typequalifiers, TypeComponentPosition typeComponentPosition) {
        if (!TypeComponentPosition2.m14533a(typeComponentPosition)) {
            return null;
        }
        typeQualifiers3 typequalifiers3M14461d = typequalifiers.m14461d();
        int i10 = typequalifiers3M14461d == null ? -1 : a.f13021a[typequalifiers3M14461d.ordinal()];
        if (i10 == 1) {
            return Boolean.TRUE;
        }
        if (i10 != 2) {
            return null;
        }
        return Boolean.FALSE;
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m14543i(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        return typeEnhancementUtils.m14546c(NewKotlinTypeChecker4.f588a, kotlinType2);
    }
}
