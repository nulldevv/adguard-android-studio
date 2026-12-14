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

public final class FieldIsEmpty extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.G.b(FieldIsEmpty.class), y.PROTO_3);

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "fieldName",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 0, tag = 1)
    private final String field_name;

    public FieldIsEmpty() {
        this("", e.l);
    }

    public FieldIsEmpty(String field_name, e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.field_name = Objects.requireNonNull(field_name, "field_name");
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public FieldIsEmpty(String field_name, e unknownFields, int mask, h marker) {
        this((mask & 1) != 0 ? "" : field_name, (mask & 2) != 0 ? e.l : unknownFields);
    }

    public final String getField_name() {
        return field_name;
    }

    public final FieldIsEmpty copy(String field_name, e unknownFields) {
        return new FieldIsEmpty(field_name, unknownFields);
    }

    public static FieldIsEmpty copy$default(
            FieldIsEmpty source,
            String field_name,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.field_name : field_name,
                (mask & 2) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof FieldIsEmpty)) return false;
        FieldIsEmpty that = (FieldIsEmpty) other;
        return unknownFields().equals(that.unknownFields())
                && Objects.equals(this.field_name, that.field_name);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Objects.hashCode(this.field_name);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        parts.add("field_name=" + M5.d.f(this.field_name));
        return "FieldIsEmpty{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.FieldIsEmpty",
                    syntax, null, "outer_error.proto");
        }

        @Override
        public FieldIsEmpty decode(t reader) {
            long token = reader.e();
            String field_name = "";
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        field_name = (String) q.STRING.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new FieldIsEmpty(field_name, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((FieldIsEmpty) value);
        }

        public int encodedSize(FieldIsEmpty value) {
            int size = value.unknownFields().u();
            if (!value.field_name.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(1, value.field_name);
            }
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (FieldIsEmpty) value);
        }

        public void encode(u writer, FieldIsEmpty value) {
            if (!value.field_name.isEmpty()) {
                q.STRING.encodeWithTag(writer, 1, value.field_name);
            }
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (FieldIsEmpty) value);
        }

        public void encode(w writer, FieldIsEmpty value) {
            writer.g(value.unknownFields());
            if (!value.field_name.isEmpty()) {
                q.STRING.encodeWithTag(writer, 1, value.field_name);
            }
        }

        @Override
        public Object redact(Object value) {
            return redact((FieldIsEmpty) value);
        }

        public FieldIsEmpty redact(FieldIsEmpty value) {
            return value.copy(value.field_name, e.l);
        }
    }
}
