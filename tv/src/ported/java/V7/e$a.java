package V7;

/** Strings.kt */
public final class e$a implements java.util.Iterator, C6.a {
    public int e;
    public int i;
    public int j;
    public H6.h k;
    public int l;
    public final V7.e m;

    public e$a(V7.e item) {
        this.m = item;
        this.e = -1;
        int value = V7.e.e(item);
        CharSequence charSequence = V7.e.c(item);
        int value2 = charSequence.length();
        int value3 = H6.l.i(value, 0, value2);
        this.i = value3;
        this.j = value3;
    }

    private final void a() {
        int value = this.j;
        if (value >= 0) {
            V7.e item = this.m;
            int value2 = V7.e.d(item);
            if (value2 <= 0) {
                int value3 = this.j;
                V7.e item2 = this.m;
                CharSequence charSequence = V7.e.c(item2);
                int value4 = charSequence.length();
                if (value3 <= value4) {
                    V7.e item3 = this.m;
                    kotlin.jvm.functions.Function2 function2 = V7.e.b(item3);
                    V7.e item4 = this.m;
                    CharSequence charSequence2 = V7.e.c(item4);
                    int value5 = this.j;
                    Integer integer = Integer.valueOf(value5);
                    Object object = function2.invoke((Object) charSequence2, (Object) integer);
                    m6.n item5 = (m6.n) object;
                    if (item5 != null) {
                        Object object2 = item5.a();
                        Number number = (Number) object2;
                        int value6 = number.intValue();
                        Object object3 = item5.b();
                        Number number2 = (Number) object3;
                        int value7 = number2.intValue();
                        int value8 = this.i;
                        H6.h item6 = H6.l.o(value8, value6);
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
                    V7.e item7 = this.m;
                    CharSequence charSequence3 = V7.e.c(item7);
                    int value13 = V7.o.W(charSequence3);
                    H6.h item8 = new H6.h(value12, value13);
                    this.k = item8;
                    this.j = -1;
                    this.e = 1;
                    return;
                }
                int value14 = this.i;
                V7.e item9 = this.m;
                CharSequence charSequence4 = V7.e.c(item9);
                int value15 = V7.o.W(charSequence4);
                H6.h item10 = new H6.h(value14, value15);
                this.k = item10;
                this.j = -1;
                this.e = 1;
                return;
            }
            int value16 = this.l;
            int value17 = (value16 + 1);
            this.l = value17;
            V7.e item11 = this.m;
            int value18 = V7.e.d(item11);
            if (value17 >= value18) {
                int value19 = this.i;
                V7.e item12 = this.m;
                CharSequence charSequence5 = V7.e.c(item12);
                int value20 = V7.o.W(charSequence5);
                H6.h item13 = new H6.h(value19, value20);
                this.k = item13;
                this.j = -1;
                this.e = 1;
                return;
            }
            int value21 = this.j;
            V7.e item14 = this.m;
            CharSequence charSequence6 = V7.e.c(item14);
            int value22 = charSequence6.length();
            if (value21 <= value22) {
                V7.e item15 = this.m;
                kotlin.jvm.functions.Function2 function22 = V7.e.b(item15);
                V7.e item16 = this.m;
                CharSequence charSequence7 = V7.e.c(item16);
                int value23 = this.j;
                Integer integer2 = Integer.valueOf(value23);
                Object object4 = function22.invoke((Object) charSequence7, (Object) integer2);
                m6.n item17 = (m6.n) object4;
                if (item17 != null) {
                    Object object5 = item17.a();
                    Number number3 = (Number) object5;
                    int value24 = number3.intValue();
                    Object object6 = item17.b();
                    Number number4 = (Number) object6;
                    int value25 = number4.intValue();
                    int value26 = this.i;
                    H6.h item18 = H6.l.o(value26, value24);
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
                V7.e item19 = this.m;
                CharSequence charSequence8 = V7.e.c(item19);
                int value31 = V7.o.W(charSequence8);
                H6.h item20 = new H6.h(value30, value31);
                this.k = item20;
                this.j = -1;
                this.e = 1;
                return;
            }
            int value32 = this.i;
            V7.e item21 = this.m;
            CharSequence charSequence9 = V7.e.c(item21);
            int value33 = V7.o.W(charSequence9);
            H6.h item22 = new H6.h(value32, value33);
            this.k = item22;
            this.j = -1;
            this.e = 1;
            return;
        }
        this.e = 0;
        this.k = null;
    }

    public H6.h b() {
        int value = this.e;
        if (value != -1) {
            int value2 = this.e;
            if (value2 == 0) {
                java.util.NoSuchElementException noSuchElementException = new java.util.NoSuchElementException();
                throw noSuchElementException;
            }
            H6.h item = this.k;
            kotlin.jvm.internal.p.d((Object) item, "null cannot be cast to non-null type kotlin.ranges.IntRange");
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
        H6.h item2 = this.k;
        kotlin.jvm.internal.p.d((Object) item2, "null cannot be cast to non-null type kotlin.ranges.IntRange");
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
        H6.h item = this.b();
        return item;
    }

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }
}
