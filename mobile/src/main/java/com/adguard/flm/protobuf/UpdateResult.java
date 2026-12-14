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
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.h;
import kotlin.reflect.KClass;

public final class UpdateResult extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.H.b(UpdateResult.class), y.PROTO_3);

    @A(adapter = "com.adguard.flm.protobuf.FullFilterList#ADAPTER", jsonName = "updatedList",
            label = A.a.REPEATED,
            schemaIndex = 0, tag = 1)
    private final List<FullFilterList> updated_list;

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "remainingFiltersCount",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 1, tag = 2)
    private final int remaining_filters_count;

    @A(adapter = "com.adguard.flm.protobuf.UpdateFilterError#ADAPTER", jsonName = "filtersErrors",
            label = A.a.REPEATED,
            schemaIndex = 2, tag = 3)
    private final List<UpdateFilterError> filters_errors;

    public UpdateResult() {
        this(Collections.emptyList(), 0, Collections.emptyList(), e.l);
    }

    public UpdateResult(
            List<FullFilterList> updated_list,
            int remaining_filters_count,
            List<UpdateFilterError> filters_errors,
            e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.updated_list = E6.d.e("updated_list", updated_list);
        this.remaining_filters_count = remaining_filters_count;
        this.filters_errors = E6.d.e("filters_errors", filters_errors);
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public UpdateResult(
            List<FullFilterList> updated_list,
            int remaining_filters_count,
            List<UpdateFilterError> filters_errors,
            e unknownFields,
            int mask,
            h marker) {
        this(
                (mask & 1) != 0 ? Collections.emptyList() : updated_list,
                (mask & 2) != 0 ? 0 : remaining_filters_count,
                (mask & 4) != 0 ? Collections.emptyList() : filters_errors,
                (mask & 8) != 0 ? e.l : unknownFields);
    }

    public final List<FullFilterList> getUpdated_list() {
        return updated_list;
    }

    public final int getRemaining_filters_count() {
        return remaining_filters_count;
    }

    public final List<UpdateFilterError> getFilters_errors() {
        return filters_errors;
    }

    public final UpdateResult copy(
            List<FullFilterList> updated_list,
            int remaining_filters_count,
            List<UpdateFilterError> filters_errors,
            e unknownFields) {
        return new UpdateResult(updated_list, remaining_filters_count, filters_errors, unknownFields);
    }

    public static UpdateResult copy$default(
            UpdateResult source,
            List<FullFilterList> updated_list,
            int remaining_filters_count,
            List<UpdateFilterError> filters_errors,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.updated_list : updated_list,
                (mask & 2) != 0 ? source.remaining_filters_count : remaining_filters_count,
                (mask & 4) != 0 ? source.filters_errors : filters_errors,
                (mask & 8) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof UpdateResult)) return false;
        UpdateResult that = (UpdateResult) other;
        return unknownFields().equals(that.unknownFields())
                && Objects.equals(this.updated_list, that.updated_list)
                && this.remaining_filters_count == that.remaining_filters_count
                && Objects.equals(this.filters_errors, that.filters_errors);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Objects.hashCode(this.updated_list);
        hash = 37 * hash + Integer.hashCode(this.remaining_filters_count);
        hash = 37 * hash + Objects.hashCode(this.filters_errors);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        if (!this.updated_list.isEmpty()) {
            parts.add("updated_list=" + this.updated_list);
        }
        parts.add("remaining_filters_count=" + this.remaining_filters_count);
        if (!this.filters_errors.isEmpty()) {
            parts.add("filters_errors=" + this.filters_errors);
        }
        return "UpdateResult{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.UpdateResult",
                    syntax, null, "misc_models.proto");
        }

        @Override
        public UpdateResult decode(t reader) {
            long token = reader.e();
            List<FullFilterList> updated_list = new ArrayList<>();
            int remaining_filters_count = 0;
            List<UpdateFilterError> filters_errors = new ArrayList<>();
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        updated_list.add((FullFilterList) FullFilterList.ADAPTER.decode(reader));
                        break;
                    case 2:
                        remaining_filters_count = (Integer) q.INT32.decode(reader);
                        break;
                    case 3:
                        filters_errors.add((UpdateFilterError) UpdateFilterError.ADAPTER.decode(reader));
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new UpdateResult(updated_list, remaining_filters_count, filters_errors, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((UpdateResult) value);
        }

        public int encodedSize(UpdateResult value) {
            int size = value.unknownFields().u();
            size += FullFilterList.ADAPTER.asRepeated().encodedSizeWithTag(1, value.updated_list);
            if (value.remaining_filters_count != 0) {
                size += q.INT32.encodedSizeWithTag(2, value.remaining_filters_count);
            }
            size += UpdateFilterError.ADAPTER.asRepeated().encodedSizeWithTag(3, value.filters_errors);
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (UpdateResult) value);
        }

        public void encode(u writer, UpdateResult value) {
            FullFilterList.ADAPTER.asRepeated().encodeWithTag(writer, 1, value.updated_list);
            if (value.remaining_filters_count != 0) {
                q.INT32.encodeWithTag(writer, 2, value.remaining_filters_count);
            }
            UpdateFilterError.ADAPTER.asRepeated().encodeWithTag(writer, 3, value.filters_errors);
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (UpdateResult) value);
        }

        public void encode(w writer, UpdateResult value) {
            writer.g(value.unknownFields());
            UpdateFilterError.ADAPTER.asRepeated().encodeWithTag(writer, 3, value.filters_errors);
            if (value.remaining_filters_count != 0) {
                q.INT32.encodeWithTag(writer, 2, value.remaining_filters_count);
            }
            FullFilterList.ADAPTER.asRepeated().encodeWithTag(writer, 1, value.updated_list);
        }

        @Override
        public Object redact(Object value) {
            return redact((UpdateResult) value);
        }

        public UpdateResult redact(UpdateResult value) {
            return value.copy(
                    E6.d.a(value.updated_list, FullFilterList.ADAPTER),
                    value.remaining_filters_count,
                    E6.d.a(value.filters_errors, UpdateFilterError.ADAPTER),
                    e.l);
        }
    }
}
