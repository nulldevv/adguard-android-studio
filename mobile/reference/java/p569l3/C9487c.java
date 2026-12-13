package p569l3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Iterator;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p129M8.C1287n;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: l3.c */
/* JADX INFO: compiled from: KitFailureRoute.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\"\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m34209d2 = {"", "failure", "Le7/E;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/Throwable;)V", "Ljava/lang/ThreadGroup;", "", "c", "(Ljava/lang/ThreadGroup;)Z", "LC3/n;", "a", "LC3/n;", "LOG", "Ljava/lang/Thread$UncaughtExceptionHandler;", "b", "Ljava/lang/Thread$UncaughtExceptionHandler;", "kitThreadPoolExceptionHandler", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class C9487c {

    /* JADX INFO: renamed from: a */
    public static final Logger2 f36955a = LoggerFactory.f756a.m1214a("ThreadFactory");

    /* JADX INFO: renamed from: b */
    public static final Thread.UncaughtExceptionHandler f36956b = new Thread.UncaughtExceptionHandler() { // from class: l3.b
        @Override // java.lang.Thread.UncaughtExceptionHandler
        public final void uncaughtException(Thread thread, Throwable th) {
            C9487c.m34352b(thread, th);
        }
    };

    /* JADX INFO: renamed from: l3.c$a */
    /* JADX INFO: compiled from: KitFailureRoute.android.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Ljava/lang/ThreadGroup;", "it", "a", "(Ljava/lang/ThreadGroup;)Ljava/lang/ThreadGroup;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<ThreadGroup, ThreadGroup> {

        /* JADX INFO: renamed from: e */
        public static final a f36957e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ThreadGroup invoke(ThreadGroup it) {
            Intrinsics3.m34267g(it, "it");
            return it.getParent();
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m34352b(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler != null) {
            defaultUncaughtExceptionHandler.uncaughtException(thread, th);
            return;
        }
        f36955a.error("Uncaught exception in an executor thread  " + thread.getName() + "\n", th);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m34353c(ThreadGroup threadGroup) {
        if (Thread.getDefaultUncaughtExceptionHandler() == null) {
            Iterator it = C1287n.m8213h(threadGroup, a.f36957e).iterator();
            while (it.hasNext()) {
                if (!Intrinsics3.m34262b(((ThreadGroup) it.next()).getClass(), ThreadGroup.class)) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static final void m34354d(Throwable failure) {
        Intrinsics3.m34267g(failure, "failure");
        Thread threadCurrentThread = Thread.currentThread();
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = threadCurrentThread.getUncaughtExceptionHandler();
        if ((uncaughtExceptionHandler instanceof ThreadGroup) && m34353c((ThreadGroup) uncaughtExceptionHandler)) {
            uncaughtExceptionHandler = f36956b;
        }
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(threadCurrentThread, failure);
        }
    }
}
