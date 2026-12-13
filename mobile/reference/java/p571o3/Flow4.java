package p571o3;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p323e7.Unit;
import p334f7.Collections4;
import p407m3.AtomicHolder;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: o3.e, reason: use source file name */
/* JADX INFO: compiled from: Flow.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \u00112\u00020\u0001:\u0001\u0018B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000bJ-\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00022\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J;\u0010\u0016\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u001a\b\u0002\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\t0\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001e\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001aR\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001dR\"\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00050\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001d¨\u0006 "}, m34209d2 = {"Lo3/e;", "", "", Action.NAME_ATTRIBUTE, "", "Lo3/h;", "operations", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "Le7/E;", "g", "()V", "b", "c", "message", "Lkotlin/Function1;", "methodToLog", "e", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "", "th", "Lkotlin/Function2;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Ljava/lang/Throwable;Lkotlin/jvm/functions/Function2;)V", "a", "Ljava/lang/String;", "Ljava/util/List;", "Lm3/b;", "", "Lm3/b;", "cancelledHolder", "currentOperation", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Flow4 {

    /* JADX INFO: renamed from: f */
    public static final Logger2 f38754f = LoggerFactory.f756a.m1215b(Reflection.m34216b(Flow4.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final List<FlowOperations3<?>> operations;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public AtomicHolder<Boolean> cancelledHolder;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public AtomicHolder<FlowOperations3<?>> currentOperation;

    /* JADX INFO: renamed from: o3.e$b */
    /* JADX INFO: compiled from: Flow.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class b extends Lambda implements InterfaceC10177a<Boolean> {
        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return (Boolean) Flow4.this.cancelledHolder.m34994a();
        }
    }

    /* JADX INFO: renamed from: o3.e$c */
    /* JADX INFO: compiled from: Flow.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class c extends Lambda implements InterfaceC10177a<Boolean> {
        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return (Boolean) Flow4.this.cancelledHolder.m34994a();
        }
    }

    /* JADX INFO: renamed from: o3.e$d */
    /* JADX INFO: compiled from: Flow.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<String, Unit> {
        public d(Object obj) {
            super(1, obj, Logger2.class, "info", "info(Ljava/lang/String;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m36272b(String p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((Logger2) this.receiver).info(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m36272b(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o3.e$e */
    /* JADX INFO: compiled from: Flow.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function2<String, Throwable, Unit> {
        public e(Object obj) {
            super(2, obj, Logger2.class, "error", "error(Ljava/lang/String;Ljava/lang/Throwable;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m36273b(String p10, Throwable th) {
            Intrinsics3.m34267g(p10, "p0");
            ((Logger2) this.receiver).error(p10, th);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(String str, Throwable th) {
            m36273b(str, th);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Flow4(String name, List<? extends FlowOperations3<?>> operations) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(operations, "operations");
        this.name = name;
        this.operations = operations;
        this.cancelledHolder = new AtomicHolder<>(Boolean.FALSE);
        this.currentOperation = new AtomicHolder<>(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m36266f(Flow4 flow4, String str, Function1 function1, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function1 = new d(f38754f);
        }
        flow4.m36270e(str, function1);
    }

    /* JADX INFO: renamed from: b */
    public final void m36267b() {
        if (this.cancelledHolder.m34994a().booleanValue()) {
            m36266f(this, "Flow '" + this.name + "' already cancelled", null, 2, null);
            return;
        }
        m36266f(this, "Canceling manually", null, 2, null);
        this.cancelledHolder.m34995b(Boolean.TRUE);
        m36266f(this, "Current operation exists: " + (this.currentOperation.m34994a() != null), null, 2, null);
        FlowOperations3<?> flowOperations3M34994a = this.currentOperation.m34994a();
        FlowOperations2 flowOperations2 = flowOperations3M34994a instanceof FlowOperations2 ? (FlowOperations2) flowOperations3M34994a : null;
        if (flowOperations2 == null) {
            return;
        }
        m36266f(this, "The current operation is Cancellable, trying to cancel it", null, 2, null);
        flowOperations2.m36262b().invoke();
    }

    /* JADX INFO: renamed from: c */
    public final void m36268c() {
        m36266f(this, "Operations size: " + this.operations.size() + ", starting to process", null, 2, null);
        int i10 = 0;
        for (Object obj : this.operations) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                Collections4.m28634w();
            }
            FlowOperations3<?> flowOperations3 = (FlowOperations3) obj;
            if (this.cancelledHolder.m34994a().booleanValue()) {
                return;
            }
            this.currentOperation.m34995b(flowOperations3);
            m36266f(this, "Operation #" + i11 + " is processing", null, 2, null);
            if (!(flowOperations3 instanceof FlowOperations)) {
                flowOperations3.mo36259a(new FlowOperationStatus(new c()));
            } else if (!((FlowOperations) flowOperations3).mo36259a(new FlowOperationStatus(new b())).booleanValue()) {
                m36266f(this, "Operation #" + i11 + " finished negatively, cancelling", null, 2, null);
                m36267b();
                return;
            }
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m36269d(String message, Throwable th, Function2<? super String, ? super Throwable, Unit> methodToLog) {
        methodToLog.mo40893invoke("Flow '" + this.name + "': " + message, th);
    }

    /* JADX INFO: renamed from: e */
    public final void m36270e(String message, Function1<? super String, Unit> methodToLog) {
        methodToLog.invoke("Flow '" + this.name + "': " + message);
    }

    /* JADX INFO: renamed from: g */
    public final void m36271g() {
        if (this.cancelledHolder.m34994a().booleanValue()) {
            m36266f(this, "Flow '" + this.name + "' cancelled, abort flow starting", null, 2, null);
            return;
        }
        try {
            m36266f(this, "Starting", null, 2, null);
            m36268c();
        } catch (Throwable th) {
            m36269d("Flow operation error occurred, cancel flow '" + this.name + "'", th, new e(f38754f));
            this.currentOperation.m34995b(null);
        }
    }
}
