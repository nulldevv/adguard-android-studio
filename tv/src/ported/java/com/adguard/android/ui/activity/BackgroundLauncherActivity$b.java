package com.adguard.android.ui.activity;

/** BackgroundLauncherActivity.kt */
public final class BackgroundLauncherActivity$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.adguard.android.ui.activity.BackgroundLauncherActivity$b e;

    static {
        com.adguard.android.ui.activity.BackgroundLauncherActivity$b item = new com.adguard.android.ui.activity.BackgroundLauncherActivity$b();
        e = item;
    }

    public BackgroundLauncherActivity$b() {
        super(1);
    }

    public final Boolean a(Object event) {
        kotlin.jvm.internal.p.f(event, "event");
        boolean flag = event instanceof N0.j;
        if (!flag) {
            boolean flag2 = event instanceof N0.i;
            if (!flag2) {
                return Boolean.valueOf(false);
            }
            N0.i item = (N0.i) event;
            N0.i$d item2 = item.f();
            int[] array = com.adguard.android.ui.activity.BackgroundLauncherActivity$b$a.a;
            int value = ((Enum) item2).ordinal();
            int value2 = array[value];
            if (value2 == 1) {
                return Boolean.valueOf(true);
            }
            if (value2 == 2) {
                return Boolean.valueOf(true);
            }
            if (value2 == 3) {
                return Boolean.valueOf(true);
            }
            if (value2 == 4) {
                return Boolean.valueOf(false);
            }
            if (value2 != 5) {
                m6.l item3 = new m6.l();
                throw item3;
            }
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        Boolean item = this.a(object);
        return item;
    }
}
