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

public final class GetAllGroupsResponse extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.G.b(GetAllGroupsResponse.class), y.PROTO_3);

    @A(adapter = "com.adguard.flm.protobuf.FilterGroup#ADAPTER",
            label = A.a.REPEATED,
            schemaIndex = 0, tag = 1)
    private final List<FilterGroup> groups;

    @A(adapter = "com.adguard.flm.protobuf.AGOuterError#ADAPTER",
            schemaIndex = 1, tag = 2)
    private final AGOuterError error;

    public GetAllGroupsResponse() {
        this(Collections.emptyList(), null, e.l);
    }

    public GetAllGroupsResponse(List<FilterGroup> groups, AGOuterError error, e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.groups = M5.d.e("groups", groups);
        this.error = error;
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public GetAllGroupsResponse(
            List<FilterGroup> groups,
            AGOuterError error,
            e unknownFields,
            int mask,
            h marker) {
        this(
                (mask & 1) != 0 ? Collections.emptyList() : groups,
                (mask & 2) != 0 ? null : error,
                (mask & 4) != 0 ? e.l : unknownFields);
    }

    public final List<FilterGroup> getGroups() {
        return groups;
    }

    public final AGOuterError getError() {
        return error;
    }

    public final GetAllGroupsResponse copy(List<FilterGroup> groups, AGOuterError error, e unknownFields) {
        return new GetAllGroupsResponse(groups, error, unknownFields);
    }

    public static GetAllGroupsResponse copy$default(
            GetAllGroupsResponse source,
            List<FilterGroup> groups,
            AGOuterError error,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.groups : groups,
                (mask & 2) != 0 ? source.error : error,
                (mask & 4) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof GetAllGroupsResponse)) return false;
        GetAllGroupsResponse that = (GetAllGroupsResponse) other;
        return unknownFields().equals(that.unknownFields())
                && Objects.equals(this.groups, that.groups)
                && Objects.equals(this.error, that.error);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Objects.hashCode(this.groups);
        hash = 37 * hash + Objects.hashCode(this.error);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        if (!this.groups.isEmpty()) {
            parts.add("groups=" + this.groups);
        }
        if (this.error != null) {
            parts.add("error=" + this.error);
        }
        return "GetAllGroupsResponse{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.GetAllGroupsResponse",
                    syntax, null, "flm_interface.proto");
        }

        @Override
        public GetAllGroupsResponse decode(t reader) {
            long token = reader.e();
            List<FilterGroup> groups = new ArrayList<>();
            AGOuterError error = null;
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        groups.add((FilterGroup) FilterGroup.ADAPTER.decode(reader));
                        break;
                    case 2:
                        error = (AGOuterError) AGOuterError.ADAPTER.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new GetAllGroupsResponse(groups, error, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((GetAllGroupsResponse) value);
        }

        public int encodedSize(GetAllGroupsResponse value) {
            int size = value.unknownFields().u();
            size += FilterGroup.ADAPTER.asRepeated().encodedSizeWithTag(1, value.groups);
            size += AGOuterError.ADAPTER.encodedSizeWithTag(2, value.error);
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (GetAllGroupsResponse) value);
        }

        public void encode(u writer, GetAllGroupsResponse value) {
            FilterGroup.ADAPTER.asRepeated().encodeWithTag(writer, 1, value.groups);
            AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.error);
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (GetAllGroupsResponse) value);
        }

        public void encode(w writer, GetAllGroupsResponse value) {
            writer.g(value.unknownFields());
            AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.error);
            FilterGroup.ADAPTER.asRepeated().encodeWithTag(writer, 1, value.groups);
        }

        @Override
        public Object redact(Object value) {
            return redact((GetAllGroupsResponse) value);
        }

        public GetAllGroupsResponse redact(GetAllGroupsResponse value) {
            return value.copy(
                    M5.d.a(value.groups, FilterGroup.ADAPTER),
                    value.error == null ? null : (AGOuterError) AGOuterError.ADAPTER.redact(value.error),
                    e.l);
        }
    }
}
