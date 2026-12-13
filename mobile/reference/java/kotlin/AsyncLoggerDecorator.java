package kotlin;

import androidx.core.os.EnvironmentCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.concurrent.CancellationException;
import p323e7.Unit;
import p407m3.C9583c;
import p488t7.InterfaceC10177a;
import p530x5.C10605f;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: C3.a, reason: use source file name */
/* JADX INFO: compiled from: AsyncLoggerDecorator.kt */
/* JADX INFO: loaded from: classes2.dex */
@p568kotlin.Metadata(m34208d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 @2\u00020\u0001:\u0002*+BG\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012&\u0010\t\u001a\"\u0012\u001e\u0012\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\u0004\u0018\u0001`\b0\u0003¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\n\u0010\fJ#\u0010\u000e\u001a\u00020\u00072\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00042\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J)\u0010\u0018\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\u0004\u0018\u0001`\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00042\n\u0010\u001d\u001a\u00060\u001bj\u0002`\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\"\u0010!J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b#\u0010!J\u0017\u0010$\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b$\u0010!J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b%\u0010!R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R4\u0010\t\u001a\"\u0012\u001e\u0012\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\u0004\u0018\u0001`\b0\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010)R0\u0010-\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\u0004\u0018\u0001`\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00106\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00100R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010<\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00109R\u0014\u0010>\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00109R\u0014\u0010?\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u0016¨\u0006A"}, m34209d2 = {"LC3/a;", "LC3/n;", "delegate", "Lkotlin/Function0;", "", "callerThreadName", "Lkotlin/Function1;", "Le7/E;", "Lcom/adguard/mobile/multikit/common/logger/LogDispatch;", "dispatcherSource", "<init>", "(LC3/n;Lt7/a;Lt7/a;)V", "(LC3/n;)V", "block", "u", "(Lkotlin/jvm/functions/Function1;)V", "threadName", "", "asynchronous", "w", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Z)V", "v", "()Ljava/lang/String;", "y", "x", "()Lkotlin/jvm/functions/Function1;", "message", "Ljava/lang/Exception;", "Lkotlin/Exception;", "failure", "t", "(Ljava/lang/String;Ljava/lang/Exception;)V", "info", "(Ljava/lang/String;)V", "warn", "error", "debug", "trace", "a", "LC3/n;", "b", "Lt7/a;", "c", DateTokenConverter.CONVERTER_KEY, "Lkotlin/jvm/functions/Function1;", "dispatch", "Lm3/c;", "e", "Lm3/c;", "resolution", "f", "Z", "broken", "g", "diagnosed", "LC3/c;", "h", "LC3/c;", "deliveryFailures", IntegerTokenConverter.CONVERTER_KEY, "callerThreadFailures", "j", "labelFailures", "label", "k", "logging_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AsyncLoggerDecorator implements Logger2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Logger2 delegate;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final InterfaceC10177a<String> callerThreadName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final InterfaceC10177a<p568kotlin.jvm.functions.Function1<InterfaceC10177a<Unit>, Unit>> dispatcherSource;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public volatile p568kotlin.jvm.functions.Function1<? super InterfaceC10177a<Unit>, Unit> dispatch;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final C9583c resolution;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public volatile boolean broken;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final C9583c diagnosed;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final LogFailures deliveryFailures;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final LogFailures callerThreadFailures;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final LogFailures labelFailures;

    /* JADX INFO: renamed from: C3.a$a */
    /* JADX INFO: compiled from: AsyncLoggerDecorator.kt */
    @p568kotlin.Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public static final a f715e = new a();

        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return C10605f.f41763a.m39886b();
        }
    }

    /* JADX INFO: renamed from: C3.a$b, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: AsyncLoggerDecorator.kt */
    @p568kotlin.Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0000j\u0004\u0018\u0001`\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lkotlin/Function1;", "Lkotlin/Function0;", "Le7/E;", "Lcom/adguard/mobile/multikit/common/logger/LogDispatch;", "a", "()Lkotlin/jvm/functions/Function1;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class Function1 extends Lambda implements InterfaceC10177a<p568kotlin.jvm.functions.Function1<? super InterfaceC10177a<? extends Unit>, ? extends Unit>> {

        /* JADX INFO: renamed from: e */
        public static final Function1 f716e = new Function1();

        public Function1() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p568kotlin.jvm.functions.Function1<InterfaceC10177a<Unit>, Unit> invoke() {
            InterfaceC10177a<p568kotlin.jvm.functions.Function1<InterfaceC10177a<Unit>, Unit>> interfaceC10177aM1237a = LoggingRuntime.f770a.m1237a();
            if (interfaceC10177aM1237a != null) {
                return interfaceC10177aM1237a.invoke();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: C3.a$d */
    /* JADX INFO: compiled from: AsyncLoggerDecorator.kt */
    @p568kotlin.Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m34209d2 = {"LC3/a$d;", "", "", "threadName", "Lkotlin/Function1;", "Le7/E;", "block", "<init>", "(LC3/a;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "b", "()V", "", "a", "()Z", "Ljava/lang/String;", "Lkotlin/jvm/functions/Function1;", "Lm3/c;", "c", "Lm3/c;", "claimed", "logging_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String threadName;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final p568kotlin.jvm.functions.Function1<String, Unit> block;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final C9583c claimed;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ AsyncLoggerDecorator f720d;

        /* JADX WARN: Multi-variable type inference failed */
        public d(AsyncLoggerDecorator asyncLoggerDecorator, String threadName, p568kotlin.jvm.functions.Function1<? super String, Unit> block) {
            Intrinsics3.m34267g(threadName, "threadName");
            Intrinsics3.m34267g(block, "block");
            this.f720d = asyncLoggerDecorator;
            this.threadName = threadName;
            this.block = block;
            this.claimed = new C9583c(0);
        }

        /* JADX INFO: renamed from: a */
        public final boolean m1139a() {
            return this.claimed.m34998c(1) == 0;
        }

        /* JADX INFO: renamed from: b */
        public final void m1140b() {
            if (this.claimed.m34998c(1) == 0) {
                this.f720d.m1135w(this.threadName, this.block, true);
            }
        }
    }

    /* JADX INFO: renamed from: C3.a$e */
    /* JADX INFO: compiled from: AsyncLoggerDecorator.kt */
    @p568kotlin.Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ d f721e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(d dVar) {
            super(0);
            this.f721e = dVar;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f721e.m1140b();
        }
    }

    /* JADX INFO: renamed from: C3.a$f */
    /* JADX INFO: compiled from: AsyncLoggerDecorator.kt */
    @p568kotlin.Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "threadName", "Le7/E;", "a", "(Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements p568kotlin.jvm.functions.Function1<String, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f723i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str) {
            super(1);
            this.f723i = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m1141a(String threadName) {
            Intrinsics3.m34267g(threadName, "threadName");
            Logger2 logger2 = AsyncLoggerDecorator.this.delegate;
            Unit unit = null;
            ThreadNameAwareLogger threadNameAwareLogger = logger2 instanceof ThreadNameAwareLogger ? (ThreadNameAwareLogger) logger2 : null;
            if (threadNameAwareLogger != null) {
                threadNameAwareLogger.mo1147i(this.f723i, threadName);
                unit = Unit.f31232a;
            }
            if (unit == null) {
                AsyncLoggerDecorator.this.delegate.debug(this.f723i);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m1141a(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: C3.a$g */
    /* JADX INFO: compiled from: AsyncLoggerDecorator.kt */
    @p568kotlin.Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "threadName", "Le7/E;", "a", "(Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements p568kotlin.jvm.functions.Function1<String, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f725i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str) {
            super(1);
            this.f725i = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m1142a(String threadName) {
            Intrinsics3.m34267g(threadName, "threadName");
            Logger2 logger2 = AsyncLoggerDecorator.this.delegate;
            Unit unit = null;
            ThreadNameAwareLogger threadNameAwareLogger = logger2 instanceof ThreadNameAwareLogger ? (ThreadNameAwareLogger) logger2 : null;
            if (threadNameAwareLogger != null) {
                threadNameAwareLogger.mo1150q(this.f725i, threadName);
                unit = Unit.f31232a;
            }
            if (unit == null) {
                AsyncLoggerDecorator.this.delegate.error(this.f725i);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m1142a(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: C3.a$h */
    /* JADX INFO: compiled from: AsyncLoggerDecorator.kt */
    @p568kotlin.Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "threadName", "Le7/E;", "a", "(Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements p568kotlin.jvm.functions.Function1<String, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f727i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str) {
            super(1);
            this.f727i = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m1143a(String threadName) {
            Intrinsics3.m34267g(threadName, "threadName");
            Logger2 logger2 = AsyncLoggerDecorator.this.delegate;
            Unit unit = null;
            ThreadNameAwareLogger threadNameAwareLogger = logger2 instanceof ThreadNameAwareLogger ? (ThreadNameAwareLogger) logger2 : null;
            if (threadNameAwareLogger != null) {
                threadNameAwareLogger.mo1149p(this.f727i, threadName);
                unit = Unit.f31232a;
            }
            if (unit == null) {
                AsyncLoggerDecorator.this.delegate.info(this.f727i);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m1143a(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: C3.a$i */
    /* JADX INFO: compiled from: AsyncLoggerDecorator.kt */
    @p568kotlin.Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "threadName", "Le7/E;", "a", "(Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements p568kotlin.jvm.functions.Function1<String, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f729i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str) {
            super(1);
            this.f729i = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m1144a(String threadName) {
            Intrinsics3.m34267g(threadName, "threadName");
            Logger2 logger2 = AsyncLoggerDecorator.this.delegate;
            Unit unit = null;
            ThreadNameAwareLogger threadNameAwareLogger = logger2 instanceof ThreadNameAwareLogger ? (ThreadNameAwareLogger) logger2 : null;
            if (threadNameAwareLogger != null) {
                threadNameAwareLogger.mo1148l(this.f729i, threadName);
                unit = Unit.f31232a;
            }
            if (unit == null) {
                AsyncLoggerDecorator.this.delegate.trace(this.f729i);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m1144a(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: C3.a$j */
    /* JADX INFO: compiled from: AsyncLoggerDecorator.kt */
    @p568kotlin.Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "threadName", "Le7/E;", "a", "(Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements p568kotlin.jvm.functions.Function1<String, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f731i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str) {
            super(1);
            this.f731i = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m1145a(String threadName) {
            Intrinsics3.m34267g(threadName, "threadName");
            Logger2 logger2 = AsyncLoggerDecorator.this.delegate;
            Unit unit = null;
            ThreadNameAwareLogger threadNameAwareLogger = logger2 instanceof ThreadNameAwareLogger ? (ThreadNameAwareLogger) logger2 : null;
            if (threadNameAwareLogger != null) {
                threadNameAwareLogger.mo1146h(this.f731i, threadName);
                unit = Unit.f31232a;
            }
            if (unit == null) {
                AsyncLoggerDecorator.this.delegate.warn(this.f731i);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m1145a(str);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AsyncLoggerDecorator(Logger2 delegate, InterfaceC10177a<String> callerThreadName, InterfaceC10177a<? extends p568kotlin.jvm.functions.Function1<? super InterfaceC10177a<Unit>, Unit>> dispatcherSource) {
        Intrinsics3.m34267g(delegate, "delegate");
        Intrinsics3.m34267g(callerThreadName, "callerThreadName");
        Intrinsics3.m34267g(dispatcherSource, "dispatcherSource");
        this.delegate = delegate;
        this.callerThreadName = callerThreadName;
        this.dispatcherSource = dispatcherSource;
        this.resolution = new C9583c(0);
        this.diagnosed = new C9583c(0);
        this.deliveryFailures = new LogFailures();
        this.callerThreadFailures = new LogFailures();
        this.labelFailures = new LogFailures();
    }

    @Override // kotlin.Logger2
    /* JADX INFO: renamed from: a */
    public void mo1120a(String str) {
        Logger2.a.m1195d(this, str);
    }

    @Override // kotlin.Logger2
    /* JADX INFO: renamed from: b */
    public void mo1121b(String str, Throwable th) {
        Logger2.a.m1196e(this, str, th);
    }

    @Override // kotlin.Logger2
    /* JADX INFO: renamed from: c */
    public boolean mo1122c() {
        return Logger2.a.m1202k(this);
    }

    @Override // kotlin.Logger2
    /* JADX INFO: renamed from: d */
    public void mo1123d(InterfaceC10177a<String> interfaceC10177a) {
        Logger2.a.m1193b(this, interfaceC10177a);
    }

    @Override // kotlin.Logger2
    public void debug(String str, Throwable th) {
        Logger2.a.m1192a(this, str, th);
    }

    @Override // kotlin.Logger2
    /* JADX INFO: renamed from: e */
    public void mo1124e(InterfaceC10177a<String> interfaceC10177a) {
        Logger2.a.m1197f(this, interfaceC10177a);
    }

    @Override // kotlin.Logger2
    public void error(String str, Throwable th) {
        Logger2.a.m1194c(this, str, th);
    }

    @Override // kotlin.Logger2
    /* JADX INFO: renamed from: f */
    public String getLabel() {
        try {
            return this.delegate.getLabel();
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception e11) {
            LogFailures2.f741a.m1167h(this.labelFailures, "AsyncLoggerDecorator(unknown)", "label", e11);
            return EnvironmentCompat.MEDIA_UNKNOWN;
        }
    }

    @Override // kotlin.Logger2
    /* JADX INFO: renamed from: g */
    public void mo1126g(Throwable th, InterfaceC10177a<String> interfaceC10177a) {
        Logger2.a.m1200i(this, th, interfaceC10177a);
    }

    @Override // kotlin.Logger2
    public void info(String str, Throwable th) {
        Logger2.a.m1198g(this, str, th);
    }

    @Override // kotlin.Logger2
    /* JADX INFO: renamed from: j */
    public void mo1127j(String str) {
        Logger2.a.m1199h(this, str);
    }

    @Override // kotlin.Logger2
    /* JADX INFO: renamed from: k */
    public void mo1128k(InterfaceC10177a<String> interfaceC10177a) {
        Logger2.a.m1206o(this, interfaceC10177a);
    }

    @Override // kotlin.Logger2
    /* JADX INFO: renamed from: m */
    public void mo1129m(String str, Throwable th) {
        Logger2.a.m1205n(this, str, th);
    }

    @Override // kotlin.Logger2
    /* JADX INFO: renamed from: n */
    public void mo1130n(String str) {
        Logger2.a.m1204m(this, str);
    }

    @Override // kotlin.Logger2
    /* JADX INFO: renamed from: o */
    public void mo1131o(InterfaceC10177a<String> interfaceC10177a) {
        Logger2.a.m1201j(this, interfaceC10177a);
    }

    /* JADX INFO: renamed from: t */
    public final void m1132t(String message, Exception failure) {
        this.broken = true;
        if (this.diagnosed.m34998c(1) != 0) {
            return;
        }
        C0256m.f749a.m1181e(this);
        try {
            String str = message + "\n" + LogFailures2.f741a.m1160a(m1137y(), "dispatcher", failure);
            try {
                this.delegate.error(str);
            } catch (Exception unused) {
                LogFailures2.f741a.m1170k(str);
            }
            C0256m.f749a.m1184h(this);
        } catch (Throwable th) {
            C0256m.f749a.m1184h(this);
            throw th;
        }
    }

    @Override // kotlin.Logger2
    public void trace(String message) {
        Intrinsics3.m34267g(message, "message");
        m1133u(new i(message));
    }

    /* JADX INFO: renamed from: u */
    public final void m1133u(p568kotlin.jvm.functions.Function1<? super String, Unit> block) {
        p568kotlin.jvm.functions.Function1 function1M1136x;
        C0256m c0256m = C0256m.f749a;
        if (c0256m.m1189m() || c0256m.m1188l(this)) {
            return;
        }
        String strM1134v = m1134v();
        if (this.broken) {
            function1M1136x = null;
        } else {
            function1M1136x = this.dispatch;
            if (function1M1136x == null) {
                function1M1136x = m1136x();
            }
        }
        if (function1M1136x == null) {
            m1135w(strM1134v, block, false);
            return;
        }
        d dVar = new d(this, strM1134v, block);
        try {
            function1M1136x.invoke(new e(dVar));
        } catch (CancellationException unused) {
            if (dVar.m1139a()) {
                m1135w(strM1134v, block, false);
            }
        } catch (Exception e10) {
            boolean zM1139a = dVar.m1139a();
            m1132t("The dispatcher of the asynchronous logger failed; messages are written synchronously from now on", e10);
            if (zM1139a) {
                m1135w(strM1134v, block, false);
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public final String m1134v() {
        try {
            return this.callerThreadName.invoke();
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception e11) {
            LogFailures2.f741a.m1167h(this.callerThreadFailures, m1137y(), "caller-thread source", e11);
            return EnvironmentCompat.MEDIA_UNKNOWN;
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m1135w(String threadName, p568kotlin.jvm.functions.Function1<? super String, Unit> block, boolean asynchronous) {
        C0256m c0256m = C0256m.f749a;
        c0256m.m1181e(this);
        try {
            try {
                block.invoke(threadName);
                c0256m.m1184h(this);
            } catch (CancellationException e10) {
                if (!asynchronous) {
                    throw e10;
                }
                C0256m.f749a.m1184h(this);
            } catch (Exception e11) {
                LogFailures2.f741a.m1167h(this.deliveryFailures, m1137y(), "delivery", e11);
                C0256m.f749a.m1184h(this);
            }
        } catch (Throwable th) {
            C0256m.f749a.m1184h(this);
            throw th;
        }
    }

    @Override // kotlin.Logger2
    public void warn(String str, Throwable th) {
        Logger2.a.m1203l(this, str, th);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0039  */
    /* JADX INFO: renamed from: x */
    public final p568kotlin.jvm.functions.Function1<InterfaceC10177a<Unit>, Unit> m1136x() {
        p568kotlin.jvm.functions.Function1<InterfaceC10177a<Unit>, Unit> function1 = null;
        if (this.resolution.m34998c(1) != 0) {
            return null;
        }
        try {
            try {
                p568kotlin.jvm.functions.Function1<InterfaceC10177a<Unit>, Unit> function1Invoke = this.dispatcherSource.invoke();
                if (function1Invoke != null) {
                    this.dispatch = function1Invoke;
                    function1 = function1Invoke;
                }
                if (this.dispatch == null && !this.broken) {
                    this.resolution.m34999d(0);
                }
                return function1;
            } catch (CancellationException unused) {
                if (this.dispatch == null && !this.broken) {
                    this.resolution.m34999d(0);
                }
                return null;
            } catch (Exception e10) {
                m1132t("Cannot resolve the dispatcher of the asynchronous logger; messages are written synchronously from now on", e10);
                if (this.dispatch == null && !this.broken) {
                    this.resolution.m34999d(0);
                }
                return null;
            }
        } catch (Throwable th) {
            if (this.dispatch == null && !this.broken) {
                this.resolution.m34999d(0);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: y */
    public final String m1137y() {
        C0256m.f749a.m1181e(this);
        try {
            return "AsyncLoggerDecorator(" + LoggerExtenstions.m1211b(this.delegate) + ")";
        } finally {
            C0256m.f749a.m1184h(this);
        }
    }

    @Override // kotlin.Logger2
    public void debug(String message) {
        Intrinsics3.m34267g(message, "message");
        m1133u(new f(message));
    }

    @Override // kotlin.Logger2
    public void error(String message) {
        Intrinsics3.m34267g(message, "message");
        m1133u(new g(message));
    }

    @Override // kotlin.Logger2
    public void info(String message) {
        Intrinsics3.m34267g(message, "message");
        m1133u(new h(message));
    }

    @Override // kotlin.Logger2
    public void warn(String message) {
        Intrinsics3.m34267g(message, "message");
        m1133u(new j(message));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AsyncLoggerDecorator(Logger2 delegate) {
        this(delegate, a.f715e, Function1.f716e);
        Intrinsics3.m34267g(delegate, "delegate");
    }
}
