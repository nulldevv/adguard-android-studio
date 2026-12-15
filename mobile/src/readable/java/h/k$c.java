package h;

import C3.i;
import com.adguard.android.storage.LogLevel;
import com.adguard.corelibs.logger.NativeLoggerLogLevel;

/** LoggerConfigurator.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class k$c {
    private k$c() {}

    public static final int[] a;
    public static final int[] b;
    public static final int[] c;
    public static final int[] d;

    static {
        int[] caseByOrdinal = new int[LogLevel.values().length];

        try {
            caseByOrdinal[LogLevel.Default.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[LogLevel.Debug.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
        caseByOrdinal = new int[i.values().length];

        try {
            caseByOrdinal[i.Info.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[i.Warn.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[i.Error.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            caseByOrdinal[i.Debug.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            caseByOrdinal[i.Trace.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        b = caseByOrdinal;
        caseByOrdinal = new int[com.adguard.dnslibs.proxy.DnsProxy.LogLevel.values().length];

        try {
            caseByOrdinal[com.adguard.dnslibs.proxy.DnsProxy.LogLevel.INFO.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        try {
            caseByOrdinal[com.adguard.dnslibs.proxy.DnsProxy.LogLevel.WARN.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError9) {
        }

        try {
            caseByOrdinal[com.adguard.dnslibs.proxy.DnsProxy.LogLevel.ERROR.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError10) {
        }

        try {
            caseByOrdinal[com.adguard.dnslibs.proxy.DnsProxy.LogLevel.DEBUG.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError11) {
        }

        try {
            caseByOrdinal[com.adguard.dnslibs.proxy.DnsProxy.LogLevel.TRACE.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError12) {
        }

        c = caseByOrdinal;
        caseByOrdinal = new int[NativeLoggerLogLevel.values().length];

        try {
            caseByOrdinal[NativeLoggerLogLevel.INFO.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError13) {
        }

        try {
            caseByOrdinal[NativeLoggerLogLevel.WARN.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError14) {
        }

        try {
            caseByOrdinal[NativeLoggerLogLevel.ERROR.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError15) {
        }

        try {
            caseByOrdinal[NativeLoggerLogLevel.DEBUG.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError16) {
        }

        try {
            caseByOrdinal[NativeLoggerLogLevel.TRACE.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError17) {
        }

        d = caseByOrdinal;
    }
}
