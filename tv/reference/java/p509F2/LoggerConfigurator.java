package p509F2;

import java.util.Iterator;
import java.util.List;
import p376m6.Unit;
import p433s3.InterfaceC7058a;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: F2.o, reason: use source file name */
/* JADX INFO: compiled from: LoggerConfigurator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0010¨\u0006\u0011"}, m19802d2 = {"LF2/o;", "", "Ls3/a;", "storage", "LF2/f;", "loggerFactory", "<init>", "(Ls3/a;LF2/f;)V", "Lm6/E;", "a", "()V", "LF2/i;", "logLevel", "b", "(LF2/i;)V", "Ls3/a;", "LF2/f;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class LoggerConfigurator {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC7058a storage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final InternalLoggerFactory loggerFactory;

    /* JADX INFO: renamed from: F2.o$a */
    /* JADX INFO: compiled from: LoggerConfigurator.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LF2/r;", "manager", "Lm6/E;", "a", "(LF2/r;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<LoggerManager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<InternalLogger> f1318e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(List<? extends InternalLogger> list) {
            super(1);
            this.f1318e = list;
        }

        /* JADX INFO: renamed from: a */
        public final void m1576a(LoggerManager manager) {
            Intrinsics.m19859f(manager, "manager");
            Iterator<T> it = this.f1318e.iterator();
            while (it.hasNext()) {
                manager.m1583a((InternalLogger) it.next());
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LoggerManager loggerManager) {
            m1576a(loggerManager);
            return Unit.f18551a;
        }
    }

    public LoggerConfigurator(InterfaceC7058a storage, InternalLoggerFactory loggerFactory) {
        Intrinsics.m19859f(storage, "storage");
        Intrinsics.m19859f(loggerFactory, "loggerFactory");
        this.storage = storage;
        this.loggerFactory = loggerFactory;
    }

    /* JADX INFO: renamed from: a */
    public final void m1574a() {
        LoggerManager.f1321a.m1593k(new a(this.loggerFactory.mo1527a(this.storage)));
    }

    /* JADX INFO: renamed from: b */
    public void mo1575b(LogLevel2 logLevel) {
        Intrinsics.m19859f(logLevel, "logLevel");
        LoggerManager.f1321a.m1595m(logLevel);
    }
}
