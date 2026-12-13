package p042E1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p020C.Extension;
import p234X3.JsonSerializer2;
import p265a4.ListDeserializer;
import p265a4.ListSerializer;
import p323e7.Unit;
import p334f7._Collections;
import p397l4.InterfaceC9494c;
import p397l4.InterfaceC9496e;
import p430o4.PreferencesAdapter;
import p546z1.ExtensionInfo;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: E1.o, reason: use source file name */
/* JADX INFO: compiled from: ExtensionsSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\u0018B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001e\u001a\u00020\u000e2\u0018\u0010\u001d\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b\u0012\u0004\u0012\u00020\u000e0\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u0004\u0018\u00010\u001c*\u00020\nH\u0002¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u0004\u0018\u00010\n*\u00020\u001cH\u0002¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010'R\u0014\u0010+\u001a\u00020(8\u0002X\u0082D¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020(8\u0002X\u0082D¢\u0006\u0006\n\u0004\b,\u0010*R.\u00104\u001a\u0004\u0018\u00010\u00142\b\u0010.\u001a\u0004\u0018\u00010\u00148V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b,\u00103R:\u0010:\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u0001052\u000e\u0010.\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u0001058V@RX\u0096\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b)\u00108\"\u0004\b6\u00109R\u001c\u0010;\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u0001058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u00108¨\u0006<"}, m34209d2 = {"LE1/o;", "LE1/n;", "Lo4/b;", "prefsAdapter", "LX3/c;", "jsonSerializer", "Ll4/c;", "fsAdapter", "<init>", "(Lo4/b;LX3/c;Ll4/c;)V", "LC/a;", "extension", "", "idx", "Le7/E;", "c", "(LC/a;I)V", "g0", "(LC/a;)V", "o1", "", "enabled", "M0", "(LC/a;Z)V", "a", "()V", "Lkotlin/Function1;", "", "Lz1/g;", "extensionInfosApplier", "j", "(Lkotlin/jvm/functions/Function1;)V", IntegerTokenConverter.CONVERTER_KEY, "(LC/a;)Lz1/g;", "h", "(Lz1/g;)LC/a;", "Lo4/b;", "b", "LX3/c;", "Ll4/c;", "", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "sourceExt", "e", "metaExt", "value", "f", "Ljava/lang/Boolean;", "V0", "()Ljava/lang/Boolean;", "(Ljava/lang/Boolean;)V", "extensionsEnabled", "", "g", "Ljava/util/List;", "()Ljava/util/List;", "(Ljava/util/List;)V", "extensionInfos", "list", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ExtensionsSettingsStorageImpl implements ExtensionsSettingsStorage {

    /* JADX INFO: renamed from: i */
    public static final Logger2 f1681i = LoggerFactory.f756a.m1215b(Reflection.m34216b(ExtensionsSettingsStorage.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final InterfaceC9494c fsAdapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String sourceExt;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String metaExt;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Boolean extensionsEnabled;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public List<ExtensionInfo> extensionInfos;

    /* JADX INFO: renamed from: E1.o$b */
    /* JADX INFO: compiled from: ExtensionsSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "Lz1/g;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<List<ExtensionInfo>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f1689e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ExtensionInfo f1690i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i10, ExtensionInfo extensionInfo) {
            super(1);
            this.f1689e = i10;
            this.f1690i = extensionInfo;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<ExtensionInfo> list) {
            invoke2(list);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<ExtensionInfo> updateExtensionInfos) {
            Intrinsics3.m34267g(updateExtensionInfos, "$this$updateExtensionInfos");
            int i10 = this.f1689e;
            if (i10 == -1) {
                updateExtensionInfos.add(this.f1690i);
            } else {
                updateExtensionInfos.add(i10, this.f1690i);
            }
        }
    }

    /* JADX INFO: renamed from: E1.o$c */
    /* JADX INFO: compiled from: ExtensionsSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "it", "", "Lz1/g;", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<String, List<? extends ExtensionInfo>> {
        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<ExtensionInfo> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (List) ExtensionsSettingsStorageImpl.this.jsonSerializer.mo13517b(it, new ListDeserializer(ExtensionInfo.INSTANCE));
        }
    }

    /* JADX INFO: renamed from: E1.o$d */
    /* JADX INFO: compiled from: ExtensionsSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "Lz1/g;", "items", "", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<List<? extends ExtensionInfo>, String> {
        public d() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<ExtensionInfo> items) {
            Intrinsics3.m34267g(items, "items");
            return ExtensionsSettingsStorageImpl.this.jsonSerializer.mo13518c(new ListSerializer(items));
        }
    }

    /* JADX INFO: renamed from: E1.o$e */
    /* JADX INFO: compiled from: ExtensionsSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "Lz1/g;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<List<ExtensionInfo>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Extension f1693e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Extension extension) {
            super(1);
            this.f1693e = extension;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<ExtensionInfo> list) {
            invoke2(list);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<ExtensionInfo> updateExtensionInfos) {
            Object next;
            Intrinsics3.m34267g(updateExtensionInfos, "$this$updateExtensionInfos");
            Extension extension = this.f1693e;
            Iterator<T> it = updateExtensionInfos.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics3.m34262b(((ExtensionInfo) next).getName(), extension.getMeta().getName()));
            ExtensionInfo extensionInfo = (ExtensionInfo) next;
            if (extensionInfo == null) {
                return;
            }
            updateExtensionInfos.remove(extensionInfo);
        }
    }

    /* JADX INFO: renamed from: E1.o$f */
    /* JADX INFO: compiled from: ExtensionsSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "Lz1/g;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<List<ExtensionInfo>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ boolean f1694e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Extension f1695i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(boolean z9, Extension extension) {
            super(1);
            this.f1694e = z9;
            this.f1695i = extension;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<ExtensionInfo> list) {
            invoke2(list);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<ExtensionInfo> updateExtensionInfos) {
            Object next;
            Intrinsics3.m34267g(updateExtensionInfos, "$this$updateExtensionInfos");
            Extension extension = this.f1695i;
            Iterator<T> it = updateExtensionInfos.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics3.m34262b(((ExtensionInfo) next).getName(), extension.getMeta().getName()));
            ExtensionInfo extensionInfo = (ExtensionInfo) next;
            if (extensionInfo == null) {
                return;
            }
            extensionInfo.m40636g(this.f1694e);
        }
    }

    /* JADX INFO: renamed from: E1.o$g */
    /* JADX INFO: compiled from: ExtensionsSettingsStorageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "Lz1/g;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<List<ExtensionInfo>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Extension f1696e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ExtensionInfo f1697i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Extension extension, ExtensionInfo extensionInfo) {
            super(1);
            this.f1696e = extension;
            this.f1697i = extensionInfo;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<ExtensionInfo> list) {
            invoke2(list);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<ExtensionInfo> updateExtensionInfos) {
            Object next;
            Intrinsics3.m34267g(updateExtensionInfos, "$this$updateExtensionInfos");
            Extension extension = this.f1696e;
            Iterator<T> it = updateExtensionInfos.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics3.m34262b(((ExtensionInfo) next).getName(), extension.getMeta().getName()));
            ExtensionInfo extensionInfo = (ExtensionInfo) next;
            if (extensionInfo != null) {
                ExtensionInfo extensionInfo2 = this.f1697i;
                extensionInfo.m40640k(extensionInfo2.getUrl());
                extensionInfo.m40639j(extensionInfo2.getSourcePath());
                extensionInfo.m40638i(extensionInfo2.getMetaPath());
                extensionInfo.m40637h(extensionInfo2.getLastUpdateTime());
            }
        }
    }

    public ExtensionsSettingsStorageImpl(PreferencesAdapter prefsAdapter, JsonSerializer2 jsonSerializer, InterfaceC9494c fsAdapter) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        Intrinsics3.m34267g(fsAdapter, "fsAdapter");
        this.prefsAdapter = prefsAdapter;
        this.jsonSerializer = jsonSerializer;
        this.fsAdapter = fsAdapter;
        this.sourceExt = ".source";
        this.metaExt = ".meta";
    }

    @Override // p042E1.ExtensionsSettingsStorage
    /* JADX INFO: renamed from: M0 */
    public void mo2656M0(Extension extension, boolean enabled) {
        Intrinsics3.m34267g(extension, "extension");
        m2670j(new f(enabled, extension));
    }

    @Override // p042E1.ExtensionsSettingsStorage
    /* JADX INFO: renamed from: V0 */
    public Boolean mo2657V0() {
        return this.prefsAdapter.mo9397s(StorageKey2.ExtensionsEnabled, this.extensionsEnabled);
    }

    @Override // p042E1.ExtensionsSettingsStorage
    /* JADX INFO: renamed from: a */
    public void mo2658a() {
        InterfaceC9494c interfaceC9494c = this.fsAdapter;
        interfaceC9494c.mo9416m(interfaceC9494c.getVirtualRootDir().mo34367b("files").mo34367b("userscripts"));
        m2667g(null);
    }

    @Override // p042E1.ExtensionsSettingsStorage
    /* JADX INFO: renamed from: b */
    public List<Extension> mo2659b() {
        List<ExtensionInfo> listMo2661d = mo2661d();
        if (listMo2661d == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listMo2661d.iterator();
        while (it.hasNext()) {
            Extension extensionM2668h = m2668h((ExtensionInfo) it.next());
            if (extensionM2668h != null) {
                arrayList.add(extensionM2668h);
            }
        }
        return arrayList;
    }

    @Override // p042E1.ExtensionsSettingsStorage
    /* JADX INFO: renamed from: c */
    public void mo2660c(Extension extension, int idx) {
        Intrinsics3.m34267g(extension, "extension");
        InterfaceC9494c interfaceC9494c = this.fsAdapter;
        interfaceC9494c.mo9413j(interfaceC9494c.getVirtualRootDir().mo34367b("files").mo34367b("userscripts").mo34367b(extension.getMeta().getName() + this.sourceExt), extension.getSource());
        InterfaceC9494c interfaceC9494c2 = this.fsAdapter;
        interfaceC9494c2.mo9413j(interfaceC9494c2.getVirtualRootDir().mo34367b("files").mo34367b("userscripts").mo34367b(extension.getMeta().getName() + this.metaExt), extension.getMetaInJson());
        ExtensionInfo extensionInfoM2669i = m2669i(extension);
        if (extensionInfoM2669i != null) {
            m2670j(new b(idx, extensionInfoM2669i));
        }
    }

    @Override // p042E1.ExtensionsSettingsStorage
    /* JADX INFO: renamed from: d */
    public List<ExtensionInfo> mo2661d() {
        return (List) this.prefsAdapter.mo9381c(StorageKey2.ExtensionInfos, this.extensionInfos, new c());
    }

    @Override // p042E1.ExtensionsSettingsStorage
    /* JADX INFO: renamed from: e */
    public void mo2662e(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.ExtensionsEnabled, bool);
    }

    /* JADX INFO: renamed from: g */
    public final void m2667g(List<ExtensionInfo> list) {
        this.prefsAdapter.mo9387i(StorageKey2.ExtensionInfos, list, new d());
    }

    @Override // p042E1.ExtensionsSettingsStorage
    /* JADX INFO: renamed from: g0 */
    public void mo2663g0(Extension extension) {
        Intrinsics3.m34267g(extension, "extension");
        InterfaceC9494c interfaceC9494c = this.fsAdapter;
        interfaceC9494c.mo9416m(interfaceC9494c.getVirtualRootDir().mo34367b("files").mo34367b("userscripts").mo34367b(extension.getMeta().getName() + this.sourceExt));
        InterfaceC9494c interfaceC9494c2 = this.fsAdapter;
        interfaceC9494c2.mo9416m(interfaceC9494c2.getVirtualRootDir().mo34367b("files").mo34367b("userscripts").mo34367b(extension.getMeta().getName() + this.metaExt));
        m2670j(new e(extension));
    }

    /* JADX INFO: renamed from: h */
    public final Extension m2668h(ExtensionInfo extensionInfo) {
        InterfaceC9496e interfaceC9496eMo34367b = this.fsAdapter.getVirtualRootDir().mo34367b("files").mo34367b(extensionInfo.getMetaPath());
        String strMo9419p = this.fsAdapter.mo9419p(this.fsAdapter.getVirtualRootDir().mo34367b("files").mo34367b(extensionInfo.getSourcePath()));
        if (strMo9419p == null) {
            f1681i.warn("Can't convert to extension, source hasn't been provided");
            return null;
        }
        String strMo9419p2 = this.fsAdapter.mo9419p(interfaceC9496eMo34367b);
        if (strMo9419p2 == null) {
            f1681i.warn("Can't convert to extension, meta hasn't been provided");
            return null;
        }
        Extension extensionM996b = Extension.INSTANCE.m996b(this.jsonSerializer, extensionInfo.getUrl(), extensionInfo.getEnabled(), strMo9419p, strMo9419p2, extensionInfo.getLastUpdateTime());
        if (extensionM996b == null) {
            f1681i.warn("Failed to convert ExtensionInfo to Extension");
        }
        return extensionM996b;
    }

    /* JADX INFO: renamed from: i */
    public final ExtensionInfo m2669i(Extension extension) {
        try {
            String name = extension.getMeta().getName();
            Intrinsics3.m34264d(name);
            return new ExtensionInfo(name, extension.getUrl(), "/userscripts/" + extension.getMeta().getName() + this.sourceExt, "/userscripts/" + extension.getMeta().getName() + this.metaExt, extension.getEnabled(), extension.getLastTimeDownloaded());
        } catch (Throwable th) {
            f1681i.warn("Failed to convert Extension to ExtensionInfo", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m2670j(Function1<? super List<ExtensionInfo>, Unit> extensionInfosApplier) {
        List<ExtensionInfo> arrayList;
        List<ExtensionInfo> listMo2661d = mo2661d();
        if (listMo2661d == null || (arrayList = _Collections.m28198b1(listMo2661d)) == null) {
            arrayList = new ArrayList<>();
        }
        extensionInfosApplier.invoke(arrayList);
        m2667g(arrayList);
    }

    @Override // p042E1.ExtensionsSettingsStorage
    /* JADX INFO: renamed from: o1 */
    public void mo2664o1(Extension extension) {
        Intrinsics3.m34267g(extension, "extension");
        InterfaceC9494c interfaceC9494c = this.fsAdapter;
        interfaceC9494c.mo9413j(interfaceC9494c.getVirtualRootDir().mo34367b("files").mo34367b("userscripts").mo34367b(extension.getMeta().getName() + this.sourceExt), extension.getSource());
        InterfaceC9494c interfaceC9494c2 = this.fsAdapter;
        interfaceC9494c2.mo9413j(interfaceC9494c2.getVirtualRootDir().mo34367b("files").mo34367b("userscripts").mo34367b(extension.getMeta().getName() + this.metaExt), extension.getMetaInJson());
        ExtensionInfo extensionInfoM2669i = m2669i(extension);
        if (extensionInfoM2669i != null) {
            m2670j(new g(extension, extensionInfoM2669i));
        }
    }
}
