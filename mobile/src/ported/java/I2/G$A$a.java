package I2;
import i.d$d$c;
import i.d$d$b;
import i.d$d$a;
import i.d$d;
import i.d$b$b;
import i.d$b$a;
import i.d$b;
import i.c;
import e7.l;
import e7.E;
import M3.d;
import I2.G$e;
import I2.G;

/** HomeViewModel.kt */
public final class G$A$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final G e;

    public G$A$a(G item) {
        super(1);
        this.e = item;
    }

    public final void a(d state) {
        kotlin.jvm.internal.p.g((Object) state, "state");
        boolean flag = state instanceof d$b;
        if (!flag) {
            if (0 != 0) {
                boolean flag2 = null instanceof d$b$b;
                if (!flag2) {
                    boolean flag3 = null instanceof d$b$a;
                    if (!flag3) {
                        l item = new l();
                        throw item;
                    }
                    d$b$a item2 = (d$b$a) null;
                    d$d item3 = item2.a();
                    d$d$b item4 = d$d$b.a;
                    boolean flag4 = kotlin.jvm.internal.p.b((Object) item3, (Object) item4);
                    if (!flag4) {
                        d$d$a item5 = d$d$a.a;
                        boolean flag5 = kotlin.jvm.internal.p.b((Object) item3, (Object) item5);
                        if (!flag5) {
                            boolean flag6 = item3 instanceof d$d$c;
                            if (!flag6) {
                                l item6 = new l();
                                throw item6;
                            }
                            d$d$c item7 = (d$d$c) item3;
                            c item8 = item7.a();
                            G item9 = this.e;
                            j1.c item10 = G.w(item9);
                            boolean flag7 = item10.vb();
                            boolean flag8 = (flag7 ^ true);
                            G$e item11 = new G$e(item8, flag8);
                            G item12 = this.e;
                            g5.l item13 = item12.L();
                            ((androidx.lifecycle.MutableLiveData) item13).postValue((Object) item11);
                            return;
                        }
                        G item14 = this.e;
                        g5.l item15 = item14.L();
                        ((androidx.lifecycle.MutableLiveData) item15).postValue((Object) null);
                        return;
                    }
                    G item16 = this.e;
                    g5.l item17 = item16.L();
                    ((androidx.lifecycle.MutableLiveData) item17).postValue((Object) null);
                    return;
                }
                return;
            }
            G item18 = this.e;
            g5.l item19 = item18.L();
            ((androidx.lifecycle.MutableLiveData) item19).postValue((Object) null);
            return;
        }
        d$b item20 = (d$b) state;
        if (item20 != null) {
            boolean flag9 = item20 instanceof d$b$b;
            if (!flag9) {
                boolean flag10 = item20 instanceof d$b$a;
                if (!flag10) {
                    l item21 = new l();
                    throw item21;
                }
                d$b$a item22 = (d$b$a) item20;
                d$d item23 = item22.a();
                d$d$b item24 = d$d$b.a;
                boolean flag11 = kotlin.jvm.internal.p.b((Object) item23, (Object) item24);
                if (!flag11) {
                    d$d$a item25 = d$d$a.a;
                    boolean flag12 = kotlin.jvm.internal.p.b((Object) item23, (Object) item25);
                    if (!flag12) {
                        boolean flag13 = item23 instanceof d$d$c;
                        if (!flag13) {
                            l item26 = new l();
                            throw item26;
                        }
                        d$d$c item27 = (d$d$c) item23;
                        c item28 = item27.a();
                        G item29 = this.e;
                        j1.c item30 = G.w(item29);
                        boolean flag14 = item30.vb();
                        boolean flag15 = (flag14 ^ true);
                        G$e item31 = new G$e(item28, flag15);
                        G item32 = this.e;
                        g5.l item33 = item32.L();
                        ((androidx.lifecycle.MutableLiveData) item33).postValue((Object) item31);
                        return;
                    }
                    G item34 = this.e;
                    g5.l item35 = item34.L();
                    ((androidx.lifecycle.MutableLiveData) item35).postValue((Object) null);
                    return;
                }
                G item36 = this.e;
                g5.l item37 = item36.L();
                ((androidx.lifecycle.MutableLiveData) item37).postValue((Object) null);
                return;
            }
            return;
        }
        G item38 = this.e;
        g5.l item39 = item38.L();
        ((androidx.lifecycle.MutableLiveData) item39).postValue((Object) null);
    }

    public Object invoke(Object object) {
        d item = (d) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
