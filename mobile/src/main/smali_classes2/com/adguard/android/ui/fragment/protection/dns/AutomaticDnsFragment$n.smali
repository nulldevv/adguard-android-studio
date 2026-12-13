.class public final Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment$n;
.super Lkotlin/jvm/internal/r;
.source "AutomaticDnsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment;->K(Ljava/util/List;Ljava/util/List;Landroid/view/View;)V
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
.field public final synthetic e:Lkotlin/jvm/internal/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/G<",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/G;Ljava/util/List;Ljava/util/List;Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/G<",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment$n;->e:Lkotlin/jvm/internal/G;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment$n;->i:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment$n;->j:Ljava/util/List;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment$n;->k:Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment;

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
    sget v1, Le/l;->v3:I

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
    sget v1, Le/l;->u3:I

    .line 20
    .line 21
    invoke-virtual {v0, v1}, LC4/f;->g(I)V

    .line 22
    .line 23
    .line 24
    sget v0, Le/g;->m5:I

    .line 25
    .line 26
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment$n$a;

    .line 27
    .line 28
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment$n;->e:Lkotlin/jvm/internal/G;

    .line 29
    .line 30
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment$n;->i:Ljava/util/List;

    .line 31
    .line 32
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment$n;->j:Ljava/util/List;

    .line 33
    .line 34
    invoke-direct {v1, v2, v3, v4}, Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment$n$a;-><init>(Lkotlin/jvm/internal/G;Ljava/util/List;Ljava/util/List;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v0, v1}, LC4/b;->C(ILkotlin/jvm/functions/Function1;)V

    .line 38
    .line 39
    .line 40
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment$n$b;

    .line 41
    .line 42
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment$n;->e:Lkotlin/jvm/internal/G;

    .line 43
    .line 44
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment$n;->k:Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment;

    .line 45
    .line 46
    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment$n$b;-><init>(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, v0}, LC4/b;->A(Lkotlin/jvm/functions/Function1;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment$n;->a(LC4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
