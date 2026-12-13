package p009A8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p079H8.ArrayMap2;
import p079H8.ArrayMapOwner3;
import p079H8.AttributeArrayOwner;
import p109K8.collections;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7._Collections;
import p499u7.KMarkers;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.d0, reason: use source file name */
/* JADX INFO: compiled from: TypeAttributes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeAttributes2 extends AttributeArrayOwner<TypeAttributes<?>, TypeAttributes<?>> implements Iterable<TypeAttributes<?>>, KMarkers {

    /* JADX INFO: renamed from: i */
    public static final a f335i = new a(null);

    /* JADX INFO: renamed from: j */
    public static final TypeAttributes2 f336j = new TypeAttributes2((List<? extends TypeAttributes<?>>) Collections4.m28624m());

    /* JADX INFO: renamed from: A8.d0$a */
    /* JADX INFO: compiled from: TypeAttributes.kt */
    public static final class a extends ArrayMapOwner3<TypeAttributes<?>, TypeAttributes<?>> {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // p079H8.ArrayMapOwner3
        /* JADX INFO: renamed from: b */
        public int mo409b(ConcurrentHashMap<String, Integer> concurrentHashMap, String key, Function1<? super String, Integer> compute) {
            int iIntValue;
            Intrinsics3.m34267g(concurrentHashMap, "<this>");
            Intrinsics3.m34267g(key, "key");
            Intrinsics3.m34267g(compute, "compute");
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
                    Intrinsics3.m34264d(num2);
                    iIntValue = num2.intValue();
                } catch (Throwable th) {
                    throw th;
                }
            }
            return iIntValue;
        }

        /* JADX INFO: renamed from: h */
        public final TypeAttributes2 m410h(List<? extends TypeAttributes<?>> attributes) {
            Intrinsics3.m34267g(attributes, "attributes");
            return attributes.isEmpty() ? m411i() : new TypeAttributes2(attributes, null);
        }

        /* JADX INFO: renamed from: i */
        public final TypeAttributes2 m411i() {
            return TypeAttributes2.f336j;
        }

        public a() {
        }
    }

    public /* synthetic */ TypeAttributes2(List list, DefaultConstructorMarker defaultConstructorMarker) {
        this((List<? extends TypeAttributes<?>>) list);
    }

    @Override // p079H8.ArrayMapOwner
    /* JADX INFO: renamed from: b */
    public ArrayMapOwner3<TypeAttributes<?>, TypeAttributes<?>> mo402b() {
        return f335i;
    }

    /* JADX INFO: renamed from: g */
    public final TypeAttributes2 m403g(TypeAttributes2 other) {
        TypeAttributes typeAttributesMo388a;
        Intrinsics3.m34267g(other, "other");
        if (isEmpty() && other.isEmpty()) {
            return this;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = f335i.m4503f().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            TypeAttributes<?> typeAttributes = mo4462a().get(iIntValue);
            TypeAttributes<?> typeAttributes2 = other.mo4462a().get(iIntValue);
            if (typeAttributes == null) {
                typeAttributesMo388a = typeAttributes2 != null ? typeAttributes2.mo388a(typeAttributes) : null;
            } else {
                typeAttributesMo388a = typeAttributes.mo388a(typeAttributes2);
            }
            collections.m7228a(arrayList, typeAttributesMo388a);
        }
        return f335i.m410h(arrayList);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m404h(TypeAttributes<?> attribute) {
        Intrinsics3.m34267g(attribute, "attribute");
        return mo4462a().get(f335i.m4502e(attribute.mo389b())) != null;
    }

    /* JADX INFO: renamed from: j */
    public final TypeAttributes2 m405j(TypeAttributes2 other) {
        TypeAttributes typeAttributesMo390c;
        Intrinsics3.m34267g(other, "other");
        if (isEmpty() && other.isEmpty()) {
            return this;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = f335i.m4503f().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            TypeAttributes<?> typeAttributes = mo4462a().get(iIntValue);
            TypeAttributes<?> typeAttributes2 = other.mo4462a().get(iIntValue);
            if (typeAttributes == null) {
                typeAttributesMo390c = typeAttributes2 != null ? typeAttributes2.mo390c(typeAttributes) : null;
            } else {
                typeAttributesMo390c = typeAttributes.mo390c(typeAttributes2);
            }
            collections.m7228a(arrayList, typeAttributesMo390c);
        }
        return f335i.m410h(arrayList);
    }

    /* JADX INFO: renamed from: k */
    public final TypeAttributes2 m406k(TypeAttributes<?> attribute) {
        Intrinsics3.m34267g(attribute, "attribute");
        if (m404h(attribute)) {
            return this;
        }
        if (isEmpty()) {
            return new TypeAttributes2(attribute);
        }
        return f335i.m410h(_Collections.m28175I0(_Collections.m28194Z0(this), attribute));
    }

    /* JADX INFO: renamed from: l */
    public final TypeAttributes2 m407l(TypeAttributes<?> attribute) {
        Intrinsics3.m34267g(attribute, "attribute");
        if (isEmpty()) {
            return this;
        }
        ArrayMap2<TypeAttributes<?>> arrayMap2Mo4462a = mo4462a();
        ArrayList arrayList = new ArrayList();
        for (TypeAttributes<?> typeAttributes : arrayMap2Mo4462a) {
            if (!Intrinsics3.m34262b(typeAttributes, attribute)) {
                arrayList.add(typeAttributes);
            }
        }
        return arrayList.size() == mo4462a().mo4468a() ? this : f335i.m410h(arrayList);
    }

    public TypeAttributes2(List<? extends TypeAttributes<?>> list) {
        for (TypeAttributes<?> typeAttributes : list) {
            m4464d(typeAttributes.mo389b(), typeAttributes);
        }
    }

    public TypeAttributes2(TypeAttributes<?> typeAttributes) {
        this((List<? extends TypeAttributes<?>>) CollectionsJVM.m28616e(typeAttributes));
    }
}
