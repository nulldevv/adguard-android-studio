package com.adguard.mobile.multikit.common.p300ui.dsl.dialog.activity;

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
import androidx.p561activity.ComponentActivity;
import androidx.p561activity.OnBackPressedCallback;
import androidx.p561activity.OnBackPressedDispatcher;
import androidx.p561activity.OnBackPressedDispatcher4;
import com.adguard.mobile.multikit.common.p300ui.dsl.dialog.activity.AbstractDialogActivity;
import com.adguard.mobile.multikit.common.p300ui.extension.ActivityExtensions;
import com.google.android.material.color.DynamicColors;
import com.google.android.material.color.DynamicColorsOptions;
import java.util.ArrayList;
import java.util.List;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p195T4.SymbioticActivity;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p343g5.FileManagerWrapper;
import p363i3.C8495b;
import p363i3.C8499f;
import p407m3.Bus;
import p440p3.Subscription2;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p538y3.ResourceExtensions;
import p539y4.DialogInterface;
import p539y4.DialogLaunchGuard;
import p539y4.RequestResult3;
import p555I4.AbstractDialogViewModel;
import p555I4.DialogViewModel;
import p555I4.DialogViewModel7;
import p555I4.SceneDialogViewModel;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractDialogActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u000b\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000 `*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u0001*\u000e\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u0005:\u0001aB!\u0012\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u0012J\u000f\u0010\u001b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u0015J\u000f\u0010\u001c\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u0012J\u000f\u0010\u001d\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001d\u0010\u0012J\u000f\u0010\u001e\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001e\u0010\u0012J\u0019\u0010!\u001a\u00020\u000e2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0014¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000eH\u0014¢\u0006\u0004\b#\u0010\u0012J)\u0010(\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\u00162\b\u0010'\u001a\u0004\u0018\u00010&H\u0014¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u000eH\u0014¢\u0006\u0004\b*\u0010\u0012J\u000f\u0010+\u001a\u00020\u000eH\u0014¢\u0006\u0004\b+\u0010\u0012J/\u00101\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00162\u000e\u0010.\u001a\n\u0012\u0006\b\u0001\u0012\u00020-0,2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u000eH$¢\u0006\u0004\b3\u0010\u0012J\u000f\u00104\u001a\u00020\u000eH$¢\u0006\u0004\b4\u0010\u0012J\u0017\u00106\u001a\u00020\f2\u0006\u00105\u001a\u00020&H$¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u000eH$¢\u0006\u0004\b8\u0010\u0012J\u000f\u00109\u001a\u00020\u0016H%¢\u0006\u0004\b9\u0010:J+\u0010?\u001a\u00020\u000e2\b\b\u0002\u0010<\u001a\u00020;2\u0010\b\u0002\u0010>\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010=H\u0004¢\u0006\u0004\b?\u0010@R\u001b\u0010E\u001a\u00028\u00018DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\"\u0010L\u001a\u00020F8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b!\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u00020N0M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u001b\u0010U\u001a\u00020R8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010B\u001a\u0004\bS\u0010TR\u001b\u0010Z\u001a\u00020V8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010B\u001a\u0004\bX\u0010YR\u001a\u0010_\u001a\u00020[8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b#\u0010\\\u001a\u0004\b]\u0010^¨\u0006b"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;", "Ly4/d;", "D", "LI4/a;", "VM", "LT4/d;", "Lkotlin/Function1;", "Landroidx/activity/ComponentActivity;", "Le7/g;", "lazyViewModel", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "hideNotificationPanel", "Le7/E;", "Z", "(Z)V", "N", "()V", "d0", "f0", "()Z", "", "resId", "g0", "(I)Z", "j0", "b0", "c0", "i0", "Y", "Landroid/os/Bundle;", "savedInstanceState", "r", "(Landroid/os/Bundle;)V", "v", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "t", "onDestroy", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "X", "dismiss", "intent", "h0", "(Landroid/content/Intent;)Z", "a0", "V", "()I", "", "animationDuration", "Lkotlin/Function0;", "invokeOnDismiss", "O", "(JLt7/a;)V", "q", "Le7/g;", "W", "()LI4/a;", "viewModel", "Landroid/view/ViewGroup;", "Landroid/view/ViewGroup;", "U", "()Landroid/view/ViewGroup;", "e0", "(Landroid/view/ViewGroup;)V", "dialogLayout", "", "Lp3/a;", "s", "Ljava/util/List;", "subscriptions", "Lm3/e;", "B", "()Lm3/e;", "bus", "Ly4/e;", "u", "T", "()Ly4/e;", "dialogLaunchGuard", "LT4/d$a;", "LT4/d$a;", "C", "()LT4/d$a;", "edgeToEdgeParams", "w", "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class AbstractDialogActivity<D extends DialogInterface<D>, VM extends AbstractDialogViewModel<D>> extends SymbioticActivity {

    /* JADX INFO: renamed from: x */
    public static final AsyncLoggerDecorator f25179x = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(AbstractDialogActivity.class)));

    /* JADX INFO: renamed from: y */
    @AttrRes
    public static final int f25180y = C8495b.f33086P;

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
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u0002*\u00020\u0004H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"Ly4/d;", "D", "LI4/a;", "VM", "Landroidx/activity/OnBackPressedCallback;", "Le7/E;", "a", "(Landroidx/activity/OnBackPressedCallback;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<OnBackPressedCallback, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractDialogActivity<D, VM> f25187e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractDialogActivity<D, VM> abstractDialogActivity) {
            super(1);
            this.f25187e = abstractDialogActivity;
        }

        /* JADX INFO: renamed from: a */
        public final void m23910a(OnBackPressedCallback addCallback) {
            Intrinsics3.m34267g(addCallback, "$this$addCallback");
            AbstractDialogActivity<D, VM> abstractDialogActivity = this.f25187e;
            if (abstractDialogActivity.dialogLayout != null) {
                abstractDialogActivity.mo23876X();
            } else {
                abstractDialogActivity.dismiss();
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OnBackPressedCallback onBackPressedCallback) {
            m23910a(onBackPressedCallback);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a$c */
    /* JADX INFO: compiled from: AbstractDialogActivity.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m34209d2 = {"Ly4/d;", "D", "LI4/a;", "VM", "Ly4/o;", "requestResult", "Le7/E;", "a", "(Ly4/o;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<RequestResult3, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractDialogActivity<D, VM> f25188e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ D f25189i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ FileManagerWrapper.a f25190j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractDialogActivity<D, VM> abstractDialogActivity, D d10, FileManagerWrapper.a aVar) {
            super(1);
            this.f25188e = abstractDialogActivity;
            this.f25189i = d10;
            this.f25190j = aVar;
        }

        /* JADX INFO: renamed from: a */
        public final void m23911a(RequestResult3 requestResult) {
            Intrinsics3.m34267g(requestResult, "requestResult");
            DialogInterface.e eVarMo6279f = this.f25188e.m23899W().mo6279f();
            if (eVarMo6279f != null) {
                eVarMo6279f.mo12848a(this.f25189i, this.f25190j, requestResult);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(RequestResult3 requestResult3) {
            m23911a(requestResult3);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a$d */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f25191e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(0);
            this.f25191e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f25191e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a$e */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<DialogLaunchGuard> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f25192e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str) {
            super(0);
            this.f25192e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, y4.e] */
        @Override // p488t7.InterfaceC10177a
        public final DialogLaunchGuard invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(DialogLaunchGuard.class), this.f25192e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a$f */
    /* JADX INFO: compiled from: AbstractDialogActivity.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m34209d2 = {"Ly4/d;", "D", "LI4/a;", "VM", "LI4/b;", "it", "Le7/E;", "a", "(LI4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<DialogViewModel, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractDialogActivity<D, VM> f25193e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(AbstractDialogActivity<D, VM> abstractDialogActivity) {
            super(1);
            this.f25193e = abstractDialogActivity;
        }

        /* JADX INFO: renamed from: a */
        public final void m23912a(DialogViewModel it) {
            Intrinsics3.m34267g(it, "it");
            this.f25193e.m23902b0();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DialogViewModel dialogViewModel) {
            m23912a(dialogViewModel);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a$g */
    /* JADX INFO: compiled from: AbstractDialogActivity.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m34209d2 = {"Ly4/d;", "D", "LI4/a;", "VM", "LI4/m;", "it", "Le7/E;", "a", "(LI4/m;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<DialogViewModel7, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractDialogActivity<D, VM> f25194e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(AbstractDialogActivity<D, VM> abstractDialogActivity) {
            super(1);
            this.f25194e = abstractDialogActivity;
        }

        /* JADX INFO: renamed from: a */
        public final void m23913a(DialogViewModel7 it) {
            Intrinsics3.m34267g(it, "it");
            this.f25194e.m23902b0();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DialogViewModel7 dialogViewModel7) {
            m23913a(dialogViewModel7);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a$h */
    /* JADX INFO: compiled from: AbstractDialogActivity.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m34209d2 = {"Ly4/d;", "D", "LI4/a;", "VM", "LI4/h;", "it", "Le7/E;", "a", "(LI4/h;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements Function1<SceneDialogViewModel, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractDialogActivity<D, VM> f25195e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(AbstractDialogActivity<D, VM> abstractDialogActivity) {
            super(1);
            this.f25195e = abstractDialogActivity;
        }

        /* JADX INFO: renamed from: a */
        public final void m23914a(SceneDialogViewModel it) {
            Intrinsics3.m34267g(it, "it");
            this.f25195e.m23902b0();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SceneDialogViewModel sceneDialogViewModel) {
            m23914a(sceneDialogViewModel);
            return Unit.f31232a;
        }
    }

    public AbstractDialogActivity(Function1<? super ComponentActivity, ? extends Lazy5<? extends VM>> lazyViewModel) {
        Intrinsics3.m34267g(lazyViewModel, "lazyViewModel");
        this.viewModel = lazyViewModel.invoke(this);
        this.subscriptions = new ArrayList();
        DI di = DI.f41138a;
        this.bus = LazyJVM.m27662b(new d(null));
        this.dialogLaunchGuard = LazyJVM.m27662b(new e(null));
        this.edgeToEdgeParams = new SymbioticActivity.EdgeToEdgeParams(false, false, false, false, false, true, 31, null);
    }

    /* JADX INFO: renamed from: B */
    private final Bus m23884B() {
        return (Bus) this.bus.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: P */
    public static /* synthetic */ void m23890P(AbstractDialogActivity abstractDialogActivity, long j10, InterfaceC10177a interfaceC10177a, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dismissInternal");
        }
        if ((i10 & 1) != 0) {
            j10 = 300;
        }
        if ((i10 & 2) != 0) {
            interfaceC10177a = null;
        }
        abstractDialogActivity.m23896O(j10, interfaceC10177a);
    }

    /* JADX INFO: renamed from: Q */
    public static final void m23891Q(final AbstractDialogActivity this$0, final InterfaceC10177a interfaceC10177a, long j10) {
        Intrinsics3.m34267g(this$0, "this$0");
        if (this$0.m23899W().getDismissStarted()) {
            return;
        }
        if (this$0.dialogLayout == null) {
            this$0.m23899W().m6284k(true);
            this$0.m23908i0();
            this$0.m23895N();
            if (interfaceC10177a != null) {
                interfaceC10177a.invoke();
                return;
            }
            return;
        }
        f25179x.debug("Dismissing the '" + this$0.m23899W().getDialogName() + "' dialog");
        this$0.m23899W().m6284k(true);
        this$0.m23900Y();
        ViewCompat.animate(this$0.m23898U()).translationY((float) this$0.m23898U().getHeight()).setDuration(j10).withEndAction(new Runnable() { // from class: z4.b
            @Override // java.lang.Runnable
            public final void run() {
                AbstractDialogActivity.m23892R(this.f42359e, interfaceC10177a);
            }
        }).start();
    }

    /* JADX INFO: renamed from: R */
    public static final void m23892R(final AbstractDialogActivity this$0, final InterfaceC10177a interfaceC10177a) {
        Intrinsics3.m34267g(this$0, "this$0");
        ViewCompat.animate(this$0.getWindow().getDecorView()).alpha(0.0f).setDuration(200L).withEndAction(new Runnable() { // from class: z4.d
            @Override // java.lang.Runnable
            public final void run() {
                AbstractDialogActivity.m23893S(this.f42362e, interfaceC10177a);
            }
        }).start();
    }

    /* JADX INFO: renamed from: S */
    public static final void m23893S(AbstractDialogActivity this$0, InterfaceC10177a interfaceC10177a) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m23895N();
        if (interfaceC10177a != null) {
            interfaceC10177a.invoke();
        }
    }

    /* JADX INFO: renamed from: k0 */
    public static final void m23894k0(AbstractDialogActivity this$0) {
        Intrinsics3.m34267g(this$0, "this$0");
        if (this$0.m23902b0()) {
            return;
        }
        f25179x.warn("Dialog inflater isn't configured within timeout, opening anyway: name='" + this$0.m23899W().getDialogName() + "'");
        this$0.m23903c0();
    }

    @Override // p195T4.SymbioticActivity
    /* JADX INFO: renamed from: C, reason: from getter */
    public SymbioticActivity.EdgeToEdgeParams getEdgeToEdgeParams() {
        return this.edgeToEdgeParams;
    }

    /* JADX INFO: renamed from: N */
    public final void m23895N() {
        m23904d0();
        try {
            finishAfterTransition();
        } catch (Throwable th) {
            f25179x.warn("The exception caught while closing the dialog window", th);
        }
        overridePendingTransition(R.anim.fade_in, 0);
    }

    /* JADX INFO: renamed from: O */
    public final void m23896O(final long animationDuration, final InterfaceC10177a<Unit> invokeOnDismiss) {
        runOnUiThread(new Runnable() { // from class: z4.a
            @Override // java.lang.Runnable
            public final void run() {
                AbstractDialogActivity.m23891Q(this.f42356e, invokeOnDismiss, animationDuration);
            }
        });
    }

    /* JADX INFO: renamed from: T */
    public final DialogLaunchGuard m23897T() {
        return (DialogLaunchGuard) this.dialogLaunchGuard.getValue();
    }

    /* JADX INFO: renamed from: U */
    public final ViewGroup m23898U() {
        ViewGroup viewGroup = this.dialogLayout;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics3.m34284x("dialogLayout");
        return null;
    }

    @LayoutRes
    /* JADX INFO: renamed from: V */
    public abstract int mo23875V();

    /* JADX INFO: renamed from: W */
    public final VM m23899W() {
        return (VM) this.viewModel.getValue();
    }

    /* JADX INFO: renamed from: X */
    public abstract void mo23876X();

    /* JADX INFO: renamed from: Y */
    public final void m23900Y() {
        View currentFocus;
        Object systemService = getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager == null || (currentFocus = getCurrentFocus()) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
    }

    /* JADX INFO: renamed from: Z */
    public final void m23901Z(boolean hideNotificationPanel) {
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

    /* JADX INFO: renamed from: a0 */
    public abstract void mo23877a0();

    /* JADX INFO: renamed from: b0 */
    public final boolean m23902b0() {
        if (m23899W().getDismissStarted()) {
            return true;
        }
        if (!m23899W().mo6282i() || !m23899W().mo6281h()) {
            return false;
        }
        m23903c0();
        return true;
    }

    /* JADX INFO: renamed from: c0 */
    public final void m23903c0() {
        m23908i0();
        m23901Z(m23899W().mo6276c());
        setContentView(mo23875V());
        View viewFindViewById = findViewById(C8499f.f33190A);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        m23905e0((ViewGroup) viewFindViewById);
        mo23877a0();
        ActionBar actionBar = getActionBar();
        if (actionBar != null) {
            actionBar.hide();
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final void m23904d0() {
        if (getIntent().hasExtra("dialog_source_view_hash")) {
            m23897T().m40398b(Integer.valueOf(getIntent().getIntExtra("dialog_source_view_hash", 0)));
            getIntent().removeExtra("dialog_source_view_hash");
        }
    }

    public abstract void dismiss();

    /* JADX INFO: renamed from: e0 */
    public final void m23905e0(ViewGroup viewGroup) {
        Intrinsics3.m34267g(viewGroup, "<set-?>");
        this.dialogLayout = viewGroup;
    }

    /* JADX INFO: renamed from: f0 */
    public final boolean m23906f0() {
        TypedValue typedValue = new TypedValue();
        Intent intent = getIntent();
        Integer numValueOf = intent != null ? Integer.valueOf(intent.getIntExtra("dialog_theme", 0)) : null;
        if (numValueOf != null && numValueOf.intValue() != 0) {
            return m23907g0(numValueOf.intValue());
        }
        Resources.Theme theme = getApplicationContext().getTheme();
        int i10 = f25180y;
        if (theme.resolveAttribute(i10, typedValue, true)) {
            return m23907g0(typedValue.data);
        }
        f25179x.warn("Can't resolve the " + i10 + " attribute, finish and return");
        return false;
    }

    /* JADX INFO: renamed from: g0 */
    public final boolean m23907g0(int resId) {
        setTheme(resId);
        int iM40382a = ResourceExtensions.m40382a(this, C8495b.f33088Q);
        if (iM40382a == 0 || !DynamicColors.isDynamicColorAvailable()) {
            return true;
        }
        DynamicColors.applyToActivityIfAvailable(this, new DynamicColorsOptions.Builder().setThemeOverlay(iM40382a).build());
        return true;
    }

    /* JADX INFO: renamed from: h0 */
    public abstract boolean mo23878h0(Intent intent);

    /* JADX INFO: renamed from: i0 */
    public final void m23908i0() {
        if (this.subscriptions.isEmpty()) {
            return;
        }
        Bus.a.m35008c(m23884B(), this.subscriptions, false, 2, null);
    }

    /* JADX INFO: renamed from: j0 */
    public final void m23909j0() {
        View decorView;
        if (m23902b0()) {
            return;
        }
        this.subscriptions.add(m23884B().mo35002b(Reflection.m34216b(DialogViewModel.class), true, true, true, new f(this)));
        this.subscriptions.add(m23884B().mo35002b(Reflection.m34216b(DialogViewModel7.class), true, true, true, new g(this)));
        this.subscriptions.add(m23884B().mo35002b(Reflection.m34216b(SceneDialogViewModel.class), true, true, true, new h(this)));
        Window window = getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.postDelayed(new Runnable() { // from class: z4.c
            @Override // java.lang.Runnable
            public final void run() {
                AbstractDialogActivity.m23894k0(this.f42361e);
            }
        }, 5000L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.FragmentActivity, androidx.p561activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        try {
            DialogInterface.a aVarMo6277d = m23899W().mo6277d();
            if (aVarMo6277d != null) {
                Intrinsics3.m34265e(this, "null cannot be cast to non-null type D of com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity");
                aVarMo6277d.mo12847a(requestCode, resultCode, data, this, (DialogInterface) this);
            }
        } catch (ClassCastException e10) {
            f25179x.error("Failed to cast dialog type in the onActivityResult callback", e10);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (isFinishing()) {
            m23904d0();
        }
        m23908i0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.FragmentActivity, androidx.p561activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics3.m34267g(permissions, "permissions");
        Intrinsics3.m34267g(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        FileManagerWrapper.a aVarM29012a = FileManagerWrapper.a.INSTANCE.m29012a(requestCode);
        if (aVarM29012a != null) {
            DialogInterface dialogInterface = this instanceof DialogInterface ? (DialogInterface) this : null;
            if (dialogInterface == null) {
                f25179x.error("Failed to cast dialog type in the onRequestPermissionsResult callback");
                return;
            } else {
                ActivityExtensions.m23974b(this, aVarM29012a.getManifestValue(), grantResults, new c(this, dialogInterface, aVarM29012a));
                return;
            }
        }
        f25179x.error("Unknown request code " + requestCode + " received in the onRequestPermissionsResult callback");
    }

    @Override // p195T4.SymbioticActivity
    /* JADX INFO: renamed from: r */
    public void mo11517r(Bundle savedInstanceState) {
        super.mo11517r(savedInstanceState);
        OnBackPressedDispatcher onBackPressedDispatcher = getOnBackPressedDispatcher();
        Intrinsics3.m34266f(onBackPressedDispatcher, "<get-onBackPressedDispatcher>(...)");
        OnBackPressedDispatcher4.addCallback$default(onBackPressedDispatcher, this, false, new b(this), 2, null);
        if (!m23906f0()) {
            finish();
            return;
        }
        if (m23899W().getDismissStarted()) {
            finish();
            Unit unit = Unit.f31232a;
            f25179x.debug("Close dialog since it has been recreated right after dismissing");
            return;
        }
        Intent intent = getIntent();
        Intrinsics3.m34266f(intent, "getIntent(...)");
        if (!mo23878h0(intent)) {
            finish();
            Unit unit2 = Unit.f31232a;
            f25179x.warn("Failed to set up DialogViewModel");
            return;
        }
        f25179x.debug("Opening the '" + m23899W().getDialogName() + "' dialog");
        m23909j0();
    }

    @Override // p195T4.SymbioticActivity
    /* JADX INFO: renamed from: t */
    public void mo11519t() {
        super.mo11519t();
        try {
            m23899W().mo6278e();
        } catch (ClassCastException e10) {
            f25179x.error("Failed to cast dialog type in the onPause callback", e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p195T4.SymbioticActivity
    /* JADX INFO: renamed from: v */
    public void mo11521v() {
        super.mo11521v();
        try {
            DialogInterface.f fVarMo6280g = m23899W().mo6280g();
            if (fVarMo6280g != null) {
                Intrinsics3.m34265e(this, "null cannot be cast to non-null type D of com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity");
                fVarMo6280g.mo700a((DialogInterface) this);
            }
        } catch (ClassCastException e10) {
            f25179x.error("Failed to cast dialog type in the onResume callback", e10);
        }
    }
}
