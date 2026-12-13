package kotlin;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p488t7.InterfaceC10177a;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: C3.u, reason: use source file name */
/* JADX INFO: compiled from: ThreadNameAwareLogger.kt */
/* JADX INFO: loaded from: classes2.dex */
@p568kotlin.Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b`\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\b\u0010\u0007J#\u0010\t\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\t\u0010\u0007J#\u0010\n\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\n\u0010\u0007J#\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u000b\u0010\u0007¨\u0006\f"}, m34209d2 = {"LC3/u;", "LC3/n;", "", "message", "callerThreadName", "Le7/E;", "p", "(Ljava/lang/String;Ljava/lang/String;)V", "h", "q", IntegerTokenConverter.CONVERTER_KEY, "l", "logging_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface ThreadNameAwareLogger extends Logger2 {

    /* JADX INFO: renamed from: C3.u$a */
    /* JADX INFO: compiled from: ThreadNameAwareLogger.kt */
    @p568kotlin.Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static void m1242a(ThreadNameAwareLogger threadNameAwareLogger, String message) {
            Intrinsics3.m34267g(message, "message");
            m1256o(threadNameAwareLogger, message, null, 2, null);
        }

        /* JADX INFO: renamed from: b */
        public static void m1243b(ThreadNameAwareLogger threadNameAwareLogger, String message, Throwable th) {
            Intrinsics3.m34267g(message, "message");
            Logger2.a.m1192a(threadNameAwareLogger, message, th);
        }

        /* JADX INFO: renamed from: c */
        public static void m1244c(ThreadNameAwareLogger threadNameAwareLogger, InterfaceC10177a<String> messageGetter) {
            Intrinsics3.m34267g(messageGetter, "messageGetter");
            Logger2.a.m1193b(threadNameAwareLogger, messageGetter);
        }

        /* JADX INFO: renamed from: d */
        public static void m1245d(ThreadNameAwareLogger threadNameAwareLogger, String message) {
            Intrinsics3.m34267g(message, "message");
            m1257p(threadNameAwareLogger, message, null, 2, null);
        }

        /* JADX INFO: renamed from: e */
        public static void m1246e(ThreadNameAwareLogger threadNameAwareLogger, String message, Throwable th) {
            Intrinsics3.m34267g(message, "message");
            Logger2.a.m1194c(threadNameAwareLogger, message, th);
        }

        /* JADX INFO: renamed from: f */
        public static void m1247f(ThreadNameAwareLogger threadNameAwareLogger, String message) {
            Intrinsics3.m34267g(message, "message");
            Logger2.a.m1195d(threadNameAwareLogger, message);
        }

        /* JADX INFO: renamed from: g */
        public static void m1248g(ThreadNameAwareLogger threadNameAwareLogger, String message, Throwable th) {
            Intrinsics3.m34267g(message, "message");
            Logger2.a.m1196e(threadNameAwareLogger, message, th);
        }

        /* JADX INFO: renamed from: h */
        public static void m1249h(ThreadNameAwareLogger threadNameAwareLogger, InterfaceC10177a<String> messageGetter) {
            Intrinsics3.m34267g(messageGetter, "messageGetter");
            Logger2.a.m1197f(threadNameAwareLogger, messageGetter);
        }

        /* JADX INFO: renamed from: i */
        public static void m1250i(ThreadNameAwareLogger threadNameAwareLogger, String message) {
            Intrinsics3.m34267g(message, "message");
            m1258q(threadNameAwareLogger, message, null, 2, null);
        }

        /* JADX INFO: renamed from: j */
        public static void m1251j(ThreadNameAwareLogger threadNameAwareLogger, String message, Throwable th) {
            Intrinsics3.m34267g(message, "message");
            Logger2.a.m1198g(threadNameAwareLogger, message, th);
        }

        /* JADX INFO: renamed from: k */
        public static void m1252k(ThreadNameAwareLogger threadNameAwareLogger, String message) {
            Intrinsics3.m34267g(message, "message");
            Logger2.a.m1199h(threadNameAwareLogger, message);
        }

        /* JADX INFO: renamed from: l */
        public static void m1253l(ThreadNameAwareLogger threadNameAwareLogger, Throwable th, InterfaceC10177a<String> messageGetter) {
            Intrinsics3.m34267g(messageGetter, "messageGetter");
            Logger2.a.m1200i(threadNameAwareLogger, th, messageGetter);
        }

        /* JADX INFO: renamed from: m */
        public static void m1254m(ThreadNameAwareLogger threadNameAwareLogger, InterfaceC10177a<String> messageGetter) {
            Intrinsics3.m34267g(messageGetter, "messageGetter");
            Logger2.a.m1201j(threadNameAwareLogger, messageGetter);
        }

        /* JADX INFO: renamed from: n */
        public static boolean m1255n(ThreadNameAwareLogger threadNameAwareLogger) {
            return Logger2.a.m1202k(threadNameAwareLogger);
        }

        /* JADX INFO: renamed from: o */
        public static /* synthetic */ void m1256o(ThreadNameAwareLogger threadNameAwareLogger, String str, String str2, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendDebug");
            }
            if ((i10 & 2) != 0) {
                str2 = null;
            }
            threadNameAwareLogger.mo1147i(str, str2);
        }

        /* JADX INFO: renamed from: p */
        public static /* synthetic */ void m1257p(ThreadNameAwareLogger threadNameAwareLogger, String str, String str2, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendError");
            }
            if ((i10 & 2) != 0) {
                str2 = null;
            }
            threadNameAwareLogger.mo1150q(str, str2);
        }

        /* JADX INFO: renamed from: q */
        public static /* synthetic */ void m1258q(ThreadNameAwareLogger threadNameAwareLogger, String str, String str2, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendInfo");
            }
            if ((i10 & 2) != 0) {
                str2 = null;
            }
            threadNameAwareLogger.mo1149p(str, str2);
        }

        /* JADX INFO: renamed from: r */
        public static /* synthetic */ void m1259r(ThreadNameAwareLogger threadNameAwareLogger, String str, String str2, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendTrace");
            }
            if ((i10 & 2) != 0) {
                str2 = null;
            }
            threadNameAwareLogger.mo1148l(str, str2);
        }

        /* JADX INFO: renamed from: s */
        public static /* synthetic */ void m1260s(ThreadNameAwareLogger threadNameAwareLogger, String str, String str2, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendWarn");
            }
            if ((i10 & 2) != 0) {
                str2 = null;
            }
            threadNameAwareLogger.mo1146h(str, str2);
        }

        /* JADX INFO: renamed from: t */
        public static void m1261t(ThreadNameAwareLogger threadNameAwareLogger, String message) {
            Intrinsics3.m34267g(message, "message");
            m1259r(threadNameAwareLogger, message, null, 2, null);
        }

        /* JADX INFO: renamed from: u */
        public static void m1262u(ThreadNameAwareLogger threadNameAwareLogger, String message) {
            Intrinsics3.m34267g(message, "message");
            m1260s(threadNameAwareLogger, message, null, 2, null);
        }

        /* JADX INFO: renamed from: v */
        public static void m1263v(ThreadNameAwareLogger threadNameAwareLogger, String message, Throwable th) {
            Intrinsics3.m34267g(message, "message");
            Logger2.a.m1203l(threadNameAwareLogger, message, th);
        }

        /* JADX INFO: renamed from: w */
        public static void m1264w(ThreadNameAwareLogger threadNameAwareLogger, String message) {
            Intrinsics3.m34267g(message, "message");
            Logger2.a.m1204m(threadNameAwareLogger, message);
        }

        /* JADX INFO: renamed from: x */
        public static void m1265x(ThreadNameAwareLogger threadNameAwareLogger, String message, Throwable th) {
            Intrinsics3.m34267g(message, "message");
            Logger2.a.m1205n(threadNameAwareLogger, message, th);
        }

        /* JADX INFO: renamed from: y */
        public static void m1266y(ThreadNameAwareLogger threadNameAwareLogger, InterfaceC10177a<String> messageGetter) {
            Intrinsics3.m34267g(messageGetter, "messageGetter");
            Logger2.a.m1206o(threadNameAwareLogger, messageGetter);
        }
    }

    /* JADX INFO: renamed from: h */
    void mo1146h(String message, String callerThreadName);

    /* JADX INFO: renamed from: i */
    void mo1147i(String message, String callerThreadName);

    /* JADX INFO: renamed from: l */
    void mo1148l(String message, String callerThreadName);

    /* JADX INFO: renamed from: p */
    void mo1149p(String message, String callerThreadName);

    /* JADX INFO: renamed from: q */
    void mo1150q(String message, String callerThreadName);
}
