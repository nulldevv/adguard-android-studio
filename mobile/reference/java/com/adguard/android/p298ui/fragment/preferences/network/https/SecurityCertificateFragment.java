package com.adguard.android.p298ui.fragment.preferences.network.https;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.StringRes;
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
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.activity.HttpsCaActivationActivity;
import com.adguard.android.p298ui.activity.HttpsCaInstallationActivity;
import com.adguard.android.p298ui.fragment.preferences.network.https.SecurityCertificateFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p025C4.MessageViewPackager;
import p025C4.SceneDialogPackager2;
import p025C4.SceneDialogPackager3;
import p026C5.OptionalHolder;
import p032D1.Links;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p045E4.ActButtons;
import p045E4.ActButtons3;
import p055F4.DefaultActPackager;
import p086I5.RootState;
import p090J.HttpsCertificateMoveResult;
import p090J.HttpsCertificateRemoveResult;
import p090J.HttpsFilteringManager;
import p090J.MagiskHelper;
import p090J.RootGeneration;
import p090J.SecurityCertificateType;
import p115L4.PopupInterface2;
import p115L4.PopupItem;
import p115L4.PopupPackager;
import p115L4.PopupPackager2;
import p152P1.BackButtonTelemetryTrackingFragment;
import p183S2.SecurityCertificateViewModel;
import p225W4.VisibilityExtensions;
import p266a5.Snack;
import p278b2.DateUtils;
import p278b2.RelatedToHttpsFiltering;
import p278b2.RelatedToHttpsFilteringExtension;
import p281b5.DefaultSnackbarWrapper;
import p315e.C7986b;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7992h;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p343g5.FileManagerWrapper;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p354h5.Animation;
import p376j5.CustomizableLinkMovementMethod;
import p385k3.AndroidVersion;
import p407m3.SerialWorkExecutor2;
import p407m3.Threading;
import p442p5.StartImage;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.DI;
import p506v3.FragmentExtensions3;
import p506v3.ViewModelFactory;
import p538y3.ColorExtensions;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p539y4.SceneDialog;
import p557N4.AbstractC1350S;
import p557N4.C1384v;
import p557N4.DividerHandlers;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.UniversalViewHolder;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: SecurityCertificateFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000Ê\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 ±\u00012\u00020\u00012\u00020\u0002:\u000e²\u0001³\u0001´\u0001µ\u0001¶\u0001·\u0001¸\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0004J/\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00132\u000e\u0010\u0017\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00132\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u000fH\u0016¢\u0006\u0004\b!\u0010\u0004J\u001f\u0010$\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u000fH\u0002¢\u0006\u0004\b&\u0010\u0004J\u001f\u0010(\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b(\u0010%J\u001d\u0010,\u001a\u00020+2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\"0)H\u0002¢\u0006\u0004\b,\u0010-J\u0019\u0010/\u001a\u00020\u000f2\b\b\u0001\u0010.\u001a\u00020\u0013H\u0002¢\u0006\u0004\b/\u00100JC\u00109\u001a\u00020\u000f2\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u00020\u00132\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u000f062\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u000f06H\u0002¢\u0006\u0004\b9\u0010:J/\u0010?\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020\u00132\u0006\u0010<\u001a\u00020\u00132\u0006\u0010>\u001a\u00020=2\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b?\u0010@J\u001f\u0010B\u001a\u00020\u000f2\u0006\u0010>\u001a\u00020=2\u0006\u0010A\u001a\u00020\u000bH\u0002¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020\u000bH\u0002¢\u0006\u0004\bD\u0010EJ\u001f\u0010H\u001a\u00020\u000f2\u0006\u0010G\u001a\u00020F2\u0006\u0010A\u001a\u00020\u000bH\u0002¢\u0006\u0004\bH\u0010IJ\u001f\u0010J\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010A\u001a\u00020\u000bH\u0002¢\u0006\u0004\bJ\u0010KJ\u0013\u0010L\u001a\u00020\u0013*\u00020FH\u0003¢\u0006\u0004\bL\u0010MJ\u0013\u0010N\u001a\u00020\u0013*\u00020FH\u0003¢\u0006\u0004\bN\u0010MJ\u0013\u0010O\u001a\u00020\u0013*\u00020FH\u0003¢\u0006\u0004\bO\u0010MJ\u0013\u0010P\u001a\u00020\u0013*\u00020FH\u0003¢\u0006\u0004\bP\u0010MJ1\u0010T\u001a\u0006\u0012\u0002\b\u00030S2\b\b\u0001\u0010Q\u001a\u00020\u00132\b\b\u0001\u0010R\u001a\u00020\u00132\b\u0010G\u001a\u0004\u0018\u00010FH\u0002¢\u0006\u0004\bT\u0010UJ\u001d\u0010X\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030S0W*\u00020VH\u0002¢\u0006\u0004\bX\u0010YJ\u001d\u0010[\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030S0W*\u00020ZH\u0002¢\u0006\u0004\b[\u0010\\J\u001d\u0010^\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030S0W*\u00020]H\u0002¢\u0006\u0004\b^\u0010_J\u001d\u0010a\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030S0W*\u00020`H\u0002¢\u0006\u0004\ba\u0010bJ\u001d\u0010d\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030S0W*\u00020cH\u0002¢\u0006\u0004\bd\u0010eJ\u001d\u0010g\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030S0W*\u00020fH\u0002¢\u0006\u0004\bg\u0010hJ\u001d\u0010j\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030S0W*\u00020iH\u0002¢\u0006\u0004\bj\u0010kJ\u001d\u0010m\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030S0W*\u00020lH\u0002¢\u0006\u0004\bm\u0010nJ\u001d\u0010p\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030S0W*\u00020oH\u0002¢\u0006\u0004\bp\u0010qJ\u001d\u0010s\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030S0W*\u00020rH\u0002¢\u0006\u0004\bs\u0010tJ\u001d\u0010v\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030S0W*\u00020uH\u0002¢\u0006\u0004\bv\u0010wJ\u001d\u0010y\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030S0W*\u00020xH\u0002¢\u0006\u0004\by\u0010zJ\u001d\u0010|\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030S0W*\u00020{H\u0002¢\u0006\u0004\b|\u0010}J\u001e\u0010\u007f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030S0W*\u00020~H\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J!\u0010\u0082\u0001\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030S0W*\u00030\u0081\u0001H\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0019\u0010\u0084\u0001\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020\u000bH\u0002¢\u0006\u0005\b\u0084\u0001\u0010EJ\u0019\u0010\u0085\u0001\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020\u000bH\u0002¢\u0006\u0005\b\u0085\u0001\u0010EJ!\u0010\u0086\u0001\u001a\u00020\u000f2\u0006\u0010G\u001a\u00020F2\u0006\u0010A\u001a\u00020\u000bH\u0002¢\u0006\u0005\b\u0086\u0001\u0010IJ\u0019\u0010\u0087\u0001\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020\u000bH\u0002¢\u0006\u0005\b\u0087\u0001\u0010EJ\u0019\u0010\u0088\u0001\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020\u000bH\u0002¢\u0006\u0005\b\u0088\u0001\u0010EJ\u0011\u0010\u0089\u0001\u001a\u00020\u000fH\u0002¢\u0006\u0005\b\u0089\u0001\u0010\u0004J\u0011\u0010\u008a\u0001\u001a\u00020\u000fH\u0002¢\u0006\u0005\b\u008a\u0001\u0010\u0004J\u0011\u0010\u008b\u0001\u001a\u00020\u000fH\u0002¢\u0006\u0005\b\u008b\u0001\u0010\u0004J\u0011\u0010\u008c\u0001\u001a\u00020\u000fH\u0002¢\u0006\u0005\b\u008c\u0001\u0010\u0004R!\u0010\u0092\u0001\u001a\u00030\u008d\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R!\u0010\u0097\u0001\u001a\u00030\u0093\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0094\u0001\u0010\u008f\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001R!\u0010\u009c\u0001\u001a\u00030\u0098\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0099\u0001\u0010\u008f\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001R!\u0010¡\u0001\u001a\u00030\u009d\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009e\u0001\u0010\u008f\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001R\u001b\u0010¤\u0001\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u001c\u0010¨\u0001\u001a\u0005\u0018\u00010¥\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u001a\u0010¬\u0001\u001a\u00030©\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R\u001a\u0010°\u0001\u001a\u00030\u00ad\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001¨\u0006¹\u0001"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;", "LP1/j;", "Lb2/s;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "", "requestCode", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroyView", "LS2/i$d;", "configuration", "a1", "(Landroid/view/View;LS2/i$d;)V", "F0", "option", "W0", "LC5/b;", "configurationHolder", "LN4/Q;", "Y0", "(LC5/b;)LN4/Q;", "warningId", "h1", "(I)V", "LJ/q;", "certificateType", "Ly4/p;", "dialog", "failureActId", "Lkotlin/Function0;", "onCertificateMissing", "onRemoved", "U0", "(LJ/q;Ly4/p;ILt7/a;Lt7/a;)V", "removeFromUserId", "nextSceneId", "", "certificateInUser", "Z0", "(IIZLy4/p;)V", "sourceView", "f1", "(ZLandroid/view/View;)V", "e1", "(Landroid/view/View;)V", "LI5/b$b$a;", "rootManager", "g1", "(LI5/b$b$a;Landroid/view/View;)V", "d1", "(LS2/i$d;Landroid/view/View;)V", "Q0", "(LI5/b$b$a;)I", "V0", "T0", "M0", "title", "summary", "LN4/S;", "E0", "(IILI5/b$b$a;)LN4/S;", "LS2/i$d$a$b;", "", "q0", "(LS2/i$d$a$b;)Ljava/util/List;", "LS2/i$d$a$a;", "p0", "(LS2/i$d$a$a;)Ljava/util/List;", "LS2/i$d$b$i;", "z0", "(LS2/i$d$b$i;)Ljava/util/List;", "LS2/i$d$b$d;", "u0", "(LS2/i$d$b$d;)Ljava/util/List;", "LS2/i$d$b$g;", "x0", "(LS2/i$d$b$g;)Ljava/util/List;", "LS2/i$d$b$e;", "v0", "(LS2/i$d$b$e;)Ljava/util/List;", "LS2/i$d$b$h;", "y0", "(LS2/i$d$b$h;)Ljava/util/List;", "LS2/i$d$b$l;", "C0", "(LS2/i$d$b$l;)Ljava/util/List;", "LS2/i$d$b$c;", "t0", "(LS2/i$d$b$c;)Ljava/util/List;", "LS2/i$d$b$k;", "B0", "(LS2/i$d$b$k;)Ljava/util/List;", "LS2/i$d$b$b;", "s0", "(LS2/i$d$b$b;)Ljava/util/List;", "LS2/i$d$b$f;", "w0", "(LS2/i$d$b$f;)Ljava/util/List;", "LS2/i$d$b$a;", "r0", "(LS2/i$d$b$a;)Ljava/util/List;", "LS2/i$d$b$m;", "D0", "(LS2/i$d$b$m;)Ljava/util/List;", "LS2/i$d$b$j;", "A0", "(LS2/i$d$b$j;)Ljava/util/List;", "O0", "c1", "P0", "N0", "b1", "L0", "K0", "S0", "R0", "LS2/i;", "m", "Le7/g;", "J0", "()LS2/i;", "vm", "LD1/h;", "n", "G0", "()LD1/h;", "links", "LJ/n;", "o", "H0", "()LJ/n;", "magiskHelper", "Lm3/N;", "p", "I0", "()Lm3/N;", "threading", "q", "LN4/Q;", "recyclerAssistant", "Lb5/a;", "r", "Lb5/a;", "httpsFilteringDisabledSnack", "Landroidx/recyclerview/widget/RecyclerView;", "s", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "t", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "preloader", "u", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SecurityCertificateFragment extends BackButtonTelemetryTrackingFragment implements RelatedToHttpsFiltering {

    /* JADX INFO: renamed from: v */
    public static final AsyncLoggerDecorator f19938v = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(SecurityCertificateFragment.class)));

    /* JADX INFO: renamed from: w */
    public static final List<String> f19939w = Collections4.m28627p("me.weishu.kernelsu", "com.rifsxd.ksunext");

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 links;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy5 magiskHelper;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Lazy5 threading;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public DefaultSnackbarWrapper httpsFilteringDisabledSnack;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public AnimationView preloader;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$A */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5560A extends Lambda implements InterfaceC10177a<Unit> {
        public C5560A() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            SecurityCertificateFragment.this.m20173S0();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$B */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5561B extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SecurityCertificateViewModel.AbstractC11805d.b.l f19950i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5561B(SecurityCertificateViewModel.AbstractC11805d.b.l lVar) {
            super(1);
            this.f19950i = lVar;
        }

        /* JADX INFO: renamed from: a */
        public final void m20198a(View it) {
            Intrinsics3.m34267g(it, "it");
            SecurityCertificateFragment.this.m20182d1(this.f19950i, it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m20198a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$C */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5562C extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SecurityCertificateViewModel.AbstractC11805d.b.c f19952i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5562C(SecurityCertificateViewModel.AbstractC11805d.b.c cVar) {
            super(1);
            this.f19952i = cVar;
        }

        /* JADX INFO: renamed from: a */
        public final void m20199a(View it) {
            Intrinsics3.m34267g(it, "it");
            SecurityCertificateFragment.this.m20182d1(this.f19952i, it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m20199a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$D */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5563D extends Lambda implements Function1<View, Unit> {
        public C5563D() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20200a(View it) {
            Intrinsics3.m34267g(it, "it");
            SecurityCertificateFragment.this.m20173S0();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m20200a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$E */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5564E extends Lambda implements Function1<View, Unit> {
        public C5564E() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20201a(View it) {
            Intrinsics3.m34267g(it, "it");
            SecurityCertificateFragment.this.m20173S0();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m20201a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$F */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5565F extends Lambda implements Function1<View, Unit> {
        public C5565F() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20202a(View it) {
            Intrinsics3.m34267g(it, "it");
            SecurityCertificateFragment.this.m20173S0();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m20202a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$G */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5566G extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f19956e;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$G$a */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f19957e = new a();

            public a() {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5566G(Context context) {
            super(0);
            this.f19956e = context;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Navigation2.f32346a.m29049p(this.f19956e, a.f19957e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$H */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5567H extends Lambda implements InterfaceC10177a<Unit> {
        public C5567H() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            SecurityCertificateFragment.this.m20172R0();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$I */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5568I extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RootState.b.a f19960i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5568I(RootState.b.a aVar) {
            super(1);
            this.f19960i = aVar;
        }

        /* JADX INFO: renamed from: a */
        public final void m20203a(View it) {
            Intrinsics3.m34267g(it, "it");
            SecurityCertificateFragment.this.m20170P0(this.f19960i, it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m20203a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$J */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5569J extends FunctionReferenceImpl implements InterfaceC10177a<String> {
        public C5569J(Object obj) {
            super(0, obj, SecurityCertificateViewModel.class, "generateCertificateCaFileNameToExport", "generateCertificateCaFileNameToExport()Ljava/lang/String;", 0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return ((SecurityCertificateViewModel) this.receiver).m10702m();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$K */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5570K extends FunctionReferenceImpl implements InterfaceC10177a<Unit> {
        public C5570K(Object obj) {
            super(0, obj, SecurityCertificateFragment.class, "exportCA", "exportCA()V", 0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((SecurityCertificateFragment) this.receiver).m20162F0();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$L */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LS2/i$d;", "holder", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5571L extends Lambda implements Function1<OptionalHolder<SecurityCertificateViewModel.AbstractC11805d>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f19962i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5571L(View view) {
            super(1);
            this.f19962i = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m20205a(OptionalHolder<SecurityCertificateViewModel.AbstractC11805d> holder) {
            AnimationView animationView;
            RecyclerView recyclerView;
            Intrinsics3.m34267g(holder, "holder");
            SecurityCertificateViewModel.AbstractC11805d abstractC11805dM1363a = holder.m1363a();
            if (abstractC11805dM1363a == null) {
                return;
            }
            SecurityCertificateFragment.this.m20179a1(this.f19962i, abstractC11805dM1363a);
            Animation animation = Animation.f32811a;
            AnimationView animationView2 = SecurityCertificateFragment.this.preloader;
            if (animationView2 == null) {
                Intrinsics3.m34284x("preloader");
                animationView = null;
            } else {
                animationView = animationView2;
            }
            RecyclerView recyclerView2 = SecurityCertificateFragment.this.recyclerView;
            if (recyclerView2 == null) {
                Intrinsics3.m34284x("recyclerView");
                recyclerView = null;
            } else {
                recyclerView = recyclerView2;
            }
            Animation.m29563p(animation, animationView, recyclerView, null, 4, null);
            RecyclerAssistant recyclerAssistant = SecurityCertificateFragment.this.recyclerAssistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
            } else {
                SecurityCertificateFragment securityCertificateFragment = SecurityCertificateFragment.this;
                securityCertificateFragment.recyclerAssistant = securityCertificateFragment.m20140Y0(holder);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<SecurityCertificateViewModel.AbstractC11805d> optionalHolder) {
            m20205a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$M */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LJ/i$c;", "it", "Le7/E;", "a", "(LJ/i$c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5572M extends Lambda implements Function1<HttpsFilteringManager.c, Unit> {
        public C5572M() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20206a(HttpsFilteringManager.c it) {
            Intrinsics3.m34267g(it, "it");
            if (it instanceof HttpsFilteringManager.c.b) {
                SecurityCertificateFragment.this.m20186h1(C7996l.f30526ur);
            } else if (Intrinsics3.m34262b(it, HttpsFilteringManager.c.a.f5569a)) {
                SecurityCertificateFragment.this.m20186h1(C7996l.f30483tr);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(HttpsFilteringManager.c cVar) {
            m20206a(cVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$N */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5573N extends Lambda implements InterfaceC10177a<Unit> {
        public C5573N() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            SecurityCertificateFragment.this.m20165K0();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$O */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5574O extends Lambda implements InterfaceC10177a<Unit> {
        public C5574O() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            SecurityCertificateFragment.this.m20166L0();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$P */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LJ/g;", "it", "Le7/E;", "a", "(LJ/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5575P extends Lambda implements Function1<HttpsCertificateRemoveResult, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SceneDialog f19966e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f19967i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC10177a<Unit> f19968j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ InterfaceC10177a<Unit> f19969k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5575P(SceneDialog sceneDialog, int i10, InterfaceC10177a<Unit> interfaceC10177a, InterfaceC10177a<Unit> interfaceC10177a2) {
            super(1);
            this.f19966e = sceneDialog;
            this.f19967i = i10;
            this.f19968j = interfaceC10177a;
            this.f19969k = interfaceC10177a2;
        }

        /* JADX INFO: renamed from: a */
        public final void m20207a(HttpsCertificateRemoveResult it) {
            Intrinsics3.m34267g(it, "it");
            if ((it instanceof HttpsCertificateRemoveResult.a) || (it instanceof HttpsCertificateRemoveResult.c) || (it instanceof HttpsCertificateRemoveResult.d) || (it instanceof HttpsCertificateRemoveResult.e)) {
                this.f19966e.mo23881e(this.f19967i);
            } else if (it instanceof HttpsCertificateRemoveResult.b) {
                this.f19968j.invoke();
            } else if (Intrinsics3.m34262b(it, HttpsCertificateRemoveResult.f.f5563b)) {
                this.f19969k.invoke();
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(HttpsCertificateRemoveResult httpsCertificateRemoveResult) {
            m20207a(httpsCertificateRemoveResult);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$Q */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5576Q implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f19970a;

        public C5576Q(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f19970a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f19970a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f19970a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$R */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/e;", "Le7/E;", "a", "(LL4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5577R extends Lambda implements Function1<PopupPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f19971e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SecurityCertificateFragment f19972i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ SecurityCertificateViewModel.AbstractC11805d f19973j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$R$a */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ View f19974e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ SecurityCertificateFragment f19975i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$R$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11290a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ View f19976e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ SecurityCertificateFragment f19977i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11290a(View view, SecurityCertificateFragment securityCertificateFragment) {
                    super(0);
                    this.f19976e = view;
                    this.f19977i = securityCertificateFragment;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    Navigation2 navigation2 = Navigation2.f32346a;
                    Context context = this.f19976e.getContext();
                    Intrinsics3.m34266f(context, "getContext(...)");
                    Navigation2.m29027F(navigation2, context, this.f19977i.m20119G0().mo1638a0(), this.f19977i.getView(), false, 8, null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(View view, SecurityCertificateFragment securityCertificateFragment) {
                super(1);
                this.f19974e = view;
                this.f19975i = securityCertificateFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m20209a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7702f(new C11290a(this.f19974e, this.f19975i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m20209a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$R$b */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SecurityCertificateViewModel.AbstractC11805d f19978e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ View f19979i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ SecurityCertificateFragment f19980j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$R$b$a */
            /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ SecurityCertificateFragment f19981e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ SecurityCertificateViewModel.AbstractC11805d f19982i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ View f19983j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(SecurityCertificateFragment securityCertificateFragment, SecurityCertificateViewModel.AbstractC11805d abstractC11805d, View view) {
                    super(0);
                    this.f19981e = securityCertificateFragment;
                    this.f19982i = abstractC11805d;
                    this.f19983j = view;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f19981e.m20182d1(this.f19982i, this.f19983j);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(SecurityCertificateViewModel.AbstractC11805d abstractC11805d, View view, SecurityCertificateFragment securityCertificateFragment) {
                super(1);
                this.f19978e = abstractC11805d;
                this.f19979i = view;
                this.f19980j = securityCertificateFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m20210a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7704h(this.f19978e.getCertificateInstalled());
                Context context = this.f19979i.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                item.m7703g(Integer.valueOf(ColorExtensions.m40365a(context, C7986b.f27273G)));
                item.m7702f(new a(this.f19980j, this.f19978e, this.f19979i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m20210a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5577R(View view, SecurityCertificateFragment securityCertificateFragment, SecurityCertificateViewModel.AbstractC11805d abstractC11805d) {
            super(1);
            this.f19971e = view;
            this.f19972i = securityCertificateFragment;
            this.f19973j = abstractC11805d;
        }

        /* JADX INFO: renamed from: a */
        public final void m20208a(PopupPackager popup) {
            Intrinsics3.m34267g(popup, "$this$popup");
            popup.m7708c(C7990f.f27899e6, new a(this.f19971e, this.f19972i));
            popup.m7708c(C7990f.f27695M2, new b(this.f19973j, this.f19971e, this.f19972i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PopupPackager popupPackager) {
            m20208a(popupPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$S */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5578S extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<SecurityCertificateViewModel.AbstractC11805d> f19984e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SecurityCertificateFragment f19985i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$S$a */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<SecurityCertificateViewModel.AbstractC11805d> f19986e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ SecurityCertificateFragment f19987i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<SecurityCertificateViewModel.AbstractC11805d> optionalHolder, SecurityCertificateFragment securityCertificateFragment) {
                super(1);
                this.f19986e = optionalHolder;
                this.f19987i = securityCertificateFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                SecurityCertificateViewModel.AbstractC11805d abstractC11805dM1363a = this.f19986e.m1363a();
                if (abstractC11805dM1363a == null) {
                    return;
                }
                entities.add(new C5590c(this.f19987i, abstractC11805dM1363a));
                if (abstractC11805dM1363a instanceof SecurityCertificateViewModel.AbstractC11805d.a.b) {
                    entities.addAll(this.f19987i.m20188q0((SecurityCertificateViewModel.AbstractC11805d.a.b) abstractC11805dM1363a));
                    return;
                }
                if (abstractC11805dM1363a instanceof SecurityCertificateViewModel.AbstractC11805d.a.C10973a) {
                    entities.addAll(this.f19987i.m20187p0((SecurityCertificateViewModel.AbstractC11805d.a.C10973a) abstractC11805dM1363a));
                    return;
                }
                if (abstractC11805dM1363a instanceof SecurityCertificateViewModel.AbstractC11805d.b.g) {
                    entities.addAll(this.f19987i.m20195x0((SecurityCertificateViewModel.AbstractC11805d.b.g) abstractC11805dM1363a));
                    return;
                }
                if (abstractC11805dM1363a instanceof SecurityCertificateViewModel.AbstractC11805d.b.C10975d) {
                    entities.addAll(this.f19987i.m20192u0((SecurityCertificateViewModel.AbstractC11805d.b.C10975d) abstractC11805dM1363a));
                    return;
                }
                if (abstractC11805dM1363a instanceof SecurityCertificateViewModel.AbstractC11805d.b.e) {
                    entities.addAll(this.f19987i.m20193v0((SecurityCertificateViewModel.AbstractC11805d.b.e) abstractC11805dM1363a));
                    return;
                }
                if (abstractC11805dM1363a instanceof SecurityCertificateViewModel.AbstractC11805d.b.h) {
                    entities.addAll(this.f19987i.m20196y0((SecurityCertificateViewModel.AbstractC11805d.b.h) abstractC11805dM1363a));
                    return;
                }
                if (abstractC11805dM1363a instanceof SecurityCertificateViewModel.AbstractC11805d.b.a) {
                    entities.addAll(this.f19987i.m20189r0((SecurityCertificateViewModel.AbstractC11805d.b.a) abstractC11805dM1363a));
                    return;
                }
                if (abstractC11805dM1363a instanceof SecurityCertificateViewModel.AbstractC11805d.b.C10974b) {
                    entities.addAll(this.f19987i.m20190s0((SecurityCertificateViewModel.AbstractC11805d.b.C10974b) abstractC11805dM1363a));
                    return;
                }
                if (abstractC11805dM1363a instanceof SecurityCertificateViewModel.AbstractC11805d.b.f) {
                    entities.addAll(this.f19987i.m20194w0((SecurityCertificateViewModel.AbstractC11805d.b.f) abstractC11805dM1363a));
                    return;
                }
                if (abstractC11805dM1363a instanceof SecurityCertificateViewModel.AbstractC11805d.b.i) {
                    entities.addAll(this.f19987i.m20197z0((SecurityCertificateViewModel.AbstractC11805d.b.i) abstractC11805dM1363a));
                    return;
                }
                if (abstractC11805dM1363a instanceof SecurityCertificateViewModel.AbstractC11805d.b.c) {
                    entities.addAll(this.f19987i.m20191t0((SecurityCertificateViewModel.AbstractC11805d.b.c) abstractC11805dM1363a));
                    return;
                }
                if (abstractC11805dM1363a instanceof SecurityCertificateViewModel.AbstractC11805d.b.j) {
                    entities.addAll(this.f19987i.m20157A0((SecurityCertificateViewModel.AbstractC11805d.b.j) abstractC11805dM1363a));
                    return;
                }
                if (abstractC11805dM1363a instanceof SecurityCertificateViewModel.AbstractC11805d.b.k) {
                    entities.addAll(this.f19987i.m20158B0((SecurityCertificateViewModel.AbstractC11805d.b.k) abstractC11805dM1363a));
                } else if (abstractC11805dM1363a instanceof SecurityCertificateViewModel.AbstractC11805d.b.l) {
                    entities.addAll(this.f19987i.m20159C0((SecurityCertificateViewModel.AbstractC11805d.b.l) abstractC11805dM1363a));
                } else if (abstractC11805dM1363a instanceof SecurityCertificateViewModel.AbstractC11805d.b.m) {
                    entities.addAll(this.f19987i.m20160D0((SecurityCertificateViewModel.AbstractC11805d.b.m) abstractC11805dM1363a));
                }
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$S$b */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f19988e = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m20212a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.getHideBetweenTypes().m8759g(Collections4.m28627p(Tuples3.m27680a(Reflection.m34216b(C5586a.class), Reflection.m34216b(C5598g.class)), Tuples3.m27680a(Reflection.m34216b(C5586a.class), Reflection.m34216b(C5596f.class)), Tuples3.m27680a(Reflection.m34216b(C5586a.class), Reflection.m34216b(C5592d.class)), Tuples3.m27680a(Reflection.m34216b(C5586a.class), Reflection.m34216b(C5594e.class))));
                divider.m8577d().m8766g(CollectionsJVM.m28616e(Reflection.m34216b(C5590c.class)));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m20212a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5578S(OptionalHolder<SecurityCertificateViewModel.AbstractC11805d> optionalHolder, SecurityCertificateFragment securityCertificateFragment) {
            super(1);
            this.f19984e = optionalHolder;
            this.f19985i = securityCertificateFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m20211a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f19984e, this.f19985i));
            linearRecycler.m8718q(b.f19988e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m20211a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$T */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5579T extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SecurityCertificateViewModel.AbstractC11805d f19990i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5579T(SecurityCertificateViewModel.AbstractC11805d abstractC11805d) {
            super(1);
            this.f19990i = abstractC11805d;
        }

        /* JADX INFO: renamed from: a */
        public final void m20213a(View it) {
            Intrinsics3.m34267g(it, "it");
            SecurityCertificateFragment.this.m20164J0().m10710u(true);
            if (this.f19990i.getHttpsCertificateInstalled()) {
                return;
            }
            HttpsCaActivationActivity.Companion.m17219d(HttpsCaActivationActivity.INSTANCE, SecurityCertificateFragment.this, false, null, 6, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m20213a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$U */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5580U extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public static final C5580U f19991e = new C5580U();

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$U$a */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC4/e;", "Ly4/b;", "Le7/E;", "a", "(LC4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<MessageViewPackager<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f19992e = new a();

            public a() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m20215a(MessageViewPackager<Dialog> invoke) {
                Intrinsics3.m34267g(invoke, "$this$invoke");
                invoke.getText().m29804h(C7996l.f30612wr);
                invoke.m1312g(4);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MessageViewPackager<Dialog> messageViewPackager) {
                m20215a(messageViewPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$U$b */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f19993e = new b();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$U$b$a */
            /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f19994e = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m20218c(Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m20219b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f30569vr);
                    positive.m1757e(new DialogInterface.b() { // from class: Z1.z
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            SecurityCertificateFragment.C5580U.b.a.m20218c((Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m20219b(buttons2);
                    return Unit.f31232a;
                }
            }

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m20216a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(a.f19994e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m20216a(buttons3);
                return Unit.f31232a;
            }
        }

        public C5580U() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20214a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f30655xr);
            defaultDialog.m1281o().m1318j(a.f19992e);
            defaultDialog.m1296A(b.f19993e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m20214a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$V */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5581V extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public static final C5581V f19995e = new C5581V();

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$V$a */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC4/e;", "Ly4/b;", "Le7/E;", "a", "(LC4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<MessageViewPackager<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f19996e = new a();

            public a() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m20221a(MessageViewPackager<Dialog> invoke) {
                Intrinsics3.m34267g(invoke, "$this$invoke");
                invoke.getText().m29804h(C7996l.f30741zr);
                invoke.m1312g(4);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MessageViewPackager<Dialog> messageViewPackager) {
                m20221a(messageViewPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$V$b */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f19997e = new b();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$V$b$a */
            /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f19998e = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m20224c(Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m20225b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f30698yr);
                    positive.m1757e(new DialogInterface.b() { // from class: Z1.A
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            SecurityCertificateFragment.C5581V.b.a.m20224c((Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m20225b(buttons2);
                    return Unit.f31232a;
                }
            }

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m20222a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(a.f19998e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m20222a(buttons3);
                return Unit.f31232a;
            }
        }

        public C5581V() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20220a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f28569Ar);
            defaultDialog.m1281o().m1318j(a.f19996e);
            defaultDialog.m1296A(b.f19997e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m20220a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$W */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "b", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5582W extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FragmentActivity f19999e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SecurityCertificateFragment f20000i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$W$a */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC4/e;", "Ly4/b;", "Le7/E;", "a", "(LC4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<MessageViewPackager<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f20001e = new a();

            public a() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m20229a(MessageViewPackager<Dialog> invoke) {
                Intrinsics3.m34267g(invoke, "$this$invoke");
                invoke.m1314i(true);
                invoke.getText().m29804h(C7996l.f28953Jr);
                invoke.m1312g(2);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MessageViewPackager<Dialog> messageViewPackager) {
                m20229a(messageViewPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$W$b */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref f20002e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$W$b$a */
            /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref f20003e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(Ref ref) {
                    super(1);
                    this.f20003e = ref;
                }

                /* JADX INFO: renamed from: c */
                public static final void m20232c(Ref redirectToSettings, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(redirectToSettings, "$redirectToSettings");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    redirectToSettings.f36704e = true;
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m20233b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f28911Ir);
                    final Ref ref = this.f20003e;
                    positive.m1757e(new DialogInterface.b() { // from class: Z1.C
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            SecurityCertificateFragment.C5582W.b.a.m20232c(ref, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m20233b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Ref ref) {
                super(1);
                this.f20002e = ref;
            }

            /* JADX INFO: renamed from: a */
            public final void m20230a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new a(this.f20002e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m20230a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$W$c */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SecurityCertificateFragment f20004e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$W$c$a */
            /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "view", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<View, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f20005e = new a();

                public a() {
                    super(1);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: renamed from: a */
                public final void m20234a(View view) {
                    Intrinsics3.m34267g(view, "view");
                    ((Snack) new Snack(view).m14362r(C7996l.f29163Or)).m14369y();
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(View view) {
                    m20234a(view);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(SecurityCertificateFragment securityCertificateFragment) {
                super(0);
                this.f20004e = securityCertificateFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                FragmentExtensions3.m39304a(this.f20004e, SecurityCertificateFragment.f19938v, a.f20005e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5582W(FragmentActivity fragmentActivity, SecurityCertificateFragment securityCertificateFragment) {
            super(1);
            this.f19999e = fragmentActivity;
            this.f20000i = securityCertificateFragment;
        }

        /* JADX INFO: renamed from: c */
        public static final void m20227c(Ref redirectToSettings, FragmentActivity activity, SecurityCertificateFragment this$0, Dialog it) {
            Intrinsics3.m34267g(redirectToSettings, "$redirectToSettings");
            Intrinsics3.m34267g(activity, "$activity");
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(it, "it");
            if (redirectToSettings.f36704e) {
                Navigation2.f32346a.m29049p(activity, new c(this$0));
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m20228b(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            final Ref ref = new Ref();
            defaultDialog.getTitle().m29804h(C7996l.f28995Kr);
            defaultDialog.m1281o().m1318j(a.f20001e);
            defaultDialog.m1296A(new b(ref));
            final FragmentActivity fragmentActivity = this.f19999e;
            final SecurityCertificateFragment securityCertificateFragment = this.f20000i;
            defaultDialog.m1289w(new DialogInterface.c() { // from class: Z1.B
                @Override // p539y4.DialogInterface.c
                /* JADX INFO: renamed from: a */
                public final void mo698a(DialogInterface dialogInterface) {
                    SecurityCertificateFragment.C5582W.m20227c(ref, fragmentActivity, securityCertificateFragment, (Dialog) dialogInterface);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m20228b(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/h;", "Le7/E;", "a", "(LC4/h;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5583X extends Lambda implements Function1<SceneDialogPackager2, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f20007i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Ref f20008j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Ref f20009k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ FragmentActivity f20010l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SecurityCertificateFragment f20011e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f20012i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ int f20013j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ boolean f20014k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ int f20015l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Ref f20016m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ Ref f20017n;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC4/e;", "Ly4/p;", "Le7/E;", "a", "(LC4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11291a extends Lambda implements Function1<MessageViewPackager<SceneDialog>, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11291a f20018e = new C11291a();

                public C11291a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m20237a(MessageViewPackager<SceneDialog> invoke) {
                    Intrinsics3.m34267g(invoke, "$this$invoke");
                    invoke.m1314i(true);
                    invoke.getText().m29804h(C7996l.f28784Fr);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MessageViewPackager<SceneDialog> messageViewPackager) {
                    m20237a(messageViewPackager);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b */
            /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ SecurityCertificateFragment f20019e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ int f20020i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ int f20021j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ boolean f20022k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ int f20023l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ Ref f20024m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ Ref f20025n;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11292a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ SecurityCertificateFragment f20026e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ int f20027i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ int f20028j;

                    /* JADX INFO: renamed from: k */
                    public final /* synthetic */ boolean f20029k;

                    /* JADX INFO: renamed from: l */
                    public final /* synthetic */ int f20030l;

                    /* JADX INFO: renamed from: m */
                    public final /* synthetic */ Ref f20031m;

                    /* JADX INFO: renamed from: n */
                    public final /* synthetic */ Ref f20032n;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11293a extends Lambda implements InterfaceC10177a<Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ SecurityCertificateFragment f20033e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ SceneDialog f20034i;

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ int f20035j;

                        /* JADX INFO: renamed from: k */
                        public final /* synthetic */ int f20036k;

                        /* JADX INFO: renamed from: l */
                        public final /* synthetic */ boolean f20037l;

                        /* JADX INFO: renamed from: m */
                        public final /* synthetic */ int f20038m;

                        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a$a$a, reason: collision with other inner class name */
                        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
                        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                        public static final class C11294a extends Lambda implements InterfaceC10177a<Unit> {

                            /* JADX INFO: renamed from: e */
                            public final /* synthetic */ SecurityCertificateFragment f20039e;

                            /* JADX INFO: renamed from: i */
                            public final /* synthetic */ int f20040i;

                            /* JADX INFO: renamed from: j */
                            public final /* synthetic */ int f20041j;

                            /* JADX INFO: renamed from: k */
                            public final /* synthetic */ boolean f20042k;

                            /* JADX INFO: renamed from: l */
                            public final /* synthetic */ SceneDialog f20043l;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public C11294a(SecurityCertificateFragment securityCertificateFragment, int i10, int i11, boolean z9, SceneDialog sceneDialog) {
                                super(0);
                                this.f20039e = securityCertificateFragment;
                                this.f20040i = i10;
                                this.f20041j = i11;
                                this.f20042k = z9;
                                this.f20043l = sceneDialog;
                            }

                            @Override // p488t7.InterfaceC10177a
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.f31232a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                this.f20039e.m20178Z0(this.f20040i, this.f20041j, this.f20042k, this.f20043l);
                            }
                        }

                        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a$a$b, reason: collision with other inner class name */
                        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
                        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                        public static final class C11295b extends Lambda implements InterfaceC10177a<Unit> {

                            /* JADX INFO: renamed from: e */
                            public final /* synthetic */ SecurityCertificateFragment f20044e;

                            /* JADX INFO: renamed from: i */
                            public final /* synthetic */ int f20045i;

                            /* JADX INFO: renamed from: j */
                            public final /* synthetic */ int f20046j;

                            /* JADX INFO: renamed from: k */
                            public final /* synthetic */ boolean f20047k;

                            /* JADX INFO: renamed from: l */
                            public final /* synthetic */ SceneDialog f20048l;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public C11295b(SecurityCertificateFragment securityCertificateFragment, int i10, int i11, boolean z9, SceneDialog sceneDialog) {
                                super(0);
                                this.f20044e = securityCertificateFragment;
                                this.f20045i = i10;
                                this.f20046j = i11;
                                this.f20047k = z9;
                                this.f20048l = sceneDialog;
                            }

                            @Override // p488t7.InterfaceC10177a
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.f31232a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                this.f20044e.m20178Z0(this.f20045i, this.f20046j, this.f20047k, this.f20048l);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11293a(SecurityCertificateFragment securityCertificateFragment, SceneDialog sceneDialog, int i10, int i11, boolean z9, int i12) {
                            super(0);
                            this.f20033e = securityCertificateFragment;
                            this.f20034i = sceneDialog;
                            this.f20035j = i10;
                            this.f20036k = i11;
                            this.f20037l = z9;
                            this.f20038m = i12;
                        }

                        @Override // p488t7.InterfaceC10177a
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f31232a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            SecurityCertificateFragment securityCertificateFragment = this.f20033e;
                            SecurityCertificateType securityCertificateType = SecurityCertificateType.Intermediate;
                            SceneDialog sceneDialog = this.f20034i;
                            int i10 = this.f20035j;
                            securityCertificateFragment.m20175U0(securityCertificateType, sceneDialog, i10, new C11294a(securityCertificateFragment, this.f20036k, i10, this.f20037l, sceneDialog), new C11295b(this.f20033e, this.f20036k, this.f20038m, this.f20037l, this.f20034i));
                        }
                    }

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a$b, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11296b extends Lambda implements InterfaceC10177a<Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ Ref f20049e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ SecurityCertificateFragment f20050i;

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ SceneDialog f20051j;

                        /* JADX INFO: renamed from: k */
                        public final /* synthetic */ int f20052k;

                        /* JADX INFO: renamed from: l */
                        public final /* synthetic */ int f20053l;

                        /* JADX INFO: renamed from: m */
                        public final /* synthetic */ boolean f20054m;

                        /* JADX INFO: renamed from: n */
                        public final /* synthetic */ Ref f20055n;

                        /* JADX INFO: renamed from: o */
                        public final /* synthetic */ int f20056o;

                        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a$b$a, reason: collision with other inner class name */
                        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
                        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                        public static final class C11297a extends Lambda implements InterfaceC10177a<Unit> {

                            /* JADX INFO: renamed from: e */
                            public final /* synthetic */ SecurityCertificateFragment f20057e;

                            /* JADX INFO: renamed from: i */
                            public final /* synthetic */ int f20058i;

                            /* JADX INFO: renamed from: j */
                            public final /* synthetic */ int f20059j;

                            /* JADX INFO: renamed from: k */
                            public final /* synthetic */ boolean f20060k;

                            /* JADX INFO: renamed from: l */
                            public final /* synthetic */ SceneDialog f20061l;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public C11297a(SecurityCertificateFragment securityCertificateFragment, int i10, int i11, boolean z9, SceneDialog sceneDialog) {
                                super(0);
                                this.f20057e = securityCertificateFragment;
                                this.f20058i = i10;
                                this.f20059j = i11;
                                this.f20060k = z9;
                                this.f20061l = sceneDialog;
                            }

                            @Override // p488t7.InterfaceC10177a
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.f31232a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                this.f20057e.m20178Z0(this.f20058i, this.f20059j, this.f20060k, this.f20061l);
                            }
                        }

                        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$a$b$a$b$b, reason: collision with other inner class name */
                        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
                        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                        public static final class C11298b extends Lambda implements InterfaceC10177a<Unit> {

                            /* JADX INFO: renamed from: e */
                            public final /* synthetic */ Ref f20062e;

                            /* JADX INFO: renamed from: i */
                            public final /* synthetic */ boolean f20063i;

                            /* JADX INFO: renamed from: j */
                            public final /* synthetic */ SceneDialog f20064j;

                            /* JADX INFO: renamed from: k */
                            public final /* synthetic */ int f20065k;

                            /* JADX INFO: renamed from: l */
                            public final /* synthetic */ Ref f20066l;

                            /* JADX INFO: renamed from: m */
                            public final /* synthetic */ int f20067m;

                            /* JADX INFO: renamed from: n */
                            public final /* synthetic */ int f20068n;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public C11298b(Ref ref, boolean z9, SceneDialog sceneDialog, int i10, Ref ref2, int i11, int i12) {
                                super(0);
                                this.f20062e = ref;
                                this.f20063i = z9;
                                this.f20064j = sceneDialog;
                                this.f20065k = i10;
                                this.f20066l = ref2;
                                this.f20067m = i11;
                                this.f20068n = i12;
                            }

                            @Override // p488t7.InterfaceC10177a
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.f31232a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                SceneDialog sceneDialog;
                                int i10;
                                this.f20062e.f36704e = true;
                                if (this.f20063i) {
                                    this.f20064j.mo23881e(this.f20065k);
                                    return;
                                }
                                if (this.f20066l.f36704e) {
                                    sceneDialog = this.f20064j;
                                    i10 = this.f20067m;
                                } else {
                                    sceneDialog = this.f20064j;
                                    i10 = this.f20068n;
                                }
                                sceneDialog.mo23881e(i10);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11296b(Ref ref, SecurityCertificateFragment securityCertificateFragment, SceneDialog sceneDialog, int i10, int i11, boolean z9, Ref ref2, int i12) {
                            super(0);
                            this.f20049e = ref;
                            this.f20050i = securityCertificateFragment;
                            this.f20051j = sceneDialog;
                            this.f20052k = i10;
                            this.f20053l = i11;
                            this.f20054m = z9;
                            this.f20055n = ref2;
                            this.f20056o = i12;
                        }

                        @Override // p488t7.InterfaceC10177a
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f31232a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            this.f20049e.f36704e = true;
                            SecurityCertificateFragment securityCertificateFragment = this.f20050i;
                            SecurityCertificateType securityCertificateType = SecurityCertificateType.Intermediate;
                            SceneDialog sceneDialog = this.f20051j;
                            int i10 = this.f20052k;
                            securityCertificateFragment.m20175U0(securityCertificateType, sceneDialog, i10, new C11297a(securityCertificateFragment, this.f20053l, i10, this.f20054m, sceneDialog), new C11298b(this.f20055n, this.f20054m, this.f20051j, this.f20053l, this.f20049e, this.f20056o, this.f20052k));
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11292a(SecurityCertificateFragment securityCertificateFragment, int i10, int i11, boolean z9, int i12, Ref ref, Ref ref2) {
                        super(1);
                        this.f20026e = securityCertificateFragment;
                        this.f20027i = i10;
                        this.f20028j = i11;
                        this.f20029k = z9;
                        this.f20030l = i12;
                        this.f20031m = ref;
                        this.f20032n = ref2;
                    }

                    /* JADX INFO: renamed from: c */
                    public static final void m20240c(SecurityCertificateFragment this$0, int i10, int i11, boolean z9, int i12, Ref personalCertDeleted, Ref intermediateCertDeleted, SceneDialog dialog, DialogProgressAnimation preloader) {
                        Intrinsics3.m34267g(this$0, "this$0");
                        Intrinsics3.m34267g(personalCertDeleted, "$personalCertDeleted");
                        Intrinsics3.m34267g(intermediateCertDeleted, "$intermediateCertDeleted");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(preloader, "preloader");
                        preloader.start();
                        this$0.m20175U0(SecurityCertificateType.Personal, dialog, i10, new C11293a(this$0, dialog, i10, i11, z9, i12), new C11296b(personalCertDeleted, this$0, dialog, i10, i11, z9, intermediateCertDeleted, i12));
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m20241b(ActButtons3 negative) {
                        Intrinsics3.m34267g(negative, "$this$negative");
                        negative.getText().m29804h(C7996l.f28655Cr);
                        final SecurityCertificateFragment securityCertificateFragment = this.f20026e;
                        final int i10 = this.f20027i;
                        final int i11 = this.f20028j;
                        final boolean z9 = this.f20029k;
                        final int i12 = this.f20030l;
                        final Ref ref = this.f20031m;
                        final Ref ref2 = this.f20032n;
                        negative.m2910d(new DialogInterface.b() { // from class: Z1.D
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                SecurityCertificateFragment.C5583X.a.b.C11292a.m20240c(securityCertificateFragment, i10, i11, z9, i12, ref, ref2, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m20241b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(SecurityCertificateFragment securityCertificateFragment, int i10, int i11, boolean z9, int i12, Ref ref, Ref ref2) {
                    super(1);
                    this.f20019e = securityCertificateFragment;
                    this.f20020i = i10;
                    this.f20021j = i11;
                    this.f20022k = z9;
                    this.f20023l = i12;
                    this.f20024m = ref;
                    this.f20025n = ref2;
                }

                /* JADX INFO: renamed from: a */
                public final void m20238a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2882m(new C11292a(this.f20019e, this.f20020i, this.f20021j, this.f20022k, this.f20023l, this.f20024m, this.f20025n));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m20238a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SecurityCertificateFragment securityCertificateFragment, int i10, int i11, boolean z9, int i12, Ref ref, Ref ref2) {
                super(1);
                this.f20011e = securityCertificateFragment;
                this.f20012i = i10;
                this.f20013j = i11;
                this.f20014k = z9;
                this.f20015l = i12;
                this.f20016m = ref;
                this.f20017n = ref2;
            }

            /* JADX INFO: renamed from: a */
            public final void m20236a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.getTitle().m29804h(C7996l.f29121Nr);
                defaultAct.m3169h().m1318j(C11291a.f20018e);
                defaultAct.m3165d(new b(this.f20011e, this.f20012i, this.f20013j, this.f20014k, this.f20015l, this.f20016m, this.f20017n));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m20236a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$b */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f20069e = new b();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$b$a */
            /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f20070e = new a();

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11299a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final C11299a f20071e = new C11299a();

                    public C11299a() {
                        super(1);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: c */
                    public static final void m20245c(SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        dialog.dismiss();
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m20246b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f28612Br);
                        positive.m2910d(new DialogInterface.b() { // from class: Z1.E
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                SecurityCertificateFragment.C5583X.b.a.C11299a.m20245c((SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m20246b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m20243a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(C11299a.f20071e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m20243a(actButtons);
                    return Unit.f31232a;
                }
            }

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m20242a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.getTitle().m29804h(C7996l.f28741Er);
                defaultAct.m3169h().m1315g(C7996l.f28698Dr);
                defaultAct.m3165d(a.f20070e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m20242a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$c */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public static final c f20072e = new c();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$c$a */
            /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f20073e = new a();

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$c$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11300a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final C11300a f20074e = new C11300a();

                    public C11300a() {
                        super(1);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: c */
                    public static final void m20250c(SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        dialog.dismiss();
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m20251b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f28612Br);
                        positive.m2910d(new DialogInterface.b() { // from class: Z1.F
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                SecurityCertificateFragment.C5583X.c.a.C11300a.m20250c((SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m20251b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m20248a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(C11300a.f20074e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m20248a(actButtons);
                    return Unit.f31232a;
                }
            }

            public c() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m20247a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.getTitle().m29804h(C7996l.f29079Mr);
                defaultAct.m3169h().m1315g(C7996l.f29037Lr);
                defaultAct.m3165d(a.f20073e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m20247a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$d */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FragmentActivity f20075e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ SecurityCertificateFragment f20076i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$d$a */
            /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC4/e;", "Ly4/p;", "Le7/E;", "a", "(LC4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<MessageViewPackager<SceneDialog>, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f20077e = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m20253a(MessageViewPackager<SceneDialog> invoke) {
                    Intrinsics3.m34267g(invoke, "$this$invoke");
                    invoke.m1314i(true);
                    invoke.getText().m29804h(C7996l.f28953Jr);
                    invoke.m1312g(2);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MessageViewPackager<SceneDialog> messageViewPackager) {
                    m20253a(messageViewPackager);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$d$b */
            /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ FragmentActivity f20078e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ SecurityCertificateFragment f20079i;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$d$b$a */
                /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ FragmentActivity f20080e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ SecurityCertificateFragment f20081i;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$d$b$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11301a extends Lambda implements InterfaceC10177a<Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ SecurityCertificateFragment f20082e;

                        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$X$d$b$a$a$a, reason: collision with other inner class name */
                        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
                        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "view", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                        public static final class C11302a extends Lambda implements Function1<View, Unit> {

                            /* JADX INFO: renamed from: e */
                            public static final C11302a f20083e = new C11302a();

                            public C11302a() {
                                super(1);
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX INFO: renamed from: a */
                            public final void m20258a(View view) {
                                Intrinsics3.m34267g(view, "view");
                                ((Snack) new Snack(view).m14362r(C7996l.f29163Or)).m14369y();
                            }

                            @Override // p568kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                                m20258a(view);
                                return Unit.f31232a;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11301a(SecurityCertificateFragment securityCertificateFragment) {
                            super(0);
                            this.f20082e = securityCertificateFragment;
                        }

                        @Override // p488t7.InterfaceC10177a
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f31232a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            FragmentExtensions3.m39304a(this.f20082e, SecurityCertificateFragment.f19938v, C11302a.f20083e);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public a(FragmentActivity fragmentActivity, SecurityCertificateFragment securityCertificateFragment) {
                        super(1);
                        this.f20080e = fragmentActivity;
                        this.f20081i = securityCertificateFragment;
                    }

                    /* JADX INFO: renamed from: c */
                    public static final void m20256c(FragmentActivity activity, SecurityCertificateFragment this$0, SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(activity, "$activity");
                        Intrinsics3.m34267g(this$0, "this$0");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        Navigation2.f32346a.m29049p(activity, new C11301a(this$0));
                        dialog.dismiss();
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m20257b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f28911Ir);
                        final FragmentActivity fragmentActivity = this.f20080e;
                        final SecurityCertificateFragment securityCertificateFragment = this.f20081i;
                        positive.m2910d(new DialogInterface.b() { // from class: Z1.G
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                SecurityCertificateFragment.C5583X.d.b.a.m20256c(fragmentActivity, securityCertificateFragment, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m20257b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(FragmentActivity fragmentActivity, SecurityCertificateFragment securityCertificateFragment) {
                    super(1);
                    this.f20078e = fragmentActivity;
                    this.f20079i = securityCertificateFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m20254a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(new a(this.f20078e, this.f20079i));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m20254a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(FragmentActivity fragmentActivity, SecurityCertificateFragment securityCertificateFragment) {
                super(1);
                this.f20075e = fragmentActivity;
                this.f20076i = securityCertificateFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m20252a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.getTitle().m29804h(C7996l.f28995Kr);
                defaultAct.m3169h().m1318j(a.f20077e);
                defaultAct.m3165d(new b(this.f20075e, this.f20076i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m20252a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5583X(boolean z9, Ref ref, Ref ref2, FragmentActivity fragmentActivity) {
            super(1);
            this.f20007i = z9;
            this.f20008j = ref;
            this.f20009k = ref2;
            this.f20010l = fragmentActivity;
        }

        /* JADX INFO: renamed from: a */
        public final void m20235a(SceneDialogPackager2 sceneDialog) {
            Intrinsics3.m34267g(sceneDialog, "$this$sceneDialog");
            int iM1333e = sceneDialog.m1333e();
            int iM1333e2 = sceneDialog.m1333e();
            int iM1333e3 = sceneDialog.m1333e();
            int iM1333e4 = sceneDialog.m1333e();
            sceneDialog.m1329a(iM1333e, "Remove CA from legacy root initial dialog", new a(SecurityCertificateFragment.this, iM1333e2, iM1333e3, this.f20007i, iM1333e4, this.f20008j, this.f20009k));
            sceneDialog.m1329a(iM1333e2, "Failed to remove CA", b.f20069e);
            sceneDialog.m1329a(iM1333e4, "CA successfully removed", c.f20072e);
            sceneDialog.m1329a(iM1333e3, "remove CA from user store", new d(this.f20010l, SecurityCertificateFragment.this));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SceneDialogPackager2 sceneDialogPackager2) {
            m20235a(sceneDialogPackager2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$Y */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5584Y extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RootState.b.a f20085i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ View f20086j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$Y$a */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC4/e;", "Ly4/b;", "Le7/E;", "a", "(LC4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<MessageViewPackager<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SecurityCertificateFragment f20087e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ RootState.b.a f20088i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SecurityCertificateFragment securityCertificateFragment, RootState.b.a aVar) {
                super(1);
                this.f20087e = securityCertificateFragment;
                this.f20088i = aVar;
            }

            /* JADX INFO: renamed from: a */
            public final void m20260a(MessageViewPackager<Dialog> invoke) {
                Intrinsics3.m34267g(invoke, "$this$invoke");
                invoke.m1314i(true);
                invoke.getText().m29804h(this.f20087e.m20176V0(this.f20088i));
                invoke.m1312g(2);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MessageViewPackager<Dialog> messageViewPackager) {
                m20260a(messageViewPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$Y$b */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SecurityCertificateFragment f20089e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ RootState.b.a f20090i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ View f20091j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$Y$b$a */
            /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ SecurityCertificateFragment f20092e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ RootState.b.a f20093i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ View f20094j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(SecurityCertificateFragment securityCertificateFragment, RootState.b.a aVar, View view) {
                    super(1);
                    this.f20092e = securityCertificateFragment;
                    this.f20093i = aVar;
                    this.f20094j = view;
                }

                /* JADX INFO: renamed from: c */
                public static final void m20263c(SecurityCertificateFragment this$0, RootState.b.a rootManager, View sourceView, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(rootManager, "$rootManager");
                    Intrinsics3.m34267g(sourceView, "$sourceView");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    dialog.dismiss();
                    this$0.m20170P0(rootManager, sourceView);
                }

                /* JADX INFO: renamed from: b */
                public final void m20264b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(this.f20092e.m20171Q0(this.f20093i));
                    final SecurityCertificateFragment securityCertificateFragment = this.f20092e;
                    final RootState.b.a aVar = this.f20093i;
                    final View view = this.f20094j;
                    positive.m1757e(new DialogInterface.b() { // from class: Z1.H
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            SecurityCertificateFragment.C5584Y.b.a.m20263c(securityCertificateFragment, aVar, view, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m20264b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(SecurityCertificateFragment securityCertificateFragment, RootState.b.a aVar, View view) {
                super(1);
                this.f20089e = securityCertificateFragment;
                this.f20090i = aVar;
                this.f20091j = view;
            }

            /* JADX INFO: renamed from: a */
            public final void m20261a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new a(this.f20089e, this.f20090i, this.f20091j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m20261a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5584Y(RootState.b.a aVar, View view) {
            super(1);
            this.f20085i = aVar;
            this.f20086j = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m20259a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f29121Nr);
            defaultDialog.m1281o().m1318j(new a(SecurityCertificateFragment.this, this.f20085i));
            defaultDialog.m1296A(new b(SecurityCertificateFragment.this, this.f20085i, this.f20086j));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m20259a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$Z */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5585Z extends Lambda implements InterfaceC10177a<Links> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f20095e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5585Z(String str) {
            super(0);
            this.f20095e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [D1.h, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Links invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Links.class), this.f20095e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$a;", "LN4/v;", "Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;", "", "titleId", "summaryId", "", "note", "", "installed", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;IILjava/lang/String;Z)V", "g", "I", "l", "()I", "h", "k", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "j", "()Ljava/lang/String;", "Z", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5586a extends C1384v<C5586a> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int titleId;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final int summaryId;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final String note;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final boolean installed;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a$a */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f20101e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f20102i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f20103j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ boolean f20104k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i10, int i11, String str, boolean z9) {
                super(3);
                this.f20101e = i10;
                this.f20102i = i11;
                this.f20103j = str;
                this.f20104k = z9;
            }

            /* JADX INFO: renamed from: a */
            public final void m20269a(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                int i10 = this.f20101e;
                int i11 = this.f20102i;
                String str = this.f20103j;
                boolean z9 = this.f20104k;
                view.m24297r(i10, i11);
                view.setMiddleNote(str);
                if (z9) {
                    view.setMiddleNoteColorByAttr(C7986b.f27275I);
                    StartImage.a.m37260a(view, C7989e.f27363K0, false, 2, null);
                } else {
                    StartImage.a.m37260a(view, C7989e.f27454e3, false, 2, null);
                    view.setMiddleNoteColorByAttr(C7986b.f27271E);
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m20269a(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a$b */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$a;", "Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5586a, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f20105e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i10) {
                super(1);
                this.f20105e = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5586a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f20105e == it.getTitleId());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a$c */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$a;", "Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5586a, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f20106e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f20107i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ boolean f20108j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(int i10, String str, boolean z9) {
                super(1);
                this.f20106e = i10;
                this.f20107i = str;
                this.f20108j = z9;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5586a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f20106e == it.getSummaryId() && Intrinsics3.m34262b(this.f20107i, it.getNote()) && this.f20108j == it.getInstalled());
            }
        }

        public C5586a(int i10, int i11, String str, boolean z9) {
            super(new a(i10, i11, str, z9), null, new b(i10), new c(i11, str, z9), false, 18, null);
            this.titleId = i10;
            this.summaryId = i11;
            this.note = str;
            this.installed = z9;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getInstalled() {
            return this.installed;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getNote() {
            return this.note;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final int getSummaryId() {
            return this.summaryId;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final int getTitleId() {
            return this.titleId;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$a0 */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5587a0 extends Lambda implements InterfaceC10177a<MagiskHelper> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f20109e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5587a0(String str) {
            super(0);
            this.f20109e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [J.n, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final MagiskHelper invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(MagiskHelper.class), this.f20109e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$b0 */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5589b0 extends Lambda implements InterfaceC10177a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f20110e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5589b0(String str) {
            super(0);
            this.f20110e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.N] */
        @Override // p488t7.InterfaceC10177a
        public final Threading invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Threading.class), this.f20110e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$c */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$c;", "LN4/S;", "Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;", "LS2/i$d;", "configuration", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;LS2/i$d;)V", "g", "LS2/i$d;", IntegerTokenConverter.CONVERTER_KEY, "()LS2/i$d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5590c extends AbstractC1350S<C5590c> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final SecurityCertificateViewModel.AbstractC11805d configuration;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ SecurityCertificateFragment f20112h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$c$a */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SecurityCertificateViewModel.AbstractC11805d f20113e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ SecurityCertificateFragment f20114i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SecurityCertificateViewModel.AbstractC11805d abstractC11805d, SecurityCertificateFragment securityCertificateFragment) {
                super(3);
                this.f20113e = abstractC11805d;
                this.f20114i = securityCertificateFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m20274c(SecurityCertificateFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                this$0.mo18055y();
            }

            /* JADX INFO: renamed from: b */
            public final void m20275b(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                SecurityCertificateViewModel.AbstractC11805d abstractC11805d = this.f20113e;
                boolean z9 = (abstractC11805d instanceof SecurityCertificateViewModel.AbstractC11805d.b) && ((SecurityCertificateViewModel.AbstractC11805d.b) abstractC11805d).getCertificateInSystemStore();
                TextView textView = (TextView) aVar.m8778b(C7990f.f27990m9);
                if (textView != null) {
                    textView.setText(z9 ? C7996l.f29205Pr : C7996l.f29247Qr);
                }
                View viewM8778b = aVar.m8778b(C7990f.f27993n1);
                if (viewM8778b != null) {
                    final SecurityCertificateFragment securityCertificateFragment = this.f20114i;
                    viewM8778b.setOnClickListener(new View.OnClickListener() { // from class: Z1.w
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            SecurityCertificateFragment.C5590c.a.m20274c(securityCertificateFragment, view2);
                        }
                    });
                }
                View viewM8778b2 = aVar.m8778b(C7990f.f27944i7);
                if (viewM8778b2 != null) {
                    this.f20114i.m20177W0(viewM8778b2, this.f20113e);
                }
                aVar.m8778b(C7990f.f27797V5);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m20275b(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$c$b */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$c;", "Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5590c, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f20115e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5590c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$c$c */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$c;", "Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5590c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SecurityCertificateViewModel.AbstractC11805d f20116e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(SecurityCertificateViewModel.AbstractC11805d abstractC11805d) {
                super(1);
                this.f20116e = abstractC11805d;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5590c it) {
                Intrinsics3.m34267g(it, "it");
                SecurityCertificateViewModel.AbstractC11805d abstractC11805d = this.f20116e;
                SecurityCertificateViewModel.AbstractC11805d.b bVar = abstractC11805d instanceof SecurityCertificateViewModel.AbstractC11805d.b ? (SecurityCertificateViewModel.AbstractC11805d.b) abstractC11805d : null;
                Boolean boolValueOf = bVar != null ? Boolean.valueOf(bVar.getCertificateInSystemStore()) : null;
                SecurityCertificateViewModel.AbstractC11805d configuration = it.getConfiguration();
                SecurityCertificateViewModel.AbstractC11805d.b bVar2 = configuration instanceof SecurityCertificateViewModel.AbstractC11805d.b ? (SecurityCertificateViewModel.AbstractC11805d.b) configuration : null;
                return Boolean.valueOf(Intrinsics3.m34262b(boolValueOf, bVar2 != null ? Boolean.valueOf(bVar2.getCertificateInSystemStore()) : null));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5590c(SecurityCertificateFragment securityCertificateFragment, SecurityCertificateViewModel.AbstractC11805d configuration) {
            super(C7991g.f28404p4, new a(configuration, securityCertificateFragment), null, b.f20115e, new c(configuration), false, 36, null);
            Intrinsics3.m34267g(configuration, "configuration");
            this.f20112h = securityCertificateFragment;
            this.configuration = configuration;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final SecurityCertificateViewModel.AbstractC11805d getConfiguration() {
            return this.configuration;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$c0 */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5591c0 extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f20117e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5591c0(String str) {
            super(0);
            this.f20117e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f20117e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001BS\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u001e\u0010\r\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R/\u0010\r\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u000b0\n8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$d;", "LN4/S;", "Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;", "", "title", "summary", "buttonText", "Lkotlin/Function0;", "Le7/E;", "onButtonClick", "", "Le7/n;", "", "summaryLinks", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;IIILt7/a;[Le7/n;)V", "g", "I", "k", "()I", "h", "j", IntegerTokenConverter.CONVERTER_KEY, "Lt7/a;", "getOnButtonClick", "()Lt7/a;", "[Le7/n;", "getSummaryLinks", "()[Le7/n;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5592d extends AbstractC1350S<C5592d> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int title;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final int summary;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final int buttonText;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final InterfaceC10177a<Unit> onButtonClick;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final Tuples<String, InterfaceC10177a<Unit>>[] summaryLinks;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ SecurityCertificateFragment f20123l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d$a */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f20124e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Tuples<String, InterfaceC10177a<Unit>>[] f20125i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ int f20126j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ int f20127k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ InterfaceC10177a<Unit> f20128l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i10, Tuples<String, InterfaceC10177a<Unit>>[] tuplesArr, int i11, int i12, InterfaceC10177a<Unit> interfaceC10177a) {
                super(3);
                this.f20124e = i10;
                this.f20125i = tuplesArr;
                this.f20126j = i11;
                this.f20127k = i12;
                this.f20128l = interfaceC10177a;
            }

            /* JADX INFO: renamed from: c */
            public static final void m20282c(InterfaceC10177a onButtonClick, View view) {
                Intrinsics3.m34267g(onButtonClick, "$onButtonClick");
                onButtonClick.invoke();
            }

            /* JADX INFO: renamed from: b */
            public final void m20283b(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = (TextView) aVar.m8778b(C7990f.f28133z9);
                if (textView != null) {
                    textView.setText(view.getContext().getString(this.f20124e));
                }
                TextView textView2 = (TextView) aVar.m8778b(C7990f.f27990m9);
                if (textView2 != null) {
                    Tuples<String, InterfaceC10177a<Unit>>[] tuplesArr = this.f20125i;
                    int i10 = this.f20126j;
                    ArrayList arrayList = new ArrayList(tuplesArr.length);
                    for (Tuples<String, InterfaceC10177a<Unit>> tuples : tuplesArr) {
                        arrayList.add(tuples.m27666c());
                    }
                    String[] strArr = (String[]) arrayList.toArray(new String[0]);
                    Context context = textView2.getContext();
                    Intrinsics3.m34266f(context, "getContext(...)");
                    Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length);
                    textView2.setText(i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length)), 63));
                    textView2.setMovementMethod(new CustomizableLinkMovementMethod(textView2, (Tuples<String, ? extends InterfaceC10177a<Unit>>[]) Arrays.copyOf(tuplesArr, tuplesArr.length)));
                }
                Button button = (Button) aVar.m8778b(C7990f.f27977l7);
                if (button != null) {
                    int i11 = this.f20127k;
                    final InterfaceC10177a<Unit> interfaceC10177a = this.f20128l;
                    button.setText(button.getContext().getString(i11));
                    button.setOnClickListener(new View.OnClickListener() { // from class: Z1.x
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            SecurityCertificateFragment.C5592d.a.m20282c(interfaceC10177a, view2);
                        }
                    });
                    VisibilityExtensions.m13036c(button);
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m20283b(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d$b */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$d;", "Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5592d, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f20129e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i10) {
                super(1);
                this.f20129e = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5592d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f20129e == it.getTitle());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d$c */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$d;", "Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5592d, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f20130e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f20131i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(int i10, int i11) {
                super(1);
                this.f20130e = i10;
                this.f20131i = i11;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5592d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f20130e == it.getSummary() && this.f20131i == it.getButtonText());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5592d(@StringRes SecurityCertificateFragment securityCertificateFragment, @StringRes int i10, @StringRes int i11, int i12, InterfaceC10177a<Unit> onButtonClick, Tuples<String, InterfaceC10177a<Unit>>[] summaryLinks) {
            super(C7991g.f28261U2, new a(i10, summaryLinks, i11, i12, onButtonClick), null, new b(i10), new c(i11, i12), false, 36, null);
            Intrinsics3.m34267g(onButtonClick, "onButtonClick");
            Intrinsics3.m34267g(summaryLinks, "summaryLinks");
            this.f20123l = securityCertificateFragment;
            this.title = i10;
            this.summary = i11;
            this.buttonText = i12;
            this.onButtonClick = onButtonClick;
            this.summaryLinks = summaryLinks;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final int getButtonText() {
            return this.buttonText;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final int getSummary() {
            return this.summary;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final int getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d0 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5593d0 extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f20132e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5593d0(Fragment fragment) {
            super(0);
            this.f20132e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f20132e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B9\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010¨\u0006\u0014"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$e;", "LN4/S;", "Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;", "", "title", "summary", "buttonText", "Lkotlin/Function1;", "Landroid/view/View;", "Le7/E;", "onButtonClick", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;IIILkotlin/jvm/functions/Function1;)V", "g", "I", "k", "()I", "h", "j", IntegerTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5594e extends AbstractC1350S<C5594e> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int title;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final int summary;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final int buttonText;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ SecurityCertificateFragment f20136j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e$a */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f20137e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f20138i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ int f20139j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Function1<View, Unit> f20140k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(int i10, int i11, int i12, Function1<? super View, Unit> function1) {
                super(3);
                this.f20137e = i10;
                this.f20138i = i11;
                this.f20139j = i12;
                this.f20140k = function1;
            }

            /* JADX INFO: renamed from: c */
            public static final void m20290c(Function1 onButtonClick, View view) {
                Intrinsics3.m34267g(onButtonClick, "$onButtonClick");
                Intrinsics3.m34264d(view);
                onButtonClick.invoke(view);
            }

            /* JADX INFO: renamed from: b */
            public final void m20291b(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = (TextView) aVar.m8778b(C7990f.f28133z9);
                if (textView != null) {
                    textView.setText(view.getContext().getString(this.f20137e));
                }
                TextView textView2 = (TextView) aVar.m8778b(C7990f.f27990m9);
                if (textView2 != null) {
                    Context context = view.getContext();
                    Intrinsics3.m34266f(context, "getContext(...)");
                    int i10 = this.f20138i;
                    textView2.setText(i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[0], 0)), 63));
                }
                Button button = (Button) aVar.m8778b(C7990f.f27977l7);
                if (button != null) {
                    int i11 = this.f20139j;
                    final Function1<View, Unit> function1 = this.f20140k;
                    button.setText(button.getContext().getString(i11));
                    button.setOnClickListener(new View.OnClickListener() { // from class: Z1.y
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            SecurityCertificateFragment.C5594e.a.m20290c(function1, view2);
                        }
                    });
                    VisibilityExtensions.m13036c(button);
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m20291b(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e$b */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$e;", "Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5594e, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f20141e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i10) {
                super(1);
                this.f20141e = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5594e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f20141e == it.getTitle());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e$c */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$e;", "Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5594e, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f20142e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f20143i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(int i10, int i11) {
                super(1);
                this.f20142e = i10;
                this.f20143i = i11;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5594e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f20142e == it.getSummary() && this.f20143i == it.getButtonText());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5594e(@StringRes SecurityCertificateFragment securityCertificateFragment, @StringRes int i10, @StringRes int i11, int i12, Function1<? super View, Unit> onButtonClick) {
            super(C7991g.f28261U2, new a(i10, i11, i12, onButtonClick), null, new b(i10), new c(i11, i12), false, 36, null);
            Intrinsics3.m34267g(onButtonClick, "onButtonClick");
            this.f20136j = securityCertificateFragment;
            this.title = i10;
            this.summary = i11;
            this.buttonText = i12;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final int getButtonText() {
            return this.buttonText;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final int getSummary() {
            return this.summary;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final int getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$e0 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5595e0 extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f20144e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5595e0(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f20144e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f20144e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$f */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B9\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\u001e\u0010\u000b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b0\u0007¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R/\u0010\u000b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b0\u00078\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$f;", "LN4/S;", "Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;", "", "title", "", "summary", "", "Le7/n;", "Lkotlin/Function0;", "Le7/E;", "summaryLinks", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;Ljava/lang/String;I[Le7/n;)V", "g", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "h", "I", IntegerTokenConverter.CONVERTER_KEY, "()I", "[Le7/n;", "getSummaryLinks", "()[Le7/n;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5596f extends AbstractC1350S<C5596f> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String title;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final int summary;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final Tuples<String, InterfaceC10177a<Unit>>[] summaryLinks;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ SecurityCertificateFragment f20148j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$f$a */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f20149e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Tuples<String, InterfaceC10177a<Unit>>[] f20150i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ int f20151j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, Tuples<String, InterfaceC10177a<Unit>>[] tuplesArr, int i10) {
                super(3);
                this.f20149e = str;
                this.f20150i = tuplesArr;
                this.f20151j = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m20296a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = (TextView) aVar.m8778b(C7990f.f28133z9);
                if (textView != null) {
                    textView.setText(this.f20149e);
                }
                TextView textView2 = (TextView) aVar.m8778b(C7990f.f27990m9);
                if (textView2 != null) {
                    Tuples<String, InterfaceC10177a<Unit>>[] tuplesArr = this.f20150i;
                    int i10 = this.f20151j;
                    ArrayList arrayList = new ArrayList(tuplesArr.length);
                    for (Tuples<String, InterfaceC10177a<Unit>> tuples : tuplesArr) {
                        arrayList.add(tuples.m27666c());
                    }
                    String[] strArr = (String[]) arrayList.toArray(new String[0]);
                    Context context = textView2.getContext();
                    Intrinsics3.m34266f(context, "getContext(...)");
                    Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length);
                    textView2.setText(i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length)), 63));
                    textView2.setMovementMethod(new CustomizableLinkMovementMethod(textView2, (Tuples<String, ? extends InterfaceC10177a<Unit>>[]) Arrays.copyOf(tuplesArr, tuplesArr.length)));
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m20296a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$f$b */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$f;", "Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$f;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5596f, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f20152e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str) {
                super(1);
                this.f20152e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5596f it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f20152e, it.getTitle()));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$f$c */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$f;", "Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$f;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5596f, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f20153e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(int i10) {
                super(1);
                this.f20153e = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5596f it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f20153e == it.getSummary());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5596f(SecurityCertificateFragment securityCertificateFragment, @StringRes String title, int i10, Tuples<String, InterfaceC10177a<Unit>>[] summaryLinks) {
            super(C7991g.f28261U2, new a(title, summaryLinks, i10), null, new b(title), new c(i10), false, 36, null);
            Intrinsics3.m34267g(title, "title");
            Intrinsics3.m34267g(summaryLinks, "summaryLinks");
            this.f20148j = securityCertificateFragment;
            this.title = title;
            this.summary = i10;
            this.summaryLinks = summaryLinks;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final int getSummary() {
            return this.summary;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$f0 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5597f0 extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f20154e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5597f0(Lazy5 lazy5) {
            super(0);
            this.f20154e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f20154e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$g */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000b¨\u0006\u000e"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$g;", "LN4/S;", "Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;", "", "title", "summary", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;II)V", "g", "I", "j", "()I", "h", IntegerTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5598g extends AbstractC1350S<C5598g> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int title;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final int summary;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$g$a */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f20158e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f20159i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i10, int i11) {
                super(3);
                this.f20158e = i10;
                this.f20159i = i11;
            }

            /* JADX INFO: renamed from: a */
            public final void m20301a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = (TextView) aVar.m8778b(C7990f.f28133z9);
                if (textView != null) {
                    textView.setText(view.getContext().getString(this.f20158e));
                }
                TextView textView2 = (TextView) aVar.m8778b(C7990f.f27990m9);
                if (textView2 == null) {
                    return;
                }
                textView2.setText(view.getContext().getString(this.f20159i));
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m20301a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$g$b */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$g;", "Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$g;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5598g, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f20160e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i10) {
                super(1);
                this.f20160e = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5598g it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f20160e == it.getTitle());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$g$c */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$g;", "Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment$g;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5598g, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f20161e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(int i10) {
                super(1);
                this.f20161e = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5598g it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f20161e == it.getSummary());
            }
        }

        public C5598g(@StringRes int i10, int i11) {
            super(C7991g.f28261U2, new a(i10, i11), null, new b(i10), new c(i11), false, 36, null);
            this.title = i10;
            this.summary = i11;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final int getSummary() {
            return this.summary;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final int getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$g0 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5599g0 extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f20162e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f20163i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5599g0(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f20162e = interfaceC10177a;
            this.f20163i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f20162e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f20163i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$h */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5600h {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20164a;

        static {
            int[] iArr = new int[RootGeneration.values().length];
            try {
                iArr[RootGeneration.Unknown.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RootGeneration.Modern.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RootGeneration.Legacy.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f20164a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$i */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5601i extends Lambda implements Function1<View, Unit> {
        public C5601i() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20304a(View it) {
            Intrinsics3.m34267g(it, "it");
            SecurityCertificateFragment.this.m20166L0();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m20304a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$j */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5602j extends Lambda implements Function1<View, Unit> {
        public C5602j() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20305a(View it) {
            Intrinsics3.m34267g(it, "it");
            SecurityCertificateFragment.this.m20166L0();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m20305a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$k */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5603k extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f20167e;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$k$a */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f20168e = new a();

            public a() {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5603k(Context context) {
            super(0);
            this.f20167e = context;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Navigation2.f32346a.m29049p(this.f20167e, a.f20168e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$l */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5604l extends Lambda implements InterfaceC10177a<Unit> {
        public C5604l() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            SecurityCertificateFragment.this.m20173S0();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$m */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5605m extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f20170e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SecurityCertificateFragment f20171i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5605m(Context context, SecurityCertificateFragment securityCertificateFragment) {
            super(0);
            this.f20170e = context;
            this.f20171i = securityCertificateFragment;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Navigation2.m29027F(Navigation2.f32346a, this.f20170e, this.f20171i.m20119G0().mo1611A("adguard-security-certificate"), null, false, 12, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$n */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5606n extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f20173i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$n$a */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LJ/f;", "it", "Le7/E;", "a", "(LJ/f;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<HttpsCertificateMoveResult, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SecurityCertificateFragment f20174e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Context f20175i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$n$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11303a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Context f20176e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ HttpsCertificateMoveResult f20177i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11303a(Context context, HttpsCertificateMoveResult httpsCertificateMoveResult) {
                    super(0);
                    this.f20176e = context;
                    this.f20177i = httpsCertificateMoveResult;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    Toast.makeText(this.f20176e, this.f20177i.getMessageForLog(), 0).show();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SecurityCertificateFragment securityCertificateFragment, Context context) {
                super(1);
                this.f20174e = securityCertificateFragment;
                this.f20175i = context;
            }

            /* JADX INFO: renamed from: a */
            public final void m20307a(HttpsCertificateMoveResult it) {
                Intrinsics3.m34267g(it, "it");
                SerialWorkExecutor2.m34952a(this.f20174e.m20122I0().mo34953a(), new C11303a(this.f20175i, it));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HttpsCertificateMoveResult httpsCertificateMoveResult) {
                m20307a(httpsCertificateMoveResult);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5606n(Context context) {
            super(1);
            this.f20173i = context;
        }

        /* JADX INFO: renamed from: a */
        public final void m20306a(View it) {
            Intrinsics3.m34267g(it, "it");
            SecurityCertificateFragment.this.m20164J0().m10700k(new a(SecurityCertificateFragment.this, this.f20173i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m20306a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$o */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5607o extends Lambda implements Function1<View, Unit> {
        public C5607o() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20308a(View it) {
            Intrinsics3.m34267g(it, "it");
            SecurityCertificateFragment.this.m20165K0();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m20308a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$p */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5608p extends Lambda implements Function1<View, Unit> {
        public C5608p() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20309a(View it) {
            Intrinsics3.m34267g(it, "it");
            SecurityCertificateFragment.this.m20165K0();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m20309a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$q */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5609q extends Lambda implements Function1<View, Unit> {
        public C5609q() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20310a(View it) {
            Intrinsics3.m34267g(it, "it");
            SecurityCertificateFragment.this.m20166L0();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m20310a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$r */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5610r extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f20181e;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$r$a */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f20182e = new a();

            public a() {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5610r(Context context) {
            super(0);
            this.f20181e = context;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Navigation2.f32346a.m29049p(this.f20181e, a.f20182e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$s */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5611s extends Lambda implements InterfaceC10177a<Unit> {
        public C5611s() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            SecurityCertificateFragment.this.m20172R0();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$t */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5612t extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f20184e;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$t$a */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f20185e = new a();

            public a() {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5612t(Context context) {
            super(0);
            this.f20184e = context;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Navigation2.f32346a.m29049p(this.f20184e, a.f20185e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$u */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5613u extends Lambda implements InterfaceC10177a<Unit> {
        public C5613u() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            SecurityCertificateFragment.this.m20172R0();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$v */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5614v extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f20187e;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$v$a */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f20188e = new a();

            public a() {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5614v(Context context) {
            super(0);
            this.f20187e = context;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Navigation2.f32346a.m29049p(this.f20187e, a.f20188e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$w */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5615w extends Lambda implements InterfaceC10177a<Unit> {
        public C5615w() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            SecurityCertificateFragment.this.m20172R0();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$x */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5616x extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f20190e;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$x$a */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f20191e = new a();

            public a() {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5616x(Context context) {
            super(0);
            this.f20190e = context;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Navigation2.f32346a.m29049p(this.f20190e, a.f20191e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$y */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5617y extends Lambda implements InterfaceC10177a<Unit> {
        public C5617y() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            SecurityCertificateFragment.this.m20172R0();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$z */
    /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5618z extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f20193e;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$z$a */
        /* JADX INFO: compiled from: SecurityCertificateFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f20194e = new a();

            public a() {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5618z(Context context) {
            super(0);
            this.f20193e = context;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Navigation2.f32346a.m29049p(this.f20193e, a.f20194e);
        }
    }

    public SecurityCertificateFragment() {
        C5591c0 c5591c0 = new C5591c0(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5595e0(new C5593d0(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(SecurityCertificateViewModel.class), new C5597f0(lazy5M27661a), new C5599g0(null, lazy5M27661a), c5591c0);
        DI di = DI.f41138a;
        this.links = LazyJVM.m27662b(new C5585Z(null));
        this.magiskHelper = LazyJVM.m27662b(new C5587a0(null));
        this.threading = LazyJVM.m27662b(new C5589b0(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G0 */
    public final Links m20119G0() {
        return (Links) this.links.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I0 */
    public final Threading m20122I0() {
        return (Threading) this.threading.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X0 */
    public static final void m20138X0(PopupInterface2 popup, View view) {
        Intrinsics3.m34267g(popup, "$popup");
        popup.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y0 */
    public final RecyclerAssistant m20140Y0(OptionalHolder<SecurityCertificateViewModel.AbstractC11805d> configurationHolder) {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            Intrinsics3.m34284x("recyclerView");
            recyclerView = null;
        }
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C5578S(configurationHolder, this), 2, null);
    }

    /* JADX INFO: renamed from: A0 */
    public final List<AbstractC1350S<?>> m20157A0(SecurityCertificateViewModel.AbstractC11805d.b.j jVar) {
        Context context = getContext();
        if (context == null) {
            return Collections4.m28624m();
        }
        String string = context.getString(C7996l.f30133ll);
        Intrinsics3.m34266f(string, "getString(...)");
        return Collections4.m28627p(new C5586a(C7996l.f30520ul, C7996l.f30219nl, string, false), m20161E0(C7996l.f29747cl, C7996l.f29450Vk, jVar.getRootManager()), new C5586a(C7996l.f30477tl, C7996l.f30176ml, string, false));
    }

    /* JADX INFO: renamed from: B0 */
    public final List<AbstractC1350S<?>> m20158B0(SecurityCertificateViewModel.AbstractC11805d.b.k kVar) {
        Context context = getContext();
        if (context == null) {
            return Collections4.m28624m();
        }
        String string = context.getString(C7996l.f30133ll);
        Intrinsics3.m34266f(string, "getString(...)");
        String string2 = context.getString(C7996l.f30047jl);
        Intrinsics3.m34266f(string2, "getString(...)");
        return Collections4.m28627p(new C5586a(C7996l.f30520ul, C7996l.f30219nl, string, false), m20161E0(C7996l.f29747cl, C7996l.f29450Vk, kVar.getRootManager()), new C5586a(C7996l.f30477tl, C7996l.f30348ql, string2, false));
    }

    /* JADX INFO: renamed from: C0 */
    public final List<AbstractC1350S<?>> m20159C0(SecurityCertificateViewModel.AbstractC11805d.b.l lVar) {
        Context context = getContext();
        if (context == null) {
            return Collections4.m28624m();
        }
        DateUtils dateUtils = DateUtils.f13839a;
        String strM15312b = dateUtils.m15312b(this, C7996l.f28904Ik, lVar.getIntermediateValidationDate());
        String strM15312b2 = dateUtils.m15312b(this, C7996l.f28904Ik, lVar.getPersonalValidationDate());
        String string = context.getString(C7996l.f28862Hk);
        Intrinsics3.m34266f(string, "getString(...)");
        C5586a c5586a = new C5586a(C7996l.f30520ul, C7996l.f30219nl, !lVar.getPersonalCertExpired() ? strM15312b2 : string, !lVar.getPersonalCertExpired());
        C5586a c5586a2 = new C5586a(C7996l.f30477tl, C7996l.f30262ol, !lVar.getIntermediateCertExpired() ? strM15312b : string, !lVar.getIntermediateCertExpired());
        int i10 = C7996l.f29366Tk;
        RootState.b.a rootManager = lVar.getRootManager();
        AbstractC1350S<?> abstractC1350SM20161E0 = m20161E0(i10, rootManager != null ? m20174T0(rootManager) : C7996l.f29240Qk, lVar.getRootManager());
        C5592d c5592d = new C5592d(this, C7996l.f29198Pk, C7996l.f29408Uk, C7996l.f29156Ok, new C5614v(context), new Tuples[]{new Tuples("reinstall-intermediate-ca", new C5615w())});
        C5594e c5594e = new C5594e(this, C7996l.f29366Tk, C7996l.f29240Qk, C7996l.f28946Jk, new C5561B(lVar));
        if (lVar.getPersonalCertExpired() && lVar.getIntermediateCertExpired()) {
            return Collections4.m28627p(c5586a, abstractC1350SM20161E0, c5586a2);
        }
        if (!lVar.getPersonalCertExpired() || lVar.getIntermediateCertExpired()) {
            return (lVar.getPersonalCertExpired() || !lVar.getIntermediateCertExpired()) ? Collections4.m28627p(c5586a, c5586a2) : Collections4.m28627p(c5586a, c5592d, c5586a2);
        }
        return Collections4.m28627p(c5586a, c5594e, c5586a2);
    }

    /* JADX INFO: renamed from: D0 */
    public final List<AbstractC1350S<?>> m20160D0(SecurityCertificateViewModel.AbstractC11805d.b.m mVar) {
        Context context = getContext();
        if (context == null) {
            return Collections4.m28624m();
        }
        String string = context.getString(C7996l.f30133ll);
        Intrinsics3.m34266f(string, "getString(...)");
        return Collections4.m28627p(new C5586a(C7996l.f30520ul, C7996l.f30305pl, DateUtils.f13839a.m15312b(this, C7996l.f28904Ik, mVar.getPersonalValidationDate()), true), m20161E0(C7996l.f29747cl, C7996l.f29450Vk, mVar.getRootManager()), new C5586a(C7996l.f30477tl, C7996l.f30176ml, string, false));
    }

    /* JADX INFO: renamed from: E0 */
    public final AbstractC1350S<?> m20161E0(@StringRes int title, @StringRes int summary, RootState.b.a rootManager) {
        return rootManager != null ? new C5594e(this, title, summary, m20171Q0(rootManager), new C5568I(rootManager)) : new C5598g(title, summary);
    }

    /* JADX INFO: renamed from: F0 */
    public final void m20162F0() {
        FileManagerWrapper.f32338a.m29011j(this, 69, new C5569J(m20164J0()), "application/x-x509-ca-cert");
    }

    /* JADX INFO: renamed from: H0 */
    public final MagiskHelper m20163H0() {
        return (MagiskHelper) this.magiskHelper.getValue();
    }

    /* JADX INFO: renamed from: J0 */
    public final SecurityCertificateViewModel m20164J0() {
        return (SecurityCertificateViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: K0 */
    public final void m20165K0() {
        if (AndroidVersion.f36465a.m33750g()) {
            HttpsCaActivationActivity.INSTANCE.m17221b(this, true, SecurityCertificateType.Intermediate);
            return;
        }
        Navigation2 navigation2 = Navigation2.f32346a;
        Context context = getContext();
        Bundle bundle = new Bundle();
        bundle.putSerializable("cert_type", SecurityCertificateType.Intermediate);
        Unit unit = Unit.f31232a;
        Navigation2.m29032x(navigation2, context, HttpsCaInstallationActivity.class, bundle, null, null, 0, 56, null);
    }

    /* JADX INFO: renamed from: L0 */
    public final void m20166L0() {
        if (AndroidVersion.f36465a.m33750g()) {
            HttpsCaActivationActivity.Companion.m17219d(HttpsCaActivationActivity.INSTANCE, this, false, null, 6, null);
        } else {
            Navigation2.m29032x(Navigation2.f32346a, getContext(), HttpsCaInstallationActivity.class, null, null, null, 0, 60, null);
        }
    }

    @StringRes
    /* JADX INFO: renamed from: M0 */
    public final int m20167M0(RootState.b.a aVar) {
        if (Intrinsics3.m34262b(aVar, RootState.b.a.C10930a.f5402a)) {
            return C7996l.f29662al;
        }
        if (Intrinsics3.m34262b(aVar, RootState.b.a.C10931b.f5403a)) {
            return C7996l.f29705bl;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: N0 */
    public final void m20168N0(View sourceView) {
        FragmentActivity activity = getActivity();
        PackageManager packageManager = activity != null ? activity.getPackageManager() : null;
        if (packageManager == null) {
            m20180b1(sourceView);
            return;
        }
        for (String str : f19939w) {
            try {
                Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str);
                if (launchIntentForPackage != null) {
                    startActivity(launchIntentForPackage);
                    return;
                }
            } catch (Exception e10) {
                f19938v.error("Failed to open " + str + ":", e10);
            }
        }
        m20180b1(sourceView);
    }

    /* JADX INFO: renamed from: O0 */
    public final void m20169O0(View sourceView) {
        Intent intentMo6687a = m20163H0().mo6687a();
        if (intentMo6687a == null) {
            m20181c1(sourceView);
            return;
        }
        try {
            startActivity(intentMo6687a);
        } catch (Exception unused) {
            m20181c1(sourceView);
        }
    }

    /* JADX INFO: renamed from: P0 */
    public final void m20170P0(RootState.b.a rootManager, View sourceView) {
        if (Intrinsics3.m34262b(rootManager, RootState.b.a.C10930a.f5402a)) {
            m20168N0(sourceView);
        } else if (Intrinsics3.m34262b(rootManager, RootState.b.a.C10931b.f5403a)) {
            m20169O0(sourceView);
        }
    }

    @StringRes
    /* JADX INFO: renamed from: Q0 */
    public final int m20171Q0(RootState.b.a aVar) {
        if (Intrinsics3.m34262b(aVar, RootState.b.a.C10930a.f5402a)) {
            return C7996l.f29072Mk;
        }
        if (Intrinsics3.m34262b(aVar, RootState.b.a.C10931b.f5403a)) {
            return C7996l.f29114Nk;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: R0 */
    public final void m20172R0() {
        m20164J0().m10698i(new C5573N());
    }

    /* JADX INFO: renamed from: S0 */
    public final void m20173S0() {
        m20164J0().m10699j(new C5574O());
    }

    @StringRes
    /* JADX INFO: renamed from: T0 */
    public final int m20174T0(RootState.b.a aVar) {
        if (Intrinsics3.m34262b(aVar, RootState.b.a.C10930a.f5402a)) {
            return C7996l.f29282Rk;
        }
        if (Intrinsics3.m34262b(aVar, RootState.b.a.C10931b.f5403a)) {
            return C7996l.f29324Sk;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: U0 */
    public final void m20175U0(SecurityCertificateType certificateType, SceneDialog dialog, int failureActId, InterfaceC10177a<Unit> onCertificateMissing, InterfaceC10177a<Unit> onRemoved) {
        m20164J0().m10709t(certificateType, new C5575P(dialog, failureActId, onCertificateMissing, onRemoved));
    }

    @StringRes
    /* JADX INFO: renamed from: V0 */
    public final int m20176V0(RootState.b.a aVar) {
        if (Intrinsics3.m34262b(aVar, RootState.b.a.C10930a.f5402a)) {
            return C7996l.f28827Gr;
        }
        if (Intrinsics3.m34262b(aVar, RootState.b.a.C10931b.f5403a)) {
            return C7996l.f28869Hr;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: W0 */
    public final void m20177W0(View option, SecurityCertificateViewModel.AbstractC11805d configuration) {
        final PopupInterface2 popupInterface2M7711a = PopupPackager2.m7711a(option, !configuration.getRooted() ? C7992h.f28494s : C7992h.f28495t, new C5577R(option, this, configuration));
        option.setOnClickListener(new View.OnClickListener() { // from class: Z1.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SecurityCertificateFragment.m20138X0(popupInterface2M7711a, view);
            }
        });
    }

    /* JADX INFO: renamed from: Z0 */
    public final void m20178Z0(int removeFromUserId, int nextSceneId, boolean certificateInUser, SceneDialog dialog) {
        if (certificateInUser) {
            dialog.mo23881e(removeFromUserId);
        } else {
            dialog.mo23881e(nextSceneId);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a1 */
    public final void m20179a1(View view, SecurityCertificateViewModel.AbstractC11805d configuration) {
        Context context;
        if (configuration.getHttpsFilteringEnabled() || this.httpsFilteringDisabledSnack != null || (context = getContext()) == null) {
            return;
        }
        Snack snack = new Snack(view);
        int i10 = C7996l.f29443Vd;
        Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[0], 0)), 63);
        if (spannedFromHtml == null) {
            return;
        }
        DefaultSnackbarWrapper defaultSnackbarWrapperM14355j = ((Snack) ((Snack) snack.m14364t(spannedFromHtml)).m14356k(-2)).m14379E(context.getText(C7996l.f29401Ud), new C5579T(configuration)).m14355j();
        this.httpsFilteringDisabledSnack = defaultSnackbarWrapperM14355j;
        if (defaultSnackbarWrapperM14355j != null) {
            defaultSnackbarWrapperM14355j.m15552d();
        }
    }

    /* JADX INFO: renamed from: b1 */
    public final void m20180b1(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Cannot open KernelSU", null, sourceView, C5580U.f19991e, 4, null);
    }

    /* JADX INFO: renamed from: c1 */
    public final void m20181c1(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Cannot open Magisk", null, sourceView, C5581V.f19995e, 4, null);
    }

    /* JADX INFO: renamed from: d1 */
    public final void m20182d1(SecurityCertificateViewModel.AbstractC11805d configuration, View sourceView) {
        if (!configuration.getRooted()) {
            m20183e1(sourceView);
            return;
        }
        Intrinsics3.m34265e(configuration, "null cannot be cast to non-null type com.adguard.android.ui.viewmodel.preferences.network.SecurityCertificateViewModel.Configuration.Rooted");
        SecurityCertificateViewModel.AbstractC11805d.b bVar = (SecurityCertificateViewModel.AbstractC11805d.b) configuration;
        int i10 = C5600h.f20164a[bVar.getRootType().ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                return;
            }
            m20184f1(bVar.getCertificateInUserStore(), sourceView);
        } else {
            RootState.b.a rootManager = bVar.getRootManager();
            if (rootManager != null) {
                m20185g1(rootManager, sourceView);
            } else {
                m20184f1(bVar.getCertificateInUserStore(), sourceView);
            }
        }
    }

    /* JADX INFO: renamed from: e1 */
    public final void m20183e1(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Remove HTTPS CA from user storage", null, sourceView, new C5582W(activity, this), 4, null);
    }

    /* JADX INFO: renamed from: f1 */
    public final void m20184f1(boolean certificateInUser, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        SceneDialogPackager3.m1345b(activity, "Remove CA from legacy rooted devices", null, sourceView, new C5583X(certificateInUser, new Ref(), new Ref(), activity), 4, null);
    }

    /* JADX INFO: renamed from: g1 */
    public final void m20185g1(RootState.b.a rootManager, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Remove HTTPS CA for Modern Rooted devices", null, sourceView, new C5584Y(rootManager, sourceView), 4, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h1 */
    public final void m20186h1(@StringRes int warningId) {
        View view = getView();
        if (view != null) {
            ((Snack) new Snack(view).m14362r(warningId)).m14369y();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Uri data2;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 69 && resultCode == -1) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                RelatedToHttpsFilteringExtension.m15320c(this, activity, null, null, null, 14, null);
            }
            if (data == null || (data2 = data.getData()) == null) {
                return;
            }
            m20164J0().m10701l(data2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28318d2, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        DefaultSnackbarWrapper defaultSnackbarWrapper = this.httpsFilteringDisabledSnack;
        if (defaultSnackbarWrapper != null) {
            defaultSnackbarWrapper.m15549a();
        }
        this.httpsFilteringDisabledSnack = null;
        this.recyclerAssistant = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics3.m34267g(permissions, "permissions");
        Intrinsics3.m34267g(grantResults, "grantResults");
        FragmentExtensions.m23998g(this, grantResults, new C5570K(this), C7996l.f30483tr, requestCode, FileManagerWrapper.a.WRITE);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        RecyclerView recyclerView = this.recyclerView;
        AnimationView animationView = null;
        if (recyclerView == null) {
            Intrinsics3.m34284x("recyclerView");
            recyclerView = null;
        }
        recyclerView.setAlpha(0.0f);
        AnimationView animationView2 = this.preloader;
        if (animationView2 == null) {
            Intrinsics3.m34284x("preloader");
        } else {
            animationView = animationView2;
        }
        animationView.setAlpha(1.0f);
        m20164J0().m10708s();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(C7990f.f28076u7);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        this.preloader = (AnimationView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(C7990f.f27788U7);
        Intrinsics3.m34266f(viewFindViewById2, "findViewById(...)");
        this.recyclerView = (RecyclerView) viewFindViewById2;
        RealTimeLiveData<OptionalHolder<SecurityCertificateViewModel.AbstractC11805d>> realTimeLiveDataM10705p = m20164J0().m10705p();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM10705p.observe(viewLifecycleOwner, new C5576Q(new C5571L(view)));
        RealTimeLiveData<HttpsFilteringManager.c> realTimeLiveDataM10704o = m20164J0().m10704o();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        realTimeLiveDataM10704o.observe(viewLifecycleOwner2, new C5576Q(new C5572M()));
    }

    /* JADX INFO: renamed from: p0 */
    public final List<AbstractC1350S<?>> m20187p0(SecurityCertificateViewModel.AbstractC11805d.a.C10973a c10973a) {
        Context context = getContext();
        if (context == null) {
            return Collections4.m28624m();
        }
        String strM15312b = DateUtils.f13839a.m15312b(this, C7996l.f28904Ik, c10973a.getPersonalValidationDate());
        String string = context.getString(C7996l.f28862Hk);
        Intrinsics3.m34266f(string, "getString(...)");
        AbstractC1350S c5598g = new C5598g(C7996l.f30005il, C7996l.f29962hl);
        C5594e c5594e = new C5594e(this, C7996l.f29833el, C7996l.f29576Yk, C7996l.f28988Kk, new C5563D());
        C5586a c5586a = new C5586a(C7996l.f30520ul, C7996l.f30305pl, !c10973a.getPersonalCertExpired() ? strM15312b : string, !c10973a.getPersonalCertExpired());
        if (c10973a.getPersonalCertExpired()) {
            c5598g = c5594e;
        }
        return Collections4.m28627p(c5586a, c5598g);
    }

    /* JADX INFO: renamed from: q0 */
    public final List<AbstractC1350S<?>> m20188q0(SecurityCertificateViewModel.AbstractC11805d.a.b bVar) {
        Context context = getContext();
        if (context == null) {
            return Collections4.m28624m();
        }
        String string = context.getString(C7996l.f30047jl);
        Intrinsics3.m34266f(string, "getString(...)");
        return Collections4.m28627p(new C5586a(C7996l.f30520ul, C7996l.f30391rl, string, false), new C5594e(this, C7996l.f29833el, C7996l.f29576Yk, C7996l.f28988Kk, new C5601i()));
    }

    /* JADX INFO: renamed from: r0 */
    public final List<AbstractC1350S<?>> m20189r0(SecurityCertificateViewModel.AbstractC11805d.b.a aVar) {
        Context context = getContext();
        if (context == null) {
            return Collections4.m28624m();
        }
        String string = context.getString(C7996l.f30047jl);
        Intrinsics3.m34266f(string, "getString(...)");
        String string2 = context.getString(C7996l.f30133ll);
        Intrinsics3.m34266f(string2, "getString(...)");
        return Collections4.m28627p(new C5586a(C7996l.f30520ul, C7996l.f30391rl, string, false), m20161E0(C7996l.f29747cl, C7996l.f29450Vk, aVar.getRootManager()), new C5586a(C7996l.f30477tl, C7996l.f30176ml, string2, false));
    }

    /* JADX INFO: renamed from: s0 */
    public final List<AbstractC1350S<?>> m20190s0(SecurityCertificateViewModel.AbstractC11805d.b.C10974b c10974b) {
        Context context = getContext();
        if (context == null) {
            return Collections4.m28624m();
        }
        String strM15312b = DateUtils.f13839a.m15312b(this, C7996l.f28904Ik, c10974b.getIntermediateValidationDate());
        String string = context.getString(C7996l.f30047jl);
        Intrinsics3.m34266f(string, "getString(...)");
        String string2 = context.getString(C7996l.f28862Hk);
        Intrinsics3.m34266f(string2, "getString(...)");
        AbstractC1350S c5594e = new C5594e(this, C7996l.f29833el, C7996l.f29576Yk, C7996l.f28988Kk, new C5609q());
        C5592d c5592d = new C5592d(this, C7996l.f29198Pk, C7996l.f29408Uk, C7996l.f29156Ok, new C5566G(context), new Tuples[]{new Tuples("reinstall-intermediate-ca", new C5567H())});
        C5586a c5586a = new C5586a(C7996l.f30520ul, C7996l.f30391rl, string, false);
        if (c10974b.getIntermediateCertExpired()) {
            c5594e = c5592d;
        }
        return Collections4.m28627p(c5586a, c5594e, new C5586a(C7996l.f30477tl, C7996l.f30262ol, !c10974b.getIntermediateCertExpired() ? strM15312b : string2, !c10974b.getIntermediateCertExpired()));
    }

    /* JADX INFO: renamed from: t0 */
    public final List<AbstractC1350S<?>> m20191t0(SecurityCertificateViewModel.AbstractC11805d.b.c cVar) {
        Context context = getContext();
        if (context == null) {
            return Collections4.m28624m();
        }
        DateUtils dateUtils = DateUtils.f13839a;
        String strM15312b = dateUtils.m15312b(this, C7996l.f28904Ik, cVar.getIntermediateValidationDate());
        String strM15312b2 = dateUtils.m15312b(this, C7996l.f28904Ik, cVar.getPersonalValidationDate());
        String string = context.getString(C7996l.f28862Hk);
        Intrinsics3.m34266f(string, "getString(...)");
        C5586a c5586a = new C5586a(C7996l.f30520ul, C7996l.f30219nl, !cVar.getPersonalCertExpired() ? strM15312b2 : string, !cVar.getPersonalCertExpired());
        C5586a c5586a2 = new C5586a(C7996l.f30477tl, C7996l.f30262ol, !cVar.getIntermediateCertExpired() ? strM15312b : string, !cVar.getIntermediateCertExpired());
        int i10 = C7996l.f29366Tk;
        RootState.b.a rootManager = cVar.getRootManager();
        AbstractC1350S<?> abstractC1350SM20161E0 = m20161E0(i10, rootManager != null ? m20174T0(rootManager) : C7996l.f29240Qk, cVar.getRootManager());
        C5592d c5592d = new C5592d(this, C7996l.f29198Pk, C7996l.f29408Uk, C7996l.f29156Ok, new C5616x(context), new Tuples[]{new Tuples("reinstall-intermediate-ca", new C5617y())});
        C5594e c5594e = new C5594e(this, C7996l.f29366Tk, C7996l.f29240Qk, C7996l.f28946Jk, new C5562C(cVar));
        if (cVar.getPersonalCertExpired() && cVar.getIntermediateCertExpired()) {
            return Collections4.m28627p(c5586a, abstractC1350SM20161E0, c5586a2);
        }
        if (!cVar.getPersonalCertExpired() || cVar.getIntermediateCertExpired()) {
            return (cVar.getPersonalCertExpired() || !cVar.getIntermediateCertExpired()) ? Collections4.m28627p(c5586a, c5586a2) : Collections4.m28627p(c5586a, c5592d, c5586a2);
        }
        return Collections4.m28627p(c5586a, c5594e, c5586a2);
    }

    /* JADX INFO: renamed from: u0 */
    public final List<AbstractC1350S<?>> m20192u0(SecurityCertificateViewModel.AbstractC11805d.b.C10975d c10975d) {
        Context context = getContext();
        if (context == null) {
            return Collections4.m28624m();
        }
        String string = context.getString(C7996l.f30047jl);
        Intrinsics3.m34266f(string, "getString(...)");
        String strM15312b = DateUtils.f13839a.m15312b(this, C7996l.f28904Ik, c10975d.getPersonalValidationDate());
        String string2 = context.getString(C7996l.f28862Hk);
        Intrinsics3.m34266f(string2, "getString(...)");
        C5594e c5594e = new C5594e(this, C7996l.f29833el, C7996l.f29576Yk, C7996l.f28988Kk, new C5564E());
        C5594e c5594e2 = new C5594e(this, C7996l.f29790dl, C7996l.f29492Wk, C7996l.f28988Kk, new C5607o());
        C5586a c5586a = new C5586a(C7996l.f30520ul, C7996l.f30305pl, !c10975d.getPersonalCertExpired() ? strM15312b : string2, !c10975d.getPersonalCertExpired());
        C5586a c5586a2 = new C5586a(C7996l.f30477tl, C7996l.f30434sl, string, false);
        if (!c10975d.getPersonalCertExpired()) {
            c5594e = c5594e2;
        }
        return Collections4.m28627p(c5586a, c5586a2, c5594e);
    }

    /* JADX INFO: renamed from: v0 */
    public final List<AbstractC1350S<?>> m20193v0(SecurityCertificateViewModel.AbstractC11805d.b.e eVar) {
        Context context = getContext();
        if (context == null) {
            return Collections4.m28624m();
        }
        String strM15312b = DateUtils.f13839a.m15312b(this, C7996l.f28904Ik, eVar.getIntermediateValidationDate());
        String string = context.getString(C7996l.f30090kl);
        Intrinsics3.m34266f(string, "getString(...)");
        C5586a c5586a = new C5586a(C7996l.f30520ul, C7996l.f30305pl, string, false);
        C5586a c5586a2 = new C5586a(C7996l.f30477tl, C7996l.f30434sl, strM15312b, true);
        C5594e c5594e = new C5594e(this, C7996l.f29876fl, C7996l.f29618Zk, C7996l.f29030Lk, new C5606n(context));
        C5592d c5592d = new C5592d(this, C7996l.f29366Tk, C7996l.f29408Uk, C7996l.f29156Ok, new C5618z(context), new Tuples[]{new Tuples("reinstall-personal-ca", new C5560A())});
        C5592d c5592d2 = new C5592d(this, C7996l.f29198Pk, C7996l.f29408Uk, C7996l.f29156Ok, new C5610r(context), new Tuples[]{new Tuples("reinstall-intermediate-ca", new C5611s())});
        if (eVar.getPersonalCertExpired() && eVar.getIntermediateCertExpired()) {
            return Collections4.m28627p(c5586a, c5592d, c5586a2);
        }
        if (!eVar.getPersonalCertExpired() || eVar.getIntermediateCertExpired()) {
            return (eVar.getPersonalCertExpired() || !eVar.getIntermediateCertExpired()) ? Collections4.m28627p(c5586a, c5594e, c5586a2) : Collections4.m28627p(c5586a, c5592d2, c5586a2);
        }
        return Collections4.m28627p(c5586a, c5592d, c5586a2);
    }

    /* JADX INFO: renamed from: w0 */
    public final List<AbstractC1350S<?>> m20194w0(SecurityCertificateViewModel.AbstractC11805d.b.f fVar) {
        Context context = getContext();
        if (context == null) {
            return Collections4.m28624m();
        }
        String strM15312b = DateUtils.f13839a.m15312b(this, C7996l.f28904Ik, fVar.getIntermediateValidationDate());
        String string = context.getString(C7996l.f30133ll);
        Intrinsics3.m34266f(string, "getString(...)");
        return Collections4.m28627p(new C5586a(C7996l.f30520ul, C7996l.f30219nl, string, false), m20161E0(C7996l.f29747cl, C7996l.f29450Vk, fVar.getRootManager()), new C5586a(C7996l.f30477tl, C7996l.f30262ol, strM15312b, true));
    }

    /* JADX INFO: renamed from: x0 */
    public final List<AbstractC1350S<?>> m20195x0(SecurityCertificateViewModel.AbstractC11805d.b.g gVar) {
        Context context = getContext();
        if (context == null) {
            return Collections4.m28624m();
        }
        String string = context.getString(C7996l.f30047jl);
        Intrinsics3.m34266f(string, "getString(...)");
        String strM15312b = DateUtils.f13839a.m15312b(this, C7996l.f28904Ik, gVar.getPersonalValidationDate());
        String string2 = context.getString(C7996l.f28862Hk);
        Intrinsics3.m34266f(string2, "getString(...)");
        C5594e c5594e = new C5594e(this, C7996l.f29833el, C7996l.f29576Yk, C7996l.f28988Kk, new C5565F());
        C5594e c5594e2 = new C5594e(this, C7996l.f29790dl, C7996l.f29534Xk, C7996l.f28988Kk, new C5608p());
        C5586a c5586a = new C5586a(C7996l.f30520ul, C7996l.f30305pl, !gVar.getPersonalCertExpired() ? strM15312b : string2, !gVar.getPersonalCertExpired());
        C5586a c5586a2 = new C5586a(C7996l.f30477tl, C7996l.f30348ql, string, false);
        if (!gVar.getPersonalCertExpired()) {
            c5594e = c5594e2;
        }
        return Collections4.m28627p(c5586a, c5586a2, c5594e);
    }

    /* JADX INFO: renamed from: y0 */
    public final List<AbstractC1350S<?>> m20196y0(SecurityCertificateViewModel.AbstractC11805d.b.h hVar) {
        Context context = getContext();
        if (context == null) {
            return Collections4.m28624m();
        }
        String strM15312b = DateUtils.f13839a.m15312b(this, C7996l.f28904Ik, hVar.getIntermediateValidationDate());
        String string = context.getString(C7996l.f30090kl);
        Intrinsics3.m34266f(string, "getString(...)");
        String string2 = context.getString(C7996l.f28862Hk);
        Intrinsics3.m34266f(string2, "getString(...)");
        String string3 = context.getString(C7996l.f29919gl);
        Intrinsics3.m34266f(string3, "getString(...)");
        RootState.b.a rootManager = hVar.getRootManager();
        int iM20167M0 = rootManager != null ? m20167M0(rootManager) : C7996l.f29618Zk;
        C5586a c5586a = new C5586a(C7996l.f30520ul, C7996l.f30305pl, !hVar.getPersonalCertExpired() ? string : string2, false);
        C5586a c5586a2 = new C5586a(C7996l.f30477tl, C7996l.f30262ol, !hVar.getIntermediateCertExpired() ? strM15312b : string2, !hVar.getIntermediateCertExpired());
        C5596f c5596f = new C5596f(this, string3, iM20167M0, new Tuples[]{new Tuples("adguardcert-download", new C5605m(context, this))});
        C5592d c5592d = new C5592d(this, C7996l.f29366Tk, C7996l.f29408Uk, C7996l.f29156Ok, new C5603k(context), new Tuples[]{new Tuples("reinstall-personal-ca", new C5604l())});
        C5592d c5592d2 = new C5592d(this, C7996l.f29198Pk, C7996l.f29408Uk, C7996l.f29156Ok, new C5612t(context), new Tuples[]{new Tuples("reinstall-intermediate-ca", new C5613u())});
        if (hVar.getPersonalCertExpired() && hVar.getIntermediateCertExpired()) {
            return Collections4.m28627p(c5586a, c5592d, c5586a2);
        }
        if (!hVar.getPersonalCertExpired() || hVar.getIntermediateCertExpired()) {
            return (hVar.getPersonalCertExpired() || !hVar.getIntermediateCertExpired()) ? Collections4.m28627p(c5586a, c5596f, c5586a2) : Collections4.m28627p(c5586a, c5586a2, c5592d2);
        }
        return Collections4.m28627p(c5586a, c5592d, c5586a2);
    }

    /* JADX INFO: renamed from: z0 */
    public final List<AbstractC1350S<?>> m20197z0(SecurityCertificateViewModel.AbstractC11805d.b.i iVar) {
        Context context = getContext();
        if (context == null) {
            return Collections4.m28624m();
        }
        String string = context.getString(C7996l.f30047jl);
        Intrinsics3.m34266f(string, "getString(...)");
        return Collections4.m28627p(new C5586a(C7996l.f30520ul, C7996l.f30391rl, string, false), new C5594e(this, C7996l.f29833el, C7996l.f29576Yk, C7996l.f28988Kk, new C5602j()), new C5586a(C7996l.f30477tl, C7996l.f30348ql, string, false));
    }
}
