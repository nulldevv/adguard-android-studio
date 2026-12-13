package p088J6;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p079I6.KCallable;
import p079I6.KFunction;
import p079I6.KProperty6;
import p106L6.KCallableImpl;
import p106L6.KClassImpl;
import p106L6.KFunctionImpl;
import p160R6.ConstructorDescriptor;
import p160R6.FunctionDescriptor;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.reflect.KClass;

/* JADX INFO: renamed from: J6.d, reason: use source file name */
/* JADX INFO: compiled from: KClasses.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000.\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u001e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\"6\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0004\u0010\u0005\"(\u0010\f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\u0007\u001a\u0004\b\t\u0010\n\",\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\r*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0010\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f\",\u0010\u0014\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\r*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0012\u0010\u000f\">\u0010\u0018\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u00150\r\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0017\u0010\u0007\u001a\u0004\b\u0016\u0010\u000f\">\u0010\u001b\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u00150\r\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001a\u0010\u0007\u001a\u0004\b\u0019\u0010\u000f\"\u001c\u0010 \u001a\u00020\u001d*\u0006\u0012\u0002\b\u00030\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f\"\u001c\u0010\"\u001a\u00020\u001d*\u0006\u0012\u0002\b\u00030\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u001f¨\u0006#"}, m19802d2 = {"", "T", "Lkotlin/reflect/KClass;", "LI6/f;", "f", "(Lkotlin/reflect/KClass;)LI6/f;", "getPrimaryConstructor$annotations", "(Lkotlin/reflect/KClass;)V", "primaryConstructor", "a", "(Lkotlin/reflect/KClass;)Lkotlin/reflect/KClass;", "getCompanionObject$annotations", "companionObject", "", DateTokenConverter.CONVERTER_KEY, "(Lkotlin/reflect/KClass;)Ljava/util/Collection;", "getFunctions$annotations", "functions", "b", "getDeclaredFunctions$annotations", "declaredFunctions", "LI6/m;", "e", "getMemberProperties$annotations", "memberProperties", "c", "getDeclaredMemberProperties$annotations", "declaredMemberProperties", "LL6/j;", "", "g", "(LL6/j;)Z", "isExtension", "h", "isNotExtension", "kotlin-reflection"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class KClasses {
    /* JADX INFO: renamed from: a */
    public static final KClass<?> m2951a(KClass<?> kClass) {
        Object next;
        Intrinsics.m19859f(kClass, "<this>");
        Iterator<T> it = kClass.mo3860d().iterator();
        while (it.hasNext()) {
            next = it.next();
            KClass kClass2 = (KClass) next;
            Intrinsics.m19857d(kClass2, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
            if (((KClassImpl) kClass2).mo3723n().mo1817v()) {
                return (KClass) next;
            }
        }
        next = null;
        return (KClass) next;
    }

    /* JADX INFO: renamed from: b */
    public static final Collection<KFunction<?>> m2952b(KClass<?> kClass) {
        Intrinsics.m19859f(kClass, "<this>");
        Collection<KCallableImpl<?>> collectionM3875k = ((KClassImpl.a) ((KClassImpl) kClass).m3854U().getValue()).m3875k();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionM3875k) {
            if (obj instanceof KFunction) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public static final <T> Collection<KProperty6<T, ?>> m2953c(KClass<T> kClass) {
        Intrinsics.m19859f(kClass, "<this>");
        Collection<KCallableImpl<?>> collectionM3876l = ((KClassImpl) kClass).m3854U().getValue().m3876l();
        ArrayList arrayList = new ArrayList();
        for (T t9 : collectionM3876l) {
            KCallableImpl kCallableImpl = (KCallableImpl) t9;
            if (m2958h(kCallableImpl) && (kCallableImpl instanceof KProperty6)) {
                arrayList.add(t9);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public static final Collection<KFunction<?>> m2954d(KClass<?> kClass) {
        Intrinsics.m19859f(kClass, "<this>");
        Collection<KCallable<?>> collectionMo2454a = kClass.mo2454a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionMo2454a) {
            if (obj instanceof KFunction) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public static final <T> Collection<KProperty6<T, ?>> m2955e(KClass<T> kClass) {
        Intrinsics.m19859f(kClass, "<this>");
        Collection<KCallableImpl<?>> collectionM3872h = ((KClassImpl) kClass).m3854U().getValue().m3872h();
        ArrayList arrayList = new ArrayList();
        for (T t9 : collectionM3872h) {
            KCallableImpl kCallableImpl = (KCallableImpl) t9;
            if (m2958h(kCallableImpl) && (kCallableImpl instanceof KProperty6)) {
                arrayList.add(t9);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public static final <T> KFunction<T> m2956f(KClass<T> kClass) {
        T next;
        Intrinsics.m19859f(kClass, "<this>");
        Iterator<T> it = ((KClassImpl) kClass).mo3861g().iterator();
        while (it.hasNext()) {
            next = it.next();
            KFunction kFunction = (KFunction) next;
            Intrinsics.m19857d(kFunction, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KFunctionImpl");
            FunctionDescriptor functionDescriptorM3931T = ((KFunctionImpl) kFunction).mo3695J();
            Intrinsics.m19857d(functionDescriptorM3931T, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ConstructorDescriptor");
            if (((ConstructorDescriptor) functionDescriptorM3931T).mo5817x()) {
                return (KFunction) next;
            }
        }
        next = null;
        return (KFunction) next;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m2957g(KCallableImpl<?> kCallableImpl) {
        return kCallableImpl.mo3695J().mo3436h0() != null;
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m2958h(KCallableImpl<?> kCallableImpl) {
        return !m2957g(kCallableImpl);
    }
}
