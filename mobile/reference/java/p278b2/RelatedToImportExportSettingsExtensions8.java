package p278b2;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.Spanned;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.core.text.HtmlCompat;
import androidx.fragment.app.Fragment;
import androidx.p561activity.ComponentActivity;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.activity.HttpsCaActivationActivity;
import com.adguard.mobile.multikit.common.p300ui.extension.ActivityExtensions;
import com.adguard.mobile.multikit.common.p300ui.extension.LifecycleOwnerExtensions2;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p025C4.MessageViewPackager2;
import p025C4.SceneDialogPackager2;
import p025C4.SceneDialogPackager3;
import p026C5.C0280c;
import p026C5.OptionalHolder;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p035D4.ViewConfiguration;
import p035D4.ViewConfiguration3;
import p045E4.ActButtons;
import p045E4.ActButtons3;
import p045E4.ActViewConfiguration2;
import p045E4.ActViewConfiguration3;
import p055F4.DefaultActPackager;
import p055F4.SceneStartPackager;
import p110L.Category;
import p133N2.ExportViewModel;
import p133N2.ImportViewModel;
import p143O2.CategoryItem;
import p143O2.ExportState;
import p143O2.ExportUiState2;
import p143O2.ExportUiState4;
import p143O2.ExportUiState5;
import p143O2.ExportUiState6;
import p143O2.ImportState;
import p143O2.ImportUiState2;
import p143O2.ImportUiState4;
import p143O2.ImportUiState6;
import p143O2.PendingImport;
import p225W4.ListenerExtensions;
import p266a5.Snack;
import p266a5.SnackMessageBuilder;
import p315e.C7986b;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p337g.ExportShareExtensions;
import p343g5.FileManagerWrapper;
import p343g5.Navigation2;
import p363i3.C8499f;
import p376j5.CustomizableLinkMovementMethod;
import p385k3.AndroidVersion;
import p438p1.FilterWithMeta;
import p442p5.StartImage;
import p488t7.InterfaceC10177a;
import p538y3.ColorExtensions;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p539y4.NavigationBackPolicy;
import p539y4.RequestResult3;
import p539y4.SceneDialog;
import p557N4.AbstractC1350S;
import p557N4.DividerHandlers;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.RecyclerAssistant;
import p557N4.Shadows;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref;
import p568kotlin.jvm.internal.Ref4;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: b2.x, reason: use source file name */
/* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aW\u0010\u0011\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0011\u0010\u0012\u001a!\u0010\u0014\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a/\u0010\u0016\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0016\u0010\u0017\u001aG\u0010 \u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00100\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b \u0010!\u001aI\u0010&\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\"2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00100\u001d2\b\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b&\u0010'\u001a\u001f\u0010*\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+\u001a'\u0010-\u001a\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010,\u001a\u00020(H\u0002¢\u0006\u0004\b-\u0010.\u001aC\u00103\u001a\u00020\u0010*\u00020/2\b\b\u0001\u00100\u001a\u00020\u00072\b\b\u0001\u00101\u001a\u00020\u00072\u0006\u00102\u001a\u00020(2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00100\u001dH\u0002¢\u0006\u0004\b3\u00104\u001a?\u0010>\u001a\u00020\u0010*\u00020\u00052\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u0002072\f\u0010;\u001a\b\u0012\u0004\u0012\u00020:092\f\u0010=\u001a\b\u0012\u0004\u0012\u00020<0\rH\u0002¢\u0006\u0004\b>\u0010?\u001a\u0013\u0010A\u001a\u00020\u0007*\u00020@H\u0003¢\u0006\u0004\bA\u0010B¨\u0006C"}, m34209d2 = {"Lb2/w;", "Landroid/app/Activity;", "activity", "Landroidx/fragment/app/Fragment;", "fragment", "Landroid/view/View;", "view", "", "importRequestCode", "exportRequestCode", "permissionRequestCode", "", "grantResults", "Lkotlin/Function0;", "", "generateFileName", "Le7/E;", "h", "(Lb2/w;Landroid/app/Activity;Landroidx/fragment/app/Fragment;Landroid/view/View;III[ILt7/a;)V", "requestCode", "o", "(Lb2/w;Landroidx/fragment/app/Fragment;I)V", "n", "(Lb2/w;Landroidx/fragment/app/Fragment;ILt7/a;)V", "Landroidx/activity/ComponentActivity;", "LN2/a;", "exportViewModel", "Landroid/net/Uri;", "uri", "Lkotlin/Function1;", "navigateTo", "fileName", "k", "(Lb2/w;Landroidx/activity/ComponentActivity;LN2/a;Landroid/net/Uri;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V", "LN2/b;", "importViewModel", "LO2/l;", "resumeWith", "l", "(Lb2/w;Landroidx/activity/ComponentActivity;LN2/b;Landroid/net/Uri;Lkotlin/jvm/functions/Function1;LO2/l;)V", "Lb2/p0;", "showSnackStrategy", "j", "(Landroid/view/View;Lb2/p0;)V", "warningStrategy", "m", "(Landroid/app/Activity;Landroid/view/View;Lb2/p0;)V", "LF4/c;", "title", "message", "strategy", "f", "(LF4/c;IILb2/p0;Lkotlin/jvm/functions/Function1;)V", "Ly4/p;", "dialog", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "LC5/c;", "Lb2/r;", "impexButtonViewsHolder", "", "isBusy", IntegerTokenConverter.CONVERTER_KEY, "(Landroid/view/View;Ly4/p;Landroidx/recyclerview/widget/RecyclerView;LC5/c;Lt7/a;)V", "LO2/n;", "g", "(LO2/n;)I", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class RelatedToImportExportSettingsExtensions8 {

    /* JADX INFO: renamed from: b2.x$a */
    /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f13853a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f13854b;

        static {
            int[] iArr = new int[RelatedToImportExportSettingsExtensions5.values().length];
            try {
                iArr[RelatedToImportExportSettingsExtensions5.Import.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RelatedToImportExportSettingsExtensions5.Export.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f13853a = iArr;
            int[] iArr2 = new int[ImportUiState6.values().length];
            try {
                iArr2[ImportUiState6.Annoyances.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ImportUiState6.HttpsFiltering.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ImportUiState6.SamsungPay.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ImportUiState6.Firewall.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ImportUiState6.Watchdog.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            f13854b = iArr2;
        }
    }

    /* JADX INFO: renamed from: b2.x$b */
    /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/e;", "Le7/E;", "b", "(LE4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<ActViewConfiguration2, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f13855e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RelatedToImportExportSettingsExtensions5 f13856i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f13857j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Function1<Integer, Unit> f13858k;

        /* JADX INFO: renamed from: b2.x$b$a */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Function1<Integer, Unit> f13859e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ SceneDialog f13860i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super Integer, Unit> function1, SceneDialog sceneDialog) {
                super(0);
                this.f13859e = function1;
                this.f13860i = sceneDialog;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f13859e.invoke(Integer.valueOf(C7990f.f28096w5));
                this.f13860i.dismiss();
            }
        }

        /* JADX INFO: renamed from: b2.x$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class C11041b {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f13861a;

            static {
                int[] iArr = new int[RelatedToImportExportSettingsExtensions5.values().length];
                try {
                    iArr[RelatedToImportExportSettingsExtensions5.Import.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[RelatedToImportExportSettingsExtensions5.Export.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f13861a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(int i10, RelatedToImportExportSettingsExtensions5 relatedToImportExportSettingsExtensions5, int i11, Function1<? super Integer, Unit> function1) {
            super(1);
            this.f13855e = i10;
            this.f13856i = relatedToImportExportSettingsExtensions5;
            this.f13857j = i11;
            this.f13858k = function1;
        }

        /* JADX INFO: renamed from: c */
        public static final void m15344c(int i10, RelatedToImportExportSettingsExtensions5 strategy, int i11, Function1 navigateTo, View view, SceneDialog dialog) {
            Intrinsics3.m34267g(strategy, "$strategy");
            Intrinsics3.m34267g(navigateTo, "$navigateTo");
            Intrinsics3.m34267g(view, "view");
            Intrinsics3.m34267g(dialog, "dialog");
            ((TextView) view.findViewById(C7990f.f28133z9)).setText(i10);
            TextView textView = (TextView) view.findViewById(C7990f.f27600D6);
            int i12 = C11041b.f13861a[strategy.ordinal()];
            if (i12 == 1) {
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                textView.setText(i11 != 0 ? HtmlCompat.fromHtml(context.getString(i11, Arrays.copyOf(new Object[]{"showSupportFragment"}, 1)), 63) : null);
            } else if (i12 == 2) {
                Context context2 = view.getContext();
                Intrinsics3.m34266f(context2, "getContext(...)");
                String strM40367c = ColorExtensions.m40367c(ColorExtensions.m40365a(context2, C7986b.f27273G), false);
                Context context3 = view.getContext();
                Intrinsics3.m34266f(context3, "getContext(...)");
                textView.setText(i11 != 0 ? HtmlCompat.fromHtml(context3.getString(i11, Arrays.copyOf(new Object[]{strM40367c, "showSupportFragment"}, 2)), 63) : null);
            }
            Intrinsics3.m34264d(textView);
            textView.setMovementMethod(new CustomizableLinkMovementMethod(textView, (Tuples<String, ? extends InterfaceC10177a<Unit>>[]) new Tuples[]{Tuples3.m27680a("showSupportFragment", new a(navigateTo, dialog))}));
        }

        /* JADX INFO: renamed from: b */
        public final void m15345b(ActViewConfiguration2 customView) {
            Intrinsics3.m34267g(customView, "$this$customView");
            final int i10 = this.f13855e;
            final RelatedToImportExportSettingsExtensions5 relatedToImportExportSettingsExtensions5 = this.f13856i;
            final int i11 = this.f13857j;
            final Function1<Integer, Unit> function1 = this.f13858k;
            customView.m2894a(new ActViewConfiguration3() { // from class: b2.y
                @Override // p045E4.ActViewConfiguration3
                /* JADX INFO: renamed from: a */
                public final void mo2897a(View view, SceneDialog sceneDialog) {
                    RelatedToImportExportSettingsExtensions8.b.m15344c(i10, relatedToImportExportSettingsExtensions5, i11, function1, view, sceneDialog);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ActViewConfiguration2 actViewConfiguration2) {
            m15345b(actViewConfiguration2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: b2.x$c */
    /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Ly4/o;", "requestResult", "Le7/E;", "a", "(Ly4/o;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<RequestResult3, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RelatedToImportExportSettings f13862e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Fragment f13863i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f13864j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Activity f13865k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ View f13866l;

        /* JADX INFO: renamed from: b2.x$c$a */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f13867a;

            static {
                int[] iArr = new int[RequestResult3.values().length];
                try {
                    iArr[RequestResult3.Granted.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[RequestResult3.DeniedForever.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[RequestResult3.Denied.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f13867a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(RelatedToImportExportSettings relatedToImportExportSettings, Fragment fragment, int i10, Activity activity, View view) {
            super(1);
            this.f13862e = relatedToImportExportSettings;
            this.f13863i = fragment;
            this.f13864j = i10;
            this.f13865k = activity;
            this.f13866l = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m15346a(RequestResult3 requestResult) {
            Intrinsics3.m34267g(requestResult, "requestResult");
            int i10 = a.f13867a[requestResult.ordinal()];
            if (i10 == 1) {
                RelatedToImportExportSettingsExtensions8.m15342o(this.f13862e, this.f13863i, this.f13864j);
            } else if (i10 == 2) {
                RelatedToImportExportSettingsExtensions8.m15340m(this.f13865k, this.f13866l, RelatedToImportExportSettingsExtensions5.Import);
            } else {
                if (i10 != 3) {
                    return;
                }
                RelatedToImportExportSettingsExtensions8.m15337j(this.f13866l, RelatedToImportExportSettingsExtensions5.Import);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(RequestResult3 requestResult3) {
            m15346a(requestResult3);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: b2.x$d */
    /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Ly4/o;", "requestResult", "Le7/E;", "a", "(Ly4/o;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<RequestResult3, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RelatedToImportExportSettings f13868e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Fragment f13869i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f13870j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ InterfaceC10177a<String> f13871k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Activity f13872l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ View f13873m;

        /* JADX INFO: renamed from: b2.x$d$a */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f13874a;

            static {
                int[] iArr = new int[RequestResult3.values().length];
                try {
                    iArr[RequestResult3.Granted.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[RequestResult3.DeniedForever.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[RequestResult3.Denied.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f13874a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(RelatedToImportExportSettings relatedToImportExportSettings, Fragment fragment, int i10, InterfaceC10177a<String> interfaceC10177a, Activity activity, View view) {
            super(1);
            this.f13868e = relatedToImportExportSettings;
            this.f13869i = fragment;
            this.f13870j = i10;
            this.f13871k = interfaceC10177a;
            this.f13872l = activity;
            this.f13873m = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m15347a(RequestResult3 requestResult) {
            Intrinsics3.m34267g(requestResult, "requestResult");
            int i10 = a.f13874a[requestResult.ordinal()];
            if (i10 == 1) {
                RelatedToImportExportSettingsExtensions8.m15341n(this.f13868e, this.f13869i, this.f13870j, this.f13871k);
            } else if (i10 == 2) {
                RelatedToImportExportSettingsExtensions8.m15340m(this.f13872l, this.f13873m, RelatedToImportExportSettingsExtensions5.Export);
            } else {
                if (i10 != 3) {
                    return;
                }
                RelatedToImportExportSettingsExtensions8.m15337j(this.f13873m, RelatedToImportExportSettingsExtensions5.Export);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(RequestResult3 requestResult3) {
            m15347a(requestResult3);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: b2.x$e */
    /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SceneDialog f13875e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C0280c<ImpexButtonViews> f13876i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RecyclerView f13877j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ InterfaceC10177a<Boolean> f13878k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(SceneDialog sceneDialog, C0280c<ImpexButtonViews> c0280c, RecyclerView recyclerView, InterfaceC10177a<Boolean> interfaceC10177a) {
            super(1);
            this.f13875e = sceneDialog;
            this.f13876i = c0280c;
            this.f13877j = recyclerView;
            this.f13878k = interfaceC10177a;
        }

        /* JADX INFO: renamed from: a */
        public final void m15348a(View it) {
            View childAt;
            Intrinsics3.m34267g(it, "it");
            Object obj = this.f13875e;
            if (obj instanceof ComponentActivity) {
                LinearLayout linearLayout = (LinearLayout) ((ComponentActivity) obj).findViewById(C8499f.f33245y);
                View view = null;
                View childAt2 = linearLayout != null ? linearLayout.getChildAt(0) : null;
                ViewGroup viewGroup = childAt2 instanceof ViewGroup ? (ViewGroup) childAt2 : null;
                if (viewGroup == null) {
                    return;
                }
                int childCount = viewGroup.getChildCount();
                int i10 = 0;
                while (true) {
                    if (i10 >= childCount) {
                        childAt = null;
                        break;
                    }
                    childAt = viewGroup.getChildAt(i10);
                    if (childAt instanceof Button) {
                        break;
                    } else {
                        i10++;
                    }
                }
                Button button = (Button) childAt;
                if (button == null) {
                    return;
                }
                int childCount2 = viewGroup.getChildCount();
                for (int i11 = 0; i11 < childCount2; i11++) {
                    View childAt3 = viewGroup.getChildAt(i11);
                    if (childAt3 instanceof ProgressBar) {
                        view = childAt3;
                        break;
                    }
                }
                ProgressBar progressBar = (ProgressBar) view;
                if (progressBar == null) {
                    return;
                }
                this.f13876i.m1370b(new ImpexButtonViews(progressBar, button, this.f13877j));
                boolean zBooleanValue = this.f13878k.invoke().booleanValue();
                progressBar.setVisibility(zBooleanValue ? 0 : 8);
                button.setEnabled(!zBooleanValue);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m15348a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: b2.x$f */
    /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/h;", "Le7/E;", "c", "(LC4/h;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<SceneDialogPackager2, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ExportViewModel f13879e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Uri f13880i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f13881j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ ComponentActivity f13882k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Function1<Integer, Unit> f13883l;

        /* JADX INFO: renamed from: b2.x$f$a */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LO2/e;", "state", "Le7/E;", "a", "(LO2/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ExportState, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<ExportUiState4.Categories> f13884e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C0280c<ImpexButtonViews> f13885i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref4<RecyclerAssistant> f13886j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ int f13887k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ int f13888l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ int f13889m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ int f13890n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ int f13891o;

            /* JADX INFO: renamed from: p */
            public final /* synthetic */ Ref4<Integer> f13892p;

            /* JADX INFO: renamed from: q */
            public final /* synthetic */ C0280c<SceneDialog> f13893q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Ref4<ExportUiState4.Categories> ref4, C0280c<ImpexButtonViews> c0280c, Ref4<RecyclerAssistant> ref5, int i10, int i11, int i12, int i13, int i14, Ref4<Integer> ref6, C0280c<SceneDialog> c0280c2) {
                super(1);
                this.f13884e = ref4;
                this.f13885i = c0280c;
                this.f13886j = ref5;
                this.f13887k = i10;
                this.f13888l = i11;
                this.f13889m = i12;
                this.f13890n = i13;
                this.f13891o = i14;
                this.f13892p = ref6;
                this.f13893q = c0280c2;
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r5v1, types: [O2.f, T, java.lang.Object] */
            /* JADX INFO: renamed from: a */
            public final void m15354a(ExportState state) {
                int i10;
                Intrinsics3.m34267g(state, "state");
                ?? ui = state.getUi();
                if (ui instanceof ExportUiState4.Categories) {
                    this.f13884e.f36707e = ui;
                    ImpexButtonViews impexButtonViewsM1369a = this.f13885i.m1369a();
                    if (impexButtonViewsM1369a != null) {
                        ExportUiState4.Categories categories = (ExportUiState4.Categories) ui;
                        boolean busy = categories.getBusy();
                        List<CategoryItem> listM9150d = categories.m9150d();
                        boolean z9 = false;
                        if (!(listM9150d instanceof Collection) || !listM9150d.isEmpty()) {
                            Iterator<T> it = listM9150d.iterator();
                            while (it.hasNext()) {
                                if (((CategoryItem) it.next()).getChecked()) {
                                    z9 = true;
                                    break;
                                }
                            }
                        }
                        impexButtonViewsM1369a.m15317a(busy, z9);
                    }
                    RecyclerAssistant recyclerAssistant = this.f13886j.f36707e;
                    if (recyclerAssistant != null) {
                        recyclerAssistant.m8658a();
                    }
                    i10 = this.f13887k;
                } else if (ui instanceof ExportUiState4.b) {
                    i10 = this.f13888l;
                } else if (ui instanceof ExportUiState6) {
                    i10 = this.f13889m;
                } else if (ui instanceof ExportUiState5) {
                    i10 = this.f13890n;
                } else {
                    if (!Intrinsics3.m34262b(ui, ExportUiState4.c.f7685a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i10 = this.f13891o;
                }
                Integer num = this.f13892p.f36707e;
                if (num != null && num.intValue() == i10) {
                    return;
                }
                this.f13892p.f36707e = Integer.valueOf(i10);
                SceneDialog sceneDialogM1369a = this.f13893q.m1369a();
                if (sceneDialogM1369a != null) {
                    sceneDialogM1369a.mo23881e(i10);
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ExportState exportState) {
                m15354a(exportState);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: b2.x$f$b */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/d;", "Le7/E;", "a", "(LF4/d;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<SceneStartPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ExportViewModel f13894e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(ExportViewModel exportViewModel) {
                super(1);
                this.f13894e = exportViewModel;
            }

            /* JADX INFO: renamed from: a */
            public final void m15355a(SceneStartPackager onStart) {
                Intrinsics3.m34267g(onStart, "$this$onStart");
                this.f13894e.m7887j();
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SceneStartPackager sceneStartPackager) {
                m15355a(sceneStartPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: b2.x$f$c */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ExportViewModel f13895e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Uri f13896i;

            /* JADX INFO: renamed from: b2.x$f$c$a */
            /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/e;", "Le7/E;", "b", "(LE4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActViewConfiguration2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ExportViewModel f13897e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Uri f13898i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(ExportViewModel exportViewModel, Uri uri) {
                    super(1);
                    this.f13897e = exportViewModel;
                    this.f13898i = uri;
                }

                /* JADX INFO: renamed from: c */
                public static final void m15358c(ExportViewModel exportViewModel, Uri uri, View view, SceneDialog sceneDialog) {
                    Intrinsics3.m34267g(exportViewModel, "$exportViewModel");
                    Intrinsics3.m34267g(uri, "$uri");
                    Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                    Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 1>");
                    exportViewModel.m8456z(new ExportUiState2.Start(uri));
                }

                /* JADX INFO: renamed from: b */
                public final void m15359b(ActViewConfiguration2 customView) {
                    Intrinsics3.m34267g(customView, "$this$customView");
                    final ExportViewModel exportViewModel = this.f13897e;
                    final Uri uri = this.f13898i;
                    customView.m2894a(new ActViewConfiguration3() { // from class: b2.B
                        @Override // p045E4.ActViewConfiguration3
                        /* JADX INFO: renamed from: a */
                        public final void mo2897a(View view, SceneDialog sceneDialog) {
                            RelatedToImportExportSettingsExtensions8.f.c.a.m15358c(exportViewModel, uri, view, sceneDialog);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActViewConfiguration2 actViewConfiguration2) {
                    m15359b(actViewConfiguration2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(ExportViewModel exportViewModel, Uri uri) {
                super(1);
                this.f13895e = exportViewModel;
                this.f13896i = uri;
            }

            /* JADX INFO: renamed from: a */
            public final void m15356a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.getTitle().m29804h(C7996l.f30046jk);
                defaultAct.m3166e(C7991g.f28363j5, new a(this.f13895e, this.f13896i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m15356a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: b2.x$f$d */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C0280c<ImpexButtonViews> f13899e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref4<RecyclerAssistant> f13900i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref4<ExportUiState4.Categories> f13901j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ ExportViewModel f13902k;

            /* JADX INFO: renamed from: b2.x$f$d$a */
            /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/e;", "Le7/E;", "b", "(LE4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActViewConfiguration2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ C0280c<ImpexButtonViews> f13903e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Ref4<RecyclerAssistant> f13904i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Ref4<ExportUiState4.Categories> f13905j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ ExportViewModel f13906k;

                /* JADX INFO: renamed from: b2.x$f$d$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
                public static final class C11042a extends Lambda implements InterfaceC10177a<Boolean> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Ref4<ExportUiState4.Categories> f13907e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11042a(Ref4<ExportUiState4.Categories> ref4) {
                        super(0);
                        this.f13907e = ref4;
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // p488t7.InterfaceC10177a
                    public final Boolean invoke() {
                        ExportUiState4.Categories categories = this.f13907e.f36707e;
                        boolean z9 = false;
                        if (categories != null && categories.getBusy()) {
                            z9 = true;
                        }
                        return Boolean.valueOf(z9);
                    }
                }

                /* JADX INFO: renamed from: b2.x$f$d$a$b */
                /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class b extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Ref4<ExportUiState4.Categories> f13908e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ ExportViewModel f13909i;

                    /* JADX INFO: renamed from: b2.x$f$d$a$b$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/W;", "Le7/E;", "a", "(LN4/W;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11043a extends Lambda implements Function1<Shadows, Unit> {

                        /* JADX INFO: renamed from: e */
                        public static final C11043a f13910e = new C11043a();

                        public C11043a() {
                            super(1);
                        }

                        /* JADX INFO: renamed from: a */
                        public final void m15365a(Shadows shadows) {
                            Intrinsics3.m34267g(shadows, "$this$shadows");
                            shadows.m8681c(true);
                        }

                        @Override // p568kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Shadows shadows) {
                            m15365a(shadows);
                            return Unit.f31232a;
                        }
                    }

                    /* JADX INFO: renamed from: b2.x$f$d$a$b$b, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11044b extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ Ref4<ExportUiState4.Categories> f13911e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ ExportViewModel f13912i;

                        /* JADX INFO: renamed from: b2.x$f$d$a$b$b$a, reason: collision with other inner class name */
                        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
                        public static final class C11045a extends Lambda implements InterfaceC10177a<Boolean> {

                            /* JADX INFO: renamed from: e */
                            public final /* synthetic */ Ref4<ExportUiState4.Categories> f13913e;

                            /* JADX INFO: renamed from: i */
                            public final /* synthetic */ CategoryItem f13914i;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public C11045a(Ref4<ExportUiState4.Categories> ref4, CategoryItem categoryItem) {
                                super(0);
                                this.f13913e = ref4;
                                this.f13914i = categoryItem;
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            /* JADX WARN: Code duplicated, block: B:16:0x0036  */
                            @Override // p488t7.InterfaceC10177a
                            public final Boolean invoke() {
                                boolean checked;
                                List<CategoryItem> listM9150d;
                                Object next;
                                ExportUiState4.Categories categories = this.f13913e.f36707e;
                                if (categories == null || (listM9150d = categories.m9150d()) == null) {
                                    checked = false;
                                } else {
                                    CategoryItem categoryItem = this.f13914i;
                                    Iterator<T> it = listM9150d.iterator();
                                    do {
                                        if (!it.hasNext()) {
                                            next = null;
                                            break;
                                        }
                                        next = it.next();
                                    } while (((CategoryItem) next).getCategory() != categoryItem.getCategory());
                                    CategoryItem categoryItem2 = (CategoryItem) next;
                                    if (categoryItem2 != null) {
                                        checked = categoryItem2.getChecked();
                                    } else {
                                        checked = false;
                                    }
                                }
                                return Boolean.valueOf(checked);
                            }
                        }

                        /* JADX INFO: renamed from: b2.x$f$d$a$b$b$b, reason: collision with other inner class name */
                        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
                        public static final class C11046b extends Lambda implements InterfaceC10177a<Boolean> {

                            /* JADX INFO: renamed from: e */
                            public final /* synthetic */ Ref4<ExportUiState4.Categories> f13915e;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public C11046b(Ref4<ExportUiState4.Categories> ref4) {
                                super(0);
                                this.f13915e = ref4;
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // p488t7.InterfaceC10177a
                            public final Boolean invoke() {
                                ExportUiState4.Categories categories = this.f13915e.f36707e;
                                boolean z9 = false;
                                if (categories != null && !categories.getBusy()) {
                                    z9 = true;
                                }
                                return Boolean.valueOf(z9);
                            }
                        }

                        /* JADX INFO: renamed from: b2.x$f$d$a$b$b$c */
                        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
                        public static final class c extends Lambda implements InterfaceC10177a<Boolean> {

                            /* JADX INFO: renamed from: e */
                            public final /* synthetic */ Ref4<ExportUiState4.Categories> f13916e;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public c(Ref4<ExportUiState4.Categories> ref4) {
                                super(0);
                                this.f13916e = ref4;
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            /* JADX WARN: Code duplicated, block: B:16:0x0032  */
                            @Override // p488t7.InterfaceC10177a
                            public final Boolean invoke() {
                                boolean checked;
                                List<CategoryItem> listM9150d;
                                Object next;
                                ExportUiState4.Categories categories = this.f13916e.f36707e;
                                if (categories == null || (listM9150d = categories.m9150d()) == null) {
                                    checked = false;
                                } else {
                                    Iterator<T> it = listM9150d.iterator();
                                    do {
                                        if (!it.hasNext()) {
                                            next = null;
                                            break;
                                        }
                                        next = it.next();
                                    } while (((CategoryItem) next).getCategory() != Category.Filters);
                                    CategoryItem categoryItem = (CategoryItem) next;
                                    if (categoryItem != null) {
                                        checked = categoryItem.getChecked();
                                    } else {
                                        checked = false;
                                    }
                                }
                                return Boolean.valueOf(checked);
                            }
                        }

                        /* JADX INFO: renamed from: b2.x$f$d$a$b$b$d, reason: collision with other inner class name */
                        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "checked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                        public static final class C11047d extends Lambda implements Function1<Boolean, Unit> {

                            /* JADX INFO: renamed from: e */
                            public final /* synthetic */ ExportViewModel f13917e;

                            /* JADX INFO: renamed from: i */
                            public final /* synthetic */ CategoryItem f13918i;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public C11047d(ExportViewModel exportViewModel, CategoryItem categoryItem) {
                                super(1);
                                this.f13917e = exportViewModel;
                                this.f13918i = categoryItem;
                            }

                            /* JADX INFO: renamed from: a */
                            public final void m15366a(boolean z9) {
                                this.f13917e.m8456z(new ExportUiState2.ToggleCategory(this.f13918i.getCategory(), z9));
                            }

                            @Override // p568kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                m15366a(bool.booleanValue());
                                return Unit.f31232a;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11044b(Ref4<ExportUiState4.Categories> ref4, ExportViewModel exportViewModel) {
                            super(1);
                            this.f13911e = ref4;
                            this.f13912i = exportViewModel;
                        }

                        @Override // p568kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                            invoke2(list);
                            return Unit.f31232a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(List<AbstractC1350S<?>> entities) {
                            Collection<? extends AbstractC1350S<?>> collectionM28624m;
                            List<CategoryItem> listM9150d;
                            Intrinsics3.m34267g(entities, "$this$entities");
                            ExportUiState4.Categories categories = this.f13911e.f36707e;
                            if (categories == null || (listM9150d = categories.m9150d()) == null) {
                                collectionM28624m = Collections4.m28624m();
                            } else {
                                Ref4<ExportUiState4.Categories> ref4 = this.f13911e;
                                ExportViewModel exportViewModel = this.f13912i;
                                collectionM28624m = new ArrayList<>(Iterables2.m28635x(listM9150d, 10));
                                for (CategoryItem categoryItem : listM9150d) {
                                    collectionM28624m.add(new RelatedToImportExportSettingsExtensions4(categoryItem, new C11045a(ref4, categoryItem), new C11046b(ref4), new c(ref4), C7996l.f29789dk, new C11047d(exportViewModel, categoryItem)));
                                }
                            }
                            entities.addAll(collectionM28624m);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(Ref4<ExportUiState4.Categories> ref4, ExportViewModel exportViewModel) {
                        super(1);
                        this.f13908e = ref4;
                        this.f13909i = exportViewModel;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m15364a(LinearRecyclerPackager linearRecycler) {
                        Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
                        linearRecycler.m8708N(C11043a.f13910e);
                        linearRecycler.m8719r(new C11044b(this.f13908e, this.f13909i));
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
                        m15364a(linearRecyclerPackager);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(C0280c<ImpexButtonViews> c0280c, Ref4<RecyclerAssistant> ref4, Ref4<ExportUiState4.Categories> ref5, ExportViewModel exportViewModel) {
                    super(1);
                    this.f13903e = c0280c;
                    this.f13904i = ref4;
                    this.f13905j = ref5;
                    this.f13906k = exportViewModel;
                }

                /* JADX WARN: Type inference failed for: r5v2, types: [N4.Q, T, java.lang.Object] */
                /* JADX INFO: renamed from: c */
                public static final void m15362c(C0280c buttonViewsWeakHolder, Ref4 recyclerAssistant, Ref4 currentState, ExportViewModel exportViewModel, View view, SceneDialog dialog) {
                    Intrinsics3.m34267g(buttonViewsWeakHolder, "$buttonViewsWeakHolder");
                    Intrinsics3.m34267g(recyclerAssistant, "$recyclerAssistant");
                    Intrinsics3.m34267g(currentState, "$currentState");
                    Intrinsics3.m34267g(exportViewModel, "$exportViewModel");
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(dialog, "dialog");
                    RecyclerView recyclerView = view instanceof RecyclerView ? (RecyclerView) view : null;
                    if (recyclerView == null) {
                        return;
                    }
                    RelatedToImportExportSettingsExtensions8.m15336i(view, dialog, recyclerView, buttonViewsWeakHolder, new C11042a(currentState));
                    OptionalHolder optionalHolder = new OptionalHolder(null);
                    ?? M8586d = LinearRecyclerPackager2.m8586d(recyclerView, null, new b(currentState, exportViewModel), 2, null);
                    recyclerAssistant.f36707e = M8586d;
                    optionalHolder.m1367e(M8586d);
                }

                /* JADX INFO: renamed from: b */
                public final void m15363b(ActViewConfiguration2 customView) {
                    Intrinsics3.m34267g(customView, "$this$customView");
                    customView.m2896c(true);
                    final C0280c<ImpexButtonViews> c0280c = this.f13903e;
                    final Ref4<RecyclerAssistant> ref4 = this.f13904i;
                    final Ref4<ExportUiState4.Categories> ref5 = this.f13905j;
                    final ExportViewModel exportViewModel = this.f13906k;
                    customView.m2894a(new ActViewConfiguration3() { // from class: b2.C
                        @Override // p045E4.ActViewConfiguration3
                        /* JADX INFO: renamed from: a */
                        public final void mo2897a(View view, SceneDialog sceneDialog) {
                            RelatedToImportExportSettingsExtensions8.f.d.a.m15362c(c0280c, ref4, ref5, exportViewModel, view, sceneDialog);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActViewConfiguration2 actViewConfiguration2) {
                    m15363b(actViewConfiguration2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: b2.x$f$d$b */
            /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ExportViewModel f13919e;

                /* JADX INFO: renamed from: b2.x$f$d$b$a */
                /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ ExportViewModel f13920e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public a(ExportViewModel exportViewModel) {
                        super(1);
                        this.f13920e = exportViewModel;
                    }

                    /* JADX INFO: renamed from: c */
                    public static final void m15369c(ExportViewModel exportViewModel, SceneDialog sceneDialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(exportViewModel, "$exportViewModel");
                        Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 0>");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        exportViewModel.m8456z(ExportUiState2.a.f7674a);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m15370b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f29746ck);
                        final ExportViewModel exportViewModel = this.f13920e;
                        positive.m2910d(new DialogInterface.b() { // from class: b2.D
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                RelatedToImportExportSettingsExtensions8.f.d.b.a.m15369c(exportViewModel, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m15370b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(ExportViewModel exportViewModel) {
                    super(1);
                    this.f13919e = exportViewModel;
                }

                /* JADX INFO: renamed from: a */
                public final void m15367a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(new a(this.f13919e));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m15367a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(C0280c<ImpexButtonViews> c0280c, Ref4<RecyclerAssistant> ref4, Ref4<ExportUiState4.Categories> ref5, ExportViewModel exportViewModel) {
                super(1);
                this.f13899e = c0280c;
                this.f13900i = ref4;
                this.f13901j = ref5;
                this.f13902k = exportViewModel;
            }

            /* JADX INFO: renamed from: a */
            public final void m15360a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.getTitle().m29804h(C7996l.f30046jk);
                defaultAct.m3166e(C7991g.f28398o5, new a(this.f13899e, this.f13900i, this.f13901j, this.f13902k));
                defaultAct.m3165d(new b(this.f13902k));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m15360a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: b2.x$f$e */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class e extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f13921e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ComponentActivity f13922i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Uri f13923j;

            /* JADX INFO: renamed from: b2.x$f$e$a */
            /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Context, CharSequence> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ String f13924e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(String str) {
                    super(1);
                    this.f13924e = str;
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final CharSequence invoke(Context context) {
                    Intrinsics3.m34267g(context, "$this$null");
                    String string = context.getString(C7996l.f29918gk, this.f13924e);
                    Intrinsics3.m34266f(string, "getString(...)");
                    return string;
                }
            }

            /* JADX INFO: renamed from: b2.x$f$e$b */
            /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ComponentActivity f13925e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ String f13926i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Uri f13927j;

                /* JADX INFO: renamed from: b2.x$f$e$b$a */
                /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ ComponentActivity f13928e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ String f13929i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ Uri f13930j;

                    /* JADX INFO: renamed from: b2.x$f$e$b$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11048a extends Lambda implements InterfaceC10177a<Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ ComponentActivity f13931e;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11048a(ComponentActivity componentActivity) {
                            super(0);
                            this.f13931e = componentActivity;
                        }

                        @Override // p488t7.InterfaceC10177a
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f31232a;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            View rootView = this.f13931e.getWindow().getDecorView().getRootView();
                            if (rootView != null) {
                                ((Snack) new Snack(rootView).m14362r(C7996l.f30175mk)).m14369y();
                            }
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public a(ComponentActivity componentActivity, String str, Uri uri) {
                        super(1);
                        this.f13928e = componentActivity;
                        this.f13929i = str;
                        this.f13930j = uri;
                    }

                    /* JADX INFO: renamed from: c */
                    public static final void m15375c(ComponentActivity activity, String str, Uri uri, SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(activity, "$activity");
                        Intrinsics3.m34267g(uri, "$uri");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        dialog.dismiss();
                        ExportShareExtensions.m28738a(activity, str, uri, "", new C11048a(activity));
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m15376b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f30004ik);
                        final ComponentActivity componentActivity = this.f13928e;
                        final String str = this.f13929i;
                        final Uri uri = this.f13930j;
                        positive.m2910d(new DialogInterface.b() { // from class: b2.E
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                RelatedToImportExportSettingsExtensions8.f.e.b.a.m15375c(componentActivity, str, uri, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m15376b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(ComponentActivity componentActivity, String str, Uri uri) {
                    super(1);
                    this.f13925e = componentActivity;
                    this.f13926i = str;
                    this.f13927j = uri;
                }

                /* JADX INFO: renamed from: a */
                public final void m15373a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(new a(this.f13925e, this.f13926i, this.f13927j));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m15373a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(String str, ComponentActivity componentActivity, Uri uri) {
                super(1);
                this.f13921e = str;
                this.f13922i = componentActivity;
                this.f13923j = uri;
            }

            /* JADX INFO: renamed from: a */
            public final void m15371a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.m3172k(C7991g.f28427t);
                defaultAct.getTitle().m29804h(C7996l.f29961hk);
                defaultAct.m3169h().m1317i(new a(this.f13921e));
                defaultAct.m3165d(new b(this.f13922i, this.f13921e, this.f13923j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m15371a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: b2.x$f$f, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11049f extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Function1<Integer, Unit> f13932e;

            /* JADX INFO: renamed from: b2.x$f$f$a */
            /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f13933e = new a();

                /* JADX INFO: renamed from: b2.x$f$f$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "a", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11050a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final C11050a f13934e = new C11050a();

                    public C11050a() {
                        super(1);
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m15379a(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f28606Bl);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m15379a(actButtons3);
                        return Unit.f31232a;
                    }
                }

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m15378a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(C11050a.f13934e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m15378a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C11049f(Function1<? super Integer, Unit> function1) {
                super(1);
                this.f13932e = function1;
            }

            /* JADX INFO: renamed from: a */
            public final void m15377a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                RelatedToImportExportSettingsExtensions8.m15333f(defaultAct, C7996l.f30132lk, C7996l.f30089kk, RelatedToImportExportSettingsExtensions5.Export, this.f13932e);
                defaultAct.m3165d(a.f13933e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m15377a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: b2.x$f$g */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class g extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Function1<Integer, Unit> f13935e;

            /* JADX INFO: renamed from: b2.x$f$g$a */
            /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f13936e = new a();

                /* JADX INFO: renamed from: b2.x$f$g$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "a", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11051a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final C11051a f13937e = new C11051a();

                    public C11051a() {
                        super(1);
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m15382a(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f28606Bl);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m15382a(actButtons3);
                        return Unit.f31232a;
                    }
                }

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m15381a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(C11051a.f13937e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m15381a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public g(Function1<? super Integer, Unit> function1) {
                super(1);
                this.f13935e = function1;
            }

            /* JADX INFO: renamed from: a */
            public final void m15380a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                RelatedToImportExportSettingsExtensions8.m15333f(defaultAct, C7996l.f29875fk, C7996l.f29832ek, RelatedToImportExportSettingsExtensions5.Export, this.f13935e);
                defaultAct.m3165d(a.f13936e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m15380a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(ExportViewModel exportViewModel, Uri uri, String str, ComponentActivity componentActivity, Function1<? super Integer, Unit> function1) {
            super(1);
            this.f13879e = exportViewModel;
            this.f13880i = uri;
            this.f13881j = str;
            this.f13882k = componentActivity;
            this.f13883l = function1;
        }

        /* JADX INFO: renamed from: d */
        public static final void m15351d(C0280c dialogHolder, Ref4 currentActId, ExportViewModel exportViewModel, Ref4 currentState, C0280c buttonViewsWeakHolder, Ref4 recyclerAssistant, int i10, int i11, int i12, int i13, int i14, SceneDialog dialog) {
            Intrinsics3.m34267g(dialogHolder, "$dialogHolder");
            Intrinsics3.m34267g(currentActId, "$currentActId");
            Intrinsics3.m34267g(exportViewModel, "$exportViewModel");
            Intrinsics3.m34267g(currentState, "$currentState");
            Intrinsics3.m34267g(buttonViewsWeakHolder, "$buttonViewsWeakHolder");
            Intrinsics3.m34267g(recyclerAssistant, "$recyclerAssistant");
            Intrinsics3.m34267g(dialog, "dialog");
            if (!Intrinsics3.m34262b(dialog, dialogHolder.m1369a())) {
                currentActId.f36707e = null;
            }
            dialogHolder.m1370b(dialog);
            LifecycleOwner lifecycleOwner = dialog instanceof LifecycleOwner ? (LifecycleOwner) dialog : null;
            if (lifecycleOwner == null) {
                return;
            }
            exportViewModel.m7886i(LifecycleOwnerExtensions2.m24001a(lifecycleOwner), new a(currentState, buttonViewsWeakHolder, recyclerAssistant, i10, i11, i12, i13, i14, currentActId, dialogHolder));
            exportViewModel.m8456z(ExportUiState2.c.f7676a);
        }

        /* JADX INFO: renamed from: e */
        public static final void m15352e(ExportViewModel exportViewModel, C0280c dialogHolder, Ref4 currentActId, SceneDialog it) {
            Intrinsics3.m34267g(exportViewModel, "$exportViewModel");
            Intrinsics3.m34267g(dialogHolder, "$dialogHolder");
            Intrinsics3.m34267g(currentActId, "$currentActId");
            Intrinsics3.m34267g(it, "it");
            exportViewModel.m8456z(ExportUiState2.b.f7675a);
            dialogHolder.m1370b(null);
            currentActId.f36707e = null;
        }

        /* JADX INFO: renamed from: c */
        public final void m15353c(SceneDialogPackager2 sceneDialog) {
            Intrinsics3.m34267g(sceneDialog, "$this$sceneDialog");
            final int iM1333e = sceneDialog.m1333e();
            final int iM1333e2 = sceneDialog.m1333e();
            final int iM1333e3 = sceneDialog.m1333e();
            final int iM1333e4 = sceneDialog.m1333e();
            final int iM1333e5 = sceneDialog.m1333e();
            final Ref4 ref4 = new Ref4();
            final Ref4 ref5 = new Ref4();
            final Ref4 ref6 = new Ref4();
            final C0280c c0280c = new C0280c(null, 1, null);
            final C0280c c0280c2 = new C0280c(null, 1, null);
            sceneDialog.m1339k(NavigationBackPolicy.Close);
            final ExportViewModel exportViewModel = this.f13879e;
            sceneDialog.m1337i(new DialogInterface.f() { // from class: b2.z
                @Override // p539y4.DialogInterface.f
                /* JADX INFO: renamed from: a */
                public final void mo700a(DialogInterface dialogInterface) {
                    RelatedToImportExportSettingsExtensions8.f.m15351d(c0280c2, ref5, exportViewModel, ref4, c0280c, ref6, iM1333e2, iM1333e3, iM1333e4, iM1333e5, iM1333e, (SceneDialog) dialogInterface);
                }
            });
            sceneDialog.m1338j(new b(this.f13879e));
            final ExportViewModel exportViewModel2 = this.f13879e;
            sceneDialog.m1335g(new DialogInterface.c() { // from class: b2.A
                @Override // p539y4.DialogInterface.c
                /* JADX INFO: renamed from: a */
                public final void mo698a(DialogInterface dialogInterface) {
                    RelatedToImportExportSettingsExtensions8.f.m15352e(exportViewModel2, c0280c2, ref5, (SceneDialog) dialogInterface);
                }
            });
            sceneDialog.m1329a(iM1333e, "Initialising", new c(this.f13879e, this.f13880i));
            sceneDialog.m1329a(iM1333e2, "Choose categories", new d(c0280c, ref6, ref4, this.f13879e));
            sceneDialog.m1329a(iM1333e3, "Settings exported successfully", new e(this.f13881j, this.f13882k, this.f13880i));
            sceneDialog.m1329a(iM1333e5, "Unable to export", new C11049f(this.f13883l));
            sceneDialog.m1329a(iM1333e4, "Couldn't compress", new g(this.f13883l));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SceneDialogPackager2 sceneDialogPackager2) {
            m15353c(sceneDialogPackager2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: b2.x$g */
    /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/h;", "Le7/E;", DateTokenConverter.CONVERTER_KEY, "(LC4/h;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<SceneDialogPackager2, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ImportViewModel f13938e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PendingImport f13939i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ComponentActivity f13940j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Uri f13941k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Function1<Integer, Unit> f13942l;

        /* JADX INFO: renamed from: b2.x$g$a */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LO2/j;", "state", "Le7/E;", "a", "(LO2/j;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ImportState, Unit> {

            /* JADX INFO: renamed from: A */
            public final /* synthetic */ int f13943A;

            /* JADX INFO: renamed from: B */
            public final /* synthetic */ int f13944B;

            /* JADX INFO: renamed from: C */
            public final /* synthetic */ int f13945C;

            /* JADX INFO: renamed from: D */
            public final /* synthetic */ int f13946D;

            /* JADX INFO: renamed from: E */
            public final /* synthetic */ int f13947E;

            /* JADX INFO: renamed from: F */
            public final /* synthetic */ Ref4<Integer> f13948F;

            /* JADX INFO: renamed from: G */
            public final /* synthetic */ C0280c<SceneDialog> f13949G;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<ImportUiState4.Categories> f13950e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C0280c<ImpexButtonViews> f13951i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref4<RecyclerAssistant> f13952j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ int f13953k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Ref4<ImportUiState4.AnnoyancesConsent> f13954l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ int f13955m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ int f13956n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ Ref4<ImportUiState4.SamsungPayPermissions> f13957o;

            /* JADX INFO: renamed from: p */
            public final /* synthetic */ int f13958p;

            /* JADX INFO: renamed from: q */
            public final /* synthetic */ int f13959q;

            /* JADX INFO: renamed from: r */
            public final /* synthetic */ int f13960r;

            /* JADX INFO: renamed from: s */
            public final /* synthetic */ int f13961s;

            /* JADX INFO: renamed from: t */
            public final /* synthetic */ int f13962t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ int f13963u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ int f13964v;

            /* JADX INFO: renamed from: w */
            public final /* synthetic */ int f13965w;

            /* JADX INFO: renamed from: x */
            public final /* synthetic */ int f13966x;

            /* JADX INFO: renamed from: y */
            public final /* synthetic */ Ref4<ImportUiState4.PartialSuccess> f13967y;

            /* JADX INFO: renamed from: z */
            public final /* synthetic */ int f13968z;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Ref4<ImportUiState4.Categories> ref4, C0280c<ImpexButtonViews> c0280c, Ref4<RecyclerAssistant> ref5, int i10, Ref4<ImportUiState4.AnnoyancesConsent> ref6, int i11, int i12, Ref4<ImportUiState4.SamsungPayPermissions> ref7, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, Ref4<ImportUiState4.PartialSuccess> ref8, int i22, int i23, int i24, int i25, int i26, int i27, Ref4<Integer> ref9, C0280c<SceneDialog> c0280c2) {
                super(1);
                this.f13950e = ref4;
                this.f13951i = c0280c;
                this.f13952j = ref5;
                this.f13953k = i10;
                this.f13954l = ref6;
                this.f13955m = i11;
                this.f13956n = i12;
                this.f13957o = ref7;
                this.f13958p = i13;
                this.f13959q = i14;
                this.f13960r = i15;
                this.f13961s = i16;
                this.f13962t = i17;
                this.f13963u = i18;
                this.f13964v = i19;
                this.f13965w = i20;
                this.f13966x = i21;
                this.f13967y = ref8;
                this.f13968z = i22;
                this.f13943A = i23;
                this.f13944B = i24;
                this.f13945C = i25;
                this.f13946D = i26;
                this.f13947E = i27;
                this.f13948F = ref9;
                this.f13949G = c0280c2;
            }

            /* JADX WARN: Type inference failed for: r5v1, types: [O2.k, T, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r5v41, types: [T, java.lang.Integer, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r5v51 */
            /* JADX WARN: Type inference failed for: r5v52 */
            /* JADX WARN: Type inference failed for: r5v53 */
            /* JADX WARN: Type inference failed for: r5v54 */
            /* JADX WARN: Type inference failed for: r5v55 */
            /* JADX WARN: Type inference failed for: r5v56 */
            /* JADX WARN: Type inference failed for: r5v57 */
            /* JADX WARN: Type inference failed for: r5v58 */
            /* JADX WARN: Type inference failed for: r5v59 */
            /* JADX WARN: Type inference failed for: r5v60 */
            /* JADX WARN: Type inference failed for: r5v61 */
            /* JADX WARN: Type inference failed for: r5v62 */
            /* JADX WARN: Type inference failed for: r5v63 */
            /* JADX WARN: Type inference failed for: r5v64 */
            /* JADX WARN: Type inference failed for: r5v65 */
            /* JADX WARN: Type inference failed for: r5v66 */
            /* JADX WARN: Type inference failed for: r5v67 */
            /* JADX WARN: Type inference failed for: r5v8 */
            /* JADX INFO: renamed from: a */
            public final void m15390a(ImportState state) {
                ?? ValueOf;
                Intrinsics3.m34267g(state, "state");
                ?? ui = state.getUi();
                if (ui instanceof ImportUiState4.Categories) {
                    this.f13950e.f36707e = ui;
                    ImpexButtonViews impexButtonViewsM1369a = this.f13951i.m1369a();
                    if (impexButtonViewsM1369a != null) {
                        ImportUiState4.Categories categories = (ImportUiState4.Categories) ui;
                        boolean busy = categories.getBusy();
                        List<CategoryItem> listM9172d = categories.m9172d();
                        boolean z9 = false;
                        if (!(listM9172d instanceof Collection) || !listM9172d.isEmpty()) {
                            Iterator<T> it = listM9172d.iterator();
                            while (it.hasNext()) {
                                if (((CategoryItem) it.next()).getChecked()) {
                                    z9 = true;
                                    break;
                                }
                            }
                        }
                        impexButtonViewsM1369a.m15317a(busy, z9);
                    }
                    RecyclerAssistant recyclerAssistant = this.f13952j.f36707e;
                    if (recyclerAssistant != null) {
                        recyclerAssistant.m8658a();
                    }
                    ValueOf = Integer.valueOf(this.f13953k);
                } else if (ui instanceof ImportUiState4.AnnoyancesConsent) {
                    this.f13954l.f36707e = ui;
                    ValueOf = Integer.valueOf(this.f13955m);
                } else if (ui instanceof ImportUiState4.c) {
                    ValueOf = Integer.valueOf(this.f13956n);
                } else if (ui instanceof ImportUiState4.SamsungPayPermissions) {
                    this.f13957o.f36707e = ui;
                    ValueOf = Integer.valueOf(this.f13958p);
                } else if (ui instanceof ImportUiState4.n) {
                    ValueOf = Integer.valueOf(this.f13959q);
                } else if (ui instanceof ImportUiState4.a) {
                    ValueOf = Integer.valueOf(this.f13960r);
                } else if (ui instanceof ImportUiState4.m) {
                    ValueOf = Integer.valueOf(this.f13961s);
                } else if (ui instanceof ImportUiState4.o) {
                    ValueOf = Integer.valueOf(this.f13963u);
                } else if (ui instanceof ImportUiState4.g) {
                    ValueOf = Integer.valueOf(this.f13964v);
                } else if (ui instanceof ImportUiState4.h) {
                    ValueOf = Integer.valueOf(this.f13965w);
                } else if (ui instanceof ImportUiState4.k) {
                    ValueOf = Integer.valueOf(this.f13966x);
                } else if (ui instanceof ImportUiState4.PartialSuccess) {
                    this.f13967y.f36707e = ui;
                    ValueOf = Integer.valueOf(this.f13968z);
                } else if (ui instanceof ImportUiState4.f.a) {
                    ValueOf = Integer.valueOf(this.f13943A);
                } else if (ui instanceof ImportUiState4.f.d) {
                    ValueOf = Integer.valueOf(this.f13944B);
                } else if (ui instanceof ImportUiState4.f.c) {
                    ValueOf = Integer.valueOf(this.f13945C);
                } else if (ui instanceof ImportUiState4.f.b) {
                    ValueOf = Integer.valueOf(this.f13946D);
                } else if (Intrinsics3.m34262b(ui, ImportUiState4.l.f7733a)) {
                    ValueOf = Integer.valueOf(this.f13947E);
                } else {
                    if (!Intrinsics3.m34262b(ui, ImportUiState4.d.f7720a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.f13948F.f36707e = null;
                    SceneDialog sceneDialogM1369a = this.f13949G.m1369a();
                    if (sceneDialogM1369a != null) {
                        sceneDialogM1369a.dismiss();
                    }
                    ValueOf = 0;
                }
                if (Intrinsics3.m34262b(this.f13948F.f36707e, ValueOf) || ValueOf == 0) {
                    return;
                }
                this.f13948F.f36707e = ValueOf;
                SceneDialog sceneDialogM1369a2 = this.f13949G.m1369a();
                if (sceneDialogM1369a2 != null) {
                    sceneDialogM1369a2.mo23881e(ValueOf.intValue());
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ImportState importState) {
                m15390a(importState);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: b2.x$g$b */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Function1<Integer, Unit> f13969e;

            /* JADX INFO: renamed from: b2.x$g$b$a */
            /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f13970e = new a();

                /* JADX INFO: renamed from: b2.x$g$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "a", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11052a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final C11052a f13971e = new C11052a();

                    public C11052a() {
                        super(1);
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m15393a(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f28606Bl);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m15393a(actButtons3);
                        return Unit.f31232a;
                    }
                }

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m15392a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(C11052a.f13971e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m15392a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(Function1<? super Integer, Unit> function1) {
                super(1);
                this.f13969e = function1;
            }

            /* JADX INFO: renamed from: a */
            public final void m15391a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                RelatedToImportExportSettingsExtensions8.m15333f(defaultAct, C7996l.f30521um, C7996l.f30478tm, RelatedToImportExportSettingsExtensions5.Import, this.f13969e);
                defaultAct.m3165d(a.f13970e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m15391a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: b2.x$g$c */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Function1<Integer, Unit> f13972e;

            /* JADX INFO: renamed from: b2.x$g$c$a */
            /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f13973e = new a();

                /* JADX INFO: renamed from: b2.x$g$c$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "a", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11053a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final C11053a f13974e = new C11053a();

                    public C11053a() {
                        super(1);
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m15396a(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f28606Bl);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m15396a(actButtons3);
                        return Unit.f31232a;
                    }
                }

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m15395a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(C11053a.f13974e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m15395a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(Function1<? super Integer, Unit> function1) {
                super(1);
                this.f13972e = function1;
            }

            /* JADX INFO: renamed from: a */
            public final void m15394a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                RelatedToImportExportSettingsExtensions8.m15333f(defaultAct, C7996l.f30435sm, C7996l.f30392rm, RelatedToImportExportSettingsExtensions5.Import, this.f13972e);
                defaultAct.m3165d(a.f13973e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m15394a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: b2.x$g$d */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<ImportUiState4.AnnoyancesConsent> f13975e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ImportViewModel f13976i;

            /* JADX INFO: renamed from: b2.x$g$d$a */
            /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/e;", "Le7/E;", "b", "(LE4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActViewConfiguration2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<ImportUiState4.AnnoyancesConsent> f13977e;

                /* JADX INFO: renamed from: b2.x$g$d$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11054a extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ ImportUiState4.AnnoyancesConsent f13978e;

                    /* JADX INFO: renamed from: b2.x$g$d$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11055a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ ImportUiState4.AnnoyancesConsent f13979e;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11055a(ImportUiState4.AnnoyancesConsent annoyancesConsent) {
                            super(1);
                            this.f13979e = annoyancesConsent;
                        }

                        @Override // p568kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                            invoke2(list);
                            return Unit.f31232a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(List<AbstractC1350S<?>> entities) {
                            Intrinsics3.m34267g(entities, "$this$entities");
                            entities.add(new RelatedToImportExportSettingsExtensions2(this.f13979e.m9167a().size()));
                            List<FilterWithMeta> listM9167a = this.f13979e.m9167a();
                            ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM9167a, 10));
                            for (FilterWithMeta filterWithMeta : listM9167a) {
                                arrayList.add(new RelatedToImportExportSettingsExtensions3(filterWithMeta.getFilter().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), filterWithMeta.getFilter().getDescription(), filterWithMeta.getFilter().getHomepage()));
                            }
                            entities.addAll(arrayList);
                            entities.add(new RelatedToImportExportSettingsExtensions(this.f13979e.getPolicy()));
                        }
                    }

                    /* JADX INFO: renamed from: b2.x$g$d$a$a$b */
                    /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

                        /* JADX INFO: renamed from: e */
                        public static final b f13980e = new b();

                        public b() {
                            super(1);
                        }

                        /* JADX INFO: renamed from: a */
                        public final void m15402a(DividerHandlers divider) {
                            Intrinsics3.m34267g(divider, "$this$divider");
                            divider.m8577d().m8766g(CollectionsJVM.m28616e(Reflection.m34216b(RelatedToImportExportSettingsExtensions2.class)));
                            divider.m8576c().m8766g(CollectionsJVM.m28616e(Reflection.m34216b(RelatedToImportExportSettingsExtensions.class)));
                        }

                        @Override // p568kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                            m15402a(dividerHandlers);
                            return Unit.f31232a;
                        }
                    }

                    /* JADX INFO: renamed from: b2.x$g$d$a$a$c */
                    /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/W;", "Le7/E;", "a", "(LN4/W;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class c extends Lambda implements Function1<Shadows, Unit> {

                        /* JADX INFO: renamed from: e */
                        public static final c f13981e = new c();

                        public c() {
                            super(1);
                        }

                        /* JADX INFO: renamed from: a */
                        public final void m15403a(Shadows shadows) {
                            Intrinsics3.m34267g(shadows, "$this$shadows");
                            shadows.m8681c(true);
                        }

                        @Override // p568kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Shadows shadows) {
                            m15403a(shadows);
                            return Unit.f31232a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11054a(ImportUiState4.AnnoyancesConsent annoyancesConsent) {
                        super(1);
                        this.f13978e = annoyancesConsent;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m15401a(LinearRecyclerPackager linearRecycler) {
                        Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
                        linearRecycler.m8719r(new C11055a(this.f13978e));
                        linearRecycler.m8718q(b.f13980e);
                        linearRecycler.m8708N(c.f13981e);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
                        m15401a(linearRecyclerPackager);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(Ref4<ImportUiState4.AnnoyancesConsent> ref4) {
                    super(1);
                    this.f13977e = ref4;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: renamed from: c */
                public static final void m15399c(Ref4 annoyancesState, View view, SceneDialog sceneDialog) {
                    ImportUiState4.AnnoyancesConsent annoyancesConsent;
                    Intrinsics3.m34267g(annoyancesState, "$annoyancesState");
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 1>");
                    RecyclerView recyclerView = view instanceof RecyclerView ? (RecyclerView) view : null;
                    if (recyclerView == null || (annoyancesConsent = (ImportUiState4.AnnoyancesConsent) annoyancesState.f36707e) == null) {
                        return;
                    }
                    LinearRecyclerPackager2.m8586d(recyclerView, null, new C11054a(annoyancesConsent), 2, null);
                }

                /* JADX INFO: renamed from: b */
                public final void m15400b(ActViewConfiguration2 customView) {
                    Intrinsics3.m34267g(customView, "$this$customView");
                    customView.m2896c(true);
                    final Ref4<ImportUiState4.AnnoyancesConsent> ref4 = this.f13977e;
                    customView.m2894a(new ActViewConfiguration3() { // from class: b2.I
                        @Override // p045E4.ActViewConfiguration3
                        /* JADX INFO: renamed from: a */
                        public final void mo2897a(View view, SceneDialog sceneDialog) {
                            RelatedToImportExportSettingsExtensions8.g.d.a.m15399c(ref4, view, sceneDialog);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActViewConfiguration2 actViewConfiguration2) {
                    m15400b(actViewConfiguration2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: b2.x$g$d$b */
            /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ImportViewModel f13982e;

                /* JADX INFO: renamed from: b2.x$g$d$b$a */
                /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ ImportViewModel f13983e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public a(ImportViewModel importViewModel) {
                        super(1);
                        this.f13983e = importViewModel;
                    }

                    /* JADX INFO: renamed from: c */
                    public static final void m15406c(ImportViewModel importViewModel, SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(importViewModel, "$importViewModel");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        importViewModel.m8511k0(new ImportUiState2.ApplyAnnoyances(true));
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m15407b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f28580B1);
                        final ImportViewModel importViewModel = this.f13983e;
                        positive.m2910d(new DialogInterface.b() { // from class: b2.J
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                RelatedToImportExportSettingsExtensions8.g.d.b.a.m15406c(importViewModel, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m15407b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: b2.x$g$d$b$b, reason: collision with other inner class name */
                /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11056b extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ ImportViewModel f13984e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11056b(ImportViewModel importViewModel) {
                        super(1);
                        this.f13984e = importViewModel;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: c */
                    public static final void m15409c(ImportViewModel importViewModel, SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(importViewModel, "$importViewModel");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        importViewModel.m8511k0(new ImportUiState2.ApplyAnnoyances(false));
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m15410b(ActButtons3 neutral) {
                        Intrinsics3.m34267g(neutral, "$this$neutral");
                        neutral.getText().m29804h(C7996l.f28947Jl);
                        final ImportViewModel importViewModel = this.f13984e;
                        neutral.m2910d(new DialogInterface.b() { // from class: b2.K
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                RelatedToImportExportSettingsExtensions8.g.d.b.C11056b.m15409c(importViewModel, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m15410b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(ImportViewModel importViewModel) {
                    super(1);
                    this.f13982e = importViewModel;
                }

                /* JADX INFO: renamed from: a */
                public final void m15404a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(new a(this.f13982e));
                    buttons.m2883o(new C11056b(this.f13982e));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m15404a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(Ref4<ImportUiState4.AnnoyancesConsent> ref4, ImportViewModel importViewModel) {
                super(1);
                this.f13975e = ref4;
                this.f13976i = importViewModel;
            }

            /* JADX INFO: renamed from: a */
            public final void m15397a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.getTitle().m29804h(C7996l.f28752F1);
                defaultAct.m3166e(C7991g.f28399p, new a(this.f13975e));
                defaultAct.m3165d(new b(this.f13976i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m15397a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: b2.x$g$e */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class e extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ImportViewModel f13985e;

            /* JADX INFO: renamed from: b2.x$g$e$a */
            /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ImportViewModel f13986e;

                /* JADX INFO: renamed from: b2.x$g$e$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11057a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ ImportViewModel f13987e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11057a(ImportViewModel importViewModel) {
                        super(1);
                        this.f13987e = importViewModel;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: c */
                    public static final void m15414c(ImportViewModel importViewModel, SceneDialog dialog, DialogProgressAnimation progress) {
                        Intrinsics3.m34267g(importViewModel, "$importViewModel");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(progress, "progress");
                        progress.start();
                        importViewModel.m8511k0(ImportUiState2.o.f7702a);
                        HttpsCaActivationActivity.Companion.m17218c(HttpsCaActivationActivity.INSTANCE, (Activity) dialog, false, null, 6, null);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m15415b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f28989Kl);
                        final ImportViewModel importViewModel = this.f13987e;
                        positive.m2910d(new DialogInterface.b() { // from class: b2.L
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                RelatedToImportExportSettingsExtensions8.g.e.a.C11057a.m15414c(importViewModel, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m15415b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: b2.x$g$e$a$b */
                /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class b extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ ImportViewModel f13988e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(ImportViewModel importViewModel) {
                        super(1);
                        this.f13988e = importViewModel;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: c */
                    public static final void m15417c(ImportViewModel importViewModel, SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(importViewModel, "$importViewModel");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        importViewModel.m8511k0(ImportUiState2.q.f7704a);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m15418b(ActButtons3 neutral) {
                        Intrinsics3.m34267g(neutral, "$this$neutral");
                        neutral.getText().m29804h(C7996l.f28947Jl);
                        final ImportViewModel importViewModel = this.f13988e;
                        neutral.m2910d(new DialogInterface.b() { // from class: b2.M
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                RelatedToImportExportSettingsExtensions8.g.e.a.b.m15417c(importViewModel, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m15418b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(ImportViewModel importViewModel) {
                    super(1);
                    this.f13986e = importViewModel;
                }

                /* JADX INFO: renamed from: a */
                public final void m15412a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(new C11057a(this.f13986e));
                    buttons.m2883o(new b(this.f13986e));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m15412a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(ImportViewModel importViewModel) {
                super(1);
                this.f13985e = importViewModel;
            }

            /* JADX INFO: renamed from: a */
            public final void m15411a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.m3172k(C7991g.f28141B);
                defaultAct.getTitle().m29804h(C7996l.f29073Ml);
                defaultAct.m3169h().m1315g(C7996l.f29031Ll);
                defaultAct.m3165d(new a(this.f13985e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m15411a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: b2.x$g$f */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class f extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ImportViewModel f13989e;

            /* JADX INFO: renamed from: b2.x$g$f$a */
            /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ImportViewModel f13990e;

                /* JADX INFO: renamed from: b2.x$g$f$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11058a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ ImportViewModel f13991e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11058a(ImportViewModel importViewModel) {
                        super(1);
                        this.f13991e = importViewModel;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: c */
                    public static final void m15422c(ImportViewModel importViewModel, SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(importViewModel, "$importViewModel");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        importViewModel.m8511k0(ImportUiState2.h.f7695a);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m15423b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f28692Dl);
                        final ImportViewModel importViewModel = this.f13991e;
                        positive.m2910d(new DialogInterface.b() { // from class: b2.N
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                RelatedToImportExportSettingsExtensions8.g.f.a.C11058a.m15422c(importViewModel, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m15423b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(ImportViewModel importViewModel) {
                    super(1);
                    this.f13990e = importViewModel;
                }

                /* JADX INFO: renamed from: a */
                public final void m15420a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(new C11058a(this.f13990e));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m15420a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(ImportViewModel importViewModel) {
                super(1);
                this.f13989e = importViewModel;
            }

            /* JADX INFO: renamed from: a */
            public final void m15419a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.m3172k(C7991g.f28168F);
                defaultAct.getTitle().m29804h(C7996l.f29241Ql);
                defaultAct.m3169h().m1315g(C7996l.f29199Pl);
                defaultAct.m3165d(new a(this.f13989e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m15419a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: b2.x$g$g, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11059g extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ImportViewModel f13992e;

            /* JADX INFO: renamed from: b2.x$g$g$a */
            /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ImportViewModel f13993e;

                /* JADX INFO: renamed from: b2.x$g$g$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11060a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ ImportViewModel f13994e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11060a(ImportViewModel importViewModel) {
                        super(1);
                        this.f13994e = importViewModel;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: c */
                    public static final void m15427c(ImportViewModel importViewModel, SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(importViewModel, "$importViewModel");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        importViewModel.m8511k0(ImportUiState2.q.f7704a);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m15428b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f28649Cl);
                        final ImportViewModel importViewModel = this.f13994e;
                        positive.m2910d(new DialogInterface.b() { // from class: b2.O
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                RelatedToImportExportSettingsExtensions8.g.C11059g.a.C11060a.m15427c(importViewModel, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m15428b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: b2.x$g$g$a$b */
                /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class b extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ ImportViewModel f13995e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(ImportViewModel importViewModel) {
                        super(1);
                        this.f13995e = importViewModel;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: c */
                    public static final void m15430c(ImportViewModel importViewModel, SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(importViewModel, "$importViewModel");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        importViewModel.m8511k0(ImportUiState2.o.f7702a);
                        HttpsCaActivationActivity.Companion.m17218c(HttpsCaActivationActivity.INSTANCE, (Activity) dialog, false, null, 6, null);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m15431b(ActButtons3 neutral) {
                        Intrinsics3.m34267g(neutral, "$this$neutral");
                        neutral.getText().m29804h(C7996l.f28735El);
                        final ImportViewModel importViewModel = this.f13995e;
                        neutral.m2910d(new DialogInterface.b() { // from class: b2.P
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                RelatedToImportExportSettingsExtensions8.g.C11059g.a.b.m15430c(importViewModel, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m15431b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(ImportViewModel importViewModel) {
                    super(1);
                    this.f13993e = importViewModel;
                }

                /* JADX INFO: renamed from: a */
                public final void m15425a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(new C11060a(this.f13993e));
                    buttons.m2883o(new b(this.f13993e));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m15425a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C11059g(ImportViewModel importViewModel) {
                super(1);
                this.f13992e = importViewModel;
            }

            /* JADX INFO: renamed from: a */
            public final void m15424a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.m3172k(C7991g.f28148C);
                defaultAct.getTitle().m29804h(C7996l.f29325Sl);
                defaultAct.m3169h().m1315g(C7996l.f29283Rl);
                defaultAct.m3165d(new a(this.f13992e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m15424a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: b2.x$g$h */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class h extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ImportViewModel f13996e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref4<ImportUiState4.SamsungPayPermissions> f13997i;

            /* JADX INFO: renamed from: b2.x$g$h$a */
            /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Context, CharSequence> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ImportViewModel f13998e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(ImportViewModel importViewModel) {
                    super(1);
                    this.f13998e = importViewModel;
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final CharSequence invoke(Context context) {
                    Intrinsics3.m34267g(context, "$this$null");
                    int i10 = C7996l.f30048jm;
                    Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[]{this.f13998e.m8484K()}, 1)), 63);
                    return spannedFromHtml == null ? "" : spannedFromHtml;
                }
            }

            /* JADX INFO: renamed from: b2.x$g$h$b */
            /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/e;", "Le7/E;", "b", "(LE4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<ActViewConfiguration2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<ImportUiState4.SamsungPayPermissions> f13999e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(Ref4<ImportUiState4.SamsungPayPermissions> ref4) {
                    super(1);
                    this.f13999e = ref4;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: renamed from: c */
                public static final void m15435c(Ref4 samsungPayPermissionsState, View view, SceneDialog sceneDialog) {
                    Intrinsics3.m34267g(samsungPayPermissionsState, "$samsungPayPermissionsState");
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 1>");
                    ImportUiState4.SamsungPayPermissions samsungPayPermissions = (ImportUiState4.SamsungPayPermissions) samsungPayPermissionsState.f36707e;
                    if (samsungPayPermissions == null) {
                        return;
                    }
                    ConstructITI constructITI = (ConstructITI) view.findViewById(C7990f.f27894e1);
                    constructITI.setStartIconCustomEnabled(Boolean.valueOf(samsungPayPermissions.getHasUsageStatsPermission()));
                    Intrinsics3.m34264d(constructITI);
                    StartImage.a.m37260a(constructITI, samsungPayPermissions.getHasUsageStatsPermission() ? C7989e.f27363K0 : C7989e.f27373M0, false, 2, null);
                    ConstructITI constructITI2 = (ConstructITI) view.findViewById(C7990f.f27726P0);
                    constructITI2.setStartIconCustomEnabled(Boolean.valueOf(samsungPayPermissions.getHasAlarmsPermission()));
                    Intrinsics3.m34264d(constructITI2);
                    StartImage.a.m37260a(constructITI2, samsungPayPermissions.getHasAlarmsPermission() ? C7989e.f27363K0 : C7989e.f27373M0, false, 2, null);
                }

                /* JADX INFO: renamed from: b */
                public final void m15436b(ActViewConfiguration2 customView) {
                    Intrinsics3.m34267g(customView, "$this$customView");
                    final Ref4<ImportUiState4.SamsungPayPermissions> ref4 = this.f13999e;
                    customView.m2894a(new ActViewConfiguration3() { // from class: b2.Q
                        @Override // p045E4.ActViewConfiguration3
                        /* JADX INFO: renamed from: a */
                        public final void mo2897a(View view, SceneDialog sceneDialog) {
                            RelatedToImportExportSettingsExtensions8.g.h.b.m15435c(ref4, view, sceneDialog);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActViewConfiguration2 actViewConfiguration2) {
                    m15436b(actViewConfiguration2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: b2.x$g$h$c */
            /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class c extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ImportViewModel f14000e;

                /* JADX INFO: renamed from: b2.x$g$h$c$a */
                /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ ImportViewModel f14001e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public a(ImportViewModel importViewModel) {
                        super(1);
                        this.f14001e = importViewModel;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: c */
                    public static final void m15439c(ImportViewModel importViewModel, SceneDialog sceneDialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(importViewModel, "$importViewModel");
                        Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 0>");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        importViewModel.m8511k0(ImportUiState2.i.f7696a);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m15440b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f30670y5);
                        final ImportViewModel importViewModel = this.f14001e;
                        positive.m2910d(new DialogInterface.b() { // from class: b2.S
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                RelatedToImportExportSettingsExtensions8.g.h.c.a.m15439c(importViewModel, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m15440b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: b2.x$g$h$c$b */
                /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class b extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ ImportViewModel f14002e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(ImportViewModel importViewModel) {
                        super(1);
                        this.f14002e = importViewModel;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: c */
                    public static final void m15442c(ImportViewModel importViewModel, SceneDialog sceneDialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(importViewModel, "$importViewModel");
                        Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 0>");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        importViewModel.m8511k0(ImportUiState2.r.f7705a);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m15443b(ActButtons3 neutral) {
                        Intrinsics3.m34267g(neutral, "$this$neutral");
                        neutral.getText().m29804h(C7996l.f28947Jl);
                        final ImportViewModel importViewModel = this.f14002e;
                        neutral.m2910d(new DialogInterface.b() { // from class: b2.T
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                RelatedToImportExportSettingsExtensions8.g.h.c.b.m15442c(importViewModel, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m15443b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(ImportViewModel importViewModel) {
                    super(1);
                    this.f14000e = importViewModel;
                }

                /* JADX INFO: renamed from: a */
                public final void m15437a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(new a(this.f14000e));
                    buttons.m2883o(new b(this.f14000e));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m15437a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(ImportViewModel importViewModel, Ref4<ImportUiState4.SamsungPayPermissions> ref4) {
                super(1);
                this.f13996e = importViewModel;
                this.f13997i = ref4;
            }

            /* JADX INFO: renamed from: a */
            public final void m15432a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.m3172k(C7991g.f28252T);
                defaultAct.getTitle().m29804h(C7996l.f30091km);
                defaultAct.m3169h().m1317i(new a(this.f13996e));
                defaultAct.m3166e(C7991g.f28412q5, new b(this.f13997i));
                defaultAct.m3165d(new c(this.f13996e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m15432a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: b2.x$g$i */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class i extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref f14003e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ImportViewModel f14004i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ComponentActivity f14005j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Ref f14006k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ C0280c<SceneDialog> f14007l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ int f14008m;

            /* JADX INFO: renamed from: b2.x$g$i$a */
            /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref f14009e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ImportViewModel f14010i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ ComponentActivity f14011j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Ref f14012k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ C0280c<SceneDialog> f14013l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ int f14014m;

                /* JADX INFO: renamed from: b2.x$g$i$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11061a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Ref f14015e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ ImportViewModel f14016i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ ComponentActivity f14017j;

                    /* JADX INFO: renamed from: k */
                    public final /* synthetic */ Ref f14018k;

                    /* JADX INFO: renamed from: l */
                    public final /* synthetic */ C0280c<SceneDialog> f14019l;

                    /* JADX INFO: renamed from: m */
                    public final /* synthetic */ int f14020m;

                    /* JADX INFO: renamed from: b2.x$g$i$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11062a extends Lambda implements InterfaceC10177a<Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ Ref f14021e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ Ref f14022i;

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ C0280c<SceneDialog> f14023j;

                        /* JADX INFO: renamed from: k */
                        public final /* synthetic */ int f14024k;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11062a(Ref ref, Ref ref2, C0280c<SceneDialog> c0280c, int i10) {
                            super(0);
                            this.f14021e = ref;
                            this.f14022i = ref2;
                            this.f14023j = c0280c;
                            this.f14024k = i10;
                        }

                        @Override // p488t7.InterfaceC10177a
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f31232a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            this.f14021e.f36704e = false;
                            this.f14022i.f36704e = true;
                            SceneDialog sceneDialogM1369a = this.f14023j.m1369a();
                            if (sceneDialogM1369a != null) {
                                sceneDialogM1369a.mo23881e(this.f14024k);
                            }
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11061a(Ref ref, ImportViewModel importViewModel, ComponentActivity componentActivity, Ref ref2, C0280c<SceneDialog> c0280c, int i10) {
                        super(1);
                        this.f14015e = ref;
                        this.f14016i = importViewModel;
                        this.f14017j = componentActivity;
                        this.f14018k = ref2;
                        this.f14019l = c0280c;
                        this.f14020m = i10;
                    }

                    /* JADX INFO: renamed from: c */
                    public static final void m15447c(Ref leavingForSettings, ImportViewModel importViewModel, ComponentActivity activity, Ref usageAccessUnavailableForSamsungPay, C0280c dialogHolder, int i10, SceneDialog sceneDialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(leavingForSettings, "$leavingForSettings");
                        Intrinsics3.m34267g(importViewModel, "$importViewModel");
                        Intrinsics3.m34267g(activity, "$activity");
                        Intrinsics3.m34267g(usageAccessUnavailableForSamsungPay, "$usageAccessUnavailableForSamsungPay");
                        Intrinsics3.m34267g(dialogHolder, "$dialogHolder");
                        Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 0>");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        leavingForSettings.f36704e = true;
                        importViewModel.m8511k0(ImportUiState2.m.f7700a);
                        Navigation2.m29031t(Navigation2.f32346a, activity, new C11062a(leavingForSettings, usageAccessUnavailableForSamsungPay, dialogHolder, i10), null, 4, null);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m15448b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f29920gm);
                        final Ref ref = this.f14015e;
                        final ImportViewModel importViewModel = this.f14016i;
                        final ComponentActivity componentActivity = this.f14017j;
                        final Ref ref2 = this.f14018k;
                        final C0280c<SceneDialog> c0280c = this.f14019l;
                        final int i10 = this.f14020m;
                        positive.m2910d(new DialogInterface.b() { // from class: b2.U
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                RelatedToImportExportSettingsExtensions8.g.i.a.C11061a.m15447c(ref, importViewModel, componentActivity, ref2, c0280c, i10, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m15448b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(Ref ref, ImportViewModel importViewModel, ComponentActivity componentActivity, Ref ref2, C0280c<SceneDialog> c0280c, int i10) {
                    super(1);
                    this.f14009e = ref;
                    this.f14010i = importViewModel;
                    this.f14011j = componentActivity;
                    this.f14012k = ref2;
                    this.f14013l = c0280c;
                    this.f14014m = i10;
                }

                /* JADX INFO: renamed from: a */
                public final void m15445a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(new C11061a(this.f14009e, this.f14010i, this.f14011j, this.f14012k, this.f14013l, this.f14014m));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m15445a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public i(Ref ref, ImportViewModel importViewModel, ComponentActivity componentActivity, Ref ref2, C0280c<SceneDialog> c0280c, int i10) {
                super(1);
                this.f14003e = ref;
                this.f14004i = importViewModel;
                this.f14005j = componentActivity;
                this.f14006k = ref2;
                this.f14007l = c0280c;
                this.f14008m = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m15444a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.m3172k(C7991g.f28252T);
                defaultAct.getTitle().m29804h(C7996l.f30006im);
                defaultAct.m3169h().m1315g(C7996l.f29963hm);
                defaultAct.m3165d(new a(this.f14003e, this.f14004i, this.f14005j, this.f14006k, this.f14007l, this.f14008m));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m15444a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: b2.x$g$j */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class j extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref f14025e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ImportViewModel f14026i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ComponentActivity f14027j;

            /* JADX INFO: renamed from: b2.x$g$j$a */
            /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref f14028e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ImportViewModel f14029i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ ComponentActivity f14030j;

                /* JADX INFO: renamed from: b2.x$g$j$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11063a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Ref f14031e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ ImportViewModel f14032i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ ComponentActivity f14033j;

                    /* JADX INFO: renamed from: b2.x$g$j$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11064a extends Lambda implements InterfaceC10177a<Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ Ref f14034e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ ImportViewModel f14035i;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11064a(Ref ref, ImportViewModel importViewModel) {
                            super(0);
                            this.f14034e = ref;
                            this.f14035i = importViewModel;
                        }

                        @Override // p488t7.InterfaceC10177a
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f31232a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            this.f14034e.f36704e = false;
                            this.f14035i.m8511k0(ImportUiState2.d.f7691a);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11063a(Ref ref, ImportViewModel importViewModel, ComponentActivity componentActivity) {
                        super(1);
                        this.f14031e = ref;
                        this.f14032i = importViewModel;
                        this.f14033j = componentActivity;
                    }

                    /* JADX INFO: renamed from: c */
                    public static final void m15452c(Ref leavingForSettings, ImportViewModel importViewModel, ComponentActivity activity, SceneDialog sceneDialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(leavingForSettings, "$leavingForSettings");
                        Intrinsics3.m34267g(importViewModel, "$importViewModel");
                        Intrinsics3.m34267g(activity, "$activity");
                        Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 0>");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        leavingForSettings.f36704e = true;
                        importViewModel.m8511k0(ImportUiState2.k.f7698a);
                        Navigation2.m29029i(Navigation2.f32346a, activity, new C11064a(leavingForSettings, importViewModel), null, 4, null);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m15453b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f29791dm);
                        final Ref ref = this.f14031e;
                        final ImportViewModel importViewModel = this.f14032i;
                        final ComponentActivity componentActivity = this.f14033j;
                        positive.m2910d(new DialogInterface.b() { // from class: b2.V
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                RelatedToImportExportSettingsExtensions8.g.j.a.C11063a.m15452c(ref, importViewModel, componentActivity, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m15453b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(Ref ref, ImportViewModel importViewModel, ComponentActivity componentActivity) {
                    super(1);
                    this.f14028e = ref;
                    this.f14029i = importViewModel;
                    this.f14030j = componentActivity;
                }

                /* JADX INFO: renamed from: a */
                public final void m15450a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(new C11063a(this.f14028e, this.f14029i, this.f14030j));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m15450a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public j(Ref ref, ImportViewModel importViewModel, ComponentActivity componentActivity) {
                super(1);
                this.f14025e = ref;
                this.f14026i = importViewModel;
                this.f14027j = componentActivity;
            }

            /* JADX INFO: renamed from: a */
            public final void m15449a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.m3172k(C7991g.f28252T);
                defaultAct.getTitle().m29804h(C7996l.f29877fm);
                defaultAct.m3169h().m1315g(C7996l.f29834em);
                defaultAct.m3165d(new a(this.f14025e, this.f14026i, this.f14027j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m15449a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: b2.x$g$k */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class k extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ImportViewModel f14036e;

            /* JADX INFO: renamed from: b2.x$g$k$a */
            /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ImportViewModel f14037e;

                /* JADX INFO: renamed from: b2.x$g$k$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11065a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ ImportViewModel f14038e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11065a(ImportViewModel importViewModel) {
                        super(1);
                        this.f14038e = importViewModel;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: c */
                    public static final void m15457c(ImportViewModel importViewModel, SceneDialog sceneDialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(importViewModel, "$importViewModel");
                        Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 0>");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        importViewModel.m8511k0(ImportUiState2.d.f7691a);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m15458b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f30134lm);
                        final ImportViewModel importViewModel = this.f14038e;
                        positive.m2910d(new DialogInterface.b() { // from class: b2.W
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                RelatedToImportExportSettingsExtensions8.g.k.a.C11065a.m15457c(importViewModel, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m15458b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(ImportViewModel importViewModel) {
                    super(1);
                    this.f14037e = importViewModel;
                }

                /* JADX INFO: renamed from: a */
                public final void m15455a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(new C11065a(this.f14037e));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m15455a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public k(ImportViewModel importViewModel) {
                super(1);
                this.f14036e = importViewModel;
            }

            /* JADX INFO: renamed from: a */
            public final void m15454a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.m3172k(C7991g.f28433t5);
                defaultAct.getTitle().m29804h(C7996l.f29706bm);
                defaultAct.m3169h().m1315g(C7996l.f29748cm);
                defaultAct.m3165d(new a(this.f14036e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m15454a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: b2.x$g$l */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class l extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref f14039e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ImportViewModel f14040i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ComponentActivity f14041j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Ref f14042k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ C0280c<SceneDialog> f14043l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ int f14044m;

            /* JADX INFO: renamed from: b2.x$g$l$a */
            /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref f14045e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ImportViewModel f14046i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ ComponentActivity f14047j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Ref f14048k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ C0280c<SceneDialog> f14049l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ int f14050m;

                /* JADX INFO: renamed from: b2.x$g$l$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11066a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Ref f14051e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ ImportViewModel f14052i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ ComponentActivity f14053j;

                    /* JADX INFO: renamed from: k */
                    public final /* synthetic */ Ref f14054k;

                    /* JADX INFO: renamed from: l */
                    public final /* synthetic */ C0280c<SceneDialog> f14055l;

                    /* JADX INFO: renamed from: m */
                    public final /* synthetic */ int f14056m;

                    /* JADX INFO: renamed from: b2.x$g$l$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11067a extends Lambda implements InterfaceC10177a<Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ Ref f14057e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ Ref f14058i;

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ C0280c<SceneDialog> f14059j;

                        /* JADX INFO: renamed from: k */
                        public final /* synthetic */ int f14060k;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11067a(Ref ref, Ref ref2, C0280c<SceneDialog> c0280c, int i10) {
                            super(0);
                            this.f14057e = ref;
                            this.f14058i = ref2;
                            this.f14059j = c0280c;
                            this.f14060k = i10;
                        }

                        @Override // p488t7.InterfaceC10177a
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f31232a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            this.f14057e.f36704e = false;
                            this.f14058i.f36704e = false;
                            SceneDialog sceneDialogM1369a = this.f14059j.m1369a();
                            if (sceneDialogM1369a != null) {
                                sceneDialogM1369a.mo23881e(this.f14060k);
                            }
                        }
                    }

                    /* JADX INFO: renamed from: b2.x$g$l$a$a$b */
                    /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class b extends Lambda implements InterfaceC10177a<Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ Ref f14061e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ Ref f14062i;

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ C0280c<SceneDialog> f14063j;

                        /* JADX INFO: renamed from: k */
                        public final /* synthetic */ int f14064k;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public b(Ref ref, Ref ref2, C0280c<SceneDialog> c0280c, int i10) {
                            super(0);
                            this.f14061e = ref;
                            this.f14062i = ref2;
                            this.f14063j = c0280c;
                            this.f14064k = i10;
                        }

                        @Override // p488t7.InterfaceC10177a
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f31232a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            this.f14061e.f36704e = false;
                            this.f14062i.f36704e = false;
                            SceneDialog sceneDialogM1369a = this.f14063j.m1369a();
                            if (sceneDialogM1369a != null) {
                                sceneDialogM1369a.mo23881e(this.f14064k);
                            }
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11066a(Ref ref, ImportViewModel importViewModel, ComponentActivity componentActivity, Ref ref2, C0280c<SceneDialog> c0280c, int i10) {
                        super(1);
                        this.f14051e = ref;
                        this.f14052i = importViewModel;
                        this.f14053j = componentActivity;
                        this.f14054k = ref2;
                        this.f14055l = c0280c;
                        this.f14056m = i10;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: c */
                    public static final void m15462c(Ref leavingForSettings, ImportViewModel importViewModel, ComponentActivity activity, Ref usageAccessUnavailableForSamsungPay, C0280c dialogHolder, int i10, SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(leavingForSettings, "$leavingForSettings");
                        Intrinsics3.m34267g(importViewModel, "$importViewModel");
                        Intrinsics3.m34267g(activity, "$activity");
                        Intrinsics3.m34267g(usageAccessUnavailableForSamsungPay, "$usageAccessUnavailableForSamsungPay");
                        Intrinsics3.m34267g(dialogHolder, "$dialogHolder");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        leavingForSettings.f36704e = true;
                        importViewModel.m8511k0(ImportUiState2.l.f7699a);
                        if (AndroidVersion.f36465a.m33748e()) {
                            Navigation2.m29031t(Navigation2.f32346a, activity, new C11067a(leavingForSettings, usageAccessUnavailableForSamsungPay, dialogHolder, i10), null, 4, null);
                        } else {
                            Navigation2.m29030n(Navigation2.f32346a, activity, new b(leavingForSettings, usageAccessUnavailableForSamsungPay, dialogHolder, i10), null, 4, null);
                        }
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m15463b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f30186mv);
                        final Ref ref = this.f14051e;
                        final ImportViewModel importViewModel = this.f14052i;
                        final ComponentActivity componentActivity = this.f14053j;
                        final Ref ref2 = this.f14054k;
                        final C0280c<SceneDialog> c0280c = this.f14055l;
                        final int i10 = this.f14056m;
                        positive.m2910d(new DialogInterface.b() { // from class: b2.X
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                RelatedToImportExportSettingsExtensions8.g.l.a.C11066a.m15462c(ref, importViewModel, componentActivity, ref2, c0280c, i10, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m15463b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: b2.x$g$l$a$b */
                /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class b extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ ImportViewModel f14065e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(ImportViewModel importViewModel) {
                        super(1);
                        this.f14065e = importViewModel;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: c */
                    public static final void m15465c(ImportViewModel importViewModel, SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(importViewModel, "$importViewModel");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        importViewModel.m8511k0(ImportUiState2.s.f7706a);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m15466b(ActButtons3 neutral) {
                        Intrinsics3.m34267g(neutral, "$this$neutral");
                        neutral.getText().m29804h(C7996l.f28947Jl);
                        final ImportViewModel importViewModel = this.f14065e;
                        neutral.m2910d(new DialogInterface.b() { // from class: b2.Y
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                RelatedToImportExportSettingsExtensions8.g.l.a.b.m15465c(importViewModel, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m15466b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(Ref ref, ImportViewModel importViewModel, ComponentActivity componentActivity, Ref ref2, C0280c<SceneDialog> c0280c, int i10) {
                    super(1);
                    this.f14045e = ref;
                    this.f14046i = importViewModel;
                    this.f14047j = componentActivity;
                    this.f14048k = ref2;
                    this.f14049l = c0280c;
                    this.f14050m = i10;
                }

                /* JADX INFO: renamed from: a */
                public final void m15460a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(new C11066a(this.f14045e, this.f14046i, this.f14047j, this.f14048k, this.f14049l, this.f14050m));
                    buttons.m2883o(new b(this.f14046i));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m15460a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public l(Ref ref, ImportViewModel importViewModel, ComponentActivity componentActivity, Ref ref2, C0280c<SceneDialog> c0280c, int i10) {
                super(1);
                this.f14039e = ref;
                this.f14040i = importViewModel;
                this.f14041j = componentActivity;
                this.f14042k = ref2;
                this.f14043l = c0280c;
                this.f14044m = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m15459a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.m3172k(C7991g.f28420s);
                defaultAct.getTitle().m29804h(C7996l.f28821Gl);
                defaultAct.m3169h().m1315g(C7996l.f28778Fl);
                defaultAct.m3165d(new a(this.f14039e, this.f14040i, this.f14041j, this.f14042k, this.f14043l, this.f14044m));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m15459a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: b2.x$g$m */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class m extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref f14066e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref4<Integer> f14067i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ImportViewModel f14068j;

            /* JADX INFO: renamed from: b2.x$g$m$a */
            /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref f14069e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Ref4<Integer> f14070i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ ImportViewModel f14071j;

                /* JADX INFO: renamed from: b2.x$g$m$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11068a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Ref f14072e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ Ref4<Integer> f14073i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ ImportViewModel f14074j;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11068a(Ref ref, Ref4<Integer> ref4, ImportViewModel importViewModel) {
                        super(1);
                        this.f14072e = ref;
                        this.f14073i = ref4;
                        this.f14074j = importViewModel;
                    }

                    /* JADX INFO: renamed from: c */
                    public static final void m15470c(Ref usageAccessUnavailableForSamsungPay, Ref4 currentActId, ImportViewModel importViewModel, SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(usageAccessUnavailableForSamsungPay, "$usageAccessUnavailableForSamsungPay");
                        Intrinsics3.m34267g(currentActId, "$currentActId");
                        Intrinsics3.m34267g(importViewModel, "$importViewModel");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        if (usageAccessUnavailableForSamsungPay.f36704e) {
                            dialog.dismiss();
                        } else {
                            currentActId.f36707e = null;
                            importViewModel.m8511k0(ImportUiState2.e.f7692a);
                        }
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m15471b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f29271RE);
                        final Ref ref = this.f14072e;
                        final Ref4<Integer> ref4 = this.f14073i;
                        final ImportViewModel importViewModel = this.f14074j;
                        positive.m2910d(new DialogInterface.b() { // from class: b2.Z
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                RelatedToImportExportSettingsExtensions8.g.m.a.C11068a.m15470c(ref, ref4, importViewModel, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m15471b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(Ref ref, Ref4<Integer> ref4, ImportViewModel importViewModel) {
                    super(1);
                    this.f14069e = ref;
                    this.f14070i = ref4;
                    this.f14071j = importViewModel;
                }

                /* JADX INFO: renamed from: a */
                public final void m15468a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(new C11068a(this.f14069e, this.f14070i, this.f14071j));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m15468a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public m(Ref ref, Ref4<Integer> ref4, ImportViewModel importViewModel) {
                super(1);
                this.f14066e = ref;
                this.f14067i = ref4;
                this.f14068j = importViewModel;
            }

            /* JADX INFO: renamed from: a */
            public final void m15467a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.m3172k(C7991g.f28434u);
                defaultAct.getTitle().m29804h(C7996l.f29313SE);
                defaultAct.m3169h().m1315g(C7996l.f28863Hl);
                defaultAct.m3165d(new a(this.f14066e, this.f14067i, this.f14068j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m15467a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: b2.x$g$n */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class n extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref f14075e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ImportViewModel f14076i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ComponentActivity f14077j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ C0280c<SceneDialog> f14078k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ int f14079l;

            /* JADX INFO: renamed from: b2.x$g$n$a */
            /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref f14080e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ImportViewModel f14081i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ ComponentActivity f14082j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ C0280c<SceneDialog> f14083k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ int f14084l;

                /* JADX INFO: renamed from: b2.x$g$n$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11069a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Ref f14085e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ ImportViewModel f14086i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ ComponentActivity f14087j;

                    /* JADX INFO: renamed from: k */
                    public final /* synthetic */ C0280c<SceneDialog> f14088k;

                    /* JADX INFO: renamed from: l */
                    public final /* synthetic */ int f14089l;

                    /* JADX INFO: renamed from: b2.x$g$n$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11070a extends Lambda implements InterfaceC10177a<Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ Ref f14090e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ C0280c<SceneDialog> f14091i;

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ int f14092j;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11070a(Ref ref, C0280c<SceneDialog> c0280c, int i10) {
                            super(0);
                            this.f14090e = ref;
                            this.f14091i = c0280c;
                            this.f14092j = i10;
                        }

                        @Override // p488t7.InterfaceC10177a
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f31232a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            this.f14090e.f36704e = false;
                            SceneDialog sceneDialogM1369a = this.f14091i.m1369a();
                            if (sceneDialogM1369a != null) {
                                sceneDialogM1369a.mo23881e(this.f14092j);
                            }
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11069a(Ref ref, ImportViewModel importViewModel, ComponentActivity componentActivity, C0280c<SceneDialog> c0280c, int i10) {
                        super(1);
                        this.f14085e = ref;
                        this.f14086i = importViewModel;
                        this.f14087j = componentActivity;
                        this.f14088k = c0280c;
                        this.f14089l = i10;
                    }

                    /* JADX INFO: renamed from: c */
                    public static final void m15475c(Ref leavingForSettings, ImportViewModel importViewModel, ComponentActivity activity, C0280c dialogHolder, int i10, SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(leavingForSettings, "$leavingForSettings");
                        Intrinsics3.m34267g(importViewModel, "$importViewModel");
                        Intrinsics3.m34267g(activity, "$activity");
                        Intrinsics3.m34267g(dialogHolder, "$dialogHolder");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        leavingForSettings.f36704e = true;
                        importViewModel.m8511k0(ImportUiState2.n.f7701a);
                        Navigation2.m29029i(Navigation2.f32346a, activity, new C11070a(leavingForSettings, dialogHolder, i10), null, 4, null);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m15476b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f28699Ds);
                        final Ref ref = this.f14085e;
                        final ImportViewModel importViewModel = this.f14086i;
                        final ComponentActivity componentActivity = this.f14087j;
                        final C0280c<SceneDialog> c0280c = this.f14088k;
                        final int i10 = this.f14089l;
                        positive.m2910d(new DialogInterface.b() { // from class: b2.a0
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                RelatedToImportExportSettingsExtensions8.g.n.a.C11069a.m15475c(ref, importViewModel, componentActivity, c0280c, i10, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m15476b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: b2.x$g$n$a$b */
                /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class b extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ ImportViewModel f14093e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(ImportViewModel importViewModel) {
                        super(1);
                        this.f14093e = importViewModel;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: c */
                    public static final void m15478c(ImportViewModel importViewModel, SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(importViewModel, "$importViewModel");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        importViewModel.m8511k0(ImportUiState2.t.f7707a);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m15479b(ActButtons3 neutral) {
                        Intrinsics3.m34267g(neutral, "$this$neutral");
                        neutral.getText().m29804h(C7996l.f28947Jl);
                        final ImportViewModel importViewModel = this.f14093e;
                        neutral.m2910d(new DialogInterface.b() { // from class: b2.b0
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                RelatedToImportExportSettingsExtensions8.g.n.a.b.m15478c(importViewModel, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m15479b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(Ref ref, ImportViewModel importViewModel, ComponentActivity componentActivity, C0280c<SceneDialog> c0280c, int i10) {
                    super(1);
                    this.f14080e = ref;
                    this.f14081i = importViewModel;
                    this.f14082j = componentActivity;
                    this.f14083k = c0280c;
                    this.f14084l = i10;
                }

                /* JADX INFO: renamed from: a */
                public final void m15473a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(new C11069a(this.f14080e, this.f14081i, this.f14082j, this.f14083k, this.f14084l));
                    buttons.m2883o(new b(this.f14081i));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m15473a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public n(Ref ref, ImportViewModel importViewModel, ComponentActivity componentActivity, C0280c<SceneDialog> c0280c, int i10) {
                super(1);
                this.f14075e = ref;
                this.f14076i = importViewModel;
                this.f14077j = componentActivity;
                this.f14078k = c0280c;
                this.f14079l = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m15472a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.m3172k(C7991g.f28252T);
                defaultAct.getTitle().m29804h(C7996l.f28785Fs);
                defaultAct.m3169h().m1315g(C7996l.f28742Es);
                defaultAct.m3165d(new a(this.f14075e, this.f14076i, this.f14077j, this.f14078k, this.f14079l));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m15472a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: b2.x$g$o */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class o extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ImportViewModel f14094e;

            /* JADX INFO: renamed from: b2.x$g$o$a */
            /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ImportViewModel f14095e;

                /* JADX INFO: renamed from: b2.x$g$o$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11071a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ ImportViewModel f14096e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11071a(ImportViewModel importViewModel) {
                        super(1);
                        this.f14096e = importViewModel;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: c */
                    public static final void m15483c(ImportViewModel importViewModel, SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(importViewModel, "$importViewModel");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        importViewModel.m8511k0(ImportUiState2.f.f7693a);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m15484b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f28692Dl);
                        final ImportViewModel importViewModel = this.f14096e;
                        positive.m2910d(new DialogInterface.b() { // from class: b2.c0
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                RelatedToImportExportSettingsExtensions8.g.o.a.C11071a.m15483c(importViewModel, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m15484b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(ImportViewModel importViewModel) {
                    super(1);
                    this.f14095e = importViewModel;
                }

                /* JADX INFO: renamed from: a */
                public final void m15481a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(new C11071a(this.f14095e));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m15481a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public o(ImportViewModel importViewModel) {
                super(1);
                this.f14094e = importViewModel;
            }

            /* JADX INFO: renamed from: a */
            public final void m15480a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.m3172k(C7991g.f28433t5);
                defaultAct.getTitle().m29804h(C7996l.f29706bm);
                defaultAct.m3169h().m1315g(C7996l.f29748cm);
                defaultAct.m3165d(new a(this.f14094e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m15480a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: b2.x$g$p */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/d;", "Le7/E;", "a", "(LF4/d;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class p extends Lambda implements Function1<SceneStartPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ImportViewModel f14097e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public p(ImportViewModel importViewModel) {
                super(1);
                this.f14097e = importViewModel;
            }

            /* JADX INFO: renamed from: a */
            public final void m15485a(SceneStartPackager onStart) {
                Intrinsics3.m34267g(onStart, "$this$onStart");
                if (this.f14097e.m8485L().getDataForImport() == null) {
                    this.f14097e.m7887j();
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SceneStartPackager sceneStartPackager) {
                m15485a(sceneStartPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: b2.x$g$q */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class q extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ PendingImport f14098e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ImportViewModel f14099i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Uri f14100j;

            /* JADX INFO: renamed from: b2.x$g$q$a */
            /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/e;", "Le7/E;", "b", "(LE4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActViewConfiguration2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ PendingImport f14101e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ImportViewModel f14102i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Uri f14103j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(PendingImport pendingImport, ImportViewModel importViewModel, Uri uri) {
                    super(1);
                    this.f14101e = pendingImport;
                    this.f14102i = importViewModel;
                    this.f14103j = uri;
                }

                /* JADX INFO: renamed from: c */
                public static final void m15488c(PendingImport pendingImport, ImportViewModel importViewModel, Uri uri, View view, SceneDialog sceneDialog) {
                    Intrinsics3.m34267g(importViewModel, "$importViewModel");
                    Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                    Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 1>");
                    if (pendingImport != null) {
                        importViewModel.m8511k0(new ImportUiState2.FinalizePermissionCheckAfterRestore(pendingImport));
                    } else if (uri != null) {
                        importViewModel.m8511k0(new ImportUiState2.Start(uri));
                    }
                }

                /* JADX INFO: renamed from: b */
                public final void m15489b(ActViewConfiguration2 customView) {
                    Intrinsics3.m34267g(customView, "$this$customView");
                    final PendingImport pendingImport = this.f14101e;
                    final ImportViewModel importViewModel = this.f14102i;
                    final Uri uri = this.f14103j;
                    customView.m2894a(new ActViewConfiguration3() { // from class: b2.d0
                        @Override // p045E4.ActViewConfiguration3
                        /* JADX INFO: renamed from: a */
                        public final void mo2897a(View view, SceneDialog sceneDialog) {
                            RelatedToImportExportSettingsExtensions8.g.q.a.m15488c(pendingImport, importViewModel, uri, view, sceneDialog);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActViewConfiguration2 actViewConfiguration2) {
                    m15489b(actViewConfiguration2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public q(PendingImport pendingImport, ImportViewModel importViewModel, Uri uri) {
                super(1);
                this.f14098e = pendingImport;
                this.f14099i = importViewModel;
                this.f14100j = uri;
            }

            /* JADX INFO: renamed from: a */
            public final void m15486a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.getTitle().m29804h(C7996l.f29115Nl);
                defaultAct.m3166e(C7991g.f28363j5, new a(this.f14098e, this.f14099i, this.f14100j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m15486a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: b2.x$g$r */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class r extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C0280c<ImpexButtonViews> f14104e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref4<RecyclerAssistant> f14105i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref4<ImportUiState4.Categories> f14106j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ ImportViewModel f14107k;

            /* JADX INFO: renamed from: b2.x$g$r$a */
            /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/e;", "Le7/E;", "b", "(LE4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActViewConfiguration2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ C0280c<ImpexButtonViews> f14108e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Ref4<RecyclerAssistant> f14109i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Ref4<ImportUiState4.Categories> f14110j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ ImportViewModel f14111k;

                /* JADX INFO: renamed from: b2.x$g$r$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
                public static final class C11072a extends Lambda implements InterfaceC10177a<Boolean> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Ref4<ImportUiState4.Categories> f14112e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11072a(Ref4<ImportUiState4.Categories> ref4) {
                        super(0);
                        this.f14112e = ref4;
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // p488t7.InterfaceC10177a
                    public final Boolean invoke() {
                        ImportUiState4.Categories categories = this.f14112e.f36707e;
                        boolean z9 = false;
                        if (categories != null && categories.getBusy()) {
                            z9 = true;
                        }
                        return Boolean.valueOf(z9);
                    }
                }

                /* JADX INFO: renamed from: b2.x$g$r$a$b */
                /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class b extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Ref4<ImportUiState4.Categories> f14113e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ ImportViewModel f14114i;

                    /* JADX INFO: renamed from: b2.x$g$r$a$b$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/W;", "Le7/E;", "a", "(LN4/W;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11073a extends Lambda implements Function1<Shadows, Unit> {

                        /* JADX INFO: renamed from: e */
                        public static final C11073a f14115e = new C11073a();

                        public C11073a() {
                            super(1);
                        }

                        /* JADX INFO: renamed from: a */
                        public final void m15495a(Shadows shadows) {
                            Intrinsics3.m34267g(shadows, "$this$shadows");
                            shadows.m8681c(true);
                        }

                        @Override // p568kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Shadows shadows) {
                            m15495a(shadows);
                            return Unit.f31232a;
                        }
                    }

                    /* JADX INFO: renamed from: b2.x$g$r$a$b$b, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11074b extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ Ref4<ImportUiState4.Categories> f14116e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ ImportViewModel f14117i;

                        /* JADX INFO: renamed from: b2.x$g$r$a$b$b$a, reason: collision with other inner class name */
                        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
                        public static final class C11075a extends Lambda implements InterfaceC10177a<Boolean> {

                            /* JADX INFO: renamed from: e */
                            public final /* synthetic */ Ref4<ImportUiState4.Categories> f14118e;

                            /* JADX INFO: renamed from: i */
                            public final /* synthetic */ CategoryItem f14119i;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public C11075a(Ref4<ImportUiState4.Categories> ref4, CategoryItem categoryItem) {
                                super(0);
                                this.f14118e = ref4;
                                this.f14119i = categoryItem;
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            /* JADX WARN: Code duplicated, block: B:16:0x0036  */
                            @Override // p488t7.InterfaceC10177a
                            public final Boolean invoke() {
                                boolean checked;
                                List<CategoryItem> listM9172d;
                                Object next;
                                ImportUiState4.Categories categories = this.f14118e.f36707e;
                                if (categories == null || (listM9172d = categories.m9172d()) == null) {
                                    checked = false;
                                } else {
                                    CategoryItem categoryItem = this.f14119i;
                                    Iterator<T> it = listM9172d.iterator();
                                    do {
                                        if (!it.hasNext()) {
                                            next = null;
                                            break;
                                        }
                                        next = it.next();
                                    } while (((CategoryItem) next).getCategory() != categoryItem.getCategory());
                                    CategoryItem categoryItem2 = (CategoryItem) next;
                                    if (categoryItem2 != null) {
                                        checked = categoryItem2.getChecked();
                                    } else {
                                        checked = false;
                                    }
                                }
                                return Boolean.valueOf(checked);
                            }
                        }

                        /* JADX INFO: renamed from: b2.x$g$r$a$b$b$b, reason: collision with other inner class name */
                        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
                        public static final class C11076b extends Lambda implements InterfaceC10177a<Boolean> {

                            /* JADX INFO: renamed from: e */
                            public final /* synthetic */ Ref4<ImportUiState4.Categories> f14120e;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public C11076b(Ref4<ImportUiState4.Categories> ref4) {
                                super(0);
                                this.f14120e = ref4;
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // p488t7.InterfaceC10177a
                            public final Boolean invoke() {
                                ImportUiState4.Categories categories = this.f14120e.f36707e;
                                boolean z9 = false;
                                if (categories != null && !categories.getBusy()) {
                                    z9 = true;
                                }
                                return Boolean.valueOf(z9);
                            }
                        }

                        /* JADX INFO: renamed from: b2.x$g$r$a$b$b$c */
                        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
                        public static final class c extends Lambda implements InterfaceC10177a<Boolean> {

                            /* JADX INFO: renamed from: e */
                            public final /* synthetic */ Ref4<ImportUiState4.Categories> f14121e;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public c(Ref4<ImportUiState4.Categories> ref4) {
                                super(0);
                                this.f14121e = ref4;
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            /* JADX WARN: Code duplicated, block: B:16:0x0032  */
                            @Override // p488t7.InterfaceC10177a
                            public final Boolean invoke() {
                                boolean checked;
                                List<CategoryItem> listM9172d;
                                Object next;
                                ImportUiState4.Categories categories = this.f14121e.f36707e;
                                if (categories == null || (listM9172d = categories.m9172d()) == null) {
                                    checked = false;
                                } else {
                                    Iterator<T> it = listM9172d.iterator();
                                    do {
                                        if (!it.hasNext()) {
                                            next = null;
                                            break;
                                        }
                                        next = it.next();
                                    } while (((CategoryItem) next).getCategory() != Category.Filters);
                                    CategoryItem categoryItem = (CategoryItem) next;
                                    if (categoryItem != null) {
                                        checked = categoryItem.getChecked();
                                    } else {
                                        checked = false;
                                    }
                                }
                                return Boolean.valueOf(checked);
                            }
                        }

                        /* JADX INFO: renamed from: b2.x$g$r$a$b$b$d */
                        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "checked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                        public static final class d extends Lambda implements Function1<Boolean, Unit> {

                            /* JADX INFO: renamed from: e */
                            public final /* synthetic */ ImportViewModel f14122e;

                            /* JADX INFO: renamed from: i */
                            public final /* synthetic */ CategoryItem f14123i;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public d(ImportViewModel importViewModel, CategoryItem categoryItem) {
                                super(1);
                                this.f14122e = importViewModel;
                                this.f14123i = categoryItem;
                            }

                            /* JADX INFO: renamed from: a */
                            public final void m15496a(boolean z9) {
                                this.f14122e.m8511k0(new ImportUiState2.ToggleCategory(this.f14123i.getCategory(), z9));
                            }

                            @Override // p568kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                m15496a(bool.booleanValue());
                                return Unit.f31232a;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11074b(Ref4<ImportUiState4.Categories> ref4, ImportViewModel importViewModel) {
                            super(1);
                            this.f14116e = ref4;
                            this.f14117i = importViewModel;
                        }

                        @Override // p568kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                            invoke2(list);
                            return Unit.f31232a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(List<AbstractC1350S<?>> entities) {
                            Collection<? extends AbstractC1350S<?>> collectionM28624m;
                            List<CategoryItem> listM9172d;
                            Intrinsics3.m34267g(entities, "$this$entities");
                            ImportUiState4.Categories categories = this.f14116e.f36707e;
                            if (categories == null || (listM9172d = categories.m9172d()) == null) {
                                collectionM28624m = Collections4.m28624m();
                            } else {
                                Ref4<ImportUiState4.Categories> ref4 = this.f14116e;
                                ImportViewModel importViewModel = this.f14117i;
                                collectionM28624m = new ArrayList<>(Iterables2.m28635x(listM9172d, 10));
                                for (CategoryItem categoryItem : listM9172d) {
                                    collectionM28624m.add(new RelatedToImportExportSettingsExtensions4(categoryItem, new C11075a(ref4, categoryItem), new C11076b(ref4), new c(ref4), C7996l.f29157Ol, new d(importViewModel, categoryItem)));
                                }
                            }
                            entities.addAll(collectionM28624m);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(Ref4<ImportUiState4.Categories> ref4, ImportViewModel importViewModel) {
                        super(1);
                        this.f14113e = ref4;
                        this.f14114i = importViewModel;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m15494a(LinearRecyclerPackager linearRecycler) {
                        Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
                        linearRecycler.m8708N(C11073a.f14115e);
                        linearRecycler.m8719r(new C11074b(this.f14113e, this.f14114i));
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
                        m15494a(linearRecyclerPackager);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(C0280c<ImpexButtonViews> c0280c, Ref4<RecyclerAssistant> ref4, Ref4<ImportUiState4.Categories> ref5, ImportViewModel importViewModel) {
                    super(1);
                    this.f14108e = c0280c;
                    this.f14109i = ref4;
                    this.f14110j = ref5;
                    this.f14111k = importViewModel;
                }

                /* JADX WARN: Type inference failed for: r3v2, types: [N4.Q, T] */
                /* JADX INFO: renamed from: c */
                public static final void m15492c(C0280c impexButtonViewsHolder, Ref4 recyclerAssistant, Ref4 categoriesState, ImportViewModel importViewModel, View view, SceneDialog dialog) {
                    Intrinsics3.m34267g(impexButtonViewsHolder, "$impexButtonViewsHolder");
                    Intrinsics3.m34267g(recyclerAssistant, "$recyclerAssistant");
                    Intrinsics3.m34267g(categoriesState, "$categoriesState");
                    Intrinsics3.m34267g(importViewModel, "$importViewModel");
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(dialog, "dialog");
                    RecyclerView recyclerView = view instanceof RecyclerView ? (RecyclerView) view : null;
                    if (recyclerView == null) {
                        return;
                    }
                    RelatedToImportExportSettingsExtensions8.m15336i(view, dialog, recyclerView, impexButtonViewsHolder, new C11072a(categoriesState));
                    recyclerAssistant.f36707e = LinearRecyclerPackager2.m8586d(recyclerView, null, new b(categoriesState, importViewModel), 2, null);
                }

                /* JADX INFO: renamed from: b */
                public final void m15493b(ActViewConfiguration2 customView) {
                    Intrinsics3.m34267g(customView, "$this$customView");
                    customView.m2896c(true);
                    final C0280c<ImpexButtonViews> c0280c = this.f14108e;
                    final Ref4<RecyclerAssistant> ref4 = this.f14109i;
                    final Ref4<ImportUiState4.Categories> ref5 = this.f14110j;
                    final ImportViewModel importViewModel = this.f14111k;
                    customView.m2894a(new ActViewConfiguration3() { // from class: b2.e0
                        @Override // p045E4.ActViewConfiguration3
                        /* JADX INFO: renamed from: a */
                        public final void mo2897a(View view, SceneDialog sceneDialog) {
                            RelatedToImportExportSettingsExtensions8.g.r.a.m15492c(c0280c, ref4, ref5, importViewModel, view, sceneDialog);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActViewConfiguration2 actViewConfiguration2) {
                    m15493b(actViewConfiguration2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: b2.x$g$r$b */
            /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ImportViewModel f14124e;

                /* JADX INFO: renamed from: b2.x$g$r$b$a */
                /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ ImportViewModel f14125e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public a(ImportViewModel importViewModel) {
                        super(1);
                        this.f14125e = importViewModel;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: c */
                    public static final void m15499c(ImportViewModel importViewModel, SceneDialog sceneDialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(importViewModel, "$importViewModel");
                        Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 0>");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        importViewModel.m8511k0(ImportUiState2.g.f7694a);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m15500b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f29367Tl);
                        final ImportViewModel importViewModel = this.f14125e;
                        positive.m2910d(new DialogInterface.b() { // from class: b2.f0
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                RelatedToImportExportSettingsExtensions8.g.r.b.a.m15499c(importViewModel, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m15500b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(ImportViewModel importViewModel) {
                    super(1);
                    this.f14124e = importViewModel;
                }

                /* JADX INFO: renamed from: a */
                public final void m15497a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(new a(this.f14124e));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m15497a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public r(C0280c<ImpexButtonViews> c0280c, Ref4<RecyclerAssistant> ref4, Ref4<ImportUiState4.Categories> ref5, ImportViewModel importViewModel) {
                super(1);
                this.f14104e = c0280c;
                this.f14105i = ref4;
                this.f14106j = ref5;
                this.f14107k = importViewModel;
            }

            /* JADX INFO: renamed from: a */
            public final void m15490a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.getTitle().m29804h(C7996l.f29115Nl);
                defaultAct.m3166e(C7991g.f28398o5, new a(this.f14104e, this.f14105i, this.f14106j, this.f14107k));
                defaultAct.m3165d(new b(this.f14107k));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m15490a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: b2.x$g$s */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class s extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public static final s f14126e = new s();

            /* JADX INFO: renamed from: b2.x$g$s$a */
            /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f14127e = new a();

                /* JADX INFO: renamed from: b2.x$g$s$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "a", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11077a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final C11077a f14128e = new C11077a();

                    public C11077a() {
                        super(1);
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m15503a(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f28606Bl);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m15503a(actButtons3);
                        return Unit.f31232a;
                    }
                }

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m15502a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(C11077a.f14128e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m15502a(actButtons);
                    return Unit.f31232a;
                }
            }

            public s() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m15501a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.m3172k(C7991g.f28427t);
                defaultAct.getTitle().m29804h(C7996l.f29451Vl);
                defaultAct.m3169h().m1315g(C7996l.f29409Ul);
                defaultAct.m3165d(a.f14127e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m15501a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: b2.x$g$t */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class t extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<ImportUiState4.PartialSuccess> f14129e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Uri f14130i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Uri f14131j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ ImportViewModel f14132k;

            /* JADX INFO: renamed from: b2.x$g$t$a */
            /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/e;", "Le7/E;", "b", "(LE4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActViewConfiguration2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<ImportUiState4.PartialSuccess> f14133e;

                /* JADX INFO: renamed from: b2.x$g$t$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11078a extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Set<ImportUiState6> f14134e;

                    /* JADX INFO: renamed from: b2.x$g$t$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11079a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ Set<ImportUiState6> f14135e;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        public C11079a(Set<? extends ImportUiState6> set) {
                            super(1);
                            this.f14135e = set;
                        }

                        @Override // p568kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                            invoke2(list);
                            return Unit.f31232a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(List<AbstractC1350S<?>> entities) {
                            Intrinsics3.m34267g(entities, "$this$entities");
                            Set<ImportUiState6> set = this.f14135e;
                            ArrayList arrayList = new ArrayList(Iterables2.m28635x(set, 10));
                            Iterator<T> it = set.iterator();
                            while (it.hasNext()) {
                                arrayList.add(new RelatedToImportExportSettingsExtensions6((ImportUiState6) it.next()));
                            }
                            entities.addAll(arrayList);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C11078a(Set<? extends ImportUiState6> set) {
                        super(1);
                        this.f14134e = set;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m15508a(LinearRecyclerPackager linearRecycler) {
                        Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
                        linearRecycler.m8719r(new C11079a(this.f14134e));
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
                        m15508a(linearRecyclerPackager);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(Ref4<ImportUiState4.PartialSuccess> ref4) {
                    super(1);
                    this.f14133e = ref4;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: renamed from: c */
                public static final void m15506c(Ref4 partialSuccessState, View view, SceneDialog sceneDialog) {
                    ImportUiState4.PartialSuccess partialSuccess;
                    Set<ImportUiState6> setM9173a;
                    Intrinsics3.m34267g(partialSuccessState, "$partialSuccessState");
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 1>");
                    RecyclerView recyclerView = view instanceof RecyclerView ? (RecyclerView) view : null;
                    if (recyclerView == null || (partialSuccess = (ImportUiState4.PartialSuccess) partialSuccessState.f36707e) == null || (setM9173a = partialSuccess.m9173a()) == null) {
                        return;
                    }
                    LinearRecyclerPackager2.m8586d(recyclerView, null, new C11078a(setM9173a), 2, null);
                }

                /* JADX INFO: renamed from: b */
                public final void m15507b(ActViewConfiguration2 customView) {
                    Intrinsics3.m34267g(customView, "$this$customView");
                    customView.m2896c(true);
                    final Ref4<ImportUiState4.PartialSuccess> ref4 = this.f14133e;
                    customView.m2894a(new ActViewConfiguration3() { // from class: b2.g0
                        @Override // p045E4.ActViewConfiguration3
                        /* JADX INFO: renamed from: a */
                        public final void mo2897a(View view, SceneDialog sceneDialog) {
                            RelatedToImportExportSettingsExtensions8.g.t.a.m15506c(ref4, view, sceneDialog);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActViewConfiguration2 actViewConfiguration2) {
                    m15507b(actViewConfiguration2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: b2.x$g$t$b */
            /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Uri f14136e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Uri f14137i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ ImportViewModel f14138j;

                /* JADX INFO: renamed from: b2.x$g$t$b$a */
                /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "a", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final a f14139e = new a();

                    public a() {
                        super(1);
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m15510a(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f28606Bl);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m15510a(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: b2.x$g$t$b$b, reason: collision with other inner class name */
                /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11080b extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Uri f14140e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ Uri f14141i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ ImportViewModel f14142j;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11080b(Uri uri, Uri uri2, ImportViewModel importViewModel) {
                        super(1);
                        this.f14140e = uri;
                        this.f14141i = uri2;
                        this.f14142j = importViewModel;
                    }

                    /* JADX INFO: renamed from: c */
                    public static final void m15512c(Uri uri, Uri uri2, ImportViewModel importViewModel, SceneDialog sceneDialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(importViewModel, "$importViewModel");
                        Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 0>");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        if (uri == null) {
                            if (uri2 == null) {
                                return;
                            } else {
                                uri = uri2;
                            }
                        }
                        importViewModel.m8511k0(new ImportUiState2.Start(uri));
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m15513b(ActButtons3 neutral) {
                        Intrinsics3.m34267g(neutral, "$this$neutral");
                        neutral.getText().m29804h(C7996l.f29577Yl);
                        final Uri uri = this.f14140e;
                        final Uri uri2 = this.f14141i;
                        final ImportViewModel importViewModel = this.f14142j;
                        neutral.m2910d(new DialogInterface.b() { // from class: b2.h0
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                RelatedToImportExportSettingsExtensions8.g.t.b.C11080b.m15512c(uri, uri2, importViewModel, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m15513b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(Uri uri, Uri uri2, ImportViewModel importViewModel) {
                    super(1);
                    this.f14136e = uri;
                    this.f14137i = uri2;
                    this.f14138j = importViewModel;
                }

                /* JADX INFO: renamed from: a */
                public final void m15509a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(a.f14139e);
                    buttons.m2883o(new C11080b(this.f14136e, this.f14137i, this.f14138j));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m15509a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public t(Ref4<ImportUiState4.PartialSuccess> ref4, Uri uri, Uri uri2, ImportViewModel importViewModel) {
                super(1);
                this.f14129e = ref4;
                this.f14130i = uri;
                this.f14131j = uri2;
                this.f14132k = importViewModel;
            }

            /* JADX INFO: renamed from: a */
            public final void m15504a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.m3172k(C7991g.f28427t);
                defaultAct.getTitle().m29804h(C7996l.f29663am);
                defaultAct.m3169h().m1315g(C7996l.f29619Zl);
                defaultAct.m3166e(C7991g.f28455x, new a(this.f14129e));
                defaultAct.m3165d(new b(this.f14130i, this.f14131j, this.f14132k));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m15504a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: b2.x$g$u */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class u extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public static final u f14143e = new u();

            /* JADX INFO: renamed from: b2.x$g$u$a */
            /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f14144e = new a();

                /* JADX INFO: renamed from: b2.x$g$u$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "a", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11081a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final C11081a f14145e = new C11081a();

                    public C11081a() {
                        super(1);
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m15516a(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f28606Bl);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m15516a(actButtons3);
                        return Unit.f31232a;
                    }
                }

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m15515a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(C11081a.f14145e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m15515a(actButtons);
                    return Unit.f31232a;
                }
            }

            public u() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m15514a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.m3172k(C7991g.f28434u);
                defaultAct.getTitle().m29804h(C7996l.f29535Xl);
                defaultAct.m3169h().m1315g(C7996l.f29493Wl);
                defaultAct.m3165d(a.f14144e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m15514a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: b2.x$g$v */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class v extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public static final v f14146e = new v();

            /* JADX INFO: renamed from: b2.x$g$v$a */
            /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f14147e = new a();

                /* JADX INFO: renamed from: b2.x$g$v$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "a", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11082a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final C11082a f14148e = new C11082a();

                    public C11082a() {
                        super(1);
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m15519a(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f28606Bl);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m15519a(actButtons3);
                        return Unit.f31232a;
                    }
                }

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m15518a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(C11082a.f14148e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m15518a(actButtons);
                    return Unit.f31232a;
                }
            }

            public v() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m15517a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.m3172k(C7991g.f28441v);
                defaultAct.getTitle().m29804h(C7996l.f30607wm);
                defaultAct.m3169h().m1315g(C7996l.f30564vm);
                defaultAct.m3165d(a.f14147e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m15517a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(ImportViewModel importViewModel, PendingImport pendingImport, ComponentActivity componentActivity, Uri uri, Function1<? super Integer, Unit> function1) {
            super(1);
            this.f13938e = importViewModel;
            this.f13939i = pendingImport;
            this.f13940j = componentActivity;
            this.f13941k = uri;
            this.f13942l = function1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: e */
        public static final void m15386e(C0280c dialogHolder, Ref4 currentActId, C0280c dialogActivity, ComponentActivity activity, Ref leavingForSettings, ImportViewModel importViewModel, Ref4 categoriesState, C0280c impexButtonViewsHolder, Ref4 recyclerAssistant, int i10, Ref4 annoyancesState, int i11, int i12, Ref4 samsungPayPermissionsState, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, Ref4 partialSuccessState, int i22, int i23, int i24, int i25, int i26, int i27, SceneDialog dialog) {
            Intrinsics3.m34267g(dialogHolder, "$dialogHolder");
            Intrinsics3.m34267g(currentActId, "$currentActId");
            Intrinsics3.m34267g(dialogActivity, "$dialogActivity");
            Intrinsics3.m34267g(activity, "$activity");
            Intrinsics3.m34267g(leavingForSettings, "$leavingForSettings");
            Intrinsics3.m34267g(importViewModel, "$importViewModel");
            Intrinsics3.m34267g(categoriesState, "$categoriesState");
            Intrinsics3.m34267g(impexButtonViewsHolder, "$impexButtonViewsHolder");
            Intrinsics3.m34267g(recyclerAssistant, "$recyclerAssistant");
            Intrinsics3.m34267g(annoyancesState, "$annoyancesState");
            Intrinsics3.m34267g(samsungPayPermissionsState, "$samsungPayPermissionsState");
            Intrinsics3.m34267g(partialSuccessState, "$partialSuccessState");
            Intrinsics3.m34267g(dialog, "dialog");
            if (!Intrinsics3.m34262b(dialog, dialogHolder.m1369a())) {
                currentActId.f36707e = null;
            }
            dialogHolder.m1370b(dialog);
            Activity activity2 = dialog instanceof Activity ? (Activity) dialog : null;
            if (activity2 == null) {
                activity2 = activity;
            }
            dialogActivity.m1370b(activity2);
            leavingForSettings.f36704e = false;
            importViewModel.m8520x();
            LifecycleOwner lifecycleOwner = dialog instanceof LifecycleOwner ? (LifecycleOwner) dialog : null;
            if (lifecycleOwner == null) {
                return;
            }
            importViewModel.m7886i(LifecycleOwnerExtensions2.m24001a(lifecycleOwner), new a(categoriesState, impexButtonViewsHolder, recyclerAssistant, i10, annoyancesState, i11, i12, samsungPayPermissionsState, i13, i14, i15, i16, i17, i18, i19, i20, i21, partialSuccessState, i22, i23, i24, i25, i26, i27, currentActId, dialogHolder));
            importViewModel.m8511k0(ImportUiState2.p.f7703a);
        }

        /* JADX INFO: renamed from: f */
        public static final void m15387f(ImportViewModel importViewModel, int i10, C0280c dialogActivity, Ref leavingForSettings, Ref4 currentActId, C0280c dialogHolder, SceneDialog it) {
            Intrinsics3.m34267g(importViewModel, "$importViewModel");
            Intrinsics3.m34267g(dialogActivity, "$dialogActivity");
            Intrinsics3.m34267g(leavingForSettings, "$leavingForSettings");
            Intrinsics3.m34267g(currentActId, "$currentActId");
            Intrinsics3.m34267g(dialogHolder, "$dialogHolder");
            Intrinsics3.m34267g(it, "it");
            if (importViewModel.m8508i0(i10)) {
                Activity activity = (Activity) dialogActivity.m1369a();
                if ((activity == null || !activity.isChangingConfigurations()) && !leavingForSettings.f36704e) {
                    importViewModel.m8511k0(ImportUiState2.c.f7690a);
                }
                importViewModel.m8518r0(i10);
                currentActId.f36707e = null;
                dialogHolder.m1370b(null);
            }
        }

        /* JADX INFO: renamed from: g */
        public static final void m15388g(ImportViewModel importViewModel, int i10, int i11, Intent intent, Context context, SceneDialog sceneDialog) {
            Intrinsics3.m34267g(importViewModel, "$importViewModel");
            Intrinsics3.m34267g(context, "<anonymous parameter 3>");
            Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 4>");
            if (i10 != 123) {
                return;
            }
            if (i11 == -1) {
                importViewModel.m8511k0(new ImportUiState2.CaInstallationResult(true));
            } else {
                if (i11 != 0) {
                    return;
                }
                importViewModel.m8511k0(new ImportUiState2.CaInstallationResult(false));
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m15389d(SceneDialogPackager2 sceneDialog) {
            Intrinsics3.m34267g(sceneDialog, "$this$sceneDialog");
            final int iM8512l0 = this.f13938e.m8512l0();
            final Ref ref = new Ref();
            final C0280c c0280c = new C0280c(null, 1, null);
            final int iM1333e = sceneDialog.m1333e();
            final int iM1333e2 = sceneDialog.m1333e();
            final int iM1333e3 = sceneDialog.m1333e();
            final int iM1333e4 = sceneDialog.m1333e();
            final int iM1333e5 = sceneDialog.m1333e();
            final int iM1333e6 = sceneDialog.m1333e();
            final int iM1333e7 = sceneDialog.m1333e();
            final int iM1333e8 = sceneDialog.m1333e();
            final int iM1333e9 = sceneDialog.m1333e();
            int iM1333e10 = sceneDialog.m1333e();
            final int iM1333e11 = sceneDialog.m1333e();
            int iM1333e12 = sceneDialog.m1333e();
            final int iM1333e13 = sceneDialog.m1333e();
            final int iM1333e14 = sceneDialog.m1333e();
            final int iM1333e15 = sceneDialog.m1333e();
            final int iM1333e16 = sceneDialog.m1333e();
            final int iM1333e17 = sceneDialog.m1333e();
            final int iM1333e18 = sceneDialog.m1333e();
            final int iM1333e19 = sceneDialog.m1333e();
            final int iM1333e20 = sceneDialog.m1333e();
            final Ref4 ref4 = new Ref4();
            final Ref4 ref5 = new Ref4();
            final Ref4 ref6 = new Ref4();
            final Ref4 ref7 = new Ref4();
            final Ref4 ref8 = new Ref4();
            final C0280c c0280c2 = new C0280c(null, 1, null);
            PendingImport pendingImport = this.f13939i;
            Uri uri = pendingImport != null ? pendingImport.getUri() : null;
            final Ref4 ref9 = new Ref4();
            Ref ref2 = new Ref();
            Uri uri2 = uri;
            final C0280c c0280c3 = new C0280c(null, 1, null);
            sceneDialog.m1339k(NavigationBackPolicy.Close);
            final ComponentActivity componentActivity = this.f13940j;
            final ImportViewModel importViewModel = this.f13938e;
            sceneDialog.m1337i(new DialogInterface.f() { // from class: b2.F
                @Override // p539y4.DialogInterface.f
                /* JADX INFO: renamed from: a */
                public final void mo700a(DialogInterface dialogInterface) {
                    RelatedToImportExportSettingsExtensions8.g.m15386e(c0280c3, ref9, c0280c, componentActivity, ref, importViewModel, ref4, c0280c2, ref8, iM1333e2, ref5, iM1333e3, iM1333e4, ref6, iM1333e5, iM1333e6, iM1333e7, iM1333e8, iM1333e9, iM1333e11, iM1333e13, iM1333e14, iM1333e15, ref7, iM1333e16, iM1333e17, iM1333e18, iM1333e19, iM1333e20, iM1333e, (SceneDialog) dialogInterface);
                }
            });
            sceneDialog.m1338j(new p(this.f13938e));
            final ImportViewModel importViewModel2 = this.f13938e;
            sceneDialog.m1335g(new DialogInterface.c() { // from class: b2.G
                @Override // p539y4.DialogInterface.c
                /* JADX INFO: renamed from: a */
                public final void mo698a(DialogInterface dialogInterface) {
                    RelatedToImportExportSettingsExtensions8.g.m15387f(importViewModel2, iM8512l0, c0280c, ref, ref9, c0280c3, (SceneDialog) dialogInterface);
                }
            });
            sceneDialog.m1329a(iM1333e, "Initialising", new q(this.f13939i, this.f13938e, this.f13941k));
            sceneDialog.m1329a(iM1333e2, "Choose categories", new r(c0280c2, ref8, ref4, this.f13938e));
            sceneDialog.m1329a(iM1333e15, "Settings imported successfully", s.f14126e);
            sceneDialog.m1329a(iM1333e16, "Settings partially imported", new t(ref7, this.f13941k, uri2, this.f13938e));
            sceneDialog.m1329a(iM1333e17, "Nothing to import", u.f14143e);
            sceneDialog.m1329a(iM1333e18, "Unsupported version", v.f14146e);
            sceneDialog.m1329a(iM1333e19, "Unsupported file extension", new b(this.f13942l));
            sceneDialog.m1329a(iM1333e20, "Unknown error", new c(this.f13942l));
            sceneDialog.m1329a(iM1333e3, "Annoyance filters consent", new d(ref5, this.f13938e));
            sceneDialog.m1329a(iM1333e4, "CA certificate installation", new e(this.f13938e));
            sceneDialog.m1329a(iM1333e13, "HTTPS filtering is active", new f(this.f13938e));
            sceneDialog.m1329a(iM1333e14, "CA installation failed", new C11059g(this.f13938e));
            sceneDialog.m1329a(iM1333e5, "Samsung Pay permissions", new h(this.f13938e, ref6));
            sceneDialog.m1329a(iM1333e6, "Usage access for Samsung Pay", new i(ref, this.f13938e, this.f13940j, ref2, c0280c3, iM1333e9));
            sceneDialog.m1329a(iM1333e7, "Alarms access for Samsung Pay", new j(ref, this.f13938e, this.f13940j));
            sceneDialog.m1329a(iM1333e10, "Alarms access unavailable", new k(this.f13938e));
            sceneDialog.m1329a(iM1333e8, "Usage access permission", new l(ref, this.f13938e, this.f13940j, ref2, c0280c3, iM1333e9));
            sceneDialog.m1329a(iM1333e9, "Usage access unavailable", new m(ref2, ref9, this.f13938e));
            sceneDialog.m1329a(iM1333e11, "Watchdog alarms access permission", new n(ref, this.f13938e, this.f13940j, c0280c3, iM1333e12));
            sceneDialog.m1329a(iM1333e12, "Watchdog alarms access unavailable", new o(this.f13938e));
            final ImportViewModel importViewModel3 = this.f13938e;
            sceneDialog.m1334f(new DialogInterface.a() { // from class: b2.H
                @Override // p539y4.DialogInterface.a
                /* JADX INFO: renamed from: a */
                public final void mo12847a(int i10, int i11, Intent intent, Context context, DialogInterface dialogInterface) {
                    RelatedToImportExportSettingsExtensions8.g.m15388g(importViewModel3, i10, i11, intent, context, (SceneDialog) dialogInterface);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SceneDialogPackager2 sceneDialogPackager2) {
            m15389d(sceneDialogPackager2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: b2.x$h */
    /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RelatedToImportExportSettingsExtensions5 f14149e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Activity f14150i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ View f14151j;

        /* JADX INFO: renamed from: b2.x$h$a */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "b", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ RelatedToImportExportSettingsExtensions5 f14152e;

            /* JADX INFO: renamed from: b2.x$h$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
            @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public /* synthetic */ class C11083a {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f14153a;

                static {
                    int[] iArr = new int[RelatedToImportExportSettingsExtensions5.values().length];
                    try {
                        iArr[RelatedToImportExportSettingsExtensions5.Import.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[RelatedToImportExportSettingsExtensions5.Export.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f14153a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(RelatedToImportExportSettingsExtensions5 relatedToImportExportSettingsExtensions5) {
                super(1);
                this.f14152e = relatedToImportExportSettingsExtensions5;
            }

            /* JADX INFO: renamed from: c */
            public static final void m15522c(RelatedToImportExportSettingsExtensions5 warningStrategy, View view, Dialog dialog) {
                Intrinsics3.m34267g(warningStrategy, "$warningStrategy");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "<anonymous parameter 1>");
                ImageView imageView = (ImageView) view.findViewById(C7990f.f27797V5);
                if (imageView != null) {
                    int i10 = C11083a.f14153a[warningStrategy.ordinal()];
                    if (i10 == 1) {
                        imageView.setImageResource(C7989e.f27452e1);
                    } else {
                        if (i10 != 2) {
                            return;
                        }
                        imageView.setImageResource(C7989e.f27400S1);
                    }
                }
            }

            /* JADX INFO: renamed from: b */
            public final void m15523b(ViewConfiguration3<Dialog> preview) {
                Intrinsics3.m34267g(preview, "$this$preview");
                final RelatedToImportExportSettingsExtensions5 relatedToImportExportSettingsExtensions5 = this.f14152e;
                preview.m1806a(new ViewConfiguration() { // from class: b2.i0
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        RelatedToImportExportSettingsExtensions8.h.a.m15522c(relatedToImportExportSettingsExtensions5, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m15523b(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: b2.x$h$b */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Activity f14154e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ View f14155i;

            /* JADX INFO: renamed from: b2.x$h$b$a */
            /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Activity f14156e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ View f14157i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(Activity activity, View view) {
                    super(1);
                    this.f14156e = activity;
                    this.f14157i = view;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: renamed from: c */
                public static final void m15526c(Activity activity, View view, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(activity, "$activity");
                    Intrinsics3.m34267g(view, "$view");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    try {
                        Navigation2.f32346a.m29057z(activity);
                    } catch (ActivityNotFoundException unused) {
                        ((Snack) new Snack(view).m14362r(C7996l.f30218nk)).m14369y();
                    }
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m15527b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f29113Nj);
                    final Activity activity = this.f14156e;
                    final View view = this.f14157i;
                    positive.m1757e(new DialogInterface.b() { // from class: b2.j0
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            RelatedToImportExportSettingsExtensions8.h.b.a.m15526c(activity, view, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m15527b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Activity activity, View view) {
                super(1);
                this.f14154e = activity;
                this.f14155i = view;
            }

            /* JADX INFO: renamed from: a */
            public final void m15524a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new a(this.f14154e, this.f14155i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m15524a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: b2.x$h$c */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class c {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f14158a;

            static {
                int[] iArr = new int[RelatedToImportExportSettingsExtensions5.values().length];
                try {
                    iArr[RelatedToImportExportSettingsExtensions5.Import.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[RelatedToImportExportSettingsExtensions5.Export.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f14158a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(RelatedToImportExportSettingsExtensions5 relatedToImportExportSettingsExtensions5, Activity activity, View view) {
            super(1);
            this.f14149e = relatedToImportExportSettingsExtensions5;
            this.f14150i = activity;
            this.f14151j = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m15520a(DefaultDialogPackager defaultDialog) {
            int i10;
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.m1299D(C7991g.f28448w, new a(this.f14149e));
            defaultDialog.getTitle().m29804h(C7996l.f29239Qj);
            MessageViewPackager2<Dialog> messageViewPackager2M1281o = defaultDialog.m1281o();
            int i11 = c.f14158a[this.f14149e.ordinal()];
            if (i11 == 1) {
                i10 = C7996l.f29197Pj;
            } else {
                if (i11 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                i10 = C7996l.f29155Oj;
            }
            messageViewPackager2M1281o.m1315g(i10);
            defaultDialog.m1296A(new b(this.f14150i, this.f14151j));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m15520a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m15333f(DefaultActPackager defaultActPackager, @StringRes int i10, @StringRes int i11, RelatedToImportExportSettingsExtensions5 relatedToImportExportSettingsExtensions5, Function1<? super Integer, Unit> function1) {
        int i12;
        int i13 = a.f13853a[relatedToImportExportSettingsExtensions5.ordinal()];
        if (i13 == 1) {
            i12 = C7991g.f28134A;
        } else {
            if (i13 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i12 = C7991g.f28413r;
        }
        defaultActPackager.m3166e(i12, new b(i10, relatedToImportExportSettingsExtensions5, i11, function1));
    }

    @StringRes
    /* JADX INFO: renamed from: g */
    public static final int m15334g(ImportUiState6 importUiState6) {
        int i10 = a.f13854b[importUiState6.ordinal()];
        if (i10 == 1) {
            return C7996l.f30177mm;
        }
        if (i10 == 2) {
            return C7996l.f30263om;
        }
        if (i10 == 3) {
            return C7996l.f30306pm;
        }
        if (i10 == 4) {
            return C7996l.f30220nm;
        }
        if (i10 == 5) {
            return C7996l.f30349qm;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: h */
    public static final void m15335h(RelatedToImportExportSettings relatedToImportExportSettings, Activity activity, Fragment fragment, View view, int i10, int i11, int i12, int[] grantResults, InterfaceC10177a<String> generateFileName) {
        Intrinsics3.m34267g(relatedToImportExportSettings, "<this>");
        Intrinsics3.m34267g(activity, "activity");
        Intrinsics3.m34267g(fragment, "fragment");
        Intrinsics3.m34267g(view, "view");
        Intrinsics3.m34267g(grantResults, "grantResults");
        Intrinsics3.m34267g(generateFileName, "generateFileName");
        if (i12 == 1) {
            ActivityExtensions.m23974b(activity, "android.permission.WRITE_EXTERNAL_STORAGE", grantResults, new d(relatedToImportExportSettings, fragment, i11, generateFileName, activity, view));
        } else {
            if (i12 != 2) {
                return;
            }
            ActivityExtensions.m23974b(activity, "android.permission.READ_EXTERNAL_STORAGE", grantResults, new c(relatedToImportExportSettings, fragment, i10, activity, view));
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m15336i(View view, SceneDialog sceneDialog, RecyclerView recyclerView, C0280c<ImpexButtonViews> c0280c, InterfaceC10177a<Boolean> interfaceC10177a) {
        ListenerExtensions.m13000b(view, new e(sceneDialog, c0280c, recyclerView, interfaceC10177a));
    }

    /* JADX INFO: renamed from: j */
    public static final void m15337j(View view, RelatedToImportExportSettingsExtensions5 relatedToImportExportSettingsExtensions5) {
        int i10;
        Snack snack = new Snack(view);
        int i11 = a.f13853a[relatedToImportExportSettingsExtensions5.ordinal()];
        if (i11 == 1) {
            i10 = C7996l.f28905Il;
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i10 = C7996l.f29704bk;
        }
        ((Snack) SnackMessageBuilder.a.m14393b((SnackMessageBuilder) snack.m14362r(i10), C7989e.f27442c1, false, 2, null)).m14369y();
    }

    /* JADX INFO: renamed from: k */
    public static final void m15338k(RelatedToImportExportSettings relatedToImportExportSettings, ComponentActivity activity, ExportViewModel exportViewModel, Uri uri, Function1<? super Integer, Unit> navigateTo, String str) {
        Intrinsics3.m34267g(relatedToImportExportSettings, "<this>");
        Intrinsics3.m34267g(activity, "activity");
        Intrinsics3.m34267g(exportViewModel, "exportViewModel");
        Intrinsics3.m34267g(uri, "uri");
        Intrinsics3.m34267g(navigateTo, "navigateTo");
        SceneDialogPackager3.m1345b(activity, "Export settings", null, null, new f(exportViewModel, uri, str, activity, navigateTo), 4, null);
    }

    /* JADX INFO: renamed from: l */
    public static final void m15339l(RelatedToImportExportSettings relatedToImportExportSettings, ComponentActivity activity, ImportViewModel importViewModel, Uri uri, Function1<? super Integer, Unit> navigateTo, PendingImport pendingImport) {
        Intrinsics3.m34267g(relatedToImportExportSettings, "<this>");
        Intrinsics3.m34267g(activity, "activity");
        Intrinsics3.m34267g(importViewModel, "importViewModel");
        Intrinsics3.m34267g(navigateTo, "navigateTo");
        SceneDialogPackager3.m1345b(activity, "Import settings", null, null, new g(importViewModel, pendingImport, activity, uri, navigateTo), 4, null);
    }

    /* JADX INFO: renamed from: m */
    public static final void m15340m(Activity activity, View view, RelatedToImportExportSettingsExtensions5 relatedToImportExportSettingsExtensions5) {
        DefaultDialogPackager2.m1302b(activity, "Access denied for " + relatedToImportExportSettingsExtensions5, null, null, new h(relatedToImportExportSettingsExtensions5, activity, view), 4, null);
    }

    /* JADX INFO: renamed from: n */
    public static final void m15341n(RelatedToImportExportSettings relatedToImportExportSettings, Fragment fragment, int i10, InterfaceC10177a<String> generateFileName) {
        Intrinsics3.m34267g(relatedToImportExportSettings, "<this>");
        Intrinsics3.m34267g(fragment, "fragment");
        Intrinsics3.m34267g(generateFileName, "generateFileName");
        FileManagerWrapper.m29003k(FileManagerWrapper.f32338a, fragment, i10, generateFileName, null, 8, null);
    }

    /* JADX INFO: renamed from: o */
    public static final void m15342o(RelatedToImportExportSettings relatedToImportExportSettings, Fragment fragment, int i10) {
        Intrinsics3.m34267g(relatedToImportExportSettings, "<this>");
        Intrinsics3.m34267g(fragment, "fragment");
        FileManagerWrapper.m29002i(FileManagerWrapper.f32338a, fragment, i10, null, 4, null);
    }
}
