package g3;

/** BaseYoutubeActivity.kt */
public final class d$b implements v6.b {
    public final g3.d a;

    public d$b(g3.d item) {
        this.a = item;
    }

    public void a(android.view.View fullscreenView, t7.a exitFullscreen) {
        kotlin.jvm.internal.p.g((Object) fullscreenView, "fullscreenView");
        kotlin.jvm.internal.p.g((Object) exitFullscreen, "exitFullscreen");
        g3.d item = this.a;
        g3.d.G(item, true);
        g3.d item2 = this.a;
        g3.e item3 = g3.d.v(item2);
        item3.a();
        g3.d item4 = this.a;
        android.view.View view = g3.d.y(item4);
        if (view == null) {
            g3.d item5 = this.a;
            android.widget.FrameLayout frameLayout = g3.d.w(item5);
            if (frameLayout == null) {
                g3.d item6 = this.a;
                android.widget.FrameLayout frameLayout2 = g3.d.w(item6);
                if (frameLayout2 == null) {
                    g3.d item7 = this.a;
                    int value = ((android.app.Activity) item7).getRequestedOrientation();
                    if (value == 0) {
                        return;
                    }
                    g3.d item8 = this.a;
                    ((android.app.Activity) item8).setRequestedOrientation(6);
                    return;
                }
                ((android.view.ViewGroup) frameLayout2).addView(fullscreenView);
                g3.d item9 = this.a;
                int value2 = ((android.app.Activity) item9).getRequestedOrientation();
                if (value2 == 0) {
                    return;
                }
                g3.d item10 = this.a;
                ((android.app.Activity) item10).setRequestedOrientation(6);
                return;
            }
            W4.r.c((android.view.View) frameLayout);
            g3.d item11 = this.a;
            android.widget.FrameLayout frameLayout3 = g3.d.w(item11);
            if (frameLayout3 == null) {
                g3.d item12 = this.a;
                int value3 = ((android.app.Activity) item12).getRequestedOrientation();
                if (value3 == 0) {
                    return;
                }
                g3.d item13 = this.a;
                ((android.app.Activity) item13).setRequestedOrientation(6);
                return;
            }
            ((android.view.ViewGroup) frameLayout3).addView(fullscreenView);
            g3.d item14 = this.a;
            int value4 = ((android.app.Activity) item14).getRequestedOrientation();
            if (value4 == 0) {
                return;
            }
            g3.d item15 = this.a;
            ((android.app.Activity) item15).setRequestedOrientation(6);
            return;
        }
        W4.r.b(view, false, 1, (Object) null);
        g3.d item16 = this.a;
        android.widget.FrameLayout frameLayout4 = g3.d.w(item16);
        if (frameLayout4 == null) {
            g3.d item17 = this.a;
            android.widget.FrameLayout frameLayout5 = g3.d.w(item17);
            if (frameLayout5 == null) {
                g3.d item18 = this.a;
                int value5 = ((android.app.Activity) item18).getRequestedOrientation();
                if (value5 == 0) {
                    return;
                }
                g3.d item19 = this.a;
                ((android.app.Activity) item19).setRequestedOrientation(6);
                return;
            }
            ((android.view.ViewGroup) frameLayout5).addView(fullscreenView);
            g3.d item20 = this.a;
            int value6 = ((android.app.Activity) item20).getRequestedOrientation();
            if (value6 == 0) {
                return;
            }
            g3.d item21 = this.a;
            ((android.app.Activity) item21).setRequestedOrientation(6);
            return;
        }
        W4.r.c((android.view.View) frameLayout4);
        g3.d item22 = this.a;
        android.widget.FrameLayout frameLayout6 = g3.d.w(item22);
        if (frameLayout6 == null) {
            g3.d item23 = this.a;
            int value7 = ((android.app.Activity) item23).getRequestedOrientation();
            if (value7 == 0) {
                return;
            }
            g3.d item24 = this.a;
            ((android.app.Activity) item24).setRequestedOrientation(6);
            return;
        }
        ((android.view.ViewGroup) frameLayout6).addView(fullscreenView);
        g3.d item25 = this.a;
        int value8 = ((android.app.Activity) item25).getRequestedOrientation();
        if (value8 == 0) {
            return;
        }
        g3.d item26 = this.a;
        ((android.app.Activity) item26).setRequestedOrientation(6);
    }

    public void b() {
        g3.d item = this.a;
        g3.d.G(item, false);
        g3.d item2 = this.a;
        g3.e item3 = g3.d.v(item2);
        item3.b();
        g3.d item4 = this.a;
        android.view.View view = g3.d.y(item4);
        if (view == null) {
            g3.d item5 = this.a;
            android.widget.FrameLayout frameLayout = g3.d.w(item5);
            if (frameLayout == null) {
                g3.d item6 = this.a;
                android.widget.FrameLayout frameLayout2 = g3.d.w(item6);
                if (frameLayout2 == null) {
                    g3.d item7 = this.a;
                    int value = ((android.app.Activity) item7).getRequestedOrientation();
                    if (value == 4) {
                        return;
                    }
                    g3.d item8 = this.a;
                    ((android.app.Activity) item8).setRequestedOrientation(4);
                    return;
                }
                ((android.view.ViewGroup) frameLayout2).removeAllViews();
                g3.d item9 = this.a;
                int value2 = ((android.app.Activity) item9).getRequestedOrientation();
                if (value2 == 4) {
                    return;
                }
                g3.d item10 = this.a;
                ((android.app.Activity) item10).setRequestedOrientation(4);
                return;
            }
            W4.r.b((android.view.View) frameLayout, false, 1, (Object) null);
            g3.d item11 = this.a;
            android.widget.FrameLayout frameLayout3 = g3.d.w(item11);
            if (frameLayout3 == null) {
                g3.d item12 = this.a;
                int value3 = ((android.app.Activity) item12).getRequestedOrientation();
                if (value3 == 4) {
                    return;
                }
                g3.d item13 = this.a;
                ((android.app.Activity) item13).setRequestedOrientation(4);
                return;
            }
            ((android.view.ViewGroup) frameLayout3).removeAllViews();
            g3.d item14 = this.a;
            int value4 = ((android.app.Activity) item14).getRequestedOrientation();
            if (value4 == 4) {
                return;
            }
            g3.d item15 = this.a;
            ((android.app.Activity) item15).setRequestedOrientation(4);
            return;
        }
        W4.r.c(view);
        g3.d item16 = this.a;
        android.widget.FrameLayout frameLayout4 = g3.d.w(item16);
        if (frameLayout4 == null) {
            g3.d item17 = this.a;
            android.widget.FrameLayout frameLayout5 = g3.d.w(item17);
            if (frameLayout5 == null) {
                g3.d item18 = this.a;
                int value5 = ((android.app.Activity) item18).getRequestedOrientation();
                if (value5 == 4) {
                    return;
                }
                g3.d item19 = this.a;
                ((android.app.Activity) item19).setRequestedOrientation(4);
                return;
            }
            ((android.view.ViewGroup) frameLayout5).removeAllViews();
            g3.d item20 = this.a;
            int value6 = ((android.app.Activity) item20).getRequestedOrientation();
            if (value6 == 4) {
                return;
            }
            g3.d item21 = this.a;
            ((android.app.Activity) item21).setRequestedOrientation(4);
            return;
        }
        W4.r.b((android.view.View) frameLayout4, false, 1, (Object) null);
        g3.d item22 = this.a;
        android.widget.FrameLayout frameLayout6 = g3.d.w(item22);
        if (frameLayout6 == null) {
            g3.d item23 = this.a;
            int value7 = ((android.app.Activity) item23).getRequestedOrientation();
            if (value7 == 4) {
                return;
            }
            g3.d item24 = this.a;
            ((android.app.Activity) item24).setRequestedOrientation(4);
            return;
        }
        ((android.view.ViewGroup) frameLayout6).removeAllViews();
        g3.d item25 = this.a;
        int value8 = ((android.app.Activity) item25).getRequestedOrientation();
        if (value8 == 4) {
            return;
        }
        g3.d item26 = this.a;
        ((android.app.Activity) item26).setRequestedOrientation(4);
    }
}
