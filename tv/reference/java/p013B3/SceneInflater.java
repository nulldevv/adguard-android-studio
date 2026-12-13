package p013B3;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p016B6.InterfaceC0107a;
import p175T3.VisibilityExtensions;
import p362l2.C6505e;
import p376m6.Unit;
import p503z3.DialogInterface;
import p503z3.DialogViewExtensions;
import p503z3.SceneDialog;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: B3.t, reason: use source file name */
/* JADX INFO: compiled from: SceneInflater.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0019\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R\u0016\u0010\u001c\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0015R\u0016\u0010\u001e\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0015R\u0016\u0010 \u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u0015R\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R$\u0010&\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u00138\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b$\u0010\u0015\u001a\u0004\b%\u0010\u0016R*\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b$\u0010+\"\u0004\b,\u0010-R*\u0010/\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b\u001f\u00101\"\u0004\b2\u00103R*\u00105\u001a\n\u0012\u0004\u0012\u00020(\u0018\u0001048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b\u001d\u00107\"\u0004\b8\u00109R*\u0010;\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b\u001b\u0010=\"\u0004\b>\u0010?R*\u0010A\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010@8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\b!\u0010C\"\u0004\bD\u0010E¨\u0006F"}, m19802d2 = {"LB3/t;", "", "<init>", "()V", "Lkotlin/Function0;", "Lm6/E;", "dismiss", "j", "(LB6/a;)V", "Landroid/view/ViewGroup;", "rootView", "dismissImmediately", "h", "(Landroid/view/ViewGroup;LB6/a;)V", "", "b", "(Landroid/view/ViewGroup;)I", "k", "(Landroid/view/ViewGroup;)V", "", "a", "Z", "()Z", "setHideNotificationPanel", "(Z)V", "hideNotificationPanel", "rounded", "c", "cancelableOnTouchOutside", DateTokenConverter.CONVERTER_KEY, "enablePuller", "e", "keepLargestSizeForCustomActs", "f", "LB6/a;", "<set-?>", "g", IntegerTokenConverter.CONVERTER_KEY, "isConfigured", "Lz3/c$e;", "Lz3/n;", "onShowListener", "Lz3/c$e;", "()Lz3/c$e;", "setOnShowListener", "(Lz3/c$e;)V", "Lz3/c$c;", "onPauseListener", "Lz3/c$c;", "()Lz3/c$c;", "setOnPauseListener", "(Lz3/c$c;)V", "Lz3/c$b;", "onDismissListener", "Lz3/c$b;", "()Lz3/c$b;", "setOnDismissListener", "(Lz3/c$b;)V", "Lz3/c$a;", "onActivityResultListener", "Lz3/c$a;", "()Lz3/c$a;", "setOnActivityResultListener", "(Lz3/c$a;)V", "Lz3/c$d;", "onPermissionRequestResultListener", "Lz3/c$d;", "()Lz3/c$d;", "setOnPermissionRequestResultListener", "(Lz3/c$d;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class SceneInflater {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean hideNotificationPanel;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean rounded;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean cancelableOnTouchOutside;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean enablePuller;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean keepLargestSizeForCustomActs;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public InterfaceC0107a<Unit> dismiss;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public volatile boolean isConfigured;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getHideNotificationPanel() {
        return this.hideNotificationPanel;
    }

    /* JADX INFO: renamed from: b */
    public final int m341b(ViewGroup rootView) {
        Intrinsics.m19859f(rootView, "rootView");
        if (this.keepLargestSizeForCustomActs) {
            return rootView.getHeight();
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public final DialogInterface.a<SceneDialog> m342c() {
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final DialogInterface.b<SceneDialog> m343d() {
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final DialogInterface.c<SceneDialog> m344e() {
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final DialogInterface.d<SceneDialog> m345f() {
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final DialogInterface.e<SceneDialog> m346g() {
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final void m347h(ViewGroup rootView, InterfaceC0107a<Unit> dismissImmediately) {
        Intrinsics.m19859f(rootView, "rootView");
        Intrinsics.m19859f(dismissImmediately, "dismissImmediately");
        DialogViewExtensions.m26356k(rootView, this.rounded);
        DialogViewExtensions.m26358m(rootView);
        ViewParent parent = rootView.getParent().getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            DialogViewExtensions.m26354i(viewGroup, this.cancelableOnTouchOutside, this.dismiss);
        }
        DialogViewExtensions.m26348c(rootView, dismissImmediately);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getIsConfigured() {
        return this.isConfigured;
    }

    /* JADX INFO: renamed from: j */
    public final void m349j(InterfaceC0107a<Unit> dismiss) {
        Intrinsics.m19859f(dismiss, "dismiss");
        this.dismiss = dismiss;
    }

    /* JADX INFO: renamed from: k */
    public final void m350k(ViewGroup rootView) {
        View viewFindViewById;
        Intrinsics.m19859f(rootView, "rootView");
        if (!this.enablePuller || (viewFindViewById = rootView.findViewById(C6505e.f17006B)) == null) {
            return;
        }
        VisibilityExtensions.m6346c(viewFindViewById);
    }
}
