package p570o2;

import android.os.Bundle;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p020C.Extension;
import p020C.ExtensionsManager;
import p056F5.Localization;
import p101K0.PlusManager;
import p121M0.PlusStateExtensions;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p315e.C7990f;
import p315e.C7996l;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.SetsJVM;
import p488t7.InterfaceC10177a;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: o2.r, reason: use source file name */
/* JADX INFO: compiled from: ExtensionsCatalog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Lo2/r;", "Lo2/G0;", "LC/d;", "extensionsManager", "LK0/a;", "plusManager", "LF5/f;", "localization", "<init>", "(LC/d;LK0/a;LF5/f;)V", "", "Lo2/y0;", "a", "()Ljava/util/List;", "e", "LC/d;", IntegerTokenConverter.CONVERTER_KEY, "LK0/a;", "j", "LF5/f;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ExtensionsCatalog implements SettingsCatalog {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final ExtensionsManager extensionsManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Localization localization;

    /* JADX INFO: renamed from: o2.r$a */
    /* JADX INFO: compiled from: ExtensionsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<SettingText> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f38471e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Extension f38472i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ExtensionsCatalog f38473j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i10, Extension extension, ExtensionsCatalog extensionsCatalog) {
            super(0);
            this.f38471e = i10;
            this.f38472i = extension;
            this.f38473j = extensionsCatalog;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            SettingText.Resource resource = new SettingText.Resource(this.f38471e, null, 2, null);
            String strM1010f = this.f38472i.getMeta().m1010f(this.f38473j.localization);
            if (strM1010f == null) {
                strM1010f = "";
            }
            return new SettingText.Joined(Collections4.m28627p(resource, new SettingText.Raw(strM1010f, null)), null, 2, null);
        }
    }

    /* JADX INFO: renamed from: o2.r$b */
    /* JADX INFO: compiled from: ExtensionsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "<anonymous parameter 0>", "LX4/a;", "a", "(Z)LX4/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<Boolean, ColorStrategy> {
        public b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final ColorStrategy m36066a(boolean z9) {
            return ViewColorStrategyExtensions.m13529j(ExtensionsCatalog.this.extensionsManager.mo1038V0() && PlusStateExtensions.m7806a(ExtensionsCatalog.this.plusManager.mo7015cb()));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ ColorStrategy invoke(Boolean bool) {
            return m36066a(bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: o2.r$c */
    /* JADX INFO: compiled from: ExtensionsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/os/Bundle;", "Le7/E;", "a", "(Landroid/os/Bundle;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<Bundle, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f38475e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(1);
            this.f38475e = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m36067a(Bundle $receiver) {
            Intrinsics3.m34267g($receiver, "$this$$receiver");
            $receiver.putString("extension_key", this.f38475e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            m36067a(bundle);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.r$d */
    /* JADX INFO: compiled from: ExtensionsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class d extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f38477i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(0);
            this.f38477i = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            Object next;
            List<Extension> listMo1037U8 = ExtensionsCatalog.this.extensionsManager.mo1037U8();
            String str = this.f38477i;
            Iterator<T> it = listMo1037U8.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics3.m34262b(((Extension) next).getMeta().getName(), str));
            Extension extension = (Extension) next;
            boolean z9 = false;
            if (extension != null && extension.getEnabled()) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: o2.r$e */
    /* JADX INFO: compiled from: ExtensionsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "enabled", "Lo2/z0;", "<anonymous parameter 1>", "Lo2/N0;", "a", "(ZLo2/z0;)Lo2/N0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function2<Boolean, SettingHost, ToggleOutcome> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f38479i;

        /* JADX INFO: renamed from: o2.r$e$a */
        /* JADX INFO: compiled from: ExtensionsCatalog.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/N0;", "a", "()Lo2/N0;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<ToggleOutcome> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ExtensionsCatalog f38480e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ boolean f38481i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f38482j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ExtensionsCatalog extensionsCatalog, boolean z9, String str) {
                super(0);
                this.f38480e = extensionsCatalog;
                this.f38481i = z9;
                this.f38482j = str;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ToggleOutcome invoke() {
                Object next;
                List<Extension> listMo1037U8 = this.f38480e.extensionsManager.mo1037U8();
                String str = this.f38482j;
                Iterator<T> it = listMo1037U8.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics3.m34262b(((Extension) next).getMeta().getName(), str));
                Extension extension = (Extension) next;
                if (extension == null) {
                    return ToggleOutcome.a.f37822a;
                }
                this.f38480e.extensionsManager.mo1033M0(extension, this.f38481i);
                extension.m995h(this.f38481i);
                return ToggleOutcome.a.f37822a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str) {
            super(2);
            this.f38479i = str;
        }

        /* JADX INFO: renamed from: a */
        public final ToggleOutcome m36068a(boolean z9, SettingHost settingHost) {
            Intrinsics3.m34267g(settingHost, "<anonymous parameter 1>");
            return C12032c0.m35907d(new a(ExtensionsCatalog.this, z9, this.f38479i));
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ ToggleOutcome mo40893invoke(Boolean bool, SettingHost settingHost) {
            return m36068a(bool.booleanValue(), settingHost);
        }
    }

    public ExtensionsCatalog(ExtensionsManager extensionsManager, PlusManager plusManager, Localization localization) {
        Intrinsics3.m34267g(extensionsManager, "extensionsManager");
        Intrinsics3.m34267g(plusManager, "plusManager");
        Intrinsics3.m34267g(localization, "localization");
        this.extensionsManager = extensionsManager;
        this.plusManager = plusManager;
        this.localization = localization;
    }

    @Override // p570o2.SettingsCatalog
    /* JADX INFO: renamed from: a */
    public List<SettingDescriptor> mo35527a() {
        List<Extension> listMo1037U8 = this.extensionsManager.mo1037U8();
        ArrayList arrayList = new ArrayList();
        for (Extension extension : listMo1037U8) {
            String name = extension.getMeta().getName();
            SettingDescriptor settingDescriptor = null;
            if (name != null) {
                Boolean isStyle = extension.getMeta().getIsStyle();
                Boolean bool = Boolean.TRUE;
                int i10 = Intrinsics3.m34262b(isStyle, bool) ? C7996l.f30069k6 : C7996l.f30026j6;
                SettingKey.Extension extension2 = new SettingKey.Extension(name);
                SettingCategory settingCategoryM36157d = SettingCategories.f38571a.m36157d();
                String strM1011g = extension.getMeta().m1011g(this.localization);
                if (strM1011g == null) {
                    strM1011g = name;
                }
                settingDescriptor = new SettingDescriptor(extension2, settingCategoryM36157d, new SettingText.Raw(strM1011g, name), null, Intrinsics3.m34262b(extension.getMeta().getUnsafeCspRequired(), bool) ? new SettingText.Resource(C7996l.f28603Bi, null, 2, null) : null, null, null, new SettingBehavior.NavigationWithToggle(new SettingRoute(C7990f.f27609E4, new c(name)), new SettingBehavior.Switch(new d(name), new e(name))), new RowDynamic(new a(i10, extension, this), null, new b(), null, null, null, SetsJVM.m28320c(StorageKey2.ExtensionsEnabled), null, 186, null), false, 616, null);
            }
            if (settingDescriptor != null) {
                arrayList.add(settingDescriptor);
            }
        }
        return arrayList;
    }

    @Override // p570o2.SettingsCatalog
    /* JADX INFO: renamed from: b */
    public List<CatalogRow> mo35528b(CatalogStore catalogStore) {
        return SettingsCatalog.a.m35529a(this, catalogStore);
    }
}
