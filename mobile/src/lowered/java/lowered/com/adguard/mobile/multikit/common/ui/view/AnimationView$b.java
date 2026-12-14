package lowered.com.adguard.mobile.multikit.common.ui.view;

/** com.adguard.mobile.multikit.common.ui.view.AnimationView$b */
public final class AnimationView$b {
    /** Landroid/graphics/drawable/Drawable; */
    public Object a;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object b;

    /** <init>(Landroid/graphics/drawable/Drawable;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView$b) self).a = arg1;
        ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView$b) self).b = arg2;
        ((api.android.graphics.drawable.Animatable2$AnimationCallback) self).$init();
        return;
    }

    /** a(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroid/graphics/drawable/Drawable;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.view.AnimationView$b.b(arg1, arg2);
        return;
    }

    /** b(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroid/graphics/drawable/Drawable;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "$animatedDrawable";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    iA0 = api.com.adguard.mobile.multikit.common.ui.view.AnimationView.a(arg1);
                    if (iA0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg2 = bridge.Runtime.cast(arg2, api.android.graphics.drawable.AnimatedVectorDrawable.class);
                    ((api.android.graphics.drawable.AnimatedVectorDrawable) arg2).start();
                    return;
            }
        }
    }

    /** onAnimationEnd(Landroid/graphics/drawable/Drawable;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.k3.a.a;
                    iA1 = ((api.k3.a) arg1).e();
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView$b) self).a;
                    arg1 = bridge.Runtime.cast(arg1, api.android.graphics.drawable.AnimatedVectorDrawable.class);
                    ((api.android.graphics.drawable.AnimatedVectorDrawable) arg1).start();
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView$b) self).b;
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView$b) self).a;
                    o1 = api.k5.d.$allocate();
                    ((api.k5.d) o1).$init(arg1, o0);
                    ((api.android.view.View) arg1).post(o1);
                case 3:
                    return;
            }
        }
    }
}
