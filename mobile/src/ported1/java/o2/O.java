package o2;
import y4.b;
import v3.d;
import t7.a;
import o2.z0;
import o2.o;
import o2.O$v;
import o2.O$u;
import o2.O$t;
import o2.O$s;
import o2.O$r;
import o2.O$q;
import o2.O$p;
import o2.O$o;
import o2.O$n;
import o2.O$m;
import o2.O$l;
import o2.O$k;
import o2.O$j;
import o2.O$i;
import o2.O$h;
import o2.O$g;
import o2.O$f;
import o2.O$d;
import o2.O$c;
import o2.O$b;
import o2.O$a;
import m3.P;
import m3.N;
import m3.L;
import e7.h;
import e7.g;
import e.l;
import C4.i;
import C4.c;

/** LowLevelSettingActions.kt */
public final class O {
    public static final o2.O a;
    public static final g b;

    static {
        o2.O item = new o2.O();
        a = item;
        d item2 = d.a;
        O$v item3 = new O$v((String) null);
        g item4 = h.b((a) item3);
        b = item4;
    }

    public O() {}

    public static final void a(o2.O item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT, O$c item2) {
        item.e(constructLEIT, item2);
    }

    public static final N b(o2.O item) {
        return item.f();
    }

    public static final void c(o2.O item, String text, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function12, C5.c item2, b item3, a item4, android.content.Context context) {
        item.l(text, function1, function12, item2, item3, item4, context);
    }

    public static O$b j(o2.O item, int value, Integer integer, kotlin.jvm.functions.Function1 function1, int value2, Object object) {
        int value3 = (value2 & 2);
        if (value3 == 0) {
            return item.i(value, integer, function1);
        }
        return item.i(value, (Integer) null, function1);
    }

    public static void o(o2.O item, z0 item2, String text, boolean flag, boolean flag2, kotlin.jvm.functions.Function1 function1, a item3, android.view.View view, int value, Object object) {
        int value2 = (value & 64);
        if (value2 == 0) {
            item.n(item2, text, flag, flag2, function1, item3, view);
            return;
        }
        item.n(item2, text, flag, flag2, function1, item3, (android.view.View) null);
    }

    public final O$b d(int value, kotlin.jvm.functions.Function1 isValidated) {
        kotlin.jvm.internal.p.g((Object) isValidated, "isValidated");
        O$c item = O$c.OneLine;
        int value2 = l.cn;
        Integer integer = Integer.valueOf(value);
        O$f item2 = O$f.e;
        O$g item3 = O$g.e;
        O$h item4 = new O$h(isValidated);
        O$b item5 = new O$b(item, value2, integer, (Integer) null, (kotlin.jvm.functions.Function1) item2, (kotlin.jvm.functions.Function1) item3, (kotlin.jvm.functions.Function1) item4, 8, (kotlin.jvm.internal.h) null);
        return item5;
    }

    public final void e(com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT, O$c item) {
        int[] array = O$d.a;
        int value = ((Enum) item).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            constructLEIT.setInputType(2);
            constructLEIT.setSingleLine(true);
            return;
        }
        if (value2 == 2) {
            constructLEIT.setInputType(1);
            constructLEIT.setSingleLine(true);
            return;
        }
        if (value2 != 3) {
            e7.l item2 = new e7.l();
            throw item2;
        }
        constructLEIT.setInputType(0x20001);
        W4.c.c(constructLEIT);
        constructLEIT.setSingleLine(false);
    }

    public final N f() {
        g item = o2.O.b;
        Object object = item.getValue();
        return (N) object;
    }

    public final O$b g(int value, Integer integer, kotlin.jvm.functions.Function1 isValidated) {
        kotlin.jvm.internal.p.g((Object) isValidated, "isValidated");
        O$c item = O$c.Number;
        O$i item2 = O$i.e;
        O$j item3 = O$j.e;
        O$k item4 = new O$k(isValidated);
        O$b item5 = new O$b(item, value, (Integer) null, integer, (kotlin.jvm.functions.Function1) item2, (kotlin.jvm.functions.Function1) item3, (kotlin.jvm.functions.Function1) item4, 4, (kotlin.jvm.internal.h) null);
        return item5;
    }

    public final O$b h(int value, Integer integer, kotlin.jvm.functions.Function1 write) {
        kotlin.jvm.internal.p.g((Object) write, "write");
        O$c item = O$c.MultiLine;
        O$l item2 = O$l.e;
        O$m item3 = O$m.e;
        O$n item4 = new O$n(write);
        O$b item5 = new O$b(item, value, integer, (Integer) null, (kotlin.jvm.functions.Function1) item2, (kotlin.jvm.functions.Function1) item3, (kotlin.jvm.functions.Function1) item4, 8, (kotlin.jvm.internal.h) null);
        return item5;
    }

    public final O$b i(int value, Integer integer, kotlin.jvm.functions.Function1 isValidated) {
        kotlin.jvm.internal.p.g((Object) isValidated, "isValidated");
        O$c item = O$c.Number;
        O$o item2 = O$o.e;
        O$p item3 = O$p.e;
        O$q item4 = new O$q(isValidated);
        O$b item5 = new O$b(item, value, (Integer) null, integer, (kotlin.jvm.functions.Function1) item2, (kotlin.jvm.functions.Function1) item3, (kotlin.jvm.functions.Function1) item4, 4, (kotlin.jvm.internal.h) null);
        return item5;
    }

    public final O$b k(Y0.c manager) {
        kotlin.jvm.internal.p.g((Object) manager, "manager");
        int value = l.jn;
        int value2 = l.kn;
        Integer integer = Integer.valueOf(value2);
        O$r item = new O$r(manager);
        return this.h(value, integer, (kotlin.jvm.functions.Function1) item);
    }

    public final void l(String text, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function12, C5.c item, b item2, a item3, android.content.Context context) {
        Object object = function1.invoke((Object) text);
        o item4 = o.a;
        L item5 = item4.b();
        O$s item6 = new O$s(function12, object, item3, item2, item, context);
        ((P) item5).d((a) item6);
    }

    public final void m(z0 item, O$b item2, int value, int value2, O$a item3, Object object, android.view.View view, a item4) {
        kotlin.jvm.internal.p.g((Object) item, "host");
        kotlin.jvm.internal.p.g((Object) item2, "spec");
        kotlin.jvm.internal.p.g((Object) item3, "notes");
        android.app.Activity activity = item.k();
        if (activity != null) {
            android.view.View view2 = item.i();
            if (view2 != null) {
                if (view != null) {
                    O$t item5 = new O$t(value, value2, item2, item3, object, item4, activity);
                    c.b(activity, "Low-Level settings dialog with editable view", (y4.f) null, view, (kotlin.jvm.functions.Function1) item5, 4, (Object) null);
                    return;
                }
                O$t item6 = new O$t(value, value2, item2, item3, object, item4, activity);
                c.b(activity, "Low-Level settings dialog with editable view", (y4.f) null, view2, (kotlin.jvm.functions.Function1) item6, 4, (Object) null);
                return;
            }
            return;
        }
    }

    public final void n(z0 item, String text, boolean flag, boolean flag2, kotlin.jvm.functions.Function1 function1, a item2, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) item, "host");
        kotlin.jvm.internal.p.g((Object) text, "privacyUrl");
        kotlin.jvm.internal.p.g((Object) function1, "readPermissions");
        kotlin.jvm.internal.p.g((Object) item2, "enableDetection");
        android.app.Activity activity = item.k();
        if (activity != null) {
            android.view.View view2 = item.i();
            if (view2 != null) {
                if (view != null) {
                    O$u item3 = new O$u(flag, flag2, function1, item2, text, activity);
                    i.b(activity, "Show permission dialog for Samsung Pay detection", (y4.f) null, view, (kotlin.jvm.functions.Function1) item3, 4, (Object) null);
                    return;
                }
                O$u item4 = new O$u(flag, flag2, function1, item2, text, activity);
                i.b(activity, "Show permission dialog for Samsung Pay detection", (y4.f) null, view2, (kotlin.jvm.functions.Function1) item4, 4, (Object) null);
                return;
            }
            return;
        }
    }
}
