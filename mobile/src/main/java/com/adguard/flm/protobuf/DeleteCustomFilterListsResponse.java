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

public final class DeleteCustomFilterListsResponse extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.H.b(DeleteCustomFilterListsResponse.class), y.PROTO_3);

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT64",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 0, tag = 1)
    private final long count;

    @A(adapter = "com.adguard.flm.protobuf.AGOuterError#ADAPTER",
            schemaIndex = 1, tag = 2)
    private final AGOuterError error;

    public DeleteCustomFilterListsResponse() {
        this(0L, null, e.l);
    }

    public DeleteCustomFilterListsResponse(long count, AGOuterError error, e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.count = count;
        this.error = error;
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public DeleteCustomFilterListsResponse(long count, AGOuterError error, e unknownFields, int mask, h marker) {
        this(
                (mask & 1) != 0 ? 0L : count,
                (mask & 2) != 0 ? null : error,
                (mask & 4) != 0 ? e.l : unknownFields);
    }

    public final long getCount() {
        return count;
    }

    public final AGOuterError getError() {
        return error;
    }

    public final DeleteCustomFilterListsResponse copy(long count, AGOuterError error, e unknownFields) {
        return new DeleteCustomFilterListsResponse(count, error, unknownFields);
    }

    public static DeleteCustomFilterListsResponse copy$default(
            DeleteCustomFilterListsResponse source,
            long count,
            AGOuterError error,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.count : count,
                (mask & 2) != 0 ? source.error : error,
                (mask & 4) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof DeleteCustomFilterListsResponse)) return false;
        DeleteCustomFilterListsResponse that = (DeleteCustomFilterListsResponse) other;
        return unknownFields().equals(that.unknownFields())
                && this.count == that.count
                && Objects.equals(this.error, that.error);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Long.hashCode(this.count);
        hash = 37 * hash + Objects.hashCode(this.error);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        parts.add("count=" + this.count);
        if (this.error != null) {
            parts.add("error=" + this.error);
        }
        return "DeleteCustomFilterListsResponse{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.DeleteCustomFilterListsResponse",
                    syntax, null, "flm_interface.proto");
        }

        @Override
        public DeleteCustomFilterListsResponse decode(t reader) {
            long token = reader.e();
            long count = 0L;
            AGOuterError error = null;
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        count = (Long) q.INT64.decode(reader);
                        break;
                    case 2:
                        error = (AGOuterError) AGOuterError.ADAPTER.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new DeleteCustomFilterListsResponse(count, error, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((DeleteCustomFilterListsResponse) value);
        }

        public int encodedSize(DeleteCustomFilterListsResponse value) {
            int size = value.unknownFields().u();
            if (value.count != 0L) {
                size += q.INT64.encodedSizeWithTag(1, value.count);
            }
            size += AGOuterError.ADAPTER.encodedSizeWithTag(2, value.error);
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (DeleteCustomFilterListsResponse) value);
        }

        public void encode(u writer, DeleteCustomFilterListsResponse value) {
            if (value.count != 0L) {
                q.INT64.encodeWithTag(writer, 1, value.count);
            }
            AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.error);
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (DeleteCustomFilterListsResponse) value);
        }

        public void encode(w writer, DeleteCustomFilterListsResponse value) {
            writer.g(value.unknownFields());
            AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.error);
            if (value.count != 0L) {
                q.INT64.encodeWithTag(writer, 1, value.count);
            }
        }

        @Override
        public Object redact(Object value) {
            return redact((DeleteCustomFilterListsResponse) value);
        }

        public DeleteCustomFilterListsResponse redact(DeleteCustomFilterListsResponse value) {
            return value.copy(
                    value.count,
                    value.error == null ? null : (AGOuterError) AGOuterError.ADAPTER.redact(value.error),
                    e.l);
        }
    }
}
