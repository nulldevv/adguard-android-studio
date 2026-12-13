package p141O0;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import ch.qos.logback.core.CoreConstants;
import com.adguard.android.p298ui.activity.PrivateBrowserActivity;
import com.adguard.android.receiver.PrivateBrowserWidgetProvider;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p315e.C7990f;
import p315e.C7991g;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: O0.c, reason: use source file name */
/* JADX INFO: compiled from: PrivateBrowserWidgetManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \n2\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\u000b"}, m34209d2 = {"LO0/c;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "Le7/E;", "a", "()V", "Landroid/content/Context;", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PrivateBrowserWidgetManager {

    /* JADX INFO: renamed from: c */
    public static final Logger2 f7657c = LoggerFactory.f756a.m1215b(Reflection.m34216b(PrivateBrowserWidgetManager.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    public PrivateBrowserWidgetManager(Context context) {
        Intrinsics3.m34267g(context, "context");
        this.context = context;
        m9114a();
        f7657c.info("Private Browser Widget Manager is initialized");
    }

    /* JADX INFO: renamed from: a */
    public final void m9114a() {
        f7657c.info("Request 'update private browser widget' received");
        Intent flags = new Intent(this.context, (Class<?>) PrivateBrowserActivity.class).setFlags(524288);
        Intrinsics3.m34266f(flags, "setFlags(...)");
        ComponentName componentName = new ComponentName(this.context, (Class<?>) PrivateBrowserWidgetProvider.class);
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(this.context);
        int[] appWidgetIds = appWidgetManager.getAppWidgetIds(componentName);
        Intrinsics3.m34266f(appWidgetIds, "getAppWidgetIds(...)");
        for (int i10 : appWidgetIds) {
            PendingIntent activity = PendingIntent.getActivity(this.context, 0, flags, 201326592);
            Intrinsics3.m34266f(activity, "getActivity(...)");
            RemoteViews remoteViews = new RemoteViews(this.context.getPackageName(), C7991g.f28161D5);
            remoteViews.setOnClickPendingIntent(C7990f.f27797V5, activity);
            appWidgetManager.updateAppWidget(i10, remoteViews);
        }
    }
}
