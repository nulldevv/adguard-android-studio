.class public final Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;
.super LP1/j;
.source "TrackingProtectionFragment.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$a;,
        Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$b;,
        Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$c;,
        Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d;,
        Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$e;,
        Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$f;,
        Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$g;,
        Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$h;,
        Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$i;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00a6\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\r\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\r\u0018\u0000 V2\u00020\u0001:\u0008WXYZ[\\]^B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ%\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000c\u001a\u00020\u000b2\u000c\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\rH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J%\u0010\u0015\u001a\u00020\u00082\u0006\u0010\u0014\u001a\u00020\u00132\u000c\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\rH\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u001f\u0010\u001b\u001a\u00020\u00082\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\u00082\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u00082\u0006\u0010\u0018\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 J\u001f\u0010!\u001a\u00020\u00082\u0006\u0010\u0018\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002\u00a2\u0006\u0004\u0008!\u0010 J\u001f\u0010\"\u001a\u00020\u00082\u0006\u0010\u0018\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002\u00a2\u0006\u0004\u0008\"\u0010 J%\u0010&\u001a\u00020\u0008*\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030$0#2\u0006\u0010%\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008&\u0010\'J%\u0010(\u001a\u00020\u0008*\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030$0#2\u0006\u0010%\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008(\u0010\'J\u001b\u0010*\u001a\u00020\u001e*\u00020)2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008*\u0010+J\u001d\u0010-\u001a\u0004\u0018\u00010,*\u00020)2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008-\u0010.J-\u00105\u001a\u0004\u0018\u00010\u00192\u0006\u00100\u001a\u00020/2\u0008\u00102\u001a\u0004\u0018\u0001012\u0008\u00104\u001a\u0004\u0018\u000103H\u0016\u00a2\u0006\u0004\u00085\u00106J!\u00108\u001a\u00020\u00082\u0006\u00107\u001a\u00020\u00192\u0008\u00104\u001a\u0004\u0018\u000103H\u0016\u00a2\u0006\u0004\u00088\u00109J\u000f\u0010;\u001a\u00020:H\u0016\u00a2\u0006\u0004\u0008;\u0010<J\u000f\u0010=\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008=\u0010\u0003J\u000f\u0010>\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008>\u0010\u0003J\u000f\u0010?\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008?\u0010@J\u000f\u0010A\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008A\u0010\u0003R\u001b\u0010G\u001a\u00020B8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008C\u0010D\u001a\u0004\u0008E\u0010FR\u001b\u0010L\u001a\u00020H8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008I\u0010D\u001a\u0004\u0008J\u0010KR\u0018\u0010O\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008M\u0010NR\u0018\u0010\u000c\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008P\u0010QR\u0018\u0010U\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008S\u0010T\u00a8\u0006_"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;",
        "LP1/j;",
        "<init>",
        "()V",
        "Landroid/widget/ImageView;",
        "trackingProtectionIcon",
        "",
        "enabled",
        "Le7/E;",
        "g0",
        "(Landroid/widget/ImageView;Z)V",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recyclerView",
        "LC5/b;",
        "LI2/b0$a;",
        "configurationHolder",
        "LN4/Q;",
        "h0",
        "(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;",
        "Landroid/content/Context;",
        "context",
        "i0",
        "(Landroid/content/Context;LC5/b;)V",
        "",
        "currentValue",
        "Landroid/view/View;",
        "sourceView",
        "n0",
        "(ILandroid/view/View;)V",
        "j0",
        "",
        "k0",
        "(Ljava/lang/String;Landroid/view/View;)V",
        "l0",
        "m0",
        "",
        "LN4/S;",
        "configuration",
        "Y",
        "(Ljava/util/List;LI2/b0$a;)V",
        "X",
        "Lcom/adguard/android/management/filtering/StealthModeLevel;",
        "c0",
        "(Lcom/adguard/android/management/filtering/StealthModeLevel;Landroid/content/Context;)Ljava/lang/String;",
        "",
        "b0",
        "(Lcom/adguard/android/management/filtering/StealthModeLevel;Landroid/content/Context;)Ljava/lang/CharSequence;",
        "Landroid/view/LayoutInflater;",
        "inflater",
        "Landroid/view/ViewGroup;",
        "container",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "onCreateView",
        "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;",
        "view",
        "onViewCreated",
        "(Landroid/view/View;Landroid/os/Bundle;)V",
        "Lz/e;",
        "Z",
        "()Lz/e;",
        "onResume",
        "onPause",
        "v",
        "()Z",
        "onDestroyView",
        "LD1/h;",
        "m",
        "Le7/g;",
        "a0",
        "()LD1/h;",
        "links",
        "LI2/b0;",
        "n",
        "d0",
        "()LI2/b0;",
        "vm",
        "o",
        "LN4/Q;",
        "assistant",
        "p",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "LA2/b;",
        "q",
        "LA2/b;",
        "transitiveWarningHandler",
        "r",
        "a",
        "b",
        "c",
        "d",
        "e",
        "f",
        "g",
        "h",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final r:Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$a;

.field public static final s:Ljava/util/regex/Pattern;


# instance fields
.field public final m:Le7/g;

.field public final n:Le7/g;

.field public o:LN4/Q;

.field public p:Landroidx/recyclerview/widget/RecyclerView;

.field public q:LA2/b;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->r:Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$a;

    .line 8
    .line 9
    sget-object v0, Landroid/util/Patterns;->DOMAIN_NAME:Ljava/util/regex/Pattern;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/regex/Pattern;->pattern()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v2, "^(?:(?i:http|https|rtsp|ftp)://)?"

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v0, "$"

    .line 29
    .line 30
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sput-object v0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->s:Ljava/util/regex/Pattern;

    .line 42
    .line 43
    return-void
.end method

.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, LP1/j;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 5
    .line 6
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$O;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$O;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->m:Le7/g;

    .line 17
    .line 18
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$P;

    .line 19
    .line 20
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$P;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$Q;

    .line 24
    .line 25
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$Q;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 26
    .line 27
    .line 28
    sget-object v3, Le7/k;->NONE:Le7/k;

    .line 29
    .line 30
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$R;

    .line 31
    .line 32
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$R;-><init>(Lt7/a;)V

    .line 33
    .line 34
    .line 35
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    const-class v3, LI2/b0;

    .line 40
    .line 41
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$S;

    .line 46
    .line 47
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$S;-><init>(Le7/g;)V

    .line 48
    .line 49
    .line 50
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$T;

    .line 51
    .line 52
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$T;-><init>(Lt7/a;Le7/g;)V

    .line 53
    .line 54
    .line 55
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->n:Le7/g;

    .line 60
    .line 61
    return-void
.end method

.method public static synthetic B(Landroid/view/View;Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->f0(Landroid/view/View;Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->e0(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic D(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Ljava/util/List;LI2/b0$a;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->X(Ljava/util/List;LI2/b0$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic E(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Ljava/util/List;LI2/b0$a;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->Y(Ljava/util/List;LI2/b0$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic F(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)LN4/Q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->o:LN4/Q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic G()Ljava/util/regex/Pattern;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->s:Ljava/util/regex/Pattern;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic H(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)LD1/h;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->a0()LD1/h;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic I(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Lcom/adguard/android/management/filtering/StealthModeLevel;Landroid/content/Context;)Ljava/lang/CharSequence;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->b0(Lcom/adguard/android/management/filtering/StealthModeLevel;Landroid/content/Context;)Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic J(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Lcom/adguard/android/management/filtering/StealthModeLevel;Landroid/content/Context;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->c0(Lcom/adguard/android/management/filtering/StealthModeLevel;Landroid/content/Context;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic K(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)Landroidx/recyclerview/widget/RecyclerView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->p:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic L(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)LA2/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->q:LA2/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic M(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)LI2/b0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->d0()LI2/b0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic N(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;[IILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LZ4/k;->s([IILandroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic O(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;LN4/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->o:LN4/Q;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic P(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Landroid/widget/ImageView;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->g0(Landroid/widget/ImageView;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic Q(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->h0(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic R(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Landroid/content/Context;LC5/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->i0(Landroid/content/Context;LC5/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic S(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->j0(ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic T(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Ljava/lang/String;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->k0(Ljava/lang/String;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic U(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Ljava/lang/String;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->l0(Ljava/lang/String;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic V(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Ljava/lang/String;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->m0(Ljava/lang/String;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic W(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->n0(ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final a0()LD1/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->m:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LD1/h;

    .line 8
    .line 9
    return-object v0
.end method

.method public static final e0(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p1, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->h(Landroidx/fragment/app/Fragment;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static final f0(Landroid/view/View;Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Landroid/view/View;)V
    .locals 7

    .line 1
    const-string p2, "$view"

    .line 2
    .line 3
    invoke-static {p0, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p2, "this$0"

    .line 7
    .line 8
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lg5/k;->a:Lg5/k;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const-string p2, "getContext(...)"

    .line 18
    .line 19
    invoke-static {v1, p2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-direct {p1}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->a0()LD1/h;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const-string p2, "screen_tracking_protection"

    .line 27
    .line 28
    invoke-interface {p1, p2}, LD1/h;->R(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    const/16 v5, 0x8

    .line 33
    .line 34
    const/4 v6, 0x0

    .line 35
    const/4 v4, 0x0

    .line 36
    move-object v3, p0

    .line 37
    invoke-static/range {v0 .. v6}, Lg5/k;->F(Lg5/k;Landroid/content/Context;Ljava/lang/String;Landroid/view/View;ZILjava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method private final h0(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView;",
            "LC5/b<",
            "LI2/b0$a;",
            ">;)",
            "LN4/Q;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$G;

    .line 2
    .line 3
    invoke-direct {v0, p2, p0}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$G;-><init>(LC5/b;Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)V

    .line 4
    .line 5
    .line 6
    const/4 p2, 0x2

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-static {p1, v1, v0, p2, v1}, LN4/K;->d(Landroidx/recyclerview/widget/RecyclerView;LN4/T;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)LN4/Q;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method


# virtual methods
.method public final X(Ljava/util/List;LI2/b0$a;)V
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LN4/S<",
            "*>;>;",
            "LI2/b0$a;",
            ")V"
        }
    .end annotation

    .line 1
    move-object/from16 v10, p0

    .line 2
    .line 3
    move-object/from16 v11, p1

    .line 4
    .line 5
    move-object/from16 v12, p2

    .line 6
    .line 7
    invoke-virtual/range {p2 .. p2}, LI2/b0$a;->z()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-static {v0}, LX4/b;->j(Z)LX4/a;

    .line 12
    .line 13
    .line 14
    move-result-object v13

    .line 15
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$h;

    .line 16
    .line 17
    sget v1, Le/l;->EC:I

    .line 18
    .line 19
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$h;-><init>(I)V

    .line 20
    .line 21
    .line 22
    invoke-interface {v11, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    invoke-virtual/range {p2 .. p2}, LI2/b0$a;->a()Lp1/d;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    new-instance v7, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d;

    .line 32
    .line 33
    sget v2, Le/l;->CB:I

    .line 34
    .line 35
    sget v3, Le/l;->BB:I

    .line 36
    .line 37
    invoke-virtual {v0}, Lp1/d;->c()Lp1/b;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v1}, Lp1/b;->a()Z

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    new-instance v6, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$j;

    .line 46
    .line 47
    invoke-direct {v6, v10, v0}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$j;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Lp1/d;)V

    .line 48
    .line 49
    .line 50
    move-object v0, v7

    .line 51
    move-object/from16 v1, p0

    .line 52
    .line 53
    move-object v5, v13

    .line 54
    invoke-direct/range {v0 .. v6}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;IIZLX4/a;Lkotlin/jvm/functions/Function1;)V

    .line 55
    .line 56
    .line 57
    invoke-interface {v11, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    :cond_0
    invoke-virtual/range {p2 .. p2}, LI2/b0$a;->b()Lp1/d;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    if-eqz v0, :cond_1

    .line 65
    .line 66
    new-instance v7, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d;

    .line 67
    .line 68
    sget v2, Le/l;->mD:I

    .line 69
    .line 70
    sget v3, Le/l;->lD:I

    .line 71
    .line 72
    invoke-virtual {v0}, Lp1/d;->c()Lp1/b;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {v1}, Lp1/b;->a()Z

    .line 77
    .line 78
    .line 79
    move-result v4

    .line 80
    new-instance v6, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$s;

    .line 81
    .line 82
    invoke-direct {v6, v10, v0}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$s;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Lp1/d;)V

    .line 83
    .line 84
    .line 85
    move-object v0, v7

    .line 86
    move-object/from16 v1, p0

    .line 87
    .line 88
    move-object v5, v13

    .line 89
    invoke-direct/range {v0 .. v6}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;IIZLX4/a;Lkotlin/jvm/functions/Function1;)V

    .line 90
    .line 91
    .line 92
    invoke-interface {v11, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    :cond_1
    new-instance v7, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d;

    .line 96
    .line 97
    sget v2, Le/l;->LC:I

    .line 98
    .line 99
    sget v3, Le/l;->KC:I

    .line 100
    .line 101
    invoke-virtual/range {p2 .. p2}, LI2/b0$a;->o()Z

    .line 102
    .line 103
    .line 104
    move-result v4

    .line 105
    new-instance v6, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$y;

    .line 106
    .line 107
    invoke-direct {v6, v10}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$y;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)V

    .line 108
    .line 109
    .line 110
    move-object v0, v7

    .line 111
    move-object/from16 v1, p0

    .line 112
    .line 113
    move-object v5, v13

    .line 114
    invoke-direct/range {v0 .. v6}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;IIZLX4/a;Lkotlin/jvm/functions/Function1;)V

    .line 115
    .line 116
    .line 117
    invoke-interface {v11, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    new-instance v8, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$e;

    .line 121
    .line 122
    sget v2, Le/l;->jD:I

    .line 123
    .line 124
    sget v3, Le/l;->iD:I

    .line 125
    .line 126
    invoke-direct/range {p0 .. p0}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->a0()LD1/h;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    const-string v1, "tracking_protection_screen"

    .line 131
    .line 132
    invoke-interface {v0, v1}, LD1/h;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    invoke-direct/range {p0 .. p0}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->a0()LD1/h;

    .line 137
    .line 138
    .line 139
    move-result-object v4

    .line 140
    invoke-interface {v4, v1}, LD1/h;->P(Ljava/lang/String;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    invoke-virtual/range {p2 .. p2}, LI2/b0$a;->x()Z

    .line 149
    .line 150
    .line 151
    move-result v5

    .line 152
    new-instance v7, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$z;

    .line 153
    .line 154
    invoke-direct {v7, v10}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$z;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)V

    .line 155
    .line 156
    .line 157
    move-object v0, v8

    .line 158
    move-object/from16 v1, p0

    .line 159
    .line 160
    move-object v6, v13

    .line 161
    invoke-direct/range {v0 .. v7}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$e;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;II[Ljava/lang/String;ZLX4/a;Lkotlin/jvm/functions/Function1;)V

    .line 162
    .line 163
    .line 164
    invoke-interface {v11, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    invoke-virtual/range {p2 .. p2}, LI2/b0$a;->q()Ljava/util/List;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    invoke-static {v0}, Lx3/g;->b(Ljava/util/Collection;)Ljava/util/Collection;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    check-cast v0, Ljava/util/List;

    .line 176
    .line 177
    if-eqz v0, :cond_2

    .line 178
    .line 179
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$f;

    .line 180
    .line 181
    sget v2, Le/l;->WC:I

    .line 182
    .line 183
    sget v3, Le/l;->VC:I

    .line 184
    .line 185
    invoke-direct {v1, v10, v2, v3, v0}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$f;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;IILjava/util/List;)V

    .line 186
    .line 187
    .line 188
    invoke-interface {v11, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    :cond_2
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$h;

    .line 192
    .line 193
    sget v1, Le/l;->kD:I

    .line 194
    .line 195
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$h;-><init>(I)V

    .line 196
    .line 197
    .line 198
    invoke-interface {v11, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    new-instance v14, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$b;

    .line 202
    .line 203
    sget v2, Le/l;->hD:I

    .line 204
    .line 205
    sget v3, Le/l;->gD:I

    .line 206
    .line 207
    sget v0, Le/l;->fD:I

    .line 208
    .line 209
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 210
    .line 211
    .line 212
    move-result-object v4

    .line 213
    invoke-virtual/range {p2 .. p2}, LI2/b0$a;->y()I

    .line 214
    .line 215
    .line 216
    move-result v0

    .line 217
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v5

    .line 225
    invoke-virtual/range {p2 .. p2}, LI2/b0$a;->w()Z

    .line 226
    .line 227
    .line 228
    move-result v6

    .line 229
    new-instance v8, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$A;

    .line 230
    .line 231
    invoke-direct {v8, v10}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$A;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)V

    .line 232
    .line 233
    .line 234
    new-instance v9, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$B;

    .line 235
    .line 236
    invoke-direct {v9, v10, v12}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$B;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;LI2/b0$a;)V

    .line 237
    .line 238
    .line 239
    move-object v0, v14

    .line 240
    move-object/from16 v1, p0

    .line 241
    .line 242
    move-object v7, v13

    .line 243
    invoke-direct/range {v0 .. v9}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$b;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;IILjava/lang/Integer;[Ljava/lang/Object;ZLX4/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 244
    .line 245
    .line 246
    invoke-interface {v11, v14}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 247
    .line 248
    .line 249
    new-instance v14, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$b;

    .line 250
    .line 251
    sget v2, Le/l;->eD:I

    .line 252
    .line 253
    sget v3, Le/l;->dD:I

    .line 254
    .line 255
    sget v0, Le/l;->cD:I

    .line 256
    .line 257
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 258
    .line 259
    .line 260
    move-result-object v4

    .line 261
    invoke-virtual/range {p2 .. p2}, LI2/b0$a;->k()I

    .line 262
    .line 263
    .line 264
    move-result v0

    .line 265
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v5

    .line 273
    invoke-virtual/range {p2 .. p2}, LI2/b0$a;->v()Z

    .line 274
    .line 275
    .line 276
    move-result v6

    .line 277
    new-instance v8, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$C;

    .line 278
    .line 279
    invoke-direct {v8, v10}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$C;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)V

    .line 280
    .line 281
    .line 282
    new-instance v9, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$D;

    .line 283
    .line 284
    invoke-direct {v9, v10, v12}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$D;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;LI2/b0$a;)V

    .line 285
    .line 286
    .line 287
    move-object v0, v14

    .line 288
    invoke-direct/range {v0 .. v9}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$b;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;IILjava/lang/Integer;[Ljava/lang/Object;ZLX4/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 289
    .line 290
    .line 291
    invoke-interface {v11, v14}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    new-instance v7, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d;

    .line 295
    .line 296
    sget v2, Le/l;->DC:I

    .line 297
    .line 298
    sget v3, Le/l;->CC:I

    .line 299
    .line 300
    invoke-virtual/range {p2 .. p2}, LI2/b0$a;->i()Z

    .line 301
    .line 302
    .line 303
    move-result v4

    .line 304
    new-instance v6, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$k;

    .line 305
    .line 306
    invoke-direct {v6, v10}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$k;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)V

    .line 307
    .line 308
    .line 309
    move-object v0, v7

    .line 310
    move-object v5, v13

    .line 311
    invoke-direct/range {v0 .. v6}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;IIZLX4/a;Lkotlin/jvm/functions/Function1;)V

    .line 312
    .line 313
    .line 314
    invoke-interface {v11, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 315
    .line 316
    .line 317
    new-instance v7, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d;

    .line 318
    .line 319
    sget v2, Le/l;->BC:I

    .line 320
    .line 321
    sget v3, Le/l;->AC:I

    .line 322
    .line 323
    invoke-virtual/range {p2 .. p2}, LI2/b0$a;->j()Z

    .line 324
    .line 325
    .line 326
    move-result v4

    .line 327
    new-instance v6, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$l;

    .line 328
    .line 329
    invoke-direct {v6, v10}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$l;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)V

    .line 330
    .line 331
    .line 332
    move-object v0, v7

    .line 333
    invoke-direct/range {v0 .. v6}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;IIZLX4/a;Lkotlin/jvm/functions/Function1;)V

    .line 334
    .line 335
    .line 336
    invoke-interface {v11, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 337
    .line 338
    .line 339
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$h;

    .line 340
    .line 341
    sget v1, Le/l;->FB:I

    .line 342
    .line 343
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$h;-><init>(I)V

    .line 344
    .line 345
    .line 346
    invoke-interface {v11, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 347
    .line 348
    .line 349
    new-instance v7, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d;

    .line 350
    .line 351
    sget v2, Le/l;->EB:I

    .line 352
    .line 353
    sget v3, Le/l;->DB:I

    .line 354
    .line 355
    invoke-virtual/range {p2 .. p2}, LI2/b0$a;->e()Z

    .line 356
    .line 357
    .line 358
    move-result v4

    .line 359
    new-instance v6, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$m;

    .line 360
    .line 361
    invoke-direct {v6, v10}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$m;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)V

    .line 362
    .line 363
    .line 364
    move-object v0, v7

    .line 365
    move-object/from16 v1, p0

    .line 366
    .line 367
    invoke-direct/range {v0 .. v6}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;IIZLX4/a;Lkotlin/jvm/functions/Function1;)V

    .line 368
    .line 369
    .line 370
    invoke-interface {v11, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 371
    .line 372
    .line 373
    new-instance v7, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d;

    .line 374
    .line 375
    sget v2, Le/l;->AB:I

    .line 376
    .line 377
    sget v3, Le/l;->zB:I

    .line 378
    .line 379
    invoke-virtual/range {p2 .. p2}, LI2/b0$a;->d()Z

    .line 380
    .line 381
    .line 382
    move-result v4

    .line 383
    new-instance v6, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$n;

    .line 384
    .line 385
    invoke-direct {v6, v10}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$n;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)V

    .line 386
    .line 387
    .line 388
    move-object v0, v7

    .line 389
    invoke-direct/range {v0 .. v6}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;IIZLX4/a;Lkotlin/jvm/functions/Function1;)V

    .line 390
    .line 391
    .line 392
    invoke-interface {v11, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 393
    .line 394
    .line 395
    new-instance v7, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d;

    .line 396
    .line 397
    sget v2, Le/l;->yB:I

    .line 398
    .line 399
    sget v3, Le/l;->xB:I

    .line 400
    .line 401
    invoke-virtual/range {p2 .. p2}, LI2/b0$a;->c()Z

    .line 402
    .line 403
    .line 404
    move-result v4

    .line 405
    new-instance v6, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$o;

    .line 406
    .line 407
    invoke-direct {v6, v10}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$o;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)V

    .line 408
    .line 409
    .line 410
    move-object v0, v7

    .line 411
    invoke-direct/range {v0 .. v6}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;IIZLX4/a;Lkotlin/jvm/functions/Function1;)V

    .line 412
    .line 413
    .line 414
    invoke-interface {v11, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 415
    .line 416
    .line 417
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$h;

    .line 418
    .line 419
    sget v1, Le/l;->UC:I

    .line 420
    .line 421
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$h;-><init>(I)V

    .line 422
    .line 423
    .line 424
    invoke-interface {v11, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 425
    .line 426
    .line 427
    sget v6, Le/l;->JC:I

    .line 428
    .line 429
    sget v7, Le/l;->IC:I

    .line 430
    .line 431
    sget v0, Le/l;->HC:I

    .line 432
    .line 433
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 434
    .line 435
    .line 436
    move-result-object v8

    .line 437
    invoke-virtual/range {p2 .. p2}, LI2/b0$a;->g()Ljava/lang/String;

    .line 438
    .line 439
    .line 440
    move-result-object v0

    .line 441
    invoke-static {v0}, LN8/o;->y(Ljava/lang/CharSequence;)Z

    .line 442
    .line 443
    .line 444
    move-result v1

    .line 445
    const/4 v14, 0x0

    .line 446
    if-eqz v1, :cond_3

    .line 447
    .line 448
    sget v1, Le/l;->FC:I

    .line 449
    .line 450
    new-array v2, v14, [Ljava/lang/Object;

    .line 451
    .line 452
    const/4 v4, 0x4

    .line 453
    const/4 v5, 0x0

    .line 454
    const/4 v3, 0x0

    .line 455
    move-object/from16 v0, p0

    .line 456
    .line 457
    invoke-static/range {v0 .. v5}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 458
    .line 459
    .line 460
    move-result-object v0

    .line 461
    :cond_3
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 462
    .line 463
    .line 464
    move-result-object v5

    .line 465
    invoke-virtual/range {p2 .. p2}, LI2/b0$a;->n()Z

    .line 466
    .line 467
    .line 468
    move-result v9

    .line 469
    new-instance v15, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$p;

    .line 470
    .line 471
    invoke-direct {v15, v10}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$p;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)V

    .line 472
    .line 473
    .line 474
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$q;

    .line 475
    .line 476
    invoke-direct {v4, v10, v12}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$q;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;LI2/b0$a;)V

    .line 477
    .line 478
    .line 479
    new-instance v3, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$b;

    .line 480
    .line 481
    move-object v0, v3

    .line 482
    move-object/from16 v1, p0

    .line 483
    .line 484
    move v2, v6

    .line 485
    move-object v6, v3

    .line 486
    move v3, v7

    .line 487
    move-object/from16 v16, v4

    .line 488
    .line 489
    move-object v4, v8

    .line 490
    move-object v8, v6

    .line 491
    move v6, v9

    .line 492
    move-object v7, v13

    .line 493
    move-object v9, v8

    .line 494
    move-object v8, v15

    .line 495
    move-object v15, v9

    .line 496
    move-object/from16 v9, v16

    .line 497
    .line 498
    invoke-direct/range {v0 .. v9}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$b;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;IILjava/lang/Integer;[Ljava/lang/Object;ZLX4/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 499
    .line 500
    .line 501
    invoke-interface {v11, v15}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 502
    .line 503
    .line 504
    sget v6, Le/l;->PC:I

    .line 505
    .line 506
    sget v7, Le/l;->OC:I

    .line 507
    .line 508
    sget v0, Le/l;->NC:I

    .line 509
    .line 510
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 511
    .line 512
    .line 513
    move-result-object v8

    .line 514
    invoke-virtual/range {p2 .. p2}, LI2/b0$a;->h()Ljava/lang/String;

    .line 515
    .line 516
    .line 517
    move-result-object v0

    .line 518
    invoke-static {v0}, LN8/o;->y(Ljava/lang/CharSequence;)Z

    .line 519
    .line 520
    .line 521
    move-result v1

    .line 522
    if-eqz v1, :cond_4

    .line 523
    .line 524
    sget v1, Le/l;->MC:I

    .line 525
    .line 526
    new-array v2, v14, [Ljava/lang/Object;

    .line 527
    .line 528
    const/4 v4, 0x4

    .line 529
    const/4 v5, 0x0

    .line 530
    const/4 v3, 0x0

    .line 531
    move-object/from16 v0, p0

    .line 532
    .line 533
    invoke-static/range {v0 .. v5}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 534
    .line 535
    .line 536
    move-result-object v0

    .line 537
    :cond_4
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 538
    .line 539
    .line 540
    move-result-object v5

    .line 541
    invoke-virtual/range {p2 .. p2}, LI2/b0$a;->p()Z

    .line 542
    .line 543
    .line 544
    move-result v9

    .line 545
    new-instance v15, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$r;

    .line 546
    .line 547
    invoke-direct {v15, v10}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$r;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)V

    .line 548
    .line 549
    .line 550
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$t;

    .line 551
    .line 552
    invoke-direct {v4, v10, v12}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$t;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;LI2/b0$a;)V

    .line 553
    .line 554
    .line 555
    new-instance v3, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$b;

    .line 556
    .line 557
    move-object v0, v3

    .line 558
    move-object/from16 v1, p0

    .line 559
    .line 560
    move v2, v6

    .line 561
    move-object v6, v3

    .line 562
    move v3, v7

    .line 563
    move-object/from16 v16, v4

    .line 564
    .line 565
    move-object v4, v8

    .line 566
    move-object v8, v6

    .line 567
    move v6, v9

    .line 568
    move-object v7, v13

    .line 569
    move-object v9, v8

    .line 570
    move-object v8, v15

    .line 571
    move-object v15, v9

    .line 572
    move-object/from16 v9, v16

    .line 573
    .line 574
    invoke-direct/range {v0 .. v9}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$b;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;IILjava/lang/Integer;[Ljava/lang/Object;ZLX4/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 575
    .line 576
    .line 577
    invoke-interface {v11, v15}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 578
    .line 579
    .line 580
    new-instance v15, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$b;

    .line 581
    .line 582
    sget v2, Le/l;->TC:I

    .line 583
    .line 584
    sget v3, Le/l;->SC:I

    .line 585
    .line 586
    sget v0, Le/l;->RC:I

    .line 587
    .line 588
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 589
    .line 590
    .line 591
    move-result-object v4

    .line 592
    invoke-virtual/range {p2 .. p2}, LI2/b0$a;->f()Ljava/lang/String;

    .line 593
    .line 594
    .line 595
    move-result-object v0

    .line 596
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 597
    .line 598
    .line 599
    move-result-object v5

    .line 600
    invoke-virtual/range {p2 .. p2}, LI2/b0$a;->m()Z

    .line 601
    .line 602
    .line 603
    move-result v6

    .line 604
    new-instance v8, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$u;

    .line 605
    .line 606
    invoke-direct {v8, v10}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$u;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)V

    .line 607
    .line 608
    .line 609
    new-instance v9, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$v;

    .line 610
    .line 611
    invoke-direct {v9, v10, v12}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$v;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;LI2/b0$a;)V

    .line 612
    .line 613
    .line 614
    move-object v0, v15

    .line 615
    invoke-direct/range {v0 .. v9}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$b;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;IILjava/lang/Integer;[Ljava/lang/Object;ZLX4/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 616
    .line 617
    .line 618
    invoke-interface {v11, v15}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 619
    .line 620
    .line 621
    new-instance v7, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d;

    .line 622
    .line 623
    sget v2, Le/l;->bD:I

    .line 624
    .line 625
    sget v3, Le/l;->aD:I

    .line 626
    .line 627
    invoke-virtual/range {p2 .. p2}, LI2/b0$a;->t()Z

    .line 628
    .line 629
    .line 630
    move-result v4

    .line 631
    new-instance v6, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$w;

    .line 632
    .line 633
    invoke-direct {v6, v10}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$w;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)V

    .line 634
    .line 635
    .line 636
    move-object v0, v7

    .line 637
    move-object v5, v13

    .line 638
    invoke-direct/range {v0 .. v6}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;IIZLX4/a;Lkotlin/jvm/functions/Function1;)V

    .line 639
    .line 640
    .line 641
    invoke-interface {v11, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 642
    .line 643
    .line 644
    new-instance v15, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$c;

    .line 645
    .line 646
    sget v2, Le/l;->ZC:I

    .line 647
    .line 648
    sget v3, Le/l;->YC:I

    .line 649
    .line 650
    new-array v0, v14, [Ljava/lang/Object;

    .line 651
    .line 652
    invoke-static {v0, v14}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 653
    .line 654
    .line 655
    move-result-object v5

    .line 656
    invoke-virtual/range {p2 .. p2}, LI2/b0$a;->r()Z

    .line 657
    .line 658
    .line 659
    move-result v6

    .line 660
    sget v7, Le/f;->C0:I

    .line 661
    .line 662
    new-instance v9, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$x;

    .line 663
    .line 664
    invoke-direct {v9, v10}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$x;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)V

    .line 665
    .line 666
    .line 667
    const/4 v4, 0x0

    .line 668
    move-object v0, v15

    .line 669
    move-object v8, v13

    .line 670
    invoke-direct/range {v0 .. v9}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$c;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;IILjava/lang/Integer;[Ljava/lang/Object;ZILX4/a;Lkotlin/jvm/functions/Function1;)V

    .line 671
    .line 672
    .line 673
    invoke-interface {v11, v15}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 674
    .line 675
    .line 676
    return-void
.end method

.method public final Y(Ljava/util/List;LI2/b0$a;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LN4/S<",
            "*>;>;",
            "LI2/b0$a;",
            ")V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$h;

    .line 2
    .line 3
    sget v1, Le/l;->XC:I

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$h;-><init>(I)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$g;

    .line 12
    .line 13
    sget-object v1, Lcom/adguard/android/management/filtering/StealthModeLevel;->Standard:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 14
    .line 15
    invoke-virtual {p2}, LI2/b0$a;->u()Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    const/4 v3, 0x0

    .line 20
    const/4 v4, 0x1

    .line 21
    if-ne v2, v1, :cond_0

    .line 22
    .line 23
    move v2, v4

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move v2, v3

    .line 26
    :goto_0
    invoke-virtual {p2}, LI2/b0$a;->s()LX4/a;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    invoke-direct {v0, p0, v1, v2, v5}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$g;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Lcom/adguard/android/management/filtering/StealthModeLevel;ZLX4/a;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$g;

    .line 37
    .line 38
    sget-object v1, Lcom/adguard/android/management/filtering/StealthModeLevel;->High:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 39
    .line 40
    invoke-virtual {p2}, LI2/b0$a;->u()Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    if-ne v2, v1, :cond_1

    .line 45
    .line 46
    move v2, v4

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    move v2, v3

    .line 49
    :goto_1
    invoke-virtual {p2}, LI2/b0$a;->s()LX4/a;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    invoke-direct {v0, p0, v1, v2, v5}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$g;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Lcom/adguard/android/management/filtering/StealthModeLevel;ZLX4/a;)V

    .line 54
    .line 55
    .line 56
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$g;

    .line 60
    .line 61
    sget-object v1, Lcom/adguard/android/management/filtering/StealthModeLevel;->Ultimate:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 62
    .line 63
    invoke-virtual {p2}, LI2/b0$a;->u()Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    if-ne v2, v1, :cond_2

    .line 68
    .line 69
    move v2, v4

    .line 70
    goto :goto_2

    .line 71
    :cond_2
    move v2, v3

    .line 72
    :goto_2
    invoke-virtual {p2}, LI2/b0$a;->s()LX4/a;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    invoke-direct {v0, p0, v1, v2, v5}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$g;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Lcom/adguard/android/management/filtering/StealthModeLevel;ZLX4/a;)V

    .line 77
    .line 78
    .line 79
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$g;

    .line 83
    .line 84
    sget-object v1, Lcom/adguard/android/management/filtering/StealthModeLevel;->Custom:Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 85
    .line 86
    invoke-virtual {p2}, LI2/b0$a;->u()Lcom/adguard/android/management/filtering/StealthModeLevel;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    if-ne v2, v1, :cond_3

    .line 91
    .line 92
    move v3, v4

    .line 93
    :cond_3
    invoke-virtual {p2}, LI2/b0$a;->s()LX4/a;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    invoke-direct {v0, p0, v1, v3, p2}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$g;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Lcom/adguard/android/management/filtering/StealthModeLevel;ZLX4/a;)V

    .line 98
    .line 99
    .line 100
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    return-void
.end method

.method public Z()Lz/e;
    .locals 1

    .line 1
    sget-object v0, Lz/e;->TrackingProtectionScreen:Lz/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b0(Lcom/adguard/android/management/filtering/StealthModeLevel;Landroid/content/Context;)Ljava/lang/CharSequence;
    .locals 5

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$i;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_5

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    const/16 v2, 0x3f

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    const/4 v4, 0x0

    .line 17
    if-eq p1, v1, :cond_3

    .line 18
    .line 19
    const/4 v1, 0x3

    .line 20
    if-eq p1, v1, :cond_1

    .line 21
    .line 22
    const/4 v0, 0x4

    .line 23
    if-ne p1, v0, :cond_0

    .line 24
    .line 25
    sget p1, Le/l;->pB:I

    .line 26
    .line 27
    invoke-virtual {p2, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    new-instance p1, Le7/l;

    .line 33
    .line 34
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 35
    .line 36
    .line 37
    throw p1

    .line 38
    :cond_1
    sget p1, Le/b;->G:I

    .line 39
    .line 40
    invoke-static {p2, p1}, Ly3/c;->a(Landroid/content/Context;I)I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    invoke-static {p1, v4}, Ly3/c;->c(IZ)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    sget v1, Le/l;->vB:I

    .line 49
    .line 50
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    if-nez v1, :cond_2

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p2, v1, p1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-static {p1, v2}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    :goto_0
    move-object p1, v3

    .line 70
    goto :goto_1

    .line 71
    :cond_3
    sget p1, Le/b;->E:I

    .line 72
    .line 73
    invoke-static {p2, p1}, Ly3/c;->a(Landroid/content/Context;I)I

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    invoke-static {p1, v4}, Ly3/c;->c(IZ)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    sget v1, Le/l;->rB:I

    .line 82
    .line 83
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    if-nez v1, :cond_4

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_4
    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-virtual {p2, v1, p1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-static {p1, v2}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    goto :goto_0

    .line 103
    :cond_5
    sget p1, Le/l;->tB:I

    .line 104
    .line 105
    invoke-virtual {p2, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    :goto_1
    return-object p1
.end method

.method public bridge synthetic c()LJ3/k;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->Z()Lz/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final c0(Lcom/adguard/android/management/filtering/StealthModeLevel;Landroid/content/Context;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$i;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_3

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p1, v0, :cond_2

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-eq p1, v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    if-ne p1, v0, :cond_0

    .line 20
    .line 21
    sget p1, Le/l;->qB:I

    .line 22
    .line 23
    invoke-virtual {p2, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance p1, Le7/l;

    .line 29
    .line 30
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 31
    .line 32
    .line 33
    throw p1

    .line 34
    :cond_1
    sget p1, Le/l;->wB:I

    .line 35
    .line 36
    invoke-virtual {p2, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    goto :goto_0

    .line 41
    :cond_2
    sget p1, Le/l;->sB:I

    .line 42
    .line 43
    invoke-virtual {p2, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    goto :goto_0

    .line 48
    :cond_3
    sget p1, Le/l;->uB:I

    .line 49
    .line 50
    invoke-virtual {p2, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    :goto_0
    invoke-static {p1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    return-object p1
.end method

.method public final d0()LI2/b0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->n:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LI2/b0;

    .line 8
    .line 9
    return-object v0
.end method

.method public final g0(Landroid/widget/ImageView;Z)V
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    sget p2, Le/e;->e2:I

    .line 4
    .line 5
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    sget p2, Le/e;->f2:I

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 12
    .line 13
    .line 14
    :goto_0
    return-void
.end method

.method public final i0(Landroid/content/Context;LC5/b;)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "LC5/b<",
            "LI2/b0$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->q:LA2/b;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance v7, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$H;

    .line 11
    .line 12
    invoke-direct {v7, v1, v0}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$H;-><init>(Landroid/content/Context;Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)V

    .line 13
    .line 14
    .line 15
    new-instance v2, LA2/a;

    .line 16
    .line 17
    sget v3, Le/l;->HB:I

    .line 18
    .line 19
    invoke-virtual {v1, v3}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    sget v3, Le/l;->GB:I

    .line 24
    .line 25
    invoke-virtual {v1, v3}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    new-instance v8, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$I;

    .line 30
    .line 31
    move-object/from16 v1, p2

    .line 32
    .line 33
    invoke-direct {v8, v1}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$I;-><init>(LC5/b;)V

    .line 34
    .line 35
    .line 36
    const/16 v14, 0x2e0

    .line 37
    .line 38
    const/4 v15, 0x0

    .line 39
    const/4 v9, 0x0

    .line 40
    const/4 v10, 0x0

    .line 41
    const/4 v11, 0x0

    .line 42
    const/4 v12, 0x1

    .line 43
    const/4 v13, 0x0

    .line 44
    move-object v3, v2

    .line 45
    move-object v6, v7

    .line 46
    invoke-direct/range {v3 .. v15}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 47
    .line 48
    .line 49
    invoke-static {v2}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    if-eqz v2, :cond_1

    .line 58
    .line 59
    new-instance v3, LA2/b;

    .line 60
    .line 61
    invoke-direct {v3, v2, v1}, LA2/b;-><init>(Landroid/view/View;Ljava/util/List;)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    const/4 v3, 0x0

    .line 66
    :goto_0
    iput-object v3, v0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->q:LA2/b;

    .line 67
    .line 68
    return-void
.end method

.method public final j0(ILandroid/view/View;)V
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$J;

    .line 9
    .line 10
    invoke-direct {v4, p1, p0}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$J;-><init>(ILcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)V

    .line 11
    .line 12
    .line 13
    const/4 v5, 0x4

    .line 14
    const/4 v6, 0x0

    .line 15
    const-string v1, "First-party cookies TTL"

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    move-object v3, p2

    .line 19
    invoke-static/range {v0 .. v6}, LC4/c;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final k0(Ljava/lang/String;Landroid/view/View;)V
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$K;

    .line 9
    .line 10
    invoke-direct {v4, p1, p0}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$K;-><init>(Ljava/lang/String;Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)V

    .line 11
    .line 12
    .line 13
    const/4 v5, 0x4

    .line 14
    const/4 v6, 0x0

    .line 15
    const-string v1, "Hide Referer"

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    move-object v3, p2

    .line 19
    invoke-static/range {v0 .. v6}, LC4/c;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final l0(Ljava/lang/String;Landroid/view/View;)V
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$L;

    .line 9
    .line 10
    invoke-direct {v4, p0, p1}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$L;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const/4 v5, 0x4

    .line 14
    const/4 v6, 0x0

    .line 15
    const-string v1, "Hide User-Agent"

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    move-object v3, p2

    .line 19
    invoke-static/range {v0 .. v6}, LC4/c;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final m0(Ljava/lang/String;Landroid/view/View;)V
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$M;

    .line 9
    .line 10
    invoke-direct {v4, p1, p0}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$M;-><init>(Ljava/lang/String;Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)V

    .line 11
    .line 12
    .line 13
    const/4 v5, 0x4

    .line 14
    const/4 v6, 0x0

    .line 15
    const-string v1, "Mask IP Address"

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    move-object v3, p2

    .line 19
    invoke-static/range {v0 .. v6}, LC4/c;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final n0(ILandroid/view/View;)V
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$N;

    .line 9
    .line 10
    invoke-direct {v4, p1, p0}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$N;-><init>(ILcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)V

    .line 11
    .line 12
    .line 13
    const/4 v5, 0x4

    .line 14
    const/4 v6, 0x0

    .line 15
    const-string v1, "Third-party cookies TTL"

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    move-object v3, p2

    .line 19
    invoke-static/range {v0 .. v6}, LC4/c;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    const-string p3, "inflater"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget p3, Le/g;->j2:I

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public onDestroyView()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->o:LN4/Q;

    .line 3
    .line 4
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->q:LA2/b;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1}, LA2/b;->b()V

    .line 12
    .line 13
    .line 14
    :cond_0
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->q:LA2/b;

    .line 15
    .line 16
    return-void
.end method

.method public onPause()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onPause()V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->c(Landroidx/fragment/app/Fragment;)Landroidx/navigation/NavController;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/navigation/NavController;->getPreviousBackStackEntry()Landroidx/navigation/NavBackStackEntry;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {v0}, Landroidx/navigation/NavBackStackEntry;->getSavedStateHandle()Landroidx/lifecycle/SavedStateHandle;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    sget v2, Le/f;->m2:I

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 35
    .line 36
    if-eqz v1, :cond_0

    .line 37
    .line 38
    invoke-virtual {v1}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->o()Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const/4 v1, 0x0

    .line 44
    :goto_0
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    const-string v2, "is_collapsing_view_collapsed"

    .line 49
    .line 50
    invoke-virtual {v0, v2, v1}, Landroidx/lifecycle/SavedStateHandle;->set(Ljava/lang/String;Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :cond_1
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->d0()LI2/b0;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, LI2/b0;->g()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 11

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, LP1/j;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-static {p0}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->c(Landroidx/fragment/app/Fragment;)Landroidx/navigation/NavController;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    const/4 v0, 0x0

    .line 14
    if-eqz p2, :cond_0

    .line 15
    .line 16
    invoke-virtual {p2}, Landroidx/navigation/NavController;->getPreviousBackStackEntry()Landroidx/navigation/NavBackStackEntry;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    if-eqz p2, :cond_0

    .line 21
    .line 22
    invoke-virtual {p2}, Landroidx/navigation/NavBackStackEntry;->getSavedStateHandle()Landroidx/lifecycle/SavedStateHandle;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    if-eqz p2, :cond_0

    .line 27
    .line 28
    const-string v1, "recent_list_state"

    .line 29
    .line 30
    invoke-virtual {p2, v1}, Landroidx/lifecycle/SavedStateHandle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    check-cast p2, Landroid/os/Parcelable;

    .line 35
    .line 36
    move-object v8, p2

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    move-object v8, v0

    .line 39
    :goto_0
    sget p2, Le/f;->x7:I

    .line 40
    .line 41
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    move-object v6, p2

    .line 46
    check-cast v6, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 47
    .line 48
    sget p2, Le/f;->U7:I

    .line 49
    .line 50
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    check-cast p2, Landroidx/recyclerview/widget/RecyclerView;

    .line 55
    .line 56
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->p:Landroidx/recyclerview/widget/RecyclerView;

    .line 57
    .line 58
    sget p2, Le/f;->m2:I

    .line 59
    .line 60
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    move-object v7, p2

    .line 65
    check-cast v7, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 66
    .line 67
    sget p2, Le/f;->n6:I

    .line 68
    .line 69
    invoke-virtual {v7, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    sget v1, Le/f;->D9:I

    .line 74
    .line 75
    invoke-virtual {v7, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    move-object v5, v1

    .line 80
    check-cast v5, Landroid/widget/ImageView;

    .line 81
    .line 82
    sget v1, Le/f;->A6:I

    .line 83
    .line 84
    invoke-virtual {v7, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    move-object v4, v1

    .line 89
    check-cast v4, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 90
    .line 91
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/a;->x()Landroid/view/View;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    if-eqz v1, :cond_1

    .line 96
    .line 97
    new-instance v2, Ld2/d;

    .line 98
    .line 99
    invoke-direct {v2, p0}, Ld2/d;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 103
    .line 104
    .line 105
    :cond_1
    if-eqz p2, :cond_2

    .line 106
    .line 107
    new-instance v1, Ld2/e;

    .line 108
    .line 109
    invoke-direct {v1, p1, p0}, Ld2/e;-><init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 113
    .line 114
    .line 115
    :cond_2
    sget-object p2, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;->FadeInFadeOut:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;

    .line 116
    .line 117
    sget v1, Le/f;->l2:I

    .line 118
    .line 119
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    invoke-static {v1}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-static {p2, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    invoke-static {v1}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    sget v2, Le/f;->z9:I

    .line 136
    .line 137
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    sget v3, Le/f;->D9:I

    .line 142
    .line 143
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    sget v9, Le/f;->m9:I

    .line 148
    .line 149
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 150
    .line 151
    .line 152
    move-result-object v9

    .line 153
    sget v10, Le/f;->A6:I

    .line 154
    .line 155
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 156
    .line 157
    .line 158
    move-result-object v10

    .line 159
    filled-new-array {v2, v3, v9, v10}, [Ljava/lang/Integer;

    .line 160
    .line 161
    .line 162
    move-result-object v2

    .line 163
    invoke-static {v2}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    invoke-static {p2, v2}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 168
    .line 169
    .line 170
    move-result-object p2

    .line 171
    invoke-static {p2}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 172
    .line 173
    .line 174
    move-result-object p2

    .line 175
    invoke-virtual {v7, v1, p2}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->i(Ljava/util/Map;Ljava/util/Map;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->d0()LI2/b0;

    .line 179
    .line 180
    .line 181
    move-result-object p2

    .line 182
    invoke-virtual {p2}, LI2/b0;->f()Lg5/l;

    .line 183
    .line 184
    .line 185
    move-result-object p2

    .line 186
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 187
    .line 188
    .line 189
    move-result-object v9

    .line 190
    const-string v1, "getViewLifecycleOwner(...)"

    .line 191
    .line 192
    invoke-static {v9, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    new-instance v10, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E;

    .line 196
    .line 197
    move-object v1, v10

    .line 198
    move-object v2, p0

    .line 199
    move-object v3, p1

    .line 200
    invoke-direct/range {v1 .. v8}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Landroid/view/View;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Landroid/widget/ImageView;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Landroid/os/Parcelable;)V

    .line 201
    .line 202
    .line 203
    new-instance p1, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$F;

    .line 204
    .line 205
    invoke-direct {p1, v10}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$F;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {p2, v9, p1}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->d0()LI2/b0;

    .line 212
    .line 213
    .line 214
    move-result-object p1

    .line 215
    invoke-virtual {p1}, LI2/b0;->g()V

    .line 216
    .line 217
    .line 218
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->d0()LI2/b0;

    .line 219
    .line 220
    .line 221
    move-result-object p1

    .line 222
    const/4 p2, 0x1

    .line 223
    invoke-static {p0, p1, v0, p2, v0}, Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$DefaultImpls;->c(Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;LM5/a;LJ3/k;ILjava/lang/Object;)V

    .line 224
    .line 225
    .line 226
    return-void
.end method

.method public v()Z
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->c(Landroidx/fragment/app/Fragment;)Landroidx/navigation/NavController;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/navigation/NavController;->getPreviousBackStackEntry()Landroidx/navigation/NavBackStackEntry;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Landroidx/navigation/NavBackStackEntry;->getSavedStateHandle()Landroidx/lifecycle/SavedStateHandle;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const-string v1, "recent_list_state"

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroidx/lifecycle/SavedStateHandle;->remove(Ljava/lang/String;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    const-string v1, "is_collapsing_view_collapsed"

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroidx/lifecycle/SavedStateHandle;->remove(Ljava/lang/String;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    :cond_0
    invoke-super {p0}, LZ4/k;->v()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    return v0
.end method
