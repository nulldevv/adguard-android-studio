package p509F2;

import androidx.core.os.EnvironmentCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p386n6._Collections;
import p444t4.C7176f;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: F2.r, reason: use source file name */
/* JADX INFO: compiled from: LoggerManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\nJ)\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\nJ)\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\nJ)\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\nJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0003J\u0015\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001a\u001a\u00020\b2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ1\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ/\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ7\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u00142\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0004H\u0002¢\u0006\u0004\b'\u0010(J\u0013\u0010)\u001a\u00020\u0004*\u00020\u0014H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020+2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b,\u0010-R\u0014\u00100\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010/R\u0014\u00102\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00101R\u0016\u00105\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u00104R\u001c\u00108\u001a\b\u0012\u0004\u0012\u00020\u0014068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u00107R\u001c\u0010:\u001a\b\u0012\u0004\u0012\u000209068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u00107R(\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00040;8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\t\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0011\u0010D\u001a\u00020+8F¢\u0006\u0006\u001a\u0004\bB\u0010C¨\u0006E"}, m19802d2 = {"LF2/r;", "", "<init>", "()V", "", "label", "message", "callerThreadName", "Lm6/E;", "g", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "p", "f", "e", "o", "LF2/i;", "logLevel", "m", "(LF2/i;)V", "c", "LF2/e;", "internalLogger", "a", "(LF2/e;)V", "Lkotlin/Function1;", "block", "k", "(Lkotlin/jvm/functions/Function1;)V", "threadName", "l", "(LF2/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", IntegerTokenConverter.CONVERTER_KEY, "logger", "q", "(LF2/e;LF2/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "failure", "j", "(LF2/e;Ljava/lang/Throwable;)V", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "n", "(LF2/e;)Ljava/lang/String;", "", "b", "(LF2/i;)Z", "LF2/c;", "LF2/c;", "callerThreadFailures", "Ljava/lang/Object;", "sync", "", "I", "allowedLogLevel", "", "Ljava/util/List;", "internalLoggers", "LF2/r$a;", "unprocessedMessages", "Lkotlin/Function0;", "LB6/a;", "getCallerThreadNames$logging_release", "()LB6/a;", "setCallerThreadNames$logging_release", "(LB6/a;)V", "callerThreadNames", "h", "()Z", "isDebugEnabled", "logging_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class LoggerManager {

    /* JADX INFO: renamed from: a */
    public static final LoggerManager f1321a = new LoggerManager();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final LogFailures callerThreadFailures = new LogFailures();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Object sync = new Object();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static volatile int allowedLogLevel = LogLevel2.Info.getNumber();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static List<InternalLogger> internalLoggers = new ArrayList();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static List<UnprocessedMessage> unprocessedMessages = new ArrayList();

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static InterfaceC0107a<String> callerThreadNames = b.f1332e;

    /* JADX INFO: renamed from: F2.r$a, reason: from toString */
    /* JADX INFO: compiled from: LoggerManager.kt */
    @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, m19802d2 = {"LF2/r$a;", "", "LF2/i;", "logLevel", "", "threadName", "label", "message", "<init>", "(LF2/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LF2/i;", "b", "()LF2/i;", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "c", "logging_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class UnprocessedMessage {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final LogLevel2 logLevel;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String threadName;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String label;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final String message;

        public UnprocessedMessage(LogLevel2 logLevel, String threadName, String label, String message) {
            Intrinsics.m19859f(logLevel, "logLevel");
            Intrinsics.m19859f(threadName, "threadName");
            Intrinsics.m19859f(label, "label");
            Intrinsics.m19859f(message, "message");
            this.logLevel = logLevel;
            this.threadName = threadName;
            this.label = label;
            this.message = message;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final LogLevel2 getLogLevel() {
            return this.logLevel;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getThreadName() {
            return this.threadName;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UnprocessedMessage)) {
                return false;
            }
            UnprocessedMessage unprocessedMessage = (UnprocessedMessage) other;
            return this.logLevel == unprocessedMessage.logLevel && Intrinsics.m19854a(this.threadName, unprocessedMessage.threadName) && Intrinsics.m19854a(this.label, unprocessedMessage.label) && Intrinsics.m19854a(this.message, unprocessedMessage.message);
        }

        public int hashCode() {
            return (((((this.logLevel.hashCode() * 31) + this.threadName.hashCode()) * 31) + this.label.hashCode()) * 31) + this.message.hashCode();
        }

        public String toString() {
            return "UnprocessedMessage(logLevel=" + this.logLevel + ", threadName=" + this.threadName + ", label=" + this.label + ", message=" + this.message + ")";
        }
    }

    /* JADX INFO: renamed from: F2.r$b */
    /* JADX INFO: compiled from: LoggerManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class b extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public static final b f1332e = new b();

        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return C7176f.f20769a.m24710b();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m1583a(InternalLogger internalLogger) {
        Intrinsics.m19859f(internalLogger, "internalLogger");
        internalLoggers.add(internalLogger);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m1584b(LogLevel2 logLevel) {
        return logLevel.getNumber() <= allowedLogLevel;
    }

    /* JADX INFO: renamed from: c */
    public final void m1585c() {
        synchronized (sync) {
            C0364m.f1312a.m1551g();
            try {
                for (InternalLogger internalLogger : _Collections.m21902Z0(internalLoggers)) {
                    try {
                        try {
                            internalLogger.m1522b();
                            Unit unit = Unit.f18551a;
                        } catch (CancellationException e9) {
                            throw e9;
                        }
                    } catch (Exception e10) {
                        LogFailures2.f1304a.m1535h(internalLogger.getFlushFailures(), f1321a.m1596n(internalLogger), "sink flush", e10);
                        Unit unit2 = Unit.f18551a;
                    }
                }
                C0364m.f1312a.m1554j();
                Unit unit3 = Unit.f18551a;
            } catch (Throwable th) {
                C0364m.f1312a.m1554j();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final String m1586d() {
        try {
            return callerThreadNames.invoke();
        } catch (CancellationException e9) {
            throw e9;
        } catch (Exception e10) {
            LogFailures2.f1304a.m1535h(callerThreadFailures, "LoggerManager", "caller-thread source", e10);
            return EnvironmentCompat.MEDIA_UNKNOWN;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m1587e(String label, String message, String callerThreadName) {
        Intrinsics.m19859f(label, "label");
        Intrinsics.m19859f(message, "message");
        m1594l(LogLevel2.Debug, label, message, callerThreadName);
    }

    /* JADX INFO: renamed from: f */
    public final void m1588f(String label, String message, String callerThreadName) {
        Intrinsics.m19859f(label, "label");
        Intrinsics.m19859f(message, "message");
        m1594l(LogLevel2.Error, label, message, callerThreadName);
    }

    /* JADX INFO: renamed from: g */
    public final void m1589g(String label, String message, String callerThreadName) {
        Intrinsics.m19859f(label, "label");
        Intrinsics.m19859f(message, "message");
        m1594l(LogLevel2.Info, label, message, callerThreadName);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m1590h() {
        return LogLevel2.Debug.getNumber() <= allowedLogLevel;
    }

    /* JADX INFO: renamed from: i */
    public final void m1591i(LogLevel2 logLevel, String threadName, String label, String message) {
        C0364m.f1312a.m1551g();
        try {
            Iterator it = _Collections.m21902Z0(internalLoggers).iterator();
            while (it.hasNext()) {
                f1321a.m1599q((InternalLogger) it.next(), logLevel, threadName, label, message);
            }
            C0364m.f1312a.m1554j();
        } catch (Throwable th) {
            C0364m.f1312a.m1554j();
            throw th;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m1592j(InternalLogger logger, Throwable failure) {
        try {
            LogFailures2.f1304a.m1535h(logger.getWriteFailures(), m1596n(logger), "sink write", failure);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m1593k(Function1<? super LoggerManager, Unit> block) {
        Intrinsics.m19859f(block, "block");
        String strM1586d = m1586d();
        synchronized (sync) {
            try {
                block.invoke(this);
                f1321a.m1591i(LogLevel2.Trace, strM1586d, "root", "Initiating a journal… Done. The unprocessed messages will be logged below, size: " + unprocessedMessages.size());
                for (UnprocessedMessage unprocessedMessage : _Collections.m21902Z0(unprocessedMessages)) {
                    f1321a.m1591i(unprocessedMessage.getLogLevel(), unprocessedMessage.getThreadName(), unprocessedMessage.getLabel(), unprocessedMessage.getMessage());
                }
                unprocessedMessages.clear();
                f1321a.m1591i(LogLevel2.Trace, strM1586d, "root", "All unprocessed messages has been logged");
                Unit unit = Unit.f18551a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m1594l(LogLevel2 logLevel, String label, String message, String threadName) {
        if (m1584b(logLevel) && !C0364m.f1312a.m1557m()) {
            if (threadName == null) {
                threadName = m1586d();
            }
            synchronized (sync) {
                if (internalLoggers.isEmpty()) {
                    unprocessedMessages.add(new UnprocessedMessage(logLevel, threadName, label, message));
                } else {
                    f1321a.m1591i(logLevel, threadName, label, message);
                    Unit unit = Unit.f18551a;
                }
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m1595m(LogLevel2 logLevel) {
        Intrinsics.m19859f(logLevel, "logLevel");
        allowedLogLevel = logLevel.getNumber();
    }

    /* JADX INFO: renamed from: n */
    public final String m1596n(InternalLogger internalLogger) {
        String strMo3863o = Reflection.m19809b(internalLogger.getClass()).mo3863o();
        return strMo3863o == null ? "InternalLogger" : strMo3863o;
    }

    /* JADX INFO: renamed from: o */
    public final void m1597o(String label, String message, String callerThreadName) {
        Intrinsics.m19859f(label, "label");
        Intrinsics.m19859f(message, "message");
        m1594l(LogLevel2.Trace, label, message, callerThreadName);
    }

    /* JADX INFO: renamed from: p */
    public final void m1598p(String label, String message, String callerThreadName) {
        Intrinsics.m19859f(label, "label");
        Intrinsics.m19859f(message, "message");
        m1594l(LogLevel2.Warn, label, message, callerThreadName);
    }

    /* JADX INFO: renamed from: q */
    public final void m1599q(InternalLogger logger, LogLevel2 logLevel, String threadName, String label, String message) {
        try {
            logger.m1525e(logLevel, threadName, label, message);
        } catch (CancellationException unused) {
        } catch (Throwable th) {
            m1592j(logger, th);
        }
    }
}
