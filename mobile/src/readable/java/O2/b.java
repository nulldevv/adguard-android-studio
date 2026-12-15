package o2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout.LayoutParams;
import com.adguard.mobile.multikit.common.ui.view.AnimationView;
import e.e;
import e7.E;
import h5.a;
import kotlin.jvm.internal.p;

/** ActionRowProgress.kt */
@kotlin.Metadata(
    d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b\u00a2\u0006\u0004\b\f\u0010\u0003J\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u000b\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0012\u0010\u0018R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\f\u0010\u001a\u00a8\u0006\u001c"},
    d2 = {"Lo2/b;", "", "<init>", "()V", "Lo2/A0;", "key", "Landroid/view/View;", "newRowView", "Le7/E;", "e", "(Lo2/A0;Landroid/view/View;)V", "a", "c", "f", "(Landroid/view/View;)V", "Landroid/content/Context;", "context", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "b", "(Landroid/content/Context;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "overlay", "d", "(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;)V", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "Lo2/A0;", "activeKey", "Landroid/view/View;", "rowView", "base_mobileRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class b {
    public AnimationView a;
    public A0 b;
    public View c;

    public final void a(A0 key, View newRowView) {
        p.g(key, "key");
        p.g(newRowView, "newRowView");
        if (p.b(this.b, key)) {
            this.c = newRowView;
            newRowView.setAlpha(0.0F);
            newRowView.setEnabled(false);
            this.f(newRowView);
        }
    }

    public final AnimationView b(Context context) {
        AnimationView animationView = new AnimationView(context, null, 0, 6, null);
        animationView.setImageResource(e.N0);
        return animationView;
    }

    public final void c() {
        this.b = null;
        View view = this.c;
        if (view != null) {
            h5.a.g(view, true, 0L, 0L, null, 28, null);
        }

        this.c = null;
        AnimationView animationView = this.a;
        if (animationView != null) {
            animationView.e();
            this.d(animationView);
            this.a = null;
        }
    }

    public final void d(AnimationView overlay) {
        ViewParent parent = overlay.getParent();
        ViewGroup viewGroup;
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup)parent;
        } else {
            viewGroup = null;
        }

        if (viewGroup != null) {
            viewGroup.removeView(overlay);
        }
    }

    public final void e(A0 key, View newRowView) {
        p.g(key, "key");
        this.b = key;
        if (newRowView != null) {
            this.c = newRowView;
            h5.a.k(newRowView, true, 0L, 0L, null, 28, null);
            this.f(newRowView);
        }
    }

    public final void f(View newRowView) {
        ViewGroup viewGroup;
        if (newRowView instanceof ViewGroup) {
            viewGroup = (ViewGroup)newRowView;
        } else {
            viewGroup = null;
        }

        if (viewGroup != null) {
            AnimationView animationView = this.a;
            AnimationView animationView2 = animationView;
            if (animationView == null) {
                Context context = ((ViewGroup)newRowView).getContext();
                p.f(context, "getContext(...)");
                animationView2 = this.b(context);
                this.a = animationView2;
            }

            if (animationView2.getParent() != viewGroup) {
                this.d(animationView2);
                LayoutParams layoutParams = new LayoutParams(-2, -2);
                layoutParams.gravity = 17;
                E value = E.a;
                viewGroup.addView(animationView2, layoutParams);
                animationView2.setAlpha(0.0F);
                h5.a.g(animationView2, false, 0L, 0L, null, 30, null);
            }

            animationView2.d();
        }
    }
}
