package p509F2;

import androidx.core.os.EnvironmentCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.concurrent.CancellationException;
import p376m6.C6618b;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: F2.p, reason: use source file name */
/* JADX INFO: compiled from: LoggerExtenstions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a%\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\u000b\u001a\u00020\n*\u00020\u00002\n\u0010\t\u001a\u00060\u0007j\u0002`\bH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\r\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a!\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m19802d2 = {"LF2/n;", "", "message", "", "error", DateTokenConverter.CONVERTER_KEY, "(LF2/n;Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/String;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "failure", "Lm6/E;", "c", "(LF2/n;Ljava/lang/Exception;)V", "b", "(LF2/n;)Ljava/lang/String;", "a", "(Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/String;", "logging_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class LoggerExtenstions {
    /* JADX INFO: renamed from: a */
    public static final String m1577a(String str, Throwable th) {
        if (th == null) {
            return str;
        }
        return str + "\nError: " + th + "\nStacktrace:\n" + C6618b.m21598b(th);
    }

    /* JADX INFO: renamed from: b */
    public static final String m1578b(Logger2 logger2) {
        Intrinsics.m19859f(logger2, "<this>");
        C0364m c0364m = C0364m.f1312a;
        boolean zM1558n = c0364m.m1558n(logger2);
        String strMo1494f = EnvironmentCompat.MEDIA_UNKNOWN;
        if (zM1558n) {
            return EnvironmentCompat.MEDIA_UNKNOWN;
        }
        c0364m.m1550f(logger2);
        c0364m.m1549e(logger2);
        try {
            strMo1494f = logger2.getLabel();
            c0364m.m1552h(logger2);
        } catch (Exception unused) {
            C0364m.f1312a.m1552h(logger2);
            c0364m = C0364m.f1312a;
        } catch (Throwable th) {
            C0364m c0364m2 = C0364m.f1312a;
            c0364m2.m1552h(logger2);
            c0364m2.m1553i(logger2);
            throw th;
        }
        c0364m.m1553i(logger2);
        return strMo1494f;
    }

    /* JADX INFO: renamed from: c */
    public static final void m1579c(Logger2 logger2, Exception failure) {
        String strM1528a;
        Intrinsics.m19859f(logger2, "<this>");
        Intrinsics.m19859f(failure, "failure");
        String strM1578b = m1578b(logger2);
        LogFailures2 logFailures2 = LogFailures2.f1304a;
        int i9 = LogFailures2.a.f1309a[logFailures2.m1533f(strM1578b, "message supplier").m1519a().ordinal()];
        if (i9 == 1) {
            strM1528a = logFailures2.m1528a(strM1578b, "message supplier", failure);
        } else {
            if (i9 != 2) {
                return;
            }
            strM1528a = "Logging failure: further message supplier failures in " + strM1578b + " are not reported";
        }
        try {
            logger2.error(strM1528a);
        } catch (Exception unused) {
            LogFailures2.f1304a.m1538k(strM1528a);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final String m1580d(Logger2 logger2, String message, Throwable th) {
        Intrinsics.m19859f(logger2, "<this>");
        Intrinsics.m19859f(message, "message");
        try {
            return m1577a(message, th);
        } catch (CancellationException e9) {
            throw e9;
        } catch (Exception e10) {
            String strM1578b = m1578b(logger2);
            LogFailures2.f1304a.m1535h(LogFailures2.f1304a.m1533f(strM1578b, "formatter"), strM1578b, "formatter", e10);
            return message;
        }
    }
}
