package com.adguard.android.ui.fragment.protection;
import y4.d$b;
import y4.b;
import v3.s;
import i5.d;
import e7.E;
import e.l;
import d2.B;
import X2.c$d$b;
import X2.c$d$a;
import X2.c$d;
import X2.c;
import D4.j;
import D4.e;
import C3.n;
import C3.a;

/** UserRulesFragment.kt */
public final class UserRulesFragment$H$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final c$d e;
    public final com.adguard.android.ui.fragment.protection.UserRulesFragment i;

    public UserRulesFragment$H$a$a(c$d item, com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment) {
        super(1);
        this.e = item;
        this.i = userRulesFragment;
    }

    public static void a(c$d item, com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment, b item2, j item3) {
        com.adguard.android.ui.fragment.protection.UserRulesFragment$H$a$a.c(item, userRulesFragment, item2, item3);
    }

    private static final void c(c$d item, com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment, b dialog, j item2) {
        kotlin.jvm.internal.p.g((Object) item, "$configuration");
        kotlin.jvm.internal.p.g((Object) userRulesFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        boolean flag = item instanceof c$d$b;
        if (!flag) {
            boolean flag2 = item instanceof c$d$a;
            if (!flag2) {
                e7.l item3 = new e7.l();
                throw item3;
            }
            c item4 = com.adguard.android.ui.fragment.protection.UserRulesFragment.N(userRulesFragment);
            boolean flag3 = item4.D();
            if (flag3) {
                ((y4.d) dialog).dismiss();
                return;
            }
            a item5 = com.adguard.android.ui.fragment.protection.UserRulesFragment.H();
            com.adguard.android.ui.fragment.protection.UserRulesFragment$H$a$a$a item6 = new com.adguard.android.ui.fragment.protection.UserRulesFragment$H$a$a$a(userRulesFragment);
            s.a((androidx.fragment.app.Fragment) userRulesFragment, (n) item5, (kotlin.jvm.functions.Function1) item6);
            ((y4.d) dialog).dismiss();
            return;
        }
        c item7 = com.adguard.android.ui.fragment.protection.UserRulesFragment.N(userRulesFragment);
        boolean flag4 = item7.E();
        if (flag4) {
            ((y4.d) dialog).dismiss();
            return;
        }
        a item8 = com.adguard.android.ui.fragment.protection.UserRulesFragment.H();
        com.adguard.android.ui.fragment.protection.UserRulesFragment$H$a$a$a item9 = new com.adguard.android.ui.fragment.protection.UserRulesFragment$H$a$a$a(userRulesFragment);
        s.a((androidx.fragment.app.Fragment) userRulesFragment, (n) item8, (kotlin.jvm.functions.Function1) item9);
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.d();
        int value = l.lF;
        item2.h(value);
        c$d item3 = this.e;
        com.adguard.android.ui.fragment.protection.UserRulesFragment userRulesFragment = this.i;
        B item4 = new B(item3, userRulesFragment);
        item.e((d$b) item4);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
