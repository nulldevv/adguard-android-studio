.class public final Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$d$a;
.super Lkotlin/jvm/internal/r;
.source "AdBlockingFragment.kt"

# interfaces
.implements Lt7/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$d;-><init>(Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;Ljava/util/List;LX4/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/o<",
        "LN4/e0$a;",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;",
        "LN4/P$b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0008\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n\u00a2\u0006\u0004\u0008\u0008\u0010\t"
    }
    d2 = {
        "LN4/e0$a;",
        "LN4/e0;",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;",
        "view",
        "LN4/P$b;",
        "LN4/P;",
        "<anonymous parameter 1>",
        "Le7/E;",
        "b",
        "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LX4/a;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;

.field public final synthetic j:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lp1/d;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LX4/a;Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LX4/a;",
            "Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;",
            "Ljava/util/List<",
            "+",
            "Lp1/d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$d$a;->e:LX4/a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$d$a;->i:Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$d$a;->j:Ljava/util/List;

    .line 6
    .line 7
    const/4 p1, 0x3

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static synthetic a(Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;Ljava/util/List;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$d$a;->c(Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;Ljava/util/List;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;Ljava/util/List;Landroid/view/View;)V
    .locals 4

    .line 1
    const-string p2, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p2, "$enabledFilters"

    .line 7
    .line 8
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget p2, Le/f;->f5:I

    .line 12
    .line 13
    filled-new-array {p2}, [I

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    sget v0, Le/f;->I4:I

    .line 18
    .line 19
    new-instance v1, Landroid/os/Bundle;

    .line 20
    .line 21
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 22
    .line 23
    .line 24
    new-instance v2, Ljava/util/ArrayList;

    .line 25
    .line 26
    const/16 v3, 0xa

    .line 27
    .line 28
    invoke-static {p1, v3}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 33
    .line 34
    .line 35
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    if-eqz v3, :cond_0

    .line 44
    .line 45
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    check-cast v3, Lp1/d;

    .line 50
    .line 51
    invoke-virtual {v3}, Lp1/d;->b()I

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    new-instance p1, Ljava/util/ArrayList;

    .line 64
    .line 65
    invoke-direct {p1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 66
    .line 67
    .line 68
    const-string v2, "filter_ids"

    .line 69
    .line 70
    invoke-virtual {v1, v2, p1}, Landroid/os/Bundle;->putIntegerArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;->K()Lz/e;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-static {v1, p1}, Lx3/c;->i(Landroid/os/Bundle;LJ3/k;)Landroid/os/Bundle;

    .line 78
    .line 79
    .line 80
    sget-object p1, Le7/E;->a:Le7/E;

    .line 81
    .line 82
    invoke-static {p0, p2, v0, v1}, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;->F(Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;[IILandroid/os/Bundle;)V

    .line 83
    .line 84
    .line 85
    return-void
.end method


# virtual methods
.method public final b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V
    .locals 8

    .line 1
    const-string v0, "$this$null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "view"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "<anonymous parameter 1>"

    .line 12
    .line 13
    invoke-static {p3, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget p1, Le/e;->l1:I

    .line 17
    .line 18
    const/4 p3, 0x0

    .line 19
    const/4 v0, 0x2

    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-static {p2, p1, p3, v0, v1}, Lp5/l$a;->a(Lp5/l;IZILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$d$a;->e:LX4/a;

    .line 25
    .line 26
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setStartIconTintByColorStrategy(LX4/a;)V

    .line 27
    .line 28
    .line 29
    sget p1, Le/l;->w0:I

    .line 30
    .line 31
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleTitle(I)V

    .line 32
    .line 33
    .line 34
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$d$a;->i:Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;

    .line 35
    .line 36
    sget v3, Le/l;->s0:I

    .line 37
    .line 38
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$d$a;->j:Ljava/util/List;

    .line 39
    .line 40
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    const/4 v6, 0x4

    .line 53
    const/4 v7, 0x0

    .line 54
    const/4 v5, 0x0

    .line 55
    invoke-static/range {v2 .. v7}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleSummary(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    sget p1, Le/e;->j0:I

    .line 63
    .line 64
    invoke-static {p2, p1, p3, v0, v1}, Lp5/d$a;->a(Lp5/d;IZILjava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$d$a;->i:Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;

    .line 68
    .line 69
    iget-object p3, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$d$a;->j:Ljava/util/List;

    .line 70
    .line 71
    new-instance v0, Le2/c;

    .line 72
    .line 73
    invoke-direct {v0, p1, p3}, Le2/c;-><init>(Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;Ljava/util/List;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p2, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/e0$a;

    .line 2
    .line 3
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 4
    .line 5
    check-cast p3, LN4/P$b;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$d$a;->b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
