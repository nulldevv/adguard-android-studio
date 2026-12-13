package p080I7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import p017B7.MemberScope3;
import p017B7.TypeIntersectionScope;
import p089J7.KotlinTypeRefiner;
import p116M7.InterfaceC0999h;
import p133O6.KotlinBuiltIns;
import p160R6.ClassifierDescriptor;
import p160R6.TypeParameterDescriptor;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6._Collections;
import p416q6.Comparisons3;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I7.F, reason: use source file name */
/* JADX INFO: compiled from: IntersectionTypeConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class IntersectionTypeConstructor implements TypeConstructor, InterfaceC0999h {

    /* JADX INFO: renamed from: a */
    public KotlinType2 f2196a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashSet<KotlinType2> f2197b;

    /* JADX INFO: renamed from: c */
    public final int f2198c;

    /* JADX INFO: renamed from: I7.F$a */
    /* JADX INFO: compiled from: IntersectionTypeConstructor.kt */
    public static final class a extends Lambda implements Function1<KotlinTypeRefiner, KotlinType4> {
        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType4 invoke(KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
            return IntersectionTypeConstructor.this.mo2521p(kotlinTypeRefiner).m2514d();
        }
    }

    /* JADX INFO: renamed from: I7.F$b */
    /* JADX INFO: compiled from: Comparisons.kt */
    public static final class b<T> implements Comparator {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1 f2200e;

        public b(Function1 function1) {
            this.f2200e = function1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t9, T t10) {
            KotlinType2 kotlinType2 = (KotlinType2) t9;
            Function1 function1 = this.f2200e;
            Intrinsics.m19856c(kotlinType2);
            String string = function1.invoke(kotlinType2).toString();
            KotlinType2 kotlinType3 = (KotlinType2) t10;
            Function1 function2 = this.f2200e;
            Intrinsics.m19856c(kotlinType3);
            return Comparisons3.m23542d(string, function2.invoke(kotlinType3).toString());
        }
    }

    /* JADX INFO: renamed from: I7.F$c */
    /* JADX INFO: compiled from: IntersectionTypeConstructor.kt */
    public static final class c extends Lambda implements Function1<KotlinType2, String> {

        /* JADX INFO: renamed from: e */
        public static final c f2201e = new c();

        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(KotlinType2 it) {
            Intrinsics.m19859f(it, "it");
            return it.toString();
        }
    }

    /* JADX INFO: renamed from: I7.F$d */
    /* JADX INFO: compiled from: IntersectionTypeConstructor.kt */
    public static final class d extends Lambda implements Function1<KotlinType2, CharSequence> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<KotlinType2, Object> f2202e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Function1<? super KotlinType2, ? extends Object> function1) {
            super(1);
            this.f2202e = function1;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(KotlinType2 kotlinType2) {
            Function1<KotlinType2, Object> function1 = this.f2202e;
            Intrinsics.m19856c(kotlinType2);
            return function1.invoke(kotlinType2).toString();
        }
    }

    public IntersectionTypeConstructor(Collection<? extends KotlinType2> typesToIntersect) {
        Intrinsics.m19859f(typesToIntersect, "typesToIntersect");
        typesToIntersect.isEmpty();
        LinkedHashSet<KotlinType2> linkedHashSet = new LinkedHashSet<>(typesToIntersect);
        this.f2197b = linkedHashSet;
        this.f2198c = linkedHashSet.hashCode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public static /* synthetic */ String m2512g(IntersectionTypeConstructor intersectionTypeConstructor, Function1 function1, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            function1 = c.f2201e;
        }
        return intersectionTypeConstructor.m2516f(function1);
    }

    /* JADX INFO: renamed from: c */
    public final MemberScope3 m2513c() {
        return TypeIntersectionScope.f351d.m449a("member scope for intersection type", this.f2197b);
    }

    /* JADX INFO: renamed from: d */
    public final KotlinType4 m2514d() {
        return KotlinTypeFactory.m2536l(TypeAttributes2.f2252i.m2640i(), this, Collections5.m22325m(), false, m2513c(), new a());
    }

    /* JADX INFO: renamed from: e */
    public final KotlinType2 m2515e() {
        return this.f2196a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof IntersectionTypeConstructor) {
            return Intrinsics.m19854a(this.f2197b, ((IntersectionTypeConstructor) obj).f2197b);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final String m2516f(Function1<? super KotlinType2, ? extends Object> getProperTypeRelatedToStringify) {
        Intrinsics.m19859f(getProperTypeRelatedToStringify, "getProperTypeRelatedToStringify");
        return _Collections.m21932v0(_Collections.m21893S0(this.f2197b, new b(getProperTypeRelatedToStringify)), " & ", "{", "}", 0, null, new d(getProperTypeRelatedToStringify), 24, null);
    }

    @Override // p080I7.TypeConstructor
    public List<TypeParameterDescriptor> getParameters() {
        return Collections5.m22325m();
    }

    @Override // p080I7.TypeConstructor
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public IntersectionTypeConstructor mo2521p(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
        Collection<KotlinType2> collectionMo2520o = mo2520o();
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(collectionMo2520o, 10));
        Iterator<T> it = collectionMo2520o.iterator();
        boolean z9 = false;
        while (it.hasNext()) {
            arrayList.add(((KotlinType2) it.next()).mo2559T0(kotlinTypeRefiner));
            z9 = true;
        }
        IntersectionTypeConstructor intersectionTypeConstructorM2518i = null;
        if (z9) {
            KotlinType2 kotlinType2M2515e = m2515e();
            intersectionTypeConstructorM2518i = new IntersectionTypeConstructor(arrayList).m2518i(kotlinType2M2515e != null ? kotlinType2M2515e.mo2559T0(kotlinTypeRefiner) : null);
        }
        return intersectionTypeConstructorM2518i == null ? this : intersectionTypeConstructorM2518i;
    }

    public int hashCode() {
        return this.f2198c;
    }

    /* JADX INFO: renamed from: i */
    public final IntersectionTypeConstructor m2518i(KotlinType2 kotlinType2) {
        return new IntersectionTypeConstructor(this.f2197b, kotlinType2);
    }

    @Override // p080I7.TypeConstructor
    /* JADX INFO: renamed from: n */
    public KotlinBuiltIns mo2519n() {
        KotlinBuiltIns kotlinBuiltInsMo2519n = this.f2197b.iterator().next().mo2485J0().mo2519n();
        Intrinsics.m19858e(kotlinBuiltInsMo2519n, "getBuiltIns(...)");
        return kotlinBuiltInsMo2519n;
    }

    @Override // p080I7.TypeConstructor
    /* JADX INFO: renamed from: o */
    public Collection<KotlinType2> mo2520o() {
        return this.f2197b;
    }

    @Override // p080I7.TypeConstructor
    /* JADX INFO: renamed from: q */
    public ClassifierDescriptor mo1839w() {
        return null;
    }

    @Override // p080I7.TypeConstructor
    /* JADX INFO: renamed from: r */
    public boolean mo1838r() {
        return false;
    }

    public String toString() {
        return m2512g(this, null, 1, null);
    }

    public IntersectionTypeConstructor(Collection<? extends KotlinType2> collection, KotlinType2 kotlinType2) {
        this(collection);
        this.f2196a = kotlinType2;
    }
}
