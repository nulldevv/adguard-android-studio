package p154P3;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializer2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P3.v, reason: use source file name */
/* JADX INFO: compiled from: RequestResult.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u001c\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B3\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u0004\u0018\u00018\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0018\u001a\u00060\u0016j\u0002`\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR*\u0010'\u001a\u00020 2\u0006\u0010!\u001a\u00020 8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b\u001e\u0010$\"\u0004\b%\u0010&R.\u0010+\u001a\u0004\u0018\u00010\u00132\b\u0010!\u001a\u0004\u0018\u00010\u00138\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010(\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b)\u0010*R:\u0010/\u001a\n\u0018\u00010\u0016j\u0004\u0018\u0001`\u00172\u000e\u0010!\u001a\n\u0018\u00010\u0016j\u0004\u0018\u0001`\u00178\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010,\u001a\u0004\b\u001a\u0010\u0019\"\u0004\b-\u0010.R$\u00104\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R$\u00106\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b-\u00101\u001a\u0004\b5\u00103R.\u00109\u001a\u0004\u0018\u00010\u00132\b\u0010!\u001a\u0004\u0018\u00010\u00138\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010(\u001a\u0004\b\"\u0010\u0015\"\u0004\b8\u0010*R$\u0010;\u001a\u0004\u0018\u00010\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b)\u0010(\u001a\u0004\b:\u0010\u0015\"\u0004\b7\u0010*¨\u0006<"}, m34209d2 = {"LP3/v;", "T", "", "Ljava/lang/Class;", "clazz", "LX3/a;", "deserializable", "LX3/c;", "jsonSerializer", "<init>", "(Ljava/lang/Class;LX3/a;LX3/c;)V", "", "throwOnCastException", "f", "(Z)Ljava/lang/Object;", "Le7/E;", "m", "()V", "e", "", "toString", "()Ljava/lang/String;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "n", "()Ljava/lang/Exception;", "a", "Ljava/lang/Class;", "b", "LX3/a;", "c", "LX3/c;", "", "<set-?>", DateTokenConverter.CONVERTER_KEY, "I", "()I", "k", "(I)V", "responseCode", "Ljava/lang/String;", "j", "(Ljava/lang/String;)V", "response", "Ljava/lang/Exception;", "h", "(Ljava/lang/Exception;)V", "exception", "g", "Z", "getSuccess", "()Z", "success", "getRetry", "retry", IntegerTokenConverter.CONVERTER_KEY, "l", "url", "getPostData$common_release", "postData", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class RequestResult2<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Class<T> clazz;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final JsonDeserializable<T> deserializable;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int responseCode;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public String response;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Exception exception;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean success;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean retry;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public String url;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public String postData;

    public RequestResult2(Class<T> clazz, JsonDeserializable<T> jsonDeserializable, JsonSerializer2 jsonSerializer2) {
        Intrinsics3.m34267g(clazz, "clazz");
        this.clazz = clazz;
        this.deserializable = jsonDeserializable;
        this.jsonSerializer = jsonSerializer2;
        this.responseCode = -1;
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ Object m9596g(RequestResult2 requestResult2, boolean z9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z9 = false;
        }
        return requestResult2.m9602f(z9);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Exception getException() {
        return this.exception;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getResponseCode() {
        return this.responseCode;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: e */
    public final void m9601e() {
        this.retry = true;
    }

    /* JADX INFO: renamed from: f */
    public final T m9602f(boolean throwOnCastException) throws Exception {
        JsonSerializer2 jsonSerializer2;
        if (Intrinsics3.m34262b(this.clazz, String.class)) {
            return (T) this.response;
        }
        String str = this.response;
        T t10 = null;
        if (str == null) {
            return null;
        }
        JsonDeserializable<T> jsonDeserializable = this.deserializable;
        if (jsonDeserializable != null && (jsonSerializer2 = this.jsonSerializer) != null) {
            t10 = (T) jsonSerializer2.mo13517b(str, jsonDeserializable);
        }
        if (t10 == null && throwOnCastException) {
            throw m9609n();
        }
        return t10;
    }

    /* JADX INFO: renamed from: h */
    public final void m9603h(Exception exc) {
        this.exception = exc;
    }

    /* JADX INFO: renamed from: i */
    public final void m9604i(String str) {
        this.postData = str;
    }

    /* JADX INFO: renamed from: j */
    public final void m9605j(String str) {
        this.response = str;
    }

    /* JADX INFO: renamed from: k */
    public final void m9606k(int i10) {
        this.responseCode = i10;
    }

    /* JADX INFO: renamed from: l */
    public final void m9607l(String str) {
        this.url = str;
    }

    /* JADX INFO: renamed from: m */
    public final void m9608m() {
        this.success = true;
    }

    /* JADX INFO: renamed from: n */
    public final Exception m9609n() {
        if (this.deserializable == null) {
            return new IllegalStateException("No deserializable for " + this.clazz.getName());
        }
        if (this.jsonSerializer == null) {
            return new IllegalStateException("No JsonSerializer for " + this.clazz.getName());
        }
        return new IllegalArgumentException("Invalid JSON for " + this.clazz.getName());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("RequestResult(responseCode=");
        sb.append(this.responseCode);
        String str = this.response;
        if (str != null) {
            sb.append(", response=");
            sb.append(str);
        }
        Exception exc = this.exception;
        if (exc != null) {
            sb.append(", exception=");
            sb.append(exc.getClass().getName());
            sb.append(": ");
            String message = exc.getMessage();
            if (message == null) {
                message = "";
            }
            sb.append(message);
        }
        sb.append(", success=");
        sb.append(this.success);
        sb.append(", retry=");
        sb.append(this.retry);
        String str2 = this.url;
        if (str2 != null) {
            sb.append(", url=");
            sb.append(str2);
        }
        String str3 = this.postData;
        if (str3 != null) {
            sb.append(", postData=");
            sb.append(str3);
        }
        sb.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }
}
