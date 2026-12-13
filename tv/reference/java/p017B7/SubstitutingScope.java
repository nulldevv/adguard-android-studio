package p017B7;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import p016B6.InterfaceC0107a;
import p080I7.TypeSubstitution3;
import p080I7.TypeSubstitutor;
import p160R6.ClassifierDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.PropertyDescriptor2;
import p160R6.SimpleFunctionDescriptor;
import p160R6.Substitutable;
import p170S7.collections;
import p232Z6.LookupLocation2;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p417q7.Name2;
import p467v7.CapturedTypeConstructor4;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: B7.m, reason: use source file name */
/* JADX INFO: compiled from: SubstitutingScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class SubstitutingScope implements MemberScope3 {

    /* JADX INFO: renamed from: b */
    public final MemberScope3 f344b;

    /* JADX INFO: renamed from: c */
    public final Lazy5 f345c;

    /* JADX INFO: renamed from: d */
    public final TypeSubstitutor f346d;

    /* JADX INFO: renamed from: e */
    public Map<DeclarationDescriptor, DeclarationDescriptor> f347e;

    /* JADX INFO: renamed from: f */
    public final Lazy5 f348f;

    /* JADX INFO: renamed from: B7.m$a */
    /* JADX INFO: compiled from: SubstitutingScope.kt */
    public static final class a extends Lambda implements InterfaceC0107a<Collection<? extends DeclarationDescriptor>> {
        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Collection<DeclarationDescriptor> invoke() {
            SubstitutingScope substitutingScope = SubstitutingScope.this;
            return substitutingScope.m445l(ResolutionScope.a.m433a(substitutingScope.f344b, null, null, 3, null));
        }
    }

    /* JADX INFO: renamed from: B7.m$b */
    /* JADX INFO: compiled from: SubstitutingScope.kt */
    public static final class b extends Lambda implements InterfaceC0107a<TypeSubstitutor> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ TypeSubstitutor f350e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(TypeSubstitutor typeSubstitutor) {
            super(0);
            this.f350e = typeSubstitutor;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TypeSubstitutor invoke() {
            return this.f350e.m2772j().m2744c();
        }
    }

    public SubstitutingScope(MemberScope3 workerScope, TypeSubstitutor givenSubstitutor) {
        Intrinsics.m19859f(workerScope, "workerScope");
        Intrinsics.m19859f(givenSubstitutor, "givenSubstitutor");
        this.f344b = workerScope;
        this.f345c = LazyJVM.m21605a(new b(givenSubstitutor));
        TypeSubstitution3 typeSubstitution3M2772j = givenSubstitutor.m2772j();
        Intrinsics.m19858e(typeSubstitution3M2772j, "getSubstitution(...)");
        this.f346d = CapturedTypeConstructor4.m25480f(typeSubstitution3M2772j, false, 1, null).m2744c();
        this.f348f = LazyJVM.m21605a(new a());
    }

    @Override // p017B7.MemberScope3
    /* JADX INFO: renamed from: a */
    public Collection<? extends SimpleFunctionDescriptor> mo382a(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        return m445l(this.f344b.mo382a(name, location));
    }

    @Override // p017B7.MemberScope3
    /* JADX INFO: renamed from: b */
    public Set<Name2> mo383b() {
        return this.f344b.mo383b();
    }

    @Override // p017B7.MemberScope3
    /* JADX INFO: renamed from: c */
    public Collection<? extends PropertyDescriptor2> mo384c(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        return m445l(this.f344b.mo384c(name, location));
    }

    @Override // p017B7.MemberScope3
    /* JADX INFO: renamed from: d */
    public Set<Name2> mo385d() {
        return this.f344b.mo385d();
    }

    @Override // p017B7.ResolutionScope
    /* JADX INFO: renamed from: e */
    public ClassifierDescriptor mo386e(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        ClassifierDescriptor classifierDescriptorMo386e = this.f344b.mo386e(name, location);
        if (classifierDescriptorMo386e != null) {
            return (ClassifierDescriptor) m444k(classifierDescriptorMo386e);
        }
        return null;
    }

    @Override // p017B7.MemberScope3
    /* JADX INFO: renamed from: f */
    public Set<Name2> mo387f() {
        return this.f344b.mo387f();
    }

    @Override // p017B7.ResolutionScope
    /* JADX INFO: renamed from: g */
    public Collection<DeclarationDescriptor> mo388g(MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics.m19859f(kindFilter, "kindFilter");
        Intrinsics.m19859f(nameFilter, "nameFilter");
        return m443j();
    }

    /* JADX INFO: renamed from: j */
    public final Collection<DeclarationDescriptor> m443j() {
        return (Collection) this.f348f.getValue();
    }

    /* JADX INFO: renamed from: k */
    public final <D extends DeclarationDescriptor> D m444k(D d9) {
        if (this.f346d.m2773k()) {
            return d9;
        }
        if (this.f347e == null) {
            this.f347e = new HashMap();
        }
        Map<DeclarationDescriptor, DeclarationDescriptor> map = this.f347e;
        Intrinsics.m19856c(map);
        DeclarationDescriptor declarationDescriptorMo1933c = map.get(d9);
        if (declarationDescriptorMo1933c == null) {
            if (!(d9 instanceof Substitutable)) {
                throw new IllegalStateException(("Unknown descriptor in scope: " + d9).toString());
            }
            declarationDescriptorMo1933c = ((Substitutable) d9).mo1933c(this.f346d);
            if (declarationDescriptorMo1933c == null) {
                throw new AssertionError("We expect that no conflict should happen while substitution is guaranteed to generate invariant projection, but " + d9 + " substitution fails");
            }
            map.put(d9, declarationDescriptorMo1933c);
        }
        D d10 = (D) declarationDescriptorMo1933c;
        Intrinsics.m19857d(d10, "null cannot be cast to non-null type D of org.jetbrains.kotlin.resolve.scopes.SubstitutingScope.substitute");
        return d10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l */
    public final <D extends DeclarationDescriptor> Collection<D> m445l(Collection<? extends D> collection) {
        if (this.f346d.m2773k() || collection.isEmpty()) {
            return collection;
        }
        LinkedHashSet linkedHashSetM6160g = collections.m6160g(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            linkedHashSetM6160g.add(m444k((DeclarationDescriptor) it.next()));
        }
        return linkedHashSetM6160g;
    }
}
