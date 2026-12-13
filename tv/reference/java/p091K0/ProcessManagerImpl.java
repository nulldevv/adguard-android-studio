package p091K0;

import android.app.AppOpsManager;
import android.app.usage.UsageEvents;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.os.Process;
import androidx.core.content.ContextCompat;
import androidx.work.WorkRequest;
import ch.qos.logback.core.CoreConstants;
import p197V7.StringsJVM;
import p382n2.AndroidVersion;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: K0.c, reason: use source file name */
/* JADX INFO: compiled from: ProcessManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u00072\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m19802d2 = {"LK0/c;", "LK0/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "", "b", "()Z", "", "packageName", "a", "(Ljava/lang/String;)Z", "Landroid/content/Context;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ProcessManagerImpl implements ProcessManager {

    /* JADX INFO: renamed from: c */
    public static final Logger2 f2526c = LoggerFactory.f1319a.m1582b(Reflection.m19809b(ProcessManager.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    public ProcessManagerImpl(Context context) {
        Intrinsics.m19859f(context, "context");
        this.context = context;
    }

    @Override // p091K0.ProcessManager
    /* JADX INFO: renamed from: a */
    public boolean mo3217a(String packageName) {
        Intrinsics.m19859f(packageName, "packageName");
        UsageStatsManager usageStatsManager = (UsageStatsManager) ContextCompat.getSystemService(this.context, UsageStatsManager.class);
        if (usageStatsManager == null) {
            f2526c.debug("Failed to get UsageStatsManager");
            return true;
        }
        if (usageStatsManager.isAppInactive(packageName)) {
            return false;
        }
        int i9 = 0;
        while (i9 < 100) {
            long jCurrentTimeMillis = System.currentTimeMillis() - (((long) i9) * WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
            i9++;
            UsageEvents usageEventsQueryEvents = usageStatsManager.queryEvents(System.currentTimeMillis() - (((long) i9) * WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS), jCurrentTimeMillis);
            boolean z9 = false;
            while (usageEventsQueryEvents.hasNextEvent()) {
                UsageEvents.Event event = new UsageEvents.Event();
                if (usageEventsQueryEvents.getNextEvent(event) && event.getEventType() == 1) {
                    if (StringsJVM.m7142x(packageName, event.getPackageName(), true)) {
                        return true;
                    }
                    z9 = true;
                }
            }
            if (z9) {
                break;
            }
        }
        return false;
    }

    @Override // p091K0.ProcessManager
    /* JADX INFO: renamed from: b */
    public boolean mo3218b() {
        AppOpsManager appOpsManager = (AppOpsManager) ContextCompat.getSystemService(this.context, AppOpsManager.class);
        if (appOpsManager == null) {
            return false;
        }
        int iUnsafeCheckOpNoThrow = AndroidVersion.f18740a.m21832e() ? appOpsManager.unsafeCheckOpNoThrow("android:get_usage_stats", Process.myUid(), this.context.getPackageName()) : appOpsManager.checkOpNoThrow("android:get_usage_stats", Process.myUid(), this.context.getPackageName());
        if (iUnsafeCheckOpNoThrow == 3) {
            if (this.context.checkCallingOrSelfPermission("android.permission.PACKAGE_USAGE_STATS") != 0) {
                return false;
            }
        } else if (iUnsafeCheckOpNoThrow != 0) {
            return false;
        }
        return true;
    }
}
