package p425o;

import android.app.AlarmManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.PowerManager;
import androidx.core.content.ContextCompat;
import ch.qos.logback.core.CoreConstants;
import java.util.List;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p385k3.AndroidVersion;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: o.c, reason: use source file name */
/* JADX INFO: compiled from: AndroidPermissionManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \t2\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000b¨\u0006\f"}, m34209d2 = {"Lo/c;", "Lo/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "", "a", "()Z", "b", "c", "Landroid/content/Context;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AndroidPermissionManagerImpl implements AndroidPermissionManager {

    /* JADX INFO: renamed from: c */
    public static final AsyncLoggerDecorator f37647c = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(AndroidPermissionManager.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    public AndroidPermissionManagerImpl(Context context) {
        Intrinsics3.m34267g(context, "context");
        this.context = context;
    }

    @Override // p425o.AndroidPermissionManager
    /* JADX INFO: renamed from: a */
    public boolean mo35461a() {
        if (!AndroidVersion.f36465a.m33751h()) {
            return true;
        }
        AlarmManager alarmManager = (AlarmManager) ContextCompat.getSystemService(this.context, AlarmManager.class);
        if (alarmManager != null) {
            return alarmManager.canScheduleExactAlarms();
        }
        f37647c.warn("Cannot get AlarmManager");
        return false;
    }

    @Override // p425o.AndroidPermissionManager
    /* JADX INFO: renamed from: b */
    public boolean mo35462b() {
        PowerManager powerManager = (PowerManager) ContextCompat.getSystemService(this.context, PowerManager.class);
        if (powerManager == null) {
            return false;
        }
        return !m35464c() || powerManager.isIgnoringBatteryOptimizations(this.context.getPackageName());
    }

    /* JADX INFO: renamed from: c */
    public final boolean m35464c() {
        Intent intent = new Intent("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS");
        PackageManager packageManager = this.context.getPackageManager();
        List<ResolveInfo> listQueryIntentActivities = packageManager != null ? packageManager.queryIntentActivities(intent, 0) : null;
        return !(listQueryIntentActivities == null || listQueryIntentActivities.isEmpty());
    }
}
