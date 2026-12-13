package p146Q1;

import android.content.Context;
import android.content.Intent;
import ch.qos.logback.core.CoreConstants;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: Q1.h, reason: use source file name */
/* JADX INFO: compiled from: NotificationIntentFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"LQ1/h;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Intent;", "a", "(Landroid/content/Context;)Landroid/content/Intent;", "LQ1/i;", "route", "b", "(Landroid/content/Context;LQ1/i;)Landroid/content/Intent;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface NotificationIntentFactory {
    /* JADX INFO: renamed from: a */
    Intent mo5368a(Context context);

    /* JADX INFO: renamed from: b */
    Intent mo5369b(Context context, NotificationRoute route);
}
