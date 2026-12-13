package p009A8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import p019B8.KotlinTypeRefiner;
import p049E8.InterfaceC0510h;
import p068G7.KotlinBuiltIns;
import p098J7.ClassifierDescriptor;
import p098J7.TypeParameterDescriptor;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7._Collections;
import p367i7.Comparisons;
import p489t8.MemberScope3;
import p489t8.TypeIntersectionScope;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: A8.F, reason: use source file name */
/* JADX INFO: compiled from: IntersectionTypeConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class IntersectionTypeConstructor implements TypeConstructor, InterfaceC0510h {

    /* JADX INFO: renamed from: a */
    public KotlinType2 f279a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashSet<KotlinType2> f280b;

    /* JADX INFO: renamed from: c */
    public final int f281c;

    /* JADX INFO: renamed from: A8.F$a */
    /* JADX INFO: compiled from: IntersectionTypeConstructor.kt */
    public static final class a extends Lambda implements Function1<KotlinTypeRefiner, KotlinType4> {
        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType4 invoke(KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
            return IntersectionTypeConstructor.this.mo289q(kotlinTypeRefiner).m282d();
        }
    }

    /* JADX INFO: renamed from: A8.F$b */
    /* JADX INFO: compiled from: Comparisons.kt */
    public static final class b<T> implements Comparator {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1 f283e;

        public b(Function1 function1) {
            this.f283e = function1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            KotlinType2 kotlinType2 = (KotlinType2) t10;
            Function1 function1 = this.f283e;
            Intrinsics3.m34264d(kotlinType2);
            String string = function1.invoke(kotlinType2).toString();
            KotlinType2 kotlinType3 = (KotlinType2) t11;
            Function1 function2 = this.f283e;
            Intrinsics3.m34264d(kotlinType3);
            return Comparisons.m29845d(string, function2.invoke(kotlinType3).toString());
        }
    }

    /* JADX INFO: renamed from: A8.F$c */
    /* JADX INFO: compiled from: IntersectionTypeConstructor.kt */
    public static final class c extends Lambda implements Function1<KotlinType2, String> {

        /* JADX INFO: renamed from: e */
        public static final c f284e = new c();

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(KotlinType2 it) {
            Intrinsics3.m34267g(it, "it");
            return it.toString();
        }
    }

    /* JADX INFO: renamed from: A8.F$d */
    /* JADX INFO: compiled from: IntersectionTypeConstructor.kt */
    public static final class d extends Lambda implements Function1<KotlinType2, CharSequence> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<KotlinType2, Object> f285e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Function1<? super KotlinType2, ? extends Object> function1) {
            super(1);
            this.f285e = function1;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(KotlinType2 kotlinType2) {
            Function1<KotlinType2, Object> function1 = this.f285e;
            Intrinsics3.m34264d(kotlinType2);
            return function1.invoke(kotlinType2).toString();
        }
    }

    public IntersectionTypeConstructor(Collection<? extends KotlinType2> typesToIntersect) {
        Intrinsics3.m34267g(typesToIntersect, "typesToIntersect");
        typesToIntersect.isEmpty();
        LinkedHashSet<KotlinType2> linkedHashSet = new LinkedHashSet<>(typesToIntersect);
        this.f280b = linkedHashSet;
        this.f281c = linkedHashSet.hashCode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public static /* synthetic */ String m280g(IntersectionTypeConstructor intersectionTypeConstructor, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = c.f284e;
        }
        return intersectionTypeConstructor.m284f(function1);
    }

    /* JADX INFO: renamed from: c */
    public final MemberScope3 m281c() {
        return TypeIntersectionScope.f40068d.m38237a("member scope for intersection type", this.f280b);
    }

    /* JADX INFO: renamed from: d */
    public final KotlinType4 m282d() {
        return KotlinTypeFactory.m306l(TypeAttributes2.f335i.m411i(), this, Collections4.m28624m(), false, m281c(), new a());
    }

    /* JADX INFO: renamed from: e */
    public final KotlinType2 m283e() {
        return this.f279a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof IntersectionTypeConstructor) {
            return Intrinsics3.m34262b(this.f280b, ((IntersectionTypeConstructor) obj).f280b);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final String m284f(Function1<? super KotlinType2, ? extends Object> getProperTypeRelatedToStringify) {
        Intrinsics3.m34267g(getProperTypeRelatedToStringify, "getProperTypeRelatedToStringify");
        return _Collections.m28223u0(_Collections.m28185S0(this.f280b, new b(getProperTypeRelatedToStringify)), " & ", "{", "}", 0, null, new d(getProperTypeRelatedToStringify), 24, null);
    }

    @Override // p009A8.TypeConstructor
    public List<TypeParameterDescriptor> getParameters() {
        return Collections4.m28624m();
    }

    @Override // p009A8.TypeConstructor
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public IntersectionTypeConstructor mo289q(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
        Collection<KotlinType2> collectionMo288p = mo288p();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(collectionMo288p, 10));
        Iterator<T> it = collectionMo288p.iterator();
        boolean z9 = false;
        while (it.hasNext()) {
            arrayList.add(((KotlinType2) it.next()).mo329T0(kotlinTypeRefiner));
            z9 = true;
        }
        IntersectionTypeConstructor intersectionTypeConstructorM286i = null;
        if (z9) {
            KotlinType2 kotlinType2M283e = m283e();
            intersectionTypeConstructorM286i = new IntersectionTypeConstructor(arrayList).m286i(kotlinType2M283e != null ? kotlinType2M283e.mo329T0(kotlinTypeRefiner) : null);
        }
        return intersectionTypeConstructorM286i == null ? this : intersectionTypeConstructorM286i;
    }

    public int hashCode() {
        return this.f281c;
    }

    /* JADX INFO: renamed from: i */
    public final IntersectionTypeConstructor m286i(KotlinType2 kotlinType2) {
        return new IntersectionTypeConstructor(this.f280b, kotlinType2);
    }

    @Override // p009A8.TypeConstructor
    /* JADX INFO: renamed from: o */
    public KotlinBuiltIns mo287o() {
        KotlinBuiltIns kotlinBuiltInsMo287o = this.f280b.iterator().next().mo253J0().mo287o();
        Intrinsics3.m34266f(kotlinBuiltInsMo287o, "getBuiltIns(...)");
        return kotlinBuiltInsMo287o;
    }

    @Override // p009A8.TypeConstructor
    /* JADX INFO: renamed from: p */
    public Collection<KotlinType2> mo288p() {
        return this.f280b;
    }

    @Override // p009A8.TypeConstructor
    /* JADX INFO: renamed from: r */
    public ClassifierDescriptor mo290r() {
        return null;
    }

    @Override // p009A8.TypeConstructor
    /* JADX INFO: renamed from: s */
    public boolean mo291s() {
        return false;
    }

    public String toString() {
        return m280g(this, null, 1, null);
    }

    public IntersectionTypeConstructor(Collection<? extends KotlinType2> collection, KotlinType2 kotlinType2) {
        this(collection);
        this.f279a = kotlinType2;
    }
}
