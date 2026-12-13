package p249Y8;

import androidx.concurrent.futures.C3056a;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p159P8.CancellableContinuation2;
import p159P8.CancellableContinuation3;
import p159P8.CancellableContinuationImpl5;
import p159P8.DebugStrings;
import p159P8.Waiter2;
import p209U8.ConcurrentLinkedList;
import p239X8.Select2;
import p323e7.Unit;
import p378j7.Continuation;
import p378j7.CoroutineContext4;
import p389k7.Intrinsics2;
import p389k7.IntrinsicsJvm;
import p400l7.DebugProbes2;
import p488t7.InterfaceC10191o;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: Y8.b, reason: use source file name */
/* JADX INFO: compiled from: Mutex.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\fB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\nJ\u0019\u0010\u000f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0014\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\rJ\u0019\u0010\u0016\u001a\u00020\u00152\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0017RD\u0010\u001f\u001a2\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u000b0\u001a0\u0018j\u0002`\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0013\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070#8\u0002X\u0082\u0004\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006$"}, m34209d2 = {"LY8/b;", "LY8/d;", "LY8/a;", "", "locked", "<init>", "(Z)V", "", "owner", "m", "(Ljava/lang/Object;)Z", "Le7/E;", "a", "(Ljava/lang/Object;Lj7/d;)Ljava/lang/Object;", "q", "b", "(Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "p", "", "r", "(Ljava/lang/Object;)I", "Lkotlin/Function3;", "LX8/b;", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/selects/OnCancellationConstructor;", "h", "Lt7/o;", "onSelectCancellationUnlockConstructor", "n", "()Z", "isLocked", "Lkotlinx/atomicfu/AtomicRef;", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public class Mutex3 extends Semaphore implements Mutex2 {

    /* JADX INFO: renamed from: i */
    public static final AtomicReferenceFieldUpdater f12504i = AtomicReferenceFieldUpdater.newUpdater(Mutex3.class, Object.class, "owner");

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final InterfaceC10191o<Select2<?>, Object, Object, Function1<Throwable, Unit>> onSelectCancellationUnlockConstructor;
    private volatile Object owner;

    /* JADX INFO: renamed from: Y8.b$a */
    /* JADX INFO: compiled from: Mutex.kt */
    @Metadata(m34208d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u001f\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0006H\u0097\u0001¢\u0006\u0004\b\u0010\u0010\u0011J*\u0010\u0015\u001a\u00020\u00022\u0018\u0010\u0014\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u00020\u0012j\u0002`\u0013H\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00022\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0011J$\u0010\u001e\u001a\u00020\u00022\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0096\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ9\u0010#\u001a\u0004\u0018\u00010\u00062\u0006\u0010 \u001a\u00020\u00022\b\u0010!\u001a\u0004\u0018\u00010\u00062\u0014\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0012H\u0016¢\u0006\u0004\b#\u0010$J-\u0010%\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00022\u0014\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0012H\u0016¢\u0006\u0004\b%\u0010&R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010.\u001a\u00020+8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b,\u0010-\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006/"}, m34209d2 = {"LY8/b$a;", "LP8/l;", "Le7/E;", "LP8/M0;", "LP8/m;", "cont", "", "owner", "<init>", "(LY8/b;LP8/m;Ljava/lang/Object;)V", "", "cause", "", "j", "(Ljava/lang/Throwable;)Z", "token", "o", "(Ljava/lang/Object;)V", "Lkotlin/Function1;", "Lkotlinx/coroutines/CompletionHandler;", "handler", DateTokenConverter.CONVERTER_KEY, "(Lkotlin/jvm/functions/Function1;)V", "Le7/o;", "result", "resumeWith", "LU8/C;", "segment", "", "index", "b", "(LU8/C;I)V", "value", "idempotent", "onCancellation", "c", "(Le7/E;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "a", "(Le7/E;Lkotlin/jvm/functions/Function1;)V", "e", "LP8/m;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/Object;", "Lj7/g;", "getContext", "()Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
    public final class a implements CancellableContinuation2<Unit>, Waiter2 {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final CancellableContinuationImpl5<Unit> cont;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final Object owner;

        /* JADX INFO: renamed from: Y8.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Mutex.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
        public static final class C11015a extends Lambda implements Function1<Throwable, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Mutex3 f12509e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ a f12510i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C11015a(Mutex3 mutex3, a aVar) {
                super(1);
                this.f12509e = mutex3;
                this.f12510i = aVar;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                this.f12509e.mo13910b(this.f12510i.owner);
            }
        }

        /* JADX INFO: renamed from: Y8.b$a$b */
        /* JADX INFO: compiled from: Mutex.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
        public static final class b extends Lambda implements Function1<Throwable, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Mutex3 f12511e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ a f12512i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Mutex3 mutex3, a aVar) {
                super(1);
                this.f12511e = mutex3;
                this.f12512i = aVar;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                Mutex3.f12504i.set(this.f12511e, this.f12512i.owner);
                this.f12511e.mo13910b(this.f12512i.owner);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(CancellableContinuationImpl5<? super Unit> cancellableContinuationImpl5, Object obj) {
            this.cont = cancellableContinuationImpl5;
            this.owner = obj;
        }

        @Override // p159P8.CancellableContinuation2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo9963h(Unit value, Function1<? super Throwable, Unit> onCancellation) {
            Mutex3.f12504i.set(Mutex3.this, this.owner);
            this.cont.mo9963h(value, new C11015a(Mutex3.this, this));
        }

        @Override // p159P8.Waiter2
        /* JADX INFO: renamed from: b */
        public void mo9869b(ConcurrentLinkedList<?> segment, int index) {
            this.cont.mo9869b(segment, index);
        }

        @Override // p159P8.CancellableContinuation2
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Object mo9962e(Unit value, Object idempotent, Function1<? super Throwable, Unit> onCancellation) {
            Object objMo9962e = this.cont.mo9962e(value, idempotent, new b(Mutex3.this, this));
            if (objMo9962e != null) {
                Mutex3.f12504i.set(Mutex3.this, this.owner);
            }
            return objMo9962e;
        }

        @Override // p159P8.CancellableContinuation2
        /* JADX INFO: renamed from: d */
        public void mo9961d(Function1<? super Throwable, Unit> handler) {
            this.cont.mo9961d(handler);
        }

        @Override // p378j7.Continuation
        public CoroutineContext4 getContext() {
            return this.cont.getContext();
        }

        @Override // p159P8.CancellableContinuation2
        /* JADX INFO: renamed from: j */
        public boolean mo9964j(Throwable cause) {
            return this.cont.mo9964j(cause);
        }

        @Override // p159P8.CancellableContinuation2
        /* JADX INFO: renamed from: o */
        public void mo9965o(Object token) {
            this.cont.mo9965o(token);
        }

        @Override // p378j7.Continuation
        public void resumeWith(Object result) {
            this.cont.resumeWith(result);
        }
    }

    /* JADX INFO: renamed from: Y8.b$b */
    /* JADX INFO: compiled from: Mutex.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LX8/b;", "<anonymous parameter 0>", "", "owner", "<anonymous parameter 2>", "Lkotlin/Function1;", "", "Le7/E;", "a", "(LX8/b;Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/jvm/functions/Function1;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class b extends Lambda implements InterfaceC10191o<Select2<?>, Object, Object, Function1<? super Throwable, ? extends Unit>> {

        /* JADX INFO: renamed from: Y8.b$b$a */
        /* JADX INFO: compiled from: Mutex.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
        public static final class a extends Lambda implements Function1<Throwable, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Mutex3 f12514e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Object f12515i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Mutex3 mutex3, Object obj) {
                super(1);
                this.f12514e = mutex3;
                this.f12515i = obj;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                this.f12514e.mo13910b(this.f12515i);
            }
        }

        public b() {
            super(3);
        }

        @Override // p488t7.InterfaceC10191o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Function1<Throwable, Unit> invoke(Select2<?> select2, Object obj, Object obj2) {
            return new a(Mutex3.this, obj);
        }
    }

    public Mutex3(boolean z9) {
        super(1, z9 ? 1 : 0);
        this.owner = z9 ? null : Mutex4.f12516a;
        this.onSelectCancellationUnlockConstructor = new b();
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ Object m13912o(Mutex3 mutex3, Object obj, Continuation<? super Unit> continuation) {
        if (mutex3.m13916q(obj)) {
            return Unit.f31232a;
        }
        Object objM13915p = mutex3.m13915p(obj, continuation);
        return objM13915p == Intrinsics2.m33856d() ? objM13915p : Unit.f31232a;
    }

    @Override // p249Y8.Mutex2
    /* JADX INFO: renamed from: a */
    public Object mo13909a(Object obj, Continuation<? super Unit> continuation) {
        return m13912o(this, obj, continuation);
    }

    @Override // p249Y8.Mutex2
    /* JADX INFO: renamed from: b */
    public void mo13910b(Object owner) {
        while (m13914n()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f12504i;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != Mutex4.f12516a) {
                if (obj != owner && owner != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj + ", but " + owner + " is expected").toString());
                }
                if (C3056a.m14866a(atomicReferenceFieldUpdater, this, obj, Mutex4.f12516a)) {
                    m13929h();
                    return;
                }
            }
        }
        throw new IllegalStateException("This mutex is not locked".toString());
    }

    /* JADX INFO: renamed from: m */
    public boolean m13913m(Object owner) {
        while (m13914n()) {
            Object obj = f12504i.get(this);
            if (obj != Mutex4.f12516a) {
                return obj == owner;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public boolean m13914n() {
        return m13928g() == 0;
    }

    /* JADX INFO: renamed from: p */
    public final Object m13915p(Object obj, Continuation<? super Unit> continuation) {
        CancellableContinuationImpl5 cancellableContinuationImpl5M10009b = CancellableContinuation3.m10009b(IntrinsicsJvm.m33855c(continuation));
        try {
            m13924c(new a(cancellableContinuationImpl5M10009b, obj));
            Object objM9992w = cancellableContinuationImpl5M10009b.m9992w();
            if (objM9992w == Intrinsics2.m33856d()) {
                DebugProbes2.m34396c(continuation);
            }
            return objM9992w == Intrinsics2.m33856d() ? objM9992w : Unit.f31232a;
        } catch (Throwable th) {
            cancellableContinuationImpl5M10009b.m9975I();
            throw th;
        }
    }

    /* JADX INFO: renamed from: q */
    public boolean m13916q(Object owner) {
        int iM13917r = m13917r(owner);
        if (iM13917r == 0) {
            return true;
        }
        if (iM13917r == 1) {
            return false;
        }
        if (iM13917r != 2) {
            throw new IllegalStateException("unexpected".toString());
        }
        throw new IllegalStateException(("This mutex is already locked by the specified owner: " + owner).toString());
    }

    /* JADX INFO: renamed from: r */
    public final int m13917r(Object owner) {
        while (!m13930i()) {
            if (owner == null) {
                return 1;
            }
            if (m13913m(owner)) {
                return 2;
            }
            if (m13914n()) {
                return 1;
            }
        }
        f12504i.set(this, owner);
        return 0;
    }

    public String toString() {
        return "Mutex@" + DebugStrings.m9853b(this) + "[isLocked=" + m13914n() + ",owner=" + f12504i.get(this) + ']';
    }
}
