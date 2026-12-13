.class public final LG3/d$c$a;
.super Lkotlin/jvm/internal/r;
.source "TvDialog.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG3/d$c;->invoke()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LH3/a;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LH3/a;",
        "it",
        "Lm6/E;",
        "a",
        "(LH3/a;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:J

.field public final synthetic i:Lp2/e;

.field public final synthetic j:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Ls2/a;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:Landroidx/lifecycle/Lifecycle;

.field public final synthetic l:Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/DialogLiquidator;


# direct methods
.method public constructor <init>(JLp2/e;Lkotlin/jvm/internal/F;Landroidx/lifecycle/Lifecycle;Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/DialogLiquidator;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lp2/e;",
            "Lkotlin/jvm/internal/F<",
            "Ls2/a;",
            ">;",
            "Landroidx/lifecycle/Lifecycle;",
            "Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/DialogLiquidator;",
            ")V"
        }
    .end annotation

    .line 1
    iput-wide p1, p0, LG3/d$c$a;->e:J

    .line 2
    .line 3
    iput-object p3, p0, LG3/d$c$a;->i:Lp2/e;

    .line 4
    .line 5
    iput-object p4, p0, LG3/d$c$a;->j:Lkotlin/jvm/internal/F;

    .line 6
    .line 7
    iput-object p5, p0, LG3/d$c$a;->k:Landroidx/lifecycle/Lifecycle;

    .line 8
    .line 9
    iput-object p6, p0, LG3/d$c$a;->l:Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/DialogLiquidator;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(LH3/a;)V
    .locals 4

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LH3/a;->a()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    iget-wide v2, p0, LG3/d$c$a;->e:J

    .line 11
    .line 12
    cmp-long p1, v0, v2

    .line 13
    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    iget-object p1, p0, LG3/d$c$a;->i:Lp2/e;

    .line 17
    .line 18
    iget-object v0, p0, LG3/d$c$a;->j:Lkotlin/jvm/internal/F;

    .line 19
    .line 20
    iget-object v0, v0, Lkotlin/jvm/internal/F;->e:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v0, Ls2/a;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    const/4 v2, 0x2

    .line 26
    const/4 v3, 0x0

    .line 27
    invoke-static {p1, v0, v1, v2, v3}, Lp2/e$a;->a(Lp2/e;Ls2/a;ZILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    sget-object p1, Ly2/d;->a:Ly2/d;

    .line 31
    .line 32
    const-class v0, Lp2/M;

    .line 33
    .line 34
    invoke-static {v0}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {p1, v0, v3}, Ly2/d;->f(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    check-cast p1, Lp2/M;

    .line 43
    .line 44
    invoke-interface {p1}, Lp2/M;->a()Lp2/K;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    new-instance v0, LG3/d$c$a$a;

    .line 49
    .line 50
    iget-object v1, p0, LG3/d$c$a;->k:Landroidx/lifecycle/Lifecycle;

    .line 51
    .line 52
    iget-object v2, p0, LG3/d$c$a;->l:Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/DialogLiquidator;

    .line 53
    .line 54
    invoke-direct {v0, v1, v2}, LG3/d$c$a$a;-><init>(Landroidx/lifecycle/Lifecycle;Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/DialogLiquidator;)V

    .line 55
    .line 56
    .line 57
    invoke-static {p1, v0}, Lp2/L;->a(Lp2/K;LB6/a;)V

    .line 58
    .line 59
    .line 60
    :cond_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LH3/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LG3/d$c$a;->a(LH3/a;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
