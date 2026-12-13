.class public final Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$k;
.super Lkotlin/jvm/internal/r;
.source "AllowListFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;->Y(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)V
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
        "a",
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
.field public final synthetic e:Ljava/lang/String;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

.field public final synthetic j:Z

.field public final synthetic k:Lkotlin/jvm/functions/Function1;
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
.method public constructor <init>(Ljava/lang/String;Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;ZLkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;",
            "Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$k;->e:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$k;->i:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$k;->j:Z

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$k;->k:Lkotlin/jvm/functions/Function1;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(LC4/b;)V
    .locals 9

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
    sget v1, Le/l;->p1:I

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
    sget v1, Le/l;->l1:I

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
    new-instance v8, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$k$a;

    .line 32
    .line 33
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$k;->e:Ljava/lang/String;

    .line 34
    .line 35
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$k;->i:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

    .line 36
    .line 37
    iget-boolean v6, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$k;->j:Z

    .line 38
    .line 39
    iget-object v7, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$k;->k:Lkotlin/jvm/functions/Function1;

    .line 40
    .line 41
    move-object v2, v8

    .line 42
    move-object v3, v0

    .line 43
    invoke-direct/range {v2 .. v7}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$k$a;-><init>(Lkotlin/jvm/internal/G;Ljava/lang/String;Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;ZLkotlin/jvm/functions/Function1;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1, v1, v8}, LC4/b;->C(ILkotlin/jvm/functions/Function1;)V

    .line 47
    .line 48
    .line 49
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$k$b;

    .line 50
    .line 51
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$k;->i:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

    .line 52
    .line 53
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$k;->e:Ljava/lang/String;

    .line 54
    .line 55
    iget-boolean v6, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$k;->j:Z

    .line 56
    .line 57
    iget-object v7, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$k;->k:Lkotlin/jvm/functions/Function1;

    .line 58
    .line 59
    move-object v2, v1

    .line 60
    invoke-direct/range {v2 .. v7}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$k$b;-><init>(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1, v1}, LC4/b;->A(Lkotlin/jvm/functions/Function1;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$k;->a(LC4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
