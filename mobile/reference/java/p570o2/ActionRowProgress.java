package p570o2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import p315e.C7989e;
import p323e7.Unit;
import p354h5.Animation;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o2.b, reason: use source file name */
/* JADX INFO: compiled from: ActionRowProgress.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\u0003J\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0018R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001a¨\u0006\u001c"}, m34209d2 = {"Lo2/b;", "", "<init>", "()V", "Lo2/A0;", Action.KEY_ATTRIBUTE, "Landroid/view/View;", "newRowView", "Le7/E;", "e", "(Lo2/A0;Landroid/view/View;)V", "a", "c", "f", "(Landroid/view/View;)V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "b", "(Landroid/content/Context;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "overlay", DateTokenConverter.CONVERTER_KEY, "(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;)V", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "Lo2/A0;", "activeKey", "Landroid/view/View;", "rowView", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ActionRowProgress {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public AnimationView overlay;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public SettingKey activeKey;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public View rowView;

    /* JADX INFO: renamed from: a */
    public final void m35874a(SettingKey key, View newRowView) {
        Intrinsics3.m34267g(key, "key");
        Intrinsics3.m34267g(newRowView, "newRowView");
        if (Intrinsics3.m34262b(this.activeKey, key)) {
            this.rowView = newRowView;
            newRowView.setAlpha(0.0f);
            newRowView.setEnabled(false);
            m35879f(newRowView);
        }
    }

    /* JADX INFO: renamed from: b */
    public final AnimationView m35875b(Context context) {
        AnimationView animationView = new AnimationView(context, null, 0, 6, null);
        animationView.setImageResource(C7989e.f27378N0);
        return animationView;
    }

    /* JADX INFO: renamed from: c */
    public final void m35876c() {
        this.activeKey = null;
        View view = this.rowView;
        if (view != null) {
            Animation.m29558g(view, true, 0L, 0L, null, 28, null);
        }
        this.rowView = null;
        AnimationView animationView = this.overlay;
        if (animationView != null) {
            animationView.m24171e();
            m35877d(animationView);
            this.overlay = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m35877d(AnimationView overlay) {
        ViewParent parent = overlay.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(overlay);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m35878e(SettingKey key, View newRowView) {
        Intrinsics3.m34267g(key, "key");
        this.activeKey = key;
        if (newRowView != null) {
            this.rowView = newRowView;
            Animation.m29561k(newRowView, true, 0L, 0L, null, 28, null);
            m35879f(newRowView);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m35879f(View newRowView) {
        ViewGroup viewGroup = newRowView instanceof ViewGroup ? (ViewGroup) newRowView : null;
        if (viewGroup == null) {
            return;
        }
        AnimationView animationViewM35875b = this.overlay;
        if (animationViewM35875b == null) {
            Context context = ((ViewGroup) newRowView).getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            animationViewM35875b = m35875b(context);
            this.overlay = animationViewM35875b;
        }
        if (animationViewM35875b.getParent() != viewGroup) {
            m35877d(animationViewM35875b);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            Unit unit = Unit.f31232a;
            viewGroup.addView(animationViewM35875b, layoutParams);
            animationViewM35875b.setAlpha(0.0f);
            Animation.m29558g(animationViewM35875b, false, 0L, 0L, null, 30, null);
        }
        animationViewM35875b.m24170d();
    }
}
