package p228W7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p129M8.Sequence2;
import p129M8._Sequences;
import p258Z7.InterfaceC2681g;
import p258Z7.InterfaceC2688n;
import p258Z7.InterfaceC2691q;
import p258Z7.InterfaceC2692r;
import p258Z7.InterfaceC2697w;
import p258Z7.javaLoading;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p334f7._Collections;
import p368i8.Name2;
import p552z7._Ranges;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: W7.a, reason: use source file name */
/* JADX INFO: compiled from: DeclaredMemberIndex.kt */
/* JADX INFO: loaded from: classes3.dex */
public class DeclaredMemberIndex implements DeclaredMemberIndex2 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2681g f11827a;

    /* JADX INFO: renamed from: b */
    public final Function1<InterfaceC2691q, Boolean> f11828b;

    /* JADX INFO: renamed from: c */
    public final Function1<InterfaceC2692r, Boolean> f11829c;

    /* JADX INFO: renamed from: d */
    public final Map<Name2, List<InterfaceC2692r>> f11830d;

    /* JADX INFO: renamed from: e */
    public final Map<Name2, InterfaceC2688n> f11831e;

    /* JADX INFO: renamed from: f */
    public final Map<Name2, InterfaceC2697w> f11832f;

    /* JADX INFO: renamed from: W7.a$a */
    /* JADX INFO: compiled from: DeclaredMemberIndex.kt */
    public static final class a extends Lambda implements Function1<InterfaceC2692r, Boolean> {
        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(InterfaceC2692r m10) {
            Intrinsics3.m34267g(m10, "m");
            return Boolean.valueOf(((Boolean) DeclaredMemberIndex.this.f11828b.invoke(m10)).booleanValue() && !javaLoading.m14099c(m10));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DeclaredMemberIndex(InterfaceC2681g jClass, Function1<? super InterfaceC2691q, Boolean> memberFilter) {
        Intrinsics3.m34267g(jClass, "jClass");
        Intrinsics3.m34267g(memberFilter, "memberFilter");
        this.f11827a = jClass;
        this.f11828b = memberFilter;
        a aVar = new a();
        this.f11829c = aVar;
        Sequence2 sequence2M8229o = _Sequences.m8229o(_Collections.m28193Z(jClass.mo9758M()), aVar);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : sequence2M8229o) {
            Name2 name = ((InterfaceC2692r) obj).getName();
            Object arrayList = linkedHashMap.get(name);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(name, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.f11830d = linkedHashMap;
        Sequence2 sequence2M8229o2 = _Sequences.m8229o(_Collections.m28193Z(this.f11827a.mo9767b()), this.f11828b);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj2 : sequence2M8229o2) {
            linkedHashMap2.put(((InterfaceC2688n) obj2).getName(), obj2);
        }
        this.f11831e = linkedHashMap2;
        Collection<InterfaceC2697w> collectionMo9773n = this.f11827a.mo9773n();
        Function1<InterfaceC2691q, Boolean> function1 = this.f11828b;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : collectionMo9773n) {
            if (function1.invoke((InterfaceC2691q) obj3).booleanValue()) {
                arrayList2.add(obj3);
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(arrayList2, 10)), 16));
        for (Object obj4 : arrayList2) {
            linkedHashMap3.put(((InterfaceC2697w) obj4).getName(), obj4);
        }
        this.f11832f = linkedHashMap3;
    }

    @Override // p228W7.DeclaredMemberIndex2
    /* JADX INFO: renamed from: a */
    public Set<Name2> mo13130a() {
        Sequence2 sequence2M8229o = _Sequences.m8229o(_Collections.m28193Z(this.f11827a.mo9758M()), this.f11829c);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = sequence2M8229o.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((InterfaceC2692r) it.next()).getName());
        }
        return linkedHashSet;
    }

    @Override // p228W7.DeclaredMemberIndex2
    /* JADX INFO: renamed from: b */
    public InterfaceC2688n mo13131b(Name2 name) {
        Intrinsics3.m34267g(name, "name");
        return this.f11831e.get(name);
    }

    @Override // p228W7.DeclaredMemberIndex2
    /* JADX INFO: renamed from: c */
    public Collection<InterfaceC2692r> mo13132c(Name2 name) {
        Intrinsics3.m34267g(name, "name");
        List<InterfaceC2692r> list = this.f11830d.get(name);
        return list != null ? list : Collections4.m28624m();
    }

    @Override // p228W7.DeclaredMemberIndex2
    /* JADX INFO: renamed from: d */
    public InterfaceC2697w mo13133d(Name2 name) {
        Intrinsics3.m34267g(name, "name");
        return this.f11832f.get(name);
    }

    @Override // p228W7.DeclaredMemberIndex2
    /* JADX INFO: renamed from: e */
    public Set<Name2> mo13134e() {
        return this.f11832f.keySet();
    }

    @Override // p228W7.DeclaredMemberIndex2
    /* JADX INFO: renamed from: f */
    public Set<Name2> mo13135f() {
        Sequence2 sequence2M8229o = _Sequences.m8229o(_Collections.m28193Z(this.f11827a.mo9767b()), this.f11828b);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = sequence2M8229o.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((InterfaceC2688n) it.next()).getName());
        }
        return linkedHashSet;
    }
}
