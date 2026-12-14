package p4;

/** EndDivImageWrapper.kt */
public final class i implements j4.b {
    public static final p4.i$a q;
    public final p4.g e;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final android.graphics.drawable.Drawable m;
    public final B6.a n;
    public android.view.View o;
    public Boolean p;

    static {
        p4.i$a item = new p4.i$a((kotlin.jvm.internal.h) null);
        q = item;
    }

    public i(p4.g item, int value, int value2, int value3, int value4, android.graphics.drawable.Drawable drawable, kotlin.jvm.functions.Function1 function1, B6.a item2) {
        this.e = item;
        this.i = value;
        this.j = value2;
        this.k = value3;
        this.l = value4;
        this.m = drawable;
        this.n = item2;
        this.c(function1);
        this.f(function1);
    }

    public i(p4.g item, int value, int value2, int value3, int value4, android.graphics.drawable.Drawable drawable, kotlin.jvm.functions.Function1 function1, B6.a item2, kotlin.jvm.internal.h item3) {
        this(item, value, value2, value3, value4, drawable, function1, item2);
    }

    public static void a(B6.a item, android.view.View view) {
        p4.i.k(item, view);
    }

    public static final void k(B6.a item, android.view.View view) {
        kotlin.jvm.internal.p.f((Object) item, "$listener");
        item.invoke();
    }

    public final void b(boolean flag, boolean flag2) {
        p4.g item = this.e;
        if (item == null) {
            return;
        }
        ((p4.d) item).f(flag, flag2);
    }

    public final void c(kotlin.jvm.functions.Function1 function1) {
        int value = l2.e.d0;
        Integer integer = Integer.valueOf(value);
        Object object = function1.invoke((Object) integer);
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return;
        }
        int value2 = this.j;
        int value3 = this.i;
        int value4 = this.k;
        T3.a.e(view, 0, value3, value2, value4, 0, 0, 0, 0, 241, (Object) null);
        int value5 = this.l;
        if (value5 == 0) {
            return;
        }
        view.setBackgroundColor(value5);
    }

    public void d(android.graphics.drawable.Drawable drawable, boolean flag) {
        p4.g item = this.e;
        if (item == null) {
            return;
        }
        item.d(drawable, flag);
    }

    public void e(int value, boolean flag) {
        p4.g item = this.e;
        if (item == null) {
            return;
        }
        item.e(value, flag);
    }

    public final void f(kotlin.jvm.functions.Function1 function1) {
        int value = l2.e.l;
        Integer integer = Integer.valueOf(value);
        Object object = function1.invoke((Object) integer);
        android.view.View view = (android.view.View) object;
        if (view == null) {
            this.o = null;
            return;
        }
        android.graphics.drawable.Drawable drawable = this.m;
        if (drawable == null) {
            this.o = view;
            return;
        }
        view.setBackground(drawable);
        this.o = view;
    }

    public void g(boolean flag) {
        Boolean item = this.p;
        if (item != null) {
            p4.g item2 = this.e;
            if (item2 == null) {
                return;
            }
            ((p4.d) item2).q(flag);
            return;
        }
        android.view.View view = this.o;
        if (view != null) {
            view.setEnabled(flag);
            p4.g item3 = this.e;
            if (item3 == null) {
                return;
            }
            ((p4.d) item3).q(flag);
            return;
        }
        p4.g item4 = this.e;
        if (item4 == null) {
            return;
        }
        ((p4.d) item4).q(flag);
    }

    public void h(int value) {
        p4.g item = this.e;
        if (item == null) {
            return;
        }
        item.F(value);
    }

    public void i(android.graphics.drawable.Drawable drawable) {
        p4.g item = this.e;
        if (item == null) {
            return;
        }
        item.G(drawable);
    }

    public void j(B6.a listener) {
        kotlin.jvm.internal.p.f((Object) listener, "listener");
        android.view.View view = this.o;
        if (view == null) {
            return;
        }
        p4.h item = new p4.h(listener);
        view.setOnClickListener((android.view.View.OnClickListener) item);
    }

    public void l(Boolean item) {
        this.p = item;
        android.view.View view = this.o;
        if (view != null) {
            if (item == null) {
                B6.a item2 = this.n;
                Object object = item2.invoke();
                Boolean item3 = (Boolean) object;
                boolean flag = item3.booleanValue();
                view.setEnabled(flag);
                p4.g item4 = this.e;
                if (item4 == null) {
                    return;
                }
                item4.J(item);
                return;
            }
            boolean flag2 = item.booleanValue();
            view.setEnabled(flag2);
            p4.g item5 = this.e;
            if (item5 == null) {
                return;
            }
            item5.J(item);
            return;
        }
        p4.g item6 = this.e;
        if (item6 == null) {
            return;
        }
        item6.J(item);
    }

    public void m(boolean flag) {
        p4.g item = this.e;
        if (item == null) {
            return;
        }
        item.K(flag);
    }

    public void n(boolean flag) {
        p4.g item = this.e;
        if (item == null) {
            return;
        }
        item.L(flag);
    }

    public void o(U3.a colorStrategy) {
        kotlin.jvm.internal.p.f((Object) colorStrategy, "colorStrategy");
        p4.g item = this.e;
        if (item == null) {
            return;
        }
        item.M(colorStrategy);
    }

    public void p(int value) {
        p4.g item = this.e;
        if (item == null) {
            return;
        }
        item.N(value);
    }

    public void q(int value) {
        android.view.View view = this.o;
        if (view == null) {
            return;
        }
        android.content.Context context = view.getContext();
        String text = context.getString(value);
        view.setContentDescription((CharSequence) text);
    }

    public void r(String text) {
        android.view.View view = this.o;
        if (view != null) {
            view.setContentDescription((CharSequence) text);
            return;
        }
    }
}
