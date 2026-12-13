package p215X7;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p426r6.Continuation;
import p426r6.ContinuationInterceptor;
import p426r6.CoroutineContext4;
import p426r6.CoroutineContextImpl4;
import p446t6.CoroutineStackFrame;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Ref3;

/* JADX INFO: renamed from: X7.C, reason: use source file name */
/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0006\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0001H\u0002¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a/\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0013*\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001a\u0010\u0017\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0013*\u00020\u0016H\u0080\u0010¢\u0006\u0004\b\u0017\u0010\u0018\"\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u0019*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m19802d2 = {"LX7/G;", "Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, DateTokenConverter.CONVERTER_KEY, "(LX7/G;Lr6/g;)Lr6/g;", "addedContext", "e", "(Lr6/g;Lr6/g;)Lr6/g;", "", "c", "(Lr6/g;)Z", "originalContext", "appendContext", "isNewCoroutine", "a", "(Lr6/g;Lr6/g;Z)Lr6/g;", "Lr6/d;", "", "oldValue", "LX7/K0;", "g", "(Lr6/d;Lr6/g;Ljava/lang/Object;)LX7/K0;", "Lt6/e;", "f", "(Lt6/e;)LX7/K0;", "", "b", "(Lr6/g;)Ljava/lang/String;", "coroutineName", "kotlinx-coroutines-core"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class CoroutineContext {

    /* JADX INFO: renamed from: X7.C$a */
    /* JADX INFO: compiled from: CoroutineContext.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lr6/g;", "result", "Lr6/g$b;", "element", "a", "(Lr6/g;Lr6/g$b;)Lr6/g;"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class a extends Lambda implements Function2<CoroutineContext4, CoroutineContext4.b, CoroutineContext4> {

        /* JADX INFO: renamed from: e */
        public static final a f6407e = new a();

        public a() {
            super(2);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CoroutineContext4 mo26418invoke(CoroutineContext4 coroutineContext4, CoroutineContext4.b bVar) {
            return bVar instanceof ThreadContextElement ? coroutineContext4.plus(((ThreadContextElement) bVar).m7808W()) : coroutineContext4.plus(bVar);
        }
    }

    /* JADX INFO: renamed from: X7.C$b */
    /* JADX INFO: compiled from: CoroutineContext.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lr6/g;", "result", "Lr6/g$b;", "element", "a", "(Lr6/g;Lr6/g$b;)Lr6/g;"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class b extends Lambda implements Function2<CoroutineContext4, CoroutineContext4.b, CoroutineContext4> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Ref3<CoroutineContext4> f6408e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f6409i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ref3<CoroutineContext4> ref3, boolean z9) {
            super(2);
            this.f6408e = ref3;
            this.f6409i = z9;
        }

        /* JADX WARN: Type inference failed for: r2v2, types: [T, r6.g] */
        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CoroutineContext4 mo26418invoke(CoroutineContext4 coroutineContext4, CoroutineContext4.b bVar) {
            if (!(bVar instanceof ThreadContextElement)) {
                return coroutineContext4.plus(bVar);
            }
            CoroutineContext4.b bVar2 = this.f6408e.f16745e.get(bVar.getKey());
            if (bVar2 != null) {
                Ref3<CoroutineContext4> ref3 = this.f6408e;
                ref3.f16745e = ref3.f16745e.minusKey(bVar.getKey());
                return coroutineContext4.plus(((ThreadContextElement) bVar).m7809m(bVar2));
            }
            ThreadContextElement threadContextElementM7808W = (ThreadContextElement) bVar;
            if (this.f6409i) {
                threadContextElementM7808W = threadContextElementM7808W.m7808W();
            }
            return coroutineContext4.plus(threadContextElementM7808W);
        }
    }

    /* JADX INFO: renamed from: X7.C$c */
    /* JADX INFO: compiled from: CoroutineContext.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "result", "Lr6/g$b;", "it", "a", "(ZLr6/g$b;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class c extends Lambda implements Function2<Boolean, CoroutineContext4.b, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final c f6410e = new c();

        public c() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final Boolean m7820a(boolean z9, CoroutineContext4.b bVar) {
            return Boolean.valueOf(z9 || (bVar instanceof ThreadContextElement));
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Boolean mo26418invoke(Boolean bool, CoroutineContext4.b bVar) {
            return m7820a(bool.booleanValue(), bVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    /* JADX INFO: renamed from: a */
    public static final CoroutineContext4 m7811a(CoroutineContext4 coroutineContext4, CoroutineContext4 coroutineContext5, boolean z9) {
        boolean zM7813c = m7813c(coroutineContext4);
        boolean zM7813c2 = m7813c(coroutineContext5);
        if (!zM7813c && !zM7813c2) {
            return coroutineContext4.plus(coroutineContext5);
        }
        Ref3 ref3 = new Ref3();
        ref3.f16745e = coroutineContext5;
        CoroutineContextImpl4 coroutineContextImpl4 = CoroutineContextImpl4.f20125e;
        CoroutineContext4 coroutineContext6 = (CoroutineContext4) coroutineContext4.fold(coroutineContextImpl4, new b(ref3, z9));
        if (zM7813c2) {
            ref3.f16745e = ((CoroutineContext4) ref3.f16745e).fold(coroutineContextImpl4, a.f6407e);
        }
        return coroutineContext6.plus((CoroutineContext4) ref3.f16745e);
    }

    /* JADX INFO: renamed from: b */
    public static final String m7812b(CoroutineContext4 coroutineContext4) {
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m7813c(CoroutineContext4 coroutineContext4) {
        return ((Boolean) coroutineContext4.fold(Boolean.FALSE, c.f6410e)).booleanValue();
    }

    /* JADX INFO: renamed from: d */
    public static final CoroutineContext4 m7814d(CoroutineScope coroutineScope, CoroutineContext4 coroutineContext4) {
        CoroutineContext4 coroutineContext4M7811a = m7811a(coroutineScope.getCoroutineContext(), coroutineContext4, true);
        return (coroutineContext4M7811a == Dispatchers.m7875a() || coroutineContext4M7811a.get(ContinuationInterceptor.INSTANCE) != null) ? coroutineContext4M7811a : coroutineContext4M7811a.plus(Dispatchers.m7875a());
    }

    /* JADX INFO: renamed from: e */
    public static final CoroutineContext4 m7815e(CoroutineContext4 coroutineContext4, CoroutineContext4 coroutineContext5) {
        return !m7813c(coroutineContext5) ? coroutineContext4.plus(coroutineContext5) : m7811a(coroutineContext4, coroutineContext5, false);
    }

    /* JADX INFO: renamed from: f */
    public static final CoroutineContext2<?> m7816f(CoroutineStackFrame coroutineStackFrame) {
        while (!(coroutineStackFrame instanceof C1799O) && (coroutineStackFrame = coroutineStackFrame.getCallerFrame()) != null) {
            if (coroutineStackFrame instanceof CoroutineContext2) {
                return (CoroutineContext2) coroutineStackFrame;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static final CoroutineContext2<?> m7817g(Continuation<?> continuation, CoroutineContext4 coroutineContext4, Object obj) {
        if (!(continuation instanceof CoroutineStackFrame) || coroutineContext4.get(CoroutineContext3.f6422e) == null) {
            return null;
        }
        CoroutineContext2<?> coroutineContext2M7816f = m7816f((CoroutineStackFrame) continuation);
        if (coroutineContext2M7816f != null) {
            coroutineContext2M7816f.m7846K0(coroutineContext4, obj);
        }
        return coroutineContext2M7816f;
    }
}
