package kotlin;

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
import p323e7.NoWhenBranchMatchedException;
import p435o9.ILoggerFactory;
import p435o9.Logger4;
import p435o9.LoggerFactory2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: C3.t, reason: use source file name */
/* JADX INFO: compiled from: Slf4jInternalLogger.kt */
/* JADX INFO: loaded from: classes2.dex */
@p568kotlin.Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\f\u0010\rJ/\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u0002*\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0013\u001a\u00020\u000b*\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m34209d2 = {"LC3/t;", "LC3/e;", "", "rootLogDirPath", "<init>", "(Ljava/lang/String;)V", "LC3/i;", "logLevel", "threadName", "label", "message", "Le7/E;", "f", "(LC3/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "h", "(LC3/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "g", "(LC3/i;)Ljava/lang/String;", "Lo9/c;", IntegerTokenConverter.CONVERTER_KEY, "(Lo9/c;LC3/i;Ljava/lang/String;)V", "LC3/n;", "c", "LC3/n;", "log", "logging_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Slf4jInternalLogger extends InternalLogger {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Logger2 log;

    /* JADX INFO: renamed from: C3.t$a */
    /* JADX INFO: compiled from: Slf4jInternalLogger.kt */
    @p568kotlin.Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f774a;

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
            f774a = iArr;
        }
    }

    public Slf4jInternalLogger(String rootLogDirPath) {
        Intrinsics3.m34267g(rootLogDirPath, "rootLogDirPath");
        Logger2 logger2M1215b = LoggerFactory.f756a.m1215b(Reflection.m34216b(Slf4jInternalLogger.class));
        this.log = logger2M1215b;
        logger2M1215b.info("Slf4j internal logger is initializing...");
        logger2M1215b.info("Root log directory: " + rootLogDirPath);
        ILoggerFactory iLoggerFactoryM36848h = LoggerFactory2.m36848h();
        Intrinsics3.m34265e(iLoggerFactoryM36848h, "null cannot be cast to non-null type ch.qos.logback.core.Context");
        Context context = (Context) iLoggerFactoryM36848h;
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
        Logger4 logger4M36850j = LoggerFactory2.m36850j("ROOT");
        Intrinsics3.m34265e(logger4M36850j, "null cannot be cast to non-null type ch.qos.logback.classic.Logger");
        Logger logger = (Logger) logger4M36850j;
        logger.setLevel(Level.ALL);
        logger.addAppender(failoverRollingFileAppender);
        List<Status> copyOfStatusList = context.getStatusManager().getCopyOfStatusList();
        Intrinsics3.m34266f(copyOfStatusList, "getCopyOfStatusList(...)");
        for (Status status : copyOfStatusList) {
            int level = status.getLevel();
            if (level == 1) {
                Logger2 logger2 = this.log;
                String message = status.getMessage();
                Intrinsics3.m34266f(message, "getMessage(...)");
                logger2.warn(message);
            } else if (level != 2) {
                Logger2 logger3 = this.log;
                String message2 = status.getMessage();
                Intrinsics3.m34266f(message2, "getMessage(...)");
                logger3.info(message2);
            } else {
                Logger2 logger4 = this.log;
                String message3 = status.getMessage();
                Intrinsics3.m34266f(message3, "getMessage(...)");
                logger4.error(message3);
            }
        }
        this.log.info("Slf4f internal logger is initialized");
    }

    @Override // kotlin.InternalLogger
    /* JADX INFO: renamed from: f */
    public void mo1158f(LogLevel2 logLevel, String threadName, String label, String message) {
        Intrinsics3.m34267g(logLevel, "logLevel");
        Intrinsics3.m34267g(threadName, "threadName");
        Intrinsics3.m34267g(label, "label");
        Intrinsics3.m34267g(message, "message");
        Logger4 logger4M36850j = LoggerFactory2.m36850j(label);
        Intrinsics3.m34266f(logger4M36850j, "getLogger(...)");
        m1241i(logger4M36850j, logLevel, m1240h(logLevel, threadName, label, message));
    }

    /* JADX INFO: renamed from: g */
    public final String m1239g(LogLevel2 logLevel2) {
        int i10 = a.f774a[logLevel2.ordinal()];
        if (i10 == 1) {
            return "⬜ INFO ";
        }
        if (i10 == 2) {
            return "🟨 WARN ";
        }
        if (i10 == 3) {
            return "🟥 ERROR";
        }
        if (i10 == 4) {
            return "🟩 DEBUG";
        }
        if (i10 == 5) {
            return "🟫 TRACE";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: h */
    public final String m1240h(LogLevel2 logLevel, String threadName, String label, String message) {
        return new SimpleDateFormat("HH:mm:ss.SSS", Locale.US).format(new Date()) + " [" + threadName + "] " + m1239g(logLevel) + " " + label + " — " + message;
    }

    /* JADX INFO: renamed from: i */
    public final void m1241i(Logger4 logger4, LogLevel2 logLevel2, String str) {
        int i10 = a.f774a[logLevel2.ordinal()];
        if (i10 == 1) {
            logger4.info(str);
            return;
        }
        if (i10 == 2) {
            logger4.warn(str);
            return;
        }
        if (i10 == 3) {
            logger4.error(str);
        } else if (i10 == 4) {
            logger4.debug(str);
        } else {
            if (i10 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            logger4.trace(str);
        }
    }
}
