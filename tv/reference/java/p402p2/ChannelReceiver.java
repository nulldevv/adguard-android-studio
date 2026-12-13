package p402p2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: p2.h, reason: use source file name */
/* JADX INFO: compiled from: ChannelReceiver.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0003\n\u0002\b\u0004\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ]\u0010\u0015\u001a\u0004\u0018\u00018\u00002\u0006\u0010\n\u001a\u00020\t2\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r\u0018\u00010\u00102\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001c\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, m19802d2 = {"Lp2/h;", "", "T", "Lp2/e;", "bus", "Lp2/O;", "executor", "<init>", "(Lp2/e;Lp2/O;)V", "", "timeMillis", "", "eventTypes", "", "receiveLastEvent", "useDebugLog", "Lkotlin/Function1;", "finishIf", "Lkotlin/Function0;", "Lm6/E;", "block", "c", "(J[Ljava/lang/Object;ZZLkotlin/jvm/functions/Function1;LB6/a;)Ljava/lang/Object;", "a", "Lp2/e;", "b", "Lp2/O;", "Ljava/lang/Object;", "result", "", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/Throwable;", "throwable", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ChannelReceiver<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final WorkExecutor executor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public volatile T result;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public volatile Throwable throwable;

    /* JADX INFO: renamed from: p2.h$a */
    /* JADX INFO: compiled from: ChannelReceiver.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "T", "data", "Lm6/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<T, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C6869j f19368e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ChannelReceiver<T> f19369i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Function1<T, Boolean> f19370j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Ref f19371k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C6869j c6869j, ChannelReceiver<T> channelReceiver, Function1<? super T, Boolean> function1, Ref ref) {
            super(1);
            this.f19368e = c6869j;
            this.f19369i = channelReceiver;
            this.f19370j = function1;
            this.f19371k = ref;
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(T data) {
            Intrinsics.m19859f(data, "data");
            if (this.f19368e.m23046d() == 0) {
                return;
            }
            ChannelReceiver<T> channelReceiver = this.f19369i;
            Function1<T, Boolean> function1 = this.f19370j;
            Ref ref = this.f19371k;
            C6869j c6869j = this.f19368e;
            synchronized (channelReceiver) {
                try {
                    if (function1 == null) {
                        channelReceiver.result = data;
                        c6869j.m23045c();
                    } else if (!ref.f16743e) {
                        ref.f16743e = true;
                        if (function1.invoke(data).booleanValue()) {
                            c6869j.m23045c();
                        }
                    } else if (function1.invoke(data).booleanValue()) {
                        channelReceiver.result = data;
                        c6869j.m23045c();
                    }
                    Unit unit = Unit.f18551a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: p2.h$b */
    /* JADX INFO: compiled from: ChannelReceiver.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "T", "Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a<Unit> f19372e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ChannelReceiver<T> f19373i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC0107a<Unit> interfaceC0107a, ChannelReceiver<T> channelReceiver) {
            super(0);
            this.f19372e = interfaceC0107a;
            this.f19373i = channelReceiver;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            try {
                InterfaceC0107a<Unit> interfaceC0107a = this.f19372e;
                if (interfaceC0107a != null) {
                    interfaceC0107a.invoke();
                }
            } catch (Throwable th) {
                this.f19373i.throwable = th;
            }
        }
    }

    public ChannelReceiver(Bus bus, WorkExecutor executor) {
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(executor, "executor");
        this.bus = bus;
        this.executor = executor;
    }

    /* JADX INFO: renamed from: c */
    public final T m23039c(long timeMillis, Object[] eventTypes, boolean receiveLastEvent, boolean useDebugLog, Function1<? super T, Boolean> finishIf, InterfaceC0107a<Unit> block) throws Throwable {
        Intrinsics.m19859f(eventTypes, "eventTypes");
        ArrayList arrayList = new ArrayList();
        C6869j c6869j = new C6869j(1);
        Ref ref = new Ref();
        for (Object obj : eventTypes) {
            arrayList.add(this.bus.mo23021c(obj, false, receiveLastEvent, useDebugLog, new a(c6869j, this, finishIf, ref)));
        }
        this.executor.mo22949a(new b(block, this));
        Throwable th = this.throwable;
        if (th != null) {
            c6869j.m23045c();
            throw th;
        }
        c6869j.m23044b(timeMillis);
        Bus.a.m23025b(this.bus, arrayList, false, 2, null);
        return this.result;
    }
}
