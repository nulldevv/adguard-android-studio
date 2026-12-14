package b2;
import w.b;
import p2.O;
import p2.M;
import p2.K;
import c4.h;
import b2.C$d;
import b2.C$c;
import b2.C$b;
import b2.C$a;
import B6.a;

/** TvRemoveUserRuleViewModel.kt */
public final class C extends androidx.lifecycle.ViewModel {
    public final com.adguard.android.management.filtering.a a;
    public final b b;
    public final h c;
    public final K d;
    public final y4.b e;

    public C(com.adguard.android.management.filtering.a filteringManager, b dnsFilteringManager, M threading) {
        super();
        kotlin.jvm.internal.p.f((Object) filteringManager, "filteringManager");
        kotlin.jvm.internal.p.f((Object) dnsFilteringManager, "dnsFilteringManager");
        kotlin.jvm.internal.p.f((Object) threading, "threading");
        this.a = filteringManager;
        this.b = dnsFilteringManager;
        h item = new h();
        this.c = item;
        K item2 = threading.b("tv-remove-user-rule-view-model");
        this.d = item2;
        y4.b item3 = new y4.b((Object) null, 1, (kotlin.jvm.internal.h) null);
        this.e = item3;
    }

    public static final b a(b2.C item) {
        return item.b;
    }

    public static final com.adguard.android.management.filtering.a b(b2.C item) {
        return item.a;
    }

    public static final void c(b2.C item, c2.a item2) {
        item.f(item2);
    }

    public final h d() {
        return this.c;
    }

    public final void e(c2.a userRulesType) {
        kotlin.jvm.internal.p.f((Object) userRulesType, "userRulesType");
        K item = this.d;
        C$c item2 = new C$c(this, userRulesType);
        ((O) item).a((a) item2);
    }

    public final void f(c2.a item) {
        int[] array = C$b.a;
        int value = ((Enum) item).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            this.h();
            return;
        }
        if (value2 == 2) {
            this.g();
            return;
        }
    }

    public final void g() {
        b item = this.b;
        java.util.List list = item.a();
        C$a item2 = new C$a(list);
        y4.b item3 = this.e;
        item3.d((Object) item2);
        h item4 = this.c;
        y4.b item5 = this.e;
        ((androidx.lifecycle.MutableLiveData) item4).postValue((Object) item5);
    }

    public final void h() {
        com.adguard.android.management.filtering.a item = this.a;
        java.util.List list = item.a();
        C$a item2 = new C$a(list);
        y4.b item3 = this.e;
        item3.d((Object) item2);
        h item4 = this.c;
        y4.b item5 = this.e;
        ((androidx.lifecycle.MutableLiveData) item4).postValue((Object) item5);
    }

    public final void i(String rule, c2.a userRulesType) {
        kotlin.jvm.internal.p.f((Object) rule, "rule");
        kotlin.jvm.internal.p.f((Object) userRulesType, "userRulesType");
        K item = this.d;
        C$d item2 = new C$d(userRulesType, this, rule);
        ((O) item).a((a) item2);
    }
}
