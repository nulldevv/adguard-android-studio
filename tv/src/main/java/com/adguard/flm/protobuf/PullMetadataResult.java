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

public final class PullMetadataResult extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.G.b(PullMetadataResult.class), y.PROTO_3);

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "addedFilters",
            label = A.a.PACKED,
            schemaIndex = 0, tag = 1)
    private final List<Integer> added_filters;

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "removedFilters",
            label = A.a.PACKED,
            schemaIndex = 1, tag = 2)
    private final List<Integer> removed_filters;

    @A(adapter = "com.adguard.flm.protobuf.MovedFilterInfo#ADAPTER", jsonName = "movedFilters",
            label = A.a.REPEATED,
            schemaIndex = 2, tag = 3)
    private final List<MovedFilterInfo> moved_filters;

    public PullMetadataResult() {
        this(
                Collections.emptyList(),
                Collections.emptyList(),
                Collections.emptyList(),
                e.l);
    }

    public PullMetadataResult(
            List<Integer> added_filters,
            List<Integer> removed_filters,
            List<MovedFilterInfo> moved_filters,
            e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.added_filters = M5.d.e("added_filters", added_filters);
        this.removed_filters = M5.d.e("removed_filters", removed_filters);
        this.moved_filters = M5.d.e("moved_filters", moved_filters);
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public PullMetadataResult(
            List<Integer> added_filters,
            List<Integer> removed_filters,
            List<MovedFilterInfo> moved_filters,
            e unknownFields,
            int mask,
            h marker) {
        this(
                (mask & 1) != 0 ? Collections.emptyList() : added_filters,
                (mask & 2) != 0 ? Collections.emptyList() : removed_filters,
                (mask & 4) != 0 ? Collections.emptyList() : moved_filters,
                (mask & 8) != 0 ? e.l : unknownFields);
    }

    public final List<Integer> getAdded_filters() {
        return added_filters;
    }

    public final List<Integer> getRemoved_filters() {
        return removed_filters;
    }

    public final List<MovedFilterInfo> getMoved_filters() {
        return moved_filters;
    }

    public final PullMetadataResult copy(
            List<Integer> added_filters,
            List<Integer> removed_filters,
            List<MovedFilterInfo> moved_filters,
            e unknownFields) {
        return new PullMetadataResult(added_filters, removed_filters, moved_filters, unknownFields);
    }

    public static PullMetadataResult copy$default(
            PullMetadataResult source,
            List<Integer> added_filters,
            List<Integer> removed_filters,
            List<MovedFilterInfo> moved_filters,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.added_filters : added_filters,
                (mask & 2) != 0 ? source.removed_filters : removed_filters,
                (mask & 4) != 0 ? source.moved_filters : moved_filters,
                (mask & 8) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof PullMetadataResult)) return false;
        PullMetadataResult that = (PullMetadataResult) other;
        return unknownFields().equals(that.unknownFields())
                && Objects.equals(this.added_filters, that.added_filters)
                && Objects.equals(this.removed_filters, that.removed_filters)
                && Objects.equals(this.moved_filters, that.moved_filters);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Objects.hashCode(this.added_filters);
        hash = 37 * hash + Objects.hashCode(this.removed_filters);
        hash = 37 * hash + Objects.hashCode(this.moved_filters);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        if (!this.added_filters.isEmpty()) {
            parts.add("added_filters=" + this.added_filters);
        }
        if (!this.removed_filters.isEmpty()) {
            parts.add("removed_filters=" + this.removed_filters);
        }
        if (!this.moved_filters.isEmpty()) {
            parts.add("moved_filters=" + this.moved_filters);
        }
        return "PullMetadataResult{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.PullMetadataResult",
                    syntax, null, "misc_models.proto");
        }

        @Override
        public PullMetadataResult decode(t reader) {
            long token = reader.e();
            List<Integer> added_filters = new ArrayList<>();
            List<Integer> removed_filters = new ArrayList<>();
            List<MovedFilterInfo> moved_filters = new ArrayList<>();
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        added_filters.add((Integer) q.INT32.decode(reader));
                        break;
                    case 2:
                        removed_filters.add((Integer) q.INT32.decode(reader));
                        break;
                    case 3:
                        moved_filters.add((MovedFilterInfo) MovedFilterInfo.ADAPTER.decode(reader));
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new PullMetadataResult(added_filters, removed_filters, moved_filters, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((PullMetadataResult) value);
        }

        public int encodedSize(PullMetadataResult value) {
            int size = value.unknownFields().u();
            size += q.INT32.asPacked().encodedSizeWithTag(1, value.added_filters);
            size += q.INT32.asPacked().encodedSizeWithTag(2, value.removed_filters);
            size += MovedFilterInfo.ADAPTER.asRepeated().encodedSizeWithTag(3, value.moved_filters);
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (PullMetadataResult) value);
        }

        public void encode(u writer, PullMetadataResult value) {
            q.INT32.asPacked().encodeWithTag(writer, 1, value.added_filters);
            q.INT32.asPacked().encodeWithTag(writer, 2, value.removed_filters);
            MovedFilterInfo.ADAPTER.asRepeated().encodeWithTag(writer, 3, value.moved_filters);
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (PullMetadataResult) value);
        }

        public void encode(w writer, PullMetadataResult value) {
            writer.g(value.unknownFields());
            MovedFilterInfo.ADAPTER.asRepeated().encodeWithTag(writer, 3, value.moved_filters);
            q.INT32.asPacked().encodeWithTag(writer, 2, value.removed_filters);
            q.INT32.asPacked().encodeWithTag(writer, 1, value.added_filters);
        }

        @Override
        public Object redact(Object value) {
            return redact((PullMetadataResult) value);
        }

        public PullMetadataResult redact(PullMetadataResult value) {
            return value.copy(
                    value.added_filters,
                    value.removed_filters,
                    M5.d.a(value.moved_filters, MovedFilterInfo.ADAPTER),
                    e.l);
        }
    }
}
