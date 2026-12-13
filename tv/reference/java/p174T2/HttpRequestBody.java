package p174T2;

import androidx.browser.trusted.sharing.ShareTarget;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: T2.g, reason: use source file name */
/* JADX INFO: compiled from: HttpRequestBody.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0006\u0007\b\t\nR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0082\u0001\u0005\u000b\f\r\u000e\u000f¨\u0006\u0010"}, m19802d2 = {"LT2/g;", "", "", "getContentType", "()Ljava/lang/String;", "contentType", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "LT2/g$a;", "LT2/g$b;", "LT2/g$c;", "LT2/g$d;", "LT2/g$e;", "http_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface HttpRequestBody {

    /* JADX INFO: renamed from: T2.g$a */
    /* JADX INFO: compiled from: HttpRequestBody.kt */
    @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0006¨\u0006\u0013"}, m19802d2 = {"LT2/g$a;", "LT2/g;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/String;", "getContentType", "contentType", "http_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class a implements HttpRequestBody {

        /* JADX INFO: renamed from: a */
        public static final a f5419a = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final String contentType = null;

        public boolean equals(Object other) {
            return this == other || (other instanceof a);
        }

        @Override // p174T2.HttpRequestBody
        public String getContentType() {
            return contentType;
        }

        public int hashCode() {
            return 661675012;
        }

        public String toString() {
            return "Empty";
        }
    }

    /* JADX INFO: renamed from: T2.g$b, reason: from toString */
    /* JADX INFO: compiled from: HttpRequestBody.kt */
    @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R#\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\b¨\u0006\u0016"}, m19802d2 = {"LT2/g$b;", "LT2/g;", "", "", "fields", "<init>", "(Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Map;", "()Ljava/util/Map;", "getContentType", "contentType", "http_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class Form implements HttpRequestBody {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final Map<String, String> fields;

        public Form(Map<String, String> fields) {
            Intrinsics.m19859f(fields, "fields");
            this.fields = fields;
        }

        /* JADX INFO: renamed from: a */
        public final Map<String, String> m6246a() {
            return this.fields;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Form) && Intrinsics.m19854a(this.fields, ((Form) other).fields);
        }

        @Override // p174T2.HttpRequestBody
        public String getContentType() {
            return ShareTarget.ENCODING_TYPE_URL_ENCODED;
        }

        public int hashCode() {
            return this.fields.hashCode();
        }

        public String toString() {
            return "Form(fields=" + this.fields + ")";
        }
    }

    /* JADX INFO: renamed from: T2.g$c, reason: from toString */
    /* JADX INFO: compiled from: HttpRequestBody.kt */
    @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007R\u0014\u0010\u0013\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0014"}, m19802d2 = {"LT2/g$c;", "LT2/g;", "", "json", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getContentType", "contentType", "http_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class Json implements HttpRequestBody {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String json;

        public Json(String json) {
            Intrinsics.m19859f(json, "json");
            this.json = json;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getJson() {
            return this.json;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Json) && Intrinsics.m19854a(this.json, ((Json) other).json);
        }

        @Override // p174T2.HttpRequestBody
        public String getContentType() {
            return "application/json";
        }

        public int hashCode() {
            return this.json.hashCode();
        }

        public String toString() {
            return "Json(json=" + this.json + ")";
        }
    }

    /* JADX INFO: renamed from: T2.g$d, reason: from toString */
    /* JADX INFO: compiled from: HttpRequestBody.kt */
    @Metadata(m19801d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R#\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001c"}, m19802d2 = {"LT2/g$d;", "LT2/g;", "", "", "fields", "", "LT2/e;", "files", "<init>", "(Ljava/util/Map;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Map;", "()Ljava/util/Map;", "b", "Ljava/util/List;", "()Ljava/util/List;", "getContentType", "contentType", "http_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class Multipart implements HttpRequestBody {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final Map<String, String> fields;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final List<HttpFilePart> files;

        public Multipart(Map<String, String> fields, List<HttpFilePart> files) {
            Intrinsics.m19859f(fields, "fields");
            Intrinsics.m19859f(files, "files");
            this.fields = fields;
            this.files = files;
        }

        /* JADX INFO: renamed from: a */
        public final Map<String, String> m6248a() {
            return this.fields;
        }

        /* JADX INFO: renamed from: b */
        public final List<HttpFilePart> m6249b() {
            return this.files;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Multipart)) {
                return false;
            }
            Multipart multipart = (Multipart) other;
            return Intrinsics.m19854a(this.fields, multipart.fields) && Intrinsics.m19854a(this.files, multipart.files);
        }

        @Override // p174T2.HttpRequestBody
        public String getContentType() {
            return ShareTarget.ENCODING_TYPE_MULTIPART;
        }

        public int hashCode() {
            return (this.fields.hashCode() * 31) + this.files.hashCode();
        }

        public String toString() {
            return "Multipart(fields=" + this.fields + ", files=" + this.files + ")";
        }
    }

    String getContentType();

    /* JADX INFO: renamed from: T2.g$e, reason: from toString */
    /* JADX INFO: compiled from: HttpRequestBody.kt */
    @Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0011¨\u0006\u0018"}, m19802d2 = {"LT2/g$e;", "LT2/g;", "", "bytes", "", "contentType", "<init>", "([BLjava/lang/String;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "[B", "()[B", "b", "Ljava/lang/String;", "getContentType", "http_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Raw implements HttpRequestBody {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final byte[] bytes;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String contentType;

        public Raw(byte[] bytes, String str) {
            Intrinsics.m19859f(bytes, "bytes");
            this.bytes = bytes;
            this.contentType = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final byte[] getBytes() {
            return this.bytes;
        }

        public boolean equals(Object other) {
            if (other instanceof Raw) {
                Raw raw = (Raw) other;
                if (Intrinsics.m19854a(raw.getContentType(), getContentType()) && Arrays.equals(raw.bytes, this.bytes)) {
                    return true;
                }
            }
            return false;
        }

        @Override // p174T2.HttpRequestBody
        public String getContentType() {
            return this.contentType;
        }

        public int hashCode() {
            int iHashCode = Arrays.hashCode(this.bytes) * 31;
            String contentType = getContentType();
            return iHashCode + (contentType != null ? contentType.hashCode() : 0);
        }

        public String toString() {
            return "Raw(bytes=" + this.bytes.length + " bytes, contentType=" + getContentType() + ")";
        }

        public /* synthetic */ Raw(byte[] bArr, String str, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this(bArr, (i9 & 2) != 0 ? null : str);
        }
    }
}
