package com.adguard.mobile.multikit.common.p274ui.view.animation;

import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.SparseArray;
import androidx.annotation.RawRes;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.p274ui.view.animation.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.RenderMode;
import java.io.InputStream;
import org.json.JSONObject;
import p197V7.Charsets;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p496y6.Closeable;
import p496y6.IOStreams;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: LottieAnimationView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 '2\u00020\u0001:\u0003<=>B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\f2\b\b\u0001\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0011J#\u0010\u0017\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010\u0011J\u000f\u0010 \u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010\u001dJ\u000f\u0010!\u001a\u00020\fH\u0002¢\u0006\u0004\b!\u0010\u001dJ\u0019\u0010\"\u001a\u00020\u00192\b\b\u0001\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010\u001dJ\u000f\u0010%\u001a\u00020\fH\u0002¢\u0006\u0004\b%\u0010\u001dJ\u0013\u0010'\u001a\u00020\u0019*\u00020&H\u0002¢\u0006\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010*R\u0018\u0010.\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00107\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010-R\u0016\u00109\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010*R\u0014\u0010;\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010\u001f¨\u0006?"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;", "Lcom/airbnb/lottie/LottieAnimationView;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/airbnb/lottie/h;", "composition", "Lm6/E;", "setComposition", "(Lcom/airbnb/lottie/h;)V", "visibility", "onWindowVisibilityChanged", "(I)V", "rawRes", "setAnimation", "", "jsonString", "cacheKey", "x", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$c;", "getAnimationCase", "()Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$c;", "G", "()V", "loopStartFrame", "I", "J", "H", "F", "(I)Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$c;", "M", "N", "Lorg/json/JSONObject;", "E", "(Lorg/json/JSONObject;)Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$c;", "", "Z", "playOnReady", "y", "Ljava/lang/Integer;", "compositionRawRes", "z", "Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$c;", "animationStrategy", "Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$b;", "A", "Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$b;", "currentAnimationPhase", "B", "currentRawRes", "C", "wasAnimatingOnWindowHidden", "D", "declaredRepeatCount", "b", "c", DateTokenConverter.CONVERTER_KEY, "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class LottieAnimationView extends com.airbnb.lottie.LottieAnimationView {

    /* JADX INFO: renamed from: F */
    public static final AsyncLoggerDecorator f11036F = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(com.airbnb.lottie.LottieAnimationView.class)));

    /* JADX INFO: renamed from: G */
    public static final SparseArray<AbstractC4320c> f11037G = new SparseArray<>();

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public EnumC4319b currentAnimationPhase;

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
    public AbstractC4320c animationStrategy;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$a */
    /* JADX INFO: compiled from: LottieAnimationView.kt */
    @Metadata(m19801d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, m19802d2 = {"com/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$a", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "Lm6/E;", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class C4318a implements Animator.AnimatorListener {
        public C4318a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.m19859f(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.m19859f(animation, "animation");
            if (LottieAnimationView.this.animationStrategy instanceof AbstractC4320c.a) {
                LottieAnimationView.this.m12156H();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            Intrinsics.m19859f(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.m19859f(animation, "animation");
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$b */
    /* JADX INFO: compiled from: LottieAnimationView.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$b;", "", "<init>", "(Ljava/lang/String;I)V", "Start", "Finish", "Loop", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum EnumC4319b {
        Start,
        Finish,
        Loop;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        public static EnumEntries<EnumC4319b> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$c */
    /* JADX INFO: compiled from: LottieAnimationView.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$c;", "", "<init>", "()V", "a", "b", "Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$c$a;", "Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$c$b;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static abstract class AbstractC4320c {

        /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$c$a */
        /* JADX INFO: compiled from: LottieAnimationView.kt */
        @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\u0007\u0010\n¨\u0006\u000b"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$c$a;", "Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$c;", "", "loopStartFrame", "loopEndFrame", "<init>", "(II)V", "a", "I", "b", "()I", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class a extends AbstractC4320c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final int loopStartFrame;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public final int loopEndFrame;

            public a(int i9, int i10) {
                super(null);
                this.loopStartFrame = i9;
                this.loopEndFrame = i10;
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
        @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$c$b;", "Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class b extends AbstractC4320c {

            /* JADX INFO: renamed from: a */
            public static final b f11048a = new b();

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

        public AbstractC4320c() {
        }

        public /* synthetic */ AbstractC4320c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.m19859f(context, "context");
    }

    /* JADX INFO: renamed from: K */
    public static final void m12151K(LottieAnimationView this$0, int i9, LottieComposition lottieComposition) {
        Intrinsics.m19859f(this$0, "this$0");
        Integer num = this$0.currentRawRes;
        if (num != null && num.intValue() == i9) {
            Intrinsics.m19856c(lottieComposition);
            this$0.setComposition(lottieComposition);
        }
    }

    /* JADX INFO: renamed from: L */
    public static final void m12152L(int i9, Throwable th) {
        f11036F.warn("Failed to load Lottie composition for rawRes=" + i9, th);
    }

    /* JADX INFO: renamed from: E */
    public final AbstractC4320c m12153E(JSONObject jSONObject) {
        return (jSONObject.has("p1") && jSONObject.has("p2")) ? new AbstractC4320c.a(jSONObject.getInt("p1"), jSONObject.getInt("p2")) : AbstractC4320c.b.f11048a;
    }

    /* JADX INFO: renamed from: F */
    public final AbstractC4320c m12154F(@RawRes int rawRes) {
        try {
            InputStream inputStreamOpenRawResource = getContext().getResources().openRawResource(rawRes);
            try {
                Intrinsics.m19856c(inputStreamOpenRawResource);
                AbstractC4320c abstractC4320cM12153E = m12153E(new JSONObject(new String(IOStreams.m26206c(inputStreamOpenRawResource), Charsets.UTF_8)));
                Closeable.m26207a(inputStreamOpenRawResource, null);
                return abstractC4320cM12153E;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Closeable.m26207a(inputStreamOpenRawResource, th);
                    throw th2;
                }
            }
        } catch (Exception e9) {
            f11036F.warn("Error parsing lottie animation strategy for rawRes=" + rawRes, e9);
            return AbstractC4320c.b.f11048a;
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m12155G() {
        if (!Intrinsics.m19854a(this.compositionRawRes, this.currentRawRes)) {
            this.playOnReady = true;
            return;
        }
        AbstractC4320c abstractC4320c = this.animationStrategy;
        if (abstractC4320c instanceof AbstractC4320c.a) {
            m12157I(((AbstractC4320c.a) abstractC4320c).getLoopStartFrame());
        } else if (abstractC4320c instanceof AbstractC4320c.b) {
            m12158J();
        } else if (abstractC4320c == null) {
            f11036F.warn("No animation strategy specified");
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m12156H() {
        EnumC4319b enumC4319b;
        EnumC4319b enumC4319b2;
        AbstractC4320c abstractC4320c = this.animationStrategy;
        AbstractC4320c.a aVar = abstractC4320c instanceof AbstractC4320c.a ? (AbstractC4320c.a) abstractC4320c : null;
        if (aVar == null || (enumC4319b = this.currentAnimationPhase) == (enumC4319b2 = EnumC4319b.Loop) || enumC4319b == EnumC4319b.Finish) {
            return;
        }
        this.currentAnimationPhase = enumC4319b2;
        m12626z(aVar.getLoopStartFrame(), aVar.getLoopEndFrame());
        setRepeatCount(-1);
        m12622u();
    }

    /* JADX INFO: renamed from: I */
    public final void m12157I(int loopStartFrame) {
        if (m12618p()) {
            m12611i();
        }
        this.currentAnimationPhase = EnumC4319b.Start;
        setRepeatCount(0);
        m12626z(0, loopStartFrame - 1);
        m12622u();
    }

    /* JADX INFO: renamed from: J */
    public final void m12158J() {
        if (m12618p()) {
            m12611i();
        }
        if (this.currentAnimationPhase == EnumC4319b.Finish) {
            setProgress(0.0f);
        }
        this.currentAnimationPhase = EnumC4319b.Start;
        setRepeatCount(this.declaredRepeatCount);
        m12622u();
    }

    /* JADX INFO: renamed from: M */
    public final void m12159M() {
        this.wasAnimatingOnWindowHidden = m12618p();
        if (m12618p()) {
            m12621t();
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m12160N() {
        if (this.wasAnimatingOnWindowHidden) {
            this.wasAnimatingOnWindowHidden = false;
            m12623v();
        }
    }

    /* JADX INFO: renamed from: getAnimationCase, reason: from getter */
    public final AbstractC4320c getAnimationStrategy() {
        return this.animationStrategy;
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int visibility) {
        super.onWindowVisibilityChanged(visibility);
        if (visibility == 0) {
            m12160N();
        } else {
            m12159M();
        }
    }

    @Override // com.airbnb.lottie.LottieAnimationView
    public void setAnimation(@RawRes final int rawRes) {
        Integer num = this.currentRawRes;
        if (num != null && num.intValue() == rawRes) {
            return;
        }
        this.currentRawRes = Integer.valueOf(rawRes);
        SparseArray<AbstractC4320c> sparseArray = f11037G;
        AbstractC4320c abstractC4320cM12154F = sparseArray.get(rawRes);
        if (abstractC4320cM12154F == null) {
            abstractC4320cM12154F = m12154F(rawRes);
            sparseArray.put(rawRes, abstractC4320cM12154F);
        }
        this.animationStrategy = abstractC4320cM12154F;
        if (getComposition() == null) {
            super.setAnimation(rawRes);
        } else {
            LottieCompositionFactory.m12690s(getContext(), rawRes).m12594d(new LottieListener() { // from class: h4.a
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    LottieAnimationView.m12151K(this.f13741a, rawRes, (LottieComposition) obj);
                }
            }).m12593c(new LottieListener() { // from class: h4.b
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    LottieAnimationView.m12152L(rawRes, (Throwable) obj);
                }
            });
        }
    }

    @Override // com.airbnb.lottie.LottieAnimationView
    public void setComposition(LottieComposition composition) {
        Intrinsics.m19859f(composition, "composition");
        this.compositionRawRes = this.currentRawRes;
        super.setComposition(composition);
        if (this.playOnReady) {
            this.playOnReady = false;
            m12155G();
        }
    }

    @Override // com.airbnb.lottie.LottieAnimationView
    /* JADX INFO: renamed from: x */
    public void mo12161x(String jsonString, String cacheKey) {
        super.mo12161x(jsonString, cacheKey);
        try {
            if (jsonString == null) {
                return;
            }
            this.animationStrategy = m12153E(new JSONObject(jsonString));
        } catch (Exception e9) {
            f11036F.warn("Error parsing lottie animation " + jsonString, e9);
        }
    }

    public /* synthetic */ LottieAnimationView(Context context, AttributeSet attributeSet, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, (i10 & 4) != 0 ? 0 : i9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LottieAnimationView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        Intrinsics.m19859f(context, "context");
        this.declaredRepeatCount = getRepeatCount();
        m12614l(true);
        setRenderMode(RenderMode.HARDWARE);
        m12609g(new C4318a());
    }
}
