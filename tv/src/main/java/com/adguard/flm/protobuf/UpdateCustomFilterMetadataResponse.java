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

public final class UpdateCustomFilterMetadataResponse extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.G.b(UpdateCustomFilterMetadataResponse.class), y.PROTO_3);

    @A(adapter = "com.squareup.wire.ProtoAdapter#BOOL",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 0, tag = 1)
    private final boolean success;

    @A(adapter = "com.adguard.flm.protobuf.AGOuterError#ADAPTER",
            schemaIndex = 1, tag = 2)
    private final AGOuterError error;

    public UpdateCustomFilterMetadataResponse() {
        this(false, null, e.l);
    }

    public UpdateCustomFilterMetadataResponse(boolean success, AGOuterError error, e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.success = success;
        this.error = error;
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public UpdateCustomFilterMetadataResponse(boolean success, AGOuterError error, e unknownFields, int mask, h marker) {
        this(
                (mask & 1) != 0 ? false : success,
                (mask & 2) != 0 ? null : error,
                (mask & 4) != 0 ? e.l : unknownFields);
    }

    public final boolean getSuccess() {
        return success;
    }

    public final AGOuterError getError() {
        return error;
    }

    public final UpdateCustomFilterMetadataResponse copy(boolean success, AGOuterError error, e unknownFields) {
        return new UpdateCustomFilterMetadataResponse(success, error, unknownFields);
    }

    public static UpdateCustomFilterMetadataResponse copy$default(
            UpdateCustomFilterMetadataResponse source,
            boolean success,
            AGOuterError error,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.success : success,
                (mask & 2) != 0 ? source.error : error,
                (mask & 4) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof UpdateCustomFilterMetadataResponse)) return false;
        UpdateCustomFilterMetadataResponse that = (UpdateCustomFilterMetadataResponse) other;
        return unknownFields().equals(that.unknownFields())
                && this.success == that.success
                && Objects.equals(this.error, that.error);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Boolean.hashCode(this.success);
        hash = 37 * hash + Objects.hashCode(this.error);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        parts.add("success=" + this.success);
        if (this.error != null) {
            parts.add("error=" + this.error);
        }
        return "UpdateCustomFilterMetadataResponse{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.UpdateCustomFilterMetadataResponse",
                    syntax, null, "flm_interface.proto");
        }

        @Override
        public UpdateCustomFilterMetadataResponse decode(t reader) {
            long token = reader.e();
            boolean success = false;
            AGOuterError error = null;
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        success = (Boolean) q.BOOL.decode(reader);
                        break;
                    case 2:
                        error = (AGOuterError) AGOuterError.ADAPTER.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new UpdateCustomFilterMetadataResponse(success, error, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((UpdateCustomFilterMetadataResponse) value);
        }

        public int encodedSize(UpdateCustomFilterMetadataResponse value) {
            int size = value.unknownFields().u();
            if (value.success) {
                size += q.BOOL.encodedSizeWithTag(1, value.success);
            }
            size += AGOuterError.ADAPTER.encodedSizeWithTag(2, value.error);
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (UpdateCustomFilterMetadataResponse) value);
        }

        public void encode(u writer, UpdateCustomFilterMetadataResponse value) {
            if (value.success) {
                q.BOOL.encodeWithTag(writer, 1, value.success);
            }
            AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.error);
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (UpdateCustomFilterMetadataResponse) value);
        }

        public void encode(w writer, UpdateCustomFilterMetadataResponse value) {
            writer.g(value.unknownFields());
            AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.error);
            if (value.success) {
                q.BOOL.encodeWithTag(writer, 1, value.success);
            }
        }

        @Override
        public Object redact(Object value) {
            return redact((UpdateCustomFilterMetadataResponse) value);
        }

        public UpdateCustomFilterMetadataResponse redact(UpdateCustomFilterMetadataResponse value) {
            return value.copy(
                    value.success,
                    value.error == null ? null : (AGOuterError) AGOuterError.ADAPTER.redact(value.error),
                    e.l);
        }
    }
}
