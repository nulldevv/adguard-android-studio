package p266a5;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;
import ch.qos.logback.core.CoreConstants;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITIBB;
import com.google.android.material.snackbar.Snackbar;
import p266a5.DefaultSnackBuilder;
import p281b5.DefaultSnackbarWrapper;
import p323e7.Unit;
import p363i3.C8495b;
import p363i3.C8500g;
import p488t7.InterfaceC10177a;
import p538y3.ResourceExtensions;
import p538y3.StyleExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: a5.e, reason: use source file name */
/* JADX INFO: compiled from: DefaultSnackBuilder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000*\u0010\b\u0000\u0010\u0001 \u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0005B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u00028\u00002\b\b\u0001\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0013\u001a\u00028\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0018\u001a\u00028\u00002\b\b\u0001\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001d\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\u00162\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\"\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\u0003H\u0014¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u00032\u0006\u0010%\u001a\u00020$H\u0014¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\r2\u0006\u0010!\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u001fH\u0014¢\u0006\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010.\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010+R$\u00101\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00105\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00103R$\u00107\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00100R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010+R\u0016\u0010\u001a\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0001\u0010+R\u001e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010?\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010(R\u0016\u0010@\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010(¨\u0006A"}, m34209d2 = {"La5/e;", "B", "La5/b;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIBB;", "Lb5/a;", "La5/j;", "Landroid/view/View;", "rootView", "<init>", "(Landroid/view/View;)V", "", "actionTextId", "Lkotlin/Function1;", "Le7/E;", "action", "D", "(ILkotlin/jvm/functions/Function1;)La5/e;", "", "actionText", "E", "(Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)La5/e;", "iconId", "", "startAnimation", "H", "(IZ)La5/e;", "addCloseIcon", "Lkotlin/Function0;", "onClose", "F", "(ZLt7/a;)La5/e;", "Lcom/google/android/material/snackbar/Snackbar;", "snackbar", "contentView", "L", "(Lcom/google/android/material/snackbar/Snackbar;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIBB;)Lb5/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "G", "(Landroid/content/Context;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIBB;", "I", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIBB;Lcom/google/android/material/snackbar/Snackbar;)V", "t", "Z", "actionAllCaps", "u", "action2AllCaps", "v", "Lkotlin/jvm/functions/Function1;", "actionLambda", "w", "Ljava/lang/CharSequence;", "x", "action2Text", "y", "action2Lambda", "Landroid/graphics/drawable/Drawable;", "z", "Landroid/graphics/drawable/Drawable;", "icon", "A", "C", "Lt7/a;", "actionTextColor", "action2TextColor", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class DefaultSnackBuilder<B extends DefaultSnackBuilder<? extends B>> extends AbstractSnackBuilder<B, ConstructITIBB, DefaultSnackbarWrapper> implements SnackMessageBuilder<B, DefaultSnackbarWrapper> {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public boolean startAnimation;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public boolean addCloseIcon;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public InterfaceC10177a<Unit> onClose;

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

    /* JADX INFO: renamed from: a5.e$a */
    /* JADX INFO: compiled from: DefaultSnackBuilder.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\u0010\b\u0000\u0010\u0001 \u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"La5/e;", "B", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DefaultSnackBuilder<B> f12914e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Snackbar f12915i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(DefaultSnackBuilder<? extends B> defaultSnackBuilder, Snackbar snackbar) {
            super(0);
            this.f12914e = defaultSnackBuilder;
            this.f12915i = snackbar;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            InterfaceC10177a interfaceC10177a = this.f12914e.onClose;
            if (interfaceC10177a != null) {
                interfaceC10177a.invoke();
            }
            this.f12915i.dismiss();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultSnackBuilder(View rootView) {
        super(rootView, C8495b.f33096U);
        Intrinsics3.m34267g(rootView, "rootView");
        this.addCloseIcon = true;
        Context context = rootView.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        this.actionTextColor = ResourceExtensions.m40382a(StyleExtensions.m40395c(context, C8495b.f33096U), C8495b.f33101W0);
        Context context2 = rootView.getContext();
        Intrinsics3.m34266f(context2, "getContext(...)");
        this.action2TextColor = ResourceExtensions.m40382a(StyleExtensions.m40395c(context2, C8495b.f33096U), C8495b.f33131h1);
    }

    /* JADX INFO: renamed from: J */
    public static final void m14376J(DefaultSnackBuilder this$0, Snackbar snackbar, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(snackbar, "$snackbar");
        Function1<? super View, Unit> function1 = this$0.actionLambda;
        if (function1 != null) {
            Intrinsics3.m34264d(view);
            function1.invoke(view);
        }
        snackbar.dismiss();
    }

    /* JADX INFO: renamed from: K */
    public static final void m14377K(DefaultSnackBuilder this$0, Snackbar snackbar, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(snackbar, "$snackbar");
        Function1<? super View, Unit> function1 = this$0.action2Lambda;
        if (function1 != null) {
            Intrinsics3.m34264d(view);
            function1.invoke(view);
        }
        snackbar.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: D */
    public B m14378D(@StringRes int actionTextId, Function1<? super View, Unit> action) {
        Intrinsics3.m34267g(action, "action");
        if (actionTextId != 0) {
            this.actionText = getRootView().getContext().getString(actionTextId);
            this.actionLambda = action;
        }
        Intrinsics3.m34265e(this, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.DefaultSnackBuilder");
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: E */
    public B m14379E(CharSequence actionText, Function1<? super View, Unit> action) {
        this.actionText = actionText;
        this.actionLambda = action;
        Intrinsics3.m34265e(this, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.DefaultSnackBuilder");
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p266a5.SnackMessageBuilder
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public B mo14386b(boolean addCloseIcon, InterfaceC10177a<Unit> onClose) {
        this.addCloseIcon = addCloseIcon;
        this.onClose = onClose;
        Intrinsics3.m34265e(this, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.DefaultSnackBuilder");
        return this;
    }

    @Override // p266a5.AbstractSnackBuilder
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public ConstructITIBB mo14360p(Context context) {
        Intrinsics3.m34267g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(C8500g.f33291q, (ViewGroup) null);
        Intrinsics3.m34265e(viewInflate, "null cannot be cast to non-null type com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB");
        return (ConstructITIBB) viewInflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p266a5.SnackMessageBuilder
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public B mo14385a(@DrawableRes int iconId, boolean startAnimation) {
        if (iconId != 0) {
            Context context = getRootView().getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            this.icon = ContextCompat.getDrawable(StyleExtensions.m40393a(context, C8495b.f33096U), iconId);
            this.startAnimation = startAnimation;
        }
        Intrinsics3.m34265e(this, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.DefaultSnackBuilder");
        return this;
    }

    @Override // p266a5.AbstractSnackBuilder
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void mo14368x(ConstructITIBB contentView, final Snackbar snackbar) {
        Intrinsics3.m34267g(contentView, "contentView");
        Intrinsics3.m34267g(snackbar, "snackbar");
        CharSequence charSequence = this.actionText;
        if (charSequence != null) {
            contentView.setFirstBottomButtonText(charSequence);
            contentView.setFirstBottomButtonTextAllCaps(this.actionAllCaps);
            contentView.m24302r();
            contentView.setFirstBottomButtonClickListener(new View.OnClickListener() { // from class: a5.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DefaultSnackBuilder.m14376J(this.f12898e, snackbar, view);
                }
            });
            int i10 = this.actionTextColor;
            if (i10 != 0) {
                contentView.setFirstBottomButtonTextColor(i10);
            }
        }
        CharSequence charSequence2 = this.action2Text;
        if (charSequence2 != null) {
            contentView.setSecondBottomButtonText(charSequence2);
            contentView.setSecondBottomButtonTextAllCaps(this.action2AllCaps);
            contentView.m24303s();
            contentView.setSecondBottomButtonClickListener(new View.OnClickListener() { // from class: a5.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DefaultSnackBuilder.m14377K(this.f12900e, snackbar, view);
                }
            });
            int i11 = this.action2TextColor;
            if (i11 != 0) {
                contentView.setSecondBottomButtonTextColor(i11);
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
            contentView.mo23414g(drawable, this.startAnimation);
        }
    }

    @Override // p266a5.AbstractSnackBuilder
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public DefaultSnackbarWrapper mo14370z(Snackbar snackbar, ConstructITIBB contentView) {
        Intrinsics3.m34267g(snackbar, "snackbar");
        return new DefaultSnackbarWrapper(snackbar);
    }
}
