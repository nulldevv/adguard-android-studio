.class public final LG3/d;
.super Ljava/lang/Object;
.source "TvDialog.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u001aO\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0001\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0003\u0010\u0008\u001a\u00020\u00062\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\"\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012\"\u001b\u0010\u0018\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u0016\u001a\u0004\u0008\u0015\u0010\u0017\u00a8\u0006\u0019"
    }
    d2 = {
        "",
        "name",
        "Landroid/app/Activity;",
        "activity",
        "Landroidx/lifecycle/Lifecycle;",
        "lifecycle",
        "",
        "navGraphId",
        "startDestinationId",
        "Landroid/os/Bundle;",
        "startDestinationArgs",
        "Landroid/view/View;",
        "sourceView",
        "LG3/c;",
        "c",
        "(Ljava/lang/String;Landroid/app/Activity;Landroidx/lifecycle/Lifecycle;IILandroid/os/Bundle;Landroid/view/View;)LG3/c;",
        "LF2/n;",
        "a",
        "LF2/n;",
        "LOG",
        "Lp2/K;",
        "b",
        "Lm6/g;",
        "()Lp2/K;",
        "serialForDialogs",
        "common_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final a:LF2/n;

.field public static final b:Lm6/g;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, LF2/q;->a:LF2/q;

    .line 2
    .line 3
    const-class v1, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogActivity;

    .line 4
    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, LF2/q;->b(Lkotlin/reflect/KClass;)LF2/n;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, LG3/d;->a:LF2/n;

    .line 14
    .line 15
    sget-object v0, LG3/d$a;->e:LG3/d$a;

    .line 16
    .line 17
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, LG3/d;->b:Lm6/g;

    .line 22
    .line 23
    return-void
.end method

.method public static final synthetic a()LF2/n;
    .locals 1

    .line 1
    sget-object v0, LG3/d;->a:LF2/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final b()Lp2/K;
    .locals 1

    .line 1
    sget-object v0, LG3/d;->b:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lp2/K;

    .line 8
    .line 9
    return-object v0
.end method

.method public static final c(Ljava/lang/String;Landroid/app/Activity;Landroidx/lifecycle/Lifecycle;IILandroid/os/Bundle;Landroid/view/View;)LG3/c;
    .locals 13
    .param p3    # I
        .annotation build Landroidx/annotation/NavigationRes;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Landroidx/annotation/IdRes;
        .end annotation
    .end param

    .line 1
    move-object v8, p2

    .line 2
    const-string v0, "name"

    .line 3
    .line 4
    move-object v6, p0

    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v0, "activity"

    .line 9
    .line 10
    move-object v2, p1

    .line 11
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "lifecycle"

    .line 15
    .line 16
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    new-instance v10, LG3/c;

    .line 20
    .line 21
    invoke-direct {v10}, LG3/c;-><init>()V

    .line 22
    .line 23
    .line 24
    new-instance v9, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/DialogLiquidator;

    .line 25
    .line 26
    invoke-direct {v9, v10}, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/DialogLiquidator;-><init>(LG3/c;)V

    .line 27
    .line 28
    .line 29
    sget-object v0, Ly2/d;->a:Ly2/d;

    .line 30
    .line 31
    const-class v1, Lp2/M;

    .line 32
    .line 33
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    const/4 v3, 0x0

    .line 38
    invoke-virtual {v0, v1, v3}, Ly2/d;->f(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Lp2/M;

    .line 43
    .line 44
    invoke-interface {v0}, Lp2/M;->a()Lp2/K;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    new-instance v1, LG3/d$b;

    .line 49
    .line 50
    invoke-direct {v1, p2, v9}, LG3/d$b;-><init>(Landroidx/lifecycle/Lifecycle;Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/DialogLiquidator;)V

    .line 51
    .line 52
    .line 53
    invoke-static {v0, v1}, Lp2/L;->a(Lp2/K;LB6/a;)V

    .line 54
    .line 55
    .line 56
    invoke-static {}, LG3/d;->b()Lp2/K;

    .line 57
    .line 58
    .line 59
    move-result-object v11

    .line 60
    new-instance v12, LG3/d$c;

    .line 61
    .line 62
    move-object v0, v12

    .line 63
    move-object/from16 v1, p6

    .line 64
    .line 65
    move/from16 v3, p3

    .line 66
    .line 67
    move/from16 v4, p4

    .line 68
    .line 69
    move-object/from16 v5, p5

    .line 70
    .line 71
    move-object v7, v10

    .line 72
    invoke-direct/range {v0 .. v9}, LG3/d$c;-><init>(Landroid/view/View;Landroid/app/Activity;IILandroid/os/Bundle;Ljava/lang/String;LG3/c;Landroidx/lifecycle/Lifecycle;Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/DialogLiquidator;)V

    .line 73
    .line 74
    .line 75
    invoke-interface {v11, v12}, Lp2/O;->a(LB6/a;)V

    .line 76
    .line 77
    .line 78
    return-object v10
.end method

.method public static synthetic d(Ljava/lang/String;Landroid/app/Activity;Landroidx/lifecycle/Lifecycle;IILandroid/os/Bundle;Landroid/view/View;ILjava/lang/Object;)LG3/c;
    .locals 7

    .line 1
    and-int/lit8 p8, p7, 0x10

    .line 2
    .line 3
    if-eqz p8, :cond_0

    .line 4
    .line 5
    const/4 p4, 0x0

    .line 6
    :cond_0
    move v4, p4

    .line 7
    and-int/lit8 p4, p7, 0x20

    .line 8
    .line 9
    if-eqz p4, :cond_1

    .line 10
    .line 11
    const/4 p5, 0x0

    .line 12
    :cond_1
    move-object v5, p5

    .line 13
    move-object v0, p0

    .line 14
    move-object v1, p1

    .line 15
    move-object v2, p2

    .line 16
    move v3, p3

    .line 17
    move-object v6, p6

    .line 18
    invoke-static/range {v0 .. v6}, LG3/d;->c(Ljava/lang/String;Landroid/app/Activity;Landroidx/lifecycle/Lifecycle;IILandroid/os/Bundle;Landroid/view/View;)LG3/c;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method
