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

public final class EmptyResponse extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.G.b(EmptyResponse.class), y.PROTO_3);

    @A(adapter = "com.adguard.flm.protobuf.AGOuterError#ADAPTER",
            schemaIndex = 0, tag = 1)
    private final AGOuterError error;

    public EmptyResponse() {
        this(null, e.l);
    }

    public EmptyResponse(AGOuterError error, e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.error = error;
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public EmptyResponse(AGOuterError error, e unknownFields, int mask, h marker) {
        this((mask & 1) != 0 ? null : error, (mask & 2) != 0 ? e.l : unknownFields);
    }

    public final AGOuterError getError() {
        return error;
    }

    public final EmptyResponse copy(AGOuterError error, e unknownFields) {
        return new EmptyResponse(error, unknownFields);
    }

    public static EmptyResponse copy$default(
            EmptyResponse source,
            AGOuterError error,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.error : error,
                (mask & 2) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof EmptyResponse)) return false;
        EmptyResponse that = (EmptyResponse) other;
        return unknownFields().equals(that.unknownFields())
                && Objects.equals(this.error, that.error);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Objects.hashCode(this.error);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        if (this.error != null) {
            parts.add("error=" + this.error);
        }
        return "EmptyResponse{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.EmptyResponse",
                    syntax, null, "flm_interface.proto");
        }

        @Override
        public EmptyResponse decode(t reader) {
            long token = reader.e();
            AGOuterError error = null;
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        error = (AGOuterError) AGOuterError.ADAPTER.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new EmptyResponse(error, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((EmptyResponse) value);
        }

        public int encodedSize(EmptyResponse value) {
            int size = value.unknownFields().u();
            size += AGOuterError.ADAPTER.encodedSizeWithTag(1, value.error);
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (EmptyResponse) value);
        }

        public void encode(u writer, EmptyResponse value) {
            AGOuterError.ADAPTER.encodeWithTag(writer, 1, value.error);
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (EmptyResponse) value);
        }

        public void encode(w writer, EmptyResponse value) {
            writer.g(value.unknownFields());
            AGOuterError.ADAPTER.encodeWithTag(writer, 1, value.error);
        }

        @Override
        public Object redact(Object value) {
            return redact((EmptyResponse) value);
        }

        public EmptyResponse redact(EmptyResponse value) {
            return value.copy(
                    value.error == null ? null : (AGOuterError) AGOuterError.ADAPTER.redact(value.error),
                    e.l);
        }
    }
}
