package T8;

/** Combine.kt */
public final class i$a$a$a implements S8.f {
    public final R8.d e;
    public final int i;

    public i$a$a$a(R8.d item, int value) {
        this.e = item;
        this.i = value;
    }

    public final Object emit(Object object, j7.d item) {
        boolean flag = item instanceof T8.i$a$a$a$a;
        if (!flag) {
            T8.i$a$a$a$a item2 = new T8.i$a$a$a$a(this, item);
            Object object2 = item2.e;
            Object object3 = k7.b.d();
            int value = item2.j;
            if (value == 0) {
                e7.p.b(object2);
                R8.d item3 = this.e;
                int value2 = this.i;
                f7.F item4 = new f7.F(value2, object);
                item2.j = 1;
                Object object4 = ((R8.u) item3).a((Object) item4, (j7.d) item2);
                if (object4 != object3) {
                    item2.j = 2;
                    Object object5 = P8.O0.a((j7.d) item2);
                    if (object5 != object3) {
                        e7.E item5 = e7.E.a;
                        return item5;
                    }
                    return object3;
                }
                return object3;
            }
            if (value == 1) {
                e7.p.b(object2);
                item2.j = 2;
                Object object6 = P8.O0.a((j7.d) item2);
                if (object6 != object3) {
                    e7.E item6 = e7.E.a;
                    return item6;
                }
                return object3;
            }
            if (value != 2) {
                IllegalStateException illegalStateException = new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                throw illegalStateException;
            }
            e7.p.b(object2);
            e7.E item7 = e7.E.a;
            return item7;
        }
        T8.i$a$a$a$a item8 = (T8.i$a$a$a$a) item;
        int value3 = item8.j;
        int value4 = (value3 & -2147483648);
        if (value4 == 0) {
            T8.i$a$a$a$a item9 = new T8.i$a$a$a$a(this, item);
            Object object7 = item9.e;
            Object object8 = k7.b.d();
            int value5 = item9.j;
            if (value5 == 0) {
                e7.p.b(object7);
                R8.d item10 = this.e;
                int value6 = this.i;
                f7.F item11 = new f7.F(value6, object);
                item9.j = 1;
                Object object9 = ((R8.u) item10).a((Object) item11, (j7.d) item9);
                if (object9 != object8) {
                    item9.j = 2;
                    Object object10 = P8.O0.a((j7.d) item9);
                    if (object10 != object8) {
                        e7.E item12 = e7.E.a;
                        return item12;
                    }
                    return object8;
                }
                return object8;
            }
            if (value5 == 1) {
                e7.p.b(object7);
                item9.j = 2;
                Object object11 = P8.O0.a((j7.d) item9);
                if (object11 != object8) {
                    e7.E item13 = e7.E.a;
                    return item13;
                }
                return object8;
            }
            if (value5 != 2) {
                IllegalStateException illegalStateException2 = new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                throw illegalStateException2;
            }
            e7.p.b(object7);
            e7.E item14 = e7.E.a;
            return item14;
        }
        int value7 = (value3 - -2147483648);
        item8.j = value7;
        Object object12 = item8.e;
        Object object13 = k7.b.d();
        int value8 = item8.j;
        if (value8 == 0) {
            e7.p.b(object12);
            R8.d item15 = this.e;
            int value9 = this.i;
            f7.F item16 = new f7.F(value9, object);
            item8.j = 1;
            Object object14 = ((R8.u) item15).a((Object) item16, (j7.d) item8);
            if (object14 != object13) {
                item8.j = 2;
                Object object15 = P8.O0.a((j7.d) item8);
                if (object15 != object13) {
                    e7.E item17 = e7.E.a;
                    return item17;
                }
                return object13;
            }
            return object13;
        }
        if (value8 == 1) {
            e7.p.b(object12);
            item8.j = 2;
            Object object16 = P8.O0.a((j7.d) item8);
            if (object16 != object13) {
                e7.E item18 = e7.E.a;
                return item18;
            }
            return object13;
        }
        if (value8 != 2) {
            IllegalStateException illegalStateException3 = new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            throw illegalStateException3;
        }
        e7.p.b(object12);
        e7.E item19 = e7.E.a;
        return item19;
    }
}
