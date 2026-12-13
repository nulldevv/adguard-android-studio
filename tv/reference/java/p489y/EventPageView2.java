package p489y;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y.d, reason: use source file name */
/* JADX INFO: compiled from: EventPageView.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0014"}, m19802d2 = {"Ly/d;", "La3/b;", "", Action.NAME_ATTRIBUTE, "refName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "e", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "getRefName", "j", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class EventPageView2 implements JsonSerializable2 {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String name;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final String refName;

    /* JADX INFO: renamed from: y.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EventPageView.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"Ly/d$a;", "La3/a;", "Ly/d;", "<init>", "()V", "Lf3/a;", "view", "b", "(Lf3/a;)Ly/d;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<EventPageView2> {
        public Companion() {
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public EventPageView2 mo7a(DeserializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            String strMo10221o = view.mo10221o(Action.NAME_ATTRIBUTE);
            if (strMo10221o == null) {
                strMo10221o = "";
            }
            return new EventPageView2(strMo10221o, view.mo10221o("ref_name"));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public EventPageView2(String name, String str) {
        Intrinsics.m19859f(name, "name");
        this.name = name;
        this.refName = str;
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        view.mo10236b(Action.NAME_ATTRIBUTE, this.name);
        String str = this.refName;
        if (str != null) {
            view.mo10236b("ref_name", str);
        }
    }
}
