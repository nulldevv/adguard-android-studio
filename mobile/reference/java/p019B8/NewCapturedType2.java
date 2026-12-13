package p019B8;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p009A8.KotlinType2;
import p009A8.KotlinType5;
import p009A8.TypeProjection;
import p059F8.TypeUtils2;
import p068G7.KotlinBuiltIns;
import p098J7.ClassifierDescriptor;
import p098J7.TypeParameterDescriptor;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p334f7.Collections4;
import p334f7.Iterables2;
import p423n8.CapturedTypeConstructor2;
import p488t7.InterfaceC10177a;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: B8.j, reason: use source file name */
/* JADX INFO: compiled from: NewCapturedType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class NewCapturedType2 implements CapturedTypeConstructor2 {

    /* JADX INFO: renamed from: a */
    public final TypeProjection f570a;

    /* JADX INFO: renamed from: b */
    public InterfaceC10177a<? extends List<? extends KotlinType5>> f571b;

    /* JADX INFO: renamed from: c */
    public final NewCapturedType2 f572c;

    /* JADX INFO: renamed from: d */
    public final TypeParameterDescriptor f573d;

    /* JADX INFO: renamed from: e */
    public final Lazy5 f574e;

    /* JADX INFO: renamed from: B8.j$a */
    /* JADX INFO: compiled from: NewCapturedType.kt */
    public static final class a extends Lambda implements InterfaceC10177a<List<? extends KotlinType5>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<KotlinType5> f575e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(List<? extends KotlinType5> list) {
            super(0);
            this.f575e = list;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends KotlinType5> invoke() {
            return this.f575e;
        }
    }

    /* JADX INFO: renamed from: B8.j$b */
    /* JADX INFO: compiled from: NewCapturedType.kt */
    public static final class b extends Lambda implements InterfaceC10177a<List<? extends KotlinType5>> {
        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends KotlinType5> invoke() {
            InterfaceC10177a interfaceC10177a = NewCapturedType2.this.f571b;
            if (interfaceC10177a != null) {
                return (List) interfaceC10177a.invoke();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: B8.j$c */
    /* JADX INFO: compiled from: NewCapturedType.kt */
    public static final class c extends Lambda implements InterfaceC10177a<List<? extends KotlinType5>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<KotlinType5> f577e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(List<? extends KotlinType5> list) {
            super(0);
            this.f577e = list;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends KotlinType5> invoke() {
            return this.f577e;
        }
    }

    /* JADX INFO: renamed from: B8.j$d */
    /* JADX INFO: compiled from: NewCapturedType.kt */
    public static final class d extends Lambda implements InterfaceC10177a<List<? extends KotlinType5>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ KotlinTypeRefiner f579i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(KotlinTypeRefiner kotlinTypeRefiner) {
            super(0);
            this.f579i = kotlinTypeRefiner;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends KotlinType5> invoke() {
            List<KotlinType5> listMo288p = NewCapturedType2.this.mo288p();
            KotlinTypeRefiner kotlinTypeRefiner = this.f579i;
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(listMo288p, 10));
            Iterator<T> it = listMo288p.iterator();
            while (it.hasNext()) {
                arrayList.add(((KotlinType5) it.next()).mo329T0(kotlinTypeRefiner));
            }
            return arrayList;
        }
    }

    public NewCapturedType2(TypeProjection projection, InterfaceC10177a<? extends List<? extends KotlinType5>> interfaceC10177a, NewCapturedType2 newCapturedType2, TypeParameterDescriptor typeParameterDescriptor) {
        Intrinsics3.m34267g(projection, "projection");
        this.f570a = projection;
        this.f571b = interfaceC10177a;
        this.f572c = newCapturedType2;
        this.f573d = typeParameterDescriptor;
        this.f574e = LazyJVM.m27661a(Lazy7.PUBLICATION, new b());
    }

    @Override // p423n8.CapturedTypeConstructor2
    /* JADX INFO: renamed from: b */
    public TypeProjection mo881b() {
        return this.f570a;
    }

    @Override // p009A8.TypeConstructor
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public List<KotlinType5> mo288p() {
        List<KotlinType5> listM883e = m883e();
        return listM883e == null ? Collections4.m28624m() : listM883e;
    }

    /* JADX INFO: renamed from: e */
    public final List<KotlinType5> m883e() {
        return (List) this.f574e.getValue();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics3.m34262b(NewCapturedType2.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics3.m34265e(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedTypeConstructor");
        NewCapturedType2 newCapturedType2 = (NewCapturedType2) obj;
        NewCapturedType2 newCapturedType3 = this.f572c;
        if (newCapturedType3 == null) {
            newCapturedType3 = this;
        }
        NewCapturedType2 newCapturedType4 = newCapturedType2.f572c;
        if (newCapturedType4 != null) {
            newCapturedType2 = newCapturedType4;
        }
        return newCapturedType3 == newCapturedType2;
    }

    /* JADX INFO: renamed from: f */
    public final void m884f(List<? extends KotlinType5> supertypes) {
        Intrinsics3.m34267g(supertypes, "supertypes");
        this.f571b = new c(supertypes);
    }

    @Override // p009A8.TypeConstructor
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public NewCapturedType2 mo289q(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
        TypeProjection typeProjectionMo346q = mo881b().mo346q(kotlinTypeRefiner);
        Intrinsics3.m34266f(typeProjectionMo346q, "refine(...)");
        d dVar = this.f571b != null ? new d(kotlinTypeRefiner) : null;
        NewCapturedType2 newCapturedType2 = this.f572c;
        if (newCapturedType2 == null) {
            newCapturedType2 = this;
        }
        return new NewCapturedType2(typeProjectionMo346q, dVar, newCapturedType2, this.f573d);
    }

    @Override // p009A8.TypeConstructor
    public List<TypeParameterDescriptor> getParameters() {
        return Collections4.m28624m();
    }

    public int hashCode() {
        NewCapturedType2 newCapturedType2 = this.f572c;
        return newCapturedType2 != null ? newCapturedType2.hashCode() : super.hashCode();
    }

    @Override // p009A8.TypeConstructor
    /* JADX INFO: renamed from: o */
    public KotlinBuiltIns mo287o() {
        KotlinType2 type = mo881b().getType();
        Intrinsics3.m34266f(type, "getType(...)");
        return TypeUtils2.m3302i(type);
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
        return "CapturedType(" + mo881b() + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public /* synthetic */ NewCapturedType2(TypeProjection typeProjection, InterfaceC10177a interfaceC10177a, NewCapturedType2 newCapturedType2, TypeParameterDescriptor typeParameterDescriptor, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeProjection, (i10 & 2) != 0 ? null : interfaceC10177a, (i10 & 4) != 0 ? null : newCapturedType2, (i10 & 8) != 0 ? null : typeParameterDescriptor);
    }

    public /* synthetic */ NewCapturedType2(TypeProjection typeProjection, List list, NewCapturedType2 newCapturedType2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeProjection, list, (i10 & 4) != 0 ? null : newCapturedType2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NewCapturedType2(TypeProjection projection, List<? extends KotlinType5> supertypes, NewCapturedType2 newCapturedType2) {
        this(projection, new a(supertypes), newCapturedType2, null, 8, null);
        Intrinsics3.m34267g(projection, "projection");
        Intrinsics3.m34267g(supertypes, "supertypes");
    }
}
