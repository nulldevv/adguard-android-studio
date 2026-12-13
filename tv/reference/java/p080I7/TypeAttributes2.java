package p080I7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p025C6.KMarkers;
import p143P7.ArrayMap2;
import p143P7.ArrayMapOwner3;
import p143P7.AttributeArrayOwner;
import p170S7.collections;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p386n6._Collections;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.d0, reason: use source file name */
/* JADX INFO: compiled from: TypeAttributes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeAttributes2 extends AttributeArrayOwner<TypeAttributes<?>, TypeAttributes<?>> implements Iterable<TypeAttributes<?>>, KMarkers {

    /* JADX INFO: renamed from: i */
    public static final a f2252i = new a(null);

    /* JADX INFO: renamed from: j */
    public static final TypeAttributes2 f2253j = new TypeAttributes2((List<? extends TypeAttributes<?>>) Collections5.m22325m());

    /* JADX INFO: renamed from: I7.d0$a */
    /* JADX INFO: compiled from: TypeAttributes.kt */
    public static final class a extends ArrayMapOwner3<TypeAttributes<?>, TypeAttributes<?>> {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // p143P7.ArrayMapOwner3
        /* JADX INFO: renamed from: b */
        public int mo2638b(ConcurrentHashMap<String, Integer> concurrentHashMap, String key, Function1<? super String, Integer> compute) {
            int iIntValue;
            Intrinsics.m19859f(concurrentHashMap, "<this>");
            Intrinsics.m19859f(key, "key");
            Intrinsics.m19859f(compute, "compute");
            Integer num = concurrentHashMap.get(key);
            if (num != null) {
                return num.intValue();
            }
            synchronized (concurrentHashMap) {
                try {
                    Integer num2 = concurrentHashMap.get(key);
                    if (num2 == null) {
                        Integer numInvoke = compute.invoke(key);
                        concurrentHashMap.putIfAbsent(key, Integer.valueOf(numInvoke.intValue()));
                        num2 = numInvoke;
                    }
                    Intrinsics.m19856c(num2);
                    iIntValue = num2.intValue();
                } catch (Throwable th) {
                    throw th;
                }
            }
            return iIntValue;
        }

        /* JADX INFO: renamed from: h */
        public final TypeAttributes2 m2639h(List<? extends TypeAttributes<?>> attributes) {
            Intrinsics.m19859f(attributes, "attributes");
            return attributes.isEmpty() ? m2640i() : new TypeAttributes2(attributes, null);
        }

        /* JADX INFO: renamed from: i */
        public final TypeAttributes2 m2640i() {
            return TypeAttributes2.f2253j;
        }

        public a() {
        }
    }

    public /* synthetic */ TypeAttributes2(List list, DefaultConstructorMarker defaultConstructorMarker) {
        this((List<? extends TypeAttributes<?>>) list);
    }

    @Override // p143P7.ArrayMapOwner
    /* JADX INFO: renamed from: b */
    public ArrayMapOwner3<TypeAttributes<?>, TypeAttributes<?>> mo2631b() {
        return f2252i;
    }

    /* JADX INFO: renamed from: g */
    public final TypeAttributes2 m2632g(TypeAttributes2 other) {
        TypeAttributes typeAttributesMo2617a;
        Intrinsics.m19859f(other, "other");
        if (isEmpty() && other.isEmpty()) {
            return this;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = f2252i.m5299f().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            TypeAttributes<?> typeAttributes = mo5259a().get(iIntValue);
            TypeAttributes<?> typeAttributes2 = other.mo5259a().get(iIntValue);
            if (typeAttributes == null) {
                typeAttributesMo2617a = typeAttributes2 != null ? typeAttributes2.mo2617a(typeAttributes) : null;
            } else {
                typeAttributesMo2617a = typeAttributes.mo2617a(typeAttributes2);
            }
            collections.m6154a(arrayList, typeAttributesMo2617a);
        }
        return f2252i.m2639h(arrayList);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m2633h(TypeAttributes<?> attribute) {
        Intrinsics.m19859f(attribute, "attribute");
        return mo5259a().get(f2252i.m5298e(attribute.mo2618b())) != null;
    }

    /* JADX INFO: renamed from: j */
    public final TypeAttributes2 m2634j(TypeAttributes2 other) {
        TypeAttributes typeAttributesMo2619c;
        Intrinsics.m19859f(other, "other");
        if (isEmpty() && other.isEmpty()) {
            return this;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = f2252i.m5299f().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            TypeAttributes<?> typeAttributes = mo5259a().get(iIntValue);
            TypeAttributes<?> typeAttributes2 = other.mo5259a().get(iIntValue);
            if (typeAttributes == null) {
                typeAttributesMo2619c = typeAttributes2 != null ? typeAttributes2.mo2619c(typeAttributes) : null;
            } else {
                typeAttributesMo2619c = typeAttributes.mo2619c(typeAttributes2);
            }
            collections.m6154a(arrayList, typeAttributesMo2619c);
        }
        return f2252i.m2639h(arrayList);
    }

    /* JADX INFO: renamed from: k */
    public final TypeAttributes2 m2635k(TypeAttributes<?> attribute) {
        Intrinsics.m19859f(attribute, "attribute");
        if (m2633h(attribute)) {
            return this;
        }
        if (isEmpty()) {
            return new TypeAttributes2(attribute);
        }
        return f2252i.m2639h(_Collections.m21883I0(_Collections.m21902Z0(this), attribute));
    }

    /* JADX INFO: renamed from: l */
    public final TypeAttributes2 m2636l(TypeAttributes<?> attribute) {
        Intrinsics.m19859f(attribute, "attribute");
        if (isEmpty()) {
            return this;
        }
        ArrayMap2<TypeAttributes<?>> arrayMap2Mo5259a = mo5259a();
        ArrayList arrayList = new ArrayList();
        for (TypeAttributes<?> typeAttributes : arrayMap2Mo5259a) {
            if (!Intrinsics.m19854a(typeAttributes, attribute)) {
                arrayList.add(typeAttributes);
            }
        }
        return arrayList.size() == mo5259a().mo5265a() ? this : f2252i.m2639h(arrayList);
    }

    public TypeAttributes2(List<? extends TypeAttributes<?>> list) {
        for (TypeAttributes<?> typeAttributes : list) {
            m5261d(typeAttributes.mo2618b(), typeAttributes);
        }
    }

    public TypeAttributes2(TypeAttributes<?> typeAttributes) {
        this((List<? extends TypeAttributes<?>>) CollectionsJVM.m22317e(typeAttributes));
    }
}
