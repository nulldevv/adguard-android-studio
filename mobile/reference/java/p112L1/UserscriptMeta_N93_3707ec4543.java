package p112L1;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: L1.O, reason: use source file name and from toString */
/* JADX INFO: compiled from: UserscriptMeta_N93_3707ec4543.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0086\b\u0018\u0000 &2\u00020\u0001:\u0001\u001eB/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\u0011R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006'"}, m34209d2 = {"LL1/O;", "LX3/b;", "", Action.NAME_ATTRIBUTE, "", "enabled", "url", "", "lastTimeDownloaded", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "c", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/Boolean;", "a", "()Ljava/lang/Boolean;", "j", DateTokenConverter.CONVERTER_KEY, "k", "Ljava/lang/Long;", "b", "()Ljava/lang/Long;", "l", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class UserscriptMeta_N93_3707ec4543 implements JsonSerializable2 {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String name;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final Boolean enabled;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final String url;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final Long lastTimeDownloaded;

    /* JADX INFO: renamed from: L1.O$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: UserscriptMeta_N93_3707ec4543.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LL1/O$a;", "LX3/a;", "LL1/O;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LL1/O;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<UserscriptMeta_N93_3707ec4543> {
        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public UserscriptMeta_N93_3707ec4543 mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            return new UserscriptMeta_N93_3707ec4543(view.mo13978p(Action.NAME_ATTRIBUTE), view.mo13969g("enabled"), view.mo13978p("url"), view.mo13963a("lastTimeDownloaded"));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public UserscriptMeta_N93_3707ec4543(String str, Boolean bool, String str2, Long l10) {
        this.name = str;
        this.enabled = bool;
        this.url = str2;
        this.lastTimeDownloaded = l10;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Long getLastTimeDownloaded() {
        return this.lastTimeDownloaded;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserscriptMeta_N93_3707ec4543)) {
            return false;
        }
        UserscriptMeta_N93_3707ec4543 userscriptMeta_N93_3707ec4543 = (UserscriptMeta_N93_3707ec4543) other;
        return Intrinsics3.m34262b(this.name, userscriptMeta_N93_3707ec4543.name) && Intrinsics3.m34262b(this.enabled, userscriptMeta_N93_3707ec4543.enabled) && Intrinsics3.m34262b(this.url, userscriptMeta_N93_3707ec4543.url) && Intrinsics3.m34262b(this.lastTimeDownloaded, userscriptMeta_N93_3707ec4543.lastTimeDownloaded);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.enabled;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.url;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l10 = this.lastTimeDownloaded;
        return iHashCode3 + (l10 != null ? l10.hashCode() : 0);
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo13997e(Action.NAME_ATTRIBUTE, this.name);
        view.mo14007o("enabled", this.enabled);
        view.mo13997e("url", this.url);
        view.mo13998f("lastTimeDownloaded", this.lastTimeDownloaded);
    }

    public String toString() {
        return "UserscriptMeta_N93_3707ec4543(name=" + this.name + ", enabled=" + this.enabled + ", url=" + this.url + ", lastTimeDownloaded=" + this.lastTimeDownloaded + ")";
    }
}
