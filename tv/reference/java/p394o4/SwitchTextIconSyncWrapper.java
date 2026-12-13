package p394o4;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.annotation.AttrRes;
import androidx.annotation.StyleRes;
import ch.qos.logback.core.CoreConstants;
import com.adguard.mobile.multikit.common.p274ui.view.ConstructSwitch;
import p012B2.ResourceExtensions;
import p016B6.InterfaceC0107a;
import p362l2.C6509i;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Ref3;

/* JADX INFO: renamed from: o4.m, reason: use source file name */
/* JADX INFO: compiled from: SwitchTextIconSyncWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0000\u0018\u0000 72\u00020\u0001:\u00018BÑ\u0001\b\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\u0014\u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u00110\u0010\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0013\u0012\u0014\u0010\u0017\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0010\u0012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\"\u0010!J\u0019\u0010#\u001a\u00020\u00112\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0004\b#\u0010$J\u0019\u0010%\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0013H\u0000¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u00020\u00112\b\u0010'\u001a\u0004\u0018\u00010\u0013H\u0000¢\u0006\u0004\b(\u0010&J\u0019\u0010)\u001a\u00020\u00112\b\u0010'\u001a\u0004\u0018\u00010\u0013H\u0000¢\u0006\u0004\b)\u0010&J\u0017\u0010*\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b*\u0010!J\u0017\u0010+\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b+\u0010!J\u0013\u0010,\u001a\u00020\u0011*\u00020\u0018H\u0016¢\u0006\u0004\b,\u0010-R\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010.R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010.R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010.R\"\u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u00100R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u00101R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00101R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00101R$\u0010\u0017\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0004\u0012\u00020\u00110\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00100R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106¨\u00069"}, m19802d2 = {"Lo4/m;", "Lo4/n;", "", "checked", "", "switchTalkback", "", "switchMarginStart", "switchMarginTop", "switchMarginEnd", "switchMarginBottom", "switchVerticalGravity", "", "textOn", "textOff", "initialText", "Lkotlin/Function1;", "Lm6/E;", "textSetter", "Landroid/graphics/drawable/Drawable;", "activeStartIcon", "nonActiveStartIcon", "initialIcon", "iconSetter", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructSwitch;", "findSwitchById", "Lkotlin/Function0;", "getParentEnabled", "<init>", "(ZLjava/lang/String;IIIIILjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LB6/a;)V", "toggle", "()V", "h", "(Z)V", "setChecked", "u", "(Ljava/lang/CharSequence;)V", "t", "(Landroid/graphics/drawable/Drawable;)V", "icon", "s", "v", "y", "x", "j", "(Lcom/adguard/mobile/multikit/common/ui/view/ConstructSwitch;)V", "Ljava/lang/CharSequence;", "w", "Lkotlin/jvm/functions/Function1;", "Landroid/graphics/drawable/Drawable;", "z", "A", "B", "C", "LB6/a;", "D", "a", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class SwitchTextIconSyncWrapper extends SwitchWrapper {

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public Drawable initialIcon;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public Function1<? super Drawable, Unit> iconSetter;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final InterfaceC0107a<Boolean> getParentEnabled;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final CharSequence textOn;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final CharSequence textOff;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public CharSequence initialText;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final Function1<CharSequence, Unit> textSetter;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public Drawable activeStartIcon;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public Drawable nonActiveStartIcon;

    /* JADX INFO: renamed from: o4.m$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SwitchTextIconSyncWrapper.kt */
    @Metadata(m19801d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0099\u0001\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0014\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0014\u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u000e0\r2\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00130\r2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m19802d2 = {"Lo4/m$a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "set", "", "defStyleAttr", "defStyleRes", "", "initialText", "Lkotlin/Function1;", "Lm6/E;", "textSetter", "Landroid/graphics/drawable/Drawable;", "initialIcon", "iconSetter", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructSwitch;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "Lo4/m;", "a", "(Landroid/content/Context;Landroid/util/AttributeSet;IILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;Landroid/graphics/drawable/Drawable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LB6/a;)Lo4/m;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: o4.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SwitchTextIconSyncWrapper.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/res/TypedArray;", "Lm6/E;", "a", "(Landroid/content/res/TypedArray;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7845a extends Lambda implements Function1<TypedArray, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref3<CharSequence> f19098e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref3<CharSequence> f19099i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7845a(Ref3<CharSequence> ref3, Ref3<CharSequence> ref4) {
                super(1);
                this.f19098e = ref3;
                this.f19099i = ref4;
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.String] */
            /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.String] */
            /* JADX INFO: renamed from: a */
            public final void m22624a(TypedArray useStyledAttributes) {
                Intrinsics.m19859f(useStyledAttributes, "$this$useStyledAttributes");
                this.f19098e.f16745e = useStyledAttributes.getString(C6509i.f17170H5);
                this.f19099i.f16745e = useStyledAttributes.getString(C6509i.f17162G5);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TypedArray typedArray) {
                m22624a(typedArray);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: o4.m$a$b */
        /* JADX INFO: compiled from: SwitchTextIconSyncWrapper.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/res/TypedArray;", "Lm6/E;", "a", "(Landroid/content/res/TypedArray;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<TypedArray, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref3<Drawable> f19100e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref3<Drawable> f19101i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Ref3<Drawable> ref3, Ref3<Drawable> ref4) {
                super(1);
                this.f19100e = ref3;
                this.f19101i = ref4;
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [T, android.graphics.drawable.Drawable] */
            /* JADX WARN: Type inference failed for: r3v1, types: [T, android.graphics.drawable.Drawable] */
            /* JADX INFO: renamed from: a */
            public final void m22625a(TypedArray useStyledAttributes) {
                Intrinsics.m19859f(useStyledAttributes, "$this$useStyledAttributes");
                this.f19100e.f16745e = useStyledAttributes.getDrawable(C6509i.f17138D5);
                this.f19101i.f16745e = useStyledAttributes.getDrawable(C6509i.f17146E5);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TypedArray typedArray) {
                m22625a(typedArray);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: o4.m$a$c */
        /* JADX INFO: compiled from: SwitchTextIconSyncWrapper.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/res/TypedArray;", "Lm6/E;", "a", "(Landroid/content/res/TypedArray;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<TypedArray, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref3<String> f19102e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Ref3<String> ref3) {
                super(1);
                this.f19102e = ref3;
            }

            /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.String] */
            /* JADX INFO: renamed from: a */
            public final void m22626a(TypedArray useStyledAttributes) {
                Intrinsics.m19859f(useStyledAttributes, "$this$useStyledAttributes");
                this.f19102e.f16745e = useStyledAttributes.getString(C6509i.f17381i1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TypedArray typedArray) {
                m22626a(typedArray);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: o4.m$a$d */
        /* JADX INFO: compiled from: SwitchTextIconSyncWrapper.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/res/TypedArray;", "Lo4/m;", "a", "(Landroid/content/res/TypedArray;)Lo4/m;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<TypedArray, SwitchTextIconSyncWrapper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f19103e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref3<String> f19104i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref3<CharSequence> f19105j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Ref3<CharSequence> f19106k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ CharSequence f19107l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Function1<CharSequence, Unit> f19108m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ Ref3<Drawable> f19109n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ Ref3<Drawable> f19110o;

            /* JADX INFO: renamed from: p */
            public final /* synthetic */ Drawable f19111p;

            /* JADX INFO: renamed from: q */
            public final /* synthetic */ Function1<Drawable, Unit> f19112q;

            /* JADX INFO: renamed from: r */
            public final /* synthetic */ Function1<Integer, ConstructSwitch> f19113r;

            /* JADX INFO: renamed from: s */
            public final /* synthetic */ InterfaceC0107a<Boolean> f19114s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public d(boolean z9, Ref3<String> ref3, Ref3<CharSequence> ref4, Ref3<CharSequence> ref5, CharSequence charSequence, Function1<? super CharSequence, Unit> function1, Ref3<Drawable> ref6, Ref3<Drawable> ref7, Drawable drawable, Function1<? super Drawable, Unit> function2, Function1<? super Integer, ConstructSwitch> function3, InterfaceC0107a<Boolean> interfaceC0107a) {
                super(1);
                this.f19103e = z9;
                this.f19104i = ref3;
                this.f19105j = ref4;
                this.f19106k = ref5;
                this.f19107l = charSequence;
                this.f19108m = function1;
                this.f19109n = ref6;
                this.f19110o = ref7;
                this.f19111p = drawable;
                this.f19112q = function2;
                this.f19113r = function3;
                this.f19114s = interfaceC0107a;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SwitchTextIconSyncWrapper invoke(TypedArray useStyledAttributes) {
                Intrinsics.m19859f(useStyledAttributes, "$this$useStyledAttributes");
                return new SwitchTextIconSyncWrapper(this.f19103e, this.f19104i.f16745e, useStyledAttributes.getResourceId(C6509i.f17365g1, 0), useStyledAttributes.getResourceId(C6509i.f17373h1, 0), useStyledAttributes.getResourceId(C6509i.f17357f1, 0), useStyledAttributes.getResourceId(C6509i.f17349e1, 0), useStyledAttributes.getInt(C6509i.f17389j1, 0), this.f19105j.f16745e, this.f19106k.f16745e, this.f19107l, this.f19108m, this.f19109n.f16745e, this.f19110o.f16745e, this.f19111p, this.f19112q, this.f19113r, this.f19114s, null);
            }
        }

        /* JADX INFO: renamed from: o4.m$a$e */
        /* JADX INFO: compiled from: SwitchTextIconSyncWrapper.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/res/TypedArray;", "", "a", "(Landroid/content/res/TypedArray;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class e extends Lambda implements Function1<TypedArray, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f19115e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(boolean z9) {
                super(1);
                this.f19115e = z9;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(TypedArray useStyledAttributes) {
                Intrinsics.m19859f(useStyledAttributes, "$this$useStyledAttributes");
                return Boolean.valueOf(useStyledAttributes.getBoolean(C6509i.f17451r, this.f19115e));
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final SwitchTextIconSyncWrapper m22623a(Context context, AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes, CharSequence initialText, Function1<? super CharSequence, Unit> textSetter, Drawable initialIcon, Function1<? super Drawable, Unit> iconSetter, Function1<? super Integer, ConstructSwitch> findViewById, InterfaceC0107a<Boolean> getParentEnabled) throws Throwable {
            Intrinsics.m19859f(context, "context");
            Intrinsics.m19859f(textSetter, "textSetter");
            Intrinsics.m19859f(iconSetter, "iconSetter");
            Intrinsics.m19859f(findViewById, "findViewById");
            Intrinsics.m19859f(getParentEnabled, "getParentEnabled");
            int[] Checkable = C6509i.f17443q;
            Intrinsics.m19858e(Checkable, "Checkable");
            Boolean bool = (Boolean) ResourceExtensions.m290c(context, set, Checkable, defStyleAttr, defStyleRes, new e(false));
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            Ref3 ref3 = new Ref3();
            Ref3 ref4 = new Ref3();
            int[] SyncTextForCheckableViews = C6509i.f17154F5;
            Intrinsics.m19858e(SyncTextForCheckableViews, "SyncTextForCheckableViews");
            ResourceExtensions.m290c(context, set, SyncTextForCheckableViews, defStyleAttr, defStyleRes, new C7845a(ref3, ref4));
            Ref3 ref5 = new Ref3();
            Ref3 ref6 = new Ref3();
            int[] SyncIconForCheckableViews = C6509i.f17130C5;
            Intrinsics.m19858e(SyncIconForCheckableViews, "SyncIconForCheckableViews");
            ResourceExtensions.m290c(context, set, SyncIconForCheckableViews, defStyleAttr, defStyleRes, new b(ref5, ref6));
            Ref3 ref7 = new Ref3();
            int[] EndSwitch = C6509i.f17341d1;
            Intrinsics.m19858e(EndSwitch, "EndSwitch");
            ResourceExtensions.m290c(context, set, EndSwitch, defStyleAttr, defStyleRes, new c(ref7));
            int[] EndSwitch2 = C6509i.f17341d1;
            Intrinsics.m19858e(EndSwitch2, "EndSwitch");
            return (SwitchTextIconSyncWrapper) ResourceExtensions.m290c(context, set, EndSwitch2, defStyleAttr, defStyleRes, new d(zBooleanValue, ref7, ref3, ref4, initialText, textSetter, ref5, ref6, initialIcon, iconSetter, findViewById, getParentEnabled));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SwitchTextIconSyncWrapper(boolean z9, String str, int i9, int i10, int i11, int i12, int i13, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Function1 function1, Drawable drawable, Drawable drawable2, Drawable drawable3, Function1 function2, Function1 function3, InterfaceC0107a interfaceC0107a, DefaultConstructorMarker defaultConstructorMarker) {
        this(z9, str, i9, i10, i11, i12, i13, charSequence, charSequence2, charSequence3, function1, drawable, drawable2, drawable3, function2, function3, interfaceC0107a);
    }

    /* JADX INFO: renamed from: w */
    public static final void m22616w(SwitchTextIconSyncWrapper this$0, CompoundButton compoundButton, boolean z9) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(compoundButton, "<anonymous parameter 0>");
        this$0.m22622y(z9);
        this$0.m22621x(z9);
        Function1<Boolean, Unit> function1M22631c = this$0.m22631c();
        if (function1M22631c != null) {
            function1M22631c.invoke(Boolean.valueOf(z9));
        }
    }

    @Override // p394o4.SwitchWrapper
    /* JADX INFO: renamed from: h */
    public void mo22583h(boolean checked) {
        super.mo22583h(checked);
        m22622y(checked);
        m22621x(isChecked());
    }

    @Override // p394o4.SwitchWrapper
    /* JADX INFO: renamed from: j */
    public void mo22585j(ConstructSwitch constructSwitch) {
        Intrinsics.m19859f(constructSwitch, "<this>");
        constructSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: o4.l
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z9) {
                SwitchTextIconSyncWrapper.m22616w(this.f19087a, compoundButton, z9);
            }
        });
    }

    /* JADX INFO: renamed from: s */
    public final void m22617s(Drawable icon) {
        this.activeStartIcon = icon;
    }

    @Override // p394o4.SwitchWrapper, android.widget.Checkable
    public void setChecked(boolean checked) {
        super.setChecked(checked);
        m22622y(checked);
        m22621x(isChecked());
    }

    /* JADX INFO: renamed from: t */
    public final void m22618t(Drawable initialIcon) {
        this.initialIcon = initialIcon;
    }

    @Override // p394o4.SwitchWrapper, android.widget.Checkable
    public void toggle() {
        super.toggle();
        m22622y(isChecked());
        m22621x(isChecked());
    }

    /* JADX INFO: renamed from: u */
    public final void m22619u(CharSequence initialText) {
        this.initialText = initialText;
    }

    /* JADX INFO: renamed from: v */
    public final void m22620v(Drawable icon) {
        this.nonActiveStartIcon = icon;
    }

    /* JADX INFO: renamed from: x */
    public final void m22621x(boolean checked) {
        Drawable drawable;
        Drawable drawable2;
        if (this.initialIcon != null || (drawable = this.activeStartIcon) == null || (drawable2 = this.nonActiveStartIcon) == null) {
            return;
        }
        Function1<? super Drawable, Unit> function1 = this.iconSetter;
        if (!checked) {
            drawable = drawable2;
        }
        function1.invoke(drawable);
    }

    /* JADX INFO: renamed from: y */
    public final void m22622y(boolean checked) {
        CharSequence charSequence = this.initialText;
        if (charSequence == null || charSequence.length() == 0) {
            this.textSetter.invoke(checked ? this.textOn : this.textOff);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SwitchTextIconSyncWrapper(boolean z9, String str, int i9, int i10, int i11, int i12, int i13, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Function1<? super CharSequence, Unit> function1, Drawable drawable, Drawable drawable2, Drawable drawable3, Function1<? super Drawable, Unit> function2, Function1<? super Integer, ConstructSwitch> function3, InterfaceC0107a<Boolean> interfaceC0107a) {
        super(z9, str, i9, i10, i11, i12, i13, function3, interfaceC0107a);
        this.textOn = charSequence;
        this.textOff = charSequence2;
        this.initialText = charSequence3;
        this.textSetter = function1;
        this.activeStartIcon = drawable;
        this.nonActiveStartIcon = drawable2;
        this.initialIcon = drawable3;
        this.iconSetter = function2;
        this.getParentEnabled = interfaceC0107a;
        m22622y(isChecked());
        m22621x(isChecked());
    }
}
