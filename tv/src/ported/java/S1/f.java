package S1;

/** ThemeSymbiote.kt */
public final class f extends Q3.a {
    public static final S1.f$a d;
    public static final F2.a e;
    public final p2.e a;
    public final S1.a b;
    public int c;

    static {
        S1.f$a item = new S1.f$a((kotlin.jvm.internal.h) null);
        d = item;
        F2.q item2 = F2.q.a;
        Class type = S1.f.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        F2.a item4 = new F2.a(item3);
        e = item4;
    }

    public f(p2.e bus, S1.a themeResolver) {
        super();
        kotlin.jvm.internal.p.f((Object) bus, "bus");
        kotlin.jvm.internal.p.f((Object) themeResolver, "themeResolver");
        this.a = bus;
        this.b = themeResolver;
    }

    public static final int h(S1.f item) {
        return item.c;
    }

    public Q3.a$b e(Q3.d activity, android.os.Bundle bundle) {
        kotlin.jvm.internal.p.f((Object) activity, "activity");
        S1.a item = this.b;
        S1.b item2 = item.a();
        int value = item2.b();
        this.c = value;
        ((androidx.appcompat.app.AppCompatActivity) activity).setTheme(value);
        int value2 = item2.b();
        S1.g.a((android.content.Context) activity, value2);
        Integer integer = item2.a();
        if (integer == null) {
            Q3.a$b$b item3 = Q3.a$b$b.a;
            return item3;
        }
        boolean flag = com.google.android.material.color.DynamicColors.isDynamicColorAvailable();
        if (!flag) {
            Q3.a$b$b item4 = Q3.a$b$b.a;
            return item4;
        }
        com.google.android.material.color.DynamicColorsOptions$Builder builder = new com.google.android.material.color.DynamicColorsOptions$Builder();
        Integer integer2 = item2.a();
        int value3 = integer2.intValue();
        com.google.android.material.color.DynamicColorsOptions$Builder builder2 = builder.setThemeOverlay(value3);
        com.google.android.material.color.DynamicColorsOptions dynamicColorsOptions = builder2.build();
        kotlin.jvm.internal.p.e((Object) dynamicColorsOptions, "build(...)");
        com.google.android.material.color.DynamicColors.applyToActivityIfAvailable((android.app.Activity) activity, dynamicColorsOptions);
        Q3.a$b$b item5 = Q3.a$b$b.a;
        return item5;
    }

    public void g(Q3.d activity) {
        kotlin.jvm.internal.p.f((Object) activity, "activity");
        S1.a item = this.b;
        S1.b item2 = item.a();
        int value = item2.b();
        int value2 = this.c;
        if (value == value2) {
            F2.a item3 = S1.f.e;
            S1.f$c item4 = S1.f$c.e;
            item3.v((B6.a) item4);
            android.content.Intent intent = ((android.app.Activity) activity).getIntent();
            if (intent == null) {
                return;
            }
            boolean flag = intent.hasExtra("need_send_event");
            if (flag != true) {
                return;
            }
            p2.e item5 = this.a;
            S1.e item6 = S1.e.a;
            Class type = S1.e.class;
            kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
            item5.b((Object) kClass, (Object) item6);
            return;
        }
        F2.a item7 = S1.f.e;
        S1.f$b item8 = new S1.f$b(value, this, activity);
        item7.v((B6.a) item8);
        this.i((android.app.Activity) activity, value);
        android.content.Intent intent2 = ((android.app.Activity) activity).getIntent();
        if (intent2 == null) {
            return;
        }
        boolean flag2 = intent2.hasExtra("need_send_event");
        if (flag2 != true) {
            return;
        }
        p2.e item9 = this.a;
        S1.e item10 = S1.e.a;
        Class type2 = S1.e.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        item9.b((Object) kClass2, (Object) item10);
    }

    public final void i(android.app.Activity activity, int value) {
        S1.g.a((android.content.Context) activity, value);
        activity.recreate();
    }
}
