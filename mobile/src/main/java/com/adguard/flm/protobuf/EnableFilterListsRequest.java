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

public final class EnableFilterListsRequest extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.H.b(EnableFilterListsRequest.class), y.PROTO_3);

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT32",
            label = A.a.PACKED,
            schemaIndex = 0, tag = 1)
    private final List<Integer> ids;

    @A(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isEnabled",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 1, tag = 2)
    private final boolean is_enabled;

    public EnableFilterListsRequest() {
        this(Collections.emptyList(), false, e.l);
    }

    public EnableFilterListsRequest(List<Integer> ids, boolean is_enabled, e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.ids = E6.d.e("ids", ids);
        this.is_enabled = is_enabled;
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public EnableFilterListsRequest(List<Integer> ids, boolean is_enabled, e unknownFields, int mask, h marker) {
        this(
                (mask & 1) != 0 ? Collections.emptyList() : ids,
                (mask & 2) != 0 ? false : is_enabled,
                (mask & 4) != 0 ? e.l : unknownFields);
    }

    public final List<Integer> getIds() {
        return ids;
    }

    public final boolean is_enabled() {
        return is_enabled;
    }

    public final EnableFilterListsRequest copy(List<Integer> ids, boolean is_enabled, e unknownFields) {
        return new EnableFilterListsRequest(ids, is_enabled, unknownFields);
    }

    public static EnableFilterListsRequest copy$default(
            EnableFilterListsRequest source,
            List<Integer> ids,
            boolean is_enabled,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.ids : ids,
                (mask & 2) != 0 ? source.is_enabled : is_enabled,
                (mask & 4) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof EnableFilterListsRequest)) return false;
        EnableFilterListsRequest that = (EnableFilterListsRequest) other;
        return unknownFields().equals(that.unknownFields())
                && Objects.equals(this.ids, that.ids)
                && this.is_enabled == that.is_enabled;
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Objects.hashCode(this.ids);
        hash = 37 * hash + Boolean.hashCode(this.is_enabled);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        if (!this.ids.isEmpty()) {
            parts.add("ids=" + this.ids);
        }
        parts.add("is_enabled=" + this.is_enabled);
        return "EnableFilterListsRequest{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.EnableFilterListsRequest",
                    syntax, null, "flm_interface.proto");
        }

        @Override
        public EnableFilterListsRequest decode(t reader) {
            long token = reader.e();
            List<Integer> ids = new ArrayList<>();
            boolean is_enabled = false;
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        ids.add((Integer) q.INT32.decode(reader));
                        break;
                    case 2:
                        is_enabled = (Boolean) q.BOOL.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new EnableFilterListsRequest(ids, is_enabled, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((EnableFilterListsRequest) value);
        }

        public int encodedSize(EnableFilterListsRequest value) {
            int size = value.unknownFields().u();
            size += q.INT32.asPacked().encodedSizeWithTag(1, value.ids);
            if (value.is_enabled) {
                size += q.BOOL.encodedSizeWithTag(2, value.is_enabled);
            }
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (EnableFilterListsRequest) value);
        }

        public void encode(u writer, EnableFilterListsRequest value) {
            q.INT32.asPacked().encodeWithTag(writer, 1, value.ids);
            if (value.is_enabled) {
                q.BOOL.encodeWithTag(writer, 2, value.is_enabled);
            }
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (EnableFilterListsRequest) value);
        }

        public void encode(w writer, EnableFilterListsRequest value) {
            writer.g(value.unknownFields());
            if (value.is_enabled) {
                q.BOOL.encodeWithTag(writer, 2, value.is_enabled);
            }
            q.INT32.asPacked().encodeWithTag(writer, 1, value.ids);
        }

        @Override
        public Object redact(Object value) {
            return redact((EnableFilterListsRequest) value);
        }

        public EnableFilterListsRequest redact(EnableFilterListsRequest value) {
            return value.copy(value.ids, value.is_enabled, e.l);
        }
    }
}
