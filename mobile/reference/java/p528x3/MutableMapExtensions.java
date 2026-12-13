package p528x3;

import ch.qos.logback.core.joran.action.Action;
import java.util.Map;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x3.p, reason: use source file name */
/* JADX INFO: compiled from: MutableMapExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a?\u0010\u0006\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0003\u001a\u00028\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"K", "V", "", Action.KEY_ATTRIBUTE, "Lkotlin/Function0;", "block", "a", "(Ljava/util/Map;Ljava/lang/Object;Lt7/a;)Ljava/lang/Object;", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class MutableMapExtensions {
    /* JADX INFO: renamed from: a */
    public static final <K, V> V m39829a(Map<K, V> map, K k10, InterfaceC10177a<? extends V> block) {
        Intrinsics3.m34267g(map, "<this>");
        Intrinsics3.m34267g(block, "block");
        V v10 = map.get(k10);
        if (v10 != null) {
            return v10;
        }
        V vInvoke = block.invoke();
        map.put(k10, vInvoke);
        return vInvoke;
    }
}
