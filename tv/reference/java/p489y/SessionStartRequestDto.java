package p489y;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Map;
import p238a3.JsonSerializable2;
import p303f3.SerializedJsonView;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: y.h, reason: use source file name */
/* JADX INFO: compiled from: SessionStartRequestDto.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R#\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\n8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, m19802d2 = {"Ly/h;", "La3/b;", "", "syntheticId", "appType", "version", "Ly/e;", "userAgent", "Ly/c;", "props", "", "tests", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ly/e;Ly/c;Ljava/util/Map;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "e", "Ljava/lang/String;", "getSyntheticId", "()Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "getAppType", "j", "getVersion", "k", "Ly/e;", "getUserAgent", "()Ly/e;", "l", "Ly/c;", "getProps", "()Ly/c;", "m", "Ljava/util/Map;", "a", "()Ljava/util/Map;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class SessionStartRequestDto implements JsonSerializable2 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String syntheticId;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final String appType;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final String version;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final EventUserAgent2 userAgent;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final EventInfoProperties2 props;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Map<String, String> tests;

    /* JADX INFO: renamed from: y.h$a */
    /* JADX INFO: compiled from: SessionStartRequestDto.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "testsView", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {
        public a() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m26134a(SerializedJsonView testsView) {
            Intrinsics.m19859f(testsView, "testsView");
            for (Map.Entry<String, String> entry : SessionStartRequestDto.this.m26133a().entrySet()) {
                testsView.mo10236b(entry.getKey(), entry.getValue());
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m26134a(serializedJsonView);
            return Unit.f18551a;
        }
    }

    public SessionStartRequestDto(String syntheticId, String appType, String version, EventUserAgent2 userAgent, EventInfoProperties2 eventInfoProperties2, Map<String, String> tests) {
        Intrinsics.m19859f(syntheticId, "syntheticId");
        Intrinsics.m19859f(appType, "appType");
        Intrinsics.m19859f(version, "version");
        Intrinsics.m19859f(userAgent, "userAgent");
        Intrinsics.m19859f(tests, "tests");
        this.syntheticId = syntheticId;
        this.appType = appType;
        this.version = version;
        this.userAgent = userAgent;
        this.props = eventInfoProperties2;
        this.tests = tests;
    }

    /* JADX INFO: renamed from: a */
    public final Map<String, String> m26133a() {
        return this.tests;
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        view.mo10236b("synthetic_id", this.syntheticId);
        view.mo10236b("app_type", this.appType);
        view.mo10236b("version", this.version);
        view.mo10248n("user_agent", this.userAgent);
        EventInfoProperties2 eventInfoProperties2 = this.props;
        if (eventInfoProperties2 != null) {
            view.mo10248n("props", eventInfoProperties2);
        }
        if (!this.tests.isEmpty()) {
            view.mo10235a("tests", new a());
        }
    }
}
