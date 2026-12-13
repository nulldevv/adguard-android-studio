package p211X3;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.core.content.ContextCompat;
import ch.qos.logback.core.CoreConstants;
import com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructITIBB;
import com.google.android.material.snackbar.Snackbar;
import p012B2.ResourceExtensions;
import p012B2.StyleExtensions;
import p016B6.InterfaceC0107a;
import p211X3.DefaultSnackBuilder;
import p220Y3.DefaultSnackbarWrapper;
import p362l2.C6502b;
import p362l2.C6506f;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: X3.e, reason: use source file name */
/* JADX INFO: compiled from: DefaultSnackBuilder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000*\u0010\b\u0000\u0010\u0001 \u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0005B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00028\u00002\b\b\u0001\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0001\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0001\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR$\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0019\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010)\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010&R$\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0019\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010\"R\u0018\u0010.\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010-R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001cR\u0016\u0010/\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0001\u0010\u001cR\u001e\u00103\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00106\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00107\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0013\u00105¨\u00068"}, m19802d2 = {"LX3/e;", "B", "LX3/b;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIBB;", "LY3/a;", "LX3/h;", "Landroid/view/View;", "rootView", "<init>", "(Landroid/view/View;)V", "", "iconId", "", "startAnimation", "A", "(IZ)LX3/e;", "Lcom/google/android/material/snackbar/Snackbar;", "snackbar", "contentView", "E", "(Lcom/google/android/material/snackbar/Snackbar;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIBB;)LY3/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "z", "(Landroid/content/Context;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIBB;", "Lm6/E;", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIBB;Lcom/google/android/material/snackbar/Snackbar;)V", "t", "Z", "actionAllCaps", "u", "action2AllCaps", "Lkotlin/Function1;", "v", "Lkotlin/jvm/functions/Function1;", "actionLambda", "", "w", "Ljava/lang/CharSequence;", "actionText", "x", "action2Text", "y", "action2Lambda", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/drawable/Drawable;", "icon", "addCloseIcon", "Lkotlin/Function0;", "C", "LB6/a;", "onClose", "D", "I", "actionTextColor", "action2TextColor", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class DefaultSnackBuilder<B extends DefaultSnackBuilder<? extends B>> extends AbstractSnackBuilder<B, ConstructITIBB, DefaultSnackbarWrapper> implements SnackMessageBuilder<B, DefaultSnackbarWrapper> {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public boolean startAnimation;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public boolean addCloseIcon;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public InterfaceC0107a<Unit> onClose;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @ColorRes
    public int actionTextColor;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @ColorRes
    public int action2TextColor;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public boolean actionAllCaps;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public boolean action2AllCaps;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public Function1<? super View, Unit> actionLambda;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public CharSequence actionText;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public CharSequence action2Text;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public Function1<? super View, Unit> action2Lambda;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public Drawable icon;

    /* JADX INFO: renamed from: X3.e$a */
    /* JADX INFO: compiled from: DefaultSnackBuilder.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\u0010\b\u0000\u0010\u0001 \u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LX3/e;", "B", "Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DefaultSnackBuilder<B> f6282e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Snackbar f6283i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(DefaultSnackBuilder<? extends B> defaultSnackBuilder, Snackbar snackbar) {
            super(0);
            this.f6282e = defaultSnackBuilder;
            this.f6283i = snackbar;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            InterfaceC0107a interfaceC0107a = this.f6282e.onClose;
            if (interfaceC0107a != null) {
                interfaceC0107a.invoke();
            }
            this.f6283i.dismiss();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultSnackBuilder(View rootView) {
        super(rootView, C6502b.f16934P);
        Intrinsics.m19859f(rootView, "rootView");
        this.addCloseIcon = true;
        Context context = rootView.getContext();
        Intrinsics.m19858e(context, "getContext(...)");
        this.actionTextColor = ResourceExtensions.m288a(StyleExtensions.m297c(context, C6502b.f16934P), C6502b.f16972n0);
        Context context2 = rootView.getContext();
        Intrinsics.m19858e(context2, "getContext(...)");
        this.action2TextColor = ResourceExtensions.m288a(StyleExtensions.m297c(context2, C6502b.f16934P), C6502b.f16980r0);
    }

    /* JADX INFO: renamed from: C */
    public static final void m7533C(DefaultSnackBuilder this$0, Snackbar snackbar, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(snackbar, "$snackbar");
        Function1<? super View, Unit> function1 = this$0.actionLambda;
        if (function1 != null) {
            Intrinsics.m19856c(view);
            function1.invoke(view);
        }
        snackbar.dismiss();
    }

    /* JADX INFO: renamed from: D */
    public static final void m7534D(DefaultSnackBuilder this$0, Snackbar snackbar, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(snackbar, "$snackbar");
        Function1<? super View, Unit> function1 = this$0.action2Lambda;
        if (function1 != null) {
            Intrinsics.m19856c(view);
            function1.invoke(view);
        }
        snackbar.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p211X3.SnackMessageBuilder
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public B mo7541a(@DrawableRes int iconId, boolean startAnimation) {
        if (iconId != 0) {
            Context context = getRootView().getContext();
            Intrinsics.m19858e(context, "getContext(...)");
            this.icon = ContextCompat.getDrawable(StyleExtensions.m295a(context, C6502b.f16934P), iconId);
            this.startAnimation = startAnimation;
        }
        Intrinsics.m19857d(this, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.DefaultSnackBuilder");
        return this;
    }

    @Override // p211X3.AbstractSnackBuilder
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public void mo7527s(ConstructITIBB contentView, final Snackbar snackbar) {
        Intrinsics.m19859f(contentView, "contentView");
        Intrinsics.m19859f(snackbar, "snackbar");
        CharSequence charSequence = this.actionText;
        if (charSequence != null) {
            contentView.setFirstBottomButtonText(charSequence);
            contentView.setFirstBottomButtonTextAllCaps(this.actionAllCaps);
            contentView.m12215k();
            contentView.setFirstBottomButtonClickListener(new View.OnClickListener() { // from class: X3.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DefaultSnackBuilder.m7533C(this.f6266e, snackbar, view);
                }
            });
            int i9 = this.actionTextColor;
            if (i9 != 0) {
                contentView.setFirstBottomButtonTextColor(i9);
            }
        }
        CharSequence charSequence2 = this.action2Text;
        if (charSequence2 != null) {
            contentView.setSecondBottomButtonText(charSequence2);
            contentView.setSecondBottomButtonTextAllCaps(this.action2AllCaps);
            contentView.m12216l();
            contentView.setSecondBottomButtonClickListener(new View.OnClickListener() { // from class: X3.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DefaultSnackBuilder.m7534D(this.f6268e, snackbar, view);
                }
            });
            int i10 = this.action2TextColor;
            if (i10 != 0) {
                contentView.setSecondBottomButtonTextColor(i10);
            }
        }
        if (this.addCloseIcon) {
            contentView.setEndIconVisibility(0);
            contentView.setEndIconClickListener(new a(this, snackbar));
        } else {
            contentView.setEndIconVisibility(8);
        }
        Drawable drawable = this.icon;
        if (drawable != null) {
            contentView.mo12176b(drawable, this.startAnimation);
        }
    }

    @Override // p211X3.AbstractSnackBuilder
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public DefaultSnackbarWrapper mo7530v(Snackbar snackbar, ConstructITIBB contentView) {
        Intrinsics.m19859f(snackbar, "snackbar");
        return new DefaultSnackbarWrapper(snackbar);
    }

    @Override // p211X3.AbstractSnackBuilder
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public ConstructITIBB mo7522n(Context context) {
        Intrinsics.m19859f(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(C6506f.f17076d, (ViewGroup) null);
        Intrinsics.m19857d(viewInflate, "null cannot be cast to non-null type com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB");
        return (ConstructITIBB) viewInflate;
    }
}
