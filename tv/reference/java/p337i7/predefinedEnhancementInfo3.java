package p337i7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p070H6._Ranges;
import p347j7.SignatureBuildingComponents;
import p376m6.Tuples;
import p376m6.Tuples3;
import p376m6.Unit;
import p386n6.IndexedValue;
import p386n6.Iterables2;
import p386n6.MapsJVM;
import p386n6._Arrays;
import p507z7.JvmPrimitiveType;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i7.m, reason: use source file name */
/* JADX INFO: compiled from: predefinedEnhancementInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class predefinedEnhancementInfo3 {

    /* JADX INFO: renamed from: a */
    public final Map<String, predefinedEnhancementInfo2> f14013a = new LinkedHashMap();

    /* JADX INFO: renamed from: i7.m$a */
    /* JADX INFO: compiled from: predefinedEnhancementInfo.kt */
    public final class a {

        /* JADX INFO: renamed from: a */
        public final String f14014a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ predefinedEnhancementInfo3 f14015b;

        /* JADX INFO: renamed from: i7.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: predefinedEnhancementInfo.kt */
        public final class C7806a {

            /* JADX INFO: renamed from: a */
            public final String f14016a;

            /* JADX INFO: renamed from: b */
            public final List<Tuples<String, predefinedEnhancementInfo4>> f14017b;

            /* JADX INFO: renamed from: c */
            public Tuples<String, predefinedEnhancementInfo4> f14018c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ a f14019d;

            public C7806a(a aVar, String functionName) {
                Intrinsics.m19859f(functionName, "functionName");
                this.f14019d = aVar;
                this.f14016a = functionName;
                this.f14017b = new ArrayList();
                this.f14018c = Tuples3.m21624a("V", null);
            }

            /* JADX INFO: renamed from: a */
            public final Tuples<String, predefinedEnhancementInfo2> m15760a() {
                SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f16287a;
                String strM15759b = this.f14019d.m15759b();
                String str = this.f14016a;
                List<Tuples<String, predefinedEnhancementInfo4>> list = this.f14017b;
                ArrayList arrayList = new ArrayList(Iterables2.m22336x(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Tuples) it.next()).m21610c());
                }
                String strM18872k = signatureBuildingComponents.m18872k(strM15759b, signatureBuildingComponents.m18871j(str, arrayList, this.f14018c.m21610c()));
                predefinedEnhancementInfo4 predefinedenhancementinfo4M21611d = this.f14018c.m21611d();
                List<Tuples<String, predefinedEnhancementInfo4>> list2 = this.f14017b;
                ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((predefinedEnhancementInfo4) ((Tuples) it2.next()).m21611d());
                }
                return Tuples3.m21624a(strM18872k, new predefinedEnhancementInfo2(predefinedenhancementinfo4M21611d, arrayList2));
            }

            /* JADX INFO: renamed from: b */
            public final void m15761b(String type, typeQualifiers... qualifiers) {
                predefinedEnhancementInfo4 predefinedenhancementinfo4;
                Intrinsics.m19859f(type, "type");
                Intrinsics.m19859f(qualifiers, "qualifiers");
                List<Tuples<String, predefinedEnhancementInfo4>> list = this.f14017b;
                if (qualifiers.length == 0) {
                    predefinedenhancementinfo4 = null;
                } else {
                    Iterable<IndexedValue> iterableM22173H0 = _Arrays.m22173H0(qualifiers);
                    LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m2279c(MapsJVM.m21982d(Iterables2.m22336x(iterableM22173H0, 10)), 16));
                    for (IndexedValue indexedValue : iterableM22173H0) {
                        linkedHashMap.put(Integer.valueOf(indexedValue.m21957c()), (typeQualifiers) indexedValue.m21958d());
                    }
                    predefinedenhancementinfo4 = new predefinedEnhancementInfo4(linkedHashMap);
                }
                list.add(Tuples3.m21624a(type, predefinedenhancementinfo4));
            }

            /* JADX INFO: renamed from: c */
            public final void m15762c(String type, typeQualifiers... qualifiers) {
                Intrinsics.m19859f(type, "type");
                Intrinsics.m19859f(qualifiers, "qualifiers");
                Iterable<IndexedValue> iterableM22173H0 = _Arrays.m22173H0(qualifiers);
                LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m2279c(MapsJVM.m21982d(Iterables2.m22336x(iterableM22173H0, 10)), 16));
                for (IndexedValue indexedValue : iterableM22173H0) {
                    linkedHashMap.put(Integer.valueOf(indexedValue.m21957c()), (typeQualifiers) indexedValue.m21958d());
                }
                this.f14018c = Tuples3.m21624a(type, new predefinedEnhancementInfo4(linkedHashMap));
            }

            /* JADX INFO: renamed from: d */
            public final void m15763d(JvmPrimitiveType type) {
                Intrinsics.m19859f(type, "type");
                String desc = type.getDesc();
                Intrinsics.m19858e(desc, "getDesc(...)");
                this.f14018c = Tuples3.m21624a(desc, null);
            }
        }

        public a(predefinedEnhancementInfo3 predefinedenhancementinfo3, String className) {
            Intrinsics.m19859f(className, "className");
            this.f14015b = predefinedenhancementinfo3;
            this.f14014a = className;
        }

        /* JADX INFO: renamed from: a */
        public final void m15758a(String name, Function1<? super C7806a, Unit> block) {
            Intrinsics.m19859f(name, "name");
            Intrinsics.m19859f(block, "block");
            Map map = this.f14015b.f14013a;
            C7806a c7806a = new C7806a(this, name);
            block.invoke(c7806a);
            Tuples<String, predefinedEnhancementInfo2> tuplesM15760a = c7806a.m15760a();
            map.put(tuplesM15760a.m21610c(), tuplesM15760a.m21611d());
        }

        /* JADX INFO: renamed from: b */
        public final String m15759b() {
            return this.f14014a;
        }
    }

    /* JADX INFO: renamed from: b */
    public final Map<String, predefinedEnhancementInfo2> m15757b() {
        return this.f14013a;
    }
}
