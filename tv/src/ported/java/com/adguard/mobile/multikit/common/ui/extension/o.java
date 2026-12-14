package com.adguard.mobile.multikit.common.ui.extension;

/** TvExtensions.kt */
public final class o {
    private o() {}

    public static void a(android.widget.ScrollView scrollView, android.view.View view, android.view.View view2) {
        com.adguard.mobile.multikit.common.ui.extension.o.l(scrollView, view, view2);
    }

    public static boolean b(int[] array, android.view.View view, int value, android.view.KeyEvent keyEvent) {
        return com.adguard.mobile.multikit.common.ui.extension.o.g(array, view, value, keyEvent);
    }

    public static void c(android.widget.ScrollView scrollView, android.view.View view, android.view.View view2, android.view.View view3, int value, int value2, int value3, int value4) {
        com.adguard.mobile.multikit.common.ui.extension.o.m(scrollView, view, view2, view3, value, value2, value3, value4);
    }

    public static void d(android.widget.ScrollView scrollView, android.view.View view, boolean flag) {
        com.adguard.mobile.multikit.common.ui.extension.o.j(scrollView, view, flag);
    }

    public static void e(android.widget.ScrollView scrollView, android.view.View view, boolean flag) {
        com.adguard.mobile.multikit.common.ui.extension.o.i(scrollView, view, flag);
    }

    public static final void f(android.view.View view, int[] directions) {
        kotlin.jvm.internal.p.f((Object) view, "<this>");
        kotlin.jvm.internal.p.f((Object) directions, "directions");
        com.adguard.mobile.multikit.common.ui.extension.j item = new com.adguard.mobile.multikit.common.ui.extension.j(directions);
        view.setOnKeyListener((android.view.View.OnKeyListener) item);
    }

    public static final boolean g(int[] array, android.view.View view, int value, android.view.KeyEvent keyEvent) {
        kotlin.jvm.internal.p.f((Object) array, "$directions");
        boolean flag = n6.i.B(array, value);
        if (!flag) {
            return false;
        }
        view.clearFocus();
        return true;
    }

    public static final void h(android.widget.ScrollView scrollView, android.view.View view, android.view.View view2) {
        kotlin.jvm.internal.p.f((Object) scrollView, "<this>");
        if (view == null) {
            if (view2 == null) {
                return;
            }
            com.adguard.mobile.multikit.common.ui.extension.l item = new com.adguard.mobile.multikit.common.ui.extension.l(scrollView);
            view2.setOnFocusChangeListener((android.view.View.OnFocusChangeListener) item);
            return;
        }
        com.adguard.mobile.multikit.common.ui.extension.k item2 = new com.adguard.mobile.multikit.common.ui.extension.k(scrollView);
        view.setOnFocusChangeListener((android.view.View.OnFocusChangeListener) item2);
        if (view2 == null) {
            return;
        }
        com.adguard.mobile.multikit.common.ui.extension.l item3 = new com.adguard.mobile.multikit.common.ui.extension.l(scrollView);
        view2.setOnFocusChangeListener((android.view.View.OnFocusChangeListener) item3);
    }

    public static final void i(android.widget.ScrollView scrollView, android.view.View view, boolean flag) {
        kotlin.jvm.internal.p.f((Object) scrollView, "$this_setupScrollFinishHelper");
        if (!flag) {
            return;
        }
        scrollView.smoothScrollTo(0, 0);
    }

    public static final void j(android.widget.ScrollView scrollView, android.view.View view, boolean flag) {
        kotlin.jvm.internal.p.f((Object) scrollView, "$this_setupScrollFinishHelper");
        if (!flag) {
            return;
        }
        int value = ((android.view.View) scrollView).getHeight();
        scrollView.smoothScrollTo(0, value);
    }

    public static final void k(android.widget.ScrollView scrollView, android.view.View view, android.view.View view2) {
        kotlin.jvm.internal.p.f((Object) scrollView, "<this>");
        android.view.ViewTreeObserver viewTreeObserver = ((android.view.View) scrollView).getViewTreeObserver();
        com.adguard.mobile.multikit.common.ui.extension.m item = new com.adguard.mobile.multikit.common.ui.extension.m(scrollView, view, view2);
        viewTreeObserver.addOnGlobalLayoutListener((android.view.ViewTreeObserver.OnGlobalLayoutListener) item);
        com.adguard.mobile.multikit.common.ui.extension.n item2 = new com.adguard.mobile.multikit.common.ui.extension.n(scrollView, view, view2);
        ((android.view.View) scrollView).setOnScrollChangeListener((android.view.View.OnScrollChangeListener) item2);
    }

    public static final void l(android.widget.ScrollView scrollView, android.view.View view, android.view.View view2) {
        kotlin.jvm.internal.p.f((Object) scrollView, "$this_setupTopAndBottomShadow");
        com.adguard.mobile.multikit.common.ui.extension.o.n(scrollView, view, view2);
    }

    public static final void m(android.widget.ScrollView scrollView, android.view.View view, android.view.View view2, android.view.View view3, int value, int value2, int value3, int value4) {
        kotlin.jvm.internal.p.f((Object) scrollView, "$this_setupTopAndBottomShadow");
        com.adguard.mobile.multikit.common.ui.extension.o.n(scrollView, view, view2);
    }

    public static final void n(android.widget.ScrollView scrollView, android.view.View view, android.view.View view2) {
        boolean flag = ((android.view.View) scrollView).canScrollVertically(1);
        if (!flag) {
            boolean flag2 = ((android.view.View) scrollView).canScrollVertically(1);
            if (!flag2) {
                boolean flag3 = ((android.view.View) scrollView).canScrollVertically(-1);
                if (!flag3) {
                    if (view != null) {
                        view.setVisibility(4);
                        if (view2 != null) {
                            view2.setVisibility(4);
                            return;
                        }
                        return;
                    }
                    if (view2 != null) {
                        view2.setVisibility(4);
                        return;
                    }
                    return;
                }
                if (view != null) {
                    view.setVisibility(0);
                    if (view2 != null) {
                        view2.setVisibility(4);
                        return;
                    }
                    return;
                }
                if (view2 != null) {
                    view2.setVisibility(4);
                    return;
                }
                return;
            }
            if (view != null) {
                view.setVisibility(4);
                if (view2 != null) {
                    view2.setVisibility(0);
                    return;
                }
                return;
            }
            if (view2 != null) {
                view2.setVisibility(0);
                return;
            }
            return;
        }
        boolean flag4 = ((android.view.View) scrollView).canScrollVertically(-1);
        if (!flag4) {
            boolean flag5 = ((android.view.View) scrollView).canScrollVertically(1);
            if (!flag5) {
                boolean flag6 = ((android.view.View) scrollView).canScrollVertically(-1);
                if (!flag6) {
                    if (view != null) {
                        view.setVisibility(4);
                        if (view2 != null) {
                            view2.setVisibility(4);
                            return;
                        }
                        return;
                    }
                    if (view2 != null) {
                        view2.setVisibility(4);
                        return;
                    }
                    return;
                }
                if (view != null) {
                    view.setVisibility(0);
                    if (view2 != null) {
                        view2.setVisibility(4);
                        return;
                    }
                    return;
                }
                if (view2 != null) {
                    view2.setVisibility(4);
                    return;
                }
                return;
            }
            if (view != null) {
                view.setVisibility(4);
                if (view2 != null) {
                    view2.setVisibility(0);
                    return;
                }
                return;
            }
            if (view2 != null) {
                view2.setVisibility(0);
                return;
            }
            return;
        }
        if (view != null) {
            view.setVisibility(0);
            if (view2 != null) {
                view2.setVisibility(0);
                return;
            }
            return;
        }
        if (view2 != null) {
            view2.setVisibility(0);
            return;
        }
    }
}
