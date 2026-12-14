package D2;

/** ThemeSymbiote.kt */
public final class j extends T4.a {
    public static final D2.j$a d;
    public static final C3.a e;
    public final m3.e a;
    public final D2.a b;
    public int c;

    static {
        D2.j$a item = new D2.j$a((kotlin.jvm.internal.h) null);
        d = item;
        C3.q item2 = C3.q.a;
        Class type = D2.j.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        C3.n item3 = item2.b(kClass);
        C3.a item4 = new C3.a(item3);
        e = item4;
    }

    public j(m3.e bus, D2.a themeResolver) {
        super();
        kotlin.jvm.internal.p.g((Object) bus, "bus");
        kotlin.jvm.internal.p.g((Object) themeResolver, "themeResolver");
        this.a = bus;
        this.b = themeResolver;
    }

    public static final int h(D2.j item) {
        return item.c;
    }

    public T4.a$b e(T4.d activity, android.os.Bundle bundle) {
        kotlin.jvm.internal.p.g((Object) activity, "activity");
        D2.a item = this.b;
        D2.f item2 = item.a();
        int value = item2.b();
        this.c = value;
        ((androidx.appcompat.app.AppCompatActivity) activity).setTheme(value);
        int value2 = item2.b();
        D2.k.a((android.content.Context) activity, value2);
        Integer integer = item2.a();
        if (integer == null) {
            T4.a$b$b item3 = T4.a$b$b.a;
            return item3;
        }
        boolean flag = com.google.android.material.color.DynamicColors.isDynamicColorAvailable();
        if (!flag) {
            T4.a$b$b item4 = T4.a$b$b.a;
            return item4;
        }
        com.google.android.material.color.DynamicColorsOptions$Builder builder = new com.google.android.material.color.DynamicColorsOptions$Builder();
        Integer integer2 = item2.a();
        int value3 = integer2.intValue();
        com.google.android.material.color.DynamicColorsOptions$Builder builder2 = builder.setThemeOverlay(value3);
        com.google.android.material.color.DynamicColorsOptions dynamicColorsOptions = builder2.build();
        kotlin.jvm.internal.p.f((Object) dynamicColorsOptions, "build(...)");
        com.google.android.material.color.DynamicColors.applyToActivityIfAvailable((android.app.Activity) activity, dynamicColorsOptions);
        T4.a$b$b item5 = T4.a$b$b.a;
        return item5;
    }

    public void g(T4.d activity) {
        kotlin.jvm.internal.p.g((Object) activity, "activity");
        D2.a item = this.b;
        D2.f item2 = item.a();
        int value = item2.b();
        int value2 = this.c;
        if (value == value2) {
            C3.a item3 = D2.j.e;
            D2.j$c item4 = D2.j$c.e;
            item3.o((t7.a) item4);
            android.content.Intent intent = ((android.app.Activity) activity).getIntent();
            if (intent == null) {
                return;
            }
            boolean flag = intent.hasExtra("need_send_event");
            if (flag != true) {
                return;
            }
            m3.e item5 = this.a;
            D2.i item6 = D2.i.a;
            Class type = D2.i.class;
            kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
            item5.a((Object) kClass, (Object) item6);
            return;
        }
        C3.a item7 = D2.j.e;
        D2.j$b item8 = new D2.j$b(value, this, activity);
        item7.o((t7.a) item8);
        this.i((android.app.Activity) activity, value);
        android.content.Intent intent2 = ((android.app.Activity) activity).getIntent();
        if (intent2 == null) {
            return;
        }
        boolean flag2 = intent2.hasExtra("need_send_event");
        if (flag2 != true) {
            return;
        }
        m3.e item9 = this.a;
        D2.i item10 = D2.i.a;
        Class type2 = D2.i.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        item9.a((Object) kClass2, (Object) item10);
    }

    public final void i(android.app.Activity activity, int value) {
        D2.k.a((android.content.Context) activity, value);
        activity.recreate();
    }
}
