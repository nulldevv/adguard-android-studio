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

public final class GenerateRandomKeyResponse extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.G.b(GenerateRandomKeyResponse.class), y.PROTO_3);

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 0, tag = 1)
    private final String key;

    @A(adapter = "com.adguard.flm.protobuf.AGOuterError#ADAPTER",
            schemaIndex = 1, tag = 2)
    private final AGOuterError error;

    public GenerateRandomKeyResponse() {
        this("", null, e.l);
    }

    public GenerateRandomKeyResponse(String key, AGOuterError error, e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.key = Objects.requireNonNull(key, "key");
        this.error = error;
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public GenerateRandomKeyResponse(String key, AGOuterError error, e unknownFields, int mask, h marker) {
        this(
                (mask & 1) != 0 ? "" : key,
                (mask & 2) != 0 ? null : error,
                (mask & 4) != 0 ? e.l : unknownFields);
    }

    public final String getKey() {
        return key;
    }

    public final AGOuterError getError() {
        return error;
    }

    public final GenerateRandomKeyResponse copy(String key, AGOuterError error, e unknownFields) {
        return new GenerateRandomKeyResponse(key, error, unknownFields);
    }

    public static GenerateRandomKeyResponse copy$default(
            GenerateRandomKeyResponse source,
            String key,
            AGOuterError error,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.key : key,
                (mask & 2) != 0 ? source.error : error,
                (mask & 4) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof GenerateRandomKeyResponse)) return false;
        GenerateRandomKeyResponse that = (GenerateRandomKeyResponse) other;
        return unknownFields().equals(that.unknownFields())
                && Objects.equals(this.key, that.key)
                && Objects.equals(this.error, that.error);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Objects.hashCode(this.key);
        hash = 37 * hash + Objects.hashCode(this.error);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        parts.add("key=" + M5.d.f(this.key));
        if (this.error != null) {
            parts.add("error=" + this.error);
        }
        return "GenerateRandomKeyResponse{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.GenerateRandomKeyResponse",
                    syntax, null, "flm_interface.proto");
        }

        @Override
        public GenerateRandomKeyResponse decode(t reader) {
            long token = reader.e();
            String key = "";
            AGOuterError error = null;
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        key = (String) q.STRING.decode(reader);
                        break;
                    case 2:
                        error = (AGOuterError) AGOuterError.ADAPTER.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new GenerateRandomKeyResponse(key, error, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((GenerateRandomKeyResponse) value);
        }

        public int encodedSize(GenerateRandomKeyResponse value) {
            int size = value.unknownFields().u();
            if (!value.key.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(1, value.key);
            }
            size += AGOuterError.ADAPTER.encodedSizeWithTag(2, value.error);
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (GenerateRandomKeyResponse) value);
        }

        public void encode(u writer, GenerateRandomKeyResponse value) {
            if (!value.key.isEmpty()) {
                q.STRING.encodeWithTag(writer, 1, value.key);
            }
            AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.error);
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (GenerateRandomKeyResponse) value);
        }

        public void encode(w writer, GenerateRandomKeyResponse value) {
            writer.g(value.unknownFields());
            AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.error);
            if (!value.key.isEmpty()) {
                q.STRING.encodeWithTag(writer, 1, value.key);
            }
        }

        @Override
        public Object redact(Object value) {
            return redact((GenerateRandomKeyResponse) value);
        }

        public GenerateRandomKeyResponse redact(GenerateRandomKeyResponse value) {
            return value.copy(
                    value.key,
                    value.error == null ? null : (AGOuterError) AGOuterError.ADAPTER.redact(value.error),
                    e.l);
        }
    }
}
