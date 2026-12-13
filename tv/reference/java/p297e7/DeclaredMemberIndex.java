package p297e7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p070H6._Ranges;
import p188U7.Sequence2;
import p188U7._Sequences;
import p327h7.InterfaceC5530g;
import p327h7.InterfaceC5537n;
import p327h7.InterfaceC5540q;
import p327h7.InterfaceC5541r;
import p327h7.InterfaceC5546w;
import p327h7.javaLoading;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6.MapsJVM;
import p386n6._Collections;
import p417q7.Name2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: e7.a, reason: use source file name */
/* JADX INFO: compiled from: DeclaredMemberIndex.kt */
/* JADX INFO: loaded from: classes3.dex */
public class DeclaredMemberIndex implements DeclaredMemberIndex2 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5530g f12929a;

    /* JADX INFO: renamed from: b */
    public final Function1<InterfaceC5540q, Boolean> f12930b;

    /* JADX INFO: renamed from: c */
    public final Function1<InterfaceC5541r, Boolean> f12931c;

    /* JADX INFO: renamed from: d */
    public final Map<Name2, List<InterfaceC5541r>> f12932d;

    /* JADX INFO: renamed from: e */
    public final Map<Name2, InterfaceC5537n> f12933e;

    /* JADX INFO: renamed from: f */
    public final Map<Name2, InterfaceC5546w> f12934f;

    /* JADX INFO: renamed from: e7.a$a */
    /* JADX INFO: compiled from: DeclaredMemberIndex.kt */
    public static final class a extends Lambda implements Function1<InterfaceC5541r, Boolean> {
        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(InterfaceC5541r m9) {
            Intrinsics.m19859f(m9, "m");
            return Boolean.valueOf(((Boolean) DeclaredMemberIndex.this.f12930b.invoke(m9)).booleanValue() && !javaLoading.m15379c(m9));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DeclaredMemberIndex(InterfaceC5530g jClass, Function1<? super InterfaceC5540q, Boolean> memberFilter) {
        Intrinsics.m19859f(jClass, "jClass");
        Intrinsics.m19859f(memberFilter, "memberFilter");
        this.f12929a = jClass;
        this.f12930b = memberFilter;
        a aVar = new a();
        this.f12931c = aVar;
        Sequence2 sequence2M6917o = _Sequences.m6917o(_Collections.m21901Z(jClass.mo7747M()), aVar);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : sequence2M6917o) {
            Name2 name = ((InterfaceC5541r) obj).getName();
            Object arrayList = linkedHashMap.get(name);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(name, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.f12932d = linkedHashMap;
        Sequence2 sequence2M6917o2 = _Sequences.m6917o(_Collections.m21901Z(this.f12929a.mo7756b()), this.f12930b);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj2 : sequence2M6917o2) {
            linkedHashMap2.put(((InterfaceC5537n) obj2).getName(), obj2);
        }
        this.f12933e = linkedHashMap2;
        Collection<InterfaceC5546w> collectionMo7762n = this.f12929a.mo7762n();
        Function1<InterfaceC5540q, Boolean> function1 = this.f12930b;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : collectionMo7762n) {
            if (function1.invoke((InterfaceC5540q) obj3).booleanValue()) {
                arrayList2.add(obj3);
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(_Ranges.m2279c(MapsJVM.m21982d(Iterables2.m22336x(arrayList2, 10)), 16));
        for (Object obj4 : arrayList2) {
            linkedHashMap3.put(((InterfaceC5546w) obj4).getName(), obj4);
        }
        this.f12934f = linkedHashMap3;
    }

    @Override // p297e7.DeclaredMemberIndex2
    /* JADX INFO: renamed from: a */
    public Collection<InterfaceC5541r> mo14538a(Name2 name) {
        Intrinsics.m19859f(name, "name");
        List<InterfaceC5541r> list = this.f12932d.get(name);
        return list != null ? list : Collections5.m22325m();
    }

    @Override // p297e7.DeclaredMemberIndex2
    /* JADX INFO: renamed from: b */
    public Set<Name2> mo14539b() {
        Sequence2 sequence2M6917o = _Sequences.m6917o(_Collections.m21901Z(this.f12929a.mo7747M()), this.f12931c);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = sequence2M6917o.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((InterfaceC5541r) it.next()).getName());
        }
        return linkedHashSet;
    }

    @Override // p297e7.DeclaredMemberIndex2
    /* JADX INFO: renamed from: c */
    public InterfaceC5537n mo14540c(Name2 name) {
        Intrinsics.m19859f(name, "name");
        return this.f12933e.get(name);
    }

    @Override // p297e7.DeclaredMemberIndex2
    /* JADX INFO: renamed from: d */
    public InterfaceC5546w mo14541d(Name2 name) {
        Intrinsics.m19859f(name, "name");
        return this.f12934f.get(name);
    }

    @Override // p297e7.DeclaredMemberIndex2
    /* JADX INFO: renamed from: e */
    public Set<Name2> mo14542e() {
        return this.f12934f.keySet();
    }

    @Override // p297e7.DeclaredMemberIndex2
    /* JADX INFO: renamed from: f */
    public Set<Name2> mo14543f() {
        Sequence2 sequence2M6917o = _Sequences.m6917o(_Collections.m21901Z(this.f12929a.mo7756b()), this.f12930b);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = sequence2M6917o.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((InterfaceC5537n) it.next()).getName());
        }
        return linkedHashSet;
    }
}
