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

public final class ActiveRulesInfo extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.G.b(ActiveRulesInfo.class), y.PROTO_3);

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "filterId",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 0, tag = 1)
    private final int filter_id;

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "groupId",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 1, tag = 2)
    private final int group_id;

    @A(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isTrusted",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 2, tag = 3)
    private final boolean is_trusted;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING",
            label = A.a.REPEATED,
            schemaIndex = 3, tag = 4)
    private final List<String> rules;

    public ActiveRulesInfo() {
        this(0, 0, false, Collections.emptyList(), e.l);
    }

    public ActiveRulesInfo(
            int filter_id,
            int group_id,
            boolean is_trusted,
            List<String> rules,
            e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.filter_id = filter_id;
        this.group_id = group_id;
        this.is_trusted = is_trusted;
        this.rules = M5.d.e("rules", rules);
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public ActiveRulesInfo(
            int filter_id,
            int group_id,
            boolean is_trusted,
            List<String> rules,
            e unknownFields,
            int mask,
            h marker) {
        this(
                (mask & 1) != 0 ? 0 : filter_id,
                (mask & 2) != 0 ? 0 : group_id,
                (mask & 4) != 0 ? false : is_trusted,
                (mask & 8) != 0 ? Collections.emptyList() : rules,
                (mask & 16) != 0 ? e.l : unknownFields);
    }

    public final int getFilter_id() {
        return filter_id;
    }

    public final int getGroup_id() {
        return group_id;
    }

    public final boolean is_trusted() {
        return is_trusted;
    }

    public final List<String> getRules() {
        return rules;
    }

    public final ActiveRulesInfo copy(
            int filter_id,
            int group_id,
            boolean is_trusted,
            List<String> rules,
            e unknownFields) {
        return new ActiveRulesInfo(filter_id, group_id, is_trusted, rules, unknownFields);
    }

    public static ActiveRulesInfo copy$default(
            ActiveRulesInfo source,
            int filter_id,
            int group_id,
            boolean is_trusted,
            List<String> rules,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.filter_id : filter_id,
                (mask & 2) != 0 ? source.group_id : group_id,
                (mask & 4) != 0 ? source.is_trusted : is_trusted,
                (mask & 8) != 0 ? source.rules : rules,
                (mask & 16) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof ActiveRulesInfo)) return false;
        ActiveRulesInfo that = (ActiveRulesInfo) other;
        return unknownFields().equals(that.unknownFields())
                && this.filter_id == that.filter_id
                && this.group_id == that.group_id
                && this.is_trusted == that.is_trusted
                && Objects.equals(this.rules, that.rules);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Integer.hashCode(this.filter_id);
        hash = 37 * hash + Integer.hashCode(this.group_id);
        hash = 37 * hash + Boolean.hashCode(this.is_trusted);
        hash = 37 * hash + Objects.hashCode(this.rules);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        parts.add("filter_id=" + this.filter_id);
        parts.add("group_id=" + this.group_id);
        parts.add("is_trusted=" + this.is_trusted);
        if (!this.rules.isEmpty()) {
            parts.add("rules=" + M5.d.g(this.rules));
        }
        return "ActiveRulesInfo{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.ActiveRulesInfo",
                    syntax, null, "misc_models.proto");
        }

        @Override
        public ActiveRulesInfo decode(t reader) {
            long token = reader.e();
            int filter_id = 0;
            int group_id = 0;
            boolean is_trusted = false;
            List<String> rules = new ArrayList<>();
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        filter_id = (Integer) q.INT32.decode(reader);
                        break;
                    case 2:
                        group_id = (Integer) q.INT32.decode(reader);
                        break;
                    case 3:
                        is_trusted = (Boolean) q.BOOL.decode(reader);
                        break;
                    case 4:
                        rules.add((String) q.STRING.decode(reader));
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new ActiveRulesInfo(filter_id, group_id, is_trusted, rules, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((ActiveRulesInfo) value);
        }

        public int encodedSize(ActiveRulesInfo value) {
            int size = value.unknownFields().u();
            if (value.filter_id != 0) {
                size += q.INT32.encodedSizeWithTag(1, value.filter_id);
            }
            if (value.group_id != 0) {
                size += q.INT32.encodedSizeWithTag(2, value.group_id);
            }
            if (value.is_trusted) {
                size += q.BOOL.encodedSizeWithTag(3, value.is_trusted);
            }
            size += q.STRING.asRepeated().encodedSizeWithTag(4, value.rules);
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (ActiveRulesInfo) value);
        }

        public void encode(u writer, ActiveRulesInfo value) {
            if (value.filter_id != 0) {
                q.INT32.encodeWithTag(writer, 1, value.filter_id);
            }
            if (value.group_id != 0) {
                q.INT32.encodeWithTag(writer, 2, value.group_id);
            }
            if (value.is_trusted) {
                q.BOOL.encodeWithTag(writer, 3, value.is_trusted);
            }
            q.STRING.asRepeated().encodeWithTag(writer, 4, value.rules);
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (ActiveRulesInfo) value);
        }

        public void encode(w writer, ActiveRulesInfo value) {
            writer.g(value.unknownFields());
            q.STRING.asRepeated().encodeWithTag(writer, 4, value.rules);
            if (value.is_trusted) {
                q.BOOL.encodeWithTag(writer, 3, value.is_trusted);
            }
            if (value.group_id != 0) {
                q.INT32.encodeWithTag(writer, 2, value.group_id);
            }
            if (value.filter_id != 0) {
                q.INT32.encodeWithTag(writer, 1, value.filter_id);
            }
        }

        @Override
        public Object redact(Object value) {
            return redact((ActiveRulesInfo) value);
        }

        public ActiveRulesInfo redact(ActiveRulesInfo value) {
            return value.copy(value.filter_id, value.group_id, value.is_trusted, value.rules, e.l);
        }
    }
}
