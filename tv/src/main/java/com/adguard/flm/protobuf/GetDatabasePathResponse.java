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

public final class GetDatabasePathResponse extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.G.b(GetDatabasePathResponse.class), y.PROTO_3);

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 0, tag = 1)
    private final String path;

    @A(adapter = "com.adguard.flm.protobuf.AGOuterError#ADAPTER",
            schemaIndex = 1, tag = 2)
    private final AGOuterError error;

    public GetDatabasePathResponse() {
        this("", null, e.l);
    }

    public GetDatabasePathResponse(String path, AGOuterError error, e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.path = Objects.requireNonNull(path, "path");
        this.error = error;
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public GetDatabasePathResponse(String path, AGOuterError error, e unknownFields, int mask, h marker) {
        this(
                (mask & 1) != 0 ? "" : path,
                (mask & 2) != 0 ? null : error,
                (mask & 4) != 0 ? e.l : unknownFields);
    }

    public final String getPath() {
        return path;
    }

    public final AGOuterError getError() {
        return error;
    }

    public final GetDatabasePathResponse copy(String path, AGOuterError error, e unknownFields) {
        return new GetDatabasePathResponse(path, error, unknownFields);
    }

    public static GetDatabasePathResponse copy$default(
            GetDatabasePathResponse source,
            String path,
            AGOuterError error,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.path : path,
                (mask & 2) != 0 ? source.error : error,
                (mask & 4) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof GetDatabasePathResponse)) return false;
        GetDatabasePathResponse that = (GetDatabasePathResponse) other;
        return unknownFields().equals(that.unknownFields())
                && Objects.equals(this.path, that.path)
                && Objects.equals(this.error, that.error);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Objects.hashCode(this.path);
        hash = 37 * hash + Objects.hashCode(this.error);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        parts.add("path=" + M5.d.f(this.path));
        if (this.error != null) {
            parts.add("error=" + this.error);
        }
        return "GetDatabasePathResponse{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.GetDatabasePathResponse",
                    syntax, null, "flm_interface.proto");
        }

        @Override
        public GetDatabasePathResponse decode(t reader) {
            long token = reader.e();
            String path = "";
            AGOuterError error = null;
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        path = (String) q.STRING.decode(reader);
                        break;
                    case 2:
                        error = (AGOuterError) AGOuterError.ADAPTER.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new GetDatabasePathResponse(path, error, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((GetDatabasePathResponse) value);
        }

        public int encodedSize(GetDatabasePathResponse value) {
            int size = value.unknownFields().u();
            if (!value.path.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(1, value.path);
            }
            size += AGOuterError.ADAPTER.encodedSizeWithTag(2, value.error);
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (GetDatabasePathResponse) value);
        }

        public void encode(u writer, GetDatabasePathResponse value) {
            if (!value.path.isEmpty()) {
                q.STRING.encodeWithTag(writer, 1, value.path);
            }
            AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.error);
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (GetDatabasePathResponse) value);
        }

        public void encode(w writer, GetDatabasePathResponse value) {
            writer.g(value.unknownFields());
            AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.error);
            if (!value.path.isEmpty()) {
                q.STRING.encodeWithTag(writer, 1, value.path);
            }
        }

        @Override
        public Object redact(Object value) {
            return redact((GetDatabasePathResponse) value);
        }

        public GetDatabasePathResponse redact(GetDatabasePathResponse value) {
            return value.copy(
                    value.path,
                    value.error == null ? null : (AGOuterError) AGOuterError.ADAPTER.redact(value.error),
                    e.l);
        }
    }
}
