package p161Q0;

import android.app.AppOpsManager;
import android.app.usage.UsageEvents;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.os.Process;
import androidx.core.content.ContextCompat;
import androidx.work.WorkRequest;
import ch.qos.logback.core.CoreConstants;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p139N8.StringsJVM;
import p385k3.AndroidVersion;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: Q0.c, reason: use source file name */
/* JADX INFO: compiled from: ProcessManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u00072\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m34209d2 = {"LQ0/c;", "LQ0/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "", "b", "()Z", "", "packageName", "a", "(Ljava/lang/String;)Z", "Landroid/content/Context;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ProcessManagerImpl implements ProcessManager {

    /* JADX INFO: renamed from: c */
    public static final Logger2 f8563c = LoggerFactory.f756a.m1215b(Reflection.m34216b(ProcessManager.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    public ProcessManagerImpl(Context context) {
        Intrinsics3.m34267g(context, "context");
        this.context = context;
    }

    @Override // p161Q0.ProcessManager
    /* JADX INFO: renamed from: a */
    public boolean mo10117a(String packageName) {
        Intrinsics3.m34267g(packageName, "packageName");
        UsageStatsManager usageStatsManager = (UsageStatsManager) ContextCompat.getSystemService(this.context, UsageStatsManager.class);
        if (usageStatsManager == null) {
            f8563c.debug("Failed to get UsageStatsManager");
            return true;
        }
        if (usageStatsManager.isAppInactive(packageName)) {
            return false;
        }
        int i10 = 0;
        while (i10 < 100) {
            long jCurrentTimeMillis = System.currentTimeMillis() - (((long) i10) * WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
            i10++;
            UsageEvents usageEventsQueryEvents = usageStatsManager.queryEvents(System.currentTimeMillis() - (((long) i10) * WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS), jCurrentTimeMillis);
            boolean z9 = false;
            while (usageEventsQueryEvents.hasNextEvent()) {
                UsageEvents.Event event = new UsageEvents.Event();
                if (usageEventsQueryEvents.getNextEvent(event) && event.getEventType() == 1) {
                    if (StringsJVM.m8996x(packageName, event.getPackageName(), true)) {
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

    @Override // p161Q0.ProcessManager
    /* JADX INFO: renamed from: b */
    public boolean mo10118b() {
        AppOpsManager appOpsManager = (AppOpsManager) ContextCompat.getSystemService(this.context, AppOpsManager.class);
        if (appOpsManager == null) {
            return false;
        }
        int iUnsafeCheckOpNoThrow = AndroidVersion.f36465a.m33748e() ? appOpsManager.unsafeCheckOpNoThrow("android:get_usage_stats", Process.myUid(), this.context.getPackageName()) : appOpsManager.checkOpNoThrow("android:get_usage_stats", Process.myUid(), this.context.getPackageName());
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
