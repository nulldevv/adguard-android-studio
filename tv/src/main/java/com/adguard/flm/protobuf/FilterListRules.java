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

public final class FilterListRules extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.G.b(FilterListRules.class), y.PROTO_3);

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "filterId",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 0, tag = 1)
    private final int filter_id;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING",
            label = A.a.REPEATED,
            schemaIndex = 1, tag = 2)
    private final List<String> rules;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "disabledRules",
            label = A.a.REPEATED,
            schemaIndex = 2, tag = 3)
    private final List<String> disabled_rules;

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "rulesCount",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 3, tag = 4)
    private final int rules_count;

    public FilterListRules() {
        this(0, Collections.emptyList(), Collections.emptyList(), 0, e.l);
    }

    public FilterListRules(
            int filter_id,
            List<String> rules,
            List<String> disabled_rules,
            int rules_count,
            e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.filter_id = filter_id;
        this.rules = M5.d.e("rules", rules);
        this.disabled_rules = M5.d.e("disabled_rules", disabled_rules);
        this.rules_count = rules_count;
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public FilterListRules(
            int filter_id,
            List<String> rules,
            List<String> disabled_rules,
            int rules_count,
            e unknownFields,
            int mask,
            h marker) {
        this(
                (mask & 1) != 0 ? 0 : filter_id,
                (mask & 2) != 0 ? Collections.emptyList() : rules,
                (mask & 4) != 0 ? Collections.emptyList() : disabled_rules,
                (mask & 8) != 0 ? 0 : rules_count,
                (mask & 16) != 0 ? e.l : unknownFields);
    }

    public final int getFilter_id() {
        return filter_id;
    }

    public final List<String> getRules() {
        return rules;
    }

    public final List<String> getDisabled_rules() {
        return disabled_rules;
    }

    public final int getRules_count() {
        return rules_count;
    }

    public final FilterListRules copy(
            int filter_id,
            List<String> rules,
            List<String> disabled_rules,
            int rules_count,
            e unknownFields) {
        return new FilterListRules(filter_id, rules, disabled_rules, rules_count, unknownFields);
    }

    public static FilterListRules copy$default(
            FilterListRules source,
            int filter_id,
            List<String> rules,
            List<String> disabled_rules,
            int rules_count,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.filter_id : filter_id,
                (mask & 2) != 0 ? source.rules : rules,
                (mask & 4) != 0 ? source.disabled_rules : disabled_rules,
                (mask & 8) != 0 ? source.rules_count : rules_count,
                (mask & 16) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof FilterListRules)) return false;
        FilterListRules that = (FilterListRules) other;
        return unknownFields().equals(that.unknownFields())
                && this.filter_id == that.filter_id
                && Objects.equals(this.rules, that.rules)
                && Objects.equals(this.disabled_rules, that.disabled_rules)
                && this.rules_count == that.rules_count;
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Integer.hashCode(this.filter_id);
        hash = 37 * hash + Objects.hashCode(this.rules);
        hash = 37 * hash + Objects.hashCode(this.disabled_rules);
        hash = 37 * hash + Integer.hashCode(this.rules_count);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        parts.add("filter_id=" + this.filter_id);
        if (!this.rules.isEmpty()) {
            parts.add("rules=" + M5.d.g(this.rules));
        }
        if (!this.disabled_rules.isEmpty()) {
            parts.add("disabled_rules=" + M5.d.g(this.disabled_rules));
        }
        parts.add("rules_count=" + this.rules_count);
        return "FilterListRules{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.FilterListRules",
                    syntax, null, "filters.proto");
        }

        @Override
        public FilterListRules decode(t reader) {
            long token = reader.e();
            int filter_id = 0;
            List<String> rules = new ArrayList<>();
            List<String> disabled_rules = new ArrayList<>();
            int rules_count = 0;
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        filter_id = (Integer) q.INT32.decode(reader);
                        break;
                    case 2:
                        rules.add((String) q.STRING.decode(reader));
                        break;
                    case 3:
                        disabled_rules.add((String) q.STRING.decode(reader));
                        break;
                    case 4:
                        rules_count = (Integer) q.INT32.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new FilterListRules(filter_id, rules, disabled_rules, rules_count, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((FilterListRules) value);
        }

        public int encodedSize(FilterListRules value) {
            int size = value.unknownFields().u();
            if (value.filter_id != 0) {
                size += q.INT32.encodedSizeWithTag(1, value.filter_id);
            }
            size += q.STRING.asRepeated().encodedSizeWithTag(2, value.rules);
            size += q.STRING.asRepeated().encodedSizeWithTag(3, value.disabled_rules);
            if (value.rules_count != 0) {
                size += q.INT32.encodedSizeWithTag(4, value.rules_count);
            }
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (FilterListRules) value);
        }

        public void encode(u writer, FilterListRules value) {
            if (value.filter_id != 0) {
                q.INT32.encodeWithTag(writer, 1, value.filter_id);
            }
            q.STRING.asRepeated().encodeWithTag(writer, 2, value.rules);
            q.STRING.asRepeated().encodeWithTag(writer, 3, value.disabled_rules);
            if (value.rules_count != 0) {
                q.INT32.encodeWithTag(writer, 4, value.rules_count);
            }
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (FilterListRules) value);
        }

        public void encode(w writer, FilterListRules value) {
            writer.g(value.unknownFields());
            if (value.rules_count != 0) {
                q.INT32.encodeWithTag(writer, 4, value.rules_count);
            }
            q.STRING.asRepeated().encodeWithTag(writer, 3, value.disabled_rules);
            q.STRING.asRepeated().encodeWithTag(writer, 2, value.rules);
            if (value.filter_id != 0) {
                q.INT32.encodeWithTag(writer, 1, value.filter_id);
            }
        }

        @Override
        public Object redact(Object value) {
            return redact((FilterListRules) value);
        }

        public FilterListRules redact(FilterListRules value) {
            return value.copy(value.filter_id, value.rules, value.disabled_rules, value.rules_count, e.l);
        }
    }
}
