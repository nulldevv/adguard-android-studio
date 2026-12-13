.class public final Lcom/adguard/android/ui/fragment/BatteryUsageFragment;
.super LP1/j;
.source "BatteryUsageFragment.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/BatteryUsageFragment$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00a8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0015\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u0000 ^2\u00020\u0001:\u0001_B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J!\u0010\u001a\u001a\u00020\u000e*\u00020\n2\u000c\u0008\u0001\u0010\u0019\u001a\u00020\u0017\"\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u0003J\u0017\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u0016J\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002\u00a2\u0006\u0004\u0008!\u0010\"J\u0017\u0010$\u001a\u00020 2\u0006\u0010#\u001a\u00020\u001eH\u0002\u00a2\u0006\u0004\u0008$\u0010\"J\u0017\u0010&\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u001eH\u0002\u00a2\u0006\u0004\u0008&\u0010\'J\u0017\u0010(\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u001eH\u0002\u00a2\u0006\u0004\u0008(\u0010\'J\u0017\u0010)\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u001eH\u0002\u00a2\u0006\u0004\u0008)\u0010\'R\u001b\u0010/\u001a\u00020*8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008+\u0010,\u001a\u0004\u0008-\u0010.R\u001b\u00104\u001a\u0002008BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u00081\u0010,\u001a\u0004\u00082\u00103R\u001b\u00109\u001a\u0002058BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u00086\u0010,\u001a\u0004\u00087\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008;\u0010<R\u0018\u0010?\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008>\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008@\u0010<R\u0018\u0010C\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008B\u0010<R\u0016\u0010G\u001a\u00020D8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008E\u0010FR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008I\u0010JR\u0016\u0010O\u001a\u00020L8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008M\u0010NR\u0016\u0010S\u001a\u00020P8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008Q\u0010RR\u0016\u0010W\u001a\u00020T8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008U\u0010VR$\u0010]\u001a\u0012\u0012\u0004\u0012\u00020Y0Xj\u0008\u0012\u0004\u0012\u00020Y`Z8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008[\u0010\\\u00a8\u0006`"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/BatteryUsageFragment;",
        "LP1/j;",
        "<init>",
        "()V",
        "Landroid/view/LayoutInflater;",
        "inflater",
        "Landroid/view/ViewGroup;",
        "container",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "Landroid/view/View;",
        "onCreateView",
        "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;",
        "view",
        "Le7/E;",
        "onViewCreated",
        "(Landroid/view/View;Landroid/os/Bundle;)V",
        "onResume",
        "onDestroyView",
        "Lp/a$c;",
        "usage",
        "M",
        "(Lp/a$c;)V",
        "",
        "",
        "ids",
        "E",
        "(Landroid/view/View;[I)V",
        "O",
        "P",
        "",
        "time",
        "",
        "K",
        "(J)Ljava/lang/String;",
        "traffic",
        "L",
        "seconds",
        "G",
        "(J)J",
        "I",
        "J",
        "Lm3/e;",
        "m",
        "Le7/g;",
        "A",
        "()Lm3/e;",
        "bus",
        "Lp/a;",
        "n",
        "F",
        "()Lp/a;",
        "batteryManager",
        "LD1/h;",
        "o",
        "H",
        "()LD1/h;",
        "links",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;",
        "p",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;",
        "cpuForeground",
        "q",
        "cpuBackground",
        "r",
        "mobileData",
        "s",
        "wifiData",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;",
        "t",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;",
        "dailyUsageMah",
        "Landroid/widget/TextView;",
        "u",
        "Landroid/widget/TextView;",
        "dailyUsagePercent",
        "Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;",
        "v",
        "Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;",
        "chartView",
        "Landroidx/core/widget/NestedScrollView;",
        "w",
        "Landroidx/core/widget/NestedScrollView;",
        "usageDetails",
        "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;",
        "x",
        "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;",
        "progress",
        "Ljava/util/ArrayList;",
        "Lp3/a;",
        "Lkotlin/collections/ArrayList;",
        "y",
        "Ljava/util/ArrayList;",
        "subscriptions",
        "z",
        "a",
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
.field public static final z:Lcom/adguard/android/ui/fragment/BatteryUsageFragment$a;


# instance fields
.field public final m:Le7/g;

.field public final n:Le7/g;

.field public final o:Le7/g;

.field public p:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;

.field public q:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;

.field public r:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;

.field public s:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;

.field public t:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

.field public u:Landroid/widget/TextView;

.field public v:Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;

.field public w:Landroidx/core/widget/NestedScrollView;

.field public x:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

.field public final y:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lp3/a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/BatteryUsageFragment$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->z:Lcom/adguard/android/ui/fragment/BatteryUsageFragment$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, LP1/j;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 5
    .line 6
    new-instance v0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment$d;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/BatteryUsageFragment$d;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->m:Le7/g;

    .line 17
    .line 18
    new-instance v0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment$e;

    .line 19
    .line 20
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/BatteryUsageFragment$e;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->n:Le7/g;

    .line 28
    .line 29
    new-instance v0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment$f;

    .line 30
    .line 31
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/BatteryUsageFragment$f;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->o:Le7/g;

    .line 39
    .line 40
    new-instance v0, Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 43
    .line 44
    .line 45
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->y:Ljava/util/ArrayList;

    .line 46
    .line 47
    return-void
.end method

.method private final A()Lm3/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->m:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lm3/e;

    .line 8
    .line 9
    return-object v0
.end method

.method public static synthetic B(Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/BatteryUsageFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->N(Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/BatteryUsageFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic C(Lcom/adguard/android/ui/fragment/BatteryUsageFragment;)Lp/a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->F()Lp/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic D(Lcom/adguard/android/ui/fragment/BatteryUsageFragment;Lp/a$c;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->M(Lp/a$c;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final N(Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/BatteryUsageFragment;Landroid/view/View;)V
    .locals 7

    .line 1
    const-string p2, "this$0"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lg5/k;->a:Lg5/k;

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-string p2, "getContext(...)"

    .line 13
    .line 14
    invoke-static {v1, p2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->H()LD1/h;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-interface {p1}, LD1/h;->b()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    const/16 v5, 0x8

    .line 26
    .line 27
    const/4 v6, 0x0

    .line 28
    const/4 v4, 0x0

    .line 29
    move-object v3, p0

    .line 30
    invoke-static/range {v0 .. v6}, Lg5/k;->F(Lg5/k;Landroid/content/Context;Ljava/lang/String;Landroid/view/View;ZILjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public final varargs E(Landroid/view/View;[I)V
    .locals 4
    .param p2    # [I
        .annotation build Landroidx/annotation/IdRes;
        .end annotation
    .end param

    .line 1
    array-length v0, p2

    .line 2
    const/4 v1, 0x0

    .line 3
    move v2, v1

    .line 4
    :goto_0
    if-ge v2, v0, :cond_1

    .line 5
    .line 6
    aget v3, p2, v2

    .line 7
    .line 8
    invoke-virtual {p1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    if-nez v3, :cond_0

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    invoke-virtual {v3, v1}, Landroid/view/View;->setClickable(Z)V

    .line 16
    .line 17
    .line 18
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    return-void
.end method

.method public final F()Lp/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->n:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lp/a;

    .line 8
    .line 9
    return-object v0
.end method

.method public final G(J)J
    .locals 2

    .line 1
    const/16 v0, 0xe10

    .line 2
    .line 3
    int-to-long v0, v0

    .line 4
    div-long/2addr p1, v0

    .line 5
    return-wide p1
.end method

.method public final H()LD1/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->o:Le7/g;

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

.method public final I(J)J
    .locals 4

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->G(J)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const/16 v2, 0x3c

    .line 6
    .line 7
    int-to-long v2, v2

    .line 8
    mul-long/2addr v0, v2

    .line 9
    mul-long/2addr v0, v2

    .line 10
    sub-long/2addr p1, v0

    .line 11
    div-long/2addr p1, v2

    .line 12
    return-wide p1
.end method

.method public final J(J)J
    .locals 4

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->G(J)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const/16 v2, 0x3c

    .line 6
    .line 7
    int-to-long v2, v2

    .line 8
    mul-long/2addr v0, v2

    .line 9
    mul-long/2addr v0, v2

    .line 10
    sub-long v0, p1, v0

    .line 11
    .line 12
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->I(J)J

    .line 13
    .line 14
    .line 15
    move-result-wide p1

    .line 16
    mul-long/2addr p1, v2

    .line 17
    sub-long/2addr v0, p1

    .line 18
    return-wide v0
.end method

.method public final K(J)Ljava/lang/String;
    .locals 11

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->G(J)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->I(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide v2

    .line 9
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->J(J)J

    .line 10
    .line 11
    .line 12
    move-result-wide p1

    .line 13
    const-wide/16 v4, 0x0

    .line 14
    .line 15
    cmp-long v4, v0, v4

    .line 16
    .line 17
    if-lez v4, :cond_0

    .line 18
    .line 19
    sget v6, Le/l;->d4:I

    .line 20
    .line 21
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    filled-new-array {v0, v1, p1}, [Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v7

    .line 37
    const/4 v9, 0x4

    .line 38
    const/4 v10, 0x0

    .line 39
    const/4 v8, 0x0

    .line 40
    move-object v5, p0

    .line 41
    invoke-static/range {v5 .. v10}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    sget v1, Le/l;->e4:I

    .line 47
    .line 48
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    filled-new-array {v0, p1}, [Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    const/4 v4, 0x4

    .line 61
    const/4 v5, 0x0

    .line 62
    const/4 v3, 0x0

    .line 63
    move-object v0, p0

    .line 64
    invoke-static/range {v0 .. v5}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    :goto_0
    return-object p1
.end method

.method public final L(J)Ljava/lang/String;
    .locals 6

    .line 1
    sget-object v0, Lt2/c;->c:Lt2/c$a;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lt2/c$a;->d(J)Lt2/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lt2/c;->b()Lt2/c$b;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p2}, Lt2/c$b;->getPlaceholderId()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-virtual {p1}, Lt2/c;->a()D

    .line 16
    .line 17
    .line 18
    move-result-wide p1

    .line 19
    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    const/4 v4, 0x4

    .line 28
    const/4 v5, 0x0

    .line 29
    const/4 v3, 0x0

    .line 30
    move-object v0, p0

    .line 31
    invoke-static/range {v0 .. v5}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    return-object p1
.end method

.method public final M(Lp/a$c;)V
    .locals 13

    .line 1
    invoke-virtual {p1}, Lp/a$c;->b()Lp/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lp/b;->i()D

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    invoke-virtual {p1}, Lp/a$c;->b()Lp/b;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v2}, Lp/b;->c()D

    .line 14
    .line 15
    .line 16
    move-result-wide v2

    .line 17
    add-double/2addr v0, v2

    .line 18
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->t:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    if-nez v2, :cond_0

    .line 22
    .line 23
    const-string v2, "dailyUsageMah"

    .line 24
    .line 25
    invoke-static {v2}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    move-object v2, v3

    .line 29
    :cond_0
    sget v5, Le/l;->c4:I

    .line 30
    .line 31
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    filled-new-array {v4}, [Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v6

    .line 39
    const/4 v8, 0x4

    .line 40
    const/4 v9, 0x0

    .line 41
    const/4 v7, 0x0

    .line 42
    move-object v4, p0

    .line 43
    invoke-static/range {v4 .. v9}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    invoke-virtual {v2, v4}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleSummary(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->u:Landroid/widget/TextView;

    .line 51
    .line 52
    if-nez v2, :cond_1

    .line 53
    .line 54
    const-string v2, "dailyUsagePercent"

    .line 55
    .line 56
    invoke-static {v2}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    move-object v2, v3

    .line 60
    :cond_1
    sget v5, Le/l;->f4:I

    .line 61
    .line 62
    const/16 v4, 0x64

    .line 63
    .line 64
    int-to-double v6, v4

    .line 65
    mul-double/2addr v0, v6

    .line 66
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->F()Lp/a;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    invoke-virtual {v4}, Lp/a;->m()D

    .line 71
    .line 72
    .line 73
    move-result-wide v6

    .line 74
    div-double/2addr v0, v6

    .line 75
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v6

    .line 83
    const/4 v8, 0x4

    .line 84
    const/4 v9, 0x0

    .line 85
    const/4 v7, 0x0

    .line 86
    move-object v4, p0

    .line 87
    invoke-static/range {v4 .. v9}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 92
    .line 93
    .line 94
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->p:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;

    .line 95
    .line 96
    const/4 v1, 0x2

    .line 97
    if-eqz v0, :cond_2

    .line 98
    .line 99
    invoke-virtual {p1}, Lp/a$c;->b()Lp/b;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    invoke-virtual {v2}, Lp/b;->e()J

    .line 104
    .line 105
    .line 106
    move-result-wide v4

    .line 107
    invoke-virtual {p1}, Lp/a$c;->b()Lp/b;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    invoke-virtual {v2}, Lp/b;->k()J

    .line 112
    .line 113
    .line 114
    move-result-wide v6

    .line 115
    add-long/2addr v4, v6

    .line 116
    invoke-virtual {p0, v4, v5}, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->K(J)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    invoke-static {v0, v2, v3, v1, v3}, Lp5/e$a;->a(Lp5/e;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    :cond_2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->q:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;

    .line 124
    .line 125
    if-eqz v0, :cond_3

    .line 126
    .line 127
    invoke-virtual {p1}, Lp/a$c;->b()Lp/b;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    invoke-virtual {v2}, Lp/b;->b()J

    .line 132
    .line 133
    .line 134
    move-result-wide v4

    .line 135
    invoke-virtual {p1}, Lp/a$c;->b()Lp/b;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    invoke-virtual {v2}, Lp/b;->h()J

    .line 140
    .line 141
    .line 142
    move-result-wide v6

    .line 143
    add-long/2addr v4, v6

    .line 144
    invoke-virtual {p0, v4, v5}, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->K(J)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    invoke-static {v0, v2, v3, v1, v3}, Lp5/e$a;->a(Lp5/e;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    :cond_3
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->r:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;

    .line 152
    .line 153
    if-eqz v0, :cond_4

    .line 154
    .line 155
    invoke-virtual {p1}, Lp/a$c;->b()Lp/b;

    .line 156
    .line 157
    .line 158
    move-result-object v2

    .line 159
    invoke-virtual {v2}, Lp/b;->f()J

    .line 160
    .line 161
    .line 162
    move-result-wide v4

    .line 163
    invoke-virtual {p0, v4, v5}, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->L(J)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    invoke-static {v0, v2, v3, v1, v3}, Lp5/e$a;->a(Lp5/e;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V

    .line 168
    .line 169
    .line 170
    :cond_4
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->s:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;

    .line 171
    .line 172
    if-eqz v0, :cond_5

    .line 173
    .line 174
    invoke-virtual {p1}, Lp/a$c;->b()Lp/b;

    .line 175
    .line 176
    .line 177
    move-result-object v2

    .line 178
    invoke-virtual {v2}, Lp/b;->l()J

    .line 179
    .line 180
    .line 181
    move-result-wide v4

    .line 182
    invoke-virtual {p0, v4, v5}, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->L(J)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v2

    .line 186
    invoke-static {v0, v2, v3, v1, v3}, Lp5/e$a;->a(Lp5/e;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    :cond_5
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->P(Lp/a$c;)V

    .line 190
    .line 191
    .line 192
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->w:Landroidx/core/widget/NestedScrollView;

    .line 193
    .line 194
    if-nez p1, :cond_6

    .line 195
    .line 196
    const-string p1, "usageDetails"

    .line 197
    .line 198
    invoke-static {p1}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    move-object v4, v3

    .line 202
    goto :goto_0

    .line 203
    :cond_6
    move-object v4, p1

    .line 204
    :goto_0
    const/16 v11, 0x1e

    .line 205
    .line 206
    const/4 v12, 0x0

    .line 207
    const/4 v5, 0x0

    .line 208
    const-wide/16 v6, 0x0

    .line 209
    .line 210
    const-wide/16 v8, 0x0

    .line 211
    .line 212
    const/4 v10, 0x0

    .line 213
    invoke-static/range {v4 .. v12}, Lh5/a;->g(Landroid/view/View;ZJJLt7/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 214
    .line 215
    .line 216
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->x:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 217
    .line 218
    const-string v0, "progress"

    .line 219
    .line 220
    if-nez p1, :cond_7

    .line 221
    .line 222
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    move-object v4, v3

    .line 226
    goto :goto_1

    .line 227
    :cond_7
    move-object v4, p1

    .line 228
    :goto_1
    const/16 v11, 0x1e

    .line 229
    .line 230
    const/4 v12, 0x0

    .line 231
    const/4 v5, 0x0

    .line 232
    const-wide/16 v6, 0x0

    .line 233
    .line 234
    const-wide/16 v8, 0x0

    .line 235
    .line 236
    const/4 v10, 0x0

    .line 237
    invoke-static/range {v4 .. v12}, Lh5/a;->k(Landroid/view/View;ZJJLt7/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 238
    .line 239
    .line 240
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->x:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 241
    .line 242
    if-nez p1, :cond_8

    .line 243
    .line 244
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    goto :goto_2

    .line 248
    :cond_8
    move-object v3, p1

    .line 249
    :goto_2
    invoke-virtual {v3}, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;->e()V

    .line 250
    .line 251
    .line 252
    return-void
.end method

.method public final O()V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lh5/a;->a:Lh5/a;

    .line 4
    .line 5
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->w:Landroidx/core/widget/NestedScrollView;

    .line 6
    .line 7
    const/4 v9, 0x0

    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    const-string v2, "usageDetails"

    .line 11
    .line 12
    invoke-static {v2}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    move-object v2, v9

    .line 16
    :cond_0
    const/4 v7, 0x6

    .line 17
    const/4 v8, 0x0

    .line 18
    const-wide/16 v3, 0x0

    .line 19
    .line 20
    const-wide/16 v5, 0x0

    .line 21
    .line 22
    invoke-static/range {v1 .. v8}, Lh5/a;->w(Lh5/a;Landroid/view/View;JJILjava/lang/Object;)Landroid/animation/Animator;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->x:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 27
    .line 28
    const-string v3, "progress"

    .line 29
    .line 30
    if-nez v2, :cond_1

    .line 31
    .line 32
    invoke-static {v3}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    move-object v2, v9

    .line 36
    :cond_1
    invoke-virtual {v2}, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;->d()V

    .line 37
    .line 38
    .line 39
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->x:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 40
    .line 41
    if-nez v2, :cond_2

    .line 42
    .line 43
    invoke-static {v3}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    move-object v10, v9

    .line 47
    goto :goto_0

    .line 48
    :cond_2
    move-object v10, v2

    .line 49
    :goto_0
    const/16 v17, 0x1e

    .line 50
    .line 51
    const/16 v18, 0x0

    .line 52
    .line 53
    const/4 v11, 0x0

    .line 54
    const-wide/16 v12, 0x0

    .line 55
    .line 56
    const-wide/16 v14, 0x0

    .line 57
    .line 58
    const/16 v16, 0x0

    .line 59
    .line 60
    invoke-static/range {v10 .. v18}, Lh5/a;->g(Landroid/view/View;ZJJLt7/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 61
    .line 62
    .line 63
    new-instance v2, Ljava/util/Date;

    .line 64
    .line 65
    invoke-direct {v2}, Ljava/util/Date;-><init>()V

    .line 66
    .line 67
    .line 68
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    invoke-virtual {v3, v2}, Ljava/util/Calendar;->setTime(Ljava/util/Date;)V

    .line 73
    .line 74
    .line 75
    const/4 v4, 0x5

    .line 76
    const/4 v5, -0x1

    .line 77
    invoke-virtual {v3, v4, v5}, Ljava/util/Calendar;->add(II)V

    .line 78
    .line 79
    .line 80
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->F()Lp/a;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    invoke-virtual {v3}, Ljava/util/Calendar;->getTime()Ljava/util/Date;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    const-string v5, "getTime(...)"

    .line 89
    .line 90
    invoke-static {v3, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v4, v3, v2}, Lp/a;->v(Ljava/util/Date;Ljava/util/Date;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v1}, Landroid/animation/Animator;->start()V

    .line 97
    .line 98
    .line 99
    return-void
.end method

.method public final P(Lp/a$c;)V
    .locals 10

    .line 1
    invoke-virtual {p1}, Lp/a$c;->a()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Ljava/util/Map$Entry;

    .line 33
    .line 34
    new-instance v3, Lm5/j;

    .line 35
    .line 36
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    check-cast v4, Ljava/util/Date;

    .line 41
    .line 42
    invoke-virtual {v4}, Ljava/util/Date;->getTime()J

    .line 43
    .line 44
    .line 45
    move-result-wide v4

    .line 46
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    check-cast v6, Lp/b;

    .line 51
    .line 52
    invoke-virtual {v6}, Lp/b;->i()D

    .line 53
    .line 54
    .line 55
    move-result-wide v6

    .line 56
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    check-cast v2, Lp/b;

    .line 61
    .line 62
    invoke-virtual {v2}, Lp/b;->c()D

    .line 63
    .line 64
    .line 65
    move-result-wide v8

    .line 66
    add-double/2addr v6, v8

    .line 67
    invoke-direct {v3, v4, v5, v6, v7}, Lm5/j;-><init>(JD)V

    .line 68
    .line 69
    .line 70
    invoke-interface {v1, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_0
    invoke-static {v1}, Lf7/q;->b1(Ljava/util/Collection;)Ljava/util/List;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->v:Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;

    .line 79
    .line 80
    const/4 v2, 0x0

    .line 81
    if-nez v1, :cond_1

    .line 82
    .line 83
    const-string v1, "chartView"

    .line 84
    .line 85
    invoke-static {v1}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    move-object v1, v2

    .line 89
    :cond_1
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->w:Landroidx/core/widget/NestedScrollView;

    .line 90
    .line 91
    if-nez v3, :cond_2

    .line 92
    .line 93
    const-string v3, "usageDetails"

    .line 94
    .line 95
    invoke-static {v3}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_2
    move-object v2, v3

    .line 100
    :goto_1
    new-instance v3, Lcom/adguard/android/ui/fragment/BatteryUsageFragment$c;

    .line 101
    .line 102
    invoke-direct {v3, v0, p1, p0}, Lcom/adguard/android/ui/fragment/BatteryUsageFragment$c;-><init>(Ljava/util/List;Lp/a$c;Lcom/adguard/android/ui/fragment/BatteryUsageFragment;)V

    .line 103
    .line 104
    .line 105
    invoke-static {v1, v2, v3}, Lw4/c;->a(Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;)V

    .line 106
    .line 107
    .line 108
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
    sget p3, Le/g;->r0:I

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
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->A()Lm3/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->y:Ljava/util/ArrayList;

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    invoke-static {v0, v1, v4, v2, v3}, Lm3/e$a;->c(Lm3/e;Ljava/util/List;ZILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onResume()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->O()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 6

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
    sget p2, Le/f;->A2:I

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;

    .line 16
    .line 17
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->p:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;

    .line 18
    .line 19
    sget p2, Le/f;->z2:I

    .line 20
    .line 21
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;

    .line 26
    .line 27
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->q:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;

    .line 28
    .line 29
    sget p2, Le/f;->M6:I

    .line 30
    .line 31
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;

    .line 36
    .line 37
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->r:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;

    .line 38
    .line 39
    sget p2, Le/f;->W9:I

    .line 40
    .line 41
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;

    .line 46
    .line 47
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->s:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;

    .line 48
    .line 49
    sget p2, Le/f;->r1:I

    .line 50
    .line 51
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    const-string v0, "findViewById(...)"

    .line 56
    .line 57
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 61
    .line 62
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->t:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 63
    .line 64
    sget p2, Le/f;->s1:I

    .line 65
    .line 66
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    check-cast p2, Landroid/widget/TextView;

    .line 74
    .line 75
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->u:Landroid/widget/TextView;

    .line 76
    .line 77
    sget p2, Le/f;->X1:I

    .line 78
    .line 79
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;

    .line 87
    .line 88
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->v:Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;

    .line 89
    .line 90
    sget p2, Le/f;->x7:I

    .line 91
    .line 92
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 100
    .line 101
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->x:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 102
    .line 103
    sget p2, Le/f;->O9:I

    .line 104
    .line 105
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 106
    .line 107
    .line 108
    move-result-object p2

    .line 109
    move-object v0, p2

    .line 110
    check-cast v0, Landroidx/core/widget/NestedScrollView;

    .line 111
    .line 112
    invoke-static {v0}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    const/4 v1, 0x0

    .line 116
    new-array v1, v1, [Landroid/view/View;

    .line 117
    .line 118
    const/4 v2, 0x0

    .line 119
    const/4 v3, 0x2

    .line 120
    invoke-static {v0, v1, v2, v3, v2}, LW4/o;->h(Landroid/view/View;[Landroid/view/View;Landroid/view/View;ILjava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    const-string v1, "apply(...)"

    .line 124
    .line 125
    invoke-static {p2, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->w:Landroidx/core/widget/NestedScrollView;

    .line 129
    .line 130
    sget p2, Le/f;->m2:I

    .line 131
    .line 132
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 133
    .line 134
    .line 135
    move-result-object p2

    .line 136
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 137
    .line 138
    sget-object v0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;->FadeInFadeOut:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;

    .line 139
    .line 140
    sget v1, Le/f;->l2:I

    .line 141
    .line 142
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    invoke-static {v1}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    invoke-static {v1}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    sget v2, Le/f;->z9:I

    .line 159
    .line 160
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    sget v3, Le/f;->V5:I

    .line 165
    .line 166
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 167
    .line 168
    .line 169
    move-result-object v3

    .line 170
    sget v4, Le/f;->m9:I

    .line 171
    .line 172
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 173
    .line 174
    .line 175
    move-result-object v4

    .line 176
    filled-new-array {v2, v3, v4}, [Ljava/lang/Integer;

    .line 177
    .line 178
    .line 179
    move-result-object v2

    .line 180
    invoke-static {v2}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 181
    .line 182
    .line 183
    move-result-object v2

    .line 184
    invoke-static {v0, v2}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    invoke-static {v0}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    invoke-virtual {p2, v1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->i(Ljava/util/Map;Ljava/util/Map;)V

    .line 193
    .line 194
    .line 195
    sget p2, Le/f;->n6:I

    .line 196
    .line 197
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 198
    .line 199
    .line 200
    move-result-object p2

    .line 201
    check-cast p2, Landroid/widget/ImageView;

    .line 202
    .line 203
    new-instance v0, LP1/k;

    .line 204
    .line 205
    invoke-direct {v0, p2, p0}, LP1/k;-><init>(Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/BatteryUsageFragment;)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 209
    .line 210
    .line 211
    sget p2, Le/f;->r1:I

    .line 212
    .line 213
    sget v0, Le/f;->A2:I

    .line 214
    .line 215
    sget v1, Le/f;->z2:I

    .line 216
    .line 217
    sget v2, Le/f;->M6:I

    .line 218
    .line 219
    sget v3, Le/f;->W9:I

    .line 220
    .line 221
    filled-new-array {p2, v0, v1, v2, v3}, [I

    .line 222
    .line 223
    .line 224
    move-result-object p2

    .line 225
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->E(Landroid/view/View;[I)V

    .line 226
    .line 227
    .line 228
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->y:Ljava/util/ArrayList;

    .line 229
    .line 230
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/BatteryUsageFragment;->A()Lm3/e;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    new-instance v5, Lcom/adguard/android/ui/fragment/BatteryUsageFragment$b;

    .line 235
    .line 236
    invoke-direct {v5, p0}, Lcom/adguard/android/ui/fragment/BatteryUsageFragment$b;-><init>(Ljava/lang/Object;)V

    .line 237
    .line 238
    .line 239
    const-class p2, Lp/a$c;

    .line 240
    .line 241
    invoke-static {p2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 242
    .line 243
    .line 244
    move-result-object v1

    .line 245
    const/4 v2, 0x1

    .line 246
    const/4 v3, 0x0

    .line 247
    const/4 v4, 0x1

    .line 248
    invoke-interface/range {v0 .. v5}, Lm3/e;->b(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Lp3/a;

    .line 249
    .line 250
    .line 251
    move-result-object p2

    .line 252
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 253
    .line 254
    .line 255
    return-void
.end method
