package p000A;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Map;
import p234X3.JsonSerializable2;
import p291c4.SerializedJsonView;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: A.h, reason: use source file name */
/* JADX INFO: compiled from: SessionStartRequestDto.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R#\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\n8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, m34209d2 = {"LA/h;", "LX3/b;", "", "syntheticId", "appType", "version", "LA/e;", "userAgent", "LA/c;", "props", "", "tests", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LA/e;LA/c;Ljava/util/Map;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "e", "Ljava/lang/String;", "getSyntheticId", "()Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "getAppType", "j", "getVersion", "k", "LA/e;", "getUserAgent", "()LA/e;", "l", "LA/c;", "getProps", "()LA/c;", "m", "Ljava/util/Map;", "a", "()Ljava/util/Map;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SessionStartRequestDto implements JsonSerializable2 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String syntheticId;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final String appType;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final String version;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final EventUserAgent userAgent;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final EventInfoProperties props;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Map<String, String> tests;

    /* JADX INFO: renamed from: A.h$a */
    /* JADX INFO: compiled from: SessionStartRequestDto.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "testsView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {
        public a() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m9a(SerializedJsonView testsView) {
            Intrinsics3.m34267g(testsView, "testsView");
            for (Map.Entry<String, String> entry : SessionStartRequestDto.this.m8a().entrySet()) {
                testsView.mo13997e(entry.getKey(), entry.getValue());
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m9a(serializedJsonView);
            return Unit.f31232a;
        }
    }

    public SessionStartRequestDto(String syntheticId, String appType, String version, EventUserAgent userAgent, EventInfoProperties eventInfoProperties, Map<String, String> tests) {
        Intrinsics3.m34267g(syntheticId, "syntheticId");
        Intrinsics3.m34267g(appType, "appType");
        Intrinsics3.m34267g(version, "version");
        Intrinsics3.m34267g(userAgent, "userAgent");
        Intrinsics3.m34267g(tests, "tests");
        this.syntheticId = syntheticId;
        this.appType = appType;
        this.version = version;
        this.userAgent = userAgent;
        this.props = eventInfoProperties;
        this.tests = tests;
    }

    /* JADX INFO: renamed from: a */
    public final Map<String, String> m8a() {
        return this.tests;
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo13997e("synthetic_id", this.syntheticId);
        view.mo13997e("app_type", this.appType);
        view.mo13997e("version", this.version);
        view.mo13995c("user_agent", this.userAgent);
        EventInfoProperties eventInfoProperties = this.props;
        if (eventInfoProperties != null) {
            view.mo13995c("props", eventInfoProperties);
        }
        if (!this.tests.isEmpty()) {
            view.mo13994b("tests", new a());
        }
    }
}
