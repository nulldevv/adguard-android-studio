package com.squareup.wire;

import java.time.Duration;
import kotlin.reflect.KClass;

/** ProtoAdapter.kt */
@kotlin.Metadata(
    d1 = {"\u0000A\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u0001J\u001b\u0010\u0006\u001a\u00020\u00052\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016\u00a2\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016\u00a2\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\r2\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00060\u0002j\u0002`\u00032\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016\u00a2\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0019\u001a\u00020\u0016*\u00060\u0002j\u0002`\u00038BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001b\u001a\u00020\u0005*\u00060\u0002j\u0002`\u00038BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001a\u0010\u0007\u00a8\u0006\u001c"},
    d2 = {"com/squareup/wire/r$c", "Lcom/squareup/wire/q;", "Ljava/time/Duration;", "Lcom/squareup/wire/Duration;", "value", "", "d", "(Ljava/time/Duration;)I", "Lcom/squareup/wire/u;", "writer", "Le7/E;", "b", "(Lcom/squareup/wire/u;Ljava/time/Duration;)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;Ljava/time/Duration;)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/time/Duration;", "g", "(Ljava/time/Duration;)Ljava/time/Duration;", "", "f", "(Ljava/time/Duration;)J", "sameSignSeconds", "e", "sameSignNanos", "wire-runtime"},
    k = 1,
    mv = {1, 9, 0}
)
public final class r$c extends q {
    public r$c(d value, KClass kClass, y value2) {
        super(value, kClass, "type.googleapis.com/google.protobuf.Duration", value2);
    }

    public Duration a(t reader) {
        kotlin.jvm.internal.p.g(reader, "reader");
        long number = reader.e();
        long number2 = 0L;
        int number3 = 0;

        while (true) {
            int number4 = reader.j();
            if (number4 == -1) {
                reader.f(number);
                Duration duration = Duration.ofSeconds(number2, number3);
                kotlin.jvm.internal.p.f(duration, "ofSeconds(...)");
                return duration;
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

    public void b(u writer, Duration value) {
        kotlin.jvm.internal.p.g(writer, "writer");
        kotlin.jvm.internal.p.g(value, "value");
        long number = this.f(value);
        if (number != 0L) {
            q.INT64.encodeWithTag(writer, 1, number);
        }

        int number2 = this.e(value);
        if (number2 != 0) {
            q.INT32.encodeWithTag(writer, 2, number2);
        }
    }

    public void c(w writer, Duration value) {
        kotlin.jvm.internal.p.g(writer, "writer");
        kotlin.jvm.internal.p.g(value, "value");
        int number = this.e(value);
        if (number != 0) {
            q.INT32.encodeWithTag(writer, 2, number);
        }

        long number2 = this.f(value);
        if (number2 != 0L) {
            q.INT64.encodeWithTag(writer, 1, number2);
        }
    }

    public int d(Duration value) {
        kotlin.jvm.internal.p.g(value, "value");
        long number = this.f(value);
        int number2;
        if (number != 0L) {
            number2 = q.INT64.encodedSizeWithTag(1, number);
        } else {
            number2 = 0;
        }

        int number3 = this.e(value);
        int number4 = number2;
        if (number3 != 0) {
            number4 = number2 + q.INT32.encodedSizeWithTag(2, number3);
        }

        return number4;
    }

    public Object decode(t value) {
        return this.a(value);
    }

    public final int e(Duration duration) {
        int nano;
        if (duration.getSeconds() < 0L && duration.getNano() != 0) {
            nano = duration.getNano() - 1000000000;
        } else {
            nano = duration.getNano();
        }

        return nano;
    }

    public void encode(u value, Object value2) {
        this.b(value, (Duration)value2);
    }

    public void encode(w value, Object value2) {
        this.c(value, (Duration)value2);
    }

    public int encodedSize(Object value) {
        return this.d((Duration)value);
    }

    public final long f(Duration duration) {
        long seconds;
        if (duration.getSeconds() < 0L && duration.getNano() != 0) {
            seconds = duration.getSeconds() + 1L;
        } else {
            seconds = duration.getSeconds();
        }

        return seconds;
    }

    public Duration g(Duration value) {
        kotlin.jvm.internal.p.g(value, "value");
        return value;
    }

    public Object redact(Object value) {
        return this.g((Duration)value);
    }
}
