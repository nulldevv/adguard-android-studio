.class public final Lcom/adguard/android/ui/fragment/HomeFragment$i$w$a;
.super Lkotlin/jvm/internal/r;
.source "HomeFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/HomeFragment$i$w;->b(LC4/k;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LD4/q<",
        "Lcom/adguard/android/management/protection/PauseDuration;",
        ">;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u0002*\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LD4/q;",
        "Lcom/adguard/android/management/protection/PauseDuration;",
        "Le7/E;",
        "a",
        "(LD4/q;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/management/protection/PauseDuration;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/HomeFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/management/protection/PauseDuration;Lcom/adguard/android/ui/fragment/HomeFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$w$a;->e:Lcom/adguard/android/management/protection/PauseDuration;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$w$a;->i:Lcom/adguard/android/ui/fragment/HomeFragment;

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


# virtual methods
.method public final a(LD4/q;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LD4/q<",
            "Lcom/adguard/android/management/protection/PauseDuration;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "$this$recycler"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/adguard/android/management/protection/PauseDuration;->getEntries()Lm7/a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p1, v0}, LD4/q;->f(Ljava/util/List;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$w$a;->e:Lcom/adguard/android/management/protection/PauseDuration;

    .line 14
    .line 15
    invoke-virtual {p1, v0}, LD4/q;->e(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    sget-object v0, Lcom/adguard/android/ui/fragment/HomeFragment$i$w$a$a;->e:Lcom/adguard/android/ui/fragment/HomeFragment$i$w$a$a;

    .line 19
    .line 20
    invoke-virtual {p1, v0}, LD4/q;->c(Lkotlin/jvm/functions/Function2;)V

    .line 21
    .line 22
    .line 23
    new-instance v0, Lcom/adguard/android/ui/fragment/HomeFragment$i$w$a$b;

    .line 24
    .line 25
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$w$a;->i:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 26
    .line 27
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/HomeFragment$i$w$a$b;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, v0}, LD4/q;->d(Lkotlin/jvm/functions/Function2;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LD4/q;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$i$w$a;->a(LD4/q;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
