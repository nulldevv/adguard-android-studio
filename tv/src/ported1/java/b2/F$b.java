package b2;

/** TvTrackingProtectionViewModel.kt */
public final class F$b extends kotlin.jvm.internal.r implements B6.a {
    public final b2.F e;

    public F$b(b2.F item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        b2.F item = this.e;
        com.adguard.android.management.filtering.a item2 = b2.F.a(item);
        h1.d item3 = item2.u0(3);
        if (item3 == null) {
            b2.F item4 = this.e;
            c4.h item5 = item4.b();
            b2.F$a item6 = new b2.F$a(false);
            ((androidx.lifecycle.MutableLiveData) item5).postValue((Object) item6);
            return;
        }
        h1.b item7 = item3.c();
        if (item7 == null) {
            b2.F item8 = this.e;
            c4.h item9 = item8.b();
            b2.F$a item10 = new b2.F$a(false);
            ((androidx.lifecycle.MutableLiveData) item9).postValue((Object) item10);
            return;
        }
        boolean flag = item7.a();
        if (flag != true) {
            b2.F item11 = this.e;
            c4.h item12 = item11.b();
            b2.F$a item13 = new b2.F$a(false);
            ((androidx.lifecycle.MutableLiveData) item12).postValue((Object) item13);
            return;
        }
        b2.F item14 = this.e;
        com.adguard.android.management.filtering.a item15 = b2.F.a(item14);
        boolean flag2 = item15.b0();
        if (!flag2) {
            b2.F item16 = this.e;
            c4.h item17 = item16.b();
            b2.F$a item18 = new b2.F$a(false);
            ((androidx.lifecycle.MutableLiveData) item17).postValue((Object) item18);
            return;
        }
        b2.F item19 = this.e;
        c4.h item20 = item19.b();
        b2.F$a item21 = new b2.F$a(true);
        ((androidx.lifecycle.MutableLiveData) item20).postValue((Object) item21);
    }
}
