package p453q5;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.EditText;
import androidx.annotation.Px;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.ConstructEditText;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p497u5.HideableEndAnimationImageWrapper;
import p538y3.DimensionExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: q5.b, reason: use source file name */
/* JADX INFO: compiled from: HideableEndImageWrapperAndEditWrapperConfigurator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000b2\b\b\u0001\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lq5/b;", "", "<init>", "()V", "Lu5/m;", "wrapper", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;", "editText", "Le7/E;", "a", "(Lu5/m;Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;)V", "Landroid/widget/EditText;", "", "paddingEnd", "c", "(Landroid/widget/EditText;I)V", "Lq5/a;", "b", "(Lu5/m;Landroid/widget/EditText;)Lq5/a;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class HideableEndImageWrapperAndEditWrapperConfigurator {

    /* JADX INFO: renamed from: q5.b$a */
    /* JADX INFO: compiled from: HideableEndImageWrapperAndEditWrapperConfigurator.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstructEditText f39316e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ConstructEditText constructEditText) {
            super(0);
            this.f39316e = constructEditText;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f39316e.setText("");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m37472a(HideableEndAnimationImageWrapper wrapper, ConstructEditText editText) {
        Drawable icon;
        Intrinsics3.m34267g(editText, "editText");
        if (wrapper == null) {
            return;
        }
        wrapper.setEndIconVisibility(8);
        wrapper.m38376N(new a(editText));
        EndIconWatcher endIconWatcherM37473b = m37473b(wrapper, editText);
        if (endIconWatcherM37473b != null) {
            editText.setOnFocusChangeListener(endIconWatcherM37473b);
            editText.m24179a(endIconWatcherM37473b);
        }
        if (wrapper.getEndIconHideStrategy() == 0 || (icon = wrapper.getIcon()) == null) {
            return;
        }
        Context context = editText.getContext();
        Intrinsics3.m34264d(context);
        m37474c(editText, DimensionExtensions.m40374c(context, wrapper.getIconMarginEnd(), 0) + icon.getIntrinsicWidth() + DimensionExtensions.m40374c(context, wrapper.getIconMarginStart(), 0));
    }

    /* JADX INFO: renamed from: b */
    public final EndIconWatcher m37473b(HideableEndAnimationImageWrapper wrapper, EditText editText) {
        AnimationView iconView;
        Drawable icon = wrapper.getIcon();
        if (icon == null || (iconView = wrapper.getIconView()) == null) {
            return null;
        }
        return new EndIconWatcher(icon, iconView, wrapper.getEndIconHideStrategy(), editText);
    }

    /* JADX INFO: renamed from: c */
    public final void m37474c(EditText editText, @Px int paddingEnd) {
        Intrinsics3.m34267g(editText, "editText");
        editText.setPaddingRelative(editText.getPaddingStart(), editText.getPaddingTop(), paddingEnd, editText.getPaddingBottom());
    }
}
