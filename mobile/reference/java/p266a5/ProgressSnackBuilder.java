package p266a5;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import ch.qos.logback.core.CoreConstants;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITIP;
import com.google.android.material.snackbar.Snackbar;
import p266a5.ProgressSnackBuilder;
import p281b5.ProgressSnackbarWrapper;
import p323e7.Unit;
import p363i3.C8495b;
import p363i3.C8500g;
import p442p5.StartImage;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: a5.g, reason: use source file name */
/* JADX INFO: compiled from: ProgressSnackBuilder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000*\u0010\b\u0000\u0010\u0001 \u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0005B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0001\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\n2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0001\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u0014¢\u0006\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, m34209d2 = {"La5/g;", "B", "La5/b;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIP;", "Lb5/b;", "", "Landroid/view/View;", "rootView", "<init>", "(Landroid/view/View;)V", "", "addCloseIcon", "Lkotlin/Function0;", "Le7/E;", "onClose", "(ZLt7/a;)La5/g;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "C", "(Landroid/content/Context;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIP;", "contentView", "Lcom/google/android/material/snackbar/Snackbar;", "snackbar", "D", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIP;Lcom/google/android/material/snackbar/Snackbar;)V", "E", "(Lcom/google/android/material/snackbar/Snackbar;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIP;)Lb5/b;", "Landroid/graphics/drawable/Drawable;", "t", "Landroid/graphics/drawable/Drawable;", "icon", "u", "Z", "v", "Lt7/a;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class ProgressSnackBuilder<B extends ProgressSnackBuilder<? extends B>> extends AbstractSnackBuilder<B, ConstructITIP, ProgressSnackbarWrapper> {

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public Drawable icon;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public boolean addCloseIcon;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public InterfaceC10177a<Unit> onClose;

    /* JADX INFO: renamed from: a5.g$a */
    /* JADX INFO: compiled from: ProgressSnackBuilder.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\u0010\b\u0000\u0010\u0001 \u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"La5/g;", "B", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ProgressSnackBuilder<B> f12920e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Snackbar f12921i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(ProgressSnackBuilder<? extends B> progressSnackBuilder, Snackbar snackbar) {
            super(0);
            this.f12920e = progressSnackBuilder;
            this.f12921i = snackbar;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            InterfaceC10177a interfaceC10177a = this.f12920e.onClose;
            if (interfaceC10177a != null) {
                interfaceC10177a.invoke();
            }
            this.f12921i.dismiss();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProgressSnackBuilder(View rootView) {
        super(rootView, C8495b.f33098V);
        Intrinsics3.m34267g(rootView, "rootView");
        this.addCloseIcon = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: B */
    public B m14388B(boolean addCloseIcon, InterfaceC10177a<Unit> onClose) {
        this.addCloseIcon = addCloseIcon;
        this.onClose = onClose;
        Intrinsics3.m34265e(this, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.ProgressSnackBuilder");
        return this;
    }

    @Override // p266a5.AbstractSnackBuilder
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public ConstructITIP mo14360p(Context context) {
        Intrinsics3.m34267g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(C8500g.f33292r, (ViewGroup) null);
        Intrinsics3.m34265e(viewInflate, "null cannot be cast to non-null type com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIP");
        return (ConstructITIP) viewInflate;
    }

    @Override // p266a5.AbstractSnackBuilder
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public void mo14368x(ConstructITIP contentView, Snackbar snackbar) {
        Intrinsics3.m34267g(contentView, "contentView");
        Intrinsics3.m34267g(snackbar, "snackbar");
        if (this.addCloseIcon) {
            contentView.setEndIconClickListener(new a(this, snackbar));
        } else {
            contentView.setEndIconVisibility(4);
        }
        Drawable drawable = this.icon;
        if (drawable != null) {
            StartImage.a.m37261b(contentView, drawable, false, 2, null);
        }
    }

    @Override // p266a5.AbstractSnackBuilder
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public ProgressSnackbarWrapper mo14370z(Snackbar snackbar, ConstructITIP contentView) {
        Intrinsics3.m34267g(snackbar, "snackbar");
        return new ProgressSnackbarWrapper(snackbar, contentView);
    }
}
