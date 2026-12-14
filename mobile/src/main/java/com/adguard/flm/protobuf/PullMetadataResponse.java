package com.adguard.flm.protobuf;

import Z8.e;
import com.squareup.wire.A;
import com.squareup.wire.d;
import com.squareup.wire.m;
import com.squareup.wire.m$a;
import com.squareup.wire.q;
import com.squareup.wire.t;
import com.squareup.wire.u;
import com.squareup.wire.w;
import com.squareup.wire.y;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.h;
import kotlin.reflect.KClass;

public final class PullMetadataResponse extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.H.b(PullMetadataResponse.class), y.PROTO_3);

    @A(adapter = "com.adguard.flm.protobuf.PullMetadataResult#ADAPTER",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 0, tag = 1)
    private final PullMetadataResult result;

    @A(adapter = "com.adguard.flm.protobuf.AGOuterError#ADAPTER",
            schemaIndex = 1, tag = 2)
    private final AGOuterError error;

    public PullMetadataResponse() {
        this(null, null, e.l);
    }

    public PullMetadataResponse(PullMetadataResult result, AGOuterError error, e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.result = result;
        this.error = error;
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public PullMetadataResponse(
            PullMetadataResult result,
            AGOuterError error,
            e unknownFields,
            int mask,
            h marker) {
        this(
                (mask & 1) != 0 ? null : result,
                (mask & 2) != 0 ? null : error,
                (mask & 4) != 0 ? e.l : unknownFields);
    }

    public final PullMetadataResult getResult() {
        return result;
    }

    public final AGOuterError getError() {
        return error;
    }

    public final PullMetadataResponse copy(PullMetadataResult result, AGOuterError error, e unknownFields) {
        return new PullMetadataResponse(result, error, unknownFields);
    }

    public static PullMetadataResponse copy$default(
            PullMetadataResponse source,
            PullMetadataResult result,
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
        if (!(other instanceof PullMetadataResponse)) return false;
        PullMetadataResponse that = (PullMetadataResponse) other;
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
        return "PullMetadataResponse{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.PullMetadataResponse",
                    syntax, null, "flm_interface.proto");
        }

        @Override
        public PullMetadataResponse decode(t reader) {
            long token = reader.e();
            PullMetadataResult result = null;
            AGOuterError error = null;
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        result = (PullMetadataResult) PullMetadataResult.ADAPTER.decode(reader);
                        break;
                    case 2:
                        error = (AGOuterError) AGOuterError.ADAPTER.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new PullMetadataResponse(result, error, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((PullMetadataResponse) value);
        }

        public int encodedSize(PullMetadataResponse value) {
            int size = value.unknownFields().u();
            if (value.result != null) {
                size += PullMetadataResult.ADAPTER.encodedSizeWithTag(1, value.result);
            }
            size += AGOuterError.ADAPTER.encodedSizeWithTag(2, value.error);
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (PullMetadataResponse) value);
        }

        public void encode(u writer, PullMetadataResponse value) {
            if (value.result != null) {
                PullMetadataResult.ADAPTER.encodeWithTag(writer, 1, value.result);
            }
            AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.error);
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (PullMetadataResponse) value);
        }

        public void encode(w writer, PullMetadataResponse value) {
            writer.g(value.unknownFields());
            AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.error);
            if (value.result != null) {
                PullMetadataResult.ADAPTER.encodeWithTag(writer, 1, value.result);
            }
        }

        @Override
        public Object redact(Object value) {
            return redact((PullMetadataResponse) value);
        }

        public PullMetadataResponse redact(PullMetadataResponse value) {
            return value.copy(
                    value.result == null ? null : (PullMetadataResult) PullMetadataResult.ADAPTER.redact(value.result),
                    value.error == null ? null : (AGOuterError) AGOuterError.ADAPTER.redact(value.error),
                    e.l);
        }
    }
}
