package p130N;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: N.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: Manifest_V2.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u001b\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010 \u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001c\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\u001fR$\u0010'\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010(\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u0015\u0010\u0007\"\u0004\b!\u0010\u001f¨\u0006)"}, m34209d2 = {"LN/a;", "LX3/b;", "LX3/a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "Lc4/a;", "b", "(Lc4/a;)LN/a;", "isoDate", "Ljava/util/Date;", "g", "(Ljava/lang/String;)Ljava/util/Date;", "", "e", "Ljava/lang/Integer;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Integer;", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/Integer;)V", "id", "Ljava/lang/String;", "f", "k", "(Ljava/lang/String;)V", "version", "j", "Ljava/util/Date;", "c", "()Ljava/util/Date;", "h", "(Ljava/util/Date;)V", "dateExported", "platform", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Manifest_V2 implements JsonSerializable2, JsonDeserializable<Manifest_V2> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public Integer id;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public String version;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public Date dateExported;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public String platform;

    @Override // p234X3.JsonDeserializable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Manifest_V2 mo0a(DeserializedJsonView view) {
        Date dateM8261g;
        Intrinsics3.m34267g(view, "view");
        Integer numMo13964b = view.mo13964b("id");
        if (numMo13964b != null) {
            this.id = Integer.valueOf(numMo13964b.intValue());
        }
        String strMo13978p = view.mo13978p("version");
        if (strMo13978p != null) {
            this.version = strMo13978p;
        }
        String strMo13978p2 = view.mo13978p("dateExported");
        if (strMo13978p2 != null && (dateM8261g = m8261g(strMo13978p2)) != null) {
            this.dateExported = dateM8261g;
        }
        String strMo13978p3 = view.mo13978p("platform");
        if (strMo13978p3 != null) {
            this.platform = strMo13978p3;
        }
        return this;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Date getDateExported() {
        return this.dateExported;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: g */
    public final Date m8261g(String isoDate) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).parse(isoDate);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m8262h(Date date) {
        this.dateExported = date;
    }

    /* JADX INFO: renamed from: i */
    public final void m8263i(Integer num) {
        this.id = num;
    }

    /* JADX INFO: renamed from: j */
    public final void m8264j(String str) {
        this.platform = str;
    }

    /* JADX INFO: renamed from: k */
    public final void m8265k(String str) {
        this.version = str;
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        Integer num = this.id;
        if (num != null) {
            view.mo14002j("id", Integer.valueOf(num.intValue()));
        }
        String str = this.version;
        if (str != null) {
            view.mo13997e("version", str);
        }
        Date date = this.dateExported;
        if (date != null) {
            view.mo13997e("dateExported", new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format(date));
        }
        String str2 = this.platform;
        if (str2 != null) {
            view.mo13997e("platform", str2);
        }
    }

    public String toString() {
        return "Manifest_V2(id=" + this.id + ", version=" + this.version + ", dateExported=" + this.dateExported + ", platform=" + this.platform + ")";
    }
}
