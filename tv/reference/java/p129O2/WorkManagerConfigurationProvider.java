package p129O2;

import androidx.core.util.Consumer;
import androidx.work.Configuration;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: O2.d, reason: use source file name */
/* JADX INFO: compiled from: WorkManagerConfigurationProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m19802d2 = {"LO2/d;", "Landroidx/work/Configuration$Provider;", "a", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface WorkManagerConfigurationProvider extends Configuration.Provider {

    /* JADX INFO: renamed from: O2.d$a */
    /* JADX INFO: compiled from: WorkManagerConfigurationProvider.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m19802d2 = {"LO2/d$a;", "", "<init>", "()V", "LF2/a;", "b", "LF2/a;", "LOG", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ a f3941a = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final AsyncLoggerDecorator LOG = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(WorkManagerConfigurationProvider.class)));
    }

    /* JADX INFO: renamed from: O2.d$b */
    /* JADX INFO: compiled from: WorkManagerConfigurationProvider.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class b {
        /* JADX INFO: renamed from: c */
        public static void m4725c(Throwable it) {
            Intrinsics.m19859f(it, "it");
            a.LOG.error("Exception caused when trying to initialize WorkManager", it);
        }

        /* JADX INFO: renamed from: d */
        public static void m4726d(Throwable it) {
            Intrinsics.m19859f(it, "it");
            a.LOG.error("Exception caused when trying to schedule WorkRequests", it);
        }

        /* JADX INFO: renamed from: e */
        public static Configuration m4727e(WorkManagerConfigurationProvider workManagerConfigurationProvider) {
            return new Configuration.Builder().setInitializationExceptionHandler(new Consumer() { // from class: O2.e
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    WorkManagerConfigurationProvider.b.m4725c((Throwable) obj);
                }
            }).setSchedulingExceptionHandler(new Consumer() { // from class: O2.f
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    WorkManagerConfigurationProvider.b.m4726d((Throwable) obj);
                }
            }).build();
        }
    }
}
