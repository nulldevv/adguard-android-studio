package p486t5;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.CallSuper;
import androidx.annotation.DimenRes;
import androidx.appcompat.content.res.AppCompatResources;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.extension.StateListExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.ConstructSwitch;
import p323e7.Unit;
import p363i3.C8495b;
import p363i3.C8498e;
import p363i3.C8499f;
import p442p5.Switch;
import p464r5.C10075a;
import p488t7.InterfaceC10177a;
import p538y3.ResourceExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: t5.o, reason: use source file name */
/* JADX INFO: compiled from: SwitchWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b@\b&\u0018\u00002\u00020\u00012\u00020\u0002Bo\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\t\u001a\u00020\u0007\u0012\b\b\u0001\u0010\n\u001a\u00020\u0007\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0015\u001a\u00020\u00142\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001d\u001a\u00020\u0014*\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u0003H\u0017¢\u0006\u0004\b\u001f\u0010 J+\u0010\"\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00140\rH\u0016¢\u0006\u0004\b\"\u0010#J%\u0010%\u001a\u00020\u00142\u0014\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0014\u0018\u00010\rH\u0016¢\u0006\u0004\b%\u0010\u0016J\u0019\u0010'\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010*\u001a\u00020\u00142\b\u0010)\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010*\u001a\u00020\u00142\u0006\u0010,\u001a\u00020\u0007H\u0016¢\u0006\u0004\b*\u0010-J\u0017\u0010.\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u0003H\u0017¢\u0006\u0004\b.\u0010 J\u000f\u0010/\u001a\u00020\u0014H\u0017¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0003H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u00142\u0006\u00103\u001a\u00020\u0003H\u0017¢\u0006\u0004\b4\u0010 J\u0019\u00105\u001a\u00020\u00142\b\u00103\u001a\u0004\u0018\u00010\u0003H\u0017¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\u00142\u0006\u00107\u001a\u00020\u0007H\u0016¢\u0006\u0004\b8\u0010-J\u0017\u00109\u001a\u00020\u00142\u0006\u00107\u001a\u00020\u0007H\u0016¢\u0006\u0004\b9\u0010-J\r\u0010:\u001a\u00020\u0014¢\u0006\u0004\b:\u00100J\u001d\u0010=\u001a\u00020\u00142\u0006\u0010;\u001a\u00020\u00032\u0006\u0010<\u001a\u00020\u0003¢\u0006\u0004\b=\u0010>J\u0013\u0010?\u001a\u00020\u0014*\u00020\u000eH\u0016¢\u0006\u0004\b?\u0010@R\"\u0010\u0004\u001a\u00020\u00038\u0004@\u0005X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010A\u001a\u0004\bB\u00102\"\u0004\bC\u0010 R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0004X\u0084\u0004¢\u0006\f\n\u0004\b?\u0010D\u001a\u0004\bE\u0010FR\"\u0010\b\u001a\u00020\u00078\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b'\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010-R\u0016\u0010\t\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010GR\"\u0010\n\u001a\u00020\u00078\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\"\u0010G\u001a\u0004\bK\u0010I\"\u0004\bL\u0010-R\"\u0010\u000b\u001a\u00020\u00078\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bM\u0010G\u001a\u0004\bN\u0010I\"\u0004\bO\u0010-R\"\u0010\f\u001a\u00020\u00078\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bP\u0010G\u001a\u0004\bQ\u0010I\"\u0004\bR\u0010-R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TRF\u0010[\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0014\u0018\u00010\r2\u0014\u0010U\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0014\u0018\u00010\r8\u0004@EX\u0084\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010\u0016R\"\u0010^\u001a\u0004\u0018\u00010\u000e2\b\u0010U\u001a\u0004\u0018\u00010\u000e8\u0002@BX\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010a\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010c\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010GR\u0016\u0010e\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010G¨\u0006f"}, m34209d2 = {"Lt5/o;", "Lp5/m;", "", "", "checked", "", "switchTalkback", "", "switchMarginStart", "switchMarginTop", "switchMarginEnd", "switchMarginBottom", "switchVerticalGravity", "Lkotlin/Function1;", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructSwitch;", "findSwitchById", "Lkotlin/Function0;", "getParentEnabled", "<init>", "(ZLjava/lang/String;IIIIILkotlin/jvm/functions/Function1;Lt7/a;)V", "Le7/E;", "e", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/graphics/drawable/Drawable;", "a", "(Landroid/content/Context;)Landroid/graphics/drawable/Drawable;", "Landroid/view/View;", "f", "(Landroid/view/View;)V", "setCheckedQuietly", "(Z)V", "onCheckChanged", "l", "(ZLkotlin/jvm/functions/Function1;)V", "listener", "setOnSwitchCheckedChangeListener", "Landroid/view/View$OnClickListener;", "j", "(Landroid/view/View$OnClickListener;)V", "text", "setSwitchTalkback", "(Ljava/lang/String;)V", "resId", "(I)V", "setChecked", "toggle", "()V", "isChecked", "()Z", "enabled", "h", "k", "(Ljava/lang/Boolean;)V", "attrId", "setTrackTintListColorByAttribute", "setThumbTintListColorByAttribute", "g", "gainFocus", "isParentEnabled", "b", "(ZZ)V", IntegerTokenConverter.CONVERTER_KEY, "(Lcom/adguard/mobile/multikit/common/ui/view/ConstructSwitch;)V", "Z", "getChecked", "setCheckedValue", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "I", "getSwitchMarginStart", "()I", "setSwitchMarginStart", "getSwitchMarginEnd", "setSwitchMarginEnd", "m", "getSwitchMarginBottom", "setSwitchMarginBottom", "n", "getSwitchVerticalGravity", "setSwitchVerticalGravity", "o", "Lt7/a;", "<set-?>", "p", "Lkotlin/jvm/functions/Function1;", "c", "()Lkotlin/jvm/functions/Function1;", "setOnCheckedChangeListenerValue", "onCheckedChangeListener", "q", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructSwitch;", "switchView", "r", "Ljava/lang/Boolean;", "switchViewCustomEnabled", "s", "thumbTintAttrId", "t", "trackTintAttrId", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class SwitchWrapper implements Switch {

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
    public final InterfaceC10177a<Boolean> getParentEnabled;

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

    /* JADX INFO: renamed from: t5.o$a */
    /* JADX INFO: compiled from: SwitchWrapper.kt */
    @Metadata(m34208d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"t5/o$a", "Landroid/view/View$AccessibilityDelegate;", "Landroid/view/View;", "host", "Landroid/view/accessibility/AccessibilityNodeInfo;", "info", "Le7/E;", "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V", "", "action", "Landroid/os/Bundle;", "args", "", "performAccessibilityAction", "(Landroid/view/View;ILandroid/os/Bundle;)Z", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a extends View.AccessibilityDelegate {
        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
            Intrinsics3.m34267g(host, "host");
            Intrinsics3.m34267g(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            info.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View host, int action, Bundle args) {
            Intrinsics3.m34267g(host, "host");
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

    public SwitchWrapper(boolean z9, String str, @DimenRes int i10, @DimenRes int i11, @DimenRes int i12, @DimenRes int i13, int i14, Function1<? super Integer, ConstructSwitch> findSwitchById, InterfaceC10177a<Boolean> getParentEnabled) {
        Intrinsics3.m34267g(findSwitchById, "findSwitchById");
        Intrinsics3.m34267g(getParentEnabled, "getParentEnabled");
        this.checked = z9;
        this.switchTalkback = str;
        this.switchMarginStart = i10;
        this.switchMarginTop = i11;
        this.switchMarginEnd = i12;
        this.switchMarginBottom = i13;
        this.switchVerticalGravity = i14;
        this.getParentEnabled = getParentEnabled;
        this.thumbTintAttrId = C8495b.f33155p1;
        this.trackTintAttrId = C8495b.f33158q1;
        m38176e(findSwitchById);
    }

    /* JADX INFO: renamed from: a */
    public final Drawable m38172a(Context context) {
        Drawable drawable = AppCompatResources.getDrawable(context, C8498e.f33186e);
        Drawable drawable2 = AppCompatResources.getDrawable(context, C8498e.f33187f);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{-16842912, -16842919}, drawable);
        stateListDrawable.addState(new int[]{R.attr.state_checked, -16842919}, drawable2);
        return stateListDrawable;
    }

    /* JADX INFO: renamed from: b */
    public final void m38173b(boolean gainFocus, boolean isParentEnabled) {
        ColorStateList colorStateListM24007a;
        Boolean bool = this.switchViewCustomEnabled;
        if (bool != null) {
            isParentEnabled = bool.booleanValue();
        }
        int[] iArr = {R.attr.state_focused, R.attr.state_checked, isParentEnabled ? 16842910 : -16842910};
        int[] iArr2 = {R.attr.state_focused, -16842912, isParentEnabled ? 16842910 : -16842910};
        ConstructSwitch constructSwitch = this.switchView;
        if (constructSwitch != null) {
            if (!gainFocus) {
                setTrackTintListColorByAttribute(this.trackTintAttrId);
                setThumbTintListColorByAttribute(this.thumbTintAttrId);
                return;
            }
            ColorStateList thumbTintList = constructSwitch.getThumbTintList();
            ColorStateList colorStateListM24007a2 = null;
            if (thumbTintList != null) {
                Intrinsics3.m34264d(thumbTintList);
                colorStateListM24007a = StateListExtensions.m24007a(thumbTintList, iArr, iArr2);
            } else {
                colorStateListM24007a = null;
            }
            constructSwitch.setThumbTintList(colorStateListM24007a);
            ColorStateList trackTintList = constructSwitch.getTrackTintList();
            if (trackTintList != null) {
                Intrinsics3.m34264d(trackTintList);
                colorStateListM24007a2 = StateListExtensions.m24007a(trackTintList, iArr, iArr2);
            }
            constructSwitch.setTrackTintList(colorStateListM24007a2);
        }
    }

    /* JADX INFO: renamed from: c */
    public final Function1<Boolean, Unit> m38174c() {
        return this.onCheckedChangeListener;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getSwitchTalkback() {
        return this.switchTalkback;
    }

    /* JADX INFO: renamed from: e */
    public final void m38176e(Function1<? super Integer, ConstructSwitch> findSwitchById) {
        ConstructSwitch constructSwitchInvoke = findSwitchById.invoke(Integer.valueOf(C8499f.f33217a0));
        if (constructSwitchInvoke != null) {
            constructSwitchInvoke.setChecked(this.checked);
            constructSwitchInvoke.setTag(Integer.valueOf(constructSwitchInvoke.getId()));
            C10075a.m37764a(constructSwitchInvoke, this.switchVerticalGravity, (480 & 2) != 0 ? 0 : this.switchMarginStart, (480 & 4) != 0 ? 0 : this.switchMarginEnd, (480 & 8) != 0 ? 0 : this.switchMarginTop, (480 & 16) != 0 ? 0 : this.switchMarginBottom, (480 & 32) != 0 ? 0 : 0, (480 & 64) != 0 ? 0 : 0, (480 & 128) != 0 ? 0 : 0, (480 & 256) == 0 ? 0 : 0);
            Context context = constructSwitchInvoke.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            constructSwitchInvoke.setThumbDrawable(m38172a(context));
            constructSwitchInvoke.setContentDescription(this.switchTalkback);
            constructSwitchInvoke.setClickable(false);
            constructSwitchInvoke.setLongClickable(false);
            m38177f(constructSwitchInvoke);
            mo38127i(constructSwitchInvoke);
        } else {
            constructSwitchInvoke = null;
        }
        this.switchView = constructSwitchInvoke;
    }

    /* JADX INFO: renamed from: f */
    public final void m38177f(View view) {
        view.setAccessibilityDelegate(new a());
    }

    /* JADX INFO: renamed from: g */
    public final void m38178g() {
        ConstructSwitch constructSwitch;
        ConstructSwitch constructSwitch2 = this.switchView;
        if ((constructSwitch2 == null || !constructSwitch2.callOnClick()) && (constructSwitch = this.switchView) != null) {
            constructSwitch.toggle();
        }
    }

    @CallSuper
    /* JADX INFO: renamed from: h */
    public void mo38126h(boolean enabled) {
        ConstructSwitch constructSwitch;
        if (this.switchViewCustomEnabled != null || (constructSwitch = this.switchView) == null) {
            return;
        }
        constructSwitch.setEnabled(enabled);
    }

    /* JADX INFO: renamed from: i */
    public abstract void mo38127i(ConstructSwitch constructSwitch);

    @Override // android.widget.Checkable
    public boolean isChecked() {
        ConstructSwitch constructSwitch = this.switchView;
        if (constructSwitch != null) {
            return constructSwitch.isChecked();
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public void mo38128j(View.OnClickListener listener) {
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
    /* JADX INFO: renamed from: k */
    public void mo38129k(Boolean enabled) {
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

    /* JADX INFO: renamed from: l */
    public void m38179l(boolean checked, Function1<? super Boolean, Unit> onCheckChanged) {
        Intrinsics3.m34267g(onCheckChanged, "onCheckChanged");
        setCheckedQuietly(checked);
        setOnSwitchCheckedChangeListener(onCheckChanged);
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

    @Override // p442p5.Switch
    @CallSuper
    public void setCheckedQuietly(boolean checked) {
        ConstructSwitch constructSwitch = this.switchView;
        if (constructSwitch != null) {
            constructSwitch.setOnCheckedChangeListener(null);
            constructSwitch.setChecked(checked);
            mo38127i(constructSwitch);
        }
    }

    @Override // p442p5.Switch
    public void setOnSwitchCheckedChangeListener(Function1<? super Boolean, Unit> listener) {
        this.onCheckedChangeListener = listener;
    }

    @Override // p442p5.Switch
    public void setSwitchTalkback(String text) {
        ConstructSwitch constructSwitch = this.switchView;
        if (constructSwitch == null) {
            return;
        }
        constructSwitch.setContentDescription(text);
    }

    @Override // p442p5.Switch
    public void setThumbTintListColorByAttribute(int attrId) {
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
            constructSwitch2.setThumbTintList(context.getColorStateList(ResourceExtensions.m40382a(context, attrId)));
            return;
        }
        int i10 = C8495b.f33155p1;
        this.thumbTintAttrId = i10;
        ConstructSwitch constructSwitch3 = this.switchView;
        if (constructSwitch3 == null) {
            return;
        }
        constructSwitch3.setThumbTintList(context.getColorStateList(ResourceExtensions.m40382a(context, i10)));
    }

    @Override // p442p5.Switch
    public void setTrackTintListColorByAttribute(int attrId) {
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
            constructSwitch2.setTrackTintList(context.getColorStateList(ResourceExtensions.m40382a(context, attrId)));
            return;
        }
        int i10 = C8495b.f33158q1;
        this.trackTintAttrId = i10;
        ConstructSwitch constructSwitch3 = this.switchView;
        if (constructSwitch3 == null) {
            return;
        }
        constructSwitch3.setTrackTintList(context.getColorStateList(ResourceExtensions.m40382a(context, i10)));
    }

    @Override // android.widget.Checkable
    @CallSuper
    public void toggle() {
        ConstructSwitch constructSwitch = this.switchView;
        if (constructSwitch != null) {
            constructSwitch.toggle();
        }
    }

    @Override // p442p5.Switch
    public void setSwitchTalkback(int resId) {
        ConstructSwitch constructSwitch = this.switchView;
        if (constructSwitch != null) {
            constructSwitch.setContentDescription(constructSwitch.getContext().getString(resId));
        }
    }
}
