package p321h1;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.model.filter.FilterGroup;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p386n6.Collections5;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: h1.a, reason: use source file name */
/* JADX INFO: compiled from: Filter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b/\b\u0016\u0018\u0000 M2\u00020\u0001:\u0001/Be\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010!R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010\u001c\"\u0004\b$\u0010%R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010#\u001a\u0004\b'\u0010\u001c\"\u0004\b(\u0010%R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u0015\"\u0004\b,\u0010-R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010*\u001a\u0004\b/\u0010\u0015\"\u0004\b0\u0010-R\"\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010*\u001a\u0004\b1\u0010\u0015\"\u0004\b2\u0010-R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R$\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010*\u001a\u0004\b)\u0010\u0015\"\u0004\b:\u0010-R\"\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010*\u001a\u0004\b<\u0010\u0015\"\u0004\b=\u0010-R(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b.\u0010@\"\u0004\bA\u0010BR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u0011\u0010K\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\bI\u0010JR\u0011\u0010L\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b&\u0010J¨\u0006N"}, m19802d2 = {"Lh1/a;", "La3/b;", "", "id", "displayOrder", "", Action.NAME_ATTRIBUTE, "description", "version", "Lcom/adguard/android/model/filter/FilterGroup;", "group", "subscriptionUrl", "homepage", "", "Lh1/c;", "tags", "Ljava/util/Date;", "lastTimeDownloaded", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/model/filter/FilterGroup;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Date;)V", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "e", "I", "setId", "(I)V", IntegerTokenConverter.CONVERTER_KEY, "b", "setDisplayOrder", "j", "Ljava/lang/String;", "g", "setName", "(Ljava/lang/String;)V", "k", "a", "setDescription", "l", "setVersion", "m", "Lcom/adguard/android/model/filter/FilterGroup;", "c", "()Lcom/adguard/android/model/filter/FilterGroup;", "setGroup", "(Lcom/adguard/android/model/filter/FilterGroup;)V", "n", "setSubscriptionUrl", "o", DateTokenConverter.CONVERTER_KEY, "setHomepage", "p", "Ljava/util/List;", "()Ljava/util/List;", "setTags", "(Ljava/util/List;)V", "q", "Ljava/util/Date;", "f", "()Ljava/util/Date;", "setLastTimeDownloaded", "(Ljava/util/Date;)V", "h", "()Z", "obsolete", "recommended", "r", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public class Filter2 implements JsonSerializable2 {

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int id;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int displayOrder;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public String name;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public String description;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public String version;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public FilterGroup group;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public String subscriptionUrl;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public String homepage;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public List<FilterTag> tags;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public Date lastTimeDownloaded;

    /* JADX INFO: renamed from: h1.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Filter.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"Lh1/a$a;", "La3/a;", "Lh1/a;", "<init>", "()V", "Lf3/a;", "view", "b", "(Lf3/a;)Lh1/a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<Filter2> {

        /* JADX INFO: renamed from: h1.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Filter.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arr", "Lh1/c;", "a", "(Lf3/a;)Lh1/c;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7804a extends Lambda implements Function1<DeserializedJsonView, FilterTag> {

            /* JADX INFO: renamed from: e */
            public static final C7804a f13719e = new C7804a();

            public C7804a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FilterTag invoke(DeserializedJsonView arr) {
                Intrinsics.m19859f(arr, "arr");
                return (FilterTag) arr.mo10218l(FilterTag.INSTANCE);
            }
        }

        public Companion() {
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Filter2 mo7a(DeserializedJsonView view) {
            FilterGroup filterGroup;
            List listM22325m;
            Intrinsics.m19859f(view, "view");
            Integer numMo10208b = view.mo10208b("id");
            int i9 = 0;
            int iIntValue = numMo10208b != null ? numMo10208b.intValue() : 0;
            Integer numMo10208b2 = view.mo10208b("displayOrder");
            int iIntValue2 = numMo10208b2 != null ? numMo10208b2.intValue() : 0;
            String strMo10221o = view.mo10221o(Action.NAME_ATTRIBUTE);
            String str = strMo10221o == null ? "" : strMo10221o;
            String strMo10221o2 = view.mo10221o("description");
            String strMo10221o3 = view.mo10221o("version");
            String str2 = strMo10221o3 == null ? "" : strMo10221o3;
            String strMo10221o4 = view.mo10221o("group");
            if (strMo10221o4 == null) {
                filterGroup = null;
                break;
            }
            FilterGroup[] filterGroupArrValues = FilterGroup.values();
            int length = filterGroupArrValues.length;
            while (true) {
                if (i9 >= length) {
                    filterGroup = null;
                    break;
                }
                filterGroup = filterGroupArrValues[i9];
                if (Intrinsics.m19854a(filterGroup.name(), strMo10221o4)) {
                    break;
                }
                i9++;
            }
            String strMo10221o5 = view.mo10221o("subscriptionUrl");
            String strMo10221o6 = view.mo10221o("homepage");
            String str3 = strMo10221o6 == null ? "" : strMo10221o6;
            Long lMo10207a = view.mo10207a("lastTimeDownloaded");
            Date date = lMo10207a != null ? new Date(lMo10207a.longValue()) : null;
            List listMo10219m = view.mo10219m("tags", C7804a.f13719e);
            if (listMo10219m == null || (listM22325m = _Collections.m21920j0(listMo10219m)) == null) {
                listM22325m = Collections5.m22325m();
            }
            return new Filter2(iIntValue, iIntValue2, str, strMo10221o2, str2, filterGroup, strMo10221o5, str3, listM22325m, date);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public Filter2(int i9, int i10, String name, String str, String version, FilterGroup filterGroup, String str2, String homepage, List<FilterTag> tags, Date date) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(version, "version");
        Intrinsics.m19859f(homepage, "homepage");
        Intrinsics.m19859f(tags, "tags");
        this.id = i9;
        this.displayOrder = i10;
        this.name = name;
        this.description = str;
        this.version = version;
        this.group = filterGroup;
        this.subscriptionUrl = str2;
        this.homepage = homepage;
        this.tags = tags;
        this.lastTimeDownloaded = date;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getDisplayOrder() {
        return this.displayOrder;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final FilterGroup getGroup() {
        return this.group;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getHomepage() {
        return this.homepage;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getId() {
        return this.id;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Filter2)) {
            return false;
        }
        Filter2 filter2 = (Filter2) other;
        return this.id == filter2.id && this.displayOrder == filter2.displayOrder && Intrinsics.m19854a(this.name, filter2.name) && Intrinsics.m19854a(this.description, filter2.description) && Intrinsics.m19854a(this.version, filter2.version) && this.group == filter2.group && Intrinsics.m19854a(this.subscriptionUrl, filter2.subscriptionUrl) && Intrinsics.m19854a(this.homepage, filter2.homepage) && Intrinsics.m19854a(this.tags, filter2.tags) && Intrinsics.m19854a(this.lastTimeDownloaded, filter2.lastTimeDownloaded);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Date getLastTimeDownloaded() {
        return this.lastTimeDownloaded;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m15338h() {
        List<FilterTag> list = this.tags;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((FilterTag) it.next()).m15349a()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = ((((this.id * 31) + this.displayOrder) * 31) + this.name.hashCode()) * 31;
        String str = this.description;
        int iHashCode2 = (((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.version.hashCode()) * 31;
        FilterGroup filterGroup = this.group;
        int iHashCode3 = (iHashCode2 + (filterGroup != null ? filterGroup.hashCode() : 0)) * 31;
        String str2 = this.subscriptionUrl;
        int iHashCode4 = (((((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.homepage.hashCode()) * 31) + this.tags.hashCode()) * 31;
        Date date = this.lastTimeDownloaded;
        return iHashCode4 + (date != null ? date.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m15339i() {
        List<FilterTag> list = this.tags;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((FilterTag) it.next()).m15350b()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getSubscriptionUrl() {
        return this.subscriptionUrl;
    }

    /* JADX INFO: renamed from: k */
    public final List<FilterTag> m15341k() {
        return this.tags;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        view.mo10241g("id", Integer.valueOf(this.id));
        view.mo10241g("displayOrder", Integer.valueOf(this.displayOrder));
        view.mo10236b(Action.NAME_ATTRIBUTE, this.name);
        view.mo10236b("description", this.description);
        view.mo10236b("version", this.version);
        view.mo10236b("subscriptionUrl", this.subscriptionUrl);
        view.mo10236b("homepage", this.homepage);
        view.mo10247m("tags", this.tags);
        FilterGroup filterGroup = this.group;
        if (filterGroup != null) {
            view.mo10236b("group", filterGroup.name());
        }
        Date date = this.lastTimeDownloaded;
        if (date != null) {
            view.mo10237c("lastTimeDownloaded", Long.valueOf(date.getTime()));
        }
    }

    public String toString() {
        return "[id=" + this.id + " name='" + this.name + "' version='" + this.version + "' group=" + this.group + " subscriptionUrl='" + this.subscriptionUrl + "']";
    }
}
