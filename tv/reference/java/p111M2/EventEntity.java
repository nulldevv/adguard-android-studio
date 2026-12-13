package p111M2;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p238a3.JsonSerializable2;
import p303f3.SerializedJsonView;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: M2.b, reason: use source file name */
/* JADX INFO: compiled from: EventEntity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, m19802d2 = {"LM2/b;", "La3/b;", "", Action.NAME_ATTRIBUTE, "refererPageName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "e", "Ljava/lang/String;", "a", "()Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "b", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class EventEntity implements JsonSerializable2 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String name;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final String refererPageName;

    public EventEntity(String name, String str) {
        Intrinsics.m19859f(name, "name");
        this.name = name;
        this.refererPageName = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getRefererPageName() {
        return this.refererPageName;
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        view.mo10236b(Action.NAME_ATTRIBUTE, this.name);
        String str = this.refererPageName;
        if (str != null) {
            view.mo10236b("ref_name", str);
        }
    }
}
