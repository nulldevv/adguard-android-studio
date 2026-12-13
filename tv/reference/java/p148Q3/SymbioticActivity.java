package p148Q3;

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
import com.adguard.mobile.multikit.common.p274ui.embryo.symbiote.utils.RecreateSupportActivity;
import com.adguard.mobile.multikit.common.p274ui.extension.ActivityExtensions;
import java.util.ArrayList;
import java.util.List;
import p016B6.InterfaceC0107a;
import p263c4.SplashPreDrawListener;
import p362l2.C6506f;
import p362l2.C6508h;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Unit;
import p382n2.AndroidVersion;
import p386n6._Collections;
import p402p2.AtomicHolder;
import p402p2.Bus;
import p402p2.Threading;
import p492y2.DI;
import p494y4.C7577c;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Ref;
import p522kotlin.jvm.internal.Ref3;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: Q3.d, reason: use source file name */
/* JADX INFO: compiled from: SymbioticActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001:\u0001FB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0017\u0010\fJ\u0019\u0010\u0018\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0015¢\u0006\u0004\b\u0018\u0010\fJ\u000f\u0010\u0019\u001a\u00020\u0006H\u0015¢\u0006\u0004\b\u0019\u0010\u0003J\u0019\u0010\u001a\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0015¢\u0006\u0004\b\u001a\u0010\u0010J\u000f\u0010\u001b\u001a\u00020\u0006H\u0015¢\u0006\u0004\b\u001b\u0010\u0003J\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0015¢\u0006\u0004\b\u001c\u0010\u0016J\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0015¢\u0006\u0004\b\u001d\u0010\fJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001e\u0010\u0003R\u001b\u0010$\u001a\u00020\u001f8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010(R\u001c\u0010/\u001a\u0004\u0018\u00010*8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001a\u00104\u001a\u0002008\u0014X\u0094D¢\u0006\f\n\u0004\b\u0018\u00101\u001a\u0004\b2\u00103R\u001a\u00109\u001a\u0002058\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u001a\u00106\u001a\u0004\b7\u00108R\"\u0010=\u001a\u0002008\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001b\u00101\u001a\u0004\b:\u00103\"\u0004\b;\u0010<R\u0016\u0010>\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u00101R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u0002000?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010@R\u001b\u0010E\u001a\u00020B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\bC\u0010D¨\u0006G"}, m19802d2 = {"LQ3/d;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/content/Context;", "newBase", "Lm6/E;", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "onResume", "onPause", "", "layoutResID", "setContentView", "(I)V", "onRestoreInstanceState", "k", "o", "l", "m", "p", "n", "s", "LQ3/b;", "e", "Lm6/g;", "y", "()LQ3/b;", "symbioteCommander", "Lp2/e;", IntegerTokenConverter.CONVERTER_KEY, "u", "()Lp2/e;", "bus", "LQ3/f;", "j", "LQ3/f;", "z", "()LQ3/f;", "symbioticConfiguration", "", "Z", "w", "()Z", "shouldConfigureEdgeToEdge", "LQ3/d$a;", "LQ3/d$a;", "v", "()LQ3/d$a;", "edgeToEdgeParams", "getUseCustomWindowInsets", "setUseCustomWindowInsets", "(Z)V", "useCustomWindowInsets", "loaded", "Lp2/b;", "Lp2/b;", "shouldCloseSplashScreenHolder", "Lc4/i;", "x", "()Lc4/i;", "splashPreDrawListener", "a", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class SymbioticActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy5 symbioteCommander;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final SymbioticConfiguration symbioticConfiguration;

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

    /* JADX INFO: renamed from: Q3.d$a, reason: from toString */
    /* JADX INFO: compiled from: SymbioticActivity.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0084\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0014\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017¨\u0006\u001c"}, m19802d2 = {"LQ3/d$a;", "", "", "applyTop", "applyBottom", "applyLeft", "applyRight", "includeDisplayCutout", "includeIme", "<init>", "(ZZZZZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", DateTokenConverter.CONVERTER_KEY, "()Z", "b", "c", "e", "f", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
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

        public /* synthetic */ EdgeToEdgeParams(boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? true : z9, (i9 & 2) != 0 ? true : z10, (i9 & 4) != 0 ? true : z11, (i9 & 8) != 0 ? true : z12, (i9 & 16) == 0 ? z13 : true, (i9 & 32) != 0 ? false : z14);
        }
    }

    /* JADX INFO: renamed from: Q3.d$b */
    /* JADX INFO: compiled from: SymbioticActivity.kt */
    @Metadata(m19801d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0006¨\u0006\u000e"}, m19802d2 = {"Q3/d$b", "Landroidx/core/view/WindowInsetsAnimationCompat$Callback;", "Landroidx/core/view/WindowInsetsAnimationCompat;", "animation", "Lm6/E;", "onPrepare", "(Landroidx/core/view/WindowInsetsAnimationCompat;)V", "Landroidx/core/view/WindowInsetsCompat;", "insets", "", "runningAnimations", "onProgress", "(Landroidx/core/view/WindowInsetsCompat;Ljava/util/List;)Landroidx/core/view/WindowInsetsCompat;", "onEnd", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b extends WindowInsetsAnimationCompat.Callback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Ref f4737a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ View f4738b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ SymbioticActivity f4739c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Ref3<Insets> f4740d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ref ref, View view, SymbioticActivity symbioticActivity, Ref3<Insets> ref3) {
            super(0);
            this.f4737a = ref;
            this.f4738b = view;
            this.f4739c = symbioticActivity;
            this.f4740d = ref3;
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
        public void onEnd(WindowInsetsAnimationCompat animation) {
            Intrinsics.m19859f(animation, "animation");
            if ((animation.getTypeMask() & WindowInsetsCompat.Type.ime()) != 0) {
                this.f4737a.f16743e = false;
            }
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
        public void onPrepare(WindowInsetsAnimationCompat animation) {
            Intrinsics.m19859f(animation, "animation");
            if ((animation.getTypeMask() & WindowInsetsCompat.Type.ime()) != 0) {
                this.f4737a.f16743e = true;
            }
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
        public WindowInsetsCompat onProgress(WindowInsetsCompat insets, List<WindowInsetsAnimationCompat> runningAnimations) {
            Intrinsics.m19859f(insets, "insets");
            Intrinsics.m19859f(runningAnimations, "runningAnimations");
            Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.ime());
            Intrinsics.m19858e(insets2, "getInsets(...)");
            this.f4738b.setPadding(this.f4739c.getEdgeToEdgeParams().getApplyLeft() ? this.f4740d.f16745e.left : 0, this.f4739c.getEdgeToEdgeParams().getApplyTop() ? this.f4740d.f16745e.top : 0, this.f4739c.getEdgeToEdgeParams().getApplyRight() ? this.f4740d.f16745e.right : 0, this.f4739c.getEdgeToEdgeParams().getApplyBottom() ? Math.max(this.f4740d.f16745e.bottom, insets2.bottom) : 0);
            return insets;
        }
    }

    /* JADX INFO: renamed from: Q3.d$c */
    /* JADX INFO: compiled from: SymbioticActivity.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C7577c<SymbioticActivity> f4742i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C7577c<SymbioticActivity> c7577c) {
            super(0);
            this.f4742i = c7577c;
        }

        /* JADX INFO: renamed from: b */
        public static final void m5439b(SymbioticActivity this$0, C7577c contextWeakHolder) {
            Intrinsics.m19859f(this$0, "this$0");
            Intrinsics.m19859f(contextWeakHolder, "$contextWeakHolder");
            this$0.shouldCloseSplashScreenHolder.m23013b(Boolean.TRUE);
            SymbioticActivity symbioticActivity = (SymbioticActivity) contextWeakHolder.m26201a();
            if (symbioticActivity != null) {
                if (AndroidVersion.f18740a.m21835h()) {
                    symbioticActivity.recreate();
                } else {
                    RecreateSupportActivity.INSTANCE.m12026a(symbioticActivity, symbioticActivity.m5419u());
                }
            }
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            final SymbioticActivity symbioticActivity = SymbioticActivity.this;
            final C7577c<SymbioticActivity> c7577c = this.f4742i;
            symbioticActivity.runOnUiThread(new Runnable() { // from class: Q3.e
                @Override // java.lang.Runnable
                public final void run() {
                    SymbioticActivity.c.m5439b(symbioticActivity, c7577c);
                }
            });
        }
    }

    /* JADX INFO: renamed from: Q3.d$d */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<SymbioteCommander> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f4743e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(0);
            this.f4743e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [Q3.b, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final SymbioteCommander invoke() {
            return DI.f21784a.m26160c(Reflection.m19809b(SymbioteCommander.class), this.f4743e);
        }
    }

    /* JADX INFO: renamed from: Q3.d$e */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f4744e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str) {
            super(0);
            this.f4744e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, p2.e] */
        @Override // p016B6.InterfaceC0107a
        public final Bus invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Bus.class), this.f4744e);
        }
    }

    /* JADX INFO: renamed from: Q3.d$f */
    /* JADX INFO: compiled from: SymbioticActivity.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lc4/i;", "a", "()Lc4/i;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC0107a<SplashPreDrawListener> {
        public f() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SplashPreDrawListener invoke() {
            View viewFindViewById = SymbioticActivity.this.findViewById(R.id.content);
            Intrinsics.m19858e(viewFindViewById, "findViewById(...)");
            return new SplashPreDrawListener(viewFindViewById, SymbioticActivity.this.shouldCloseSplashScreenHolder);
        }
    }

    public SymbioticActivity() {
        DI di = DI.f21784a;
        this.symbioteCommander = LazyJVM.m21605a(new d(null));
        this.bus = LazyJVM.m21605a(new e(null));
        this.shouldConfigureEdgeToEdge = true;
        this.edgeToEdgeParams = new EdgeToEdgeParams(false, false, false, false, false, false, 63, null);
        this.shouldCloseSplashScreenHolder = new AtomicHolder<>(Boolean.FALSE);
        this.splashPreDrawListener = LazyJVM.m21605a(new f());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [T, androidx.core.graphics.Insets, java.lang.Object] */
    /* JADX INFO: renamed from: t */
    public static final WindowInsetsCompat m5418t(Ref isImeAnimating, SymbioticActivity this$0, Ref3 systemInsetsCache, View view, WindowInsetsCompat windowInsets) {
        Intrinsics.m19859f(isImeAnimating, "$isImeAnimating");
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(systemInsetsCache, "$systemInsetsCache");
        Intrinsics.m19859f(view, "view");
        Intrinsics.m19859f(windowInsets, "windowInsets");
        if (isImeAnimating.f16743e) {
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
        Intrinsics.m19858e(insets, "getInsets(...)");
        systemInsetsCache.f16745e = insets;
        Insets insets2 = this$0.getEdgeToEdgeParams().getIncludeIme() ? windowInsets.getInsets(WindowInsetsCompat.Type.ime()) : null;
        int i9 = this$0.getEdgeToEdgeParams().getApplyLeft() ? ((Insets) systemInsetsCache.f16745e).left : 0;
        int i10 = this$0.getEdgeToEdgeParams().getApplyTop() ? ((Insets) systemInsetsCache.f16745e).top : 0;
        int i11 = this$0.getEdgeToEdgeParams().getApplyRight() ? ((Insets) systemInsetsCache.f16745e).right : 0;
        if (this$0.getEdgeToEdgeParams().getApplyBottom()) {
            iMax = Math.max(((Insets) systemInsetsCache.f16745e).bottom, insets2 != null ? insets2.bottom : 0);
        }
        view.setPadding(i9, i10, i11, iMax);
        return windowInsets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public final Bus m5419u() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: renamed from: x */
    private final SplashPreDrawListener m5420x() {
        return (SplashPreDrawListener) this.splashPreDrawListener.getValue();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Context contextM5405a;
        Resources resources;
        SymbioticConfiguration symbioticConfiguration = getSymbioticConfiguration();
        if (symbioticConfiguration != null) {
            m5430y().mo5414j(symbioticConfiguration);
        }
        Configuration configuration = null;
        if (newBase != null) {
            contextM5405a = m5430y().m5405a(this, newBase);
            if (contextM5405a == null) {
                finish();
                return;
            }
        } else {
            contextM5405a = null;
        }
        super.attachBaseContext(contextM5405a);
        List<Symbiote.a> listM5408d = m5430y().m5408d(this);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM5408d) {
            if (obj instanceof Symbiote.a.C7713a) {
                arrayList.add(obj);
            }
        }
        Symbiote.a.C7713a c7713a = (Symbiote.a.C7713a) _Collections.m21925o0(arrayList);
        if (c7713a != null) {
            c7713a.m5402a().invoke();
            finish();
            return;
        }
        if (contextM5405a != null && (resources = contextM5405a.getResources()) != null) {
            configuration = resources.getConfiguration();
        }
        applyOverrideConfiguration(configuration);
        this.loaded = true;
    }

    @CallSuper
    /* JADX INFO: renamed from: n */
    public void mo5424n(Bundle savedInstanceState) {
        Intrinsics.m19859f(savedInstanceState, "savedInstanceState");
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.p515activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        if (!this.loaded) {
            AndroidVersion androidVersion = AndroidVersion.f18740a;
            if (androidVersion.m21835h()) {
                SplashScreen.INSTANCE.installSplashScreen(this);
            }
            super.onCreate(savedInstanceState);
            setTheme(C6508h.f17106e);
            if (ActivityExtensions.m12035a(this)) {
                setContentView(C6506f.f17072L);
            } else if (androidVersion.m21835h()) {
                m5420x().m10281c();
            } else {
                setContentView(C6506f.f17073a);
            }
            ((Threading) DI.f21784a.m26163f(Reflection.m19809b(Threading.class), null)).getBackground().mo22949a(new c(new C7577c(this)));
            return;
        }
        List<Symbiote.c> listM5410f = m5430y().m5410f(this, savedInstanceState);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM5410f) {
            if (obj instanceof Symbiote.c.a) {
                arrayList.add(obj);
            }
        }
        Symbiote.c.a aVar = (Symbiote.c.a) _Collections.m21925o0(arrayList);
        if (aVar != null) {
            aVar.m5404a().invoke();
            finish();
            return;
        }
        super.onCreate(savedInstanceState);
        List<Symbiote.b> listM5409e = m5430y().m5409e(this, savedInstanceState);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listM5409e) {
            if (obj2 instanceof Symbiote.b.a) {
                arrayList2.add(obj2);
            }
        }
        Symbiote.b.a aVar2 = (Symbiote.b.a) _Collections.m21925o0(arrayList2);
        if (aVar2 == null) {
            mo5421k(savedInstanceState);
        } else {
            aVar2.m5403a().invoke();
            finish();
        }
    }

    @Override // androidx.p515activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (this.loaded) {
            mo5422l(intent);
            m5430y().m5406b(this, intent);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.loaded) {
            mo5423m();
            m5430y().m5407c(this);
        }
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle savedInstanceState) {
        Intrinsics.m19859f(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        if (this.loaded) {
            mo5424n(savedInstanceState);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.loaded) {
            Intent intent = getIntent();
            if (intent != null && intent.getBooleanExtra("NEED_POST_KIT_RECREATE_PHASE3_KEY", false)) {
                m5419u().mo23020b(Reflection.m19809b(RecreateSupportActivity.C4274d.class), RecreateSupportActivity.C4274d.f10929a);
                getIntent().removeExtra("NEED_POST_KIT_RECREATE_PHASE3_KEY");
            }
            mo5425o();
            m5430y().m5411g(this);
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [T, androidx.core.graphics.Insets, java.lang.Object] */
    /* JADX INFO: renamed from: s */
    public void m5427s() {
        View viewFindViewById;
        if (getShouldConfigureEdgeToEdge() && AndroidVersion.f18740a.m21838k() && (viewFindViewById = findViewById(R.id.content)) != null) {
            final Ref3 ref3 = new Ref3();
            ?? NONE = Insets.NONE;
            Intrinsics.m19858e(NONE, "NONE");
            ref3.f16745e = NONE;
            final Ref ref = new Ref();
            ViewCompat.setOnApplyWindowInsetsListener(viewFindViewById, new OnApplyWindowInsetsListener() { // from class: Q3.c
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                    return SymbioticActivity.m5418t(ref, this, ref3, view, windowInsetsCompat);
                }
            });
            if (getEdgeToEdgeParams().getIncludeIme()) {
                ViewCompat.setWindowInsetsAnimationCallback(viewFindViewById, new b(ref, viewFindViewById, this, ref3));
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.p515activity.ComponentActivity, android.app.Activity
    public void setContentView(int layoutResID) {
        super.setContentView(layoutResID);
        if (this.loaded) {
            mo5426p(layoutResID);
            m5427s();
        }
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public EdgeToEdgeParams getEdgeToEdgeParams() {
        return this.edgeToEdgeParams;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public boolean getShouldConfigureEdgeToEdge() {
        return this.shouldConfigureEdgeToEdge;
    }

    /* JADX INFO: renamed from: y */
    public final SymbioteCommander m5430y() {
        return (SymbioteCommander) this.symbioteCommander.getValue();
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public SymbioticConfiguration getSymbioticConfiguration() {
        return this.symbioticConfiguration;
    }

    @CallSuper
    /* JADX INFO: renamed from: m */
    public void mo5423m() {
    }

    @CallSuper
    /* JADX INFO: renamed from: o */
    public void mo5425o() {
    }

    @CallSuper
    /* JADX INFO: renamed from: k */
    public void mo5421k(Bundle savedInstanceState) {
    }

    @CallSuper
    /* JADX INFO: renamed from: l */
    public void mo5422l(Intent intent) {
    }

    @CallSuper
    /* JADX INFO: renamed from: p */
    public void mo5426p(int layoutResID) {
    }
}
