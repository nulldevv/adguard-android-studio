package p033D2;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import com.adguard.android.p298ui.activity.ChangeThemeSupportActivity;
import com.adguard.android.storage.Theme;
import java.util.HashSet;
import p132N1.ChangeThemeSupportActivity2;
import p323e7.Unit;
import p407m3.Bus;
import p407m3.ChannelExtensions;
import p407m3.Threading;
import p407m3.WorkExecutor;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: D2.c, reason: use source file name */
/* JADX INFO: compiled from: MobileThemeChange.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001ai\u0010\u0010\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u001c\b\u0002\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000b2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011\u001a/\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Landroid/app/Activity;", "Lcom/adguard/android/storage/Theme;", "theme", "", "highContrast", "oldTheme", "oldHighContrast", "Lm3/e;", "bus", "Ljava/util/HashSet;", "LN1/e;", "Lkotlin/collections/HashSet;", "animations", "Lkotlin/Function0;", "Le7/E;", "preRecreateAction", "b", "(Landroid/app/Activity;Lcom/adguard/android/storage/Theme;ZLcom/adguard/android/storage/Theme;ZLm3/e;Ljava/util/HashSet;Lt7/a;)V", "a", "(Lcom/adguard/android/storage/Theme;ZLcom/adguard/android/storage/Theme;Z)Z", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class MobileThemeChange {

    /* JADX INFO: renamed from: D2.c$a */
    /* JADX INFO: compiled from: MobileThemeChange.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Bus f994e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ WorkExecutor f995i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Activity f996j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ InterfaceC10177a<Unit> f997k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bus bus, WorkExecutor workExecutor, Activity activity, InterfaceC10177a<Unit> interfaceC10177a) {
            super(0);
            this.f994e = bus;
            this.f995i = workExecutor;
            this.f996j = activity;
            this.f997k = interfaceC10177a;
        }

        /* JADX INFO: renamed from: b */
        public static final void m1681b(InterfaceC10177a interfaceC10177a, Activity this_setThemeAndRestart) {
            Intrinsics3.m34267g(this_setThemeAndRestart, "$this_setThemeAndRestart");
            if (interfaceC10177a != null) {
                interfaceC10177a.invoke();
            }
            this_setThemeAndRestart.getIntent().putExtra("need_send_event", true);
            this_setThemeAndRestart.recreate();
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ChannelExtensions.m35016a(this.f994e, this.f995i, 5000L, new KClass[]{Reflection.m34216b(ThemeChangePhases2.class)}, (496 & 16) != 0 ? null : null, (496 & 32) != 0 ? false : false, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : null, (496 & 256) != 0 ? null : null);
            final Activity activity = this.f996j;
            final InterfaceC10177a<Unit> interfaceC10177a = this.f997k;
            activity.runOnUiThread(new Runnable() { // from class: D2.b
                @Override // java.lang.Runnable
                public final void run() {
                    MobileThemeChange.a.m1681b(interfaceC10177a, activity);
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m1677a(Theme theme, boolean z9, Theme theme2, boolean z10) {
        return MobileThemeResolver2.m1685d(theme, z9, null, 4, null) == MobileThemeResolver2.m1685d(theme2, z10, null, 4, null) && Intrinsics3.m34262b(MobileThemeResolver2.m1683b(theme, null, 2, null), MobileThemeResolver2.m1683b(theme2, null, 2, null));
    }

    /* JADX INFO: renamed from: b */
    public static final void m1678b(Activity activity, Theme theme, boolean z9, Theme oldTheme, boolean z10, Bus bus, HashSet<ChangeThemeSupportActivity2> hashSet, InterfaceC10177a<Unit> interfaceC10177a) {
        Intrinsics3.m34267g(activity, "<this>");
        Intrinsics3.m34267g(theme, "theme");
        Intrinsics3.m34267g(oldTheme, "oldTheme");
        Intrinsics3.m34267g(bus, "bus");
        if (m1677a(theme, z9, oldTheme, z10)) {
            return;
        }
        View decorView = activity.getWindow().getDecorView();
        Intrinsics3.m34266f(decorView, "getDecorView(...)");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(decorView.getMeasuredWidth(), decorView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics3.m34266f(bitmapCreateBitmap, "createBitmap(...)");
        decorView.draw(new Canvas(bitmapCreateBitmap));
        ThemeSymbiote2.m1691a(activity, MobileThemeResolver2.m1685d(theme, z9, null, 4, null));
        bus.mo35001a(Reflection.m34216b(ThemeChangePhases.class), new ThemeChangePhases(bitmapCreateBitmap));
        activity.overridePendingTransition(0, 0);
        Intent intent = new Intent(activity, (Class<?>) ChangeThemeSupportActivity.class);
        if (hashSet != null) {
            intent.putExtra("animations", hashSet);
        }
        activity.startActivity(intent);
        activity.overridePendingTransition(0, 0);
        WorkExecutor background = ((Threading) DI.f41138a.m39276f(Reflection.m34216b(Threading.class), null)).getBackground();
        background.mo34931d(new a(bus, background, activity, interfaceC10177a));
    }
}
