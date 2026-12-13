package p369m;

import android.app.AlarmManager;
import android.content.Context;
import androidx.core.content.ContextCompat;
import ch.qos.logback.core.CoreConstants;
import p382n2.AndroidVersion;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: m.c, reason: use source file name */
/* JADX INFO: compiled from: AndroidPermissionManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \n2\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\u000b"}, m19802d2 = {"Lm/c;", "Lm/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "", "a", "()Z", "Landroid/content/Context;", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class AndroidPermissionManagerImpl implements AndroidPermissionManager {

    /* JADX INFO: renamed from: c */
    public static final AsyncLoggerDecorator f18055c = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(AndroidPermissionManager.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    public AndroidPermissionManagerImpl(Context context) {
        Intrinsics.m19859f(context, "context");
        this.context = context;
    }

    @Override // p369m.AndroidPermissionManager
    /* JADX INFO: renamed from: a */
    public boolean mo21161a() {
        if (!AndroidVersion.f18740a.m21835h()) {
            return true;
        }
        AlarmManager alarmManager = (AlarmManager) ContextCompat.getSystemService(this.context, AlarmManager.class);
        if (alarmManager != null) {
            return alarmManager.canScheduleExactAlarms();
        }
        f18055c.warn("Cannot get AlarmManager");
        return false;
    }
}
