package p097K6;

import java.util.Iterator;
import java.util.List;
import p079I6.KClassifier;
import p079I6.KType;
import p079I6.KTypeParameter;
import p106L6.KTypeImpl;
import p106L6.KotlinReflectionInternalError;
import p160R6.ClassDescriptor;
import p160R6.ClassKind;
import p160R6.ClassifierDescriptor;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.reflect.KClass;

/* JADX INFO: renamed from: K6.b, reason: use source file name */
/* JADX INFO: compiled from: KTypesJvm.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\"\"\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003\"\u001c\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m19802d2 = {"LI6/n;", "Lkotlin/reflect/KClass;", "b", "(LI6/n;)Lkotlin/reflect/KClass;", "getJvmErasure$annotations", "(LI6/n;)V", "jvmErasure", "LI6/d;", "a", "(LI6/d;)Lkotlin/reflect/KClass;", "kotlin-reflection"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class KTypesJvm {
    /* JADX INFO: renamed from: a */
    public static final KClass<?> m3375a(KClassifier kClassifier) {
        Object obj;
        KClass<?> kClassM3376b;
        Intrinsics.m19859f(kClassifier, "<this>");
        if (kClassifier instanceof KClass) {
            return (KClass) kClassifier;
        }
        if (!(kClassifier instanceof KTypeParameter)) {
            throw new KotlinReflectionInternalError("Cannot calculate JVM erasure for type: " + kClassifier);
        }
        List<KType> upperBounds = ((KTypeParameter) kClassifier).getUpperBounds();
        Iterator<T> it = upperBounds.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            KType kType = (KType) next;
            Intrinsics.m19857d(kType, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
            ClassifierDescriptor classifierDescriptorMo1837q = ((KTypeImpl) kType).getType().mo2485J0().mo1837q();
            ClassDescriptor classDescriptor = classifierDescriptorMo1837q instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo1837q : null;
            if (classDescriptor != null && classDescriptor.mo1812j() != ClassKind.INTERFACE && classDescriptor.mo1812j() != ClassKind.ANNOTATION_CLASS) {
                obj = next;
                break;
            }
        }
        KType kType2 = (KType) obj;
        if (kType2 == null) {
            kType2 = (KType) _Collections.m21925o0(upperBounds);
        }
        return (kType2 == null || (kClassM3376b = m3376b(kType2)) == null) ? Reflection.m19809b(Object.class) : kClassM3376b;
    }

    /* JADX INFO: renamed from: b */
    public static final KClass<?> m3376b(KType kType) {
        KClass<?> kClassM3375a;
        Intrinsics.m19859f(kType, "<this>");
        KClassifier kClassifierMo2460e = kType.mo2460e();
        if (kClassifierMo2460e != null && (kClassM3375a = m3375a(kClassifierMo2460e)) != null) {
            return kClassM3375a;
        }
        throw new KotlinReflectionInternalError("Cannot calculate JVM erasure for type: " + kType);
    }
}
