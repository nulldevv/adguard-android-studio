package com.squareup.wire;

import java.time.Instant;
import kotlin.reflect.KClass;

/** ProtoAdapter.kt */
@kotlin.Metadata(
    d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u0001J\u001b\u0010\u0006\u001a\u00020\u00052\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016\u00a2\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016\u00a2\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\r2\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00060\u0002j\u0002`\u00032\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016\u00a2\u0006\u0004\b\u0014\u0010\u0015\u00a8\u0006\u0016"},
    d2 = {"com/squareup/wire/r$g", "Lcom/squareup/wire/q;", "Ljava/time/Instant;", "Lcom/squareup/wire/Instant;", "value", "", "d", "(Ljava/time/Instant;)I", "Lcom/squareup/wire/u;", "writer", "Le7/E;", "b", "(Lcom/squareup/wire/u;Ljava/time/Instant;)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;Ljava/time/Instant;)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/time/Instant;", "e", "(Ljava/time/Instant;)Ljava/time/Instant;", "wire-runtime"},
    k = 1,
    mv = {1, 9, 0}
)
public final class r$g extends q {
    public r$g(d value, KClass kClass, y value2) {
        super(value, kClass, "type.googleapis.com/google.protobuf.Timestamp", value2);
    }

    public Instant a(t reader) {
        kotlin.jvm.internal.p.g(reader, "reader");
        long number = reader.e();
        long number2 = 0L;
        int number3 = 0;

        while (true) {
            int number4 = reader.j();
            if (number4 == -1) {
                reader.f(number);
                Instant instant = Instant.ofEpochSecond(number2, number3);
                kotlin.jvm.internal.p.f(instant, "ofEpochSecond(...)");
                return instant;
            }

            if (number4 != 1) {
                if (number4 != 2) {
                    reader.p(number4);
                } else {
                    number3 = ((Number)q.INT32.decode(reader)).intValue();
                }
            } else {
                number2 = ((Number)q.INT64.decode(reader)).longValue();
            }
        }
    }

    public void b(u writer, Instant value) {
        kotlin.jvm.internal.p.g(writer, "writer");
        kotlin.jvm.internal.p.g(value, "value");
        long epochSecond = value.getEpochSecond();
        if (epochSecond != 0L) {
            q.INT64.encodeWithTag(writer, 1, epochSecond);
        }

        int nano = value.getNano();
        if (nano != 0) {
            q.INT32.encodeWithTag(writer, 2, nano);
        }
    }

    public void c(w writer, Instant value) {
        kotlin.jvm.internal.p.g(writer, "writer");
        kotlin.jvm.internal.p.g(value, "value");
        int nano = value.getNano();
        if (nano != 0) {
            q.INT32.encodeWithTag(writer, 2, nano);
        }

        long epochSecond = value.getEpochSecond();
        if (epochSecond != 0L) {
            q.INT64.encodeWithTag(writer, 1, epochSecond);
        }
    }

    public int d(Instant value) {
        kotlin.jvm.internal.p.g(value, "value");
        long epochSecond = value.getEpochSecond();
        int number;
        if (epochSecond != 0L) {
            number = q.INT64.encodedSizeWithTag(1, epochSecond);
        } else {
            number = 0;
        }

        int nano = value.getNano();
        int number2 = number;
        if (nano != 0) {
            number2 = number + q.INT32.encodedSizeWithTag(2, nano);
        }

        return number2;
    }

    public Object decode(t value) {
        return this.a(value);
    }

    public Instant e(Instant value) {
        kotlin.jvm.internal.p.g(value, "value");
        return value;
    }

    public void encode(u value, Object value2) {
        this.b(value, (Instant)value2);
    }

    public void encode(w value, Object value2) {
        this.c(value, (Instant)value2);
    }

    public int encodedSize(Object value) {
        return this.d((Instant)value);
    }

    public Object redact(Object value) {
        return this.e((Instant)value);
    }
}
