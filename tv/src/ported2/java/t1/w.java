package t1;
import t1.w$e;
import t1.w$d;
import t1.w$c;
import t1.w$b;
import t1.w$a;
import t1.v;
import r3.b;
import o1.p;
import a3.c;
import F.B;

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
        kotlin.jvm.internal.p.f((Object) prefsAdapter, "prefsAdapter");
        kotlin.jvm.internal.p.f((Object) jsonSerializer, "jsonSerializer");
        this.a = prefsAdapter;
        this.b = jsonSerializer;
    }

    public static final c j(t1.w item) {
        return item.b;
    }

    public java.util.List a() {
        b item = this.a;
        p item2 = p.FirewallNotificationRules;
        java.util.List list = this.i;
        w$c item3 = new w$c(this);
        Object object = item.o((h3.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public void b(java.util.List list) {
        b item = this.a;
        p item2 = p.FirewallNotificationRules;
        w$d item3 = new w$d(this);
        item.s((h3.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
    }

    public void c(java.util.List list) {
        b item = this.a;
        p item2 = p.FirewallCustomRules;
        w$b item3 = new w$b(this);
        item.s((h3.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
    }

    public java.util.List d() {
        b item = this.a;
        p item2 = p.FirewallCustomRules;
        java.util.List list = this.g;
        w$a item3 = new w$a(this);
        Object object = item.o((h3.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public Boolean e() {
        b item = this.a;
        p item2 = p.FirewallGlobalRuleEnabled;
        Boolean item3 = this.d;
        return item.a((h3.c) item2, item3);
    }

    public B f() {
        b item = this.a;
        p item2 = p.FirewallGlobalRule;
        B item3 = this.f;
        w$e item4 = new w$e(this);
        Object object = item.o((h3.c) item2, (Object) item3, (kotlin.jvm.functions.Function1) item4);
        return (B) object;
    }

    public Boolean g() {
        b item = this.a;
        p item2 = p.FirewallNotificationsEnabled;
        Boolean item3 = this.h;
        return item.a((h3.c) item2, item3);
    }

    public Boolean h() {
        b item = this.a;
        p item2 = p.FirewallEnabled;
        Boolean item3 = this.c;
        return item.a((h3.c) item2, item3);
    }

    public Boolean i() {
        b item = this.a;
        p item2 = p.FirewallCustomRulesEnabled;
        Boolean item3 = this.e;
        return item.a((h3.c) item2, item3);
    }
}
