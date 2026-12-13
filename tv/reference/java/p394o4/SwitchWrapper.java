package p394o4;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.annotation.CallSuper;
import androidx.annotation.DimenRes;
import androidx.appcompat.content.res.AppCompatResources;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p274ui.extension.StateListExtensions;
import com.adguard.mobile.multikit.common.p274ui.view.ConstructSwitch;
import p012B2.ResourceExtensions;
import p016B6.InterfaceC0107a;
import p362l2.C6502b;
import p362l2.C6504d;
import p362l2.C6505e;
import p374m4.C6579c;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: o4.n, reason: use source file name */
/* JADX INFO: compiled from: SwitchWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b<\b&\u0018\u00002\u00020\u00012\u00020\u0001Bo\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\u0006\u0012\b\b\u0001\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\r0\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0014\u001a\u00020\u00132\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\r0\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001c\u001a\u00020\u0013*\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010!\u001a\u00020\u00132\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0013\u0018\u00010\fH\u0016¢\u0006\u0004\b!\u0010\u0015J\u0019\u0010#\u001a\u00020\u00132\b\u0010 \u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u00020\u00132\b\u0010%\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b+\u0010\u001fJ\u000f\u0010,\u001a\u00020\u0013H\u0017¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0002H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\u00132\u0006\u00100\u001a\u00020\u0002H\u0017¢\u0006\u0004\b1\u0010\u001fJ\u0019\u00102\u001a\u00020\u00132\b\u00100\u001a\u0004\u0018\u00010\u0002H\u0017¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u00132\u0006\u00104\u001a\u00020\u0006H\u0016¢\u0006\u0004\b5\u0010*J\u0017\u00106\u001a\u00020\u00132\u0006\u00104\u001a\u00020\u0006H\u0016¢\u0006\u0004\b6\u0010*J\r\u00107\u001a\u00020\u0013¢\u0006\u0004\b7\u0010-J\u001d\u0010:\u001a\u00020\u00132\u0006\u00108\u001a\u00020\u00022\u0006\u00109\u001a\u00020\u0002¢\u0006\u0004\b:\u0010;J\u0013\u0010<\u001a\u00020\u0013*\u00020\rH\u0016¢\u0006\u0004\b<\u0010=R\"\u0010\u0003\u001a\u00020\u00028\u0004@\u0005X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010>\u001a\u0004\b?\u0010/\"\u0004\b@\u0010\u001fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b1\u0010A\u001a\u0004\bB\u0010CR\"\u0010\u0007\u001a\u00020\u00068\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b<\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010*R\u0016\u0010\b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010DR\"\u0010\t\u001a\u00020\u00068\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b#\u0010D\u001a\u0004\bH\u0010F\"\u0004\bI\u0010*R\"\u0010\n\u001a\u00020\u00068\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b2\u0010D\u001a\u0004\bJ\u0010F\"\u0004\bK\u0010*R\"\u0010\u000b\u001a\u00020\u00068\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b)\u0010D\u001a\u0004\bL\u0010F\"\u0004\bM\u0010*R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010NRF\u0010T\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0013\u0018\u00010\f2\u0014\u0010O\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0013\u0018\u00010\f8\u0004@EX\u0084\u000e¢\u0006\u0012\n\u0004\b6\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010\u0015R\"\u0010V\u001a\u0004\u0018\u00010\r2\b\u0010O\u001a\u0004\u0018\u00010\r8\u0002@BX\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010UR\u0018\u0010Y\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010[\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010DR\u0016\u0010]\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010D¨\u0006^"}, m19802d2 = {"Lo4/n;", "", "", "checked", "", "switchTalkback", "", "switchMarginStart", "switchMarginTop", "switchMarginEnd", "switchMarginBottom", "switchVerticalGravity", "Lkotlin/Function1;", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructSwitch;", "findSwitchById", "Lkotlin/Function0;", "getParentEnabled", "<init>", "(ZLjava/lang/String;IIIIILkotlin/jvm/functions/Function1;LB6/a;)V", "Lm6/E;", "e", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/graphics/drawable/Drawable;", "a", "(Landroid/content/Context;)Landroid/graphics/drawable/Drawable;", "Landroid/view/View;", "f", "(Landroid/view/View;)V", "h", "(Z)V", "listener", "k", "Landroid/view/View$OnClickListener;", "l", "(Landroid/view/View$OnClickListener;)V", "text", "o", "(Ljava/lang/String;)V", "resId", "n", "(I)V", "setChecked", "toggle", "()V", "isChecked", "()Z", "enabled", IntegerTokenConverter.CONVERTER_KEY, "m", "(Ljava/lang/Boolean;)V", "attrId", "q", "p", "g", "gainFocus", "isParentEnabled", "b", "(ZZ)V", "j", "(Lcom/adguard/mobile/multikit/common/ui/view/ConstructSwitch;)V", "Z", "getChecked", "setCheckedValue", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "I", "getSwitchMarginStart", "()I", "setSwitchMarginStart", "getSwitchMarginEnd", "setSwitchMarginEnd", "getSwitchMarginBottom", "setSwitchMarginBottom", "getSwitchVerticalGravity", "setSwitchVerticalGravity", "LB6/a;", "<set-?>", "Lkotlin/jvm/functions/Function1;", "c", "()Lkotlin/jvm/functions/Function1;", "setOnCheckedChangeListenerValue", "onCheckedChangeListener", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructSwitch;", "switchView", "r", "Ljava/lang/Boolean;", "switchViewCustomEnabled", "s", "thumbTintAttrId", "t", "trackTintAttrId", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class SwitchWrapper implements Checkable {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean checked;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final String switchTalkback;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int switchMarginStart;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public int switchMarginTop;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public int switchMarginEnd;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public int switchMarginBottom;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public int switchVerticalGravity;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final InterfaceC0107a<Boolean> getParentEnabled;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public Function1<? super Boolean, Unit> onCheckedChangeListener;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public ConstructSwitch switchView;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public Boolean switchViewCustomEnabled;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public int thumbTintAttrId;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public int trackTintAttrId;

    /* JADX INFO: renamed from: o4.n$a */
    /* JADX INFO: compiled from: SwitchWrapper.kt */
    @Metadata(m19801d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m19802d2 = {"o4/n$a", "Landroid/view/View$AccessibilityDelegate;", "Landroid/view/View;", "host", "Landroid/view/accessibility/AccessibilityNodeInfo;", "info", "Lm6/E;", "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V", "", "action", "Landroid/os/Bundle;", "args", "", "performAccessibilityAction", "(Landroid/view/View;ILandroid/os/Bundle;)Z", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a extends View.AccessibilityDelegate {
        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
            Intrinsics.m19859f(host, "host");
            Intrinsics.m19859f(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            info.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View host, int action, Bundle args) {
            Intrinsics.m19859f(host, "host");
            if (action != 16) {
                return super.performAccessibilityAction(host, action, args);
            }
            Object parent = host.getParent();
            View view = parent instanceof View ? (View) parent : null;
            if (view == null) {
                return true;
            }
            view.performClick();
            return true;
        }
    }

    public SwitchWrapper(boolean z9, String str, @DimenRes int i9, @DimenRes int i10, @DimenRes int i11, @DimenRes int i12, int i13, Function1<? super Integer, ConstructSwitch> findSwitchById, InterfaceC0107a<Boolean> getParentEnabled) {
        Intrinsics.m19859f(findSwitchById, "findSwitchById");
        Intrinsics.m19859f(getParentEnabled, "getParentEnabled");
        this.checked = z9;
        this.switchTalkback = str;
        this.switchMarginStart = i9;
        this.switchMarginTop = i10;
        this.switchMarginEnd = i11;
        this.switchMarginBottom = i12;
        this.switchVerticalGravity = i13;
        this.getParentEnabled = getParentEnabled;
        this.thumbTintAttrId = C6502b.f16918A0;
        this.trackTintAttrId = C6502b.f16920B0;
        m22633e(findSwitchById);
    }

    /* JADX INFO: renamed from: a */
    public final Drawable m22629a(Context context) {
        Drawable drawable = AppCompatResources.getDrawable(context, C6504d.f17002e);
        Drawable drawable2 = AppCompatResources.getDrawable(context, C6504d.f17003f);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{-16842912, -16842919}, drawable);
        stateListDrawable.addState(new int[]{R.attr.state_checked, -16842919}, drawable2);
        return stateListDrawable;
    }

    /* JADX INFO: renamed from: b */
    public final void m22630b(boolean gainFocus, boolean isParentEnabled) {
        ColorStateList colorStateListM12058a;
        Boolean bool = this.switchViewCustomEnabled;
        if (bool != null) {
            isParentEnabled = bool.booleanValue();
        }
        int[] iArr = {R.attr.state_focused, R.attr.state_checked, isParentEnabled ? 16842910 : -16842910};
        int[] iArr2 = {R.attr.state_focused, -16842912, isParentEnabled ? 16842910 : -16842910};
        ConstructSwitch constructSwitch = this.switchView;
        if (constructSwitch != null) {
            if (!gainFocus) {
                m22638q(this.trackTintAttrId);
                m22637p(this.thumbTintAttrId);
                return;
            }
            ColorStateList thumbTintList = constructSwitch.getThumbTintList();
            ColorStateList colorStateListM12058a2 = null;
            if (thumbTintList != null) {
                Intrinsics.m19856c(thumbTintList);
                colorStateListM12058a = StateListExtensions.m12058a(thumbTintList, iArr, iArr2);
            } else {
                colorStateListM12058a = null;
            }
            constructSwitch.setThumbTintList(colorStateListM12058a);
            ColorStateList trackTintList = constructSwitch.getTrackTintList();
            if (trackTintList != null) {
                Intrinsics.m19856c(trackTintList);
                colorStateListM12058a2 = StateListExtensions.m12058a(trackTintList, iArr, iArr2);
            }
            constructSwitch.setTrackTintList(colorStateListM12058a2);
        }
    }

    /* JADX INFO: renamed from: c */
    public final Function1<Boolean, Unit> m22631c() {
        return this.onCheckedChangeListener;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getSwitchTalkback() {
        return this.switchTalkback;
    }

    /* JADX INFO: renamed from: e */
    public final void m22633e(Function1<? super Integer, ConstructSwitch> findSwitchById) {
        ConstructSwitch constructSwitchInvoke = findSwitchById.invoke(Integer.valueOf(C6505e.f17027W));
        if (constructSwitchInvoke != null) {
            constructSwitchInvoke.setChecked(this.checked);
            constructSwitchInvoke.setTag(Integer.valueOf(constructSwitchInvoke.getId()));
            C6579c.m21440a(constructSwitchInvoke, this.switchVerticalGravity, (480 & 2) != 0 ? 0 : this.switchMarginStart, (480 & 4) != 0 ? 0 : this.switchMarginEnd, (480 & 8) != 0 ? 0 : this.switchMarginTop, (480 & 16) != 0 ? 0 : this.switchMarginBottom, (480 & 32) != 0 ? 0 : 0, (480 & 64) != 0 ? 0 : 0, (480 & 128) != 0 ? 0 : 0, (480 & 256) == 0 ? 0 : 0);
            Context context = constructSwitchInvoke.getContext();
            Intrinsics.m19858e(context, "getContext(...)");
            constructSwitchInvoke.setThumbDrawable(m22629a(context));
            constructSwitchInvoke.setContentDescription(this.switchTalkback);
            constructSwitchInvoke.setClickable(false);
            constructSwitchInvoke.setLongClickable(false);
            m22634f(constructSwitchInvoke);
            mo22585j(constructSwitchInvoke);
        } else {
            constructSwitchInvoke = null;
        }
        this.switchView = constructSwitchInvoke;
    }

    /* JADX INFO: renamed from: f */
    public final void m22634f(View view) {
        view.setAccessibilityDelegate(new a());
    }

    /* JADX INFO: renamed from: g */
    public final void m22635g() {
        ConstructSwitch constructSwitch;
        ConstructSwitch constructSwitch2 = this.switchView;
        if ((constructSwitch2 == null || !constructSwitch2.callOnClick()) && (constructSwitch = this.switchView) != null) {
            constructSwitch.toggle();
        }
    }

    @CallSuper
    /* JADX INFO: renamed from: h */
    public void mo22583h(boolean checked) {
        ConstructSwitch constructSwitch = this.switchView;
        if (constructSwitch != null) {
            constructSwitch.setOnCheckedChangeListener(null);
            constructSwitch.setChecked(checked);
            mo22585j(constructSwitch);
        }
    }

    @CallSuper
    /* JADX INFO: renamed from: i */
    public void mo22584i(boolean enabled) {
        ConstructSwitch constructSwitch;
        if (this.switchViewCustomEnabled != null || (constructSwitch = this.switchView) == null) {
            return;
        }
        constructSwitch.setEnabled(enabled);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        ConstructSwitch constructSwitch = this.switchView;
        if (constructSwitch != null) {
            return constructSwitch.isChecked();
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo22585j(ConstructSwitch constructSwitch);

    /* JADX INFO: renamed from: k */
    public void m22636k(Function1<? super Boolean, Unit> listener) {
        this.onCheckedChangeListener = listener;
    }

    /* JADX INFO: renamed from: l */
    public void mo22586l(View.OnClickListener listener) {
        ConstructSwitch constructSwitch = this.switchView;
        if (constructSwitch != null) {
            constructSwitch.setOnClickListener(listener);
        }
        ConstructSwitch constructSwitch2 = this.switchView;
        if (constructSwitch2 == null) {
            return;
        }
        constructSwitch2.setClickable(false);
    }

    @CallSuper
    /* JADX INFO: renamed from: m */
    public void mo22587m(Boolean enabled) {
        this.switchViewCustomEnabled = enabled;
        ConstructSwitch constructSwitch = this.switchView;
        if (constructSwitch == null) {
            return;
        }
        if (enabled == null) {
            enabled = this.getParentEnabled.invoke();
        }
        constructSwitch.setEnabled(enabled.booleanValue());
    }

    /* JADX INFO: renamed from: n */
    public void mo22588n(int resId) {
        ConstructSwitch constructSwitch = this.switchView;
        if (constructSwitch != null) {
            constructSwitch.setContentDescription(constructSwitch.getContext().getString(resId));
        }
    }

    /* JADX INFO: renamed from: o */
    public void mo22589o(String text) {
        ConstructSwitch constructSwitch = this.switchView;
        if (constructSwitch == null) {
            return;
        }
        constructSwitch.setContentDescription(text);
    }

    /* JADX INFO: renamed from: p */
    public void m22637p(int attrId) {
        ConstructSwitch constructSwitch = this.switchView;
        Context context = constructSwitch != null ? constructSwitch.getContext() : null;
        if (context == null) {
            return;
        }
        if (attrId != 0) {
            this.thumbTintAttrId = attrId;
            ConstructSwitch constructSwitch2 = this.switchView;
            if (constructSwitch2 == null) {
                return;
            }
            constructSwitch2.setThumbTintList(context.getColorStateList(ResourceExtensions.m288a(context, attrId)));
            return;
        }
        int i9 = C6502b.f16918A0;
        this.thumbTintAttrId = i9;
        ConstructSwitch constructSwitch3 = this.switchView;
        if (constructSwitch3 == null) {
            return;
        }
        constructSwitch3.setThumbTintList(context.getColorStateList(ResourceExtensions.m288a(context, i9)));
    }

    /* JADX INFO: renamed from: q */
    public void m22638q(int attrId) {
        ConstructSwitch constructSwitch = this.switchView;
        Context context = constructSwitch != null ? constructSwitch.getContext() : null;
        if (context == null) {
            return;
        }
        if (attrId != 0) {
            this.trackTintAttrId = attrId;
            ConstructSwitch constructSwitch2 = this.switchView;
            if (constructSwitch2 == null) {
                return;
            }
            constructSwitch2.setTrackTintList(context.getColorStateList(ResourceExtensions.m288a(context, attrId)));
            return;
        }
        int i9 = C6502b.f16920B0;
        this.trackTintAttrId = i9;
        ConstructSwitch constructSwitch3 = this.switchView;
        if (constructSwitch3 == null) {
            return;
        }
        constructSwitch3.setTrackTintList(context.getColorStateList(ResourceExtensions.m288a(context, i9)));
    }

    @Override // android.widget.Checkable
    @CallSuper
    public void setChecked(boolean checked) {
        ConstructSwitch constructSwitch = this.switchView;
        if (constructSwitch == null) {
            return;
        }
        constructSwitch.setChecked(checked);
    }

    @Override // android.widget.Checkable
    @CallSuper
    public void toggle() {
        ConstructSwitch constructSwitch = this.switchView;
        if (constructSwitch != null) {
            constructSwitch.toggle();
        }
    }
}
