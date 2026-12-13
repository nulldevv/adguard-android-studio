package p146Q1;

import android.content.Context;
import android.content.Intent;
import ch.qos.logback.core.CoreConstants;
import com.adguard.android.p269ui.activity.p270tv.TvMainActivity;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Q1.k, reason: use source file name */
/* JADX INFO: compiled from: TvNotificationIntentFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m19802d2 = {"LQ1/k;", "LQ1/h;", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Intent;", "a", "(Landroid/content/Context;)Landroid/content/Intent;", "LQ1/i;", "route", "b", "(Landroid/content/Context;LQ1/i;)Landroid/content/Intent;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvNotificationIntentFactory implements NotificationIntentFactory {
    @Override // p146Q1.NotificationIntentFactory
    /* JADX INFO: renamed from: a */
    public Intent mo5368a(Context context) {
        Intrinsics.m19859f(context, "context");
        return new Intent(context, (Class<?>) TvMainActivity.class);
    }

    @Override // p146Q1.NotificationIntentFactory
    /* JADX INFO: renamed from: b */
    public Intent mo5369b(Context context, NotificationRoute route) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(route, "route");
        return null;
    }
}
