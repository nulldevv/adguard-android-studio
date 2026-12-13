.class public final Lcom/adguard/android/ui/fragment/HomeFragment$G$a;
.super Lkotlin/jvm/internal/r;
.source "HomeFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/HomeFragment$G;->a(Lt7/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LC4/b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LC4/b;",
        "Le7/E;",
        "c",
        "(LC4/b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/HomeFragment;

.field public final synthetic i:LI2/G$i$b;

.field public final synthetic j:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/HomeFragment;LI2/G$i$b;Lt7/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/ui/fragment/HomeFragment;",
            "LI2/G$i$b;",
            "Lt7/a<",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$G$a;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/HomeFragment$G$a;->i:LI2/G$i$b;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/HomeFragment$G$a;->j:Lt7/a;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static synthetic a(Lt7/a;Ly4/b;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$G$a;->d(Lt7/a;Ly4/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/adguard/android/ui/fragment/HomeFragment;LI2/G$i$b;Lt7/a;Ly4/b;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/HomeFragment$G$a;->e(Lcom/adguard/android/ui/fragment/HomeFragment;LI2/G$i$b;Lt7/a;Ly4/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final d(Lt7/a;Ly4/b;)V
    .locals 1

    .line 1
    const-string v0, "$sendModalPageView"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "it"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p0}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static final e(Lcom/adguard/android/ui/fragment/HomeFragment;LI2/G$i$b;Lt7/a;Ly4/b;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$config"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "$queueElementDoneHandler"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "it"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-static {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->K(Lcom/adguard/android/ui/fragment/HomeFragment;)LI2/G;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p0}, LI2/G;->a0()LI2/G$j;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p0, p1}, LI2/G$j;->g(LI2/G$i;)V

    .line 30
    .line 31
    .line 32
    invoke-interface {p2}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    return-void
.end method


# virtual methods
.method public final c(LC4/b;)V
    .locals 4

    .line 1
    const-string v0, "$this$defaultDialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/adguard/android/ui/fragment/HomeFragment$G$a$b;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$G$a;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 9
    .line 10
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/HomeFragment$G$a$b;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;)V

    .line 11
    .line 12
    .line 13
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/b;->b(Lkotlin/jvm/functions/Function2;)Lt7/a;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p1}, LC4/a;->v()Li5/d;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    sget v2, Le/l;->Qb:I

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Li5/d;->h(I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1}, LC4/a;->o()LC4/f;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    sget v2, Le/l;->Pb:I

    .line 31
    .line 32
    invoke-virtual {v1, v2}, LC4/f;->g(I)V

    .line 33
    .line 34
    .line 35
    sget v1, Le/g;->k5:I

    .line 36
    .line 37
    new-instance v2, Lcom/adguard/android/ui/fragment/HomeFragment$G$a$a;

    .line 38
    .line 39
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/HomeFragment$G$a;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 40
    .line 41
    invoke-direct {v2, v3}, Lcom/adguard/android/ui/fragment/HomeFragment$G$a$a;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, v1, v2}, LC4/b;->C(ILkotlin/jvm/functions/Function1;)V

    .line 45
    .line 46
    .line 47
    new-instance v1, LP1/j0;

    .line 48
    .line 49
    invoke-direct {v1, v0}, LP1/j0;-><init>(Lt7/a;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, v1}, LC4/a;->x(Ly4/d$f;)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$G$a;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 56
    .line 57
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$G$a;->i:LI2/G$i$b;

    .line 58
    .line 59
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/HomeFragment$G$a;->j:Lt7/a;

    .line 60
    .line 61
    new-instance v3, LP1/k0;

    .line 62
    .line 63
    invoke-direct {v3, v0, v1, v2}, LP1/k0;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;LI2/G$i$b;Lt7/a;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1, v3}, LC4/a;->w(Ly4/d$c;)V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$G$a;->c(LC4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
