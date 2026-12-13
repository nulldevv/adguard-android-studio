package p329f2;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.text.style.AlignmentSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.webkit.URLUtil;
import android.webkit.WebBackForwardList;
import android.webkit.WebChromeClient;
import android.webkit.WebHistoryItem;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.os.Bundle2;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.activity.MainActivity;
import com.adguard.android.p298ui.activity.PrivateBrowserActivity;
import com.adguard.android.p298ui.activity.ShortcutPrivateBrowserRoutingActivity;
import com.adguard.android.p298ui.view.BottomAppBarBehavior;
import com.adguard.android.p298ui.view.BrowserWebView;
import com.adguard.android.p298ui.view.ConstructIEII;
import com.adguard.android.p298ui.viewmodel.browser.BrowserViewModel;
import com.adguard.mobile.multikit.common.p300ui.extension.DrawableExtensions;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.ConstructEditText;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructCTI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import com.fasterxml.jackson.core.JsonPointer;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p025C4.SceneDialogPackager2;
import p025C4.SceneDialogPackager3;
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
import p046E5.Icon;
import p055F4.DefaultActPackager;
import p055F4.SceneStartPackager;
import p063G2.ConstructIEIIExtensions;
import p071H0.OriginalCertificateInfo;
import p096J5.StateBox;
import p096J5.StateBoxBuilder;
import p103K2.TabConfiguration;
import p125M4.PopupRecyclerInterface;
import p125M4.PopupRecyclerPackager;
import p125M4.PopupRecyclerPackager2;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p139N8._Strings;
import p225W4.ListenerExtensions;
import p225W4.VisibilityExtensions;
import p266a5.Snack;
import p281b5.DefaultSnackbarWrapper;
import p315e.C7987c;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p337g.OriginalCertificateInfoExtensions;
import p340g2.RelatedToPrivateBrowserDialogs;
import p340g2.RelatedToPrivateBrowserDialogsExtensions;
import p343g5.Clipboard;
import p343g5.Navigation2;
import p385k3.AndroidVersion;
import p385k3.DeviceName;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p442p5.EndImage;
import p442p5.MiddleImage;
import p442p5.StartImage;
import p471s1.OtherBrowsers;
import p471s1.Tab;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p495u3.DataHashable;
import p505v2.FilteringState2;
import p505v2.FullscreenEventListener;
import p505v2.PageLoadingState;
import p505v2.PrivateBrowserDialog;
import p505v2.RelatedToCreateShorcutXiaomiExtensions;
import p505v2.RelatedToCreateShortcutXiaomi;
import p506v3.DI;
import p530x5.MemCache;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p539y4.DialogThemeStrategy;
import p539y4.SceneDialog;
import p544z.EventRefererPage;
import p552z7._Ranges;
import p557N4.AbstractC1350S;
import p557N4.C1384v;
import p557N4.DividerHandlers;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.UniversalViewHolder;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref4;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: f2.L, reason: use source file name */
/* JADX INFO: compiled from: TabFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000Ì\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 å\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u000e \u0001æ\u0001ç\u0001è\u0001¢\u0001é\u0001ê\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0006J7\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u0006J'\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J'\u0010(\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020'H\u0002¢\u0006\u0004\b(\u0010)J\u0019\u0010+\u001a\u00020\u00072\b\u0010*\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b+\u0010,J5\u00102\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010-\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u000b2\f\u00101\u001a\b\u0012\u0004\u0012\u0002000/H\u0002¢\u0006\u0004\b2\u00103JO\u0010;\u001a\u00020\u00072\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u0002042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u00107\u001a\u00020\u00172\u0006\u00108\u001a\u00020\u00172\u0006\u00109\u001a\u00020\u00172\u0006\u0010:\u001a\u00020\u0017H\u0002¢\u0006\u0004\b;\u0010<J3\u0010C\u001a\u00020\u00072\u0006\u0010>\u001a\u00020=2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010@\u001a\u0004\u0018\u00010?2\b\u0010B\u001a\u0004\u0018\u00010AH\u0002¢\u0006\u0004\bC\u0010DJ\u001f\u0010G\u001a\u00020\u00072\u0006\u0010>\u001a\u00020=2\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bG\u0010HJ\u001f\u0010J\u001a\u00020\u00072\u0006\u0010F\u001a\u00020E2\u0006\u0010I\u001a\u00020=H\u0002¢\u0006\u0004\bJ\u0010KJ)\u0010O\u001a\u00020\u00072\u0006\u0010L\u001a\u00020\u000f2\b\u0010N\u001a\u0004\u0018\u00010M2\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bO\u0010PJ\u001f\u0010Q\u001a\u00020\u00072\u0006\u0010F\u001a\u00020E2\u0006\u0010I\u001a\u00020=H\u0002¢\u0006\u0004\bQ\u0010KJ\u0015\u0010R\u001a\u00020\u0007*\u0004\u0018\u00010=H\u0002¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020\u0007H\u0002¢\u0006\u0004\bT\u0010\u0006J/\u0010X\u001a\u00020\u00072\b\u0010*\u001a\u0004\u0018\u00010\u000f2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020V0U2\u0006\u0010I\u001a\u00020=H\u0002¢\u0006\u0004\bX\u0010YJ\u0017\u0010\\\u001a\u00020A2\u0006\u0010[\u001a\u00020ZH\u0002¢\u0006\u0004\b\\\u0010]J\u0017\u0010^\u001a\u00020A2\u0006\u0010[\u001a\u00020ZH\u0002¢\u0006\u0004\b^\u0010]J\u0017\u0010_\u001a\u00020A2\u0006\u0010[\u001a\u00020ZH\u0002¢\u0006\u0004\b_\u0010]J\u001f\u0010b\u001a\u00020A2\u0006\u0010`\u001a\u00020\u000b2\u0006\u0010a\u001a\u00020\u000bH\u0002¢\u0006\u0004\bb\u0010cJ\u0017\u0010d\u001a\u00020A2\u0006\u0010`\u001a\u00020\u000bH\u0002¢\u0006\u0004\bd\u0010eJ1\u0010i\u001a\u00020\u00072\b\u0010f\u001a\u0004\u0018\u00010=2\u0006\u0010*\u001a\u00020\u000f2\u0006\u0010g\u001a\u00020\u000f2\u0006\u0010h\u001a\u00020\u000fH\u0002¢\u0006\u0004\bi\u0010jJ\u000f\u0010k\u001a\u00020\u0007H\u0002¢\u0006\u0004\bk\u0010\u0006J\u001b\u0010n\u001a\u00020\u0007*\u00020l2\u0006\u0010m\u001a\u00020\u000fH\u0002¢\u0006\u0004\bn\u0010oJ\u001b\u0010p\u001a\u00020\u0007*\u00020l2\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bp\u0010qJ\u001b\u0010r\u001a\u00020\u0007*\u00020l2\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\br\u0010qJ\u001b\u0010t\u001a\u00020\u0007*\u00020s2\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bt\u0010uJ\u0013\u0010v\u001a\u00020\u0007*\u00020sH\u0002¢\u0006\u0004\bv\u0010wJ\u001d\u0010y\u001a\u00020\u0007*\u00020s2\b\u0010x\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\by\u0010zJ\u001d\u0010|\u001a\u00020\u000f*\u0004\u0018\u00010\u000f2\u0006\u0010{\u001a\u00020\u000fH\u0002¢\u0006\u0004\b|\u0010}J\u0015\u0010~\u001a\u0004\u0018\u00010M*\u00020EH\u0002¢\u0006\u0004\b~\u0010\u007fJ\u0016\u0010\u0080\u0001\u001a\u00020\u000b*\u00020EH\u0002¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0016\u0010\u0082\u0001\u001a\u00020Z*\u00020EH\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0018\u0010\u0084\u0001\u001a\u00020\u000b*\u0004\u0018\u00010?H\u0002¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u0018\u0010\u0086\u0001\u001a\u00020\u000b*\u0004\u0018\u00010?H\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0085\u0001J\u0017\u0010\u0088\u0001\u001a\u00020\u0007*\u00030\u0087\u0001H\u0002¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J5\u0010\u008f\u0001\u001a\u0004\u0018\u00010=2\b\u0010\u008b\u0001\u001a\u00030\u008a\u00012\t\u0010\u008c\u0001\u001a\u0004\u0018\u0001042\n\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008d\u0001H\u0016¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J'\u0010\u0092\u0001\u001a\u00020\u00072\u0007\u0010\u0091\u0001\u001a\u00020=2\n\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008d\u0001H\u0017¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u0013\u0010\u0095\u0001\u001a\u00030\u0094\u0001H\u0016¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u000f\u0010\u0097\u0001\u001a\u00020\u0007¢\u0006\u0005\b\u0097\u0001\u0010\u0006J\u000f\u0010\u0098\u0001\u001a\u00020\u0007¢\u0006\u0005\b\u0098\u0001\u0010\u0006J\u0011\u0010\u0099\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b\u0099\u0001\u0010\u0006J\u001c\u0010\u009b\u0001\u001a\u00020\u00072\b\u0010\u009a\u0001\u001a\u00030\u008d\u0001H\u0016¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u001e\u0010\u009d\u0001\u001a\u00020\u00072\n\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008d\u0001H\u0016¢\u0006\u0006\b\u009d\u0001\u0010\u009c\u0001J%\u0010 \u0001\u001a\u00020\u00072\u0007\u0010\u0091\u0001\u001a\u00020=2\b\u0010\u009f\u0001\u001a\u00030\u009e\u0001H\u0016¢\u0006\u0006\b \u0001\u0010¡\u0001J\u0011\u0010¢\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b¢\u0001\u0010\u0006J\u000f\u0010£\u0001\u001a\u00020\u0007¢\u0006\u0005\b£\u0001\u0010\u0006J\u0011\u0010¤\u0001\u001a\u00020\u000bH\u0016¢\u0006\u0005\b¤\u0001\u0010\rJ\u001c\u0010¦\u0001\u001a\u00020\u00072\t\u0010¥\u0001\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0005\b¦\u0001\u0010,J\u0011\u0010§\u0001\u001a\u00020\u0007H\u0014¢\u0006\u0005\b§\u0001\u0010\u0006J\u0011\u0010¨\u0001\u001a\u00020\u0007H\u0014¢\u0006\u0005\b¨\u0001\u0010\u0006J\u0019\u0010©\u0001\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u000fH\u0014¢\u0006\u0005\b©\u0001\u0010,J\u001c\u0010¬\u0001\u001a\u00020\u00072\b\u0010«\u0001\u001a\u00030ª\u0001H\u0014¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001R'\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b®\u0001\u0010¯\u0001\u001a\u0006\b°\u0001\u0010±\u0001\"\u0005\b²\u0001\u0010,R\u0019\u0010´\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010¯\u0001R.\u0010»\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0005\u0012\u00030¶\u00010µ\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b·\u0001\u0010¸\u0001\u001a\u0006\b¹\u0001\u0010º\u0001R\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bx\u0010¾\u0001R\u001b\u0010Á\u0001\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001R\u001c\u0010Å\u0001\u001a\u0005\u0018\u00010Â\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001R)\u0010É\u0001\u001a\u0012\u0012\u0004\u0012\u00020l\u0012\u0005\u0012\u00030Ç\u0001\u0018\u00010Æ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010È\u0001R\u001b\u0010Ë\u0001\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010½\u0001R\u001c\u0010Ï\u0001\u001a\u0005\u0018\u00010Ì\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÍ\u0001\u0010Î\u0001R\u001c\u0010Ó\u0001\u001a\u0005\u0018\u00010Ð\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010Ò\u0001R\u001c\u0010Ö\u0001\u001a\u0005\u0018\u00010Ô\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010Õ\u0001R\u001c\u0010Ø\u0001\u001a\u0005\u0018\u00010Ô\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b×\u0001\u0010Õ\u0001R\u001c\u0010Ü\u0001\u001a\u00070Ù\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÚ\u0001\u0010Û\u0001R\u001c\u0010à\u0001\u001a\u00070Ý\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÞ\u0001\u0010ß\u0001R)\u0010ä\u0001\u001a\u0012\u0012\u0005\u0012\u00030â\u0001\u0012\u0004\u0012\u00020\u000b\u0018\u00010á\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010ã\u0001¨\u0006ë\u0001"}, m34209d2 = {"Lf2/L;", "Lf2/l;", "Lg2/a;", "Lv2/w;", "Lv2/l;", "<init>", "()V", "Le7/E;", "j1", "R1", "B1", "", "m1", "()Z", "M1", "", "sessionId", "Lcom/adguard/android/ui/view/BrowserWebView;", "browser", "Lcom/google/android/material/progressindicator/LinearProgressIndicator;", "progressBar", "Landroidx/recyclerview/widget/RecyclerView;", "searchRecycler", "Landroid/widget/ImageView;", "tabs", "p1", "(Ljava/lang/String;Lcom/adguard/android/ui/view/BrowserWebView;Lcom/google/android/material/progressindicator/LinearProgressIndicator;Landroidx/recyclerview/widget/RecyclerView;Landroid/widget/ImageView;)V", "P0", "LK2/h$a;", "configuration", "e1", "(Lcom/adguard/android/ui/view/BrowserWebView;Landroid/widget/ImageView;LK2/h$a;)V", "LK2/h$d;", "h1", "(Lcom/adguard/android/ui/view/BrowserWebView;LK2/h$d;)V", "Landroid/webkit/WebView;", "LK2/h$b;", "f1", "(Landroid/webkit/WebView;LK2/h$b;)V", "LK2/h$c;", "g1", "(Lcom/adguard/android/ui/view/BrowserWebView;Lcom/google/android/material/progressindicator/LinearProgressIndicator;LK2/h$c;)V", "url", "o1", "(Ljava/lang/String;)V", "searchSuggestionsEnabled", "searchSuggestionsDialogWasShown", "LC5/b;", "LK2/h;", "configurationHolder", "i1", "(Landroidx/recyclerview/widget/RecyclerView;ZZLC5/b;)V", "Landroid/view/ViewGroup;", "settingsContainer", "placeholder", "clear", "reload", "back", "forward", "L1", "(Landroid/view/ViewGroup;Landroid/view/ViewGroup;Landroidx/recyclerview/widget/RecyclerView;Lcom/google/android/material/progressindicator/LinearProgressIndicator;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;)V", "Landroid/view/View;", "option", "Lv2/k;", "filteringState", "", "blockedCount", "G1", "(Landroid/view/View;Ljava/lang/String;Lv2/k;Ljava/lang/Integer;)V", "Ls1/d;", "tab", "J1", "(Landroid/view/View;Ls1/d;)V", "sourceView", "O1", "(Ls1/d;Landroid/view/View;)V", "domain", "Landroid/graphics/drawable/Drawable;", "icon", "K0", "(Ljava/lang/String;Landroid/graphics/drawable/Drawable;Ls1/d;)V", "Q1", "A1", "(Landroid/view/View;)V", "z1", "", "Ls1/c;", "otherBrowserList", "P1", "(Ljava/lang/String;Ljava/util/List;Landroid/view/View;)V", "Lf2/L$f;", "secureState", "U0", "(Lf2/L$f;)I", "V0", "c1", "enabled", "keep", "X0", "(ZZ)I", "d1", "(Z)I", "anchorView", "packageName", "appName", "n1", "(Landroid/view/View;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "R0", "Lcom/adguard/android/ui/view/ConstructIEII;", "text", "F1", "(Lcom/adguard/android/ui/view/ConstructIEII;Ljava/lang/String;)V", "N0", "(Lcom/adguard/android/ui/view/ConstructIEII;Ls1/d;)V", "I1", "Landroid/widget/TextView;", "M0", "(Landroid/widget/TextView;Ls1/d;)V", "L0", "(Landroid/widget/TextView;)V", "s", "E1", "(Landroid/widget/TextView;Ljava/lang/String;)V", "defaultValue", "W0", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Z0", "(Ls1/d;)Landroid/graphics/drawable/Drawable;", "D1", "(Ls1/d;)Z", "a1", "(Ls1/d;)Lf2/L$f;", "S0", "(Lv2/k;)Z", "T0", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "Q0", "(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;)V", "Landroid/view/LayoutInflater;", "inflater", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "D", "()Lz/e;", "w1", "C1", "onDestroyView", "outState", "onSaveInstanceState", "(Landroid/os/Bundle;)V", "onViewStateRestored", "Landroid/webkit/WebChromeClient$CustomViewCallback;", "callback", "a", "(Landroid/view/View;Landroid/webkit/WebChromeClient$CustomViewCallback;)V", "e", "y1", "v", "input", "x1", "K", "O", "J", "Lf2/l$a;", "cancelSearchStrategy", "z", "(Lf2/l$a;)V", "o", "Ljava/lang/String;", "b1", "()Ljava/lang/String;", "setSessionId", "p", "initialInput", "Lx5/n;", "LE5/b;", "q", "Le7/g;", "Y0", "()Lx5/n;", "iconCache", "r", "Landroid/widget/ImageView;", "Lcom/adguard/android/ui/view/BrowserWebView;", "t", "Landroid/widget/TextView;", "collapsedSearch", "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;", "u", "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;", "collapsingView", "LJ5/a;", "Lf2/L$g;", "LJ5/a;", "stateBox", "w", "searchStartIcon", "Lb5/a;", "x", "Lb5/a;", "navigationToAppFailedSnackBar", "Landroid/widget/FrameLayout;", "y", "Landroid/widget/FrameLayout;", "fullscreenContainer", "Lf2/L$d;", "Lf2/L$d;", "savedContentPadding", "A", "savedFragmentContainerPadding", "Lf2/L$e;", "B", "Lf2/L$e;", "searchListener", "Lf2/L$c;", "C", "Lf2/L$c;", "longClickByPointListener", "Lkotlin/Function1;", "Lv2/p;", "Lkotlin/jvm/functions/Function1;", "browserDialogListener", "E", "b", "c", DateTokenConverter.CONVERTER_KEY, "f", "g", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class TabFragment extends BrowserSearchClearableFragment implements RelatedToPrivateBrowserDialogs, RelatedToCreateShortcutXiaomi, FullscreenEventListener {

    /* JADX INFO: renamed from: F */
    public static final AsyncLoggerDecorator f31357F = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(TabFragment.class)));

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public d savedFragmentContainerPadding;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final e searchListener;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final c longClickByPointListener;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public Function1<? super PrivateBrowserDialog, Boolean> browserDialogListener;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public String sessionId = "";

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public String initialInput = "";

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Lazy5 iconCache;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public ImageView tabs;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public BrowserWebView browser;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public TextView collapsedSearch;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public CollapsingView collapsingView;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public StateBox<ConstructIEII, g> stateBox;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public ImageView searchStartIcon;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public DefaultSnackbarWrapper navigationToAppFailedSnackBar;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public FrameLayout fullscreenContainer;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public d savedContentPadding;

    /* JADX INFO: renamed from: f2.L$A */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class A extends Lambda implements InterfaceC10177a<MemCache<String, Icon>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f31374e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public A(String str) {
            super(0);
            this.f31374e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, x5.n<java.lang.String, E5.b>] */
        @Override // p488t7.InterfaceC10177a
        public final MemCache<String, Icon> invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(MemCache.class), this.f31374e);
        }
    }

    /* JADX INFO: renamed from: f2.L$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TabFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"Lf2/L$a;", "Lcom/adguard/android/ui/view/BrowserWebView$b;", "<init>", "(Lf2/L;)V", "", "currentHorizontalScrollOrigin", "currentVerticalScrollOrigin", "previousHorizontalScrollOrigin", "previousVerticalScrollOrigin", "Le7/E;", "a", "(IIII)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C11886a implements BrowserWebView.InterfaceC6638b {
        public C11886a() {
        }

        @Override // com.adguard.android.p298ui.view.BrowserWebView.InterfaceC6638b
        /* JADX INFO: renamed from: a */
        public void mo23411a(int currentHorizontalScrollOrigin, int currentVerticalScrollOrigin, int previousHorizontalScrollOrigin, int previousVerticalScrollOrigin) {
            TabFragment.this.m27880R0();
        }
    }

    /* JADX INFO: renamed from: f2.L$c */
    /* JADX INFO: compiled from: TabFragment.kt */
    @Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\n\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m34209d2 = {"Lf2/L$c;", "Landroid/view/View$OnTouchListener;", "Landroid/view/View$OnLongClickListener;", "<init>", "(Lf2/L;)V", "Landroid/view/View;", "v", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "view", "onLongClick", "(Landroid/view/View;)Z", "option", "", "url", "", "x", "y", "Le7/E;", "a", "(Landroid/view/View;Ljava/lang/String;II)V", "Landroid/graphics/Point;", "e", "Landroid/graphics/Point;", "point", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class c implements View.OnTouchListener, View.OnLongClickListener {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final Point point = new Point(0, 0);

        /* JADX INFO: renamed from: f2.L$c$a */
        /* JADX INFO: compiled from: TabFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LM4/e;", "Le7/E;", "a", "(LM4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<PopupRecyclerPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TabFragment f31378e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f31379i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ View f31380j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ FragmentActivity f31381k;

            /* JADX INFO: renamed from: f2.L$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TabFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "Le7/E;", "b", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11563a extends Lambda implements Function1<ConstructITI, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ TabFragment f31382e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ String f31383i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ View f31384j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ PopupRecyclerPackager f31385k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11563a(TabFragment tabFragment, String str, View view, PopupRecyclerPackager popupRecyclerPackager) {
                    super(1);
                    this.f31382e = tabFragment;
                    this.f31383i = str;
                    this.f31384j = view;
                    this.f31385k = popupRecyclerPackager;
                }

                /* JADX INFO: renamed from: c */
                public static final void m27911c(PopupRecyclerPackager this_popupRecycler, TabFragment this$0, String url, View view) {
                    Intrinsics3.m34267g(this_popupRecycler, "$this_popupRecycler");
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(url, "$url");
                    this_popupRecycler.m7870e();
                    this$0.m28075I().m23598t0(this$0.getSessionId(), url);
                }

                /* JADX INFO: renamed from: b */
                public final void m27912b(ConstructITI constructITI) {
                    Intrinsics3.m34267g(constructITI, "$this$constructITI");
                    TabFragment tabFragment = this.f31382e;
                    String str = this.f31383i;
                    constructITI.setMiddleTitle(tabFragment.m27886W0(str, str));
                    StartImage.a.m37261b(constructITI, ContextCompat.getDrawable(this.f31384j.getContext(), C7989e.f27459f3), false, 2, null);
                    final PopupRecyclerPackager popupRecyclerPackager = this.f31385k;
                    final TabFragment tabFragment2 = this.f31382e;
                    final String str2 = this.f31383i;
                    constructITI.setOnClickListener(new View.OnClickListener() { // from class: f2.M
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            TabFragment.c.a.C11563a.m27911c(popupRecyclerPackager, tabFragment2, str2, view);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ConstructITI constructITI) {
                    m27912b(constructITI);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: f2.L$c$a$b */
            /* JADX INFO: compiled from: TabFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "Le7/E;", "b", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<ConstructITI, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ View f31386e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ PopupRecyclerPackager f31387i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ TabFragment f31388j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ String f31389k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(View view, PopupRecyclerPackager popupRecyclerPackager, TabFragment tabFragment, String str) {
                    super(1);
                    this.f31386e = view;
                    this.f31387i = popupRecyclerPackager;
                    this.f31388j = tabFragment;
                    this.f31389k = str;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m27914c(PopupRecyclerPackager this_popupRecycler, TabFragment this$0, String url, View view) {
                    Intrinsics3.m34267g(this_popupRecycler, "$this_popupRecycler");
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(url, "$url");
                    this_popupRecycler.m7870e();
                    BrowserViewModel.m23504O0(this$0.m28075I(), url, false, 2, null);
                }

                /* JADX INFO: renamed from: b */
                public final void m27915b(ConstructITI constructITI) {
                    Intrinsics3.m34267g(constructITI, "$this$constructITI");
                    constructITI.setMiddleTitle(C7996l.f29633Zz);
                    StartImage.a.m37261b(constructITI, ContextCompat.getDrawable(this.f31386e.getContext(), C7989e.f27413V2), false, 2, null);
                    final PopupRecyclerPackager popupRecyclerPackager = this.f31387i;
                    final TabFragment tabFragment = this.f31388j;
                    final String str = this.f31389k;
                    constructITI.setOnClickListener(new View.OnClickListener() { // from class: f2.N
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            TabFragment.c.a.b.m27914c(popupRecyclerPackager, tabFragment, str, view);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ConstructITI constructITI) {
                    m27915b(constructITI);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: f2.L$c$a$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TabFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "Le7/E;", "b", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11564c extends Lambda implements Function1<ConstructITI, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ View f31390e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ PopupRecyclerPackager f31391i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ TabFragment f31392j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ FragmentActivity f31393k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ String f31394l;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11564c(View view, PopupRecyclerPackager popupRecyclerPackager, TabFragment tabFragment, FragmentActivity fragmentActivity, String str) {
                    super(1);
                    this.f31390e = view;
                    this.f31391i = popupRecyclerPackager;
                    this.f31392j = tabFragment;
                    this.f31393k = fragmentActivity;
                    this.f31394l = str;
                }

                /* JADX INFO: renamed from: c */
                public static final void m27917c(PopupRecyclerPackager this_popupRecycler, TabFragment this$0, FragmentActivity activity, String url, View view) {
                    Intrinsics3.m34267g(this_popupRecycler, "$this_popupRecycler");
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(activity, "$activity");
                    Intrinsics3.m34267g(url, "$url");
                    this_popupRecycler.m7870e();
                    RelatedToPrivateBrowserDialogsExtensions.m28828k(this$0, activity, url);
                }

                /* JADX INFO: renamed from: b */
                public final void m27918b(ConstructITI constructITI) {
                    Intrinsics3.m34267g(constructITI, "$this$constructITI");
                    constructITI.setMiddleTitle(C7996l.f29688bA);
                    StartImage.a.m37261b(constructITI, ContextCompat.getDrawable(this.f31390e.getContext(), C7989e.f27350H2), false, 2, null);
                    final PopupRecyclerPackager popupRecyclerPackager = this.f31391i;
                    final TabFragment tabFragment = this.f31392j;
                    final FragmentActivity fragmentActivity = this.f31393k;
                    final String str = this.f31394l;
                    constructITI.setOnClickListener(new View.OnClickListener() { // from class: f2.O
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            TabFragment.c.a.C11564c.m27917c(popupRecyclerPackager, tabFragment, fragmentActivity, str, view);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ConstructITI constructITI) {
                    m27918b(constructITI);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: f2.L$c$a$d */
            /* JADX INFO: compiled from: TabFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "Le7/E;", "b", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class d extends Lambda implements Function1<ConstructITI, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ View f31395e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ PopupRecyclerPackager f31396i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ FragmentActivity f31397j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ String f31398k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public d(View view, PopupRecyclerPackager popupRecyclerPackager, FragmentActivity fragmentActivity, String str) {
                    super(1);
                    this.f31395e = view;
                    this.f31396i = popupRecyclerPackager;
                    this.f31397j = fragmentActivity;
                    this.f31398k = str;
                }

                /* JADX INFO: renamed from: c */
                public static final void m27920c(PopupRecyclerPackager this_popupRecycler, FragmentActivity activity, View option, String url, View view) {
                    Intrinsics3.m34267g(this_popupRecycler, "$this_popupRecycler");
                    Intrinsics3.m34267g(activity, "$activity");
                    Intrinsics3.m34267g(option, "$option");
                    Intrinsics3.m34267g(url, "$url");
                    this_popupRecycler.m7870e();
                    Clipboard.m28999b(Clipboard.f32337a, activity, option, url, 0, 8, null);
                }

                /* JADX INFO: renamed from: b */
                public final void m27921b(ConstructITI constructITI) {
                    Intrinsics3.m34267g(constructITI, "$this$constructITI");
                    constructITI.setMiddleTitle(C7996l.f29549Xz);
                    StartImage.a.m37261b(constructITI, ContextCompat.getDrawable(this.f31395e.getContext(), C7989e.f27399S0), false, 2, null);
                    final PopupRecyclerPackager popupRecyclerPackager = this.f31396i;
                    final FragmentActivity fragmentActivity = this.f31397j;
                    final View view = this.f31395e;
                    final String str = this.f31398k;
                    constructITI.setOnClickListener(new View.OnClickListener() { // from class: f2.P
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            TabFragment.c.a.d.m27920c(popupRecyclerPackager, fragmentActivity, view, str, view2);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ConstructITI constructITI) {
                    m27921b(constructITI);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TabFragment tabFragment, String str, View view, FragmentActivity fragmentActivity) {
                super(1);
                this.f31378e = tabFragment;
                this.f31379i = str;
                this.f31380j = view;
                this.f31381k = fragmentActivity;
            }

            /* JADX INFO: renamed from: a */
            public final void m27909a(PopupRecyclerPackager popupRecycler) {
                Intrinsics3.m34267g(popupRecycler, "$this$popupRecycler");
                popupRecycler.m7868c(new C11563a(this.f31378e, this.f31379i, this.f31380j, popupRecycler));
                popupRecycler.m7868c(new b(this.f31380j, popupRecycler, this.f31378e, this.f31379i));
                popupRecycler.m7868c(new C11564c(this.f31380j, popupRecycler, this.f31378e, this.f31381k, this.f31379i));
                popupRecycler.m7868c(new d(this.f31380j, popupRecycler, this.f31381k, this.f31379i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupRecyclerPackager popupRecyclerPackager) {
                m27909a(popupRecyclerPackager);
                return Unit.f31232a;
            }
        }

        public c() {
        }

        /* JADX INFO: renamed from: a */
        public final void m27908a(View option, String url, int x9, int y9) {
            FragmentActivity activity = TabFragment.this.getActivity();
            if (activity == null) {
                return;
            }
            PopupRecyclerPackager2.m7878a(option, new a(TabFragment.this, url, option, activity)).mo7864b(x9, y9);
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if ((view instanceof WebView ? (WebView) view : null) == null) {
                return false;
            }
            WebView.HitTestResult hitTestResult = ((WebView) view).getHitTestResult();
            Intrinsics3.m34266f(hitTestResult, "getHitTestResult(...)");
            boolean z9 = hitTestResult.getType() == 7 || hitTestResult.getType() == 8;
            boolean zIsValidUrl = URLUtil.isValidUrl(hitTestResult.getExtra());
            String extra = hitTestResult.getExtra();
            if (!z9 || extra == null || !zIsValidUrl) {
                return false;
            }
            Point point = this.point;
            m27908a(view, extra, point.x, point.y);
            return true;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v10, MotionEvent event) {
            if (event == null || event.getAction() != 0) {
                return false;
            }
            this.point.set((int) event.getX(), (int) event.getY());
            return false;
        }
    }

    /* JADX INFO: renamed from: f2.L$d */
    /* JADX INFO: compiled from: TabFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\t\u0010\f¨\u0006\u000f"}, m34209d2 = {"Lf2/L$d;", "", "", "left", "top", "right", "bottom", "<init>", "(IIII)V", "a", "I", "b", "()I", DateTokenConverter.CONVERTER_KEY, "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int left;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final int top;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final int right;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final int bottom;

        public d(int i10, int i11, int i12, int i13) {
            this.left = i10;
            this.top = i11;
            this.right = i12;
            this.bottom = i13;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getBottom() {
            return this.bottom;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getLeft() {
            return this.left;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getRight() {
            return this.right;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getTop() {
            return this.top;
        }
    }

    /* JADX INFO: renamed from: f2.L$f */
    /* JADX INFO: compiled from: TabFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m34209d2 = {"Lf2/L$f;", "", "<init>", "(Ljava/lang/String;I)V", "Secure", "NotSecure", "NotAvailable", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum f {
        Secure,
        NotSecure,
        NotAvailable;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<f> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: f2.L$g */
    /* JADX INFO: compiled from: TabFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m34209d2 = {"Lf2/L$g;", "", "Lu3/c;", "<init>", "(Ljava/lang/String;I)V", "", "getDataHash", "()J", "dataHash", "Normal", "SearchWithoutSuggestions", "SearchWithSuggestions", "InProgress", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum g implements DataHashable {
        Normal,
        SearchWithoutSuggestions,
        SearchWithSuggestions,
        InProgress;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<g> getEntries() {
            return $ENTRIES;
        }

        public long getDataHash() {
            return ordinal();
        }
    }

    /* JADX INFO: renamed from: f2.L$h */
    /* JADX INFO: compiled from: TabFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class h {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f31406a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f31407b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f31408c;

        static {
            int[] iArr = new int[g.values().length];
            try {
                iArr[g.InProgress.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[g.Normal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[g.SearchWithoutSuggestions.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[g.SearchWithSuggestions.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f31406a = iArr;
            int[] iArr2 = new int[BrowserSearchClearableFragment.a.values().length];
            try {
                iArr2[BrowserSearchClearableFragment.a.Immediately.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[BrowserSearchClearableFragment.a.EmptySearch.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            f31407b = iArr2;
            int[] iArr3 = new int[f.values().length];
            try {
                iArr3[f.Secure.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[f.NotSecure.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[f.NotAvailable.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            f31408c = iArr3;
        }
    }

    /* JADX INFO: renamed from: f2.L$i */
    /* JADX INFO: compiled from: TabFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lv2/p;", "dialogType", "", "a", "(Lv2/p;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements Function1<PrivateBrowserDialog, Boolean> {
        public i() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(PrivateBrowserDialog dialogType) {
            Intrinsics3.m34267g(dialogType, "dialogType");
            TabFragment tabFragment = TabFragment.this;
            FragmentActivity activity = tabFragment.getActivity();
            Tab tabM23590n0 = TabFragment.this.m28075I().m23590n0(TabFragment.this.getSessionId());
            return Boolean.valueOf(RelatedToPrivateBrowserDialogsExtensions.m28820c(tabFragment, activity, tabM23590n0 != null ? TabFragment.this.m27888Z0(tabM23590n0) : null, dialogType));
        }
    }

    /* JADX INFO: renamed from: f2.L$j */
    /* JADX INFO: compiled from: TabFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LK2/h;", "it", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements Function1<OptionalHolder<TabConfiguration>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BrowserWebView f31411i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ImageView f31412j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ LinearProgressIndicator f31413k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ RecyclerView f31414l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(BrowserWebView browserWebView, ImageView imageView, LinearProgressIndicator linearProgressIndicator, RecyclerView recyclerView) {
            super(1);
            this.f31411i = browserWebView;
            this.f31412j = imageView;
            this.f31413k = linearProgressIndicator;
            this.f31414l = recyclerView;
        }

        /* JADX INFO: renamed from: a */
        public final void m27928a(OptionalHolder<TabConfiguration> it) {
            Intrinsics3.m34267g(it, "it");
            TabConfiguration tabConfigurationM1363a = it.m1363a();
            if (tabConfigurationM1363a == null) {
                return;
            }
            if (tabConfigurationM1363a instanceof TabConfiguration.Initial) {
                TabFragment.this.m27895e1(this.f31411i, this.f31412j, (TabConfiguration.Initial) tabConfigurationM1363a);
                return;
            }
            if (tabConfigurationM1363a instanceof TabConfiguration.Load) {
                TabFragment.this.m27896f1(this.f31411i, (TabConfiguration.Load) tabConfigurationM1363a);
                return;
            }
            if (tabConfigurationM1363a instanceof TabConfiguration.PageLoading) {
                TabFragment.this.m27897g1(this.f31411i, this.f31413k, (TabConfiguration.PageLoading) tabConfigurationM1363a);
                return;
            }
            if (tabConfigurationM1363a instanceof TabConfiguration.Search) {
                TabConfiguration.Search search = (TabConfiguration.Search) tabConfigurationM1363a;
                TabFragment.this.m27830i1(this.f31414l, search.getSearchSuggestionsEnabled(), search.getEnabledSearchSuggestionsDialogWasShown(), it);
            } else if (tabConfigurationM1363a instanceof TabConfiguration.e) {
                TabFragment.this.m27856z1();
            } else if (tabConfigurationM1363a instanceof TabConfiguration.Reconfiguration) {
                TabFragment.this.m27898h1(this.f31411i, (TabConfiguration.Reconfiguration) tabConfigurationM1363a);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<TabConfiguration> optionalHolder) {
            m27928a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: f2.L$k */
    /* JADX INFO: compiled from: TabFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC10177a<Unit> f31416i;

        /* JADX INFO: renamed from: f2.L$k$a */
        /* JADX INFO: compiled from: TabFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10177a<Unit> f31417e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC10177a<Unit> interfaceC10177a) {
                super(0);
                this.f31417e = interfaceC10177a;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f31417e.invoke();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(InterfaceC10177a<Unit> interfaceC10177a) {
            super(0);
            this.f31416i = interfaceC10177a;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            WebBackForwardList webBackForwardListCopyBackForwardList;
            WebHistoryItem currentItem;
            FragmentActivity activity = TabFragment.this.getActivity();
            String url = null;
            if (activity != null) {
                TabFragment tabFragment = TabFragment.this;
                InterfaceC10177a<Unit> interfaceC10177a = this.f31416i;
                BrowserWebView browserWebView = tabFragment.browser;
                if (browserWebView != null && (webBackForwardListCopyBackForwardList = browserWebView.copyBackForwardList()) != null && (currentItem = webBackForwardListCopyBackForwardList.getCurrentItem()) != null) {
                    url = currentItem.getUrl();
                }
                RelatedToPrivateBrowserDialogsExtensions.m28823f(tabFragment, activity, null, url, null, null, new a(interfaceC10177a));
            } else {
                activity = null;
            }
            if (activity == null) {
                this.f31416i.invoke();
                Unit unit = Unit.f31232a;
            }
        }
    }

    /* JADX INFO: renamed from: f2.L$l */
    /* JADX INFO: compiled from: TabFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a<Unit> f31418e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(InterfaceC10177a<Unit> interfaceC10177a) {
            super(0);
            this.f31418e = interfaceC10177a;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f31418e.invoke();
        }
    }

    /* JADX INFO: renamed from: f2.L$m */
    /* JADX INFO: compiled from: TabFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements InterfaceC10177a<Unit> {
        public m() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TabFragment.this.m28075I().m23566b0(TabFragment.this.getSessionId(), TabFragment.this.m27900m1());
        }
    }

    /* JADX INFO: renamed from: f2.L$n */
    /* JADX INFO: compiled from: TabFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class n extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstructIEII f31420e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TabFragment f31421i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(ConstructIEII constructIEII, TabFragment tabFragment) {
            super(0);
            this.f31420e = constructIEII;
            this.f31421i = tabFragment;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            String string;
            Editable text = this.f31420e.getText();
            if (text == null || (string = text.toString()) == null) {
                return;
            }
            ConstructIEII constructIEII = this.f31420e;
            TabFragment tabFragment = this.f31421i;
            ConstructEditText editTextView = constructIEII.getEditTextView();
            if (editTextView != null) {
                editTextView.clearFocus();
            }
            FragmentExtensions.m23997f(tabFragment);
            tabFragment.m28075I().m23598t0(tabFragment.getSessionId(), string);
        }
    }

    /* JADX INFO: renamed from: f2.L$o */
    /* JADX INFO: compiled from: TabFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "<anonymous parameter 0>", "", "<anonymous parameter 1>", "Le7/E;", "a", "(DI)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class o extends Lambda implements Function2<Double, Integer, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ CollapsingView f31422e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Toolbar f31423i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(CollapsingView collapsingView, Toolbar toolbar) {
            super(2);
            this.f31422e = collapsingView;
            this.f31423i = toolbar;
        }

        /* JADX INFO: renamed from: a */
        public final void m27929a(double d10, int i10) {
            if (this.f31422e.getOffset() == 0) {
                Toolbar toolbar = this.f31423i;
                Intrinsics3.m34266f(toolbar, "$toolbar");
                VisibilityExtensions.m13035b(toolbar, false, 1, null);
            } else {
                Toolbar toolbar2 = this.f31423i;
                Intrinsics3.m34266f(toolbar2, "$toolbar");
                VisibilityExtensions.m13036c(toolbar2);
            }
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(Double d10, Integer num) {
            m27929a(d10.doubleValue(), num.intValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: f2.L$p */
    /* JADX INFO: compiled from: TabFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/view/ConstructIEII;", "it", "Le7/E;", "a", "(Lcom/adguard/android/ui/view/ConstructIEII;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class p extends Lambda implements Function1<ConstructIEII, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstructIEII f31424e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TabFragment f31425i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f31426j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(ConstructIEII constructIEII, TabFragment tabFragment, String str) {
            super(1);
            this.f31424e = constructIEII;
            this.f31425i = tabFragment;
            this.f31426j = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m27930a(ConstructIEII it) {
            Intrinsics3.m34267g(it, "it");
            ConstructEditText editTextView = this.f31424e.getEditTextView();
            if (editTextView != null) {
                editTextView.requestFocus();
            }
            TabFragment tabFragment = this.f31425i;
            ConstructIEII search = this.f31424e;
            Intrinsics3.m34266f(search, "$search");
            tabFragment.m27863F1(search, this.f31426j);
            ConstructEditText editTextView2 = this.f31424e.getEditTextView();
            if (editTextView2 != null) {
                editTextView2.setSelection(this.f31426j.length());
            }
            this.f31425i.m28075I().m23559X0(this.f31425i.getSessionId(), this.f31426j);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructIEII constructIEII) {
            m27930a(constructIEII);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: f2.L$q */
    /* JADX INFO: compiled from: View.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m34209d2 = {"Le7/E;", "run", "()V", "androidx/core/view/ViewKt$doOnPreDraw$1", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class q implements Runnable {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f31427e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f31428i;

        public q(View view, View view2) {
            this.f31427e = view;
            this.f31428i = view2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f31428i.requestFocus();
            this.f31428i.sendAccessibilityEvent(32);
            this.f31428i.performAccessibilityAction(64, null);
            this.f31428i.sendAccessibilityEvent(8);
        }
    }

    /* JADX INFO: renamed from: f2.L$r */
    /* JADX INFO: compiled from: TabFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LM4/e;", "Le7/E;", "a", "(LM4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class r extends Lambda implements Function1<PopupRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilteringState2 f31430i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Integer f31431j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f31432k;

        /* JADX INFO: renamed from: f2.L$r$a */
        /* JADX INFO: compiled from: TabFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;", "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ConstructITS, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TabFragment f31433e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FilteringState2 f31434i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Integer f31435j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ PopupRecyclerPackager f31436k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ String f31437l;

            /* JADX INFO: renamed from: f2.L$r$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TabFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "checked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11565a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ boolean f31438e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ConstructITS f31439i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ TabFragment f31440j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ PopupRecyclerPackager f31441k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ String f31442l;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11565a(boolean z9, ConstructITS constructITS, TabFragment tabFragment, PopupRecyclerPackager popupRecyclerPackager, String str) {
                    super(1);
                    this.f31438e = z9;
                    this.f31439i = constructITS;
                    this.f31440j = tabFragment;
                    this.f31441k = popupRecyclerPackager;
                    this.f31442l = str;
                }

                /* JADX INFO: renamed from: a */
                public final void m27933a(boolean z9) {
                    if (!this.f31438e) {
                        this.f31439i.setCheckedQuietly(false);
                        return;
                    }
                    BrowserWebView browserWebView = this.f31440j.browser;
                    if (browserWebView == null) {
                        return;
                    }
                    this.f31441k.m7870e();
                    StartImage.a.m37260a(this.f31439i, this.f31440j.m27887X0(z9, false), false, 2, null);
                    this.f31440j.m28075I().m23579h1(this.f31442l, browserWebView, z9);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m27933a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TabFragment tabFragment, FilteringState2 filteringState2, Integer num, PopupRecyclerPackager popupRecyclerPackager, String str) {
                super(1);
                this.f31433e = tabFragment;
                this.f31434i = filteringState2;
                this.f31435j = num;
                this.f31436k = popupRecyclerPackager;
                this.f31437l = str;
            }

            /* JADX INFO: renamed from: a */
            public final void m27932a(ConstructITS constructITS) {
                String string;
                Intrinsics3.m34267g(constructITS, "$this$constructITS");
                boolean zM27883T0 = this.f31433e.m27883T0(this.f31434i);
                if (zM27883T0) {
                    TabFragment tabFragment = this.f31433e;
                    int i10 = C7996l.f29816eA;
                    Integer num = this.f31435j;
                    string = tabFragment.getString(i10, Integer.valueOf(num != null ? num.intValue() : 0));
                } else {
                    string = null;
                }
                String string2 = !zM27883T0 ? this.f31433e.getString(C7996l.f29773dA) : null;
                constructITS.setMiddleTitle(C7996l.f29730cA);
                constructITS.setMiddleSummary(string);
                constructITS.setMiddleNote(string2);
                TabFragment tabFragment2 = this.f31433e;
                StartImage.a.m37260a(constructITS, tabFragment2.m27887X0(tabFragment2.m27882S0(this.f31434i), false), false, 2, null);
                constructITS.m24350w(this.f31433e.m27882S0(this.f31434i), new C11565a(zM27883T0, constructITS, this.f31433e, this.f31436k, this.f31437l));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ConstructITS constructITS) {
                m27932a(constructITS);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: f2.L$r$b */
        /* JADX INFO: compiled from: TabFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "Le7/E;", "b", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<ConstructITI, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ PopupRecyclerPackager f31443e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ TabFragment f31444i;

            /* JADX INFO: renamed from: f2.L$r$b$a */
            /* JADX INFO: compiled from: TabFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ TabFragment f31445e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(TabFragment tabFragment) {
                    super(0);
                    this.f31445e = tabFragment;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    FragmentActivity activity = this.f31445e.getActivity();
                    if (activity == null) {
                        return;
                    }
                    Navigation2.m29032x(Navigation2.f32346a, activity, MainActivity.class, Bundle2.bundleOf(Tuples3.m27680a("navigate to private browser settings", Boolean.TRUE)), null, null, 268435456, 24, null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(PopupRecyclerPackager popupRecyclerPackager, TabFragment tabFragment) {
                super(1);
                this.f31443e = popupRecyclerPackager;
                this.f31444i = tabFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m27935c(PopupRecyclerPackager this_popupRecycler, TabFragment this$0, View view) {
                Intrinsics3.m34267g(this_popupRecycler, "$this_popupRecycler");
                Intrinsics3.m34267g(this$0, "this$0");
                this_popupRecycler.m7871f(new a(this$0));
            }

            /* JADX INFO: renamed from: b */
            public final void m27936b(ConstructITI constructITI) {
                Intrinsics3.m34267g(constructITI, "$this$constructITI");
                constructITI.setMiddleTitle(C7996l.f29423Uz);
                constructITI.setMiddleSummary(C7996l.f29465Vz);
                StartImage.a.m37260a(constructITI, C7989e.f27330D2, false, 2, null);
                final PopupRecyclerPackager popupRecyclerPackager = this.f31443e;
                final TabFragment tabFragment = this.f31444i;
                constructITI.setOnClickListener(new View.OnClickListener() { // from class: f2.Q
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        TabFragment.r.b.m27935c(popupRecyclerPackager, tabFragment, view);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ConstructITI constructITI) {
                m27936b(constructITI);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(FilteringState2 filteringState2, Integer num, String str) {
            super(1);
            this.f31430i = filteringState2;
            this.f31431j = num;
            this.f31432k = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m27931a(PopupRecyclerPackager popupRecycler) {
            Intrinsics3.m34267g(popupRecycler, "$this$popupRecycler");
            popupRecycler.m7869d(new a(TabFragment.this, this.f31430i, this.f31431j, popupRecycler, this.f31432k));
            popupRecycler.m7868c(new b(popupRecycler, TabFragment.this));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PopupRecyclerPackager popupRecyclerPackager) {
            m27931a(popupRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: f2.L$s */
    /* JADX INFO: compiled from: TabFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LM4/e;", "Le7/E;", "a", "(LM4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class s extends Lambda implements Function1<PopupRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<OtherBrowsers> f31446e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f31447i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ TabFragment f31448j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ FragmentActivity f31449k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Tab f31450l;

        /* JADX INFO: renamed from: f2.L$s$a */
        /* JADX INFO: compiled from: TabFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "Le7/E;", "b", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ConstructITI, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ View f31451e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ PopupRecyclerPackager f31452i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ TabFragment f31453j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ List<OtherBrowsers> f31454k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(View view, PopupRecyclerPackager popupRecyclerPackager, TabFragment tabFragment, List<? extends OtherBrowsers> list) {
                super(1);
                this.f31451e = view;
                this.f31452i = popupRecyclerPackager;
                this.f31453j = tabFragment;
                this.f31454k = list;
            }

            /* JADX INFO: renamed from: c */
            public static final void m27939c(PopupRecyclerPackager this_popupRecycler, TabFragment this$0, List currentBrowserList, View view) {
                Intrinsics3.m34267g(this_popupRecycler, "$this_popupRecycler");
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(currentBrowserList, "$currentBrowserList");
                this_popupRecycler.m7870e();
                BrowserWebView browserWebView = this$0.browser;
                String url = browserWebView != null ? browserWebView.getUrl() : null;
                Intrinsics3.m34264d(view);
                this$0.m27877P1(url, currentBrowserList, view);
            }

            /* JADX INFO: renamed from: b */
            public final void m27940b(ConstructITI constructITI) {
                Intrinsics3.m34267g(constructITI, "$this$constructITI");
                constructITI.setMiddleTitle(C7996l.f29591Yz);
                StartImage.a.m37261b(constructITI, ContextCompat.getDrawable(this.f31451e.getContext(), C7989e.f27506p0), false, 2, null);
                final PopupRecyclerPackager popupRecyclerPackager = this.f31452i;
                final TabFragment tabFragment = this.f31453j;
                final List<OtherBrowsers> list = this.f31454k;
                constructITI.setOnClickListener(new View.OnClickListener() { // from class: f2.S
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        TabFragment.s.a.m27939c(popupRecyclerPackager, tabFragment, list, view);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ConstructITI constructITI) {
                m27940b(constructITI);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: f2.L$s$b */
        /* JADX INFO: compiled from: TabFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "Le7/E;", "b", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<ConstructITI, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ View f31455e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ PopupRecyclerPackager f31456i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ TabFragment f31457j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ FragmentActivity f31458k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(View view, PopupRecyclerPackager popupRecyclerPackager, TabFragment tabFragment, FragmentActivity fragmentActivity) {
                super(1);
                this.f31455e = view;
                this.f31456i = popupRecyclerPackager;
                this.f31457j = tabFragment;
                this.f31458k = fragmentActivity;
            }

            /* JADX INFO: renamed from: c */
            public static final void m27942c(PopupRecyclerPackager this_popupRecycler, TabFragment this$0, FragmentActivity activity, View view) {
                Intrinsics3.m34267g(this_popupRecycler, "$this_popupRecycler");
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(activity, "$activity");
                this_popupRecycler.m7870e();
                BrowserWebView browserWebView = this$0.browser;
                RelatedToPrivateBrowserDialogsExtensions.m28828k(this$0, activity, browserWebView != null ? browserWebView.getUrl() : null);
            }

            /* JADX INFO: renamed from: b */
            public final void m27943b(ConstructITI constructITI) {
                Intrinsics3.m34267g(constructITI, "$this$constructITI");
                constructITI.setMiddleTitle(C7996l.f29645aA);
                StartImage.a.m37261b(constructITI, ContextCompat.getDrawable(this.f31455e.getContext(), C7989e.f27360J2), false, 2, null);
                final PopupRecyclerPackager popupRecyclerPackager = this.f31456i;
                final TabFragment tabFragment = this.f31457j;
                final FragmentActivity fragmentActivity = this.f31458k;
                constructITI.setOnClickListener(new View.OnClickListener() { // from class: f2.T
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        TabFragment.s.b.m27942c(popupRecyclerPackager, tabFragment, fragmentActivity, view);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ConstructITI constructITI) {
                m27943b(constructITI);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: f2.L$s$c */
        /* JADX INFO: compiled from: TabFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "Le7/E;", "b", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<ConstructITI, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ View f31459e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ PopupRecyclerPackager f31460i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ TabFragment f31461j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Tab f31462k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(View view, PopupRecyclerPackager popupRecyclerPackager, TabFragment tabFragment, Tab tab) {
                super(1);
                this.f31459e = view;
                this.f31460i = popupRecyclerPackager;
                this.f31461j = tabFragment;
                this.f31462k = tab;
            }

            /* JADX INFO: renamed from: c */
            public static final void m27945c(PopupRecyclerPackager this_popupRecycler, TabFragment this$0, Tab tab, View view) {
                Intrinsics3.m34267g(this_popupRecycler, "$this_popupRecycler");
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(tab, "$tab");
                this_popupRecycler.m7870e();
                Intrinsics3.m34264d(view);
                this$0.m27875O1(tab, view);
            }

            /* JADX INFO: renamed from: b */
            public final void m27946b(ConstructITI constructITI) {
                Intrinsics3.m34267g(constructITI, "$this$constructITI");
                constructITI.setMiddleTitle(C7996l.f29381Tz);
                StartImage.a.m37261b(constructITI, ContextCompat.getDrawable(this.f31459e.getContext(), C7989e.f27365K2), false, 2, null);
                final PopupRecyclerPackager popupRecyclerPackager = this.f31460i;
                final TabFragment tabFragment = this.f31461j;
                final Tab tab = this.f31462k;
                constructITI.setOnClickListener(new View.OnClickListener() { // from class: f2.U
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        TabFragment.s.c.m27945c(popupRecyclerPackager, tabFragment, tab, view);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ConstructITI constructITI) {
                m27946b(constructITI);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: f2.L$s$d */
        /* JADX INFO: compiled from: TabFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "Le7/E;", "b", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<ConstructITI, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ View f31463e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ PopupRecyclerPackager f31464i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ TabFragment f31465j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(View view, PopupRecyclerPackager popupRecyclerPackager, TabFragment tabFragment) {
                super(1);
                this.f31463e = view;
                this.f31464i = popupRecyclerPackager;
                this.f31465j = tabFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m27948c(PopupRecyclerPackager this_popupRecycler, TabFragment this$0, View view) {
                Intrinsics3.m34267g(this_popupRecycler, "$this_popupRecycler");
                Intrinsics3.m34267g(this$0, "this$0");
                this_popupRecycler.m7870e();
                this$0.m28075I().m23566b0(this$0.getSessionId(), this$0.m27900m1());
            }

            /* JADX INFO: renamed from: b */
            public final void m27949b(ConstructITI constructITI) {
                Intrinsics3.m34267g(constructITI, "$this$constructITI");
                constructITI.setMiddleTitle(C7996l.f29507Wz);
                StartImage.a.m37261b(constructITI, ContextCompat.getDrawable(this.f31463e.getContext(), C7989e.f27415W0), false, 2, null);
                final PopupRecyclerPackager popupRecyclerPackager = this.f31464i;
                final TabFragment tabFragment = this.f31465j;
                constructITI.setOnClickListener(new View.OnClickListener() { // from class: f2.V
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        TabFragment.s.d.m27948c(popupRecyclerPackager, tabFragment, view);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ConstructITI constructITI) {
                m27949b(constructITI);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public s(List<? extends OtherBrowsers> list, View view, TabFragment tabFragment, FragmentActivity fragmentActivity, Tab tab) {
            super(1);
            this.f31446e = list;
            this.f31447i = view;
            this.f31448j = tabFragment;
            this.f31449k = fragmentActivity;
            this.f31450l = tab;
        }

        /* JADX INFO: renamed from: a */
        public final void m27937a(PopupRecyclerPackager popupRecycler) {
            Intrinsics3.m34267g(popupRecycler, "$this$popupRecycler");
            if (!this.f31446e.isEmpty()) {
                popupRecycler.m7868c(new a(this.f31447i, popupRecycler, this.f31448j, this.f31446e));
            }
            popupRecycler.m7868c(new b(this.f31447i, popupRecycler, this.f31448j, this.f31449k));
            popupRecycler.m7868c(new c(this.f31447i, popupRecycler, this.f31448j, this.f31450l));
            popupRecycler.m7868c(new d(this.f31447i, popupRecycler, this.f31448j));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PopupRecyclerPackager popupRecyclerPackager) {
            m27937a(popupRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: f2.L$t */
    /* JADX INFO: compiled from: TabFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/view/ConstructIEII;", "it", "Le7/E;", "b", "(Lcom/adguard/android/ui/view/ConstructIEII;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class t extends Lambda implements Function1<ConstructIEII, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConstructIEII f31467i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ LinearProgressIndicator f31468j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ RecyclerView f31469k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ ViewGroup f31470l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ ViewGroup f31471m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ ImageView f31472n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ ImageView f31473o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ ImageView f31474p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ ImageView f31475q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(ConstructIEII constructIEII, LinearProgressIndicator linearProgressIndicator, RecyclerView recyclerView, ViewGroup viewGroup, ViewGroup viewGroup2, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4) {
            super(1);
            this.f31467i = constructIEII;
            this.f31468j = linearProgressIndicator;
            this.f31469k = recyclerView;
            this.f31470l = viewGroup;
            this.f31471m = viewGroup2;
            this.f31472n = imageView;
            this.f31473o = imageView2;
            this.f31474p = imageView3;
            this.f31475q = imageView4;
        }

        /* JADX INFO: renamed from: c */
        public static final void m27951c(TabFragment this$0, View view) {
            Intrinsics3.m34267g(this$0, "this$0");
            this$0.m28075I().m23561Y0(this$0.getSessionId());
        }

        /* JADX INFO: renamed from: b */
        public final void m27952b(ConstructIEII it) {
            ConstructEditText editTextView;
            Intrinsics3.m34267g(it, "it");
            Tab tabM23590n0 = TabFragment.this.m28075I().m23590n0(TabFragment.this.getSessionId());
            if (tabM23590n0 == null) {
                return;
            }
            ConstructEditText editTextView2 = this.f31467i.getEditTextView();
            if (editTextView2 != null && editTextView2.hasFocus() && (editTextView = this.f31467i.getEditTextView()) != null) {
                editTextView.clearFocus();
            }
            TabFragment.this.m27873N0(this.f31467i, tabM23590n0);
            TabFragment.this.m27865I1(this.f31467i, tabM23590n0);
            TextView textView = TabFragment.this.collapsedSearch;
            if (textView != null) {
                TabFragment.this.m27872M0(textView, tabM23590n0);
            }
            BrowserWebView browserWebView = TabFragment.this.browser;
            if (browserWebView != null) {
                VisibilityExtensions.m13036c(browserWebView);
            }
            this.f31468j.hide();
            VisibilityExtensions.m13035b(this.f31469k, false, 1, null);
            View viewM28073G = TabFragment.this.getSuggestionPermissionRequestView();
            if (viewM28073G != null) {
                VisibilityExtensions.m13035b(viewM28073G, false, 1, null);
            }
            VisibilityExtensions.m13035b(this.f31470l, false, 1, null);
            VisibilityExtensions.m13036c(this.f31471m);
            ImageView imageView = this.f31472n;
            final TabFragment tabFragment = TabFragment.this;
            imageView.setOnClickListener(new View.OnClickListener() { // from class: f2.W
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TabFragment.t.m27951c(tabFragment, view);
                }
            });
            this.f31472n.setImageResource(C7989e.f27523s2);
            this.f31473o.setEnabled(true);
            ImageView imageView2 = this.f31472n;
            BrowserWebView browserWebView2 = TabFragment.this.browser;
            imageView2.setEnabled((browserWebView2 != null ? browserWebView2.getUrl() : null) != null);
            ImageView imageView3 = this.f31474p;
            BrowserWebView browserWebView3 = TabFragment.this.browser;
            imageView3.setEnabled(browserWebView3 != null && browserWebView3.canGoBack());
            ImageView imageView4 = this.f31475q;
            BrowserWebView browserWebView4 = TabFragment.this.browser;
            imageView4.setEnabled(browserWebView4 != null && browserWebView4.canGoForward());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructIEII constructIEII) {
            m27952b(constructIEII);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: f2.L$u */
    /* JADX INFO: compiled from: TabFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/view/ConstructIEII;", "it", "Le7/E;", "b", "(Lcom/adguard/android/ui/view/ConstructIEII;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class u extends Lambda implements Function1<ConstructIEII, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConstructIEII f31477i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ LinearProgressIndicator f31478j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ RecyclerView f31479k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ ViewGroup f31480l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ ViewGroup f31481m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ ImageView f31482n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ ImageView f31483o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ ImageView f31484p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ ImageView f31485q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(ConstructIEII constructIEII, LinearProgressIndicator linearProgressIndicator, RecyclerView recyclerView, ViewGroup viewGroup, ViewGroup viewGroup2, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4) {
            super(1);
            this.f31477i = constructIEII;
            this.f31478j = linearProgressIndicator;
            this.f31479k = recyclerView;
            this.f31480l = viewGroup;
            this.f31481m = viewGroup2;
            this.f31482n = imageView;
            this.f31483o = imageView2;
            this.f31484p = imageView3;
            this.f31485q = imageView4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m27954c(TabFragment this$0, View view) {
            Intrinsics3.m34267g(this$0, "this$0");
            this$0.m28075I().m23561Y0(this$0.getSessionId());
        }

        /* JADX INFO: renamed from: b */
        public final void m27955b(ConstructIEII it) {
            Intrinsics3.m34267g(it, "it");
            TabFragment.this.m28069B(this.f31477i);
            BrowserWebView browserWebView = TabFragment.this.browser;
            if (browserWebView != null) {
                VisibilityExtensions.m13035b(browserWebView, false, 1, null);
            }
            this.f31478j.hide();
            VisibilityExtensions.m13036c(this.f31479k);
            VisibilityExtensions.m13035b(this.f31480l, false, 1, null);
            VisibilityExtensions.m13036c(this.f31481m);
            ImageView imageView = this.f31482n;
            final TabFragment tabFragment = TabFragment.this;
            imageView.setOnClickListener(new View.OnClickListener() { // from class: f2.X
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TabFragment.u.m27954c(tabFragment, view);
                }
            });
            this.f31482n.setImageResource(C7989e.f27523s2);
            this.f31483o.setEnabled(true);
            this.f31482n.setEnabled(false);
            this.f31484p.setEnabled(false);
            this.f31485q.setEnabled(false);
            CollapsingView collapsingView = TabFragment.this.collapsingView;
            if (collapsingView != null) {
                collapsingView.setExpanded(true);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructIEII constructIEII) {
            m27955b(constructIEII);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: f2.L$v */
    /* JADX INFO: compiled from: TabFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/view/ConstructIEII;", "it", "Le7/E;", "b", "(Lcom/adguard/android/ui/view/ConstructIEII;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class v extends Lambda implements Function1<ConstructIEII, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConstructIEII f31487i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ LinearProgressIndicator f31488j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ RecyclerView f31489k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ ViewGroup f31490l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ ViewGroup f31491m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ ImageView f31492n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ ImageView f31493o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ ImageView f31494p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ ImageView f31495q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(ConstructIEII constructIEII, LinearProgressIndicator linearProgressIndicator, RecyclerView recyclerView, ViewGroup viewGroup, ViewGroup viewGroup2, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4) {
            super(1);
            this.f31487i = constructIEII;
            this.f31488j = linearProgressIndicator;
            this.f31489k = recyclerView;
            this.f31490l = viewGroup;
            this.f31491m = viewGroup2;
            this.f31492n = imageView;
            this.f31493o = imageView2;
            this.f31494p = imageView3;
            this.f31495q = imageView4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m27957c(TabFragment this$0, View view) {
            Intrinsics3.m34267g(this$0, "this$0");
            this$0.m28075I().m23561Y0(this$0.getSessionId());
        }

        /* JADX INFO: renamed from: b */
        public final void m27958b(ConstructIEII it) {
            Intrinsics3.m34267g(it, "it");
            TabFragment.this.m28069B(this.f31487i);
            BrowserWebView browserWebView = TabFragment.this.browser;
            if (browserWebView != null) {
                VisibilityExtensions.m13035b(browserWebView, false, 1, null);
            }
            this.f31488j.hide();
            VisibilityExtensions.m13036c(this.f31489k);
            VisibilityExtensions.m13035b(this.f31490l, false, 1, null);
            VisibilityExtensions.m13036c(this.f31491m);
            ImageView imageView = this.f31492n;
            final TabFragment tabFragment = TabFragment.this;
            imageView.setOnClickListener(new View.OnClickListener() { // from class: f2.Y
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TabFragment.v.m27957c(tabFragment, view);
                }
            });
            this.f31492n.setImageResource(C7989e.f27523s2);
            this.f31493o.setEnabled(true);
            this.f31492n.setEnabled(false);
            this.f31494p.setEnabled(false);
            this.f31495q.setEnabled(false);
            CollapsingView collapsingView = TabFragment.this.collapsingView;
            if (collapsingView != null) {
                collapsingView.setExpanded(true);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructIEII constructIEII) {
            m27958b(constructIEII);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: f2.L$w */
    /* JADX INFO: compiled from: TabFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/view/ConstructIEII;", "it", "Le7/E;", "b", "(Lcom/adguard/android/ui/view/ConstructIEII;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class w extends Lambda implements Function1<ConstructIEII, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConstructIEII f31497i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ LinearProgressIndicator f31498j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ RecyclerView f31499k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ ViewGroup f31500l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ ViewGroup f31501m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ ImageView f31502n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ ImageView f31503o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ ImageView f31504p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ ImageView f31505q;

        /* JADX INFO: renamed from: f2.L$w$a */
        /* JADX INFO: compiled from: TabFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f31506e = new a();

            public a() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }
        }

        /* JADX INFO: renamed from: f2.L$w$b */
        /* JADX INFO: compiled from: TabFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f31507e = new b();

            public b() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(ConstructIEII constructIEII, LinearProgressIndicator linearProgressIndicator, RecyclerView recyclerView, ViewGroup viewGroup, ViewGroup viewGroup2, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4) {
            super(1);
            this.f31497i = constructIEII;
            this.f31498j = linearProgressIndicator;
            this.f31499k = recyclerView;
            this.f31500l = viewGroup;
            this.f31501m = viewGroup2;
            this.f31502n = imageView;
            this.f31503o = imageView2;
            this.f31504p = imageView3;
            this.f31505q = imageView4;
        }

        /* JADX INFO: renamed from: c */
        public static final void m27960c(TabFragment this$0, ConstructIEII search, View view) {
            String url;
            BrowserWebView browserWebView;
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(search, "$search");
            BrowserWebView browserWebView2 = this$0.browser;
            if (browserWebView2 != null && Integer.valueOf(browserWebView2.getProgress()).intValue() > 10 && (browserWebView = this$0.browser) != null) {
                browserWebView.clearView();
            }
            BrowserWebView browserWebView3 = this$0.browser;
            if (browserWebView3 != null) {
                browserWebView3.stopLoading();
            }
            StateBox stateBox = this$0.stateBox;
            if (stateBox != null) {
                stateBox.m6853a(g.Normal);
            }
            BrowserWebView browserWebView4 = this$0.browser;
            if (browserWebView4 == null || (url = browserWebView4.getUrl()) == null) {
                return;
            }
            this$0.m27863F1(search, url);
            TextView textView = this$0.collapsedSearch;
            if (textView != null) {
                this$0.m27862E1(textView, url);
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m27961b(ConstructIEII it) {
            Intrinsics3.m34267g(it, "it");
            Tab tabM23590n0 = TabFragment.this.m28075I().m23590n0(TabFragment.this.getSessionId());
            if (tabM23590n0 == null) {
                return;
            }
            this.f31497i.mo23412b(C7989e.f27554y3, true);
            this.f31497i.setStartIconClickListener(a.f31506e);
            this.f31497i.setMiddleIconVisibility(8);
            this.f31497i.setMiddleIconClickListener(b.f31507e);
            TabFragment.this.m27865I1(this.f31497i, tabM23590n0);
            View viewM28073G = TabFragment.this.getSuggestionPermissionRequestView();
            if (viewM28073G != null) {
                VisibilityExtensions.m13035b(viewM28073G, false, 1, null);
            }
            TextView textView = TabFragment.this.collapsedSearch;
            if (textView != null) {
                TabFragment.this.m27870L0(textView);
            }
            this.f31498j.show();
            VisibilityExtensions.m13035b(this.f31499k, false, 1, null);
            VisibilityExtensions.m13035b(this.f31500l, false, 1, null);
            VisibilityExtensions.m13036c(this.f31501m);
            this.f31502n.setImageResource(C7989e.f27415W0);
            ImageView imageView = this.f31502n;
            final TabFragment tabFragment = TabFragment.this;
            final ConstructIEII constructIEII = this.f31497i;
            imageView.setOnClickListener(new View.OnClickListener() { // from class: f2.Z
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TabFragment.w.m27960c(tabFragment, constructIEII, view);
                }
            });
            this.f31503o.setEnabled(true);
            this.f31502n.setEnabled(true);
            ImageView imageView2 = this.f31504p;
            BrowserWebView browserWebView = TabFragment.this.browser;
            imageView2.setEnabled(browserWebView != null && browserWebView.canGoBack());
            ImageView imageView3 = this.f31505q;
            BrowserWebView browserWebView2 = TabFragment.this.browser;
            imageView3.setEnabled(browserWebView2 != null && browserWebView2.canGoForward());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructIEII constructIEII) {
            m27961b(constructIEII);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: f2.L$x */
    /* JADX INFO: compiled from: TabFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/h;", "Le7/E;", "b", "(LC4/h;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class x extends Lambda implements Function1<SceneDialogPackager2, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FragmentActivity f31508e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TabFragment f31509i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Drawable f31510j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f31511k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Ref4<View> f31512l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ Tab f31513m;

        /* JADX INFO: renamed from: f2.L$x$a */
        /* JADX INFO: compiled from: TabFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/d;", "Le7/E;", "a", "(LF4/d;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SceneStartPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TabFragment f31514e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f31515i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ int f31516j;

            /* JADX INFO: renamed from: f2.L$x$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TabFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "", "a", "(Landroid/view/View;)Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11566a extends Lambda implements Function1<View, Integer> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ TabFragment f31517e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ int f31518i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ int f31519j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11566a(TabFragment tabFragment, int i10, int i11) {
                    super(1);
                    this.f31517e = tabFragment;
                    this.f31518i = i10;
                    this.f31519j = i11;
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Integer invoke(View it) {
                    Intrinsics3.m34267g(it, "it");
                    return Integer.valueOf(this.f31517e.m28075I().m23544Q() ? this.f31518i : this.f31519j);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TabFragment tabFragment, int i10, int i11) {
                super(1);
                this.f31514e = tabFragment;
                this.f31515i = i10;
                this.f31516j = i11;
            }

            /* JADX INFO: renamed from: a */
            public final void m27965a(SceneStartPackager onStart) {
                Intrinsics3.m34267g(onStart, "$this$onStart");
                onStart.m3176c(true);
                onStart.m3175b(new C11566a(this.f31514e, this.f31515i, this.f31516j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SceneStartPackager sceneStartPackager) {
                m27965a(sceneStartPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: f2.L$x$b */
        /* JADX INFO: compiled from: TabFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TabFragment f31520e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(TabFragment tabFragment) {
                super(0);
                this.f31520e = tabFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f31520e.m28075I().m23575f1();
            }
        }

        /* JADX INFO: renamed from: f2.L$x$c */
        /* JADX INFO: compiled from: TabFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Drawable f31521e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f31522i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref4<View> f31523j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ FragmentActivity f31524k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ TabFragment f31525l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Tab f31526m;

            /* JADX INFO: renamed from: f2.L$x$c$a */
            /* JADX INFO: compiled from: TabFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/e;", "Le7/E;", "b", "(LE4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActViewConfiguration2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<ImageView> f31527e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Drawable f31528i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(Ref4<ImageView> ref4, Drawable drawable) {
                    super(1);
                    this.f31527e = ref4;
                    this.f31528i = drawable;
                }

                /* JADX WARN: Type inference failed for: r3v1, types: [T, android.view.View] */
                /* JADX INFO: renamed from: c */
                public static final void m27969c(Ref4 iconView, Drawable drawable, View view, SceneDialog sceneDialog) {
                    Intrinsics3.m34267g(iconView, "$iconView");
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 1>");
                    ?? FindViewById = view.findViewById(C7990f.f27797V5);
                    iconView.f36707e = FindViewById;
                    ImageView imageView = (ImageView) FindViewById;
                    if (imageView != null) {
                        imageView.setImageDrawable(drawable);
                    }
                }

                /* JADX INFO: renamed from: b */
                public final void m27970b(ActViewConfiguration2 preview) {
                    Intrinsics3.m34267g(preview, "$this$preview");
                    final Ref4<ImageView> ref4 = this.f31527e;
                    final Drawable drawable = this.f31528i;
                    preview.m2894a(new ActViewConfiguration3() { // from class: f2.b0
                        @Override // p045E4.ActViewConfiguration3
                        /* JADX INFO: renamed from: a */
                        public final void mo2897a(View view, SceneDialog sceneDialog) {
                            TabFragment.x.c.a.m27969c(ref4, drawable, view, sceneDialog);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActViewConfiguration2 actViewConfiguration2) {
                    m27970b(actViewConfiguration2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: f2.L$x$c$b */
            /* JADX INFO: compiled from: TabFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<Context, CharSequence> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ String f31529e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(String str) {
                    super(1);
                    this.f31529e = str;
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final CharSequence invoke(Context context) {
                    Intrinsics3.m34267g(context, "$this$null");
                    return this.f31529e;
                }
            }

            /* JADX INFO: renamed from: f2.L$x$c$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TabFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/e;", "Le7/E;", "b", "(LE4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11567c extends Lambda implements Function1<ActViewConfiguration2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<ConstructLEIT> f31530e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ String f31531i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Ref4<View> f31532j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Ref4<ImageView> f31533k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ Drawable f31534l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ FragmentActivity f31535m;

                /* JADX INFO: renamed from: f2.L$x$c$c$a */
                /* JADX INFO: compiled from: TabFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class a extends Lambda implements Function1<Boolean, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Ref4<ImageView> f31536e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ Drawable f31537i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ FragmentActivity f31538j;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public a(Ref4<ImageView> ref4, Drawable drawable, FragmentActivity fragmentActivity) {
                        super(1);
                        this.f31536e = ref4;
                        this.f31537i = drawable;
                        this.f31538j = fragmentActivity;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m27975a(boolean z9) {
                        ImageView imageView = this.f31536e.f36707e;
                        if (imageView != null) {
                            imageView.setImageDrawable(z9 ? this.f31537i : ContextCompat.getDrawable(this.f31538j, C7989e.f27474i3));
                        }
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        m27975a(bool.booleanValue());
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11567c(Ref4<ConstructLEIT> ref4, String str, Ref4<View> ref5, Ref4<ImageView> ref6, Drawable drawable, FragmentActivity fragmentActivity) {
                    super(1);
                    this.f31530e = ref4;
                    this.f31531i = str;
                    this.f31532j = ref5;
                    this.f31533k = ref6;
                    this.f31534l = drawable;
                    this.f31535m = fragmentActivity;
                }

                /* JADX WARN: Code duplicated, block: B:13:0x0049  */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r2v10 */
                /* JADX WARN: Type inference failed for: r2v11 */
                /* JADX WARN: Type inference failed for: r2v7, types: [T, android.view.View] */
                /* JADX WARN: Type inference failed for: r8v2, types: [T, android.view.View] */
                /* JADX INFO: renamed from: c */
                public static final void m27973c(Ref4 input, String domain, Ref4 shortcutNameInput, Ref4 iconView, Drawable drawable, FragmentActivity activity, View view, SceneDialog sceneDialog) {
                    ?? r10;
                    Intrinsics3.m34267g(input, "$input");
                    Intrinsics3.m34267g(domain, "$domain");
                    Intrinsics3.m34267g(shortcutNameInput, "$shortcutNameInput");
                    Intrinsics3.m34267g(iconView, "$iconView");
                    Intrinsics3.m34267g(activity, "$activity");
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 1>");
                    ?? FindViewById = view.findViewById(C7990f.f27888d6);
                    input.f36707e = FindViewById;
                    ConstructLEIT constructLEIT = (ConstructLEIT) FindViewById;
                    if (constructLEIT != null) {
                        constructLEIT.setText(domain);
                    }
                    ConstructLEIT constructLEIT2 = (ConstructLEIT) input.f36707e;
                    if (constructLEIT2 != null) {
                        constructLEIT2.setImportantForAccessibility(1);
                    }
                    ConstructLEIT constructLEIT3 = (ConstructLEIT) input.f36707e;
                    if (constructLEIT3 != null) {
                        ConstructEditText editTextView = constructLEIT3.getEditTextView();
                        r10 = editTextView;
                        if (editTextView == null) {
                            r10 = (View) input.f36707e;
                        }
                    } else {
                        r10 = (View) input.f36707e;
                    }
                    shortcutNameInput.f36707e = r10;
                    if (r10 != 0) {
                        r10.setImportantForAccessibility(1);
                    }
                    View view2 = (View) shortcutNameInput.f36707e;
                    if (view2 != null) {
                        view2.setFocusable(true);
                    }
                    ((ConstructCTI) view.findViewById(C7990f.f27757R9)).m24260t(true, new a(iconView, drawable, activity));
                }

                /* JADX INFO: renamed from: b */
                public final void m27974b(ActViewConfiguration2 customView) {
                    Intrinsics3.m34267g(customView, "$this$customView");
                    final Ref4<ConstructLEIT> ref4 = this.f31530e;
                    final String str = this.f31531i;
                    final Ref4<View> ref5 = this.f31532j;
                    final Ref4<ImageView> ref6 = this.f31533k;
                    final Drawable drawable = this.f31534l;
                    final FragmentActivity fragmentActivity = this.f31535m;
                    customView.m2894a(new ActViewConfiguration3() { // from class: f2.c0
                        @Override // p045E4.ActViewConfiguration3
                        /* JADX INFO: renamed from: a */
                        public final void mo2897a(View view, SceneDialog sceneDialog) {
                            TabFragment.x.c.C11567c.m27973c(ref4, str, ref5, ref6, drawable, fragmentActivity, view, sceneDialog);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActViewConfiguration2 actViewConfiguration2) {
                    m27974b(actViewConfiguration2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: f2.L$x$c$d */
            /* JADX INFO: compiled from: TabFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class d extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ TabFragment f31539e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Ref4<ConstructLEIT> f31540i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ String f31541j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Ref4<ImageView> f31542k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ Drawable f31543l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ Tab f31544m;

                /* JADX INFO: renamed from: f2.L$x$c$d$a */
                /* JADX INFO: compiled from: TabFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ TabFragment f31545e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ Ref4<ConstructLEIT> f31546i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ String f31547j;

                    /* JADX INFO: renamed from: k */
                    public final /* synthetic */ Ref4<ImageView> f31548k;

                    /* JADX INFO: renamed from: l */
                    public final /* synthetic */ Drawable f31549l;

                    /* JADX INFO: renamed from: m */
                    public final /* synthetic */ Tab f31550m;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public a(TabFragment tabFragment, Ref4<ConstructLEIT> ref4, String str, Ref4<ImageView> ref5, Drawable drawable, Tab tab) {
                        super(1);
                        this.f31545e = tabFragment;
                        this.f31546i = ref4;
                        this.f31547j = str;
                        this.f31548k = ref5;
                        this.f31549l = drawable;
                        this.f31550m = tab;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: c */
                    public static final void m27978c(TabFragment this$0, Ref4 input, String domain, Ref4 iconView, Drawable drawable, Tab tab, SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Drawable drawable2;
                        Editable text;
                        String string;
                        Intrinsics3.m34267g(this$0, "this$0");
                        Intrinsics3.m34267g(input, "$input");
                        Intrinsics3.m34267g(domain, "$domain");
                        Intrinsics3.m34267g(iconView, "$iconView");
                        Intrinsics3.m34267g(tab, "$tab");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        ConstructLEIT constructLEIT = (ConstructLEIT) input.f36707e;
                        if (constructLEIT != null && (text = constructLEIT.getText()) != null && (string = text.toString()) != null) {
                            domain = string;
                        }
                        ImageView imageView = (ImageView) iconView.f36707e;
                        if (imageView != null && (drawable2 = imageView.getDrawable()) != null) {
                            drawable = drawable2;
                        }
                        this$0.m27869K0(domain, drawable, tab);
                        dialog.dismiss();
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m27979b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f28835Gz);
                        final TabFragment tabFragment = this.f31545e;
                        final Ref4<ConstructLEIT> ref4 = this.f31546i;
                        final String str = this.f31547j;
                        final Ref4<ImageView> ref5 = this.f31548k;
                        final Drawable drawable = this.f31549l;
                        final Tab tab = this.f31550m;
                        positive.m2910d(new DialogInterface.b() { // from class: f2.d0
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                TabFragment.x.c.d.a.m27978c(tabFragment, ref4, str, ref5, drawable, tab, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m27979b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public d(TabFragment tabFragment, Ref4<ConstructLEIT> ref4, String str, Ref4<ImageView> ref5, Drawable drawable, Tab tab) {
                    super(1);
                    this.f31539e = tabFragment;
                    this.f31540i = ref4;
                    this.f31541j = str;
                    this.f31542k = ref5;
                    this.f31543l = drawable;
                    this.f31544m = tab;
                }

                /* JADX INFO: renamed from: a */
                public final void m27976a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(new a(this.f31539e, this.f31540i, this.f31541j, this.f31542k, this.f31543l, this.f31544m));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m27976a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Drawable drawable, String str, Ref4<View> ref4, FragmentActivity fragmentActivity, TabFragment tabFragment, Tab tab) {
                super(1);
                this.f31521e = drawable;
                this.f31522i = str;
                this.f31523j = ref4;
                this.f31524k = fragmentActivity;
                this.f31525l = tabFragment;
                this.f31526m = tab;
            }

            /* JADX INFO: renamed from: a */
            public final void m27967a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                Ref4 ref4 = new Ref4();
                Ref4 ref5 = new Ref4();
                defaultAct.m3173l(C7991g.f28437u2, new a(ref4, this.f31521e));
                defaultAct.getTitle().m29804h(C7996l.f28877Hz);
                defaultAct.m3169h().m1317i(new b(this.f31522i));
                defaultAct.m3166e(C7991g.f28357j, new C11567c(ref5, this.f31522i, this.f31523j, ref4, this.f31521e, this.f31524k));
                defaultAct.m3165d(new d(this.f31525l, ref5, this.f31522i, ref4, this.f31521e, this.f31526m));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m27967a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(FragmentActivity fragmentActivity, TabFragment tabFragment, Drawable drawable, String str, Ref4<View> ref4, Tab tab) {
            super(1);
            this.f31508e = fragmentActivity;
            this.f31509i = tabFragment;
            this.f31510j = drawable;
            this.f31511k = str;
            this.f31512l = ref4;
            this.f31513m = tab;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: c */
        public static final void m27963c(TabFragment this$0, Ref4 shortcutNameInput, SceneDialog it) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(shortcutNameInput, "$shortcutNameInput");
            Intrinsics3.m34267g(it, "it");
            this$0.m27857A1((View) shortcutNameInput.f36707e);
        }

        /* JADX INFO: renamed from: b */
        public final void m27964b(SceneDialogPackager2 sceneDialog) {
            Intrinsics3.m34267g(sceneDialog, "$this$sceneDialog");
            int iM1333e = sceneDialog.m1333e();
            int iM1333e2 = sceneDialog.m1333e();
            if (DeviceName.INSTANCE.m33757c()) {
                sceneDialog.m1338j(new a(this.f31509i, iM1333e, iM1333e2));
                sceneDialog.m1329a(iM1333e, "Xiaomi", RelatedToCreateShorcutXiaomiExtensions.m39246b(this.f31508e, iM1333e2, new b(this.f31509i)));
            }
            sceneDialog.m1329a(iM1333e2, "Xiaomi", new c(this.f31510j, this.f31511k, this.f31512l, this.f31508e, this.f31509i, this.f31513m));
            final TabFragment tabFragment = this.f31509i;
            final Ref4<View> ref4 = this.f31512l;
            sceneDialog.m1337i(new DialogInterface.f() { // from class: f2.a0
                @Override // p539y4.DialogInterface.f
                /* JADX INFO: renamed from: a */
                public final void mo700a(DialogInterface dialogInterface) {
                    TabFragment.x.m27963c(tabFragment, ref4, (SceneDialog) dialogInterface);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SceneDialogPackager2 sceneDialogPackager2) {
            m27964b(sceneDialogPackager2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: f2.L$y */
    /* JADX INFO: compiled from: TabFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class y extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<OtherBrowsers> f31551e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f31552i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ TabFragment f31553j;

        /* JADX INFO: renamed from: f2.L$y$a */
        /* JADX INFO: compiled from: TabFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "b", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<OtherBrowsers> f31554e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f31555i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ TabFragment f31556j;

            /* JADX INFO: renamed from: f2.L$y$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TabFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11568a extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ List<OtherBrowsers> f31557e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ String f31558i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ TabFragment f31559j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Dialog f31560k;

                /* JADX INFO: renamed from: f2.L$y$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: TabFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11569a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ List<OtherBrowsers> f31561e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ String f31562i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ TabFragment f31563j;

                    /* JADX INFO: renamed from: k */
                    public final /* synthetic */ Dialog f31564k;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C11569a(List<? extends OtherBrowsers> list, String str, TabFragment tabFragment, Dialog dialog) {
                        super(1);
                        this.f31561e = list;
                        this.f31562i = str;
                        this.f31563j = tabFragment;
                        this.f31564k = dialog;
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                        invoke2(list);
                        return Unit.f31232a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(List<AbstractC1350S<?>> entities) {
                        Intrinsics3.m34267g(entities, "$this$entities");
                        List<OtherBrowsers> list = this.f31561e;
                        String str = this.f31562i;
                        TabFragment tabFragment = this.f31563j;
                        Dialog dialog = this.f31564k;
                        ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
                        for (OtherBrowsers otherBrowsers : list) {
                            arrayList.add(new c(tabFragment, dialog, otherBrowsers.name(), otherBrowsers.getPackageName(), str));
                        }
                        entities.addAll(arrayList);
                    }
                }

                /* JADX INFO: renamed from: f2.L$y$a$a$b */
                /* JADX INFO: compiled from: TabFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final b f31565e = new b();

                    /* JADX INFO: renamed from: f2.L$y$a$a$b$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: TabFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LN4/S;", "", "it", "", "a", "(LN4/S;I)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11570a extends Lambda implements Function2<AbstractC1350S<?>, Integer, Boolean> {

                        /* JADX INFO: renamed from: e */
                        public static final C11570a f31566e = new C11570a();

                        public C11570a() {
                            super(2);
                        }

                        /* JADX INFO: renamed from: a */
                        public final Boolean m27986a(AbstractC1350S<?> hideIf, int i10) {
                            Intrinsics3.m34267g(hideIf, "$this$hideIf");
                            return Boolean.TRUE;
                        }

                        @Override // p568kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: invoke */
                        public /* bridge */ /* synthetic */ Boolean mo40893invoke(AbstractC1350S<?> abstractC1350S, Integer num) {
                            return m27986a(abstractC1350S, num.intValue());
                        }
                    }

                    public b() {
                        super(1);
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m27985a(DividerHandlers divider) {
                        Intrinsics3.m34267g(divider, "$this$divider");
                        divider.m8578e(C11570a.f31566e);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                        m27985a(dividerHandlers);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: f2.L$y$a$a$c */
                /* JADX INFO: compiled from: TabFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\t\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u000f"}, m34209d2 = {"f2/L$y$a$a$c", "LN4/v;", "", Action.NAME_ATTRIBUTE, "packageName", "url", "<init>", "(Lf2/L;Ly4/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "g", "Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "h", "j", "k", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
                public static final class c extends C1384v<c> {

                    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
                    public final String name;

                    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
                    public final String packageName;

                    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
                    public final String url;

                    /* JADX INFO: renamed from: f2.L$y$a$a$c$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: TabFragment.kt */
                    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11571a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ String f31570e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ TabFragment f31571i;

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ String f31572j;

                        /* JADX INFO: renamed from: k */
                        public final /* synthetic */ Dialog f31573k;

                        /* JADX INFO: renamed from: l */
                        public final /* synthetic */ String f31574l;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11571a(String str, TabFragment tabFragment, String str2, Dialog dialog, String str3) {
                            super(3);
                            this.f31570e = str;
                            this.f31571i = tabFragment;
                            this.f31572j = str2;
                            this.f31573k = dialog;
                            this.f31574l = str3;
                        }

                        /* JADX INFO: renamed from: c */
                        public static final void m27991c(Dialog dialog, TabFragment this$0, String url, String packageName, String appName, View view) {
                            Intrinsics3.m34267g(dialog, "$dialog");
                            Intrinsics3.m34267g(this$0, "this$0");
                            Intrinsics3.m34267g(url, "$url");
                            Intrinsics3.m34267g(packageName, "$packageName");
                            Intrinsics3.m34267g(appName, "$appName");
                            dialog.dismiss();
                            this$0.m27901n1(this$0.collapsingView, url, packageName, appName);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m27992b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                            String string;
                            Intrinsics3.m34267g(aVar, "$this$null");
                            Intrinsics3.m34267g(view, "view");
                            Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                            try {
                                PackageManager packageManager = view.getContext().getPackageManager();
                                if (packageManager == null || (string = packageManager.getApplicationLabel(packageManager.getApplicationInfo(this.f31572j, 128)).toString()) == null) {
                                    string = this.f31570e;
                                }
                            } catch (Throwable unused) {
                                string = this.f31570e;
                            }
                            final String str = string;
                            view.setMiddleTitle(str);
                            view.setMiddleTitleSingleLine(true);
                            Icon icon = (Icon) this.f31571i.m27819Y0().m39907i(this.f31572j);
                            StartImage.a.m37261b(view, icon != null ? icon.getDrawable() : null, false, 2, null);
                            final Dialog dialog = this.f31573k;
                            final TabFragment tabFragment = this.f31571i;
                            final String str2 = this.f31574l;
                            final String str3 = this.f31572j;
                            view.setOnClickListener(new View.OnClickListener() { // from class: f2.f0
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    TabFragment.y.a.C11568a.c.C11571a.m27991c(dialog, tabFragment, str2, str3, str, view2);
                                }
                            });
                        }

                        @Override // p488t7.InterfaceC10191o
                        public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                            m27992b(aVar, constructITI, bVar);
                            return Unit.f31232a;
                        }
                    }

                    /* JADX INFO: renamed from: f2.L$y$a$a$c$b */
                    /* JADX INFO: compiled from: TabFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\u000f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"f2/L$y$a$a$c", "it", "", "a", "(Lf2/L$y$a$a$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class b extends Lambda implements Function1<c, Boolean> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ String f31575e;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public b(String str) {
                            super(1);
                            this.f31575e = str;
                        }

                        @Override // p568kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(c it) {
                            Intrinsics3.m34267g(it, "it");
                            return Boolean.valueOf(Intrinsics3.m34262b(it.getName(), this.f31575e));
                        }
                    }

                    /* JADX INFO: renamed from: f2.L$y$a$a$c$c, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: TabFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\u000f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"f2/L$y$a$a$c", "it", "", "a", "(Lf2/L$y$a$a$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11572c extends Lambda implements Function1<c, Boolean> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ String f31576e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ String f31577i;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11572c(String str, String str2) {
                            super(1);
                            this.f31576e = str;
                            this.f31577i = str2;
                        }

                        @Override // p568kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(c it) {
                            Intrinsics3.m34267g(it, "it");
                            return Boolean.valueOf(Intrinsics3.m34262b(it.getPackageName(), this.f31576e) && Intrinsics3.m34262b(it.getUrl(), this.f31577i));
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public c(TabFragment this$0, Dialog dialog, String name, String packageName, String url) {
                        super(new C11571a(name, this$0, packageName, dialog, url), null, new b(name), new C11572c(packageName, url), false, 18, null);
                        Intrinsics3.m34267g(this$0, "this$0");
                        Intrinsics3.m34267g(dialog, "$dialog");
                        Intrinsics3.m34267g(name, "name");
                        Intrinsics3.m34267g(packageName, "packageName");
                        Intrinsics3.m34267g(url, "url");
                        this.name = name;
                        this.packageName = packageName;
                        this.url = url;
                    }

                    /* JADX INFO: renamed from: i, reason: from getter */
                    public final String getName() {
                        return this.name;
                    }

                    /* JADX INFO: renamed from: j, reason: from getter */
                    public final String getPackageName() {
                        return this.packageName;
                    }

                    /* JADX INFO: renamed from: k, reason: from getter */
                    public final String getUrl() {
                        return this.url;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C11568a(List<? extends OtherBrowsers> list, String str, TabFragment tabFragment, Dialog dialog) {
                    super(1);
                    this.f31557e = list;
                    this.f31558i = str;
                    this.f31559j = tabFragment;
                    this.f31560k = dialog;
                }

                /* JADX INFO: renamed from: a */
                public final void m27984a(LinearRecyclerPackager linearRecycler) {
                    Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
                    linearRecycler.m8719r(new C11569a(this.f31557e, this.f31558i, this.f31559j, this.f31560k));
                    linearRecycler.m8718q(b.f31565e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
                    m27984a(linearRecyclerPackager);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(List<? extends OtherBrowsers> list, String str, TabFragment tabFragment) {
                super(1);
                this.f31554e = list;
                this.f31555i = str;
                this.f31556j = tabFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m27982c(List otherBrowserList, String str, TabFragment this$0, View view, Dialog dialog) {
                Intrinsics3.m34267g(otherBrowserList, "$otherBrowserList");
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "dialog");
                RecyclerView recyclerView = view instanceof RecyclerView ? (RecyclerView) view : null;
                if (recyclerView == null) {
                    return;
                }
                LinearRecyclerPackager2.m8586d(recyclerView, null, new C11568a(otherBrowserList, str, this$0, dialog), 2, null);
            }

            /* JADX INFO: renamed from: b */
            public final void m27983b(ViewConfiguration3<Dialog> customView) {
                Intrinsics3.m34267g(customView, "$this$customView");
                customView.m1808c(true);
                final List<OtherBrowsers> list = this.f31554e;
                final String str = this.f31555i;
                final TabFragment tabFragment = this.f31556j;
                customView.m1806a(new ViewConfiguration() { // from class: f2.e0
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        TabFragment.y.a.m27982c(list, str, tabFragment, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m27983b(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: f2.L$y$b */
        /* JADX INFO: compiled from: TabFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f31578e = new b();

            /* JADX INFO: renamed from: f2.L$y$b$a */
            /* JADX INFO: compiled from: TabFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f31579e = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m27997c(Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m27998b(Buttons2 neutral) {
                    Intrinsics3.m34267g(neutral, "$this$neutral");
                    neutral.getText().m29804h(C7996l.f29255Qz);
                    neutral.m1757e(new DialogInterface.b() { // from class: f2.g0
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            TabFragment.y.b.a.m27997c((Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m27998b(buttons2);
                    return Unit.f31232a;
                }
            }

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m27995a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1770o(a.f31579e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m27995a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public y(List<? extends OtherBrowsers> list, String str, TabFragment tabFragment) {
            super(1);
            this.f31551e = list;
            this.f31552i = str;
            this.f31553j = tabFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m27980a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f29297Rz);
            defaultDialog.m1298C(C7991g.f28398o5, new a(this.f31551e, this.f31552i, this.f31553j));
            defaultDialog.m1296A(b.f31578e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m27980a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: f2.L$z */
    /* JADX INFO: compiled from: TabFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/h;", "Le7/E;", "b", "(LC4/h;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class z extends Lambda implements Function1<SceneDialogPackager2, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Tab f31581i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Ref4<View> f31582j;

        /* JADX INFO: renamed from: f2.L$z$a */
        /* JADX INFO: compiled from: TabFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TabFragment f31583e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Tab f31584i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref4<View> f31585j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ int f31586k;

            /* JADX INFO: renamed from: f2.L$z$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TabFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/e;", "Le7/E;", "b", "(LE4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11573a extends Lambda implements Function1<ActViewConfiguration2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ TabFragment f31587e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Tab f31588i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11573a(TabFragment tabFragment, Tab tab) {
                    super(1);
                    this.f31587e = tabFragment;
                    this.f31588i = tab;
                }

                /* JADX INFO: renamed from: c */
                public static final void m28004c(TabFragment this$0, Tab tab, View view, SceneDialog sceneDialog) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(tab, "$tab");
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 1>");
                    ImageView imageView = (ImageView) view.findViewById(C7990f.f27797V5);
                    if (imageView != null) {
                        imageView.setImageDrawable(this$0.m27888Z0(tab));
                    }
                }

                /* JADX INFO: renamed from: b */
                public final void m28005b(ActViewConfiguration2 preview) {
                    Intrinsics3.m34267g(preview, "$this$preview");
                    final TabFragment tabFragment = this.f31587e;
                    final Tab tab = this.f31588i;
                    preview.m2894a(new ActViewConfiguration3() { // from class: f2.i0
                        @Override // p045E4.ActViewConfiguration3
                        /* JADX INFO: renamed from: a */
                        public final void mo2897a(View view, SceneDialog sceneDialog) {
                            TabFragment.z.a.C11573a.m28004c(tabFragment, tab, view, sceneDialog);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActViewConfiguration2 actViewConfiguration2) {
                    m28005b(actViewConfiguration2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: f2.L$z$a$b */
            /* JADX INFO: compiled from: TabFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<Context, CharSequence> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ TabFragment f31589e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Tab f31590i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(TabFragment tabFragment, Tab tab) {
                    super(1);
                    this.f31589e = tabFragment;
                    this.f31590i = tab;
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final CharSequence invoke(Context context) {
                    Intrinsics3.m34267g(context, "$this$null");
                    TabFragment tabFragment = this.f31589e;
                    BrowserWebView browserWebView = tabFragment.browser;
                    return tabFragment.m27886W0(browserWebView != null ? browserWebView.getUrl() : null, this.f31590i.getUrl());
                }
            }

            /* JADX INFO: renamed from: f2.L$z$a$c */
            /* JADX INFO: compiled from: TabFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/e;", "Le7/E;", DateTokenConverter.CONVERTER_KEY, "(LE4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class c extends Lambda implements Function1<ActViewConfiguration2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<View> f31591e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Tab f31592i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ TabFragment f31593j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ int f31594k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(Ref4<View> ref4, Tab tab, TabFragment tabFragment, int i10) {
                    super(1);
                    this.f31591e = ref4;
                    this.f31592i = tab;
                    this.f31593j = tabFragment;
                    this.f31594k = i10;
                }

                /* JADX WARN: Type inference failed for: r0v7, types: [T, android.view.View, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI, java.lang.Object, p5.l] */
                /* JADX INFO: renamed from: e */
                public static final void m28010e(Ref4 connectionView, Tab tab, TabFragment this$0, final int i10, View view, final SceneDialog dialog) {
                    OriginalCertificateInfo certInfo;
                    OriginalCertificateInfo certInfo2;
                    Intrinsics3.m34267g(connectionView, "$connectionView");
                    Intrinsics3.m34267g(tab, "$tab");
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(dialog, "dialog");
                    ?? r10 = (ConstructITI) view.findViewById(C7990f.f28027q2);
                    View viewFindViewById = view.findViewById(C7990f.f27782U1);
                    ConstructITI constructITI = (ConstructITI) view.findViewById(C7990f.f27771T1);
                    connectionView.f36707e = r10;
                    r10.setImportantForAccessibility(1);
                    r10.setFocusable(true);
                    if (tab.getCertInfo() != null && (certInfo2 = tab.getCertInfo()) != null && certInfo2.getValid()) {
                        Intrinsics3.m34264d(r10);
                        StartImage.a.m37260a(r10, C7989e.f27349H1, false, 2, null);
                        r10.setMiddleTitle(C7996l.f28749Ez);
                        r10.setMiddleSummary(C7996l.f28706Dz);
                        Intrinsics3.m34264d(viewFindViewById);
                        VisibilityExtensions.m13036c(viewFindViewById);
                        Intrinsics3.m34264d(constructITI);
                        VisibilityExtensions.m13036c(constructITI);
                        StartImage.a.m37260a(constructITI, C7989e.f27358J0, false, 2, null);
                        constructITI.setMiddleTitle(C7996l.f28792Fz);
                        BrowserWebView browserWebView = this$0.browser;
                        constructITI.setMiddleSummary(this$0.m27886W0(browserWebView != null ? browserWebView.getUrl() : null, tab.getUrl()));
                        EndImage.a.m37252a(constructITI, C7989e.f27476j0, false, 2, null);
                        constructITI.setOnClickListener(new View.OnClickListener() { // from class: f2.k0
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                TabFragment.z.a.c.m28011f(dialog, i10, view2);
                            }
                        });
                        return;
                    }
                    if (tab.getCertInfo() != null && (certInfo = tab.getCertInfo()) != null && !certInfo.getValid()) {
                        Intrinsics3.m34264d(r10);
                        StartImage.a.m37260a(r10, C7989e.f27429Z2, false, 2, null);
                        r10.setMiddleTitle(C7996l.f30749zz);
                        r10.setMiddleSummary(C7996l.f30706yz);
                        Intrinsics3.m34264d(viewFindViewById);
                        VisibilityExtensions.m13036c(viewFindViewById);
                        Intrinsics3.m34264d(constructITI);
                        VisibilityExtensions.m13036c(constructITI);
                        StartImage.a.m37260a(constructITI, C7989e.f27353I0, false, 2, null);
                        constructITI.setMiddleTitle(C7996l.f28577Az);
                        BrowserWebView browserWebView2 = this$0.browser;
                        constructITI.setMiddleSummary(this$0.m27886W0(browserWebView2 != null ? browserWebView2.getUrl() : null, tab.getUrl()));
                        EndImage.a.m37252a(constructITI, C7989e.f27476j0, false, 2, null);
                        constructITI.setOnClickListener(new View.OnClickListener() { // from class: f2.l0
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                TabFragment.z.a.c.m28012g(dialog, i10, view2);
                            }
                        });
                        return;
                    }
                    if (tab.getCertInfo() == null && this$0.m27861D1(tab)) {
                        Intrinsics3.m34264d(r10);
                        StartImage.a.m37260a(r10, C7989e.f27354I1, false, 2, null);
                        r10.setMiddleTitle(C7996l.f28663Cz);
                        r10.setMiddleSummary(C7996l.f28620Bz);
                        Intrinsics3.m34264d(viewFindViewById);
                        VisibilityExtensions.m13035b(viewFindViewById, false, 1, null);
                        Intrinsics3.m34264d(constructITI);
                        VisibilityExtensions.m13035b(constructITI, false, 1, null);
                        return;
                    }
                    if (tab.getCertInfo() == null) {
                        Intrinsics3.m34264d(r10);
                        StartImage.a.m37260a(r10, C7989e.f27429Z2, false, 2, null);
                        r10.setMiddleTitle(C7996l.f30749zz);
                        r10.setMiddleSummary(C7996l.f30706yz);
                        Intrinsics3.m34264d(viewFindViewById);
                        VisibilityExtensions.m13035b(viewFindViewById, false, 1, null);
                        Intrinsics3.m34264d(constructITI);
                        VisibilityExtensions.m13035b(constructITI, false, 1, null);
                    }
                }

                /* JADX INFO: renamed from: f */
                public static final void m28011f(SceneDialog dialog, int i10, View view) {
                    Intrinsics3.m34267g(dialog, "$dialog");
                    dialog.mo23881e(i10);
                }

                /* JADX INFO: renamed from: g */
                public static final void m28012g(SceneDialog dialog, int i10, View view) {
                    Intrinsics3.m34267g(dialog, "$dialog");
                    dialog.mo23881e(i10);
                }

                /* JADX INFO: renamed from: d */
                public final void m28013d(ActViewConfiguration2 customView) {
                    Intrinsics3.m34267g(customView, "$this$customView");
                    final Ref4<View> ref4 = this.f31591e;
                    final Tab tab = this.f31592i;
                    final TabFragment tabFragment = this.f31593j;
                    final int i10 = this.f31594k;
                    customView.m2894a(new ActViewConfiguration3() { // from class: f2.j0
                        @Override // p045E4.ActViewConfiguration3
                        /* JADX INFO: renamed from: a */
                        public final void mo2897a(View view, SceneDialog sceneDialog) {
                            TabFragment.z.a.c.m28010e(ref4, tab, tabFragment, i10, view, sceneDialog);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActViewConfiguration2 actViewConfiguration2) {
                    m28013d(actViewConfiguration2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: f2.L$z$a$d */
            /* JADX INFO: compiled from: TabFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class d extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public static final d f31595e = new d();

                /* JADX INFO: renamed from: f2.L$z$a$d$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: TabFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11574a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final C11574a f31596e = new C11574a();

                    public C11574a() {
                        super(1);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: c */
                    public static final void m28016c(SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        dialog.dismiss();
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m28017b(ActButtons3 neutral) {
                        Intrinsics3.m34267g(neutral, "$this$neutral");
                        neutral.getText().m29804h(C7996l.f30627x5);
                        neutral.m2910d(new DialogInterface.b() { // from class: f2.m0
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                TabFragment.z.a.d.C11574a.m28016c((SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m28017b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                public d() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m28014a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2883o(C11574a.f31596e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m28014a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TabFragment tabFragment, Tab tab, Ref4<View> ref4, int i10) {
                super(1);
                this.f31583e = tabFragment;
                this.f31584i = tab;
                this.f31585j = ref4;
                this.f31586k = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m28002a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.m3173l(C7991g.f28437u2, new C11573a(this.f31583e, this.f31584i));
                defaultAct.getTitle().m29806j(new b(this.f31583e, this.f31584i));
                defaultAct.m3166e(C7991g.f28294a, new c(this.f31585j, this.f31584i, this.f31583e, this.f31586k));
                defaultAct.m3165d(d.f31595e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m28002a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: f2.L$z$b */
        /* JADX INFO: compiled from: TabFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Tab f31597e;

            /* JADX INFO: renamed from: f2.L$z$b$a */
            /* JADX INFO: compiled from: TabFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Context, CharSequence> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ OriginalCertificateInfo f31598e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(OriginalCertificateInfo originalCertificateInfo) {
                    super(1);
                    this.f31598e = originalCertificateInfo;
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final CharSequence invoke(Context context) {
                    Intrinsics3.m34267g(context, "$this$null");
                    SpannableStringBuilder spannableStringBuilderM28747d = OriginalCertificateInfoExtensions.m28747d(context, this.f31598e);
                    spannableStringBuilderM28747d.setSpan(new AlignmentSpan.Standard(Layout.Alignment.ALIGN_NORMAL), 0, spannableStringBuilderM28747d.length(), 33);
                    return spannableStringBuilderM28747d;
                }
            }

            /* JADX INFO: renamed from: f2.L$z$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TabFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11575b extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11575b f31599e = new C11575b();

                /* JADX INFO: renamed from: f2.L$z$b$b$a */
                /* JADX INFO: compiled from: TabFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final a f31600e = new a();

                    public a() {
                        super(1);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: c */
                    public static final void m28022c(SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        dialog.mo23880a();
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m28023b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f30627x5);
                        positive.m2910d(new DialogInterface.b() { // from class: f2.n0
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                TabFragment.z.b.C11575b.a.m28022c((SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m28023b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                public C11575b() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m28020a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(a.f31600e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m28020a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Tab tab) {
                super(1);
                this.f31597e = tab;
            }

            /* JADX INFO: renamed from: a */
            public final void m28018a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.getTitle().m29804h(C7996l.f28704Dx);
                OriginalCertificateInfo certInfo = this.f31597e.getCertInfo();
                if (certInfo == null) {
                    return;
                }
                defaultAct.m3169h().m1317i(new a(certInfo));
                defaultAct.m3165d(C11575b.f31599e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m28018a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(Tab tab, Ref4<View> ref4) {
            super(1);
            this.f31581i = tab;
            this.f31582j = ref4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: c */
        public static final void m28000c(TabFragment this$0, Ref4 connectionView, SceneDialog it) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(connectionView, "$connectionView");
            Intrinsics3.m34267g(it, "it");
            this$0.m27857A1((View) connectionView.f36707e);
        }

        /* JADX INFO: renamed from: b */
        public final void m28001b(SceneDialogPackager2 sceneDialog) {
            Intrinsics3.m34267g(sceneDialog, "$this$sceneDialog");
            int iM1333e = sceneDialog.m1333e();
            int iM1333e2 = sceneDialog.m1333e();
            sceneDialog.m1329a(iM1333e, "Website security", new a(TabFragment.this, this.f31581i, this.f31582j, iM1333e2));
            sceneDialog.m1329a(iM1333e2, "HTTPS CA", new b(this.f31581i));
            final TabFragment tabFragment = TabFragment.this;
            final Ref4<View> ref4 = this.f31582j;
            sceneDialog.m1337i(new DialogInterface.f() { // from class: f2.h0
                @Override // p539y4.DialogInterface.f
                /* JADX INFO: renamed from: a */
                public final void mo700a(DialogInterface dialogInterface) {
                    TabFragment.z.m28000c(tabFragment, ref4, (SceneDialog) dialogInterface);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SceneDialogPackager2 sceneDialogPackager2) {
            m28001b(sceneDialogPackager2);
            return Unit.f31232a;
        }
    }

    public TabFragment() {
        DI di = DI.f41138a;
        this.iconCache = LazyJVM.m27662b(new A(null));
        this.searchListener = new e();
        this.longClickByPointListener = new c();
        this.browserDialogListener = new i();
    }

    /* JADX INFO: renamed from: H1 */
    public static final void m27807H1(PopupRecyclerInterface popup, TabFragment this$0, View option, View view) {
        Intrinsics3.m34267g(popup, "$popup");
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(option, "$option");
        int[] iArr = new int[2];
        CollapsingView collapsingView = this$0.collapsingView;
        if (collapsingView != null) {
            collapsingView.getLocationOnScreen(iArr);
        }
        int i10 = iArr[1];
        int[] iArr2 = new int[2];
        option.getLocationOnScreen(iArr2);
        int i11 = iArr2[0];
        int i12 = iArr2[1];
        CollapsingView collapsingView2 = this$0.collapsingView;
        popup.mo7863a(((collapsingView2 != null ? collapsingView2.getWidth() : 0) - i11) - option.getWidth(), i10 - i12);
    }

    /* JADX INFO: renamed from: K1 */
    public static final void m27810K1(TabFragment this$0, Tab tab, FragmentActivity activity, View option, View view) {
        String url;
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(tab, "$tab");
        Intrinsics3.m34267g(activity, "$activity");
        Intrinsics3.m34267g(option, "$option");
        Navigation2 navigation2 = Navigation2.f32346a;
        BrowserWebView browserWebView = this$0.browser;
        if (browserWebView == null || (url = browserWebView.getUrl()) == null) {
            url = tab.getUrl();
        }
        List<ResolveInfo> listQueryIntentActivities = activity.getPackageManager().queryIntentActivities(navigation2.m29037a(new Intent("android.intent.action.VIEW", Uri.parse(url)), activity), 131072);
        Intrinsics3.m34266f(listQueryIntentActivities, "queryIntentActivities(...)");
        EnumEntries<OtherBrowsers> entries = OtherBrowsers.getEntries();
        ArrayList arrayList = new ArrayList();
        for (OtherBrowsers otherBrowsers : entries) {
            OtherBrowsers otherBrowsers2 = otherBrowsers;
            ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(listQueryIntentActivities, 10));
            Iterator<T> it = listQueryIntentActivities.iterator();
            while (it.hasNext()) {
                arrayList2.add(((ResolveInfo) it.next()).activityInfo.packageName);
            }
            if (arrayList2.contains(otherBrowsers2.getPackageName())) {
                arrayList.add(otherBrowsers);
            }
        }
        PopupRecyclerInterface popupRecyclerInterfaceM7878a = PopupRecyclerPackager2.m7878a(option, new s(arrayList, option, this$0, activity, tab));
        int[] iArr = new int[2];
        CollapsingView collapsingView = this$0.collapsingView;
        if (collapsingView != null) {
            collapsingView.getLocationOnScreen(iArr);
        }
        int i10 = iArr[1];
        int[] iArr2 = new int[2];
        option.getLocationOnScreen(iArr2);
        int i11 = iArr2[0];
        int i12 = iArr2[1];
        CollapsingView collapsingView2 = this$0.collapsingView;
        popupRecyclerInterfaceM7878a.mo7863a(((collapsingView2 != null ? collapsingView2.getWidth() : 0) - i11) - option.getWidth(), i10 - i12);
    }

    /* JADX INFO: renamed from: M1 */
    private final void m27811M1() {
        View view;
        final CollapsingView collapsingView;
        if (!AndroidVersion.f36465a.m33754k() || (view = getView()) == null || (collapsingView = this.collapsingView) == null) {
            return;
        }
        ViewCompat.setOnApplyWindowInsetsListener(view, new OnApplyWindowInsetsListener() { // from class: f2.H
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                return TabFragment.m27812N1(collapsingView, view2, windowInsetsCompat);
            }
        });
    }

    /* JADX INFO: renamed from: N1 */
    public static final WindowInsetsCompat m27812N1(CollapsingView collapsingView, View view, WindowInsetsCompat windowInsets) {
        Intrinsics3.m34267g(collapsingView, "$collapsingView");
        Intrinsics3.m34267g(view, "<anonymous parameter 0>");
        Intrinsics3.m34267g(windowInsets, "windowInsets");
        Insets insets = windowInsets.getInsets(WindowInsetsCompat.Type.ime());
        Intrinsics3.m34266f(insets, "getInsets(...)");
        Insets insets2 = windowInsets.getInsets(WindowInsetsCompat.Type.navigationBars());
        Intrinsics3.m34266f(insets2, "getInsets(...)");
        int i10 = insets.bottom;
        collapsingView.setPadding(collapsingView.getPaddingLeft(), collapsingView.getPaddingTop(), collapsingView.getPaddingRight(), i10 > 0 ? _Ranges.m40819c(i10 - insets2.bottom, 0) : 0);
        return windowInsets;
    }

    /* JADX INFO: renamed from: O0 */
    public static final void m27813O0(TabFragment this$0, Tab tab, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(tab, "$tab");
        Intrinsics3.m34264d(view);
        this$0.m27879Q1(tab, view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y0 */
    public final MemCache<String, Icon> m27819Y0() {
        return (MemCache) this.iconCache.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i1 */
    public final void m27830i1(RecyclerView searchRecycler, boolean searchSuggestionsEnabled, boolean searchSuggestionsDialogWasShown, OptionalHolder<TabConfiguration> configurationHolder) {
        View viewM28073G;
        if (searchSuggestionsEnabled) {
            StateBox<ConstructIEII, g> stateBox = this.stateBox;
            if (stateBox != null) {
                stateBox.m6853a(g.SearchWithSuggestions);
            }
        } else {
            StateBox<ConstructIEII, g> stateBox2 = this.stateBox;
            if (stateBox2 != null) {
                stateBox2.m6853a(g.SearchWithoutSuggestions);
            }
        }
        if (!searchSuggestionsDialogWasShown && (viewM28073G = getSuggestionPermissionRequestView()) != null) {
            VisibilityExtensions.m13036c(viewM28073G);
        }
        RecyclerAssistant recyclerAssistantM28071E = getRecyclerAssistant();
        if (recyclerAssistantM28071E != null) {
            recyclerAssistantM28071E.m8658a();
        } else {
            m28077M(m28079P(searchRecycler, configurationHolder));
        }
    }

    /* JADX INFO: renamed from: k1 */
    public static final WindowInsetsCompat m27833k1(View view, WindowInsetsCompat insets) {
        Intrinsics3.m34267g(view, "<anonymous parameter 0>");
        Intrinsics3.m34267g(insets, "insets");
        return insets;
    }

    /* JADX INFO: renamed from: l1 */
    public static final WindowInsetsCompat m27835l1(View view, WindowInsetsCompat insets) {
        Intrinsics3.m34267g(view, "<anonymous parameter 0>");
        Intrinsics3.m34267g(insets, "insets");
        return insets;
    }

    /* JADX INFO: renamed from: q1 */
    public static final void m27841q1(BrowserWebView browserWebView, TabFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        if (browserWebView == null || !browserWebView.canGoBack()) {
            this$0.m28075I().m23566b0(this$0.sessionId, this$0.m27900m1());
        } else {
            browserWebView.goBack();
        }
    }

    /* JADX INFO: renamed from: r1 */
    public static final void m27843r1(BrowserWebView browserWebView, ImageView imageView, View view) {
        boolean z9 = false;
        if (browserWebView != null && browserWebView.canGoForward()) {
            z9 = true;
        }
        imageView.setEnabled(z9);
        if (z9) {
            browserWebView.goForward();
        }
    }

    /* JADX INFO: renamed from: s1 */
    public static final void m27845s1(CollapsingView collapsingView, View view) {
        collapsingView.setExpanded(true);
    }

    /* JADX INFO: renamed from: t1 */
    public static final void m27847t1(BrowserWebView browserWebView, TabFragment this$0, ConstructIEII constructIEII, TextView textView, ImageView imageView, ImageView imageView2, ImageView imageView3, View view, boolean z9) {
        g gVar;
        StateBox<ConstructIEII, g> stateBox;
        Intrinsics3.m34267g(this$0, "this$0");
        if (!z9) {
            FragmentExtensions.m23997f(this$0);
            this$0.m27902o1(browserWebView.getUrl());
            StateBox<ConstructIEII, g> stateBox2 = this$0.stateBox;
            if (stateBox2 == null || (gVar = (g) stateBox2.m6854b()) == null || (stateBox = this$0.stateBox) == null) {
                return;
            }
            stateBox.m6853a(gVar);
            return;
        }
        String url = browserWebView.getUrl();
        if (url == null) {
            return;
        }
        Intrinsics3.m34264d(constructIEII);
        this$0.m28069B(constructIEII);
        this$0.m27863F1(constructIEII, url);
        if (textView != null) {
            this$0.m27862E1(textView, url);
        }
        constructIEII.m23421s();
        String trimmedText = constructIEII.getTrimmedText();
        this$0.m27905x1(trimmedText);
        this$0.searchListener.m27926a(trimmedText);
        imageView.setEnabled(false);
        imageView2.setEnabled(false);
        imageView3.setEnabled(false);
    }

    /* JADX INFO: renamed from: u1 */
    public static final void m27849u1(ConstructIEII constructIEII, TabFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        ConstructEditText editTextView = constructIEII.getEditTextView();
        if (editTextView != null) {
            editTextView.clearFocus();
        }
        FragmentExtensions.m23997f(this$0);
        this$0.m28081T();
    }

    /* JADX INFO: renamed from: v1 */
    public static final void m27851v1(TabFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m28075I().m23543P0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z1 */
    public final void m27856z1() {
        StateBox<ConstructIEII, g> stateBox = this.stateBox;
        if (stateBox != null) {
            stateBox.m6853a(g.InProgress);
        }
        BrowserWebView browserWebView = this.browser;
        if (browserWebView != null) {
            browserWebView.reload();
        }
    }

    /* JADX INFO: renamed from: A1 */
    public final void m27857A1(View view) {
        if (view != null) {
            OneShotPreDrawListener.add(view, new q(view, view));
        }
    }

    /* JADX INFO: renamed from: B1 */
    public final void m27858B1() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = activity.obtainStyledAttributes(new int[]{R.attr.windowBackground});
        Intrinsics3.m34266f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        Window window = activity.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(typedArrayObtainStyledAttributes.getDrawable(0));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: C1 */
    public final void m27859C1() {
        BrowserWebView browserWebView = this.browser;
        if (browserWebView != null) {
            browserWebView.onResume();
        }
    }

    @Override // p329f2.BrowserSearchClearableFragment, p255Z4.NavigationTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.PrivateBrowserScreen;
    }

    /* JADX INFO: renamed from: D1 */
    public final boolean m27861D1(Tab tab) {
        return Intrinsics3.m34262b(Uri.parse(tab.getUrl()).getScheme(), "https");
    }

    /* JADX INFO: renamed from: E1 */
    public final void m27862E1(TextView textView, String str) {
        if (str == null) {
            textView.setText((CharSequence) null);
        } else {
            textView.setText(m27886W0(str, str));
        }
    }

    /* JADX INFO: renamed from: F1 */
    public final void m27863F1(ConstructIEII constructIEII, String str) {
        constructIEII.m23420r(this.searchListener);
        constructIEII.setText(str);
        constructIEII.mo23417k(this.searchListener);
    }

    /* JADX INFO: renamed from: G1 */
    public final void m27864G1(final View option, String sessionId, FilteringState2 filteringState, Integer blockedCount) {
        final PopupRecyclerInterface popupRecyclerInterfaceM7878a = PopupRecyclerPackager2.m7878a(option, new r(filteringState, blockedCount, sessionId));
        option.setOnClickListener(new View.OnClickListener() { // from class: f2.B
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TabFragment.m27807H1(popupRecyclerInterfaceM7878a, this, option, view);
            }
        });
    }

    /* JADX INFO: renamed from: I1 */
    public final void m27865I1(ConstructIEII constructIEII, Tab tab) {
        View viewFindViewById = constructIEII.findViewById(C7990f.f28061t3);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        m27867J1(viewFindViewById, tab);
        EndImage.a.m37252a(constructIEII, C7989e.f27531u0, false, 2, null);
        constructIEII.setEndImageTalkback(C7996l.f29214Q);
    }

    @Override // p329f2.BrowserSearchClearableFragment
    /* JADX INFO: renamed from: J */
    public void mo27866J(String url) {
        Intrinsics3.m34267g(url, "url");
        m28075I().m23598t0(this.sessionId, url);
    }

    /* JADX INFO: renamed from: J1 */
    public final void m27867J1(final View option, final Tab tab) {
        final FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        option.setOnClickListener(new View.OnClickListener() { // from class: f2.I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TabFragment.m27810K1(this.f31352e, tab, activity, option, view);
            }
        });
    }

    @Override // p329f2.BrowserSearchClearableFragment
    /* JADX INFO: renamed from: K */
    public void mo27868K() {
        m28075I().m23577g1(this.sessionId);
    }

    /* JADX INFO: renamed from: K0 */
    public final void m27869K0(String domain, Drawable icon, Tab tab) {
        ShortcutManager shortcutManager;
        Object next;
        FragmentActivity activity = getActivity();
        if (activity == null || (shortcutManager = (ShortcutManager) ContextCompat.getSystemService(activity.getApplicationContext(), ShortcutManager.class)) == null || !shortcutManager.isRequestPinShortcutSupported()) {
            return;
        }
        Intent intent = new Intent(activity.getApplicationContext(), (Class<?>) ShortcutPrivateBrowserRoutingActivity.class);
        intent.setAction("android.intent.action.VIEW");
        intent.setData(Uri.parse(this.sessionId));
        intent.addFlags(524288);
        intent.putExtras(Bundle2.bundleOf(Tuples3.m27680a("SESSION_ID", this.sessionId), Tuples3.m27680a("INITIAL_INPUT", tab.getUrl())));
        ShortcutInfo.Builder builder = new ShortcutInfo.Builder(activity, this.sessionId);
        if (StringsJVM.m8997y(domain)) {
            domain = Uri.parse(tab.getUrl()).getHost();
            if (domain == null) {
                domain = tab.getUrl();
            }
            Intrinsics3.m34264d(domain);
        }
        ShortcutInfo shortcutInfoBuild = builder.setShortLabel(_Strings.m8830m1(domain, 15)).setIcon(android.graphics.drawable.Icon.createWithBitmap(icon != null ? androidx.core.graphics.drawable.Drawable.toBitmap$default(icon, 0, 0, null, 7, null) : null)).setIntent(intent).build();
        Intrinsics3.m34266f(shortcutInfoBuild, "build(...)");
        List<ShortcutInfo> pinnedShortcuts = shortcutManager.getPinnedShortcuts();
        Intrinsics3.m34266f(pinnedShortcuts, "getPinnedShortcuts(...)");
        Iterator<T> it = pinnedShortcuts.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics3.m34262b(((ShortcutInfo) next).getId(), this.sessionId));
        if (((ShortcutInfo) next) != null) {
            shortcutManager.updateShortcuts(CollectionsJVM.m28616e(shortcutInfoBuild));
        } else {
            shortcutManager.requestPinShortcut(shortcutInfoBuild, null);
        }
    }

    /* JADX INFO: renamed from: L0 */
    public final void m27870L0(TextView textView) {
        Drawable drawable = ContextCompat.getDrawable(textView.getContext(), C7989e.f27351H3);
        DrawableExtensions.m23987b(drawable);
        textView.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    /* JADX INFO: renamed from: L1 */
    public final void m27871L1(ViewGroup settingsContainer, ViewGroup placeholder, RecyclerView searchRecycler, LinearProgressIndicator progressBar, ImageView clear, ImageView reload, ImageView back, ImageView forward) {
        ConstructIEII constructIEIIM28072F = getSearch();
        if (constructIEIIM28072F == null) {
            return;
        }
        this.stateBox = new StateBoxBuilder(constructIEIIM28072F).m6856a(g.Normal, new t(constructIEIIM28072F, progressBar, searchRecycler, placeholder, settingsContainer, reload, clear, back, forward)).m6856a(g.SearchWithoutSuggestions, new u(constructIEIIM28072F, progressBar, searchRecycler, placeholder, settingsContainer, reload, clear, back, forward)).m6856a(g.SearchWithSuggestions, new v(constructIEIIM28072F, progressBar, searchRecycler, placeholder, settingsContainer, reload, clear, back, forward)).m6856a(g.InProgress, new w(constructIEIIM28072F, progressBar, searchRecycler, placeholder, settingsContainer, reload, clear, back, forward)).m6857b();
    }

    /* JADX INFO: renamed from: M0 */
    public final void m27872M0(TextView textView, Tab tab) {
        textView.setCompoundDrawablesWithIntrinsicBounds(m27892c1(m27890a1(tab)), 0, m27893d1(m27882S0(tab.getFilteringState())), 0);
    }

    /* JADX INFO: renamed from: N0 */
    public final void m27873N0(ConstructIEII constructIEII, final Tab tab) {
        ImageView imageView = this.searchStartIcon;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: f2.A
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TabFragment.m27813O0(this.f31338e, tab, view);
                }
            });
        }
        ImageView imageView2 = this.searchStartIcon;
        if (imageView2 != null) {
            imageView2.setImportantForAccessibility(1);
        }
        View viewFindViewById = constructIEII.findViewById(C7990f.f27633G6);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        m27864G1(viewFindViewById, tab.getSessionId(), tab.getFilteringState(), tab.getBlockedCount());
        f fVarM27890a1 = m27890a1(tab);
        StartImage.a.m37260a(constructIEII, m27884U0(fVarM27890a1), false, 2, null);
        constructIEII.setStartIconTalkback(m27885V0(fVarM27890a1));
        MiddleImage.a.m37258a(constructIEII, m27887X0(m27882S0(tab.getFilteringState()), tab.getKeepEnabled()), false, 2, null);
        constructIEII.setMiddleIconTalkback(C7996l.f29340T);
        constructIEII.setMiddleIconVisibility(0);
    }

    @Override // p329f2.BrowserSearchClearableFragment
    /* JADX INFO: renamed from: O */
    public void mo27874O() {
        Editable text;
        BrowserViewModel browserViewModelM28075I = m28075I();
        String str = this.sessionId;
        ConstructIEII constructIEIIM28072F = getSearch();
        browserViewModelM28075I.m23585k1(str, (constructIEIIM28072F == null || (text = constructIEIIM28072F.getText()) == null) ? null : text.toString());
    }

    /* JADX INFO: renamed from: O1 */
    public final void m27875O1(Tab tab, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        String host = Uri.parse(tab.getUrl()).getHost();
        if (host == null) {
            host = tab.getUrl();
        }
        String str = host;
        Intrinsics3.m34264d(str);
        SceneDialogPackager3.m1344a(activity, "Add shortcut", DialogThemeStrategy.FollowParent, sourceView, new x(activity, this, m27888Z0(tab), str, new Ref4(), tab));
    }

    /* JADX INFO: renamed from: P0 */
    public final void m27876P0() {
        ConstructEditText editTextView;
        m28075I().m23548S(this.sessionId);
        FragmentExtensions.m23997f(this);
        ConstructIEII constructIEIIM28072F = getSearch();
        if (constructIEIIM28072F != null && (editTextView = constructIEIIM28072F.getEditTextView()) != null) {
            editTextView.clearFocus();
        }
        this.searchListener.m27926a(null);
    }

    /* JADX INFO: renamed from: P1 */
    public final void m27877P1(String url, List<? extends OtherBrowsers> otherBrowserList, View sourceView) {
        FragmentActivity activity;
        if (url == null || (activity = getActivity()) == null) {
            return;
        }
        DefaultDialogPackager2.m1301a(activity, "Open in other browser", DialogThemeStrategy.FollowParent, sourceView, new y(otherBrowserList, url, this));
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m27878Q0(AnimationView animationView) {
        ViewParent parent = animationView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(animationView);
        }
    }

    /* JADX INFO: renamed from: Q1 */
    public final void m27879Q1(Tab tab, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        SceneDialogPackager3.m1344a(activity, "Secure dialog", DialogThemeStrategy.FollowParent, sourceView, new z(tab, new Ref4()));
    }

    /* JADX INFO: renamed from: R0 */
    public final void m27880R0() {
        DefaultSnackbarWrapper defaultSnackbarWrapper = this.navigationToAppFailedSnackBar;
        if (defaultSnackbarWrapper == null) {
            return;
        }
        this.navigationToAppFailedSnackBar = null;
        if (defaultSnackbarWrapper != null) {
            defaultSnackbarWrapper.m15549a();
        }
    }

    /* JADX INFO: renamed from: R1 */
    public final void m27881R1() {
        Window window;
        d dVar;
        FragmentActivity activity = getActivity();
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        View decorView = window.getDecorView();
        Intrinsics3.m34266f(decorView, "getDecorView(...)");
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(window, decorView);
        Intrinsics3.m34266f(insetsController, "getInsetsController(...)");
        insetsController.show(WindowInsetsCompat.Type.systemBars());
        m27858B1();
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.content);
        d dVar2 = this.savedContentPadding;
        Unit unit = null;
        if (dVar2 != null) {
            viewGroup.setPadding(dVar2.getLeft(), dVar2.getTop(), dVar2.getRight(), dVar2.getBottom());
            this.savedContentPadding = null;
        }
        View childAt = viewGroup.getChildAt(0);
        ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
        if (viewGroup2 != null && (dVar = this.savedFragmentContainerPadding) != null) {
            viewGroup2.setPadding(dVar.getLeft(), dVar.getTop(), dVar.getRight(), dVar.getBottom());
            this.savedFragmentContainerPadding = null;
        }
        PrivateBrowserActivity privateBrowserActivity = activity instanceof PrivateBrowserActivity ? (PrivateBrowserActivity) activity : null;
        if (privateBrowserActivity != null) {
            privateBrowserActivity.mo11523z();
            unit = Unit.f31232a;
        }
        if (unit == null) {
            ViewCompat.requestApplyInsets(viewGroup);
        }
    }

    /* JADX INFO: renamed from: S0 */
    public final boolean m27882S0(FilteringState2 filteringState2) {
        if (filteringState2 == null || Intrinsics3.m34262b(filteringState2, FilteringState2.a.f41054a) || Intrinsics3.m34262b(filteringState2, FilteringState2.b.f41055a) || Intrinsics3.m34262b(filteringState2, FilteringState2.c.f41056a)) {
            return false;
        }
        if (Intrinsics3.m34262b(filteringState2, FilteringState2.d.f41057a) || Intrinsics3.m34262b(filteringState2, FilteringState2.e.f41058a)) {
            return true;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: T0 */
    public final boolean m27883T0(FilteringState2 filteringState2) {
        if (filteringState2 == null || Intrinsics3.m34262b(filteringState2, FilteringState2.a.f41054a) || Intrinsics3.m34262b(filteringState2, FilteringState2.c.f41056a) || Intrinsics3.m34262b(filteringState2, FilteringState2.e.f41058a)) {
            return false;
        }
        if (Intrinsics3.m34262b(filteringState2, FilteringState2.b.f41055a) || Intrinsics3.m34262b(filteringState2, FilteringState2.d.f41057a)) {
            return true;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: U0 */
    public final int m27884U0(f secureState) {
        int i10 = h.f31408c[secureState.ordinal()];
        if (i10 == 1) {
            return C7989e.f27349H1;
        }
        if (i10 == 2) {
            return C7989e.f27429Z2;
        }
        if (i10 == 3) {
            return C7989e.f27354I1;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: V0 */
    public final int m27885V0(f secureState) {
        int i10 = h.f31408c[secureState.ordinal()];
        if (i10 == 1) {
            return C7996l.f29424V;
        }
        if (i10 == 2) {
            return C7996l.f29298S;
        }
        if (i10 == 3) {
            return C7996l.f29256R;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: W0 */
    public final String m27886W0(String str, String str2) {
        if (str == null) {
            str = str2;
        }
        try {
            String host = new URI(str).getHost();
            Intrinsics3.m34264d(host);
            return host;
        } catch (Exception unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: X0 */
    public final int m27887X0(boolean enabled, boolean keep) {
        if (enabled && keep) {
            return C7989e.f27500o;
        }
        if (enabled || !keep) {
            return (!enabled || keep) ? C7989e.f27495n : C7989e.f27337F;
        }
        return C7989e.f27490m;
    }

    /* JADX INFO: renamed from: Z0 */
    public final Drawable m27888Z0(Tab tab) {
        Drawable icon = tab.getIcon();
        if (icon != null) {
            return icon;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            return ContextCompat.getDrawable(activity, C7989e.f27474i3);
        }
        return null;
    }

    @Override // p505v2.FullscreenEventListener
    /* JADX INFO: renamed from: a */
    public void mo27889a(View view, WebChromeClient.CustomViewCallback callback) {
        Intrinsics3.m34267g(view, "view");
        Intrinsics3.m34267g(callback, "callback");
        BrowserWebView browserWebView = this.browser;
        if (browserWebView != null) {
            VisibilityExtensions.m13035b(browserWebView, false, 1, null);
        }
        FrameLayout frameLayout = this.fullscreenContainer;
        if (frameLayout != null) {
            frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setRequestedOrientation(6);
        }
        m27899j1();
        ConstructIEII constructIEIIM28072F = getSearch();
        if (constructIEIIM28072F != null) {
            VisibilityExtensions.m13035b(constructIEIIM28072F, false, 1, null);
        }
        CollapsingView collapsingView = this.collapsingView;
        if (collapsingView != null) {
            VisibilityExtensions.m13035b(collapsingView, false, 1, null);
        }
        TextView textView = this.collapsedSearch;
        if (textView != null) {
            VisibilityExtensions.m13035b(textView, false, 1, null);
        }
        View viewM28073G = getSuggestionPermissionRequestView();
        if (viewM28073G != null) {
            VisibilityExtensions.m13035b(viewM28073G, false, 1, null);
        }
        FrameLayout frameLayout2 = this.fullscreenContainer;
        if (frameLayout2 != null) {
            VisibilityExtensions.m13036c(frameLayout2);
        }
    }

    /* JADX INFO: renamed from: a1 */
    public final f m27890a1(Tab tab) {
        OriginalCertificateInfo certInfo;
        if (tab.getCertInfo() == null || (certInfo = tab.getCertInfo()) == null || !certInfo.getValid()) {
            return (tab.getCertInfo() == null && m27861D1(tab)) ? f.NotAvailable : f.NotSecure;
        }
        return f.Secure;
    }

    /* JADX INFO: renamed from: b1, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: c1 */
    public final int m27892c1(f secureState) {
        int i10 = h.f31408c[secureState.ordinal()];
        if (i10 == 1) {
            return C7989e.f27359J1;
        }
        if (i10 == 2) {
            return C7989e.f27434a3;
        }
        if (i10 == 3) {
            return C7989e.f27364K1;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: d1 */
    public final int m27893d1(boolean enabled) {
        return enabled ? C7989e.f27347H : C7989e.f27352I;
    }

    @Override // p505v2.FullscreenEventListener
    /* JADX INFO: renamed from: e */
    public void mo27894e() {
        FrameLayout frameLayout = this.fullscreenContainer;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        FrameLayout frameLayout2 = this.fullscreenContainer;
        if (frameLayout2 != null) {
            VisibilityExtensions.m13035b(frameLayout2, false, 1, null);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setRequestedOrientation(-1);
        }
        m27881R1();
        ConstructIEII constructIEIIM28072F = getSearch();
        if (constructIEIIM28072F != null) {
            VisibilityExtensions.m13036c(constructIEIIM28072F);
        }
        CollapsingView collapsingView = this.collapsingView;
        if (collapsingView != null) {
            VisibilityExtensions.m13036c(collapsingView);
        }
        TextView textView = this.collapsedSearch;
        if (textView != null) {
            VisibilityExtensions.m13036c(textView);
        }
        BrowserWebView browserWebView = this.browser;
        if (browserWebView != null) {
            VisibilityExtensions.m13036c(browserWebView);
        }
    }

    /* JADX INFO: renamed from: e1 */
    public final void m27895e1(BrowserWebView browser, ImageView tabs, TabConfiguration.Initial configuration) {
        browser.m23397e(configuration.getBundle(), configuration.getIsDarkTheme());
        m28075I().m23598t0(this.sessionId, configuration.getInitialInput());
        tabs.setImageResource(m28074H(configuration.getTabsCount()));
    }

    /* JADX INFO: renamed from: f1 */
    public final void m27896f1(WebView browser, TabConfiguration.Load configuration) {
        browser.loadUrl(configuration.getUrl());
        StateBox<ConstructIEII, g> stateBox = this.stateBox;
        if (stateBox != null) {
            stateBox.m6853a(g.InProgress);
        }
    }

    /* JADX INFO: renamed from: g1 */
    public final void m27897g1(BrowserWebView browser, LinearProgressIndicator progressBar, TabConfiguration.PageLoading configuration) {
        StateBox<ConstructIEII, g> stateBox;
        if (!browser.getConfigured()) {
            m28075I().m23553U0(this.sessionId, this.initialInput, this.browserDialogListener, this);
            return;
        }
        String url = browser.getUrl();
        if (url == null) {
            url = configuration.getPageLoadingState().getUrl();
        }
        m27902o1(url);
        PageLoadingState pageLoadingState = configuration.getPageLoadingState();
        if (pageLoadingState instanceof PageLoadingState.a) {
            StateBox<ConstructIEII, g> stateBox2 = this.stateBox;
            if (stateBox2 != null) {
                stateBox2.m6853a(g.InProgress);
            }
            progressBar.setProgress(((PageLoadingState.a) configuration.getPageLoadingState()).getProgress());
            return;
        }
        if (!(pageLoadingState instanceof PageLoadingState.b) || (stateBox = this.stateBox) == null) {
            return;
        }
        stateBox.m6853a(g.Normal);
    }

    /* JADX INFO: renamed from: h1 */
    public final void m27898h1(BrowserWebView browser, TabConfiguration.Reconfiguration configuration) {
        browser.m23397e(configuration.getBundle(), configuration.getIsDarkTheme());
    }

    /* JADX INFO: renamed from: j1 */
    public final void m27899j1() {
        Window window;
        FragmentActivity activity = getActivity();
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        View decorView = window.getDecorView();
        Intrinsics3.m34266f(decorView, "getDecorView(...)");
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(window, decorView);
        Intrinsics3.m34266f(insetsController, "getInsetsController(...)");
        insetsController.hide(WindowInsetsCompat.Type.systemBars());
        insetsController.setSystemBarsBehavior(2);
        window.setBackgroundDrawable(new ColorDrawable(activity.getColor(C7987c.f27307b)));
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.content);
        this.savedContentPadding = new d(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
        viewGroup.setPadding(0, 0, 0, 0);
        View childAt = viewGroup.getChildAt(0);
        ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
        if (viewGroup2 != null) {
            this.savedFragmentContainerPadding = new d(viewGroup2.getPaddingLeft(), viewGroup2.getPaddingTop(), viewGroup2.getPaddingRight(), viewGroup2.getPaddingBottom());
            viewGroup2.setPadding(0, 0, 0, 0);
        }
        ViewCompat.setOnApplyWindowInsetsListener(viewGroup, new OnApplyWindowInsetsListener() { // from class: f2.J
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return TabFragment.m27833k1(view, windowInsetsCompat);
            }
        });
        if (viewGroup2 != null) {
            ViewCompat.setOnApplyWindowInsetsListener(viewGroup2, new OnApplyWindowInsetsListener() { // from class: f2.K
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                    return TabFragment.m27835l1(view, windowInsetsCompat);
                }
            });
        }
    }

    /* JADX INFO: renamed from: m1 */
    public final boolean m27900m1() {
        Bundle arguments = getArguments();
        return arguments != null && arguments.getBoolean("OPENED_FROM_EXTERNAL_LINK");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n1 */
    public final void m27901n1(View anchorView, String url, String packageName, String appName) {
        View view = getView();
        if (view == null || anchorView == null) {
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
        intent.setPackage(packageName);
        try {
            startActivity(intent);
        } catch (Throwable th) {
            f31357F.error("Failed to navigate to " + packageName + " application with url " + url, th);
            Snack snack = (Snack) new Snack(view).m14352f(anchorView);
            String string = getString(C7996l.f30116lA, appName);
            Intrinsics3.m34266f(string, "getString(...)");
            DefaultSnackbarWrapper defaultSnackbarWrapperM14355j = ((Snack) ((Snack) snack.m14366v(string)).m14356k(0)).m14355j();
            this.navigationToAppFailedSnackBar = defaultSnackbarWrapperM14355j;
            if (defaultSnackbarWrapperM14355j != null) {
                defaultSnackbarWrapperM14355j.m15552d();
            }
        }
    }

    /* JADX INFO: renamed from: o1 */
    public final void m27902o1(String url) {
        BrowserWebView browserWebView;
        String strM9021Q0;
        String strM9049e1;
        ConstructIEII constructIEIIM28072F = getSearch();
        if (constructIEIIM28072F == null || (browserWebView = this.browser) == null) {
            return;
        }
        String trimmedText = constructIEIIM28072F.getTrimmedText();
        String url2 = browserWebView.getUrl();
        if (Intrinsics3.m34262b(trimmedText, url2 != null ? Strings2.m9021Q0(url2, "://", null, 2, null) : null) || url == null || (strM9021Q0 = Strings2.m9021Q0(url, "://", null, 2, null)) == null || (strM9049e1 = Strings2.m9049e1(strM9021Q0, JsonPointer.SEPARATOR)) == null) {
            return;
        }
        m27863F1(constructIEIIM28072F, strM9049e1);
        TextView textView = this.collapsedSearch;
        if (textView != null) {
            m27862E1(textView, url);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28272W1, container, false);
    }

    @Override // p329f2.BrowserSearchClearableFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        m28075I().m23558X(this.sessionId);
        ImageView imageView = this.searchStartIcon;
        AnimationView animationView = imageView instanceof AnimationView ? (AnimationView) imageView : null;
        if (animationView != null) {
            m27878Q0(animationView);
            animationView.setOnClickListener(null);
        }
        ConstructIEII constructIEIIM28072F = getSearch();
        View viewFindViewById = constructIEIIM28072F != null ? constructIEIIM28072F.findViewById(C7990f.f27633G6) : null;
        AnimationView animationView2 = viewFindViewById instanceof AnimationView ? (AnimationView) viewFindViewById : null;
        if (animationView2 != null) {
            m27878Q0(animationView2);
            animationView2.setOnClickListener(null);
        }
        ConstructIEII constructIEIIM28072F2 = getSearch();
        View viewFindViewById2 = constructIEIIM28072F2 != null ? constructIEIIM28072F2.findViewById(C7990f.f28061t3) : null;
        AnimationView animationView3 = viewFindViewById2 instanceof AnimationView ? (AnimationView) viewFindViewById2 : null;
        if (animationView3 != null) {
            m27878Q0(animationView3);
            animationView3.setOnClickListener(null);
        }
        m28077M(null);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        ConstructEditText editTextView;
        Editable text;
        String string;
        Intrinsics3.m34267g(outState, "outState");
        super.onSaveInstanceState(outState);
        BrowserWebView browserWebView = this.browser;
        String str = null;
        outState.putString("LAST_OPENED_URL", browserWebView != null ? browserWebView.getUrl() : null);
        ConstructIEII constructIEIIM28072F = getSearch();
        if (constructIEIIM28072F != null && (editTextView = constructIEIIM28072F.getEditTextView()) != null && (text = editTextView.getText()) != null && (string = text.toString()) != null) {
            StateBox<ConstructIEII, g> stateBox = this.stateBox;
            if ((stateBox != null ? (g) stateBox.m6854b() : null) == g.SearchWithoutSuggestions) {
                str = string;
            } else {
                StateBox<ConstructIEII, g> stateBox2 = this.stateBox;
                if ((stateBox2 != null ? (g) stateBox2.m6854b() : null) == g.SearchWithSuggestions) {
                    str = string;
                }
            }
        }
        outState.putString("SAVED_SEARCH_INPUT", str);
        BrowserWebView browserWebView2 = this.browser;
        if (browserWebView2 != null) {
            browserWebView2.saveState(outState);
        }
        byte[] byteArray = outState.getByteArray("WEBVIEW_CHROMIUM_STATE");
        if (byteArray == null || byteArray.length <= 102400) {
            return;
        }
        outState.remove("WEBVIEW_CHROMIUM_STATE");
    }

    /* JADX WARN: Code duplicated, block: B:65:0x02c7  */
    @Override // p255Z4.NavigationTelemetryTrackingFragment, androidx.fragment.app.Fragment
    @SuppressLint({"ClickableViewAccessibility"})
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String string;
        final ImageView imageView;
        final ImageView imageView2;
        Unit unit;
        ConstructEditText editTextView;
        ConstructEditText editTextView2;
        CoordinatorLayout.Behavior behavior;
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        String string2 = arguments != null ? arguments.getString("SESSION_ID") : null;
        if (string2 == null) {
            FragmentExtensions.m23993b(this, false, null, 3, null);
            return;
        }
        this.sessionId = string2;
        if (savedInstanceState == null || (string = savedInstanceState.getString("LAST_OPENED_URL")) == null) {
            Bundle arguments2 = getArguments();
            string = arguments2 != null ? arguments2.getString("INITIAL_INPUT") : null;
        }
        if (string == null) {
            FragmentExtensions.m23993b(this, false, null, 3, null);
            return;
        }
        this.initialInput = string;
        final BrowserWebView browserWebView = (BrowserWebView) view.findViewById(C7990f.f28114y1);
        this.browser = browserWebView;
        ViewGroup.LayoutParams layoutParams = browserWebView.getLayoutParams();
        CoordinatorLayout.LayoutParams layoutParams2 = layoutParams instanceof CoordinatorLayout.LayoutParams ? (CoordinatorLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null && (behavior = layoutParams2.getBehavior()) != null) {
            BottomAppBarBehavior bottomAppBarBehavior = behavior instanceof BottomAppBarBehavior ? (BottomAppBarBehavior) behavior : null;
            if (bottomAppBarBehavior != null) {
                bottomAppBarBehavior.m23389a(C7990f.f27599D5);
            }
        }
        final ConstructIEII constructIEII = (ConstructIEII) view.findViewById(C7990f.f28132z8);
        m28078N(constructIEII);
        final TextView textView = (TextView) view.findViewById(C7990f.f27961k2);
        this.collapsedSearch = textView;
        final CollapsingView collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        this.collapsingView = collapsingView;
        Toolbar toolbar = (Toolbar) view.findViewById(C7990f.f27570A9);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(C7990f.f28054s7);
        LinearProgressIndicator linearProgressIndicator = (LinearProgressIndicator) view.findViewById(C7990f.f28120y7);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27569A8);
        ViewGroup viewGroup2 = (ViewGroup) view.findViewById(C7990f.f27690L8);
        ImageView imageView3 = (ImageView) viewGroup2.findViewById(C7990f.f27873c2);
        ImageView imageView4 = (ImageView) viewGroup2.findViewById(C7990f.f27982m1);
        ImageView imageView5 = (ImageView) viewGroup2.findViewById(C7990f.f27806W3);
        final ImageView imageView6 = (ImageView) viewGroup2.findViewById(C7990f.f27832Y7);
        ImageView imageView7 = (ImageView) viewGroup2.findViewById(C7990f.f28034q9);
        this.tabs = imageView7;
        this.fullscreenContainer = (FrameLayout) view.findViewById(C7990f.f27599D5);
        browserWebView.m23396d(new C11886a());
        browserWebView.setOnTouchListener(this.longClickByPointListener);
        browserWebView.setOnLongClickListener(this.longClickByPointListener);
        if (constructIEII != null) {
            ConstructIEIIExtensions.m3746a(constructIEII, new n(constructIEII, this));
        }
        if (constructIEII != null) {
            constructIEII.mo23417k(this.searchListener);
        }
        if (constructIEII != null && (editTextView2 = constructIEII.getEditTextView()) != null) {
            editTextView2.setSelectAllOnFocus(true);
        }
        if (constructIEII == null || (editTextView = constructIEII.getEditTextView()) == null) {
            imageView = imageView5;
            imageView2 = imageView4;
        } else {
            imageView = imageView5;
            imageView2 = imageView4;
            editTextView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: f2.z
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z9) {
                    TabFragment.m27847t1(browserWebView, this, constructIEII, textView, imageView2, imageView, imageView6, view2, z9);
                }
            });
        }
        this.searchStartIcon = (ImageView) view.findViewById(C7990f.f27800V8);
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: f2.C
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TabFragment.m27849u1(constructIEII, this, view2);
            }
        });
        imageView7.setOnClickListener(new View.OnClickListener() { // from class: f2.D
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TabFragment.m27851v1(this.f31345e, view2);
            }
        });
        ImageView imageView8 = imageView2;
        imageView8.setOnClickListener(new View.OnClickListener() { // from class: f2.E
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TabFragment.m27841q1(browserWebView, this, view2);
            }
        });
        final ImageView imageView9 = imageView;
        imageView9.setOnClickListener(new View.OnClickListener() { // from class: f2.F
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TabFragment.m27843r1(browserWebView, imageView9, view2);
            }
        });
        textView.setOnClickListener(new View.OnClickListener() { // from class: f2.G
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TabFragment.m27845s1(collapsingView, view2);
            }
        });
        collapsingView.m24224j(new o(collapsingView, toolbar));
        CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
        collapsingView.m24223i(MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, CollectionsJVM.m28616e(Integer.valueOf(C7990f.f27961k2)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f27690L8), Integer.valueOf(C7990f.f28132z8), Integer.valueOf(C7990f.f28120y7), Integer.valueOf(C7990f.f27698M5), Integer.valueOf(C7990f.f27895e2), Integer.valueOf(C7990f.f27982m1), Integer.valueOf(C7990f.f28004o1), Integer.valueOf(C7990f.f27806W3), Integer.valueOf(C7990f.f27817X3), Integer.valueOf(C7990f.f27832Y7), Integer.valueOf(C7990f.f27843Z7), Integer.valueOf(C7990f.f28034q9)))));
        Intrinsics3.m34264d(viewGroup2);
        Intrinsics3.m34264d(viewGroup);
        Intrinsics3.m34264d(recyclerView);
        Intrinsics3.m34264d(linearProgressIndicator);
        Intrinsics3.m34264d(imageView3);
        Intrinsics3.m34264d(imageView6);
        Intrinsics3.m34264d(imageView8);
        Intrinsics3.m34264d(imageView9);
        m27871L1(viewGroup2, viewGroup, recyclerView, linearProgressIndicator, imageView3, imageView6, imageView8, imageView9);
        String str = this.sessionId;
        Intrinsics3.m34264d(browserWebView);
        Intrinsics3.m34264d(imageView7);
        m27903p1(str, browserWebView, linearProgressIndicator, recyclerView, imageView7);
        m28080Q(view);
        FragmentExtensions.m23997f(this);
        if (savedInstanceState != null) {
            String string3 = savedInstanceState.getString("SAVED_SEARCH_INPUT");
            browserWebView.restoreState(savedInstanceState);
            String string4 = savedInstanceState.getString("LAST_OPENED_URL");
            if (string4 == null) {
                string4 = this.initialInput;
            } else {
                Intrinsics3.m34264d(string4);
            }
            this.initialInput = string4;
            if (string3 == null || string3.length() == 0) {
                if (m28075I().m23590n0(this.sessionId) != null) {
                    m28075I().m23565a1(this.sessionId);
                    m28075I().m23587l1(this.sessionId, this.browserDialogListener, this);
                    unit = Unit.f31232a;
                } else {
                    m28075I().m23553U0(this.sessionId, this.initialInput, this.browserDialogListener, this);
                    unit = Unit.f31232a;
                }
            } else if (constructIEII != null) {
                ListenerExtensions.m13000b(constructIEII, new p(constructIEII, this, string3));
                unit = Unit.f31232a;
            } else {
                unit = null;
            }
        } else {
            unit = null;
        }
        if (unit == null) {
            m28075I().m23553U0(this.sessionId, this.initialInput, this.browserDialogListener, this);
        }
        m27811M1();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle savedInstanceState) {
        super.onViewStateRestored(savedInstanceState);
        if (savedInstanceState != null) {
            BrowserWebView browserWebView = this.browser;
            if (browserWebView != null) {
                browserWebView.restoreState(savedInstanceState);
            }
            String string = savedInstanceState.getString("LAST_OPENED_URL");
            if (string == null) {
                string = this.initialInput;
            } else {
                Intrinsics3.m34264d(string);
            }
            this.initialInput = string;
        }
    }

    /* JADX INFO: renamed from: p1 */
    public final void m27903p1(String sessionId, BrowserWebView browser, LinearProgressIndicator progressBar, RecyclerView searchRecycler, ImageView tabs) {
        BrowserViewModel browserViewModelM28075I = m28075I();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        browserViewModelM28075I.m23534D0(sessionId, viewLifecycleOwner, new j(browser, tabs, progressBar, searchRecycler));
    }

    @Override // p255Z4.NavigationFragment
    /* JADX INFO: renamed from: v */
    public boolean mo14048v() {
        ConstructEditText editTextView;
        ConstructIEII constructIEIIM28072F;
        ConstructEditText editTextView2;
        String url;
        StateBox<ConstructIEII, g> stateBox = this.stateBox;
        Object obj = null;
        g gVar = stateBox != null ? (g) stateBox.m6854b() : null;
        int i10 = gVar == null ? -1 : h.f31406a[gVar.ordinal()];
        if (i10 == -1) {
            m28075I().m23566b0(this.sessionId, m27900m1());
        } else if (i10 == 1 || i10 == 2) {
            ConstructIEII constructIEIIM28072F2 = getSearch();
            if (constructIEIIM28072F2 != null && (editTextView = constructIEIIM28072F2.getEditTextView()) != null && editTextView.hasFocus() && (constructIEIIM28072F = getSearch()) != null && (editTextView2 = constructIEIIM28072F.getEditTextView()) != null) {
                editTextView2.clearFocus();
            }
            BrowserWebView browserWebView = this.browser;
            if (browserWebView != null && browserWebView.canGoBack()) {
                BrowserWebView browserWebView2 = this.browser;
                if (browserWebView2 != null) {
                    browserWebView2.goBack();
                }
                return true;
            }
            m mVar = new m();
            BrowserWebView browserWebView3 = this.browser;
            if (browserWebView3 != null) {
                browserWebView3.m23398g(new k(mVar), new l(mVar));
                obj = Unit.f31232a;
            }
            if (obj == null) {
                mVar.invoke();
            }
        } else if (i10 == 3 || i10 == 4) {
            BrowserWebView browserWebView4 = this.browser;
            if ((browserWebView4 != null ? browserWebView4.getUrl() : null) != null) {
                BrowserWebView browserWebView5 = this.browser;
                if (browserWebView5 != null && (url = browserWebView5.getUrl()) != null) {
                    ConstructIEII constructIEIIM28072F3 = getSearch();
                    if (constructIEIIM28072F3 != null) {
                        m27863F1(constructIEIIM28072F3, url);
                    }
                    TextView textView = this.collapsedSearch;
                    if (textView != null) {
                        m27862E1(textView, url);
                    }
                }
                m28075I().m23548S(this.sessionId);
            } else {
                m28075I().m23566b0(this.sessionId, m27900m1());
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: w1 */
    public final void m27904w1() {
        BrowserWebView browserWebView = this.browser;
        if (browserWebView != null) {
            browserWebView.onPause();
        }
    }

    /* JADX INFO: renamed from: x1 */
    public void m27905x1(String input) {
        m28075I().m23559X0(this.sessionId, input);
    }

    /* JADX INFO: renamed from: y1 */
    public final void m27906y1() {
        ImageView imageView = this.tabs;
        if (imageView != null) {
            imageView.setImageResource(m28074H(m28075I().m23592o0()));
        }
    }

    @Override // p329f2.BrowserSearchClearableFragment
    /* JADX INFO: renamed from: z */
    public void mo27907z(BrowserSearchClearableFragment.a cancelSearchStrategy) {
        Intrinsics3.m34267g(cancelSearchStrategy, "cancelSearchStrategy");
        int i10 = h.f31407b[cancelSearchStrategy.ordinal()];
        if (i10 == 1) {
            m27876P0();
            return;
        }
        if (i10 != 2) {
            return;
        }
        ConstructIEII constructIEIIM28072F = getSearch();
        Editable text = constructIEIIM28072F != null ? constructIEIIM28072F.getText() : null;
        if (text == null || StringsJVM.m8997y(text)) {
            m27876P0();
            return;
        }
        ConstructIEII constructIEIIM28072F2 = getSearch();
        if (constructIEIIM28072F2 != null) {
            constructIEIIM28072F2.setText("");
        }
    }

    /* JADX INFO: renamed from: f2.L$e */
    /* JADX INFO: compiled from: TabFragment.kt */
    @Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u000e\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u0019\u0010\u0010\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0019\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m34209d2 = {"Lf2/L$e;", "Landroid/text/TextWatcher;", "<init>", "(Lf2/L;)V", "", "s", "", "start", "count", "after", "Le7/E;", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "", "e", "Ljava/lang/String;", "getCurrentText", "()Ljava/lang/String;", "a", "(Ljava/lang/String;)V", "currentText", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class e implements TextWatcher {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public String currentText;

        /* JADX INFO: renamed from: f2.L$e$a */
        /* JADX INFO: compiled from: TabFragment.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f31405a;

            static {
                int[] iArr = new int[g.values().length];
                try {
                    iArr[g.SearchWithoutSuggestions.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[g.SearchWithSuggestions.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f31405a = iArr;
            }
        }

        public e() {
        }

        /* JADX INFO: renamed from: a */
        public final void m27926a(String str) {
            this.currentText = str;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
            ConstructIEII constructIEIIM28072F;
            String string = s10 != null ? s10.toString() : null;
            TextView textView = TabFragment.this.collapsedSearch;
            if (textView != null) {
                TabFragment.this.m27862E1(textView, string);
            }
            TabFragment tabFragment = TabFragment.this;
            ConstructIEII constructIEIIM28072F2 = tabFragment.getSearch();
            FragmentExtensions.m24000i(tabFragment, constructIEIIM28072F2 != null ? constructIEIIM28072F2.getEditTextView() : null);
            StateBox stateBox = TabFragment.this.stateBox;
            g gVar = stateBox != null ? (g) stateBox.m6854b() : null;
            int i10 = gVar == null ? -1 : a.f31405a[gVar.ordinal()];
            if ((i10 == 1 || i10 == 2) && (constructIEIIM28072F = TabFragment.this.getSearch()) != null) {
                TabFragment.this.m28076L(constructIEIIM28072F);
            }
            String str = this.currentText;
            if ((str == null || str.length() == 0) && (string == null || string.length() == 0)) {
                this.currentText = null;
                TabFragment.this.m28075I().m23548S(TabFragment.this.getSessionId());
            } else {
                this.currentText = string;
                TabFragment.this.m27905x1(string);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s10, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s10, int start, int before, int count) {
        }
    }
}
