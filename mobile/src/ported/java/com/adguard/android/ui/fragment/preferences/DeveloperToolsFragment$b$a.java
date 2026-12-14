package com.adguard.android.ui.fragment.preferences;
import t7.o;
import e7.n;
import e7.E;
import e.l;
import b2.l0;
import W1.j0;
import N4.e0$a;
import N4.P$b;

/** DeveloperToolsFragment.kt */
public final class DeveloperToolsFragment$b$a extends kotlin.jvm.internal.r implements o {
    public final int e;
    public final com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment i;
    public final com.adguard.android.storage.LogLevel j;
    public final kotlin.jvm.functions.Function1 k;

    public DeveloperToolsFragment$b$a(int value, com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment, com.adguard.android.storage.LogLevel logLevel, kotlin.jvm.functions.Function1 function1) {
        super(3);
        this.e = value;
        this.i = developerToolsFragment;
        this.j = logLevel;
        this.k = function1;
    }

    public static void a(kotlin.jvm.functions.Function1 function1, android.view.View view) {
        com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$b$a.c(function1, view);
    }

    private static final void c(kotlin.jvm.functions.Function1 function1, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) function1, "$payload");
        kotlin.jvm.internal.p.d((Object) view);
        function1.invoke((Object) view);
    }

    public final void b(e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI view, P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = this.e;
        view.setMiddleTitle(value);
        android.content.Context context = ((android.view.View) view).getContext();
        int value2 = l.qz;
        com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment = this.i;
        com.adguard.android.storage.LogLevel logLevel = this.j;
        n item3 = l0.a(logLevel);
        Object object = item3.c();
        Number number = (Number) object;
        int value3 = number.intValue();
        Object[] array = new Object[0];
        String text = com.adguard.mobile.multikit.common.ui.extension.i.e((androidx.fragment.app.Fragment) developerToolsFragment, value3, array, (String) null, 4, (Object) null);
        Object[] array2 = new Object[] {text};
        String text2 = context.getString(value2, array2);
        view.setMiddleSummary(text2);
        kotlin.jvm.functions.Function1 function1 = this.k;
        j0 item4 = new j0(function1);
        ((com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) view).setOnClickListener((android.view.View.OnClickListener) item4);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        e0$a item = (e0$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI constructITI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) object2;
        P$b item2 = (P$b) object3;
        this.b(item, constructITI, item2);
        E item3 = E.a;
        return item3;
    }
}
