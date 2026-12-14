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
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.h;
import kotlin.reflect.KClass;

public final class PathHasDeniedPermission extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.H.b(PathHasDeniedPermission.class), y.PROTO_3);

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 0, tag = 1)
    private final String path;

    public PathHasDeniedPermission() {
        this("", e.l);
    }

    public PathHasDeniedPermission(String path, e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.path = Objects.requireNonNull(path, "path");
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public PathHasDeniedPermission(String path, e unknownFields, int mask, h marker) {
        this((mask & 1) != 0 ? "" : path, (mask & 2) != 0 ? e.l : unknownFields);
    }

    public final String getPath() {
        return path;
    }

    public final PathHasDeniedPermission copy(String path, e unknownFields) {
        return new PathHasDeniedPermission(path, unknownFields);
    }

    public static PathHasDeniedPermission copy$default(
            PathHasDeniedPermission source,
            String path,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.path : path,
                (mask & 2) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof PathHasDeniedPermission)) return false;
        PathHasDeniedPermission that = (PathHasDeniedPermission) other;
        return unknownFields().equals(that.unknownFields())
                && Objects.equals(this.path, that.path);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Objects.hashCode(this.path);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        parts.add("path=" + E6.d.f(this.path));
        return "PathHasDeniedPermission{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.PathHasDeniedPermission",
                    syntax, null, "outer_error.proto");
        }

        @Override
        public PathHasDeniedPermission decode(t reader) {
            long token = reader.e();
            String path = "";
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        path = (String) q.STRING.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new PathHasDeniedPermission(path, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((PathHasDeniedPermission) value);
        }

        public int encodedSize(PathHasDeniedPermission value) {
            int size = value.unknownFields().u();
            if (!value.path.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(1, value.path);
            }
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (PathHasDeniedPermission) value);
        }

        public void encode(u writer, PathHasDeniedPermission value) {
            if (!value.path.isEmpty()) {
                q.STRING.encodeWithTag(writer, 1, value.path);
            }
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (PathHasDeniedPermission) value);
        }

        public void encode(w writer, PathHasDeniedPermission value) {
            writer.g(value.unknownFields());
            if (!value.path.isEmpty()) {
                q.STRING.encodeWithTag(writer, 1, value.path);
            }
        }

        @Override
        public Object redact(Object value) {
            return redact((PathHasDeniedPermission) value);
        }

        public PathHasDeniedPermission redact(PathHasDeniedPermission value) {
            return value.copy(value.path, e.l);
        }
    }
}
