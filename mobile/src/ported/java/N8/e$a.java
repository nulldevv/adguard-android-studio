package N8;

/** Strings.kt */
public final class e$a implements java.util.Iterator, u7.a {
    public int e;
    public int i;
    public int j;
    public z7.h k;
    public int l;
    public final N8.e m;

    public e$a(N8.e item) {
        this.m = item;
        this.e = -1;
        int value = N8.e.f(item);
        CharSequence charSequence = N8.e.d(item);
        int value2 = charSequence.length();
        int value3 = z7.l.j(value, 0, value2);
        this.i = value3;
        this.j = value3;
    }

    private final void a() {
        int value = this.j;
        if (value >= 0) {
            N8.e item = this.m;
            int value2 = N8.e.e(item);
            if (value2 <= 0) {
                int value3 = this.j;
                N8.e item2 = this.m;
                CharSequence charSequence = N8.e.d(item2);
                int value4 = charSequence.length();
                if (value3 <= value4) {
                    N8.e item3 = this.m;
                    kotlin.jvm.functions.Function2 function2 = N8.e.c(item3);
                    N8.e item4 = this.m;
                    CharSequence charSequence2 = N8.e.d(item4);
                    int value5 = this.j;
                    Integer integer = Integer.valueOf(value5);
                    Object object = function2.invoke((Object) charSequence2, (Object) integer);
                    e7.n item5 = (e7.n) object;
                    if (item5 != null) {
                        Object object2 = item5.a();
                        Number number = (Number) object2;
                        int value6 = number.intValue();
                        Object object3 = item5.b();
                        Number number2 = (Number) object3;
                        int value7 = number2.intValue();
                        int value8 = this.i;
                        z7.h item6 = z7.l.q(value8, value6);
                        this.k = item6;
                        int value9 = (value6 + value7);
                        this.i = value9;
                        if (value7 != 0) {
                            int value10 = (value9 + 0);
                            this.j = value10;
                            this.e = 1;
                            return;
                        }
                        int value11 = (value9 + 1);
                        this.j = value11;
                        this.e = 1;
                        return;
                    }
                    int value12 = this.i;
                    N8.e item7 = this.m;
                    CharSequence charSequence3 = N8.e.d(item7);
                    int value13 = N8.o.W(charSequence3);
                    z7.h item8 = new z7.h(value12, value13);
                    this.k = item8;
                    this.j = -1;
                    this.e = 1;
                    return;
                }
                int value14 = this.i;
                N8.e item9 = this.m;
                CharSequence charSequence4 = N8.e.d(item9);
                int value15 = N8.o.W(charSequence4);
                z7.h item10 = new z7.h(value14, value15);
                this.k = item10;
                this.j = -1;
                this.e = 1;
                return;
            }
            int value16 = this.l;
            int value17 = (value16 + 1);
            this.l = value17;
            N8.e item11 = this.m;
            int value18 = N8.e.e(item11);
            if (value17 >= value18) {
                int value19 = this.i;
                N8.e item12 = this.m;
                CharSequence charSequence5 = N8.e.d(item12);
                int value20 = N8.o.W(charSequence5);
                z7.h item13 = new z7.h(value19, value20);
                this.k = item13;
                this.j = -1;
                this.e = 1;
                return;
            }
            int value21 = this.j;
            N8.e item14 = this.m;
            CharSequence charSequence6 = N8.e.d(item14);
            int value22 = charSequence6.length();
            if (value21 <= value22) {
                N8.e item15 = this.m;
                kotlin.jvm.functions.Function2 function22 = N8.e.c(item15);
                N8.e item16 = this.m;
                CharSequence charSequence7 = N8.e.d(item16);
                int value23 = this.j;
                Integer integer2 = Integer.valueOf(value23);
                Object object4 = function22.invoke((Object) charSequence7, (Object) integer2);
                e7.n item17 = (e7.n) object4;
                if (item17 != null) {
                    Object object5 = item17.a();
                    Number number3 = (Number) object5;
                    int value24 = number3.intValue();
                    Object object6 = item17.b();
                    Number number4 = (Number) object6;
                    int value25 = number4.intValue();
                    int value26 = this.i;
                    z7.h item18 = z7.l.q(value26, value24);
                    this.k = item18;
                    int value27 = (value24 + value25);
                    this.i = value27;
                    if (value25 != 0) {
                        int value28 = (value27 + 0);
                        this.j = value28;
                        this.e = 1;
                        return;
                    }
                    int value29 = (value27 + 1);
                    this.j = value29;
                    this.e = 1;
                    return;
                }
                int value30 = this.i;
                N8.e item19 = this.m;
                CharSequence charSequence8 = N8.e.d(item19);
                int value31 = N8.o.W(charSequence8);
                z7.h item20 = new z7.h(value30, value31);
                this.k = item20;
                this.j = -1;
                this.e = 1;
                return;
            }
            int value32 = this.i;
            N8.e item21 = this.m;
            CharSequence charSequence9 = N8.e.d(item21);
            int value33 = N8.o.W(charSequence9);
            z7.h item22 = new z7.h(value32, value33);
            this.k = item22;
            this.j = -1;
            this.e = 1;
            return;
        }
        this.e = 0;
        this.k = null;
    }

    public z7.h b() {
        int value = this.e;
        if (value != -1) {
            int value2 = this.e;
            if (value2 == 0) {
                java.util.NoSuchElementException noSuchElementException = new java.util.NoSuchElementException();
                throw noSuchElementException;
            }
            z7.h item = this.k;
            kotlin.jvm.internal.p.e((Object) item, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.k = null;
            this.e = -1;
            return item;
        }
        this.a();
        int value3 = this.e;
        if (value3 == 0) {
            java.util.NoSuchElementException noSuchElementException2 = new java.util.NoSuchElementException();
            throw noSuchElementException2;
        }
        z7.h item2 = this.k;
        kotlin.jvm.internal.p.e((Object) item2, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.k = null;
        this.e = -1;
        return item2;
    }

    public boolean hasNext() {
        int value = this.e;
        if (value != -1) {
            int value2 = this.e;
            if (value2 != 1) {
                return false;
            }
            return true;
        }
        this.a();
        int value3 = this.e;
        if (value3 != 1) {
            return false;
        }
        return true;
    }

    public Object next() {
        z7.h item = this.b();
        return item;
    }

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }
}
