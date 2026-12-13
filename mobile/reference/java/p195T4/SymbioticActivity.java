package p195T4;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.splashscreen.SplashScreen;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.WindowInsetsCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.embryo.symbiote.utils.RecreateSupportActivity;
import com.adguard.mobile.multikit.common.p300ui.extension.ActivityExtensions;
import java.util.ArrayList;
import java.util.List;
import p026C5.C0280c;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p334f7._Collections;
import p343g5.SplashPreDrawListener;
import p363i3.C8500g;
import p363i3.C8502i;
import p385k3.AndroidVersion;
import p407m3.AtomicHolder;
import p407m3.Bus;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref;
import p568kotlin.jvm.internal.Ref4;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: T4.d, reason: use source file name */
/* JADX INFO: compiled from: SymbioticActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001:\u0001LB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0017\u0010\fJ\u0019\u0010\u0018\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0015¢\u0006\u0004\b\u0018\u0010\fJ\u000f\u0010\u0019\u001a\u00020\u0006H\u0015¢\u0006\u0004\b\u0019\u0010\u0003J\u0019\u0010\u001a\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0015¢\u0006\u0004\b\u001a\u0010\u0010J\u000f\u0010\u001b\u001a\u00020\u0006H\u0015¢\u0006\u0004\b\u001b\u0010\u0003J\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0015¢\u0006\u0004\b\u001c\u0010\u0016J\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0015¢\u0006\u0004\b\u001d\u0010\fJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001e\u0010\u0003R\u001b\u0010$\u001a\u00020\u001f8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010(R\u001c\u0010/\u001a\u0004\u0018\u00010*8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001a\u00105\u001a\u0002008\u0014X\u0094D¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001a\u0010;\u001a\u0002068\u0014X\u0094\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\"\u0010@\u001a\u0002008\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b<\u00102\u001a\u0004\b=\u00104\"\u0004\b>\u0010?R\u0016\u0010B\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u00102R\u001a\u0010F\u001a\b\u0012\u0004\u0012\u0002000C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u001b\u0010K\u001a\u00020G8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010!\u001a\u0004\bI\u0010J¨\u0006M"}, m34209d2 = {"LT4/d;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/content/Context;", "newBase", "Le7/E;", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "onResume", "onPause", "", "layoutResID", "setContentView", "(I)V", "onRestoreInstanceState", "r", "v", "s", "t", "w", "u", "z", "LT4/b;", "e", "Le7/g;", "F", "()LT4/b;", "symbioteCommander", "Lm3/e;", IntegerTokenConverter.CONVERTER_KEY, "B", "()Lm3/e;", "bus", "LT4/f;", "j", "LT4/f;", "G", "()LT4/f;", "symbioticConfiguration", "", "k", "Z", "D", "()Z", "shouldConfigureEdgeToEdge", "LT4/d$a;", "l", "LT4/d$a;", "C", "()LT4/d$a;", "edgeToEdgeParams", "m", "getUseCustomWindowInsets", "H", "(Z)V", "useCustomWindowInsets", "n", "loaded", "Lm3/b;", "o", "Lm3/b;", "shouldCloseSplashScreenHolder", "Lg5/s;", "p", "E", "()Lg5/s;", "splashPreDrawListener", "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class SymbioticActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy5 symbioteCommander;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final SymbioticConfiguration2 symbioticConfiguration;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final boolean shouldConfigureEdgeToEdge;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final EdgeToEdgeParams edgeToEdgeParams;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public boolean useCustomWindowInsets;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public boolean loaded;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final AtomicHolder<Boolean> shouldCloseSplashScreenHolder;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Lazy5 splashPreDrawListener;

    /* JADX INFO: renamed from: T4.d$a, reason: from toString */
    /* JADX INFO: compiled from: SymbioticActivity.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0084\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0014\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017¨\u0006\u001c"}, m34209d2 = {"LT4/d$a;", "", "", "applyTop", "applyBottom", "applyLeft", "applyRight", "includeDisplayCutout", "includeIme", "<init>", "(ZZZZZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", DateTokenConverter.CONVERTER_KEY, "()Z", "b", "c", "e", "f", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class EdgeToEdgeParams {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean applyTop;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean applyBottom;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean applyLeft;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean applyRight;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean includeDisplayCutout;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean includeIme;

        public EdgeToEdgeParams() {
            this(false, false, false, false, false, false, 63, null);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getApplyBottom() {
            return this.applyBottom;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getApplyLeft() {
            return this.applyLeft;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getApplyRight() {
            return this.applyRight;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getApplyTop() {
            return this.applyTop;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getIncludeDisplayCutout() {
            return this.includeDisplayCutout;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EdgeToEdgeParams)) {
                return false;
            }
            EdgeToEdgeParams edgeToEdgeParams = (EdgeToEdgeParams) other;
            return this.applyTop == edgeToEdgeParams.applyTop && this.applyBottom == edgeToEdgeParams.applyBottom && this.applyLeft == edgeToEdgeParams.applyLeft && this.applyRight == edgeToEdgeParams.applyRight && this.includeDisplayCutout == edgeToEdgeParams.includeDisplayCutout && this.includeIme == edgeToEdgeParams.includeIme;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getIncludeIme() {
            return this.includeIme;
        }

        public int hashCode() {
            return (((((((((Boolean.hashCode(this.applyTop) * 31) + Boolean.hashCode(this.applyBottom)) * 31) + Boolean.hashCode(this.applyLeft)) * 31) + Boolean.hashCode(this.applyRight)) * 31) + Boolean.hashCode(this.includeDisplayCutout)) * 31) + Boolean.hashCode(this.includeIme);
        }

        public String toString() {
            return "EdgeToEdgeParams(applyTop=" + this.applyTop + ", applyBottom=" + this.applyBottom + ", applyLeft=" + this.applyLeft + ", applyRight=" + this.applyRight + ", includeDisplayCutout=" + this.includeDisplayCutout + ", includeIme=" + this.includeIme + ")";
        }

        public EdgeToEdgeParams(boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
            this.applyTop = z9;
            this.applyBottom = z10;
            this.applyLeft = z11;
            this.applyRight = z12;
            this.includeDisplayCutout = z13;
            this.includeIme = z14;
        }

        public /* synthetic */ EdgeToEdgeParams(boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? true : z9, (i10 & 2) != 0 ? true : z10, (i10 & 4) != 0 ? true : z11, (i10 & 8) != 0 ? true : z12, (i10 & 16) == 0 ? z13 : true, (i10 & 32) != 0 ? false : z14);
        }
    }

    /* JADX INFO: renamed from: T4.d$b */
    /* JADX INFO: compiled from: SymbioticActivity.kt */
    @Metadata(m34208d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0006¨\u0006\u000e"}, m34209d2 = {"T4/d$b", "Landroidx/core/view/WindowInsetsAnimationCompat$Callback;", "Landroidx/core/view/WindowInsetsAnimationCompat;", "animation", "Le7/E;", "onPrepare", "(Landroidx/core/view/WindowInsetsAnimationCompat;)V", "Landroidx/core/view/WindowInsetsCompat;", "insets", "", "runningAnimations", "onProgress", "(Landroidx/core/view/WindowInsetsCompat;Ljava/util/List;)Landroidx/core/view/WindowInsetsCompat;", "onEnd", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b extends WindowInsetsAnimationCompat.Callback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Ref f10010a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ View f10011b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ SymbioticActivity f10012c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Ref4<Insets> f10013d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ref ref, View view, SymbioticActivity symbioticActivity, Ref4<Insets> ref4) {
            super(0);
            this.f10010a = ref;
            this.f10011b = view;
            this.f10012c = symbioticActivity;
            this.f10013d = ref4;
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
        public void onEnd(WindowInsetsAnimationCompat animation) {
            Intrinsics3.m34267g(animation, "animation");
            if ((animation.getTypeMask() & WindowInsetsCompat.Type.ime()) != 0) {
                this.f10010a.f36704e = false;
            }
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
        public void onPrepare(WindowInsetsAnimationCompat animation) {
            Intrinsics3.m34267g(animation, "animation");
            if ((animation.getTypeMask() & WindowInsetsCompat.Type.ime()) != 0) {
                this.f10010a.f36704e = true;
            }
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
        public WindowInsetsCompat onProgress(WindowInsetsCompat insets, List<WindowInsetsAnimationCompat> runningAnimations) {
            Intrinsics3.m34267g(insets, "insets");
            Intrinsics3.m34267g(runningAnimations, "runningAnimations");
            Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.ime());
            Intrinsics3.m34266f(insets2, "getInsets(...)");
            this.f10011b.setPadding(this.f10012c.getEdgeToEdgeParams().getApplyLeft() ? this.f10013d.f36707e.left : 0, this.f10012c.getEdgeToEdgeParams().getApplyTop() ? this.f10013d.f36707e.top : 0, this.f10012c.getEdgeToEdgeParams().getApplyRight() ? this.f10013d.f36707e.right : 0, this.f10012c.getEdgeToEdgeParams().getApplyBottom() ? Math.max(this.f10013d.f36707e.bottom, insets2.bottom) : 0);
            return insets;
        }
    }

    /* JADX INFO: renamed from: T4.d$c */
    /* JADX INFO: compiled from: SymbioticActivity.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C0280c<SymbioticActivity> f10015i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C0280c<SymbioticActivity> c0280c) {
            super(0);
            this.f10015i = c0280c;
        }

        /* JADX INFO: renamed from: b */
        public static final void m11531b(SymbioticActivity this$0, C0280c contextWeakHolder) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(contextWeakHolder, "$contextWeakHolder");
            this$0.shouldCloseSplashScreenHolder.m34995b(Boolean.TRUE);
            SymbioticActivity symbioticActivity = (SymbioticActivity) contextWeakHolder.m1369a();
            if (symbioticActivity != null) {
                if (AndroidVersion.f36465a.m33751h()) {
                    symbioticActivity.recreate();
                } else {
                    RecreateSupportActivity.INSTANCE.m23964a(symbioticActivity, symbioticActivity.m11507B());
                }
            }
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            final SymbioticActivity symbioticActivity = SymbioticActivity.this;
            final C0280c<SymbioticActivity> c0280c = this.f10015i;
            symbioticActivity.runOnUiThread(new Runnable() { // from class: T4.e
                @Override // java.lang.Runnable
                public final void run() {
                    SymbioticActivity.c.m11531b(symbioticActivity, c0280c);
                }
            });
        }
    }

    /* JADX INFO: renamed from: T4.d$d */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<SymbioteCommander2> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10016e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(0);
            this.f10016e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T4.b, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final SymbioteCommander2 invoke() {
            return DI.f41138a.m39273c(Reflection.m34216b(SymbioteCommander2.class), this.f10016e);
        }
    }

    /* JADX INFO: renamed from: T4.d$e */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10017e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str) {
            super(0);
            this.f10017e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f10017e);
        }
    }

    /* JADX INFO: renamed from: T4.d$f */
    /* JADX INFO: compiled from: SymbioticActivity.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lg5/s;", "a", "()Lg5/s;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<SplashPreDrawListener> {
        public f() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SplashPreDrawListener invoke() {
            View viewFindViewById = SymbioticActivity.this.findViewById(R.id.content);
            Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
            return new SplashPreDrawListener(viewFindViewById, SymbioticActivity.this.shouldCloseSplashScreenHolder);
        }
    }

    public SymbioticActivity() {
        DI di = DI.f41138a;
        this.symbioteCommander = LazyJVM.m27662b(new d(null));
        this.bus = LazyJVM.m27662b(new e(null));
        this.shouldConfigureEdgeToEdge = true;
        this.edgeToEdgeParams = new EdgeToEdgeParams(false, false, false, false, false, false, 63, null);
        this.shouldCloseSplashScreenHolder = new AtomicHolder<>(Boolean.FALSE);
        this.splashPreDrawListener = LazyJVM.m27662b(new f());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [T, androidx.core.graphics.Insets, java.lang.Object] */
    /* JADX INFO: renamed from: A */
    public static final WindowInsetsCompat m11506A(Ref isImeAnimating, SymbioticActivity this$0, Ref4 systemInsetsCache, View view, WindowInsetsCompat windowInsets) {
        Intrinsics3.m34267g(isImeAnimating, "$isImeAnimating");
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(systemInsetsCache, "$systemInsetsCache");
        Intrinsics3.m34267g(view, "view");
        Intrinsics3.m34267g(windowInsets, "windowInsets");
        if (isImeAnimating.f36704e) {
            return windowInsets;
        }
        int iMax = 0;
        if (this$0.useCustomWindowInsets) {
            view.setPadding(0, 0, 0, 0);
            return windowInsets;
        }
        int iSystemBars = WindowInsetsCompat.Type.systemBars();
        if (this$0.getEdgeToEdgeParams().getIncludeDisplayCutout()) {
            iSystemBars |= WindowInsetsCompat.Type.displayCutout();
        }
        ?? insets = windowInsets.getInsets(iSystemBars);
        Intrinsics3.m34266f(insets, "getInsets(...)");
        systemInsetsCache.f36707e = insets;
        Insets insets2 = this$0.getEdgeToEdgeParams().getIncludeIme() ? windowInsets.getInsets(WindowInsetsCompat.Type.ime()) : null;
        int i10 = this$0.getEdgeToEdgeParams().getApplyLeft() ? ((Insets) systemInsetsCache.f36707e).left : 0;
        int i11 = this$0.getEdgeToEdgeParams().getApplyTop() ? ((Insets) systemInsetsCache.f36707e).top : 0;
        int i12 = this$0.getEdgeToEdgeParams().getApplyRight() ? ((Insets) systemInsetsCache.f36707e).right : 0;
        if (this$0.getEdgeToEdgeParams().getApplyBottom()) {
            iMax = Math.max(((Insets) systemInsetsCache.f36707e).bottom, insets2 != null ? insets2.bottom : 0);
        }
        view.setPadding(i10, i11, i12, iMax);
        return windowInsets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public final Bus m11507B() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: renamed from: E */
    private final SplashPreDrawListener m11508E() {
        return (SplashPreDrawListener) this.splashPreDrawListener.getValue();
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public EdgeToEdgeParams getEdgeToEdgeParams() {
        return this.edgeToEdgeParams;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public boolean getShouldConfigureEdgeToEdge() {
        return this.shouldConfigureEdgeToEdge;
    }

    /* JADX INFO: renamed from: F */
    public final SymbioteCommander2 m11514F() {
        return (SymbioteCommander2) this.symbioteCommander.getValue();
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public SymbioticConfiguration2 getSymbioticConfiguration() {
        return this.symbioticConfiguration;
    }

    /* JADX INFO: renamed from: H */
    public final void m11516H(boolean z9) {
        this.useCustomWindowInsets = z9;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Context contextM11497a;
        Resources resources;
        SymbioticConfiguration2 symbioticConfiguration = getSymbioticConfiguration();
        if (symbioticConfiguration != null) {
            m11514F().mo1112j(symbioticConfiguration);
        }
        Configuration configuration = null;
        if (newBase != null) {
            contextM11497a = m11514F().m11497a(this, newBase);
            if (contextM11497a == null) {
                finish();
                return;
            }
        } else {
            contextM11497a = null;
        }
        super.attachBaseContext(contextM11497a);
        List<Symbiote.a> listM11500d = m11514F().m11500d(this);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM11500d) {
            if (obj instanceof Symbiote.a.C10985a) {
                arrayList.add(obj);
            }
        }
        Symbiote.a.C10985a c10985a = (Symbiote.a.C10985a) _Collections.m28216n0(arrayList);
        if (c10985a != null) {
            c10985a.m11494a().invoke();
            finish();
            return;
        }
        if (contextM11497a != null && (resources = contextM11497a.getResources()) != null) {
            configuration = resources.getConfiguration();
        }
        applyOverrideConfiguration(configuration);
        this.loaded = true;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.p561activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        if (!this.loaded) {
            AndroidVersion androidVersion = AndroidVersion.f36465a;
            if (androidVersion.m33751h()) {
                SplashScreen.INSTANCE.installSplashScreen(this);
            }
            super.onCreate(savedInstanceState);
            setTheme(C8502i.f33317k);
            if (ActivityExtensions.m23973a(this)) {
                setContentView(C8500g.f33276b0);
            } else if (androidVersion.m33751h()) {
                m11508E().m29093c();
            } else {
                setContentView(C8500g.f33273a);
            }
            ((Threading) DI.f41138a.m39276f(Reflection.m34216b(Threading.class), null)).getBackground().mo34931d(new c(new C0280c(this)));
            return;
        }
        List<Symbiote.c> listM11502f = m11514F().m11502f(this, savedInstanceState);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM11502f) {
            if (obj instanceof Symbiote.c.a) {
                arrayList.add(obj);
            }
        }
        Symbiote.c.a aVar = (Symbiote.c.a) _Collections.m28216n0(arrayList);
        if (aVar != null) {
            aVar.m11496a().invoke();
            finish();
            return;
        }
        super.onCreate(savedInstanceState);
        List<Symbiote.b> listM11501e = m11514F().m11501e(this, savedInstanceState);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listM11501e) {
            if (obj2 instanceof Symbiote.b.a) {
                arrayList2.add(obj2);
            }
        }
        Symbiote.b.a aVar2 = (Symbiote.b.a) _Collections.m28216n0(arrayList2);
        if (aVar2 == null) {
            mo11517r(savedInstanceState);
        } else {
            aVar2.m11495a().invoke();
            finish();
        }
    }

    @Override // androidx.p561activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (this.loaded) {
            mo11518s(intent);
            m11514F().m11498b(this, intent);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.loaded) {
            mo11519t();
            m11514F().m11499c(this);
        }
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle savedInstanceState) {
        Intrinsics3.m34267g(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        if (this.loaded) {
            mo11520u(savedInstanceState);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.loaded) {
            Intent intent = getIntent();
            if (intent != null && intent.getBooleanExtra("NEED_POST_KIT_RECREATE_PHASE3_KEY", false)) {
                m11507B().mo35001a(Reflection.m34216b(RecreateSupportActivity.C6864d.class), RecreateSupportActivity.C6864d.f25248a);
                getIntent().removeExtra("NEED_POST_KIT_RECREATE_PHASE3_KEY");
            }
            mo11521v();
            m11514F().m11503g(this);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.p561activity.ComponentActivity, android.app.Activity
    public void setContentView(int layoutResID) {
        super.setContentView(layoutResID);
        if (this.loaded) {
            mo11522w(layoutResID);
            mo11523z();
        }
    }

    @CallSuper
    /* JADX INFO: renamed from: u */
    public void mo11520u(Bundle savedInstanceState) {
        Intrinsics3.m34267g(savedInstanceState, "savedInstanceState");
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [T, androidx.core.graphics.Insets, java.lang.Object] */
    /* JADX INFO: renamed from: z */
    public void mo11523z() {
        View viewFindViewById;
        if (getShouldConfigureEdgeToEdge() && AndroidVersion.f36465a.m33754k() && (viewFindViewById = findViewById(R.id.content)) != null) {
            final Ref4 ref4 = new Ref4();
            ?? NONE = Insets.NONE;
            Intrinsics3.m34266f(NONE, "NONE");
            ref4.f36707e = NONE;
            final Ref ref = new Ref();
            ViewCompat.setOnApplyWindowInsetsListener(viewFindViewById, new OnApplyWindowInsetsListener() { // from class: T4.c
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                    return SymbioticActivity.m11506A(ref, this, ref4, view, windowInsetsCompat);
                }
            });
            if (getEdgeToEdgeParams().getIncludeIme()) {
                ViewCompat.setWindowInsetsAnimationCallback(viewFindViewById, new b(ref, viewFindViewById, this, ref4));
            }
        }
    }

    @CallSuper
    /* JADX INFO: renamed from: r */
    public void mo11517r(Bundle savedInstanceState) {
    }

    @CallSuper
    /* JADX INFO: renamed from: s */
    public void mo11518s(Intent intent) {
    }

    @CallSuper
    /* JADX INFO: renamed from: w */
    public void mo11522w(int layoutResID) {
    }

    @CallSuper
    /* JADX INFO: renamed from: t */
    public void mo11519t() {
    }

    @CallSuper
    /* JADX INFO: renamed from: v */
    public void mo11521v() {
    }
}
