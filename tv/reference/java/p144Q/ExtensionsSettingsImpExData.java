package p144Q;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000A.Extension;
import p000A.ExtensionMeta;
import p081J.DataKey;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p376m6.Tuples;
import p376m6.Tuples3;
import p386n6.Iterables2;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: Q.c, reason: use source file name and from toString */
/* JADX INFO: compiled from: ExtensionsSettingsImpExData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0086\b\u0018\u0000 $2\u00020\u0001:\u0001\u0010B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u001a\u0010\b\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ:\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR+\u0010\b\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006%"}, m19802d2 = {"LQ/c;", "La3/b;", "", "extensionsEnabled", "", "Lm6/n;", "LQ/a;", "LA/a;", "extensions", "<init>", "(Ljava/lang/Boolean;Ljava/util/List;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "a", "(Ljava/lang/Boolean;Ljava/util/List;)LQ/c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/Boolean;", "c", "()Ljava/lang/Boolean;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/util/List;", "b", "()Ljava/util/List;", "j", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class ExtensionsSettingsImpExData implements JsonSerializable2 {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final Boolean extensionsEnabled;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final List<Tuples<ExtensionImpExEntry, Extension>> extensions;

    /* JADX INFO: renamed from: Q.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ExtensionsSettingsImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"LQ/c$a;", "La3/a;", "LQ/c;", "<init>", "()V", "c", "()LQ/c;", "Lf3/a;", "view", "b", "(Lf3/a;)LQ/c;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<ExtensionsSettingsImpExData> {

        /* JADX INFO: renamed from: Q.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ExtensionsSettingsImpExData.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "it", "LQ/a;", "a", "(Lf3/a;)LQ/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7711a extends Lambda implements Function1<DeserializedJsonView, ExtensionImpExEntry> {

            /* JADX INFO: renamed from: e */
            public static final C7711a f4594e = new C7711a();

            public C7711a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ExtensionImpExEntry invoke(DeserializedJsonView it) {
                Intrinsics.m19859f(it, "it");
                return (ExtensionImpExEntry) it.mo10218l(ExtensionImpExEntry.INSTANCE);
            }
        }

        public Companion() {
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ExtensionsSettingsImpExData mo7a(DeserializedJsonView view) {
            List<ExtensionImpExEntry> listM21920j0;
            Long lastTimeDownloaded;
            Boolean enabled;
            Intrinsics.m19859f(view, "view");
            Boolean boolMo10213g = view.mo10213g(DataKey.ExtensionsEnabled.getIdentifier());
            List listMo10219m = view.mo10219m(DataKey.Extensions.getIdentifier(), C7711a.f4594e);
            ArrayList arrayList = null;
            if (listMo10219m != null && (listM21920j0 = _Collections.m21920j0(listMo10219m)) != null) {
                ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(listM21920j0, 10));
                for (ExtensionImpExEntry extensionImpExEntry : listM21920j0) {
                    ExtensionMetaImpExEntry meta = extensionImpExEntry.getMeta();
                    arrayList2.add(Tuples3.m21624a(extensionImpExEntry, new Extension(meta != null ? meta.getUrl() : null, (meta == null || (enabled = meta.getEnabled()) == null) ? false : enabled.booleanValue(), "", "", new ExtensionMeta(meta != null ? meta.getName() : null, null, null, null, null, null, meta != null ? meta.getUrl() : null, null, null, null, null), (meta == null || (lastTimeDownloaded = meta.getLastTimeDownloaded()) == null) ? 0L : lastTimeDownloaded.longValue())));
                }
                arrayList = arrayList2;
            }
            return new ExtensionsSettingsImpExData(boolMo10213g, arrayList);
        }

        /* JADX INFO: renamed from: c */
        public final ExtensionsSettingsImpExData m5314c() {
            return new ExtensionsSettingsImpExData(null, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public ExtensionsSettingsImpExData(Boolean bool, List<Tuples<ExtensionImpExEntry, Extension>> list) {
        this.extensionsEnabled = bool;
        this.extensions = list;
    }

    /* JADX INFO: renamed from: a */
    public final ExtensionsSettingsImpExData m5310a(Boolean extensionsEnabled, List<Tuples<ExtensionImpExEntry, Extension>> extensions) {
        return new ExtensionsSettingsImpExData(extensionsEnabled, extensions);
    }

    /* JADX INFO: renamed from: b */
    public final List<Tuples<ExtensionImpExEntry, Extension>> m5311b() {
        return this.extensions;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Boolean getExtensionsEnabled() {
        return this.extensionsEnabled;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtensionsSettingsImpExData)) {
            return false;
        }
        ExtensionsSettingsImpExData extensionsSettingsImpExData = (ExtensionsSettingsImpExData) other;
        return Intrinsics.m19854a(this.extensionsEnabled, extensionsSettingsImpExData.extensionsEnabled) && Intrinsics.m19854a(this.extensions, extensionsSettingsImpExData.extensions);
    }

    public int hashCode() {
        Boolean bool = this.extensionsEnabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        List<Tuples<ExtensionImpExEntry, Extension>> list = this.extensions;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        view.mo10246l(DataKey.ExtensionsEnabled.getIdentifier(), this.extensionsEnabled);
        List<Tuples<ExtensionImpExEntry, Extension>> list = this.extensions;
        if (list != null) {
            String identifier = DataKey.Extensions.getIdentifier();
            ArrayList arrayList = new ArrayList(Iterables2.m22336x(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add((ExtensionImpExEntry) ((Tuples) it.next()).m21610c());
            }
            view.mo10247m(identifier, arrayList);
        }
    }

    public String toString() {
        return "ExtensionsSettingsImpExData(extensionsEnabled=" + this.extensionsEnabled + ", extensions=" + this.extensions + ")";
    }
}
