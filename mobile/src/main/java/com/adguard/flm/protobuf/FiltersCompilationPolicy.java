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

public final class FiltersCompilationPolicy extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.H.b(FiltersCompilationPolicy.class), y.PROTO_3);

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING",
            label = A.a.REPEATED,
            schemaIndex = 0, tag = 1)
    private final List<String> constants;

    public FiltersCompilationPolicy() {
        this(Collections.emptyList(), e.l);
    }

    public FiltersCompilationPolicy(List<String> constants, e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.constants = E6.d.e("constants", constants);
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public FiltersCompilationPolicy(List<String> constants, e unknownFields, int mask, h marker) {
        this(
                (mask & 1) != 0 ? Collections.emptyList() : constants,
                (mask & 2) != 0 ? e.l : unknownFields);
    }

    public final List<String> getConstants() {
        return constants;
    }

    public final FiltersCompilationPolicy copy(List<String> constants, e unknownFields) {
        return new FiltersCompilationPolicy(constants, unknownFields);
    }

    public static FiltersCompilationPolicy copy$default(
            FiltersCompilationPolicy source,
            List<String> constants,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.constants : constants,
                (mask & 2) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof FiltersCompilationPolicy)) return false;
        FiltersCompilationPolicy that = (FiltersCompilationPolicy) other;
        return unknownFields().equals(that.unknownFields())
                && Objects.equals(this.constants, that.constants);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Objects.hashCode(this.constants);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        if (!this.constants.isEmpty()) {
            parts.add("constants=" + E6.d.g(this.constants));
        }
        return "FiltersCompilationPolicy{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.FiltersCompilationPolicy",
                    syntax, null, "configuration.proto");
        }

        @Override
        public FiltersCompilationPolicy decode(t reader) {
            long token = reader.e();
            List<String> constants = new ArrayList<>();
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        constants.add((String) q.STRING.decode(reader));
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new FiltersCompilationPolicy(constants, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((FiltersCompilationPolicy) value);
        }

        public int encodedSize(FiltersCompilationPolicy value) {
            int size = value.unknownFields().u();
            size += q.STRING.asRepeated().encodedSizeWithTag(1, value.constants);
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (FiltersCompilationPolicy) value);
        }

        public void encode(u writer, FiltersCompilationPolicy value) {
            q.STRING.asRepeated().encodeWithTag(writer, 1, value.constants);
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (FiltersCompilationPolicy) value);
        }

        public void encode(w writer, FiltersCompilationPolicy value) {
            writer.g(value.unknownFields());
            q.STRING.asRepeated().encodeWithTag(writer, 1, value.constants);
        }

        @Override
        public Object redact(Object value) {
            return redact((FiltersCompilationPolicy) value);
        }

        public FiltersCompilationPolicy redact(FiltersCompilationPolicy value) {
            return value.copy(value.constants, e.l);
        }
    }
}
