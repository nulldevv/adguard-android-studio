package lowered.com.adguard.mobile.multikit.common.ui.extension;

/** com.adguard.mobile.multikit.common.ui.extension.g$a */
public final class g$a {
    /** Landroid/graphics/drawable/Drawable; */
    public Object a;

    /** <init>(Landroid/graphics/drawable/Drawable;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.extension.g$a) self).a = arg1;
        ((api.android.graphics.drawable.Animatable2$AnimationCallback) self).$init();
        return;
    }

    /** a(Landroid/graphics/drawable/Drawable;)V */
    public static void a(Object arg1) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.extension.g$a.b(arg1);
        return;
    }

    /** b(Landroid/graphics/drawable/Drawable;)V */
    public static void b(Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.android.graphics.drawable.AnimatedVectorDrawable.class);
        ((api.android.graphics.drawable.AnimatedVectorDrawable) arg1).start();
        return;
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
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.extension.g$a) self).a;
                    arg1 = bridge.Runtime.cast(arg1, api.android.graphics.drawable.AnimatedVectorDrawable.class);
                    ((api.android.graphics.drawable.AnimatedVectorDrawable) arg1).start();
                    block = 3; continue;
                case 2:
                    arg1 = api.android.os.Handler.$allocate();
                    o0 = api.android.os.Looper.getMainLooper();
                    ((api.android.os.Handler) arg1).$init(o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.extension.g$a) self).a;
                    o1 = api.com.adguard.mobile.multikit.common.ui.extension.f.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.extension.f) o1).$init(o0);
                    ((api.android.os.Handler) arg1).post(o1);
                case 3:
                    return;
            }
        }
    }
}
