package p348h;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.storage.LogLevel;
import com.adguard.corelibs.logger.NativeLogger;
import com.adguard.corelibs.logger.NativeLoggerLogLevel;
import com.adguard.dnslibs.proxy.DnsProxy;
import kotlin.InternalLoggerFactory;
import kotlin.LogLevel2;
import kotlin.Logger2;
import kotlin.LoggerConfigurator;
import kotlin.LoggerFactory;
import p323e7.NoWhenBranchMatchedException;
import p397l4.InterfaceC9496e;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p441p4.InterfaceC9929a;
import p441p4.ProcessFileSystemAdapter;
import p530x5.Tuple2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: h.k, reason: use source file name */
/* JADX INFO: compiled from: LoggerConfigurator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, m34209d2 = {"Lh/k;", "LC3/o;", "Lp4/a;", "storage", "Lp4/d;", "fsAdapter", "LC3/f;", "loggerFactory", "<init>", "(Lp4/a;Lp4/d;LC3/f;)V", "Lcom/adguard/android/storage/LogLevel;", "logLevel", "Le7/E;", "f", "(Lcom/adguard/android/storage/LogLevel;)V", "Ll4/e;", "e", "()Ll4/e;", "LC3/i;", "b", "(LC3/i;)V", "c", "Lp4/d;", DateTokenConverter.CONVERTER_KEY, "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LoggerConfigurator2 extends LoggerConfigurator {

    /* JADX INFO: renamed from: e */
    public static final Logger2 f32576e;

    /* JADX INFO: renamed from: f */
    public static final Logger2 f32577f;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ProcessFileSystemAdapter fsAdapter;

    /* JADX INFO: renamed from: h.k$b */
    /* JADX INFO: compiled from: LoggerConfigurator.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ EnumEntries<DnsProxy.LogLevel> f32579a = EnumEntries2.m35125a(DnsProxy.LogLevel.values());

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ EnumEntries<NativeLoggerLogLevel> f32580b = EnumEntries2.m35125a(NativeLoggerLogLevel.values());
    }

    /* JADX INFO: renamed from: h.k$c */
    /* JADX INFO: compiled from: LoggerConfigurator.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f32581a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f32582b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f32583c;

        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ int[] f32584d;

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
            f32581a = iArr;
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
            f32582b = iArr2;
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
            f32583c = iArr3;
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
            f32584d = iArr4;
        }
    }

    static {
        LoggerFactory loggerFactory = LoggerFactory.f756a;
        f32576e = loggerFactory.m1214a("DnsProxy log");
        f32577f = loggerFactory.m1214a("Native log");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoggerConfigurator2(InterfaceC9929a storage, ProcessFileSystemAdapter fsAdapter, InternalLoggerFactory loggerFactory) {
        super(storage, loggerFactory);
        Intrinsics3.m34267g(storage, "storage");
        Intrinsics3.m34267g(fsAdapter, "fsAdapter");
        Intrinsics3.m34267g(loggerFactory, "loggerFactory");
        this.fsAdapter = fsAdapter;
    }

    /* JADX INFO: renamed from: g */
    public static final void m29428g(int i10, String str) {
        int i11 = c.f32583c[b.f32579a.get(i10).ordinal()];
        if (i11 == 1) {
            Logger2 logger2 = f32576e;
            Intrinsics3.m34264d(str);
            logger2.info(str);
            return;
        }
        if (i11 == 2) {
            Logger2 logger3 = f32576e;
            Intrinsics3.m34264d(str);
            logger3.warn(str);
            return;
        }
        if (i11 == 3) {
            Logger2 logger4 = f32576e;
            Intrinsics3.m34264d(str);
            logger4.error(str);
        } else if (i11 == 4) {
            Logger2 logger5 = f32576e;
            Intrinsics3.m34264d(str);
            logger5.debug(str);
        } else {
            if (i11 != 5) {
                return;
            }
            Logger2 logger6 = f32576e;
            Intrinsics3.m34264d(str);
            logger6.trace(str);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m29429h(int i10, String str) {
        int i11 = c.f32584d[b.f32580b.get(i10).ordinal()];
        if (i11 == 1) {
            Logger2 logger2 = f32577f;
            Intrinsics3.m34264d(str);
            logger2.info(str);
            return;
        }
        if (i11 == 2) {
            Logger2 logger3 = f32577f;
            Intrinsics3.m34264d(str);
            logger3.warn(str);
            return;
        }
        if (i11 == 3) {
            Logger2 logger4 = f32577f;
            Intrinsics3.m34264d(str);
            logger4.error(str);
        } else if (i11 == 4) {
            Logger2 logger5 = f32577f;
            Intrinsics3.m34264d(str);
            logger5.debug(str);
        } else {
            if (i11 != 5) {
                return;
            }
            Logger2 logger6 = f32577f;
            Intrinsics3.m34264d(str);
            logger6.trace(str);
        }
    }

    @Override // kotlin.LoggerConfigurator
    /* JADX INFO: renamed from: b */
    public void mo1208b(LogLevel2 logLevel) {
        Tuple2 tuple2;
        Intrinsics3.m34267g(logLevel, "logLevel");
        super.mo1208b(logLevel);
        int i10 = c.f32582b[logLevel.ordinal()];
        if (i10 == 1) {
            tuple2 = new Tuple2(NativeLoggerLogLevel.INFO, DnsProxy.LogLevel.INFO);
        } else if (i10 == 2) {
            tuple2 = new Tuple2(NativeLoggerLogLevel.WARN, DnsProxy.LogLevel.WARN);
        } else if (i10 == 3) {
            tuple2 = new Tuple2(NativeLoggerLogLevel.ERROR, DnsProxy.LogLevel.ERROR);
        } else if (i10 == 4) {
            tuple2 = new Tuple2(NativeLoggerLogLevel.DEBUG, DnsProxy.LogLevel.DEBUG);
        } else {
            if (i10 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            tuple2 = new Tuple2(NativeLoggerLogLevel.TRACE, DnsProxy.LogLevel.TRACE);
        }
        NativeLoggerLogLevel nativeLoggerLogLevel = (NativeLoggerLogLevel) tuple2.m39958a();
        DnsProxy.setLogLevel((DnsProxy.LogLevel) tuple2.m39959b());
        DnsProxy.setLoggingCallback(new DnsProxy.LoggingCallback() { // from class: h.i
            @Override // com.adguard.dnslibs.proxy.DnsProxy.LoggingCallback
            public final void log(int i11, String str) {
                LoggerConfigurator2.m29428g(i11, str);
            }
        });
        NativeLogger.setDefaultLogLevel(nativeLoggerLogLevel);
        NativeLogger.setCallback(new NativeLogger.Callback() { // from class: h.j
            @Override // com.adguard.corelibs.logger.NativeLogger.Callback
            public final void log(int i11, String str) {
                LoggerConfigurator2.m29429h(i11, str);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC9496e m29430e() {
        InterfaceC9496e interfaceC9496eMo34367b;
        InterfaceC9496e interfaceC9496eMo9407d = this.fsAdapter.mo9407d();
        if (interfaceC9496eMo9407d == null || (interfaceC9496eMo34367b = interfaceC9496eMo9407d.mo34367b("log")) == null) {
            return null;
        }
        if (this.fsAdapter.mo9418o(interfaceC9496eMo34367b)) {
            this.fsAdapter.mo9409f(interfaceC9496eMo34367b);
        }
        if (this.fsAdapter.mo9418o(interfaceC9496eMo34367b)) {
            return interfaceC9496eMo34367b;
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final void m29431f(LogLevel logLevel) {
        LogLevel2 logLevel2;
        Intrinsics3.m34267g(logLevel, "logLevel");
        int i10 = c.f32581a[logLevel.ordinal()];
        if (i10 == 1) {
            logLevel2 = LogLevel2.Info;
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            logLevel2 = LogLevel2.Debug;
        }
        mo1208b(logLevel2);
    }
}
