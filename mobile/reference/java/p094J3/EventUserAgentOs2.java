package p094J3;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: J3.q, reason: use source file name */
/* JADX INFO: compiled from: EventUserAgentOs.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u00152\u00020\u0001:\u0001\u000fB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010¨\u0006\u0016"}, m34209d2 = {"LJ3/q;", "LX3/b;", "", Action.NAME_ATTRIBUTE, "platform", "version", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "e", "Ljava/lang/String;", "a", "()Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "b", "j", "c", "k", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class EventUserAgentOs2 implements JsonSerializable2 {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String name;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final String platform;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final String version;

    /* JADX INFO: renamed from: J3.q$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EventUserAgentOs.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LJ3/q$a;", "LX3/a;", "LJ3/q;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LJ3/q;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<EventUserAgentOs2> {
        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public EventUserAgentOs2 mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            String strMo13978p = view.mo13978p(Action.NAME_ATTRIBUTE);
            if (strMo13978p == null) {
                strMo13978p = "";
            }
            String strMo13978p2 = view.mo13978p("platform");
            String strMo13978p3 = view.mo13978p("version");
            return new EventUserAgentOs2(strMo13978p, strMo13978p2, strMo13978p3 != null ? strMo13978p3 : "");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public EventUserAgentOs2(String name, String str, String version) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(version, "version");
        this.name = name;
        this.platform = str;
        this.version = version;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo13997e(Action.NAME_ATTRIBUTE, this.name);
        String str = this.platform;
        if (str != null) {
            view.mo13997e("platform", str);
        }
        view.mo13997e("version", this.version);
    }
}
