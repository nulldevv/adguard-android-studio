package p267c8;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p215X7.ThreadContextElement2;
import p426r6.CoroutineContext4;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: c8.J, reason: use source file name */
/* JADX INFO: compiled from: ThreadContext.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\u000e\u001a\u00020\f8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\n\u0010\r\"*\u0010\u0012\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011\"2\u0010\u0014\u001a \u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u0013\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00130\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011\"&\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00150\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0011¨\u0006\u0018"}, m19802d2 = {"Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "b", "(Lr6/g;)Ljava/lang/Object;", "countOrElement", "c", "(Lr6/g;Ljava/lang/Object;)Ljava/lang/Object;", "oldState", "Lm6/E;", "a", "(Lr6/g;Ljava/lang/Object;)V", "Lc8/F;", "Lc8/F;", "NO_THREAD_ELEMENTS", "Lkotlin/Function2;", "Lr6/g$b;", "Lkotlin/jvm/functions/Function2;", "countAll", "LX7/G0;", "findOne", "Lc8/P;", DateTokenConverter.CONVERTER_KEY, "updateState", "kotlinx-coroutines-core"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class ThreadContext {

    /* JADX INFO: renamed from: a */
    public static final Symbol f8565a = new Symbol("NO_THREAD_ELEMENTS");

    /* JADX INFO: renamed from: b */
    public static final Function2<Object, CoroutineContext4.b, Object> f8566b = a.f8569e;

    /* JADX INFO: renamed from: c */
    public static final Function2<ThreadContextElement2<?>, CoroutineContext4.b, ThreadContextElement2<?>> f8567c = b.f8570e;

    /* JADX INFO: renamed from: d */
    public static final Function2<ThreadContext4, CoroutineContext4.b, ThreadContext4> f8568d = c.f8571e;

    /* JADX INFO: renamed from: c8.J$a */
    /* JADX INFO: compiled from: ThreadContext.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "countOrElement", "Lr6/g$b;", "element", "a", "(Ljava/lang/Object;Lr6/g$b;)Ljava/lang/Object;"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class a extends Lambda implements Function2<Object, CoroutineContext4.b, Object> {

        /* JADX INFO: renamed from: e */
        public static final a f8569e = new a();

        public a() {
            super(2);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object mo26418invoke(Object obj, CoroutineContext4.b bVar) {
            if (!(bVar instanceof ThreadContextElement2)) {
                return obj;
            }
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            int iIntValue = num != null ? num.intValue() : 1;
            return iIntValue == 0 ? bVar : Integer.valueOf(iIntValue + 1);
        }
    }

    /* JADX INFO: renamed from: c8.J$b */
    /* JADX INFO: compiled from: ThreadContext.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00002\f\u0010\u0001\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LX7/G0;", "found", "Lr6/g$b;", "element", "a", "(LX7/G0;Lr6/g$b;)LX7/G0;"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class b extends Lambda implements Function2<ThreadContextElement2<?>, CoroutineContext4.b, ThreadContextElement2<?>> {

        /* JADX INFO: renamed from: e */
        public static final b f8570e = new b();

        public b() {
            super(2);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ThreadContextElement2<?> mo26418invoke(ThreadContextElement2<?> threadContextElement2, CoroutineContext4.b bVar) {
            if (threadContextElement2 != null) {
                return threadContextElement2;
            }
            if (bVar instanceof ThreadContextElement2) {
                return (ThreadContextElement2) bVar;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: c8.J$c */
    /* JADX INFO: compiled from: ThreadContext.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lc8/P;", "state", "Lr6/g$b;", "element", "a", "(Lc8/P;Lr6/g$b;)Lc8/P;"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class c extends Lambda implements Function2<ThreadContext4, CoroutineContext4.b, ThreadContext4> {

        /* JADX INFO: renamed from: e */
        public static final c f8571e = new c();

        public c() {
            super(2);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ThreadContext4 mo26418invoke(ThreadContext4 threadContext4, CoroutineContext4.b bVar) {
            if (bVar instanceof ThreadContextElement2) {
                ThreadContextElement2<?> threadContextElement2 = (ThreadContextElement2) bVar;
                threadContext4.m10354a(threadContextElement2, threadContextElement2.mo7830S(threadContext4.ch.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String));
            }
            return threadContext4;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m10334a(CoroutineContext4 coroutineContext4, Object obj) {
        if (obj == f8565a) {
            return;
        }
        if (obj instanceof ThreadContext4) {
            ((ThreadContext4) obj).m10355b(coroutineContext4);
            return;
        }
        Object objFold = coroutineContext4.fold(null, f8567c);
        Intrinsics.m19857d(objFold, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        ((ThreadContextElement2) objFold).mo7831v0(coroutineContext4, obj);
    }

    /* JADX INFO: renamed from: b */
    public static final Object m10335b(CoroutineContext4 coroutineContext4) {
        Object objFold = coroutineContext4.fold(0, f8566b);
        Intrinsics.m19856c(objFold);
        return objFold;
    }

    /* JADX INFO: renamed from: c */
    public static final Object m10336c(CoroutineContext4 coroutineContext4, Object obj) {
        if (obj == null) {
            obj = m10335b(coroutineContext4);
        }
        if (obj == 0) {
            return f8565a;
        }
        if (obj instanceof Integer) {
            return coroutineContext4.fold(new ThreadContext4(coroutineContext4, ((Number) obj).intValue()), f8568d);
        }
        Intrinsics.m19857d(obj, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        return ((ThreadContextElement2) obj).mo7830S(coroutineContext4);
    }
}
