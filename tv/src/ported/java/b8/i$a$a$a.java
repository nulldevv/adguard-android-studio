package b8;

/** Combine.kt */
public final class i$a$a$a implements a8.f {
    public final Z7.d e;
    public final int i;

    public i$a$a$a(Z7.d item, int value) {
        this.e = item;
        this.i = value;
    }

    public final Object emit(Object object, r6.d item) {
        boolean flag = item instanceof b8.i$a$a$a$a;
        if (!flag) {
            b8.i$a$a$a$a item2 = new b8.i$a$a$a$a(this, item);
            Object object2 = item2.e;
            Object object3 = s6.b.d();
            int value = item2.j;
            if (value == 0) {
                m6.p.b(object2);
                Z7.d item3 = this.e;
                int value2 = this.i;
                n6.F item4 = new n6.F(value2, object);
                item2.j = 1;
                Object object4 = ((Z7.u) item3).d((Object) item4, (r6.d) item2);
                if (object4 != object3) {
                    item2.j = 2;
                    Object object5 = X7.O0.a((r6.d) item2);
                    if (object5 != object3) {
                        m6.E item5 = m6.E.a;
                        return item5;
                    }
                    return object3;
                }
                return object3;
            }
            if (value == 1) {
                m6.p.b(object2);
                item2.j = 2;
                Object object6 = X7.O0.a((r6.d) item2);
                if (object6 != object3) {
                    m6.E item6 = m6.E.a;
                    return item6;
                }
                return object3;
            }
            if (value != 2) {
                IllegalStateException illegalStateException = new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                throw illegalStateException;
            }
            m6.p.b(object2);
            m6.E item7 = m6.E.a;
            return item7;
        }
        b8.i$a$a$a$a item8 = (b8.i$a$a$a$a) item;
        int value3 = item8.j;
        int value4 = (value3 & -2147483648);
        if (value4 == 0) {
            b8.i$a$a$a$a item9 = new b8.i$a$a$a$a(this, item);
            Object object7 = item9.e;
            Object object8 = s6.b.d();
            int value5 = item9.j;
            if (value5 == 0) {
                m6.p.b(object7);
                Z7.d item10 = this.e;
                int value6 = this.i;
                n6.F item11 = new n6.F(value6, object);
                item9.j = 1;
                Object object9 = ((Z7.u) item10).d((Object) item11, (r6.d) item9);
                if (object9 != object8) {
                    item9.j = 2;
                    Object object10 = X7.O0.a((r6.d) item9);
                    if (object10 != object8) {
                        m6.E item12 = m6.E.a;
                        return item12;
                    }
                    return object8;
                }
                return object8;
            }
            if (value5 == 1) {
                m6.p.b(object7);
                item9.j = 2;
                Object object11 = X7.O0.a((r6.d) item9);
                if (object11 != object8) {
                    m6.E item13 = m6.E.a;
                    return item13;
                }
                return object8;
            }
            if (value5 != 2) {
                IllegalStateException illegalStateException2 = new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                throw illegalStateException2;
            }
            m6.p.b(object7);
            m6.E item14 = m6.E.a;
            return item14;
        }
        int value7 = (value3 - -2147483648);
        item8.j = value7;
        Object object12 = item8.e;
        Object object13 = s6.b.d();
        int value8 = item8.j;
        if (value8 == 0) {
            m6.p.b(object12);
            Z7.d item15 = this.e;
            int value9 = this.i;
            n6.F item16 = new n6.F(value9, object);
            item8.j = 1;
            Object object14 = ((Z7.u) item15).d((Object) item16, (r6.d) item8);
            if (object14 != object13) {
                item8.j = 2;
                Object object15 = X7.O0.a((r6.d) item8);
                if (object15 != object13) {
                    m6.E item17 = m6.E.a;
                    return item17;
                }
                return object13;
            }
            return object13;
        }
        if (value8 == 1) {
            m6.p.b(object12);
            item8.j = 2;
            Object object16 = X7.O0.a((r6.d) item8);
            if (object16 != object13) {
                m6.E item18 = m6.E.a;
                return item18;
            }
            return object13;
        }
        if (value8 != 2) {
            IllegalStateException illegalStateException3 = new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            throw illegalStateException3;
        }
        m6.p.b(object12);
        m6.E item19 = m6.E.a;
        return item19;
    }
}
