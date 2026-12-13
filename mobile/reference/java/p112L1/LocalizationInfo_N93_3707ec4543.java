package p112L1;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: L1.u, reason: use source file name and from toString */
/* JADX INFO: compiled from: LocalizationInfo_N93_3707ec4543.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001cB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u001a¨\u0006\u001f"}, m34209d2 = {"LL1/u;", "LX3/b;", "", Action.NAME_ATTRIBUTE, "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "b", "setName", "(Ljava/lang/String;)V", IntegerTokenConverter.CONVERTER_KEY, "a", "setDescription", "j", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class LocalizationInfo_N93_3707ec4543 implements JsonSerializable2 {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public String name;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public String description;

    /* JADX INFO: renamed from: L1.u$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LocalizationInfo_N93_3707ec4543.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LL1/u$a;", "LX3/a;", "LL1/u;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LL1/u;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<LocalizationInfo_N93_3707ec4543> {
        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public LocalizationInfo_N93_3707ec4543 mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            String strMo13978p = view.mo13978p(Action.NAME_ATTRIBUTE);
            if (strMo13978p == null) {
                strMo13978p = "";
            }
            String strMo13978p2 = view.mo13978p("description");
            return new LocalizationInfo_N93_3707ec4543(strMo13978p, strMo13978p2 != null ? strMo13978p2 : "");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public LocalizationInfo_N93_3707ec4543(String name, String description) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(description, "description");
        this.name = name;
        this.description = description;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocalizationInfo_N93_3707ec4543)) {
            return false;
        }
        LocalizationInfo_N93_3707ec4543 localizationInfo_N93_3707ec4543 = (LocalizationInfo_N93_3707ec4543) other;
        return Intrinsics3.m34262b(this.name, localizationInfo_N93_3707ec4543.name) && Intrinsics3.m34262b(this.description, localizationInfo_N93_3707ec4543.description);
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + this.description.hashCode();
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo13997e(Action.NAME_ATTRIBUTE, this.name);
        view.mo13997e("description", this.description);
    }

    public String toString() {
        return "LocalizationInfo_N93_3707ec4543(name=" + this.name + ", description=" + this.description + ")";
    }
}
