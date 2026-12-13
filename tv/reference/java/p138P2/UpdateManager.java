package p138P2;

import java.util.concurrent.ConcurrentHashMap;
import p016B6.InterfaceC0107a;
import p372m2.CacheExpire;
import p376m6.Unit;
import p402p2.Threading;
import p412q2.BusType;
import p412q2.Butler;
import p412q2.SimpleButler;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: P2.c, reason: use source file name */
/* JADX INFO: compiled from: UpdateManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001:\u0001\u000fB\u001d\b\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0017\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00040\u0014¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0019R \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001c¨\u0006\u001e"}, m19802d2 = {"LP2/c;", "", "Lkotlin/Function0;", "Lq2/c;", "Lm6/E;", "createButler", "<init>", "(LB6/a;)V", "Lp2/M;", "threading", "(Lp2/M;)V", "", "id", "LP2/b;", "updater", "b", "(Ljava/lang/String;LP2/b;)V", "", "a", "(Ljava/lang/String;)Z", "Lkotlin/Function1;", "LP2/d;", "stateListener", "c", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "LB6/a;", "Ljava/util/concurrent/ConcurrentHashMap;", "LP2/c$b;", "Ljava/util/concurrent/ConcurrentHashMap;", "handlers", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class UpdateManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC0107a<Butler<Unit>> createButler;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ConcurrentHashMap<String, b> handlers;

    /* JADX INFO: renamed from: P2.c$a */
    /* JADX INFO: compiled from: UpdateManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lq2/c;", "Lm6/E;", "a", "()Lq2/c;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<Butler<Unit>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Threading f4294e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Threading threading) {
            super(0);
            this.f4294e = threading;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Butler<Unit> invoke() {
            return new Butler<>(this.f4294e, CacheExpire.c.f18369b, BusType.Default);
        }
    }

    /* JADX INFO: renamed from: P2.c$b */
    /* JADX INFO: compiled from: UpdateManager.kt */
    @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001BA\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012*\u0010\t\u001a&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\r\u001a\u00020\u00032\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R8\u0010\t\u001a&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0004\u0012\u00020\u00030\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011¨\u0006\u0012"}, m19802d2 = {"LP2/c$b;", "", "Lq2/c;", "Lm6/E;", "butler", "Lkotlin/Function2;", "Lkotlin/Function1;", "LP2/d;", "Lkotlin/Function0;", "updatePayload", "<init>", "(Lq2/c;Lkotlin/jvm/functions/Function2;)V", "stateListener", "b", "(Lkotlin/jvm/functions/Function1;)V", "a", "Lq2/c;", "Lkotlin/jvm/functions/Function2;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Butler<Unit> butler;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Function2<Function1<? super UpdateState, Unit>, InterfaceC0107a<Unit>, Unit> updatePayload;

        /* JADX INFO: renamed from: P2.c$b$a */
        /* JADX INFO: compiled from: UpdateManager.kt */
        @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lq2/d;", "Lm6/E;", "LP2/d;", "a", "(Lq2/d;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SimpleButler<Unit, UpdateState>, Unit> {

            /* JADX INFO: renamed from: P2.c$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: UpdateManager.kt */
            @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
            public /* synthetic */ class C7707a extends FunctionReferenceImpl implements Function1<UpdateState, Unit> {
                public C7707a(Object obj) {
                    super(1, obj, SimpleButler.class, "post", "post(Ljava/lang/Object;)V", 0);
                }

                @Override // p522kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(UpdateState updateState) {
                    m5081t(updateState);
                    return Unit.f18551a;
                }

                /* JADX INFO: renamed from: t */
                public final void m5081t(UpdateState p9) {
                    Intrinsics.m19859f(p9, "p0");
                    ((SimpleButler) this.receiver).m23349g(p9);
                }
            }

            /* JADX INFO: renamed from: P2.c$b$a$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: UpdateManager.kt */
            @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
            public /* synthetic */ class C7708b extends FunctionReferenceImpl implements InterfaceC0107a<Unit> {
                public C7708b(Object obj) {
                    super(0, obj, SimpleButler.class, "finishAndCache", "finishAndCache()V", 0);
                }

                @Override // p016B6.InterfaceC0107a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f18551a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ((SimpleButler) this.receiver).m23346c();
                }
            }

            public a() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m5080a(SimpleButler<Unit, UpdateState> processData) {
                Intrinsics.m19859f(processData, "$this$processData");
                b.this.updatePayload.mo26418invoke(new C7707a(processData), new C7708b(processData));
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SimpleButler<Unit, UpdateState> simpleButler) {
                m5080a(simpleButler);
                return Unit.f18551a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(Butler<Unit> butler, Function2<? super Function1<? super UpdateState, Unit>, ? super InterfaceC0107a<Unit>, Unit> updatePayload) {
            Intrinsics.m19859f(butler, "butler");
            Intrinsics.m19859f(updatePayload, "updatePayload");
            this.butler = butler;
            this.updatePayload = updatePayload;
        }

        /* JADX INFO: renamed from: b */
        public final void m5079b(Function1<? super UpdateState, Unit> stateListener) {
            Intrinsics.m19859f(stateListener, "stateListener");
            Butler.m23340j(this.butler, stateListener, false, 2, null).m23350h(new a());
        }
    }

    /* JADX INFO: renamed from: P2.c$c */
    /* JADX INFO: compiled from: UpdateManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function2<Function1<? super UpdateState, ? extends Unit>, InterfaceC0107a<? extends Unit>, Unit> {
        public c(Object obj) {
            super(2, obj, UpdatableModule.class, "update", "update(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(Function1<? super UpdateState, ? extends Unit> function1, InterfaceC0107a<? extends Unit> interfaceC0107a) {
            m5082t(function1, interfaceC0107a);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m5082t(Function1<? super UpdateState, Unit> p9, InterfaceC0107a<Unit> p10) {
            Intrinsics.m19859f(p9, "p0");
            Intrinsics.m19859f(p10, "p1");
            ((UpdatableModule) this.receiver).mo5070z0(p9, p10);
        }
    }

    public UpdateManager(InterfaceC0107a<Butler<Unit>> interfaceC0107a) {
        this.createButler = interfaceC0107a;
        this.handlers = new ConcurrentHashMap<>();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m5074a(String id) {
        Intrinsics.m19859f(id, "id");
        return this.handlers.containsKey(id);
    }

    /* JADX INFO: renamed from: b */
    public final void m5075b(String id, UpdatableModule updater) {
        Intrinsics.m19859f(id, "id");
        Intrinsics.m19859f(updater, "updater");
        this.handlers.put(id, new b(this.createButler.invoke(), new c(updater)));
    }

    /* JADX INFO: renamed from: c */
    public final void m5076c(String id, Function1<? super UpdateState, Unit> stateListener) {
        Intrinsics.m19859f(id, "id");
        Intrinsics.m19859f(stateListener, "stateListener");
        b bVar = this.handlers.get(id);
        if (bVar != null) {
            bVar.m5079b(stateListener);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UpdateManager(Threading threading) {
        this(new a(threading));
        Intrinsics.m19859f(threading, "threading");
    }
}
