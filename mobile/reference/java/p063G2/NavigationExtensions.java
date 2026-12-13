package p063G2;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import ch.qos.logback.core.CoreConstants;
import p323e7.Unit;
import p343g5.Navigation2;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: G2.d, reason: use source file name */
/* JADX INFO: compiled from: NavigationExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\b\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\b\u0010\u0007\u001a\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"Lg5/k;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function0;", "Le7/E;", "fallbackBehavior", "c", "(Lg5/k;Landroid/content/Context;Lt7/a;)V", "b", "Landroid/content/Intent;", "a", "(Landroid/content/Context;)Landroid/content/Intent;", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class NavigationExtensions {

    /* JADX INFO: renamed from: G2.d$a */
    /* JADX INFO: compiled from: NavigationExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: e */
        public static final a f2602e = new a();

        public a() {
            super(1);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable it) {
            Intrinsics3.m34267g(it, "it");
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            invoke2(th);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Intent m3751a(Context context) {
        String strM3749b = ContextExtensions.m3749b(context, "ca_certificate", a.f2602e);
        if (strM3749b == null) {
            return null;
        }
        Intent intent = new Intent("com.android.settings.action.SETTINGS_SEARCH");
        intent.putExtra("query", strM3749b);
        intent.setFlags(268435456);
        return intent;
    }

    /* JADX INFO: renamed from: b */
    public static final void m3752b(Navigation2 navigation2, Context context, InterfaceC10177a<Unit> fallbackBehavior) {
        Intrinsics3.m34267g(navigation2, "<this>");
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(fallbackBehavior, "fallbackBehavior");
        try {
            Intent intent = new Intent("android.settings.SETTINGS");
            intent.setFlags(335544320);
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            fallbackBehavior.invoke();
        } catch (Throwable unused2) {
            fallbackBehavior.invoke();
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m3753c(Navigation2 navigation2, Context context, InterfaceC10177a<Unit> fallbackBehavior) {
        Intrinsics3.m34267g(navigation2, "<this>");
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(fallbackBehavior, "fallbackBehavior");
        Intent intentM3751a = m3751a(context);
        if (intentM3751a != null && intentM3751a.resolveActivity(context.getPackageManager()) != null) {
            try {
                context.startActivity(intentM3751a);
                return;
            } catch (Throwable unused) {
            }
        }
        navigation2.m29049p(context, fallbackBehavior);
    }
}
