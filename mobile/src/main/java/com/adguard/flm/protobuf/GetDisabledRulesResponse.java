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

public final class GetDisabledRulesResponse extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.H.b(GetDisabledRulesResponse.class), y.PROTO_3);

    @A(adapter = "com.adguard.flm.protobuf.DisabledRulesRaw#ADAPTER", jsonName = "rulesRaw",
            label = A.a.REPEATED,
            schemaIndex = 0, tag = 1)
    private final List<DisabledRulesRaw> rules_raw;

    @A(adapter = "com.adguard.flm.protobuf.AGOuterError#ADAPTER",
            schemaIndex = 1, tag = 2)
    private final AGOuterError error;

    public GetDisabledRulesResponse() {
        this(Collections.emptyList(), null, e.l);
    }

    public GetDisabledRulesResponse(List<DisabledRulesRaw> rules_raw, AGOuterError error, e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.rules_raw = E6.d.e("rules_raw", rules_raw);
        this.error = error;
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public GetDisabledRulesResponse(
            List<DisabledRulesRaw> rules_raw,
            AGOuterError error,
            e unknownFields,
            int mask,
            h marker) {
        this(
                (mask & 1) != 0 ? Collections.emptyList() : rules_raw,
                (mask & 2) != 0 ? null : error,
                (mask & 4) != 0 ? e.l : unknownFields);
    }

    public final List<DisabledRulesRaw> getRules_raw() {
        return rules_raw;
    }

    public final AGOuterError getError() {
        return error;
    }

    public final GetDisabledRulesResponse copy(List<DisabledRulesRaw> rules_raw, AGOuterError error, e unknownFields) {
        return new GetDisabledRulesResponse(rules_raw, error, unknownFields);
    }

    public static GetDisabledRulesResponse copy$default(
            GetDisabledRulesResponse source,
            List<DisabledRulesRaw> rules_raw,
            AGOuterError error,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.rules_raw : rules_raw,
                (mask & 2) != 0 ? source.error : error,
                (mask & 4) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof GetDisabledRulesResponse)) return false;
        GetDisabledRulesResponse that = (GetDisabledRulesResponse) other;
        return unknownFields().equals(that.unknownFields())
                && Objects.equals(this.rules_raw, that.rules_raw)
                && Objects.equals(this.error, that.error);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Objects.hashCode(this.rules_raw);
        hash = 37 * hash + Objects.hashCode(this.error);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        if (!this.rules_raw.isEmpty()) {
            parts.add("rules_raw=" + this.rules_raw);
        }
        if (this.error != null) {
            parts.add("error=" + this.error);
        }
        return "GetDisabledRulesResponse{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.GetDisabledRulesResponse",
                    syntax, null, "flm_interface.proto");
        }

        @Override
        public GetDisabledRulesResponse decode(t reader) {
            long token = reader.e();
            List<DisabledRulesRaw> rules_raw = new ArrayList<>();
            AGOuterError error = null;
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        rules_raw.add((DisabledRulesRaw) DisabledRulesRaw.ADAPTER.decode(reader));
                        break;
                    case 2:
                        error = (AGOuterError) AGOuterError.ADAPTER.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new GetDisabledRulesResponse(rules_raw, error, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((GetDisabledRulesResponse) value);
        }

        public int encodedSize(GetDisabledRulesResponse value) {
            int size = value.unknownFields().u();
            size += DisabledRulesRaw.ADAPTER.asRepeated().encodedSizeWithTag(1, value.rules_raw);
            size += AGOuterError.ADAPTER.encodedSizeWithTag(2, value.error);
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (GetDisabledRulesResponse) value);
        }

        public void encode(u writer, GetDisabledRulesResponse value) {
            DisabledRulesRaw.ADAPTER.asRepeated().encodeWithTag(writer, 1, value.rules_raw);
            AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.error);
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (GetDisabledRulesResponse) value);
        }

        public void encode(w writer, GetDisabledRulesResponse value) {
            writer.g(value.unknownFields());
            AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.error);
            DisabledRulesRaw.ADAPTER.asRepeated().encodeWithTag(writer, 1, value.rules_raw);
        }

        @Override
        public Object redact(Object value) {
            return redact((GetDisabledRulesResponse) value);
        }

        public GetDisabledRulesResponse redact(GetDisabledRulesResponse value) {
            return value.copy(
                    E6.d.a(value.rules_raw, DisabledRulesRaw.ADAPTER),
                    value.error == null ? null : (AGOuterError) AGOuterError.ADAPTER.redact(value.error),
                    e.l);
        }
    }
}
