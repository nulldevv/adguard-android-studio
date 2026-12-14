package lowered.com.google.android.material.navigation;

/** com.google.android.material.navigation.NavigationView$2 */
public final class NavigationView$2 {
    /** Lcom/google/android/material/navigation/NavigationView; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/navigation/NavigationView;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.navigation.NavigationView$2) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** onGlobalLayout()V */
    public static void onGlobalLayout(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.navigation.NavigationView$2) self).this$0;
                    o1 = api.com.google.android.material.navigation.NavigationView.access$000(o0);
                    ((api.android.view.View) o0).getLocationOnScreen(o1);
                    o0 = ((api.com.google.android.material.navigation.NavigationView$2) self).this$0;
                    o0 = api.com.google.android.material.navigation.NavigationView.access$000(o0);
                    i1 = 1;
                    i0 = ((int[]) o0)[i1];
                    i2 = 0;
                    o2 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = i2;
                case 3:
                    o3 = ((api.com.google.android.material.navigation.NavigationView$2) self).this$0;
                    o3 = api.com.google.android.material.navigation.NavigationView.access$100(o3);
                    ((api.com.google.android.material.internal.NavigationMenuPresenter) o3).setBehindStatusBar(i0);
                    o3 = ((api.com.google.android.material.navigation.NavigationView$2) self).this$0;
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    i0 = ((api.com.google.android.material.navigation.NavigationView) o3).isTopInsetScrimEnabled();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i0 = i1;
                    block = 7; continue;
                case 6:
                    i0 = i2;
                case 7:
                    ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) o3).setDrawTopInsetForeground(i0);
                    o0 = ((api.com.google.android.material.navigation.NavigationView$2) self).this$0;
                    o0 = api.com.google.android.material.navigation.NavigationView.access$000(o0);
                    i0 = ((int[]) o0)[i2];
                    if (i0 == 0) { block = 11; continue; }
                case 8:
                    o0 = ((api.com.google.android.material.navigation.NavigationView$2) self).this$0;
                    o0 = api.com.google.android.material.navigation.NavigationView.access$000(o0);
                    i0 = ((int[]) o0)[i2];
                    o3 = ((api.com.google.android.material.navigation.NavigationView$2) self).this$0;
                    i3 = ((api.android.view.View) o3).getWidth();
                    i0 = i0 + i3;
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i0 = i2;
                    block = 12; continue;
                case 11:
                    i0 = i1;
                case 12:
                    o3 = ((api.com.google.android.material.navigation.NavigationView$2) self).this$0;
                    ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) o3).setDrawLeftInsetForeground(i0);
                    o0 = ((api.com.google.android.material.navigation.NavigationView$2) self).this$0;
                    o0 = ((api.android.view.View) o0).getContext();
                    o0 = api.com.google.android.material.internal.ContextUtils.getActivity(o0);
                    if (o0 == null) { block = 29; continue; }
                case 13:
                    o3 = api.com.google.android.material.internal.WindowUtils.getCurrentWindowBounds(o0);
                    i4 = ((api.android.graphics.Rect) o3).height();
                    o5 = ((api.com.google.android.material.navigation.NavigationView$2) self).this$0;
                    i5 = ((api.android.view.View) o5).getHeight();
                    i4 = i4 - i5;
                    o5 = ((api.com.google.android.material.navigation.NavigationView$2) self).this$0;
                    o5 = api.com.google.android.material.navigation.NavigationView.access$000(o5);
                    i5 = ((int[]) o5)[i1];
                    if (i4 != i5) { block = 15; continue; }
                case 14:
                    i4 = i1;
                    block = 16; continue;
                case 15:
                    i4 = i2;
                case 16:
                    o0 = ((api.android.app.Activity) o0).getWindow();
                    i0 = ((api.android.view.Window) o0).getNavigationBarColor();
                    i0 = api.android.graphics.Color.alpha(i0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    i0 = i1;
                    block = 19; continue;
                case 18:
                    i0 = i2;
                case 19:
                    o5 = ((api.com.google.android.material.navigation.NavigationView$2) self).this$0;
                    if (i4 == 0) { block = 23; continue; }
                case 20:
                    if (i0 == 0) { block = 23; continue; }
                case 21:
                    i0 = ((api.com.google.android.material.navigation.NavigationView) o5).isBottomInsetScrimEnabled();
                    if (i0 == 0) { block = 23; continue; }
                case 22:
                    i0 = i1;
                    block = 24; continue;
                case 23:
                    i0 = i2;
                case 24:
                    ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) o5).setDrawBottomInsetForeground(i0);
                    i0 = ((api.android.graphics.Rect) o3).width();
                    o4 = ((api.com.google.android.material.navigation.NavigationView$2) self).this$0;
                    o4 = api.com.google.android.material.navigation.NavigationView.access$000(o4);
                    i4 = ((int[]) o4)[i2];
                    if (i0 == i4) { block = 28; continue; }
                case 25:
                    i0 = ((api.android.graphics.Rect) o3).width();
                    o3 = ((api.com.google.android.material.navigation.NavigationView$2) self).this$0;
                    i3 = ((api.android.view.View) o3).getWidth();
                    i0 = i0 - i3;
                    o3 = ((api.com.google.android.material.navigation.NavigationView$2) self).this$0;
                    o3 = api.com.google.android.material.navigation.NavigationView.access$000(o3);
                    i3 = ((int[]) o3)[i2];
                    if (i0 != i3) { block = 27; continue; }
                case 26:
                    block = 28; continue;
                case 27:
                    i1 = i2;
                case 28:
                    o0 = ((api.com.google.android.material.navigation.NavigationView$2) self).this$0;
                    ((api.com.google.android.material.internal.ScrimInsetsFrameLayout) o0).setDrawRightInsetForeground(i1);
                case 29:
                    return;
            }
        }
    }
}
