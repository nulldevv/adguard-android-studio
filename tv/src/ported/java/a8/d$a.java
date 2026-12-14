package a8;

/** Distinct.kt */
public final class d$a implements a8.f {
    public final a8.d e;
    public final kotlin.jvm.internal.F i;
    public final a8.f j;

    public d$a(a8.d item, kotlin.jvm.internal.F item2, a8.f item3) {
        this.e = item;
        this.i = item2;
        this.j = item3;
    }

    public final Object emit(Object object, r6.d item) {
        boolean flag = item instanceof a8.d$a$a;
        if (!flag) {
            a8.d$a$a item2 = new a8.d$a$a(this, item);
            Object object2 = item2.e;
            Object object3 = s6.b.d();
            int value = item2.j;
            if (value == 0) {
                m6.p.b(object2);
                a8.d item3 = this.e;
                kotlin.jvm.functions.Function1 function1 = item3.i;
                Object object4 = function1.invoke(object);
                kotlin.jvm.internal.F item4 = this.i;
                Object object5 = item4.e;
                c8.F item5 = b8.o.a;
                if (object5 == item5) {
                    kotlin.jvm.internal.F item6 = this.i;
                    item6.e = object4;
                    a8.f item7 = this.j;
                    item2.j = 1;
                    Object object6 = item7.emit(object, (r6.d) item2);
                    if (object6 != object3) {
                        m6.E item8 = m6.E.a;
                        return item8;
                    }
                    return object3;
                }
                a8.d item9 = this.e;
                kotlin.jvm.functions.Function2 function2 = item9.j;
                Object object7 = function2.invoke(object5, object4);
                Boolean item10 = (Boolean) object7;
                boolean flag2 = item10.booleanValue();
                if (flag2) {
                    m6.E item11 = m6.E.a;
                    return item11;
                }
                kotlin.jvm.internal.F item12 = this.i;
                item12.e = object4;
                a8.f item13 = this.j;
                item2.j = 1;
                Object object8 = item13.emit(object, (r6.d) item2);
                if (object8 != object3) {
                    m6.E item14 = m6.E.a;
                    return item14;
                }
                return object3;
            }
            if (value != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                throw illegalStateException;
            }
            m6.p.b(object2);
            m6.E item15 = m6.E.a;
            return item15;
        }
        a8.d$a$a item16 = (a8.d$a$a) item;
        int value2 = item16.j;
        int value3 = (value2 & -2147483648);
        if (value3 == 0) {
            a8.d$a$a item17 = new a8.d$a$a(this, item);
            Object object9 = item17.e;
            Object object10 = s6.b.d();
            int value4 = item17.j;
            if (value4 == 0) {
                m6.p.b(object9);
                a8.d item18 = this.e;
                kotlin.jvm.functions.Function1 function12 = item18.i;
                Object object11 = function12.invoke(object);
                kotlin.jvm.internal.F item19 = this.i;
                Object object12 = item19.e;
                c8.F item20 = b8.o.a;
                if (object12 == item20) {
                    kotlin.jvm.internal.F item21 = this.i;
                    item21.e = object11;
                    a8.f item22 = this.j;
                    item17.j = 1;
                    Object object13 = item22.emit(object, (r6.d) item17);
                    if (object13 != object10) {
                        m6.E item23 = m6.E.a;
                        return item23;
                    }
                    return object10;
                }
                a8.d item24 = this.e;
                kotlin.jvm.functions.Function2 function22 = item24.j;
                Object object14 = function22.invoke(object12, object11);
                Boolean item25 = (Boolean) object14;
                boolean flag3 = item25.booleanValue();
                if (flag3) {
                    m6.E item26 = m6.E.a;
                    return item26;
                }
                kotlin.jvm.internal.F item27 = this.i;
                item27.e = object11;
                a8.f item28 = this.j;
                item17.j = 1;
                Object object15 = item28.emit(object, (r6.d) item17);
                if (object15 != object10) {
                    m6.E item29 = m6.E.a;
                    return item29;
                }
                return object10;
            }
            if (value4 != 1) {
                IllegalStateException illegalStateException2 = new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                throw illegalStateException2;
            }
            m6.p.b(object9);
            m6.E item30 = m6.E.a;
            return item30;
        }
        int value5 = (value2 - -2147483648);
        item16.j = value5;
        Object object16 = item16.e;
        Object object17 = s6.b.d();
        int value6 = item16.j;
        if (value6 == 0) {
            m6.p.b(object16);
            a8.d item31 = this.e;
            kotlin.jvm.functions.Function1 function13 = item31.i;
            Object object18 = function13.invoke(object);
            kotlin.jvm.internal.F item32 = this.i;
            Object object19 = item32.e;
            c8.F item33 = b8.o.a;
            if (object19 == item33) {
                kotlin.jvm.internal.F item34 = this.i;
                item34.e = object18;
                a8.f item35 = this.j;
                item16.j = 1;
                Object object20 = item35.emit(object, (r6.d) item16);
                if (object20 != object17) {
                    m6.E item36 = m6.E.a;
                    return item36;
                }
                return object17;
            }
            a8.d item37 = this.e;
            kotlin.jvm.functions.Function2 function23 = item37.j;
            Object object21 = function23.invoke(object19, object18);
            Boolean item38 = (Boolean) object21;
            boolean flag4 = item38.booleanValue();
            if (flag4) {
                m6.E item39 = m6.E.a;
                return item39;
            }
            kotlin.jvm.internal.F item40 = this.i;
            item40.e = object18;
            a8.f item41 = this.j;
            item16.j = 1;
            Object object22 = item41.emit(object, (r6.d) item16);
            if (object22 != object17) {
                m6.E item42 = m6.E.a;
                return item42;
            }
            return object17;
        }
        if (value6 != 1) {
            IllegalStateException illegalStateException3 = new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            throw illegalStateException3;
        }
        m6.p.b(object16);
        m6.E item43 = m6.E.a;
        return item43;
    }
}
