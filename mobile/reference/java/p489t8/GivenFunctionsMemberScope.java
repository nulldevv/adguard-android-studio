package p489t8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p008A7.KProperty4;
import p009A8.KotlinType2;
import p098J7.CallableMemberDescriptor;
import p098J7.ClassDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.FunctionDescriptor;
import p098J7.PropertyDescriptor2;
import p098J7.SimpleFunctionDescriptor;
import p109K8.SmartList;
import p109K8.collections;
import p178R7.LookupLocation2;
import p334f7.Collections4;
import p334f7.MutableCollections;
import p334f7._Collections;
import p368i8.Name2;
import p412m8.OverridingStrategy;
import p412m8.OverridingUtil;
import p488t7.InterfaceC10177a;
import p553z8.StorageManager;
import p553z8.storage5;
import p553z8.storage7;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.PropertyReference1Impl;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: t8.e, reason: use source file name */
/* JADX INFO: compiled from: GivenFunctionsMemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class GivenFunctionsMemberScope extends MemberScopeImpl {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ KProperty4<Object>[] f40040d = {Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(GivenFunctionsMemberScope.class), "allDescriptors", "getAllDescriptors()Ljava/util/List;"))};

    /* JADX INFO: renamed from: b */
    public final ClassDescriptor f40041b;

    /* JADX INFO: renamed from: c */
    public final storage5 f40042c;

    /* JADX INFO: renamed from: t8.e$a */
    /* JADX INFO: compiled from: GivenFunctionsMemberScope.kt */
    public static final class a extends Lambda implements InterfaceC10177a<List<? extends DeclarationDescriptor>> {
        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends DeclarationDescriptor> invoke() {
            List<FunctionDescriptor> listMo2049i = GivenFunctionsMemberScope.this.mo2049i();
            return _Collections.m28174H0(listMo2049i, GivenFunctionsMemberScope.this.m38213j(listMo2049i));
        }
    }

    /* JADX INFO: renamed from: t8.e$b */
    /* JADX INFO: compiled from: GivenFunctionsMemberScope.kt */
    public static final class b extends OverridingStrategy {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ArrayList<DeclarationDescriptor> f40044a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ GivenFunctionsMemberScope f40045b;

        public b(ArrayList<DeclarationDescriptor> arrayList, GivenFunctionsMemberScope givenFunctionsMemberScope) {
            this.f40044a = arrayList;
            this.f40045b = givenFunctionsMemberScope;
        }

        @Override // p412m8.OverridingStrategy2
        /* JADX INFO: renamed from: a */
        public void mo8055a(CallableMemberDescriptor fakeOverride) {
            Intrinsics3.m34267g(fakeOverride, "fakeOverride");
            OverridingUtil.m35228K(fakeOverride, null);
            this.f40044a.add(fakeOverride);
        }

        @Override // p412m8.OverridingStrategy
        /* JADX INFO: renamed from: e */
        public void mo8056e(CallableMemberDescriptor fromSuper, CallableMemberDescriptor fromCurrent) {
            Intrinsics3.m34267g(fromSuper, "fromSuper");
            Intrinsics3.m34267g(fromCurrent, "fromCurrent");
            throw new IllegalStateException(("Conflict in scope of " + this.f40045b.m38215l() + ": " + fromSuper + " vs " + fromCurrent).toString());
        }
    }

    public GivenFunctionsMemberScope(StorageManager storageManager, ClassDescriptor containingClass) {
        Intrinsics3.m34267g(storageManager, "storageManager");
        Intrinsics3.m34267g(containingClass, "containingClass");
        this.f40041b = containingClass;
        this.f40042c = storageManager.mo40849f(new a());
    }

    @Override // p489t8.MemberScopeImpl, p489t8.MemberScope3
    /* JADX INFO: renamed from: a */
    public Collection<PropertyDescriptor2> mo1452a(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        List<DeclarationDescriptor> listM38214k = m38214k();
        if (listM38214k.isEmpty()) {
            return Collections4.m28624m();
        }
        SmartList smartList = new SmartList();
        for (Object obj : listM38214k) {
            if ((obj instanceof PropertyDescriptor2) && Intrinsics3.m34262b(((PropertyDescriptor2) obj).getName(), name)) {
                smartList.add(obj);
            }
        }
        return smartList;
    }

    @Override // p489t8.MemberScopeImpl, p489t8.MemberScope3
    /* JADX INFO: renamed from: c */
    public Collection<SimpleFunctionDescriptor> mo1454c(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        List<DeclarationDescriptor> listM38214k = m38214k();
        if (listM38214k.isEmpty()) {
            return Collections4.m28624m();
        }
        SmartList smartList = new SmartList();
        for (Object obj : listM38214k) {
            if ((obj instanceof SimpleFunctionDescriptor) && Intrinsics3.m34262b(((SimpleFunctionDescriptor) obj).getName(), name)) {
                smartList.add(obj);
            }
        }
        return smartList;
    }

    @Override // p489t8.MemberScopeImpl, p489t8.ResolutionScope
    /* JADX INFO: renamed from: g */
    public Collection<DeclarationDescriptor> mo1458g(MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics3.m34267g(kindFilter, "kindFilter");
        Intrinsics3.m34267g(nameFilter, "nameFilter");
        return !kindFilter.m38196a(MemberScope2.f40025p.m38198m()) ? Collections4.m28624m() : m38214k();
    }

    /* JADX INFO: renamed from: i */
    public abstract List<FunctionDescriptor> mo2049i();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public final List<DeclarationDescriptor> m38213j(List<? extends FunctionDescriptor> list) {
        Collection<? extends CallableMemberDescriptor> collectionM28624m;
        ArrayList arrayList = new ArrayList(3);
        Collection<KotlinType2> collectionMo288p = this.f40041b.mo4437h().mo288p();
        Intrinsics3.m34266f(collectionMo288p, "getSupertypes(...)");
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = collectionMo288p.iterator();
        while (it.hasNext()) {
            MutableCollections.m28640C(arrayList2, ResolutionScope.a.m38221a(((KotlinType2) it.next()).mo259p(), null, null, 3, null));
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
                OverridingUtil overridingUtil = OverridingUtil.f37450f;
                if (zBooleanValue) {
                    collectionM28624m = new ArrayList<>();
                    for (Object obj4 : list) {
                        if (Intrinsics3.m34262b(((FunctionDescriptor) obj4).getName(), name2)) {
                            collectionM28624m.add(obj4);
                        }
                    }
                } else {
                    collectionM28624m = Collections4.m28624m();
                }
                overridingUtil.m35258v(name2, list3, collectionM28624m, this.f40041b, new b(arrayList, this));
            }
        }
        return collections.m7230c(arrayList);
    }

    /* JADX INFO: renamed from: k */
    public final List<DeclarationDescriptor> m38214k() {
        return (List) storage7.m40888a(this.f40042c, this, f40040d[0]);
    }

    /* JADX INFO: renamed from: l */
    public final ClassDescriptor m38215l() {
        return this.f40041b;
    }
}
