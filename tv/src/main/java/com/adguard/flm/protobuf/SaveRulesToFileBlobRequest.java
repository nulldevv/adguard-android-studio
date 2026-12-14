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

public final class SaveRulesToFileBlobRequest extends m {
    private static final long serialVersionUID = 0L;
    public static final Companion Companion = new Companion(null);
    public static final q ADAPTER = new Companion$ADAPTER$1(
            d.LENGTH_DELIMITED, kotlin.jvm.internal.G.b(SaveRulesToFileBlobRequest.class), y.PROTO_3);

    @A(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "filterId",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 0, tag = 1)
    private final int filter_id;

    @A(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "filePath",
            label = A.a.OMIT_IDENTITY,
            schemaIndex = 1, tag = 2)
    private final String file_path;

    public SaveRulesToFileBlobRequest() {
        this(0, "", e.l);
    }

    public SaveRulesToFileBlobRequest(int filter_id, String file_path, e unknownFields) {
        super(ADAPTER, Objects.requireNonNull(unknownFields, "unknownFields"));
        this.filter_id = filter_id;
        this.file_path = Objects.requireNonNull(file_path, "file_path");
    }

    // Kotlin callers select omitted arguments with this bit mask.
    public SaveRulesToFileBlobRequest(int filter_id, String file_path, e unknownFields, int mask, h marker) {
        this(
                (mask & 1) != 0 ? 0 : filter_id,
                (mask & 2) != 0 ? "" : file_path,
                (mask & 4) != 0 ? e.l : unknownFields);
    }

    public final int getFilter_id() {
        return filter_id;
    }

    public final String getFile_path() {
        return file_path;
    }

    public final SaveRulesToFileBlobRequest copy(int filter_id, String file_path, e unknownFields) {
        return new SaveRulesToFileBlobRequest(filter_id, file_path, unknownFields);
    }

    public static SaveRulesToFileBlobRequest copy$default(
            SaveRulesToFileBlobRequest source,
            int filter_id,
            String file_path,
            e unknownFields,
            int mask,
            Object marker) {
        return source.copy(
                (mask & 1) != 0 ? source.filter_id : filter_id,
                (mask & 2) != 0 ? source.file_path : file_path,
                (mask & 4) != 0 ? source.unknownFields() : unknownFields);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof SaveRulesToFileBlobRequest)) return false;
        SaveRulesToFileBlobRequest that = (SaveRulesToFileBlobRequest) other;
        return unknownFields().equals(that.unknownFields())
                && this.filter_id == that.filter_id
                && Objects.equals(this.file_path, that.file_path);
    }

    @Override
    public int hashCode() {
        if (hashCode != 0) return hashCode;
        int hash = unknownFields().hashCode();
        hash = 37 * hash + Integer.hashCode(this.filter_id);
        hash = 37 * hash + Objects.hashCode(this.file_path);
        hashCode = hash;
        return hash;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        parts.add("filter_id=" + this.filter_id);
        parts.add("file_path=" + M5.d.f(this.file_path));
        return "SaveRulesToFileBlobRequest{" + String.join(", ", parts) + "}";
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
            super(encoding, type, "type.googleapis.com/filter_list_manager.SaveRulesToFileBlobRequest",
                    syntax, null, "flm_interface.proto");
        }

        @Override
        public SaveRulesToFileBlobRequest decode(t reader) {
            long token = reader.e();
            int filter_id = 0;
            String file_path = "";
            for (int tag = reader.j(); tag != -1; tag = reader.j()) {
                switch (tag) {
                    case 1:
                        filter_id = (Integer) q.INT32.decode(reader);
                        break;
                    case 2:
                        file_path = (String) q.STRING.decode(reader);
                        break;
                    default:
                        reader.p(tag);
                }
            }
            return new SaveRulesToFileBlobRequest(filter_id, file_path, reader.f(token));
        }

        @Override
        public int encodedSize(Object value) {
            return encodedSize((SaveRulesToFileBlobRequest) value);
        }

        public int encodedSize(SaveRulesToFileBlobRequest value) {
            int size = value.unknownFields().u();
            if (value.filter_id != 0) {
                size += q.INT32.encodedSizeWithTag(1, value.filter_id);
            }
            if (!value.file_path.isEmpty()) {
                size += q.STRING.encodedSizeWithTag(2, value.file_path);
            }
            return size;
        }

        @Override
        public void encode(u writer, Object value) {
            encode(writer, (SaveRulesToFileBlobRequest) value);
        }

        public void encode(u writer, SaveRulesToFileBlobRequest value) {
            if (value.filter_id != 0) {
                q.INT32.encodeWithTag(writer, 1, value.filter_id);
            }
            if (!value.file_path.isEmpty()) {
                q.STRING.encodeWithTag(writer, 2, value.file_path);
            }
            writer.a(value.unknownFields());
        }

        @Override
        public void encode(w writer, Object value) {
            encode(writer, (SaveRulesToFileBlobRequest) value);
        }

        public void encode(w writer, SaveRulesToFileBlobRequest value) {
            writer.g(value.unknownFields());
            if (!value.file_path.isEmpty()) {
                q.STRING.encodeWithTag(writer, 2, value.file_path);
            }
            if (value.filter_id != 0) {
                q.INT32.encodeWithTag(writer, 1, value.filter_id);
            }
        }

        @Override
        public Object redact(Object value) {
            return redact((SaveRulesToFileBlobRequest) value);
        }

        public SaveRulesToFileBlobRequest redact(SaveRulesToFileBlobRequest value) {
            return value.copy(value.filter_id, value.file_path, e.l);
        }
    }
}
