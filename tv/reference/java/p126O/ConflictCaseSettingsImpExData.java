package p126O;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import java.util.Set;
import p081J.DataKey;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p376m6.Unit;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: O.b, reason: use source file name and from toString */
/* JADX INFO: compiled from: ConflictCaseSettingsImpExData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\fB\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\"\u0010\f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m19802d2 = {"LO/b;", "La3/b;", "", "", "shownNotificationUniqueIds", "<init>", "(Ljava/util/Set;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "a", "(Ljava/util/Set;)LO/b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/util/Set;", "b", "()Ljava/util/Set;", IntegerTokenConverter.CONVERTER_KEY, "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class ConflictCaseSettingsImpExData implements JsonSerializable2 {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final Set<String> shownNotificationUniqueIds;

    /* JADX INFO: renamed from: O.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ConflictCaseSettingsImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"LO/b$a;", "La3/a;", "LO/b;", "<init>", "()V", "c", "()LO/b;", "Lf3/a;", "view", "b", "(Lf3/a;)LO/b;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<ConflictCaseSettingsImpExData> {

        /* JADX INFO: renamed from: O.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ConflictCaseSettingsImpExData.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7703a extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final C7703a f3891e = new C7703a();

            public C7703a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView arrayView) {
                Intrinsics.m19859f(arrayView, "arrayView");
                return arrayView.mo10211e();
            }
        }

        public Companion() {
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ConflictCaseSettingsImpExData mo7a(DeserializedJsonView view) {
            List listM21920j0;
            Intrinsics.m19859f(view, "view");
            List listMo10219m = view.mo10219m(DataKey.ShownNotificationUniqueIds.getIdentifier(), C7703a.f3891e);
            return new ConflictCaseSettingsImpExData((listMo10219m == null || (listM21920j0 = _Collections.m21920j0(listMo10219m)) == null) ? null : _Collections.m21910d1(listM21920j0));
        }

        /* JADX INFO: renamed from: c */
        public final ConflictCaseSettingsImpExData m4697c() {
            return new ConflictCaseSettingsImpExData(null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: O.b$b */
    /* JADX INFO: compiled from: ConflictCaseSettingsImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/b;", "arrayView", "", "id", "Lm6/E;", "a", "(Lf3/b;Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f3892e = new b();

        public b() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m4699a(SerializedJsonView arrayView, String id) {
            Intrinsics.m19859f(arrayView, "arrayView");
            Intrinsics.m19859f(id, "id");
            arrayView.mo10238d(id);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, String str) {
            m4699a(serializedJsonView, str);
            return Unit.f18551a;
        }
    }

    public ConflictCaseSettingsImpExData(Set<String> set) {
        this.shownNotificationUniqueIds = set;
    }

    /* JADX INFO: renamed from: a */
    public final ConflictCaseSettingsImpExData m4694a(Set<String> shownNotificationUniqueIds) {
        return new ConflictCaseSettingsImpExData(shownNotificationUniqueIds);
    }

    /* JADX INFO: renamed from: b */
    public final Set<String> m4695b() {
        return this.shownNotificationUniqueIds;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ConflictCaseSettingsImpExData) && Intrinsics.m19854a(this.shownNotificationUniqueIds, ((ConflictCaseSettingsImpExData) other).shownNotificationUniqueIds);
    }

    public int hashCode() {
        Set<String> set = this.shownNotificationUniqueIds;
        if (set == null) {
            return 0;
        }
        return set.hashCode();
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        Set<String> set = this.shownNotificationUniqueIds;
        if (set != null) {
            view.mo10239e(DataKey.ShownNotificationUniqueIds.getIdentifier(), _Collections.m21902Z0(set), b.f3892e);
        }
    }

    public String toString() {
        return "ConflictCaseSettingsImpExData(shownNotificationUniqueIds=" + this.shownNotificationUniqueIds + ")";
    }
}
