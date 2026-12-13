package p509F2;

import java.util.HashMap;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.reflect.KClass;

/* JADX INFO: renamed from: F2.q, reason: use source file name */
/* JADX INFO: compiled from: LoggerFactory.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR0\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\rj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0006`\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f¨\u0006\u0011"}, m19802d2 = {"LF2/q;", "", "<init>", "()V", "Lkotlin/reflect/KClass;", "clazz", "LF2/n;", "b", "(Lkotlin/reflect/KClass;)LF2/n;", "", "label", "a", "(Ljava/lang/String;)LF2/n;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "loggers", "logging_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class LoggerFactory {

    /* JADX INFO: renamed from: a */
    public static final LoggerFactory f1319a = new LoggerFactory();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final HashMap<String, Logger2> loggers = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public final Logger2 m1581a(String label) {
        Logger2 logger2;
        Intrinsics.m19859f(label, "label");
        synchronized (this) {
            try {
                HashMap<String, Logger2> map = loggers;
                Logger2 defaultLogger = map.get(label);
                if (defaultLogger == null) {
                    defaultLogger = new DefaultLogger(label);
                    map.put(label, defaultLogger);
                }
                logger2 = defaultLogger;
            } catch (Throwable th) {
                throw th;
            }
        }
        return logger2;
    }

    /* JADX INFO: renamed from: b */
    public final Logger2 m1582b(KClass<?> clazz) {
        Intrinsics.m19859f(clazz, "clazz");
        String strMo3863o = clazz.mo3863o();
        if (strMo3863o == null) {
            strMo3863o = "UNKNOWN";
        }
        return m1581a(strMo3863o);
    }
}
