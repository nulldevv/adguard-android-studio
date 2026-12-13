package p559T8;

import p159P8.Job3;
import p209U8.Scopes;
import p378j7.CoroutineContext4;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: T8.r */
/* JADX INFO: compiled from: SafeCollector.common.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\"\u0010\b\u001a\u0004\u0018\u00010\u0006*\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0080\u0010¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"LT8/p;", "Lj7/g;", "currentContext", "Le7/E;", "a", "(LT8/p;Lj7/g;)V", "LP8/n0;", "collectJob", "b", "(LP8/n0;LP8/n0;)LP8/n0;", "kotlinx-coroutines-core"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class C2128r {

    /* JADX INFO: renamed from: T8.r$a */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "count", "Lj7/g$b;", "element", "a", "(ILj7/g$b;)Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class a extends Lambda implements Function2<Integer, CoroutineContext4.b, Integer> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SafeCollector3<?> f10211e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SafeCollector3<?> safeCollector3) {
            super(2);
            this.f10211e = safeCollector3;
        }

        /* JADX INFO: renamed from: a */
        public final Integer m11699a(int i10, CoroutineContext4.b bVar) {
            CoroutineContext4.c<?> key = bVar.getKey();
            CoroutineContext4.b bVar2 = this.f10211e.collectContext.get(key);
            if (key != Job3.INSTANCE) {
                return Integer.valueOf(bVar != bVar2 ? Integer.MIN_VALUE : i10 + 1);
            }
            Job3 job3 = (Job3) bVar2;
            Intrinsics3.m34265e(bVar, "null cannot be cast to non-null type kotlinx.coroutines.Job");
            Job3 job3M11698b = C2128r.m11698b((Job3) bVar, job3);
            if (job3M11698b == job3) {
                if (job3 != null) {
                    i10++;
                }
                return Integer.valueOf(i10);
            }
            throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + job3M11698b + ", expected child of " + job3 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Integer mo40893invoke(Integer num, CoroutineContext4.b bVar) {
            return m11699a(num.intValue(), bVar);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m11697a(SafeCollector3<?> safeCollector3, CoroutineContext4 coroutineContext4) {
        if (((Number) coroutineContext4.fold(0, new a(safeCollector3))).intValue() == safeCollector3.collectContextSize) {
            return;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + safeCollector3.collectContext + ",\n\t\tbut emission happened in " + coroutineContext4 + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
    }

    /* JADX INFO: renamed from: b */
    public static final Job3 m11698b(Job3 job3, Job3 job4) {
        while (job3 != null) {
            if (job3 == job4) {
                return job3;
            }
            if (!(job3 instanceof Scopes)) {
                return job3;
            }
            job3 = job3.getParent();
        }
        return null;
    }
}
