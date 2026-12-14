package e7;

/** LazyJavaClassMemberScope.kt */
public final class g$k extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final e7.g e;
    public final d7.g i;

    public g$k(e7.g item, d7.g item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final R6.e a(q7.f item) {
        kotlin.jvm.internal.p.f((Object) item, "name");
        e7.g item2 = this.e;
        H7.i item3 = e7.g.R(item2);
        Object object = ((B6.a) item3).invoke();
        java.util.Set set = (java.util.Set) object;
        boolean flag = set.contains((Object) item);
        if (!flag) {
            e7.g item4 = this.e;
            H7.i item5 = e7.g.P(item4);
            Object object2 = ((B6.a) item5).invoke();
            java.util.Set set2 = (java.util.Set) object2;
            boolean flag2 = set2.contains((Object) item);
            if (!flag2) {
                e7.g item6 = this.e;
                H7.i item7 = e7.g.O(item6);
                Object object3 = ((B6.a) item7).invoke();
                java.util.Map map = (java.util.Map) object3;
                Object object4 = map.get((Object) item);
                h7.n item8 = (h7.n) object4;
                if (item8 == null) {
                    return null;
                }
                d7.g item9 = this.i;
                H7.n item10 = item9.e();
                e7.g item11 = this.e;
                e7.g$k$a item12 = new e7.g$k$a(item11);
                H7.i item13 = item10.a((B6.a) item12);
                d7.g item14 = this.i;
                H7.n item15 = item14.e();
                e7.g item16 = this.e;
                R6.e item17 = item16.z0();
                d7.g item18 = this.i;
                S6.g item19 = d7.e.a(item18, (h7.d) item8);
                d7.g item20 = this.i;
                d7.b item21 = item20.a();
                g7.b item22 = item21.t();
                g7.a item23 = item22.a((h7.l) item8);
                U6.n item24 = U6.n.I0(item15, item17, item, item13, item19, (R6.b0) item23);
                return item24;
            }
            d7.g item25 = this.i;
            e7.g item26 = this.e;
            java.util.List list = n6.q.c();
            d7.b item27 = item25.a();
            z7.f item28 = item27.w();
            R6.e item29 = item26.z0();
            item28.g(item25, item29, item, list);
            java.util.List list2 = n6.q.a(list);
            int value = list2.size();
            if (value == 0) {
                return null;
            }
            if (value != 1) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Multiple classes with same name are generated: ");
                stringBuilder.append((Object) list2);
                String text = stringBuilder.toString();
                String text2 = text.toString();
                IllegalStateException illegalStateException = new IllegalStateException(text2);
                throw illegalStateException;
            }
            Object object5 = n6.q.M0(list2);
            R6.e item30 = (R6.e) object5;
            return item30;
        }
        d7.g item31 = this.i;
        d7.b item32 = item31.a();
        a7.p item33 = item32.d();
        e7.g item34 = this.e;
        R6.e item35 = item34.z0();
        q7.b item36 = y7.c.k((R6.h) item35);
        kotlin.jvm.internal.p.c((Object) item36);
        q7.b item37 = item36.d(item);
        kotlin.jvm.internal.p.e((Object) item37, "createNestedClassId(...)");
        e7.g item38 = this.e;
        h7.g item39 = e7.g.Q(item38);
        a7.p$a item40 = new a7.p$a(item37, (byte[]) null, item39, 2, (kotlin.jvm.internal.h) null);
        h7.g item41 = item33.b(item40);
        if (item41 == null) {
            return null;
        }
        d7.g item42 = this.i;
        e7.g item43 = this.e;
        R6.e item44 = item43.z0();
        e7.f item45 = new e7.f(item42, (R6.m) item44, item41, (R6.e) null, 8, (kotlin.jvm.internal.h) null);
        d7.b item46 = item42.a();
        a7.q item47 = item46.e();
        item47.a((c7.c) item45);
        return item45;
    }

    public Object invoke(Object object) {
        q7.f item = (q7.f) object;
        R6.e item2 = this.a(item);
        return item2;
    }
}
