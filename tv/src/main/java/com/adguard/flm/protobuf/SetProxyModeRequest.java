package com.adguard.flm.protobuf;

import com.squareup.wire.A;
import com.squareup.wire.d;
import com.squareup.wire.m;
import com.squareup.wire.m$a;
import com.squareup.wire.q;
import com.squareup.wire.q$b;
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

public final class SetProxyModeRequest extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.G.b(SetProxyModeRequest.class), y.PROTO_3);

    @A(adapter = "com.adguard.flm.protobuf.RawRequestProxyMode#ADAPTER",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 0, tag = 1)
    private final RawRequestProxyMode mode;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "customProxyAddr",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 1, tag = 2)
    private final String custom_proxy_addr;

    public SetProxyModeRequest() {
        this(RawRequestProxyMode.USE_SYSTEM_PROXY, "", e.l);
    }

    public SetProxyModeRequest(RawRequestProxyMode mode, String custom_proxy_addr, e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.mode = Objects.requireNonNull(mode, "mode");
        this.custom_proxy_addr = Objects.requireNonNull(custom_proxy_addr, "custom_proxy_addr");
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public SetProxyModeRequest(
            RawRequestProxyMode mode,
            String custom_proxy_addr,
            e unknownFields,
            int mask,
            h marker) {
        this(
                (mask & 1) != 0 ? RawRequestProxyMode.USE_SYSTEM_PROXY : mode,
                (mask & 2) != 0 ? "" : custom_proxy_addr,
                (mask & 4) != 0 ? e.l : unknownFields);
    }

    public final RawRequestProxyMode getMode() {
        return mode;
    }

    public final String getCustom_proxy_addr() {
        return custom_proxy_addr;
    }

    public final SetProxyModeRequest copy(RawRequestProxyMode mode, String custom_proxy_addr, e unknownFields) {
        return new SetProxyModeRequest(mode, custom_proxy_addr, unknownFields);
    }

    public static SetProxyModeRequest copy$default(
            SetProxyModeRequest source,
            RawRequestProxyMode mode,
            String custom_proxy_addr,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.mode : mode,
                (mask & 2) != 0 ? source.custom_proxy_addr : custom_proxy_addr,
                (mask & 4) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof SetProxyModeRequest)) return false;
        SetProxyModeRequest that = (SetProxyModeRequest) other;
        return unknownFields().equals(that.unknownFields())
                && this.mode == that.mode
                && Objects.equals(this.custom_proxy_addr, that.custom_proxy_addr);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Objects.hashCode(this.mode);
        hash = 37 * hash + Objects.hashCode(this.custom_proxy_addr);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        parts.add("mode=" + this.mode);
        parts.add("custom_proxy_addr=" + M5.d.f(this.custom_proxy_addr));
        return "SetProxyModeRequest{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.SetProxyModeRequest",
                    syntax, null, "flm_interface.proto");
        }

        @Override
        public SetProxyModeRequest decode(t reader) {
            long token = reader.e();
            RawRequestProxyMode mode = RawRequestProxyMode.USE_SYSTEM_PROXY;
            String custom_proxy_addr = "";
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        try {
                            mode = (RawRequestProxyMode) RawRequestProxyMode.ADAPTER.decode(reader);
                        } catch (q$b unknown) {
                            reader.a(tag, d.VARINT, (long) unknown.e);
                        }
                        break;
                    case 2:
                        custom_proxy_addr = (String) q.STRING.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new SetProxyModeRequest(mode, custom_proxy_addr, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((SetProxyModeRequest) value);
        }

        public int encodedSize(SetProxyModeRequest value) {
            int size = value.unknownFields().u();
            if (value.mode != RawRequestProxyMode.USE_SYSTEM_PROXY) {
                size += RawRequestProxyMode.ADAPTER.encodedSizeWithTag(1, value.mode);
            }
            if (!value.custom_proxy_addr.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(2, value.custom_proxy_addr);
            }
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (SetProxyModeRequest) value);
        }

        public void encode(u writer, SetProxyModeRequest value) {
            if (value.mode != RawRequestProxyMode.USE_SYSTEM_PROXY) {
                RawRequestProxyMode.ADAPTER.encodeWithTag(writer, 1, value.mode);
            }
            if (!value.custom_proxy_addr.isEmpty()) {
                q.STRING.encodeWithTag(writer, 2, value.custom_proxy_addr);
            }
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (SetProxyModeRequest) value);
        }

        public void encode(w writer, SetProxyModeRequest value) {
            writer.g(value.unknownFields());
            if (!value.custom_proxy_addr.isEmpty()) {
                q.STRING.encodeWithTag(writer, 2, value.custom_proxy_addr);
            }
            if (value.mode != RawRequestProxyMode.USE_SYSTEM_PROXY) {
                RawRequestProxyMode.ADAPTER.encodeWithTag(writer, 1, value.mode);
            }
        }

        @Override
        public Object redact(Object value) {
            return redact((SetProxyModeRequest) value);
        }

        public SetProxyModeRequest redact(SetProxyModeRequest value) {
            return value.copy(value.mode, value.custom_proxy_addr, e.l);
        }
    }
}
