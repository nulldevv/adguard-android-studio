package p180S;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import java.util.Set;
import p110L.DataKey;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p323e7.Unit;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: S.c, reason: use source file name and from toString */
/* JADX INFO: compiled from: ConflictCaseSettingsImpExData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\fB\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\"\u0010\f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m34209d2 = {"LS/c;", "LX3/b;", "", "", "shownNotificationUniqueIds", "<init>", "(Ljava/util/Set;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "a", "(Ljava/util/Set;)LS/c;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/util/Set;", "b", "()Ljava/util/Set;", IntegerTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class ConflictCaseSettingsImpExData implements JsonSerializable2 {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final Set<String> shownNotificationUniqueIds;

    /* JADX INFO: renamed from: S.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ConflictCaseSettingsImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"LS/c$a;", "LX3/a;", "LS/c;", "<init>", "()V", "c", "()LS/c;", "Lc4/a;", "view", "b", "(Lc4/a;)LS/c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<ConflictCaseSettingsImpExData> {

        /* JADX INFO: renamed from: S.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ConflictCaseSettingsImpExData.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C10971a extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final C10971a f8965e = new C10971a();

            public C10971a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView arrayView) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                return arrayView.mo13967e();
            }
        }

        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ConflictCaseSettingsImpExData mo0a(DeserializedJsonView view) {
            List listM28211i0;
            Intrinsics3.m34267g(view, "view");
            List listMo13975m = view.mo13975m(DataKey.ShownNotificationUniqueIds.getIdentifier(), C10971a.f8965e);
            return new ConflictCaseSettingsImpExData((listMo13975m == null || (listM28211i0 = _Collections.m28211i0(listMo13975m)) == null) ? null : _Collections.m28202d1(listM28211i0));
        }

        /* JADX INFO: renamed from: c */
        public final ConflictCaseSettingsImpExData m10548c() {
            return new ConflictCaseSettingsImpExData(null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: S.c$b */
    /* JADX INFO: compiled from: ConflictCaseSettingsImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "", "id", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f8966e = new b();

        public b() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m10550a(SerializedJsonView arrayView, String id) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(id, "id");
            arrayView.mo13999g(id);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m10550a(serializedJsonView, str);
            return Unit.f31232a;
        }
    }

    public ConflictCaseSettingsImpExData(Set<String> set) {
        this.shownNotificationUniqueIds = set;
    }

    /* JADX INFO: renamed from: a */
    public final ConflictCaseSettingsImpExData m10545a(Set<String> shownNotificationUniqueIds) {
        return new ConflictCaseSettingsImpExData(shownNotificationUniqueIds);
    }

    /* JADX INFO: renamed from: b */
    public final Set<String> m10546b() {
        return this.shownNotificationUniqueIds;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ConflictCaseSettingsImpExData) && Intrinsics3.m34262b(this.shownNotificationUniqueIds, ((ConflictCaseSettingsImpExData) other).shownNotificationUniqueIds);
    }

    public int hashCode() {
        Set<String> set = this.shownNotificationUniqueIds;
        if (set == null) {
            return 0;
        }
        return set.hashCode();
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        Set<String> set = this.shownNotificationUniqueIds;
        if (set != null) {
            view.mo14000h(DataKey.ShownNotificationUniqueIds.getIdentifier(), _Collections.m28194Z0(set), b.f8966e);
        }
    }

    public String toString() {
        return "ConflictCaseSettingsImpExData(shownNotificationUniqueIds=" + this.shownNotificationUniqueIds + ")";
    }
}
