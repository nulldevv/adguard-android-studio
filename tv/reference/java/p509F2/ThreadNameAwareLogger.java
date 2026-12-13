package p509F2;

import p016B6.InterfaceC0107a;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: F2.u, reason: use source file name */
/* JADX INFO: compiled from: ThreadNameAwareLogger.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b`\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\b\u0010\u0007J#\u0010\t\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\t\u0010\u0007J#\u0010\n\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\n\u0010\u0007J#\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u000b\u0010\u0007¨\u0006\f"}, m19802d2 = {"LF2/u;", "LF2/n;", "", "message", "callerThreadName", "Lm6/E;", "m", "(Ljava/lang/String;Ljava/lang/String;)V", "g", "o", "h", "j", "logging_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface ThreadNameAwareLogger extends Logger2 {

    /* JADX INFO: renamed from: F2.u$a */
    /* JADX INFO: compiled from: ThreadNameAwareLogger.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static void m1609a(ThreadNameAwareLogger threadNameAwareLogger, InterfaceC0107a<String> messageGetter) {
            Intrinsics.m19859f(messageGetter, "messageGetter");
            Logger2.a.m1560a(threadNameAwareLogger, messageGetter);
        }

        /* JADX INFO: renamed from: b */
        public static void m1610b(ThreadNameAwareLogger threadNameAwareLogger, String message) {
            Intrinsics.m19859f(message, "message");
            m1622n(threadNameAwareLogger, message, null, 2, null);
        }

        /* JADX INFO: renamed from: c */
        public static void m1611c(ThreadNameAwareLogger threadNameAwareLogger, String message, Throwable th) {
            Intrinsics.m19859f(message, "message");
            Logger2.a.m1561b(threadNameAwareLogger, message, th);
        }

        /* JADX INFO: renamed from: d */
        public static void m1612d(ThreadNameAwareLogger threadNameAwareLogger, String message) {
            Intrinsics.m19859f(message, "message");
            m1623o(threadNameAwareLogger, message, null, 2, null);
        }

        /* JADX INFO: renamed from: e */
        public static void m1613e(ThreadNameAwareLogger threadNameAwareLogger, String message, Throwable th) {
            Intrinsics.m19859f(message, "message");
            Logger2.a.m1562c(threadNameAwareLogger, message, th);
        }

        /* JADX INFO: renamed from: f */
        public static void m1614f(ThreadNameAwareLogger threadNameAwareLogger, InterfaceC0107a<String> messageGetter) {
            Intrinsics.m19859f(messageGetter, "messageGetter");
            Logger2.a.m1563d(threadNameAwareLogger, messageGetter);
        }

        /* JADX INFO: renamed from: g */
        public static void m1615g(ThreadNameAwareLogger threadNameAwareLogger, String message) {
            Intrinsics.m19859f(message, "message");
            Logger2.a.m1564e(threadNameAwareLogger, message);
        }

        /* JADX INFO: renamed from: h */
        public static void m1616h(ThreadNameAwareLogger threadNameAwareLogger, String message, Throwable th) {
            Intrinsics.m19859f(message, "message");
            Logger2.a.m1565f(threadNameAwareLogger, message, th);
        }

        /* JADX INFO: renamed from: i */
        public static void m1617i(ThreadNameAwareLogger threadNameAwareLogger, String message) {
            Intrinsics.m19859f(message, "message");
            m1624p(threadNameAwareLogger, message, null, 2, null);
        }

        /* JADX INFO: renamed from: j */
        public static void m1618j(ThreadNameAwareLogger threadNameAwareLogger, String message, Throwable th) {
            Intrinsics.m19859f(message, "message");
            Logger2.a.m1566g(threadNameAwareLogger, message, th);
        }

        /* JADX INFO: renamed from: k */
        public static void m1619k(ThreadNameAwareLogger threadNameAwareLogger, String message) {
            Intrinsics.m19859f(message, "message");
            Logger2.a.m1568i(threadNameAwareLogger, message);
        }

        /* JADX INFO: renamed from: l */
        public static void m1620l(ThreadNameAwareLogger threadNameAwareLogger, Throwable th, InterfaceC0107a<String> messageGetter) {
            Intrinsics.m19859f(messageGetter, "messageGetter");
            Logger2.a.m1569j(threadNameAwareLogger, th, messageGetter);
        }

        /* JADX INFO: renamed from: m */
        public static boolean m1621m(ThreadNameAwareLogger threadNameAwareLogger) {
            return Logger2.a.m1570k(threadNameAwareLogger);
        }

        /* JADX INFO: renamed from: n */
        public static /* synthetic */ void m1622n(ThreadNameAwareLogger threadNameAwareLogger, String str, String str2, int i9, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendDebug");
            }
            if ((i9 & 2) != 0) {
                str2 = null;
            }
            threadNameAwareLogger.mo1515h(str, str2);
        }

        /* JADX INFO: renamed from: o */
        public static /* synthetic */ void m1623o(ThreadNameAwareLogger threadNameAwareLogger, String str, String str2, int i9, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendError");
            }
            if ((i9 & 2) != 0) {
                str2 = null;
            }
            threadNameAwareLogger.mo1518o(str, str2);
        }

        /* JADX INFO: renamed from: p */
        public static /* synthetic */ void m1624p(ThreadNameAwareLogger threadNameAwareLogger, String str, String str2, int i9, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendInfo");
            }
            if ((i9 & 2) != 0) {
                str2 = null;
            }
            threadNameAwareLogger.mo1517m(str, str2);
        }

        /* JADX INFO: renamed from: q */
        public static /* synthetic */ void m1625q(ThreadNameAwareLogger threadNameAwareLogger, String str, String str2, int i9, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendTrace");
            }
            if ((i9 & 2) != 0) {
                str2 = null;
            }
            threadNameAwareLogger.mo1516j(str, str2);
        }

        /* JADX INFO: renamed from: r */
        public static /* synthetic */ void m1626r(ThreadNameAwareLogger threadNameAwareLogger, String str, String str2, int i9, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendWarn");
            }
            if ((i9 & 2) != 0) {
                str2 = null;
            }
            threadNameAwareLogger.mo1514g(str, str2);
        }

        /* JADX INFO: renamed from: s */
        public static void m1627s(ThreadNameAwareLogger threadNameAwareLogger, String message) {
            Intrinsics.m19859f(message, "message");
            m1625q(threadNameAwareLogger, message, null, 2, null);
        }

        /* JADX INFO: renamed from: t */
        public static void m1628t(ThreadNameAwareLogger threadNameAwareLogger, String message) {
            Intrinsics.m19859f(message, "message");
            m1626r(threadNameAwareLogger, message, null, 2, null);
        }

        /* JADX INFO: renamed from: u */
        public static void m1629u(ThreadNameAwareLogger threadNameAwareLogger, String message, Throwable th) {
            Intrinsics.m19859f(message, "message");
            Logger2.a.m1571l(threadNameAwareLogger, message, th);
        }

        /* JADX INFO: renamed from: v */
        public static void m1630v(ThreadNameAwareLogger threadNameAwareLogger, InterfaceC0107a<String> messageGetter) {
            Intrinsics.m19859f(messageGetter, "messageGetter");
            Logger2.a.m1572m(threadNameAwareLogger, messageGetter);
        }

        /* JADX INFO: renamed from: w */
        public static void m1631w(ThreadNameAwareLogger threadNameAwareLogger, String message) {
            Intrinsics.m19859f(message, "message");
            Logger2.a.m1573n(threadNameAwareLogger, message);
        }
    }

    /* JADX INFO: renamed from: g */
    void mo1514g(String message, String callerThreadName);

    /* JADX INFO: renamed from: h */
    void mo1515h(String message, String callerThreadName);

    /* JADX INFO: renamed from: j */
    void mo1516j(String message, String callerThreadName);

    /* JADX INFO: renamed from: m */
    void mo1517m(String message, String callerThreadName);

    /* JADX INFO: renamed from: o */
    void mo1518o(String message, String callerThreadName);
}
