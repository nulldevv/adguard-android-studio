package kotlin;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Supplier;
import p334f7.Collections4;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: C3.m */
/* JADX INFO: compiled from: LogReentrancy.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@p568kotlin.Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\u0003J\r\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\u0003J\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u0010\u0010\fJ\u0015\u0010\u0011\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u0011\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u0012\u0010\u000eJ!\u0010\u0014\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00132\u0006\u0010\n\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u00010\u00162\u0006\u0010\n\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R8\u0010\u001e\u001a&\u0012\f\u0012\n \u001b*\u0004\u0018\u00010\u001a0\u001a \u001b*\u0012\u0012\f\u0012\n \u001b*\u0004\u0018\u00010\u001a0\u001a\u0018\u00010\u00190\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dRP\u0010 \u001a>\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0001 \u001b*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00160\u0016 \u001b*\u001e\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0001 \u001b*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00160\u0016\u0018\u00010\u00190\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dRP\u0010\"\u001a>\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0001 \u001b*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00160\u0016 \u001b*\u001e\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0001 \u001b*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00160\u0016\u0018\u00010\u00190\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001d¨\u0006#"}, m34209d2 = {"LC3/m;", "", "<init>", "()V", "", "m", "()Z", "Le7/E;", "g", "j", "owner", "l", "(Ljava/lang/Object;)Z", "e", "(Ljava/lang/Object;)V", "h", "n", "f", IntegerTokenConverter.CONVERTER_KEY, "", "k", "(Ljava/util/List;Ljava/lang/Object;)Z", "", "q", "(Ljava/util/List;Ljava/lang/Object;)V", "Ljava/lang/ThreadLocal;", "", "kotlin.jvm.PlatformType", "b", "Ljava/lang/ThreadLocal;", "managerDepth", "c", "deliveries", DateTokenConverter.CONVERTER_KEY, "labelReads", "logging_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class C0256m {

    /* JADX INFO: renamed from: a */
    public static final C0256m f749a = new C0256m();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final ThreadLocal<Integer> managerDepth = ThreadLocal.withInitial(new Supplier() { // from class: C3.j
        @Override // java.util.function.Supplier
        public final Object get() {
            return C0256m.m1180p();
        }
    });

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final ThreadLocal<List<Object>> deliveries = ThreadLocal.withInitial(new Supplier() { // from class: C3.k
        @Override // java.util.function.Supplier
        public final Object get() {
            return C0256m.m1178d();
        }
    });

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final ThreadLocal<List<Object>> labelReads = ThreadLocal.withInitial(new Supplier() { // from class: C3.l
        @Override // java.util.function.Supplier
        public final Object get() {
            return C0256m.m1179o();
        }
    });

    /* JADX INFO: renamed from: d */
    public static final List m1178d() {
        return new ArrayList();
    }

    /* JADX INFO: renamed from: o */
    public static final List m1179o() {
        return new ArrayList();
    }

    /* JADX INFO: renamed from: p */
    public static final Integer m1180p() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public final void m1181e(Object owner) {
        Intrinsics3.m34267g(owner, "owner");
        deliveries.get().add(owner);
    }

    /* JADX INFO: renamed from: f */
    public final void m1182f(Object owner) {
        Intrinsics3.m34267g(owner, "owner");
        labelReads.get().add(owner);
    }

    /* JADX INFO: renamed from: g */
    public final void m1183g() {
        ThreadLocal<Integer> threadLocal = managerDepth;
        threadLocal.set(Integer.valueOf(threadLocal.get().intValue() + 1));
    }

    /* JADX INFO: renamed from: h */
    public final void m1184h(Object owner) {
        Intrinsics3.m34267g(owner, "owner");
        List<Object> list = deliveries.get();
        Intrinsics3.m34266f(list, "get(...)");
        m1191q(list, owner);
    }

    /* JADX INFO: renamed from: i */
    public final void m1185i(Object owner) {
        Intrinsics3.m34267g(owner, "owner");
        List<Object> list = labelReads.get();
        Intrinsics3.m34266f(list, "get(...)");
        m1191q(list, owner);
    }

    /* JADX INFO: renamed from: j */
    public final void m1186j() {
        ThreadLocal<Integer> threadLocal = managerDepth;
        Integer num = threadLocal.get();
        Intrinsics3.m34264d(num);
        threadLocal.set(Integer.valueOf(num.intValue() > 0 ? num.intValue() - 1 : 0));
    }

    /* JADX INFO: renamed from: k */
    public final boolean m1187k(List<? extends Object> list, Object obj) {
        if ((!list.isEmpty()) && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == obj) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m1188l(Object owner) {
        Intrinsics3.m34267g(owner, "owner");
        Collection collection = deliveries.get();
        Intrinsics3.m34266f(collection, "get(...)");
        return m1187k((List) collection, owner);
    }

    /* JADX INFO: renamed from: m */
    public final boolean m1189m() {
        Integer num = managerDepth.get();
        Intrinsics3.m34266f(num, "get(...)");
        return num.intValue() > 0;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m1190n(Object owner) {
        Intrinsics3.m34267g(owner, "owner");
        Collection collection = labelReads.get();
        Intrinsics3.m34266f(collection, "get(...)");
        return m1187k((List) collection, owner);
    }

    /* JADX INFO: renamed from: q */
    public final void m1191q(List<Object> list, Object obj) {
        for (int iM28626o = Collections4.m28626o(list); -1 < iM28626o; iM28626o--) {
            if (list.get(iM28626o) == obj) {
                list.remove(iM28626o);
                return;
            }
        }
    }
}
