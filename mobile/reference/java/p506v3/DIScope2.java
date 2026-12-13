package p506v3;

import java.util.Map;
import p488t7.InterfaceC10191o;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: v3.m, reason: use source file name */
/* JADX INFO: compiled from: DIScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ae\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032$\b\u0002\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0012\u0004\u0012\u00028\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"K", "V", "", "", "map", "Lkotlin/Function3;", "resolveDuplicates", "Le7/E;", "b", "(Ljava/util/Map;Ljava/util/Map;Lt7/o;)V", "di_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class DIScope2 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final <K, V> void m39302b(Map<K, V> map, Map<K, ? extends V> map2, InterfaceC10191o<? super K, ? super V, ? super V, ? extends V> interfaceC10191o) {
        for (Map.Entry<K, ? extends V> entry : map2.entrySet()) {
            Object key = entry.getKey();
            V value = entry.getValue();
            if (map.containsKey(key)) {
                V vInvoke = interfaceC10191o.invoke(key, (Object) map.get(key), value);
                if (vInvoke != null) {
                    map.put(key, vInvoke);
                }
            } else {
                map.put(key, value);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m39303c(Map map, Map map2, InterfaceC10191o interfaceC10191o, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            interfaceC10191o = a.f41172e;
        }
        m39302b(map, map2, interfaceC10191o);
    }

    /* JADX INFO: renamed from: v3.m$a */
    /* JADX INFO: compiled from: DIScope.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\b\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0003\u001a\u0002H\u00022\b\u0010\u0004\u001a\u0004\u0018\u0001H\u00012\u0006\u0010\u0005\u001a\u0002H\u0001H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"<anonymous>", "V", "K", "<anonymous parameter 0>", "<anonymous parameter 1>", "new", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a extends Lambda implements InterfaceC10191o {

        /* JADX INFO: renamed from: e */
        public static final a f41172e = new a();

        public a() {
            super(3);
        }

        @Override // p488t7.InterfaceC10191o
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return obj3;
        }
    }
}
