package p489t8;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p098J7.ClassifierDescriptor;
import p098J7.ClassifierDescriptorWithTypeParameters;
import p098J7.DeclarationDescriptor;
import p098J7.PropertyDescriptor2;
import p098J7.SimpleFunctionDescriptor;
import p099J8.scopeUtils;
import p109K8.SmartList;
import p178R7.LookupLocation2;
import p334f7.Collections4;
import p334f7.MutableCollections;
import p334f7.Sets2;
import p334f7._Arrays;
import p368i8.Name2;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: t8.b, reason: use source file name */
/* JADX INFO: compiled from: ChainedMemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ChainedMemberScope implements MemberScope3 {

    /* JADX INFO: renamed from: d */
    public static final a f40006d = new a(null);

    /* JADX INFO: renamed from: b */
    public final String f40007b;

    /* JADX INFO: renamed from: c */
    public final MemberScope3[] f40008c;

    /* JADX INFO: renamed from: t8.b$a */
    /* JADX INFO: compiled from: ChainedMemberScope.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final MemberScope3 m38183a(String debugName, Iterable<? extends MemberScope3> scopes) {
            Intrinsics3.m34267g(debugName, "debugName");
            Intrinsics3.m34267g(scopes, "scopes");
            SmartList smartList = new SmartList();
            for (MemberScope3 memberScope3 : scopes) {
                if (memberScope3 != MemberScope3.b.f40053b) {
                    if (memberScope3 instanceof ChainedMemberScope) {
                        MutableCollections.m28641D(smartList, ((ChainedMemberScope) memberScope3).f40008c);
                    } else {
                        smartList.add(memberScope3);
                    }
                }
            }
            return m38184b(debugName, smartList);
        }

        /* JADX INFO: renamed from: b */
        public final MemberScope3 m38184b(String debugName, List<? extends MemberScope3> scopes) {
            Intrinsics3.m34267g(debugName, "debugName");
            Intrinsics3.m34267g(scopes, "scopes");
            int size = scopes.size();
            if (size != 0) {
                return size != 1 ? new ChainedMemberScope(debugName, (MemberScope3[]) scopes.toArray(new MemberScope3[0]), null) : scopes.get(0);
            }
            return MemberScope3.b.f40053b;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ ChainedMemberScope(String str, MemberScope3[] memberScope3Arr, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, memberScope3Arr);
    }

    @Override // p489t8.MemberScope3
    /* JADX INFO: renamed from: a */
    public Collection<PropertyDescriptor2> mo1452a(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        MemberScope3[] memberScope3Arr = this.f40008c;
        int length = memberScope3Arr.length;
        if (length == 0) {
            return Collections4.m28624m();
        }
        if (length == 1) {
            return memberScope3Arr[0].mo1452a(name, location);
        }
        Collection<PropertyDescriptor2> collectionM6998a = null;
        for (MemberScope3 memberScope3 : memberScope3Arr) {
            collectionM6998a = scopeUtils.m6998a(collectionM6998a, memberScope3.mo1452a(name, location));
        }
        return collectionM6998a == null ? Sets2.m28321d() : collectionM6998a;
    }

    @Override // p489t8.MemberScope3
    /* JADX INFO: renamed from: b */
    public Set<Name2> mo1453b() {
        MemberScope3[] memberScope3Arr = this.f40008c;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (MemberScope3 memberScope3 : memberScope3Arr) {
            MutableCollections.m28640C(linkedHashSet, memberScope3.mo1453b());
        }
        return linkedHashSet;
    }

    @Override // p489t8.MemberScope3
    /* JADX INFO: renamed from: c */
    public Collection<SimpleFunctionDescriptor> mo1454c(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        MemberScope3[] memberScope3Arr = this.f40008c;
        int length = memberScope3Arr.length;
        if (length == 0) {
            return Collections4.m28624m();
        }
        if (length == 1) {
            return memberScope3Arr[0].mo1454c(name, location);
        }
        Collection<SimpleFunctionDescriptor> collectionM6998a = null;
        for (MemberScope3 memberScope3 : memberScope3Arr) {
            collectionM6998a = scopeUtils.m6998a(collectionM6998a, memberScope3.mo1454c(name, location));
        }
        return collectionM6998a == null ? Sets2.m28321d() : collectionM6998a;
    }

    @Override // p489t8.MemberScope3
    /* JADX INFO: renamed from: d */
    public Set<Name2> mo1455d() {
        MemberScope3[] memberScope3Arr = this.f40008c;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (MemberScope3 memberScope3 : memberScope3Arr) {
            MutableCollections.m28640C(linkedHashSet, memberScope3.mo1455d());
        }
        return linkedHashSet;
    }

    @Override // p489t8.ResolutionScope
    /* JADX INFO: renamed from: e */
    public ClassifierDescriptor mo1456e(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        ClassifierDescriptor classifierDescriptor = null;
        for (MemberScope3 memberScope3 : this.f40008c) {
            ClassifierDescriptor classifierDescriptorMo1456e = memberScope3.mo1456e(name, location);
            if (classifierDescriptorMo1456e != null) {
                if (!(classifierDescriptorMo1456e instanceof ClassifierDescriptorWithTypeParameters) || !((ClassifierDescriptorWithTypeParameters) classifierDescriptorMo1456e).mo1436J()) {
                    return classifierDescriptorMo1456e;
                }
                if (classifierDescriptor == null) {
                    classifierDescriptor = classifierDescriptorMo1456e;
                }
            }
        }
        return classifierDescriptor;
    }

    @Override // p489t8.MemberScope3
    /* JADX INFO: renamed from: f */
    public Set<Name2> mo1457f() {
        return MemberScope4.m38220a(_Arrays.m28516x(this.f40008c));
    }

    @Override // p489t8.ResolutionScope
    /* JADX INFO: renamed from: g */
    public Collection<DeclarationDescriptor> mo1458g(MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics3.m34267g(kindFilter, "kindFilter");
        Intrinsics3.m34267g(nameFilter, "nameFilter");
        MemberScope3[] memberScope3Arr = this.f40008c;
        int length = memberScope3Arr.length;
        if (length == 0) {
            return Collections4.m28624m();
        }
        if (length == 1) {
            return memberScope3Arr[0].mo1458g(kindFilter, nameFilter);
        }
        Collection<DeclarationDescriptor> collectionM6998a = null;
        for (MemberScope3 memberScope3 : memberScope3Arr) {
            collectionM6998a = scopeUtils.m6998a(collectionM6998a, memberScope3.mo1458g(kindFilter, nameFilter));
        }
        return collectionM6998a == null ? Sets2.m28321d() : collectionM6998a;
    }

    public String toString() {
        return this.f40007b;
    }

    public ChainedMemberScope(String str, MemberScope3[] memberScope3Arr) {
        this.f40007b = str;
        this.f40008c = memberScope3Arr;
    }
}
