package p486t5;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.annotation.AttrRes;
import androidx.annotation.StyleRes;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.view.ConstructSwitch;
import p323e7.Unit;
import p363i3.C8503j;
import p488t7.InterfaceC10177a;
import p538y3.ResourceExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref4;

/* JADX INFO: renamed from: t5.n, reason: use source file name */
/* JADX INFO: compiled from: SwitchTextIconSyncWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\b\u0000\u0018\u0000 ;2\u00020\u0001:\u0001<BÑ\u0001\b\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\u0014\u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u00110\u0010\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0013\u0012\u0014\u0010\u0017\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0010\u0012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\"\u0010!J\u0019\u0010#\u001a\u00020\u00112\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0004\b#\u0010$J\u0019\u0010%\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0013H\u0000¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u00020\u00112\b\u0010'\u001a\u0004\u0018\u00010\u0013H\u0000¢\u0006\u0004\b(\u0010&J\u0019\u0010)\u001a\u00020\u00112\b\u0010'\u001a\u0004\u0018\u00010\u0013H\u0000¢\u0006\u0004\b)\u0010&J\u0017\u0010*\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b*\u0010!J\u0017\u0010+\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b+\u0010!J\u0013\u0010,\u001a\u00020\u0011*\u00020\u0018H\u0016¢\u0006\u0004\b,\u0010-R\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010/R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010/R\"\u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00105R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00105R$\u0010\u0017\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0004\u0012\u00020\u00110\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00103R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006="}, m34209d2 = {"Lt5/n;", "Lt5/o;", "", "checked", "", "switchTalkback", "", "switchMarginStart", "switchMarginTop", "switchMarginEnd", "switchMarginBottom", "switchVerticalGravity", "", "textOn", "textOff", "initialText", "Lkotlin/Function1;", "Le7/E;", "textSetter", "Landroid/graphics/drawable/Drawable;", "activeStartIcon", "nonActiveStartIcon", "initialIcon", "iconSetter", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructSwitch;", "findSwitchById", "Lkotlin/Function0;", "getParentEnabled", "<init>", "(ZLjava/lang/String;IIIIILjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;)V", "toggle", "()V", "setCheckedQuietly", "(Z)V", "setChecked", "p", "(Ljava/lang/CharSequence;)V", "o", "(Landroid/graphics/drawable/Drawable;)V", "icon", "n", "q", "t", "s", IntegerTokenConverter.CONVERTER_KEY, "(Lcom/adguard/mobile/multikit/common/ui/view/ConstructSwitch;)V", "u", "Ljava/lang/CharSequence;", "v", "w", "x", "Lkotlin/jvm/functions/Function1;", "y", "Landroid/graphics/drawable/Drawable;", "z", "A", "B", "C", "Lt7/a;", "D", "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SwitchTextIconSyncWrapper extends SwitchWrapper {

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public Drawable initialIcon;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public Function1<? super Drawable, Unit> iconSetter;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final InterfaceC10177a<Boolean> getParentEnabled;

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

    /* JADX INFO: renamed from: t5.n$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SwitchTextIconSyncWrapper.kt */
    @Metadata(m34208d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0099\u0001\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0014\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0014\u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u000e0\r2\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00130\r2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m34209d2 = {"Lt5/n$a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "set", "", "defStyleAttr", "defStyleRes", "", "initialText", "Lkotlin/Function1;", "Le7/E;", "textSetter", "Landroid/graphics/drawable/Drawable;", "initialIcon", "iconSetter", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructSwitch;", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "Lt5/n;", "a", "(Landroid/content/Context;Landroid/util/AttributeSet;IILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;Landroid/graphics/drawable/Drawable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;)Lt5/n;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: t5.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SwitchTextIconSyncWrapper.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/res/TypedArray;", "Le7/E;", "a", "(Landroid/content/res/TypedArray;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11688a extends Lambda implements Function1<TypedArray, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<CharSequence> f39969e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref4<CharSequence> f39970i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C11688a(Ref4<CharSequence> ref4, Ref4<CharSequence> ref5) {
                super(1);
                this.f39969e = ref4;
                this.f39970i = ref5;
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.String] */
            /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.String] */
            /* JADX INFO: renamed from: a */
            public final void m38167a(TypedArray useStyledAttributes) {
                Intrinsics3.m34267g(useStyledAttributes, "$this$useStyledAttributes");
                this.f39969e.f36707e = useStyledAttributes.getString(C8503j.f33465U5);
                this.f39970i.f36707e = useStyledAttributes.getString(C8503j.f33458T5);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TypedArray typedArray) {
                m38167a(typedArray);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: t5.n$a$b */
        /* JADX INFO: compiled from: SwitchTextIconSyncWrapper.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/res/TypedArray;", "Le7/E;", "a", "(Landroid/content/res/TypedArray;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<TypedArray, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<Drawable> f39971e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref4<Drawable> f39972i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Ref4<Drawable> ref4, Ref4<Drawable> ref5) {
                super(1);
                this.f39971e = ref4;
                this.f39972i = ref5;
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [T, android.graphics.drawable.Drawable] */
            /* JADX WARN: Type inference failed for: r3v1, types: [T, android.graphics.drawable.Drawable] */
            /* JADX INFO: renamed from: a */
            public final void m38168a(TypedArray useStyledAttributes) {
                Intrinsics3.m34267g(useStyledAttributes, "$this$useStyledAttributes");
                this.f39971e.f36707e = useStyledAttributes.getDrawable(C8503j.f33437Q5);
                this.f39972i.f36707e = useStyledAttributes.getDrawable(C8503j.f33444R5);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TypedArray typedArray) {
                m38168a(typedArray);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: t5.n$a$c */
        /* JADX INFO: compiled from: SwitchTextIconSyncWrapper.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/res/TypedArray;", "Le7/E;", "a", "(Landroid/content/res/TypedArray;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<TypedArray, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<String> f39973e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Ref4<String> ref4) {
                super(1);
                this.f39973e = ref4;
            }

            /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.String] */
            /* JADX INFO: renamed from: a */
            public final void m38169a(TypedArray useStyledAttributes) {
                Intrinsics3.m34267g(useStyledAttributes, "$this$useStyledAttributes");
                this.f39973e.f36707e = useStyledAttributes.getString(C8503j.f33667v1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TypedArray typedArray) {
                m38169a(typedArray);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: t5.n$a$d */
        /* JADX INFO: compiled from: SwitchTextIconSyncWrapper.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/res/TypedArray;", "Lt5/n;", "a", "(Landroid/content/res/TypedArray;)Lt5/n;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<TypedArray, SwitchTextIconSyncWrapper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f39974e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref4<String> f39975i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref4<CharSequence> f39976j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Ref4<CharSequence> f39977k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ CharSequence f39978l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Function1<CharSequence, Unit> f39979m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ Ref4<Drawable> f39980n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ Ref4<Drawable> f39981o;

            /* JADX INFO: renamed from: p */
            public final /* synthetic */ Drawable f39982p;

            /* JADX INFO: renamed from: q */
            public final /* synthetic */ Function1<Drawable, Unit> f39983q;

            /* JADX INFO: renamed from: r */
            public final /* synthetic */ Function1<Integer, ConstructSwitch> f39984r;

            /* JADX INFO: renamed from: s */
            public final /* synthetic */ InterfaceC10177a<Boolean> f39985s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public d(boolean z9, Ref4<String> ref4, Ref4<CharSequence> ref5, Ref4<CharSequence> ref6, CharSequence charSequence, Function1<? super CharSequence, Unit> function1, Ref4<Drawable> ref7, Ref4<Drawable> ref8, Drawable drawable, Function1<? super Drawable, Unit> function2, Function1<? super Integer, ConstructSwitch> function3, InterfaceC10177a<Boolean> interfaceC10177a) {
                super(1);
                this.f39974e = z9;
                this.f39975i = ref4;
                this.f39976j = ref5;
                this.f39977k = ref6;
                this.f39978l = charSequence;
                this.f39979m = function1;
                this.f39980n = ref7;
                this.f39981o = ref8;
                this.f39982p = drawable;
                this.f39983q = function2;
                this.f39984r = function3;
                this.f39985s = interfaceC10177a;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SwitchTextIconSyncWrapper invoke(TypedArray useStyledAttributes) {
                Intrinsics3.m34267g(useStyledAttributes, "$this$useStyledAttributes");
                return new SwitchTextIconSyncWrapper(this.f39974e, this.f39975i.f36707e, useStyledAttributes.getResourceId(C8503j.f33653t1, 0), useStyledAttributes.getResourceId(C8503j.f33660u1, 0), useStyledAttributes.getResourceId(C8503j.f33646s1, 0), useStyledAttributes.getResourceId(C8503j.f33639r1, 0), useStyledAttributes.getInt(C8503j.f33674w1, 0), this.f39976j.f36707e, this.f39977k.f36707e, this.f39978l, this.f39979m, this.f39980n.f36707e, this.f39981o.f36707e, this.f39982p, this.f39983q, this.f39984r, this.f39985s, null);
            }
        }

        /* JADX INFO: renamed from: t5.n$a$e */
        /* JADX INFO: compiled from: SwitchTextIconSyncWrapper.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/res/TypedArray;", "", "a", "(Landroid/content/res/TypedArray;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class e extends Lambda implements Function1<TypedArray, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f39986e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(boolean z9) {
                super(1);
                this.f39986e = z9;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(TypedArray useStyledAttributes) {
                Intrinsics3.m34267g(useStyledAttributes, "$this$useStyledAttributes");
                return Boolean.valueOf(useStyledAttributes.getBoolean(C8503j.f33375I, this.f39986e));
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final SwitchTextIconSyncWrapper m38166a(Context context, AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes, CharSequence initialText, Function1<? super CharSequence, Unit> textSetter, Drawable initialIcon, Function1<? super Drawable, Unit> iconSetter, Function1<? super Integer, ConstructSwitch> findViewById, InterfaceC10177a<Boolean> getParentEnabled) throws Throwable {
            Intrinsics3.m34267g(context, "context");
            Intrinsics3.m34267g(textSetter, "textSetter");
            Intrinsics3.m34267g(iconSetter, "iconSetter");
            Intrinsics3.m34267g(findViewById, "findViewById");
            Intrinsics3.m34267g(getParentEnabled, "getParentEnabled");
            int[] Checkable = C8503j.f33368H;
            Intrinsics3.m34266f(Checkable, "Checkable");
            Boolean bool = (Boolean) ResourceExtensions.m40385d(context, set, Checkable, defStyleAttr, defStyleRes, new e(false));
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            Ref4 ref4 = new Ref4();
            Ref4 ref5 = new Ref4();
            int[] SyncTextForCheckableViews = C8503j.f33451S5;
            Intrinsics3.m34266f(SyncTextForCheckableViews, "SyncTextForCheckableViews");
            ResourceExtensions.m40385d(context, set, SyncTextForCheckableViews, defStyleAttr, defStyleRes, new C11688a(ref4, ref5));
            Ref4 ref6 = new Ref4();
            Ref4 ref7 = new Ref4();
            int[] SyncIconForCheckableViews = C8503j.f33430P5;
            Intrinsics3.m34266f(SyncIconForCheckableViews, "SyncIconForCheckableViews");
            ResourceExtensions.m40385d(context, set, SyncIconForCheckableViews, defStyleAttr, defStyleRes, new b(ref6, ref7));
            Ref4 ref8 = new Ref4();
            int[] EndSwitch = C8503j.f33631q1;
            Intrinsics3.m34266f(EndSwitch, "EndSwitch");
            ResourceExtensions.m40385d(context, set, EndSwitch, defStyleAttr, defStyleRes, new c(ref8));
            int[] EndSwitch2 = C8503j.f33631q1;
            Intrinsics3.m34266f(EndSwitch2, "EndSwitch");
            return (SwitchTextIconSyncWrapper) ResourceExtensions.m40385d(context, set, EndSwitch2, defStyleAttr, defStyleRes, new d(zBooleanValue, ref8, ref4, ref5, initialText, textSetter, ref6, ref7, initialIcon, iconSetter, findViewById, getParentEnabled));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SwitchTextIconSyncWrapper(boolean z9, String str, int i10, int i11, int i12, int i13, int i14, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Function1 function1, Drawable drawable, Drawable drawable2, Drawable drawable3, Function1 function2, Function1 function3, InterfaceC10177a interfaceC10177a, DefaultConstructorMarker defaultConstructorMarker) {
        this(z9, str, i10, i11, i12, i13, i14, charSequence, charSequence2, charSequence3, function1, drawable, drawable2, drawable3, function2, function3, interfaceC10177a);
    }

    /* JADX INFO: renamed from: r */
    public static final void m38159r(SwitchTextIconSyncWrapper this$0, CompoundButton compoundButton, boolean z9) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(compoundButton, "<anonymous parameter 0>");
        this$0.m38165t(z9);
        this$0.m38164s(z9);
        Function1<Boolean, Unit> function1M38174c = this$0.m38174c();
        if (function1M38174c != null) {
            function1M38174c.invoke(Boolean.valueOf(z9));
        }
    }

    @Override // p486t5.SwitchWrapper
    /* JADX INFO: renamed from: i */
    public void mo38127i(ConstructSwitch constructSwitch) {
        Intrinsics3.m34267g(constructSwitch, "<this>");
        constructSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: t5.m
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z9) {
                SwitchTextIconSyncWrapper.m38159r(this.f39958a, compoundButton, z9);
            }
        });
    }

    /* JADX INFO: renamed from: n */
    public final void m38160n(Drawable icon) {
        this.activeStartIcon = icon;
    }

    /* JADX INFO: renamed from: o */
    public final void m38161o(Drawable initialIcon) {
        this.initialIcon = initialIcon;
    }

    /* JADX INFO: renamed from: p */
    public final void m38162p(CharSequence initialText) {
        this.initialText = initialText;
    }

    /* JADX INFO: renamed from: q */
    public final void m38163q(Drawable icon) {
        this.nonActiveStartIcon = icon;
    }

    /* JADX INFO: renamed from: s */
    public final void m38164s(boolean checked) {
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

    @Override // p486t5.SwitchWrapper, android.widget.Checkable
    public void setChecked(boolean checked) {
        super.setChecked(checked);
        m38165t(checked);
        m38164s(isChecked());
    }

    @Override // p486t5.SwitchWrapper, p442p5.Switch
    public void setCheckedQuietly(boolean checked) {
        super.setCheckedQuietly(checked);
        m38165t(checked);
        m38164s(isChecked());
    }

    /* JADX INFO: renamed from: t */
    public final void m38165t(boolean checked) {
        CharSequence charSequence = this.initialText;
        if (charSequence == null || charSequence.length() == 0) {
            this.textSetter.invoke(checked ? this.textOn : this.textOff);
        }
    }

    @Override // p486t5.SwitchWrapper, android.widget.Checkable
    public void toggle() {
        super.toggle();
        m38165t(isChecked());
        m38164s(isChecked());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SwitchTextIconSyncWrapper(boolean z9, String str, int i10, int i11, int i12, int i13, int i14, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Function1<? super CharSequence, Unit> function1, Drawable drawable, Drawable drawable2, Drawable drawable3, Function1<? super Drawable, Unit> function2, Function1<? super Integer, ConstructSwitch> function3, InterfaceC10177a<Boolean> interfaceC10177a) {
        super(z9, str, i10, i11, i12, i13, i14, function3, interfaceC10177a);
        this.textOn = charSequence;
        this.textOff = charSequence2;
        this.initialText = charSequence3;
        this.textSetter = function1;
        this.activeStartIcon = drawable;
        this.nonActiveStartIcon = drawable2;
        this.initialIcon = drawable3;
        this.iconSetter = function2;
        this.getParentEnabled = interfaceC10177a;
        m38165t(isChecked());
        m38164s(isChecked());
    }
}
