package p489t8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p009A8.KotlinType2;
import p098J7.CallableDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.PropertyDescriptor2;
import p098J7.SimpleFunctionDescriptor;
import p099J8.scopeUtils;
import p109K8.SmartList;
import p178R7.LookupLocation2;
import p323e7.Tuples;
import p334f7.Iterables2;
import p334f7._Collections;
import p368i8.Name2;
import p412m8.overridingUtils;
import p477s7.JvmPlatformAnnotations;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: t8.n, reason: use source file name */
/* JADX INFO: compiled from: TypeIntersectionScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeIntersectionScope extends AbstractScopeAdapter {

    /* JADX INFO: renamed from: d */
    public static final a f40068d = new a(null);

    /* JADX INFO: renamed from: b */
    public final String f40069b;

    /* JADX INFO: renamed from: c */
    public final MemberScope3 f40070c;

    /* JADX INFO: renamed from: t8.n$a */
    /* JADX INFO: compiled from: TypeIntersectionScope.kt */
    public static final class a {
        public a() {
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: a */
        public final MemberScope3 m38237a(String message, Collection<? extends KotlinType2> types) {
            Intrinsics3.m34267g(message, "message");
            Intrinsics3.m34267g(types, "types");
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(types, 10));
            Iterator<T> it = types.iterator();
            while (it.hasNext()) {
                arrayList.add(((KotlinType2) it.next()).mo259p());
            }
            SmartList<MemberScope3> smartListM6999b = scopeUtils.m6999b(arrayList);
            MemberScope3 memberScope3M38184b = ChainedMemberScope.f40006d.m38184b(message, smartListM6999b);
            return smartListM6999b.size() <= 1 ? memberScope3M38184b : new TypeIntersectionScope(message, memberScope3M38184b, null);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: t8.n$b */
    /* JADX INFO: compiled from: TypeIntersectionScope.kt */
    public static final class b extends Lambda implements Function1<CallableDescriptor, CallableDescriptor> {

        /* JADX INFO: renamed from: e */
        public static final b f40071e = new b();

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CallableDescriptor invoke(CallableDescriptor selectMostSpecificInEachOverridableGroup) {
            Intrinsics3.m34267g(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
            return selectMostSpecificInEachOverridableGroup;
        }
    }

    /* JADX INFO: renamed from: t8.n$c */
    /* JADX INFO: compiled from: TypeIntersectionScope.kt */
    public static final class c extends Lambda implements Function1<SimpleFunctionDescriptor, CallableDescriptor> {

        /* JADX INFO: renamed from: e */
        public static final c f40072e = new c();

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CallableDescriptor invoke(SimpleFunctionDescriptor selectMostSpecificInEachOverridableGroup) {
            Intrinsics3.m34267g(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
            return selectMostSpecificInEachOverridableGroup;
        }
    }

    /* JADX INFO: renamed from: t8.n$d */
    /* JADX INFO: compiled from: TypeIntersectionScope.kt */
    public static final class d extends Lambda implements Function1<PropertyDescriptor2, CallableDescriptor> {

        /* JADX INFO: renamed from: e */
        public static final d f40073e = new d();

        public d() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CallableDescriptor invoke(PropertyDescriptor2 selectMostSpecificInEachOverridableGroup) {
            Intrinsics3.m34267g(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
            return selectMostSpecificInEachOverridableGroup;
        }
    }

    public /* synthetic */ TypeIntersectionScope(String str, MemberScope3 memberScope3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, memberScope3);
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: j */
    public static final MemberScope3 m38236j(String str, Collection<? extends KotlinType2> collection) {
        return f40068d.m38237a(str, collection);
    }

    @Override // p489t8.AbstractScopeAdapter, p489t8.MemberScope3
    /* JADX INFO: renamed from: a */
    public Collection<PropertyDescriptor2> mo1452a(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        return overridingUtils.m35274a(super.mo1452a(name, location), d.f40073e);
    }

    @Override // p489t8.AbstractScopeAdapter, p489t8.MemberScope3
    /* JADX INFO: renamed from: c */
    public Collection<SimpleFunctionDescriptor> mo1454c(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        return overridingUtils.m35274a(super.mo1454c(name, location), c.f40072e);
    }

    @Override // p489t8.AbstractScopeAdapter, p489t8.ResolutionScope
    /* JADX INFO: renamed from: g */
    public Collection<DeclarationDescriptor> mo1458g(MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics3.m34267g(kindFilter, "kindFilter");
        Intrinsics3.m34267g(nameFilter, "nameFilter");
        Collection<DeclarationDescriptor> collectionMo1458g = super.mo1458g(kindFilter, nameFilter);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : collectionMo1458g) {
            if (((DeclarationDescriptor) obj) instanceof CallableDescriptor) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        Tuples tuples = new Tuples(arrayList, arrayList2);
        List list = (List) tuples.m27664a();
        List list2 = (List) tuples.m27665b();
        Intrinsics3.m34265e(list, "null cannot be cast to non-null type kotlin.collections.Collection<org.jetbrains.kotlin.descriptors.CallableDescriptor>");
        return _Collections.m28174H0(overridingUtils.m35274a(list, b.f40071e), list2);
    }

    @Override // p489t8.AbstractScopeAdapter
    /* JADX INFO: renamed from: i */
    public MemberScope3 mo38181i() {
        return this.f40070c;
    }

    public TypeIntersectionScope(String str, MemberScope3 memberScope3) {
        this.f40069b = str;
        this.f40070c = memberScope3;
    }
}
