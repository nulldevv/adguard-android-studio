package kotlin;

import java.util.Iterator;
import java.util.List;
import p323e7.Unit;
import p441p4.InterfaceC9929a;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: C3.o, reason: use source file name */
/* JADX INFO: compiled from: LoggerConfigurator.kt */
/* JADX INFO: loaded from: classes2.dex */
@p568kotlin.Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"LC3/o;", "", "Lp4/a;", "storage", "LC3/f;", "loggerFactory", "<init>", "(Lp4/a;LC3/f;)V", "Le7/E;", "a", "()V", "LC3/i;", "logLevel", "b", "(LC3/i;)V", "Lp4/a;", "LC3/f;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class LoggerConfigurator {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC9929a storage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final InternalLoggerFactory loggerFactory;

    /* JADX INFO: renamed from: C3.o$a */
    /* JADX INFO: compiled from: LoggerConfigurator.kt */
    @p568kotlin.Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC3/r;", "manager", "Le7/E;", "a", "(LC3/r;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<LoggerManager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<InternalLogger> f755e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(List<? extends InternalLogger> list) {
            super(1);
            this.f755e = list;
        }

        /* JADX INFO: renamed from: a */
        public final void m1209a(LoggerManager manager) {
            Intrinsics3.m34267g(manager, "manager");
            Iterator<T> it = this.f755e.iterator();
            while (it.hasNext()) {
                manager.m1216a((InternalLogger) it.next());
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LoggerManager loggerManager) {
            m1209a(loggerManager);
            return Unit.f31232a;
        }
    }

    public LoggerConfigurator(InterfaceC9929a storage, InternalLoggerFactory loggerFactory) {
        Intrinsics3.m34267g(storage, "storage");
        Intrinsics3.m34267g(loggerFactory, "loggerFactory");
        this.storage = storage;
        this.loggerFactory = loggerFactory;
    }

    /* JADX INFO: renamed from: a */
    public final void m1207a() {
        LoggerManager.f758a.m1226k(new a(this.loggerFactory.mo1159a(this.storage)));
    }

    /* JADX INFO: renamed from: b */
    public void mo1208b(LogLevel2 logLevel) {
        Intrinsics3.m34267g(logLevel, "logLevel");
        LoggerManager.f758a.m1228m(logLevel);
    }
}
