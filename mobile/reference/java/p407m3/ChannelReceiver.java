package p407m3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: m3.i, reason: use source file name */
/* JADX INFO: compiled from: ChannelReceiver.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0003\n\u0002\b\u0004\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ]\u0010\u0015\u001a\u0004\u0018\u00018\u00002\u0006\u0010\n\u001a\u00020\t2\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r\u0018\u00010\u00102\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001c\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, m34209d2 = {"Lm3/i;", "", "T", "Lm3/e;", "bus", "Lm3/P;", "executor", "<init>", "(Lm3/e;Lm3/P;)V", "", "timeMillis", "", "eventTypes", "", "receiveLastEvent", "useDebugLog", "Lkotlin/Function1;", "finishIf", "Lkotlin/Function0;", "Le7/E;", "block", "c", "(J[Ljava/lang/Object;ZZLkotlin/jvm/functions/Function1;Lt7/a;)Ljava/lang/Object;", "a", "Lm3/e;", "b", "Lm3/P;", "Ljava/lang/Object;", "result", "", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/Throwable;", "throwable", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ChannelReceiver<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final WorkExecutor executor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public volatile T result;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public volatile Throwable throwable;

    /* JADX INFO: renamed from: m3.i$a */
    /* JADX INFO: compiled from: ChannelReceiver.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "T", "data", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<T, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C9591k f37303e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ChannelReceiver<T> f37304i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Function1<T, Boolean> f37305j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Ref f37306k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C9591k c9591k, ChannelReceiver<T> channelReceiver, Function1<? super T, Boolean> function1, Ref ref) {
            super(1);
            this.f37303e = c9591k;
            this.f37304i = channelReceiver;
            this.f37305j = function1;
            this.f37306k = ref;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(T data) {
            Intrinsics3.m34267g(data, "data");
            if (this.f37303e.m35029d() == 0) {
                return;
            }
            ChannelReceiver<T> channelReceiver = this.f37304i;
            Function1<T, Boolean> function1 = this.f37305j;
            Ref ref = this.f37306k;
            C9591k c9591k = this.f37303e;
            synchronized (channelReceiver) {
                try {
                    if (function1 == null) {
                        channelReceiver.result = data;
                        c9591k.m35028c();
                    } else if (!ref.f36704e) {
                        ref.f36704e = true;
                        if (function1.invoke(data).booleanValue()) {
                            c9591k.m35028c();
                        }
                    } else if (function1.invoke(data).booleanValue()) {
                        channelReceiver.result = data;
                        c9591k.m35028c();
                    }
                    Unit unit = Unit.f31232a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: m3.i$b */
    /* JADX INFO: compiled from: ChannelReceiver.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "T", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a<Unit> f37307e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ChannelReceiver<T> f37308i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC10177a<Unit> interfaceC10177a, ChannelReceiver<T> channelReceiver) {
            super(0);
            this.f37307e = interfaceC10177a;
            this.f37308i = channelReceiver;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            try {
                InterfaceC10177a<Unit> interfaceC10177a = this.f37307e;
                if (interfaceC10177a != null) {
                    interfaceC10177a.invoke();
                }
            } catch (Throwable th) {
                this.f37308i.throwable = th;
            }
        }
    }

    public ChannelReceiver(Bus bus, WorkExecutor executor) {
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(executor, "executor");
        this.bus = bus;
        this.executor = executor;
    }

    /* JADX INFO: renamed from: c */
    public final T m35022c(long timeMillis, Object[] eventTypes, boolean receiveLastEvent, boolean useDebugLog, Function1<? super T, Boolean> finishIf, InterfaceC10177a<Unit> block) throws Throwable {
        Intrinsics3.m34267g(eventTypes, "eventTypes");
        ArrayList arrayList = new ArrayList();
        C9591k c9591k = new C9591k(1);
        Ref ref = new Ref();
        for (Object obj : eventTypes) {
            arrayList.add(this.bus.mo35002b(obj, false, receiveLastEvent, useDebugLog, new a(c9591k, this, finishIf, ref)));
        }
        this.executor.mo34931d(new b(block, this));
        Throwable th = this.throwable;
        if (th != null) {
            c9591k.m35028c();
            throw th;
        }
        c9591k.m35027b(timeMillis);
        Bus.a.m35008c(this.bus, arrayList, false, 2, null);
        return this.result;
    }
}
