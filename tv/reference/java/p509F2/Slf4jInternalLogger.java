package p509F2;

import android.icu.text.SimpleDateFormat;
import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.encoder.PatternLayoutEncoder;
import ch.qos.logback.core.Context;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.TimeBasedRollingPolicy;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import ch.qos.logback.core.status.Status;
import java.io.File;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import p376m6.NoWhenBranchMatchedException;
import p428r8.ILoggerFactory;
import p428r8.Logger4;
import p428r8.LoggerFactory2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: F2.t, reason: use source file name */
/* JADX INFO: compiled from: Slf4jInternalLogger.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\f\u0010\rJ/\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u0002*\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0013\u001a\u00020\u000b*\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m19802d2 = {"LF2/t;", "LF2/e;", "", "rootLogDirPath", "<init>", "(Ljava/lang/String;)V", "LF2/i;", "logLevel", "threadName", "label", "message", "Lm6/E;", "f", "(LF2/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "h", "(LF2/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "g", "(LF2/i;)Ljava/lang/String;", "Lr8/c;", IntegerTokenConverter.CONVERTER_KEY, "(Lr8/c;LF2/i;Ljava/lang/String;)V", "LF2/n;", "c", "LF2/n;", "log", "logging_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Slf4jInternalLogger extends InternalLogger {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Logger2 log;

    /* JADX INFO: renamed from: F2.t$a */
    /* JADX INFO: compiled from: Slf4jInternalLogger.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f1337a;

        static {
            int[] iArr = new int[LogLevel2.values().length];
            try {
                iArr[LogLevel2.Info.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LogLevel2.Warn.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LogLevel2.Error.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LogLevel2.Debug.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LogLevel2.Trace.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f1337a = iArr;
        }
    }

    public Slf4jInternalLogger(String rootLogDirPath) {
        Intrinsics.m19859f(rootLogDirPath, "rootLogDirPath");
        Logger2 logger2M1582b = LoggerFactory.f1319a.m1582b(Reflection.m19809b(Slf4jInternalLogger.class));
        this.log = logger2M1582b;
        logger2M1582b.info("Slf4j internal logger is initializing...");
        logger2M1582b.info("Root log directory: " + rootLogDirPath);
        ILoggerFactory iLoggerFactoryM23797h = LoggerFactory2.m23797h();
        Intrinsics.m19857d(iLoggerFactoryM23797h, "null cannot be cast to non-null type ch.qos.logback.core.Context");
        Context context = (Context) iLoggerFactoryM23797h;
        FailoverRollingFileAppender failoverRollingFileAppender = new FailoverRollingFileAppender();
        failoverRollingFileAppender.setName(Action.FILE_ATTRIBUTE);
        failoverRollingFileAppender.setContext(context);
        String str = File.separator;
        failoverRollingFileAppender.setFile(rootLogDirPath + str + "journal.log");
        PatternLayoutEncoder patternLayoutEncoder = new PatternLayoutEncoder();
        patternLayoutEncoder.setContext(context);
        patternLayoutEncoder.setPattern("%msg%n");
        patternLayoutEncoder.start();
        failoverRollingFileAppender.setEncoder(patternLayoutEncoder);
        TimeBasedRollingPolicy timeBasedRollingPolicy = new TimeBasedRollingPolicy();
        timeBasedRollingPolicy.setContext(context);
        timeBasedRollingPolicy.setFileNamePattern(rootLogDirPath + str + "journal.%d.log");
        timeBasedRollingPolicy.setMaxHistory(5);
        timeBasedRollingPolicy.setParent(failoverRollingFileAppender);
        timeBasedRollingPolicy.start();
        failoverRollingFileAppender.setTriggeringPolicy(timeBasedRollingPolicy);
        failoverRollingFileAppender.start();
        Logger4 logger4M23799j = LoggerFactory2.m23799j("ROOT");
        Intrinsics.m19857d(logger4M23799j, "null cannot be cast to non-null type ch.qos.logback.classic.Logger");
        Logger logger = (Logger) logger4M23799j;
        logger.setLevel(Level.ALL);
        logger.addAppender(failoverRollingFileAppender);
        List<Status> copyOfStatusList = context.getStatusManager().getCopyOfStatusList();
        Intrinsics.m19858e(copyOfStatusList, "getCopyOfStatusList(...)");
        for (Status status : copyOfStatusList) {
            int level = status.getLevel();
            if (level == 1) {
                Logger2 logger2 = this.log;
                String message = status.getMessage();
                Intrinsics.m19858e(message, "getMessage(...)");
                logger2.warn(message);
            } else if (level != 2) {
                Logger2 logger3 = this.log;
                String message2 = status.getMessage();
                Intrinsics.m19858e(message2, "getMessage(...)");
                logger3.info(message2);
            } else {
                Logger2 logger4 = this.log;
                String message3 = status.getMessage();
                Intrinsics.m19858e(message3, "getMessage(...)");
                logger4.error(message3);
            }
        }
        this.log.info("Slf4f internal logger is initialized");
    }

    @Override // p509F2.InternalLogger
    /* JADX INFO: renamed from: f */
    public void mo1526f(LogLevel2 logLevel, String threadName, String label, String message) {
        Intrinsics.m19859f(logLevel, "logLevel");
        Intrinsics.m19859f(threadName, "threadName");
        Intrinsics.m19859f(label, "label");
        Intrinsics.m19859f(message, "message");
        Logger4 logger4M23799j = LoggerFactory2.m23799j(label);
        Intrinsics.m19858e(logger4M23799j, "getLogger(...)");
        m1608i(logger4M23799j, logLevel, m1607h(logLevel, threadName, label, message));
    }

    /* JADX INFO: renamed from: g */
    public final String m1606g(LogLevel2 logLevel2) {
        int i9 = a.f1337a[logLevel2.ordinal()];
        if (i9 == 1) {
            return "⬜ INFO ";
        }
        if (i9 == 2) {
            return "🟨 WARN ";
        }
        if (i9 == 3) {
            return "🟥 ERROR";
        }
        if (i9 == 4) {
            return "🟩 DEBUG";
        }
        if (i9 == 5) {
            return "🟫 TRACE";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: h */
    public final String m1607h(LogLevel2 logLevel, String threadName, String label, String message) {
        return new SimpleDateFormat("HH:mm:ss.SSS", Locale.US).format(new Date()) + " [" + threadName + "] " + m1606g(logLevel) + " " + label + " — " + message;
    }

    /* JADX INFO: renamed from: i */
    public final void m1608i(Logger4 logger4, LogLevel2 logLevel2, String str) {
        int i9 = a.f1337a[logLevel2.ordinal()];
        if (i9 == 1) {
            logger4.info(str);
            return;
        }
        if (i9 == 2) {
            logger4.warn(str);
            return;
        }
        if (i9 == 3) {
            logger4.error(str);
        } else if (i9 == 4) {
            logger4.debug(str);
        } else {
            if (i9 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            logger4.trace(str);
        }
    }
}
