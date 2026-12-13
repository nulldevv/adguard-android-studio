package p570o2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.text.HtmlCompat;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.view.construct.support.Ellipsize;
import java.util.Arrays;
import p026C5.Holder;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p315e.C7986b;
import p315e.C7990f;
import p315e.C7996l;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p376j5.CustomizableLinkMovementMethod;
import p442p5.EndImage;
import p442p5.MiddleTextBlock;
import p442p5.StartImage;
import p442p5.Switch;
import p488t7.InterfaceC10177a;
import p538y3.ColorExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: o2.I, reason: use source file name */
/* JADX INFO: compiled from: GenericRows.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a-\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a-\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001aC\u0010\u0012\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e2\u0006\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a%\u0010\u0019\u001a\u00020\u0018\"\b\b\u0000\u0010\u0015*\u00020\u0014*\u00028\u00002\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a9\u0010\u001f\u001a\u00020\u0018\"\f\b\u0000\u0010\u0015*\u00020\u001b*\u00020\u001c*\u00028\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a)\u0010!\u001a\u00020\u0018\"\f\b\u0000\u0010\u0015*\u00020\u001b*\u00020\u001c*\u00028\u00002\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b!\u0010\"\u001a/\u0010%\u001a\u00020\u0018\"\b\b\u0000\u0010\u0015*\u00020\u001b*\u00028\u00002\u0006\u0010\r\u001a\u00020\f2\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b%\u0010&\u001a\u001d\u0010'\u001a\u00020\u0018\"\b\b\u0000\u0010\u0015*\u00020\u001b*\u00028\u0000H\u0002¢\u0006\u0004\b'\u0010(\u001a]\u00100\u001a\u00020\u0018\"\f\b\u0000\u0010\u0015*\u00020\u001b*\u00020\u001c*\u00028\u00002\b\u0010*\u001a\u0004\u0018\u00010)2\u0014\u0010,\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010+\u0012\u0004\u0012\u00020\u00180\u00042\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00180\u00042\u0006\u0010/\u001a\u00020-H\u0002¢\u0006\u0004\b0\u00101\u001a1\u00103\u001a\u00020\u0018\"\f\b\u0000\u0010\u0015*\u00020\u001b*\u000202*\u00028\u00002\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b3\u00104\u001a+\u00107\u001a\u00020\u0018\"\f\b\u0000\u0010\u0015*\u00020\u001b*\u000202*\u00028\u00002\b\u00106\u001a\u0004\u0018\u000105H\u0002¢\u0006\u0004\b7\u00108\u001aO\u0010=\u001a\u00020\u0018\"\f\b\u0000\u0010\u0015*\u00020\u001b*\u000209*\u00028\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010;\u001a\u00020:2\u0006\u0010\t\u001a\u00020\b2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eH\u0002¢\u0006\u0004\b=\u0010>\u001a)\u0010@\u001a\u00020\u0018\"\f\b\u0000\u0010\u0015*\u00020\u001b*\u000209*\u00028\u00002\u0006\u0010?\u001a\u00020)H\u0002¢\u0006\u0004\b@\u0010A\u001a=\u0010B\u001a\u00020\u0018\"\u0010\b\u0000\u0010\u0015*\u00020\u001b*\u000202*\u00020\u001c*\u00028\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\bB\u0010 ¨\u0006C"}, m34209d2 = {"Lo2/D0;", "T", "Lo2/A0;", Action.KEY_ATTRIBUTE, "Lkotlin/Function1;", "", "t", "(Lo2/A0;)Lkotlin/jvm/functions/Function1;", "Lo2/s0;", "snapshot", "s", "(Lo2/s0;)Lkotlin/jvm/functions/Function1;", "Lo2/z0;", "host", "LC5/a;", "holder", "otherHolder", "otherSnapshot", "u", "(Lo2/z0;Lo2/A0;LC5/a;LC5/a;Lo2/s0;)Z", "Lp5/d;", "V", "Lo2/q0;", "image", "Le7/E;", "m", "(Lp5/d;Lo2/q0;)V", "Landroid/view/View;", "Lp5/j;", "Lo2/y0;", "descriptor", "q", "(Landroid/view/View;Lo2/z0;Lo2/y0;Lo2/s0;)V", "j", "(Landroid/view/View;Lo2/z0;)V", "Lo2/n0;", "content", "l", "(Landroid/view/View;Lo2/z0;Lo2/n0;)V", "r", "(Landroid/view/View;)V", "Lo2/F0;", "text", "", "write", "", "paint", "defaultColorAttr", IntegerTokenConverter.CONVERTER_KEY, "(Landroid/view/View;Lo2/F0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;I)V", "Lp5/l;", "n", "(Landroid/view/View;Lo2/y0;Lo2/s0;)V", "LX4/a;", "strategy", "k", "(Landroid/view/View;LX4/a;)V", "Lp5/m;", "Lo2/t0$f;", "switch", "stateHolder", "o", "(Landroid/view/View;Lo2/z0;Lo2/A0;Lo2/t0$f;Lo2/s0;LC5/a;)V", "title", "p", "(Landroid/view/View;Lo2/F0;)V", "h", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class GenericRows5 {

    /* JADX INFO: renamed from: o2.I$a */
    /* JADX INFO: compiled from: GenericRows.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Landroid/view/View;", "Lp5/j;", "V", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SettingHost f37750e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SettingHost settingHost) {
            super(0);
            this.f37750e = settingHost;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f37750e.mo36142d(SettingConfirmationRequest.f.f38630a);
        }
    }

    /* JADX INFO: renamed from: o2.I$b */
    /* JADX INFO: compiled from: GenericRows.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"Landroid/view/View;", "Lp5/m;", "V", "", "enabled", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<Boolean, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Holder<Boolean> f37751e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RowSnapshot f37752i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ SettingHost f37753j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ SettingBehavior.Switch f37754k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ SettingKey f37755l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Holder<Boolean> holder, RowSnapshot rowSnapshot, SettingHost settingHost, SettingBehavior.Switch r10, SettingKey settingKey) {
            super(1);
            this.f37751e = holder;
            this.f37752i = rowSnapshot;
            this.f37753j = settingHost;
            this.f37754k = r10;
            this.f37755l = settingKey;
        }

        /* JADX INFO: renamed from: a */
        public final void m35557a(boolean z9) {
            this.f37751e.m1362b(Boolean.valueOf(z9));
            RowSnack snack = this.f37752i.getSnack();
            if (snack != null) {
                this.f37753j.mo36143e(snack);
            }
            C12032c0.m35906c(this.f37754k, this.f37755l, z9, this.f37753j);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m35557a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.I$c */
    /* JADX INFO: compiled from: GenericRows.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<CharSequence, Unit> {
        public c(Object obj) {
            super(1, obj, MiddleTextBlock.class, "setMiddleSummary", "setMiddleSummary(Ljava/lang/CharSequence;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m35558b(CharSequence charSequence) {
            ((MiddleTextBlock) this.receiver).setMiddleSummary(charSequence);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CharSequence charSequence) {
            m35558b(charSequence);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.I$d */
    /* JADX INFO: compiled from: GenericRows.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<Integer, Unit> {
        public d(Object obj) {
            super(1, obj, MiddleTextBlock.class, "setMiddleSummaryColorByAttr", "setMiddleSummaryColorByAttr(I)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m35559b(int i10) {
            ((MiddleTextBlock) this.receiver).setMiddleSummaryColorByAttr(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m35559b(num.intValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.I$e */
    /* JADX INFO: compiled from: GenericRows.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function1<CharSequence, Unit> {
        public e(Object obj) {
            super(1, obj, MiddleTextBlock.class, "setMiddleNote", "setMiddleNote(Ljava/lang/CharSequence;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m35560b(CharSequence charSequence) {
            ((MiddleTextBlock) this.receiver).setMiddleNote(charSequence);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CharSequence charSequence) {
            m35560b(charSequence);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.I$f */
    /* JADX INFO: compiled from: GenericRows.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class f extends FunctionReferenceImpl implements Function1<Integer, Unit> {
        public f(Object obj) {
            super(1, obj, MiddleTextBlock.class, "setMiddleNoteColorByAttr", "setMiddleNoteColorByAttr(I)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m35561b(int i10) {
            ((MiddleTextBlock) this.receiver).setMiddleNoteColorByAttr(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m35561b(num.intValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: o2.I$g */
    /* JADX INFO: compiled from: GenericRows.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lo2/D0;", "T", "it", "", "a", "(Lo2/D0;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g<T> extends Lambda implements Function1<T, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RowSnapshot f37756e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(RowSnapshot rowSnapshot) {
            super(1);
            this.f37756e = rowSnapshot;
        }

        /* JADX WARN: Incorrect types in method signature: (TT;)Ljava/lang/Boolean; */
        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(SettingRow it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(Intrinsics3.m34262b(it.getSnapshot(), this.f37756e));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: o2.I$h */
    /* JADX INFO: compiled from: GenericRows.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lo2/D0;", "T", "it", "", "a", "(Lo2/D0;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h<T> extends Lambda implements Function1<T, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SettingKey f37757e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(SettingKey settingKey) {
            super(1);
            this.f37757e = settingKey;
        }

        /* JADX WARN: Incorrect types in method signature: (TT;)Ljava/lang/Boolean; */
        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(SettingRow it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(Intrinsics3.m34262b(it.getDescriptor().getKey(), this.f37757e));
        }
    }

    /* JADX INFO: renamed from: h */
    public static final <V extends View & StartImage & MiddleTextBlock> void m35543h(V v10, SettingHost settingHost, SettingDescriptor settingDescriptor, RowSnapshot rowSnapshot) {
        m35552q(v10, settingHost, settingDescriptor, rowSnapshot);
        m35547l(v10, settingHost, rowSnapshot.getCustomContent());
        m35549n(v10, settingDescriptor, rowSnapshot);
        m35546k(v10, rowSnapshot.getColorStrategy());
    }

    /* JADX INFO: renamed from: i */
    public static final <V extends View & MiddleTextBlock> void m35544i(V v10, SettingText settingText, Function1<? super CharSequence, Unit> function1, Function1<? super Integer, Unit> function2, int i10) {
        CharSequence charSequenceM35509c;
        if (settingText != null) {
            Context context = v10.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            charSequenceM35509c = settingText.m35509c(context);
        } else {
            charSequenceM35509c = null;
        }
        function1.invoke(charSequenceM35509c);
        SettingText.Colored colored = settingText instanceof SettingText.Colored ? (SettingText.Colored) settingText : null;
        if (colored != null) {
            i10 = colored.getAttr();
        }
        function2.invoke(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: j */
    public static final <V extends View & MiddleTextBlock> void m35545j(V v10, SettingHost settingHost) {
        Context context = v10.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        String strM40367c = ColorExtensions.m40367c(ColorExtensions.m40365a(context, C7986b.f27271E), false);
        V v11 = v10;
        Context context2 = v10.getContext();
        Intrinsics3.m34266f(context2, "getContext(...)");
        int i10 = C7996l.f29596Z3;
        v11.setMiddleNote(i10 == 0 ? null : HtmlCompat.fromHtml(context2.getString(i10, Arrays.copyOf(new Object[]{strM40367c, "showPromoActivity"}, 2)), 63));
        v11.setMiddleNoteMovementMethod(new CustomizableLinkMovementMethod(v10, (Tuples<String, ? extends InterfaceC10177a<Unit>>[]) new Tuples[]{Tuples3.m27680a("showPromoActivity", new a(settingHost))}));
    }

    /* JADX INFO: renamed from: k */
    public static final <V extends View & StartImage> void m35546k(V v10, ColorStrategy colorStrategy) {
        if (colorStrategy == null) {
            colorStrategy = ColorStrategy.Normal;
        }
        Switch r10 = v10 instanceof Switch ? (Switch) v10 : null;
        if (r10 != null) {
            ViewColorStrategyExtensions.m13527h(r10, colorStrategy);
        }
        v10.setStartIconTintByColorStrategy(colorStrategy);
    }

    /* JADX INFO: renamed from: l */
    public static final <V extends View> void m35547l(V v10, SettingHost settingHost, RowCustomContent rowCustomContent) {
        ViewGroup viewGroup = (ViewGroup) v10.findViewById(C7990f.f27666J6);
        if (viewGroup == null) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                break;
            }
            View childAt = viewGroup.getChildAt(childCount);
            if (childAt.getId() != C7990f.f27677K6 && childAt.getId() != C7990f.f27655I6 && childAt.getId() != C7990f.f27644H6) {
                viewGroup.removeViewAt(childCount);
            }
        }
        m35553r(v10);
        if (rowCustomContent != null) {
            rowCustomContent.mo35571a(viewGroup, settingHost, v10);
        }
    }

    /* JADX INFO: renamed from: m */
    public static final <V extends EndImage> void m35548m(V v10, RowCustomization2 rowCustomization2) {
        if (rowCustomization2 instanceof RowCustomization2.b) {
            v10.setEndIconVisibility(8);
        } else {
            if (!(rowCustomization2 instanceof RowCustomization2.Icon)) {
                throw new NoWhenBranchMatchedException();
            }
            EndImage.a.m37252a(v10, ((RowCustomization2.Icon) rowCustomization2).getResId(), false, 2, null);
            v10.setEndIconVisibility(0);
        }
    }

    /* JADX INFO: renamed from: n */
    public static final <V extends View & StartImage> void m35549n(V v10, SettingDescriptor settingDescriptor, RowSnapshot rowSnapshot) {
        Integer nonActiveIcon = settingDescriptor.getNonActiveIcon();
        int i10 = 0;
        if (nonActiveIcon != null) {
            Integer icon = Intrinsics3.m34262b(rowSnapshot.getState(), Boolean.TRUE) ? settingDescriptor.getIcon() : nonActiveIcon;
            if (icon != null) {
                v10.mo23412b(icon.intValue(), false);
            }
        } else {
            Integer icon2 = settingDescriptor.getIcon();
            if (icon2 != null) {
                StartImage.a.m37260a(v10, icon2.intValue(), false, 2, null);
            }
        }
        V v11 = v10;
        if (settingDescriptor.getIcon() == null && nonActiveIcon == null) {
            i10 = 8;
        }
        v11.setStartIconVisibility(i10);
    }

    /* JADX INFO: renamed from: o */
    public static final <V extends View & Switch> void m35550o(V v10, SettingHost settingHost, SettingKey settingKey, SettingBehavior.Switch r11, RowSnapshot rowSnapshot, Holder<Boolean> holder) {
        boolean zM34262b;
        Boolean boolM35968c = settingHost.mo36148j().getChoices().m35968c(settingKey);
        boolean z9 = rowSnapshot.getVersion() >= settingHost.mo36148j().getGenerations().m35986d(settingKey);
        if (boolM35968c != null) {
            zM34262b = boolM35968c.booleanValue();
        } else {
            zM34262b = z9 ? Intrinsics3.m34262b(rowSnapshot.getState(), Boolean.TRUE) : v10.isChecked();
        }
        holder.m1362b(Boolean.valueOf(zM34262b));
        V v11 = v10;
        if (v11.isChecked() != zM34262b) {
            v11.setCheckedQuietly(zM34262b);
        }
        v11.setOnSwitchCheckedChangeListener(new b(holder, rowSnapshot, settingHost, r11, settingKey));
    }

    /* JADX INFO: renamed from: p */
    public static final <V extends View & Switch> void m35551p(V v10, SettingText settingText) {
        if (settingText instanceof SettingText.Resource) {
            v10.setSwitchTalkback(((SettingText.Resource) settingText).getResId());
            return;
        }
        if (settingText instanceof SettingText.Raw) {
            v10.setSwitchTalkback(((SettingText.Raw) settingText).getLocalized());
            return;
        }
        V v11 = v10;
        Context context = v10.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        v11.setSwitchTalkback(settingText.m35509c(context).toString());
    }

    /* JADX INFO: renamed from: q */
    public static final <V extends View & MiddleTextBlock> void m35552q(V v10, SettingHost settingHost, SettingDescriptor settingDescriptor, RowSnapshot rowSnapshot) {
        SettingText title = settingDescriptor.getTitle();
        if (title instanceof SettingText.Resource) {
            v10.setMiddleTitle(((SettingText.Resource) title).getResId());
        } else if (title instanceof SettingText.Raw) {
            v10.setMiddleTitle(((SettingText.Raw) title).getLocalized());
        } else {
            Context context = v10.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            v10.setMiddleTitle(title.m35509c(context));
        }
        V v11 = v10;
        v11.setMiddleTitleMaxLines(RowCustomization.m36048c(settingDescriptor));
        SettingText summary = rowSnapshot.getSummary();
        if (summary == null) {
            summary = settingDescriptor.getSummary();
        }
        m35544i(v10, summary, new c(v10), new d(v10), C7986b.f27299t);
        v11.setMiddleSummaryMaxLines(RowCustomization.m36047b(settingDescriptor));
        v11.setMiddleSummaryEllipsize(Ellipsize.End);
        SettingText note = rowSnapshot.getNote();
        if (note == null) {
            note = settingDescriptor.getNote();
        }
        if (note instanceof SettingText.e) {
            m35545j(v10, settingHost);
        } else {
            m35544i(v10, note, new e(v10), new f(v10), C7986b.f27298s);
        }
    }

    /* JADX INFO: renamed from: r */
    public static final <V extends View> void m35553r(V v10) {
        v10.setEnabled(true);
    }

    /* JADX INFO: renamed from: s */
    public static final <T extends SettingRow> Function1<T, Boolean> m35554s(RowSnapshot rowSnapshot) {
        return new g(rowSnapshot);
    }

    /* JADX INFO: renamed from: t */
    public static final <T extends SettingRow> Function1<T, Boolean> m35555t(SettingKey settingKey) {
        return new h(settingKey);
    }

    /* JADX INFO: renamed from: u */
    public static final boolean m35556u(SettingHost settingHost, SettingKey settingKey, Holder<Boolean> holder, Holder<Boolean> holder2, RowSnapshot rowSnapshot) {
        return rowSnapshot.getVersion() < settingHost.mo36148j().getGenerations().m35986d(settingKey) || holder2.m1361a().booleanValue() == holder.m1361a().booleanValue();
    }
}
