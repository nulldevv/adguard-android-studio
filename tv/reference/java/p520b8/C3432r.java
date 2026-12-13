package p520b8;

import p215X7.Job3;
import p267c8.Scopes;
import p426r6.CoroutineContext4;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: b8.r */
/* JADX INFO: compiled from: SafeCollector.common.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\"\u0010\b\u001a\u0004\u0018\u00010\u0006*\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0080\u0010¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m19802d2 = {"Lb8/p;", "Lr6/g;", "currentContext", "Lm6/E;", "a", "(Lb8/p;Lr6/g;)V", "LX7/n0;", "collectJob", "b", "(LX7/n0;LX7/n0;)LX7/n0;", "kotlinx-coroutines-core"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class C3432r {

    /* JADX INFO: renamed from: b8.r$a */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "count", "Lr6/g$b;", "element", "a", "(ILr6/g$b;)Ljava/lang/Integer;"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class a extends Lambda implements Function2<Integer, CoroutineContext4.b, Integer> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SafeCollector3<?> f8400e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SafeCollector3<?> safeCollector3) {
            super(2);
            this.f8400e = safeCollector3;
        }

        /* JADX INFO: renamed from: a */
        public final Integer m10098a(int i9, CoroutineContext4.b bVar) {
            CoroutineContext4.c<?> key = bVar.getKey();
            CoroutineContext4.b bVar2 = this.f8400e.collectContext.get(key);
            if (key != Job3.INSTANCE) {
                return Integer.valueOf(bVar != bVar2 ? Integer.MIN_VALUE : i9 + 1);
            }
            Job3 job3 = (Job3) bVar2;
            Intrinsics.m19857d(bVar, "null cannot be cast to non-null type kotlinx.coroutines.Job");
            Job3 job3M10097b = C3432r.m10097b((Job3) bVar, job3);
            if (job3M10097b == job3) {
                if (job3 != null) {
                    i9++;
                }
                return Integer.valueOf(i9);
            }
            throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + job3M10097b + ", expected child of " + job3 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Integer mo26418invoke(Integer num, CoroutineContext4.b bVar) {
            return m10098a(num.intValue(), bVar);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m10096a(SafeCollector3<?> safeCollector3, CoroutineContext4 coroutineContext4) {
        if (((Number) coroutineContext4.fold(0, new a(safeCollector3))).intValue() == safeCollector3.collectContextSize) {
            return;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + safeCollector3.collectContext + ",\n\t\tbut emission happened in " + coroutineContext4 + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
    }

    /* JADX INFO: renamed from: b */
    public static final Job3 m10097b(Job3 job3, Job3 job4) {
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
