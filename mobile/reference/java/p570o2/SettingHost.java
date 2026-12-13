package p570o2;

import android.app.Activity;
import android.view.View;
import androidx.fragment.app.Fragment;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Map;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p094J3.EventRefPage;
import p407m3.Bus;
import p439p2.SettingFlows;
import p557N4.AbstractC1350S;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o2.z0, reason: use source file name */
/* JADX INFO: compiled from: SettingHost.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001,J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR$\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001f0\u001d8&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8&X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010*\u001a\u00020'8&X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0016\u0010.\u001a\u0004\u0018\u00010+8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006/"}, m34209d2 = {"Lo2/z0;", "", "Landroid/app/Activity;", "k", "()Landroid/app/Activity;", "Landroid/view/View;", IntegerTokenConverter.CONVERTER_KEY, "()Landroid/view/View;", "Lo2/B0;", "route", "Le7/E;", "f", "(Lo2/B0;)V", "Lo2/r0;", "snack", "e", "(Lo2/r0;)V", "Lo2/w0;", "request", DateTokenConverter.CONVERTER_KEY, "(Lo2/w0;)V", "Landroidx/fragment/app/Fragment;", "c", "()Landroidx/fragment/app/Fragment;", "fragment", "LJ3/k;", "b", "()LJ3/k;", "promoRefPage", "", "Lo2/A0;", "LN4/S;", "h", "()Ljava/util/Map;", "entityReuse", "Lm3/e;", "g", "()Lm3/e;", "bus", "Lo2/l;", "j", "()Lo2/l;", "store", "Lp2/c;", "a", "()Lp2/c;", "settingFlows", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface SettingHost {

    /* JADX INFO: renamed from: o2.z0$a */
    /* JADX INFO: compiled from: SettingHost.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m34209d2 = {"Lo2/z0$a;", "", "<init>", "()V", "LC3/a;", "b", "LC3/a;", "LOG", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ a f38746a = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final AsyncLoggerDecorator LOG = new AsyncLoggerDecorator(LoggerFactory.f756a.m1214a("settings-catalog-host"));
    }

    /* JADX INFO: renamed from: o2.z0$b */
    /* JADX INFO: compiled from: SettingHost.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static Activity m36256a(SettingHost settingHost) {
            Fragment fragmentMo36141c = settingHost.mo36141c();
            if (!fragmentMo36141c.isAdded()) {
                fragmentMo36141c = null;
            }
            if (fragmentMo36141c != null) {
                return fragmentMo36141c.getActivity();
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public static View m36257b(SettingHost settingHost) {
            Fragment fragmentMo36141c = settingHost.mo36141c();
            if (!fragmentMo36141c.isAdded()) {
                fragmentMo36141c = null;
            }
            if (fragmentMo36141c != null) {
                return fragmentMo36141c.getView();
            }
            return null;
        }

        /* JADX INFO: renamed from: c */
        public static void m36258c(SettingHost settingHost, SettingConfirmationRequest request) {
            Intrinsics3.m34267g(request, "request");
            if (settingHost.mo36147i() != null) {
                request.m36201a(settingHost);
                return;
            }
            a.LOG.warn("Cannot present " + request.getClass().getSimpleName() + ": the user has left the screen");
        }
    }

    /* JADX INFO: renamed from: a */
    SettingFlows mo36139a();

    /* JADX INFO: renamed from: b */
    EventRefPage mo36140b();

    /* JADX INFO: renamed from: c */
    Fragment mo36141c();

    /* JADX INFO: renamed from: d */
    void mo36142d(SettingConfirmationRequest request);

    /* JADX INFO: renamed from: e */
    void mo36143e(RowSnack snack);

    /* JADX INFO: renamed from: f */
    void mo36144f(SettingRoute route);

    /* JADX INFO: renamed from: g */
    Bus mo36145g();

    /* JADX INFO: renamed from: h */
    Map<SettingKey, AbstractC1350S<?>> mo36146h();

    /* JADX INFO: renamed from: i */
    View mo36147i();

    /* JADX INFO: renamed from: j */
    CatalogStore mo36148j();

    /* JADX INFO: renamed from: k */
    Activity mo36149k();
}
