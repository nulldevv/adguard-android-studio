package p520w6;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import org.json.JSONException;
import org.json.JSONObject;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: w6.a, reason: use source file name */
/* JADX INFO: compiled from: IFramePlayerOptions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \t2\u00020\u0001:\u0002\n\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"Lw6/a;", "", "Lorg/json/JSONObject;", "playerOptions", "<init>", "(Lorg/json/JSONObject;)V", "", "toString", "()Ljava/lang/String;", "b", "a", "Lorg/json/JSONObject;", "core_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class IFramePlayerOptions {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    public static final IFramePlayerOptions f41530c = new a().m39571d(1).m39570c();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final JSONObject playerOptions;

    /* JADX INFO: renamed from: w6.a$a */
    /* JADX INFO: compiled from: IFramePlayerOptions.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014¨\u0006\u0016"}, m34209d2 = {"Lw6/a$a;", "", "<init>", "()V", "Lw6/a;", "c", "()Lw6/a;", "", "controls", DateTokenConverter.CONVERTER_KEY, "(I)Lw6/a$a;", "", Action.KEY_ATTRIBUTE, "value", "Le7/E;", "b", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "(Ljava/lang/String;I)V", "Lorg/json/JSONObject;", "Lorg/json/JSONObject;", "builderOptions", "core_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final JSONObject builderOptions = new JSONObject();

        public a() {
            m39568a("autoplay", 0);
            m39568a("mute", 0);
            m39568a("controls", 0);
            m39568a("enablejsapi", 1);
            m39568a("fs", 1);
            m39569b("origin", "https://m.youtube.com");
            m39568a("rel", 0);
            m39568a("showinfo", 0);
            m39568a("iv_load_policy", 3);
            m39568a("modestbranding", 1);
            m39568a("cc_load_policy", 0);
        }

        /* JADX INFO: renamed from: a */
        public final void m39568a(String key, int value) {
            try {
                this.builderOptions.put(key, value);
            } catch (JSONException unused) {
                throw new RuntimeException("Illegal JSON value " + key + ": " + value);
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m39569b(String key, String value) {
            try {
                this.builderOptions.put(key, value);
            } catch (JSONException unused) {
                throw new RuntimeException("Illegal JSON value " + key + ": " + value);
            }
        }

        /* JADX INFO: renamed from: c */
        public final IFramePlayerOptions m39570c() {
            return new IFramePlayerOptions(this.builderOptions, null);
        }

        /* JADX INFO: renamed from: d */
        public final a m39571d(int controls) {
            m39568a("controls", controls);
            return this;
        }
    }

    /* JADX INFO: renamed from: w6.a$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: IFramePlayerOptions.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lw6/a$b;", "", "<init>", "()V", "Lw6/a;", "default", "Lw6/a;", "a", "()Lw6/a;", "core_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final IFramePlayerOptions m39572a() {
            return IFramePlayerOptions.f41530c;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ IFramePlayerOptions(JSONObject jSONObject, DefaultConstructorMarker defaultConstructorMarker) {
        this(jSONObject);
    }

    /* JADX INFO: renamed from: b */
    public final String m39567b() throws JSONException {
        String string = this.playerOptions.getString("origin");
        Intrinsics3.m34266f(string, "getString(...)");
        return string;
    }

    public String toString() {
        String string = this.playerOptions.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    public IFramePlayerOptions(JSONObject jSONObject) {
        this.playerOptions = jSONObject;
    }
}
