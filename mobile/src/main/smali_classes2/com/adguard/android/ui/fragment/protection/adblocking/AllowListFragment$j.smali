.class public final Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$j;
.super Lkotlin/jvm/internal/r;
.source "AllowListFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;->V(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V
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
        "b",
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

.field public final synthetic i:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/String;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$j;->e:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$j;->i:Lkotlin/jvm/functions/Function1;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic a(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;Ly4/b;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$j;->c(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;Ly4/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;Ly4/b;)V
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
    invoke-static {p0}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;->H(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;)LI2/g;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    sget-object v0, Lz/e;->AddWebsiteToAllowListDialog:Lz/e;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;->P()Lz/e;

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


# virtual methods
.method public final b(LC4/b;)V
    .locals 5

    .line 1
    const-string v0, "$this$defaultDialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LC4/a;->v()Li5/d;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget v1, Le/l;->h1:I

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Li5/d;->h(I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, LC4/a;->o()LC4/f;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sget v1, Le/l;->i1:I

    .line 20
    .line 21
    invoke-virtual {v0, v1}, LC4/f;->g(I)V

    .line 22
    .line 23
    .line 24
    new-instance v0, Lkotlin/jvm/internal/G;

    .line 25
    .line 26
    invoke-direct {v0}, Lkotlin/jvm/internal/G;-><init>()V

    .line 27
    .line 28
    .line 29
    sget v1, Le/g;->k:I

    .line 30
    .line 31
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$j$a;

    .line 32
    .line 33
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$j;->e:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

    .line 34
    .line 35
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$j;->i:Lkotlin/jvm/functions/Function1;

    .line 36
    .line 37
    invoke-direct {v2, v0, v3, v4}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$j$a;-><init>(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;Lkotlin/jvm/functions/Function1;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v1, v2}, LC4/b;->C(ILkotlin/jvm/functions/Function1;)V

    .line 41
    .line 42
    .line 43
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$j$b;

    .line 44
    .line 45
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$j;->e:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

    .line 46
    .line 47
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$j;->i:Lkotlin/jvm/functions/Function1;

    .line 48
    .line 49
    invoke-direct {v1, v0, v2, v3}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$j$b;-><init>(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;Lkotlin/jvm/functions/Function1;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, v1}, LC4/b;->A(Lkotlin/jvm/functions/Function1;)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$j;->e:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

    .line 56
    .line 57
    new-instance v1, Le2/j;

    .line 58
    .line 59
    invoke-direct {v1, v0}, Le2/j;-><init>(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, v1}, LC4/a;->x(Ly4/d$f;)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$j;->b(LC4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
