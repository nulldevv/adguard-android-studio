package com.adguard.flm.protobuf;

import com.squareup.wire.A;
import com.squareup.wire.d;
import com.squareup.wire.m;
import com.squareup.wire.m$a;
import com.squareup.wire.q;
import com.squareup.wire.t;
import com.squareup.wire.u;
import com.squareup.wire.w;
import com.squareup.wire.y;
import h8.e;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.h;
import kotlin.reflect.KClass;

public final class MovedFilterInfo extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.G.b(MovedFilterInfo.class), y.PROTO_3);

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "previousId",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 0, tag = 1)
    private final int previous_id;

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "newId",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 1, tag = 2)
    private final int new_id;

    public MovedFilterInfo() {
        this(0, 0, e.l);
    }

    public MovedFilterInfo(int previous_id, int new_id, e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.previous_id = previous_id;
        this.new_id = new_id;
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public MovedFilterInfo(int previous_id, int new_id, e unknownFields, int mask, h marker) {
        this(
                (mask & 1) != 0 ? 0 : previous_id,
                (mask & 2) != 0 ? 0 : new_id,
                (mask & 4) != 0 ? e.l : unknownFields);
    }

    public final int getPrevious_id() {
        return previous_id;
    }

    public final int getNew_id() {
        return new_id;
    }

    public final MovedFilterInfo copy(int previous_id, int new_id, e unknownFields) {
        return new MovedFilterInfo(previous_id, new_id, unknownFields);
    }

    public static MovedFilterInfo copy$default(
            MovedFilterInfo source,
            int previous_id,
            int new_id,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.previous_id : previous_id,
                (mask & 2) != 0 ? source.new_id : new_id,
                (mask & 4) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof MovedFilterInfo)) return false;
        MovedFilterInfo that = (MovedFilterInfo) other;
        return unknownFields().equals(that.unknownFields())
                && this.previous_id == that.previous_id
                && this.new_id == that.new_id;
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Integer.hashCode(this.previous_id);
        hash = 37 * hash + Integer.hashCode(this.new_id);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        parts.add("previous_id=" + this.previous_id);
        parts.add("new_id=" + this.new_id);
        return "MovedFilterInfo{" + String.join(", ", parts) + "}";
    }

    @Override
    public m$a newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    public static final class Companion {
        private Companion() {}

        public Companion(h marker) {
            this();
        }
    }

    public static final class Companion$ADAPTER$1 extends q {
        public Companion$ADAPTER$1(d encoding, KClass type, y syntax) {
            super(encoding, type, "type.googleapis.com/filter_list_manager.MovedFilterInfo",
                    syntax, null, "misc_models.proto");
        }

        @Override
        public MovedFilterInfo decode(t reader) {
            long token = reader.e();
            int previous_id = 0;
            int new_id = 0;
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        previous_id = (Integer) q.INT32.decode(reader);
                        break;
                    case 2:
                        new_id = (Integer) q.INT32.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new MovedFilterInfo(previous_id, new_id, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((MovedFilterInfo) value);
        }

        public int encodedSize(MovedFilterInfo value) {
            int size = value.unknownFields().u();
            if (value.previous_id != 0) {
                size += q.INT32.encodedSizeWithTag(1, value.previous_id);
            }
            if (value.new_id != 0) {
                size += q.INT32.encodedSizeWithTag(2, value.new_id);
            }
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (MovedFilterInfo) value);
        }

        public void encode(u writer, MovedFilterInfo value) {
            if (value.previous_id != 0) {
                q.INT32.encodeWithTag(writer, 1, value.previous_id);
            }
            if (value.new_id != 0) {
                q.INT32.encodeWithTag(writer, 2, value.new_id);
            }
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (MovedFilterInfo) value);
        }

        public void encode(w writer, MovedFilterInfo value) {
            writer.g(value.unknownFields());
            if (value.new_id != 0) {
                q.INT32.encodeWithTag(writer, 2, value.new_id);
            }
            if (value.previous_id != 0) {
                q.INT32.encodeWithTag(writer, 1, value.previous_id);
            }
        }

        @Override
        public Object redact(Object value) {
            return redact((MovedFilterInfo) value);
        }

        public MovedFilterInfo redact(MovedFilterInfo value) {
            return value.copy(value.previous_id, value.new_id, e.l);
        }
    }
}
