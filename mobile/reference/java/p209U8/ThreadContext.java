package p209U8;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p159P8.ThreadContextElement2;
import p378j7.CoroutineContext4;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: U8.J, reason: use source file name */
/* JADX INFO: compiled from: ThreadContext.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\u000e\u001a\u00020\f8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\n\u0010\r\"*\u0010\u0012\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011\"2\u0010\u0014\u001a \u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u0013\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00130\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011\"&\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00150\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0011¨\u0006\u0018"}, m34209d2 = {"Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "b", "(Lj7/g;)Ljava/lang/Object;", "countOrElement", "c", "(Lj7/g;Ljava/lang/Object;)Ljava/lang/Object;", "oldState", "Le7/E;", "a", "(Lj7/g;Ljava/lang/Object;)V", "LU8/F;", "LU8/F;", "NO_THREAD_ELEMENTS", "Lkotlin/Function2;", "Lj7/g$b;", "Lkotlin/jvm/functions/Function2;", "countAll", "LP8/G0;", "findOne", "LU8/P;", DateTokenConverter.CONVERTER_KEY, "updateState", "kotlinx-coroutines-core"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class ThreadContext {

    /* JADX INFO: renamed from: a */
    public static final Symbol f10488a = new Symbol("NO_THREAD_ELEMENTS");

    /* JADX INFO: renamed from: b */
    public static final Function2<Object, CoroutineContext4.b, Object> f10489b = a.f10492e;

    /* JADX INFO: renamed from: c */
    public static final Function2<ThreadContextElement2<?>, CoroutineContext4.b, ThreadContextElement2<?>> f10490c = b.f10493e;

    /* JADX INFO: renamed from: d */
    public static final Function2<ThreadContext4, CoroutineContext4.b, ThreadContext4> f10491d = c.f10494e;

    /* JADX INFO: renamed from: U8.J$a */
    /* JADX INFO: compiled from: ThreadContext.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "countOrElement", "Lj7/g$b;", "element", "a", "(Ljava/lang/Object;Lj7/g$b;)Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class a extends Lambda implements Function2<Object, CoroutineContext4.b, Object> {

        /* JADX INFO: renamed from: e */
        public static final a f10492e = new a();

        public a() {
            super(2);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object mo40893invoke(Object obj, CoroutineContext4.b bVar) {
            if (!(bVar instanceof ThreadContextElement2)) {
                return obj;
            }
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            int iIntValue = num != null ? num.intValue() : 1;
            return iIntValue == 0 ? bVar : Integer.valueOf(iIntValue + 1);
        }
    }

    /* JADX INFO: renamed from: U8.J$b */
    /* JADX INFO: compiled from: ThreadContext.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00002\f\u0010\u0001\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LP8/G0;", "found", "Lj7/g$b;", "element", "a", "(LP8/G0;Lj7/g$b;)LP8/G0;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class b extends Lambda implements Function2<ThreadContextElement2<?>, CoroutineContext4.b, ThreadContextElement2<?>> {

        /* JADX INFO: renamed from: e */
        public static final b f10493e = new b();

        public b() {
            super(2);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ThreadContextElement2<?> mo40893invoke(ThreadContextElement2<?> threadContextElement2, CoroutineContext4.b bVar) {
            if (threadContextElement2 != null) {
                return threadContextElement2;
            }
            if (bVar instanceof ThreadContextElement2) {
                return (ThreadContextElement2) bVar;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: U8.J$c */
    /* JADX INFO: compiled from: ThreadContext.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LU8/P;", "state", "Lj7/g$b;", "element", "a", "(LU8/P;Lj7/g$b;)LU8/P;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class c extends Lambda implements Function2<ThreadContext4, CoroutineContext4.b, ThreadContext4> {

        /* JADX INFO: renamed from: e */
        public static final c f10494e = new c();

        public c() {
            super(2);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ThreadContext4 mo40893invoke(ThreadContext4 threadContext4, CoroutineContext4.b bVar) {
            if (bVar instanceof ThreadContextElement2) {
                ThreadContextElement2<?> threadContextElement2 = (ThreadContextElement2) bVar;
                threadContext4.m11932a(threadContextElement2, threadContextElement2.mo9841p(threadContext4.ch.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String));
            }
            return threadContext4;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m11912a(CoroutineContext4 coroutineContext4, Object obj) {
        if (obj == f10488a) {
            return;
        }
        if (obj instanceof ThreadContext4) {
            ((ThreadContext4) obj).m11933b(coroutineContext4);
            return;
        }
        Object objFold = coroutineContext4.fold(null, f10490c);
        Intrinsics3.m34265e(objFold, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        ((ThreadContextElement2) objFold).mo9842s0(coroutineContext4, obj);
    }

    /* JADX INFO: renamed from: b */
    public static final Object m11913b(CoroutineContext4 coroutineContext4) {
        Object objFold = coroutineContext4.fold(0, f10489b);
        Intrinsics3.m34264d(objFold);
        return objFold;
    }

    /* JADX INFO: renamed from: c */
    public static final Object m11914c(CoroutineContext4 coroutineContext4, Object obj) {
        if (obj == null) {
            obj = m11913b(coroutineContext4);
        }
        if (obj == 0) {
            return f10488a;
        }
        if (obj instanceof Integer) {
            return coroutineContext4.fold(new ThreadContext4(coroutineContext4, ((Number) obj).intValue()), f10491d);
        }
        Intrinsics3.m34265e(obj, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        return ((ThreadContextElement2) obj).mo9841p(coroutineContext4);
    }
}
