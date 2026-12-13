package com.adguard.mobile.multikit.common.p274ui.view.p277tv;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.StringRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewGroup2;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p274ui.view.p277tv.TvNavigationDrawerView;
import com.google.android.material.navigation.NavigationView;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p003A2.MapExtensions;
import p012B2.ResourceExtensions;
import p070H6._Ranges;
import p188U7.Sequence2;
import p188U7._Sequences;
import p344j4.StartImage;
import p362l2.C6505e;
import p362l2.C6506f;
import p362l2.C6509i;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6._Collections;
import p434s4.TvNavigationTopViewItem;
import p434s4.TvNavigationViewItem;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: TvNavigationDrawerView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b)\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u008b\u0001B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJI\u0010\u0018\u001a\u00020\r2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00102\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\rH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\rH\u0016¢\u0006\u0004\b\"\u0010!J#\u0010$\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010\u00052\b\b\u0001\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\rH\u0002¢\u0006\u0004\b&\u0010!J)\u0010'\u001a\u00020\r2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b'\u0010(J=\u0010-\u001a\u00020\r2\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010+\u001a\u0004\u0018\u00010*2\b\u0010,\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b-\u0010.J#\u00102\u001a\u0004\u0018\u00010/2\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u00101\u001a\u00020\u001dH\u0002¢\u0006\u0004\b2\u00103J\u0019\u00106\u001a\u00020\r2\b\u00105\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0004\b6\u00107J5\u0010<\u001a\u00020\r2\u0006\u00108\u001a\u0002042\b\b\u0001\u00109\u001a\u00020\u00072\b\b\u0001\u0010:\u001a\u00020\u00072\b\b\u0001\u0010;\u001a\u00020\u0007H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\rH\u0002¢\u0006\u0004\b>\u0010!J\u000f\u0010?\u001a\u00020\rH\u0002¢\u0006\u0004\b?\u0010!J\u0017\u0010A\u001a\u00020\r2\u0006\u0010@\u001a\u00020/H\u0002¢\u0006\u0004\bA\u0010BJ7\u0010G\u001a\u0002042\b\b\u0001\u0010C\u001a\u00020\u00072\b\b\u0001\u0010D\u001a\u00020\u00072\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\r0EH\u0002¢\u0006\u0004\bG\u0010HJ9\u0010L\u001a\u0002042\b\b\u0001\u0010C\u001a\u00020\u00072\n\b\u0001\u0010I\u001a\u0004\u0018\u00010\u00072\b\u0010K\u001a\u0004\u0018\u00010J2\b\b\u0001\u0010D\u001a\u00020\u0007H\u0002¢\u0006\u0004\bL\u0010MJA\u0010R\u001a\u00020Q2\b\b\u0001\u0010D\u001a\u00020\u00072\b\b\u0001\u0010N\u001a\u00020\u00072\b\b\u0001\u0010O\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\b\u0001\u0010P\u001a\u00020\u0007H\u0002¢\u0006\u0004\bR\u0010SR\u0018\u0010V\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010X\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010UR\u0018\u0010Z\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010UR\u0018\u0010\\\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010UR\u0018\u0010^\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010UR\u0018\u0010`\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010UR8\u0010g\u001a\u001e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020b0aj\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020b`c8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bd\u0010e\u0012\u0004\bf\u0010!R\u0018\u0010j\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010l\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bk\u0010'R\u0016\u0010n\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bm\u0010'R\u0016\u0010p\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bo\u0010'R\u0016\u0010r\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bq\u0010'R\u0016\u0010t\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bs\u0010'R\u0016\u0010v\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bu\u0010'R\u0016\u0010x\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bw\u0010'R\u0016\u0010z\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\by\u0010'R\u0016\u0010|\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b{\u0010'R\u0016\u0010~\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b}\u0010'R\u0016\u0010\u007f\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b>\u0010'R\u0017\u0010\u0080\u0001\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bR\u0010'R\u0018\u0010\u0082\u0001\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010'R\u0016\u00109\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010'R\u0018\u0010\u0084\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010'R\u0017\u0010:\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010'R\u0017\u0010\u0086\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010'R\u0017\u0010\u0087\u0001\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b$\u0010'R\u0017\u0010\u0088\u0001\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b-\u0010'R\u0017\u0010\u0089\u0001\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b'\u0010'R\u0017\u0010\u008a\u0001\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b?\u0010'¨\u0006\u008c\u0001"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;", "Lcom/google/android/material/navigation/NavigationView;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroidx/navigation/NavController;", "controller", "Lm6/E;", "setupWithNavController", "(Landroidx/navigation/NavController;)V", "", "Ls4/e;", "topMenuItems", "Ls4/f;", "middleMenuItems", "bottomMenuItems", "Landroidx/drawerlayout/widget/DrawerLayout;", "navDrawer", "Q", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Landroidx/drawerlayout/widget/DrawerLayout;)V", "keyCode", "Landroid/view/KeyEvent;", NotificationCompat.CATEGORY_EVENT, "", "N", "(ILandroid/view/KeyEvent;Landroidx/drawerlayout/widget/DrawerLayout;)Z", "O", "()V", "P", "set", "G", "(Landroid/util/AttributeSet;I)V", "K", "I", "(Ljava/util/List;Landroidx/drawerlayout/widget/DrawerLayout;)V", "itemList", "Landroid/widget/LinearLayout;", "menu", "sideBar", "H", "(Ljava/util/List;Landroidx/drawerlayout/widget/DrawerLayout;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;)V", "Landroid/view/View;", "currentView", "moveDown", "M", "(Landroid/view/View;Z)Landroid/view/View;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "newItem", "T", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V", "view", "menuItemBackground", "sideBarItemBackground", "sideBarIconColorFilter", "S", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;III)V", "z", "J", "rootView", "L", "(Landroid/view/View;)V", "title", "menuIcon", "Lkotlin/Function1;", "payload", "C", "(IILkotlin/jvm/functions/Function1;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "summary", "", NotificationCompat.CATEGORY_EMAIL, "F", "(ILjava/lang/Integer;Ljava/lang/String;I)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "marginVertical", "marginHorizontal", "iconSize", "Landroid/widget/FrameLayout;", "A", "(IIILandroidx/drawerlayout/widget/DrawerLayout;I)Landroid/widget/FrameLayout;", "e", "Landroid/widget/LinearLayout;", "topMenu", IntegerTokenConverter.CONVERTER_KEY, "middleMenu", "j", "bottomMenu", "k", "topSideBar", "l", "middleSideBar", "m", "bottomSideBar", "Ljava/util/LinkedHashMap;", "Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView$a;", "Lkotlin/collections/LinkedHashMap;", "n", "Ljava/util/LinkedHashMap;", "getMenuItemMap$annotations", "menuItemMap", "o", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "selectedMenuItem", "p", "sideBarItemVerticalMargin", "q", "sideBarIconVerticalMargin", "r", "sideBarIconHorizontalMargin", "s", "topSideBarIconVerticalMargin", "t", "topSideBarIconHorizontalMargin", "u", "sideBarIconVerticalPadding", "v", "sideBarIconHorizontalPadding", "w", "sideBarIconSize", "x", "topSideBarIconSize", "y", "sideBarPaddingTop", "sideBarPaddingBottom", "sideBarPaddingStart", "B", "sideBarPaddingEnd", "D", "menuItemSelectedBackground", "E", "sideBarItemSelectedBackground", "itemLayout", "topItemLayout", "selectedIconColor", "topSideBarSummaryColor", "a", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvNavigationDrawerView extends NavigationView {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @DimenRes
    public int sideBarPaddingStart;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @DimenRes
    public int sideBarPaddingEnd;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public int menuItemBackground;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public int menuItemSelectedBackground;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public int sideBarItemBackground;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public int sideBarItemSelectedBackground;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @LayoutRes
    public int itemLayout;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @LayoutRes
    public int topItemLayout;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @ColorInt
    public int selectedIconColor;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @ColorRes
    public int topSideBarSummaryColor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public LinearLayout topMenu;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public LinearLayout middleMenu;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public LinearLayout bottomMenu;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public LinearLayout topSideBar;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public LinearLayout middleSideBar;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public LinearLayout bottomSideBar;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public LinkedHashMap<ConstructITI, NavMenuItem> menuItemMap;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public ConstructITI selectedMenuItem;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @DimenRes
    public int sideBarItemVerticalMargin;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @DimenRes
    public int sideBarIconVerticalMargin;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @DimenRes
    public int sideBarIconHorizontalMargin;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @DimenRes
    public int topSideBarIconVerticalMargin;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @DimenRes
    public int topSideBarIconHorizontalMargin;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @DimenRes
    public int sideBarIconVerticalPadding;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @DimenRes
    public int sideBarIconHorizontalPadding;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @DimenRes
    public int sideBarIconSize;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    @DimenRes
    public int topSideBarIconSize;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    @DimenRes
    public int sideBarPaddingTop;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    @DimenRes
    public int sideBarPaddingBottom;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a, reason: from toString */
    /* JADX INFO: compiled from: TvNavigationDrawerView.kt */
    @Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0082\b\u0018\u00002\u00020\u0001B-\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0014\u0010\u001c¨\u0006\u001d"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView$a;", "", "Lkotlin/Function1;", "Landroid/view/View;", "Lm6/E;", "payload", "sideBarView", "", "destination", "<init>", "(Lkotlin/jvm/functions/Function1;Landroid/view/View;Ljava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lkotlin/jvm/functions/Function1;", "b", "()Lkotlin/jvm/functions/Function1;", "Landroid/view/View;", "c", "()Landroid/view/View;", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class NavMenuItem {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final Function1<View, Unit> payload;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final View sideBarView;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final Integer destination;

        /* JADX WARN: Multi-variable type inference failed */
        public NavMenuItem(Function1<? super View, Unit> payload, View sideBarView, Integer num) {
            Intrinsics.m19859f(payload, "payload");
            Intrinsics.m19859f(sideBarView, "sideBarView");
            this.payload = payload;
            this.sideBarView = sideBarView;
            this.destination = num;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Integer getDestination() {
            return this.destination;
        }

        /* JADX INFO: renamed from: b */
        public final Function1<View, Unit> m12427b() {
            return this.payload;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final View getSideBarView() {
            return this.sideBarView;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavMenuItem)) {
                return false;
            }
            NavMenuItem navMenuItem = (NavMenuItem) other;
            return Intrinsics.m19854a(this.payload, navMenuItem.payload) && Intrinsics.m19854a(this.sideBarView, navMenuItem.sideBarView) && Intrinsics.m19854a(this.destination, navMenuItem.destination);
        }

        public int hashCode() {
            int iHashCode = ((this.payload.hashCode() * 31) + this.sideBarView.hashCode()) * 31;
            Integer num = this.destination;
            return iHashCode + (num == null ? 0 : num.hashCode());
        }

        public String toString() {
            return "NavMenuItem(payload=" + this.payload + ", sideBarView=" + this.sideBarView + ", destination=" + this.destination + ")";
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$b */
    /* JADX INFO: compiled from: TvNavigationDrawerView.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/res/TypedArray;", "Lm6/E;", "a", "(Landroid/content/res/TypedArray;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4449b extends Lambda implements Function1<TypedArray, Unit> {
        public C4449b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m12429a(TypedArray useStyledAttributes) {
            Intrinsics.m19859f(useStyledAttributes, "$this$useStyledAttributes");
            TvNavigationDrawerView.this.sideBarItemVerticalMargin = useStyledAttributes.getResourceId(C6509i.f17442p6, 0);
            TvNavigationDrawerView.this.sideBarIconVerticalMargin = useStyledAttributes.getResourceId(C6509i.f17402k6, 0);
            TvNavigationDrawerView.this.sideBarIconHorizontalMargin = useStyledAttributes.getResourceId(C6509i.f17378h6, 0);
            TvNavigationDrawerView.this.topSideBarIconVerticalMargin = useStyledAttributes.getResourceId(C6509i.f17506x6, 0);
            TvNavigationDrawerView.this.topSideBarIconHorizontalMargin = useStyledAttributes.getResourceId(C6509i.f17490v6, 0);
            TvNavigationDrawerView.this.sideBarIconVerticalPadding = useStyledAttributes.getResourceId(C6509i.f17410l6, 0);
            TvNavigationDrawerView.this.sideBarIconHorizontalPadding = useStyledAttributes.getResourceId(C6509i.f17386i6, 0);
            TvNavigationDrawerView.this.sideBarIconSize = useStyledAttributes.getResourceId(C6509i.f17394j6, 0);
            TvNavigationDrawerView.this.topSideBarIconSize = useStyledAttributes.getResourceId(C6509i.f17498w6, 0);
            TvNavigationDrawerView.this.menuItemBackground = useStyledAttributes.getResourceId(C6509i.f17354e6, 0);
            TvNavigationDrawerView.this.menuItemSelectedBackground = useStyledAttributes.getResourceId(C6509i.f17362f6, 0);
            TvNavigationDrawerView.this.sideBarItemBackground = useStyledAttributes.getResourceId(C6509i.f17418m6, 0);
            TvNavigationDrawerView.this.sideBarItemSelectedBackground = useStyledAttributes.getResourceId(C6509i.f17434o6, 0);
            TvNavigationDrawerView.this.sideBarPaddingTop = useStyledAttributes.getResourceId(C6509i.f17474t6, 0);
            TvNavigationDrawerView.this.sideBarPaddingBottom = useStyledAttributes.getResourceId(C6509i.f17450q6, 0);
            TvNavigationDrawerView.this.sideBarPaddingStart = useStyledAttributes.getResourceId(C6509i.f17466s6, 0);
            TvNavigationDrawerView.this.sideBarPaddingEnd = useStyledAttributes.getResourceId(C6509i.f17458r6, 0);
            TvNavigationDrawerView.this.itemLayout = useStyledAttributes.getResourceId(C6509i.f17426n6, 0);
            TvNavigationDrawerView.this.topItemLayout = useStyledAttributes.getResourceId(C6509i.f17482u6, 0);
            TvNavigationDrawerView.this.selectedIconColor = useStyledAttributes.getColor(C6509i.f17370g6, 0);
            TvNavigationDrawerView.this.topSideBarSummaryColor = useStyledAttributes.getResourceId(C6509i.f17514y6, 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TypedArray typedArray) {
            m12429a(typedArray);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$c */
    /* JADX INFO: compiled from: TvNavigationDrawerView.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroid/view/View;", "it", "Lm6/E;", "a", "(Landroid/view/View;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4450c extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ TvNavigationViewItem f11224e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DrawerLayout f11225i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4450c(TvNavigationViewItem tvNavigationViewItem, DrawerLayout drawerLayout) {
            super(1);
            this.f11224e = tvNavigationViewItem;
            this.f11225i = drawerLayout;
        }

        /* JADX INFO: renamed from: a */
        public final void m12430a(View it) {
            Intrinsics.m19859f(it, "it");
            this.f11224e.m23877c().invoke(it);
            DrawerLayout drawerLayout = this.f11225i;
            if (drawerLayout != null) {
                drawerLayout.closeDrawer(GravityCompat.START);
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m12430a(view);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$d */
    /* JADX INFO: compiled from: TvNavigationDrawerView.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "<anonymous parameter 0>", "Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView$a;", "value", "", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView$a;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4451d extends Lambda implements Function2<ConstructITI, NavMenuItem, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ NavDestination f11226e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4451d(NavDestination navDestination) {
            super(2);
            this.f11226e = navDestination;
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean mo26418invoke(ConstructITI constructITI, NavMenuItem value) {
            Intrinsics.m19859f(constructITI, "<anonymous parameter 0>");
            Intrinsics.m19859f(value, "value");
            Integer destination = value.getDestination();
            return Boolean.valueOf(destination != null && destination.intValue() == this.f11226e.getId());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TvNavigationDrawerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.m19859f(context, "context");
    }

    /* JADX INFO: renamed from: B */
    public static final void m12380B(DrawerLayout drawerLayout, View view) {
        if (drawerLayout != null) {
            drawerLayout.openDrawer(GravityCompat.START);
        }
    }

    /* JADX INFO: renamed from: D */
    public static final void m12381D(Function1 payload, TvNavigationDrawerView this$0, ConstructITI this_apply, View view) {
        Intrinsics.m19859f(payload, "$payload");
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(this_apply, "$this_apply");
        Intrinsics.m19856c(view);
        payload.invoke(view);
        this$0.m12424T(this_apply);
    }

    /* JADX INFO: renamed from: E */
    public static final void m12382E(ConstructITI this_apply, TvNavigationDrawerView this$0, View view, boolean z9) {
        Intrinsics.m19859f(this_apply, "$this_apply");
        Intrinsics.m19859f(this$0, "this$0");
        if (z9) {
            this_apply.setBackgroundResource(this$0.menuItemBackground);
        } else if (Intrinsics.m19854a(this$0.selectedMenuItem, this_apply)) {
            this_apply.setBackgroundResource(this$0.menuItemSelectedBackground);
        }
    }

    /* JADX INFO: renamed from: R */
    public static final void m12383R(TvNavigationDrawerView this$0, NavController navController, NavDestination destination, Bundle bundle) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(navController, "<anonymous parameter 0>");
        Intrinsics.m19859f(destination, "destination");
        Map.Entry entryM97a = MapExtensions.m97a(this$0.menuItemMap, new C4451d(destination));
        this$0.m12424T(entryM97a != null ? (ConstructITI) entryM97a.getKey() : null);
    }

    /* JADX INFO: renamed from: A */
    public final FrameLayout m12409A(@DrawableRes int menuIcon, @DimenRes int marginVertical, @DimenRes int marginHorizontal, final DrawerLayout navDrawer, @DimenRes int iconSize) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        int dimensionPixelSize = frameLayout.getContext().getResources().getDimensionPixelSize(this.sideBarIconVerticalPadding);
        int dimensionPixelSize2 = frameLayout.getContext().getResources().getDimensionPixelSize(this.sideBarIconHorizontalPadding);
        frameLayout.setPadding(dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize);
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(menuIcon);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: s4.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TvNavigationDrawerView.m12380B(navDrawer, view);
            }
        });
        imageView.setFocusable(false);
        imageView.setFocusableInTouchMode(false);
        int dimensionPixelSize3 = imageView.getContext().getResources().getDimensionPixelSize(iconSize);
        int dimensionPixelSize4 = imageView.getContext().getResources().getDimensionPixelSize(marginVertical);
        int dimensionPixelSize5 = imageView.getContext().getResources().getDimensionPixelSize(marginHorizontal);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dimensionPixelSize3, dimensionPixelSize3);
        layoutParams.setMargins(dimensionPixelSize5, dimensionPixelSize4, dimensionPixelSize5, dimensionPixelSize4);
        frameLayout.addView(imageView, layoutParams);
        return frameLayout;
    }

    /* JADX INFO: renamed from: C */
    public final ConstructITI m12410C(@StringRes int title, @DrawableRes int menuIcon, final Function1<? super View, Unit> payload) {
        View viewInflate;
        Integer numValueOf = Integer.valueOf(this.itemLayout);
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            viewInflate = LayoutInflater.from(getContext()).inflate(numValueOf.intValue(), (ViewGroup) null);
        } else {
            viewInflate = null;
        }
        final ConstructITI constructITI = viewInflate instanceof ConstructITI ? (ConstructITI) viewInflate : null;
        if (constructITI == null) {
            Context context = getContext();
            Intrinsics.m19858e(context, "getContext(...)");
            constructITI = new ConstructITI(context, null, 0, 0, 14, null);
        }
        StartImage.a.m18844a(constructITI, menuIcon, false, 2, null);
        constructITI.setMiddleTitleSingleLine(false);
        constructITI.setMiddleTitleMaxLines(2);
        constructITI.setMiddleTitle(title);
        constructITI.setBackgroundResource(this.menuItemBackground);
        constructITI.setFocusable(true);
        constructITI.setFocusableInTouchMode(true);
        constructITI.setStateListAnimator(null);
        constructITI.setOnClickListener(new View.OnClickListener() { // from class: s4.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TvNavigationDrawerView.m12381D(payload, this, constructITI, view);
            }
        });
        constructITI.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: s4.d
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z9) {
                TvNavigationDrawerView.m12382E(constructITI, this, view, z9);
            }
        });
        return constructITI;
    }

    /* JADX INFO: renamed from: F */
    public final ConstructITI m12411F(@StringRes int title, @StringRes Integer summary, String email, @DrawableRes int menuIcon) {
        View viewInflate;
        Integer numValueOf = Integer.valueOf(this.topItemLayout);
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            viewInflate = LayoutInflater.from(getContext()).inflate(numValueOf.intValue(), (ViewGroup) null);
        } else {
            viewInflate = null;
        }
        ConstructITI constructITI = viewInflate instanceof ConstructITI ? (ConstructITI) viewInflate : null;
        if (constructITI == null) {
            Context context = getContext();
            Intrinsics.m19858e(context, "getContext(...)");
            constructITI = new ConstructITI(context, null, 0, 0, 14, null);
        }
        StartImage.a.m18844a(constructITI, menuIcon, false, 2, null);
        constructITI.setMiddleTitle(title);
        if (this.topSideBarIconSize != 0) {
            constructITI.setStartIconSize(constructITI.getContext().getResources().getDimensionPixelSize(this.topSideBarIconSize));
        }
        int i9 = this.topSideBarSummaryColor;
        if (i9 != 0) {
            constructITI.setMiddleSummaryColor(i9);
        }
        if (email != null && email.length() > 0) {
            constructITI.setMiddleSummary(email);
        } else if (summary != null) {
            constructITI.setMiddleSummary(constructITI.getContext().getString(summary.intValue()));
        }
        constructITI.setBackgroundResource(this.menuItemBackground);
        constructITI.setFocusable(false);
        constructITI.setFocusableInTouchMode(false);
        return constructITI;
    }

    /* JADX INFO: renamed from: G */
    public final void m12412G(AttributeSet set, @AttrRes int defStyleAttr) throws Throwable {
        Context context = getContext();
        Intrinsics.m19858e(context, "getContext(...)");
        int[] TvNavigationDrawerView = C6509i.f17346d6;
        Intrinsics.m19858e(TvNavigationDrawerView, "TvNavigationDrawerView");
        ResourceExtensions.m290c(context, set, TvNavigationDrawerView, (8 & 4) != 0 ? 0 : defStyleAttr, (8 & 8) != 0 ? 0 : 0, new C4449b());
    }

    /* JADX INFO: renamed from: H */
    public final void m12413H(List<TvNavigationViewItem> itemList, DrawerLayout navDrawer, LinearLayout menu, LinearLayout sideBar) {
        if (itemList != null) {
            int i9 = 0;
            for (Object obj : itemList) {
                int i10 = i9 + 1;
                if (i9 < 0) {
                    Collections5.m22335w();
                }
                TvNavigationViewItem tvNavigationViewItem = (TvNavigationViewItem) obj;
                ConstructITI constructITIM12410C = m12410C(tvNavigationViewItem.getTitle(), tvNavigationViewItem.getIcon(), new C4450c(tvNavigationViewItem, navDrawer));
                View viewM12409A = m12409A(tvNavigationViewItem.getIcon(), this.sideBarIconVerticalMargin, this.sideBarIconHorizontalMargin, navDrawer, this.sideBarIconSize);
                int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(this.sideBarItemVerticalMargin);
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
                if (i9 == 0) {
                    dimensionPixelSize = 0;
                }
                marginLayoutParams.setMargins(0, dimensionPixelSize, 0, 0);
                if (menu != null) {
                    menu.addView(constructITIM12410C, marginLayoutParams);
                }
                if (sideBar != null) {
                    sideBar.addView(viewM12409A, marginLayoutParams);
                }
                this.menuItemMap.put(constructITIM12410C, new NavMenuItem(tvNavigationViewItem.m23877c(), viewM12409A, tvNavigationViewItem.getNavDestination()));
                i9 = i10;
            }
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m12414I(List<TvNavigationTopViewItem> topMenuItems, DrawerLayout navDrawer) {
        if (topMenuItems != null) {
            for (TvNavigationTopViewItem tvNavigationTopViewItem : topMenuItems) {
                ConstructITI constructITIM12411F = m12411F(tvNavigationTopViewItem.getTitle(), tvNavigationTopViewItem.getSummary(), tvNavigationTopViewItem.getEmail(), tvNavigationTopViewItem.getIcon());
                int i9 = this.topSideBarIconSize;
                if (i9 == 0) {
                    i9 = this.sideBarIconSize;
                }
                FrameLayout frameLayoutM12409A = m12409A(tvNavigationTopViewItem.getIcon(), this.topSideBarIconVerticalMargin, this.topSideBarIconHorizontalMargin, navDrawer, i9);
                LinearLayout linearLayout = this.topMenu;
                if (linearLayout != null) {
                    linearLayout.addView(constructITIM12411F, new ViewGroup.LayoutParams(-1, -2));
                }
                LinearLayout linearLayout2 = this.topSideBar;
                if (linearLayout2 != null) {
                    linearLayout2.addView(frameLayoutM12409A);
                }
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m12415J() {
        this.topMenu = (LinearLayout) findViewById(C6505e.f17036c0);
        this.middleMenu = (LinearLayout) findViewById(C6505e.f17012H);
        this.bottomMenu = (LinearLayout) findViewById(C6505e.f17033b);
    }

    /* JADX INFO: renamed from: K */
    public final void m12416K() {
        ((ConstraintLayout) findViewById(C6505e.f17009E)).setPadding(getContext().getResources().getDimensionPixelSize(this.sideBarPaddingStart), getContext().getResources().getDimensionPixelSize(this.sideBarPaddingTop), getContext().getResources().getDimensionPixelSize(this.sideBarPaddingEnd), getContext().getResources().getDimensionPixelSize(this.sideBarPaddingBottom));
    }

    /* JADX INFO: renamed from: L */
    public final void m12417L(View rootView) {
        this.topSideBar = (LinearLayout) rootView.findViewById(C6505e.f17034b0);
        this.middleSideBar = (LinearLayout) rootView.findViewById(C6505e.f17010F);
        this.bottomSideBar = (LinearLayout) rootView.findViewById(C6505e.f17031a);
    }

    /* JADX INFO: renamed from: M */
    public final View m12418M(View currentView, boolean moveDown) {
        if (this.menuItemMap.isEmpty()) {
            return null;
        }
        if (this.menuItemMap.size() == 1) {
            return currentView;
        }
        Set<ConstructITI> setKeySet = this.menuItemMap.keySet();
        Intrinsics.m19858e(setKeySet, "<get-keys>(...)");
        int iM21927q0 = _Collections.m21927q0(setKeySet, currentView);
        int iM2285i = moveDown ? _Ranges.m2285i(iM21927q0 + 1, 0, this.menuItemMap.size() - 1) : _Ranges.m2285i(iM21927q0 - 1, 0, this.menuItemMap.size() - 1);
        Set<ConstructITI> setKeySet2 = this.menuItemMap.keySet();
        Intrinsics.m19858e(setKeySet2, "<get-keys>(...)");
        ConstructITI constructITI = (ConstructITI) _Collections.m21917h0(setKeySet2, iM2285i);
        if (constructITI == null) {
            return null;
        }
        constructITI.requestFocus();
        return constructITI;
    }

    /* JADX INFO: renamed from: N */
    public boolean m12419N(int keyCode, KeyEvent event, DrawerLayout navDrawer) {
        Object next;
        Function1<View, Unit> function1M12427b;
        if (navDrawer != null && !navDrawer.isDrawerVisible(GravityCompat.START)) {
            return false;
        }
        Set<ConstructITI> setKeySet = this.menuItemMap.keySet();
        Intrinsics.m19858e(setKeySet, "<get-keys>(...)");
        Iterator<T> it = setKeySet.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((ConstructITI) next).hasFocus());
        View view = (ConstructITI) next;
        if (view == null && (view = this.selectedMenuItem) == null) {
            Set<ConstructITI> setKeySet2 = this.menuItemMap.keySet();
            Intrinsics.m19858e(setKeySet2, "<get-keys>(...)");
            view = (View) _Collections.m21924n0(setKeySet2);
        }
        Integer numValueOf = event != null ? Integer.valueOf(event.getKeyCode()) : null;
        if (numValueOf != null && numValueOf.intValue() == 20) {
            m12418M(view, true);
            return true;
        }
        if (numValueOf != null && numValueOf.intValue() == 19) {
            m12418M(view, false);
            return true;
        }
        if ((numValueOf == null || numValueOf.intValue() != 23) && (numValueOf == null || numValueOf.intValue() != 66)) {
            return false;
        }
        if (view != null) {
            m12424T(view instanceof ConstructITI ? (ConstructITI) view : null);
            NavMenuItem navMenuItem = this.menuItemMap.get(view);
            if (navMenuItem != null && (function1M12427b = navMenuItem.m12427b()) != null) {
                function1M12427b.invoke(view);
            }
        }
        if (navDrawer != null) {
            navDrawer.closeDrawer(GravityCompat.START);
        }
        return true;
    }

    /* JADX INFO: renamed from: O */
    public void m12420O() {
        View view = this.selectedMenuItem;
        if (view == null) {
            Set<ConstructITI> setKeySet = this.menuItemMap.keySet();
            Intrinsics.m19858e(setKeySet, "<get-keys>(...)");
            view = (View) _Collections.m21924n0(setKeySet);
        }
        if (view != null) {
            view.requestFocus();
        }
    }

    /* JADX INFO: renamed from: P */
    public void m12421P() {
        Set<ConstructITI> setKeySet = this.menuItemMap.keySet();
        Intrinsics.m19858e(setKeySet, "<get-keys>(...)");
        ConstructITI constructITI = (ConstructITI) _Collections.m21924n0(setKeySet);
        if (constructITI != null) {
            constructITI.callOnClick();
            m12424T(constructITI);
        }
    }

    /* JADX INFO: renamed from: Q */
    public void m12422Q(List<TvNavigationTopViewItem> topMenuItems, List<TvNavigationViewItem> middleMenuItems, List<TvNavigationViewItem> bottomMenuItems, DrawerLayout navDrawer) {
        m12425z();
        View rootView = getRootView();
        Intrinsics.m19858e(rootView, "getRootView(...)");
        m12417L(rootView);
        m12414I(topMenuItems, navDrawer);
        m12413H(middleMenuItems, navDrawer, this.middleMenu, this.middleSideBar);
        m12413H(bottomMenuItems, navDrawer, this.bottomMenu, this.bottomSideBar);
        Set<ConstructITI> setKeySet = this.menuItemMap.keySet();
        Intrinsics.m19858e(setKeySet, "<get-keys>(...)");
        ConstructITI constructITI = (ConstructITI) _Collections.m21924n0(setKeySet);
        if (constructITI != null) {
            this.selectedMenuItem = constructITI;
            m12424T(constructITI);
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m12423S(ConstructITI view, @DrawableRes int menuItemBackground, @DrawableRes int sideBarItemBackground, @ColorInt int sideBarIconColorFilter) {
        View sideBarView;
        Sequence2<View> children;
        View view2;
        view.setSelected(sideBarIconColorFilter != 0);
        view.setBackgroundResource(menuItemBackground);
        NavMenuItem navMenuItem = this.menuItemMap.get(view);
        if (navMenuItem == null || (sideBarView = navMenuItem.getSideBarView()) == null) {
            return;
        }
        sideBarView.setBackgroundResource(sideBarItemBackground);
        ImageView imageView = null;
        ViewGroup viewGroup = sideBarView instanceof ViewGroup ? (ViewGroup) sideBarView : null;
        if (viewGroup != null && (children = ViewGroup2.getChildren(viewGroup)) != null && (view2 = (View) _Sequences.m6920r(children)) != null && (view2 instanceof ImageView)) {
            imageView = (ImageView) view2;
        }
        if (sideBarIconColorFilter != 0) {
            if (imageView != null) {
                imageView.setColorFilter(sideBarIconColorFilter);
            }
        } else if (imageView != null) {
            imageView.clearColorFilter();
        }
    }

    /* JADX INFO: renamed from: T */
    public final void m12424T(ConstructITI newItem) {
        if (newItem == null) {
            return;
        }
        ConstructITI constructITI = this.selectedMenuItem;
        if (constructITI != null) {
            m12423S(constructITI, this.menuItemBackground, this.sideBarItemBackground, 0);
        }
        m12423S(newItem, this.menuItemSelectedBackground, this.sideBarItemSelectedBackground, this.selectedIconColor);
        this.selectedMenuItem = newItem;
    }

    public void setupWithNavController(NavController controller) {
        Intrinsics.m19859f(controller, "controller");
        controller.addOnDestinationChangedListener(new NavController.OnDestinationChangedListener() { // from class: s4.a
            @Override // androidx.navigation.NavController.OnDestinationChangedListener
            public final void onDestinationChanged(NavController navController, NavDestination navDestination, Bundle bundle) {
                TvNavigationDrawerView.m12383R(this.f20195a, navController, navDestination, bundle);
            }
        });
    }

    /* JADX INFO: renamed from: z */
    public final void m12425z() {
        LinearLayout linearLayout = this.topMenu;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        LinearLayout linearLayout2 = this.middleMenu;
        if (linearLayout2 != null) {
            linearLayout2.removeAllViews();
        }
        LinearLayout linearLayout3 = this.bottomMenu;
        if (linearLayout3 != null) {
            linearLayout3.removeAllViews();
        }
        LinearLayout linearLayout4 = this.topSideBar;
        if (linearLayout4 != null) {
            linearLayout4.removeAllViews();
        }
        LinearLayout linearLayout5 = this.middleSideBar;
        if (linearLayout5 != null) {
            linearLayout5.removeAllViews();
        }
        LinearLayout linearLayout6 = this.bottomSideBar;
        if (linearLayout6 != null) {
            linearLayout6.removeAllViews();
        }
    }

    public /* synthetic */ TvNavigationDrawerView(Context context, AttributeSet attributeSet, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, (i10 & 4) != 0 ? 0 : i9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TvNavigationDrawerView(Context context, AttributeSet attributeSet, int i9) throws Throwable {
        super(context, attributeSet, i9);
        Intrinsics.m19859f(context, "context");
        this.menuItemMap = new LinkedHashMap<>();
        LayoutInflater.from(context).inflate(C6506f.f17086n, this);
        m12412G(attributeSet, i9);
        m12415J();
        m12416K();
    }

    private static /* synthetic */ void getMenuItemMap$annotations() {
    }
}
