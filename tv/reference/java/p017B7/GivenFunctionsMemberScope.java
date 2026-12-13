package p017B7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p016B6.InterfaceC0107a;
import p071H7.StorageManager;
import p071H7.storage5;
import p071H7.storage7;
import p079I6.KProperty4;
import p080I7.KotlinType2;
import p160R6.CallableMemberDescriptor;
import p160R6.ClassDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.FunctionDescriptor;
import p160R6.PropertyDescriptor2;
import p160R6.SimpleFunctionDescriptor;
import p170S7.SmartList;
import p170S7.collections;
import p232Z6.LookupLocation2;
import p386n6.Collections5;
import p386n6.MutableCollections;
import p386n6._Collections;
import p417q7.Name2;
import p457u7.OverridingStrategy;
import p457u7.OverridingUtil;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.PropertyReference1Impl;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: B7.e, reason: use source file name */
/* JADX INFO: compiled from: GivenFunctionsMemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class GivenFunctionsMemberScope extends MemberScopeImpl {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ KProperty4<Object>[] f323d = {Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(GivenFunctionsMemberScope.class), "allDescriptors", "getAllDescriptors()Ljava/util/List;"))};

    /* JADX INFO: renamed from: b */
    public final ClassDescriptor f324b;

    /* JADX INFO: renamed from: c */
    public final storage5 f325c;

    /* JADX INFO: renamed from: B7.e$a */
    /* JADX INFO: compiled from: GivenFunctionsMemberScope.kt */
    public static final class a extends Lambda implements InterfaceC0107a<List<? extends DeclarationDescriptor>> {
        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends DeclarationDescriptor> invoke() {
            List<FunctionDescriptor> listMo422i = GivenFunctionsMemberScope.this.mo422i();
            return _Collections.m21882H0(listMo422i, GivenFunctionsMemberScope.this.m423j(listMo422i));
        }
    }

    /* JADX INFO: renamed from: B7.e$b */
    /* JADX INFO: compiled from: GivenFunctionsMemberScope.kt */
    public static final class b extends OverridingStrategy {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ArrayList<DeclarationDescriptor> f327a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ GivenFunctionsMemberScope f328b;

        public b(ArrayList<DeclarationDescriptor> arrayList, GivenFunctionsMemberScope givenFunctionsMemberScope) {
            this.f327a = arrayList;
            this.f328b = givenFunctionsMemberScope;
        }

        @Override // p457u7.OverridingStrategy2
        /* JADX INFO: renamed from: a */
        public void mo426a(CallableMemberDescriptor fakeOverride) {
            Intrinsics.m19859f(fakeOverride, "fakeOverride");
            OverridingUtil.m25355K(fakeOverride, null);
            this.f327a.add(fakeOverride);
        }

        @Override // p457u7.OverridingStrategy
        /* JADX INFO: renamed from: e */
        public void mo427e(CallableMemberDescriptor fromSuper, CallableMemberDescriptor fromCurrent) {
            Intrinsics.m19859f(fromSuper, "fromSuper");
            Intrinsics.m19859f(fromCurrent, "fromCurrent");
            throw new IllegalStateException(("Conflict in scope of " + this.f328b.m425l() + ": " + fromSuper + " vs " + fromCurrent).toString());
        }
    }

    public GivenFunctionsMemberScope(StorageManager storageManager, ClassDescriptor containingClass) {
        Intrinsics.m19859f(storageManager, "storageManager");
        Intrinsics.m19859f(containingClass, "containingClass");
        this.f324b = containingClass;
        this.f325c = storageManager.mo2302a(new a());
    }

    @Override // p017B7.MemberScopeImpl, p017B7.MemberScope3
    /* JADX INFO: renamed from: a */
    public Collection<SimpleFunctionDescriptor> mo382a(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        List<DeclarationDescriptor> listM424k = m424k();
        if (listM424k.isEmpty()) {
            return Collections5.m22325m();
        }
        SmartList smartList = new SmartList();
        for (Object obj : listM424k) {
            if ((obj instanceof SimpleFunctionDescriptor) && Intrinsics.m19854a(((SimpleFunctionDescriptor) obj).getName(), name)) {
                smartList.add(obj);
            }
        }
        return smartList;
    }

    @Override // p017B7.MemberScopeImpl, p017B7.MemberScope3
    /* JADX INFO: renamed from: c */
    public Collection<PropertyDescriptor2> mo384c(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        List<DeclarationDescriptor> listM424k = m424k();
        if (listM424k.isEmpty()) {
            return Collections5.m22325m();
        }
        SmartList smartList = new SmartList();
        for (Object obj : listM424k) {
            if ((obj instanceof PropertyDescriptor2) && Intrinsics.m19854a(((PropertyDescriptor2) obj).getName(), name)) {
                smartList.add(obj);
            }
        }
        return smartList;
    }

    @Override // p017B7.MemberScopeImpl, p017B7.ResolutionScope
    /* JADX INFO: renamed from: g */
    public Collection<DeclarationDescriptor> mo388g(MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics.m19859f(kindFilter, "kindFilter");
        Intrinsics.m19859f(nameFilter, "nameFilter");
        return !kindFilter.m405a(MemberScope2.f308p.m407m()) ? Collections5.m22325m() : m424k();
    }

    /* JADX INFO: renamed from: i */
    public abstract List<FunctionDescriptor> mo422i();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public final List<DeclarationDescriptor> m423j(List<? extends FunctionDescriptor> list) {
        Collection<? extends CallableMemberDescriptor> collectionM22325m;
        ArrayList arrayList = new ArrayList(3);
        Collection<KotlinType2> collectionMo2520o = this.f324b.mo1811h().mo2520o();
        Intrinsics.m19858e(collectionMo2520o, "getSupertypes(...)");
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = collectionMo2520o.iterator();
        while (it.hasNext()) {
            MutableCollections.m22341C(arrayList2, ResolutionScope.a.m433a(((KotlinType2) it.next()).mo2491o(), null, null, 3, null));
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (obj instanceof CallableMemberDescriptor) {
                arrayList3.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList3) {
            Name2 name = ((CallableMemberDescriptor) obj2).getName();
            Object arrayList4 = linkedHashMap.get(name);
            if (arrayList4 == null) {
                arrayList4 = new ArrayList();
                linkedHashMap.put(name, arrayList4);
            }
            ((List) arrayList4).add(obj2);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Name2 name2 = (Name2) entry.getKey();
            List list2 = (List) entry.getValue();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj3 : list2) {
                Boolean boolValueOf = Boolean.valueOf(((CallableMemberDescriptor) obj3) instanceof FunctionDescriptor);
                Object arrayList5 = linkedHashMap2.get(boolValueOf);
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                    linkedHashMap2.put(boolValueOf, arrayList5);
                }
                ((List) arrayList5).add(obj3);
            }
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                boolean zBooleanValue = ((Boolean) entry2.getKey()).booleanValue();
                List list3 = (List) entry2.getValue();
                OverridingUtil overridingUtil = OverridingUtil.f21024f;
                if (zBooleanValue) {
                    collectionM22325m = new ArrayList<>();
                    for (Object obj4 : list) {
                        if (Intrinsics.m19854a(((FunctionDescriptor) obj4).getName(), name2)) {
                            collectionM22325m.add(obj4);
                        }
                    }
                } else {
                    collectionM22325m = Collections5.m22325m();
                }
                overridingUtil.m25385v(name2, list3, collectionM22325m, this.f324b, new b(arrayList, this));
            }
        }
        return collections.m6156c(arrayList);
    }

    /* JADX INFO: renamed from: k */
    public final List<DeclarationDescriptor> m424k() {
        return (List) storage7.m2346a(this.f325c, this, f323d[0]);
    }

    /* JADX INFO: renamed from: l */
    public final ClassDescriptor m425l() {
        return this.f324b;
    }
}
