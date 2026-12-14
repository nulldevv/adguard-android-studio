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

public final class SaveCustomFilterRulesRequest extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.G.b(SaveCustomFilterRulesRequest.class), y.PROTO_3);

    @A(adapter = "com.adguard.flm.protobuf.FilterListRules#ADAPTER",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 0, tag = 1)
    private final FilterListRules rules;

    public SaveCustomFilterRulesRequest() {
        this(null, e.l);
    }

    public SaveCustomFilterRulesRequest(FilterListRules rules, e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.rules = rules;
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public SaveCustomFilterRulesRequest(FilterListRules rules, e unknownFields, int mask, h marker) {
        this((mask & 1) != 0 ? null : rules, (mask & 2) != 0 ? e.l : unknownFields);
    }

    public final FilterListRules getRules() {
        return rules;
    }

    public final SaveCustomFilterRulesRequest copy(FilterListRules rules, e unknownFields) {
        return new SaveCustomFilterRulesRequest(rules, unknownFields);
    }

    public static SaveCustomFilterRulesRequest copy$default(
            SaveCustomFilterRulesRequest source,
            FilterListRules rules,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.rules : rules,
                (mask & 2) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof SaveCustomFilterRulesRequest)) return false;
        SaveCustomFilterRulesRequest that = (SaveCustomFilterRulesRequest) other;
        return unknownFields().equals(that.unknownFields())
                && Objects.equals(this.rules, that.rules);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Objects.hashCode(this.rules);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        if (this.rules != null) {
            parts.add("rules=" + this.rules);
        }
        return "SaveCustomFilterRulesRequest{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.SaveCustomFilterRulesRequest",
                    syntax, null, "flm_interface.proto");
        }

        @Override
        public SaveCustomFilterRulesRequest decode(t reader) {
            long token = reader.e();
            FilterListRules rules = null;
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        rules = (FilterListRules) FilterListRules.ADAPTER.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new SaveCustomFilterRulesRequest(rules, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((SaveCustomFilterRulesRequest) value);
        }

        public int encodedSize(SaveCustomFilterRulesRequest value) {
            int size = value.unknownFields().u();
            if (value.rules != null) {
                size += FilterListRules.ADAPTER.encodedSizeWithTag(1, value.rules);
            }
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (SaveCustomFilterRulesRequest) value);
        }

        public void encode(u writer, SaveCustomFilterRulesRequest value) {
            if (value.rules != null) {
                FilterListRules.ADAPTER.encodeWithTag(writer, 1, value.rules);
            }
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (SaveCustomFilterRulesRequest) value);
        }

        public void encode(w writer, SaveCustomFilterRulesRequest value) {
            writer.g(value.unknownFields());
            if (value.rules != null) {
                FilterListRules.ADAPTER.encodeWithTag(writer, 1, value.rules);
            }
        }

        @Override
        public Object redact(Object value) {
            return redact((SaveCustomFilterRulesRequest) value);
        }

        public SaveCustomFilterRulesRequest redact(SaveCustomFilterRulesRequest value) {
            return value.copy(
                    value.rules == null ? null : (FilterListRules) FilterListRules.ADAPTER.redact(value.rules),
                    e.l);
        }
    }
}
