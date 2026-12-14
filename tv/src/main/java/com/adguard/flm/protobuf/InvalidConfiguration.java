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

public final class InvalidConfiguration extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.G.b(InvalidConfiguration.class), y.PROTO_3);

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 0, tag = 1)
    private final String msg;

    public InvalidConfiguration() {
        this("", e.l);
    }

    public InvalidConfiguration(String msg, e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.msg = Objects.requireNonNull(msg, "msg");
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public InvalidConfiguration(String msg, e unknownFields, int mask, h marker) {
        this((mask & 1) != 0 ? "" : msg, (mask & 2) != 0 ? e.l : unknownFields);
    }

    public final String getMsg() {
        return msg;
    }

    public final InvalidConfiguration copy(String msg, e unknownFields) {
        return new InvalidConfiguration(msg, unknownFields);
    }

    public static InvalidConfiguration copy$default(
            InvalidConfiguration source,
            String msg,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.msg : msg,
                (mask & 2) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof InvalidConfiguration)) return false;
        InvalidConfiguration that = (InvalidConfiguration) other;
        return unknownFields().equals(that.unknownFields())
                && Objects.equals(this.msg, that.msg);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Objects.hashCode(this.msg);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        parts.add("msg=" + M5.d.f(this.msg));
        return "InvalidConfiguration{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.InvalidConfiguration",
                    syntax, null, "outer_error.proto");
        }

        @Override
        public InvalidConfiguration decode(t reader) {
            long token = reader.e();
            String msg = "";
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        msg = (String) q.STRING.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new InvalidConfiguration(msg, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((InvalidConfiguration) value);
        }

        public int encodedSize(InvalidConfiguration value) {
            int size = value.unknownFields().u();
            if (!value.msg.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(1, value.msg);
            }
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (InvalidConfiguration) value);
        }

        public void encode(u writer, InvalidConfiguration value) {
            if (!value.msg.isEmpty()) {
                q.STRING.encodeWithTag(writer, 1, value.msg);
            }
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (InvalidConfiguration) value);
        }

        public void encode(w writer, InvalidConfiguration value) {
            writer.g(value.unknownFields());
            if (!value.msg.isEmpty()) {
                q.STRING.encodeWithTag(writer, 1, value.msg);
            }
        }

        @Override
        public Object redact(Object value) {
            return redact((InvalidConfiguration) value);
        }

        public InvalidConfiguration redact(InvalidConfiguration value) {
            return value.copy(value.msg, e.l);
        }
    }
}
