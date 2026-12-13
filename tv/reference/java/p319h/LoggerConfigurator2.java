package p319h;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.storage.LogLevel;
import com.adguard.corelibs.logger.NativeLogger;
import com.adguard.corelibs.logger.NativeLoggerLogLevel;
import com.adguard.dnslibs.proxy.DnsProxy;
import p376m6.NoWhenBranchMatchedException;
import p393o3.InterfaceC6792c;
import p433s3.InterfaceC7058a;
import p433s3.ProcessFileSystemAdapter;
import p444t4.Tuple2;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p509F2.InternalLoggerFactory;
import p509F2.LogLevel2;
import p509F2.Logger2;
import p509F2.LoggerConfigurator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h.k, reason: use source file name */
/* JADX INFO: compiled from: LoggerConfigurator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, m19802d2 = {"Lh/k;", "LF2/o;", "Ls3/a;", "storage", "Ls3/d;", "fsAdapter", "LF2/f;", "loggerFactory", "<init>", "(Ls3/a;Ls3/d;LF2/f;)V", "Lcom/adguard/android/storage/LogLevel;", "logLevel", "Lm6/E;", "f", "(Lcom/adguard/android/storage/LogLevel;)V", "Lo3/c;", "e", "()Lo3/c;", "LF2/i;", "b", "(LF2/i;)V", "c", "Ls3/d;", DateTokenConverter.CONVERTER_KEY, "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class LoggerConfigurator2 extends LoggerConfigurator {

    /* JADX INFO: renamed from: e */
    public static final Logger2 f13684e;

    /* JADX INFO: renamed from: f */
    public static final Logger2 f13685f;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ProcessFileSystemAdapter fsAdapter;

    /* JADX INFO: renamed from: h.k$b */
    /* JADX INFO: compiled from: LoggerConfigurator.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ EnumEntries<DnsProxy.LogLevel> f13687a = EnumEntries2.m25252a(DnsProxy.LogLevel.values());

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ EnumEntries<NativeLoggerLogLevel> f13688b = EnumEntries2.m25252a(NativeLoggerLogLevel.values());
    }

    /* JADX INFO: renamed from: h.k$c */
    /* JADX INFO: compiled from: LoggerConfigurator.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f13689a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f13690b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f13691c;

        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ int[] f13692d;

        static {
            int[] iArr = new int[LogLevel.values().length];
            try {
                iArr[LogLevel.Default.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LogLevel.Debug.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f13689a = iArr;
            int[] iArr2 = new int[LogLevel2.values().length];
            try {
                iArr2[LogLevel2.Info.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[LogLevel2.Warn.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[LogLevel2.Error.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[LogLevel2.Debug.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[LogLevel2.Trace.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            f13690b = iArr2;
            int[] iArr3 = new int[DnsProxy.LogLevel.values().length];
            try {
                iArr3[DnsProxy.LogLevel.INFO.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[DnsProxy.LogLevel.WARN.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[DnsProxy.LogLevel.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[DnsProxy.LogLevel.DEBUG.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[DnsProxy.LogLevel.TRACE.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            f13691c = iArr3;
            int[] iArr4 = new int[NativeLoggerLogLevel.values().length];
            try {
                iArr4[NativeLoggerLogLevel.INFO.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr4[NativeLoggerLogLevel.WARN.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr4[NativeLoggerLogLevel.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr4[NativeLoggerLogLevel.DEBUG.ordinal()] = 4;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr4[NativeLoggerLogLevel.TRACE.ordinal()] = 5;
            } catch (NoSuchFieldError unused17) {
            }
            f13692d = iArr4;
        }
    }

    static {
        LoggerFactory loggerFactory = LoggerFactory.f1319a;
        f13684e = loggerFactory.m1581a("DnsProxy log");
        f13685f = loggerFactory.m1581a("Native log");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoggerConfigurator2(InterfaceC7058a storage, ProcessFileSystemAdapter fsAdapter, InternalLoggerFactory loggerFactory) {
        super(storage, loggerFactory);
        Intrinsics.m19859f(storage, "storage");
        Intrinsics.m19859f(fsAdapter, "fsAdapter");
        Intrinsics.m19859f(loggerFactory, "loggerFactory");
        this.fsAdapter = fsAdapter;
    }

    /* JADX INFO: renamed from: g */
    public static final void m15323g(int i9, String str) {
        int i10 = c.f13691c[b.f13687a.get(i9).ordinal()];
        if (i10 == 1) {
            Logger2 logger2 = f13684e;
            Intrinsics.m19856c(str);
            logger2.info(str);
            return;
        }
        if (i10 == 2) {
            Logger2 logger3 = f13684e;
            Intrinsics.m19856c(str);
            logger3.warn(str);
            return;
        }
        if (i10 == 3) {
            Logger2 logger4 = f13684e;
            Intrinsics.m19856c(str);
            logger4.error(str);
        } else if (i10 == 4) {
            Logger2 logger5 = f13684e;
            Intrinsics.m19856c(str);
            logger5.debug(str);
        } else {
            if (i10 != 5) {
                return;
            }
            Logger2 logger6 = f13684e;
            Intrinsics.m19856c(str);
            logger6.trace(str);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m15324h(int i9, String str) {
        int i10 = c.f13692d[b.f13688b.get(i9).ordinal()];
        if (i10 == 1) {
            Logger2 logger2 = f13685f;
            Intrinsics.m19856c(str);
            logger2.info(str);
            return;
        }
        if (i10 == 2) {
            Logger2 logger3 = f13685f;
            Intrinsics.m19856c(str);
            logger3.warn(str);
            return;
        }
        if (i10 == 3) {
            Logger2 logger4 = f13685f;
            Intrinsics.m19856c(str);
            logger4.error(str);
        } else if (i10 == 4) {
            Logger2 logger5 = f13685f;
            Intrinsics.m19856c(str);
            logger5.debug(str);
        } else {
            if (i10 != 5) {
                return;
            }
            Logger2 logger6 = f13685f;
            Intrinsics.m19856c(str);
            logger6.trace(str);
        }
    }

    @Override // p509F2.LoggerConfigurator
    /* JADX INFO: renamed from: b */
    public void mo1575b(LogLevel2 logLevel) {
        Tuple2 tuple2;
        Intrinsics.m19859f(logLevel, "logLevel");
        super.mo1575b(logLevel);
        int i9 = c.f13690b[logLevel.ordinal()];
        if (i9 == 1) {
            tuple2 = new Tuple2(NativeLoggerLogLevel.INFO, DnsProxy.LogLevel.INFO);
        } else if (i9 == 2) {
            tuple2 = new Tuple2(NativeLoggerLogLevel.WARN, DnsProxy.LogLevel.WARN);
        } else if (i9 == 3) {
            tuple2 = new Tuple2(NativeLoggerLogLevel.ERROR, DnsProxy.LogLevel.ERROR);
        } else if (i9 == 4) {
            tuple2 = new Tuple2(NativeLoggerLogLevel.DEBUG, DnsProxy.LogLevel.DEBUG);
        } else {
            if (i9 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            tuple2 = new Tuple2(NativeLoggerLogLevel.TRACE, DnsProxy.LogLevel.TRACE);
        }
        NativeLoggerLogLevel nativeLoggerLogLevel = (NativeLoggerLogLevel) tuple2.m24763a();
        DnsProxy.setLogLevel((DnsProxy.LogLevel) tuple2.m24764b());
        DnsProxy.setLoggingCallback(new DnsProxy.LoggingCallback() { // from class: h.i
            @Override // com.adguard.dnslibs.proxy.DnsProxy.LoggingCallback
            public final void log(int i10, String str) {
                LoggerConfigurator2.m15323g(i10, str);
            }
        });
        NativeLogger.setDefaultLogLevel(nativeLoggerLogLevel);
        NativeLogger.setCallback(new NativeLogger.Callback() { // from class: h.j
            @Override // com.adguard.corelibs.logger.NativeLogger.Callback
            public final void log(int i10, String str) {
                LoggerConfigurator2.m15324h(i10, str);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC6792c m15325e() {
        InterfaceC6792c interfaceC6792cMo22546b;
        InterfaceC6792c interfaceC6792cMo18810e = this.fsAdapter.mo18810e();
        if (interfaceC6792cMo18810e == null || (interfaceC6792cMo22546b = interfaceC6792cMo18810e.mo22546b("log")) == null) {
            return null;
        }
        if (this.fsAdapter.mo18833r(interfaceC6792cMo22546b)) {
            this.fsAdapter.mo18829n(interfaceC6792cMo22546b);
        }
        if (this.fsAdapter.mo18833r(interfaceC6792cMo22546b)) {
            return interfaceC6792cMo22546b;
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final void m15326f(LogLevel logLevel) {
        LogLevel2 logLevel2;
        Intrinsics.m19859f(logLevel, "logLevel");
        int i9 = c.f13689a[logLevel.ordinal()];
        if (i9 == 1) {
            logLevel2 = LogLevel2.Info;
        } else {
            if (i9 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            logLevel2 = LogLevel2.Debug;
        }
        mo1575b(logLevel2);
    }
}
