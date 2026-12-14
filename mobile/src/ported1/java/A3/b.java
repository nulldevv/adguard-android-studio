package A3;

/** FileChunkReaderWithBounds.kt */
public class b extends A3.a {
    public long d;
    public long e;
    public long f;
    public long g;
    public long h;

    public b(long value, long value2, z3.c file) {
        super(file);
        kotlin.jvm.internal.p.g((Object) file, "file");
        this.j(value, value2);
    }

    public final e7.n e(long value) {
        long value2 = this.f;
        int value3 = Long.compare(value, value2);
        if (value3 <= 0) {
            long value4 = this.e;
            long value5 = (value4 - value);
            long value6 = this.h;
            long value7 = (value5 - value6);
            long value8 = this.d;
            int value9 = Long.compare(value7, value8);
            if (value9 >= 0) {
                long value10 = (value2 - value6);
                int value11 = Long.compare(value10, value);
                if (value11 >= 0) {
                    Long item = Long.valueOf(value7);
                    Long item2 = Long.valueOf(value);
                    return new e7.n((Object) item, (Object) item2);
                }
                Long item3 = Long.valueOf(value7);
                Long item4 = Long.valueOf(value10);
                return new e7.n((Object) item3, (Object) item4);
            }
            long value12 = (value2 - value6);
            int value13 = Long.compare(value12, value);
            if (value13 >= 0) {
                Long item5 = Long.valueOf(value8);
                Long item6 = Long.valueOf(value);
                return new e7.n((Object) item5, (Object) item6);
            }
            Long item7 = Long.valueOf(value8);
            Long item8 = Long.valueOf(value12);
            return new e7.n((Object) item7, (Object) item8);
        }
        long value14 = this.d;
        Long item9 = Long.valueOf(value14);
        long value15 = this.f;
        Long item10 = Long.valueOf(value15);
        return new e7.n((Object) item9, (Object) item10);
    }

    public final boolean f() {
        long value = this.h;
        long value2 = this.f;
        int value3 = Long.compare(value, value2);
        if (value3 < 0) {
            return false;
        }
        return true;
    }

    public final byte[] g(long value) {
        long value2 = this.h;
        long value3 = this.f;
        int value4 = Long.compare(value2, value3);
        if (value4 < 0) {
            e7.n item = this.e(value);
            Object object = item.c();
            Number number = (Number) object;
            long value5 = number.longValue();
            Object object2 = item.d();
            Number number2 = (Number) object2;
            long value6 = number2.longValue();
            byte[] array = this.c(value5, value6);
            if (array == null) {
                return null;
            }
            long value7 = this.h;
            int length = array.length;
            long value8 = (long) length;
            long value9 = (value7 + value8);
            this.h = value9;
            return array;
        }
        return null;
    }

    public final void h() {
        this.h = 0L;
    }

    public final void i() {
        this.g = 0L;
    }

    public final void j(long value, long value2) {
        z3.c item = this.b();
        long value3 = item.b();
        long value4 = Math.min(value3, value);
        long value5 = Math.max(value4, 0L);
        this.d = value5;
        z3.c item2 = this.b();
        long value6 = item2.b();
        long value7 = Math.min(value6, value2);
        long value8 = Math.max(value7, 0L);
        this.e = value8;
        long value9 = this.d;
        long value10 = (value8 - value9);
        this.f = value10;
        this.i();
        this.h();
    }
}
