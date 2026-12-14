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
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.h;
import kotlin.reflect.KClass;

public final class DeleteCustomFilterListsRequest extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.G.b(DeleteCustomFilterListsRequest.class), y.PROTO_3);

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT32",
            label = A.a.PACKED,
            schemaIndex = 0, tag = 1)
    private final List<Integer> ids;

    public DeleteCustomFilterListsRequest() {
        this(Collections.emptyList(), e.l);
    }

    public DeleteCustomFilterListsRequest(List<Integer> ids, e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.ids = M5.d.e("ids", ids);
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public DeleteCustomFilterListsRequest(List<Integer> ids, e unknownFields, int mask, h marker) {
        this(
                (mask & 1) != 0 ? Collections.emptyList() : ids,
                (mask & 2) != 0 ? e.l : unknownFields);
    }

    public final List<Integer> getIds() {
        return ids;
    }

    public final DeleteCustomFilterListsRequest copy(List<Integer> ids, e unknownFields) {
        return new DeleteCustomFilterListsRequest(ids, unknownFields);
    }

    public static DeleteCustomFilterListsRequest copy$default(
            DeleteCustomFilterListsRequest source,
            List<Integer> ids,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.ids : ids,
                (mask & 2) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof DeleteCustomFilterListsRequest)) return false;
        DeleteCustomFilterListsRequest that = (DeleteCustomFilterListsRequest) other;
        return unknownFields().equals(that.unknownFields())
                && Objects.equals(this.ids, that.ids);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Objects.hashCode(this.ids);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        if (!this.ids.isEmpty()) {
            parts.add("ids=" + this.ids);
        }
        return "DeleteCustomFilterListsRequest{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.DeleteCustomFilterListsRequest",
                    syntax, null, "flm_interface.proto");
        }

        @Override
        public DeleteCustomFilterListsRequest decode(t reader) {
            long token = reader.e();
            List<Integer> ids = new ArrayList<>();
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        ids.add((Integer) q.INT32.decode(reader));
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new DeleteCustomFilterListsRequest(ids, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((DeleteCustomFilterListsRequest) value);
        }

        public int encodedSize(DeleteCustomFilterListsRequest value) {
            int size = value.unknownFields().u();
            size += q.INT32.asPacked().encodedSizeWithTag(1, value.ids);
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (DeleteCustomFilterListsRequest) value);
        }

        public void encode(u writer, DeleteCustomFilterListsRequest value) {
            q.INT32.asPacked().encodeWithTag(writer, 1, value.ids);
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (DeleteCustomFilterListsRequest) value);
        }

        public void encode(w writer, DeleteCustomFilterListsRequest value) {
            writer.g(value.unknownFields());
            q.INT32.asPacked().encodeWithTag(writer, 1, value.ids);
        }

        @Override
        public Object redact(Object value) {
            return redact((DeleteCustomFilterListsRequest) value);
        }

        public DeleteCustomFilterListsRequest redact(DeleteCustomFilterListsRequest value) {
            return value.copy(value.ids, e.l);
        }
    }
}
