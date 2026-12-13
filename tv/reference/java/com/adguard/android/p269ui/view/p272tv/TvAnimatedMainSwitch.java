package com.adguard.android.p269ui.view.p272tv;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.constraintlayout.widget.ConstraintLayout;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p269ui.view.p272tv.TvAnimatedMainSwitch;
import com.adguard.mobile.multikit.common.p274ui.view.animation.LottieAnimationView;
import p289e.C5310e;
import p289e.C5311f;
import p289e.C5314i;
import p289e.C5315j;
import p376m6.Unit;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TvAnimatedMainSwitch.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 M2\u00020\u00012\u00020\u0002:\u0002NOB'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u000fJ%\u0010\u0016\u001a\u00020\r2\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\u000fJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\u001fJ\u000f\u0010 \u001a\u00020\rH\u0016¢\u0006\u0004\b \u0010!J\u0019\u0010$\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010$\u001a\u00020\r2\u0006\u0010&\u001a\u00020\u0007H\u0016¢\u0006\u0004\b$\u0010'J\u0017\u0010)\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u0007H\u0016¢\u0006\u0004\b)\u0010'J\u0017\u0010*\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u0007H\u0016¢\u0006\u0004\b*\u0010'J\u0019\u0010-\u001a\u00020\r2\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b-\u0010.J)\u00103\u001a\u00020\r2\u0006\u0010/\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\u00072\b\u00102\u001a\u0004\u0018\u000101H\u0014¢\u0006\u0004\b3\u00104J3\u00106\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u00105\u001a\u00020\u000b2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r0\u0014¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\r2\u0006\u00108\u001a\u00020\u000bH\u0002¢\u0006\u0004\b9\u0010\u000fJ\u000f\u0010:\u001a\u00020\"H\u0002¢\u0006\u0004\b:\u0010;R$\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010<R\u0018\u0010?\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010C\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR$\u0010L\u001a\u00020\u000b2\u0006\u0010H\u001a\u00020\u000b8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bI\u0010J\"\u0004\bK\u0010\u000f¨\u0006P"}, m19802d2 = {"Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "isChecked", "Lm6/E;", "setFocusAnimation", "(Z)V", "hasFocus", "setSwitchAnimation", "checked", "setCheckedQuietly", "Lkotlin/Function1;", "listener", "setOnSwitchCheckedChangeListener", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/view/View$OnClickListener;", "setOnSwitchClickListener", "(Landroid/view/View$OnClickListener;)V", "enabled", "setSwitchCustomEnabled", "(Ljava/lang/Boolean;)V", "setChecked", "()Z", "toggle", "()V", "", "text", "setSwitchTalkback", "(Ljava/lang/String;)V", "resId", "(I)V", "attrId", "setTrackTintListColorByAttribute", "setThumbTintListColorByAttribute", "Landroid/view/accessibility/AccessibilityNodeInfo;", "info", "onInitializeAccessibilityNodeInfo", "(Landroid/view/accessibility/AccessibilityNodeInfo;)V", "gainFocus", "direction", "Landroid/graphics/Rect;", "previouslyFocusedRect", "onFocusChanged", "(ZILandroid/graphics/Rect;)V", "withoutAnimation", "e", "(ZZLkotlin/jvm/functions/Function1;)V", "reverse", DateTokenConverter.CONVERTER_KEY, "g", "()Ljava/lang/String;", "Lkotlin/jvm/functions/Function1;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "talkbackText", "Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch$a;", "j", "Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch$a;", "currentAnimation", "Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;", "k", "Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;", "mainSwitch", "value", "l", "Z", "setCheckedPrivate", "isCheckedPrivate", "m", "a", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvAnimatedMainSwitch extends ConstraintLayout implements Checkable {

    /* JADX INFO: renamed from: n */
    public static final AsyncLoggerDecorator f10640n = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(TvAnimatedMainSwitch.class)));

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Function1<? super Boolean, Unit> listener;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public String talkbackText;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public EnumC4115a currentAnimation;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final LottieAnimationView mainSwitch;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public boolean isCheckedPrivate;

    /* JADX INFO: renamed from: com.adguard.android.ui.view.tv.TvAnimatedMainSwitch$a */
    /* JADX INFO: compiled from: TvAnimatedMainSwitch.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m19802d2 = {"Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch$a;", "", "<init>", "(Ljava/lang/String;I)V", "Focus", "Switch", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum EnumC4115a {
        Focus,
        Switch;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        public static EnumEntries<EnumC4115a> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TvAnimatedMainSwitch(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.m19859f(context, "context");
    }

    /* JADX INFO: renamed from: c */
    public static final void m11744c(TvAnimatedMainSwitch this$0, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        this$0.toggle();
    }

    /* JADX INFO: renamed from: f */
    public static final void m11745f(TvAnimatedMainSwitch this$0, boolean z9, boolean z10, Function1 listener) {
        LottieAnimationView lottieAnimationView;
        float f9;
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(listener, "$listener");
        this$0.setCheckedPrivate(z9);
        if (z10) {
            this$0.mainSwitch.clearAnimation();
            if (z9) {
                lottieAnimationView = this$0.mainSwitch;
                f9 = 1.0f;
            } else {
                lottieAnimationView = this$0.mainSwitch;
                f9 = 0.0f;
            }
            lottieAnimationView.setProgress(f9);
        }
        this$0.setOnSwitchCheckedChangeListener(listener);
    }

    private final void setCheckedPrivate(boolean z9) {
        if (z9 == this.isCheckedPrivate) {
            return;
        }
        this.isCheckedPrivate = z9;
        if (this.currentAnimation != EnumC4115a.Switch) {
            setSwitchAnimation(isFocused());
        }
        Function1<? super Boolean, Unit> function1 = this.listener;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z9));
        }
        m11746d(!z9);
    }

    private final void setFocusAnimation(boolean isChecked) {
        this.mainSwitch.setAnimation(isChecked ? C5314i.f12510d : C5314i.f12512f);
        this.currentAnimation = EnumC4115a.Focus;
    }

    private final void setSwitchAnimation(boolean hasFocus) {
        this.mainSwitch.setAnimation(hasFocus ? C5314i.f12511e : C5314i.f12513g);
        this.currentAnimation = EnumC4115a.Switch;
    }

    /* JADX INFO: renamed from: d */
    public final void m11746d(boolean reverse) {
        if (reverse) {
            this.mainSwitch.setSpeed(-1.0f);
            this.mainSwitch.m12155G();
        } else {
            this.mainSwitch.setSpeed(1.0f);
            this.mainSwitch.m12155G();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m11747e(final boolean checked, final boolean withoutAnimation, final Function1<? super Boolean, Unit> listener) {
        Intrinsics.m19859f(listener, "listener");
        setOnSwitchCheckedChangeListener(null);
        post(new Runnable() { // from class: W1.a
            @Override // java.lang.Runnable
            public final void run() {
                TvAnimatedMainSwitch.m11745f(this.f6083e, checked, withoutAnimation, listener);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public final String m11748g() {
        Context context;
        int i9;
        String string = this.talkbackText;
        if (string == null) {
            if (isChecked()) {
                context = getContext();
                i9 = C5315j.f12773s3;
            } else {
                context = getContext();
                i9 = C5315j.f12767r3;
            }
            string = context.getString(i9);
            Intrinsics.m19856c(string);
        }
        return string;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.isCheckedPrivate;
    }

    @Override // android.view.View
    public void onFocusChanged(boolean gainFocus, int direction, Rect previouslyFocusedRect) {
        super.onFocusChanged(gainFocus, direction, previouslyFocusedRect);
        if (this.currentAnimation != EnumC4115a.Focus) {
            setFocusAnimation(this.isCheckedPrivate);
        }
        m11746d(!gainFocus);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo info) {
        super.onInitializeAccessibilityNodeInfo(info);
        if (info != null) {
            info.setClassName("android.widget.Switch");
            info.setCheckable(true);
            info.setChecked(isChecked());
            info.setText(m11748g());
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean checked) {
        setCheckedPrivate(checked);
    }

    public void setCheckedQuietly(boolean checked) {
        Function1<? super Boolean, Unit> function1 = this.listener;
        setOnSwitchCheckedChangeListener(null);
        setCheckedPrivate(checked);
        setOnSwitchCheckedChangeListener(function1);
    }

    public void setOnSwitchCheckedChangeListener(Function1<? super Boolean, Unit> listener) {
        this.listener = listener;
    }

    public void setSwitchCustomEnabled(Boolean enabled) {
        if (enabled != null) {
            this.mainSwitch.setEnabled(enabled.booleanValue());
        }
    }

    public void setSwitchTalkback(String text) {
        this.talkbackText = text;
    }

    public void setThumbTintListColorByAttribute(int attrId) {
        f10640n.debug("the setThumbTintListColorByAttribute function in the TvAnimatedMainSwitch.kt is not supported");
    }

    public void setTrackTintListColorByAttribute(int attrId) {
        f10640n.debug("the setTrackTintListColorByAttribute function in the TvAnimatedMainSwitch.kt is not supported");
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setCheckedPrivate(!this.isCheckedPrivate);
    }

    public /* synthetic */ TvAnimatedMainSwitch(Context context, AttributeSet attributeSet, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, (i10 & 4) != 0 ? 0 : i9);
    }

    public void setSwitchTalkback(int resId) {
        this.talkbackText = getContext().getString(resId);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TvAnimatedMainSwitch(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        Intrinsics.m19859f(context, "context");
        LayoutInflater.from(context).inflate(C5311f.f12395C0, this);
        View viewFindViewById = findViewById(C5310e.f12245E);
        Intrinsics.m19858e(viewFindViewById, "findViewById(...)");
        this.mainSwitch = (LottieAnimationView) viewFindViewById;
        setSwitchAnimation(isFocused());
        setOnClickListener(new View.OnClickListener() { // from class: W1.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TvAnimatedMainSwitch.m11744c(this.f6087e, view);
            }
        });
    }

    public void setOnSwitchClickListener(View.OnClickListener listener) {
    }
}
