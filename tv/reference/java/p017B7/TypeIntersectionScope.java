package p017B7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p007A6.JvmPlatformAnnotations;
import p080I7.KotlinType2;
import p160R6.CallableDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.PropertyDescriptor2;
import p160R6.SimpleFunctionDescriptor;
import p161R7.scopeUtils;
import p170S7.SmartList;
import p232Z6.LookupLocation2;
import p376m6.Tuples;
import p386n6.Iterables2;
import p386n6._Collections;
import p417q7.Name2;
import p457u7.overridingUtils;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: B7.n, reason: use source file name */
/* JADX INFO: compiled from: TypeIntersectionScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeIntersectionScope extends AbstractScopeAdapter {

    /* JADX INFO: renamed from: d */
    public static final a f351d = new a(null);

    /* JADX INFO: renamed from: b */
    public final String f352b;

    /* JADX INFO: renamed from: c */
    public final MemberScope3 f353c;

    /* JADX INFO: renamed from: B7.n$a */
    /* JADX INFO: compiled from: TypeIntersectionScope.kt */
    public static final class a {
        public a() {
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: a */
        public final MemberScope3 m449a(String message, Collection<? extends KotlinType2> types) {
            Intrinsics.m19859f(message, "message");
            Intrinsics.m19859f(types, "types");
            ArrayList arrayList = new ArrayList(Iterables2.m22336x(types, 10));
            Iterator<T> it = types.iterator();
            while (it.hasNext()) {
                arrayList.add(((KotlinType2) it.next()).mo2491o());
            }
            SmartList<MemberScope3> smartListM5878b = scopeUtils.m5878b(arrayList);
            MemberScope3 memberScope3M393b = ChainedMemberScope.f289d.m393b(message, smartListM5878b);
            return smartListM5878b.size() <= 1 ? memberScope3M393b : new TypeIntersectionScope(message, memberScope3M393b, null);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: B7.n$b */
    /* JADX INFO: compiled from: TypeIntersectionScope.kt */
    public static final class b extends Lambda implements Function1<CallableDescriptor, CallableDescriptor> {

        /* JADX INFO: renamed from: e */
        public static final b f354e = new b();

        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CallableDescriptor invoke(CallableDescriptor selectMostSpecificInEachOverridableGroup) {
            Intrinsics.m19859f(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
            return selectMostSpecificInEachOverridableGroup;
        }
    }

    /* JADX INFO: renamed from: B7.n$c */
    /* JADX INFO: compiled from: TypeIntersectionScope.kt */
    public static final class c extends Lambda implements Function1<SimpleFunctionDescriptor, CallableDescriptor> {

        /* JADX INFO: renamed from: e */
        public static final c f355e = new c();

        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CallableDescriptor invoke(SimpleFunctionDescriptor selectMostSpecificInEachOverridableGroup) {
            Intrinsics.m19859f(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
            return selectMostSpecificInEachOverridableGroup;
        }
    }

    /* JADX INFO: renamed from: B7.n$d */
    /* JADX INFO: compiled from: TypeIntersectionScope.kt */
    public static final class d extends Lambda implements Function1<PropertyDescriptor2, CallableDescriptor> {

        /* JADX INFO: renamed from: e */
        public static final d f356e = new d();

        public d() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CallableDescriptor invoke(PropertyDescriptor2 selectMostSpecificInEachOverridableGroup) {
            Intrinsics.m19859f(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
            return selectMostSpecificInEachOverridableGroup;
        }
    }

    public /* synthetic */ TypeIntersectionScope(String str, MemberScope3 memberScope3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, memberScope3);
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: j */
    public static final MemberScope3 m448j(String str, Collection<? extends KotlinType2> collection) {
        return f351d.m449a(str, collection);
    }

    @Override // p017B7.AbstractScopeAdapter, p017B7.MemberScope3
    /* JADX INFO: renamed from: a */
    public Collection<SimpleFunctionDescriptor> mo382a(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        return overridingUtils.m25401a(super.mo382a(name, location), c.f355e);
    }

    @Override // p017B7.AbstractScopeAdapter, p017B7.MemberScope3
    /* JADX INFO: renamed from: c */
    public Collection<PropertyDescriptor2> mo384c(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        return overridingUtils.m25401a(super.mo384c(name, location), d.f356e);
    }

    @Override // p017B7.AbstractScopeAdapter, p017B7.ResolutionScope
    /* JADX INFO: renamed from: g */
    public Collection<DeclarationDescriptor> mo388g(MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics.m19859f(kindFilter, "kindFilter");
        Intrinsics.m19859f(nameFilter, "nameFilter");
        Collection<DeclarationDescriptor> collectionMo388g = super.mo388g(kindFilter, nameFilter);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : collectionMo388g) {
            if (((DeclarationDescriptor) obj) instanceof CallableDescriptor) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        Tuples tuples = new Tuples(arrayList, arrayList2);
        List list = (List) tuples.m21608a();
        List list2 = (List) tuples.m21609b();
        Intrinsics.m19857d(list, "null cannot be cast to non-null type kotlin.collections.Collection<org.jetbrains.kotlin.descriptors.CallableDescriptor>");
        return _Collections.m21882H0(overridingUtils.m25401a(list, b.f354e), list2);
    }

    @Override // p017B7.AbstractScopeAdapter
    /* JADX INFO: renamed from: i */
    public MemberScope3 mo390i() {
        return this.f353c;
    }

    public TypeIntersectionScope(String str, MemberScope3 memberScope3) {
        this.f352b = str;
        this.f353c = memberScope3;
    }
}
