package com.adguard.android.p298ui.fragment.preferences;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.StringRes;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import androidx.core.text.HtmlCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p562lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.ViewModelStoreOwner;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.p298ui.fragment.preferences.AboutLicenseFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p056F5.Localization;
import p111L0.ExtTrialInfo;
import p115L4.PopupInterface2;
import p115L4.PopupItem;
import p115L4.PopupPackager;
import p115L4.PopupPackager2;
import p131N0.CheckLicenseActivationState;
import p131N0.LicenseActivationState;
import p131N0.PlusState;
import p139N8.Regex4;
import p139N8.StringsJVM;
import p152P1.BackButtonTelemetryTrackingFragment;
import p225W4.VisibilityExtensions;
import p264a3.DateFormatStrategy;
import p264a3.DateFormatter;
import p266a5.Snack;
import p266a5.SnackMessageBuilder;
import p281b5.DefaultSnackbarWrapper;
import p315e.C7986b;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7992h;
import p315e.C7994j;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p343g5.Clipboard;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p354h5.Animation;
import p407m3.Bus;
import p440p3.Subscription2;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p516w2.ActivateLicenseEvent;
import p516w2.ActivationStrategy;
import p516w2.CheckActivationEvent;
import p516w2.RelatedToLicense;
import p516w2.RelatedToLicenseExtensions;
import p528x3.BooleanExtensions;
import p528x3.SpannableStringBuilderExtensions;
import p528x3.StringExtensions3;
import p538y3.ColorExtensions;
import p538y3.StringExtensions4;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p544z.EventName2;
import p544z.EventRefererPage;
import p554I2.AboutLicenseViewModel;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: AboutLicenseFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000Ú\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 Ì\u00012\u00020\u00012\u00020\u0002:\bÍ\u0001Î\u0001Ï\u0001Ð\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\u0017\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u0004J\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020'H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020*H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020-H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u000200H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u000203H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u000206H\u0002¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u000209H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b<\u0010\u0016J\u001b\u0010?\u001a\u00020=*\u00020=2\u0006\u0010\u0014\u001a\u00020>H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020\u00072\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020\u00072\u0006\u0010B\u001a\u00020EH\u0002¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\bH\u0010\u0016J\u000f\u0010I\u001a\u00020\u0007H\u0002¢\u0006\u0004\bI\u0010\u0004J'\u0010M\u001a\u00020\u00072\n\b\u0002\u0010K\u001a\u0004\u0018\u00010J2\n\b\u0002\u0010L\u001a\u0004\u0018\u00010JH\u0002¢\u0006\u0004\bM\u0010NJ\u001b\u0010P\u001a\u00020\u00072\n\b\u0002\u0010O\u001a\u0004\u0018\u00010JH\u0002¢\u0006\u0004\bP\u0010QJ\u0017\u0010S\u001a\u00020\u00072\u0006\u0010R\u001a\u00020\u001aH\u0002¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u0007H\u0002¢\u0006\u0004\bU\u0010\u0004J\u000f\u0010V\u001a\u00020\u0007H\u0002¢\u0006\u0004\bV\u0010\u0004J\u000f\u0010W\u001a\u00020\u0007H\u0002¢\u0006\u0004\bW\u0010\u0004J\u000f\u0010X\u001a\u00020\u0007H\u0002¢\u0006\u0004\bX\u0010\u0004J\u000f\u0010Y\u001a\u00020\u0007H\u0002¢\u0006\u0004\bY\u0010\u0004J\u000f\u0010Z\u001a\u00020\u0007H\u0002¢\u0006\u0004\bZ\u0010\u0004J'\u0010^\u001a\u00020=*\u00020=2\b\u0010\\\u001a\u0004\u0018\u00010[2\b\u0010]\u001a\u0004\u0018\u00010[H\u0002¢\u0006\u0004\b^\u0010_J\u001d\u0010a\u001a\u00020=*\u00020=2\b\u0010`\u001a\u0004\u0018\u00010JH\u0002¢\u0006\u0004\ba\u0010bJ\u001d\u0010e\u001a\u00020=*\u00020=2\b\u0010d\u001a\u0004\u0018\u00010cH\u0002¢\u0006\u0004\be\u0010fJ\u001b\u0010i\u001a\u00020=*\u00020=2\u0006\u0010h\u001a\u00020gH\u0002¢\u0006\u0004\bi\u0010jJ%\u0010m\u001a\u00020=*\u00020=2\u0006\u0010k\u001a\u00020J2\b\b\u0001\u0010l\u001a\u00020[H\u0002¢\u0006\u0004\bm\u0010nJ\u0013\u0010o\u001a\u00020J*\u00020JH\u0002¢\u0006\u0004\bo\u0010pJ\u0013\u0010r\u001a\u00020[*\u00020qH\u0003¢\u0006\u0004\br\u0010sJ\u0013\u0010u\u001a\u00020[*\u00020tH\u0003¢\u0006\u0004\bu\u0010vJ\u0013\u0010x\u001a\u00020w*\u00020tH\u0002¢\u0006\u0004\bx\u0010yJ\u0013\u0010z\u001a\u00020w*\u00020qH\u0002¢\u0006\u0004\bz\u0010{J2\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u001a2\u0006\u0010}\u001a\u00020|2\b\u0010\u007f\u001a\u0004\u0018\u00010~2\n\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u0001H\u0016¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J'\u0010\u0085\u0001\u001a\u00020\u00072\u0007\u0010\u0084\u0001\u001a\u00020\u001a2\n\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u0001H\u0016¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u0013\u0010\u0088\u0001\u001a\u00030\u0087\u0001H\u0016¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u0011\u0010\u008a\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b\u008a\u0001\u0010\u0004J\u0011\u0010\u008b\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b\u008b\u0001\u0010\u0004R!\u0010\u0091\u0001\u001a\u00030\u008c\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R!\u0010\u0096\u0001\u001a\u00030\u0092\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0093\u0001\u0010\u008e\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001R!\u0010\u009b\u0001\u001a\u00030\u0097\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0098\u0001\u0010\u008e\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001b\u0010\u009e\u0001\u001a\u0004\u0018\u00010~8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001c\u0010¢\u0001\u001a\u0005\u0018\u00010\u009f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u001b\u0010¤\u0001\u001a\u0004\u0018\u00010~8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010\u009d\u0001R\u001c\u0010¦\u0001\u001a\u0005\u0018\u00010\u009f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010¡\u0001R\u001c\u0010¨\u0001\u001a\u0005\u0018\u00010\u009f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¡\u0001R\u001c\u0010¬\u0001\u001a\u0005\u0018\u00010©\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R\u001c\u0010®\u0001\u001a\u0005\u0018\u00010©\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0001\u0010«\u0001R\u001c\u0010²\u0001\u001a\u0005\u0018\u00010¯\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R\u001c\u0010´\u0001\u001a\u0005\u0018\u00010¯\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010±\u0001R\u001c\u0010¸\u0001\u001a\u0005\u0018\u00010µ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u001c\u0010¼\u0001\u001a\u0005\u0018\u00010¹\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R\u001c\u0010½\u0001\u001a\u0005\u0018\u00010¹\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010»\u0001R+\u0010Ã\u0001\u001a\u0016\u0012\u0005\u0012\u00030¿\u00010¾\u0001j\n\u0012\u0005\u0012\u00030¿\u0001`À\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R\u001c\u0010Ç\u0001\u001a\u0005\u0018\u00010Ä\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R\u001c\u0010É\u0001\u001a\u0005\u0018\u00010Ä\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010Æ\u0001R\u001c\u0010Ë\u0001\u001a\u0005\u0018\u00010Ä\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010Æ\u0001¨\u0006Ñ\u0001"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;", "LP1/j;", "Lw2/d;", "<init>", "()V", "Lw2/c;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "z0", "(Lw2/c;)V", "Lw2/a;", "y0", "(Lw2/a;)V", "g1", "Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c;", "config", "T0", "(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c;)V", "x0", "LI2/b$d$d;", "state", "A0", "(LI2/b$d$d;)V", "c1", "e1", "", "Landroid/view/View;", "s0", "()[Landroid/view/View;", "b1", "LI2/b$d$d$g;", "J0", "(LI2/b$d$d$g;)V", "LI2/b$d$d$a;", "B0", "(LI2/b$d$d$a;)V", "LI2/b$d$d$l;", "a1", "(LI2/b$d$d$l;)V", "LI2/b$d$d$f;", "I0", "(LI2/b$d$d$f;)V", "LI2/b$d$d$b;", "C0", "(LI2/b$d$d$b;)V", "LI2/b$d$d$j;", "R0", "(LI2/b$d$d$j;)V", "LI2/b$d$d$i;", "Q0", "(LI2/b$d$d$i;)V", "LI2/b$d$d$c;", "D0", "(LI2/b$d$d$c;)V", "LI2/b$d$d$k;", "S0", "(LI2/b$d$d$k;)V", "LI2/b$d$d$e;", "H0", "(LI2/b$d$d$e;)V", "N0", "Landroid/text/SpannableStringBuilder;", "LI2/b$d$d$h;", "j0", "(Landroid/text/SpannableStringBuilder;LI2/b$d$d$h;)Landroid/text/SpannableStringBuilder;", "Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$d;", "strategy", "V0", "(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$d;)V", "Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$b;", "O0", "(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$b;)V", "X0", "r0", "", "licenseKeyOwner", "bindLicenseUrl", "E0", "(Ljava/lang/String;Ljava/lang/String;)V", "licenseKey", "K0", "(Ljava/lang/String;)V", "sourceView", "h1", "(Landroid/view/View;)V", "f1", "d1", "n0", "p0", "o0", "q0", "", "devicesCount", "devicesLimit", "g0", "(Landroid/text/SpannableStringBuilder;Ljava/lang/Integer;Ljava/lang/Integer;)Landroid/text/SpannableStringBuilder;", "owner", "i0", "(Landroid/text/SpannableStringBuilder;Ljava/lang/String;)Landroid/text/SpannableStringBuilder;", "Ljava/util/Date;", "expirationDate", "k0", "(Landroid/text/SpannableStringBuilder;Ljava/util/Date;)Landroid/text/SpannableStringBuilder;", "LN0/k$l;", "duration", "h0", "(Landroid/text/SpannableStringBuilder;LN0/k$l;)Landroid/text/SpannableStringBuilder;", "text", TypedValues.Custom.S_COLOR, "f0", "(Landroid/text/SpannableStringBuilder;Ljava/lang/String;I)Landroid/text/SpannableStringBuilder;", "w0", "(Ljava/lang/String;)Ljava/lang/String;", "LN0/k$r;", "j1", "(LN0/k$r;)I", "LN0/k$m;", "i1", "(LN0/k$m;)I", "", "l0", "(LN0/k$m;)Z", "m0", "(LN0/k$r;)Z", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "t0", "()Lz/e;", "onStart", "onDestroyView", "Lm3/e;", "m", "Le7/g;", "A", "()Lm3/e;", "bus", "LI2/b;", "n", "v0", "()LI2/b;", "vm", "LF5/f;", "o", "u0", "()LF5/f;", "localization", "p", "Landroid/view/ViewGroup;", "cardTrial", "Landroid/widget/Button;", "q", "Landroid/widget/Button;", "buttonTrial", "r", "cardBindLicense", "s", "primaryButton", "t", "neutralButton", "Landroid/widget/TextView;", "u", "Landroid/widget/TextView;", "licenseStatus", "v", "licenseDescription", "Landroid/widget/LinearLayout;", "w", "Landroid/widget/LinearLayout;", "licenseKeyLayout", "x", "licenseKeyTouchArea", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "y", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "preloader", "Landroid/widget/ImageView;", "z", "Landroid/widget/ImageView;", "licenseOption", "icon", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "B", "Ljava/util/ArrayList;", "subscriptions", "Lb5/a;", "C", "Lb5/a;", "checkingLicenseSnack", "D", "cantUpdateLicenseSnack", "E", "failedResetLicenseSnack", "F", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AboutLicenseFragment extends BackButtonTelemetryTrackingFragment implements RelatedToLicense {

    /* JADX INFO: renamed from: G */
    public static final AsyncLoggerDecorator f17538G = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(AboutLicenseFragment.class)));

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public ImageView icon;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public DefaultSnackbarWrapper checkingLicenseSnack;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public DefaultSnackbarWrapper cantUpdateLicenseSnack;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public DefaultSnackbarWrapper failedResetLicenseSnack;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy5 localization;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public ViewGroup cardTrial;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public Button buttonTrial;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public ViewGroup cardBindLicense;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public Button primaryButton;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public Button neutralButton;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public TextView licenseStatus;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public TextView licenseDescription;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public LinearLayout licenseKeyLayout;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public LinearLayout licenseKeyTouchArea;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public AnimationView preloader;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public ImageView licenseOption;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$A */
    /* JADX INFO: compiled from: AboutLicenseFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LN0/c;", "a", "()LN0/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5010A extends Lambda implements InterfaceC10177a<CheckLicenseActivationState> {
        public C5010A() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CheckLicenseActivationState invoke() {
            return AboutLicenseFragment.this.m18621v0().m5406k(ActivationStrategy.License);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$B */
    /* JADX INFO: compiled from: AboutLicenseFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "b", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5011B extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$B$a */
        /* JADX INFO: compiled from: AboutLicenseFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AboutLicenseFragment f17560e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ EventRefererPage f17561i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$B$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AboutLicenseFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11162a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AboutLicenseFragment f17562e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ EventRefererPage f17563i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11162a(AboutLicenseFragment aboutLicenseFragment, EventRefererPage eventRefererPage) {
                    super(1);
                    this.f17562e = aboutLicenseFragment;
                    this.f17563i = eventRefererPage;
                }

                /* JADX INFO: renamed from: c */
                public static final void m18631c(AboutLicenseFragment this$0, EventRefererPage resetLicenseDialogPage, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(resetLicenseDialogPage, "$resetLicenseDialogPage");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    this$0.m18597b1();
                    this$0.m18621v0().m5415t();
                    this$0.m18621v0().m7880a(EventName2.ResetLicenseDialogClick, resetLicenseDialogPage);
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m18632b(Buttons2 negative) {
                    Intrinsics3.m34267g(negative, "$this$negative");
                    negative.getText().m29804h(C7996l.f30449t);
                    final AboutLicenseFragment aboutLicenseFragment = this.f17562e;
                    final EventRefererPage eventRefererPage = this.f17563i;
                    negative.m1757e(new DialogInterface.b() { // from class: W1.l
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            AboutLicenseFragment.C5011B.a.C11162a.m18631c(aboutLicenseFragment, eventRefererPage, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m18632b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$B$a$b */
            /* JADX INFO: compiled from: AboutLicenseFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public static final b f17564e = new b();

                public b() {
                    super(1);
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m18634c(Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m18635b(Buttons2 neutral) {
                    Intrinsics3.m34267g(neutral, "$this$neutral");
                    neutral.getText().m29804h(C7996l.f30643xf);
                    neutral.m1757e(new DialogInterface.b() { // from class: W1.m
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            AboutLicenseFragment.C5011B.a.b.m18634c((Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m18635b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AboutLicenseFragment aboutLicenseFragment, EventRefererPage eventRefererPage) {
                super(1);
                this.f17560e = aboutLicenseFragment;
                this.f17561i = eventRefererPage;
            }

            /* JADX INFO: renamed from: a */
            public final void m18629a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1774w(true);
                buttons.m1769m(new C11162a(this.f17560e, this.f17561i));
                buttons.m1770o(b.f17564e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m18629a(buttons3);
                return Unit.f31232a;
            }
        }

        public C5011B() {
            super(1);
        }

        /* JADX INFO: renamed from: c */
        public static final void m18627c(AboutLicenseFragment this$0, EventRefererPage resetLicenseDialogPage, Dialog it) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(resetLicenseDialogPage, "$resetLicenseDialogPage");
            Intrinsics3.m34267g(it, "it");
            this$0.m18621v0().m7881b(resetLicenseDialogPage, this$0.mo9433c());
        }

        /* JADX INFO: renamed from: b */
        public final void m18628b(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            final EventRefererPage eventRefererPage = EventRefererPage.ResetLicenseDialog;
            defaultDialog.getTitle().m29804h(C7996l.f30535v);
            defaultDialog.m1281o().m1315g(C7996l.f30492u);
            defaultDialog.m1296A(new a(AboutLicenseFragment.this, eventRefererPage));
            final AboutLicenseFragment aboutLicenseFragment = AboutLicenseFragment.this;
            defaultDialog.m1290x(new DialogInterface.f() { // from class: W1.k
                @Override // p539y4.DialogInterface.f
                /* JADX INFO: renamed from: a */
                public final void mo700a(DialogInterface dialogInterface) {
                    AboutLicenseFragment.C5011B.m18627c(aboutLicenseFragment, eventRefererPage, (Dialog) dialogInterface);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m18628b(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$C */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5012C extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f17565e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5012C(String str) {
            super(0);
            this.f17565e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f17565e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$D */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5013D extends Lambda implements InterfaceC10177a<Localization> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f17566e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5013D(String str) {
            super(0);
            this.f17566e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [F5.f, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Localization invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Localization.class), this.f17566e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$E */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5014E extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f17567e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5014E(String str) {
            super(0);
            this.f17567e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f17567e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$F */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5015F extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f17568e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5015F(Fragment fragment) {
            super(0);
            this.f17568e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f17568e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$G */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5016G extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f17569e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5016G(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f17569e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f17569e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$H */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5017H extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f17570e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5017H(Lazy5 lazy5) {
            super(0);
            this.f17570e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f17570e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$I */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5018I extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f17571e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f17572i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5018I(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f17571e = interfaceC10177a;
            this.f17572i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f17571e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f17572i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$b */
    /* JADX INFO: compiled from: AboutLicenseFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$b;", "", "a", "b", "c", "Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$b$a;", "Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$b$b;", "Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$b$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface InterfaceC5020b {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$b$a, reason: from toString */
        /* JADX INFO: compiled from: AboutLicenseFragment.kt */
        @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0012\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\t¨\u0006\u0016"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$b$a;", "Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$b;", "", "licenseUrl", "activateLicenseUrl", "adBlockerUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class AlreadyPurchased implements InterfaceC5020b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final String licenseUrl;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final String activateLicenseUrl;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            public final String adBlockerUrl;

            public AlreadyPurchased(String licenseUrl, String activateLicenseUrl, String adBlockerUrl) {
                Intrinsics3.m34267g(licenseUrl, "licenseUrl");
                Intrinsics3.m34267g(activateLicenseUrl, "activateLicenseUrl");
                Intrinsics3.m34267g(adBlockerUrl, "adBlockerUrl");
                this.licenseUrl = licenseUrl;
                this.activateLicenseUrl = activateLicenseUrl;
                this.adBlockerUrl = adBlockerUrl;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getActivateLicenseUrl() {
                return this.activateLicenseUrl;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getAdBlockerUrl() {
                return this.adBlockerUrl;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final String getLicenseUrl() {
                return this.licenseUrl;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AlreadyPurchased)) {
                    return false;
                }
                AlreadyPurchased alreadyPurchased = (AlreadyPurchased) other;
                return Intrinsics3.m34262b(this.licenseUrl, alreadyPurchased.licenseUrl) && Intrinsics3.m34262b(this.activateLicenseUrl, alreadyPurchased.activateLicenseUrl) && Intrinsics3.m34262b(this.adBlockerUrl, alreadyPurchased.adBlockerUrl);
            }

            public int hashCode() {
                return (((this.licenseUrl.hashCode() * 31) + this.activateLicenseUrl.hashCode()) * 31) + this.adBlockerUrl.hashCode();
            }

            public String toString() {
                return "AlreadyPurchased(licenseUrl=" + this.licenseUrl + ", activateLicenseUrl=" + this.activateLicenseUrl + ", adBlockerUrl=" + this.adBlockerUrl + ")";
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$b$b */
        /* JADX INFO: compiled from: AboutLicenseFragment.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$b$b;", "Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class b implements InterfaceC5020b {

            /* JADX INFO: renamed from: a */
            public static final b f17576a = new b();

            public boolean equals(Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return -710777988;
            }

            public String toString() {
                return "Hide";
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$b$c */
        /* JADX INFO: compiled from: AboutLicenseFragment.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$b$c;", "Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class c implements InterfaceC5020b {

            /* JADX INFO: renamed from: a */
            public static final c f17577a = new c();

            public boolean equals(Object other) {
                return this == other || (other instanceof c);
            }

            public int hashCode() {
                return -37685948;
            }

            public String toString() {
                return "Logout";
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c */
    /* JADX INFO: compiled from: AboutLicenseFragment.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0005\u000b\u000f\u0010\r\u0011B=\b\u0004\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\f\u001a\u0004\b\u0011\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000b\u0010\u0013\u0082\u0001\u0005\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c;", "", "", "refreshLicenseStatus", "manageLicense", "openAccountSettings", "resetLicense", "", "accountUrl", "<init>", "(ZZZZLjava/lang/String;)V", "a", "Z", DateTokenConverter.CONVERTER_KEY, "()Z", "b", "c", "e", "Ljava/lang/String;", "()Ljava/lang/String;", "Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c$a;", "Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c$b;", "Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c$c;", "Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c$d;", "Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c$e;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class AbstractC5021c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final boolean refreshLicenseStatus;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final boolean manageLicense;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final boolean openAccountSettings;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final boolean resetLicense;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final String accountUrl;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c$a, reason: from toString */
        /* JADX INFO: compiled from: AboutLicenseFragment.kt */
        @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c$a;", "Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c;", "", "accountUrl", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "f", "Ljava/lang/String;", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class CachedPaid extends AbstractC5021c {

            /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
            public final String accountUrl;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CachedPaid(String accountUrl) {
                super(true, true, false, true, accountUrl, 4, null);
                Intrinsics3.m34267g(accountUrl, "accountUrl");
                this.accountUrl = accountUrl;
            }

            @Override // com.adguard.android.p298ui.fragment.preferences.AboutLicenseFragment.AbstractC5021c
            /* JADX INFO: renamed from: a, reason: from getter */
            public String getAccountUrl() {
                return this.accountUrl;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof CachedPaid) && Intrinsics3.m34262b(this.accountUrl, ((CachedPaid) other).accountUrl);
            }

            public int hashCode() {
                return this.accountUrl.hashCode();
            }

            public String toString() {
                return "CachedPaid(accountUrl=" + this.accountUrl + ")";
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c$b */
        /* JADX INFO: compiled from: AboutLicenseFragment.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c$b;", "Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class b extends AbstractC5021c {

            /* JADX INFO: renamed from: f */
            public static final b f17584f = new b();

            public b() {
                super(true, false, false, false, null, 30, null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return 1718660681;
            }

            public String toString() {
                return "Custom";
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c$c, reason: from toString */
        /* JADX INFO: compiled from: AboutLicenseFragment.kt */
        @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c$c;", "Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c;", "", "accountUrl", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "f", "Ljava/lang/String;", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class Free extends AbstractC5021c {

            /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
            public final String accountUrl;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Free(String accountUrl) {
                super(true, false, false, false, accountUrl, 14, null);
                Intrinsics3.m34267g(accountUrl, "accountUrl");
                this.accountUrl = accountUrl;
            }

            @Override // com.adguard.android.p298ui.fragment.preferences.AboutLicenseFragment.AbstractC5021c
            /* JADX INFO: renamed from: a, reason: from getter */
            public String getAccountUrl() {
                return this.accountUrl;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Free) && Intrinsics3.m34262b(this.accountUrl, ((Free) other).accountUrl);
            }

            public int hashCode() {
                return this.accountUrl.hashCode();
            }

            public String toString() {
                return "Free(accountUrl=" + this.accountUrl + ")";
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c$d, reason: from toString */
        /* JADX INFO: compiled from: AboutLicenseFragment.kt */
        @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c$d;", "Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c;", "", "accountUrl", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "f", "Ljava/lang/String;", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class Paid extends AbstractC5021c {

            /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
            public final String accountUrl;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Paid(String accountUrl) {
                super(true, true, false, true, accountUrl, 4, null);
                Intrinsics3.m34267g(accountUrl, "accountUrl");
                this.accountUrl = accountUrl;
            }

            @Override // com.adguard.android.p298ui.fragment.preferences.AboutLicenseFragment.AbstractC5021c
            /* JADX INFO: renamed from: a, reason: from getter */
            public String getAccountUrl() {
                return this.accountUrl;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Paid) && Intrinsics3.m34262b(this.accountUrl, ((Paid) other).accountUrl);
            }

            public int hashCode() {
                return this.accountUrl.hashCode();
            }

            public String toString() {
                return "Paid(accountUrl=" + this.accountUrl + ")";
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c$e, reason: from toString */
        /* JADX INFO: compiled from: AboutLicenseFragment.kt */
        @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c$e;", "Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c;", "", "accountUrl", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "f", "Ljava/lang/String;", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class Trial extends AbstractC5021c {

            /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
            public final String accountUrl;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Trial(String accountUrl) {
                super(true, false, true, true, accountUrl, 2, null);
                Intrinsics3.m34267g(accountUrl, "accountUrl");
                this.accountUrl = accountUrl;
            }

            @Override // com.adguard.android.p298ui.fragment.preferences.AboutLicenseFragment.AbstractC5021c
            /* JADX INFO: renamed from: a, reason: from getter */
            public String getAccountUrl() {
                return this.accountUrl;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Trial) && Intrinsics3.m34262b(this.accountUrl, ((Trial) other).accountUrl);
            }

            public int hashCode() {
                return this.accountUrl.hashCode();
            }

            public String toString() {
                return "Trial(accountUrl=" + this.accountUrl + ")";
            }
        }

        public /* synthetic */ AbstractC5021c(boolean z9, boolean z10, boolean z11, boolean z12, String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(z9, z10, z11, z12, str);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public String getAccountUrl() {
            return this.accountUrl;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getManageLicense() {
            return this.manageLicense;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getOpenAccountSettings() {
            return this.openAccountSettings;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getRefreshLicenseStatus() {
            return this.refreshLicenseStatus;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getResetLicense() {
            return this.resetLicense;
        }

        public AbstractC5021c(boolean z9, boolean z10, boolean z11, boolean z12, String str) {
            this.refreshLicenseStatus = z9;
            this.manageLicense = z10;
            this.openAccountSettings = z11;
            this.resetLicense = z12;
            this.accountUrl = str;
        }

        public /* synthetic */ AbstractC5021c(boolean z9, boolean z10, boolean z11, boolean z12, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? false : z9, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? false : z11, (i10 & 8) != 0 ? false : z12, (i10 & 16) != 0 ? null : str, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$d */
    /* JADX INFO: compiled from: AboutLicenseFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$d;", "", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$d$a;", "Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$d$b;", "Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$d$c;", "Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$d$d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface InterfaceC5022d {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$d$a, reason: from toString */
        /* JADX INFO: compiled from: AboutLicenseFragment.kt */
        @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$d$a;", "Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$d;", "", "buyLicenseUrl", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class Buy implements InterfaceC5022d {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final String buyLicenseUrl;

            public Buy(String buyLicenseUrl) {
                Intrinsics3.m34267g(buyLicenseUrl, "buyLicenseUrl");
                this.buyLicenseUrl = buyLicenseUrl;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getBuyLicenseUrl() {
                return this.buyLicenseUrl;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Buy) && Intrinsics3.m34262b(this.buyLicenseUrl, ((Buy) other).buyLicenseUrl);
            }

            public int hashCode() {
                return this.buyLicenseUrl.hashCode();
            }

            public String toString() {
                return "Buy(buyLicenseUrl=" + this.buyLicenseUrl + ")";
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$d$b */
        /* JADX INFO: compiled from: AboutLicenseFragment.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$d$b;", "Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$d;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class b implements InterfaceC5022d {

            /* JADX INFO: renamed from: a */
            public static final b f17589a = new b();

            public boolean equals(Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return -1853482662;
            }

            public String toString() {
                return "Hide";
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$d$c, reason: from toString */
        /* JADX INFO: compiled from: AboutLicenseFragment.kt */
        @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$d$c;", "Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$d;", "", "renewUrl", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class Renew implements InterfaceC5022d {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final String renewUrl;

            public Renew(String renewUrl) {
                Intrinsics3.m34267g(renewUrl, "renewUrl");
                this.renewUrl = renewUrl;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getRenewUrl() {
                return this.renewUrl;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Renew) && Intrinsics3.m34262b(this.renewUrl, ((Renew) other).renewUrl);
            }

            public int hashCode() {
                return this.renewUrl.hashCode();
            }

            public String toString() {
                return "Renew(renewUrl=" + this.renewUrl + ")";
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$d$d, reason: from toString */
        /* JADX INFO: compiled from: AboutLicenseFragment.kt */
        @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$d$d;", "Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$d;", "", "renewUrl", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class Upgrade implements InterfaceC5022d {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final String renewUrl;

            public Upgrade(String renewUrl) {
                Intrinsics3.m34267g(renewUrl, "renewUrl");
                this.renewUrl = renewUrl;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getRenewUrl() {
                return this.renewUrl;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Upgrade) && Intrinsics3.m34262b(this.renewUrl, ((Upgrade) other).renewUrl);
            }

            public int hashCode() {
                return this.renewUrl.hashCode();
            }

            public String toString() {
                return "Upgrade(renewUrl=" + this.renewUrl + ")";
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$e */
    /* JADX INFO: compiled from: AboutLicenseFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5023e {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f17592a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f17593b;

        static {
            int[] iArr = new int[PlusState.r.values().length];
            try {
                iArr[PlusState.r.Unknown.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlusState.r.Personal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlusState.r.Family.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PlusState.r.Standard.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PlusState.r.Beta.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PlusState.r.Bonus.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PlusState.r.Custom.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f17592a = iArr;
            int[] iArr2 = new int[PlusState.m.values().length];
            try {
                iArr2[PlusState.m.Unknown.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[PlusState.m.Personal.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[PlusState.m.Family.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[PlusState.m.Standard.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[PlusState.m.Beta.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[PlusState.m.Bonus.ordinal()] = 6;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[PlusState.m.Custom.ordinal()] = 7;
            } catch (NoSuchFieldError unused14) {
            }
            f17593b = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$f */
    /* JADX INFO: compiled from: AboutLicenseFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LI2/b$d;", "kotlin.jvm.PlatformType", "it", "Le7/E;", "a", "(LI2/b$d;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5024f extends Lambda implements Function1<AboutLicenseViewModel.d, Unit> {
        public C5024f() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m18647a(AboutLicenseViewModel.d dVar) {
            if (dVar instanceof AboutLicenseViewModel.d.e) {
                AboutLicenseFragment.this.m18599d1();
                return;
            }
            if (dVar instanceof AboutLicenseViewModel.d.b) {
                AboutLicenseFragment.this.m18604g1();
                return;
            }
            if (dVar instanceof AboutLicenseViewModel.d.c) {
                AboutLicenseFragment.this.m18602f1();
                return;
            }
            if (dVar instanceof AboutLicenseViewModel.d.a) {
                AboutLicenseFragment.this.m18600e1();
            } else if (dVar instanceof AboutLicenseViewModel.d.InterfaceC10918d) {
                AboutLicenseFragment aboutLicenseFragment = AboutLicenseFragment.this;
                Intrinsics3.m34264d(dVar);
                aboutLicenseFragment.m18579A0((AboutLicenseViewModel.d.InterfaceC10918d) dVar);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AboutLicenseViewModel.d dVar) {
            m18647a(dVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$g */
    /* JADX INFO: compiled from: AboutLicenseFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Le7/E;", "it", "a", "(Le7/E;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5025g extends Lambda implements Function1<Unit, Unit> {
        public C5025g() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m18648a(Unit it) {
            Intrinsics3.m34267g(it, "it");
            AboutLicenseFragment.this.m18598c1();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Unit unit) {
            m18648a(unit);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$h */
    /* JADX INFO: compiled from: AboutLicenseFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LN0/c;", "a", "()LN0/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5026h extends Lambda implements InterfaceC10177a<CheckLicenseActivationState> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ActivateLicenseEvent f17597i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5026h(ActivateLicenseEvent activateLicenseEvent) {
            super(0);
            this.f17597i = activateLicenseEvent;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CheckLicenseActivationState invoke() {
            LicenseActivationState licenseActivationStateM5405j = AboutLicenseFragment.this.m18621v0().m5405j(this.f17597i.getLicenseKey());
            if ((licenseActivationStateM5405j instanceof LicenseActivationState.LicenseBlocked) || (licenseActivationStateM5405j instanceof LicenseActivationState.LicenseExpired) || (licenseActivationStateM5405j instanceof LicenseActivationState.LicenseMaxedOut) || (licenseActivationStateM5405j instanceof LicenseActivationState.d) || (licenseActivationStateM5405j instanceof LicenseActivationState.f)) {
                return CheckLicenseActivationState.a.f7122a;
            }
            if (licenseActivationStateM5405j instanceof LicenseActivationState.Success) {
                return new CheckLicenseActivationState.Success(ActivationStrategy.License);
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$i */
    /* JADX INFO: compiled from: AboutLicenseFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5027i extends FunctionReferenceImpl implements Function1<CheckActivationEvent, Unit> {
        public C5027i(Object obj) {
            super(1, obj, AboutLicenseFragment.class, "onCheckActivationEvent", "onCheckActivationEvent(Lcom/adguard/android/ui/support/license/CheckActivationEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m18650b(CheckActivationEvent p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((AboutLicenseFragment) this.receiver).m18578z0(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CheckActivationEvent checkActivationEvent) {
            m18650b(checkActivationEvent);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$j */
    /* JADX INFO: compiled from: AboutLicenseFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5028j extends FunctionReferenceImpl implements Function1<ActivateLicenseEvent, Unit> {
        public C5028j(Object obj) {
            super(1, obj, AboutLicenseFragment.class, "onAddLicenseEvent", "onAddLicenseEvent(Lcom/adguard/android/ui/support/license/ActivateLicenseEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m18651b(ActivateLicenseEvent p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((AboutLicenseFragment) this.receiver).m18624y0(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ActivateLicenseEvent activateLicenseEvent) {
            m18651b(activateLicenseEvent);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$k */
    /* JADX INFO: compiled from: AboutLicenseFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5029k implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f17598a;

        public C5029k(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f17598a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f17598a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f17598a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$l */
    /* JADX INFO: compiled from: AboutLicenseFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5030l extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AboutLicenseViewModel.d.InterfaceC10918d.a f17600i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5030l(AboutLicenseViewModel.d.InterfaceC10918d.a aVar) {
            super(0);
            this.f17600i = aVar;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AnimationView animationView = AboutLicenseFragment.this.preloader;
            if (animationView != null) {
                animationView.m24171e();
            }
            AboutLicenseFragment.this.m18616p0();
            AboutLicenseFragment.this.m18587K0(this.f17600i.getLicenseKey());
            AboutLicenseFragment.this.m18588N0(this.f17600i);
            if (AboutLicenseFragment.this.m18612l0(this.f17600i.getLicenseType())) {
                AboutLicenseFragment.this.m18618r0();
                return;
            }
            AboutLicenseFragment.this.m18593T0(new AbstractC5021c.Paid(this.f17600i.getAccountUrl()));
            AboutLicenseFragment.this.m18594V0(new InterfaceC5022d.Renew(this.f17600i.getRenewUrl()));
            AboutLicenseFragment.this.m18589O0(InterfaceC5020b.b.f17576a);
            AboutLicenseFragment.m18543F0(AboutLicenseFragment.this, null, null, 3, null);
            AboutLicenseFragment.this.m18595X0(this.f17600i);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$m */
    /* JADX INFO: compiled from: AboutLicenseFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5031m extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AboutLicenseViewModel.d.InterfaceC10918d.b f17602i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5031m(AboutLicenseViewModel.d.InterfaceC10918d.b bVar) {
            super(0);
            this.f17602i = bVar;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AnimationView animationView = AboutLicenseFragment.this.preloader;
            if (animationView != null) {
                animationView.m24171e();
            }
            AboutLicenseFragment.this.m18616p0();
            AboutLicenseFragment.this.m18593T0(new AbstractC5021c.Trial(this.f17602i.getAccountUrl()));
            AboutLicenseFragment.this.m18587K0(this.f17602i.getLicenseKey());
            AboutLicenseFragment.this.m18588N0(this.f17602i);
            AboutLicenseFragment.this.m18594V0(new InterfaceC5022d.Buy(this.f17602i.getBuyLicenseUrl()));
            AboutLicenseFragment.this.m18589O0(new InterfaceC5020b.AlreadyPurchased(this.f17602i.getLicenseUrl(), this.f17602i.getActivateLicenseUrl(), this.f17602i.getAdBlockerUrl()));
            AboutLicenseFragment.m18543F0(AboutLicenseFragment.this, null, null, 3, null);
            AboutLicenseFragment.this.m18595X0(this.f17602i);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$n */
    /* JADX INFO: compiled from: AboutLicenseFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5032n extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AboutLicenseViewModel.d.InterfaceC10918d.c f17604i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5032n(AboutLicenseViewModel.d.InterfaceC10918d.c cVar) {
            super(0);
            this.f17604i = cVar;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AnimationView animationView = AboutLicenseFragment.this.preloader;
            if (animationView != null) {
                animationView.m24171e();
            }
            AboutLicenseFragment.this.m18616p0();
            AboutLicenseFragment.this.m18587K0(this.f17604i.getLicenseKey());
            AboutLicenseFragment.this.m18588N0(this.f17604i);
            AboutLicenseFragment.this.m18593T0(new AbstractC5021c.CachedPaid(this.f17604i.getAccountUrl()));
            AboutLicenseFragment.this.m18594V0(InterfaceC5022d.b.f17589a);
            AboutLicenseFragment.this.m18589O0(InterfaceC5020b.b.f17576a);
            AboutLicenseFragment.m18543F0(AboutLicenseFragment.this, null, null, 3, null);
            AboutLicenseFragment.this.m18595X0(this.f17604i);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$o */
    /* JADX INFO: compiled from: AboutLicenseFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5033o extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AboutLicenseViewModel.d.InterfaceC10918d.e f17606i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5033o(AboutLicenseViewModel.d.InterfaceC10918d.e eVar) {
            super(0);
            this.f17606i = eVar;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AnimationView animationView = AboutLicenseFragment.this.preloader;
            if (animationView != null) {
                animationView.m24171e();
            }
            AboutLicenseFragment.this.m18616p0();
            AboutLicenseFragment.this.m18587K0(this.f17606i.getLicenseKey());
            AboutLicenseFragment.this.m18588N0(this.f17606i);
            if (AboutLicenseFragment.this.m18612l0(this.f17606i.getLicenseType())) {
                AboutLicenseFragment.this.m18618r0();
                return;
            }
            AboutLicenseFragment.this.m18593T0(new AbstractC5021c.Paid(this.f17606i.getAccountUrl()));
            AboutLicenseFragment.this.m18594V0(new InterfaceC5022d.Renew(this.f17606i.getRenewUrl()));
            AboutLicenseFragment.this.m18589O0(InterfaceC5020b.b.f17576a);
            AboutLicenseFragment.this.m18583E0(this.f17606i.getLicenseKeyOwner(), this.f17606i.getBindLicenseUrl());
            AboutLicenseFragment.this.m18595X0(this.f17606i);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$p */
    /* JADX INFO: compiled from: AboutLicenseFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5034p extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AboutLicenseViewModel.d.InterfaceC10918d.f f17608i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5034p(AboutLicenseViewModel.d.InterfaceC10918d.f fVar) {
            super(0);
            this.f17608i = fVar;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AnimationView animationView = AboutLicenseFragment.this.preloader;
            if (animationView != null) {
                animationView.m24171e();
            }
            AboutLicenseFragment.this.m18616p0();
            AboutLicenseFragment.this.m18593T0(new AbstractC5021c.Trial(this.f17608i.getAccountUrl()));
            AboutLicenseFragment.this.m18587K0(this.f17608i.getLicenseKey());
            AboutLicenseFragment.this.m18588N0(this.f17608i);
            AboutLicenseFragment.this.m18594V0(new InterfaceC5022d.Buy(this.f17608i.getBuyLicenseUrl()));
            AboutLicenseFragment.this.m18589O0(new InterfaceC5020b.AlreadyPurchased(this.f17608i.getLicenseUrl(), this.f17608i.getActivateLicenseUrl(), this.f17608i.getAdBlockerUrl()));
            AboutLicenseFragment.m18543F0(AboutLicenseFragment.this, null, null, 3, null);
            AboutLicenseFragment.this.m18595X0(this.f17608i);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$q */
    /* JADX INFO: compiled from: AboutLicenseFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5035q extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AboutLicenseViewModel.d.InterfaceC10918d.g f17610i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5035q(AboutLicenseViewModel.d.InterfaceC10918d.g gVar) {
            super(0);
            this.f17610i = gVar;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AnimationView animationView = AboutLicenseFragment.this.preloader;
            if (animationView != null) {
                animationView.m24171e();
            }
            AboutLicenseFragment.this.m18616p0();
            AboutLicenseFragment.m18551L0(AboutLicenseFragment.this, null, 1, null);
            AboutLicenseFragment.this.m18588N0(this.f17610i);
            AboutLicenseFragment.this.m18593T0(new AbstractC5021c.Free(this.f17610i.getAccountUrl()));
            AboutLicenseFragment.this.m18594V0(new InterfaceC5022d.Buy(this.f17610i.getBuyLicenseUrl()));
            AboutLicenseFragment.this.m18589O0(new InterfaceC5020b.AlreadyPurchased(this.f17610i.getLicenseUrl(), this.f17610i.getActivateLicenseUrl(), this.f17610i.getAdBlockerUrl()));
            AboutLicenseFragment.m18543F0(AboutLicenseFragment.this, null, null, 3, null);
            AboutLicenseFragment.this.m18595X0(this.f17610i);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$r */
    /* JADX INFO: compiled from: AboutLicenseFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5036r extends Lambda implements InterfaceC10177a<Unit> {
        public C5036r() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AboutLicenseFragment.this.m18621v0().m5417v();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$s */
    /* JADX INFO: compiled from: AboutLicenseFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "LN0/f;", "a", "(Ljava/lang/String;)LN0/f;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5037s extends Lambda implements Function1<String, LicenseActivationState> {
        public C5037s() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LicenseActivationState invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return AboutLicenseFragment.this.m18621v0().m5405j(it);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$t */
    /* JADX INFO: compiled from: AboutLicenseFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5038t extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AboutLicenseViewModel.d.InterfaceC10918d.i f17614i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5038t(AboutLicenseViewModel.d.InterfaceC10918d.i iVar) {
            super(0);
            this.f17614i = iVar;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AnimationView animationView = AboutLicenseFragment.this.preloader;
            if (animationView != null) {
                animationView.m24171e();
            }
            AboutLicenseFragment.this.m18616p0();
            AboutLicenseFragment.this.m18587K0(this.f17614i.getLicenseKey());
            AboutLicenseFragment.this.m18588N0(this.f17614i);
            if (AboutLicenseFragment.this.m18612l0(this.f17614i.getLicenseType())) {
                AboutLicenseFragment.this.m18618r0();
                return;
            }
            AboutLicenseFragment.this.m18593T0(new AbstractC5021c.Paid(this.f17614i.getAccountUrl()));
            AboutLicenseFragment.this.m18594V0(this.f17614i.getNeedHidePositiveButton() ? InterfaceC5022d.b.f17589a : new InterfaceC5022d.Upgrade(this.f17614i.getRenewUrl()));
            AboutLicenseFragment.this.m18589O0(InterfaceC5020b.b.f17576a);
            AboutLicenseFragment.this.m18583E0(this.f17614i.getLicenseKeyOwner(), this.f17614i.getBindLicenseUrl());
            AboutLicenseFragment.this.m18595X0(this.f17614i);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$u */
    /* JADX INFO: compiled from: AboutLicenseFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5039u extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AboutLicenseViewModel.d.InterfaceC10918d.j f17616i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5039u(AboutLicenseViewModel.d.InterfaceC10918d.j jVar) {
            super(0);
            this.f17616i = jVar;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AnimationView animationView = AboutLicenseFragment.this.preloader;
            if (animationView != null) {
                animationView.m24171e();
            }
            AboutLicenseFragment.this.m18616p0();
            AboutLicenseFragment.this.m18587K0(this.f17616i.getLicenseKey());
            AboutLicenseFragment.this.m18588N0(this.f17616i);
            if (AboutLicenseFragment.this.m18613m0(this.f17616i.getSubscriptionType())) {
                AboutLicenseFragment.this.m18618r0();
                return;
            }
            AboutLicenseFragment.this.m18593T0(new AbstractC5021c.Paid(this.f17616i.getAccountUrl()));
            AboutLicenseFragment.this.m18594V0(new InterfaceC5022d.Upgrade(this.f17616i.getRenewUrl()));
            AboutLicenseFragment.this.m18589O0(InterfaceC5020b.b.f17576a);
            AboutLicenseFragment.this.m18583E0(this.f17616i.getLicenseKeyOwner(), this.f17616i.getBindLicenseUrl());
            AboutLicenseFragment.this.m18595X0(this.f17616i);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$v */
    /* JADX INFO: compiled from: AboutLicenseFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5040v extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AboutLicenseViewModel.d.InterfaceC10918d.k f17618i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5040v(AboutLicenseViewModel.d.InterfaceC10918d.k kVar) {
            super(0);
            this.f17618i = kVar;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AnimationView animationView = AboutLicenseFragment.this.preloader;
            if (animationView != null) {
                animationView.m24171e();
            }
            AboutLicenseFragment.this.m18616p0();
            AboutLicenseFragment.this.m18587K0(this.f17618i.getLicenseKey());
            AboutLicenseFragment.this.m18588N0(this.f17618i);
            if (AboutLicenseFragment.this.m18613m0(this.f17618i.getSubscriptionType())) {
                AboutLicenseFragment.this.m18618r0();
                return;
            }
            AboutLicenseFragment.this.m18593T0(new AbstractC5021c.Paid(this.f17618i.getAccountUrl()));
            AboutLicenseFragment.this.m18594V0(new InterfaceC5022d.Renew(this.f17618i.getRenewUrl()));
            AboutLicenseFragment.this.m18589O0(InterfaceC5020b.b.f17576a);
            AboutLicenseFragment.this.m18583E0(this.f17618i.getLicenseKeyOwner(), this.f17618i.getBindLicenseUrl());
            AboutLicenseFragment.this.m18595X0(this.f17618i);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w */
    /* JADX INFO: compiled from: AboutLicenseFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/e;", "Le7/E;", "a", "(LL4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5041w extends Lambda implements Function1<PopupPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractC5021c f17619e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AboutLicenseFragment f17620i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ImageView f17621j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w$a */
        /* JADX INFO: compiled from: AboutLicenseFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AbstractC5021c f17622e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AboutLicenseFragment f17623i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AboutLicenseFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11163a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AboutLicenseFragment f17624e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11163a(AboutLicenseFragment aboutLicenseFragment) {
                    super(0);
                    this.f17624e = aboutLicenseFragment;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f17624e.m18621v0().m7880a(EventName2.RefreshLicenseStatusClick, this.f17624e.mo9433c());
                    this.f17624e.m18621v0().m5414s(true);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractC5021c abstractC5021c, AboutLicenseFragment aboutLicenseFragment) {
                super(1);
                this.f17622e = abstractC5021c;
                this.f17623i = aboutLicenseFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m18654a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7704h(this.f17622e.getRefreshLicenseStatus());
                item.m7702f(new C11163a(this.f17623i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m18654a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w$b */
        /* JADX INFO: compiled from: AboutLicenseFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AbstractC5021c f17625e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AboutLicenseFragment f17626i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ImageView f17627j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w$b$a */
            /* JADX INFO: compiled from: AboutLicenseFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AboutLicenseFragment f17628e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ImageView f17629i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ AbstractC5021c f17630j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(AboutLicenseFragment aboutLicenseFragment, ImageView imageView, AbstractC5021c abstractC5021c) {
                    super(0);
                    this.f17628e = aboutLicenseFragment;
                    this.f17629i = imageView;
                    this.f17630j = abstractC5021c;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f17628e.m18621v0().m7880a(EventName2.ManageLicenseClick, this.f17628e.mo9433c());
                    Navigation2 navigation2 = Navigation2.f32346a;
                    Context context = this.f17629i.getContext();
                    Intrinsics3.m34266f(context, "getContext(...)");
                    String accountUrl = this.f17630j.getAccountUrl();
                    if (accountUrl == null) {
                        return;
                    }
                    Navigation2.m29027F(navigation2, context, accountUrl, this.f17629i, false, 8, null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(AbstractC5021c abstractC5021c, AboutLicenseFragment aboutLicenseFragment, ImageView imageView) {
                super(1);
                this.f17625e = abstractC5021c;
                this.f17626i = aboutLicenseFragment;
                this.f17627j = imageView;
            }

            /* JADX INFO: renamed from: a */
            public final void m18655a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7704h(this.f17625e.getManageLicense() && this.f17625e.getAccountUrl() != null);
                item.m7702f(new a(this.f17626i, this.f17627j, this.f17625e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m18655a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w$c */
        /* JADX INFO: compiled from: AboutLicenseFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AbstractC5021c f17631e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ImageView f17632i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w$c$a */
            /* JADX INFO: compiled from: AboutLicenseFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ImageView f17633e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AbstractC5021c f17634i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(ImageView imageView, AbstractC5021c abstractC5021c) {
                    super(0);
                    this.f17633e = imageView;
                    this.f17634i = abstractC5021c;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    Navigation2 navigation2 = Navigation2.f32346a;
                    Context context = this.f17633e.getContext();
                    Intrinsics3.m34266f(context, "getContext(...)");
                    String accountUrl = this.f17634i.getAccountUrl();
                    if (accountUrl == null) {
                        return;
                    }
                    Navigation2.m29027F(navigation2, context, accountUrl, this.f17633e, false, 8, null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(AbstractC5021c abstractC5021c, ImageView imageView) {
                super(1);
                this.f17631e = abstractC5021c;
                this.f17632i = imageView;
            }

            /* JADX INFO: renamed from: a */
            public final void m18656a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7704h(this.f17631e.getOpenAccountSettings() && this.f17631e.getAccountUrl() != null);
                item.m7702f(new a(this.f17632i, this.f17631e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m18656a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w$d */
        /* JADX INFO: compiled from: AboutLicenseFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AbstractC5021c f17635e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ImageView f17636i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ AboutLicenseFragment f17637j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w$d$a */
            /* JADX INFO: compiled from: AboutLicenseFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AboutLicenseFragment f17638e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ImageView f17639i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(AboutLicenseFragment aboutLicenseFragment, ImageView imageView) {
                    super(0);
                    this.f17638e = aboutLicenseFragment;
                    this.f17639i = imageView;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f17638e.m18621v0().m7880a(EventName2.ResetLicenseClick, this.f17638e.mo9433c());
                    this.f17638e.m18606h1(this.f17639i);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(AbstractC5021c abstractC5021c, ImageView imageView, AboutLicenseFragment aboutLicenseFragment) {
                super(1);
                this.f17635e = abstractC5021c;
                this.f17636i = imageView;
                this.f17637j = aboutLicenseFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m18657a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7704h(this.f17635e.getResetLicense());
                Context context = this.f17636i.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                item.m7703g(Integer.valueOf(ColorExtensions.m40365a(context, C7986b.f27273G)));
                item.m7702f(new a(this.f17637j, this.f17636i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m18657a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5041w(AbstractC5021c abstractC5021c, AboutLicenseFragment aboutLicenseFragment, ImageView imageView) {
            super(1);
            this.f17619e = abstractC5021c;
            this.f17620i = aboutLicenseFragment;
            this.f17621j = imageView;
        }

        /* JADX INFO: renamed from: a */
        public final void m18653a(PopupPackager popup) {
            Intrinsics3.m34267g(popup, "$this$popup");
            popup.m7708c(C7990f.f27810W7, new a(this.f17619e, this.f17620i));
            popup.m7708c(C7990f.f27589C6, new b(this.f17619e, this.f17620i, this.f17621j));
            popup.m7708c(C7990f.f27900e7, new c(this.f17619e, this.f17621j));
            popup.m7708c(C7990f.f27956j8, new d(this.f17619e, this.f17621j, this.f17620i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PopupPackager popupPackager) {
            m18653a(popupPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$x */
    /* JADX INFO: compiled from: AboutLicenseFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5042x extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AboutLicenseViewModel.d.InterfaceC10918d f17641i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5042x(AboutLicenseViewModel.d.InterfaceC10918d interfaceC10918d) {
            super(1);
            this.f17641i = interfaceC10918d;
        }

        /* JADX INFO: renamed from: a */
        public final void m18658a(View it) {
            Intrinsics3.m34267g(it, "it");
            AboutLicenseFragment.this.m18621v0().m7880a(EventName2.GetTrialClick, AboutLicenseFragment.this.mo9433c());
            AboutLicenseFragment.this.m18621v0().m5417v();
            Navigation2 navigation2 = Navigation2.f32346a;
            Context context = it.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            Navigation2.m29027F(navigation2, context, ((AboutLicenseViewModel.d.InterfaceC10918d.g) this.f17641i).getActivateTrialUrl(), AboutLicenseFragment.this.getView(), false, 8, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m18658a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$y */
    /* JADX INFO: compiled from: AboutLicenseFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5043y extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AboutLicenseViewModel.d.InterfaceC10918d.l f17643i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5043y(AboutLicenseViewModel.d.InterfaceC10918d.l lVar) {
            super(0);
            this.f17643i = lVar;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AnimationView animationView = AboutLicenseFragment.this.preloader;
            if (animationView != null) {
                animationView.m24171e();
            }
            AboutLicenseFragment.this.m18616p0();
            AboutLicenseFragment.this.m18587K0(this.f17643i.getLicenseKey());
            AboutLicenseFragment.this.m18588N0(this.f17643i);
            AboutLicenseFragment.this.m18593T0(new AbstractC5021c.Trial(this.f17643i.getAccountUrl()));
            AboutLicenseFragment.this.m18594V0(new InterfaceC5022d.Buy(this.f17643i.getBuyLicenseUrl()));
            AboutLicenseFragment.this.m18589O0(new InterfaceC5020b.AlreadyPurchased(this.f17643i.getLicenseUrl(), this.f17643i.getActivateLicenseUrl(), this.f17643i.getAdBlockerUrl()));
            AboutLicenseFragment.m18543F0(AboutLicenseFragment.this, null, null, 3, null);
            AboutLicenseFragment.this.m18595X0(this.f17643i);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$z */
    /* JADX INFO: compiled from: AboutLicenseFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5044z extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public static final C5044z f17644e = new C5044z();

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$z$a */
        /* JADX INFO: compiled from: AboutLicenseFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f17645e = new a();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$z$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AboutLicenseFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11164a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11164a f17646e = new C11164a();

                public C11164a() {
                    super(1);
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m18662c(Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m18663b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f29508X);
                    positive.m1757e(new DialogInterface.b() { // from class: W1.j
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            AboutLicenseFragment.C5044z.a.C11164a.m18662c((Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m18663b(buttons2);
                    return Unit.f31232a;
                }
            }

            public a() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m18660a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(C11164a.f17646e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m18660a(buttons3);
                return Unit.f31232a;
            }
        }

        public C5044z() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m18659a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f29763d0);
            defaultDialog.m1281o().m1315g(C7996l.f29635a0);
            defaultDialog.m1296A(a.f17645e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m18659a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    public AboutLicenseFragment() {
        DI di = DI.f41138a;
        this.bus = LazyJVM.m27662b(new C5012C(null));
        C5014E c5014e = new C5014E(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5016G(new C5015F(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(AboutLicenseViewModel.class), new C5017H(lazy5M27661a), new C5018I(null, lazy5M27661a), c5014e);
        this.localization = LazyJVM.m27662b(new C5013D(null));
        this.subscriptions = new ArrayList<>();
    }

    /* JADX INFO: renamed from: A */
    private final Bus m18537A() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: renamed from: F0 */
    public static /* synthetic */ void m18543F0(AboutLicenseFragment aboutLicenseFragment, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "";
        }
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        aboutLicenseFragment.m18583E0(str, str2);
    }

    /* JADX INFO: renamed from: G0 */
    public static final void m18545G0(AboutLicenseFragment this$0, String str, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity == null) {
            return;
        }
        this$0.m18621v0().m5417v();
        Navigation2.m29027F(Navigation2.f32346a, activity, str, this$0.getView(), false, 8, null);
    }

    /* JADX INFO: renamed from: L0 */
    public static /* synthetic */ void m18551L0(AboutLicenseFragment aboutLicenseFragment, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        aboutLicenseFragment.m18587K0(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: M0 */
    public static final boolean m18553M0(LinearLayout licenseKeyLayout, String str, TextView textView, AboutLicenseFragment this$0, View view, MotionEvent motionEvent) {
        Intrinsics3.m34267g(licenseKeyLayout, "$licenseKeyLayout");
        Intrinsics3.m34267g(this$0, "this$0");
        if (motionEvent.getAction() == 1) {
            Clipboard clipboard = Clipboard.f32337a;
            Context context = licenseKeyLayout.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            Clipboard.m28999b(clipboard, context, licenseKeyLayout, str, 0, 8, null);
            textView.setText(FragmentExtensions.m23996e(this$0, C7996l.f29634a, new Object[]{str}, null, 4, null));
            ((Snack) ((Snack) new Snack(licenseKeyLayout).m14366v(FragmentExtensions.m23996e(this$0, C7996l.f29677b, new Object[0], null, 4, null))).m14356k(-1)).m14369y();
        }
        return true;
    }

    /* JADX INFO: renamed from: P0 */
    public static final void m18557P0(InterfaceC5020b strategy, AboutLicenseFragment this$0, View view) {
        FragmentActivity activity;
        Intrinsics3.m34267g(strategy, "$strategy");
        Intrinsics3.m34267g(this$0, "this$0");
        if (strategy instanceof InterfaceC5020b.b) {
            return;
        }
        if (strategy instanceof InterfaceC5020b.c) {
            Intrinsics3.m34264d(view);
            this$0.m18606h1(view);
            return;
        }
        if (!(strategy instanceof InterfaceC5020b.AlreadyPurchased) || (activity = this$0.getActivity()) == null) {
            return;
        }
        this$0.m18621v0().m7880a(EventName2.AlreadyPurchasedClick, this$0.mo9433c());
        InterfaceC5020b.AlreadyPurchased alreadyPurchased = (InterfaceC5020b.AlreadyPurchased) strategy;
        String licenseUrl = alreadyPurchased.getLicenseUrl();
        String activateLicenseUrl = alreadyPurchased.getActivateLicenseUrl();
        String adBlockerUrl = alreadyPurchased.getAdBlockerUrl();
        AboutLicenseViewModel aboutLicenseViewModelM18621v0 = this$0.m18621v0();
        EventRefererPage eventRefererPageMo9433c = this$0.mo9433c();
        Intrinsics3.m34264d(view);
        RelatedToLicenseExtensions.m39465a(this$0, activity, licenseUrl, adBlockerUrl, activateLicenseUrl, aboutLicenseViewModelM18621v0, eventRefererPageMo9433c, view, this$0.new C5036r(), this$0.new C5037s());
    }

    /* JADX INFO: renamed from: U0 */
    public static final void m18563U0(PopupInterface2 popup, View view) {
        Intrinsics3.m34267g(popup, "$popup");
        popup.show();
    }

    /* JADX INFO: renamed from: W0 */
    public static final void m18566W0(InterfaceC5022d strategy, AboutLicenseFragment this$0, Button primaryButton, View view) {
        Intrinsics3.m34267g(strategy, "$strategy");
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(primaryButton, "$primaryButton");
        if (strategy instanceof InterfaceC5022d.Buy) {
            this$0.m18621v0().m7880a(EventName2.PurchaseClick, this$0.mo9433c());
            this$0.m18621v0().m5417v();
            Navigation2 navigation2 = Navigation2.f32346a;
            Context context = primaryButton.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            Navigation2.m29027F(navigation2, context, ((InterfaceC5022d.Buy) strategy).getBuyLicenseUrl(), primaryButton, false, 8, null);
            return;
        }
        if (strategy instanceof InterfaceC5022d.Renew) {
            this$0.m18621v0().m5417v();
            Navigation2 navigation3 = Navigation2.f32346a;
            Context context2 = primaryButton.getContext();
            Intrinsics3.m34266f(context2, "getContext(...)");
            Navigation2.m29027F(navigation3, context2, ((InterfaceC5022d.Renew) strategy).getRenewUrl(), primaryButton, false, 8, null);
            return;
        }
        if (!(strategy instanceof InterfaceC5022d.Upgrade)) {
            boolean z9 = strategy instanceof InterfaceC5022d.b;
            return;
        }
        this$0.m18621v0().m5417v();
        Navigation2 navigation4 = Navigation2.f32346a;
        Context context3 = primaryButton.getContext();
        Intrinsics3.m34266f(context3, "getContext(...)");
        Navigation2.m29027F(navigation4, context3, ((InterfaceC5022d.Upgrade) strategy).getRenewUrl(), primaryButton, false, 8, null);
    }

    /* JADX INFO: renamed from: Y0 */
    public static final void m18569Y0(Function1 tmp0, View view) {
        Intrinsics3.m34267g(tmp0, "$tmp0");
        tmp0.invoke(view);
    }

    /* JADX INFO: renamed from: Z0 */
    public static final void m18571Z0(Function1 tmp0, View view) {
        Intrinsics3.m34267g(tmp0, "$tmp0");
        tmp0.invoke(view);
    }

    /* JADX INFO: renamed from: u0 */
    private final Localization m18577u0() {
        return (Localization) this.localization.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z0 */
    public final void m18578z0(CheckActivationEvent event) {
        m18537A().mo35004d(Reflection.m34216b(event.getClass()));
        m18621v0().m5417v();
    }

    /* JADX INFO: renamed from: A0 */
    public final void m18579A0(AboutLicenseViewModel.d.InterfaceC10918d state) {
        if (state instanceof AboutLicenseViewModel.d.InterfaceC10918d.l) {
            m18596a1((AboutLicenseViewModel.d.InterfaceC10918d.l) state);
            return;
        }
        if (state instanceof AboutLicenseViewModel.d.InterfaceC10918d.j) {
            m18591R0((AboutLicenseViewModel.d.InterfaceC10918d.j) state);
            return;
        }
        if (state instanceof AboutLicenseViewModel.d.InterfaceC10918d.i) {
            m18590Q0((AboutLicenseViewModel.d.InterfaceC10918d.i) state);
            return;
        }
        if (state instanceof AboutLicenseViewModel.d.InterfaceC10918d.c) {
            m18582D0((AboutLicenseViewModel.d.InterfaceC10918d.c) state);
            return;
        }
        if (state instanceof AboutLicenseViewModel.d.InterfaceC10918d.k) {
            m18592S0((AboutLicenseViewModel.d.InterfaceC10918d.k) state);
            return;
        }
        if (state instanceof AboutLicenseViewModel.d.InterfaceC10918d.e) {
            m18584H0((AboutLicenseViewModel.d.InterfaceC10918d.e) state);
            return;
        }
        if (state instanceof AboutLicenseViewModel.d.InterfaceC10918d.f) {
            m18585I0((AboutLicenseViewModel.d.InterfaceC10918d.f) state);
            return;
        }
        if (state instanceof AboutLicenseViewModel.d.InterfaceC10918d.g) {
            m18586J0((AboutLicenseViewModel.d.InterfaceC10918d.g) state);
        } else if (state instanceof AboutLicenseViewModel.d.InterfaceC10918d.a) {
            m18580B0((AboutLicenseViewModel.d.InterfaceC10918d.a) state);
        } else if (state instanceof AboutLicenseViewModel.d.InterfaceC10918d.b) {
            m18581C0((AboutLicenseViewModel.d.InterfaceC10918d.b) state);
        }
    }

    /* JADX INFO: renamed from: B0 */
    public final void m18580B0(AboutLicenseViewModel.d.InterfaceC10918d.a state) {
        Animation.f32811a.m29574o(m18619s0(), true, new View[]{this.icon, this.licenseStatus, this.licenseDescription, this.licenseKeyLayout, this.licenseOption, this.primaryButton, this.neutralButton, this.cardBindLicense}, true, new C5030l(state));
    }

    /* JADX INFO: renamed from: C0 */
    public final void m18581C0(AboutLicenseViewModel.d.InterfaceC10918d.b state) {
        Animation.f32811a.m29574o(m18619s0(), true, new View[]{this.icon, this.licenseStatus, this.licenseDescription, this.licenseKeyLayout, this.licenseOption, this.primaryButton, this.neutralButton}, true, new C5031m(state));
    }

    /* JADX INFO: renamed from: D0 */
    public final void m18582D0(AboutLicenseViewModel.d.InterfaceC10918d.c state) {
        Animation.f32811a.m29574o(m18619s0(), true, new View[]{this.icon, this.licenseStatus, this.licenseDescription, this.licenseKeyLayout, this.licenseOption, this.neutralButton}, true, new C5032n(state));
    }

    /* JADX INFO: renamed from: E0 */
    public final void m18583E0(String licenseKeyOwner, final String bindLicenseUrl) {
        Button button;
        if (licenseKeyOwner != null || bindLicenseUrl == null) {
            ViewGroup viewGroup = this.cardBindLicense;
            if (viewGroup != null) {
                VisibilityExtensions.m13035b(viewGroup, false, 1, null);
                return;
            }
            return;
        }
        ViewGroup viewGroup2 = this.cardBindLicense;
        if (viewGroup2 != null) {
            VisibilityExtensions.m13036c(viewGroup2);
        }
        ViewGroup viewGroup3 = this.cardBindLicense;
        if (viewGroup3 == null || (button = (Button) viewGroup3.findViewById(C7990f.f28059t1)) == null) {
            return;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: W1.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AboutLicenseFragment.m18545G0(this.f11520e, bindLicenseUrl, view);
            }
        });
    }

    /* JADX INFO: renamed from: H0 */
    public final void m18584H0(AboutLicenseViewModel.d.InterfaceC10918d.e state) {
        Animation.f32811a.m29574o(m18619s0(), true, new View[]{this.icon, this.licenseStatus, this.licenseDescription, this.licenseKeyLayout, this.licenseOption, this.primaryButton, this.neutralButton, this.cardBindLicense}, true, new C5033o(state));
    }

    /* JADX INFO: renamed from: I0 */
    public final void m18585I0(AboutLicenseViewModel.d.InterfaceC10918d.f state) {
        Animation.f32811a.m29574o(m18619s0(), true, new View[]{this.icon, this.licenseStatus, this.licenseDescription, this.licenseKeyLayout, this.licenseOption, this.primaryButton, this.neutralButton}, true, new C5034p(state));
    }

    /* JADX INFO: renamed from: J0 */
    public final void m18586J0(AboutLicenseViewModel.d.InterfaceC10918d.g state) {
        Animation.f32811a.m29574o(m18619s0(), true, new View[]{this.icon, this.licenseStatus, this.licenseDescription, this.licenseOption, this.primaryButton, this.neutralButton, this.cardTrial, this.buttonTrial}, true, new C5035q(state));
    }

    /* JADX INFO: renamed from: K0 */
    public final void m18587K0(final String licenseKey) {
        LinearLayout linearLayout;
        final LinearLayout linearLayout2 = this.licenseKeyLayout;
        if (linearLayout2 == null || (linearLayout = this.licenseKeyTouchArea) == null) {
            return;
        }
        if (licenseKey == null) {
            linearLayout.setOnTouchListener(null);
            VisibilityExtensions.m13035b(linearLayout2, false, 1, null);
        } else {
            VisibilityExtensions.m13036c(linearLayout2);
            final TextView textView = (TextView) linearLayout2.findViewById(C7990f.f28031q6);
            textView.setText(FragmentExtensions.m23996e(this, C7996l.f29634a, new Object[]{m18622w0(licenseKey)}, null, 4, null));
            linearLayout.setOnTouchListener(new View.OnTouchListener() { // from class: W1.c
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return AboutLicenseFragment.m18553M0(linearLayout2, licenseKey, textView, this, view, motionEvent);
                }
            });
        }
    }

    /* JADX INFO: renamed from: N0 */
    public final void m18588N0(AboutLicenseViewModel.d.InterfaceC10918d state) {
        TextView textView;
        String strM23996e;
        TextView textView2 = this.licenseDescription;
        if (textView2 == null || (textView = this.licenseStatus) == null) {
            return;
        }
        boolean z9 = state instanceof AboutLicenseViewModel.d.InterfaceC10918d.c;
        if (z9) {
            strM23996e = FragmentExtensions.m23996e(this, C7996l.f28836H, new Object[0], null, 4, null);
        } else if (state instanceof AboutLicenseViewModel.d.InterfaceC10918d.g) {
            strM23996e = FragmentExtensions.m23996e(this, C7996l.f28750F, new Object[0], null, 4, null);
        } else if (state instanceof AboutLicenseViewModel.d.InterfaceC10918d.a) {
            strM23996e = FragmentExtensions.m23996e(this, m18608i1(((AboutLicenseViewModel.d.InterfaceC10918d.a) state).getLicenseType()), new Object[0], null, 4, null);
        } else if (state instanceof AboutLicenseViewModel.d.InterfaceC10918d.e) {
            strM23996e = FragmentExtensions.m23996e(this, m18608i1(((AboutLicenseViewModel.d.InterfaceC10918d.e) state).getLicenseType()), new Object[0], null, 4, null);
        } else if (state instanceof AboutLicenseViewModel.d.InterfaceC10918d.i) {
            strM23996e = FragmentExtensions.m23996e(this, m18608i1(((AboutLicenseViewModel.d.InterfaceC10918d.i) state).getLicenseType()), new Object[0], null, 4, null);
        } else if (state instanceof AboutLicenseViewModel.d.InterfaceC10918d.j) {
            strM23996e = FragmentExtensions.m23996e(this, m18610j1(((AboutLicenseViewModel.d.InterfaceC10918d.j) state).getSubscriptionType()), new Object[0], null, 4, null);
        } else if (state instanceof AboutLicenseViewModel.d.InterfaceC10918d.k) {
            strM23996e = FragmentExtensions.m23996e(this, m18610j1(((AboutLicenseViewModel.d.InterfaceC10918d.k) state).getSubscriptionType()), new Object[0], null, 4, null);
        } else {
            if (!(state instanceof AboutLicenseViewModel.d.InterfaceC10918d.f) && !(state instanceof AboutLicenseViewModel.d.InterfaceC10918d.b) && !(state instanceof AboutLicenseViewModel.d.InterfaceC10918d.l)) {
                throw new NoWhenBranchMatchedException();
            }
            strM23996e = FragmentExtensions.m23996e(this, C7996l.f28962K, new Object[0], null, 4, null);
        }
        textView.setText(strM23996e);
        SpannableStringBuilder spannableStringBuilderM18601f0 = null;
        if (z9) {
            VisibilityExtensions.m13035b(textView2, false, 1, null);
        } else {
            VisibilityExtensions.m13036c(textView2);
        }
        Context context = textView2.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        int iM40365a = ColorExtensions.m40365a(context, C7986b.f27273G);
        if (state instanceof AboutLicenseViewModel.d.InterfaceC10918d.g) {
            spannableStringBuilderM18601f0 = m18601f0(new SpannableStringBuilder(), FragmentExtensions.m23996e(this, C7996l.f28793G, new Object[0], null, 4, null), iM40365a);
        } else if ((state instanceof AboutLicenseViewModel.d.InterfaceC10918d.l) || (state instanceof AboutLicenseViewModel.d.InterfaceC10918d.k) || (state instanceof AboutLicenseViewModel.d.InterfaceC10918d.i) || (state instanceof AboutLicenseViewModel.d.InterfaceC10918d.j)) {
            spannableStringBuilderM18601f0 = m18609j0(new SpannableStringBuilder(), (AboutLicenseViewModel.d.InterfaceC10918d.h) state);
        } else if (state instanceof AboutLicenseViewModel.d.InterfaceC10918d.a) {
            spannableStringBuilderM18601f0 = m18601f0(SpannableStringBuilderExtensions.m39836a(SpannableStringBuilderExtensions.m39836a(m18609j0(new SpannableStringBuilder(), (AboutLicenseViewModel.d.InterfaceC10918d.h) state))), FragmentExtensions.m23996e(this, C7996l.f28535A, new Object[0], null, 4, null), iM40365a);
        } else if (state instanceof AboutLicenseViewModel.d.InterfaceC10918d.e) {
            spannableStringBuilderM18601f0 = m18601f0(SpannableStringBuilderExtensions.m39836a(SpannableStringBuilderExtensions.m39836a(m18609j0(new SpannableStringBuilder(), (AboutLicenseViewModel.d.InterfaceC10918d.h) state))), FragmentExtensions.m23996e(this, C7996l.f28664D, new Object[0], null, 4, null), iM40365a);
        } else if (!z9) {
            if (state instanceof AboutLicenseViewModel.d.InterfaceC10918d.b) {
                spannableStringBuilderM18601f0 = m18601f0(SpannableStringBuilderExtensions.m39836a(SpannableStringBuilderExtensions.m39836a(m18609j0(new SpannableStringBuilder(), (AboutLicenseViewModel.d.InterfaceC10918d.h) state))), FragmentExtensions.m23996e(this, C7996l.f28535A, new Object[0], null, 4, null), iM40365a);
            } else {
                if (!(state instanceof AboutLicenseViewModel.d.InterfaceC10918d.f)) {
                    throw new NoWhenBranchMatchedException();
                }
                spannableStringBuilderM18601f0 = m18601f0(SpannableStringBuilderExtensions.m39836a(SpannableStringBuilderExtensions.m39836a(m18609j0(new SpannableStringBuilder(), (AboutLicenseViewModel.d.InterfaceC10918d.h) state))), FragmentExtensions.m23996e(this, C7996l.f28664D, new Object[0], null, 4, null), iM40365a);
            }
        }
        textView2.setText(spannableStringBuilderM18601f0);
    }

    /* JADX INFO: renamed from: O0 */
    public final void m18589O0(final InterfaceC5020b strategy) {
        Button button = this.neutralButton;
        if (button == null) {
            return;
        }
        boolean z9 = strategy instanceof InterfaceC5020b.b;
        int i10 = 0;
        if ((!z9 ? strategy : null) == null) {
            VisibilityExtensions.m13035b(button, false, 1, null);
            return;
        }
        VisibilityExtensions.m13036c(button);
        if (strategy instanceof InterfaceC5020b.c) {
            i10 = C7996l.f30277p;
        } else if (strategy instanceof InterfaceC5020b.AlreadyPurchased) {
            i10 = C7996l.f29762d;
        } else if (!z9) {
            throw new NoWhenBranchMatchedException();
        }
        button.setText(i10);
        button.setOnClickListener(new View.OnClickListener() { // from class: W1.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AboutLicenseFragment.m18557P0(strategy, this, view);
            }
        });
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m18590Q0(AboutLicenseViewModel.d.InterfaceC10918d.i state) {
        Animation.f32811a.m29574o(m18619s0(), true, new View[]{this.icon, this.licenseStatus, this.licenseDescription, this.licenseOption, this.licenseKeyLayout, this.primaryButton, this.neutralButton, this.cardBindLicense}, true, new C5038t(state));
    }

    /* JADX INFO: renamed from: R0 */
    public final void m18591R0(AboutLicenseViewModel.d.InterfaceC10918d.j state) {
        Animation.f32811a.m29574o(m18619s0(), true, new View[]{this.icon, this.licenseStatus, this.licenseDescription, this.licenseOption, this.licenseKeyLayout, this.primaryButton, this.neutralButton, this.cardBindLicense}, true, new C5039u(state));
    }

    /* JADX INFO: renamed from: S0 */
    public final void m18592S0(AboutLicenseViewModel.d.InterfaceC10918d.k state) {
        Animation.f32811a.m29574o(m18619s0(), true, new View[]{this.icon, this.licenseStatus, this.licenseDescription, this.licenseOption, this.licenseKeyLayout, this.primaryButton, this.neutralButton, this.cardBindLicense}, true, new C5040v(state));
    }

    /* JADX INFO: renamed from: T0 */
    public final void m18593T0(AbstractC5021c config) {
        ImageView imageView = this.licenseOption;
        if (imageView == null) {
            return;
        }
        final PopupInterface2 popupInterface2M7711a = PopupPackager2.m7711a(imageView, C7992h.f28487l, new C5041w(config, this, imageView));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: W1.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AboutLicenseFragment.m18563U0(popupInterface2M7711a, view);
            }
        });
    }

    /* JADX INFO: renamed from: V0 */
    public final void m18594V0(final InterfaceC5022d strategy) {
        final Button button = this.primaryButton;
        if (button == null) {
            return;
        }
        boolean z9 = strategy instanceof InterfaceC5022d.b;
        int i10 = 0;
        if ((!z9 ? strategy : null) == null) {
            VisibilityExtensions.m13035b(button, false, 1, null);
            return;
        }
        VisibilityExtensions.m13036c(button);
        if (strategy instanceof InterfaceC5022d.Buy) {
            i10 = C7996l.f29805e;
        } else if (strategy instanceof InterfaceC5022d.Renew) {
            i10 = C7996l.f30406s;
        } else if (strategy instanceof InterfaceC5022d.Upgrade) {
            i10 = C7996l.f29046M;
        } else if (!z9) {
            throw new NoWhenBranchMatchedException();
        }
        button.setText(i10);
        button.setOnClickListener(new View.OnClickListener() { // from class: W1.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AboutLicenseFragment.m18566W0(strategy, this, button, view);
            }
        });
    }

    /* JADX INFO: renamed from: X0 */
    public final void m18595X0(AboutLicenseViewModel.d.InterfaceC10918d state) {
        Boolean available;
        Button button;
        Context context = getContext();
        if (context == null) {
            return;
        }
        if (!(state instanceof AboutLicenseViewModel.d.InterfaceC10918d.g)) {
            ViewGroup viewGroup = this.cardTrial;
            if (viewGroup != null) {
                VisibilityExtensions.m13035b(viewGroup, false, 1, null);
            }
            Button button2 = this.buttonTrial;
            if (button2 != null) {
                VisibilityExtensions.m13035b(button2, false, 1, null);
                return;
            }
            return;
        }
        AboutLicenseViewModel.d.InterfaceC10918d.g gVar = (AboutLicenseViewModel.d.InterfaceC10918d.g) state;
        ExtTrialInfo extTrialInfo = gVar.getExtTrialInfo();
        if (extTrialInfo == null || (available = extTrialInfo.getAvailable()) == null || BooleanExtensions.m39794b(available.booleanValue()) == null) {
            ViewGroup viewGroup2 = this.cardTrial;
            if (viewGroup2 != null) {
                VisibilityExtensions.m13035b(viewGroup2, false, 1, null);
            }
            Button button3 = this.buttonTrial;
            if (button3 != null) {
                VisibilityExtensions.m13035b(button3, false, 1, null);
                return;
            }
            return;
        }
        Integer durationInDays = gVar.getExtTrialInfo().getDurationInDays();
        if (durationInDays == null || durationInDays.intValue() <= 0) {
            durationInDays = null;
        }
        final C5042x c5042x = new C5042x(state);
        if (durationInDays == null) {
            ViewGroup viewGroup3 = this.cardTrial;
            if (viewGroup3 != null) {
                VisibilityExtensions.m13035b(viewGroup3, false, 1, null);
            }
            Button button4 = this.buttonTrial;
            if (button4 != null) {
                VisibilityExtensions.m13036c(button4);
            }
            Button button5 = this.buttonTrial;
            if (button5 != null) {
                button5.setText(C7996l.f30191n);
            }
            Button button6 = this.buttonTrial;
            if (button6 != null) {
                button6.setOnClickListener(new View.OnClickListener() { // from class: W1.f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AboutLicenseFragment.m18571Z0(c5042x, view);
                    }
                });
                return;
            }
            return;
        }
        Button button7 = this.buttonTrial;
        if (button7 != null) {
            VisibilityExtensions.m13035b(button7, false, 1, null);
        }
        ViewGroup viewGroup4 = this.cardTrial;
        if (viewGroup4 != null) {
            VisibilityExtensions.m13036c(viewGroup4);
        }
        ViewGroup viewGroup5 = this.cardTrial;
        TextView textView = viewGroup5 != null ? (TextView) viewGroup5.findViewById(C7990f.f27658I9) : null;
        if (textView != null) {
            int i10 = C7996l.f29004L;
            textView.setText(i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[0], 0)), 63));
        }
        ViewGroup viewGroup6 = this.cardTrial;
        TextView textView2 = viewGroup6 != null ? (TextView) viewGroup6.findViewById(C7990f.f27647H9) : null;
        if (textView2 != null) {
            textView2.setText(StringExtensions4.m40389c(context, C7994j.f28508b, durationInDays.intValue(), 0, durationInDays));
        }
        ViewGroup viewGroup7 = this.cardTrial;
        if (viewGroup7 == null || (button = (Button) viewGroup7.findViewById(C7990f.f27636G9)) == null) {
            return;
        }
        button.setText(StringExtensions4.m40389c(context, C7994j.f28507a, durationInDays.intValue(), 0, durationInDays));
        button.setOnClickListener(new View.OnClickListener() { // from class: W1.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AboutLicenseFragment.m18569Y0(c5042x, view);
            }
        });
    }

    /* JADX INFO: renamed from: a1 */
    public final void m18596a1(AboutLicenseViewModel.d.InterfaceC10918d.l state) {
        Animation.f32811a.m29574o(m18619s0(), true, new View[]{this.icon, this.licenseStatus, this.licenseDescription, this.licenseKeyLayout, this.licenseOption, this.primaryButton, this.neutralButton}, true, new C5043y(state));
    }

    /* JADX INFO: renamed from: b1 */
    public final void m18597b1() {
        Animation animation = Animation.f32811a;
        View[] viewArrM18619s0 = m18619s0();
        Animation.m29562l(animation, (View[]) Arrays.copyOf(viewArrM18619s0, viewArrM18619s0.length), true, 0L, null, 8, null);
        animation.m29570f(new View[]{this.preloader}, true, 0L);
        AnimationView animationView = this.preloader;
        if (animationView != null) {
            animationView.m24170d();
        }
    }

    /* JADX INFO: renamed from: c1 */
    public final void m18598c1() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "License reactivated dialog", null, null, C5044z.f17644e, 4, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d1 */
    public final void m18599d1() {
        DefaultSnackbarWrapper defaultSnackbarWrapper = this.cantUpdateLicenseSnack;
        if (defaultSnackbarWrapper != null) {
            if (defaultSnackbarWrapper != null) {
                defaultSnackbarWrapper.m15552d();
                return;
            }
            return;
        }
        View view = getView();
        if (view == null) {
            return;
        }
        View viewFindViewById = view.findViewById(C7990f.f27851a4);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        DefaultSnackbarWrapper defaultSnackbarWrapperM14355j = ((Snack) SnackMessageBuilder.a.m14392a((SnackMessageBuilder) ((Snack) ((Snack) SnackMessageBuilder.a.m14393b(new Snack(viewFindViewById), C7989e.f27447d1, false, 2, null)).m14366v(FragmentExtensions.m23996e(this, C7996l.f30578w, new Object[0], null, 4, null))).m14356k(0), true, null, 2, null)).m14355j();
        this.cantUpdateLicenseSnack = defaultSnackbarWrapperM14355j;
        if (defaultSnackbarWrapperM14355j != null) {
            defaultSnackbarWrapperM14355j.m15552d();
        }
    }

    /* JADX INFO: renamed from: e1 */
    public final void m18600e1() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        RelatedToLicenseExtensions.m39466b(this, activity, mo9433c(), new C5010A());
    }

    /* JADX INFO: renamed from: f0 */
    public final SpannableStringBuilder m18601f0(SpannableStringBuilder spannableStringBuilder, String str, @ColorInt int i10) {
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(i10), 0, str.length(), 33);
        SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) spannableString);
        Intrinsics3.m34266f(spannableStringBuilderAppend, "append(...)");
        return spannableStringBuilderAppend;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f1 */
    public final void m18602f1() {
        DefaultSnackbarWrapper defaultSnackbarWrapper = this.checkingLicenseSnack;
        if (defaultSnackbarWrapper != null) {
            if (defaultSnackbarWrapper != null) {
                defaultSnackbarWrapper.m15552d();
                return;
            }
            return;
        }
        View view = getView();
        if (view == null) {
            return;
        }
        View viewFindViewById = view.findViewById(C7990f.f27851a4);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        DefaultSnackbarWrapper defaultSnackbarWrapperM14355j = ((Snack) ((Snack) new Snack(viewFindViewById).m14366v(FragmentExtensions.m23996e(this, C7996l.f30621x, new Object[0], null, 4, null))).m14356k(-2)).m14355j();
        this.checkingLicenseSnack = defaultSnackbarWrapperM14355j;
        if (defaultSnackbarWrapperM14355j != null) {
            defaultSnackbarWrapperM14355j.m15552d();
        }
    }

    /* JADX INFO: renamed from: g0 */
    public final SpannableStringBuilder m18603g0(SpannableStringBuilder spannableStringBuilder, Integer num, Integer num2) {
        if (num == null || num2 == null) {
            return spannableStringBuilder;
        }
        SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) FragmentExtensions.m23996e(this, C7996l.f29848f, new Object[]{num, num2}, null, 4, null));
        Intrinsics3.m34266f(spannableStringBuilderAppend, "append(...)");
        return spannableStringBuilderAppend;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g1 */
    public final void m18604g1() {
        DefaultSnackbarWrapper defaultSnackbarWrapper = this.failedResetLicenseSnack;
        if (defaultSnackbarWrapper != null) {
            if (defaultSnackbarWrapper != null) {
                defaultSnackbarWrapper.m15552d();
                return;
            }
            return;
        }
        View view = getView();
        if (view == null) {
            return;
        }
        View viewFindViewById = view.findViewById(C7990f.f27851a4);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        DefaultSnackbarWrapper defaultSnackbarWrapperM14355j = ((Snack) SnackMessageBuilder.a.m14392a((SnackMessageBuilder) ((Snack) ((Snack) SnackMessageBuilder.a.m14393b(new Snack(viewFindViewById), C7989e.f27447d1, false, 2, null)).m14366v(FragmentExtensions.m23996e(this, C7996l.f30664y, new Object[0], null, 4, null))).m14356k(0), true, null, 2, null)).m14355j();
        this.failedResetLicenseSnack = defaultSnackbarWrapperM14355j;
        if (defaultSnackbarWrapperM14355j != null) {
            defaultSnackbarWrapperM14355j.m15552d();
        }
    }

    /* JADX INFO: renamed from: h0 */
    public final SpannableStringBuilder m18605h0(SpannableStringBuilder spannableStringBuilder, PlusState.l lVar) {
        if (lVar instanceof PlusState.l.b) {
            return spannableStringBuilder;
        }
        if (lVar instanceof PlusState.l.WithExpirationDate) {
            SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) FragmentExtensions.m23996e(this, C7996l.f29088N, new Object[]{DateFormatter.f12866a.m14343b(((PlusState.l.WithExpirationDate) lVar).getDate(), f17538G, m18577u0(), DateFormatStrategy.Date)}, null, 4, null));
            Intrinsics3.m34266f(spannableStringBuilderAppend, "append(...)");
            return SpannableStringBuilderExtensions.m39836a(spannableStringBuilderAppend);
        }
        if (lVar instanceof PlusState.l.a) {
            SpannableStringBuilder spannableStringBuilderAppend2 = spannableStringBuilder.append((CharSequence) FragmentExtensions.m23996e(this, C7996l.f30234o, new Object[0], null, 4, null));
            Intrinsics3.m34266f(spannableStringBuilderAppend2, "append(...)");
            return SpannableStringBuilderExtensions.m39836a(spannableStringBuilderAppend2);
        }
        if (!(lVar instanceof PlusState.l.WithNextBillingDate)) {
            throw new NoWhenBranchMatchedException();
        }
        SpannableStringBuilder spannableStringBuilderAppend3 = spannableStringBuilder.append((CharSequence) FragmentExtensions.m23996e(this, C7996l.f30320q, new Object[]{DateFormatter.f12866a.m14343b(((PlusState.l.WithNextBillingDate) lVar).getDate(), f17538G, m18577u0(), DateFormatStrategy.Date)}, null, 4, null));
        Intrinsics3.m34266f(spannableStringBuilderAppend3, "append(...)");
        return SpannableStringBuilderExtensions.m39836a(spannableStringBuilderAppend3);
    }

    /* JADX INFO: renamed from: h1 */
    public final void m18606h1(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Reset license dialog", null, sourceView, new C5011B(), 4, null);
    }

    /* JADX INFO: renamed from: i0 */
    public final SpannableStringBuilder m18607i0(SpannableStringBuilder spannableStringBuilder, String str) {
        SpannableStringBuilder spannableStringBuilderAppend;
        String str2;
        if (str == null || (str2 = (String) StringExtensions3.m39841e(str)) == null) {
            spannableStringBuilderAppend = null;
        } else {
            spannableStringBuilderAppend = (StringsJVM.m8997y(spannableStringBuilder) ? spannableStringBuilder : SpannableStringBuilderExtensions.m39836a(spannableStringBuilder)).append((CharSequence) FragmentExtensions.m23996e(this, C7996l.f30363r, new Object[]{str2}, null, 4, null));
        }
        return spannableStringBuilderAppend == null ? spannableStringBuilder : spannableStringBuilderAppend;
    }

    @StringRes
    /* JADX INFO: renamed from: i1 */
    public final int m18608i1(PlusState.m mVar) {
        switch (C5023e.f17593b[mVar.ordinal()]) {
            case 1:
                return C7996l.f28836H;
            case 2:
                return C7996l.f28878I;
            case 3:
                return C7996l.f28707E;
            case 4:
                return C7996l.f28920J;
            case 5:
                return C7996l.f30707z;
            case 6:
                return C7996l.f28578B;
            case 7:
                return C7996l.f28621C;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: j0 */
    public final SpannableStringBuilder m18609j0(SpannableStringBuilder spannableStringBuilder, AboutLicenseViewModel.d.InterfaceC10918d.h hVar) {
        if (hVar instanceof AboutLicenseViewModel.d.InterfaceC10918d.InterfaceC10919d) {
            m18605h0(spannableStringBuilder, ((AboutLicenseViewModel.d.InterfaceC10918d.InterfaceC10919d) hVar).getLicenseDuration());
        } else if (hVar instanceof AboutLicenseViewModel.d.InterfaceC10918d.m) {
            m18611k0(spannableStringBuilder, ((AboutLicenseViewModel.d.InterfaceC10918d.m) hVar).getExpirationDate());
        }
        m18603g0(spannableStringBuilder, hVar.getLicenseDeviceCount(), hVar.getLicenseMaxDeviceCount());
        m18607i0(spannableStringBuilder, hVar.getLicenseKeyOwner());
        return spannableStringBuilder;
    }

    @StringRes
    /* JADX INFO: renamed from: j1 */
    public final int m18610j1(PlusState.r rVar) {
        switch (C5023e.f17592a[rVar.ordinal()]) {
            case 1:
                return C7996l.f28836H;
            case 2:
                return C7996l.f28878I;
            case 3:
                return C7996l.f28707E;
            case 4:
                return C7996l.f28920J;
            case 5:
                return C7996l.f30707z;
            case 6:
                return C7996l.f28578B;
            case 7:
                return C7996l.f28621C;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: k0 */
    public final SpannableStringBuilder m18611k0(SpannableStringBuilder spannableStringBuilder, Date date) {
        if (date == null) {
            return spannableStringBuilder;
        }
        SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) FragmentExtensions.m23996e(this, C7996l.f29088N, new Object[]{DateFormatter.f12866a.m14343b(date, f17538G, m18577u0(), DateFormatStrategy.Date)}, null, 4, null));
        Intrinsics3.m34266f(spannableStringBuilderAppend, "append(...)");
        return SpannableStringBuilderExtensions.m39836a(spannableStringBuilderAppend);
    }

    /* JADX INFO: renamed from: l0 */
    public final boolean m18612l0(PlusState.m mVar) {
        return mVar == PlusState.m.Custom;
    }

    /* JADX INFO: renamed from: m0 */
    public final boolean m18613m0(PlusState.r rVar) {
        return rVar == PlusState.r.Custom;
    }

    /* JADX INFO: renamed from: n0 */
    public final void m18614n0() {
        m18616p0();
        m18615o0();
        m18617q0();
        this.checkingLicenseSnack = null;
        this.cantUpdateLicenseSnack = null;
        this.failedResetLicenseSnack = null;
    }

    /* JADX INFO: renamed from: o0 */
    public final void m18615o0() {
        DefaultSnackbarWrapper defaultSnackbarWrapper = this.cantUpdateLicenseSnack;
        if (defaultSnackbarWrapper != null) {
            defaultSnackbarWrapper.m15549a();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28288Z, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Bus.a.m35008c(m18537A(), this.subscriptions, false, 2, null);
        m18614n0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        m18621v0().m5414s(true);
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.subscriptions.add(m18537A().mo35002b(Reflection.m34216b(CheckActivationEvent.class), false, true, true, new C5027i(this)));
        this.subscriptions.add(m18537A().mo35002b(Reflection.m34216b(ActivateLicenseEvent.class), true, true, true, new C5028j(this)));
        this.primaryButton = (Button) view.findViewById(C7990f.f28005o2);
        this.neutralButton = (Button) view.findViewById(C7990f.f27994n2);
        this.licenseStatus = (TextView) view.findViewById(C7990f.f28064t6);
        this.licenseDescription = (TextView) view.findViewById(C7990f.f28009o6);
        this.preloader = (AnimationView) view.findViewById(C7990f.f28109x7);
        this.licenseOption = (ImageView) view.findViewById(C7990f.f28053s6);
        this.licenseKeyLayout = (LinearLayout) view.findViewById(C7990f.f28020p6);
        this.licenseKeyTouchArea = (LinearLayout) view.findViewById(C7990f.f28042r6);
        this.icon = (ImageView) view.findViewById(C7990f.f27797V5);
        this.cardTrial = (ViewGroup) view.findViewById(C7990f.f27694M1);
        this.buttonTrial = (Button) view.findViewById(C7990f.f27639H1);
        this.cardBindLicense = (ViewGroup) view.findViewById(C7990f.f27683L1);
        m18597b1();
        m18623x0();
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m18621v0(), null, 1, null);
    }

    /* JADX INFO: renamed from: p0 */
    public final void m18616p0() {
        DefaultSnackbarWrapper defaultSnackbarWrapper = this.checkingLicenseSnack;
        if (defaultSnackbarWrapper != null) {
            defaultSnackbarWrapper.m15549a();
        }
    }

    /* JADX INFO: renamed from: q0 */
    public final void m18617q0() {
        DefaultSnackbarWrapper defaultSnackbarWrapper = this.failedResetLicenseSnack;
        if (defaultSnackbarWrapper != null) {
            defaultSnackbarWrapper.m15549a();
        }
    }

    /* JADX INFO: renamed from: r0 */
    public final void m18618r0() {
        Button button = this.primaryButton;
        if (button != null) {
            VisibilityExtensions.m13035b(button, false, 1, null);
        }
        m18589O0(InterfaceC5020b.c.f17577a);
        m18593T0(AbstractC5021c.b.f17584f);
        ViewGroup viewGroup = this.cardTrial;
        if (viewGroup != null) {
            VisibilityExtensions.m13035b(viewGroup, false, 1, null);
        }
        Button button2 = this.buttonTrial;
        if (button2 != null) {
            VisibilityExtensions.m13035b(button2, false, 1, null);
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final View[] m18619s0() {
        return new View[]{this.icon, this.primaryButton, this.neutralButton, this.licenseStatus, this.licenseDescription, this.licenseKeyLayout, this.licenseOption, this.preloader, this.cardTrial, this.buttonTrial, this.cardBindLicense};
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.LicenseSettingsScreen;
    }

    /* JADX INFO: renamed from: v0 */
    public final AboutLicenseViewModel m18621v0() {
        return (AboutLicenseViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: w0 */
    public final String m18622w0(String str) {
        if (str.length() <= 2) {
            return str;
        }
        String strSubstring = str.substring(0, 2);
        Intrinsics3.m34266f(strSubstring, "substring(...)");
        String strSubstring2 = str.substring(Math.min(2, str.length() - 2), str.length() - 2);
        Intrinsics3.m34266f(strSubstring2, "substring(...)");
        String strM8872f = new Regex4(".").m8872f(strSubstring2, "*");
        String strSubstring3 = str.substring(Math.max(2, str.length() - 2), str.length());
        Intrinsics3.m34266f(strSubstring3, "substring(...)");
        return strSubstring + strM8872f + strSubstring3;
    }

    /* JADX INFO: renamed from: x0 */
    public final void m18623x0() {
        m18621v0().m5407l().observe(getViewLifecycleOwner(), new C5029k(new C5024f()));
        RealTimeLiveData<Unit> realTimeLiveDataM5408m = m18621v0().m5408m();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5408m.observe(viewLifecycleOwner, new C5029k(new C5025g()));
    }

    /* JADX INFO: renamed from: y0 */
    public final void m18624y0(ActivateLicenseEvent event) {
        m18537A().mo35004d(Reflection.m34216b(event.getClass()));
        m18621v0().m5416u();
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        RelatedToLicenseExtensions.m39466b(this, activity, mo9433c(), new C5026h(event));
    }
}
