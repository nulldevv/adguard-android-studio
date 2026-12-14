package lowered.com.adguard.android.ui.activity;

/** com.adguard.android.ui.activity.PrivateBrowserRoutingActivity */
public final class PrivateBrowserRoutingActivity {
    public boolean v;
    public boolean w;
    /** LC2/g; */
    public Object x;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = "private-browser-routing-activity";
        ((api.N1.t) self).$init(o0);
        o0 = api.C2.g.$allocate();
        i5 = 6;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o1 = o0;
        ((api.C2.g) o1).$init(i2, i3, i4, i5, o6);
        ((api.com.adguard.android.ui.activity.PrivateBrowserRoutingActivity) self).x = o0;
        return;
    }

    /** P()Ljava/lang/String; */
    public static Object P(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.app.Activity) self).getIntent();
                    o0 = ((api.android.content.Intent) o0).getData();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.net.Uri) o0).$toString();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.H5.c.a;
                    o1 = ((api.android.app.Activity) self).getIntent();
                    o2 = "android.intent.extra.TEXT";
                    o1 = ((api.android.content.Intent) o1).getStringExtra(o2);
                    o0 = ((api.H5.c) o0).a(o1);
                case 3:
                    return o0;
            }
        }
    }

    /** D()Z */
    public static int D(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.activity.PrivateBrowserRoutingActivity) self).w;
        return i0;
    }

    /** G()LT4/f; */
    public static Object G(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.PrivateBrowserRoutingActivity) self).O();
        return o0;
    }

    /** J()Z */
    public static int J(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.activity.PrivateBrowserRoutingActivity) self).v;
        return i0;
    }

    /** N()V */
    public static void N(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = api.g5.k.a;
        o3 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o3).$init();
        o1 = "browser_url";
        o2 = ((api.com.adguard.android.ui.activity.PrivateBrowserRoutingActivity) self).P();
        ((api.android.os.BaseBundle) o3).putString(o1, o2);
        o1 = api.e7.E.a;
        i7 = 56;
        i8 = 0;
        o8 = null;
        o2 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.class;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o1 = self;
        api.g5.k.x(o0, o1, o2, o3, o4, o5, i6, i7, o8);
        ((api.android.app.Activity) self).finish();
        return;
    }

    /** O()LC2/g; */
    public static Object O(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.PrivateBrowserRoutingActivity) self).x;
        return o0;
    }

    /** r(Landroid/os/Bundle;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.W3.f.a;
                    o1 = api.G2.c.a(self);
                    o0 = ((api.W3.f) o0).g(o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.android.ui.activity.PrivateBrowserRoutingActivity) self).N();
                    return;
                case 2:
                    ((api.s4.a) self).$parent$r(arg1);
                    iA1 = api.e.f.y6;
                    arg1 = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView.class);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    i0 = api.e.k.o;
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) arg1).setAnimation(i0);
                    ((api.com.airbnb.lottie.LottieAnimationView) arg1).u();
                case 4:
                    return;
            }
        }
    }
}
