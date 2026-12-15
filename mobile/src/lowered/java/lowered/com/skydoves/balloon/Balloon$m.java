package lowered.com.skydoves.balloon;

/** Balloon.kt (com.skydoves.balloon.Balloon$m) */
public final class Balloon$m {
    /** Lcom/skydoves/balloon/Balloon; */
    public Object e;
    /** Landroid/view/View; */
    public Object i;
    /** Lcom/skydoves/balloon/Balloon; */
    public Object j;
    /** Landroid/view/View; */
    public Object k;
    public int l;
    public int m;

    /** <init>(Lcom/skydoves/balloon/Balloon;Landroid/view/View;Lcom/skydoves/balloon/Balloon;Landroid/view/View;II)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, int arg6) throws Throwable {
        ((api.com.skydoves.balloon.Balloon$m) self).e = arg1;
        ((api.com.skydoves.balloon.Balloon$m) self).i = arg2;
        ((api.com.skydoves.balloon.Balloon$m) self).j = arg3;
        ((api.com.skydoves.balloon.Balloon$m) self).k = arg4;
        ((api.com.skydoves.balloon.Balloon$m) self).l = arg5;
        ((api.com.skydoves.balloon.Balloon$m) self).m = arg6;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l0 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.com.skydoves.balloon.Balloon$m) self).e;
                        o0 = ((api.com.skydoves.balloon.Balloon) o0).getBalloonState();
                        o1 = api.com.skydoves.balloon.Balloon$a.ReadyToShow;
                        if (o0 == o1) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 1:
                    try {
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.com.skydoves.balloon.Balloon$m) self).e;
                        o0 = api.com.skydoves.balloon.Balloon.l(o0);
                        o0 = ((api.com.skydoves.balloon.Balloon$b) o0).z0;
                        if (o0 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.com.skydoves.balloon.Balloon$m) self).e;
                        o1 = api.com.skydoves.balloon.Balloon.i(o1);
                        o2 = ((api.com.skydoves.balloon.Balloon$m) self).e;
                        o2 = api.com.skydoves.balloon.Balloon.l(o2);
                        i2 = ((api.com.skydoves.balloon.Balloon$b) o2).A0;
                        i1 = ((api.z6.BalloonPersistence) o1).g(o0, i2);
                        if (i1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.com.skydoves.balloon.Balloon$m) self).e;
                        o1 = api.com.skydoves.balloon.Balloon.i(o1);
                        ((api.z6.BalloonPersistence) o1).f(o0);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 5:
                    try {
                        o0 = ((api.com.skydoves.balloon.Balloon$m) self).e;
                        o0 = api.com.skydoves.balloon.Balloon.l(o0);
                        o0 = ((api.com.skydoves.balloon.Balloon$b) o0).B0;
                        if (o0 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 6:
                    try {
                        o0 = ((api.t7.Functions$a) o0).invoke();
                        o0 = bridge.Runtime.cast(o0, api.e7.Unit.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 7:
                    try {
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 8:
                    try {
                        o0 = ((api.com.skydoves.balloon.Balloon$m) self).e;
                        o1 = api.com.skydoves.balloon.Balloon$a.Shown;
                        api.com.skydoves.balloon.Balloon.t(o0, o1);
                        o0 = ((api.com.skydoves.balloon.Balloon$m) self).e;
                        o0 = api.com.skydoves.balloon.Balloon.l(o0);
                        l0 = ((api.com.skydoves.balloon.Balloon$b) o0).p0;
                        l2 = -1L;
                        i2 = Long.compare(l0, l2);
                        if (i2 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 9:
                    try {
                        o2 = ((api.com.skydoves.balloon.Balloon$m) self).e;
                        ((api.com.skydoves.balloon.Balloon) o2).E(l0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 10:
                    try {
                        o0 = ((api.com.skydoves.balloon.Balloon$m) self).e;
                        api.com.skydoves.balloon.Balloon.s(o0);
                        o0 = ((api.com.skydoves.balloon.Balloon$m) self).e;
                        o0 = api.com.skydoves.balloon.Balloon.j(o0);
                        o0 = ((api.A6.LayoutBalloonLibrarySkydovesBinding) o0).b();
                        i1 = 0;
                        o1 = null;
                        ((api.android.view.View) o0).measure(i1, i1);
                        o0 = ((api.com.skydoves.balloon.Balloon$m) self).e;
                        o0 = api.com.skydoves.balloon.Balloon.k(o0);
                        o1 = ((api.com.skydoves.balloon.Balloon$m) self).e;
                        i1 = ((api.com.skydoves.balloon.Balloon) o1).R();
                        ((api.android.widget.PopupWindow) o0).setWidth(i1);
                        o0 = ((api.com.skydoves.balloon.Balloon$m) self).e;
                        o0 = api.com.skydoves.balloon.Balloon.k(o0);
                        o1 = ((api.com.skydoves.balloon.Balloon$m) self).e;
                        i1 = ((api.com.skydoves.balloon.Balloon) o1).P();
                        ((api.android.widget.PopupWindow) o0).setHeight(i1);
                        o0 = ((api.com.skydoves.balloon.Balloon$m) self).e;
                        o0 = api.com.skydoves.balloon.Balloon.j(o0);
                        o0 = ((api.A6.LayoutBalloonLibrarySkydovesBinding) o0).f;
                        o1 = "this.binding.balloonText";
                        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                        o1 = api.android.widget.FrameLayout$LayoutParams.$allocate();
                        i2 = -1;
                        ((api.android.widget.FrameLayout$LayoutParams) o1).$init(i2, i2);
                        ((api.android.view.View) o0).setLayoutParams(o1);
                        o0 = ((api.com.skydoves.balloon.Balloon$m) self).e;
                        o1 = ((api.com.skydoves.balloon.Balloon$m) self).i;
                        api.com.skydoves.balloon.Balloon.q(o0, o1);
                        o0 = ((api.com.skydoves.balloon.Balloon$m) self).e;
                        api.com.skydoves.balloon.Balloon.r(o0);
                        o0 = ((api.com.skydoves.balloon.Balloon$m) self).e;
                        api.com.skydoves.balloon.Balloon.d(o0);
                        o0 = ((api.com.skydoves.balloon.Balloon$m) self).e;
                        o1 = ((api.com.skydoves.balloon.Balloon$m) self).i;
                        api.com.skydoves.balloon.Balloon.u(o0, o1);
                        o0 = ((api.com.skydoves.balloon.Balloon$m) self).e;
                        api.com.skydoves.balloon.Balloon.c(o0);
                        o0 = ((api.com.skydoves.balloon.Balloon$m) self).e;
                        api.com.skydoves.balloon.Balloon.v(o0);
                        o0 = ((api.com.skydoves.balloon.Balloon$m) self).j;
                        o0 = api.com.skydoves.balloon.Balloon.k(o0);
                        o1 = ((api.com.skydoves.balloon.Balloon$m) self).k;
                        o2 = ((api.com.skydoves.balloon.Balloon$m) self).j;
                        o2 = api.com.skydoves.balloon.Balloon.l(o2);
                        i2 = ((api.com.skydoves.balloon.Balloon$b) o2).D0;
                        o3 = ((api.com.skydoves.balloon.Balloon$m) self).k;
                        i3 = ((api.android.view.View) o3).getMeasuredWidth();
                        i3 = i3 / 2;
                        o4 = ((api.com.skydoves.balloon.Balloon$m) self).j;
                        i4 = ((api.com.skydoves.balloon.Balloon) o4).R();
                        i4 = i4 / 2;
                        i3 = i3 - i4;
                        i4 = ((api.com.skydoves.balloon.Balloon$m) self).l;
                        i3 = i3 + i4;
                        i2 = i2 * i3;
                        i3 = ((api.com.skydoves.balloon.Balloon$m) self).m;
                        ((api.android.widget.PopupWindow) o0).showAsDropDown(o1, i2, i3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    block = 13; continue;
                case 12:
                    try {
                        o0 = ((api.com.skydoves.balloon.Balloon$m) self).e;
                        ((api.com.skydoves.balloon.Balloon) o0).D();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    return;
            }
        }
    }
}
