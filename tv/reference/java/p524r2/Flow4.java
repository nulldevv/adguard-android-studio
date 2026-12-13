package p524r2;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p386n6.Collections5;
import p402p2.AtomicHolder;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: r2.e, reason: use source file name */
/* JADX INFO: compiled from: Flow.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \u00112\u00020\u0001:\u0001\u0018B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000bJ-\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00022\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J;\u0010\u0016\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u001a\b\u0002\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\t0\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001e\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001aR\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001dR\"\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00050\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001d¨\u0006 "}, m19802d2 = {"Lr2/e;", "", "", Action.NAME_ATTRIBUTE, "", "Lr2/h;", "operations", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "Lm6/E;", "g", "()V", "b", "c", "message", "Lkotlin/Function1;", "methodToLog", "e", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "", "th", "Lkotlin/Function2;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Ljava/lang/Throwable;Lkotlin/jvm/functions/Function2;)V", "a", "Ljava/lang/String;", "Ljava/util/List;", "Lp2/b;", "", "Lp2/b;", "cancelledHolder", "currentOperation", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Flow4 {

    /* JADX INFO: renamed from: f */
    public static final Logger2 f20048f = LoggerFactory.f1319a.m1582b(Reflection.m19809b(Flow4.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final List<FlowOperations3<?>> operations;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public AtomicHolder<Boolean> cancelledHolder;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public AtomicHolder<FlowOperations3<?>> currentOperation;

    /* JADX INFO: renamed from: r2.e$b */
    /* JADX INFO: compiled from: Flow.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class b extends Lambda implements InterfaceC0107a<Boolean> {
        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            return (Boolean) Flow4.this.cancelledHolder.m23012a();
        }
    }

    /* JADX INFO: renamed from: r2.e$c */
    /* JADX INFO: compiled from: Flow.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class c extends Lambda implements InterfaceC0107a<Boolean> {
        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            return (Boolean) Flow4.this.cancelledHolder.m23012a();
        }
    }

    /* JADX INFO: renamed from: r2.e$d */
    /* JADX INFO: compiled from: Flow.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<String, Unit> {
        public d(Object obj) {
            super(1, obj, Logger2.class, "info", "info(Ljava/lang/String;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m23694t(str);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m23694t(String p9) {
            Intrinsics.m19859f(p9, "p0");
            ((Logger2) this.receiver).info(p9);
        }
    }

    /* JADX INFO: renamed from: r2.e$e */
    /* JADX INFO: compiled from: Flow.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function2<String, Throwable, Unit> {
        public e(Object obj) {
            super(2, obj, Logger2.class, "error", "error(Ljava/lang/String;Ljava/lang/Throwable;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(String str, Throwable th) {
            m23695t(str, th);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m23695t(String p9, Throwable th) {
            Intrinsics.m19859f(p9, "p0");
            ((Logger2) this.receiver).error(p9, th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Flow4(String name, List<? extends FlowOperations3<?>> operations) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(operations, "operations");
        this.name = name;
        this.operations = operations;
        this.cancelledHolder = new AtomicHolder<>(Boolean.FALSE);
        this.currentOperation = new AtomicHolder<>(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m23688f(Flow4 flow4, String str, Function1 function1, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            function1 = new d(f20048f);
        }
        flow4.m23692e(str, function1);
    }

    /* JADX INFO: renamed from: b */
    public final void m23689b() {
        if (this.cancelledHolder.m23012a().booleanValue()) {
            m23688f(this, "Flow '" + this.name + "' already cancelled", null, 2, null);
            return;
        }
        m23688f(this, "Canceling manually", null, 2, null);
        this.cancelledHolder.m23013b(Boolean.TRUE);
        m23688f(this, "Current operation exists: " + (this.currentOperation.m23012a() != null), null, 2, null);
        FlowOperations3<?> flowOperations3M23012a = this.currentOperation.m23012a();
        FlowOperations2 flowOperations2 = flowOperations3M23012a instanceof FlowOperations2 ? (FlowOperations2) flowOperations3M23012a : null;
        if (flowOperations2 == null) {
            return;
        }
        m23688f(this, "The current operation is Cancellable, trying to cancel it", null, 2, null);
        flowOperations2.m23684b().invoke();
    }

    /* JADX INFO: renamed from: c */
    public final void m23690c() {
        m23688f(this, "Operations size: " + this.operations.size() + ", starting to process", null, 2, null);
        int i9 = 0;
        for (Object obj : this.operations) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                Collections5.m22335w();
            }
            FlowOperations3<?> flowOperations3 = (FlowOperations3) obj;
            if (this.cancelledHolder.m23012a().booleanValue()) {
                return;
            }
            this.currentOperation.m23013b(flowOperations3);
            m23688f(this, "Operation #" + i10 + " is processing", null, 2, null);
            if (!(flowOperations3 instanceof FlowOperations)) {
                flowOperations3.mo23681a(new FlowOperationStatus(new c()));
            } else if (!((FlowOperations) flowOperations3).mo23681a(new FlowOperationStatus(new b())).booleanValue()) {
                m23688f(this, "Operation #" + i10 + " finished negatively, cancelling", null, 2, null);
                m23689b();
                return;
            }
            i9 = i10;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m23691d(String message, Throwable th, Function2<? super String, ? super Throwable, Unit> methodToLog) {
        methodToLog.mo26418invoke("Flow '" + this.name + "': " + message, th);
    }

    /* JADX INFO: renamed from: e */
    public final void m23692e(String message, Function1<? super String, Unit> methodToLog) {
        methodToLog.invoke("Flow '" + this.name + "': " + message);
    }

    /* JADX INFO: renamed from: g */
    public final void m23693g() {
        if (this.cancelledHolder.m23012a().booleanValue()) {
            m23688f(this, "Flow '" + this.name + "' cancelled, abort flow starting", null, 2, null);
            return;
        }
        try {
            m23688f(this, "Starting", null, 2, null);
            m23690c();
        } catch (Throwable th) {
            m23691d("Flow operation error occurred, cancel flow '" + this.name + "'", th, new e(f20048f));
            this.currentOperation.m23013b(null);
        }
    }
}
