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

public final class GetActiveRulesResponse extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.H.b(GetActiveRulesResponse.class), y.PROTO_3);

    @A(adapter = "com.adguard.flm.protobuf.ActiveRulesInfo#ADAPTER",
            label = A.a.REPEATED,
            schemaIndex = 0, tag = 1)
    private final List<ActiveRulesInfo> rules;

    @A(adapter = "com.adguard.flm.protobuf.AGOuterError#ADAPTER",
            schemaIndex = 1, tag = 2)
    private final AGOuterError error;

    public GetActiveRulesResponse() {
        this(Collections.emptyList(), null, e.l);
    }

    public GetActiveRulesResponse(List<ActiveRulesInfo> rules, AGOuterError error, e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.rules = E6.d.e("rules", rules);
        this.error = error;
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public GetActiveRulesResponse(
            List<ActiveRulesInfo> rules,
            AGOuterError error,
            e unknownFields,
            int mask,
            h marker) {
        this(
                (mask & 1) != 0 ? Collections.emptyList() : rules,
                (mask & 2) != 0 ? null : error,
                (mask & 4) != 0 ? e.l : unknownFields);
    }

    public final List<ActiveRulesInfo> getRules() {
        return rules;
    }

    public final AGOuterError getError() {
        return error;
    }

    public final GetActiveRulesResponse copy(List<ActiveRulesInfo> rules, AGOuterError error, e unknownFields) {
        return new GetActiveRulesResponse(rules, error, unknownFields);
    }

    public static GetActiveRulesResponse copy$default(
            GetActiveRulesResponse source,
            List<ActiveRulesInfo> rules,
            AGOuterError error,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.rules : rules,
                (mask & 2) != 0 ? source.error : error,
                (mask & 4) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof GetActiveRulesResponse)) return false;
        GetActiveRulesResponse that = (GetActiveRulesResponse) other;
        return unknownFields().equals(that.unknownFields())
                && Objects.equals(this.rules, that.rules)
                && Objects.equals(this.error, that.error);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Objects.hashCode(this.rules);
        hash = 37 * hash + Objects.hashCode(this.error);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        if (!this.rules.isEmpty()) {
            parts.add("rules=" + this.rules);
        }
        if (this.error != null) {
            parts.add("error=" + this.error);
        }
        return "GetActiveRulesResponse{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.GetActiveRulesResponse",
                    syntax, null, "flm_interface.proto");
        }

        @Override
        public GetActiveRulesResponse decode(t reader) {
            long token = reader.e();
            List<ActiveRulesInfo> rules = new ArrayList<>();
            AGOuterError error = null;
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        rules.add((ActiveRulesInfo) ActiveRulesInfo.ADAPTER.decode(reader));
                        break;
                    case 2:
                        error = (AGOuterError) AGOuterError.ADAPTER.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new GetActiveRulesResponse(rules, error, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((GetActiveRulesResponse) value);
        }

        public int encodedSize(GetActiveRulesResponse value) {
            int size = value.unknownFields().u();
            size += ActiveRulesInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, value.rules);
            size += AGOuterError.ADAPTER.encodedSizeWithTag(2, value.error);
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (GetActiveRulesResponse) value);
        }

        public void encode(u writer, GetActiveRulesResponse value) {
            ActiveRulesInfo.ADAPTER.asRepeated().encodeWithTag(writer, 1, value.rules);
            AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.error);
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (GetActiveRulesResponse) value);
        }

        public void encode(w writer, GetActiveRulesResponse value) {
            writer.g(value.unknownFields());
            AGOuterError.ADAPTER.encodeWithTag(writer, 2, value.error);
            ActiveRulesInfo.ADAPTER.asRepeated().encodeWithTag(writer, 1, value.rules);
        }

        @Override
        public Object redact(Object value) {
            return redact((GetActiveRulesResponse) value);
        }

        public GetActiveRulesResponse redact(GetActiveRulesResponse value) {
            return value.copy(
                    E6.d.a(value.rules, ActiveRulesInfo.ADAPTER),
                    value.error == null ? null : (AGOuterError) AGOuterError.ADAPTER.redact(value.error),
                    e.l);
        }
    }
}
