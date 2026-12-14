package S2;

/** ProxyServerEditViewModel.kt */
public final class f$c extends kotlin.jvm.internal.r implements t7.a {
    public final S2.f e;
    public final I0.c i;

    public f$c(S2.f item, I0.c item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        S2.f item = this.e;
        I0.d item2 = S2.f.a(item);
        I0.c item3 = this.i;
        com.adguard.corelibs.proxy.ProxyUtils.TestProxyStatus testProxyStatus = item2.P4(item3);
        if (testProxyStatus != null) {
            int[] array = S2.f$c$a.a;
            int value = ((Enum) testProxyStatus).ordinal();
            int value2 = array[value];
            if (value2 == -1) {
                S2.f$b$b$a item4 = S2.f$b$b$a.SomethingWentWrong;
                S2.f$b$b item5 = new S2.f$b$b(item4);
                S2.f item6 = this.e;
                g5.l item7 = item6.e();
                ((androidx.lifecycle.MutableLiveData) item7).postValue((Object) item5);
                return;
            }
            if (value2 == 1) {
                S2.f$b$a item8 = S2.f$b$a.a;
                S2.f item9 = this.e;
                g5.l item10 = item9.e();
                ((androidx.lifecycle.MutableLiveData) item10).postValue((Object) item8);
                return;
            }
            if (value2 == 2) {
                S2.f$b$b$a item11 = S2.f$b$b$a.UdpFailed;
                S2.f$b$b item12 = new S2.f$b$b(item11);
                S2.f item13 = this.e;
                g5.l item14 = item13.e();
                ((androidx.lifecycle.MutableLiveData) item14).postValue((Object) item12);
                return;
            }
            if (value2 != 3) {
                e7.l item15 = new e7.l();
                throw item15;
            }
            S2.f$b$b$a item16 = S2.f$b$b$a.TcpFailed;
            S2.f$b$b item17 = new S2.f$b$b(item16);
            S2.f item18 = this.e;
            g5.l item19 = item18.e();
            ((androidx.lifecycle.MutableLiveData) item19).postValue((Object) item17);
            return;
        }
        if (-1 == -1) {
            S2.f$b$b$a item20 = S2.f$b$b$a.SomethingWentWrong;
            S2.f$b$b item21 = new S2.f$b$b(item20);
            S2.f item22 = this.e;
            g5.l item23 = item22.e();
            ((androidx.lifecycle.MutableLiveData) item23).postValue((Object) item21);
            return;
        }
        if (-1 == 1) {
            S2.f$b$a item24 = S2.f$b$a.a;
            S2.f item25 = this.e;
            g5.l item26 = item25.e();
            ((androidx.lifecycle.MutableLiveData) item26).postValue((Object) item24);
            return;
        }
        if (-1 == 2) {
            S2.f$b$b$a item27 = S2.f$b$b$a.UdpFailed;
            S2.f$b$b item28 = new S2.f$b$b(item27);
            S2.f item29 = this.e;
            g5.l item30 = item29.e();
            ((androidx.lifecycle.MutableLiveData) item30).postValue((Object) item28);
            return;
        }
        if (-1 != 3) {
            e7.l item31 = new e7.l();
            throw item31;
        }
        S2.f$b$b$a item32 = S2.f$b$b$a.TcpFailed;
        S2.f$b$b item33 = new S2.f$b$b(item32);
        S2.f item34 = this.e;
        g5.l item35 = item34.e();
        ((androidx.lifecycle.MutableLiveData) item35).postValue((Object) item33);
    }
}
