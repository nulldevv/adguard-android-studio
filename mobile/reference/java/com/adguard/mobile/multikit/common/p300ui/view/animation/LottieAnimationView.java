package com.adguard.mobile.multikit.common.p300ui.view.animation;

import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.SparseArray;
import androidx.annotation.RawRes;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.view.animation.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.RenderMode;
import java.io.InputStream;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import org.json.JSONObject;
import p139N8.Charsets;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p455q7.Closeable;
import p455q7.IOStreams;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: LottieAnimationView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 ?2\u00020\u0001:\u0003@ABB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\f2\b\b\u0001\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0011J#\u0010\u0017\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010 \u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010\u0011J\u000f\u0010!\u001a\u00020\fH\u0002¢\u0006\u0004\b!\u0010\u001dJ\u0017\u0010#\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010\u0011J\u000f\u0010$\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010\u001dJ\u0019\u0010%\u001a\u00020\u00192\b\b\u0001\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\fH\u0002¢\u0006\u0004\b'\u0010\u001dJ\u000f\u0010(\u001a\u00020\fH\u0002¢\u0006\u0004\b(\u0010\u001dJ\u0013\u0010*\u001a\u00020\u0019*\u00020)H\u0002¢\u0006\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00101\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u00100R\u0018\u00104\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010:\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00100R\u0016\u0010<\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010.R\u0014\u0010>\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010#¨\u0006C"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;", "Lcom/airbnb/lottie/LottieAnimationView;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/airbnb/lottie/h;", "composition", "Le7/E;", "setComposition", "(Lcom/airbnb/lottie/h;)V", "visibility", "onWindowVisibilityChanged", "(I)V", "rawRes", "setAnimation", "", "jsonString", "cacheKey", "y", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$c;", "getAnimationCase", "()Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$c;", "H", "()V", "O", "loopStartFrame", "K", "L", "loopEndFrame", "I", "J", "G", "(I)Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$c;", "P", "Q", "Lorg/json/JSONObject;", "F", "(Lorg/json/JSONObject;)Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$c;", "", "x", "Z", "playOnReady", "Ljava/lang/Integer;", "compositionRawRes", "z", "Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$c;", "animationStrategy", "Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$b;", "A", "Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$b;", "currentAnimationPhase", "B", "currentRawRes", "C", "wasAnimatingOnWindowHidden", "D", "declaredRepeatCount", "E", "b", "c", DateTokenConverter.CONVERTER_KEY, "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LottieAnimationView extends com.airbnb.lottie.LottieAnimationView {

    /* JADX INFO: renamed from: F */
    public static final AsyncLoggerDecorator f25472F = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(com.airbnb.lottie.LottieAnimationView.class)));

    /* JADX INFO: renamed from: G */
    public static final SparseArray<AbstractC6932c> f25473G = new SparseArray<>();

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public EnumC6931b currentAnimationPhase;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public Integer currentRawRes;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public boolean wasAnimatingOnWindowHidden;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final int declaredRepeatCount;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public boolean playOnReady;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public Integer compositionRawRes;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public AbstractC6932c animationStrategy;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$a */
    /* JADX INFO: compiled from: LottieAnimationView.kt */
    @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, m34209d2 = {"com/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$a", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "Le7/E;", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C6930a implements Animator.AnimatorListener {
        public C6930a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics3.m34267g(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics3.m34267g(animation, "animation");
            if (LottieAnimationView.this.animationStrategy instanceof AbstractC6932c.a) {
                LottieAnimationView.this.m24198J();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            Intrinsics3.m34267g(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics3.m34267g(animation, "animation");
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$b */
    /* JADX INFO: compiled from: LottieAnimationView.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$b;", "", "<init>", "(Ljava/lang/String;I)V", "Start", "Finish", "Loop", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum EnumC6931b {
        Start,
        Finish,
        Loop;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<EnumC6931b> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$c */
    /* JADX INFO: compiled from: LottieAnimationView.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$c;", "", "<init>", "()V", "a", "b", "Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$c$a;", "Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$c$b;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class AbstractC6932c {

        /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$c$a */
        /* JADX INFO: compiled from: LottieAnimationView.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\u0007\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$c$a;", "Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$c;", "", "loopStartFrame", "loopEndFrame", "<init>", "(II)V", "a", "I", "b", "()I", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a extends AbstractC6932c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final int loopStartFrame;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public final int loopEndFrame;

            public a(int i10, int i11) {
                super(null);
                this.loopStartFrame = i10;
                this.loopEndFrame = i11;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getLoopEndFrame() {
                return this.loopEndFrame;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final int getLoopStartFrame() {
                return this.loopStartFrame;
            }
        }

        /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$c$b */
        /* JADX INFO: compiled from: LottieAnimationView.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$c$b;", "Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class b extends AbstractC6932c {

            /* JADX INFO: renamed from: a */
            public static final b f25484a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return -1051644085;
            }

            public String toString() {
                return "Simple";
            }
        }

        public AbstractC6932c() {
        }

        public /* synthetic */ AbstractC6932c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics3.m34267g(context, "context");
    }

    /* JADX INFO: renamed from: M */
    public static final void m24192M(LottieAnimationView this$0, int i10, LottieComposition lottieComposition) {
        Intrinsics3.m34267g(this$0, "this$0");
        Integer num = this$0.currentRawRes;
        if (num != null && num.intValue() == i10) {
            Intrinsics3.m34264d(lottieComposition);
            this$0.setComposition(lottieComposition);
        }
    }

    /* JADX INFO: renamed from: N */
    public static final void m24193N(int i10, Throwable th) {
        f25472F.warn("Failed to load Lottie composition for rawRes=" + i10, th);
    }

    /* JADX INFO: renamed from: F */
    public final AbstractC6932c m24194F(JSONObject jSONObject) {
        return (jSONObject.has("p1") && jSONObject.has("p2")) ? new AbstractC6932c.a(jSONObject.getInt("p1"), jSONObject.getInt("p2")) : AbstractC6932c.b.f25484a;
    }

    /* JADX INFO: renamed from: G */
    public final AbstractC6932c m24195G(@RawRes int rawRes) {
        try {
            InputStream inputStreamOpenRawResource = getContext().getResources().openRawResource(rawRes);
            try {
                Intrinsics3.m34264d(inputStreamOpenRawResource);
                AbstractC6932c abstractC6932cM24194F = m24194F(new JSONObject(new String(IOStreams.m37580c(inputStreamOpenRawResource), Charsets.UTF_8)));
                Closeable.m37581a(inputStreamOpenRawResource, null);
                return abstractC6932cM24194F;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Closeable.m37581a(inputStreamOpenRawResource, th);
                    throw th2;
                }
            }
        } catch (Exception e10) {
            f25472F.warn("Error parsing lottie animation strategy for rawRes=" + rawRes, e10);
            return AbstractC6932c.b.f25484a;
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m24196H() {
        if (!Intrinsics3.m34262b(this.compositionRawRes, this.currentRawRes)) {
            this.playOnReady = true;
            return;
        }
        AbstractC6932c abstractC6932c = this.animationStrategy;
        if (abstractC6932c instanceof AbstractC6932c.a) {
            m24199K(((AbstractC6932c.a) abstractC6932c).getLoopStartFrame());
        } else if (abstractC6932c instanceof AbstractC6932c.b) {
            m24200L();
        } else if (abstractC6932c == null) {
            f25472F.warn("No animation strategy specified");
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m24197I(int loopEndFrame) {
        this.currentAnimationPhase = EnumC6931b.Finish;
        setRepeatCount(0);
        m24586A(loopEndFrame, Integer.MAX_VALUE);
        m24600u();
    }

    /* JADX INFO: renamed from: J */
    public final void m24198J() {
        EnumC6931b enumC6931b;
        EnumC6931b enumC6931b2;
        AbstractC6932c abstractC6932c = this.animationStrategy;
        AbstractC6932c.a aVar = abstractC6932c instanceof AbstractC6932c.a ? (AbstractC6932c.a) abstractC6932c : null;
        if (aVar == null || (enumC6931b = this.currentAnimationPhase) == (enumC6931b2 = EnumC6931b.Loop) || enumC6931b == EnumC6931b.Finish) {
            return;
        }
        this.currentAnimationPhase = enumC6931b2;
        m24586A(aVar.getLoopStartFrame(), aVar.getLoopEndFrame());
        setRepeatCount(-1);
        m24600u();
    }

    /* JADX INFO: renamed from: K */
    public final void m24199K(int loopStartFrame) {
        if (m24596p()) {
            m24589i();
        }
        this.currentAnimationPhase = EnumC6931b.Start;
        setRepeatCount(0);
        m24586A(0, loopStartFrame - 1);
        m24600u();
    }

    /* JADX INFO: renamed from: L */
    public final void m24200L() {
        if (m24596p()) {
            m24589i();
        }
        if (this.currentAnimationPhase == EnumC6931b.Finish) {
            setProgress(0.0f);
        }
        this.currentAnimationPhase = EnumC6931b.Start;
        setRepeatCount(this.declaredRepeatCount);
        m24600u();
    }

    /* JADX INFO: renamed from: O */
    public final void m24201O() {
        this.playOnReady = false;
        if (Intrinsics3.m34262b(this.compositionRawRes, this.currentRawRes)) {
            AbstractC6932c abstractC6932c = this.animationStrategy;
            if (abstractC6932c instanceof AbstractC6932c.a) {
                m24197I(((AbstractC6932c.a) abstractC6932c).getLoopEndFrame());
            } else {
                if ((abstractC6932c instanceof AbstractC6932c.b) || abstractC6932c != null) {
                    return;
                }
                f25472F.warn("No animation strategy specified");
            }
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m24202P() {
        this.wasAnimatingOnWindowHidden = m24596p();
        if (m24596p()) {
            m24599t();
        }
    }

    /* JADX INFO: renamed from: Q */
    public final void m24203Q() {
        if (this.wasAnimatingOnWindowHidden) {
            this.wasAnimatingOnWindowHidden = false;
            m24602w();
        }
    }

    /* JADX INFO: renamed from: getAnimationCase, reason: from getter */
    public final AbstractC6932c getAnimationStrategy() {
        return this.animationStrategy;
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int visibility) {
        super.onWindowVisibilityChanged(visibility);
        if (visibility == 0) {
            m24203Q();
        } else {
            m24202P();
        }
    }

    @Override // com.airbnb.lottie.LottieAnimationView
    public void setAnimation(@RawRes final int rawRes) {
        Integer num = this.currentRawRes;
        if (num != null && num.intValue() == rawRes) {
            return;
        }
        this.currentRawRes = Integer.valueOf(rawRes);
        SparseArray<AbstractC6932c> sparseArray = f25473G;
        AbstractC6932c abstractC6932cM24195G = sparseArray.get(rawRes);
        if (abstractC6932cM24195G == null) {
            abstractC6932cM24195G = m24195G(rawRes);
            sparseArray.put(rawRes, abstractC6932cM24195G);
        }
        this.animationStrategy = abstractC6932cM24195G;
        if (getComposition() == null) {
            super.setAnimation(rawRes);
        } else {
            LottieCompositionFactory.m24670t(getContext(), rawRes).m24571d(new LottieListener() { // from class: l5.b
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    LottieAnimationView.m24192M(this.f36967a, rawRes, (LottieComposition) obj);
                }
            }).m24570c(new LottieListener() { // from class: l5.c
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    LottieAnimationView.m24193N(rawRes, (Throwable) obj);
                }
            });
        }
    }

    @Override // com.airbnb.lottie.LottieAnimationView
    public void setComposition(LottieComposition composition) {
        Intrinsics3.m34267g(composition, "composition");
        this.compositionRawRes = this.currentRawRes;
        super.setComposition(composition);
        if (this.playOnReady) {
            this.playOnReady = false;
            m24196H();
        }
    }

    @Override // com.airbnb.lottie.LottieAnimationView
    /* JADX INFO: renamed from: y */
    public void mo24204y(String jsonString, String cacheKey) {
        super.mo24204y(jsonString, cacheKey);
        try {
            if (jsonString == null) {
                return;
            }
            this.animationStrategy = m24194F(new JSONObject(jsonString));
        } catch (Exception e10) {
            f25472F.warn("Error parsing lottie animation " + jsonString, e10);
        }
    }

    public /* synthetic */ LottieAnimationView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LottieAnimationView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics3.m34267g(context, "context");
        this.declaredRepeatCount = getRepeatCount();
        m24592l(true);
        setRenderMode(RenderMode.HARDWARE);
        m24587g(new C6930a());
    }
}
