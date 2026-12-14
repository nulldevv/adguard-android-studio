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

public final class FilterGroup extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.H.b(FilterGroup.class), y.PROTO_3);

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT32",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 0, tag = 1)
    private final int id;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 1, tag = 2)
    private final String name;

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "displayNumber",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 2, tag = 3)
    private final int display_number;

    public FilterGroup() {
        this(0, "", 0, e.l);
    }

    public FilterGroup(int id, String name, int display_number, e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.id = id;
        this.name = Objects.requireNonNull(name, "name");
        this.display_number = display_number;
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public FilterGroup(
            int id,
            String name,
            int display_number,
            e unknownFields,
            int mask,
            h marker) {
        this(
                (mask & 1) != 0 ? 0 : id,
                (mask & 2) != 0 ? "" : name,
                (mask & 4) != 0 ? 0 : display_number,
                (mask & 8) != 0 ? e.l : unknownFields);
    }

    public final int getId() {
        return id;
    }

    public final String getName() {
        return name;
    }

    public final int getDisplay_number() {
        return display_number;
    }

    public final FilterGroup copy(int id, String name, int display_number, e unknownFields) {
        return new FilterGroup(id, name, display_number, unknownFields);
    }

    public static FilterGroup copy$default(
            FilterGroup source,
            int id,
            String name,
            int display_number,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.id : id,
                (mask & 2) != 0 ? source.name : name,
                (mask & 4) != 0 ? source.display_number : display_number,
                (mask & 8) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof FilterGroup)) return false;
        FilterGroup that = (FilterGroup) other;
        return unknownFields().equals(that.unknownFields())
                && this.id == that.id
                && Objects.equals(this.name, that.name)
                && this.display_number == that.display_number;
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Integer.hashCode(this.id);
        hash = 37 * hash + Objects.hashCode(this.name);
        hash = 37 * hash + Integer.hashCode(this.display_number);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        parts.add("id=" + this.id);
        parts.add("name=" + E6.d.f(this.name));
        parts.add("display_number=" + this.display_number);
        return "FilterGroup{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.FilterGroup",
                    syntax, null, "filters.proto");
        }

        @Override
        public FilterGroup decode(t reader) {
            long token = reader.e();
            int id = 0;
            String name = "";
            int display_number = 0;
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        id = (Integer) q.INT32.decode(reader);
                        break;
                    case 2:
                        name = (String) q.STRING.decode(reader);
                        break;
                    case 3:
                        display_number = (Integer) q.INT32.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new FilterGroup(id, name, display_number, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((FilterGroup) value);
        }

        public int encodedSize(FilterGroup value) {
            int size = value.unknownFields().u();
            if (value.id != 0) {
                size += q.INT32.encodedSizeWithTag(1, value.id);
            }
            if (!value.name.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(2, value.name);
            }
            if (value.display_number != 0) {
                size += q.INT32.encodedSizeWithTag(3, value.display_number);
            }
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (FilterGroup) value);
        }

        public void encode(u writer, FilterGroup value) {
            if (value.id != 0) {
                q.INT32.encodeWithTag(writer, 1, value.id);
            }
            if (!value.name.isEmpty()) {
                q.STRING.encodeWithTag(writer, 2, value.name);
            }
            if (value.display_number != 0) {
                q.INT32.encodeWithTag(writer, 3, value.display_number);
            }
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (FilterGroup) value);
        }

        public void encode(w writer, FilterGroup value) {
            writer.g(value.unknownFields());
            if (value.display_number != 0) {
                q.INT32.encodeWithTag(writer, 3, value.display_number);
            }
            if (!value.name.isEmpty()) {
                q.STRING.encodeWithTag(writer, 2, value.name);
            }
            if (value.id != 0) {
                q.INT32.encodeWithTag(writer, 1, value.id);
            }
        }

        @Override
        public Object redact(Object value) {
            return redact((FilterGroup) value);
        }

        public FilterGroup redact(FilterGroup value) {
            return value.copy(value.id, value.name, value.display_number, e.l);
        }
    }
}
