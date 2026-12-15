package com.squareup.wire;

import kotlin.jvm.internal.p;
import kotlin.reflect.KClass;
import m6.E;

/** ProtoAdapter.kt */
@kotlin.Metadata(
    d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\b\u0012\u0010\u0013\u00a8\u0006\u0014"},
    d2 = {"com/squareup/wire/r$d", "Lcom/squareup/wire/q;", "Lm6/E;", "value", "", "d", "(Lm6/E;)I", "Lcom/squareup/wire/u;", "writer", "b", "(Lcom/squareup/wire/u;Lm6/E;)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;Lm6/E;)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)V", "e", "(Lm6/E;)V", "wire-runtime"},
    k = 1,
    mv = {1, 9, 0}
)
public final class r$d extends q {
    public r$d(d value, KClass kClass, y value2) {
        super(value, kClass, "type.googleapis.com/google.protobuf.Empty", value2);
    }

    public void a(t reader) {
        p.f(reader, "reader");
        long number = reader.e();

        while (true) {
            int number2 = reader.j();
            if (number2 == -1) {
                reader.f(number);
                return;
            }

            reader.p(number2);
        }
    }

    public void b(u writer, E value) {
        p.f(writer, "writer");
        p.f(value, "value");
    }

    public void c(w writer, E value) {
        p.f(writer, "writer");
        p.f(value, "value");
    }

    public int d(E value) {
        p.f(value, "value");
        return 0;
    }

    public Object decode(t value) {
        this.a(value);
        return E.a;
    }

    public void e(E value) {
        p.f(value, "value");
    }

    public void encode(u value, Object value2) {
        this.b(value, (E)value2);
    }

    public void encode(w value, Object value2) {
        this.c(value, (E)value2);
    }

    public int encodedSize(Object value) {
        return this.d((E)value);
    }

    public Object redact(Object value) {
        this.e((E)value);
        return E.a;
    }
}
