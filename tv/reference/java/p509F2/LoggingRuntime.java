package p509F2;

import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: F2.s, reason: use source file name */
/* JADX INFO: compiled from: LoggingRuntime.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\t\u001a\u00020\u00062&\u0010\b\u001a\"\u0012\u001e\u0012\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ1\u0010\u000b\u001a$\u0012\u001e\u0012\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u0007\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\rR8\u0010\u0011\u001a$\u0012\u001e\u0012\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u0007\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m19802d2 = {"LF2/s;", "", "<init>", "()V", "Lkotlin/Function0;", "Lkotlin/Function1;", "Lm6/E;", "Lcom/adguard/mobile/multikit/common/logger/LogDispatch;", "source", "b", "(LB6/a;)V", "a", "()LB6/a;", "Ljava/lang/Object;", "installLock", "c", "LB6/a;", "installed", "logging_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class LoggingRuntime {

    /* JADX INFO: renamed from: a */
    public static final LoggingRuntime f1333a = new LoggingRuntime();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Object installLock = new Object();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static volatile InterfaceC0107a<? extends Function1<? super InterfaceC0107a<Unit>, Unit>> installed;

    /* JADX INFO: renamed from: a */
    public final InterfaceC0107a<Function1<InterfaceC0107a<Unit>, Unit>> m1604a() {
        return installed;
    }

    /* JADX INFO: renamed from: b */
    public final void m1605b(InterfaceC0107a<? extends Function1<? super InterfaceC0107a<Unit>, Unit>> source) {
        Intrinsics.m19859f(source, "source");
        synchronized (installLock) {
            InterfaceC0107a<? extends Function1<? super InterfaceC0107a<Unit>, Unit>> interfaceC0107a = installed;
            if (interfaceC0107a == null) {
                installed = source;
            } else {
                if (interfaceC0107a != source) {
                    throw new IllegalStateException("A logging dispatcher source is already installed; the kit installs one source per process".toString());
                }
                Unit unit = Unit.f18551a;
            }
        }
    }
}
