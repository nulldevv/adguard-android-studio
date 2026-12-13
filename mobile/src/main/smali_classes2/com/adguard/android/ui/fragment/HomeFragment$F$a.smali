.class public final Lcom/adguard/android/ui/fragment/HomeFragment$F$a;
.super Lkotlin/jvm/internal/r;
.source "HomeFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/HomeFragment$F;->a(Lt7/a;)V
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

.field public final synthetic i:LI2/G$i$a$c;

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
.method public constructor <init>(Lcom/adguard/android/ui/fragment/HomeFragment;LI2/G$i$a$c;Lt7/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/ui/fragment/HomeFragment;",
            "LI2/G$i$a$c;",
            "Lt7/a<",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$F$a;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/HomeFragment$F$a;->i:LI2/G$i$a$c;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/HomeFragment$F$a;->j:Lt7/a;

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

.method public static synthetic a(Lcom/adguard/android/ui/fragment/HomeFragment;LI2/G$i$a$c;Lt7/a;Ly4/b;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/HomeFragment$F$a;->e(Lcom/adguard/android/ui/fragment/HomeFragment;LI2/G$i$a$c;Lt7/a;Ly4/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/adguard/android/ui/fragment/HomeFragment;Ly4/b;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$F$a;->d(Lcom/adguard/android/ui/fragment/HomeFragment;Ly4/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final d(Lcom/adguard/android/ui/fragment/HomeFragment;Ly4/b;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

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
    invoke-static {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->K(Lcom/adguard/android/ui/fragment/HomeFragment;)LI2/G;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    sget-object v0, Lz/e;->ShieldsDoubledVpnDialog:Lz/e;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->f0()Lz/e;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p1, v0, p0}, LM5/a;->b(LJ3/k;LJ3/k;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public static final e(Lcom/adguard/android/ui/fragment/HomeFragment;LI2/G$i$a$c;Lt7/a;Ly4/b;)V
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
    sget v0, Le/g;->h5:I

    .line 7
    .line 8
    sget-object v1, Lcom/adguard/android/ui/fragment/HomeFragment$F$a$a;->e:Lcom/adguard/android/ui/fragment/HomeFragment$F$a$a;

    .line 9
    .line 10
    invoke-virtual {p1, v0, v1}, LC4/b;->C(ILkotlin/jvm/functions/Function1;)V

    .line 11
    .line 12
    .line 13
    sget-object v0, Lcom/adguard/android/ui/fragment/HomeFragment$F$a$b;->e:Lcom/adguard/android/ui/fragment/HomeFragment$F$a$b;

    .line 14
    .line 15
    invoke-virtual {p1, v0}, LC4/b;->A(Lkotlin/jvm/functions/Function1;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$F$a;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 19
    .line 20
    new-instance v1, LP1/g0;

    .line 21
    .line 22
    invoke-direct {v1, v0}, LP1/g0;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v1}, LC4/a;->x(Ly4/d$f;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$F$a;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 29
    .line 30
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$F$a;->i:LI2/G$i$a$c;

    .line 31
    .line 32
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/HomeFragment$F$a;->j:Lt7/a;

    .line 33
    .line 34
    new-instance v3, LP1/h0;

    .line 35
    .line 36
    invoke-direct {v3, v0, v1, v2}, LP1/h0;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;LI2/G$i$a$c;Lt7/a;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v3}, LC4/a;->w(Ly4/d$c;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$F$a;->c(LC4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
