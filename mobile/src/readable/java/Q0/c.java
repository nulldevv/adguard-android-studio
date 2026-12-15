package Q0;

import C3.n;
import C3.q;
import N8.o;
import android.app.AppOpsManager;
import android.app.usage.UsageEvents;
import android.app.usage.UsageStatsManager;
import android.app.usage.UsageEvents.Event;
import android.content.Context;
import android.os.Process;
import androidx.core.content.ContextCompat;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.p;

/** ProcessManagerImpl.kt */
@kotlin.Metadata(
    d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u00072\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u000b\u0010\r\u00a8\u0006\u000e"},
    d2 = {"LQ0/c;", "LQ0/a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "b", "()Z", "", "packageName", "a", "(Ljava/lang/String;)Z", "Landroid/content/Context;", "base_mobileRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class c implements a {
    public static final Q0.c$a b = new Q0.c$a(null);
    public static final n c = q.a.b(H.b(a.class));
    public final Context a;

    public c(Context context) {
        p.g(context, "context");
        this.a = context;
    }

    public boolean a(String packageName) {
        p.g(packageName, "packageName");
        UsageStatsManager usageStatsManager = (UsageStatsManager)ContextCompat.getSystemService(this.a, UsageStatsManager.class);
        if (usageStatsManager == null) {
            c.debug("Failed to get UsageStatsManager");
            return true;
        } else if (usageStatsManager.isAppInactive(packageName)) {
            return false;
        } else {
            int number = 0;

            while (number < 100) {
                long number2 = System.currentTimeMillis();
                long number3 = number;
                long number4 = System.currentTimeMillis();
                number++;
                UsageEvents usageEvents = usageStatsManager.queryEvents(number4 - number * 30000L, number2 - number3 * 30000L);
                boolean flag = false;

                while (usageEvents.hasNextEvent()) {
                    Event event = new Event();
                    if (usageEvents.getNextEvent(event) && event.getEventType() == 1) {
                        if (o.x(packageName, event.getPackageName(), true)) {
                            return true;
                        }

                        flag = true;
                    }
                }

                if (flag) {
                    break;
                }
            }

            return false;
        }
    }

    public boolean b() {
        AppOpsManager appOpsManager = (AppOpsManager)ContextCompat.getSystemService(this.a, AppOpsManager.class);
        boolean flag = false;
        if (appOpsManager == null) {
            return false;
        } else {
            int number;
            if (k3.a.a.e()) {
                number = Q0.b.a(appOpsManager, "android:get_usage_stats", Process.myUid(), this.a.getPackageName());
            } else {
                number = appOpsManager.checkOpNoThrow("android:get_usage_stats", Process.myUid(), this.a.getPackageName());
            }

            if (number == 3 ? this.a.checkCallingOrSelfPermission("android.permission.PACKAGE_USAGE_STATS") == 0 : number == 0) {
                flag = true;
            }

            return flag;
        }
    }
}
