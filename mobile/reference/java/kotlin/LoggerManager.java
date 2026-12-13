package kotlin;

import androidx.core.os.EnvironmentCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import p323e7.Unit;
import p334f7._Collections;
import p488t7.InterfaceC10177a;
import p530x5.C10605f;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: C3.r, reason: use source file name */
/* JADX INFO: compiled from: LoggerManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@p568kotlin.Metadata(m34208d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\nJ)\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\nJ)\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\nJ)\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\nJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0003J\u0015\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001a\u001a\u00020\b2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ1\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ/\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ7\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u00142\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0004H\u0002¢\u0006\u0004\b'\u0010(J\u0013\u0010)\u001a\u00020\u0004*\u00020\u0014H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020+2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b,\u0010-R\u0014\u00100\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010/R\u0014\u00102\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00101R\u0016\u00105\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u00104R\u001c\u00108\u001a\b\u0012\u0004\u0012\u00020\u0014068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u00107R\u001c\u0010:\u001a\b\u0012\u0004\u0012\u000209068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u00107R(\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00040;8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\t\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0011\u0010D\u001a\u00020+8F¢\u0006\u0006\u001a\u0004\bB\u0010C¨\u0006E"}, m34209d2 = {"LC3/r;", "", "<init>", "()V", "", "label", "message", "callerThreadName", "Le7/E;", "g", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "p", "f", "e", "o", "LC3/i;", "logLevel", "m", "(LC3/i;)V", "c", "LC3/e;", "internalLogger", "a", "(LC3/e;)V", "Lkotlin/Function1;", "block", "k", "(Lkotlin/jvm/functions/Function1;)V", "threadName", "l", "(LC3/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", IntegerTokenConverter.CONVERTER_KEY, "logger", "q", "(LC3/e;LC3/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "failure", "j", "(LC3/e;Ljava/lang/Throwable;)V", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "n", "(LC3/e;)Ljava/lang/String;", "", "b", "(LC3/i;)Z", "LC3/c;", "LC3/c;", "callerThreadFailures", "Ljava/lang/Object;", "sync", "", "I", "allowedLogLevel", "", "Ljava/util/List;", "internalLoggers", "LC3/r$a;", "unprocessedMessages", "Lkotlin/Function0;", "Lt7/a;", "getCallerThreadNames$logging_release", "()Lt7/a;", "setCallerThreadNames$logging_release", "(Lt7/a;)V", "callerThreadNames", "h", "()Z", "isDebugEnabled", "logging_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LoggerManager {

    /* JADX INFO: renamed from: a */
    public static final LoggerManager f758a = new LoggerManager();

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
    public static InterfaceC10177a<String> callerThreadNames = b.f769e;

    /* JADX INFO: renamed from: C3.r$a, reason: from toString */
    /* JADX INFO: compiled from: LoggerManager.kt */
    @p568kotlin.Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, m34209d2 = {"LC3/r$a;", "", "LC3/i;", "logLevel", "", "threadName", "label", "message", "<init>", "(LC3/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LC3/i;", "b", "()LC3/i;", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "c", "logging_release"}, m34210k = 1, m34211mv = {1, 9, 0})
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
            Intrinsics3.m34267g(logLevel, "logLevel");
            Intrinsics3.m34267g(threadName, "threadName");
            Intrinsics3.m34267g(label, "label");
            Intrinsics3.m34267g(message, "message");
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
            return this.logLevel == unprocessedMessage.logLevel && Intrinsics3.m34262b(this.threadName, unprocessedMessage.threadName) && Intrinsics3.m34262b(this.label, unprocessedMessage.label) && Intrinsics3.m34262b(this.message, unprocessedMessage.message);
        }

        public int hashCode() {
            return (((((this.logLevel.hashCode() * 31) + this.threadName.hashCode()) * 31) + this.label.hashCode()) * 31) + this.message.hashCode();
        }

        public String toString() {
            return "UnprocessedMessage(logLevel=" + this.logLevel + ", threadName=" + this.threadName + ", label=" + this.label + ", message=" + this.message + ")";
        }
    }

    /* JADX INFO: renamed from: C3.r$b */
    /* JADX INFO: compiled from: LoggerManager.kt */
    @p568kotlin.Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class b extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public static final b f769e = new b();

        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return C10605f.f41763a.m39886b();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m1216a(InternalLogger internalLogger) {
        Intrinsics3.m34267g(internalLogger, "internalLogger");
        internalLoggers.add(internalLogger);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m1217b(LogLevel2 logLevel) {
        return logLevel.getNumber() <= allowedLogLevel;
    }

    /* JADX INFO: renamed from: c */
    public final void m1218c() {
        synchronized (sync) {
            C0256m.f749a.m1183g();
            try {
                for (InternalLogger internalLogger : _Collections.m28194Z0(internalLoggers)) {
                    try {
                        try {
                            internalLogger.m1154b();
                            Unit unit = Unit.f31232a;
                        } catch (CancellationException e10) {
                            throw e10;
                        }
                    } catch (Exception e11) {
                        LogFailures2.f741a.m1167h(internalLogger.getFlushFailures(), f758a.m1229n(internalLogger), "sink flush", e11);
                        Unit unit2 = Unit.f31232a;
                    }
                }
                C0256m.f749a.m1186j();
                Unit unit3 = Unit.f31232a;
            } catch (Throwable th) {
                C0256m.f749a.m1186j();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final String m1219d() {
        try {
            return callerThreadNames.invoke();
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception e11) {
            LogFailures2.f741a.m1167h(callerThreadFailures, "LoggerManager", "caller-thread source", e11);
            return EnvironmentCompat.MEDIA_UNKNOWN;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m1220e(String label, String message, String callerThreadName) {
        Intrinsics3.m34267g(label, "label");
        Intrinsics3.m34267g(message, "message");
        m1227l(LogLevel2.Debug, label, message, callerThreadName);
    }

    /* JADX INFO: renamed from: f */
    public final void m1221f(String label, String message, String callerThreadName) {
        Intrinsics3.m34267g(label, "label");
        Intrinsics3.m34267g(message, "message");
        m1227l(LogLevel2.Error, label, message, callerThreadName);
    }

    /* JADX INFO: renamed from: g */
    public final void m1222g(String label, String message, String callerThreadName) {
        Intrinsics3.m34267g(label, "label");
        Intrinsics3.m34267g(message, "message");
        m1227l(LogLevel2.Info, label, message, callerThreadName);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m1223h() {
        return LogLevel2.Debug.getNumber() <= allowedLogLevel;
    }

    /* JADX INFO: renamed from: i */
    public final void m1224i(LogLevel2 logLevel, String threadName, String label, String message) {
        C0256m.f749a.m1183g();
        try {
            Iterator it = _Collections.m28194Z0(internalLoggers).iterator();
            while (it.hasNext()) {
                f758a.m1232q((InternalLogger) it.next(), logLevel, threadName, label, message);
            }
            C0256m.f749a.m1186j();
        } catch (Throwable th) {
            C0256m.f749a.m1186j();
            throw th;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m1225j(InternalLogger logger, Throwable failure) {
        try {
            LogFailures2.f741a.m1167h(logger.getWriteFailures(), m1229n(logger), "sink write", failure);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m1226k(Function1<? super LoggerManager, Unit> block) {
        Intrinsics3.m34267g(block, "block");
        String strM1219d = m1219d();
        synchronized (sync) {
            try {
                block.invoke(this);
                f758a.m1224i(LogLevel2.Trace, strM1219d, "root", "Initiating a journal… Done. The unprocessed messages will be logged below, size: " + unprocessedMessages.size());
                for (UnprocessedMessage unprocessedMessage : _Collections.m28194Z0(unprocessedMessages)) {
                    f758a.m1224i(unprocessedMessage.getLogLevel(), unprocessedMessage.getThreadName(), unprocessedMessage.getLabel(), unprocessedMessage.getMessage());
                }
                unprocessedMessages.clear();
                f758a.m1224i(LogLevel2.Trace, strM1219d, "root", "All unprocessed messages has been logged");
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m1227l(LogLevel2 logLevel, String label, String message, String threadName) {
        if (m1217b(logLevel) && !C0256m.f749a.m1189m()) {
            if (threadName == null) {
                threadName = m1219d();
            }
            synchronized (sync) {
                if (internalLoggers.isEmpty()) {
                    unprocessedMessages.add(new UnprocessedMessage(logLevel, threadName, label, message));
                } else {
                    f758a.m1224i(logLevel, threadName, label, message);
                    Unit unit = Unit.f31232a;
                }
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m1228m(LogLevel2 logLevel) {
        Intrinsics3.m34267g(logLevel, "logLevel");
        allowedLogLevel = logLevel.getNumber();
    }

    /* JADX INFO: renamed from: n */
    public final String m1229n(InternalLogger internalLogger) {
        String strMo2019o = Reflection.m34216b(internalLogger.getClass()).mo2019o();
        return strMo2019o == null ? "InternalLogger" : strMo2019o;
    }

    /* JADX INFO: renamed from: o */
    public final void m1230o(String label, String message, String callerThreadName) {
        Intrinsics3.m34267g(label, "label");
        Intrinsics3.m34267g(message, "message");
        m1227l(LogLevel2.Trace, label, message, callerThreadName);
    }

    /* JADX INFO: renamed from: p */
    public final void m1231p(String label, String message, String callerThreadName) {
        Intrinsics3.m34267g(label, "label");
        Intrinsics3.m34267g(message, "message");
        m1227l(LogLevel2.Warn, label, message, callerThreadName);
    }

    /* JADX INFO: renamed from: q */
    public final void m1232q(InternalLogger logger, LogLevel2 logLevel, String threadName, String label, String message) {
        try {
            logger.m1157e(logLevel, threadName, label, message);
        } catch (CancellationException unused) {
        } catch (Throwable th) {
            m1225j(logger, th);
        }
    }
}
