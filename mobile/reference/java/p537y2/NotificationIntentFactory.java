package p537y2;

import android.content.Context;
import android.content.Intent;
import ch.qos.logback.core.CoreConstants;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: y2.j, reason: use source file name */
/* JADX INFO: compiled from: NotificationIntentFactory.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Ly2/j;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Intent;", "a", "(Landroid/content/Context;)Landroid/content/Intent;", "Ly2/k;", "route", "b", "(Landroid/content/Context;Ly2/k;)Landroid/content/Intent;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface NotificationIntentFactory {
    /* JADX INFO: renamed from: a */
    Intent mo40360a(Context context);

    /* JADX INFO: renamed from: b */
    Intent mo40361b(Context context, NotificationRoute route);
}
