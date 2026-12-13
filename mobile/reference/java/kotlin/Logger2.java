package kotlin;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.concurrent.CancellationException;
import p488t7.InterfaceC10177a;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: C3.n, reason: use source file name */
/* JADX INFO: compiled from: Logger.kt */
/* JADX INFO: loaded from: classes2.dex */
@p568kotlin.Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0017¢\u0006\u0004\b\u0005\u0010\tJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0006J\u001d\u0010\r\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0012\u0010\u0006J!\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0017¢\u0006\u0004\b\u0012\u0010\tJ\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0006J!\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\tJ\u001d\u0010\u0015\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u000eJ\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\b\u0010\u0006J!\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0017¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0006J!\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\tJ\u001d\u0010\u0018\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u000eJ\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0019\u0010\u0006J!\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0017¢\u0006\u0004\b\u0019\u0010\tJ\u001d\u0010\u001a\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u000eJ\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u001b\u0010\u0006R\u0014\u0010\u001e\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, m34209d2 = {"LC3/n;", "", "", "message", "Le7/E;", "info", "(Ljava/lang/String;)V", "", "error", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "j", "Lkotlin/Function0;", "messageGetter", "o", "(Lt7/a;)V", "throwable", "g", "(Ljava/lang/Throwable;Lt7/a;)V", "warn", "n", "m", "k", "a", "b", "e", "debug", DateTokenConverter.CONVERTER_KEY, "trace", "f", "()Ljava/lang/String;", "label", "", "c", "()Z", "isDebugEnabled", "logging_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface Logger2 {

    /* JADX INFO: renamed from: C3.n$a */
    /* JADX INFO: compiled from: Logger.kt */
    @p568kotlin.Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static void m1192a(Logger2 logger2, String message, Throwable th) {
            Intrinsics3.m34267g(message, "message");
            logger2.debug(LoggerExtenstions.m1213d(logger2, message, th));
        }

        /* JADX INFO: renamed from: b */
        public static void m1193b(Logger2 logger2, InterfaceC10177a<String> messageGetter) {
            String strInvoke;
            Intrinsics3.m34267g(messageGetter, "messageGetter");
            if (logger2.mo1122c()) {
                try {
                    strInvoke = messageGetter.invoke();
                } catch (CancellationException e10) {
                    throw e10;
                } catch (Exception e11) {
                    LoggerExtenstions.m1212c(logger2, e11);
                    strInvoke = null;
                }
                if (strInvoke != null) {
                    logger2.debug(strInvoke);
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public static void m1194c(Logger2 logger2, String message, Throwable th) {
            Intrinsics3.m34267g(message, "message");
            logger2.error(LoggerExtenstions.m1213d(logger2, message, th));
        }

        /* JADX INFO: renamed from: d */
        public static void m1195d(Logger2 logger2, String message) {
            Intrinsics3.m34267g(message, "message");
            if (logger2.mo1122c()) {
                logger2.error(message);
            }
        }

        /* JADX INFO: renamed from: e */
        public static void m1196e(Logger2 logger2, String message, Throwable th) {
            Intrinsics3.m34267g(message, "message");
            if (logger2.mo1122c()) {
                logger2.error(message, th);
            }
        }

        /* JADX INFO: renamed from: f */
        public static void m1197f(Logger2 logger2, InterfaceC10177a<String> messageGetter) {
            String strInvoke;
            Intrinsics3.m34267g(messageGetter, "messageGetter");
            if (logger2.mo1122c()) {
                try {
                    strInvoke = messageGetter.invoke();
                } catch (CancellationException e10) {
                    throw e10;
                } catch (Exception e11) {
                    LoggerExtenstions.m1212c(logger2, e11);
                    strInvoke = null;
                }
                if (strInvoke != null) {
                    logger2.error(strInvoke);
                }
            }
        }

        /* JADX INFO: renamed from: g */
        public static void m1198g(Logger2 logger2, String message, Throwable th) {
            Intrinsics3.m34267g(message, "message");
            logger2.info(LoggerExtenstions.m1213d(logger2, message, th));
        }

        /* JADX INFO: renamed from: h */
        public static void m1199h(Logger2 logger2, String message) {
            Intrinsics3.m34267g(message, "message");
            if (logger2.mo1122c()) {
                logger2.info(message);
            }
        }

        /* JADX INFO: renamed from: i */
        public static void m1200i(Logger2 logger2, Throwable th, InterfaceC10177a<String> messageGetter) {
            String strInvoke;
            Intrinsics3.m34267g(messageGetter, "messageGetter");
            if (logger2.mo1122c()) {
                try {
                    strInvoke = messageGetter.invoke();
                } catch (CancellationException e10) {
                    throw e10;
                } catch (Exception e11) {
                    LoggerExtenstions.m1212c(logger2, e11);
                    strInvoke = null;
                }
                if (strInvoke != null) {
                    logger2.info(strInvoke, th);
                }
            }
        }

        /* JADX INFO: renamed from: j */
        public static void m1201j(Logger2 logger2, InterfaceC10177a<String> messageGetter) {
            String strInvoke;
            Intrinsics3.m34267g(messageGetter, "messageGetter");
            if (logger2.mo1122c()) {
                try {
                    strInvoke = messageGetter.invoke();
                } catch (CancellationException e10) {
                    throw e10;
                } catch (Exception e11) {
                    LoggerExtenstions.m1212c(logger2, e11);
                    strInvoke = null;
                }
                if (strInvoke != null) {
                    logger2.info(strInvoke);
                }
            }
        }

        /* JADX INFO: renamed from: k */
        public static boolean m1202k(Logger2 logger2) {
            return LoggerManager.f758a.m1223h();
        }

        /* JADX INFO: renamed from: l */
        public static void m1203l(Logger2 logger2, String message, Throwable th) {
            Intrinsics3.m34267g(message, "message");
            logger2.warn(LoggerExtenstions.m1213d(logger2, message, th));
        }

        /* JADX INFO: renamed from: m */
        public static void m1204m(Logger2 logger2, String message) {
            Intrinsics3.m34267g(message, "message");
            if (logger2.mo1122c()) {
                logger2.warn(message);
            }
        }

        /* JADX INFO: renamed from: n */
        public static void m1205n(Logger2 logger2, String message, Throwable th) {
            Intrinsics3.m34267g(message, "message");
            if (logger2.mo1122c()) {
                logger2.warn(message, th);
            }
        }

        /* JADX INFO: renamed from: o */
        public static void m1206o(Logger2 logger2, InterfaceC10177a<String> messageGetter) {
            String strInvoke;
            Intrinsics3.m34267g(messageGetter, "messageGetter");
            if (logger2.mo1122c()) {
                try {
                    strInvoke = messageGetter.invoke();
                } catch (CancellationException e10) {
                    throw e10;
                } catch (Exception e11) {
                    LoggerExtenstions.m1212c(logger2, e11);
                    strInvoke = null;
                }
                if (strInvoke != null) {
                    logger2.warn(strInvoke);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    void mo1120a(String message);

    /* JADX INFO: renamed from: b */
    void mo1121b(String message, Throwable throwable);

    /* JADX INFO: renamed from: c */
    boolean mo1122c();

    /* JADX INFO: renamed from: d */
    void mo1123d(InterfaceC10177a<String> messageGetter);

    void debug(String message);

    void debug(String message, Throwable error);

    /* JADX INFO: renamed from: e */
    void mo1124e(InterfaceC10177a<String> messageGetter);

    void error(String message);

    void error(String message, Throwable error);

    /* JADX INFO: renamed from: f */
    String mo1125f();

    /* JADX INFO: renamed from: g */
    void mo1126g(Throwable throwable, InterfaceC10177a<String> messageGetter);

    void info(String message);

    void info(String message, Throwable error);

    /* JADX INFO: renamed from: j */
    void mo1127j(String message);

    /* JADX INFO: renamed from: k */
    void mo1128k(InterfaceC10177a<String> messageGetter);

    /* JADX INFO: renamed from: m */
    void mo1129m(String message, Throwable throwable);

    /* JADX INFO: renamed from: n */
    void mo1130n(String message);

    /* JADX INFO: renamed from: o */
    void mo1131o(InterfaceC10177a<String> messageGetter);

    void trace(String message);

    void warn(String message);

    void warn(String message, Throwable error);
}
