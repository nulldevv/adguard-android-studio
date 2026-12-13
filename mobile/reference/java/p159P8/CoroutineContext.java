package p159P8;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p378j7.Continuation;
import p378j7.ContinuationInterceptor;
import p378j7.CoroutineContext4;
import p378j7.CoroutineContextImpl4;
import p400l7.CoroutineStackFrame;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref4;

/* JADX INFO: renamed from: P8.C, reason: use source file name */
/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0006\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0001H\u0002¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a/\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0013*\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001a\u0010\u0017\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0013*\u00020\u0016H\u0080\u0010¢\u0006\u0004\b\u0017\u0010\u0018\"\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u0019*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m34209d2 = {"LP8/G;", "Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, DateTokenConverter.CONVERTER_KEY, "(LP8/G;Lj7/g;)Lj7/g;", "addedContext", "e", "(Lj7/g;Lj7/g;)Lj7/g;", "", "c", "(Lj7/g;)Z", "originalContext", "appendContext", "isNewCoroutine", "a", "(Lj7/g;Lj7/g;Z)Lj7/g;", "Lj7/d;", "", "oldValue", "LP8/K0;", "g", "(Lj7/d;Lj7/g;Ljava/lang/Object;)LP8/K0;", "Ll7/e;", "f", "(Ll7/e;)LP8/K0;", "", "b", "(Lj7/g;)Ljava/lang/String;", "coroutineName", "kotlinx-coroutines-core"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class CoroutineContext {

    /* JADX INFO: renamed from: P8.C$a */
    /* JADX INFO: compiled from: CoroutineContext.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lj7/g;", "result", "Lj7/g$b;", "element", "a", "(Lj7/g;Lj7/g$b;)Lj7/g;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class a extends Lambda implements Function2<CoroutineContext4, CoroutineContext4.b, CoroutineContext4> {

        /* JADX INFO: renamed from: e */
        public static final a f8460e = new a();

        public a() {
            super(2);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CoroutineContext4 mo40893invoke(CoroutineContext4 coroutineContext4, CoroutineContext4.b bVar) {
            return bVar instanceof ThreadContextElement ? coroutineContext4.plus(((ThreadContextElement) bVar).m9820f0()) : coroutineContext4.plus(bVar);
        }
    }

    /* JADX INFO: renamed from: P8.C$b */
    /* JADX INFO: compiled from: CoroutineContext.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lj7/g;", "result", "Lj7/g$b;", "element", "a", "(Lj7/g;Lj7/g$b;)Lj7/g;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class b extends Lambda implements Function2<CoroutineContext4, CoroutineContext4.b, CoroutineContext4> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Ref4<CoroutineContext4> f8461e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f8462i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ref4<CoroutineContext4> ref4, boolean z9) {
            super(2);
            this.f8461e = ref4;
            this.f8462i = z9;
        }

        /* JADX WARN: Type inference failed for: r2v2, types: [T, j7.g] */
        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CoroutineContext4 mo40893invoke(CoroutineContext4 coroutineContext4, CoroutineContext4.b bVar) {
            if (!(bVar instanceof ThreadContextElement)) {
                return coroutineContext4.plus(bVar);
            }
            CoroutineContext4.b bVar2 = this.f8461e.f36707e.get(bVar.getKey());
            if (bVar2 != null) {
                Ref4<CoroutineContext4> ref4 = this.f8461e;
                ref4.f36707e = ref4.f36707e.minusKey(bVar.getKey());
                return coroutineContext4.plus(((ThreadContextElement) bVar).m9819K(bVar2));
            }
            ThreadContextElement threadContextElementM9820f0 = (ThreadContextElement) bVar;
            if (this.f8462i) {
                threadContextElementM9820f0 = threadContextElementM9820f0.m9820f0();
            }
            return coroutineContext4.plus(threadContextElementM9820f0);
        }
    }

    /* JADX INFO: renamed from: P8.C$c */
    /* JADX INFO: compiled from: CoroutineContext.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "result", "Lj7/g$b;", "it", "a", "(ZLj7/g$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class c extends Lambda implements Function2<Boolean, CoroutineContext4.b, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final c f8463e = new c();

        public c() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final Boolean m9831a(boolean z9, CoroutineContext4.b bVar) {
            return Boolean.valueOf(z9 || (bVar instanceof ThreadContextElement));
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Boolean mo40893invoke(Boolean bool, CoroutineContext4.b bVar) {
            return m9831a(bool.booleanValue(), bVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    /* JADX INFO: renamed from: a */
    public static final CoroutineContext4 m9822a(CoroutineContext4 coroutineContext4, CoroutineContext4 coroutineContext5, boolean z9) {
        boolean zM9824c = m9824c(coroutineContext4);
        boolean zM9824c2 = m9824c(coroutineContext5);
        if (!zM9824c && !zM9824c2) {
            return coroutineContext4.plus(coroutineContext5);
        }
        Ref4 ref4 = new Ref4();
        ref4.f36707e = coroutineContext5;
        CoroutineContextImpl4 coroutineContextImpl4 = CoroutineContextImpl4.f36107e;
        CoroutineContext4 coroutineContext6 = (CoroutineContext4) coroutineContext4.fold(coroutineContextImpl4, new b(ref4, z9));
        if (zM9824c2) {
            ref4.f36707e = ((CoroutineContext4) ref4.f36707e).fold(coroutineContextImpl4, a.f8460e);
        }
        return coroutineContext6.plus((CoroutineContext4) ref4.f36707e);
    }

    /* JADX INFO: renamed from: b */
    public static final String m9823b(CoroutineContext4 coroutineContext4) {
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m9824c(CoroutineContext4 coroutineContext4) {
        return ((Boolean) coroutineContext4.fold(Boolean.FALSE, c.f8463e)).booleanValue();
    }

    /* JADX INFO: renamed from: d */
    public static final CoroutineContext4 m9825d(CoroutineScope coroutineScope, CoroutineContext4 coroutineContext4) {
        CoroutineContext4 coroutineContext4M9822a = m9822a(coroutineScope.getCoroutineContext(), coroutineContext4, true);
        return (coroutineContext4M9822a == Dispatchers.m9886a() || coroutineContext4M9822a.get(ContinuationInterceptor.INSTANCE) != null) ? coroutineContext4M9822a : coroutineContext4M9822a.plus(Dispatchers.m9886a());
    }

    /* JADX INFO: renamed from: e */
    public static final CoroutineContext4 m9826e(CoroutineContext4 coroutineContext4, CoroutineContext4 coroutineContext5) {
        return !m9824c(coroutineContext5) ? coroutineContext4.plus(coroutineContext5) : m9822a(coroutineContext4, coroutineContext5, false);
    }

    /* JADX INFO: renamed from: f */
    public static final CoroutineContext2<?> m9827f(CoroutineStackFrame coroutineStackFrame) {
        while (!(coroutineStackFrame instanceof C1724O) && (coroutineStackFrame = coroutineStackFrame.getCallerFrame()) != null) {
            if (coroutineStackFrame instanceof CoroutineContext2) {
                return (CoroutineContext2) coroutineStackFrame;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static final CoroutineContext2<?> m9828g(Continuation<?> continuation, CoroutineContext4 coroutineContext4, Object obj) {
        if (!(continuation instanceof CoroutineStackFrame) || coroutineContext4.get(CoroutineContext3.f8475e) == null) {
            return null;
        }
        CoroutineContext2<?> coroutineContext2M9827f = m9827f((CoroutineStackFrame) continuation);
        if (coroutineContext2M9827f != null) {
            coroutineContext2M9827f.m9857K0(coroutineContext4, obj);
        }
        return coroutineContext2M9827f;
    }
}
