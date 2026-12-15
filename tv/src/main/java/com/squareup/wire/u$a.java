package com.squareup.wire;

import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;

/** ProtoWriter.kt */
@kotlin.Metadata(
    d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0000\u00a2\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0000\u00a2\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0000\u00a2\u0006\u0004\b\u000f\u0010\fJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0010H\u0000\u00a2\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0000\u00a2\u0006\u0004\b\u0014\u0010\fJ\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0000\u00a2\u0006\u0004\b\u0015\u0010\fJ\u0017\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010H\u0000\u00a2\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010H\u0000\u00a2\u0006\u0004\b\u0018\u0010\u0017\u00a8\u0006\u0019"},
    d2 = {"Lcom/squareup/wire/u$a;", "", "<init>", "()V", "", "fieldNumber", "Lcom/squareup/wire/d;", "fieldEncoding", "f", "(ILcom/squareup/wire/d;)I", "tag", "g", "(I)I", "value", "e", "h", "", "i", "(J)I", "n", "c", "a", "d", "(J)J", "b", "wire-runtime"},
    k = 1,
    mv = {1, 9, 0}
)
public final class u$a {
    public u$a() {
    }

    public u$a(h value) {
        this();
    }

    public final int a(int number) {
        return -(number & 1) ^ number >>> 1;
    }

    public final long b(long number) {
        return -(number & 1L) ^ number >>> 1;
    }

    public final int c(int number) {
        return number >> 31 ^ number << 1;
    }

    public final long d(long number) {
        return number >> 63 ^ number << 1;
    }

    public final int e(int value) {
        if (value >= 0) {
            value = this.h(value);
        } else {
            value = 10;
        }

        return value;
    }

    public final int f(int fieldNumber, d fieldEncoding) {
        p.f(fieldEncoding, "fieldEncoding");
        return fieldNumber << 3 | fieldEncoding.getValue$wire_runtime();
    }

    public final int g(int tag) {
        return this.h(this.f(tag, d.VARINT));
    }

    public final int h(int value) {
        if ((value & -128) == 0) {
            return 1;
        } else if ((value & -16384) == 0) {
            return 2;
        } else if ((-2097152 & value) == 0) {
            return 3;
        } else {
            byte octet;
            if ((value & -268435456) == 0) {
                octet = 4;
            } else {
                octet = 5;
            }

            return octet;
        }
    }

    public final int i(long value) {
        if ((-128L & value) == 0L) {
            return 1;
        } else if ((-16384L & value) == 0L) {
            return 2;
        } else if ((-2097152L & value) == 0L) {
            return 3;
        } else if ((-268435456L & value) == 0L) {
            return 4;
        } else if ((-34359738368L & value) == 0L) {
            return 5;
        } else if ((-4398046511104L & value) == 0L) {
            return 6;
        } else if ((-562949953421312L & value) == 0L) {
            return 7;
        } else if ((-72057594037927936L & value) == 0L) {
            return 8;
        } else {
            byte octet;
            if ((value & Long.MIN_VALUE) == 0L) {
                octet = 9;
            } else {
                octet = 10;
            }

            return octet;
        }
    }
}
