package p124M3;

import java.util.concurrent.ConcurrentHashMap;
import p323e7.Unit;
import p374j3.CacheExpire;
import p407m3.Threading;
import p418n3.BusType;
import p418n3.Butler;
import p418n3.SimpleButler;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: M3.c, reason: use source file name */
/* JADX INFO: compiled from: UpdateManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001:\u0001\u000fB\u001d\b\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0017\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00040\u0014¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0019R \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001c¨\u0006\u001e"}, m34209d2 = {"LM3/c;", "", "Lkotlin/Function0;", "Ln3/c;", "Le7/E;", "createButler", "<init>", "(Lt7/a;)V", "Lm3/N;", "threading", "(Lm3/N;)V", "", "id", "LM3/b;", "updater", "b", "(Ljava/lang/String;LM3/b;)V", "", "a", "(Ljava/lang/String;)Z", "Lkotlin/Function1;", "LM3/d;", "stateListener", "c", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lt7/a;", "Ljava/util/concurrent/ConcurrentHashMap;", "LM3/c$b;", "Ljava/util/concurrent/ConcurrentHashMap;", "handlers", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class UpdateManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC10177a<Butler<Unit>> createButler;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ConcurrentHashMap<String, b> handlers;

    /* JADX INFO: renamed from: M3.c$a */
    /* JADX INFO: compiled from: UpdateManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Ln3/c;", "Le7/E;", "a", "()Ln3/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Butler<Unit>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Threading f6778e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Threading threading) {
            super(0);
            this.f6778e = threading;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Butler<Unit> invoke() {
            return new Butler<>(this.f6778e, CacheExpire.c.f36034b, BusType.Default);
        }
    }

    /* JADX INFO: renamed from: M3.c$b */
    /* JADX INFO: compiled from: UpdateManager.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001BA\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012*\u0010\t\u001a&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\r\u001a\u00020\u00032\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R8\u0010\t\u001a&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0004\u0012\u00020\u00030\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011¨\u0006\u0012"}, m34209d2 = {"LM3/c$b;", "", "Ln3/c;", "Le7/E;", "butler", "Lkotlin/Function2;", "Lkotlin/Function1;", "LM3/d;", "Lkotlin/Function0;", "updatePayload", "<init>", "(Ln3/c;Lkotlin/jvm/functions/Function2;)V", "stateListener", "b", "(Lkotlin/jvm/functions/Function1;)V", "a", "Ln3/c;", "Lkotlin/jvm/functions/Function2;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Butler<Unit> butler;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Function2<Function1<? super UpdateState, Unit>, InterfaceC10177a<Unit>, Unit> updatePayload;

        /* JADX INFO: renamed from: M3.c$b$a */
        /* JADX INFO: compiled from: UpdateManager.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Ln3/d;", "Le7/E;", "LM3/d;", "a", "(Ln3/d;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SimpleButler<Unit, UpdateState>, Unit> {

            /* JADX INFO: renamed from: M3.c$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: UpdateManager.kt */
            @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public /* synthetic */ class C10955a extends FunctionReferenceImpl implements Function1<UpdateState, Unit> {
                public C10955a(Object obj) {
                    super(1, obj, SimpleButler.class, "post", "post(Ljava/lang/Object;)V", 0);
                }

                /* JADX INFO: renamed from: b */
                public final void m7855b(UpdateState p10) {
                    Intrinsics3.m34267g(p10, "p0");
                    ((SimpleButler) this.receiver).m35381g(p10);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(UpdateState updateState) {
                    m7855b(updateState);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: M3.c$b$a$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: UpdateManager.kt */
            @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public /* synthetic */ class C10956b extends FunctionReferenceImpl implements InterfaceC10177a<Unit> {
                public C10956b(Object obj) {
                    super(0, obj, SimpleButler.class, "finishAndCache", "finishAndCache()V", 0);
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ((SimpleButler) this.receiver).m35378c();
                }
            }

            public a() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m7854a(SimpleButler<Unit, UpdateState> processData) {
                Intrinsics3.m34267g(processData, "$this$processData");
                b.this.updatePayload.mo40893invoke(new C10955a(processData), new C10956b(processData));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SimpleButler<Unit, UpdateState> simpleButler) {
                m7854a(simpleButler);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(Butler<Unit> butler, Function2<? super Function1<? super UpdateState, Unit>, ? super InterfaceC10177a<Unit>, Unit> updatePayload) {
            Intrinsics3.m34267g(butler, "butler");
            Intrinsics3.m34267g(updatePayload, "updatePayload");
            this.butler = butler;
            this.updatePayload = updatePayload;
        }

        /* JADX INFO: renamed from: b */
        public final void m7853b(Function1<? super UpdateState, Unit> stateListener) {
            Intrinsics3.m34267g(stateListener, "stateListener");
            Butler.m35372j(this.butler, stateListener, false, 2, null).m35382h(new a());
        }
    }

    /* JADX INFO: renamed from: M3.c$c */
    /* JADX INFO: compiled from: UpdateManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function2<Function1<? super UpdateState, ? extends Unit>, InterfaceC10177a<? extends Unit>, Unit> {
        public c(Object obj) {
            super(2, obj, UpdatableModule.class, "update", "update(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m7856b(Function1<? super UpdateState, Unit> p10, InterfaceC10177a<Unit> p11) {
            Intrinsics3.m34267g(p10, "p0");
            Intrinsics3.m34267g(p11, "p1");
            ((UpdatableModule) this.receiver).mo7843D(p10, p11);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(Function1<? super UpdateState, ? extends Unit> function1, InterfaceC10177a<? extends Unit> interfaceC10177a) {
            m7856b(function1, interfaceC10177a);
            return Unit.f31232a;
        }
    }

    public UpdateManager(InterfaceC10177a<Butler<Unit>> interfaceC10177a) {
        this.createButler = interfaceC10177a;
        this.handlers = new ConcurrentHashMap<>();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m7848a(String id) {
        Intrinsics3.m34267g(id, "id");
        return this.handlers.containsKey(id);
    }

    /* JADX INFO: renamed from: b */
    public final void m7849b(String id, UpdatableModule updater) {
        Intrinsics3.m34267g(id, "id");
        Intrinsics3.m34267g(updater, "updater");
        this.handlers.put(id, new b(this.createButler.invoke(), new c(updater)));
    }

    /* JADX INFO: renamed from: c */
    public final void m7850c(String id, Function1<? super UpdateState, Unit> stateListener) {
        Intrinsics3.m34267g(id, "id");
        Intrinsics3.m34267g(stateListener, "stateListener");
        b bVar = this.handlers.get(id);
        if (bVar != null) {
            bVar.m7853b(stateListener);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UpdateManager(Threading threading) {
        this(new a(threading));
        Intrinsics3.m34267g(threading, "threading");
    }
}
