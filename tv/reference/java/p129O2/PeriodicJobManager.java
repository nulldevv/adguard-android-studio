package p129O2;

import android.content.Context;
import androidx.work.WorkInfo;
import androidx.work.WorkManager;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import p129O2.JobId;
import p203W4.ListenableFuture;
import p376m6.NoWhenBranchMatchedException;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: O2.c, reason: use source file name */
/* JADX INFO: compiled from: PeriodicJobManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000 \u0015*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0001\"B%\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\f\"\u00028\u0000¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0011\u001a\u00020\u000e2\u0012\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\f\"\u00028\u0000¢\u0006\u0004\b\u0011\u0010\u0010J!\u0010\u0012\u001a\u00020\u000e2\u0012\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\f\"\u00028\u0000¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00062\u0012\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u0018H\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00028\u0000H\u0004¢\u0006\u0004\b \u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010$R\u0014\u0010'\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010&¨\u0006("}, m19802d2 = {"LO2/c;", "LO2/a;", "T", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "versionTag", "LO2/b;", "jobFactory", "<init>", "(Landroid/content/Context;Ljava/lang/String;LO2/b;)V", "", "ids", "Lm6/E;", "g", "([LO2/a;)V", "b", "c", "Ljava/util/UUID;", "uuid", DateTokenConverter.CONVERTER_KEY, "(Ljava/util/UUID;)V", "tag", "LW4/a;", "", "Landroidx/work/WorkInfo;", "future", "e", "(Ljava/lang/String;LW4/a;)V", "id", "", "f", "(LO2/a;)Z", "a", "Ljava/lang/String;", "LO2/b;", "Landroidx/work/WorkManager;", "Landroidx/work/WorkManager;", "workManager", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class PeriodicJobManager<T extends JobId> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e */
    public static final Logger2 f3936e = LoggerFactory.f1319a.m1582b(Reflection.m19809b(PeriodicJobManager.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String versionTag;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final PeriodicJobFactory<T> jobFactory;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final WorkManager workManager;

    /* JADX INFO: renamed from: O2.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PeriodicJobManager.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"LO2/c$a;", "", "<init>", "()V", "LF2/n;", "LOG", "LF2/n;", "a", "()LF2/n;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Logger2 m4721a() {
            return PeriodicJobManager.f3936e;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: O2.c$b */
    /* JADX INFO: compiled from: PeriodicJobManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f3940a;

        static {
            int[] iArr = new int[WorkInfo.State.values().length];
            try {
                iArr[WorkInfo.State.ENQUEUED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WorkInfo.State.RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WorkInfo.State.SUCCEEDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WorkInfo.State.BLOCKED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WorkInfo.State.FAILED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[WorkInfo.State.CANCELLED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f3940a = iArr;
        }
    }

    public PeriodicJobManager(Context context, String versionTag, PeriodicJobFactory<T> jobFactory) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(versionTag, "versionTag");
        Intrinsics.m19859f(jobFactory, "jobFactory");
        this.versionTag = versionTag;
        this.jobFactory = jobFactory;
        WorkManager workManager = WorkManager.getInstance(context);
        Intrinsics.m19858e(workManager, "getInstance(...)");
        this.workManager = workManager;
    }

    /* JADX INFO: renamed from: b */
    public final void m4715b(T... ids) throws ExecutionException, InterruptedException {
        Intrinsics.m19859f(ids, "ids");
        for (T t9 : ids) {
            String str = this.versionTag;
            ListenableFuture<List<WorkInfo>> workInfosByTag = this.workManager.getWorkInfosByTag(t9.getTag());
            Intrinsics.m19858e(workInfosByTag, "getWorkInfosByTag(...)");
            m4718e(str, workInfosByTag);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m4716c(T... ids) {
        Intrinsics.m19859f(ids, "ids");
        for (T t9 : ids) {
            String tag = t9.getTag();
            Logger2 logger2 = f3936e;
            logger2.info("Cancelling job by tag '" + tag + "'");
            try {
                this.workManager.cancelAllWorkByTag(tag).getResult().get();
                this.workManager.pruneWork().getResult().get();
            } catch (Throwable th) {
                logger2.error("Error while cancelling job by tag " + t9.getTag(), th);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m4717d(UUID uuid) {
        if (uuid == null) {
            return;
        }
        Logger2 logger2 = f3936e;
        try {
            this.workManager.cancelWorkById(uuid).getResult().get();
            this.workManager.pruneWork().getResult().get();
        } catch (Throwable th) {
            logger2.error("Error while cancelling job by UUID " + uuid, th);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m4718e(String tag, ListenableFuture<List<WorkInfo>> future) throws ExecutionException, InterruptedException {
        Intrinsics.m19859f(tag, "tag");
        Intrinsics.m19859f(future, "future");
        List<WorkInfo> list = future.get();
        Intrinsics.m19858e(list, "get(...)");
        ArrayList<UUID> arrayList = new ArrayList();
        for (WorkInfo workInfo : list) {
            UUID id = workInfo.getTags().contains(tag) ? null : workInfo.getId();
            if (id != null) {
                arrayList.add(id);
            }
        }
        for (UUID uuid : arrayList) {
            Logger2 logger2 = f3936e;
            logger2.info("Deleting old job " + uuid + " since it does not have tag " + tag);
            try {
                this.workManager.cancelWorkById(uuid);
                this.workManager.pruneWork();
            } catch (Throwable th) {
                logger2.error("Error while deleting jobs without tag " + tag, th);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m4719f(T id) {
        Intrinsics.m19859f(id, "id");
        Logger2 logger2 = f3936e;
        try {
            List<WorkInfo> list = this.workManager.getWorkInfosByTag(id.getTag()).get();
            Intrinsics.m19858e(list, "get(...)");
            ArrayList arrayList = new ArrayList();
            for (WorkInfo workInfo : list) {
                switch (b.f3940a[workInfo.getState().ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                        break;
                    case 5:
                    case 6:
                        workInfo = null;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                if (workInfo != null) {
                    arrayList.add(workInfo);
                }
            }
            return !arrayList.isEmpty();
        } catch (Throwable th) {
            logger2.error("Error while checking if job is pending", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m4720g(T... ids) {
        Intrinsics.m19859f(ids, "ids");
        for (T t9 : ids) {
            PeriodicJob periodicJobMo715a = this.jobFactory.mo715a(t9);
            if (periodicJobMo715a == null) {
                f3936e.error("Job with id " + t9 + " does not exist");
            } else if (!m4719f(t9) && periodicJobMo715a.m11806a()) {
                periodicJobMo715a.m11810e();
                Logger2 logger2 = f3936e;
                logger2.info("Scheduling job for id " + t9.getTag());
                try {
                    this.workManager.enqueue(periodicJobMo715a.m11807b().addTag(this.versionTag).build());
                } catch (Throwable th) {
                    logger2.error("Error while enqueuing job for id " + t9.getTag(), th);
                }
            }
        }
    }
}
