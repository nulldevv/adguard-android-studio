package Z8;

/** Segment.kt */
public final class o {
    public static final Z8.o$a h;
    public final byte[] a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public Z8.o f;
    public Z8.o g;

    static {
        Z8.o$a item = new Z8.o$a((kotlin.jvm.internal.h) null);
        h = item;
    }

    public o() {
        byte[] array = new byte[8192];
        this.a = array;
        this.e = true;
        this.d = false;
    }

    public o(byte[] data, int value, int value2, boolean flag, boolean flag2) {
        kotlin.jvm.internal.p.g((Object) data, "data");
        this.a = data;
        this.b = value;
        this.c = value2;
        this.d = flag;
        this.e = flag2;
    }

    public final void a() {
        Z8.o item = this.g;
        if (item == this) {
            String text = "cannot compact".toString();
            IllegalStateException illegalStateException = new IllegalStateException(text);
            throw illegalStateException;
        }
        kotlin.jvm.internal.p.d((Object) item);
        boolean flag = item.e;
        if (flag) {
            int value = this.c;
            int value2 = this.b;
            int value3 = (value - value2);
            Z8.o item2 = this.g;
            kotlin.jvm.internal.p.d((Object) item2);
            int value4 = item2.c;
            int value5 = (8192 - value4);
            Z8.o item3 = this.g;
            kotlin.jvm.internal.p.d((Object) item3);
            boolean flag2 = item3.d;
            if (!flag2) {
                Z8.o item4 = this.g;
                kotlin.jvm.internal.p.d((Object) item4);
                int value6 = item4.b;
                int value7 = (value5 + value6);
                if (value3 <= value7) {
                    Z8.o item5 = this.g;
                    kotlin.jvm.internal.p.d((Object) item5);
                    this.f(item5, value3);
                    this.b();
                    Z8.p.b(this);
                    return;
                }
                return;
            }
            int value8 = (value5 + 0);
            if (value3 <= value8) {
                Z8.o item6 = this.g;
                kotlin.jvm.internal.p.d((Object) item6);
                this.f(item6, value3);
                this.b();
                Z8.p.b(this);
                return;
            }
            return;
        }
    }

    public final Z8.o b() {
        Z8.o item = this.f;
        if (item == this) {
            Z8.o item2 = this.g;
            kotlin.jvm.internal.p.d((Object) item2);
            Z8.o item3 = this.f;
            item2.f = item3;
            Z8.o item4 = this.f;
            kotlin.jvm.internal.p.d((Object) item4);
            Z8.o item5 = this.g;
            item4.g = item5;
            this.f = null;
            this.g = null;
            return null;
        }
        Z8.o item6 = this.g;
        kotlin.jvm.internal.p.d((Object) item6);
        Z8.o item7 = this.f;
        item6.f = item7;
        Z8.o item8 = this.f;
        kotlin.jvm.internal.p.d((Object) item8);
        Z8.o item9 = this.g;
        item8.g = item9;
        this.f = null;
        this.g = null;
        return item;
    }

    public final Z8.o c(Z8.o segment) {
        kotlin.jvm.internal.p.g((Object) segment, "segment");
        segment.g = this;
        Z8.o item = this.f;
        segment.f = item;
        Z8.o item2 = this.f;
        kotlin.jvm.internal.p.d((Object) item2);
        item2.g = segment;
        this.f = segment;
        return segment;
    }

    public final Z8.o d() {
        this.d = true;
        byte[] array = this.a;
        int value = this.b;
        int value2 = this.c;
        Z8.o item = new Z8.o(array, value, value2, true, false);
        return item;
    }

    public final Z8.o e(int value) {
        if (value <= 0) {
            String text = "byteCount out of range".toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        int value2 = this.c;
        int value3 = this.b;
        int value4 = (value2 - value3);
        if (value > value4) {
            String text2 = "byteCount out of range".toString();
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text2);
            throw illegalArgumentException2;
        }
        if (value < 1024) {
            Z8.o item = Z8.p.c();
            byte[] array = this.a;
            byte[] array2 = item.a;
            int value5 = this.b;
            int value6 = (value5 + value);
            f7.i.i(array, array2, 0, value5, value6, 2, (Object) null);
            int value7 = item.b;
            int value8 = (value7 + value);
            item.c = value8;
            int value9 = this.b;
            int value10 = (value9 + value);
            this.b = value10;
            Z8.o item2 = this.g;
            kotlin.jvm.internal.p.d((Object) item2);
            item2.c(item);
            return item;
        }
        Z8.o item3 = this.d();
        int value11 = item3.b;
        int value12 = (value11 + value);
        item3.c = value12;
        int value13 = this.b;
        int value14 = (value13 + value);
        this.b = value14;
        Z8.o item4 = this.g;
        kotlin.jvm.internal.p.d((Object) item4);
        item4.c(item3);
        return item3;
    }

    public final void f(Z8.o sink, int value) {
        kotlin.jvm.internal.p.g((Object) sink, "sink");
        boolean flag = sink.e;
        if (!flag) {
            String text = "only owner can write".toString();
            IllegalStateException illegalStateException = new IllegalStateException(text);
            throw illegalStateException;
        }
        int value2 = sink.c;
        int value3 = (value2 + value);
        if (value3 <= 8192) {
            byte[] array = this.a;
            byte[] array2 = sink.a;
            int value4 = sink.c;
            int value5 = this.b;
            int value6 = (value5 + value);
            f7.i.g(array, array2, value4, value5, value6);
            int value7 = sink.c;
            int value8 = (value7 + value);
            sink.c = value8;
            int value9 = this.b;
            int value10 = (value9 + value);
            this.b = value10;
            return;
        }
        boolean flag2 = sink.d;
        if (flag2) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
            throw illegalArgumentException;
        }
        int value11 = (value2 + value);
        int value12 = sink.b;
        int value13 = (value11 - value12);
        if (value13 > 8192) {
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException();
            throw illegalArgumentException2;
        }
        byte[] array3 = sink.a;
        f7.i.i(array3, array3, 0, value12, value2, 2, (Object) null);
        int value14 = sink.c;
        int value15 = sink.b;
        int value16 = (value14 - value15);
        sink.c = value16;
        sink.b = 0;
        byte[] array4 = this.a;
        byte[] array5 = sink.a;
        int value17 = sink.c;
        int value18 = this.b;
        int value19 = (value18 + value);
        f7.i.g(array4, array5, value17, value18, value19);
        int value20 = sink.c;
        int value21 = (value20 + value);
        sink.c = value21;
        int value22 = this.b;
        int value23 = (value22 + value);
        this.b = value23;
    }
}
