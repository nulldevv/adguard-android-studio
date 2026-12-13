package p278b2;

import android.app.Activity;
import android.view.View;
import com.adguard.android.storage.LogLevel;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructRTI;
import p025C4.SingleChoiceDialogPackager;
import p025C4.SingleChoiceDialogPackager2;
import p035D4.Recycler3;
import p315e.C7986b;
import p315e.C7996l;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Unit;
import p334f7._Collections;
import p538y3.ColorExtensions;
import p538y3.StringExtensions4;
import p539y4.Dialog;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: b2.l0, reason: use source file name */
/* JADX INFO: compiled from: RelatedToLoggingLevelExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a=\u0010\n\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\f*\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"Lb2/k0;", "Landroid/app/Activity;", "activity", "Lcom/adguard/android/storage/LogLevel;", "currentLogLevel", "Lkotlin/Function1;", "Le7/E;", "setLogLevel", "Landroid/view/View;", "sourceView", "b", "(Lb2/k0;Landroid/app/Activity;Lcom/adguard/android/storage/LogLevel;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V", "Le7/n;", "", "a", "(Lcom/adguard/android/storage/LogLevel;)Le7/n;", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class RelatedToLoggingLevelExtensions {

    /* JADX INFO: renamed from: b2.l0$a */
    /* JADX INFO: compiled from: RelatedToLoggingLevelExtensions.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f13801a;

        static {
            int[] iArr = new int[LogLevel.values().length];
            try {
                iArr[LogLevel.Default.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LogLevel.Debug.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f13801a = iArr;
        }
    }

    /* JADX INFO: renamed from: b2.l0$b */
    /* JADX INFO: compiled from: RelatedToLoggingLevelExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC4/k;", "Lcom/adguard/android/storage/LogLevel;", "Le7/E;", "a", "(LC4/k;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<SingleChoiceDialogPackager<LogLevel>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ LogLevel f13802e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Activity f13803i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Function1<LogLevel, Unit> f13804j;

        /* JADX INFO: renamed from: b2.l0$b$a */
        /* JADX INFO: compiled from: RelatedToLoggingLevelExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/q;", "Lcom/adguard/android/storage/LogLevel;", "Le7/E;", "a", "(LD4/q;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Recycler3<LogLevel>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ LogLevel f13805e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Activity f13806i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Function1<LogLevel, Unit> f13807j;

            /* JADX INFO: renamed from: b2.l0$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RelatedToLoggingLevelExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "view", "Lcom/adguard/android/storage/LogLevel;", "logLevel", "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;Lcom/adguard/android/storage/LogLevel;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11034a extends Lambda implements Function2<ConstructRTI, LogLevel, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Activity f13808e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11034a(Activity activity) {
                    super(2);
                    this.f13808e = activity;
                }

                /* JADX INFO: renamed from: a */
                public final void m15291a(ConstructRTI view, LogLevel logLevel) {
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(logLevel, "logLevel");
                    view.setMiddleTitle(RelatedToLoggingLevelExtensions.m15287a(logLevel).m27666c().intValue());
                    view.setCompoundButtonTalkback(RelatedToLoggingLevelExtensions.m15287a(logLevel).m27666c().intValue());
                    if (logLevel != LogLevel.Debug) {
                        view.setMiddleSummary(RelatedToLoggingLevelExtensions.m15287a(logLevel).m27667d().intValue());
                    } else {
                        view.setMiddleSummary(StringExtensions4.m40387a(this.f13808e, RelatedToLoggingLevelExtensions.m15287a(logLevel).m27667d().intValue(), ColorExtensions.m40367c(ColorExtensions.m40365a(this.f13808e, C7986b.f27271E), false)));
                    }
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(ConstructRTI constructRTI, LogLevel logLevel) {
                    m15291a(constructRTI, logLevel);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: b2.l0$b$a$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RelatedToLoggingLevelExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/android/storage/LogLevel;", "newLogLevel", "Ly4/b;", "dialog", "Le7/E;", "a", "(Lcom/adguard/android/storage/LogLevel;Ly4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11035b extends Lambda implements Function2<LogLevel, Dialog, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ LogLevel f13809e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Function1<LogLevel, Unit> f13810i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C11035b(LogLevel logLevel, Function1<? super LogLevel, Unit> function1) {
                    super(2);
                    this.f13809e = logLevel;
                    this.f13810i = function1;
                }

                /* JADX INFO: renamed from: a */
                public final void m15292a(LogLevel newLogLevel, Dialog dialog) {
                    Intrinsics3.m34267g(newLogLevel, "newLogLevel");
                    Intrinsics3.m34267g(dialog, "dialog");
                    if (newLogLevel == this.f13809e) {
                        return;
                    }
                    this.f13810i.invoke(newLogLevel);
                    dialog.dismiss();
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(LogLevel logLevel, Dialog dialog) {
                    m15292a(logLevel, dialog);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(LogLevel logLevel, Activity activity, Function1<? super LogLevel, Unit> function1) {
                super(1);
                this.f13805e = logLevel;
                this.f13806i = activity;
                this.f13807j = function1;
            }

            /* JADX INFO: renamed from: a */
            public final void m15290a(Recycler3<LogLevel> recycler) {
                Intrinsics3.m34267g(recycler, "$this$recycler");
                recycler.m1801f(_Collections.m28194Z0(LogLevel.getEntries()));
                recycler.m1800e(this.f13805e);
                recycler.m1798c(new C11034a(this.f13806i));
                recycler.m1799d(new C11035b(this.f13805e, this.f13807j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Recycler3<LogLevel> recycler3) {
                m15290a(recycler3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(LogLevel logLevel, Activity activity, Function1<? super LogLevel, Unit> function1) {
            super(1);
            this.f13802e = logLevel;
            this.f13803i = activity;
            this.f13804j = function1;
        }

        /* JADX INFO: renamed from: a */
        public final void m15289a(SingleChoiceDialogPackager<LogLevel> singleChoiceDialog) {
            Intrinsics3.m34267g(singleChoiceDialog, "$this$singleChoiceDialog");
            singleChoiceDialog.getTitle().m29804h(C7996l.f30430sh);
            singleChoiceDialog.m1356A(new a(this.f13802e, this.f13803i, this.f13804j));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SingleChoiceDialogPackager<LogLevel> singleChoiceDialogPackager) {
            m15289a(singleChoiceDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Tuples<Integer, Integer> m15287a(LogLevel logLevel) {
        Intrinsics3.m34267g(logLevel, "<this>");
        int i10 = a.f13801a[logLevel.ordinal()];
        if (i10 == 1) {
            return new Tuples<>(Integer.valueOf(C7996l.f30387rh), Integer.valueOf(C7996l.f30344qh));
        }
        if (i10 == 2) {
            return new Tuples<>(Integer.valueOf(C7996l.f30258oh), Integer.valueOf(C7996l.f30215nh));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: b */
    public static final void m15288b(RelatedToLoggingLevel relatedToLoggingLevel, Activity activity, LogLevel currentLogLevel, Function1<? super LogLevel, Unit> setLogLevel, View sourceView) {
        Intrinsics3.m34267g(relatedToLoggingLevel, "<this>");
        Intrinsics3.m34267g(activity, "activity");
        Intrinsics3.m34267g(currentLogLevel, "currentLogLevel");
        Intrinsics3.m34267g(setLogLevel, "setLogLevel");
        Intrinsics3.m34267g(sourceView, "sourceView");
        SingleChoiceDialogPackager2.m1359b(activity, "LogLevel default dialog", null, sourceView, new b(currentLogLevel, activity, setLogLevel), 4, null);
    }
}
