package p441t1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000A.Extension;
import p238a3.JsonSerializer2;
import p283d3.ListDeserializer;
import p283d3.ListSerializer;
import p376m6.Unit;
import p386n6._Collections;
import p391o1.ExtensionInfo;
import p391o1.StorageKey2;
import p393o3.InterfaceC6790a;
import p393o3.InterfaceC6792c;
import p423r3.PreferencesAdapter;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: t1.o, reason: use source file name */
/* JADX INFO: compiled from: ExtensionsSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0006\u0018\u0000 \u00192\u00020\u0001:\u0001\u000fB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0017\u001a\u00020\u000e2\u0018\u0010\u0016\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0004\u0012\u00020\u000e0\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u0015*\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u0004\u0018\u00010\n*\u00020\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010 R\u0014\u0010$\u001a\u00020!8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020!8\u0002X\u0082D¢\u0006\u0006\n\u0004\b%\u0010#R.\u0010/\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010'8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R:\u00104\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u0001002\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u0001008V@RX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u00101\u001a\u0004\b%\u00102\"\u0004\b)\u00103R\u001c\u00105\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u0001008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u00102¨\u00066"}, m19802d2 = {"Lt1/o;", "Lt1/n;", "Lr3/b;", "prefsAdapter", "La3/c;", "jsonSerializer", "Lo3/a;", "fsAdapter", "<init>", "(Lr3/b;La3/c;Lo3/a;)V", "LA/a;", "extension", "", "idx", "Lm6/E;", "a", "(LA/a;I)V", "c", "(LA/a;)V", "Lkotlin/Function1;", "", "Lo1/g;", "extensionInfosApplier", IntegerTokenConverter.CONVERTER_KEY, "(Lkotlin/jvm/functions/Function1;)V", "h", "(LA/a;)Lo1/g;", "g", "(Lo1/g;)LA/a;", "Lr3/b;", "b", "La3/c;", "Lo3/a;", "", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "sourceExt", "e", "metaExt", "", "value", "f", "Ljava/lang/Boolean;", "A", "()Ljava/lang/Boolean;", "setExtensionsEnabled", "(Ljava/lang/Boolean;)V", "extensionsEnabled", "", "Ljava/util/List;", "()Ljava/util/List;", "(Ljava/util/List;)V", "extensionInfos", "list", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ExtensionsSettingsStorageImpl implements ExtensionsSettingsStorage {

    /* JADX INFO: renamed from: i */
    public static final Logger2 f20643i = LoggerFactory.f1319a.m1582b(Reflection.m19809b(ExtensionsSettingsStorage.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final InterfaceC6790a fsAdapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String sourceExt;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String metaExt;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Boolean extensionsEnabled;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public List<ExtensionInfo> extensionInfos;

    /* JADX INFO: renamed from: t1.o$b */
    /* JADX INFO: compiled from: ExtensionsSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "Lo1/g;", "Lm6/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<List<ExtensionInfo>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f20651e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ExtensionInfo f20652i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i9, ExtensionInfo extensionInfo) {
            super(1);
            this.f20651e = i9;
            this.f20652i = extensionInfo;
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<ExtensionInfo> list) {
            invoke2(list);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<ExtensionInfo> updateExtensionInfos) {
            Intrinsics.m19859f(updateExtensionInfos, "$this$updateExtensionInfos");
            int i9 = this.f20651e;
            if (i9 == -1) {
                updateExtensionInfos.add(this.f20652i);
            } else {
                updateExtensionInfos.add(i9, this.f20652i);
            }
        }
    }

    /* JADX INFO: renamed from: t1.o$c */
    /* JADX INFO: compiled from: ExtensionsSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "it", "", "Lo1/g;", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<String, List<? extends ExtensionInfo>> {
        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<ExtensionInfo> invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (List) ExtensionsSettingsStorageImpl.this.jsonSerializer.mo8706a(it, new ListDeserializer(ExtensionInfo.INSTANCE));
        }
    }

    /* JADX INFO: renamed from: t1.o$d */
    /* JADX INFO: compiled from: ExtensionsSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "Lo1/g;", "items", "", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<List<? extends ExtensionInfo>, String> {
        public d() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<ExtensionInfo> items) {
            Intrinsics.m19859f(items, "items");
            return ExtensionsSettingsStorageImpl.this.jsonSerializer.mo8708c(new ListSerializer(items));
        }
    }

    /* JADX INFO: renamed from: t1.o$e */
    /* JADX INFO: compiled from: ExtensionsSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "Lo1/g;", "Lm6/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<List<ExtensionInfo>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Extension f20655e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ExtensionInfo f20656i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Extension extension, ExtensionInfo extensionInfo) {
            super(1);
            this.f20655e = extension;
            this.f20656i = extensionInfo;
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<ExtensionInfo> list) {
            invoke2(list);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<ExtensionInfo> updateExtensionInfos) {
            Object next;
            Intrinsics.m19859f(updateExtensionInfos, "$this$updateExtensionInfos");
            Extension extension = this.f20655e;
            Iterator<T> it = updateExtensionInfos.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.m19854a(((ExtensionInfo) next).getName(), extension.getMeta().getName()));
            ExtensionInfo extensionInfo = (ExtensionInfo) next;
            if (extensionInfo != null) {
                ExtensionInfo extensionInfo2 = this.f20656i;
                extensionInfo.m22466j(extensionInfo2.getUrl());
                extensionInfo.m22465i(extensionInfo2.getSourcePath());
                extensionInfo.m22464h(extensionInfo2.getMetaPath());
                extensionInfo.m22463g(extensionInfo2.getLastUpdateTime());
            }
        }
    }

    public ExtensionsSettingsStorageImpl(PreferencesAdapter prefsAdapter, JsonSerializer2 jsonSerializer, InterfaceC6790a fsAdapter) {
        Intrinsics.m19859f(prefsAdapter, "prefsAdapter");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        Intrinsics.m19859f(fsAdapter, "fsAdapter");
        this.prefsAdapter = prefsAdapter;
        this.jsonSerializer = jsonSerializer;
        this.fsAdapter = fsAdapter;
        this.sourceExt = ".source";
        this.metaExt = ".meta";
    }

    @Override // p441t1.ExtensionsSettingsStorage
    /* JADX INFO: renamed from: A */
    public Boolean mo24543A() {
        return this.prefsAdapter.mo18780a(StorageKey2.ExtensionsEnabled, this.extensionsEnabled);
    }

    @Override // p441t1.ExtensionsSettingsStorage
    /* JADX INFO: renamed from: a */
    public void mo24544a(Extension extension, int idx) {
        Intrinsics.m19859f(extension, "extension");
        InterfaceC6790a interfaceC6790a = this.fsAdapter;
        interfaceC6790a.mo18827l(interfaceC6790a.mo18832q().mo22546b("files").mo22546b("userscripts").mo22546b(extension.getMeta().getName() + this.sourceExt), extension.getSource());
        InterfaceC6790a interfaceC6790a2 = this.fsAdapter;
        interfaceC6790a2.mo18827l(interfaceC6790a2.mo18832q().mo22546b("files").mo22546b("userscripts").mo22546b(extension.getMeta().getName() + this.metaExt), extension.getMetaInJson());
        ExtensionInfo extensionInfoM24552h = m24552h(extension);
        if (extensionInfoM24552h != null) {
            m24553i(new b(idx, extensionInfoM24552h));
        }
    }

    @Override // p441t1.ExtensionsSettingsStorage
    /* JADX INFO: renamed from: b */
    public List<Extension> mo24545b() {
        List<ExtensionInfo> listM24549e = m24549e();
        if (listM24549e == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM24549e.iterator();
        while (it.hasNext()) {
            Extension extensionM24551g = m24551g((ExtensionInfo) it.next());
            if (extensionM24551g != null) {
                arrayList.add(extensionM24551g);
            }
        }
        return arrayList;
    }

    @Override // p441t1.ExtensionsSettingsStorage
    /* JADX INFO: renamed from: c */
    public void mo24546c(Extension extension) {
        Intrinsics.m19859f(extension, "extension");
        InterfaceC6790a interfaceC6790a = this.fsAdapter;
        interfaceC6790a.mo18827l(interfaceC6790a.mo18832q().mo22546b("files").mo22546b("userscripts").mo22546b(extension.getMeta().getName() + this.sourceExt), extension.getSource());
        InterfaceC6790a interfaceC6790a2 = this.fsAdapter;
        interfaceC6790a2.mo18827l(interfaceC6790a2.mo18832q().mo22546b("files").mo22546b("userscripts").mo22546b(extension.getMeta().getName() + this.metaExt), extension.getMetaInJson());
        ExtensionInfo extensionInfoM24552h = m24552h(extension);
        if (extensionInfoM24552h != null) {
            m24553i(new e(extension, extensionInfoM24552h));
        }
    }

    /* JADX INFO: renamed from: e */
    public List<ExtensionInfo> m24549e() {
        return (List) this.prefsAdapter.mo18794o(StorageKey2.ExtensionInfos, this.extensionInfos, new c());
    }

    /* JADX INFO: renamed from: f */
    public final void m24550f(List<ExtensionInfo> list) {
        this.prefsAdapter.mo18798s(StorageKey2.ExtensionInfos, list, new d());
    }

    /* JADX INFO: renamed from: g */
    public final Extension m24551g(ExtensionInfo extensionInfo) {
        InterfaceC6792c interfaceC6792cMo22546b = this.fsAdapter.mo18832q().mo22546b("files").mo22546b(extensionInfo.getMetaPath());
        String strMo18824g = this.fsAdapter.mo18824g(this.fsAdapter.mo18832q().mo22546b("files").mo22546b(extensionInfo.getSourcePath()));
        if (strMo18824g == null) {
            f20643i.warn("Can't convert to extension, source hasn't been provided");
            return null;
        }
        String strMo18824g2 = this.fsAdapter.mo18824g(interfaceC6792cMo22546b);
        if (strMo18824g2 == null) {
            f20643i.warn("Can't convert to extension, meta hasn't been provided");
            return null;
        }
        Extension extensionM8b = Extension.INSTANCE.m8b(this.jsonSerializer, extensionInfo.getUrl(), extensionInfo.getEnabled(), strMo18824g, strMo18824g2, extensionInfo.getLastUpdateTime());
        if (extensionM8b == null) {
            f20643i.warn("Failed to convert ExtensionInfo to Extension");
        }
        return extensionM8b;
    }

    /* JADX INFO: renamed from: h */
    public final ExtensionInfo m24552h(Extension extension) {
        try {
            String name = extension.getMeta().getName();
            Intrinsics.m19856c(name);
            return new ExtensionInfo(name, extension.getUrl(), "/userscripts/" + extension.getMeta().getName() + this.sourceExt, "/userscripts/" + extension.getMeta().getName() + this.metaExt, extension.getEnabled(), extension.getLastTimeDownloaded());
        } catch (Throwable th) {
            f20643i.warn("Failed to convert Extension to ExtensionInfo", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m24553i(Function1<? super List<ExtensionInfo>, Unit> extensionInfosApplier) {
        List<ExtensionInfo> arrayList;
        List<ExtensionInfo> listM24549e = m24549e();
        if (listM24549e == null || (arrayList = _Collections.m21906b1(listM24549e)) == null) {
            arrayList = new ArrayList<>();
        }
        extensionInfosApplier.invoke(arrayList);
        m24550f(arrayList);
    }
}
