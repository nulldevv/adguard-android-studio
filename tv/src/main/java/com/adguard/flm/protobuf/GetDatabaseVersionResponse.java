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

public final class GetDatabaseVersionResponse extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.G.b(GetDatabaseVersionResponse.class), y.PROTO_3);

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT32",
            schemaIndex = 0, tag = 1)
    private final Integer version;

    @A(adapter = "com.adguard.flm.protobuf.AGOuterError#ADAPTER",
            schemaIndex = 1, tag = 2)
    private final AGOuterError error;

    public GetDatabaseVersionResponse() {
        this(null, null, e.l);
    }

    public GetDatabaseVersionResponse(Integer version, AGOuterError error, e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.version = version;
        this.error = error;
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public GetDatabaseVersionResponse(Integer version, AGOuterError error, e unknownFields, int mask, h marker) {
        this(
                (mask & 1) != 0 ? null : version,
                (mask & 2) != 0 ? null : error,
                (mask & 4) != 0 ? e.l : unknownFields);
    }

    public final Integer getVersion() {
        return version;
    }

    public final AGOuterError getError() {
        return error;
    }

    public final GetDatabaseVersionResponse copy(Integer version, AGOuterError error, e unknownFields) {
        return new GetDatabaseVersionResponse(version, error, unknownFields);
    }

    public static GetDatabaseVersionResponse copy$default(
            GetDatabaseVersionResponse source,
            Integer version,
            AGOuterError error,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.version : version,
                (mask & 2) != 0 ? source.error : error,
                (mask & 4) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof GetDatabaseVersionResponse)) return false;
        GetDatabaseVersionResponse that = (GetDatabaseVersionResponse) other;
        return unknownFields().equals(that.unknownFields())
                && Objects.equals(this.version, that.version)
                && Objects.equals(this.error, that.error);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Objects.hashCode(this.version);
        hash = 37 * hash + Objects.hashCode(this.error);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        if (this.version != null) {
            parts.add("version=" + this.version);
        }
        if (this.error != null) {
            parts.add("error=" + this.error);
        }
        return "GetDatabaseVersionResponse{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.GetDatabaseVersionResponse",
                    syntax, null, "flm_interface.proto");
        }

        @Override
        public GetDatabaseVersionResponse decode(t reader) {
            long token = reader.e();
            Integer version = null;
            AGOuterError error = null;
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        version = (Integer) q.INT32.decode(reader);
                        break;
                    case 2:
                        error = (AGOuterError) AGOuterError.ADAPTER.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new GetDatabaseVersionResponse(version, error, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((GetDatabaseVersionResponse) value);
        }

        public int encodedSize(GetDatabaseVersionResponse value) {
            int size = value.unknownFields().u();
            size += q.INT32.encodedSizeWithTag(1, value.version);
            size += AGOuterError.ADAPTER.encodedSizeWithTag(2, value.error);
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (GetDatabaseVersionResponse) value);
        }

        public void encode(u writer, GetDatabaseVersionResponse value) {
            q.INT32.encodeWithTag(writer, 1, value.version);
            AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.error);
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (GetDatabaseVersionResponse) value);
        }

        public void encode(w writer, GetDatabaseVersionResponse value) {
            writer.g(value.unknownFields());
            AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.error);
            q.INT32.encodeWithTag(writer, 1, value.version);
        }

        @Override
        public Object redact(Object value) {
            return redact((GetDatabaseVersionResponse) value);
        }

        public GetDatabaseVersionResponse redact(GetDatabaseVersionResponse value) {
            return value.copy(
                    value.version,
                    value.error == null ? null : (AGOuterError) AGOuterError.ADAPTER.redact(value.error),
                    e.l);
        }
    }
}
