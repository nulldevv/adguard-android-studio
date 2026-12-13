package p114L3;

import androidx.core.util.Consumer;
import androidx.work.Configuration;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: L3.d, reason: use source file name */
/* JADX INFO: compiled from: WorkManagerConfigurationProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m34209d2 = {"LL3/d;", "Landroidx/work/Configuration$Provider;", "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface WorkManagerConfigurationProvider extends Configuration.Provider {

    /* JADX INFO: renamed from: L3.d$a */
    /* JADX INFO: compiled from: WorkManagerConfigurationProvider.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m34209d2 = {"LL3/d$a;", "", "<init>", "()V", "LC3/a;", "b", "LC3/a;", "LOG", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ a f6659a = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final AsyncLoggerDecorator LOG = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(WorkManagerConfigurationProvider.class)));
    }

    /* JADX INFO: renamed from: L3.d$b */
    /* JADX INFO: compiled from: WorkManagerConfigurationProvider.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class b {
        /* JADX INFO: renamed from: c */
        public static void m7694c(Throwable it) {
            Intrinsics3.m34267g(it, "it");
            a.LOG.error("Exception caused when trying to initialize WorkManager", it);
        }

        /* JADX INFO: renamed from: d */
        public static void m7695d(Throwable it) {
            Intrinsics3.m34267g(it, "it");
            a.LOG.error("Exception caused when trying to schedule WorkRequests", it);
        }

        /* JADX INFO: renamed from: e */
        public static Configuration m7696e(WorkManagerConfigurationProvider workManagerConfigurationProvider) {
            return new Configuration.Builder().setInitializationExceptionHandler(new Consumer() { // from class: L3.e
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    WorkManagerConfigurationProvider.b.m7694c((Throwable) obj);
                }
            }).setSchedulingExceptionHandler(new Consumer() { // from class: L3.f
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    WorkManagerConfigurationProvider.b.m7695d((Throwable) obj);
                }
            }).build();
        }
    }
}
