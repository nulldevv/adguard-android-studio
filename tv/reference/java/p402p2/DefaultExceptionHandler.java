package p402p2;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p007A6.JvmPlatformAnnotations;
import p376m6.Unit;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: p2.k, reason: use source file name */
/* JADX INFO: compiled from: DefaultExceptionHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\t\u001a\u00020\u00072\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R(\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"Lp2/k;", "Ljava/lang/Thread$UncaughtExceptionHandler;", "<init>", "()V", "Lkotlin/Function2;", "Ljava/lang/Thread;", "", "Lm6/E;", "handler", "a", "(Lkotlin/jvm/functions/Function2;)V", "thread", "ex", "uncaughtException", "(Ljava/lang/Thread;Ljava/lang/Throwable;)V", "LF2/n;", IntegerTokenConverter.CONVERTER_KEY, "LF2/n;", "LOG", "j", "Lkotlin/jvm/functions/Function2;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DefaultExceptionHandler implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: e */
    public static final DefaultExceptionHandler f19378e = new DefaultExceptionHandler();

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Logger2 LOG = LoggerFactory.f1319a.m1582b(Reflection.m19809b(DefaultExceptionHandler.class));

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static Function2<? super Thread, ? super Throwable, Unit> handler;

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: a */
    public static final void m23047a(Function2<? super Thread, ? super Throwable, Unit> handler2) {
        Intrinsics.m19859f(handler2, "handler");
        LOG.info("Initializing exception handler");
        handler = handler2;
        Thread.setDefaultUncaughtExceptionHandler(f19378e);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable ex) {
        Intrinsics.m19859f(thread, "thread");
        Intrinsics.m19859f(ex, "ex");
        LOG.error("Thread: " + thread + "; Uncaught exception", ex);
        Function2<? super Thread, ? super Throwable, Unit> function2 = handler;
        if (function2 == null) {
            Intrinsics.m19876w("handler");
            function2 = null;
        }
        function2.mo26418invoke(thread, ex);
    }
}
