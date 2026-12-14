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

public final class ForceUpdateFiltersByIdsResponse extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.G.b(ForceUpdateFiltersByIdsResponse.class), y.PROTO_3);

    @A(adapter = "com.adguard.flm.protobuf.UpdateResult#ADAPTER",
            schemaIndex = 0, tag = 1)
    private final UpdateResult result;

    @A(adapter = "com.adguard.flm.protobuf.AGOuterError#ADAPTER",
            schemaIndex = 1, tag = 2)
    private final AGOuterError error;

    public ForceUpdateFiltersByIdsResponse() {
        this(null, null, e.l);
    }

    public ForceUpdateFiltersByIdsResponse(UpdateResult result, AGOuterError error, e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.result = result;
        this.error = error;
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public ForceUpdateFiltersByIdsResponse(
            UpdateResult result,
            AGOuterError error,
            e unknownFields,
            int mask,
            h marker) {
        this(
                (mask & 1) != 0 ? null : result,
                (mask & 2) != 0 ? null : error,
                (mask & 4) != 0 ? e.l : unknownFields);
    }

    public final UpdateResult getResult() {
        return result;
    }

    public final AGOuterError getError() {
        return error;
    }

    public final ForceUpdateFiltersByIdsResponse copy(UpdateResult result, AGOuterError error, e unknownFields) {
        return new ForceUpdateFiltersByIdsResponse(result, error, unknownFields);
    }

    public static ForceUpdateFiltersByIdsResponse copy$default(
            ForceUpdateFiltersByIdsResponse source,
            UpdateResult result,
            AGOuterError error,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.result : result,
                (mask & 2) != 0 ? source.error : error,
                (mask & 4) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof ForceUpdateFiltersByIdsResponse)) return false;
        ForceUpdateFiltersByIdsResponse that = (ForceUpdateFiltersByIdsResponse) other;
        return unknownFields().equals(that.unknownFields())
                && Objects.equals(this.result, that.result)
                && Objects.equals(this.error, that.error);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Objects.hashCode(this.result);
        hash = 37 * hash + Objects.hashCode(this.error);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        if (this.result != null) {
            parts.add("result=" + this.result);
        }
        if (this.error != null) {
            parts.add("error=" + this.error);
        }
        return "ForceUpdateFiltersByIdsResponse{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.ForceUpdateFiltersByIdsResponse",
                    syntax, null, "flm_interface.proto");
        }

        @Override
        public ForceUpdateFiltersByIdsResponse decode(t reader) {
            long token = reader.e();
            UpdateResult result = null;
            AGOuterError error = null;
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        result = (UpdateResult) UpdateResult.ADAPTER.decode(reader);
                        break;
                    case 2:
                        error = (AGOuterError) AGOuterError.ADAPTER.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new ForceUpdateFiltersByIdsResponse(result, error, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((ForceUpdateFiltersByIdsResponse) value);
        }

        public int encodedSize(ForceUpdateFiltersByIdsResponse value) {
            int size = value.unknownFields().u();
            size += UpdateResult.ADAPTER.encodedSizeWithTag(1, value.result);
            size += AGOuterError.ADAPTER.encodedSizeWithTag(2, value.error);
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (ForceUpdateFiltersByIdsResponse) value);
        }

        public void encode(u writer, ForceUpdateFiltersByIdsResponse value) {
            UpdateResult.ADAPTER.encodeWithTag(writer, 1, value.result);
            AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.error);
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (ForceUpdateFiltersByIdsResponse) value);
        }

        public void encode(w writer, ForceUpdateFiltersByIdsResponse value) {
            writer.g(value.unknownFields());
            AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.error);
            UpdateResult.ADAPTER.encodeWithTag(writer, 1, value.result);
        }

        @Override
        public Object redact(Object value) {
            return redact((ForceUpdateFiltersByIdsResponse) value);
        }

        public ForceUpdateFiltersByIdsResponse redact(ForceUpdateFiltersByIdsResponse value) {
            return value.copy(
                    value.result == null ? null : (UpdateResult) UpdateResult.ADAPTER.redact(value.result),
                    value.error == null ? null : (AGOuterError) AGOuterError.ADAPTER.redact(value.error),
                    e.l);
        }
    }
}
