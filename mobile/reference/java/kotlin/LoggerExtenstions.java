package kotlin;

import androidx.core.os.EnvironmentCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.concurrent.CancellationException;
import p323e7.C8050b;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: C3.p, reason: use source file name */
/* JADX INFO: compiled from: LoggerExtenstions.kt */
/* JADX INFO: loaded from: classes2.dex */
@p568kotlin.Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a%\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\u000b\u001a\u00020\n*\u00020\u00002\n\u0010\t\u001a\u00060\u0007j\u0002`\bH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\r\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a!\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"LC3/n;", "", "message", "", "error", DateTokenConverter.CONVERTER_KEY, "(LC3/n;Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/String;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "failure", "Le7/E;", "c", "(LC3/n;Ljava/lang/Exception;)V", "b", "(LC3/n;)Ljava/lang/String;", "a", "(Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/String;", "logging_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class LoggerExtenstions {
    /* JADX INFO: renamed from: a */
    public static final String m1210a(String str, Throwable th) {
        if (th == null) {
            return str;
        }
        return str + "\nError: " + th + "\nStacktrace:\n" + C8050b.m27654b(th);
    }

    /* JADX INFO: renamed from: b */
    public static final String m1211b(Logger2 logger2) {
        Intrinsics3.m34267g(logger2, "<this>");
        C0256m c0256m = C0256m.f749a;
        boolean zM1190n = c0256m.m1190n(logger2);
        String strMo1125f = EnvironmentCompat.MEDIA_UNKNOWN;
        if (zM1190n) {
            return EnvironmentCompat.MEDIA_UNKNOWN;
        }
        c0256m.m1182f(logger2);
        c0256m.m1181e(logger2);
        try {
            strMo1125f = logger2.getLabel();
            c0256m.m1184h(logger2);
        } catch (Exception unused) {
            C0256m.f749a.m1184h(logger2);
            c0256m = C0256m.f749a;
        } catch (Throwable th) {
            C0256m c0256m2 = C0256m.f749a;
            c0256m2.m1184h(logger2);
            c0256m2.m1185i(logger2);
            throw th;
        }
        c0256m.m1185i(logger2);
        return strMo1125f;
    }

    /* JADX INFO: renamed from: c */
    public static final void m1212c(Logger2 logger2, Exception failure) {
        String strM1160a;
        Intrinsics3.m34267g(logger2, "<this>");
        Intrinsics3.m34267g(failure, "failure");
        String strM1211b = m1211b(logger2);
        LogFailures2 logFailures2 = LogFailures2.f741a;
        int i10 = LogFailures2.a.f746a[logFailures2.m1165f(strM1211b, "message supplier").m1151a().ordinal()];
        if (i10 == 1) {
            strM1160a = logFailures2.m1160a(strM1211b, "message supplier", failure);
        } else {
            if (i10 != 2) {
                return;
            }
            strM1160a = "Logging failure: further message supplier failures in " + strM1211b + " are not reported";
        }
        try {
            logger2.error(strM1160a);
        } catch (Exception unused) {
            LogFailures2.f741a.m1170k(strM1160a);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final String m1213d(Logger2 logger2, String message, Throwable th) {
        Intrinsics3.m34267g(logger2, "<this>");
        Intrinsics3.m34267g(message, "message");
        try {
            return m1210a(message, th);
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception e11) {
            String strM1211b = m1211b(logger2);
            LogFailures2.f741a.m1167h(LogFailures2.f741a.m1165f(strM1211b, "formatter"), strM1211b, "formatter", e11);
            return message;
        }
    }
}
