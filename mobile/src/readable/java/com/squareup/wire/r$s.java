package com.squareup.wire;

import kotlin.jvm.internal.p;
import kotlin.reflect.KClass;

/** ProtoAdapter.kt */
@kotlin.Metadata(
    d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001J\u0019\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00018\u0000H\u0016\u00a2\u0006\u0004\b\u0004\u0010\u0005J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0002\u001a\u0004\u0018\u00018\u0000H\u0016\u00a2\u0006\u0004\b\t\u0010\nJ!\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000b2\b\u0010\u0002\u001a\u0004\u0018\u00018\u0000H\u0016\u00a2\u0006\u0004\b\t\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0011\u001a\u0004\u0018\u00018\u00002\b\u0010\u0002\u001a\u0004\u0018\u00018\u0000H\u0016\u00a2\u0006\u0004\b\u0011\u0010\u0012\u00a8\u0006\u0013"},
    d2 = {"com/squareup/wire/r$s", "Lcom/squareup/wire/q;", "value", "", "encodedSize", "(Ljava/lang/Object;)I", "Lcom/squareup/wire/u;", "writer", "Le7/E;", "encode", "(Lcom/squareup/wire/u;Ljava/lang/Object;)V", "Lcom/squareup/wire/w;", "(Lcom/squareup/wire/w;Ljava/lang/Object;)V", "Lcom/squareup/wire/t;", "reader", "decode", "(Lcom/squareup/wire/t;)Ljava/lang/Object;", "redact", "(Ljava/lang/Object;)Ljava/lang/Object;", "wire-runtime"},
    k = 1,
    mv = {1, 9, 0}
)
public final class r$s extends q {
    public final q a;

    public r$s(String text, q value, d value2, KClass kClass, y value3, Object value4) {
        super(value2, kClass, text, value3, value4);
        this.a = value;
    }

    public Object decode(t reader) {
        p.g(reader, "reader");
        Object identity = this.a.getIdentity();
        q value = this.a;
        long number = reader.e();

        while (true) {
            int number2 = reader.j();
            if (number2 == -1) {
                reader.f(number);
                return identity;
            }

            if (number2 == 1) {
                identity = value.decode(reader);
            } else {
                reader.p(number2);
            }
        }
    }

    public void encode(u writer, Object value) {
        p.g(writer, "writer");
        if (value != null && !p.b(value, this.a.getIdentity())) {
            this.a.encodeWithTag(writer, 1, value);
        }
    }

    public void encode(w writer, Object value) {
        p.g(writer, "writer");
        if (value != null && !p.b(value, this.a.getIdentity())) {
            this.a.encodeWithTag(writer, 1, value);
        }
    }

    public int encodedSize(Object value) {
        return value != null && !p.b(value, this.a.getIdentity()) ? this.a.encodedSizeWithTag(1, value) : 0;
    }

    public Object redact(Object value) {
        return value == null ? null : this.a.redact(value);
    }
}
