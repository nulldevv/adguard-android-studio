package p354k4;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.EditText;
import androidx.annotation.Px;
import com.adguard.mobile.multikit.common.p274ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p274ui.view.ConstructEditText;
import p012B2.DimensionExtensions;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p404p4.HideableEndAnimationImageWrapper;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: k4.b, reason: use source file name */
/* JADX INFO: compiled from: HideableEndImageWrapperAndEditWrapperConfigurator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000b2\b\b\u0001\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m19802d2 = {"Lk4/b;", "", "<init>", "()V", "Lp4/m;", "wrapper", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;", "editText", "Lm6/E;", "a", "(Lp4/m;Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;)V", "Landroid/widget/EditText;", "", "paddingEnd", "c", "(Landroid/widget/EditText;I)V", "Lk4/a;", "b", "(Lp4/m;Landroid/widget/EditText;)Lk4/a;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class HideableEndImageWrapperAndEditWrapperConfigurator {

    /* JADX INFO: renamed from: k4.b$a */
    /* JADX INFO: compiled from: HideableEndImageWrapperAndEditWrapperConfigurator.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstructEditText f16657e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ConstructEditText constructEditText) {
            super(0);
            this.f16657e = constructEditText;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f16657e.setText("");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m19276a(HideableEndAnimationImageWrapper wrapper, ConstructEditText editText) {
        Drawable icon;
        Intrinsics.m19859f(editText, "editText");
        if (wrapper == null) {
            return;
        }
        wrapper.m23131N(8);
        wrapper.m23126H(new a(editText));
        EndIconWatcher endIconWatcherM19277b = m19277b(wrapper, editText);
        if (endIconWatcherM19277b != null) {
            editText.setOnFocusChangeListener(endIconWatcherM19277b);
            editText.m12136a(endIconWatcherM19277b);
        }
        if (wrapper.getEndIconHideStrategy() == 0 || (icon = wrapper.getIcon()) == null) {
            return;
        }
        Context context = editText.getContext();
        Intrinsics.m19856c(context);
        m19278c(editText, DimensionExtensions.m283c(context, wrapper.getIconMarginEnd(), 0) + icon.getIntrinsicWidth() + DimensionExtensions.m283c(context, wrapper.getIconMarginStart(), 0));
    }

    /* JADX INFO: renamed from: b */
    public final EndIconWatcher m19277b(HideableEndAnimationImageWrapper wrapper, EditText editText) {
        AnimationView iconView;
        Drawable icon = wrapper.getIcon();
        if (icon == null || (iconView = wrapper.getIconView()) == null) {
            return null;
        }
        return new EndIconWatcher(icon, iconView, wrapper.getEndIconHideStrategy(), editText);
    }

    /* JADX INFO: renamed from: c */
    public final void m19278c(EditText editText, @Px int paddingEnd) {
        Intrinsics.m19859f(editText, "editText");
        editText.setPaddingRelative(editText.getPaddingStart(), editText.getPaddingTop(), paddingEnd, editText.getPaddingBottom());
    }
}
