package p089J7;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p016B6.InterfaceC0107a;
import p080I7.KotlinType2;
import p080I7.KotlinType5;
import p080I7.TypeProjection;
import p125N7.TypeUtils2;
import p133O6.KotlinBuiltIns;
import p160R6.ClassifierDescriptor;
import p160R6.TypeParameterDescriptor;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p386n6.Collections5;
import p386n6.Iterables2;
import p467v7.CapturedTypeConstructor2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: J7.j, reason: use source file name */
/* JADX INFO: compiled from: NewCapturedType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class NewCapturedType2 implements CapturedTypeConstructor2 {

    /* JADX INFO: renamed from: a */
    public final TypeProjection f2468a;

    /* JADX INFO: renamed from: b */
    public InterfaceC0107a<? extends List<? extends KotlinType5>> f2469b;

    /* JADX INFO: renamed from: c */
    public final NewCapturedType2 f2470c;

    /* JADX INFO: renamed from: d */
    public final TypeParameterDescriptor f2471d;

    /* JADX INFO: renamed from: e */
    public final Lazy5 f2472e;

    /* JADX INFO: renamed from: J7.j$a */
    /* JADX INFO: compiled from: NewCapturedType.kt */
    public static final class a extends Lambda implements InterfaceC0107a<List<? extends KotlinType5>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<KotlinType5> f2473e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(List<? extends KotlinType5> list) {
            super(0);
            this.f2473e = list;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends KotlinType5> invoke() {
            return this.f2473e;
        }
    }

    /* JADX INFO: renamed from: J7.j$b */
    /* JADX INFO: compiled from: NewCapturedType.kt */
    public static final class b extends Lambda implements InterfaceC0107a<List<? extends KotlinType5>> {
        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends KotlinType5> invoke() {
            InterfaceC0107a interfaceC0107a = NewCapturedType2.this.f2469b;
            if (interfaceC0107a != null) {
                return (List) interfaceC0107a.invoke();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: J7.j$c */
    /* JADX INFO: compiled from: NewCapturedType.kt */
    public static final class c extends Lambda implements InterfaceC0107a<List<? extends KotlinType5>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<KotlinType5> f2475e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(List<? extends KotlinType5> list) {
            super(0);
            this.f2475e = list;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends KotlinType5> invoke() {
            return this.f2475e;
        }
    }

    /* JADX INFO: renamed from: J7.j$d */
    /* JADX INFO: compiled from: NewCapturedType.kt */
    public static final class d extends Lambda implements InterfaceC0107a<List<? extends KotlinType5>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ KotlinTypeRefiner f2477i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(KotlinTypeRefiner kotlinTypeRefiner) {
            super(0);
            this.f2477i = kotlinTypeRefiner;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends KotlinType5> invoke() {
            List<KotlinType5> listMo2520o = NewCapturedType2.this.mo2520o();
            KotlinTypeRefiner kotlinTypeRefiner = this.f2477i;
            ArrayList arrayList = new ArrayList(Iterables2.m22336x(listMo2520o, 10));
            Iterator<T> it = listMo2520o.iterator();
            while (it.hasNext()) {
                arrayList.add(((KotlinType5) it.next()).mo2559T0(kotlinTypeRefiner));
            }
            return arrayList;
        }
    }

    public NewCapturedType2(TypeProjection projection, InterfaceC0107a<? extends List<? extends KotlinType5>> interfaceC0107a, NewCapturedType2 newCapturedType2, TypeParameterDescriptor typeParameterDescriptor) {
        Intrinsics.m19859f(projection, "projection");
        this.f2468a = projection;
        this.f2469b = interfaceC0107a;
        this.f2470c = newCapturedType2;
        this.f2471d = typeParameterDescriptor;
        this.f2472e = LazyJVM.m21606b(Lazy7.PUBLICATION, new b());
    }

    @Override // p467v7.CapturedTypeConstructor2
    /* JADX INFO: renamed from: b */
    public TypeProjection mo3067b() {
        return this.f2468a;
    }

    @Override // p080I7.TypeConstructor
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public List<KotlinType5> mo2520o() {
        List<KotlinType5> listM3069e = m3069e();
        return listM3069e == null ? Collections5.m22325m() : listM3069e;
    }

    /* JADX INFO: renamed from: e */
    public final List<KotlinType5> m3069e() {
        return (List) this.f2472e.getValue();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.m19854a(NewCapturedType2.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.m19857d(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedTypeConstructor");
        NewCapturedType2 newCapturedType2 = (NewCapturedType2) obj;
        NewCapturedType2 newCapturedType3 = this.f2470c;
        if (newCapturedType3 == null) {
            newCapturedType3 = this;
        }
        NewCapturedType2 newCapturedType4 = newCapturedType2.f2470c;
        if (newCapturedType4 != null) {
            newCapturedType2 = newCapturedType4;
        }
        return newCapturedType3 == newCapturedType2;
    }

    /* JADX INFO: renamed from: f */
    public final void m3070f(List<? extends KotlinType5> supertypes) {
        Intrinsics.m19859f(supertypes, "supertypes");
        this.f2469b = new c(supertypes);
    }

    @Override // p080I7.TypeConstructor
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public NewCapturedType2 mo2521p(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
        TypeProjection typeProjectionMo2576p = mo3067b().mo2576p(kotlinTypeRefiner);
        Intrinsics.m19858e(typeProjectionMo2576p, "refine(...)");
        d dVar = this.f2469b != null ? new d(kotlinTypeRefiner) : null;
        NewCapturedType2 newCapturedType2 = this.f2470c;
        if (newCapturedType2 == null) {
            newCapturedType2 = this;
        }
        return new NewCapturedType2(typeProjectionMo2576p, dVar, newCapturedType2, this.f2471d);
    }

    @Override // p080I7.TypeConstructor
    public List<TypeParameterDescriptor> getParameters() {
        return Collections5.m22325m();
    }

    public int hashCode() {
        NewCapturedType2 newCapturedType2 = this.f2470c;
        return newCapturedType2 != null ? newCapturedType2.hashCode() : super.hashCode();
    }

    @Override // p080I7.TypeConstructor
    /* JADX INFO: renamed from: n */
    public KotlinBuiltIns mo2519n() {
        KotlinType2 type = mo3067b().getType();
        Intrinsics.m19858e(type, "getType(...)");
        return TypeUtils2.m4673i(type);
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
        return "CapturedType(" + mo3067b() + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public /* synthetic */ NewCapturedType2(TypeProjection typeProjection, InterfaceC0107a interfaceC0107a, NewCapturedType2 newCapturedType2, TypeParameterDescriptor typeParameterDescriptor, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeProjection, (i9 & 2) != 0 ? null : interfaceC0107a, (i9 & 4) != 0 ? null : newCapturedType2, (i9 & 8) != 0 ? null : typeParameterDescriptor);
    }

    public /* synthetic */ NewCapturedType2(TypeProjection typeProjection, List list, NewCapturedType2 newCapturedType2, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeProjection, list, (i9 & 4) != 0 ? null : newCapturedType2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NewCapturedType2(TypeProjection projection, List<? extends KotlinType5> supertypes, NewCapturedType2 newCapturedType2) {
        this(projection, new a(supertypes), newCapturedType2, null, 8, null);
        Intrinsics.m19859f(projection, "projection");
        Intrinsics.m19859f(supertypes, "supertypes");
    }
}
