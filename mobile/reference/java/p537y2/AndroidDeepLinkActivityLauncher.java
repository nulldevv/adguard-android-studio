package p537y2;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import ch.qos.logback.core.CoreConstants;
import p343g5.Navigation2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: y2.b, reason: use source file name */
/* JADX INFO: compiled from: AndroidDeepLinkActivityLauncher.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"Ly2/b;", "Ly2/d;", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Ljava/lang/Class;", "activityClass", "", "navigationExtra", "Landroid/net/Uri;", "sourceUri", "", "flags", "Le7/E;", "a", "(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;Landroid/net/Uri;I)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AndroidDeepLinkActivityLauncher implements DeepLinkActivityLauncher {

    /* JADX INFO: renamed from: a */
    public static final AndroidDeepLinkActivityLauncher f42028a = new AndroidDeepLinkActivityLauncher();

    @Override // p537y2.DeepLinkActivityLauncher
    /* JADX INFO: renamed from: a */
    public void mo40344a(Context context, Class<?> activityClass, String navigationExtra, Uri sourceUri, int flags) {
        Bundle bundle;
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(activityClass, "activityClass");
        Navigation2 navigation2 = Navigation2.f32346a;
        if (navigationExtra != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean(navigationExtra, true);
            bundle = bundle2;
        } else {
            bundle = null;
        }
        Navigation2.m29032x(navigation2, context, activityClass, bundle, null, sourceUri, flags, 8, null);
    }
}
