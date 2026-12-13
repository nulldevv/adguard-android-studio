package p028C7;

import java.util.Iterator;
import java.util.List;
import p008A7.KClassifier;
import p008A7.KType;
import p008A7.KTypeParameter;
import p038D7.KTypeImpl;
import p038D7.KotlinReflectionInternalError;
import p098J7.ClassDescriptor;
import p098J7.ClassKind;
import p098J7.ClassifierDescriptor;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: C7.b, reason: use source file name */
/* JADX INFO: compiled from: KTypesJvm.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\"\"\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003\"\u001c\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"LA7/n;", "Lkotlin/reflect/KClass;", "b", "(LA7/n;)Lkotlin/reflect/KClass;", "getJvmErasure$annotations", "(LA7/n;)V", "jvmErasure", "LA7/d;", "a", "(LA7/d;)Lkotlin/reflect/KClass;", "kotlin-reflection"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class KTypesJvm {
    /* JADX INFO: renamed from: a */
    public static final KClass<?> m1377a(KClassifier kClassifier) {
        Object obj;
        KClass<?> kClassM1378b;
        Intrinsics3.m34267g(kClassifier, "<this>");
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
            Intrinsics3.m34265e(kType, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
            ClassifierDescriptor classifierDescriptorMo290r = ((KTypeImpl) kType).getType().mo253J0().mo290r();
            ClassDescriptor classDescriptor = classifierDescriptorMo290r instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo290r : null;
            if (classDescriptor != null && classDescriptor.mo4438j() != ClassKind.INTERFACE && classDescriptor.mo4438j() != ClassKind.ANNOTATION_CLASS) {
                obj = next;
                break;
            }
        }
        KType kType2 = (KType) obj;
        if (kType2 == null) {
            kType2 = (KType) _Collections.m28216n0(upperBounds);
        }
        return (kType2 == null || (kClassM1378b = m1378b(kType2)) == null) ? Reflection.m34216b(Object.class) : kClassM1378b;
    }

    /* JADX INFO: renamed from: b */
    public static final KClass<?> m1378b(KType kType) {
        KClass<?> kClassM1377a;
        Intrinsics3.m34267g(kType, "<this>");
        KClassifier kClassifierMo228e = kType.mo228e();
        if (kClassifierMo228e != null && (kClassM1377a = m1377a(kClassifierMo228e)) != null) {
            return kClassM1377a;
        }
        throw new KotlinReflectionInternalError("Cannot calculate JVM erasure for type: " + kType);
    }
}
