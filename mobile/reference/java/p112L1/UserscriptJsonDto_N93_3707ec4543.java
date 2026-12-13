package p112L1;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: L1.N, reason: use source file name and from toString */
/* JADX INFO: compiled from: UserscriptJsonDto_N93_3707ec4543.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u0000 !2\u00020\u0001:\u0001\u001aB%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u000f¨\u0006\""}, m34209d2 = {"LL1/N;", "LX3/b;", "LL1/O;", "meta", "", "pathToJsonMeta", "pathToSource", "<init>", "(LL1/O;Ljava/lang/String;Ljava/lang/String;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "LL1/O;", "a", "()LL1/O;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "b", "j", "c", "k", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class UserscriptJsonDto_N93_3707ec4543 implements JsonSerializable2 {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final UserscriptMeta_N93_3707ec4543 meta;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final String pathToJsonMeta;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final String pathToSource;

    /* JADX INFO: renamed from: L1.N$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: UserscriptJsonDto_N93_3707ec4543.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LL1/N$a;", "LX3/a;", "LL1/N;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LL1/N;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<UserscriptJsonDto_N93_3707ec4543> {
        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public UserscriptJsonDto_N93_3707ec4543 mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            return new UserscriptJsonDto_N93_3707ec4543((UserscriptMeta_N93_3707ec4543) view.mo13979q("meta", UserscriptMeta_N93_3707ec4543.INSTANCE), view.mo13978p("pathToJsonMeta"), view.mo13978p("pathToSource"));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public UserscriptJsonDto_N93_3707ec4543(UserscriptMeta_N93_3707ec4543 userscriptMeta_N93_3707ec4543, String str, String str2) {
        this.meta = userscriptMeta_N93_3707ec4543;
        this.pathToJsonMeta = str;
        this.pathToSource = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final UserscriptMeta_N93_3707ec4543 getMeta() {
        return this.meta;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getPathToJsonMeta() {
        return this.pathToJsonMeta;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getPathToSource() {
        return this.pathToSource;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserscriptJsonDto_N93_3707ec4543)) {
            return false;
        }
        UserscriptJsonDto_N93_3707ec4543 userscriptJsonDto_N93_3707ec4543 = (UserscriptJsonDto_N93_3707ec4543) other;
        return Intrinsics3.m34262b(this.meta, userscriptJsonDto_N93_3707ec4543.meta) && Intrinsics3.m34262b(this.pathToJsonMeta, userscriptJsonDto_N93_3707ec4543.pathToJsonMeta) && Intrinsics3.m34262b(this.pathToSource, userscriptJsonDto_N93_3707ec4543.pathToSource);
    }

    public int hashCode() {
        UserscriptMeta_N93_3707ec4543 userscriptMeta_N93_3707ec4543 = this.meta;
        int iHashCode = (userscriptMeta_N93_3707ec4543 == null ? 0 : userscriptMeta_N93_3707ec4543.hashCode()) * 31;
        String str = this.pathToJsonMeta;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.pathToSource;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        UserscriptMeta_N93_3707ec4543 userscriptMeta_N93_3707ec4543 = this.meta;
        if (userscriptMeta_N93_3707ec4543 != null) {
            view.mo13995c("meta", userscriptMeta_N93_3707ec4543);
        }
        view.mo13997e("pathToJsonMeta", this.pathToJsonMeta);
        view.mo13997e("pathToSource", this.pathToSource);
    }

    public String toString() {
        return "UserscriptJsonDto_N93_3707ec4543(meta=" + this.meta + ", pathToJsonMeta=" + this.pathToJsonMeta + ", pathToSource=" + this.pathToSource + ")";
    }
}
