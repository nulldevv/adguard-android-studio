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

public final class GetFilterRulesAsStringsResponse extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.H.b(GetFilterRulesAsStringsResponse.class), y.PROTO_3);

    @A(adapter = "com.adguard.flm.protobuf.FilterListRulesRaw#ADAPTER", jsonName = "rulesList",
            label = A.a.REPEATED,
            schemaIndex = 0, tag = 1)
    private final List<FilterListRulesRaw> rules_list;

    @A(adapter = "com.adguard.flm.protobuf.AGOuterError#ADAPTER",
            schemaIndex = 1, tag = 2)
    private final AGOuterError error;

    public GetFilterRulesAsStringsResponse() {
        this(Collections.emptyList(), null, e.l);
    }

    public GetFilterRulesAsStringsResponse(List<FilterListRulesRaw> rules_list, AGOuterError error, e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.rules_list = E6.d.e("rules_list", rules_list);
        this.error = error;
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public GetFilterRulesAsStringsResponse(
            List<FilterListRulesRaw> rules_list,
            AGOuterError error,
            e unknownFields,
            int mask,
            h marker) {
        this(
                (mask & 1) != 0 ? Collections.emptyList() : rules_list,
                (mask & 2) != 0 ? null : error,
                (mask & 4) != 0 ? e.l : unknownFields);
    }

    public final List<FilterListRulesRaw> getRules_list() {
        return rules_list;
    }

    public final AGOuterError getError() {
        return error;
    }

    public final GetFilterRulesAsStringsResponse copy(List<FilterListRulesRaw> rules_list, AGOuterError error, e unknownFields) {
        return new GetFilterRulesAsStringsResponse(rules_list, error, unknownFields);
    }

    public static GetFilterRulesAsStringsResponse copy$default(
            GetFilterRulesAsStringsResponse source,
            List<FilterListRulesRaw> rules_list,
            AGOuterError error,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.rules_list : rules_list,
                (mask & 2) != 0 ? source.error : error,
                (mask & 4) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof GetFilterRulesAsStringsResponse)) return false;
        GetFilterRulesAsStringsResponse that = (GetFilterRulesAsStringsResponse) other;
        return unknownFields().equals(that.unknownFields())
                && Objects.equals(this.rules_list, that.rules_list)
                && Objects.equals(this.error, that.error);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Objects.hashCode(this.rules_list);
        hash = 37 * hash + Objects.hashCode(this.error);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        if (!this.rules_list.isEmpty()) {
            parts.add("rules_list=" + this.rules_list);
        }
        if (this.error != null) {
            parts.add("error=" + this.error);
        }
        return "GetFilterRulesAsStringsResponse{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.GetFilterRulesAsStringsResponse",
                    syntax, null, "flm_interface.proto");
        }

        @Override
        public GetFilterRulesAsStringsResponse decode(t reader) {
            long token = reader.e();
            List<FilterListRulesRaw> rules_list = new ArrayList<>();
            AGOuterError error = null;
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        rules_list.add((FilterListRulesRaw) FilterListRulesRaw.ADAPTER.decode(reader));
                        break;
                    case 2:
                        error = (AGOuterError) AGOuterError.ADAPTER.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new GetFilterRulesAsStringsResponse(rules_list, error, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((GetFilterRulesAsStringsResponse) value);
        }

        public int encodedSize(GetFilterRulesAsStringsResponse value) {
            int size = value.unknownFields().u();
            size += FilterListRulesRaw.ADAPTER.asRepeated().encodedSizeWithTag(1, value.rules_list);
            size += AGOuterError.ADAPTER.encodedSizeWithTag(2, value.error);
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (GetFilterRulesAsStringsResponse) value);
        }

        public void encode(u writer, GetFilterRulesAsStringsResponse value) {
            FilterListRulesRaw.ADAPTER.asRepeated().encodeWithTag(writer, 1, value.rules_list);
            AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.error);
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (GetFilterRulesAsStringsResponse) value);
        }

        public void encode(w writer, GetFilterRulesAsStringsResponse value) {
            writer.g(value.unknownFields());
            AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.error);
            FilterListRulesRaw.ADAPTER.asRepeated().encodeWithTag(writer, 1, value.rules_list);
        }

        @Override
        public Object redact(Object value) {
            return redact((GetFilterRulesAsStringsResponse) value);
        }

        public GetFilterRulesAsStringsResponse redact(GetFilterRulesAsStringsResponse value) {
            return value.copy(
                    E6.d.a(value.rules_list, FilterListRulesRaw.ADAPTER),
                    value.error == null ? null : (AGOuterError) AGOuterError.ADAPTER.redact(value.error),
                    e.l);
        }
    }
}
