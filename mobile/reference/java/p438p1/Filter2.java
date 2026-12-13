package p438p1;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.model.filter.FilterGroup;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import p139N8.StringsJVM;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p334f7.Collections4;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: p1.a, reason: use source file name */
/* JADX INFO: compiled from: Filter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b.\b\u0016\u0018\u0000 P2\u00020\u0001:\u00013Be\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0017\u001a\u00020\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u00162\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010%R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b&\u0010 \"\u0004\b(\u0010)R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010'\u001a\u0004\b+\u0010 \"\u0004\b,\u0010)R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u0010\u001a\"\u0004\b0\u00101R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010.\u001a\u0004\b3\u0010\u001a\"\u0004\b4\u00101R\"\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010.\u001a\u0004\b6\u0010\u001a\"\u0004\b7\u00101R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R$\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010.\u001a\u0004\b2\u0010\u001a\"\u0004\b=\u00101R\"\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010.\u001a\u0004\b>\u0010\u001a\"\u0004\b?\u00101R(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\b5\u0010B\"\u0004\bC\u0010DR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0011\u0010L\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b*\u0010KR\u0011\u0010M\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b-\u0010KR\u0017\u0010O\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8F¢\u0006\u0006\u001a\u0004\bN\u0010B¨\u0006Q"}, m34209d2 = {"Lp1/a;", "LX3/b;", "", "id", "displayOrder", "", Action.NAME_ATTRIBUTE, "description", "version", "Lcom/adguard/android/model/filter/FilterGroup;", "group", "subscriptionUrl", "homepage", "", "Lp1/c;", "tags", "Ljava/util/Date;", "lastTimeDownloaded", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/model/filter/FilterGroup;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Date;)V", "", "languages", "", "n", "(Ljava/util/Collection;)Z", "toString", "()Ljava/lang/String;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "e", "I", "setId", "(I)V", IntegerTokenConverter.CONVERTER_KEY, "b", "setDisplayOrder", "j", "Ljava/lang/String;", "h", "setName", "(Ljava/lang/String;)V", "k", "a", "setDescription", "l", "m", "setVersion", "Lcom/adguard/android/model/filter/FilterGroup;", "c", "()Lcom/adguard/android/model/filter/FilterGroup;", "o", "(Lcom/adguard/android/model/filter/FilterGroup;)V", "setSubscriptionUrl", DateTokenConverter.CONVERTER_KEY, "setHomepage", "p", "Ljava/util/List;", "()Ljava/util/List;", "setTags", "(Ljava/util/List;)V", "q", "Ljava/util/Date;", "g", "()Ljava/util/Date;", "setLastTimeDownloaded", "(Ljava/util/Date;)V", "()Z", "obsolete", "recommended", "f", "languageTags", "r", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: p1.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Filter.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lp1/a$a;", "LX3/a;", "Lp1/a;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)Lp1/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<Filter2> {

        /* JADX INFO: renamed from: p1.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Filter.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arr", "Lp1/c;", "a", "(Lc4/a;)Lp1/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11672a extends Lambda implements Function1<DeserializedJsonView, FilterTag> {

            /* JADX INFO: renamed from: e */
            public static final C11672a f39098e = new C11672a();

            public C11672a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FilterTag invoke(DeserializedJsonView arr) {
                Intrinsics3.m34267g(arr, "arr");
                return (FilterTag) arr.mo13977o(FilterTag.INSTANCE);
            }
        }

        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Filter2 mo0a(DeserializedJsonView view) {
            FilterGroup filterGroup;
            List listM28624m;
            Intrinsics3.m34267g(view, "view");
            Integer numMo13964b = view.mo13964b("id");
            int i10 = 0;
            int iIntValue = numMo13964b != null ? numMo13964b.intValue() : 0;
            Integer numMo13964b2 = view.mo13964b("displayOrder");
            int iIntValue2 = numMo13964b2 != null ? numMo13964b2.intValue() : 0;
            String strMo13978p = view.mo13978p(Action.NAME_ATTRIBUTE);
            String str = strMo13978p == null ? "" : strMo13978p;
            String strMo13978p2 = view.mo13978p("description");
            String strMo13978p3 = view.mo13978p("version");
            String str2 = strMo13978p3 == null ? "" : strMo13978p3;
            String strMo13978p4 = view.mo13978p("group");
            if (strMo13978p4 == null) {
                filterGroup = null;
                break;
            }
            FilterGroup[] filterGroupArrValues = FilterGroup.values();
            int length = filterGroupArrValues.length;
            while (true) {
                if (i10 >= length) {
                    filterGroup = null;
                    break;
                }
                filterGroup = filterGroupArrValues[i10];
                if (Intrinsics3.m34262b(filterGroup.name(), strMo13978p4)) {
                    break;
                }
                i10++;
            }
            String strMo13978p5 = view.mo13978p("subscriptionUrl");
            String strMo13978p6 = view.mo13978p("homepage");
            String str3 = strMo13978p6 == null ? "" : strMo13978p6;
            Long lMo13963a = view.mo13963a("lastTimeDownloaded");
            Date date = lMo13963a != null ? new Date(lMo13963a.longValue()) : null;
            List listMo13975m = view.mo13975m("tags", C11672a.f39098e);
            if (listMo13975m == null || (listM28624m = _Collections.m28211i0(listMo13975m)) == null) {
                listM28624m = Collections4.m28624m();
            }
            return new Filter2(iIntValue, iIntValue2, str, strMo13978p2, str2, filterGroup, strMo13978p5, str3, listM28624m, date);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public Filter2(int i10, int i11, String name, String str, String version, FilterGroup filterGroup, String str2, String homepage, List<FilterTag> tags, Date date) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(version, "version");
        Intrinsics3.m34267g(homepage, "homepage");
        Intrinsics3.m34267g(tags, "tags");
        this.id = i10;
        this.displayOrder = i11;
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
        return this.id == filter2.id && this.displayOrder == filter2.displayOrder && Intrinsics3.m34262b(this.name, filter2.name) && Intrinsics3.m34262b(this.description, filter2.description) && Intrinsics3.m34262b(this.version, filter2.version) && this.group == filter2.group && Intrinsics3.m34262b(this.subscriptionUrl, filter2.subscriptionUrl) && Intrinsics3.m34262b(this.homepage, filter2.homepage) && Intrinsics3.m34262b(this.tags, filter2.tags) && Intrinsics3.m34262b(this.lastTimeDownloaded, filter2.lastTimeDownloaded);
    }

    /* JADX INFO: renamed from: f */
    public final List<FilterTag> m37202f() {
        List<FilterTag> list = this.tags;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((FilterTag) obj).m37220c()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Date getLastTimeDownloaded() {
        return this.lastTimeDownloaded;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getName() {
        return this.name;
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
    public final boolean m37205i() {
        List<FilterTag> list = this.tags;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((FilterTag) it.next()).m37221d()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m37206j() {
        List<FilterTag> list = this.tags;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((FilterTag) it.next()).m37223f()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getSubscriptionUrl() {
        return this.subscriptionUrl;
    }

    /* JADX INFO: renamed from: l */
    public final List<FilterTag> m37208l() {
        return this.tags;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m37210n(Collection<String> languages) {
        Intrinsics3.m34267g(languages, "languages");
        List<FilterTag> listM37202f = m37202f();
        if (listM37202f.isEmpty()) {
            return true;
        }
        if (!listM37202f.isEmpty()) {
            Iterator<T> it = listM37202f.iterator();
            while (it.hasNext()) {
                String strM37219b = ((FilterTag) it.next()).m37219b();
                if ((!StringsJVM.m8997y(strM37219b)) && languages.contains(strM37219b)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    public final void m37211o(FilterGroup filterGroup) {
        this.group = filterGroup;
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo14002j("id", Integer.valueOf(this.id));
        view.mo14002j("displayOrder", Integer.valueOf(this.displayOrder));
        view.mo13997e(Action.NAME_ATTRIBUTE, this.name);
        view.mo13997e("description", this.description);
        view.mo13997e("version", this.version);
        view.mo13997e("subscriptionUrl", this.subscriptionUrl);
        view.mo13997e("homepage", this.homepage);
        view.mo14008p("tags", this.tags);
        FilterGroup filterGroup = this.group;
        if (filterGroup != null) {
            view.mo13997e("group", filterGroup.name());
        }
        Date date = this.lastTimeDownloaded;
        if (date != null) {
            view.mo13998f("lastTimeDownloaded", Long.valueOf(date.getTime()));
        }
    }

    public String toString() {
        return "[id=" + this.id + " name='" + this.name + "' version='" + this.version + "' group=" + this.group + " subscriptionUrl='" + this.subscriptionUrl + "']";
    }
}
