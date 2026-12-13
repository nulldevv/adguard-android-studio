package kotlin;

import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: C3.s, reason: use source file name */
/* JADX INFO: compiled from: LoggingRuntime.kt */
/* JADX INFO: loaded from: classes2.dex */
@p568kotlin.Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\t\u001a\u00020\u00062&\u0010\b\u001a\"\u0012\u001e\u0012\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ1\u0010\u000b\u001a$\u0012\u001e\u0012\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u0007\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\rR8\u0010\u0011\u001a$\u0012\u001e\u0012\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u0007\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m34209d2 = {"LC3/s;", "", "<init>", "()V", "Lkotlin/Function0;", "Lkotlin/Function1;", "Le7/E;", "Lcom/adguard/mobile/multikit/common/logger/LogDispatch;", "source", "b", "(Lt7/a;)V", "a", "()Lt7/a;", "Ljava/lang/Object;", "installLock", "c", "Lt7/a;", "installed", "logging_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LoggingRuntime {

    /* JADX INFO: renamed from: a */
    public static final LoggingRuntime f770a = new LoggingRuntime();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Object installLock = new Object();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static volatile InterfaceC10177a<? extends Function1<? super InterfaceC10177a<Unit>, Unit>> installed;

    /* JADX INFO: renamed from: a */
    public final InterfaceC10177a<Function1<InterfaceC10177a<Unit>, Unit>> m1237a() {
        return installed;
    }

    /* JADX INFO: renamed from: b */
    public final void m1238b(InterfaceC10177a<? extends Function1<? super InterfaceC10177a<Unit>, Unit>> source) {
        Intrinsics3.m34267g(source, "source");
        synchronized (installLock) {
            InterfaceC10177a<? extends Function1<? super InterfaceC10177a<Unit>, Unit>> interfaceC10177a = installed;
            if (interfaceC10177a == null) {
                installed = source;
            } else {
                if (interfaceC10177a != source) {
                    throw new IllegalStateException("A logging dispatcher source is already installed; the kit installs one source per process".toString());
                }
                Unit unit = Unit.f31232a;
            }
        }
    }
}
