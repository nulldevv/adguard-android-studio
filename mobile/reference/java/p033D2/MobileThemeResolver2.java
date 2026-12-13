package p033D2;

import com.adguard.android.storage.Theme;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p315e.C7997m;
import p323e7.NoWhenBranchMatchedException;
import p343g5.ThemeAssistant;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: D2.e, reason: use source file name */
/* JADX INFO: compiled from: MobileThemeResolver.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a/\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a)\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\n\"\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\f¨\u0006\u000e"}, m34209d2 = {"Lcom/adguard/android/storage/Theme;", "theme", "", "highContrastTheme", "Lkotlin/Function0;", "isSystemDarkTheme", "", "c", "(Lcom/adguard/android/storage/Theme;ZLt7/a;)I", "a", "(Lcom/adguard/android/storage/Theme;Lt7/a;)Ljava/lang/Integer;", "LC3/a;", "LC3/a;", "LOG", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class MobileThemeResolver2 {

    /* JADX INFO: renamed from: a */
    public static final AsyncLoggerDecorator f1001a = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(MobileThemeResolver.class)));

    /* JADX INFO: renamed from: D2.e$a */
    /* JADX INFO: compiled from: MobileThemeResolver.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f1002a;

        static {
            int[] iArr = new int[Theme.values().length];
            try {
                iArr[Theme.System.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Theme.SystemDynamic.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Theme.Light.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Theme.Dark.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f1002a = iArr;
        }
    }

    /* JADX INFO: renamed from: D2.e$b */
    /* JADX INFO: compiled from: MobileThemeResolver.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class b extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public static final b f1003e = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(ThemeAssistant.f32390a.m29094a());
        }
    }

    /* JADX INFO: renamed from: D2.e$c */
    /* JADX INFO: compiled from: MobileThemeResolver.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class c extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public static final c f1004e = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(ThemeAssistant.f32390a.m29094a());
        }
    }

    /* JADX INFO: renamed from: D2.e$d */
    /* JADX INFO: compiled from: MobileThemeResolver.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class d extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Theme f1005e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f1006i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f1007j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Theme theme, boolean z9, int i10) {
            super(0);
            this.f1005e = theme;
            this.f1006i = z9;
            this.f1007j = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return "Resolved ID for theme=" + this.f1005e.name() + " isContrast=" + this.f1006i + ": " + this.f1007j;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Integer m1682a(Theme theme, InterfaceC10177a<Boolean> isSystemDarkTheme) {
        Intrinsics3.m34267g(theme, "theme");
        Intrinsics3.m34267g(isSystemDarkTheme, "isSystemDarkTheme");
        int i10 = a.f1002a[theme.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return Integer.valueOf(isSystemDarkTheme.invoke().booleanValue() ? C7997m.f30752c : C7997m.f30754e);
            }
            if (i10 != 3 && i10 != 4) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Integer m1683b(Theme theme, InterfaceC10177a interfaceC10177a, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            interfaceC10177a = b.f1003e;
        }
        return m1682a(theme, interfaceC10177a);
    }

    /* JADX INFO: renamed from: c */
    public static final int m1684c(Theme theme, boolean z9, InterfaceC10177a<Boolean> isSystemDarkTheme) {
        Theme theme2;
        int i10;
        Intrinsics3.m34267g(theme, "theme");
        Intrinsics3.m34267g(isSystemDarkTheme, "isSystemDarkTheme");
        int i11 = a.f1002a[theme.ordinal()];
        if (i11 == 1 || i11 == 2) {
            theme2 = isSystemDarkTheme.invoke().booleanValue() ? Theme.Dark : Theme.Light;
        } else {
            theme2 = theme;
        }
        Theme theme3 = Theme.Light;
        if (theme2 == theme3 && !z9) {
            i10 = C7997m.f30758i;
        } else if (theme2 == theme3 && z9) {
            i10 = C7997m.f30757h;
        } else {
            Theme theme4 = Theme.Dark;
            if (theme2 == theme4 && !z9) {
                i10 = C7997m.f30755f;
            } else if (theme2 == theme4 && z9) {
                i10 = C7997m.f30756g;
            } else {
                i10 = C7997m.f30758i;
                f1001a.mo1127j("The theme hasn't been resolved, let's take the default one (light)");
            }
        }
        f1001a.mo1131o(new d(theme, z9, i10));
        return i10;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ int m1685d(Theme theme, boolean z9, InterfaceC10177a interfaceC10177a, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            interfaceC10177a = c.f1004e;
        }
        return m1684c(theme, z9, interfaceC10177a);
    }
}
