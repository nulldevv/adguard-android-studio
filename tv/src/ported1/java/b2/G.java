package b2;
import w.b;
import p2.O;
import p2.M;
import p2.K;
import c4.h;
import b2.G$d;
import b2.G$c;
import b2.G$b;
import b2.G$a$b;
import b2.G$a$a;
import B6.a;

/** TvUserRulesViewModel.kt */
public final class G extends androidx.lifecycle.ViewModel {
    public final com.adguard.android.management.filtering.a a;
    public final b b;
    public final h c;
    public final y4.b d;
    public final K e;

    public G(com.adguard.android.management.filtering.a filteringManager, b dnsFilteringManager, M threading) {
        super();
        kotlin.jvm.internal.p.f((Object) filteringManager, "filteringManager");
        kotlin.jvm.internal.p.f((Object) dnsFilteringManager, "dnsFilteringManager");
        kotlin.jvm.internal.p.f((Object) threading, "threading");
        this.a = filteringManager;
        this.b = dnsFilteringManager;
        h item = new h();
        this.c = item;
        y4.b item2 = new y4.b((Object) null, 1, (kotlin.jvm.internal.h) null);
        this.d = item2;
        K item3 = threading.b("tv-user-rules-view-model");
        this.e = item3;
    }

    public static final b a(b2.G item) {
        return item.b;
    }

    public static final com.adguard.android.management.filtering.a b(b2.G item) {
        return item.a;
    }

    public static final void c(b2.G item, c2.a item2) {
        item.f(item2);
    }

    private final void f(c2.a item) {
        int[] array = G$b.a;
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

    private final void g() {
        b item = this.b;
        java.util.List list = item.a();
        b item2 = this.b;
        java.util.List list2 = item2.c();
        G$a$a item3 = new G$a$a(list, list2);
        y4.b item4 = this.d;
        item4.d((Object) item3);
        h item5 = this.c;
        y4.b item6 = this.d;
        ((androidx.lifecycle.MutableLiveData) item5).postValue((Object) item6);
    }

    private final void h() {
        com.adguard.android.management.filtering.a item = this.a;
        java.util.List list = item.a();
        com.adguard.android.management.filtering.a item2 = this.a;
        java.util.List list2 = item2.c();
        G$a$b item3 = new G$a$b(list, list2);
        y4.b item4 = this.d;
        item4.d((Object) item3);
        h item5 = this.c;
        y4.b item6 = this.d;
        ((androidx.lifecycle.MutableLiveData) item5).postValue((Object) item6);
    }

    public final h d() {
        return this.c;
    }

    public final void e(c2.a userRulesType) {
        kotlin.jvm.internal.p.f((Object) userRulesType, "userRulesType");
        K item = this.e;
        G$c item2 = new G$c(this, userRulesType);
        ((O) item).a((a) item2);
    }

    public final void i(String rule, boolean flag, c2.a type) {
        kotlin.jvm.internal.p.f((Object) rule, "rule");
        kotlin.jvm.internal.p.f((Object) type, "type");
        K item = this.e;
        G$d item2 = new G$d(type, flag, this, rule);
        ((O) item).a((a) item2);
    }
}
