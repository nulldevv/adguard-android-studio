package p015B4;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.extension.ContextExtensions2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import p005A4.AbstractC0029F;
import p005A4.AbstractC0030a;
import p005A4.AbstractC0038i;
import p005A4.C0031b;
import p005A4.C0032c;
import p005A4.C0033d;
import p005A4.C0034e;
import p005A4.C0035f;
import p005A4.C0036g;
import p005A4.LayoutInflaterHolder;
import p005A4.ViewContainers3;
import p005A4.ViewContainers4;
import p005A4.ViewContainers5;
import p005A4.ViewContainers6;
import p025C4.MessageViewPackager;
import p025C4.MessageViewPackager2;
import p035D4.Buttons4;
import p035D4.DialogProgressAnimation2;
import p035D4.ViewConfiguration;
import p045E4.ActButtons;
import p045E4.ActButtons2;
import p045E4.ActViewConfiguration;
import p045E4.ActViewConfiguration3;
import p225W4.ApplyConfigExtensions;
import p225W4.ShadowExtensions2;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.MutableCollectionsJVM;
import p334f7._Collections;
import p363i3.C8495b;
import p363i3.C8500g;
import p363i3.C8502i;
import p365i5.TextLambdaHolder;
import p367i7.Comparisons;
import p488t7.InterfaceC10177a;
import p538y3.BooleanExtensions2;
import p538y3.DimensionExtensions;
import p539y4.DialogViewExtensions;
import p539y4.LandscapePreviewIds;
import p539y4.SceneDialog;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: renamed from: B4.d, reason: use source file name */
/* JADX INFO: compiled from: DefaultActInflater.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001kB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJG\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010\u001f\u001a\u00020\r*\u00020\u001d2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010 J+\u0010\"\u001a\u00020\r*\u00020!2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\"\u0010#J+\u0010%\u001a\u00020\r*\u00020$2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b%\u0010&J3\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010'\u001a\u00020\b2\b\b\u0001\u0010\u001e\u001a\u00020\u00022\u0006\u0010)\u001a\u00020(2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b+\u0010,J#\u0010.\u001a\u00020\r*\u00020-2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b.\u0010/J%\u00101\u001a\u00020\r*\u0002002\u0006\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u001e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b1\u00102J-\u00104\u001a\u00020\r*\u0002032\u0006\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b4\u00105J\u001f\u00107\u001a\u00020\r2\u0006\u00106\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\rH\u0002¢\u0006\u0004\b9\u0010:J'\u0010=\u001a\u00020\r*\u0004\u0018\u00010;2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010<\u001a\u00020\u0002H\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\rH\u0002¢\u0006\u0004\b?\u0010:JG\u0010B\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0013\u001a\u0004\u0018\u0001002\b\u0010\u0015\u001a\u0004\u0018\u0001032\b\u0010\u0018\u001a\u0004\u0018\u00010!2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020A\u0018\u00010@H\u0002¢\u0006\u0004\bB\u0010CJG\u0010D\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0013\u001a\u0004\u0018\u0001002\b\u0010\u0015\u001a\u0004\u0018\u0001032\b\u0010\u0018\u001a\u0004\u0018\u00010!2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020A\u0018\u00010@H\u0002¢\u0006\u0004\bD\u0010CJ\u0013\u0010F\u001a\u00020E*\u00020\u0019H\u0002¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\u0002H\u0003¢\u0006\u0004\bH\u0010IR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0014@\u0014X\u0094\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u0014\u0010T\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010V\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010SR\u0018\u0010\u0013\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010WR\u0018\u0010\u0015\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010ZR\u0018\u0010\u0018\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010[R\u0018\u0010\u001a\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010\\R\u0016\u0010]\u001a\u00020Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010SR\u0018\u0010^\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010LR$\u0010c\u001a\u0012\u0012\u0004\u0012\u00020`0_j\b\u0012\u0004\u0012\u00020``a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010bR\u0016\u0010f\u001a\u00020d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010eR\"\u0010j\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b%\u0010g\u001a\u0004\bJ\u0010I\"\u0004\bh\u0010i¨\u0006l"}, m34209d2 = {"LB4/d;", "LB4/a;", "", "id", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(ILandroid/content/Context;)V", "Landroid/view/ViewGroup;", "rootView", "Ly4/p;", "dialog", "minHeight", "Le7/E;", "e", "(Landroid/view/ViewGroup;Ly4/p;I)V", "", Action.NAME_ATTRIBUTE, "Li5/d;", "title", "LC4/f;", "message", "LE4/d;", "preview", "customView", "LE4/b;", "buttons", "y", "(Ljava/lang/String;Li5/d;LC4/f;LE4/d;LE4/d;LE4/b;)V", "LA4/f;", "containerId", "u", "(LA4/f;Landroid/view/ViewGroup;ILy4/p;)V", "LA4/c;", "r", "(LA4/c;Landroid/view/ViewGroup;ILy4/p;)V", "LA4/b;", "q", "(LA4/b;Landroid/view/ViewGroup;ILy4/p;)V", "parent", "LE4/g;", "config", "Landroid/widget/Button;", "h", "(Landroid/view/ViewGroup;ILE4/g;Ly4/p;)Landroid/widget/Button;", "LA4/d;", "s", "(LA4/d;Landroid/view/ViewGroup;I)V", "LA4/g;", "v", "(LA4/g;Landroid/view/ViewGroup;I)V", "LA4/e;", "t", "(LA4/e;Landroid/view/ViewGroup;ILy4/p;)V", "dialogLayout", "w", "(Landroid/view/ViewGroup;I)V", "j", "()V", "LA4/F;", "attrId", "x", "(LA4/F;Landroid/content/Context;I)V", "l", "", "LA4/i;", "n", "(LA4/f;LA4/g;LA4/e;LA4/c;Ljava/util/List;)V", "m", "LB4/d$a;", "k", "(LE4/b;)LB4/d$a;", "p", "()I", DateTokenConverter.CONVERTER_KEY, "Landroid/content/Context;", "Ljava/lang/String;", "o", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "", "f", "Z", "compactScrollButtons", "g", "compactRearrangePreview", "LA4/g;", IntegerTokenConverter.CONVERTER_KEY, "LA4/e;", "LA4/f;", "LA4/c;", "LB4/d$a;", "buttonsAbove", "namePrivate", "Ljava/util/ArrayList;", "LA4/h;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "containers", "LA4/w;", "LA4/w;", "inflaterHolder", "I", "setLayoutId", "(I)V", "layoutId", "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DefaultActInflater extends ActInflater {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public String name;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final boolean compactScrollButtons;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final boolean compactRearrangePreview;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public C0036g title;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public C0034e message;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public C0035f preview;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public C0032c customView;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public a buttons;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public boolean buttonsAbove;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public String namePrivate;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final ArrayList<ViewContainers3> containers;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public LayoutInflaterHolder inflaterHolder;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public int layoutId;

    /* JADX INFO: renamed from: B4.d$a */
    /* JADX INFO: compiled from: DefaultActInflater.kt */
    @Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m34209d2 = {"LB4/d$a;", "Ljava/util/ArrayList;", "LA4/a;", "Lkotlin/collections/ArrayList;", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "firstButtonTopMarginId", "regularButtonTopMarginId", "Le7/E;", "g", "(Landroid/content/Context;II)V", "", "e", "Z", "configured", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a extends ArrayList<AbstractC0030a> {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public boolean configured;

        /* JADX INFO: renamed from: a */
        public /* bridge */ boolean m736a(AbstractC0030a abstractC0030a) {
            return super.contains(abstractC0030a);
        }

        /* JADX INFO: renamed from: b */
        public /* bridge */ int m737b() {
            return super.size();
        }

        /* JADX INFO: renamed from: c */
        public /* bridge */ int m738c(AbstractC0030a abstractC0030a) {
            return super.indexOf(abstractC0030a);
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof AbstractC0030a) {
                return m736a((AbstractC0030a) obj);
            }
            return false;
        }

        /* JADX INFO: renamed from: d */
        public /* bridge */ int m739d(AbstractC0030a abstractC0030a) {
            return super.lastIndexOf(abstractC0030a);
        }

        /* JADX INFO: renamed from: e */
        public /* bridge */ boolean m740e(AbstractC0030a abstractC0030a) {
            return super.remove(abstractC0030a);
        }

        /* JADX INFO: renamed from: g */
        public final void m741g(Context context, @AttrRes int firstButtonTopMarginId, @AttrRes int regularButtonTopMarginId) {
            int iM40375d;
            Intrinsics3.m34267g(context, "context");
            if (this.configured) {
                return;
            }
            int i10 = 0;
            for (AbstractC0030a abstractC0030a : this) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    Collections4.m28634w();
                }
                AbstractC0030a abstractC0030a2 = abstractC0030a;
                AbstractC0030a abstractC0030a3 = i10 == 0 ? null : get(i10 - 1);
                if (!(abstractC0030a2 instanceof C0031b)) {
                    if (!(abstractC0030a2 instanceof C0033d)) {
                        ActInflater.m707c().warn("Unknown element element type in the buttons block " + abstractC0030a2.getType());
                    } else if (abstractC0030a3 instanceof C0031b) {
                        iM40375d = DimensionExtensions.m40375d(context, regularButtonTopMarginId) / 2;
                    } else {
                        ActInflater.m707c().warn("Wrong order of elements in the buttons block");
                    }
                    iM40375d = 0;
                } else if (i10 == 0) {
                    iM40375d = DimensionExtensions.m40375d(context, firstButtonTopMarginId);
                } else if (abstractC0030a3 instanceof C0031b) {
                    iM40375d = DimensionExtensions.m40375d(context, regularButtonTopMarginId);
                } else if (abstractC0030a3 instanceof C0033d) {
                    iM40375d = DimensionExtensions.m40375d(context, regularButtonTopMarginId) / 2;
                } else {
                    ActInflater.m707c().warn("Unknown element in the buttons block: " + abstractC0030a3);
                    iM40375d = 0;
                }
                abstractC0030a2.m152c(iM40375d);
                i10 = i11;
            }
            this.configured = true;
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof AbstractC0030a) {
                return m738c((AbstractC0030a) obj);
            }
            return -1;
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof AbstractC0030a) {
                return m739d((AbstractC0030a) obj);
            }
            return -1;
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ boolean remove(Object obj) {
            if (obj instanceof AbstractC0030a) {
                return m740e((AbstractC0030a) obj);
            }
            return false;
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ int size() {
            return m737b();
        }
    }

    /* JADX INFO: renamed from: B4.d$b */
    /* JADX INFO: compiled from: DefaultActInflater.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f545a;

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
            f545a = iArr;
        }
    }

    /* JADX INFO: renamed from: B4.d$c */
    /* JADX INFO: compiled from: DefaultActInflater.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Landroidx/constraintlayout/widget/ConstraintLayout;", "a", "()Landroidx/constraintlayout/widget/ConstraintLayout;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<ConstraintLayout> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstraintLayout f546e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ConstraintLayout constraintLayout) {
            super(0);
            this.f546e = constraintLayout;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ConstraintLayout invoke() {
            return this.f546e;
        }
    }

    /* JADX INFO: renamed from: B4.d$d */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Comparisons.m29845d(Integer.valueOf(((ActButtons2) t10).getOrder()), Integer.valueOf(((ActButtons2) t11).getOrder()));
        }
    }

    /* JADX INFO: renamed from: B4.d$e */
    /* JADX INFO: compiled from: DefaultActInflater.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Landroid/view/View;", "a", "()Landroid/view/View;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<View> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ViewGroup f548i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C0035f f549j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ViewGroup viewGroup, C0035f c0035f) {
            super(0);
            this.f548i = viewGroup;
            this.f549j = c0035f;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final View invoke() {
            LayoutInflaterHolder layoutInflaterHolder = DefaultActInflater.this.inflaterHolder;
            Context context = this.f548i.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            View viewInflate = layoutInflaterHolder.m207a(context).inflate(this.f549j.getViewConfiguration().getLayoutId(), this.f548i, false);
            Intrinsics3.m34266f(viewInflate, "inflate(...)");
            return viewInflate;
        }
    }

    /* JADX INFO: renamed from: B4.d$f */
    /* JADX INFO: compiled from: DefaultActInflater.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Landroid/view/View;", "a", "()Landroid/view/View;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<View> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ViewGroup f551i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C0032c f552j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ViewGroup viewGroup, C0032c c0032c) {
            super(0);
            this.f551i = viewGroup;
            this.f552j = c0032c;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final View invoke() {
            LayoutInflaterHolder layoutInflaterHolder = DefaultActInflater.this.inflaterHolder;
            Context context = this.f551i.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            View viewInflate = layoutInflaterHolder.m207a(context).inflate(this.f552j.getViewConfiguration().getLayoutId(), this.f551i, false);
            Intrinsics3.m34266f(viewInflate, "inflate(...)");
            return viewInflate;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultActInflater(int i10, Context context) {
        super(i10);
        Intrinsics3.m34267g(context, "context");
        this.context = context;
        this.compactScrollButtons = BooleanExtensions2.m40364b(context, C8495b.f33171v0, false, 2, null);
        this.compactRearrangePreview = BooleanExtensions2.m40364b(context, C8495b.f33169u0, false, 2, null);
        this.containers = new ArrayList<>();
        this.inflaterHolder = new LayoutInflaterHolder();
        this.layoutId = m726p();
    }

    /* JADX INFO: renamed from: i */
    public static final void m718i(ActButtons2 config, SceneDialog dialog, DialogProgressAnimation2 progress, View view) {
        Intrinsics3.m34267g(config, "$config");
        Intrinsics3.m34267g(dialog, "$dialog");
        Intrinsics3.m34267g(progress, "$progress");
        config.m2899b().mo699a(dialog, progress);
    }

    @Override // p015B4.ActInflater
    /* JADX INFO: renamed from: d, reason: from getter */
    public int getLayoutId() {
        return this.layoutId;
    }

    @Override // p015B4.ActInflater
    /* JADX INFO: renamed from: e */
    public void mo710e(ViewGroup rootView, SceneDialog dialog, int minHeight) {
        Intrinsics3.m34267g(rootView, "rootView");
        Intrinsics3.m34267g(dialog, "dialog");
        ActInflater.m707c().debug("Starting default " + getName() + " act inflating");
        rootView.addView(LayoutInflater.from(rootView.getContext()).inflate(m726p(), rootView, false));
        Context context = rootView.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        LandscapePreviewIds landscapePreviewIdsM40411l = (ContextExtensions2.m23981a(context) && this.compactRearrangePreview && this.preview != null) ? DialogViewExtensions.m40411l(rootView) : null;
        for (ViewContainers3 viewContainers3 : this.containers) {
            for (AbstractC0029F abstractC0029F : viewContainers3.m149b()) {
                if (abstractC0029F instanceof C0035f) {
                    m731u((C0035f) abstractC0029F, rootView, landscapePreviewIdsM40411l != null ? landscapePreviewIdsM40411l.getPreviewContainerId() : viewContainers3.getContainerId(), dialog);
                } else if (abstractC0029F instanceof C0036g) {
                    m732v((C0036g) abstractC0029F, rootView, landscapePreviewIdsM40411l != null ? landscapePreviewIdsM40411l.getContentContainerId() : viewContainers3.getContainerId());
                } else if (abstractC0029F instanceof C0034e) {
                    m730t((C0034e) abstractC0029F, rootView, landscapePreviewIdsM40411l != null ? landscapePreviewIdsM40411l.getContentContainerId() : viewContainers3.getContainerId(), dialog);
                } else if (abstractC0029F instanceof C0032c) {
                    m728r((C0032c) abstractC0029F, rootView, landscapePreviewIdsM40411l != null ? landscapePreviewIdsM40411l.getContentContainerId() : viewContainers3.getContainerId(), dialog);
                } else if (abstractC0029F instanceof C0031b) {
                    m727q((C0031b) abstractC0029F, rootView, viewContainers3.getContainerId(), dialog);
                } else if (abstractC0029F instanceof C0033d) {
                    m729s((C0033d) abstractC0029F, rootView, viewContainers3.getContainerId());
                } else {
                    ActInflater.m707c().warn("Unknown element type " + abstractC0029F.getType());
                }
            }
        }
        if (this.buttonsAbove) {
            m733w(rootView, ((ViewContainers3) _Collections.m28214l0(this.containers)).getContainerId());
        }
        ActInflater.m707c().debug("Default " + getName() + " act has been inflated successfully");
    }

    /* JADX INFO: renamed from: h */
    public final Button m719h(ViewGroup parent, @IdRes int containerId, final ActButtons2 config, final SceneDialog dialog) {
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
        layoutParams2.bottomToBottom = iRandom;
        layoutParams2.topToTop = iRandom;
        int i10 = b.f545a[config.getProgressBarSide().ordinal()];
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
        DialogViewExtensions.m40405f(parent, containerId, new c(constraintLayout));
        button.setText(charSequenceM29807k);
        ApplyConfigExtensions.m12977f(button, config.getStyleId());
        button.setOnClickListener(new View.OnClickListener() { // from class: B4.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DefaultActInflater.m718i(config, dialog, dialogProgressAnimation2, view);
            }
        });
        return button;
    }

    /* JADX INFO: renamed from: j */
    public final void m720j() {
        if (this.preview != null) {
            m734x(this.title, this.context, C8495b.f33061C0);
            m734x(this.message, this.context, C8495b.f33059B0);
            m734x(this.customView, this.context, C8495b.f33179z0);
            a aVar = this.buttons;
            if (aVar != null) {
                aVar.m741g(this.context, C8495b.f33057A0, C8495b.f33177y0);
                return;
            }
            return;
        }
        if (this.title != null) {
            m734x(this.message, this.context, C8495b.f33059B0);
            m734x(this.customView, this.context, C8495b.f33179z0);
            a aVar2 = this.buttons;
            if (aVar2 != null) {
                aVar2.m741g(this.context, C8495b.f33057A0, C8495b.f33177y0);
                return;
            }
            return;
        }
        if (this.message != null) {
            m734x(this.customView, this.context, C8495b.f33179z0);
            a aVar3 = this.buttons;
            if (aVar3 != null) {
                aVar3.m741g(this.context, C8495b.f33057A0, C8495b.f33177y0);
                return;
            }
            return;
        }
        if (this.customView != null) {
            a aVar4 = this.buttons;
            if (aVar4 != null) {
                aVar4.m741g(this.context, C8495b.f33057A0, C8495b.f33177y0);
                return;
            }
            return;
        }
        a aVar5 = this.buttons;
        if (aVar5 != null) {
            aVar5.m741g(this.context, 0, C8495b.f33177y0);
        }
    }

    /* JADX INFO: renamed from: k */
    public final a m721k(ActButtons actButtons) {
        if (!actButtons.getUserOrder() && actButtons.size() > 1) {
            MutableCollectionsJVM.m28639B(actButtons, new d());
        }
        a aVar = new a();
        int i10 = 0;
        for (ActButtons2 actButtons2 : actButtons) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                Collections4.m28634w();
            }
            aVar.add(new C0031b(actButtons2));
            if (i10 != Collections4.m28626o(actButtons) && actButtons.getEnableDividers()) {
                aVar.add(new C0033d());
            }
            i10 = i11;
        }
        return aVar;
    }

    /* JADX INFO: renamed from: l */
    public final void m722l() {
        if (this.buttonsAbove) {
            m724n(this.preview, this.title, this.message, this.customView, this.buttons);
        } else {
            m723m(this.preview, this.title, this.message, this.customView, this.buttons);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m723m(C0035f preview, C0036g title, C0034e message, C0032c customView, List<? extends AbstractC0038i> buttons) {
        AbstractC0038i[] abstractC0038iArr;
        ArrayList<ViewContainers3> arrayList = this.containers;
        SpreadBuilder spreadBuilder = new SpreadBuilder(5);
        spreadBuilder.m34225a(preview);
        spreadBuilder.m34225a(title);
        spreadBuilder.m34225a(message);
        spreadBuilder.m34225a(customView);
        if (buttons == null || (abstractC0038iArr = (AbstractC0038i[]) buttons.toArray(new AbstractC0038i[0])) == null) {
            abstractC0038iArr = new AbstractC0038i[0];
        }
        spreadBuilder.m34226b(abstractC0038iArr);
        arrayList.add(new ViewContainers4((AbstractC0038i[]) spreadBuilder.m34228d(new AbstractC0038i[spreadBuilder.m34227c()])));
    }

    /* JADX INFO: renamed from: n */
    public final void m724n(C0035f preview, C0036g title, C0034e message, C0032c customView, List<? extends AbstractC0038i> buttons) {
        this.containers.add(new ViewContainers6(preview, title, message, customView));
        if (buttons != null) {
            ArrayList<ViewContainers3> arrayList = this.containers;
            AbstractC0038i[] abstractC0038iArr = (AbstractC0038i[]) buttons.toArray(new AbstractC0038i[0]);
            arrayList.add(new ViewContainers5((AbstractC0038i[]) Arrays.copyOf(abstractC0038iArr, abstractC0038iArr.length)));
        }
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public String getName() {
        return this.name;
    }

    @LayoutRes
    /* JADX INFO: renamed from: p */
    public final int m726p() {
        ActViewConfiguration viewConfiguration;
        C0032c c0032c = this.customView;
        if (c0032c == null || (viewConfiguration = c0032c.getViewConfiguration()) == null || !viewConfiguration.getScrollable()) {
            return this.buttonsAbove ? C8500g.f33250D : C8500g.f33251E;
        }
        return C8500g.f33252F;
    }

    /* JADX INFO: renamed from: q */
    public final void m727q(C0031b c0031b, ViewGroup viewGroup, int i10, SceneDialog sceneDialog) {
        Button buttonM719h = m719h(viewGroup, i10, c0031b.getConfig(), sceneDialog);
        if (buttonM719h != null) {
            DialogViewExtensions.m40406g(buttonM719h, c0031b.getTopMargin());
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m728r(C0032c c0032c, ViewGroup viewGroup, int i10, SceneDialog sceneDialog) {
        View viewM40405f = DialogViewExtensions.m40405f(viewGroup, i10, new f(viewGroup, c0032c));
        DialogViewExtensions.m40406g(viewM40405f, c0032c.getTopMargin());
        ActViewConfiguration3 configActViewListener = c0032c.getViewConfiguration().getConfigActViewListener();
        if (configActViewListener != null) {
            configActViewListener.mo2897a(viewM40405f, sceneDialog);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m729s(C0033d c0033d, ViewGroup viewGroup, int i10) {
        View view = new View(viewGroup.getContext(), null, 0, C8502i.f33310d);
        LinearLayout linearLayout = (LinearLayout) viewGroup.findViewById(i10);
        TypedArray typedArrayObtainStyledAttributes = viewGroup.getContext().obtainStyledAttributes(C8502i.f33310d, new int[]{R.attr.layout_height});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -2);
        typedArrayObtainStyledAttributes.recycle();
        linearLayout.addView(view, new ViewGroup.LayoutParams(-1, dimensionPixelSize));
        ApplyConfigExtensions.m12977f(view, C8502i.f33310d);
        DialogViewExtensions.m40406g(view, c0033d.getTopMargin());
    }

    /* JADX INFO: renamed from: t */
    public final void m730t(C0034e c0034e, ViewGroup viewGroup, @IdRes int i10, SceneDialog sceneDialog) {
        TextView textViewM40403d = DialogViewExtensions.m40403d(viewGroup, i10, c0034e.getStyleId(), c0034e.m156e().getText().m29807k(), c0034e.m156e().getEnableLinks());
        if (textViewM40403d != null) {
            ViewConfiguration<D> viewConfigurationM1307b = c0034e.m156e().m1307b();
            if (viewConfigurationM1307b != 0) {
                viewConfigurationM1307b.mo1778a(textViewM40403d, sceneDialog);
            }
            DialogViewExtensions.m40406g(textViewM40403d, c0034e.getTopMargin());
            ApplyConfigExtensions.m12974c(textViewM40403d, c0034e.getStyleId());
            textViewM40403d.setTextAlignment(c0034e.m156e().getAlign());
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m731u(C0035f c0035f, ViewGroup viewGroup, int i10, SceneDialog sceneDialog) {
        View viewM40405f = DialogViewExtensions.m40405f(viewGroup, i10, new e(viewGroup, c0035f));
        DialogViewExtensions.m40406g(viewM40405f, c0035f.getTopMargin());
        ActViewConfiguration3 configActViewListener = c0035f.getViewConfiguration().getConfigActViewListener();
        if (configActViewListener != null) {
            configActViewListener.mo2897a(viewM40405f, sceneDialog);
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m732v(C0036g c0036g, ViewGroup viewGroup, @IdRes int i10) {
        TextView textViewM40404e = DialogViewExtensions.m40404e(viewGroup, i10, c0036g.getStyleId(), c0036g.getTextLambda().m29807k(), false, 16, null);
        if (textViewM40404e != null) {
            DialogViewExtensions.m40406g(textViewM40404e, c0036g.getTopMargin());
            ApplyConfigExtensions.m12974c(textViewM40404e, c0036g.getStyleId());
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m733w(ViewGroup dialogLayout, int containerId) {
        View viewFindViewById = dialogLayout.findViewById(containerId);
        if (viewFindViewById != null) {
            ShadowExtensions2.m13023f(viewFindViewById, new View[0], null, 2, null);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m734x(AbstractC0029F abstractC0029F, Context context, @AttrRes int i10) {
        if (abstractC0029F == null || abstractC0029F.getTopMargin() != 0) {
            return;
        }
        abstractC0029F.m152c(DimensionExtensions.m40375d(context, i10));
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0078  */
    /* JADX INFO: renamed from: y */
    public final void m735y(String name, TextLambdaHolder title, MessageViewPackager2<SceneDialog> message, ActViewConfiguration preview, ActViewConfiguration customView, ActButtons buttons) {
        C0034e c0034e;
        boolean buttonsAbove;
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(title, "title");
        Intrinsics3.m34267g(message, "message");
        Intrinsics3.m34267g(buttons, "buttons");
        this.preview = preview != null ? new C0035f(preview) : null;
        if (!title.m1365c()) {
            title = null;
        }
        this.title = title != null ? new C0036g(title, C8502i.f33316j) : null;
        MessageViewPackager messageViewPackagerM1363a = message.m1363a();
        if (messageViewPackagerM1363a != null) {
            c0034e = new C0034e(messageViewPackagerM1363a, messageViewPackagerM1363a.getWide() ? C8502i.f33315i : C8502i.f33314h);
        } else {
            c0034e = null;
        }
        this.message = c0034e;
        this.customView = customView != null ? new C0032c(customView) : null;
        this.buttons = m721k(buttons);
        if (customView != null) {
            buttonsAbove = true;
            if (!customView.getScrollable()) {
                if (this.compactScrollButtons || !ContextExtensions2.m23981a(this.context)) {
                    buttonsAbove = buttons.getButtonsAbove();
                } else {
                    buttonsAbove = false;
                }
            }
        } else if (this.compactScrollButtons) {
            buttonsAbove = buttons.getButtonsAbove();
        } else {
            buttonsAbove = buttons.getButtonsAbove();
        }
        this.buttonsAbove = buttonsAbove;
        this.namePrivate = name;
        m720j();
        m722l();
    }
}
