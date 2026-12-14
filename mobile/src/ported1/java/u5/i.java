package u5;

/** EndDivImageWrapper.kt */
public final class i implements p5.d {
    public static final u5.i$a q;
    public final u5.g e;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final android.graphics.drawable.Drawable m;
    public final t7.a n;
    public android.view.View o;
    public Boolean p;

    static {
        u5.i$a item = new u5.i$a((kotlin.jvm.internal.h) null);
        q = item;
    }

    public i(u5.g item, int value, int value2, int value3, int value4, android.graphics.drawable.Drawable drawable, kotlin.jvm.functions.Function1 function1, t7.a item2) {
        this.e = item;
        this.i = value;
        this.j = value2;
        this.k = value3;
        this.l = value4;
        this.m = drawable;
        this.n = item2;
        this.c(function1);
        this.d(function1);
    }

    public i(u5.g item, int value, int value2, int value3, int value4, android.graphics.drawable.Drawable drawable, kotlin.jvm.functions.Function1 function1, t7.a item2, kotlin.jvm.internal.h item3) {
        this(item, value, value2, value3, value4, drawable, function1, item2);
    }

    public static void a(t7.a item, android.view.View view) {
        u5.i.k(item, view);
    }

    private final void c(kotlin.jvm.functions.Function1 function1) {
        int value = i3.f.e0;
        Integer integer = Integer.valueOf(value);
        Object object = function1.invoke((Object) integer);
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return;
        }
        int value2 = this.j;
        int value3 = this.i;
        int value4 = this.k;
        W4.a.e(view, 0, value3, value2, value4, 0, 0, 0, 0, 241, (Object) null);
        int value5 = this.l;
        if (value5 == 0) {
            return;
        }
        view.setBackgroundColor(value5);
    }

    private final void d(kotlin.jvm.functions.Function1 function1) {
        int value = i3.f.k;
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

    public static final void k(t7.a item, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) item, "$listener");
        item.invoke();
    }

    public final void b(boolean flag, boolean flag2) {
        u5.g item = this.e;
        if (item == null) {
            return;
        }
        ((u5.d) item).k(flag, flag2);
    }

    public void e(boolean flag) {
        Boolean item = this.p;
        if (item != null) {
            u5.g item2 = this.e;
            if (item2 == null) {
                return;
            }
            ((u5.d) item2).w(flag);
            return;
        }
        android.view.View view = this.o;
        if (view != null) {
            view.setEnabled(flag);
            u5.g item3 = this.e;
            if (item3 == null) {
                return;
            }
            ((u5.d) item3).w(flag);
            return;
        }
        u5.g item4 = this.e;
        if (item4 == null) {
            return;
        }
        ((u5.d) item4).w(flag);
    }

    public void f(int value) {
        u5.g item = this.e;
        if (item == null) {
            return;
        }
        item.L(value);
    }

    public void g(android.graphics.drawable.Drawable drawable) {
        u5.g item = this.e;
        if (item == null) {
            return;
        }
        item.M(drawable);
    }

    public void h(android.graphics.drawable.Drawable drawable, boolean flag) {
        u5.g item = this.e;
        if (item == null) {
            return;
        }
        item.h(drawable, flag);
    }

    public void i(t7.a listener) {
        kotlin.jvm.internal.p.g((Object) listener, "listener");
        android.view.View view = this.o;
        if (view == null) {
            return;
        }
        u5.h item = new u5.h(listener);
        view.setOnClickListener((android.view.View.OnClickListener) item);
    }

    public void j(int value, boolean flag) {
        u5.g item = this.e;
        if (item == null) {
            return;
        }
        item.j(value, flag);
    }

    public void l(Boolean item) {
        this.p = item;
        android.view.View view = this.o;
        if (view != null) {
            if (item == null) {
                t7.a item2 = this.n;
                Object object = item2.invoke();
                Boolean item3 = (Boolean) object;
                boolean flag = item3.booleanValue();
                view.setEnabled(flag);
                u5.g item4 = this.e;
                if (item4 == null) {
                    return;
                }
                item4.P(item);
                return;
            }
            boolean flag2 = item.booleanValue();
            view.setEnabled(flag2);
            u5.g item5 = this.e;
            if (item5 == null) {
                return;
            }
            item5.P(item);
            return;
        }
        u5.g item6 = this.e;
        if (item6 == null) {
            return;
        }
        item6.P(item);
    }

    public void m(boolean flag) {
        u5.g item = this.e;
        if (item == null) {
            return;
        }
        item.Q(flag);
    }

    public void n(boolean flag) {
        u5.g item = this.e;
        if (item == null) {
            return;
        }
        item.R(flag);
    }

    public void o(X4.a colorStrategy) {
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        u5.g item = this.e;
        if (item == null) {
            return;
        }
        item.S(colorStrategy);
    }

    public void p(int value) {
        android.view.View view = this.o;
        if (view == null) {
            return;
        }
        android.content.Context context = view.getContext();
        String text = context.getString(value);
        view.setContentDescription((CharSequence) text);
    }

    public void q(String text) {
        android.view.View view = this.o;
        if (view != null) {
            view.setContentDescription((CharSequence) text);
            return;
        }
    }

    public void setEndIconVisibility(int value) {
        u5.g item = this.e;
        if (item == null) {
            return;
        }
        item.setEndIconVisibility(value);
    }
}
