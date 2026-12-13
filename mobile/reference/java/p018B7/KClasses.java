package p018B7;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p008A7.KCallable;
import p008A7.KFunction;
import p008A7.KProperty6;
import p038D7.KCallableImpl;
import p038D7.KClassImpl;
import p038D7.KFunctionImpl;
import p098J7.ConstructorDescriptor;
import p098J7.FunctionDescriptor;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: B7.d, reason: use source file name */
/* JADX INFO: compiled from: KClasses.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u001e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\"6\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0004\u0010\u0005\"(\u0010\f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\u0007\u001a\u0004\b\t\u0010\n\",\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\r*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0010\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f\",\u0010\u0014\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\r*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0012\u0010\u000f\">\u0010\u0018\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u00150\r\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0017\u0010\u0007\u001a\u0004\b\u0016\u0010\u000f\">\u0010\u001b\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u00150\r\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001a\u0010\u0007\u001a\u0004\b\u0019\u0010\u000f\"\u001c\u0010 \u001a\u00020\u001d*\u0006\u0012\u0002\b\u00030\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f\"\u001c\u0010\"\u001a\u00020\u001d*\u0006\u0012\u0002\b\u00030\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u001f¨\u0006#"}, m34209d2 = {"", "T", "Lkotlin/reflect/KClass;", "LA7/f;", "f", "(Lkotlin/reflect/KClass;)LA7/f;", "getPrimaryConstructor$annotations", "(Lkotlin/reflect/KClass;)V", "primaryConstructor", "a", "(Lkotlin/reflect/KClass;)Lkotlin/reflect/KClass;", "getCompanionObject$annotations", "companionObject", "", DateTokenConverter.CONVERTER_KEY, "(Lkotlin/reflect/KClass;)Ljava/util/Collection;", "getFunctions$annotations", "functions", "b", "getDeclaredFunctions$annotations", "declaredFunctions", "LA7/m;", "e", "getMemberProperties$annotations", "memberProperties", "c", "getDeclaredMemberProperties$annotations", "declaredMemberProperties", "LD7/j;", "", "g", "(LD7/j;)Z", "isExtension", "h", "isNotExtension", "kotlin-reflection"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class KClasses {
    /* JADX INFO: renamed from: a */
    public static final KClass<?> m765a(KClass<?> kClass) {
        Object next;
        Intrinsics3.m34267g(kClass, "<this>");
        Iterator<T> it = kClass.mo2017i().iterator();
        while (it.hasNext()) {
            next = it.next();
            KClass kClass2 = (KClass) next;
            Intrinsics3.m34265e(kClass2, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
            if (((KClassImpl) kClass2).mo1876b().mo4443w()) {
                return (KClass) next;
            }
        }
        next = null;
        return (KClass) next;
    }

    /* JADX INFO: renamed from: b */
    public static final Collection<KFunction<?>> m766b(KClass<?> kClass) {
        Intrinsics3.m34267g(kClass, "<this>");
        Collection<KCallableImpl<?>> collectionM2031k = ((KClassImpl.a) ((KClassImpl) kClass).m2010U().getValue()).m2031k();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionM2031k) {
            if (obj instanceof KFunction) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public static final <T> Collection<KProperty6<T, ?>> m767c(KClass<T> kClass) {
        Intrinsics3.m34267g(kClass, "<this>");
        Collection<KCallableImpl<?>> collectionM2032l = ((KClassImpl) kClass).m2010U().getValue().m2032l();
        ArrayList arrayList = new ArrayList();
        for (T t10 : collectionM2032l) {
            KCallableImpl kCallableImpl = (KCallableImpl) t10;
            if (m772h(kCallableImpl) && (kCallableImpl instanceof KProperty6)) {
                arrayList.add(t10);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public static final Collection<KFunction<?>> m768d(KClass<?> kClass) {
        Intrinsics3.m34267g(kClass, "<this>");
        Collection<KCallable<?>> collectionMo222a = kClass.mo222a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionMo222a) {
            if (obj instanceof KFunction) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public static final <T> Collection<KProperty6<T, ?>> m769e(KClass<T> kClass) {
        Intrinsics3.m34267g(kClass, "<this>");
        Collection<KCallableImpl<?>> collectionM2028h = ((KClassImpl) kClass).m2010U().getValue().m2028h();
        ArrayList arrayList = new ArrayList();
        for (T t10 : collectionM2028h) {
            KCallableImpl kCallableImpl = (KCallableImpl) t10;
            if (m772h(kCallableImpl) && (kCallableImpl instanceof KProperty6)) {
                arrayList.add(t10);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public static final <T> KFunction<T> m770f(KClass<T> kClass) {
        T next;
        Intrinsics3.m34267g(kClass, "<this>");
        Iterator<T> it = ((KClassImpl) kClass).mo2016g().iterator();
        while (it.hasNext()) {
            next = it.next();
            KFunction kFunction = (KFunction) next;
            Intrinsics3.m34265e(kFunction, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KFunctionImpl");
            FunctionDescriptor functionDescriptorM2088T = ((KFunctionImpl) kFunction).mo1851J();
            Intrinsics3.m34265e(functionDescriptorM2088T, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ConstructorDescriptor");
            if (((ConstructorDescriptor) functionDescriptorM2088T).mo6938y()) {
                return (KFunction) next;
            }
        }
        next = null;
        return (KFunction) next;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m771g(KCallableImpl<?> kCallableImpl) {
        return kCallableImpl.mo1851J().mo1442e0() != null;
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m772h(KCallableImpl<?> kCallableImpl) {
        return !m771g(kCallableImpl);
    }
}
