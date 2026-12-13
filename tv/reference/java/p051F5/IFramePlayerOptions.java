package p051F5;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import org.json.JSONException;
import org.json.JSONObject;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: F5.a, reason: use source file name */
/* JADX INFO: compiled from: IFramePlayerOptions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \t2\u00020\u0001:\u0002\n\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m19802d2 = {"LF5/a;", "", "Lorg/json/JSONObject;", "playerOptions", "<init>", "(Lorg/json/JSONObject;)V", "", "toString", "()Ljava/lang/String;", "b", "a", "Lorg/json/JSONObject;", "core_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class IFramePlayerOptions {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    public static final IFramePlayerOptions f1347c = new a().m1644d(1).m1643c();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final JSONObject playerOptions;

    /* JADX INFO: renamed from: F5.a$a */
    /* JADX INFO: compiled from: IFramePlayerOptions.kt */
    @Metadata(m19801d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014¨\u0006\u0016"}, m19802d2 = {"LF5/a$a;", "", "<init>", "()V", "LF5/a;", "c", "()LF5/a;", "", "controls", DateTokenConverter.CONVERTER_KEY, "(I)LF5/a$a;", "", Action.KEY_ATTRIBUTE, "value", "Lm6/E;", "b", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "(Ljava/lang/String;I)V", "Lorg/json/JSONObject;", "Lorg/json/JSONObject;", "builderOptions", "core_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final JSONObject builderOptions = new JSONObject();

        public a() {
            m1641a("autoplay", 0);
            m1641a("mute", 0);
            m1641a("controls", 0);
            m1641a("enablejsapi", 1);
            m1641a("fs", 1);
            m1642b("origin", "https://m.youtube.com");
            m1641a("rel", 0);
            m1641a("showinfo", 0);
            m1641a("iv_load_policy", 3);
            m1641a("modestbranding", 1);
            m1641a("cc_load_policy", 0);
        }

        /* JADX INFO: renamed from: a */
        public final void m1641a(String key, int value) {
            try {
                this.builderOptions.put(key, value);
            } catch (JSONException unused) {
                throw new RuntimeException("Illegal JSON value " + key + ": " + value);
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m1642b(String key, String value) {
            try {
                this.builderOptions.put(key, value);
            } catch (JSONException unused) {
                throw new RuntimeException("Illegal JSON value " + key + ": " + value);
            }
        }

        /* JADX INFO: renamed from: c */
        public final IFramePlayerOptions m1643c() {
            return new IFramePlayerOptions(this.builderOptions, null);
        }

        /* JADX INFO: renamed from: d */
        public final a m1644d(int controls) {
            m1641a("controls", controls);
            return this;
        }
    }

    /* JADX INFO: renamed from: F5.a$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: IFramePlayerOptions.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"LF5/a$b;", "", "<init>", "()V", "LF5/a;", "default", "LF5/a;", "a", "()LF5/a;", "core_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final IFramePlayerOptions m1645a() {
            return IFramePlayerOptions.f1347c;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ IFramePlayerOptions(JSONObject jSONObject, DefaultConstructorMarker defaultConstructorMarker) {
        this(jSONObject);
    }

    /* JADX INFO: renamed from: b */
    public final String m1640b() throws JSONException {
        String string = this.playerOptions.getString("origin");
        Intrinsics.m19858e(string, "getString(...)");
        return string;
    }

    public String toString() {
        String string = this.playerOptions.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    public IFramePlayerOptions(JSONObject jSONObject) {
        this.playerOptions = jSONObject;
    }
}
