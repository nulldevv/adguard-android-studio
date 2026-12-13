package p571o3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p323e7.Unit;
import p334f7._ArraysJvm;
import p334f7._Collections;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: o3.f, reason: use source file name */
/* JADX INFO: compiled from: FlowKeeper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00142\u00020\u0001:\u0001\u0017B=\b\u0002\u0012\u0018\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0018\u0010\u0006\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\u000bJ3\u0010\u0011\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u001a\u0010\u0010\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u000f0\u000e\"\u0006\u0012\u0002\b\u00030\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0014\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0010\u0010\u0010\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f0\u0013H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J3\u0010\u0016\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u001a\u0010\u0010\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u000f0\u000e\"\u0006\u0012\u0002\b\u00030\u000fH\u0007¢\u0006\u0004\b\u0016\u0010\u0012J)\u0010\u0017\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0010\u0010\u0010\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f0\u0013H\u0007¢\u0006\u0004\b\u0017\u0010\u0015J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010%J-\u0010'\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\f2\u0014\b\u0002\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00040\u0002H\u0002¢\u0006\u0004\b'\u0010(J-\u0010)\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\f2\u0014\b\u0002\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00040\u0002H\u0002¢\u0006\u0004\b)\u0010(R&\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R&\u0010\u0006\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010+R\u0014\u0010.\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010-R\u001c\u00102\u001a\b\u0012\u0004\u0012\u0002000/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u00101¨\u00063"}, m34209d2 = {"Lo3/f;", "", "Lkotlin/Function1;", "Lkotlin/Function0;", "Le7/E;", "runMessage", "runFlow", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lm3/N;", "threading", "(Lm3/N;)V", "", "flowName", "", "Lo3/h;", "operations", "f", "(Ljava/lang/String;[Lo3/h;)V", "", "e", "(Ljava/lang/String;Ljava/util/List;)V", DateTokenConverter.CONVERTER_KEY, "c", "Lo3/g;", "message", "k", "(Lo3/g;)V", "o", "Lo3/d;", "", "m", "(Lo3/d;)I", "Lo3/b;", "l", "(Lo3/b;)V", "n", "()V", "methodToLog", "g", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", IntegerTokenConverter.CONVERTER_KEY, "a", "Lkotlin/jvm/functions/Function1;", "b", "Ljava/lang/Object;", "flowsSync", "", "Lo3/e;", "Ljava/util/List;", "flows", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FlowKeeper {

    /* JADX INFO: renamed from: f */
    public static final Logger2 f38762f = LoggerFactory.f756a.m1215b(Reflection.m34216b(FlowKeeper.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Function1<InterfaceC10177a<Unit>, Unit> runMessage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function1<InterfaceC10177a<Unit>, Unit> runFlow;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Object flowsSync;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public List<Flow4> flows;

    /* JADX INFO: renamed from: o3.f$a */
    /* JADX INFO: compiled from: FlowKeeper.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<InterfaceC10177a<? extends Unit>, Unit> {
        public a(Object obj) {
            super(1, obj, SerialWorkExecutor.class, "execute", "execute(Lkotlin/jvm/functions/Function0;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m36289b(InterfaceC10177a<Unit> p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((SerialWorkExecutor) this.receiver).mo34931d(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC10177a<? extends Unit> interfaceC10177a) {
            m36289b(interfaceC10177a);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o3.f$b */
    /* JADX INFO: compiled from: FlowKeeper.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<InterfaceC10177a<? extends Unit>, Unit> {
        public b(Object obj) {
            super(1, obj, SerialWorkExecutor.class, "execute", "execute(Lkotlin/jvm/functions/Function0;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m36290b(InterfaceC10177a<Unit> p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((SerialWorkExecutor) this.receiver).mo34931d(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC10177a<? extends Unit> interfaceC10177a) {
            m36290b(interfaceC10177a);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o3.f$d */
    /* JADX INFO: compiled from: FlowKeeper.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<String, Unit> {
        public d(Object obj) {
            super(1, obj, Logger2.class, "info", "info(Ljava/lang/String;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m36291b(String p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((Logger2) this.receiver).info(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m36291b(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o3.f$e */
    /* JADX INFO: compiled from: FlowKeeper.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function1<String, Unit> {
        public e(Object obj) {
            super(1, obj, Logger2.class, "info", "info(Ljava/lang/String;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m36292b(String p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((Logger2) this.receiver).info(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m36292b(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o3.f$f */
    /* JADX INFO: compiled from: FlowKeeper.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FlowMessages3 f38768i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(FlowMessages3 flowMessages3) {
            super(0);
            this.f38768i = flowMessages3;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FlowKeeper.this.m36288o(this.f38768i);
        }
    }

    /* JADX INFO: renamed from: o3.f$g */
    /* JADX INFO: compiled from: FlowKeeper.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {
        public g() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FlowKeeper.this.m36287n();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FlowKeeper(Function1<? super InterfaceC10177a<Unit>, Unit> function1, Function1<? super InterfaceC10177a<Unit>, Unit> function2) {
        this.runMessage = function1;
        this.runFlow = function2;
        this.flowsSync = new Object();
        this.flows = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m36276h(FlowKeeper flowKeeper, String str, Function1 function1, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function1 = new d(f38762f);
        }
        flowKeeper.m36282g(str, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m36277j(FlowKeeper flowKeeper, String str, Function1 function1, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function1 = new e(f38762f);
        }
        flowKeeper.m36283i(str, function1);
    }

    /* JADX INFO: renamed from: c */
    public final void m36278c(String flowName, List<? extends FlowOperations3<?>> operations) {
        Intrinsics3.m34267g(flowName, "flowName");
        Intrinsics3.m34267g(operations, "operations");
        m36276h(this, "Cancelling of current flows and enqueueing of the '" + flowName + "' flow", null, 2, null);
        m36284k(new FlowMessages(new Flow4(flowName, operations)));
    }

    /* JADX INFO: renamed from: d */
    public final void m36279d(String flowName, FlowOperations3<?>... operations) {
        Intrinsics3.m34267g(flowName, "flowName");
        Intrinsics3.m34267g(operations, "operations");
        m36278c(flowName, _ArraysJvm.m28430f(operations));
    }

    /* JADX INFO: renamed from: e */
    public final void m36280e(String flowName, List<? extends FlowOperations3<?>> operations) {
        Intrinsics3.m34267g(flowName, "flowName");
        Intrinsics3.m34267g(operations, "operations");
        m36276h(this, "Enqueueing of the '" + flowName + "' flow", null, 2, null);
        m36284k(new FlowMessages2(new Flow4(flowName, operations)));
    }

    /* JADX INFO: renamed from: f */
    public final void m36281f(String flowName, FlowOperations3<?>... operations) {
        Intrinsics3.m34267g(flowName, "flowName");
        Intrinsics3.m34267g(operations, "operations");
        m36280e(flowName, _ArraysJvm.m28430f(operations));
    }

    /* JADX INFO: renamed from: g */
    public final void m36282g(String message, Function1<? super String, Unit> methodToLog) {
        methodToLog.invoke("Flow keeper: " + message);
    }

    /* JADX INFO: renamed from: i */
    public final void m36283i(String message, Function1<? super String, Unit> methodToLog) {
        methodToLog.invoke("Actor: " + message);
    }

    /* JADX INFO: renamed from: k */
    public final void m36284k(FlowMessages3 message) {
        this.runMessage.invoke(new f(message));
    }

    /* JADX INFO: renamed from: l */
    public final void m36285l(FlowMessages message) {
        Flow4 flow4;
        synchronized (this.flowsSync) {
            try {
                int size = this.flows.size();
                m36277j(this, "Flows size on cancelling and enqueueing: " + size, null, 2, null);
                int i10 = 1;
                if (size < 1) {
                    i10 = 0;
                }
                this.flows.add(i10, message.getFlow());
                List<Flow4> listM28198b1 = _Collections.m28198b1(_Collections.m28187U0(this.flows, 2));
                this.flows = listM28198b1;
                if (i10 != 0 && (flow4 = (Flow4) _Collections.m28216n0(listM28198b1)) != null) {
                    flow4.m36267b();
                }
                m36284k(FlowMessages4.f38772b);
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final int m36286m(FlowMessages2 message) {
        int size;
        synchronized (this.flowsSync) {
            this.flows.add(message.getFlow());
            size = this.flows.size();
            m36277j(this, "Flows size on enqueueing: " + size, null, 2, null);
            if (size >= 1) {
                m36284k(FlowMessages4.f38772b);
            }
        }
        return size;
    }

    /* JADX INFO: renamed from: n */
    public final void m36287n() {
        Flow4 flow4;
        m36276h(this, "Starting to process some flows", null, 2, null);
        while (true) {
            synchronized (this.flowsSync) {
                flow4 = (Flow4) _Collections.m28216n0(this.flows);
            }
            if (flow4 == null) {
                m36276h(this, "No more flows, finishing", null, 2, null);
                return;
            }
            flow4.m36271g();
            synchronized (this.flowsSync) {
                try {
                    if (Intrinsics3.m34262b(_Collections.m28216n0(this.flows), flow4)) {
                        this.flows.remove(0);
                    }
                    Unit unit = Unit.f31232a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m36288o(FlowMessages3 message) {
        m36277j(this, "Message '" + message.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() + "' received", null, 2, null);
        if (message instanceof FlowMessages2) {
            m36286m((FlowMessages2) message);
        } else if (message instanceof FlowMessages) {
            m36285l((FlowMessages) message);
        } else if (message instanceof FlowMessages4) {
            this.runFlow.invoke(new g());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FlowKeeper(Threading threading) {
        this(new a(threading.mo34954b("flow-keeper-flow-messages")), new b(threading.mo34954b("flow-keeper")));
        Intrinsics3.m34267g(threading, "threading");
    }
}
