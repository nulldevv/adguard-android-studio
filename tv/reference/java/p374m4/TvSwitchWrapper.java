package p374m4;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.annotation.AttrRes;
import androidx.annotation.StyleRes;
import androidx.core.view.OneShotPreDrawListener;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p274ui.extension.StateListExtensions;
import com.google.android.material.materialswitch.MaterialSwitch;
import p012B2.ResourceExtensions;
import p016B6.InterfaceC0107a;
import p362l2.C6502b;
import p362l2.C6505e;
import p362l2.C6509i;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Ref2;
import p522kotlin.jvm.internal.Ref3;

/* JADX INFO: renamed from: m4.f, reason: use source file name */
/* JADX INFO: compiled from: TvSwitchWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u0000 L2\u00020\u00012\u00020\u0001:\u0001MBi\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0019\u0010\u0018J%\u0010\u001b\u001a\u00020\u00162\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0016\u0018\u00010\nH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u00020\u00162\b\u0010 \u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u0002H\u0016¢\u0006\u0004\b$\u0010%J\u0019\u0010'\u001a\u00020\u00162\b\u0010&\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b'\u0010(J+\u0010*\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00160\nH\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0016H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\rH\u0016¢\u0006\u0004\b.\u0010\u0018J\u0017\u00100\u001a\u00020\u00162\u0006\u0010/\u001a\u00020\u0002H\u0016¢\u0006\u0004\b0\u0010%J\u0017\u00101\u001a\u00020\u00162\u0006\u0010/\u001a\u00020\u0002H\u0016¢\u0006\u0004\b1\u0010%J\u001d\u00104\u001a\u00020\u00162\u0006\u00102\u001a\u00020\r2\u0006\u00103\u001a\u00020\r¢\u0006\u0004\b4\u00105J\u0011\u00106\u001a\u00020\u0016*\u00020\u000b¢\u0006\u0004\b6\u00107J\u0019\u00109\u001a\u00020\u0016*\u0002082\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b9\u0010:J%\u0010<\u001a\u00020\u00162\u0014\u0010;\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nH\u0002¢\u0006\u0004\b<\u0010\u001cR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010=R\u0016\u0010\u0004\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010=R\u0016\u0010\u0005\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010=R\u0016\u0010\u0006\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010=R\u0016\u0010\u0007\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010=R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010?R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010@R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010AR$\u0010C\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0016\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010BR\u0018\u0010E\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010DR\u0018\u0010G\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010FR\u0016\u0010I\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010=R\u0016\u0010K\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010=¨\u0006N"}, m19802d2 = {"Lm4/f;", "", "", "switchMarginStart", "switchMarginEnd", "switchMarginTop", "switchMarginBottom", "switchVerticalGravity", "", "switchTalkback", "Lkotlin/Function1;", "Lcom/google/android/material/materialswitch/MaterialSwitch;", "findSwitchById", "", "checked", "Lkotlin/Function0;", "getParentEnabled", "<init>", "(IIIIILjava/lang/String;Lkotlin/jvm/functions/Function1;ZLB6/a;)V", "isChecked", "()Z", "p0", "Lm6/E;", "setChecked", "(Z)V", "g", "listener", "k", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/view/View$OnClickListener;", "l", "(Landroid/view/View$OnClickListener;)V", "enabled", "m", "(Ljava/lang/Boolean;)V", "resId", "n", "(I)V", "text", "o", "(Ljava/lang/String;)V", "onCheckChanged", "r", "(ZLkotlin/jvm/functions/Function1;)V", "toggle", "()V", "h", "attrId", "p", "q", "gainFocus", "isParentEnabled", "e", "(ZZ)V", IntegerTokenConverter.CONVERTER_KEY, "(Lcom/google/android/material/materialswitch/MaterialSwitch;)V", "Landroid/widget/CompoundButton;", DateTokenConverter.CONVERTER_KEY, "(Landroid/widget/CompoundButton;Z)V", "findViewById", "f", "I", "j", "Ljava/lang/String;", "Z", "LB6/a;", "Lkotlin/jvm/functions/Function1;", "onCheckedChangeListener", "Lcom/google/android/material/materialswitch/MaterialSwitch;", "switchView", "Ljava/lang/Boolean;", "switchViewCustomEnabled", "s", "thumbTintAttrId", "t", "trackTintAttrId", "u", "a", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvSwitchWrapper implements Checkable {

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int switchMarginStart;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int switchMarginEnd;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int switchMarginTop;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public int switchMarginBottom;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public int switchVerticalGravity;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public String switchTalkback;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final boolean checked;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final InterfaceC0107a<Boolean> getParentEnabled;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public Function1<? super Boolean, Unit> onCheckedChangeListener;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public MaterialSwitch switchView;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public Boolean switchViewCustomEnabled;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public int thumbTintAttrId;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public int trackTintAttrId;

    /* JADX INFO: renamed from: m4.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TvSwitchWrapper.kt */
    @Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"Lm4/f$a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "set", "", "defStyleAttr", "defStyleRes", "Lkotlin/Function1;", "Lcom/google/android/material/materialswitch/MaterialSwitch;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "Lm4/f;", "a", "(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;LB6/a;)Lm4/f;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: m4.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TvSwitchWrapper.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/res/TypedArray;", "Lm6/E;", "a", "(Landroid/content/res/TypedArray;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7836a extends Lambda implements Function1<TypedArray, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref2 f18401e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref2 f18402i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref2 f18403j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Ref2 f18404k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Ref2 f18405l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Ref3<String> f18406m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7836a(Ref2 ref2, Ref2 ref3, Ref2 ref4, Ref2 ref5, Ref2 ref6, Ref3<String> ref7) {
                super(1);
                this.f18401e = ref2;
                this.f18402i = ref3;
                this.f18403j = ref4;
                this.f18404k = ref5;
                this.f18405l = ref6;
                this.f18406m = ref7;
            }

            /* JADX WARN: Type inference failed for: r4v1, types: [T, java.lang.String] */
            /* JADX INFO: renamed from: a */
            public final void m21468a(TypedArray useStyledAttributes) {
                Intrinsics.m19859f(useStyledAttributes, "$this$useStyledAttributes");
                this.f18401e.f16744e = useStyledAttributes.getResourceId(C6509i.f17314Z5, 0);
                this.f18402i.f16744e = useStyledAttributes.getResourceId(C6509i.f17306Y5, 0);
                this.f18403j.f16744e = useStyledAttributes.getResourceId(C6509i.f17322a6, 0);
                this.f18404k.f16744e = useStyledAttributes.getResourceId(C6509i.f17298X5, 0);
                this.f18405l.f16744e = useStyledAttributes.getInt(C6509i.f17338c6, 1);
                this.f18406m.f16745e = useStyledAttributes.getString(C6509i.f17330b6);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TypedArray typedArray) {
                m21468a(typedArray);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: m4.f$a$b */
        /* JADX INFO: compiled from: TvSwitchWrapper.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/res/TypedArray;", "Lm4/f;", "a", "(Landroid/content/res/TypedArray;)Lm4/f;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<TypedArray, TvSwitchWrapper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref2 f18407e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref2 f18408i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref2 f18409j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Ref2 f18410k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Ref2 f18411l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Ref3<String> f18412m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ Function1<Integer, MaterialSwitch> f18413n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ InterfaceC0107a<Boolean> f18414o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(Ref2 ref2, Ref2 ref3, Ref2 ref4, Ref2 ref5, Ref2 ref6, Ref3<String> ref7, Function1<? super Integer, ? extends MaterialSwitch> function1, InterfaceC0107a<Boolean> interfaceC0107a) {
                super(1);
                this.f18407e = ref2;
                this.f18408i = ref3;
                this.f18409j = ref4;
                this.f18410k = ref5;
                this.f18411l = ref6;
                this.f18412m = ref7;
                this.f18413n = function1;
                this.f18414o = interfaceC0107a;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TvSwitchWrapper invoke(TypedArray useStyledAttributes) {
                Intrinsics.m19859f(useStyledAttributes, "$this$useStyledAttributes");
                return new TvSwitchWrapper(this.f18407e.f16744e, this.f18408i.f16744e, this.f18409j.f16744e, this.f18410k.f16744e, this.f18411l.f16744e, this.f18412m.f16745e, this.f18413n, false, this.f18414o, 128, null);
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final TvSwitchWrapper m21467a(Context context, AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes, Function1<? super Integer, ? extends MaterialSwitch> findViewById, InterfaceC0107a<Boolean> getParentEnabled) throws Throwable {
            Intrinsics.m19859f(context, "context");
            Intrinsics.m19859f(findViewById, "findViewById");
            Intrinsics.m19859f(getParentEnabled, "getParentEnabled");
            Ref2 ref2 = new Ref2();
            Ref2 ref3 = new Ref2();
            Ref2 ref4 = new Ref2();
            Ref2 ref5 = new Ref2();
            Ref2 ref6 = new Ref2();
            ref6.f16744e = 1;
            Ref3 ref7 = new Ref3();
            int[] TvEndSwitch = C6509i.f17290W5;
            Intrinsics.m19858e(TvEndSwitch, "TvEndSwitch");
            ResourceExtensions.m290c(context, set, TvEndSwitch, defStyleAttr, defStyleRes, new C7836a(ref2, ref4, ref3, ref5, ref6, ref7));
            int[] TvEndSwitch2 = C6509i.f17290W5;
            Intrinsics.m19858e(TvEndSwitch2, "TvEndSwitch");
            return (TvSwitchWrapper) ResourceExtensions.m290c(context, set, TvEndSwitch2, defStyleAttr, defStyleRes, new b(ref2, ref4, ref3, ref5, ref6, ref7, findViewById, getParentEnabled));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: m4.f$b */
    /* JADX INFO: compiled from: View.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m19802d2 = {"Lm6/E;", "run", "()V", "androidx/core/view/ViewKt$doOnPreDraw$1", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b implements Runnable {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f18415e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f18416i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ MaterialSwitch f18417j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ int[] f18418k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ int[] f18419l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ TvSwitchWrapper f18420m;

        public b(View view, boolean z9, MaterialSwitch materialSwitch, int[] iArr, int[] iArr2, TvSwitchWrapper tvSwitchWrapper) {
            this.f18415e = view;
            this.f18416i = z9;
            this.f18417j = materialSwitch;
            this.f18418k = iArr;
            this.f18419l = iArr2;
            this.f18420m = tvSwitchWrapper;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ColorStateList colorStateListM12058a;
            if (!this.f18416i) {
                TvSwitchWrapper tvSwitchWrapper = this.f18420m;
                tvSwitchWrapper.m21465q(tvSwitchWrapper.trackTintAttrId);
                TvSwitchWrapper tvSwitchWrapper2 = this.f18420m;
                tvSwitchWrapper2.m21464p(tvSwitchWrapper2.thumbTintAttrId);
                return;
            }
            MaterialSwitch materialSwitch = this.f18417j;
            ColorStateList thumbTintList = materialSwitch.getThumbTintList();
            ColorStateList colorStateListM12058a2 = null;
            if (thumbTintList != null) {
                Intrinsics.m19856c(thumbTintList);
                colorStateListM12058a = StateListExtensions.m12058a(thumbTintList, this.f18418k, this.f18419l);
            } else {
                colorStateListM12058a = null;
            }
            materialSwitch.setThumbTintList(colorStateListM12058a);
            MaterialSwitch materialSwitch2 = this.f18417j;
            ColorStateList trackTintList = materialSwitch2.getTrackTintList();
            if (trackTintList != null) {
                Intrinsics.m19856c(trackTintList);
                colorStateListM12058a2 = StateListExtensions.m12058a(trackTintList, this.f18418k, this.f18419l);
            }
            materialSwitch2.setTrackTintList(colorStateListM12058a2);
        }
    }

    public TvSwitchWrapper(int i9, int i10, int i11, int i12, int i13, String str, Function1<? super Integer, ? extends MaterialSwitch> function1, boolean z9, InterfaceC0107a<Boolean> interfaceC0107a) {
        this.switchMarginStart = i9;
        this.switchMarginEnd = i10;
        this.switchMarginTop = i11;
        this.switchMarginBottom = i12;
        this.switchVerticalGravity = i13;
        this.switchTalkback = str;
        this.checked = z9;
        this.getParentEnabled = interfaceC0107a;
        this.thumbTintAttrId = C6502b.f16948b0;
        this.trackTintAttrId = C6502b.f16950c0;
        m21455f(function1);
    }

    /* JADX INFO: renamed from: j */
    public static final void m21452j(TvSwitchWrapper this$0, CompoundButton compoundButton, boolean z9) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(compoundButton, "<anonymous parameter 0>");
        Function1<? super Boolean, Unit> function1 = this$0.onCheckedChangeListener;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z9));
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m21453d(CompoundButton compoundButton, boolean z9) {
        Intrinsics.m19859f(compoundButton, "<this>");
        compoundButton.setChecked(z9);
        compoundButton.jumpDrawablesToCurrentState();
    }

    /* JADX INFO: renamed from: e */
    public final void m21454e(boolean gainFocus, boolean isParentEnabled) {
        Boolean bool = this.switchViewCustomEnabled;
        if (bool != null) {
            isParentEnabled = bool.booleanValue();
        }
        int[] iArr = {R.attr.state_focused, R.attr.state_checked, isParentEnabled ? 16842910 : -16842910};
        int[] iArr2 = {R.attr.state_focused, -16842912, isParentEnabled ? 16842910 : -16842910};
        MaterialSwitch materialSwitch = this.switchView;
        if (materialSwitch != null) {
            OneShotPreDrawListener.add(materialSwitch, new b(materialSwitch, gainFocus, materialSwitch, iArr, iArr2, this));
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m21455f(Function1<? super Integer, ? extends MaterialSwitch> findViewById) {
        MaterialSwitch materialSwitchInvoke = findViewById.invoke(Integer.valueOf(C6505e.f17027W));
        if (materialSwitchInvoke != null) {
            materialSwitchInvoke.setChecked(this.checked);
            C6579c.m21440a(materialSwitchInvoke, this.switchVerticalGravity, (480 & 2) != 0 ? 0 : this.switchMarginStart, (480 & 4) != 0 ? 0 : this.switchMarginEnd, (480 & 8) != 0 ? 0 : this.switchMarginTop, (480 & 16) != 0 ? 0 : this.switchMarginBottom, (480 & 32) != 0 ? 0 : 0, (480 & 64) != 0 ? 0 : 0, (480 & 128) != 0 ? 0 : 0, (480 & 256) == 0 ? 0 : 0);
            materialSwitchInvoke.setContentDescription(this.switchTalkback);
            m21458i(materialSwitchInvoke);
        } else {
            materialSwitchInvoke = null;
        }
        this.switchView = materialSwitchInvoke;
    }

    /* JADX INFO: renamed from: g */
    public void m21456g(boolean checked) {
        MaterialSwitch materialSwitch = this.switchView;
        if (materialSwitch != null) {
            materialSwitch.setOnCheckedChangeListener(null);
            m21453d(materialSwitch, checked);
            m21458i(materialSwitch);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m21457h(boolean enabled) {
        MaterialSwitch materialSwitch;
        if (this.switchViewCustomEnabled != null || (materialSwitch = this.switchView) == null) {
            return;
        }
        materialSwitch.setEnabled(enabled);
    }

    /* JADX INFO: renamed from: i */
    public final void m21458i(MaterialSwitch materialSwitch) {
        Intrinsics.m19859f(materialSwitch, "<this>");
        materialSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: m4.e
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z9) {
                TvSwitchWrapper.m21452j(this.f18386a, compoundButton, z9);
            }
        });
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        MaterialSwitch materialSwitch = this.switchView;
        if (materialSwitch != null) {
            return materialSwitch.isChecked();
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public void m21459k(Function1<? super Boolean, Unit> listener) {
        this.onCheckedChangeListener = listener;
    }

    /* JADX INFO: renamed from: l */
    public void m21460l(View.OnClickListener listener) {
        MaterialSwitch materialSwitch = this.switchView;
        if (materialSwitch != null) {
            materialSwitch.setOnClickListener(listener);
        }
        MaterialSwitch materialSwitch2 = this.switchView;
        if (materialSwitch2 == null) {
            return;
        }
        materialSwitch2.setClickable(false);
    }

    /* JADX INFO: renamed from: m */
    public void m21461m(Boolean enabled) {
        this.switchViewCustomEnabled = enabled;
        MaterialSwitch materialSwitch = this.switchView;
        if (materialSwitch == null) {
            return;
        }
        if (enabled == null) {
            enabled = this.getParentEnabled.invoke();
        }
        materialSwitch.setEnabled(enabled.booleanValue());
    }

    /* JADX INFO: renamed from: n */
    public void m21462n(int resId) {
        MaterialSwitch materialSwitch = this.switchView;
        if (materialSwitch != null) {
            materialSwitch.setContentDescription(materialSwitch.getContext().getString(resId));
        }
    }

    /* JADX INFO: renamed from: o */
    public void m21463o(String text) {
        MaterialSwitch materialSwitch = this.switchView;
        if (materialSwitch == null) {
            return;
        }
        materialSwitch.setContentDescription(text);
    }

    /* JADX INFO: renamed from: p */
    public void m21464p(int attrId) {
        MaterialSwitch materialSwitch = this.switchView;
        Context context = materialSwitch != null ? materialSwitch.getContext() : null;
        if (context == null) {
            return;
        }
        if (attrId != 0) {
            this.thumbTintAttrId = attrId;
            MaterialSwitch materialSwitch2 = this.switchView;
            if (materialSwitch2 == null) {
                return;
            }
            materialSwitch2.setThumbTintList(context.getColorStateList(ResourceExtensions.m288a(context, attrId)));
            return;
        }
        int i9 = C6502b.f16948b0;
        this.thumbTintAttrId = i9;
        MaterialSwitch materialSwitch3 = this.switchView;
        if (materialSwitch3 == null) {
            return;
        }
        materialSwitch3.setThumbTintList(context.getColorStateList(ResourceExtensions.m288a(context, i9)));
    }

    /* JADX INFO: renamed from: q */
    public void m21465q(int attrId) {
        MaterialSwitch materialSwitch = this.switchView;
        Context context = materialSwitch != null ? materialSwitch.getContext() : null;
        if (context == null) {
            return;
        }
        if (attrId != 0) {
            this.trackTintAttrId = attrId;
            MaterialSwitch materialSwitch2 = this.switchView;
            if (materialSwitch2 == null) {
                return;
            }
            materialSwitch2.setTrackTintList(context.getColorStateList(ResourceExtensions.m288a(context, attrId)));
            return;
        }
        int i9 = C6502b.f16950c0;
        this.trackTintAttrId = i9;
        MaterialSwitch materialSwitch3 = this.switchView;
        if (materialSwitch3 == null) {
            return;
        }
        materialSwitch3.setTrackTintList(context.getColorStateList(ResourceExtensions.m288a(context, i9)));
    }

    /* JADX INFO: renamed from: r */
    public void m21466r(boolean checked, Function1<? super Boolean, Unit> onCheckChanged) {
        Intrinsics.m19859f(onCheckChanged, "onCheckChanged");
        m21456g(checked);
        m21459k(onCheckChanged);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean p9) {
        MaterialSwitch materialSwitch = this.switchView;
        if (materialSwitch == null) {
            return;
        }
        materialSwitch.setChecked(p9);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        MaterialSwitch materialSwitch = this.switchView;
        if (materialSwitch != null) {
            materialSwitch.toggle();
        }
    }

    public /* synthetic */ TvSwitchWrapper(int i9, int i10, int i11, int i12, int i13, String str, Function1 function1, boolean z9, InterfaceC0107a interfaceC0107a, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(i9, i10, i11, i12, i13, str, function1, (i14 & 128) != 0 ? false : z9, interfaceC0107a);
    }
}
