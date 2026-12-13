package p269a8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p284b8.SignatureBuildingComponents;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.IndexedValue;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p334f7._Arrays;
import p467r8.JvmPrimitiveType;
import p552z7._Ranges;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: a8.m, reason: use source file name */
/* JADX INFO: compiled from: predefinedEnhancementInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class predefinedEnhancementInfo3 {

    /* JADX INFO: renamed from: a */
    public final Map<String, predefinedEnhancementInfo2> f13006a = new LinkedHashMap();

    /* JADX INFO: renamed from: a8.m$a */
    /* JADX INFO: compiled from: predefinedEnhancementInfo.kt */
    public final class a {

        /* JADX INFO: renamed from: a */
        public final String f13007a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ predefinedEnhancementInfo3 f13008b;

        /* JADX INFO: renamed from: a8.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: predefinedEnhancementInfo.kt */
        public final class C11020a {

            /* JADX INFO: renamed from: a */
            public final String f13009a;

            /* JADX INFO: renamed from: b */
            public final List<Tuples<String, predefinedEnhancementInfo4>> f13010b;

            /* JADX INFO: renamed from: c */
            public Tuples<String, predefinedEnhancementInfo4> f13011c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ a f13012d;

            public C11020a(a aVar, String functionName) {
                Intrinsics3.m34267g(functionName, "functionName");
                this.f13012d = aVar;
                this.f13009a = functionName;
                this.f13010b = new ArrayList();
                this.f13011c = Tuples3.m27680a("V", null);
            }

            /* JADX INFO: renamed from: a */
            public final Tuples<String, predefinedEnhancementInfo2> m14525a() {
                SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f14322a;
                String strM14524b = this.f13012d.m14524b();
                String str = this.f13009a;
                List<Tuples<String, predefinedEnhancementInfo4>> list = this.f13010b;
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Tuples) it.next()).m27666c());
                }
                String strM15701k = signatureBuildingComponents.m15701k(strM14524b, signatureBuildingComponents.m15700j(str, arrayList, this.f13011c.m27666c()));
                predefinedEnhancementInfo4 predefinedenhancementinfo4M27667d = this.f13011c.m27667d();
                List<Tuples<String, predefinedEnhancementInfo4>> list2 = this.f13010b;
                ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((predefinedEnhancementInfo4) ((Tuples) it2.next()).m27667d());
                }
                return Tuples3.m27680a(strM15701k, new predefinedEnhancementInfo2(predefinedenhancementinfo4M27667d, arrayList2));
            }

            /* JADX INFO: renamed from: b */
            public final void m14526b(String type, typeQualifiers... qualifiers) {
                predefinedEnhancementInfo4 predefinedenhancementinfo4;
                Intrinsics3.m34267g(type, "type");
                Intrinsics3.m34267g(qualifiers, "qualifiers");
                List<Tuples<String, predefinedEnhancementInfo4>> list = this.f13010b;
                if (qualifiers.length == 0) {
                    predefinedenhancementinfo4 = null;
                } else {
                    Iterable<IndexedValue> iterableM28477M0 = _Arrays.m28477M0(qualifiers);
                    LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(iterableM28477M0, 10)), 16));
                    for (IndexedValue indexedValue : iterableM28477M0) {
                        linkedHashMap.put(Integer.valueOf(indexedValue.m28249c()), (typeQualifiers) indexedValue.m28250d());
                    }
                    predefinedenhancementinfo4 = new predefinedEnhancementInfo4(linkedHashMap);
                }
                list.add(Tuples3.m27680a(type, predefinedenhancementinfo4));
            }

            /* JADX INFO: renamed from: c */
            public final void m14527c(String type, typeQualifiers... qualifiers) {
                Intrinsics3.m34267g(type, "type");
                Intrinsics3.m34267g(qualifiers, "qualifiers");
                Iterable<IndexedValue> iterableM28477M0 = _Arrays.m28477M0(qualifiers);
                LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(iterableM28477M0, 10)), 16));
                for (IndexedValue indexedValue : iterableM28477M0) {
                    linkedHashMap.put(Integer.valueOf(indexedValue.m28249c()), (typeQualifiers) indexedValue.m28250d());
                }
                this.f13011c = Tuples3.m27680a(type, new predefinedEnhancementInfo4(linkedHashMap));
            }

            /* JADX INFO: renamed from: d */
            public final void m14528d(JvmPrimitiveType type) {
                Intrinsics3.m34267g(type, "type");
                String desc = type.getDesc();
                Intrinsics3.m34266f(desc, "getDesc(...)");
                this.f13011c = Tuples3.m27680a(desc, null);
            }
        }

        public a(predefinedEnhancementInfo3 predefinedenhancementinfo3, String className) {
            Intrinsics3.m34267g(className, "className");
            this.f13008b = predefinedenhancementinfo3;
            this.f13007a = className;
        }

        /* JADX INFO: renamed from: a */
        public final void m14523a(String name, Function1<? super C11020a, Unit> block) {
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(block, "block");
            Map map = this.f13008b.f13006a;
            C11020a c11020a = new C11020a(this, name);
            block.invoke(c11020a);
            Tuples<String, predefinedEnhancementInfo2> tuplesM14525a = c11020a.m14525a();
            map.put(tuplesM14525a.m27666c(), tuplesM14525a.m27667d());
        }

        /* JADX INFO: renamed from: b */
        public final String m14524b() {
            return this.f13007a;
        }
    }

    /* JADX INFO: renamed from: b */
    public final Map<String, predefinedEnhancementInfo2> m14522b() {
        return this.f13006a;
    }
}
