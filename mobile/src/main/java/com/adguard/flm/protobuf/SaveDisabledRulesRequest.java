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

public final class SaveDisabledRulesRequest extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.H.b(SaveDisabledRulesRequest.class), y.PROTO_3);

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "filterId",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 0, tag = 1)
    private final int filter_id;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "disabledRules",
            label = A.a.REPEATED,
            schemaIndex = 1, tag = 2)
    private final List<String> disabled_rules;

    public SaveDisabledRulesRequest() {
        this(0, Collections.emptyList(), e.l);
    }

    public SaveDisabledRulesRequest(int filter_id, List<String> disabled_rules, e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.filter_id = filter_id;
        this.disabled_rules = E6.d.e("disabled_rules", disabled_rules);
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public SaveDisabledRulesRequest(
            int filter_id,
            List<String> disabled_rules,
            e unknownFields,
            int mask,
            h marker) {
        this(
                (mask & 1) != 0 ? 0 : filter_id,
                (mask & 2) != 0 ? Collections.emptyList() : disabled_rules,
                (mask & 4) != 0 ? e.l : unknownFields);
    }

    public final int getFilter_id() {
        return filter_id;
    }

    public final List<String> getDisabled_rules() {
        return disabled_rules;
    }

    public final SaveDisabledRulesRequest copy(int filter_id, List<String> disabled_rules, e unknownFields) {
        return new SaveDisabledRulesRequest(filter_id, disabled_rules, unknownFields);
    }

    public static SaveDisabledRulesRequest copy$default(
            SaveDisabledRulesRequest source,
            int filter_id,
            List<String> disabled_rules,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.filter_id : filter_id,
                (mask & 2) != 0 ? source.disabled_rules : disabled_rules,
                (mask & 4) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof SaveDisabledRulesRequest)) return false;
        SaveDisabledRulesRequest that = (SaveDisabledRulesRequest) other;
        return unknownFields().equals(that.unknownFields())
                && this.filter_id == that.filter_id
                && Objects.equals(this.disabled_rules, that.disabled_rules);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Integer.hashCode(this.filter_id);
        hash = 37 * hash + Objects.hashCode(this.disabled_rules);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        parts.add("filter_id=" + this.filter_id);
        if (!this.disabled_rules.isEmpty()) {
            parts.add("disabled_rules=" + E6.d.g(this.disabled_rules));
        }
        return "SaveDisabledRulesRequest{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.SaveDisabledRulesRequest",
                    syntax, null, "flm_interface.proto");
        }

        @Override
        public SaveDisabledRulesRequest decode(t reader) {
            long token = reader.e();
            int filter_id = 0;
            List<String> disabled_rules = new ArrayList<>();
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        filter_id = (Integer) q.INT32.decode(reader);
                        break;
                    case 2:
                        disabled_rules.add((String) q.STRING.decode(reader));
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new SaveDisabledRulesRequest(filter_id, disabled_rules, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((SaveDisabledRulesRequest) value);
        }

        public int encodedSize(SaveDisabledRulesRequest value) {
            int size = value.unknownFields().u();
            if (value.filter_id != 0) {
                size += q.INT32.encodedSizeWithTag(1, value.filter_id);
            }
            size += q.STRING.asRepeated().encodedSizeWithTag(2, value.disabled_rules);
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (SaveDisabledRulesRequest) value);
        }

        public void encode(u writer, SaveDisabledRulesRequest value) {
            if (value.filter_id != 0) {
                q.INT32.encodeWithTag(writer, 1, value.filter_id);
            }
            q.STRING.asRepeated().encodeWithTag(writer, 2, value.disabled_rules);
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (SaveDisabledRulesRequest) value);
        }

        public void encode(w writer, SaveDisabledRulesRequest value) {
            writer.g(value.unknownFields());
            q.STRING.asRepeated().encodeWithTag(writer, 2, value.disabled_rules);
            if (value.filter_id != 0) {
                q.INT32.encodeWithTag(writer, 1, value.filter_id);
            }
        }

        @Override
        public Object redact(Object value) {
            return redact((SaveDisabledRulesRequest) value);
        }

        public SaveDisabledRulesRequest redact(SaveDisabledRulesRequest value) {
            return value.copy(value.filter_id, value.disabled_rules, e.l);
        }
    }
}
