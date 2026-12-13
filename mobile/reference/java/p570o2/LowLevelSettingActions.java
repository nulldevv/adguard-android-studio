package p570o2;

import android.app.Activity;
import android.content.Context;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.core.internal.view.SupportMenu;
import androidx.core.text.HtmlCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.view.ConstructEditText;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import java.util.Arrays;
import java.util.List;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p025C4.MessageViewPackager;
import p025C4.SceneDialogPackager2;
import p025C4.SceneDialogPackager3;
import p026C5.C0280c;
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
import p139N8.StringNumberConversions;
import p225W4.ConstructLEITExtensions;
import p225W4.RequestFocusExtensions;
import p241Y0.PortRangesWriteResult;
import p241Y0.ProtectionSettingsManager;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7._Collections;
import p343g5.Navigation2;
import p407m3.SerialWorkExecutor2;
import p407m3.Threading;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p442p5.StartImage;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p528x3.CharSequenceExtensions3;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p539y4.SceneDialog;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: o2.O, reason: use source file name */
/* JADX INFO: compiled from: LowLevelSettingActions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0004IDJAB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0014\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\f\u0010\rJ?\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0014\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\u000e\u0010\rJK\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u001a\u0010\u0013\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0007¢\u0006\u0004\b\u0014\u0010\rJ3\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000b2\b\b\u0001\u0010\u000f\u001a\u00020\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000b2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJm\u0010'\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\t2$\u0010\"\u001a \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020!0 \u0012\u0004\u0012\u00020!0\u00072\f\u0010$\u001a\b\u0012\u0004\u0012\u00020!0#2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b'\u0010(Jk\u00101\u001a\u00020!\"\u0004\b\u0000\u0010)2\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\b\b\u0001\u0010+\u001a\u00020\u00042\b\b\u0001\u0010,\u001a\u00020\u00042\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00028\u00002\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\u0010\b\u0002\u00100\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010#¢\u0006\u0004\b1\u00102Jy\u0010=\u001a\u00020!\"\u0004\b\u0000\u0010)2\u0006\u00103\u001a\u00020\u00112\u0014\u00104\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00072\u0016\u00105\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00072\f\u00108\u001a\b\u0012\u0004\u0012\u000207062\u0006\u0010:\u001a\u0002092\u000e\u00100\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010#2\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b=\u0010>J\u001b\u0010A\u001a\u00020!*\u0002072\u0006\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\bA\u0010BR\u001b\u0010H\u001a\u00020C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G¨\u0006K"}, m34209d2 = {"Lo2/O;", "", "<init>", "()V", "", "inputLabel", "extendedMessage", "Lkotlin/Function1;", "", "", "isValidated", "Lo2/O$b;", IntegerTokenConverter.CONVERTER_KEY, "(ILjava/lang/Integer;Lkotlin/jvm/functions/Function1;)Lo2/O$b;", "g", "inputPlaceholder", "", "", "Lo2/O$e;", "write", "h", DateTokenConverter.CONVERTER_KEY, "(ILkotlin/jvm/functions/Function1;)Lo2/O$b;", "LY0/c;", "manager", "k", "(LY0/c;)Lo2/O$b;", "Lo2/z0;", "host", "privacyUrl", "initialUsageStatsPermission", "initialScheduleExactAlarmsPermission", "Lkotlin/Function2;", "Le7/E;", "readPermissions", "Lkotlin/Function0;", "enableDetection", "Landroid/view/View;", "sourceView", "n", "(Lo2/z0;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;Lt7/a;Landroid/view/View;)V", "T", "spec", "titleRes", "messageRes", "Lo2/O$a;", "notes", "inputValue", "onValueWritten", "m", "(Lo2/z0;Lo2/O$b;IILo2/O$a;Ljava/lang/Object;Landroid/view/View;Lt7/a;)V", "text", "stringToValue", "writeValidated", "LC5/c;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "inputHolder", "Ly4/b;", "dialog", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "l", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LC5/c;Ly4/b;Lt7/a;Landroid/content/Context;)V", "Lo2/O$c;", "inputType", "e", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lo2/O$c;)V", "Lm3/N;", "b", "Le7/g;", "f", "()Lm3/N;", "threading", "a", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LowLevelSettingActions {

    /* JADX INFO: renamed from: a */
    public static final LowLevelSettingActions f37827a = new LowLevelSettingActions();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Lazy5 threading;

    /* JADX INFO: renamed from: o2.O$a */
    /* JADX INFO: compiled from: LowLevelSettingActions.kt */
    @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u00142\u00020\u0001:\u0001\u000eBO\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\u001a\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rR%\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R%\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R+\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"Lo2/O$a;", "", "Lkotlin/Function1;", "Landroid/content/Context;", "", "note", "noteDialog", "Lkotlin/Function2;", "Ly4/b;", "Landroid/view/View;", "Landroid/text/method/LinkMovementMethod;", "noteMovementMethod", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "a", "Lkotlin/jvm/functions/Function1;", "b", "()Lkotlin/jvm/functions/Function1;", "c", "Lkotlin/jvm/functions/Function2;", DateTokenConverter.CONVERTER_KEY, "()Lkotlin/jvm/functions/Function2;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: e */
        public static final a f37830e = new a(null, null, null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Function1<Context, CharSequence> note;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Function1<Context, CharSequence> noteDialog;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Function2<Dialog, View, LinkMovementMethod> noteMovementMethod;

        /* JADX INFO: renamed from: o2.O$a$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: LowLevelSettingActions.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lo2/O$a$a;", "", "<init>", "()V", "Lo2/O$a;", "EMPTY", "Lo2/O$a;", "a", "()Lo2/O$a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class Companion {
            public Companion() {
            }

            /* JADX INFO: renamed from: a */
            public final a m35630a() {
                return a.f37830e;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super Context, ? extends CharSequence> function1, Function1<? super Context, ? extends CharSequence> function2, Function2<? super Dialog, ? super View, ? extends LinkMovementMethod> function3) {
            this.note = function1;
            this.noteDialog = function2;
            this.noteMovementMethod = function3;
        }

        /* JADX INFO: renamed from: b */
        public final Function1<Context, CharSequence> m35627b() {
            return this.note;
        }

        /* JADX INFO: renamed from: c */
        public final Function1<Context, CharSequence> m35628c() {
            return this.noteDialog;
        }

        /* JADX INFO: renamed from: d */
        public final Function2<Dialog, View, LinkMovementMethod> m35629d() {
            return this.noteMovementMethod;
        }
    }

    /* JADX INFO: renamed from: o2.O$c */
    /* JADX INFO: compiled from: LowLevelSettingActions.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m34209d2 = {"Lo2/O$c;", "", "<init>", "(Ljava/lang/String;I)V", "Number", "OneLine", "MultiLine", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum c {
        Number,
        OneLine,
        MultiLine;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<c> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: o2.O$d */
    /* JADX INFO: compiled from: LowLevelSettingActions.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f37841a;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.Number.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.OneLine.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c.MultiLine.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f37841a = iArr;
        }
    }

    /* JADX INFO: renamed from: o2.O$e */
    /* JADX INFO: compiled from: LowLevelSettingActions.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\n\u0018\u00002\u00020\u0001B!\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m34209d2 = {"Lo2/O$e;", "", "", "resId", "", "args", "<init>", "(ILjava/util/List;)V", "a", "I", "b", "()I", "Ljava/util/List;", "()Ljava/util/List;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class e {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int resId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final List<Object> args;

        public e(@StringRes int i10, List<? extends Object> args) {
            Intrinsics3.m34267g(args, "args");
            this.resId = i10;
            this.args = args;
        }

        /* JADX INFO: renamed from: a */
        public final List<Object> m35638a() {
            return this.args;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getResId() {
            return this.resId;
        }

        public /* synthetic */ e(int i10, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(i10, (i11 & 2) != 0 ? Collections4.m28624m() : list);
        }
    }

    /* JADX INFO: renamed from: o2.O$f */
    /* JADX INFO: compiled from: LowLevelSettingActions.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"", "it", "a", "(Ljava/lang/String;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<String, String> {

        /* JADX INFO: renamed from: e */
        public static final f f37844e = new f();

        public f() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str) {
            return str == null ? "" : str;
        }
    }

    /* JADX INFO: renamed from: o2.O$g */
    /* JADX INFO: compiled from: LowLevelSettingActions.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"", "it", "a", "(Ljava/lang/String;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<String, String> {

        /* JADX INFO: renamed from: e */
        public static final g f37845e = new g();

        public g() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return it;
        }
    }

    /* JADX INFO: renamed from: o2.O$h */
    /* JADX INFO: compiled from: LowLevelSettingActions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "value", "Lo2/O$e;", "a", "(Ljava/lang/String;)Lo2/O$e;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements Function1<String, e> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<String, Boolean> f37846e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(Function1<? super String, Boolean> function1) {
            super(1);
            this.f37846e = function1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final e invoke(String str) {
            Function1<String, Boolean> function1 = this.f37846e;
            if (str == null) {
                str = "";
            }
            boolean zBooleanValue = function1.invoke(str).booleanValue();
            List list = null;
            Object[] objArr = 0;
            if (zBooleanValue) {
                return null;
            }
            return new e(C7996l.f28866Ho, list, 2, objArr == true ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: o2.O$i */
    /* JADX INFO: compiled from: LowLevelSettingActions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(I)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements Function1<Integer, String> {

        /* JADX INFO: renamed from: e */
        public static final i f37847e = new i();

        public i() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final String m35643a(int i10) {
            return String.valueOf(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ String invoke(Integer num) {
            return m35643a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: o2.O$j */
    /* JADX INFO: compiled from: LowLevelSettingActions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements Function1<String, Integer> {

        /* JADX INFO: renamed from: e */
        public static final j f37848e = new j();

        public j() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return StringNumberConversions.m8974m(it);
        }
    }

    /* JADX INFO: renamed from: o2.O$k */
    /* JADX INFO: compiled from: LowLevelSettingActions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "value", "Lo2/O$e;", "a", "(Ljava/lang/Integer;)Lo2/O$e;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements Function1<Integer, e> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<Integer, Boolean> f37849e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(Function1<? super Integer, Boolean> function1) {
            super(1);
            this.f37849e = function1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final e invoke(Integer num) {
            List list = null;
            Object[] objArr = 0;
            if (this.f37849e.invoke(num).booleanValue()) {
                return null;
            }
            return new e(C7996l.f28993Kp, list, 2, objArr == true ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: o2.O$l */
    /* JADX INFO: compiled from: LowLevelSettingActions.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "", "it", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements Function1<List<? extends String>, String> {

        /* JADX INFO: renamed from: e */
        public static final l f37850e = new l();

        public l() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<String> it) {
            Intrinsics3.m34267g(it, "it");
            return _Collections.m28223u0(it, "\n", null, null, 0, null, null, 62, null);
        }
    }

    /* JADX INFO: renamed from: o2.O$m */
    /* JADX INFO: compiled from: LowLevelSettingActions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public static final m f37851e = new m();

        public m() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return CharSequenceExtensions3.m39811e(it, "\n", false, 2, null);
        }
    }

    /* JADX INFO: renamed from: o2.O$n */
    /* JADX INFO: compiled from: LowLevelSettingActions.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "it", "Lo2/O$e;", "a", "(Ljava/util/List;)Lo2/O$e;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class n extends Lambda implements Function1<List<? extends String>, e> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<List<String>, e> f37852e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public n(Function1<? super List<String>, e> function1) {
            super(1);
            this.f37852e = function1;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final e invoke(List<String> list) {
            Function1<List<String>, e> function1 = this.f37852e;
            if (list == null) {
                list = Collections4.m28624m();
            }
            return function1.invoke(list);
        }
    }

    /* JADX INFO: renamed from: o2.O$o */
    /* JADX INFO: compiled from: LowLevelSettingActions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(J)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class o extends Lambda implements Function1<Long, String> {

        /* JADX INFO: renamed from: e */
        public static final o f37853e = new o();

        public o() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final String m35649a(long j10) {
            return String.valueOf(j10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ String invoke(Long l10) {
            return m35649a(l10.longValue());
        }
    }

    /* JADX INFO: renamed from: o2.O$p */
    /* JADX INFO: compiled from: LowLevelSettingActions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/lang/Long;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class p extends Lambda implements Function1<String, Long> {

        /* JADX INFO: renamed from: e */
        public static final p f37854e = new p();

        public p() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return StringNumberConversions.m8976o(it);
        }
    }

    /* JADX INFO: renamed from: o2.O$q */
    /* JADX INFO: compiled from: LowLevelSettingActions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "value", "Lo2/O$e;", "a", "(Ljava/lang/Long;)Lo2/O$e;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class q extends Lambda implements Function1<Long, e> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<Long, Boolean> f37855e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public q(Function1<? super Long, Boolean> function1) {
            super(1);
            this.f37855e = function1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final e invoke(Long l10) {
            List list = null;
            Object[] objArr = 0;
            if (this.f37855e.invoke(l10).booleanValue()) {
                return null;
            }
            return new e(C7996l.f28993Kp, list, 2, objArr == true ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: o2.O$r */
    /* JADX INFO: compiled from: LowLevelSettingActions.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "value", "Lo2/O$e;", "a", "(Ljava/util/List;)Lo2/O$e;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class r extends Lambda implements Function1<List<? extends String>, e> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ProtectionSettingsManager f37856e;

        /* JADX INFO: renamed from: o2.O$r$a */
        /* JADX INFO: compiled from: LowLevelSettingActions.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f37857a;

            static {
                int[] iArr = new int[PortRangesWriteResult.values().length];
                try {
                    iArr[PortRangesWriteResult.IncorrectSyntax.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PortRangesWriteResult.ValueOutOfRange.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[PortRangesWriteResult.FirstPortGreater.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[PortRangesWriteResult.Written.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f37857a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(ProtectionSettingsManager protectionSettingsManager) {
            super(1);
            this.f37856e = protectionSettingsManager;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final e invoke(List<String> value) {
            e eVar;
            Intrinsics3.m34267g(value, "value");
            int i10 = a.f37857a[this.f37856e.mo13701Y8(value).ordinal()];
            int i11 = 2;
            List list = null;
            if (i10 == 1) {
                eVar = new e(C7996l.f29077Mp, null == true ? 1 : 0, i11, null == true ? 1 : 0);
            } else {
                if (i10 == 2) {
                    return new e(C7996l.f29119Np, Collections4.m28627p(0, Integer.valueOf(SupportMenu.USER_MASK)));
                }
                if (i10 != 3) {
                    if (i10 == 4) {
                        return null;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                eVar = new e(C7996l.f29035Lp, list, i11, null == true ? 1 : 0);
            }
            return eVar;
        }
    }

    /* JADX INFO: renamed from: o2.O$s */
    /* JADX INFO: compiled from: LowLevelSettingActions.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"T", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class s extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<T, e> f37858e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ T f37859i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC10177a<Unit> f37860j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Dialog f37861k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ C0280c<ConstructLEIT> f37862l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ Context f37863m;

        /* JADX INFO: renamed from: o2.O$s$a */
        /* JADX INFO: compiled from: LowLevelSettingActions.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"T", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ e f37864e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ InterfaceC10177a<Unit> f37865i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Dialog f37866j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ C0280c<ConstructLEIT> f37867k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Context f37868l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(e eVar, InterfaceC10177a<Unit> interfaceC10177a, Dialog dialog, C0280c<ConstructLEIT> c0280c, Context context) {
                super(0);
                this.f37864e = eVar;
                this.f37865i = interfaceC10177a;
                this.f37866j = dialog;
                this.f37867k = c0280c;
                this.f37868l = context;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                if (this.f37864e == null) {
                    InterfaceC10177a<Unit> interfaceC10177a = this.f37865i;
                    if (interfaceC10177a != null) {
                        interfaceC10177a.invoke();
                    }
                    this.f37866j.dismiss();
                    return;
                }
                ConstructLEIT constructLEITM1369a = this.f37867k.m1369a();
                if (constructLEITM1369a != null) {
                    Context context = this.f37868l;
                    int resId = this.f37864e.getResId();
                    Object[] array = this.f37864e.m35638a().toArray(new Object[0]);
                    String string = context.getString(resId, Arrays.copyOf(array, array.length));
                    Intrinsics3.m34266f(string, "getString(...)");
                    constructLEITM1369a.m24368z(string, 1);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public s(Function1<? super T, e> function1, T t10, InterfaceC10177a<Unit> interfaceC10177a, Dialog dialog, C0280c<ConstructLEIT> c0280c, Context context) {
            super(0);
            this.f37858e = function1;
            this.f37859i = t10;
            this.f37860j = interfaceC10177a;
            this.f37861k = dialog;
            this.f37862l = c0280c;
            this.f37863m = context;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            SerialWorkExecutor2.m34952a(LowLevelSettingActions.f37827a.m35618f().mo34953a(), new a(this.f37858e.invoke(this.f37859i), this.f37860j, this.f37861k, this.f37862l, this.f37863m));
        }
    }

    /* JADX INFO: renamed from: o2.O$t */
    /* JADX INFO: compiled from: LowLevelSettingActions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"T", "LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class t extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f37869e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f37870i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ EditDialogSpec<T> f37871j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ a f37872k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ T f37873l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ InterfaceC10177a<Unit> f37874m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Activity f37875n;

        /* JADX INFO: renamed from: o2.O$t$a */
        /* JADX INFO: compiled from: LowLevelSettingActions.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"T", "Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Context, CharSequence> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f37876e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i10) {
                super(1);
                this.f37876e = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Context context) {
                Intrinsics3.m34267g(context, "$this$null");
                String string = context.getString(this.f37876e);
                Intrinsics3.m34266f(string, "getString(...)");
                return string;
            }
        }

        /* JADX INFO: renamed from: o2.O$t$b */
        /* JADX INFO: compiled from: LowLevelSettingActions.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"T", "LC4/e;", "Ly4/b;", "Le7/E;", "a", "(LC4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<MessageViewPackager<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f37877e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ EditDialogSpec<T> f37878i;

            /* JADX INFO: renamed from: o2.O$t$b$a */
            /* JADX INFO: compiled from: LowLevelSettingActions.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"T", "Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Context, CharSequence> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ int f37879e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ EditDialogSpec<T> f37880i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(int i10, EditDialogSpec<T> editDialogSpec) {
                    super(1);
                    this.f37879e = i10;
                    this.f37880i = editDialogSpec;
                }

                /* JADX WARN: Code duplicated, block: B:6:0x002e  */
                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final CharSequence invoke(Context context) {
                    String str;
                    Intrinsics3.m34267g(context, "$this$null");
                    String string = context.getString(this.f37879e);
                    Integer extendedMessage = this.f37880i.getExtendedMessage();
                    if (extendedMessage != null) {
                        str = "\n" + context.getString(extendedMessage.intValue());
                        if (str == null) {
                            str = "";
                        }
                    } else {
                        str = "";
                    }
                    return string + str;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i10, EditDialogSpec<T> editDialogSpec) {
                super(1);
                this.f37877e = i10;
                this.f37878i = editDialogSpec;
            }

            /* JADX INFO: renamed from: a */
            public final void m35655a(MessageViewPackager<Dialog> invoke) {
                Intrinsics3.m34267g(invoke, "$this$invoke");
                invoke.m1314i(true);
                invoke.getText().m29806j(new a(this.f37877e, this.f37878i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MessageViewPackager<Dialog> messageViewPackager) {
                m35655a(messageViewPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: o2.O$t$c */
        /* JADX INFO: compiled from: LowLevelSettingActions.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"T", "LD4/s;", "Ly4/b;", "Le7/E;", "b", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ a f37881e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C0280c<ConstructLEIT> f37882i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ EditDialogSpec<T> f37883j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ T f37884k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ InterfaceC10177a<Unit> f37885l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Activity f37886m;

            /* JADX INFO: renamed from: o2.O$t$c$a */
            /* JADX INFO: compiled from: LowLevelSettingActions.kt */
            @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"T", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ C0280c<ConstructLEIT> f37887e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ EditDialogSpec<T> f37888i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Dialog f37889j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ InterfaceC10177a<Unit> f37890k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ Activity f37891l;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(C0280c<ConstructLEIT> c0280c, EditDialogSpec<T> editDialogSpec, Dialog dialog, InterfaceC10177a<Unit> interfaceC10177a, Activity activity) {
                    super(0);
                    this.f37887e = c0280c;
                    this.f37888i = editDialogSpec;
                    this.f37889j = dialog;
                    this.f37890k = interfaceC10177a;
                    this.f37891l = activity;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    String trimmedText;
                    ConstructLEIT constructLEITM1369a = this.f37887e.m1369a();
                    if (constructLEITM1369a == null || (trimmedText = constructLEITM1369a.getTrimmedText()) == null) {
                        trimmedText = "";
                    }
                    LowLevelSettingActions.f37827a.m35623l(trimmedText, this.f37888i.m35635e(), this.f37888i.m35637g(), this.f37887e, this.f37889j, this.f37890k, this.f37891l);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(a aVar, C0280c<ConstructLEIT> c0280c, EditDialogSpec<T> editDialogSpec, T t10, InterfaceC10177a<Unit> interfaceC10177a, Activity activity) {
                super(1);
                this.f37881e = aVar;
                this.f37882i = c0280c;
                this.f37883j = editDialogSpec;
                this.f37884k = t10;
                this.f37885l = interfaceC10177a;
                this.f37886m = activity;
            }

            /* JADX INFO: renamed from: c */
            public static final void m35658c(a notes, C0280c inputHolder, EditDialogSpec spec, Object obj, InterfaceC10177a interfaceC10177a, Activity activity, View view, Dialog dialog) {
                CharSequence charSequenceInvoke;
                Intrinsics3.m34267g(notes, "$notes");
                Intrinsics3.m34267g(inputHolder, "$inputHolder");
                Intrinsics3.m34267g(spec, "$spec");
                Intrinsics3.m34267g(activity, "$activity");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "dialog");
                TextView textView = (TextView) view.findViewById(C7990f.f27625F9);
                if (textView != null) {
                    if (notes.m35629d() != null) {
                        Function1<Context, CharSequence> function1M35628c = notes.m35628c();
                        if (function1M35628c != null) {
                            Context context = view.getContext();
                            Intrinsics3.m34266f(context, "getContext(...)");
                            charSequenceInvoke = function1M35628c.invoke(context);
                        } else {
                            charSequenceInvoke = null;
                        }
                        textView.setText(charSequenceInvoke);
                        textView.setMovementMethod(notes.m35629d().mo40893invoke(dialog, textView));
                        textView.setVisibility(0);
                    } else if (notes.m35627b() != null) {
                        Function1<Context, CharSequence> function1M35627b = notes.m35627b();
                        Context context2 = view.getContext();
                        Intrinsics3.m34266f(context2, "getContext(...)");
                        textView.setText(function1M35627b.invoke(context2));
                        textView.setVisibility(0);
                    }
                }
                ConstructLEIT constructLEIT = (ConstructLEIT) view.findViewById(C7990f.f27888d6);
                if (constructLEIT != null) {
                    inputHolder.m1370b(constructLEIT);
                    Unit unit = Unit.f31232a;
                    String string = view.getContext().getString(spec.getInputLabel());
                    Intrinsics3.m34266f(string, "getString(...)");
                    constructLEIT.setLabelText(string);
                    Integer inputPlaceholder = spec.getInputPlaceholder();
                    if (inputPlaceholder != null) {
                        String string2 = view.getContext().getString(inputPlaceholder.intValue());
                        Intrinsics3.m34266f(string2, "getString(...)");
                        constructLEIT.setHint(string2);
                    }
                    constructLEIT.setText((CharSequence) spec.m35636f().invoke(obj));
                    LowLevelSettingActions.f37827a.m35617e(constructLEIT, spec.getInputType());
                    ConstructEditText editTextView = constructLEIT.getEditTextView();
                    if (editTextView != null) {
                        RequestFocusExtensions.m13011g(editTextView, 0L, true, 1, null);
                    }
                    ConstructLEITExtensions.m12992b(constructLEIT, new a(inputHolder, spec, dialog, interfaceC10177a, activity));
                    constructLEIT.setEndImageTalkback(C7996l.f30325q4);
                }
            }

            /* JADX INFO: renamed from: b */
            public final void m35659b(ViewConfiguration3<Dialog> customView) {
                Intrinsics3.m34267g(customView, "$this$customView");
                customView.m1808c(true);
                final a aVar = this.f37881e;
                final C0280c<ConstructLEIT> c0280c = this.f37882i;
                final EditDialogSpec<T> editDialogSpec = this.f37883j;
                final T t10 = this.f37884k;
                final InterfaceC10177a<Unit> interfaceC10177a = this.f37885l;
                final Activity activity = this.f37886m;
                customView.m1806a(new ViewConfiguration() { // from class: o2.P
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        LowLevelSettingActions.t.c.m35658c(aVar, c0280c, editDialogSpec, t10, interfaceC10177a, activity, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m35659b(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: o2.O$t$d */
        /* JADX INFO: compiled from: LowLevelSettingActions.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"T", "LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C0280c<ConstructLEIT> f37892e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ EditDialogSpec<T> f37893i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC10177a<Unit> f37894j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Activity f37895k;

            /* JADX INFO: renamed from: o2.O$t$d$a */
            /* JADX INFO: compiled from: LowLevelSettingActions.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"T", "LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ C0280c<ConstructLEIT> f37896e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ EditDialogSpec<T> f37897i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ InterfaceC10177a<Unit> f37898j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Activity f37899k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(C0280c<ConstructLEIT> c0280c, EditDialogSpec<T> editDialogSpec, InterfaceC10177a<Unit> interfaceC10177a, Activity activity) {
                    super(1);
                    this.f37896e = c0280c;
                    this.f37897i = editDialogSpec;
                    this.f37898j = interfaceC10177a;
                    this.f37899k = activity;
                }

                /* JADX INFO: renamed from: c */
                public static final void m35662c(C0280c inputHolder, EditDialogSpec spec, InterfaceC10177a interfaceC10177a, Activity activity, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    String trimmedText;
                    Intrinsics3.m34267g(inputHolder, "$inputHolder");
                    Intrinsics3.m34267g(spec, "$spec");
                    Intrinsics3.m34267g(activity, "$activity");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    ConstructLEIT constructLEIT = (ConstructLEIT) inputHolder.m1369a();
                    if (constructLEIT == null || (trimmedText = constructLEIT.getTrimmedText()) == null) {
                        trimmedText = "";
                    }
                    LowLevelSettingActions.f37827a.m35623l(trimmedText, spec.m35635e(), spec.m35637g(), inputHolder, dialog, interfaceC10177a, activity);
                }

                /* JADX INFO: renamed from: b */
                public final void m35663b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f29494Wm);
                    final C0280c<ConstructLEIT> c0280c = this.f37896e;
                    final EditDialogSpec<T> editDialogSpec = this.f37897i;
                    final InterfaceC10177a<Unit> interfaceC10177a = this.f37898j;
                    final Activity activity = this.f37899k;
                    positive.m1757e(new DialogInterface.b() { // from class: o2.Q
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            LowLevelSettingActions.t.d.a.m35662c(c0280c, editDialogSpec, interfaceC10177a, activity, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m35663b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(C0280c<ConstructLEIT> c0280c, EditDialogSpec<T> editDialogSpec, InterfaceC10177a<Unit> interfaceC10177a, Activity activity) {
                super(1);
                this.f37892e = c0280c;
                this.f37893i = editDialogSpec;
                this.f37894j = interfaceC10177a;
                this.f37895k = activity;
            }

            /* JADX INFO: renamed from: a */
            public final void m35660a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1773u(true);
                buttons.m1771q(new a(this.f37892e, this.f37893i, this.f37894j, this.f37895k));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m35660a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(int i10, int i11, EditDialogSpec<T> editDialogSpec, a aVar, T t10, InterfaceC10177a<Unit> interfaceC10177a, Activity activity) {
            super(1);
            this.f37869e = i10;
            this.f37870i = i11;
            this.f37871j = editDialogSpec;
            this.f37872k = aVar;
            this.f37873l = t10;
            this.f37874m = interfaceC10177a;
            this.f37875n = activity;
        }

        /* JADX INFO: renamed from: a */
        public final void m35653a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29806j(new a(this.f37869e));
            defaultDialog.m1281o().m1318j(new b(this.f37870i, this.f37871j));
            C0280c c0280c = new C0280c(null, 1, null);
            defaultDialog.m1298C(C7991g.f28232P3, new c(this.f37872k, c0280c, this.f37871j, this.f37873l, this.f37874m, this.f37875n));
            defaultDialog.m1296A(new d(c0280c, this.f37871j, this.f37874m, this.f37875n));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m35653a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.O$u */
    /* JADX INFO: compiled from: LowLevelSettingActions.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/h;", "Le7/E;", "b", "(LC4/h;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class u extends Lambda implements Function1<SceneDialogPackager2, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ boolean f37900e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f37901i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Function1<Function2<? super Boolean, ? super Boolean, Unit>, Unit> f37902j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ InterfaceC10177a<Unit> f37903k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ String f37904l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ Activity f37905m;

        /* JADX INFO: renamed from: o2.O$u$a */
        /* JADX INFO: compiled from: LowLevelSettingActions.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "usageStatsPermission", "scheduleExactAlarmsPermission", "Le7/E;", "a", "(ZZ)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function2<Boolean, Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref f37906e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref f37907i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref f37908j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ SceneDialog f37909k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ int f37910l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ InterfaceC10177a<Unit> f37911m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ int f37912n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ int f37913o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Ref ref, Ref ref2, Ref ref3, SceneDialog sceneDialog, int i10, InterfaceC10177a<Unit> interfaceC10177a, int i11, int i12) {
                super(2);
                this.f37906e = ref;
                this.f37907i = ref2;
                this.f37908j = ref3;
                this.f37909k = sceneDialog;
                this.f37910l = i10;
                this.f37911m = interfaceC10177a;
                this.f37912n = i11;
                this.f37913o = i12;
            }

            /* JADX INFO: renamed from: a */
            public final void m35667a(boolean z9, boolean z10) {
                Ref ref = this.f37906e;
                ref.f36704e = z9;
                this.f37907i.f36704e = z10;
                if (!this.f37908j.f36704e) {
                    this.f37909k.mo23881e(this.f37910l);
                    return;
                }
                boolean z11 = ref.f36704e;
                if (!z11 || !z10) {
                    this.f37909k.mo23881e(z11 ? this.f37912n : this.f37913o);
                } else {
                    this.f37911m.invoke();
                    this.f37909k.dismiss();
                }
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(Boolean bool, Boolean bool2) {
                m35667a(bool.booleanValue(), bool2.booleanValue());
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: o2.O$u$b */
        /* JADX INFO: compiled from: LowLevelSettingActions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f37914e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref f37915i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref f37916j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Ref f37917k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ int f37918l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ int f37919m;

            /* JADX INFO: renamed from: o2.O$u$b$a */
            /* JADX INFO: compiled from: LowLevelSettingActions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Context, CharSequence> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ String f37920e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(String str) {
                    super(1);
                    this.f37920e = str;
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final CharSequence invoke(Context context) {
                    Intrinsics3.m34267g(context, "$this$null");
                    int i10 = C7996l.f28695Do;
                    Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[]{this.f37920e}, 1)), 63);
                    return spannedFromHtml == null ? "" : spannedFromHtml;
                }
            }

            /* JADX INFO: renamed from: o2.O$u$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: LowLevelSettingActions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/e;", "Le7/E;", "b", "(LE4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11620b extends Lambda implements Function1<ActViewConfiguration2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref f37921e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Ref f37922i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11620b(Ref ref, Ref ref2) {
                    super(1);
                    this.f37921e = ref;
                    this.f37922i = ref2;
                }

                /* JADX INFO: renamed from: c */
                public static final void m35671c(Ref hasUsageStatsPermission, Ref hasScheduleExactAlarmsPermission, View view, SceneDialog sceneDialog) {
                    Intrinsics3.m34267g(hasUsageStatsPermission, "$hasUsageStatsPermission");
                    Intrinsics3.m34267g(hasScheduleExactAlarmsPermission, "$hasScheduleExactAlarmsPermission");
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 1>");
                    ConstructITI constructITI = (ConstructITI) view.findViewById(C7990f.f27894e1);
                    constructITI.setStartIconCustomEnabled(Boolean.valueOf(hasUsageStatsPermission.f36704e));
                    Intrinsics3.m34264d(constructITI);
                    StartImage.a.m37260a(constructITI, hasUsageStatsPermission.f36704e ? C7989e.f27363K0 : C7989e.f27373M0, false, 2, null);
                    ConstructITI constructITI2 = (ConstructITI) view.findViewById(C7990f.f27726P0);
                    constructITI2.setStartIconCustomEnabled(Boolean.valueOf(hasScheduleExactAlarmsPermission.f36704e));
                    Intrinsics3.m34264d(constructITI2);
                    StartImage.a.m37260a(constructITI2, hasScheduleExactAlarmsPermission.f36704e ? C7989e.f27363K0 : C7989e.f27373M0, false, 2, null);
                }

                /* JADX INFO: renamed from: b */
                public final void m35672b(ActViewConfiguration2 customView) {
                    Intrinsics3.m34267g(customView, "$this$customView");
                    final Ref ref = this.f37921e;
                    final Ref ref2 = this.f37922i;
                    customView.m2894a(new ActViewConfiguration3() { // from class: o2.T
                        @Override // p045E4.ActViewConfiguration3
                        /* JADX INFO: renamed from: a */
                        public final void mo2897a(View view, SceneDialog sceneDialog) {
                            LowLevelSettingActions.u.b.C11620b.m35671c(ref, ref2, view, sceneDialog);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActViewConfiguration2 actViewConfiguration2) {
                    m35672b(actViewConfiguration2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: o2.O$u$b$c */
            /* JADX INFO: compiled from: LowLevelSettingActions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class c extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref f37923e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Ref f37924i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ int f37925j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ int f37926k;

                /* JADX INFO: renamed from: o2.O$u$b$c$a */
                /* JADX INFO: compiled from: LowLevelSettingActions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Ref f37927e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ Ref f37928i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ int f37929j;

                    /* JADX INFO: renamed from: k */
                    public final /* synthetic */ int f37930k;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public a(Ref ref, Ref ref2, int i10, int i11) {
                        super(1);
                        this.f37927e = ref;
                        this.f37928i = ref2;
                        this.f37929j = i10;
                        this.f37930k = i11;
                    }

                    /* JADX INFO: renamed from: c */
                    public static final void m35675c(Ref started, Ref hasUsageStatsPermission, int i10, int i11, SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(started, "$started");
                        Intrinsics3.m34267g(hasUsageStatsPermission, "$hasUsageStatsPermission");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        started.f36704e = true;
                        if (!hasUsageStatsPermission.f36704e) {
                            i10 = i11;
                        }
                        dialog.mo23881e(i10);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m35676b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f30670y5);
                        final Ref ref = this.f37927e;
                        final Ref ref2 = this.f37928i;
                        final int i10 = this.f37929j;
                        final int i11 = this.f37930k;
                        positive.m2910d(new DialogInterface.b() { // from class: o2.U
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                LowLevelSettingActions.u.b.c.a.m35675c(ref, ref2, i10, i11, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m35676b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(Ref ref, Ref ref2, int i10, int i11) {
                    super(1);
                    this.f37923e = ref;
                    this.f37924i = ref2;
                    this.f37925j = i10;
                    this.f37926k = i11;
                }

                /* JADX INFO: renamed from: a */
                public final void m35673a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(new a(this.f37923e, this.f37924i, this.f37925j, this.f37926k));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m35673a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, Ref ref, Ref ref2, Ref ref3, int i10, int i11) {
                super(1);
                this.f37914e = str;
                this.f37915i = ref;
                this.f37916j = ref2;
                this.f37917k = ref3;
                this.f37918l = i10;
                this.f37919m = i11;
            }

            /* JADX INFO: renamed from: a */
            public final void m35668a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.m3172k(C7991g.f28252T);
                defaultAct.getTitle().m29804h(C7996l.f28738Eo);
                defaultAct.m3169h().m1317i(new a(this.f37914e));
                defaultAct.m3166e(C7991g.f28412q5, new C11620b(this.f37915i, this.f37916j));
                defaultAct.m3165d(new c(this.f37917k, this.f37915i, this.f37918l, this.f37919m));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m35668a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: o2.O$u$c */
        /* JADX INFO: compiled from: LowLevelSettingActions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Activity f37931e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f37932i;

            /* JADX INFO: renamed from: o2.O$u$c$a */
            /* JADX INFO: compiled from: LowLevelSettingActions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Activity f37933e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ int f37934i;

                /* JADX INFO: renamed from: o2.O$u$c$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: LowLevelSettingActions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11621a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Activity f37935e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ int f37936i;

                    /* JADX INFO: renamed from: o2.O$u$c$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: LowLevelSettingActions.kt */
                    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11622a extends Lambda implements InterfaceC10177a<Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ SceneDialog f37937e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ int f37938i;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11622a(SceneDialog sceneDialog, int i10) {
                            super(0);
                            this.f37937e = sceneDialog;
                            this.f37938i = i10;
                        }

                        @Override // p488t7.InterfaceC10177a
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f31232a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            this.f37937e.mo23881e(this.f37938i);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11621a(Activity activity, int i10) {
                        super(1);
                        this.f37935e = activity;
                        this.f37936i = i10;
                    }

                    /* JADX INFO: renamed from: c */
                    public static final void m35680c(Activity activity, int i10, SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(activity, "$activity");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        Navigation2.m29031t(Navigation2.f32346a, activity, new C11622a(dialog, i10), null, 4, null);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m35681b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f28566Ao);
                        final Activity activity = this.f37935e;
                        final int i10 = this.f37936i;
                        positive.m2910d(new DialogInterface.b() { // from class: o2.V
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                LowLevelSettingActions.u.c.a.C11621a.m35680c(activity, i10, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m35681b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(Activity activity, int i10) {
                    super(1);
                    this.f37933e = activity;
                    this.f37934i = i10;
                }

                /* JADX INFO: renamed from: a */
                public final void m35678a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(new C11621a(this.f37933e, this.f37934i));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m35678a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Activity activity, int i10) {
                super(1);
                this.f37931e = activity;
                this.f37932i = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m35677a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.m3172k(C7991g.f28252T);
                defaultAct.getTitle().m29804h(C7996l.f28652Co);
                defaultAct.m3169h().m1315g(C7996l.f28609Bo);
                defaultAct.m3165d(new a(this.f37931e, this.f37932i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m35677a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: o2.O$u$d */
        /* JADX INFO: compiled from: LowLevelSettingActions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Activity f37939e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f37940i;

            /* JADX INFO: renamed from: o2.O$u$d$a */
            /* JADX INFO: compiled from: LowLevelSettingActions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Activity f37941e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ int f37942i;

                /* JADX INFO: renamed from: o2.O$u$d$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: LowLevelSettingActions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11623a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Activity f37943e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ int f37944i;

                    /* JADX INFO: renamed from: o2.O$u$d$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: LowLevelSettingActions.kt */
                    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11624a extends Lambda implements InterfaceC10177a<Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ SceneDialog f37945e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ int f37946i;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11624a(SceneDialog sceneDialog, int i10) {
                            super(0);
                            this.f37945e = sceneDialog;
                            this.f37946i = i10;
                        }

                        @Override // p488t7.InterfaceC10177a
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f31232a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            this.f37945e.mo23881e(this.f37946i);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11623a(Activity activity, int i10) {
                        super(1);
                        this.f37943e = activity;
                        this.f37944i = i10;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: c */
                    public static final void m35685c(Activity activity, int i10, SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(activity, "$activity");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        Navigation2.m29029i(Navigation2.f32346a, activity, new C11624a(dialog, i10), null, 4, null);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m35686b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f30652xo);
                        final Activity activity = this.f37943e;
                        final int i10 = this.f37944i;
                        positive.m2910d(new DialogInterface.b() { // from class: o2.W
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                LowLevelSettingActions.u.d.a.C11623a.m35685c(activity, i10, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m35686b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(Activity activity, int i10) {
                    super(1);
                    this.f37941e = activity;
                    this.f37942i = i10;
                }

                /* JADX INFO: renamed from: a */
                public final void m35683a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(new C11623a(this.f37941e, this.f37942i));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m35683a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(Activity activity, int i10) {
                super(1);
                this.f37939e = activity;
                this.f37940i = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m35682a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.m3172k(C7991g.f28252T);
                defaultAct.getTitle().m29804h(C7996l.f30738zo);
                defaultAct.m3169h().m1315g(C7996l.f30695yo);
                defaultAct.m3165d(new a(this.f37939e, this.f37940i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m35682a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: o2.O$u$e */
        /* JADX INFO: compiled from: LowLevelSettingActions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class e extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public static final e f37947e = new e();

            /* JADX INFO: renamed from: o2.O$u$e$a */
            /* JADX INFO: compiled from: LowLevelSettingActions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f37948e = new a();

                /* JADX INFO: renamed from: o2.O$u$e$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: LowLevelSettingActions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11625a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final C11625a f37949e = new C11625a();

                    public C11625a() {
                        super(1);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: c */
                    public static final void m35690c(SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        dialog.dismiss();
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m35691b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f28824Go);
                        positive.m2910d(new DialogInterface.b() { // from class: o2.X
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                LowLevelSettingActions.u.e.a.C11625a.m35690c((SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m35691b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m35688a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(C11625a.f37949e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m35688a(actButtons);
                    return Unit.f31232a;
                }
            }

            public e() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m35687a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.m3172k(C7991g.f28246S);
                defaultAct.getTitle().m29804h(C7996l.f29355TE);
                defaultAct.m3169h().m1315g(C7996l.f30609wo);
                defaultAct.m3165d(a.f37948e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m35687a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: o2.O$u$f */
        /* JADX INFO: compiled from: LowLevelSettingActions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class f extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public static final f f37950e = new f();

            /* JADX INFO: renamed from: o2.O$u$f$a */
            /* JADX INFO: compiled from: LowLevelSettingActions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f37951e = new a();

                /* JADX INFO: renamed from: o2.O$u$f$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: LowLevelSettingActions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11626a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final C11626a f37952e = new C11626a();

                    public C11626a() {
                        super(1);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: c */
                    public static final void m35695c(SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        dialog.dismiss();
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m35696b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f28824Go);
                        positive.m2910d(new DialogInterface.b() { // from class: o2.Y
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                LowLevelSettingActions.u.f.a.C11626a.m35695c((SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m35696b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m35693a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(C11626a.f37952e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m35693a(actButtons);
                    return Unit.f31232a;
                }
            }

            public f() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m35692a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.m3172k(C7991g.f28433t5);
                defaultAct.getTitle().m29804h(C7996l.f30523uo);
                defaultAct.m3169h().m1315g(C7996l.f30609wo);
                defaultAct.m3165d(a.f37951e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m35692a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public u(boolean z9, boolean z10, Function1<? super Function2<? super Boolean, ? super Boolean, Unit>, Unit> function1, InterfaceC10177a<Unit> interfaceC10177a, String str, Activity activity) {
            super(1);
            this.f37900e = z9;
            this.f37901i = z10;
            this.f37902j = function1;
            this.f37903k = interfaceC10177a;
            this.f37904l = str;
            this.f37905m = activity;
        }

        /* JADX INFO: renamed from: c */
        public static final void m35665c(Function1 readPermissions, Ref hasUsageStatsPermission, Ref hasScheduleExactAlarmsPermission, Ref started, int i10, InterfaceC10177a enableDetection, int i11, int i12, SceneDialog it) {
            Intrinsics3.m34267g(readPermissions, "$readPermissions");
            Intrinsics3.m34267g(hasUsageStatsPermission, "$hasUsageStatsPermission");
            Intrinsics3.m34267g(hasScheduleExactAlarmsPermission, "$hasScheduleExactAlarmsPermission");
            Intrinsics3.m34267g(started, "$started");
            Intrinsics3.m34267g(enableDetection, "$enableDetection");
            Intrinsics3.m34267g(it, "it");
            readPermissions.invoke(new a(hasUsageStatsPermission, hasScheduleExactAlarmsPermission, started, it, i10, enableDetection, i11, i12));
        }

        /* JADX INFO: renamed from: b */
        public final void m35666b(SceneDialogPackager2 sceneDialog) {
            Intrinsics3.m34267g(sceneDialog, "$this$sceneDialog");
            final int iM1333e = sceneDialog.m1333e();
            final int iM1333e2 = sceneDialog.m1333e();
            final int iM1333e3 = sceneDialog.m1333e();
            int iM1333e4 = sceneDialog.m1333e();
            int iM1333e5 = sceneDialog.m1333e();
            final Ref ref = new Ref();
            final Ref ref2 = new Ref();
            ref2.f36704e = this.f37900e;
            final Ref ref3 = new Ref();
            ref3.f36704e = this.f37901i;
            final Function1<Function2<? super Boolean, ? super Boolean, Unit>, Unit> function1 = this.f37902j;
            final InterfaceC10177a<Unit> interfaceC10177a = this.f37903k;
            sceneDialog.m1337i(new DialogInterface.f() { // from class: o2.S
                @Override // p539y4.DialogInterface.f
                /* JADX INFO: renamed from: a */
                public final void mo700a(DialogInterface dialogInterface) {
                    LowLevelSettingActions.u.m35665c(function1, ref2, ref3, ref, iM1333e, interfaceC10177a, iM1333e3, iM1333e2, (SceneDialog) dialogInterface);
                }
            });
            sceneDialog.m1329a(iM1333e, "Give us permission to detect Samsung Pay", new b(this.f37904l, ref2, ref3, ref, iM1333e3, iM1333e2));
            sceneDialog.m1329a(iM1333e2, "Allow AdGuard access to app usage stats", new c(this.f37905m, iM1333e4));
            sceneDialog.m1329a(iM1333e3, "Allow AdGuard access to set alarms and reminders", new d(this.f37905m, iM1333e5));
            sceneDialog.m1329a(iM1333e4, "Failed to access app usage settings", e.f37947e);
            sceneDialog.m1329a(iM1333e5, "Failed to access schedule exact alarms settings", f.f37950e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SceneDialogPackager2 sceneDialogPackager2) {
            m35666b(sceneDialogPackager2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.O$v */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class v extends Lambda implements InterfaceC10177a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f37953e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(String str) {
            super(0);
            this.f37953e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.N] */
        @Override // p488t7.InterfaceC10177a
        public final Threading invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Threading.class), this.f37953e);
        }
    }

    static {
        DI di = DI.f41138a;
        threading = LazyJVM.m27662b(new v(null));
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ EditDialogSpec m35614j(LowLevelSettingActions lowLevelSettingActions, int i10, Integer num, Function1 function1, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            num = null;
        }
        return lowLevelSettingActions.m35621i(i10, num, function1);
    }

    /* JADX INFO: renamed from: d */
    public final EditDialogSpec<String> m35616d(@StringRes int inputPlaceholder, Function1<? super String, Boolean> isValidated) {
        Intrinsics3.m34267g(isValidated, "isValidated");
        return new EditDialogSpec<>(c.OneLine, C7996l.f29749cn, Integer.valueOf(inputPlaceholder), null, f.f37844e, g.f37845e, new h(isValidated), 8, null);
    }

    /* JADX INFO: renamed from: e */
    public final void m35617e(ConstructLEIT constructLEIT, c cVar) {
        int i10 = d.f37841a[cVar.ordinal()];
        if (i10 == 1) {
            constructLEIT.setInputType(2);
            constructLEIT.setSingleLine(true);
        } else if (i10 == 2) {
            constructLEIT.setInputType(1);
            constructLEIT.setSingleLine(true);
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            constructLEIT.setInputType(131073);
            ConstructLEITExtensions.m12993c(constructLEIT);
            constructLEIT.setSingleLine(false);
        }
    }

    /* JADX INFO: renamed from: f */
    public final Threading m35618f() {
        return (Threading) threading.getValue();
    }

    /* JADX INFO: renamed from: g */
    public final EditDialogSpec<Integer> m35619g(@StringRes int inputLabel, @StringRes Integer extendedMessage, Function1<? super Integer, Boolean> isValidated) {
        Intrinsics3.m34267g(isValidated, "isValidated");
        return new EditDialogSpec<>(c.Number, inputLabel, null, extendedMessage, i.f37847e, j.f37848e, new k(isValidated), 4, null);
    }

    /* JADX INFO: renamed from: h */
    public final EditDialogSpec<List<String>> m35620h(@StringRes int inputLabel, @StringRes Integer inputPlaceholder, Function1<? super List<String>, e> write) {
        Intrinsics3.m34267g(write, "write");
        return new EditDialogSpec<>(c.MultiLine, inputLabel, inputPlaceholder, null, l.f37850e, m.f37851e, new n(write), 8, null);
    }

    /* JADX INFO: renamed from: i */
    public final EditDialogSpec<Long> m35621i(@StringRes int inputLabel, @StringRes Integer extendedMessage, Function1<? super Long, Boolean> isValidated) {
        Intrinsics3.m34267g(isValidated, "isValidated");
        return new EditDialogSpec<>(c.Number, inputLabel, null, extendedMessage, o.f37853e, p.f37854e, new q(isValidated), 4, null);
    }

    /* JADX INFO: renamed from: k */
    public final EditDialogSpec<List<String>> m35622k(ProtectionSettingsManager manager) {
        Intrinsics3.m34267g(manager, "manager");
        return m35620h(C7996l.f30049jn, Integer.valueOf(C7996l.f30092kn), new r(manager));
    }

    /* JADX INFO: renamed from: l */
    public final <T> void m35623l(String text, Function1<? super String, ? extends T> stringToValue, Function1<? super T, e> writeValidated, C0280c<ConstructLEIT> inputHolder, Dialog dialog, InterfaceC10177a<Unit> onValueWritten, Context context) {
        OutcomeDelivery2.f38448a.m36043b().mo34931d(new s(writeValidated, stringToValue.invoke(text), onValueWritten, dialog, inputHolder, context));
    }

    /* JADX INFO: renamed from: m */
    public final <T> void m35624m(SettingHost host, EditDialogSpec<T> spec, @StringRes int titleRes, @StringRes int messageRes, a notes, T inputValue, View sourceView, InterfaceC10177a<Unit> onValueWritten) {
        View viewMo36147i;
        Intrinsics3.m34267g(host, "host");
        Intrinsics3.m34267g(spec, "spec");
        Intrinsics3.m34267g(notes, "notes");
        Activity activityMo36149k = host.mo36149k();
        if (activityMo36149k == null || (viewMo36147i = host.mo36147i()) == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activityMo36149k, "Low-Level settings dialog with editable view", null, sourceView == null ? viewMo36147i : sourceView, new t(titleRes, messageRes, spec, notes, inputValue, onValueWritten, activityMo36149k), 4, null);
    }

    /* JADX INFO: renamed from: n */
    public final void m35625n(SettingHost host, String privacyUrl, boolean initialUsageStatsPermission, boolean initialScheduleExactAlarmsPermission, Function1<? super Function2<? super Boolean, ? super Boolean, Unit>, Unit> readPermissions, InterfaceC10177a<Unit> enableDetection, View sourceView) {
        View viewMo36147i;
        Intrinsics3.m34267g(host, "host");
        Intrinsics3.m34267g(privacyUrl, "privacyUrl");
        Intrinsics3.m34267g(readPermissions, "readPermissions");
        Intrinsics3.m34267g(enableDetection, "enableDetection");
        Activity activityMo36149k = host.mo36149k();
        if (activityMo36149k == null || (viewMo36147i = host.mo36147i()) == null) {
            return;
        }
        SceneDialogPackager3.m1345b(activityMo36149k, "Show permission dialog for Samsung Pay detection", null, sourceView == null ? viewMo36147i : sourceView, new u(initialUsageStatsPermission, initialScheduleExactAlarmsPermission, readPermissions, enableDetection, privacyUrl, activityMo36149k), 4, null);
    }

    /* JADX INFO: renamed from: o2.O$b, reason: from toString */
    /* JADX INFO: compiled from: LowLevelSettingActions.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002Bs\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\t\u0012\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\t\u0012\u0016\u0010\u000e\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0006\u0012\u0004\u0018\u00010\r0\t¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u0014R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010 \u001a\u0004\b\u0019\u0010!R#\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R%\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\t8\u0006¢\u0006\f\n\u0004\b$\u0010#\u001a\u0004\b\"\u0010%R'\u0010\u000e\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0006\u0012\u0004\u0018\u00010\r0\t8\u0006¢\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b&\u0010%¨\u0006'"}, m34209d2 = {"Lo2/O$b;", "T", "", "Lo2/O$c;", "inputType", "", "inputLabel", "inputPlaceholder", "extendedMessage", "Lkotlin/Function1;", "", "valueToString", "stringToValue", "Lo2/O$e;", "writeValidated", "<init>", "(Lo2/O$c;ILjava/lang/Integer;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lo2/O$c;", DateTokenConverter.CONVERTER_KEY, "()Lo2/O$c;", "b", "I", "c", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "e", "Lkotlin/jvm/functions/Function1;", "f", "()Lkotlin/jvm/functions/Function1;", "g", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class EditDialogSpec<T> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final c inputType;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final int inputLabel;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final Integer inputPlaceholder;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final Integer extendedMessage;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final Function1<T, String> valueToString;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final Function1<String, T> stringToValue;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final Function1<T, e> writeValidated;

        /* JADX WARN: Multi-variable type inference failed */
        public EditDialogSpec(c inputType, @StringRes int i10, @StringRes Integer num, @StringRes Integer num2, Function1<? super T, String> valueToString, Function1<? super String, ? extends T> stringToValue, Function1<? super T, e> writeValidated) {
            Intrinsics3.m34267g(inputType, "inputType");
            Intrinsics3.m34267g(valueToString, "valueToString");
            Intrinsics3.m34267g(stringToValue, "stringToValue");
            Intrinsics3.m34267g(writeValidated, "writeValidated");
            this.inputType = inputType;
            this.inputLabel = i10;
            this.inputPlaceholder = num;
            this.extendedMessage = num2;
            this.valueToString = valueToString;
            this.stringToValue = stringToValue;
            this.writeValidated = writeValidated;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Integer getExtendedMessage() {
            return this.extendedMessage;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getInputLabel() {
            return this.inputLabel;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Integer getInputPlaceholder() {
            return this.inputPlaceholder;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final c getInputType() {
            return this.inputType;
        }

        /* JADX INFO: renamed from: e */
        public final Function1<String, T> m35635e() {
            return this.stringToValue;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EditDialogSpec)) {
                return false;
            }
            EditDialogSpec editDialogSpec = (EditDialogSpec) other;
            return this.inputType == editDialogSpec.inputType && this.inputLabel == editDialogSpec.inputLabel && Intrinsics3.m34262b(this.inputPlaceholder, editDialogSpec.inputPlaceholder) && Intrinsics3.m34262b(this.extendedMessage, editDialogSpec.extendedMessage) && Intrinsics3.m34262b(this.valueToString, editDialogSpec.valueToString) && Intrinsics3.m34262b(this.stringToValue, editDialogSpec.stringToValue) && Intrinsics3.m34262b(this.writeValidated, editDialogSpec.writeValidated);
        }

        /* JADX INFO: renamed from: f */
        public final Function1<T, String> m35636f() {
            return this.valueToString;
        }

        /* JADX INFO: renamed from: g */
        public final Function1<T, e> m35637g() {
            return this.writeValidated;
        }

        public int hashCode() {
            int iHashCode = ((this.inputType.hashCode() * 31) + Integer.hashCode(this.inputLabel)) * 31;
            Integer num = this.inputPlaceholder;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.extendedMessage;
            return ((((((iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31) + this.valueToString.hashCode()) * 31) + this.stringToValue.hashCode()) * 31) + this.writeValidated.hashCode();
        }

        public String toString() {
            return "EditDialogSpec(inputType=" + this.inputType + ", inputLabel=" + this.inputLabel + ", inputPlaceholder=" + this.inputPlaceholder + ", extendedMessage=" + this.extendedMessage + ", valueToString=" + this.valueToString + ", stringToValue=" + this.stringToValue + ", writeValidated=" + this.writeValidated + ")";
        }

        public /* synthetic */ EditDialogSpec(c cVar, int i10, Integer num, Integer num2, Function1 function1, Function1 function2, Function1 function3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(cVar, i10, (i11 & 4) != 0 ? null : num, (i11 & 8) != 0 ? null : num2, function1, function2, function3);
        }
    }
}
