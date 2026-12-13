package com.adguard.mobile.multikit.common.p274ui.dsl.dialog.activity;

import android.R;
import android.app.ActionBar;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.AttrRes;
import androidx.annotation.LayoutRes;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.p515activity.ComponentActivity;
import androidx.p515activity.OnBackPressedCallback;
import androidx.p515activity.OnBackPressedDispatcher;
import androidx.p515activity.OnBackPressedDispatcher4;
import com.adguard.mobile.multikit.common.p274ui.dsl.dialog.activity.AbstractDialogActivity;
import com.adguard.mobile.multikit.common.p274ui.extension.ActivityExtensions;
import com.google.android.material.color.DynamicColors;
import com.google.android.material.color.DynamicColorsOptions;
import java.util.ArrayList;
import java.util.List;
import p012B2.ResourceExtensions;
import p016B6.InterfaceC0107a;
import p148Q3.SymbioticActivity;
import p263c4.FileManagerWrapper;
import p362l2.C6502b;
import p362l2.C6505e;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Unit;
import p402p2.Bus;
import p432s2.Subscription2;
import p492y2.DI;
import p503z3.DialogInterface;
import p503z3.DialogLaunchGuard;
import p503z3.RequestResult3;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p510I3.AbstractDialogViewModel;
import p510I3.DialogViewModel;
import p510I3.DialogViewModel7;
import p510I3.SceneDialogViewModel;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractDialogActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u000b\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000 a*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u0001*\u000e\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u0005:\u0001bB!\u0012\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u0012J\u000f\u0010\u001b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u0015J\u000f\u0010\u001c\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u0012J\u000f\u0010\u001d\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001d\u0010\u0012J\u000f\u0010\u001e\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001e\u0010\u0012J\u0019\u0010!\u001a\u00020\u000e2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0014¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000eH\u0014¢\u0006\u0004\b#\u0010\u0012J)\u0010(\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\u00162\b\u0010'\u001a\u0004\u0018\u00010&H\u0014¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u000eH\u0014¢\u0006\u0004\b*\u0010\u0012J\u000f\u0010+\u001a\u00020\u000eH\u0014¢\u0006\u0004\b+\u0010\u0012J/\u00101\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00162\u000e\u0010.\u001a\n\u0012\u0006\b\u0001\u0012\u00020-0,2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u000eH$¢\u0006\u0004\b3\u0010\u0012J\u000f\u00104\u001a\u00020\u000eH$¢\u0006\u0004\b4\u0010\u0012J\u0017\u00106\u001a\u00020\f2\u0006\u00105\u001a\u00020&H$¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u000eH$¢\u0006\u0004\b8\u0010\u0012J\u000f\u00109\u001a\u00020\u0016H%¢\u0006\u0004\b9\u0010:J+\u0010?\u001a\u00020\u000e2\b\b\u0002\u0010<\u001a\u00020;2\u0010\b\u0002\u0010>\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010=H\u0004¢\u0006\u0004\b?\u0010@R\u001b\u0010E\u001a\u00028\u00018DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\"\u0010M\u001a\u00020F8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020O0N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u001b\u0010W\u001a\u00020S8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u0010B\u001a\u0004\bU\u0010VR\u001b\u0010[\u001a\u00020X8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bU\u0010B\u001a\u0004\bY\u0010ZR\u001a\u0010`\u001a\u00020\\8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b]\u0010_¨\u0006c"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;", "Lz3/c;", "D", "LI3/a;", "VM", "LQ3/d;", "Lkotlin/Function1;", "Landroidx/activity/ComponentActivity;", "Lm6/g;", "lazyViewModel", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "hideNotificationPanel", "Lm6/E;", "R", "(Z)V", "F", "()V", "V", "X", "()Z", "", "resId", "Y", "(I)Z", "b0", "T", "U", "a0", "Q", "Landroid/os/Bundle;", "savedInstanceState", "k", "(Landroid/os/Bundle;)V", "o", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "m", "onDestroy", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "P", "dismiss", "intent", "Z", "(Landroid/content/Intent;)Z", "S", "N", "()I", "", "animationDuration", "Lkotlin/Function0;", "invokeOnDismiss", "G", "(JLB6/a;)V", "q", "Lm6/g;", "O", "()LI3/a;", "viewModel", "Landroid/view/ViewGroup;", "r", "Landroid/view/ViewGroup;", "M", "()Landroid/view/ViewGroup;", "W", "(Landroid/view/ViewGroup;)V", "dialogLayout", "", "Ls2/a;", "s", "Ljava/util/List;", "subscriptions", "Lp2/e;", "t", "u", "()Lp2/e;", "bus", "Lz3/d;", "L", "()Lz3/d;", "dialogLaunchGuard", "LQ3/d$a;", "v", "LQ3/d$a;", "()LQ3/d$a;", "edgeToEdgeParams", "w", "a", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class AbstractDialogActivity<D extends DialogInterface<D>, VM extends AbstractDialogViewModel<D>> extends SymbioticActivity {

    /* JADX INFO: renamed from: x */
    public static final AsyncLoggerDecorator f10860x = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(AbstractDialogActivity.class)));

    /* JADX INFO: renamed from: y */
    @AttrRes
    public static final int f10861y = C6502b.f16929K;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Lazy5 viewModel;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public ViewGroup dialogLayout;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final List<Subscription2> subscriptions;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final Lazy5 dialogLaunchGuard;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final SymbioticActivity.EdgeToEdgeParams edgeToEdgeParams;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a$b */
    /* JADX INFO: compiled from: AbstractDialogActivity.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u0002*\u00020\u0004H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m19802d2 = {"Lz3/c;", "D", "LI3/a;", "VM", "Landroidx/activity/OnBackPressedCallback;", "Lm6/E;", "a", "(Landroidx/activity/OnBackPressedCallback;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<OnBackPressedCallback, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractDialogActivity<D, VM> f10868e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractDialogActivity<D, VM> abstractDialogActivity) {
            super(1);
            this.f10868e = abstractDialogActivity;
        }

        /* JADX INFO: renamed from: a */
        public final void m11976a(OnBackPressedCallback addCallback) {
            Intrinsics.m19859f(addCallback, "$this$addCallback");
            AbstractDialogActivity<D, VM> abstractDialogActivity = this.f10868e;
            if (abstractDialogActivity.dialogLayout != null) {
                abstractDialogActivity.mo11945P();
            } else {
                abstractDialogActivity.dismiss();
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OnBackPressedCallback onBackPressedCallback) {
            m11976a(onBackPressedCallback);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a$c */
    /* JADX INFO: compiled from: AbstractDialogActivity.kt */
    @Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m19802d2 = {"Lz3/c;", "D", "LI3/a;", "VM", "Lz3/m;", "requestResult", "Lm6/E;", "a", "(Lz3/m;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<RequestResult3, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractDialogActivity<D, VM> f10869e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ D f10870i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ FileManagerWrapper f10871j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractDialogActivity<D, VM> abstractDialogActivity, D d9, FileManagerWrapper fileManagerWrapper) {
            super(1);
            this.f10869e = abstractDialogActivity;
            this.f10870i = d9;
            this.f10871j = fileManagerWrapper;
        }

        /* JADX INFO: renamed from: a */
        public final void m11977a(RequestResult3 requestResult) {
            Intrinsics.m19859f(requestResult, "requestResult");
            this.f10869e.m11965O().mo2410f();
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(RequestResult3 requestResult3) {
            m11977a(requestResult3);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a$d */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10872e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(0);
            this.f10872e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, p2.e] */
        @Override // p016B6.InterfaceC0107a
        public final Bus invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Bus.class), this.f10872e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a$e */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<DialogLaunchGuard> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10873e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str) {
            super(0);
            this.f10873e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, z3.d] */
        @Override // p016B6.InterfaceC0107a
        public final DialogLaunchGuard invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(DialogLaunchGuard.class), this.f10873e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a$f */
    /* JADX INFO: compiled from: AbstractDialogActivity.kt */
    @Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m19802d2 = {"Lz3/c;", "D", "LI3/a;", "VM", "LI3/b;", "it", "Lm6/E;", "a", "(LI3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<DialogViewModel, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractDialogActivity<D, VM> f10874e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(AbstractDialogActivity<D, VM> abstractDialogActivity) {
            super(1);
            this.f10874e = abstractDialogActivity;
        }

        /* JADX INFO: renamed from: a */
        public final void m11978a(DialogViewModel it) {
            Intrinsics.m19859f(it, "it");
            this.f10874e.m11968T();
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DialogViewModel dialogViewModel) {
            m11978a(dialogViewModel);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a$g */
    /* JADX INFO: compiled from: AbstractDialogActivity.kt */
    @Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m19802d2 = {"Lz3/c;", "D", "LI3/a;", "VM", "LI3/m;", "it", "Lm6/E;", "a", "(LI3/m;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<DialogViewModel7, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractDialogActivity<D, VM> f10875e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(AbstractDialogActivity<D, VM> abstractDialogActivity) {
            super(1);
            this.f10875e = abstractDialogActivity;
        }

        /* JADX INFO: renamed from: a */
        public final void m11979a(DialogViewModel7 it) {
            Intrinsics.m19859f(it, "it");
            this.f10875e.m11968T();
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DialogViewModel7 dialogViewModel7) {
            m11979a(dialogViewModel7);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a$h */
    /* JADX INFO: compiled from: AbstractDialogActivity.kt */
    @Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m19802d2 = {"Lz3/c;", "D", "LI3/a;", "VM", "LI3/h;", "it", "Lm6/E;", "a", "(LI3/h;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class h extends Lambda implements Function1<SceneDialogViewModel, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractDialogActivity<D, VM> f10876e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(AbstractDialogActivity<D, VM> abstractDialogActivity) {
            super(1);
            this.f10876e = abstractDialogActivity;
        }

        /* JADX INFO: renamed from: a */
        public final void m11980a(SceneDialogViewModel it) {
            Intrinsics.m19859f(it, "it");
            this.f10876e.m11968T();
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SceneDialogViewModel sceneDialogViewModel) {
            m11980a(sceneDialogViewModel);
            return Unit.f18551a;
        }
    }

    public AbstractDialogActivity(Function1<? super ComponentActivity, ? extends Lazy5<? extends VM>> lazyViewModel) {
        Intrinsics.m19859f(lazyViewModel, "lazyViewModel");
        this.viewModel = lazyViewModel.invoke(this);
        this.subscriptions = new ArrayList();
        DI di = DI.f21784a;
        this.bus = LazyJVM.m21605a(new d(null));
        this.dialogLaunchGuard = LazyJVM.m21605a(new e(null));
        this.edgeToEdgeParams = new SymbioticActivity.EdgeToEdgeParams(false, false, false, false, false, true, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: H */
    public static /* synthetic */ void m11955H(AbstractDialogActivity abstractDialogActivity, long j9, InterfaceC0107a interfaceC0107a, int i9, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dismissInternal");
        }
        if ((i9 & 1) != 0) {
            j9 = 300;
        }
        if ((i9 & 2) != 0) {
            interfaceC0107a = null;
        }
        abstractDialogActivity.m11962G(j9, interfaceC0107a);
    }

    /* JADX INFO: renamed from: I */
    public static final void m11956I(final AbstractDialogActivity this$0, final InterfaceC0107a interfaceC0107a, long j9) {
        Intrinsics.m19859f(this$0, "this$0");
        if (this$0.m11965O().getDismissStarted()) {
            return;
        }
        if (this$0.dialogLayout == null) {
            this$0.m11965O().m2415k(true);
            this$0.m11974a0();
            this$0.m11961F();
            if (interfaceC0107a != null) {
                interfaceC0107a.invoke();
                return;
            }
            return;
        }
        f10860x.debug("Dismissing the '" + this$0.m11965O().getDialogName() + "' dialog");
        this$0.m11965O().m2415k(true);
        this$0.m11966Q();
        ViewCompat.animate(this$0.m11964M()).translationY((float) this$0.m11964M().getHeight()).setDuration(j9).withEndAction(new Runnable() { // from class: A3.c
            @Override // java.lang.Runnable
            public final void run() {
                AbstractDialogActivity.m11957J(this.f91e, interfaceC0107a);
            }
        }).start();
    }

    /* JADX INFO: renamed from: J */
    public static final void m11957J(final AbstractDialogActivity this$0, final InterfaceC0107a interfaceC0107a) {
        Intrinsics.m19859f(this$0, "this$0");
        ViewCompat.animate(this$0.getWindow().getDecorView()).alpha(0.0f).setDuration(200L).withEndAction(new Runnable() { // from class: A3.d
            @Override // java.lang.Runnable
            public final void run() {
                AbstractDialogActivity.m11958K(this.f93e, interfaceC0107a);
            }
        }).start();
    }

    /* JADX INFO: renamed from: K */
    public static final void m11958K(AbstractDialogActivity this$0, InterfaceC0107a interfaceC0107a) {
        Intrinsics.m19859f(this$0, "this$0");
        this$0.m11961F();
        if (interfaceC0107a != null) {
            interfaceC0107a.invoke();
        }
    }

    /* JADX INFO: renamed from: c0 */
    public static final void m11959c0(AbstractDialogActivity this$0) {
        Intrinsics.m19859f(this$0, "this$0");
        if (this$0.m11968T()) {
            return;
        }
        f10860x.warn("Dialog inflater isn't configured within timeout, opening anyway: name='" + this$0.m11965O().getDialogName() + "'");
        this$0.m11969U();
    }

    /* JADX INFO: renamed from: u */
    private final Bus m11960u() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: renamed from: F */
    public final void m11961F() {
        m11970V();
        try {
            finishAfterTransition();
        } catch (Throwable th) {
            f10860x.warn("The exception caught while closing the dialog window", th);
        }
        overridePendingTransition(R.anim.fade_in, 0);
    }

    /* JADX INFO: renamed from: G */
    public final void m11962G(final long animationDuration, final InterfaceC0107a<Unit> invokeOnDismiss) {
        runOnUiThread(new Runnable() { // from class: A3.a
            @Override // java.lang.Runnable
            public final void run() {
                AbstractDialogActivity.m11956I(this.f87e, invokeOnDismiss, animationDuration);
            }
        });
    }

    /* JADX INFO: renamed from: L */
    public final DialogLaunchGuard m11963L() {
        return (DialogLaunchGuard) this.dialogLaunchGuard.getValue();
    }

    /* JADX INFO: renamed from: M */
    public final ViewGroup m11964M() {
        ViewGroup viewGroup = this.dialogLayout;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.m19876w("dialogLayout");
        return null;
    }

    @LayoutRes
    /* JADX INFO: renamed from: N */
    public abstract int mo11944N();

    /* JADX INFO: renamed from: O */
    public final VM m11965O() {
        return (VM) this.viewModel.getValue();
    }

    /* JADX INFO: renamed from: P */
    public abstract void mo11945P();

    /* JADX INFO: renamed from: Q */
    public final void m11966Q() {
        View currentFocus;
        Object systemService = getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager == null || (currentFocus = getCurrentFocus()) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
    }

    /* JADX INFO: renamed from: R */
    public final void m11967R(boolean hideNotificationPanel) {
        if (hideNotificationPanel) {
            Window window = getWindow();
            window.clearFlags(AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(0);
            window.getDecorView().setSystemUiVisibility(4);
            window.setFlags(1024, 1024);
            requestWindowFeature(1);
        }
    }

    /* JADX INFO: renamed from: S */
    public abstract void mo11946S();

    /* JADX INFO: renamed from: T */
    public final boolean m11968T() {
        if (m11965O().getDismissStarted()) {
            return true;
        }
        if (!m11965O().mo2413i() || !m11965O().mo2412h()) {
            return false;
        }
        m11969U();
        return true;
    }

    /* JADX INFO: renamed from: U */
    public final void m11969U() {
        m11974a0();
        m11967R(m11965O().mo2407c());
        setContentView(mo11944N());
        View viewFindViewById = findViewById(C6505e.f17060z);
        Intrinsics.m19858e(viewFindViewById, "findViewById(...)");
        m11971W((ViewGroup) viewFindViewById);
        mo11946S();
        ActionBar actionBar = getActionBar();
        if (actionBar != null) {
            actionBar.hide();
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m11970V() {
        if (getIntent().hasExtra("dialog_source_view_hash")) {
            m11963L().m26344b(Integer.valueOf(getIntent().getIntExtra("dialog_source_view_hash", 0)));
            getIntent().removeExtra("dialog_source_view_hash");
        }
    }

    /* JADX INFO: renamed from: W */
    public final void m11971W(ViewGroup viewGroup) {
        Intrinsics.m19859f(viewGroup, "<set-?>");
        this.dialogLayout = viewGroup;
    }

    /* JADX INFO: renamed from: X */
    public final boolean m11972X() {
        TypedValue typedValue = new TypedValue();
        Intent intent = getIntent();
        Integer numValueOf = intent != null ? Integer.valueOf(intent.getIntExtra("dialog_theme", 0)) : null;
        if (numValueOf != null && numValueOf.intValue() != 0) {
            return m11973Y(numValueOf.intValue());
        }
        Resources.Theme theme = getApplicationContext().getTheme();
        int i9 = f10861y;
        if (theme.resolveAttribute(i9, typedValue, true)) {
            return m11973Y(typedValue.data);
        }
        f10860x.warn("Can't resolve the " + i9 + " attribute, finish and return");
        return false;
    }

    /* JADX INFO: renamed from: Y */
    public final boolean m11973Y(int resId) {
        setTheme(resId);
        int iM288a = ResourceExtensions.m288a(this, C6502b.f16930L);
        if (iM288a == 0 || !DynamicColors.isDynamicColorAvailable()) {
            return true;
        }
        DynamicColors.applyToActivityIfAvailable(this, new DynamicColorsOptions.Builder().setThemeOverlay(iM288a).build());
        return true;
    }

    /* JADX INFO: renamed from: Z */
    public abstract boolean mo11947Z(Intent intent);

    /* JADX INFO: renamed from: a0 */
    public final void m11974a0() {
        if (this.subscriptions.isEmpty()) {
            return;
        }
        Bus.a.m23025b(m11960u(), this.subscriptions, false, 2, null);
    }

    /* JADX INFO: renamed from: b0 */
    public final void m11975b0() {
        View decorView;
        if (m11968T()) {
            return;
        }
        this.subscriptions.add(m11960u().mo23021c(Reflection.m19809b(DialogViewModel.class), true, true, true, new f(this)));
        this.subscriptions.add(m11960u().mo23021c(Reflection.m19809b(DialogViewModel7.class), true, true, true, new g(this)));
        this.subscriptions.add(m11960u().mo23021c(Reflection.m19809b(SceneDialogViewModel.class), true, true, true, new h(this)));
        Window window = getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.postDelayed(new Runnable() { // from class: A3.b
            @Override // java.lang.Runnable
            public final void run() {
                AbstractDialogActivity.m11959c0(this.f90e);
            }
        }, 5000L);
    }

    public abstract void dismiss();

    @Override // p148Q3.SymbioticActivity
    /* JADX INFO: renamed from: k */
    public void mo5421k(Bundle savedInstanceState) {
        super.mo5421k(savedInstanceState);
        OnBackPressedDispatcher onBackPressedDispatcher = getOnBackPressedDispatcher();
        Intrinsics.m19858e(onBackPressedDispatcher, "<get-onBackPressedDispatcher>(...)");
        OnBackPressedDispatcher4.addCallback$default(onBackPressedDispatcher, this, false, new b(this), 2, null);
        if (!m11972X()) {
            finish();
            return;
        }
        if (m11965O().getDismissStarted()) {
            finish();
            Unit unit = Unit.f18551a;
            f10860x.debug("Close dialog since it has been recreated right after dismissing");
            return;
        }
        Intent intent = getIntent();
        Intrinsics.m19858e(intent, "getIntent(...)");
        if (!mo11947Z(intent)) {
            finish();
            Unit unit2 = Unit.f18551a;
            f10860x.warn("Failed to set up DialogViewModel");
            return;
        }
        f10860x.debug("Opening the '" + m11965O().getDialogName() + "' dialog");
        m11975b0();
    }

    @Override // p148Q3.SymbioticActivity
    /* JADX INFO: renamed from: m */
    public void mo5423m() {
        super.mo5423m();
        try {
            m11965O().mo2409e();
        } catch (ClassCastException e9) {
            f10860x.error("Failed to cast dialog type in the onPause callback", e9);
        }
    }

    @Override // p148Q3.SymbioticActivity
    /* JADX INFO: renamed from: o */
    public void mo5425o() {
        super.mo5425o();
        try {
            m11965O().mo2411g();
        } catch (ClassCastException e9) {
            f10860x.error("Failed to cast dialog type in the onResume callback", e9);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.p515activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        try {
            m11965O().mo2408d();
        } catch (ClassCastException e9) {
            f10860x.error("Failed to cast dialog type in the onActivityResult callback", e9);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (isFinishing()) {
            m11970V();
        }
        m11974a0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.FragmentActivity, androidx.p515activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.m19859f(permissions, "permissions");
        Intrinsics.m19859f(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        FileManagerWrapper fileManagerWrapperM10252a = FileManagerWrapper.INSTANCE.m10252a(requestCode);
        if (fileManagerWrapperM10252a != null) {
            DialogInterface dialogInterface = this instanceof DialogInterface ? (DialogInterface) this : null;
            if (dialogInterface == null) {
                f10860x.error("Failed to cast dialog type in the onRequestPermissionsResult callback");
                return;
            } else {
                ActivityExtensions.m12036b(this, fileManagerWrapperM10252a.getManifestValue(), grantResults, new c(this, dialogInterface, fileManagerWrapperM10252a));
                return;
            }
        }
        f10860x.error("Unknown request code " + requestCode + " received in the onRequestPermissionsResult callback");
    }

    @Override // p148Q3.SymbioticActivity
    /* JADX INFO: renamed from: v, reason: from getter */
    public SymbioticActivity.EdgeToEdgeParams getEdgeToEdgeParams() {
        return this.edgeToEdgeParams;
    }
}
