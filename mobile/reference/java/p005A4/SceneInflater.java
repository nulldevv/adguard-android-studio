package p005A4;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p225W4.VisibilityExtensions;
import p323e7.Unit;
import p363i3.C8499f;
import p488t7.InterfaceC10177a;
import p539y4.DialogInterface;
import p539y4.DialogViewExtensions;
import p539y4.SceneDialog;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A4.A, reason: use source file name */
/* JADX INFO: compiled from: SceneInflater.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0085\u0001\u0010\u001a\u001a\u00020\u00052\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\f2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000e2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00102\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b$\u0010%R*\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R*\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R*\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b1\u00103\"\u0004\b4\u00105R*\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b&\u0010=\"\u0004\b>\u0010?R\u0016\u0010\u0016\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010<R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010<R\u0016\u0010\u0018\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010<R\u0016\u0010\u0019\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010<R\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010AR$\u0010C\u001a\u00020\u00142\u0006\u0010B\u001a\u00020\u00148\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0007\u0010<\u001a\u0004\b@\u0010=R*\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010D\u001a\u0004\b;\u0010E\"\u0004\bF\u0010G¨\u0006H"}, m34209d2 = {"LA4/A;", "", "<init>", "()V", "Lkotlin/Function0;", "Le7/E;", "dismiss", "k", "(Lt7/a;)V", "Ly4/d$f;", "Ly4/p;", "onShowListener", "Ly4/d$d;", "onPauseListener", "Ly4/d$c;", "onDismissListener", "Ly4/d$a;", "onActivityResultListener", "Ly4/d$e;", "onPermissionRequestResultListener", "", "hideNotificationPanel", "rounded", "cancelableOnTouchOutside", "enablePuller", "keepLargestSizeForCustomActs", "j", "(Ly4/d$f;Ly4/d$d;Ly4/d$c;Ly4/d$a;Ly4/d$e;ZZZZZ)V", "Landroid/view/ViewGroup;", "rootView", "dismissImmediately", "h", "(Landroid/view/ViewGroup;Lt7/a;)V", "", "b", "(Landroid/view/ViewGroup;)I", "l", "(Landroid/view/ViewGroup;)V", "a", "Ly4/d$f;", "g", "()Ly4/d$f;", "setOnShowListener", "(Ly4/d$f;)V", "Ly4/d$c;", DateTokenConverter.CONVERTER_KEY, "()Ly4/d$c;", "setOnDismissListener", "(Ly4/d$c;)V", "c", "Ly4/d$a;", "()Ly4/d$a;", "setOnActivityResultListener", "(Ly4/d$a;)V", "Ly4/d$e;", "f", "()Ly4/d$e;", "setOnPermissionRequestResultListener", "(Ly4/d$e;)V", "e", "Z", "()Z", "setHideNotificationPanel", "(Z)V", IntegerTokenConverter.CONVERTER_KEY, "Lt7/a;", "<set-?>", "isConfigured", "Ly4/d$d;", "()Ly4/d$d;", "setOnPauseListener", "(Ly4/d$d;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SceneInflater {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public DialogInterface.f<SceneDialog> onShowListener;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public DialogInterface.c<SceneDialog> onDismissListener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public DialogInterface.a<SceneDialog> onActivityResultListener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public DialogInterface.e<SceneDialog> onPermissionRequestResultListener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean hideNotificationPanel;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean rounded;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean cancelableOnTouchOutside;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean enablePuller;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean keepLargestSizeForCustomActs;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public InterfaceC10177a<Unit> dismiss;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public volatile boolean isConfigured;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getHideNotificationPanel() {
        return this.hideNotificationPanel;
    }

    /* JADX INFO: renamed from: b */
    public final int m124b(ViewGroup rootView) {
        Intrinsics3.m34267g(rootView, "rootView");
        if (this.keepLargestSizeForCustomActs) {
            return rootView.getHeight();
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public final DialogInterface.a<SceneDialog> m125c() {
        return this.onActivityResultListener;
    }

    /* JADX INFO: renamed from: d */
    public final DialogInterface.c<SceneDialog> m126d() {
        return this.onDismissListener;
    }

    /* JADX INFO: renamed from: e */
    public final DialogInterface.d<SceneDialog> m127e() {
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final DialogInterface.e<SceneDialog> m128f() {
        return this.onPermissionRequestResultListener;
    }

    /* JADX INFO: renamed from: g */
    public final DialogInterface.f<SceneDialog> m129g() {
        return this.onShowListener;
    }

    /* JADX INFO: renamed from: h */
    public final void m130h(ViewGroup rootView, InterfaceC10177a<Unit> dismissImmediately) {
        Intrinsics3.m34267g(rootView, "rootView");
        Intrinsics3.m34267g(dismissImmediately, "dismissImmediately");
        DialogViewExtensions.m40410k(rootView, this.rounded);
        DialogViewExtensions.m40412m(rootView);
        ViewParent parent = rootView.getParent().getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            DialogViewExtensions.m40408i(viewGroup, this.cancelableOnTouchOutside, this.dismiss);
        }
        DialogViewExtensions.m40402c(rootView, dismissImmediately);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getIsConfigured() {
        return this.isConfigured;
    }

    /* JADX INFO: renamed from: j */
    public final void m132j(DialogInterface.f<SceneDialog> onShowListener, DialogInterface.d<SceneDialog> onPauseListener, DialogInterface.c<SceneDialog> onDismissListener, DialogInterface.a<SceneDialog> onActivityResultListener, DialogInterface.e<SceneDialog> onPermissionRequestResultListener, boolean hideNotificationPanel, boolean rounded, boolean cancelableOnTouchOutside, boolean enablePuller, boolean keepLargestSizeForCustomActs) {
        this.onShowListener = onShowListener;
        this.onDismissListener = onDismissListener;
        this.onActivityResultListener = onActivityResultListener;
        this.onPermissionRequestResultListener = onPermissionRequestResultListener;
        this.hideNotificationPanel = hideNotificationPanel;
        this.rounded = rounded;
        this.cancelableOnTouchOutside = cancelableOnTouchOutside;
        this.enablePuller = enablePuller;
        this.keepLargestSizeForCustomActs = keepLargestSizeForCustomActs;
        this.isConfigured = true;
    }

    /* JADX INFO: renamed from: k */
    public final void m133k(InterfaceC10177a<Unit> dismiss) {
        Intrinsics3.m34267g(dismiss, "dismiss");
        this.dismiss = dismiss;
    }

    /* JADX INFO: renamed from: l */
    public final void m134l(ViewGroup rootView) {
        View viewFindViewById;
        Intrinsics3.m34267g(rootView, "rootView");
        if (!this.enablePuller || (viewFindViewById = rootView.findViewById(C8499f.f33192C)) == null) {
            return;
        }
        VisibilityExtensions.m13036c(viewFindViewById);
    }
}
