package lowered.L4;

/** L4.e */
public final class e {
    /** Landroid/view/View; */
    public Object a;
    public int b;
    /** Ljava/util/HashMap; */
    public Object c;
    /** Ljava/lang/Integer; */
    public Object d;

    /** <init>(Landroid/view/View;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = "anchor";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.L4.e) self).a = arg1;
        ((api.L4.e) self).b = arg2;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.L4.e) self).c = arg1;
        return;
    }

    /** a(LL4/c;Landroid/view/MenuItem;)Z */
    public static int a(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.L4.e.e(arg1, arg2);
        return iA0;
    }

    /** e(LL4/c;Landroid/view/MenuItem;)Z */
    public static int e(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$item";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "it";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    arg1 = ((api.L4.c) arg1).c();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.t7.a) arg1).invoke();
                case 2:
                    iA0 = 1;
                    return iA0;
            }
        }
    }

    /** b(Landroid/content/Context;)I */
    public static int b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L4.e) self).d;
                    i1 = 1;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.java.lang.Integer) o0).intValue();
                    block = 10; continue;
                case 2:
                    o0 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o0).$init();
                    arg1 = ((api.android.content.Context) arg1).getTheme();
                    i2 = api.i3.b.a1;
                    iA1 = ((api.android.content.res.Resources$Theme) arg1).resolveAttribute(i2, o0, i1);
                    i2 = 0;
                    o2 = null;
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = o2;
                case 5:
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    iA1 = ((api.android.util.TypedValue) o0).data;
                    o2 = api.java.lang.Integer.valueOf(iA1);
                case 7:
                    if (o2 == null) { block = 9; continue; }
                case 8:
                    iA1 = ((api.java.lang.Integer) o2).intValue();
                    block = 10; continue;
                case 9:
                    iA1 = 0;
                    arg1 = null;
                case 10:
                    i0 = 0x800005;
                    if (iA1 == 0) { block = 14; continue; }
                case 11:
                    if (iA1 == i1) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i0 = 0x800003;
                case 14:
                    return i0;
            }
        }
    }

    /** c(ILkotlin/jvm/functions/Function1;)V */
    public static void c(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = "itemBlock";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.L4.c.$allocate();
        ((api.L4.c) o0).$init(arg1);
        ((api.kotlin.jvm.functions.Function1) arg2).invoke(o0);
        oA1 = api.java.lang.Integer.valueOf(arg1);
        arg2 = ((api.L4.e) self).c;
        ((api.java.util.Map) arg2).put(oA1, o0);
        return;
    }

    /** d()LL4/b; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L4.e) self).a;
                    o0 = ((api.android.view.View) o0).getContext();
                    o1 = "getContext(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    i2 = api.i3.b.S;
                    o0 = api.y3.l.a(o0, i2);
                    o2 = ((api.L4.e) self).a;
                    o2 = ((api.android.view.View) o2).getContext();
                    api.kotlin.jvm.internal.p.f(o2, o1);
                    i1 = api.i3.b.Q;
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.e.e(o0, o2, i1);
                    o1 = api.androidx.appcompat.widget.PopupMenu.$allocate();
                    o2 = ((api.L4.e) self).a;
                    ((api.androidx.appcompat.widget.PopupMenu) o1).$init(o0, o2);
                    i2 = ((api.L4.e) self).b;
                    ((api.androidx.appcompat.widget.PopupMenu) o1).inflate(i2);
                    i0 = ((api.L4.e) self).b(o0);
                    ((api.androidx.appcompat.widget.PopupMenu) o1).setGravity(i0);
                    i0 = 1;
                    ((api.androidx.appcompat.widget.PopupMenu) o1).setForceShowIcon(i0);
                    o0 = ((api.L4.e) self).c;
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 13; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    i3 = ((api.java.lang.Number) o3).intValue();
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.L4.c.class);
                    o4 = ((api.androidx.appcompat.widget.PopupMenu) o1).getMenu();
                    o3 = ((api.android.view.Menu) o4).findItem(i3);
                    if (o3 == null) { block = 1; continue; }
                case 3:
                    api.kotlin.jvm.internal.p.d(o3);
                    o4 = api.L4.d.$allocate();
                    ((api.L4.d) o4).$init(o2);
                    ((api.android.view.MenuItem) o3).setOnMenuItemClickListener(o4);
                    o4 = ((api.L4.c) o2).e();
                    if (o4 == null) { block = 5; continue; }
                case 4:
                    ((api.android.view.MenuItem) o3).setTitle(o4);
                case 5:
                    o4 = ((api.L4.c) o2).b();
                    if (o4 == null) { block = 7; continue; }
                case 6:
                    ((api.android.view.MenuItem) o3).setIcon(o4);
                case 7:
                    o4 = ((api.L4.c) o2).a();
                    if (o4 == null) { block = 12; continue; }
                case 8:
                    i4 = ((api.java.lang.Number) o4).intValue();
                    o5 = api.android.text.SpannableString.$allocate();
                    o6 = ((api.android.view.MenuItem) o3).getTitle();
                    ((api.android.text.SpannableString) o5).$init(o6);
                    o6 = api.android.text.style.ForegroundColorSpan.$allocate();
                    ((api.android.text.style.ForegroundColorSpan) o6).$init(i4);
                    o4 = ((api.android.view.MenuItem) o3).getTitle();
                    i7 = 0;
                    o7 = null;
                    if (o4 == null) { block = 10; continue; }
                case 9:
                    i4 = ((api.java.lang.CharSequence) o4).length();
                    block = 11; continue;
                case 10:
                    i4 = i7;
                case 11:
                    ((api.android.text.SpannableString) o5).setSpan(o6, i7, i4, i7);
                    ((api.android.view.MenuItem) o3).setTitle(o5);
                case 12:
                    i2 = ((api.L4.c) o2).d();
                    ((api.android.view.MenuItem) o3).setVisible(i2);
                    block = 1; continue;
                case 13:
                    o0 = api.L4.a.$allocate();
                    ((api.L4.a) o0).$init(o1);
                    return o0;
            }
        }
    }

    /** f(Ljava/lang/Integer;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        ((api.L4.e) self).d = arg1;
        return;
    }
}
