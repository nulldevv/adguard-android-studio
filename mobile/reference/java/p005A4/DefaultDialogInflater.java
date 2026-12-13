package p005A4;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import androidx.annotation.AttrRes;
import androidx.annotation.IdRes;
import androidx.annotation.Px;
import androidx.constraintlayout.widget.ConstraintLayout;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.extension.ContextExtensions2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p025C4.SettingsBundle;
import p035D4.Buttons;
import p035D4.Buttons3;
import p035D4.Buttons4;
import p035D4.DialogProgressAnimation2;
import p035D4.ViewConfiguration;
import p035D4.ViewConfiguration2;
import p225W4.ApplyConfigExtensions;
import p225W4.ShadowExtensions2;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.MutableCollectionsJVM;
import p334f7._Collections;
import p363i3.C8495b;
import p363i3.C8499f;
import p363i3.C8500g;
import p363i3.C8502i;
import p367i7.Comparisons;
import p488t7.InterfaceC10177a;
import p538y3.BooleanExtensions2;
import p538y3.DimensionExtensions;
import p538y3.ResourceExtensions;
import p539y4.Dialog;
import p539y4.DialogType;
import p539y4.DialogViewExtensions;
import p539y4.LandscapePreviewIds;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref2;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: renamed from: A4.t, reason: use source file name */
/* JADX INFO: compiled from: DefaultDialogInflater.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 X2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002Y\u0014B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\t\u0010\nJ;\u0010\u0012\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0016\u0010\u0015JG\u0010\"\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001fH\u0002¢\u0006\u0004\b\"\u0010#JG\u0010$\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001fH\u0002¢\u0006\u0004\b$\u0010#J\u0013\u0010'\u001a\u00020&*\u00020%H\u0002¢\u0006\u0004\b'\u0010(J3\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010)\u001a\u00020\u000b2\b\b\u0001\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b/\u00100J-\u00102\u001a\u000201*\u00020\u00172\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010+\u001a\u00020*2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b2\u00103J-\u00104\u001a\u00020\b*\u00020\u001d2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010+\u001a\u00020*2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b4\u00105J-\u00107\u001a\u00020\b*\u0002062\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010+\u001a\u00020*2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b7\u00108J%\u0010:\u001a\u00020\b*\u0002092\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b:\u0010;J\u0013\u0010<\u001a\u00020**\u000201H\u0003¢\u0006\u0004\b<\u0010=J\u001f\u0010?\u001a\u00020\b2\u0006\u0010>\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b?\u0010@R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010F\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010CR\u0016\u0010H\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010CR\u0018\u0010K\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010M\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010LR\u0018\u0010P\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010T\u001a\u00020Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010W\u001a\u00020*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bU\u0010V¨\u0006Z"}, m34209d2 = {"LA4/t;", "LA4/u;", "LC4/d;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "settingsBundle", "Le7/E;", "L", "(LC4/d;)V", "Landroid/view/ViewGroup;", "rootView", "Ly4/b;", "dialogInterface", "Lkotlin/Function0;", "dismissWithAnimation", "dismissImmediately", "t", "(Landroid/view/ViewGroup;Ly4/b;Lt7/a;Lt7/a;)V", "b", "()V", "c", "LA4/y;", "preview", "LA4/D;", "title", "LA4/x;", "message", "LA4/l;", "customView", "", "LA4/F;", "buttons", "F", "(LA4/y;LA4/D;LA4/x;LA4/l;Ljava/util/List;)V", "E", "LD4/g;", "LA4/t$a;", "D", "(LD4/g;)LA4/t$a;", "parent", "", "containerId", "LD4/c;", "config", "Landroid/widget/Button;", "B", "(Landroid/view/ViewGroup;ILD4/c;Ly4/b;)Landroid/widget/Button;", "Landroid/view/View;", "H", "(LA4/y;Landroid/view/ViewGroup;ILy4/b;)Landroid/view/View;", "J", "(LA4/l;Landroid/view/ViewGroup;ILy4/b;)V", "LA4/k;", "I", "(LA4/k;Landroid/view/ViewGroup;ILy4/b;)V", "LA4/v;", "K", "(LA4/v;Landroid/view/ViewGroup;I)V", "G", "(Landroid/view/View;)I", "dialogLayout", "M", "(Landroid/view/ViewGroup;I)V", "", "p", "Z", "compactScrollButtons", "q", "compactRearrangePreview", "r", "buttonsAbove", "s", "LA4/y;", "previewInfo", "LA4/l;", "customViewInfo", "u", "LA4/t$a;", "buttonsInfo", "LA4/w;", "v", "LA4/w;", "inflaterHolder", IntegerTokenConverter.CONVERTER_KEY, "()I", "layoutId", "w", "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DefaultDialogInflater extends DialogInflater<SettingsBundle> {

    /* JADX INFO: renamed from: x */
    public static final Logger2 f191x = LoggerFactory.f756a.m1215b(Reflection.m34216b(DefaultDialogInflater.class));

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final boolean compactScrollButtons;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final boolean compactRearrangePreview;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public boolean buttonsAbove;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public C0054y previewInfo;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public C0041l customViewInfo;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public a buttonsInfo;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public LayoutInflaterHolder inflaterHolder;

    /* JADX INFO: renamed from: A4.t$a */
    /* JADX INFO: compiled from: DefaultDialogInflater.kt */
    @Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m34209d2 = {"LA4/t$a;", "Ljava/util/ArrayList;", "LA4/j;", "Lkotlin/collections/ArrayList;", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "firstButtonTopMarginId", "regularButtonTopMarginId", "Le7/E;", "g", "(Landroid/content/Context;II)V", "", "e", "Z", "configured", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a extends ArrayList<AbstractC0039j> {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public boolean configured;

        /* JADX INFO: renamed from: a */
        public /* bridge */ boolean m177a(AbstractC0039j abstractC0039j) {
            return super.contains(abstractC0039j);
        }

        /* JADX INFO: renamed from: b */
        public /* bridge */ int m178b() {
            return super.size();
        }

        /* JADX INFO: renamed from: c */
        public /* bridge */ int m179c(AbstractC0039j abstractC0039j) {
            return super.indexOf(abstractC0039j);
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof AbstractC0039j) {
                return m177a((AbstractC0039j) obj);
            }
            return false;
        }

        /* JADX INFO: renamed from: d */
        public /* bridge */ int m180d(AbstractC0039j abstractC0039j) {
            return super.lastIndexOf(abstractC0039j);
        }

        /* JADX INFO: renamed from: e */
        public /* bridge */ boolean m181e(AbstractC0039j abstractC0039j) {
            return super.remove(abstractC0039j);
        }

        /* JADX INFO: renamed from: g */
        public final void m182g(Context context, @AttrRes int firstButtonTopMarginId, @AttrRes int regularButtonTopMarginId) {
            int iM40375d;
            Intrinsics3.m34267g(context, "context");
            if (this.configured) {
                return;
            }
            int i10 = 0;
            for (AbstractC0039j abstractC0039j : this) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    Collections4.m28634w();
                }
                AbstractC0039j abstractC0039j2 = abstractC0039j;
                AbstractC0039j abstractC0039j3 = i10 == 0 ? null : get(i10 - 1);
                if (!(abstractC0039j2 instanceof C0040k)) {
                    if (!(abstractC0039j2 instanceof C0051v)) {
                        DefaultDialogInflater.f191x.warn("Unknown element element type in the buttons block " + abstractC0039j2.getType());
                    } else if (abstractC0039j3 instanceof C0040k) {
                        iM40375d = DimensionExtensions.m40375d(context, regularButtonTopMarginId) / 2;
                    } else {
                        DefaultDialogInflater.f191x.warn("Wrong order of elements in the buttons block");
                    }
                    iM40375d = 0;
                } else if (i10 == 0) {
                    iM40375d = DimensionExtensions.m40375d(context, firstButtonTopMarginId);
                } else if (abstractC0039j3 instanceof C0040k) {
                    iM40375d = DimensionExtensions.m40375d(context, regularButtonTopMarginId);
                } else if (abstractC0039j3 instanceof C0051v) {
                    iM40375d = DimensionExtensions.m40375d(context, regularButtonTopMarginId) / 2;
                } else {
                    DefaultDialogInflater.f191x.warn("Unknown element in the buttons block: " + abstractC0039j3);
                    iM40375d = 0;
                }
                abstractC0039j2.m152c(iM40375d);
                i10 = i11;
            }
            this.configured = true;
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof AbstractC0039j) {
                return m179c((AbstractC0039j) obj);
            }
            return -1;
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof AbstractC0039j) {
                return m180d((AbstractC0039j) obj);
            }
            return -1;
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ boolean remove(Object obj) {
            if (obj instanceof AbstractC0039j) {
                return m181e((AbstractC0039j) obj);
            }
            return false;
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ int size() {
            return m178b();
        }
    }

    /* JADX INFO: renamed from: A4.t$c */
    /* JADX INFO: compiled from: DefaultDialogInflater.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f200a;

        static {
            int[] iArr = new int[Buttons4.values().length];
            try {
                iArr[Buttons4.Start.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Buttons4.End.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Buttons4.Center.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f200a = iArr;
        }
    }

    /* JADX INFO: renamed from: A4.t$d */
    /* JADX INFO: compiled from: DefaultDialogInflater.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Landroidx/constraintlayout/widget/ConstraintLayout;", "a", "()Landroidx/constraintlayout/widget/ConstraintLayout;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<ConstraintLayout> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstraintLayout f201e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ConstraintLayout constraintLayout) {
            super(0);
            this.f201e = constraintLayout;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ConstraintLayout invoke() {
            return this.f201e;
        }
    }

    /* JADX INFO: renamed from: A4.t$e */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Comparisons.m29845d(Integer.valueOf(((Buttons) t10).getOrder()), Integer.valueOf(((Buttons) t11).getOrder()));
        }
    }

    /* JADX INFO: renamed from: A4.t$f */
    /* JADX INFO: compiled from: DefaultDialogInflater.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/res/TypedArray;", "Le7/E;", "a", "(Landroid/content/res/TypedArray;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<TypedArray, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Ref2 f202e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Ref2 ref2) {
            super(1);
            this.f202e = ref2;
        }

        /* JADX INFO: renamed from: a */
        public final void m184a(TypedArray useStyledAttributes) {
            Intrinsics3.m34267g(useStyledAttributes, "$this$useStyledAttributes");
            this.f202e.f36705e = useStyledAttributes.getDimensionPixelSize(0, -2);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TypedArray typedArray) {
            m184a(typedArray);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: A4.t$g */
    /* JADX INFO: compiled from: DefaultDialogInflater.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Landroid/view/View;", "a", "()Landroid/view/View;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<View> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ViewGroup f204i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C0054y f205j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(ViewGroup viewGroup, C0054y c0054y) {
            super(0);
            this.f204i = viewGroup;
            this.f205j = c0054y;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final View invoke() {
            LayoutInflaterHolder layoutInflaterHolder = DefaultDialogInflater.this.inflaterHolder;
            Context context = this.f204i.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            View viewInflate = layoutInflaterHolder.m207a(context).inflate(this.f205j.m210d().getLayoutId(), this.f204i, false);
            Intrinsics3.m34266f(viewInflate, "inflate(...)");
            return viewInflate;
        }
    }

    /* JADX INFO: renamed from: A4.t$h */
    /* JADX INFO: compiled from: DefaultDialogInflater.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Landroid/view/View;", "a", "()Landroid/view/View;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<View> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ViewGroup f207i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C0041l f208j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(ViewGroup viewGroup, C0041l c0041l) {
            super(0);
            this.f207i = viewGroup;
            this.f208j = c0041l;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final View invoke() {
            LayoutInflaterHolder layoutInflaterHolder = DefaultDialogInflater.this.inflaterHolder;
            Context context = this.f207i.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            View viewInflate = layoutInflaterHolder.m207a(context).inflate(this.f208j.m161d().getLayoutId(), this.f207i, false);
            Intrinsics3.m34266f(viewInflate, "inflate(...)");
            return viewInflate;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultDialogInflater(Context context) {
        super(DialogType.Default, context);
        Intrinsics3.m34267g(context, "context");
        this.compactScrollButtons = BooleanExtensions2.m40364b(context, C8495b.f33171v0, false, 2, null);
        this.compactRearrangePreview = BooleanExtensions2.m40364b(context, C8495b.f33169u0, false, 2, null);
        this.inflaterHolder = new LayoutInflaterHolder();
    }

    /* JADX INFO: renamed from: C */
    public static final void m163C(Buttons config, Dialog dialogInterface, DialogProgressAnimation2 progress, View view) {
        Intrinsics3.m34267g(config, "$config");
        Intrinsics3.m34267g(dialogInterface, "$dialogInterface");
        Intrinsics3.m34267g(progress, "$progress");
        config.m1745b().mo699a(dialogInterface, progress);
    }

    /* JADX INFO: renamed from: B */
    public final Button m166B(ViewGroup parent, @IdRes int containerId, final Buttons config, final Dialog dialogInterface) {
        CharSequence charSequenceM29807k = config.getText().m29807k();
        if (charSequenceM29807k == null || charSequenceM29807k.length() == 0 || config.getStyleId() == 0) {
            return null;
        }
        CharSequence charSequenceM29807k2 = config.getProgressText().m29807k();
        int iRandom = (int) (Math.random() * ((double) Integer.MAX_VALUE));
        Button button = new Button(parent.getContext(), null, 0, config.getStyleId());
        button.setId(iRandom);
        final DialogProgressAnimation2 dialogProgressAnimation2 = new DialogProgressAnimation2(parent, config.getProgressBarSide(), button, charSequenceM29807k, charSequenceM29807k2, config.getProgressColor(), config.getDisableStrategy());
        ConstraintLayout constraintLayout = new ConstraintLayout(parent.getContext());
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -2);
        layoutParams.topToTop = 0;
        layoutParams.bottomToBottom = 0;
        layoutParams.startToStart = 0;
        layoutParams.endToEnd = 0;
        Unit unit = Unit.f31232a;
        constraintLayout.addView(button, layoutParams);
        Context context = parent.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        int iM40375d = DimensionExtensions.m40375d(context, C8495b.f33157q0);
        Context context2 = parent.getContext();
        Intrinsics3.m34266f(context2, "getContext(...)");
        int iM40375d2 = DimensionExtensions.m40375d(context2, C8495b.f33154p0);
        ProgressBar progressBar = dialogProgressAnimation2.getProgressBar();
        ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(iM40375d, iM40375d);
        layoutParams2.topToTop = iRandom;
        layoutParams2.bottomToBottom = iRandom;
        int i10 = c.f200a[config.getProgressBarSide().ordinal()];
        if (i10 == 1) {
            layoutParams2.startToStart = iRandom;
        } else if (i10 == 2) {
            layoutParams2.endToEnd = iRandom;
        } else if (i10 == 3) {
            layoutParams2.startToStart = iRandom;
            layoutParams2.endToEnd = iRandom;
        }
        layoutParams2.setMargins(iM40375d2, 0, iM40375d2, 0);
        constraintLayout.addView(progressBar, layoutParams2);
        dialogProgressAnimation2.getProgressBar().requestLayout();
        DialogViewExtensions.m40405f(parent, containerId, new d(constraintLayout));
        button.setText(charSequenceM29807k);
        ApplyConfigExtensions.m12977f(button, config.getStyleId());
        button.setOnClickListener(new View.OnClickListener() { // from class: A4.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DefaultDialogInflater.m163C(config, dialogInterface, dialogProgressAnimation2, view);
            }
        });
        return button;
    }

    /* JADX INFO: renamed from: D */
    public final a m167D(Buttons3 buttons3) {
        if (!buttons3.getUserOrder() && buttons3.size() > 1) {
            MutableCollectionsJVM.m28639B(buttons3, new e());
        }
        a aVar = new a();
        int i10 = 0;
        for (Buttons buttons : buttons3) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                Collections4.m28634w();
            }
            aVar.add(new C0040k(buttons));
            if (i10 != Collections4.m28626o(buttons3) && buttons3.getEnableDividers()) {
                aVar.add(new C0051v());
            }
            i10 = i11;
        }
        return aVar;
    }

    /* JADX INFO: renamed from: E */
    public final void m168E(C0054y preview, C0027D title, C0053x message, C0041l customView, List<? extends AbstractC0029F> buttons) {
        AbstractC0029F[] abstractC0029FArr;
        ArrayList<ViewContainers2> arrayListM190e = m190e();
        SpreadBuilder spreadBuilder = new SpreadBuilder(5);
        spreadBuilder.m34225a(preview);
        spreadBuilder.m34225a(title);
        spreadBuilder.m34225a(message);
        spreadBuilder.m34225a(customView);
        if (buttons == null || (abstractC0029FArr = (AbstractC0029F[]) buttons.toArray(new AbstractC0029F[0])) == null) {
            abstractC0029FArr = new AbstractC0029F[0];
        }
        spreadBuilder.m34226b(abstractC0029FArr);
        arrayListM190e.add(new ViewContainers7((AbstractC0029F[]) spreadBuilder.m34228d(new AbstractC0029F[spreadBuilder.m34227c()])));
    }

    /* JADX INFO: renamed from: F */
    public final void m169F(C0054y preview, C0027D title, C0053x message, C0041l customView, List<? extends AbstractC0029F> buttons) {
        AbstractC0029F[] abstractC0029FArr;
        m190e().add(new ViewContainers9(preview, title, message, customView));
        ArrayList<ViewContainers2> arrayListM190e = m190e();
        if (buttons == null || (abstractC0029FArr = (AbstractC0029F[]) buttons.toArray(new AbstractC0029F[0])) == null) {
            abstractC0029FArr = new AbstractC0029F[0];
        }
        arrayListM190e.add(new ViewContainers8((AbstractC0029F[]) Arrays.copyOf(abstractC0029FArr, abstractC0029FArr.length)));
    }

    @Px
    /* JADX INFO: renamed from: G */
    public final int m170G(View view) throws Throwable {
        Ref2 ref2 = new Ref2();
        Context context = view.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        ResourceExtensions.m40385d(context, null, new int[]{R.attr.layout_height}, 0, C8502i.f33310d, new f(ref2));
        return ref2.f36705e;
    }

    /* JADX INFO: renamed from: H */
    public final View m171H(C0054y c0054y, ViewGroup viewGroup, @IdRes int i10, Dialog dialog) {
        View viewM40405f = DialogViewExtensions.m40405f(viewGroup, i10, new g(viewGroup, c0054y));
        ViewConfiguration<D> viewConfigurationM1803a = c0054y.m210d().m1803a();
        if (viewConfigurationM1803a != 0) {
            viewConfigurationM1803a.mo1778a(viewM40405f, dialog);
        }
        return viewM40405f;
    }

    /* JADX INFO: renamed from: I */
    public final void m172I(C0040k c0040k, ViewGroup viewGroup, @IdRes int i10, Dialog dialog) {
        Button buttonM166B = m166B(viewGroup, i10, c0040k.getConfig(), dialog);
        if (buttonM166B != null) {
            DialogViewExtensions.m40406g(buttonM166B, c0040k.getTopMargin());
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m173J(C0041l c0041l, ViewGroup viewGroup, @IdRes int i10, Dialog dialog) {
        View viewM40405f = DialogViewExtensions.m40405f(viewGroup, i10, new h(viewGroup, c0041l));
        ViewConfiguration<D> viewConfigurationM1803a = c0041l.m161d().m1803a();
        if (viewConfigurationM1803a != 0) {
            viewConfigurationM1803a.mo1778a(viewM40405f, dialog);
        }
        DialogViewExtensions.m40406g(viewM40405f, c0041l.getTopMargin());
    }

    /* JADX INFO: renamed from: K */
    public final void m174K(C0051v c0051v, ViewGroup viewGroup, @IdRes int i10) {
        View view = new View(viewGroup.getContext(), null, 0, C8502i.f33310d);
        ((LinearLayout) viewGroup.findViewById(i10)).addView(view, new ViewGroup.LayoutParams(-1, m170G(viewGroup)));
        ApplyConfigExtensions.m12977f(view, C8502i.f33310d);
        DialogViewExtensions.m40406g(view, c0051v.getTopMargin());
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0023  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p005A4.DialogInflater
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public void mo139v(SettingsBundle settingsBundle) {
        boolean buttonsAbove;
        Intrinsics3.m34267g(settingsBundle, "settingsBundle");
        ViewConfiguration2<Dialog> viewConfiguration2M1304l = settingsBundle.m1304l();
        if (viewConfiguration2M1304l != null) {
            buttonsAbove = true;
            if (!viewConfiguration2M1304l.getScrollable()) {
                if (this.compactScrollButtons || !ContextExtensions2.m23981a(getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String())) {
                    buttonsAbove = settingsBundle.getButtons().getButtonsAbove();
                } else {
                    buttonsAbove = false;
                }
            }
        } else if (this.compactScrollButtons) {
            buttonsAbove = settingsBundle.getButtons().getButtonsAbove();
        } else {
            buttonsAbove = settingsBundle.getButtons().getButtonsAbove();
        }
        this.buttonsAbove = buttonsAbove;
        ViewConfiguration2<Dialog> viewConfiguration2M1305m = settingsBundle.m1305m();
        this.previewInfo = viewConfiguration2M1305m != null ? new C0054y(viewConfiguration2M1305m) : null;
        ViewConfiguration2<Dialog> viewConfiguration2M1304l2 = settingsBundle.m1304l();
        this.customViewInfo = viewConfiguration2M1304l2 != null ? new C0041l(viewConfiguration2M1304l2) : null;
        this.buttonsInfo = m167D(settingsBundle.getButtons());
    }

    /* JADX INFO: renamed from: M */
    public final void m176M(ViewGroup dialogLayout, int containerId) {
        View viewFindViewById = dialogLayout.findViewById(containerId);
        ViewParent parent = viewFindViewById != null ? viewFindViewById.getParent() : null;
        ScrollView scrollView = parent instanceof ScrollView ? (ScrollView) parent : null;
        if (scrollView != null) {
            ShadowExtensions2.m13023f(scrollView, new View[0], null, 2, null);
        }
    }

    @Override // p005A4.DialogInflater
    /* JADX INFO: renamed from: b */
    public void mo135b() {
        if (this.previewInfo != null) {
            m205x(getTitleInfo(), getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), C8495b.f33061C0);
            m205x(getMessageInfo(), getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), C8495b.f33059B0);
            m205x(this.customViewInfo, getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), C8495b.f33179z0);
            a aVar = this.buttonsInfo;
            if (aVar != null) {
                aVar.m182g(getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), C8495b.f33057A0, C8495b.f33177y0);
                return;
            }
            return;
        }
        if (getTitleInfo() != null) {
            m205x(getMessageInfo(), getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), C8495b.f33059B0);
            m205x(this.customViewInfo, getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), C8495b.f33179z0);
            a aVar2 = this.buttonsInfo;
            if (aVar2 != null) {
                aVar2.m182g(getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), C8495b.f33057A0, C8495b.f33177y0);
                return;
            }
            return;
        }
        if (getMessageInfo() != null) {
            m205x(this.customViewInfo, getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), C8495b.f33179z0);
            a aVar3 = this.buttonsInfo;
            if (aVar3 != null) {
                aVar3.m182g(getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), C8495b.f33057A0, C8495b.f33177y0);
                return;
            }
            return;
        }
        if (this.customViewInfo != null) {
            a aVar4 = this.buttonsInfo;
            if (aVar4 != null) {
                aVar4.m182g(getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), C8495b.f33057A0, C8495b.f33177y0);
                return;
            }
            return;
        }
        a aVar5 = this.buttonsInfo;
        if (aVar5 != null) {
            aVar5.m182g(getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), 0, C8495b.f33177y0);
        }
    }

    @Override // p005A4.DialogInflater
    /* JADX INFO: renamed from: c */
    public void mo136c() {
        if (this.buttonsAbove) {
            m169F(this.previewInfo, getTitleInfo(), getMessageInfo(), this.customViewInfo, this.buttonsInfo);
        } else {
            m168E(this.previewInfo, getTitleInfo(), getMessageInfo(), this.customViewInfo, this.buttonsInfo);
        }
    }

    @Override // p005A4.DialogInflater
    /* JADX INFO: renamed from: i */
    public int getLayoutId() {
        ViewConfiguration2<Dialog> viewConfiguration2M161d;
        C0041l c0041l = this.customViewInfo;
        if (c0041l == null || (viewConfiguration2M161d = c0041l.m161d()) == null || !viewConfiguration2M161d.getScrollable()) {
            return this.buttonsAbove ? C8500g.f33294t : C8500g.f33293s;
        }
        return C8500g.f33295u;
    }

    @Override // p005A4.DialogInflater
    /* JADX INFO: renamed from: t */
    public void mo138t(ViewGroup rootView, Dialog dialogInterface, InterfaceC10177a<Unit> dismissWithAnimation, InterfaceC10177a<Unit> dismissImmediately) {
        Intrinsics3.m34267g(rootView, "rootView");
        Intrinsics3.m34267g(dialogInterface, "dialogInterface");
        Intrinsics3.m34267g(dismissWithAnimation, "dismissWithAnimation");
        Intrinsics3.m34267g(dismissImmediately, "dismissImmediately");
        Context context = rootView.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        LandscapePreviewIds landscapePreviewIdsM40411l = (ContextExtensions2.m23981a(context) && this.compactRearrangePreview && this.previewInfo != null) ? DialogViewExtensions.m40411l(rootView) : null;
        for (ViewContainers2 viewContainers2 : m190e()) {
            for (AbstractC0029F abstractC0029F : viewContainers2.m149b()) {
                if (abstractC0029F instanceof C0054y) {
                    m171H((C0054y) abstractC0029F, rootView, landscapePreviewIdsM40411l != null ? landscapePreviewIdsM40411l.getPreviewContainerId() : viewContainers2.getContainerId(), dialogInterface);
                } else if (abstractC0029F instanceof C0027D) {
                    m202s((C0027D) abstractC0029F, rootView, landscapePreviewIdsM40411l != null ? landscapePreviewIdsM40411l.getContentContainerId() : viewContainers2.getContainerId());
                } else if (abstractC0029F instanceof C0053x) {
                    m201r((C0053x) abstractC0029F, rootView, landscapePreviewIdsM40411l != null ? landscapePreviewIdsM40411l.getContentContainerId() : viewContainers2.getContainerId(), dialogInterface);
                } else if (abstractC0029F instanceof C0041l) {
                    m173J((C0041l) abstractC0029F, rootView, landscapePreviewIdsM40411l != null ? landscapePreviewIdsM40411l.getContentContainerId() : viewContainers2.getContainerId(), dialogInterface);
                } else if (abstractC0029F instanceof C0040k) {
                    m172I((C0040k) abstractC0029F, rootView, viewContainers2.getContainerId(), dialogInterface);
                } else if (abstractC0029F instanceof C0051v) {
                    m174K((C0051v) abstractC0029F, rootView, viewContainers2.getContainerId());
                } else {
                    f191x.warn("Unknown element type " + abstractC0029F.getType());
                }
            }
        }
        DialogViewExtensions.m40412m(rootView);
        DialogViewExtensions.m40402c(rootView, dismissImmediately);
        View viewFindViewById = rootView.findViewById(C8499f.f33191B);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        DialogViewExtensions.m40410k((ViewGroup) viewFindViewById, getRounded());
        ViewParent parent = rootView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            DialogViewExtensions.m40413n(rootView, viewGroup);
        }
        if (viewGroup != null) {
            DialogViewExtensions.m40408i(viewGroup, getCancelableOnTouchOutside(), dismissWithAnimation);
        }
        if (this.buttonsAbove) {
            m176M(rootView, ((ViewContainers2) _Collections.m28214l0(m190e())).getContainerId());
        }
    }
}
