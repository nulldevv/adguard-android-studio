package p146Q1;

import android.content.Context;
import android.net.Uri;
import ch.qos.logback.core.CoreConstants;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: Q1.d, reason: use source file name */
/* JADX INFO: compiled from: DeepLinkActivityLauncher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bà\u0080\u0001\u0018\u00002\u00020\u0001J?\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"LQ1/d;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Ljava/lang/Class;", "activityClass", "", "navigationExtra", "Landroid/net/Uri;", "sourceUri", "", "flags", "Lm6/E;", "a", "(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;Landroid/net/Uri;I)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface DeepLinkActivityLauncher {
    /* JADX INFO: renamed from: a */
    void mo5360a(Context context, Class<?> activityClass, String navigationExtra, Uri sourceUri, int flags);
}
