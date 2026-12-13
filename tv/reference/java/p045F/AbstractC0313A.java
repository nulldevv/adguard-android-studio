package p045F;

import p238a3.JsonSerializable2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: F.A */
/* JADX INFO: compiled from: FirewallStrategies.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u0082\u0001\u0002\n\u000b¨\u0006\f"}, m19802d2 = {"LF/A;", "La3/b;", "", "reason", "<init>", "(Ljava/lang/String;)V", "e", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "LF/v;", "LF/w;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class AbstractC0313A implements JsonSerializable2 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String reason;

    public /* synthetic */ AbstractC0313A(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public String getReason() {
        return this.reason;
    }

    public AbstractC0313A(String str) {
        this.reason = str;
    }
}
