package W7;

/** LazyJavaClassMemberScope.kt */
public final class g$k extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final W7.g e;
    public final V7.g i;

    public g$k(W7.g item, V7.g item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final J7.e a(i8.f item) {
        kotlin.jvm.internal.p.g((Object) item, "name");
        W7.g item2 = this.e;
        z8.i item3 = W7.g.R(item2);
        Object object = ((t7.a) item3).invoke();
        java.util.Set set = (java.util.Set) object;
        boolean flag = set.contains((Object) item);
        if (!flag) {
            W7.g item4 = this.e;
            z8.i item5 = W7.g.P(item4);
            Object object2 = ((t7.a) item5).invoke();
            java.util.Set set2 = (java.util.Set) object2;
            boolean flag2 = set2.contains((Object) item);
            if (!flag2) {
                W7.g item6 = this.e;
                z8.i item7 = W7.g.O(item6);
                Object object3 = ((t7.a) item7).invoke();
                java.util.Map map = (java.util.Map) object3;
                Object object4 = map.get((Object) item);
                Z7.n item8 = (Z7.n) object4;
                if (item8 == null) {
                    return null;
                }
                V7.g item9 = this.i;
                z8.n item10 = item9.e();
                W7.g item11 = this.e;
                W7.g$k$a item12 = new W7.g$k$a(item11);
                z8.i item13 = item10.f((t7.a) item12);
                V7.g item14 = this.i;
                z8.n item15 = item14.e();
                W7.g item16 = this.e;
                J7.e item17 = item16.z0();
                V7.g item18 = this.i;
                K7.g item19 = V7.e.a(item18, (Z7.d) item8);
                V7.g item20 = this.i;
                V7.b item21 = item20.a();
                Y7.b item22 = item21.t();
                Y7.a item23 = item22.a((Z7.l) item8);
                M7.n item24 = M7.n.I0(item15, item17, item, item13, item19, (J7.b0) item23);
                return item24;
            }
            V7.g item25 = this.i;
            W7.g item26 = this.e;
            java.util.List list = f7.q.c();
            V7.b item27 = item25.a();
            r8.f item28 = item27.w();
            J7.e item29 = item26.z0();
            item28.e(item25, item29, item, list);
            java.util.List list2 = f7.q.a(list);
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
            Object object5 = f7.q.M0(list2);
            J7.e item30 = (J7.e) object5;
            return item30;
        }
        V7.g item31 = this.i;
        V7.b item32 = item31.a();
        S7.p item33 = item32.d();
        W7.g item34 = this.e;
        J7.e item35 = item34.z0();
        i8.b item36 = q8.c.k((J7.h) item35);
        kotlin.jvm.internal.p.d((Object) item36);
        i8.b item37 = item36.d(item);
        kotlin.jvm.internal.p.f((Object) item37, "createNestedClassId(...)");
        W7.g item38 = this.e;
        Z7.g item39 = W7.g.Q(item38);
        S7.p$a item40 = new S7.p$a(item37, (byte[]) null, item39, 2, (kotlin.jvm.internal.h) null);
        Z7.g item41 = item33.a(item40);
        if (item41 == null) {
            return null;
        }
        V7.g item42 = this.i;
        W7.g item43 = this.e;
        J7.e item44 = item43.z0();
        W7.f item45 = new W7.f(item42, (J7.m) item44, item41, (J7.e) null, 8, (kotlin.jvm.internal.h) null);
        V7.b item46 = item42.a();
        S7.q item47 = item46.e();
        item47.a((U7.c) item45);
        return item45;
    }

    public Object invoke(Object object) {
        i8.f item = (i8.f) object;
        J7.e item2 = this.a(item);
        return item2;
    }
}
