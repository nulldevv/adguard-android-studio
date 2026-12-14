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

public final class GetRulesCountResponse extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.G.b(GetRulesCountResponse.class), y.PROTO_3);

    @A(adapter = "com.adguard.flm.protobuf.RulesCountByFilter#ADAPTER", jsonName = "rulesCountByFilter",
            label = A.a.REPEATED,
            schemaIndex = 0, tag = 1)
    private final List<RulesCountByFilter> rules_count_by_filter;

    @A(adapter = "com.adguard.flm.protobuf.AGOuterError#ADAPTER",
            schemaIndex = 1, tag = 2)
    private final AGOuterError error;

    public GetRulesCountResponse() {
        this(Collections.emptyList(), null, e.l);
    }

    public GetRulesCountResponse(
            List<RulesCountByFilter> rules_count_by_filter,
            AGOuterError error,
            e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.rules_count_by_filter = M5.d.e("rules_count_by_filter", rules_count_by_filter);
        this.error = error;
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public GetRulesCountResponse(
            List<RulesCountByFilter> rules_count_by_filter,
            AGOuterError error,
            e unknownFields,
            int mask,
            h marker) {
        this(
                (mask & 1) != 0 ? Collections.emptyList() : rules_count_by_filter,
                (mask & 2) != 0 ? null : error,
                (mask & 4) != 0 ? e.l : unknownFields);
    }

    public final List<RulesCountByFilter> getRules_count_by_filter() {
        return rules_count_by_filter;
    }

    public final AGOuterError getError() {
        return error;
    }

    public final GetRulesCountResponse copy(
            List<RulesCountByFilter> rules_count_by_filter,
            AGOuterError error,
            e unknownFields) {
        return new GetRulesCountResponse(rules_count_by_filter, error, unknownFields);
    }

    public static GetRulesCountResponse copy$default(
            GetRulesCountResponse source,
            List<RulesCountByFilter> rules_count_by_filter,
            AGOuterError error,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.rules_count_by_filter : rules_count_by_filter,
                (mask & 2) != 0 ? source.error : error,
                (mask & 4) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof GetRulesCountResponse)) return false;
        GetRulesCountResponse that = (GetRulesCountResponse) other;
        return unknownFields().equals(that.unknownFields())
                && Objects.equals(this.rules_count_by_filter, that.rules_count_by_filter)
                && Objects.equals(this.error, that.error);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Objects.hashCode(this.rules_count_by_filter);
        hash = 37 * hash + Objects.hashCode(this.error);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        if (!this.rules_count_by_filter.isEmpty()) {
            parts.add("rules_count_by_filter=" + this.rules_count_by_filter);
        }
        if (this.error != null) {
            parts.add("error=" + this.error);
        }
        return "GetRulesCountResponse{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.GetRulesCountResponse",
                    syntax, null, "flm_interface.proto");
        }

        @Override
        public GetRulesCountResponse decode(t reader) {
            long token = reader.e();
            List<RulesCountByFilter> rules_count_by_filter = new ArrayList<>();
            AGOuterError error = null;
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        rules_count_by_filter.add((RulesCountByFilter) RulesCountByFilter.ADAPTER.decode(reader));
                        break;
                    case 2:
                        error = (AGOuterError) AGOuterError.ADAPTER.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new GetRulesCountResponse(rules_count_by_filter, error, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((GetRulesCountResponse) value);
        }

        public int encodedSize(GetRulesCountResponse value) {
            int size = value.unknownFields().u();
            size += RulesCountByFilter.ADAPTER.asRepeated().encodedSizeWithTag(1, value.rules_count_by_filter);
            size += AGOuterError.ADAPTER.encodedSizeWithTag(2, value.error);
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (GetRulesCountResponse) value);
        }

        public void encode(u writer, GetRulesCountResponse value) {
            RulesCountByFilter.ADAPTER.asRepeated().encodeWithTag(writer, 1, value.rules_count_by_filter);
            AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.error);
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (GetRulesCountResponse) value);
        }

        public void encode(w writer, GetRulesCountResponse value) {
            writer.g(value.unknownFields());
            AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.error);
            RulesCountByFilter.ADAPTER.asRepeated().encodeWithTag(writer, 1, value.rules_count_by_filter);
        }

        @Override
        public Object redact(Object value) {
            return redact((GetRulesCountResponse) value);
        }

        public GetRulesCountResponse redact(GetRulesCountResponse value) {
            return value.copy(
                    M5.d.a(value.rules_count_by_filter, RulesCountByFilter.ADAPTER),
                    value.error == null ? null : (AGOuterError) AGOuterError.ADAPTER.redact(value.error),
                    e.l);
        }
    }
}
