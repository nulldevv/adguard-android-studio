package p099L;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: L.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: Manifest_V2.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0018\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u001a\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0015\u0010\u0019R$\u0010 \u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\u001fR$\u0010'\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010+\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001c\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\u001f¨\u0006,"}, m19802d2 = {"LL/a;", "La3/b;", "La3/a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "Lf3/a;", "b", "(Lf3/a;)LL/a;", "isoDate", "Ljava/util/Date;", "c", "(Ljava/lang/String;)Ljava/util/Date;", "", "e", "Ljava/lang/Integer;", "getId", "()Ljava/lang/Integer;", "(Ljava/lang/Integer;)V", "id", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "getVersion", "g", "(Ljava/lang/String;)V", "version", "j", "Ljava/util/Date;", "getDateExported", "()Ljava/util/Date;", DateTokenConverter.CONVERTER_KEY, "(Ljava/util/Date;)V", "dateExported", "k", "getPlatform", "f", "platform", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Manifest_V2 implements JsonSerializable2, JsonDeserializable<Manifest_V2> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public Integer id;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public String version;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public Date dateExported;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public String platform;

    @Override // p238a3.JsonDeserializable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Manifest_V2 mo7a(DeserializedJsonView view) {
        Date dateM3470c;
        Intrinsics.m19859f(view, "view");
        Integer numMo10208b = view.mo10208b("id");
        if (numMo10208b != null) {
            this.id = Integer.valueOf(numMo10208b.intValue());
        }
        String strMo10221o = view.mo10221o("version");
        if (strMo10221o != null) {
            this.version = strMo10221o;
        }
        String strMo10221o2 = view.mo10221o("dateExported");
        if (strMo10221o2 != null && (dateM3470c = m3470c(strMo10221o2)) != null) {
            this.dateExported = dateM3470c;
        }
        String strMo10221o3 = view.mo10221o("platform");
        if (strMo10221o3 != null) {
            this.platform = strMo10221o3;
        }
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final Date m3470c(String isoDate) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).parse(isoDate);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m3471d(Date date) {
        this.dateExported = date;
    }

    /* JADX INFO: renamed from: e */
    public final void m3472e(Integer num) {
        this.id = num;
    }

    /* JADX INFO: renamed from: f */
    public final void m3473f(String str) {
        this.platform = str;
    }

    /* JADX INFO: renamed from: g */
    public final void m3474g(String str) {
        this.version = str;
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        Integer num = this.id;
        if (num != null) {
            view.mo10241g("id", Integer.valueOf(num.intValue()));
        }
        String str = this.version;
        if (str != null) {
            view.mo10236b("version", str);
        }
        Date date = this.dateExported;
        if (date != null) {
            view.mo10236b("dateExported", new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format(date));
        }
        String str2 = this.platform;
        if (str2 != null) {
            view.mo10236b("platform", str2);
        }
    }

    public String toString() {
        return "Manifest_V2(id=" + this.id + ", version=" + this.version + ", dateExported=" + this.dateExported + ", platform=" + this.platform + ")";
    }
}
