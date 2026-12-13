package p146Q1;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import ch.qos.logback.core.CoreConstants;
import p263c4.Navigation2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Q1.b, reason: use source file name */
/* JADX INFO: compiled from: AndroidDeepLinkActivityLauncher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m19802d2 = {"LQ1/b;", "LQ1/d;", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Ljava/lang/Class;", "activityClass", "", "navigationExtra", "Landroid/net/Uri;", "sourceUri", "", "flags", "Lm6/E;", "a", "(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;Landroid/net/Uri;I)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class AndroidDeepLinkActivityLauncher implements DeepLinkActivityLauncher {

    /* JADX INFO: renamed from: a */
    public static final AndroidDeepLinkActivityLauncher f4681a = new AndroidDeepLinkActivityLauncher();

    @Override // p146Q1.DeepLinkActivityLauncher
    /* JADX INFO: renamed from: a */
    public void mo5360a(Context context, Class<?> activityClass, String navigationExtra, Uri sourceUri, int flags) {
        Bundle bundle;
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(activityClass, "activityClass");
        Navigation2 navigation2 = Navigation2.f8517a;
        if (navigationExtra != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean(navigationExtra, true);
            bundle = bundle2;
        } else {
            bundle = null;
        }
        Navigation2.m10260i(navigation2, context, activityClass, bundle, null, sourceUri, flags, 8, null);
    }
}
