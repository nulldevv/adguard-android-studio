package p164S1;

import com.adguard.android.storage.Theme2;
import p181U0.SettingsManager;
import p289e.C5316k;
import p376m6.NoWhenBranchMatchedException;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: S1.h, reason: use source file name */
/* JADX INFO: compiled from: TvThemeResolver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\n"}, m19802d2 = {"LS1/h;", "LS1/a;", "LU0/a;", "settingsManager", "<init>", "(LU0/a;)V", "LS1/b;", "a", "()LS1/b;", "LU0/a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvThemeResolver implements AppThemeResolver {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: S1.h$a */
    /* JADX INFO: compiled from: TvThemeResolver.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f5217a;

        static {
            int[] iArr = new int[Theme2.values().length];
            try {
                iArr[Theme2.Dark.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f5217a = iArr;
        }
    }

    public TvThemeResolver(SettingsManager settingsManager) {
        Intrinsics.m19859f(settingsManager, "settingsManager");
        this.settingsManager = settingsManager;
    }

    @Override // p164S1.AppThemeResolver
    /* JADX INFO: renamed from: a */
    public ResolvedAppTheme mo5965a() {
        if (a.f5217a[this.settingsManager.mo6464y().ordinal()] == 1) {
            return new ResolvedAppTheme(C5316k.f12818b, null, 2, null);
        }
        throw new NoWhenBranchMatchedException();
    }
}
