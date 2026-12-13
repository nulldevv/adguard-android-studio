package p570o2;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p334f7.MutableCollections;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: o2.I0, reason: use source file name */
/* JADX INFO: compiled from: SettingsCatalogRegistry.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \n2\u00020\u0001:\u0001\u0011B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00022\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ=\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Lo2/I0;", "", "", "Lo2/G0;", "catalogs", "<init>", "(Ljava/util/List;)V", "Lo2/l;", "store", "Lo2/k;", "b", "(Lo2/l;)Ljava/util/List;", "T", "elements", "Lkotlin/Function1;", "Lo2/A0;", "keyOf", "a", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "Ljava/util/List;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SettingsCatalogRegistry {

    /* JADX INFO: renamed from: c */
    public static final AsyncLoggerDecorator f37759c = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(SettingsCatalogRegistry.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final List<SettingsCatalog> catalogs;

    /* JADX INFO: renamed from: o2.I0$b */
    /* JADX INFO: compiled from: SettingsCatalogRegistry.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo2/k;", "it", "Lo2/A0;", "a", "(Lo2/k;)Lo2/A0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<CatalogRow, SettingKey> {

        /* JADX INFO: renamed from: e */
        public static final b f37761e = new b();

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingKey invoke(CatalogRow it) {
            Intrinsics3.m34267g(it, "it");
            return it.getDescriptor().getKey();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SettingsCatalogRegistry(List<? extends SettingsCatalog> catalogs) {
        Intrinsics3.m34267g(catalogs, "catalogs");
        this.catalogs = catalogs;
    }

    /* JADX INFO: renamed from: a */
    public final <T> List<T> m35564a(List<? extends T> elements, Function1<? super T, ? extends SettingKey> keyOf) {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (T t10 : elements) {
            SettingKey settingKeyInvoke = keyOf.invoke(t10);
            if (hashSet.add(settingKeyInvoke)) {
                arrayList.add(t10);
            } else {
                f37759c.warn("Duplicate setting key " + settingKeyInvoke + "; keeping the first descriptor", null);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public final List<CatalogRow> m35565b(CatalogStore store) {
        Intrinsics3.m34267g(store, "store");
        List<SettingsCatalog> list = this.catalogs;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            MutableCollections.m28640C(arrayList, ((SettingsCatalog) it.next()).mo35528b(store));
        }
        return m35564a(arrayList, b.f37761e);
    }
}
