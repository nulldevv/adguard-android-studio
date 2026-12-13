package p489t8;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import p009A8.TypeSubstitution3;
import p009A8.TypeSubstitutor;
import p098J7.ClassifierDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.PropertyDescriptor2;
import p098J7.SimpleFunctionDescriptor;
import p098J7.Substitutable;
import p109K8.collections;
import p178R7.LookupLocation2;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p368i8.Name2;
import p423n8.CapturedTypeConstructor4;
import p488t7.InterfaceC10177a;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: t8.m, reason: use source file name */
/* JADX INFO: compiled from: SubstitutingScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class SubstitutingScope implements MemberScope3 {

    /* JADX INFO: renamed from: b */
    public final MemberScope3 f40061b;

    /* JADX INFO: renamed from: c */
    public final Lazy5 f40062c;

    /* JADX INFO: renamed from: d */
    public final TypeSubstitutor f40063d;

    /* JADX INFO: renamed from: e */
    public Map<DeclarationDescriptor, DeclarationDescriptor> f40064e;

    /* JADX INFO: renamed from: f */
    public final Lazy5 f40065f;

    /* JADX INFO: renamed from: t8.m$a */
    /* JADX INFO: compiled from: SubstitutingScope.kt */
    public static final class a extends Lambda implements InterfaceC10177a<Collection<? extends DeclarationDescriptor>> {
        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Collection<DeclarationDescriptor> invoke() {
            SubstitutingScope substitutingScope = SubstitutingScope.this;
            return substitutingScope.m38233l(ResolutionScope.a.m38221a(substitutingScope.f40061b, null, null, 3, null));
        }
    }

    /* JADX INFO: renamed from: t8.m$b */
    /* JADX INFO: compiled from: SubstitutingScope.kt */
    public static final class b extends Lambda implements InterfaceC10177a<TypeSubstitutor> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ TypeSubstitutor f40067e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(TypeSubstitutor typeSubstitutor) {
            super(0);
            this.f40067e = typeSubstitutor;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TypeSubstitutor invoke() {
            return this.f40067e.m545j().m517c();
        }
    }

    public SubstitutingScope(MemberScope3 workerScope, TypeSubstitutor givenSubstitutor) {
        Intrinsics3.m34267g(workerScope, "workerScope");
        Intrinsics3.m34267g(givenSubstitutor, "givenSubstitutor");
        this.f40061b = workerScope;
        this.f40062c = LazyJVM.m27662b(new b(givenSubstitutor));
        TypeSubstitution3 typeSubstitution3M545j = givenSubstitutor.m545j();
        Intrinsics3.m34266f(typeSubstitution3M545j, "getSubstitution(...)");
        this.f40063d = CapturedTypeConstructor4.m35455f(typeSubstitution3M545j, false, 1, null).m517c();
        this.f40065f = LazyJVM.m27662b(new a());
    }

    @Override // p489t8.MemberScope3
    /* JADX INFO: renamed from: a */
    public Collection<? extends PropertyDescriptor2> mo1452a(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        return m38233l(this.f40061b.mo1452a(name, location));
    }

    @Override // p489t8.MemberScope3
    /* JADX INFO: renamed from: b */
    public Set<Name2> mo1453b() {
        return this.f40061b.mo1453b();
    }

    @Override // p489t8.MemberScope3
    /* JADX INFO: renamed from: c */
    public Collection<? extends SimpleFunctionDescriptor> mo1454c(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        return m38233l(this.f40061b.mo1454c(name, location));
    }

    @Override // p489t8.MemberScope3
    /* JADX INFO: renamed from: d */
    public Set<Name2> mo1455d() {
        return this.f40061b.mo1455d();
    }

    @Override // p489t8.ResolutionScope
    /* JADX INFO: renamed from: e */
    public ClassifierDescriptor mo1456e(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        ClassifierDescriptor classifierDescriptorMo1456e = this.f40061b.mo1456e(name, location);
        if (classifierDescriptorMo1456e != null) {
            return (ClassifierDescriptor) m38232k(classifierDescriptorMo1456e);
        }
        return null;
    }

    @Override // p489t8.MemberScope3
    /* JADX INFO: renamed from: f */
    public Set<Name2> mo1457f() {
        return this.f40061b.mo1457f();
    }

    @Override // p489t8.ResolutionScope
    /* JADX INFO: renamed from: g */
    public Collection<DeclarationDescriptor> mo1458g(MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics3.m34267g(kindFilter, "kindFilter");
        Intrinsics3.m34267g(nameFilter, "nameFilter");
        return m38231j();
    }

    /* JADX INFO: renamed from: j */
    public final Collection<DeclarationDescriptor> m38231j() {
        return (Collection) this.f40065f.getValue();
    }

    /* JADX INFO: renamed from: k */
    public final <D extends DeclarationDescriptor> D m38232k(D d10) {
        if (this.f40063d.m546k()) {
            return d10;
        }
        if (this.f40064e == null) {
            this.f40064e = new HashMap();
        }
        Map<DeclarationDescriptor, DeclarationDescriptor> map = this.f40064e;
        Intrinsics3.m34264d(map);
        DeclarationDescriptor declarationDescriptorMo1395c = map.get(d10);
        if (declarationDescriptorMo1395c == null) {
            if (!(d10 instanceof Substitutable)) {
                throw new IllegalStateException(("Unknown descriptor in scope: " + d10).toString());
            }
            declarationDescriptorMo1395c = ((Substitutable) d10).mo1395c(this.f40063d);
            if (declarationDescriptorMo1395c == null) {
                throw new AssertionError("We expect that no conflict should happen while substitution is guaranteed to generate invariant projection, but " + d10 + " substitution fails");
            }
            map.put(d10, declarationDescriptorMo1395c);
        }
        D d11 = (D) declarationDescriptorMo1395c;
        Intrinsics3.m34265e(d11, "null cannot be cast to non-null type D of org.jetbrains.kotlin.resolve.scopes.SubstitutingScope.substitute");
        return d11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l */
    public final <D extends DeclarationDescriptor> Collection<D> m38233l(Collection<? extends D> collection) {
        if (this.f40063d.m546k() || collection.isEmpty()) {
            return collection;
        }
        LinkedHashSet linkedHashSetM7234g = collections.m7234g(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            linkedHashSetM7234g.add(m38232k((DeclarationDescriptor) it.next()));
        }
        return linkedHashSetM7234g;
    }
}
