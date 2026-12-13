package p509F2;

import androidx.core.os.EnvironmentCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.concurrent.CancellationException;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p402p2.C6862c;
import p444t4.C7176f;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: F2.a, reason: use source file name */
/* JADX INFO: compiled from: AsyncLoggerDecorator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 @2\u00020\u0001:\u0002*+BG\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012&\u0010\t\u001a\"\u0012\u001e\u0012\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\u0004\u0018\u0001`\b0\u0003¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\n\u0010\fJ#\u0010\u000e\u001a\u00020\u00072\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00042\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J)\u0010\u0018\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\u0004\u0018\u0001`\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00042\n\u0010\u001d\u001a\u00060\u001bj\u0002`\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\"\u0010!J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b#\u0010!J\u0017\u0010$\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b$\u0010!J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b%\u0010!R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R4\u0010\t\u001a\"\u0012\u001e\u0012\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\u0004\u0018\u0001`\b0\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010)R0\u0010-\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\u0004\u0018\u0001`\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00106\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00100R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010<\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00109R\u0014\u0010>\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00109R\u0014\u0010?\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u0016¨\u0006A"}, m19802d2 = {"LF2/a;", "LF2/n;", "delegate", "Lkotlin/Function0;", "", "callerThreadName", "Lkotlin/Function1;", "Lm6/E;", "Lcom/adguard/mobile/multikit/common/logger/LogDispatch;", "dispatcherSource", "<init>", "(LF2/n;LB6/a;LB6/a;)V", "(LF2/n;)V", "block", "s", "(Lkotlin/jvm/functions/Function1;)V", "threadName", "", "asynchronous", "u", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Z)V", "t", "()Ljava/lang/String;", "x", "w", "()Lkotlin/jvm/functions/Function1;", "message", "Ljava/lang/Exception;", "Lkotlin/Exception;", "failure", "r", "(Ljava/lang/String;Ljava/lang/Exception;)V", "info", "(Ljava/lang/String;)V", "warn", "error", "debug", "trace", "a", "LF2/n;", "b", "LB6/a;", "c", DateTokenConverter.CONVERTER_KEY, "Lkotlin/jvm/functions/Function1;", "dispatch", "Lp2/c;", "e", "Lp2/c;", "resolution", "f", "Z", "broken", "g", "diagnosed", "LF2/c;", "h", "LF2/c;", "deliveryFailures", IntegerTokenConverter.CONVERTER_KEY, "callerThreadFailures", "j", "labelFailures", "label", "k", "logging_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class AsyncLoggerDecorator implements Logger2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Logger2 delegate;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final InterfaceC0107a<String> callerThreadName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final InterfaceC0107a<p522kotlin.jvm.functions.Function1<InterfaceC0107a<Unit>, Unit>> dispatcherSource;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public volatile p522kotlin.jvm.functions.Function1<? super InterfaceC0107a<Unit>, Unit> dispatch;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final C6862c resolution;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public volatile boolean broken;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final C6862c diagnosed;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final LogFailures deliveryFailures;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final LogFailures callerThreadFailures;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final LogFailures labelFailures;

    /* JADX INFO: renamed from: F2.a$a */
    /* JADX INFO: compiled from: AsyncLoggerDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class a extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public static final a f1278e = new a();

        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return C7176f.f20769a.m24710b();
        }
    }

    /* JADX INFO: renamed from: F2.a$b, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: AsyncLoggerDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0000j\u0004\u0018\u0001`\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lkotlin/Function1;", "Lkotlin/Function0;", "Lm6/E;", "Lcom/adguard/mobile/multikit/common/logger/LogDispatch;", "a", "()Lkotlin/jvm/functions/Function1;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class Function1 extends Lambda implements InterfaceC0107a<p522kotlin.jvm.functions.Function1<? super InterfaceC0107a<? extends Unit>, ? extends Unit>> {

        /* JADX INFO: renamed from: e */
        public static final Function1 f1279e = new Function1();

        public Function1() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p522kotlin.jvm.functions.Function1<InterfaceC0107a<Unit>, Unit> invoke() {
            InterfaceC0107a<p522kotlin.jvm.functions.Function1<InterfaceC0107a<Unit>, Unit>> interfaceC0107aM1604a = LoggingRuntime.f1333a.m1604a();
            if (interfaceC0107aM1604a != null) {
                return interfaceC0107aM1604a.invoke();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: F2.a$d */
    /* JADX INFO: compiled from: AsyncLoggerDecorator.kt */
    @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m19802d2 = {"LF2/a$d;", "", "", "threadName", "Lkotlin/Function1;", "Lm6/E;", "block", "<init>", "(LF2/a;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "b", "()V", "", "a", "()Z", "Ljava/lang/String;", "Lkotlin/jvm/functions/Function1;", "Lp2/c;", "c", "Lp2/c;", "claimed", "logging_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String threadName;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final p522kotlin.jvm.functions.Function1<String, Unit> block;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final C6862c claimed;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ AsyncLoggerDecorator f1283d;

        /* JADX WARN: Multi-variable type inference failed */
        public d(AsyncLoggerDecorator asyncLoggerDecorator, String threadName, p522kotlin.jvm.functions.Function1<? super String, Unit> block) {
            Intrinsics.m19859f(threadName, "threadName");
            Intrinsics.m19859f(block, "block");
            this.f1283d = asyncLoggerDecorator;
            this.threadName = threadName;
            this.block = block;
            this.claimed = new C6862c(0);
        }

        /* JADX INFO: renamed from: a */
        public final boolean m1507a() {
            return this.claimed.m23016c(1) == 0;
        }

        /* JADX INFO: renamed from: b */
        public final void m1508b() {
            if (this.claimed.m23016c(1) == 0) {
                this.f1283d.m1502u(this.threadName, this.block, true);
            }
        }
    }

    /* JADX INFO: renamed from: F2.a$e */
    /* JADX INFO: compiled from: AsyncLoggerDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ d f1284e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(d dVar) {
            super(0);
            this.f1284e = dVar;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f1284e.m1508b();
        }
    }

    /* JADX INFO: renamed from: F2.a$f */
    /* JADX INFO: compiled from: AsyncLoggerDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "threadName", "Lm6/E;", "a", "(Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements p522kotlin.jvm.functions.Function1<String, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f1286i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str) {
            super(1);
            this.f1286i = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m1509a(String threadName) {
            Intrinsics.m19859f(threadName, "threadName");
            Logger2 logger2 = AsyncLoggerDecorator.this.delegate;
            Unit unit = null;
            ThreadNameAwareLogger threadNameAwareLogger = logger2 instanceof ThreadNameAwareLogger ? (ThreadNameAwareLogger) logger2 : null;
            if (threadNameAwareLogger != null) {
                threadNameAwareLogger.mo1515h(this.f1286i, threadName);
                unit = Unit.f18551a;
            }
            if (unit == null) {
                AsyncLoggerDecorator.this.delegate.debug(this.f1286i);
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m1509a(str);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: F2.a$g */
    /* JADX INFO: compiled from: AsyncLoggerDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "threadName", "Lm6/E;", "a", "(Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements p522kotlin.jvm.functions.Function1<String, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f1288i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str) {
            super(1);
            this.f1288i = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m1510a(String threadName) {
            Intrinsics.m19859f(threadName, "threadName");
            Logger2 logger2 = AsyncLoggerDecorator.this.delegate;
            Unit unit = null;
            ThreadNameAwareLogger threadNameAwareLogger = logger2 instanceof ThreadNameAwareLogger ? (ThreadNameAwareLogger) logger2 : null;
            if (threadNameAwareLogger != null) {
                threadNameAwareLogger.mo1518o(this.f1288i, threadName);
                unit = Unit.f18551a;
            }
            if (unit == null) {
                AsyncLoggerDecorator.this.delegate.error(this.f1288i);
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m1510a(str);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: F2.a$h */
    /* JADX INFO: compiled from: AsyncLoggerDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "threadName", "Lm6/E;", "a", "(Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class h extends Lambda implements p522kotlin.jvm.functions.Function1<String, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f1290i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str) {
            super(1);
            this.f1290i = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m1511a(String threadName) {
            Intrinsics.m19859f(threadName, "threadName");
            Logger2 logger2 = AsyncLoggerDecorator.this.delegate;
            Unit unit = null;
            ThreadNameAwareLogger threadNameAwareLogger = logger2 instanceof ThreadNameAwareLogger ? (ThreadNameAwareLogger) logger2 : null;
            if (threadNameAwareLogger != null) {
                threadNameAwareLogger.mo1517m(this.f1290i, threadName);
                unit = Unit.f18551a;
            }
            if (unit == null) {
                AsyncLoggerDecorator.this.delegate.info(this.f1290i);
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m1511a(str);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: F2.a$i */
    /* JADX INFO: compiled from: AsyncLoggerDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "threadName", "Lm6/E;", "a", "(Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class i extends Lambda implements p522kotlin.jvm.functions.Function1<String, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f1292i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str) {
            super(1);
            this.f1292i = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m1512a(String threadName) {
            Intrinsics.m19859f(threadName, "threadName");
            Logger2 logger2 = AsyncLoggerDecorator.this.delegate;
            Unit unit = null;
            ThreadNameAwareLogger threadNameAwareLogger = logger2 instanceof ThreadNameAwareLogger ? (ThreadNameAwareLogger) logger2 : null;
            if (threadNameAwareLogger != null) {
                threadNameAwareLogger.mo1516j(this.f1292i, threadName);
                unit = Unit.f18551a;
            }
            if (unit == null) {
                AsyncLoggerDecorator.this.delegate.trace(this.f1292i);
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m1512a(str);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: F2.a$j */
    /* JADX INFO: compiled from: AsyncLoggerDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "threadName", "Lm6/E;", "a", "(Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class j extends Lambda implements p522kotlin.jvm.functions.Function1<String, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f1294i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str) {
            super(1);
            this.f1294i = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m1513a(String threadName) {
            Intrinsics.m19859f(threadName, "threadName");
            Logger2 logger2 = AsyncLoggerDecorator.this.delegate;
            Unit unit = null;
            ThreadNameAwareLogger threadNameAwareLogger = logger2 instanceof ThreadNameAwareLogger ? (ThreadNameAwareLogger) logger2 : null;
            if (threadNameAwareLogger != null) {
                threadNameAwareLogger.mo1514g(this.f1294i, threadName);
                unit = Unit.f18551a;
            }
            if (unit == null) {
                AsyncLoggerDecorator.this.delegate.warn(this.f1294i);
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m1513a(str);
            return Unit.f18551a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AsyncLoggerDecorator(Logger2 delegate, InterfaceC0107a<String> callerThreadName, InterfaceC0107a<? extends p522kotlin.jvm.functions.Function1<? super InterfaceC0107a<Unit>, Unit>> dispatcherSource) {
        Intrinsics.m19859f(delegate, "delegate");
        Intrinsics.m19859f(callerThreadName, "callerThreadName");
        Intrinsics.m19859f(dispatcherSource, "dispatcherSource");
        this.delegate = delegate;
        this.callerThreadName = callerThreadName;
        this.dispatcherSource = dispatcherSource;
        this.resolution = new C6862c(0);
        this.diagnosed = new C6862c(0);
        this.deliveryFailures = new LogFailures();
        this.callerThreadFailures = new LogFailures();
        this.labelFailures = new LogFailures();
    }

    @Override // p509F2.Logger2
    /* JADX INFO: renamed from: a */
    public void mo1489a(String str) {
        Logger2.a.m1564e(this, str);
    }

    @Override // p509F2.Logger2
    /* JADX INFO: renamed from: b */
    public void mo1490b(InterfaceC0107a<String> interfaceC0107a) {
        Logger2.a.m1563d(this, interfaceC0107a);
    }

    @Override // p509F2.Logger2
    /* JADX INFO: renamed from: c */
    public void mo1491c(String str, Throwable th) {
        Logger2.a.m1565f(this, str, th);
    }

    @Override // p509F2.Logger2
    /* JADX INFO: renamed from: d */
    public boolean mo1492d() {
        return Logger2.a.m1570k(this);
    }

    @Override // p509F2.Logger2
    public void debug(String str, Throwable th) {
        Logger2.a.m1561b(this, str, th);
    }

    @Override // p509F2.Logger2
    /* JADX INFO: renamed from: e */
    public void mo1493e(InterfaceC0107a<String> interfaceC0107a) {
        Logger2.a.m1560a(this, interfaceC0107a);
    }

    @Override // p509F2.Logger2
    public void error(String str, Throwable th) {
        Logger2.a.m1562c(this, str, th);
    }

    @Override // p509F2.Logger2
    /* JADX INFO: renamed from: f */
    public String getLabel() {
        try {
            return this.delegate.getLabel();
        } catch (CancellationException e9) {
            throw e9;
        } catch (Exception e10) {
            LogFailures2.f1304a.m1535h(this.labelFailures, "AsyncLoggerDecorator(unknown)", "label", e10);
            return EnvironmentCompat.MEDIA_UNKNOWN;
        }
    }

    @Override // p509F2.Logger2
    /* JADX INFO: renamed from: i */
    public void mo1495i(String str) {
        Logger2.a.m1568i(this, str);
    }

    @Override // p509F2.Logger2
    public void info(String str, Throwable th) {
        Logger2.a.m1566g(this, str, th);
    }

    @Override // p509F2.Logger2
    /* JADX INFO: renamed from: k */
    public void mo1496k(InterfaceC0107a<String> interfaceC0107a) {
        Logger2.a.m1572m(this, interfaceC0107a);
    }

    @Override // p509F2.Logger2
    /* JADX INFO: renamed from: l */
    public void mo1497l(String str) {
        Logger2.a.m1573n(this, str);
    }

    @Override // p509F2.Logger2
    /* JADX INFO: renamed from: n */
    public void mo1498n(Throwable th, InterfaceC0107a<String> interfaceC0107a) {
        Logger2.a.m1569j(this, th, interfaceC0107a);
    }

    /* JADX INFO: renamed from: r */
    public final void m1499r(String message, Exception failure) {
        this.broken = true;
        if (this.diagnosed.m23016c(1) != 0) {
            return;
        }
        C0364m.f1312a.m1549e(this);
        try {
            String str = message + "\n" + LogFailures2.f1304a.m1528a(m1505x(), "dispatcher", failure);
            try {
                this.delegate.error(str);
            } catch (Exception unused) {
                LogFailures2.f1304a.m1538k(str);
            }
            C0364m.f1312a.m1552h(this);
        } catch (Throwable th) {
            C0364m.f1312a.m1552h(this);
            throw th;
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m1500s(p522kotlin.jvm.functions.Function1<? super String, Unit> block) {
        p522kotlin.jvm.functions.Function1 function1M1504w;
        C0364m c0364m = C0364m.f1312a;
        if (c0364m.m1557m() || c0364m.m1556l(this)) {
            return;
        }
        String strM1501t = m1501t();
        if (this.broken) {
            function1M1504w = null;
        } else {
            function1M1504w = this.dispatch;
            if (function1M1504w == null) {
                function1M1504w = m1504w();
            }
        }
        if (function1M1504w == null) {
            m1502u(strM1501t, block, false);
            return;
        }
        d dVar = new d(this, strM1501t, block);
        try {
            function1M1504w.invoke(new e(dVar));
        } catch (CancellationException unused) {
            if (dVar.m1507a()) {
                m1502u(strM1501t, block, false);
            }
        } catch (Exception e9) {
            boolean zM1507a = dVar.m1507a();
            m1499r("The dispatcher of the asynchronous logger failed; messages are written synchronously from now on", e9);
            if (zM1507a) {
                m1502u(strM1501t, block, false);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final String m1501t() {
        try {
            return this.callerThreadName.invoke();
        } catch (CancellationException e9) {
            throw e9;
        } catch (Exception e10) {
            LogFailures2.f1304a.m1535h(this.callerThreadFailures, m1505x(), "caller-thread source", e10);
            return EnvironmentCompat.MEDIA_UNKNOWN;
        }
    }

    @Override // p509F2.Logger2
    public void trace(String message) {
        Intrinsics.m19859f(message, "message");
        m1500s(new i(message));
    }

    /* JADX INFO: renamed from: u */
    public final void m1502u(String threadName, p522kotlin.jvm.functions.Function1<? super String, Unit> block, boolean asynchronous) {
        C0364m c0364m = C0364m.f1312a;
        c0364m.m1549e(this);
        try {
            try {
                block.invoke(threadName);
                c0364m.m1552h(this);
            } catch (CancellationException e9) {
                if (!asynchronous) {
                    throw e9;
                }
                C0364m.f1312a.m1552h(this);
            } catch (Exception e10) {
                LogFailures2.f1304a.m1535h(this.deliveryFailures, m1505x(), "delivery", e10);
                C0364m.f1312a.m1552h(this);
            }
        } catch (Throwable th) {
            C0364m.f1312a.m1552h(this);
            throw th;
        }
    }

    /* JADX INFO: renamed from: v */
    public void m1503v(InterfaceC0107a<String> interfaceC0107a) {
        Logger2.a.m1567h(this, interfaceC0107a);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0039  */
    /* JADX INFO: renamed from: w */
    public final p522kotlin.jvm.functions.Function1<InterfaceC0107a<Unit>, Unit> m1504w() {
        p522kotlin.jvm.functions.Function1<InterfaceC0107a<Unit>, Unit> function1 = null;
        if (this.resolution.m23016c(1) != 0) {
            return null;
        }
        try {
            try {
                p522kotlin.jvm.functions.Function1<InterfaceC0107a<Unit>, Unit> function1Invoke = this.dispatcherSource.invoke();
                if (function1Invoke != null) {
                    this.dispatch = function1Invoke;
                    function1 = function1Invoke;
                }
                if (this.dispatch == null && !this.broken) {
                    this.resolution.m23017d(0);
                }
                return function1;
            } catch (CancellationException unused) {
                if (this.dispatch == null && !this.broken) {
                    this.resolution.m23017d(0);
                }
                return null;
            } catch (Exception e9) {
                m1499r("Cannot resolve the dispatcher of the asynchronous logger; messages are written synchronously from now on", e9);
                if (this.dispatch == null && !this.broken) {
                    this.resolution.m23017d(0);
                }
                return null;
            }
        } catch (Throwable th) {
            if (this.dispatch == null && !this.broken) {
                this.resolution.m23017d(0);
            }
            throw th;
        }
    }

    @Override // p509F2.Logger2
    public void warn(String str, Throwable th) {
        Logger2.a.m1571l(this, str, th);
    }

    /* JADX INFO: renamed from: x */
    public final String m1505x() {
        C0364m.f1312a.m1549e(this);
        try {
            return "AsyncLoggerDecorator(" + LoggerExtenstions.m1578b(this.delegate) + ")";
        } finally {
            C0364m.f1312a.m1552h(this);
        }
    }

    @Override // p509F2.Logger2
    public void debug(String message) {
        Intrinsics.m19859f(message, "message");
        m1500s(new f(message));
    }

    @Override // p509F2.Logger2
    public void error(String message) {
        Intrinsics.m19859f(message, "message");
        m1500s(new g(message));
    }

    @Override // p509F2.Logger2
    public void info(String message) {
        Intrinsics.m19859f(message, "message");
        m1500s(new h(message));
    }

    @Override // p509F2.Logger2
    public void warn(String message) {
        Intrinsics.m19859f(message, "message");
        m1500s(new j(message));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AsyncLoggerDecorator(Logger2 delegate) {
        this(delegate, a.f1278e, Function1.f1279e);
        Intrinsics.m19859f(delegate, "delegate");
    }
}
