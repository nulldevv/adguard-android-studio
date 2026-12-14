package E1;
import z1.p;
import o4.b;
import X3.c;
import H.B;
import E1.w$f;
import E1.w$e;
import E1.w$d;
import E1.w$c;
import E1.w$b;
import E1.w$a;
import E1.v;

/** FirewallSettingsStorageImpl.kt */
public final class w implements v {
    public final b a;
    public final c b;
    public Boolean c;
    public Boolean d;
    public Boolean e;
    public B f;
    public java.util.List g;
    public Boolean h;
    public java.util.List i;

    public w(b prefsAdapter, c jsonSerializer) {
        kotlin.jvm.internal.p.g((Object) prefsAdapter, "prefsAdapter");
        kotlin.jvm.internal.p.g((Object) jsonSerializer, "jsonSerializer");
        this.a = prefsAdapter;
        this.b = jsonSerializer;
    }

    public static final c a(E1.w item) {
        return item.b;
    }

    public Boolean D2() {
        b item = this.a;
        p item2 = p.FirewallNotificationsEnabled;
        Boolean item3 = this.h;
        return item.s((e4.c) item2, item3);
    }

    public Boolean G2() {
        b item = this.a;
        p item2 = p.FirewallEnabled;
        Boolean item3 = this.c;
        return item.s((e4.c) item2, item3);
    }

    public Boolean O1() {
        b item = this.a;
        p item2 = p.FirewallGlobalRuleEnabled;
        Boolean item3 = this.d;
        return item.s((e4.c) item2, item3);
    }

    public Boolean Y2() {
        b item = this.a;
        p item2 = p.FirewallCustomRulesEnabled;
        Boolean item3 = this.e;
        return item.s((e4.c) item2, item3);
    }

    public void Z2(B item) {
        b item2 = this.a;
        p item3 = p.FirewallGlobalRule;
        c item4 = this.b;
        w$f item5 = new w$f((Object) item4);
        item2.i((e4.c) item3, (Object) item, (kotlin.jvm.functions.Function1) item5);
    }

    public java.util.List a3() {
        b item = this.a;
        p item2 = p.FirewallNotificationRules;
        java.util.List list = this.i;
        w$c item3 = new w$c(this);
        Object object = item.c((e4.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public void b3(java.util.List list) {
        b item = this.a;
        p item2 = p.FirewallNotificationRules;
        w$d item3 = new w$d(this);
        item.i((e4.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
    }

    public void c3(java.util.List list) {
        b item = this.a;
        p item2 = p.FirewallCustomRules;
        w$b item3 = new w$b(this);
        item.i((e4.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
    }

    public java.util.List d3() {
        b item = this.a;
        p item2 = p.FirewallCustomRules;
        java.util.List list = this.g;
        w$a item3 = new w$a(this);
        Object object = item.c((e4.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public void e3(Boolean item) {
        b item2 = this.a;
        p item3 = p.FirewallNotificationsEnabled;
        item2.m((e4.c) item3, item);
    }

    public void f3(Boolean item) {
        b item2 = this.a;
        p item3 = p.FirewallCustomRulesEnabled;
        item2.m((e4.c) item3, item);
    }

    public B g3() {
        b item = this.a;
        p item2 = p.FirewallGlobalRule;
        B item3 = this.f;
        w$e item4 = new w$e(this);
        Object object = item.c((e4.c) item2, (Object) item3, (kotlin.jvm.functions.Function1) item4);
        return (B) object;
    }

    public void h3(Boolean item) {
        b item2 = this.a;
        p item3 = p.FirewallGlobalRuleEnabled;
        item2.m((e4.c) item3, item);
    }

    public void i3(Boolean item) {
        b item2 = this.a;
        p item3 = p.FirewallEnabled;
        item2.m((e4.c) item3, item);
    }
}
