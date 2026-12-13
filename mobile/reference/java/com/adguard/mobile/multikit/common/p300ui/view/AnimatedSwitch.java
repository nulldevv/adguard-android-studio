package com.adguard.mobile.multikit.common.p300ui.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.provider.Settings;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.ColorInt;
import androidx.annotation.VisibleForTesting;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.view.AnimatedSwitch;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p139N8.StringsJVM;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Maps2;
import p363i3.C8499f;
import p363i3.C8500g;
import p363i3.C8503j;
import p387k5.LottieCompositionSpec;
import p387k5.SwitchColorScheme;
import p398l5.CompositionSlot;
import p398l5.SwapTiming;
import p398l5.SwitchAnimationStrategy;
import p398l5.SwitchState;
import p398l5.TalkbackSlot;
import p442p5.Switch;
import p488t7.InterfaceC10177a;
import p538y3.ResourceExtensions;
import p538y3.StringExtensions4;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref;
import p568kotlin.jvm.internal.Ref2;
import p568kotlin.jvm.internal.Ref4;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: AnimatedSwitch.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010%\n\u0002\b\u0007\u0018\u0000 \u001d2\u00020\u00012\u00020\u0002:\u0002vwB'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00162\b\b\u0001\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010\"\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u0019H\u0002¢\u0006\u0004\b%\u0010&J-\u0010,\u001a\u00020+2\u0006\u0010'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020\u00192\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000b0)H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u000bH\u0002¢\u0006\u0004\b.\u0010\rJ\u000f\u0010/\u001a\u00020\u000bH\u0002¢\u0006\u0004\b/\u0010\rJ\u000f\u00101\u001a\u000200H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u000b2\u0006\u00103\u001a\u000200H\u0016¢\u0006\u0004\b4\u00105J%\u00108\u001a\u00020\u000b2\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u000b\u0018\u000106H\u0016¢\u0006\u0004\b8\u00109J\u0019\u0010;\u001a\u00020\u000b2\b\u00107\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\b;\u0010<J\u0019\u0010>\u001a\u00020\u000b2\b\u0010=\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\u000b2\u0006\u00103\u001a\u000200H\u0016¢\u0006\u0004\b@\u00105J\u000f\u0010A\u001a\u000200H\u0016¢\u0006\u0004\bA\u00102J\u000f\u0010B\u001a\u00020\u000bH\u0016¢\u0006\u0004\bB\u0010\rJ\u0019\u0010D\u001a\u00020\u000b2\b\u0010C\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\bD\u0010EJ\u0017\u0010D\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020\u0007H\u0016¢\u0006\u0004\bD\u0010GJ\u0017\u0010I\u001a\u00020\u000b2\u0006\u0010H\u001a\u00020\u0007H\u0016¢\u0006\u0004\bI\u0010GJ\u0017\u0010J\u001a\u00020\u000b2\u0006\u0010H\u001a\u00020\u0007H\u0016¢\u0006\u0004\bJ\u0010GJ\u0019\u0010M\u001a\u00020\u000b2\b\u0010L\u001a\u0004\u0018\u00010KH\u0016¢\u0006\u0004\bM\u0010NJ)\u0010O\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020 2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u000b06¢\u0006\u0004\bO\u0010PJc\u0010[\u001a\u00020\u000b2\u0012\u0010S\u001a\u000e\u0012\u0004\u0012\u00020R\u0012\u0004\u0012\u00020\u000e0Q2\u0006\u0010\u0011\u001a\u00020\u00102\u0014\u0010U\u001a\u0010\u0012\u0004\u0012\u00020T\u0012\u0006\u0012\u0004\u0018\u00010\u00160Q2\n\b\u0002\u0010W\u001a\u0004\u0018\u00010V2\n\b\u0002\u0010X\u001a\u0004\u0018\u0001002\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010Y¢\u0006\u0004\b[\u0010\\R\u0014\u0010`\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R$\u00107\u001a\u0010\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u000b\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010aR\u0014\u0010d\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010cR\u0016\u0010f\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010eR\u0018\u0010h\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010gR\u0016\u0010W\u001a\u00020V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010iR\u0016\u0010X\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010eR*\u0010p\u001a\u00020Y2\u0006\u0010j\u001a\u00020Y8\u0000@BX\u0081\u000e¢\u0006\u0012\n\u0004\bk\u0010l\u0012\u0004\bo\u0010\r\u001a\u0004\bm\u0010nR\"\u0010s\u001a\u0010\u0012\u0004\u0012\u00020R\u0012\u0006\u0012\u0004\u0018\u00010\u00120q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010rR\u0016\u0010u\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010t¨\u0006x"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lp5/m;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Le7/E;", IntegerTokenConverter.CONVERTER_KEY, "()V", "Lk5/g;", "spec", "Lk5/h;", "colors", "Lcom/airbnb/lottie/h;", "q", "(Lk5/g;Lk5/h;)Lcom/airbnb/lottie/h;", TypedValues.Custom.S_COLOR, "", "m", "(I)Ljava/lang/String;", "", TypedValues.Attributes.S_FRAME, "l", "(F)F", "r", "()F", "s", "Ll5/f;", "state", "y", "(Ll5/f;)V", "targetProgress", "j", "(F)V", "startProgress", "endProgress", "Lkotlin/Function0;", "onEnd", "Landroid/animation/ValueAnimator;", "n", "(FFLt7/a;)Landroid/animation/ValueAnimator;", "t", "p", "", "k", "()Z", "checked", "setCheckedQuietly", "(Z)V", "Lkotlin/Function1;", "listener", "setOnSwitchCheckedChangeListener", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/view/View$OnClickListener;", "setOnSwitchClickListener", "(Landroid/view/View$OnClickListener;)V", "enabled", "setSwitchCustomEnabled", "(Ljava/lang/Boolean;)V", "setChecked", "isChecked", "toggle", "text", "setSwitchTalkback", "(Ljava/lang/String;)V", "resId", "(I)V", "attrId", "setTrackTintListColorByAttribute", "setThumbTintListColorByAttribute", "Landroid/view/accessibility/AccessibilityNodeInfo;", "info", "onInitializeAccessibilityNodeInfo", "(Landroid/view/accessibility/AccessibilityNodeInfo;)V", "u", "(Ll5/f;Lkotlin/jvm/functions/Function1;)V", "", "Ll5/a;", "compositionMap", "Ll5/g;", "talkbacks", "", "phaseDurationMs", "simpleAnimation", "Ll5/e;", "strategy", "w", "(Ljava/util/Map;Lk5/h;Ljava/util/Map;Ljava/lang/Long;Ljava/lang/Boolean;Ll5/e;)V", "Lcom/airbnb/lottie/LottieAnimationView;", "e", "Lcom/airbnb/lottie/LottieAnimationView;", "mainSwitch", "Lkotlin/jvm/functions/Function1;", "Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$c;", "Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$c;", "talkback", "Z", "animationInProgress", "Landroid/animation/ValueAnimator;", "currentAnimator", "J", "<set-?>", "o", "Ll5/e;", "getAnimationStrategy$common_release", "()Ll5/e;", "getAnimationStrategy$common_release$annotations", "animationStrategy", "", "Ljava/util/Map;", "compositions", "Ll5/f;", "currentState", "b", "c", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AnimatedSwitch extends ConstraintLayout implements Switch {

    /* JADX INFO: renamed from: s */
    public static final Logger2 f25416s = LoggerFactory.f756a.m1215b(Reflection.m34216b(AnimatedSwitch.class));

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final LottieAnimationView mainSwitch;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Function1<? super Boolean, Unit> listener;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final C6909c talkback;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean animationInProgress;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public ValueAnimator currentAnimator;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public long phaseDurationMs;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public boolean simpleAnimation;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public SwitchAnimationStrategy animationStrategy;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Map<CompositionSlot, LottieComposition> compositions;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public SwitchState currentState;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$a */
    /* JADX INFO: compiled from: AnimatedSwitch.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/res/TypedArray;", "Le7/E;", "a", "(Landroid/content/res/TypedArray;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6907a extends Lambda implements Function1<TypedArray, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Ref2 f25427e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Ref2 f25428i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Ref2 f25429j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Ref2 f25430k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Ref2 f25431l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ Ref2 f25432m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Ref2 f25433n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Ref4<String> f25434o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ Ref4<String> f25435p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ Ref4<String> f25436q;

        /* JADX INFO: renamed from: r */
        public final /* synthetic */ Ref4<Long> f25437r;

        /* JADX INFO: renamed from: s */
        public final /* synthetic */ Ref f25438s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6907a(Ref2 ref2, Ref2 ref3, Ref2 ref4, Ref2 ref5, Ref2 ref6, Ref2 ref7, Ref2 ref8, Ref4<String> ref9, Ref4<String> ref10, Ref4<String> ref11, Ref4<Long> ref12, Ref ref) {
            super(1);
            this.f25427e = ref2;
            this.f25428i = ref3;
            this.f25429j = ref4;
            this.f25430k = ref5;
            this.f25431l = ref6;
            this.f25432m = ref7;
            this.f25433n = ref8;
            this.f25434o = ref9;
            this.f25435p = ref10;
            this.f25436q = ref11;
            this.f25437r = ref12;
            this.f25438s = ref;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v15, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v17, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v19, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r4v0 */
        /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Long] */
        /* JADX INFO: renamed from: a */
        public final void m24163a(TypedArray useStyledAttributes) {
            Intrinsics3.m34267g(useStyledAttributes, "$this$useStyledAttributes");
            this.f25427e.f36705e = useStyledAttributes.getResourceId(C8503j.f33549g, 0);
            this.f25428i.f36705e = useStyledAttributes.getResourceId(C8503j.f33525d, 0);
            this.f25429j.f36705e = useStyledAttributes.getResourceId(C8503j.f33541f, 0);
            this.f25430k.f36705e = useStyledAttributes.getResourceId(C8503j.f33533e, 0);
            this.f25431l.f36705e = useStyledAttributes.getColor(C8503j.f33517c, 0);
            this.f25432m.f36705e = useStyledAttributes.getColor(C8503j.f33509b, 0);
            this.f25433n.f36705e = useStyledAttributes.getColor(C8503j.f33557h, 0);
            this.f25434o.f36707e = useStyledAttributes.getString(C8503j.f33589l);
            this.f25435p.f36707e = useStyledAttributes.getString(C8503j.f33581k);
            this.f25436q.f36707e = useStyledAttributes.getString(C8503j.f33597m);
            Ref4<Long> ref4 = this.f25437r;
            Integer numValueOf = Integer.valueOf(useStyledAttributes.getInt(C8503j.f33565i, 0));
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            ref4.f36707e = numValueOf != null ? Long.valueOf(numValueOf.intValue()) : 0;
            this.f25438s.f36704e = useStyledAttributes.getBoolean(C8503j.f33573j, false);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TypedArray typedArray) {
            m24163a(typedArray);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$c */
    /* JADX INFO: compiled from: AnimatedSwitch.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010%\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0011R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014¨\u0006\u0016"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$c;", "", "<init>", "()V", "", "Ll5/g;", "", "map", "Le7/E;", "a", "(Ljava/util/Map;)V", "text", "b", "(Ljava/lang/String;)V", "slot", "c", "(Ll5/g;)Ljava/lang/String;", "Ljava/lang/String;", "override", "", "Ljava/util/Map;", "defaults", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C6909c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public String override;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Map<TalkbackSlot, String> defaults = new LinkedHashMap();

        /* JADX INFO: renamed from: a */
        public final void m24164a(Map<TalkbackSlot, String> map) {
            Intrinsics3.m34267g(map, "map");
            this.defaults.clear();
            for (Map.Entry<TalkbackSlot, String> entry : map.entrySet()) {
                TalkbackSlot key = entry.getKey();
                String value = entry.getValue();
                if (value != null) {
                    this.defaults.put(key, value);
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m24165b(String text) {
            this.override = text;
        }

        /* JADX INFO: renamed from: c */
        public final String m24166c(TalkbackSlot slot) {
            Intrinsics3.m34267g(slot, "slot");
            String str = this.override;
            if (str != null) {
                return str;
            }
            String str2 = this.defaults.get(slot);
            return str2 == null ? "" : str2;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$d */
    /* JADX INFO: compiled from: AnimatedSwitch.kt */
    @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"com/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$d", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "Le7/E;", "onAnimationEnd", "(Landroid/animation/Animator;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C6910d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC10177a<Unit> f25441a;

        public C6910d(InterfaceC10177a<Unit> interfaceC10177a) {
            this.f25441a = interfaceC10177a;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics3.m34267g(animation, "animation");
            this.f25441a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$e */
    /* JADX INFO: compiled from: AnimatedSwitch.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6911e extends Lambda implements InterfaceC10177a<Unit> {
        public C6911e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AnimatedSwitch.this.m24155p();
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$f */
    /* JADX INFO: compiled from: AnimatedSwitch.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6912f extends Lambda implements InterfaceC10177a<Unit> {
        public C6912f() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AnimatedSwitch.this.m24155p();
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$g */
    /* JADX INFO: compiled from: AnimatedSwitch.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6913g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$g$a */
        /* JADX INFO: compiled from: AnimatedSwitch.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AnimatedSwitch f25445e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AnimatedSwitch animatedSwitch) {
                super(0);
                this.f25445e = animatedSwitch;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f25445e.m24155p();
            }
        }

        public C6913g() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AnimatedSwitch animatedSwitch = AnimatedSwitch.this;
            float fM24152l = animatedSwitch.m24152l(animatedSwitch.getAnimationStrategy().getRippleStart());
            AnimatedSwitch animatedSwitch2 = AnimatedSwitch.this;
            animatedSwitch.currentAnimator = animatedSwitch.m24154n(fM24152l, animatedSwitch2.m24152l(animatedSwitch2.getAnimationStrategy().getEnd()), new a(AnimatedSwitch.this));
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$h */
    /* JADX INFO: compiled from: AnimatedSwitch.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6914h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$h$a */
        /* JADX INFO: compiled from: AnimatedSwitch.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AnimatedSwitch f25447e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AnimatedSwitch animatedSwitch) {
                super(0);
                this.f25447e = animatedSwitch;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f25447e.m24155p();
            }
        }

        public C6914h() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AnimatedSwitch animatedSwitch = AnimatedSwitch.this;
            float fM24152l = animatedSwitch.m24152l(animatedSwitch.getAnimationStrategy().getRippleEnd());
            AnimatedSwitch animatedSwitch2 = AnimatedSwitch.this;
            animatedSwitch.currentAnimator = animatedSwitch.m24154n(fM24152l, animatedSwitch2.m24152l(animatedSwitch2.getAnimationStrategy().getStart()), new a(AnimatedSwitch.this));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnimatedSwitch(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics3.m34267g(context, "context");
    }

    /* JADX INFO: renamed from: d */
    public static final void m24141d(AnimatedSwitch this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.toggle();
    }

    /* JADX INFO: renamed from: o */
    public static final void m24146o(AnimatedSwitch this$0, ValueAnimator animator) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(animator, "animator");
        LottieAnimationView lottieAnimationView = this$0.mainSwitch;
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics3.m34265e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        lottieAnimationView.setProgress(((Float) animatedValue).floatValue());
    }

    /* JADX INFO: renamed from: v */
    public static final void m24147v(AnimatedSwitch this$0, SwitchState state, Function1 listener) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(state, "$state");
        Intrinsics3.m34267g(listener, "$listener");
        this$0.m24162y(state);
        this$0.setOnSwitchCheckedChangeListener(listener);
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m24148x(AnimatedSwitch animatedSwitch, Map map, SwitchColorScheme switchColorScheme, Map map2, Long l10, Boolean bool, SwitchAnimationStrategy switchAnimationStrategy, int i10, Object obj) {
        animatedSwitch.m24161w(map, switchColorScheme, map2, (i10 & 8) != 0 ? null : l10, (i10 & 16) != 0 ? null : bool, (i10 & 32) != 0 ? null : switchAnimationStrategy);
    }

    /* JADX INFO: renamed from: getAnimationStrategy$common_release, reason: from getter */
    public final SwitchAnimationStrategy getAnimationStrategy() {
        return this.animationStrategy;
    }

    /* JADX INFO: renamed from: i */
    public final void m24149i() {
        LottieComposition lottieComposition = this.compositions.get(this.currentState.mo34376b());
        if (lottieComposition == null) {
            lottieComposition = this.compositions.get(CompositionSlot.Default);
        }
        if (lottieComposition == null || Intrinsics3.m34262b(lottieComposition, this.mainSwitch.getComposition())) {
            return;
        }
        boolean z9 = this.mainSwitch.getComposition() != null;
        float progress = this.mainSwitch.getProgress();
        this.mainSwitch.setComposition(lottieComposition);
        LottieAnimationView lottieAnimationView = this.mainSwitch;
        if (!z9) {
            progress = this.currentState.isChecked() ? m24158s() : m24157r();
        }
        lottieAnimationView.setProgress(progress);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.currentState.isChecked();
    }

    /* JADX INFO: renamed from: j */
    public final void m24150j(float targetProgress) {
        if (this.animationInProgress) {
            ValueAnimator valueAnimator = this.currentAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.currentAnimator = null;
            this.animationInProgress = false;
        }
        this.mainSwitch.setProgress(targetProgress);
        m24149i();
    }

    /* JADX INFO: renamed from: k */
    public final boolean m24151k() {
        try {
            return true ^ (Settings.Global.getFloat(getContext().getContentResolver(), "animator_duration_scale", 1.0f) == 0.0f);
        } catch (Exception unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: l */
    public final float m24152l(float frame) {
        LottieComposition composition = this.mainSwitch.getComposition();
        float fM24623f = composition != null ? composition.m24623f() : 0.0f;
        if (fM24623f <= 0.0f) {
            return 0.0f;
        }
        return _Ranges.m40825i(frame / fM24623f, 0.0f, 1.0f);
    }

    /* JADX INFO: renamed from: m */
    public final String m24153m(@ColorInt int color) {
        return "[" + (((double) Color.red(color)) / 255.0d) + "," + (((double) Color.green(color)) / 255.0d) + "," + (((double) Color.blue(color)) / 255.0d) + ",1]";
    }

    /* JADX INFO: renamed from: n */
    public final ValueAnimator m24154n(float startProgress, float endProgress, InterfaceC10177a<Unit> onEnd) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(startProgress, endProgress);
        valueAnimatorOfFloat.setDuration(this.simpleAnimation ? this.mainSwitch.getDuration() : this.phaseDurationMs);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: k5.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AnimatedSwitch.m24146o(this.f36468a, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new C6910d(onEnd));
        valueAnimatorOfFloat.start();
        Intrinsics3.m34266f(valueAnimatorOfFloat, "apply(...)");
        return valueAnimatorOfFloat;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo info) {
        super.onInitializeAccessibilityNodeInfo(info);
        if (info != null) {
            info.setClassName("android.widget.Switch");
            info.setCheckable(true);
            info.setChecked(isChecked());
            info.setText(this.talkback.m24166c(this.currentState.mo34375a()));
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m24155p() {
        this.animationInProgress = false;
        this.currentAnimator = null;
        m24149i();
    }

    /* JADX INFO: renamed from: q */
    public final LottieComposition m24156q(LottieCompositionSpec spec, SwitchColorScheme colors) {
        boolean z9 = (colors.getEnabled() == 0 || colors.getDisabled() == 0) ? false : true;
        boolean z10 = spec.getRawRes() != 0;
        if (z9 && z10) {
            try {
                String strM24153m = m24153m(colors.getEnabled());
                String strM24153m2 = m24153m(colors.getDisabled());
                String strM24153m3 = colors.getPause() != 0 ? m24153m(colors.getPause()) : "";
                Context context = getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                return LottieCompositionFactory.m24669s(StringsJVM.m8982E(StringsJVM.m8982E(StringsJVM.m8982E(StringExtensions4.m40391e(context, spec.getRawRes()), "enabled_color_placeholder", strM24153m, false, 4, null), "disabled_color_placeholder", strM24153m2, false, 4, null), "pause_color_placeholder", strM24153m3, false, 4, null), "kit-switch-" + spec.getRawRes() + "-" + strM24153m + "-" + strM24153m2 + "-" + strM24153m3).m24567b();
            } catch (Throwable unused) {
            }
        }
        if (spec.getFallbackRawRes() != 0) {
            return LottieCompositionFactory.m24672v(getContext(), spec.getFallbackRawRes()).m24567b();
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    public final float m24157r() {
        if (this.simpleAnimation) {
            return 0.0f;
        }
        return m24152l(this.animationStrategy.getStart());
    }

    /* JADX INFO: renamed from: s */
    public final float m24158s() {
        if (this.simpleAnimation) {
            return 1.0f;
        }
        return m24152l(this.animationStrategy.getEnd());
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean checked) {
        m24162y(checked ? SwitchState.d.f36987a : SwitchState.b.f36975a);
    }

    @Override // p442p5.Switch
    public void setCheckedQuietly(boolean checked) {
        Function1<? super Boolean, Unit> function1 = this.listener;
        setOnSwitchCheckedChangeListener(null);
        m24162y(checked ? SwitchState.e.f36993a : SwitchState.c.f36981a);
        setOnSwitchCheckedChangeListener(function1);
    }

    @Override // p442p5.Switch
    public void setOnSwitchCheckedChangeListener(Function1<? super Boolean, Unit> listener) {
        this.listener = listener;
    }

    public void setSwitchCustomEnabled(Boolean enabled) {
        if (enabled != null) {
            this.mainSwitch.setEnabled(enabled.booleanValue());
        }
    }

    @Override // p442p5.Switch
    public void setSwitchTalkback(String text) {
        this.talkback.m24165b(text);
    }

    @Override // p442p5.Switch
    public void setThumbTintListColorByAttribute(int attrId) {
        f25416s.debug("the setThumbTintListColorByAttribute function in the AnimatedSwitch is not supported");
    }

    @Override // p442p5.Switch
    public void setTrackTintListColorByAttribute(int attrId) {
        f25416s.debug("the setTrackTintListColorByAttribute function in the AnimatedSwitch is not supported");
    }

    /* JADX INFO: renamed from: t */
    public final void m24159t() {
        float progress = this.mainSwitch.getProgress();
        ValueAnimator valueAnimator = this.currentAnimator;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
        ValueAnimator valueAnimator2 = this.currentAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.currentAnimator = null;
        this.animationInProgress = true;
        SwitchState switchStateMo34377c = this.currentState.mo34377c();
        this.currentState = switchStateMo34377c;
        Function1<? super Boolean, Unit> function1 = this.listener;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(switchStateMo34377c.isChecked()));
        }
        this.currentAnimator = m24154n(progress, switchStateMo34377c.isChecked() ? m24158s() : m24157r(), new C6911e());
    }

    @Override // android.widget.Checkable
    public void toggle() {
        if (this.animationInProgress) {
            m24159t();
        } else {
            m24162y(this.currentState.mo34377c());
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m24160u(final SwitchState state, final Function1<? super Boolean, Unit> listener) {
        Intrinsics3.m34267g(state, "state");
        Intrinsics3.m34267g(listener, "listener");
        setOnSwitchCheckedChangeListener(null);
        post(new Runnable() { // from class: k5.c
            @Override // java.lang.Runnable
            public final void run() {
                AnimatedSwitch.m24147v(this.f36470e, state, listener);
            }
        });
    }

    /* JADX INFO: renamed from: w */
    public final void m24161w(Map<CompositionSlot, LottieCompositionSpec> compositionMap, SwitchColorScheme colors, Map<TalkbackSlot, String> talkbacks, Long phaseDurationMs, Boolean simpleAnimation, SwitchAnimationStrategy strategy) {
        Intrinsics3.m34267g(compositionMap, "compositionMap");
        Intrinsics3.m34267g(colors, "colors");
        Intrinsics3.m34267g(talkbacks, "talkbacks");
        this.talkback.m24164a(talkbacks);
        if (phaseDurationMs != null) {
            this.phaseDurationMs = phaseDurationMs.longValue();
        }
        if (simpleAnimation != null) {
            this.simpleAnimation = simpleAnimation.booleanValue();
        }
        if (strategy != null) {
            this.animationStrategy = strategy;
        }
        this.compositions.clear();
        for (Map.Entry<CompositionSlot, LottieCompositionSpec> entry : compositionMap.entrySet()) {
            this.compositions.put(entry.getKey(), m24156q(entry.getValue(), colors));
        }
        m24149i();
    }

    /* JADX INFO: renamed from: y */
    public final void m24162y(SwitchState state) {
        Function1<? super Boolean, Unit> function1;
        if (Intrinsics3.m34262b(this.currentState, state)) {
            return;
        }
        if (this.animationInProgress) {
            if (this.currentState.isChecked() != state.isChecked()) {
                m24159t();
                return;
            } else if (!state.mo34379e() && state.mo34376b() == CompositionSlot.Default) {
                this.currentState = state;
                return;
            }
        }
        SwapTiming swapTiming = this.currentState.mo34376b().swapTiming(state.mo34376b());
        boolean z9 = false;
        boolean z10 = swapTiming != SwapTiming.None;
        float fM24158s = state.isChecked() ? m24158s() : m24157r();
        if (state.mo34379e() && m24151k()) {
            z9 = true;
        }
        float progress = this.mainSwitch.getProgress();
        this.currentState = state;
        if (swapTiming == SwapTiming.Now) {
            m24149i();
        }
        if (!state.mo34378d() && (function1 = this.listener) != null) {
            function1.invoke(Boolean.valueOf(state.isChecked()));
        }
        if (!z9 || progress == fM24158s) {
            m24150j(fM24158s);
            return;
        }
        this.animationInProgress = true;
        if (this.simpleAnimation || z10) {
            this.currentAnimator = m24154n(progress, fM24158s, new C6912f());
        } else if (state.isChecked()) {
            this.currentAnimator = m24154n(m24152l(this.animationStrategy.getStart()), m24152l(this.animationStrategy.getRippleStart()), new C6913g());
        } else {
            this.currentAnimator = m24154n(m24152l(this.animationStrategy.getEnd()), m24152l(this.animationStrategy.getRippleEnd()), new C6914h());
        }
    }

    public /* synthetic */ AnimatedSwitch(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    @Override // p442p5.Switch
    public void setSwitchTalkback(int resId) {
        this.talkback.m24165b(getContext().getString(resId));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AnimatedSwitch(Context context, AttributeSet attributeSet, int i10) throws Throwable {
        super(context, attributeSet, i10);
        Intrinsics3.m34267g(context, "context");
        this.talkback = new C6909c();
        this.phaseDurationMs = 300L;
        this.animationStrategy = SwitchAnimationStrategy.a.f36974e;
        this.compositions = new LinkedHashMap();
        this.currentState = SwitchState.c.f36981a;
        LayoutInflater.from(context).inflate(C8500g.f33254H, this);
        View viewFindViewById = findViewById(C8499f.f33242v);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        LottieAnimationView lottieAnimationView = (LottieAnimationView) viewFindViewById;
        this.mainSwitch = lottieAnimationView;
        Ref2 ref2 = new Ref2();
        Ref2 ref3 = new Ref2();
        Ref2 ref4 = new Ref2();
        Ref2 ref5 = new Ref2();
        Ref2 ref6 = new Ref2();
        Ref2 ref7 = new Ref2();
        Ref2 ref8 = new Ref2();
        Ref4 ref9 = new Ref4();
        Ref4 ref10 = new Ref4();
        Ref4 ref11 = new Ref4();
        Ref4 ref12 = new Ref4();
        Ref ref = new Ref();
        int[] AnimatedSwitch = C8503j.f33501a;
        Intrinsics3.m34266f(AnimatedSwitch, "AnimatedSwitch");
        ResourceExtensions.m40385d(context, attributeSet, AnimatedSwitch, 0, 0, new C6907a(ref2, ref3, ref4, ref5, ref6, ref7, ref8, ref9, ref10, ref11, ref12, ref));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i11 = ref2.f36705e;
        if (i11 != 0) {
            linkedHashMap.put(CompositionSlot.Default, new LottieCompositionSpec(i11, ref3.f36705e));
        }
        int i12 = ref4.f36705e;
        if (i12 != 0) {
            linkedHashMap.put(CompositionSlot.Pause, new LottieCompositionSpec(i12, ref5.f36705e));
        }
        m24148x(this, linkedHashMap, new SwitchColorScheme(ref6.f36705e, ref7.f36705e, ref8.f36705e), Maps2.m28281k(Tuples3.m27680a(TalkbackSlot.On, ref9.f36707e), Tuples3.m27680a(TalkbackSlot.Off, ref10.f36707e), Tuples3.m27680a(TalkbackSlot.Paused, ref11.f36707e)), (Long) ref12.f36707e, Boolean.valueOf(ref.f36704e), null, 32, null);
        lottieAnimationView.setProgress(isChecked() ? m24158s() : m24157r());
        setOnClickListener(new View.OnClickListener() { // from class: k5.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnimatedSwitch.m24141d(this.f36469e, view);
            }
        });
    }

    public void setOnSwitchClickListener(View.OnClickListener listener) {
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getAnimationStrategy$common_release$annotations() {
    }
}
