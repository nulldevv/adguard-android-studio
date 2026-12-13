package p318g8;

import androidx.concurrent.futures.C2335a;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p016B6.InterfaceC0121o;
import p215X7.CancellableContinuation2;
import p215X7.CancellableContinuation3;
import p215X7.CancellableContinuationImpl5;
import p215X7.DebugStrings;
import p215X7.Waiter2;
import p267c8.ConcurrentLinkedList;
import p308f8.Select2;
import p376m6.Unit;
import p426r6.Continuation;
import p426r6.CoroutineContext4;
import p436s6.Intrinsics3;
import p436s6.IntrinsicsJvm;
import p446t6.DebugProbes2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: g8.b, reason: use source file name */
/* JADX INFO: compiled from: Mutex.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u000fB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\nJ\u0019\u0010\u000f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0014\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\rJ\u0019\u0010\u0016\u001a\u00020\u00152\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0017RD\u0010\u001f\u001a2\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u000b0\u001a0\u0018j\u0002`\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0013\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070#8\u0002X\u0082\u0004\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006$"}, m19802d2 = {"Lg8/b;", "Lg8/d;", "Lg8/a;", "", "locked", "<init>", "(Z)V", "", "owner", "m", "(Ljava/lang/Object;)Z", "Lm6/E;", "b", "(Ljava/lang/Object;Lr6/d;)Ljava/lang/Object;", "q", "a", "(Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "p", "", "r", "(Ljava/lang/Object;)I", "Lkotlin/Function3;", "Lf8/b;", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/selects/OnCancellationConstructor;", "h", "LB6/o;", "onSelectCancellationUnlockConstructor", "n", "()Z", "isLocked", "Lkotlinx/atomicfu/AtomicRef;", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public class Mutex4 extends Semaphore implements Mutex3 {

    /* JADX INFO: renamed from: i */
    public static final AtomicReferenceFieldUpdater f13594i = AtomicReferenceFieldUpdater.newUpdater(Mutex4.class, Object.class, "owner");

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final InterfaceC0121o<Select2<?>, Object, Object, Function1<Throwable, Unit>> onSelectCancellationUnlockConstructor;
    private volatile Object owner;

    /* JADX INFO: renamed from: g8.b$a */
    /* JADX INFO: compiled from: Mutex.kt */
    @Metadata(m19801d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u001f\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0006H\u0097\u0001¢\u0006\u0004\b\u0010\u0010\u0011J*\u0010\u0015\u001a\u00020\u00022\u0018\u0010\u0014\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u00020\u0012j\u0002`\u0013H\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00022\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0011J$\u0010\u001e\u001a\u00020\u00022\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0096\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ9\u0010#\u001a\u0004\u0018\u00010\u00062\u0006\u0010 \u001a\u00020\u00022\b\u0010!\u001a\u0004\u0018\u00010\u00062\u0014\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0012H\u0016¢\u0006\u0004\b#\u0010$J-\u0010%\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00022\u0014\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0012H\u0016¢\u0006\u0004\b%\u0010&R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010'R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020*8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b+\u0010,\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006."}, m19802d2 = {"Lg8/b$a;", "LX7/l;", "Lm6/E;", "LX7/M0;", "LX7/m;", "cont", "", "owner", "<init>", "(Lg8/b;LX7/m;Ljava/lang/Object;)V", "", "cause", "", "j", "(Ljava/lang/Throwable;)Z", "token", "p", "(Ljava/lang/Object;)V", "Lkotlin/Function1;", "Lkotlinx/coroutines/CompletionHandler;", "handler", "b", "(Lkotlin/jvm/functions/Function1;)V", "Lm6/o;", "result", "resumeWith", "Lc8/C;", "segment", "", "index", DateTokenConverter.CONVERTER_KEY, "(Lc8/C;I)V", "value", "idempotent", "onCancellation", "e", "(Lm6/E;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "a", "(Lm6/E;Lkotlin/jvm/functions/Function1;)V", "LX7/m;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/Object;", "Lr6/g;", "getContext", "()Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
    public final class a implements CancellableContinuation2<Unit>, Waiter2 {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final CancellableContinuationImpl5<Unit> cont;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final Object owner;

        /* JADX INFO: renamed from: g8.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Mutex.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
        public static final class C7802a extends Lambda implements Function1<Throwable, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Mutex4 f13599e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ a f13600i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7802a(Mutex4 mutex4, a aVar) {
                super(1);
                this.f13599e = mutex4;
                this.f13600i = aVar;
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                this.f13599e.mo15213a(this.f13600i.owner);
            }
        }

        /* JADX INFO: renamed from: g8.b$a$b */
        /* JADX INFO: compiled from: Mutex.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
        public static final class b extends Lambda implements Function1<Throwable, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Mutex4 f13601e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ a f13602i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Mutex4 mutex4, a aVar) {
                super(1);
                this.f13601e = mutex4;
                this.f13602i = aVar;
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                Mutex4.f13594i.set(this.f13601e, this.f13602i.owner);
                this.f13601e.mo15213a(this.f13602i.owner);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(CancellableContinuationImpl5<? super Unit> cancellableContinuationImpl5, Object obj) {
            this.cont = cancellableContinuationImpl5;
            this.owner = obj;
        }

        @Override // p215X7.CancellableContinuation2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo7952h(Unit value, Function1<? super Throwable, Unit> onCancellation) {
            Mutex4.f13594i.set(Mutex4.this, this.owner);
            this.cont.mo7952h(value, new C7802a(Mutex4.this, this));
        }

        @Override // p215X7.CancellableContinuation2
        /* JADX INFO: renamed from: b */
        public void mo7950b(Function1<? super Throwable, Unit> handler) {
            this.cont.mo7950b(handler);
        }

        @Override // p215X7.Waiter2
        /* JADX INFO: renamed from: d */
        public void mo7858d(ConcurrentLinkedList<?> segment, int index) {
            this.cont.mo7858d(segment, index);
        }

        @Override // p215X7.CancellableContinuation2
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Object mo7951c(Unit value, Object idempotent, Function1<? super Throwable, Unit> onCancellation) {
            Object objMo7951c = this.cont.mo7951c(value, idempotent, new b(Mutex4.this, this));
            if (objMo7951c != null) {
                Mutex4.f13594i.set(Mutex4.this, this.owner);
            }
            return objMo7951c;
        }

        @Override // p426r6.Continuation
        public CoroutineContext4 getContext() {
            return this.cont.getContext();
        }

        @Override // p215X7.CancellableContinuation2
        /* JADX INFO: renamed from: j */
        public boolean mo7953j(Throwable cause) {
            return this.cont.mo7953j(cause);
        }

        @Override // p215X7.CancellableContinuation2
        /* JADX INFO: renamed from: p */
        public void mo7954p(Object token) {
            this.cont.mo7954p(token);
        }

        @Override // p426r6.Continuation
        public void resumeWith(Object result) {
            this.cont.resumeWith(result);
        }
    }

    /* JADX INFO: renamed from: g8.b$b */
    /* JADX INFO: compiled from: Mutex.kt */
    @Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\b\u0010\t"}, m19802d2 = {"Lf8/b;", "<anonymous parameter 0>", "", "owner", "<anonymous parameter 2>", "Lkotlin/Function1;", "", "Lm6/E;", "a", "(Lf8/b;Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/jvm/functions/Function1;"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class b extends Lambda implements InterfaceC0121o<Select2<?>, Object, Object, Function1<? super Throwable, ? extends Unit>> {

        /* JADX INFO: renamed from: g8.b$b$a */
        /* JADX INFO: compiled from: Mutex.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
        public static final class a extends Lambda implements Function1<Throwable, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Mutex4 f13604e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Object f13605i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Mutex4 mutex4, Object obj) {
                super(1);
                this.f13604e = mutex4;
                this.f13605i = obj;
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                this.f13604e.mo15213a(this.f13605i);
            }
        }

        public b() {
            super(3);
        }

        @Override // p016B6.InterfaceC0121o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Function1<Throwable, Unit> invoke(Select2<?> select2, Object obj, Object obj2) {
            return new a(Mutex4.this, obj);
        }
    }

    public Mutex4(boolean z9) {
        super(1, z9 ? 1 : 0);
        this.owner = z9 ? null : Mutex5.f13606a;
        this.onSelectCancellationUnlockConstructor = new b();
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ Object m15216o(Mutex4 mutex4, Object obj, Continuation<? super Unit> continuation) {
        if (mutex4.m15220q(obj)) {
            return Unit.f18551a;
        }
        Object objM15219p = mutex4.m15219p(obj, continuation);
        return objM15219p == Intrinsics3.m23916d() ? objM15219p : Unit.f18551a;
    }

    @Override // p318g8.Mutex3
    /* JADX INFO: renamed from: a */
    public void mo15213a(Object owner) {
        while (m15218n()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13594i;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != Mutex5.f13606a) {
                if (obj != owner && owner != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj + ", but " + owner + " is expected").toString());
                }
                if (C2335a.m9216a(atomicReferenceFieldUpdater, this, obj, Mutex5.f13606a)) {
                    m15233h();
                    return;
                }
            }
        }
        throw new IllegalStateException("This mutex is not locked".toString());
    }

    @Override // p318g8.Mutex3
    /* JADX INFO: renamed from: b */
    public Object mo15214b(Object obj, Continuation<? super Unit> continuation) {
        return m15216o(this, obj, continuation);
    }

    /* JADX INFO: renamed from: m */
    public boolean m15217m(Object owner) {
        while (m15218n()) {
            Object obj = f13594i.get(this);
            if (obj != Mutex5.f13606a) {
                return obj == owner;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public boolean m15218n() {
        return m15232g() == 0;
    }

    /* JADX INFO: renamed from: p */
    public final Object m15219p(Object obj, Continuation<? super Unit> continuation) {
        CancellableContinuationImpl5 cancellableContinuationImpl5M7998b = CancellableContinuation3.m7998b(IntrinsicsJvm.m23915c(continuation));
        try {
            m15228c(new a(cancellableContinuationImpl5M7998b, obj));
            Object objM7981w = cancellableContinuationImpl5M7998b.m7981w();
            if (objM7981w == Intrinsics3.m23916d()) {
                DebugProbes2.m24795c(continuation);
            }
            return objM7981w == Intrinsics3.m23916d() ? objM7981w : Unit.f18551a;
        } catch (Throwable th) {
            cancellableContinuationImpl5M7998b.m7964I();
            throw th;
        }
    }

    /* JADX INFO: renamed from: q */
    public boolean m15220q(Object owner) {
        int iM15221r = m15221r(owner);
        if (iM15221r == 0) {
            return true;
        }
        if (iM15221r == 1) {
            return false;
        }
        if (iM15221r != 2) {
            throw new IllegalStateException("unexpected".toString());
        }
        throw new IllegalStateException(("This mutex is already locked by the specified owner: " + owner).toString());
    }

    /* JADX INFO: renamed from: r */
    public final int m15221r(Object owner) {
        while (!m15234i()) {
            if (owner == null) {
                return 1;
            }
            if (m15217m(owner)) {
                return 2;
            }
            if (m15218n()) {
                return 1;
            }
        }
        f13594i.set(this, owner);
        return 0;
    }

    public String toString() {
        return "Mutex@" + DebugStrings.m7842b(this) + "[isLocked=" + m15218n() + ",owner=" + f13594i.get(this) + ']';
    }
}
