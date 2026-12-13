package p033D2;

import com.adguard.android.storage.Theme;
import p262a1.SettingsManager;
import p343g5.ThemeAssistant;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: D2.d, reason: use source file name */
/* JADX INFO: compiled from: MobileThemeResolver.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LD2/d;", "LD2/a;", "La1/a;", "settingsManager", "Lkotlin/Function0;", "", "isSystemDarkTheme", "<init>", "(La1/a;Lt7/a;)V", "LD2/f;", "a", "()LD2/f;", "La1/a;", "b", "Lt7/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class MobileThemeResolver implements AppThemeResolver {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final InterfaceC10177a<Boolean> isSystemDarkTheme;

    /* JADX INFO: renamed from: D2.d$a */
    /* JADX INFO: compiled from: MobileThemeResolver.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public static final a f1000e = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(ThemeAssistant.f32390a.m29094a());
        }
    }

    public MobileThemeResolver(SettingsManager settingsManager, InterfaceC10177a<Boolean> isSystemDarkTheme) {
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(isSystemDarkTheme, "isSystemDarkTheme");
        this.settingsManager = settingsManager;
        this.isSystemDarkTheme = isSystemDarkTheme;
    }

    @Override // p033D2.AppThemeResolver
    /* JADX INFO: renamed from: a */
    public ResolvedAppTheme mo1676a() {
        Theme themeMo14271e = this.settingsManager.mo14271e();
        return new ResolvedAppTheme(MobileThemeResolver2.m1684c(themeMo14271e, this.settingsManager.mo14249J3(), this.isSystemDarkTheme), MobileThemeResolver2.m1682a(themeMo14271e, this.isSystemDarkTheme));
    }

    public /* synthetic */ MobileThemeResolver(SettingsManager settingsManager, InterfaceC10177a interfaceC10177a, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(settingsManager, (i10 & 2) != 0 ? a.f1000e : interfaceC10177a);
    }
}
