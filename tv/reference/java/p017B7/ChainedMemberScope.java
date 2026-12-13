package p017B7;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p160R6.ClassifierDescriptor;
import p160R6.ClassifierDescriptorWithTypeParameters;
import p160R6.DeclarationDescriptor;
import p160R6.PropertyDescriptor2;
import p160R6.SimpleFunctionDescriptor;
import p161R7.scopeUtils;
import p170S7.SmartList;
import p232Z6.LookupLocation2;
import p386n6.Collections5;
import p386n6.MutableCollections;
import p386n6.Sets2;
import p386n6._Arrays;
import p417q7.Name2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: B7.b, reason: use source file name */
/* JADX INFO: compiled from: ChainedMemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ChainedMemberScope implements MemberScope3 {

    /* JADX INFO: renamed from: d */
    public static final a f289d = new a(null);

    /* JADX INFO: renamed from: b */
    public final String f290b;

    /* JADX INFO: renamed from: c */
    public final MemberScope3[] f291c;

    /* JADX INFO: renamed from: B7.b$a */
    /* JADX INFO: compiled from: ChainedMemberScope.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final MemberScope3 m392a(String debugName, Iterable<? extends MemberScope3> scopes) {
            Intrinsics.m19859f(debugName, "debugName");
            Intrinsics.m19859f(scopes, "scopes");
            SmartList smartList = new SmartList();
            for (MemberScope3 memberScope3 : scopes) {
                if (memberScope3 != MemberScope3.b.f336b) {
                    if (memberScope3 instanceof ChainedMemberScope) {
                        MutableCollections.m22342D(smartList, ((ChainedMemberScope) memberScope3).f291c);
                    } else {
                        smartList.add(memberScope3);
                    }
                }
            }
            return m393b(debugName, smartList);
        }

        /* JADX INFO: renamed from: b */
        public final MemberScope3 m393b(String debugName, List<? extends MemberScope3> scopes) {
            Intrinsics.m19859f(debugName, "debugName");
            Intrinsics.m19859f(scopes, "scopes");
            int size = scopes.size();
            if (size != 0) {
                return size != 1 ? new ChainedMemberScope(debugName, (MemberScope3[]) scopes.toArray(new MemberScope3[0]), null) : scopes.get(0);
            }
            return MemberScope3.b.f336b;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ ChainedMemberScope(String str, MemberScope3[] memberScope3Arr, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, memberScope3Arr);
    }

    @Override // p017B7.MemberScope3
    /* JADX INFO: renamed from: a */
    public Collection<SimpleFunctionDescriptor> mo382a(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        MemberScope3[] memberScope3Arr = this.f291c;
        int length = memberScope3Arr.length;
        if (length == 0) {
            return Collections5.m22325m();
        }
        if (length == 1) {
            return memberScope3Arr[0].mo382a(name, location);
        }
        Collection<SimpleFunctionDescriptor> collectionM5877a = null;
        for (MemberScope3 memberScope3 : memberScope3Arr) {
            collectionM5877a = scopeUtils.m5877a(collectionM5877a, memberScope3.mo382a(name, location));
        }
        return collectionM5877a == null ? Sets2.m22029d() : collectionM5877a;
    }

    @Override // p017B7.MemberScope3
    /* JADX INFO: renamed from: b */
    public Set<Name2> mo383b() {
        MemberScope3[] memberScope3Arr = this.f291c;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (MemberScope3 memberScope3 : memberScope3Arr) {
            MutableCollections.m22341C(linkedHashSet, memberScope3.mo383b());
        }
        return linkedHashSet;
    }

    @Override // p017B7.MemberScope3
    /* JADX INFO: renamed from: c */
    public Collection<PropertyDescriptor2> mo384c(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        MemberScope3[] memberScope3Arr = this.f291c;
        int length = memberScope3Arr.length;
        if (length == 0) {
            return Collections5.m22325m();
        }
        if (length == 1) {
            return memberScope3Arr[0].mo384c(name, location);
        }
        Collection<PropertyDescriptor2> collectionM5877a = null;
        for (MemberScope3 memberScope3 : memberScope3Arr) {
            collectionM5877a = scopeUtils.m5877a(collectionM5877a, memberScope3.mo384c(name, location));
        }
        return collectionM5877a == null ? Sets2.m22029d() : collectionM5877a;
    }

    @Override // p017B7.MemberScope3
    /* JADX INFO: renamed from: d */
    public Set<Name2> mo385d() {
        MemberScope3[] memberScope3Arr = this.f291c;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (MemberScope3 memberScope3 : memberScope3Arr) {
            MutableCollections.m22341C(linkedHashSet, memberScope3.mo385d());
        }
        return linkedHashSet;
    }

    @Override // p017B7.ResolutionScope
    /* JADX INFO: renamed from: e */
    public ClassifierDescriptor mo386e(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        ClassifierDescriptor classifierDescriptor = null;
        for (MemberScope3 memberScope3 : this.f291c) {
            ClassifierDescriptor classifierDescriptorMo386e = memberScope3.mo386e(name, location);
            if (classifierDescriptorMo386e != null) {
                if (!(classifierDescriptorMo386e instanceof ClassifierDescriptorWithTypeParameters) || !((ClassifierDescriptorWithTypeParameters) classifierDescriptorMo386e).mo1790I()) {
                    return classifierDescriptorMo386e;
                }
                if (classifierDescriptor == null) {
                    classifierDescriptor = classifierDescriptorMo386e;
                }
            }
        }
        return classifierDescriptor;
    }

    @Override // p017B7.MemberScope3
    /* JADX INFO: renamed from: f */
    public Set<Name2> mo387f() {
        return MemberScope4.m432a(_Arrays.m22217x(this.f291c));
    }

    @Override // p017B7.ResolutionScope
    /* JADX INFO: renamed from: g */
    public Collection<DeclarationDescriptor> mo388g(MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics.m19859f(kindFilter, "kindFilter");
        Intrinsics.m19859f(nameFilter, "nameFilter");
        MemberScope3[] memberScope3Arr = this.f291c;
        int length = memberScope3Arr.length;
        if (length == 0) {
            return Collections5.m22325m();
        }
        if (length == 1) {
            return memberScope3Arr[0].mo388g(kindFilter, nameFilter);
        }
        Collection<DeclarationDescriptor> collectionM5877a = null;
        for (MemberScope3 memberScope3 : memberScope3Arr) {
            collectionM5877a = scopeUtils.m5877a(collectionM5877a, memberScope3.mo388g(kindFilter, nameFilter));
        }
        return collectionM5877a == null ? Sets2.m22029d() : collectionM5877a;
    }

    public String toString() {
        return this.f290b;
    }

    public ChainedMemberScope(String str, MemberScope3[] memberScope3Arr) {
        this.f290b = str;
        this.f291c = memberScope3Arr;
    }
}
