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

public final class GetActiveRulesRawRequest extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.H.b(GetActiveRulesRawRequest.class), y.PROTO_3);

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "filterBy",
            label = A.a.PACKED,
            schemaIndex = 0, tag = 1)
    private final List<Integer> filter_by;

    public GetActiveRulesRawRequest() {
        this(Collections.emptyList(), e.l);
    }

    public GetActiveRulesRawRequest(List<Integer> filter_by, e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.filter_by = E6.d.e("filter_by", filter_by);
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public GetActiveRulesRawRequest(List<Integer> filter_by, e unknownFields, int mask, h marker) {
        this(
                (mask & 1) != 0 ? Collections.emptyList() : filter_by,
                (mask & 2) != 0 ? e.l : unknownFields);
    }

    public final List<Integer> getFilter_by() {
        return filter_by;
    }

    public final GetActiveRulesRawRequest copy(List<Integer> filter_by, e unknownFields) {
        return new GetActiveRulesRawRequest(filter_by, unknownFields);
    }

    public static GetActiveRulesRawRequest copy$default(
            GetActiveRulesRawRequest source,
            List<Integer> filter_by,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.filter_by : filter_by,
                (mask & 2) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof GetActiveRulesRawRequest)) return false;
        GetActiveRulesRawRequest that = (GetActiveRulesRawRequest) other;
        return unknownFields().equals(that.unknownFields())
                && Objects.equals(this.filter_by, that.filter_by);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Objects.hashCode(this.filter_by);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        if (!this.filter_by.isEmpty()) {
            parts.add("filter_by=" + this.filter_by);
        }
        return "GetActiveRulesRawRequest{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.GetActiveRulesRawRequest",
                    syntax, null, "flm_interface.proto");
        }

        @Override
        public GetActiveRulesRawRequest decode(t reader) {
            long token = reader.e();
            List<Integer> filter_by = new ArrayList<>();
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        filter_by.add((Integer) q.INT32.decode(reader));
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new GetActiveRulesRawRequest(filter_by, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((GetActiveRulesRawRequest) value);
        }

        public int encodedSize(GetActiveRulesRawRequest value) {
            int size = value.unknownFields().u();
            size += q.INT32.asPacked().encodedSizeWithTag(1, value.filter_by);
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (GetActiveRulesRawRequest) value);
        }

        public void encode(u writer, GetActiveRulesRawRequest value) {
            q.INT32.asPacked().encodeWithTag(writer, 1, value.filter_by);
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (GetActiveRulesRawRequest) value);
        }

        public void encode(w writer, GetActiveRulesRawRequest value) {
            writer.g(value.unknownFields());
            q.INT32.asPacked().encodeWithTag(writer, 1, value.filter_by);
        }

        @Override
        public Object redact(Object value) {
            return redact((GetActiveRulesRawRequest) value);
        }

        public GetActiveRulesRawRequest redact(GetActiveRulesRawRequest value) {
            return value.copy(value.filter_by, e.l);
        }
    }
}
