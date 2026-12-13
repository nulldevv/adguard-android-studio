.class public final Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment$n$a;
.super Lkotlin/jvm/internal/r;
.source "AutomaticDnsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment$n;->a(LC4/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LD4/s<",
        "Ly4/b;",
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
        "LD4/s;",
        "Ly4/b;",
        "Le7/E;",
        "b",
        "(LD4/s;)V"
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


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/G;Ljava/util/List;Ljava/util/List;)V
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
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment$n$a;->e:Lkotlin/jvm/internal/G;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment$n$a;->i:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment$n$a;->j:Ljava/util/List;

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

.method public static synthetic a(Lkotlin/jvm/internal/G;Ljava/util/List;Ljava/util/List;Landroid/view/View;Ly4/b;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment$n$a;->c(Lkotlin/jvm/internal/G;Ljava/util/List;Ljava/util/List;Landroid/view/View;Ly4/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lkotlin/jvm/internal/G;Ljava/util/List;Ljava/util/List;Landroid/view/View;Ly4/b;)V
    .locals 9

    .line 1
    const-string v0, "$input"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$upstreams"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "$defaultUpstreams"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "view"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "<anonymous parameter 1>"

    .line 22
    .line 23
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    sget p4, Le/f;->d6:I

    .line 27
    .line 28
    invoke-virtual {p3, p4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object p3

    .line 32
    check-cast p3, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 33
    .line 34
    if-eqz p3, :cond_1

    .line 35
    .line 36
    const/16 v7, 0x3e

    .line 37
    .line 38
    const/4 v8, 0x0

    .line 39
    const-string v1, "\n"

    .line 40
    .line 41
    const/4 v2, 0x0

    .line 42
    const/4 v3, 0x0

    .line 43
    const/4 v4, 0x0

    .line 44
    const/4 v5, 0x0

    .line 45
    const/4 v6, 0x0

    .line 46
    move-object v0, p1

    .line 47
    invoke-static/range {v0 .. v8}, Lf7/q;->u0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p3, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setText(Ljava/lang/CharSequence;)V

    .line 52
    .line 53
    .line 54
    invoke-static {p2}, Lf7/q;->n0(Ljava/util/List;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    check-cast p1, Ljava/lang/String;

    .line 59
    .line 60
    if-eqz p1, :cond_0

    .line 61
    .line 62
    invoke-virtual {p3, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setHint(Ljava/lang/CharSequence;)V

    .line 63
    .line 64
    .line 65
    :cond_0
    const p1, 0x20001

    .line 66
    .line 67
    .line 68
    invoke-virtual {p3, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setInputType(I)V

    .line 69
    .line 70
    .line 71
    const/4 p1, 0x0

    .line 72
    invoke-virtual {p3, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setSingleLine(Z)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getEditTextView()Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    if-eqz v0, :cond_2

    .line 80
    .line 81
    const/4 v4, 0x1

    .line 82
    const/4 v5, 0x0

    .line 83
    const-wide/16 v1, 0x0

    .line 84
    .line 85
    const/4 v3, 0x1

    .line 86
    invoke-static/range {v0 .. v5}, LW4/k;->g(Landroid/widget/EditText;JZILjava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_1
    const/4 p3, 0x0

    .line 91
    :cond_2
    :goto_0
    iput-object p3, p0, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    .line 92
    .line 93
    return-void
.end method


# virtual methods
.method public final b(LD4/s;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LD4/s<",
            "Ly4/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "$this$customView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    invoke-virtual {p1, v0}, LD4/s;->c(Z)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment$n$a;->e:Lkotlin/jvm/internal/G;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment$n$a;->i:Ljava/util/List;

    .line 13
    .line 14
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment$n$a;->j:Ljava/util/List;

    .line 15
    .line 16
    new-instance v3, Lh2/e;

    .line 17
    .line 18
    invoke-direct {v3, v0, v1, v2}, Lh2/e;-><init>(Lkotlin/jvm/internal/G;Ljava/util/List;Ljava/util/List;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, v3}, LD4/s;->a(LD4/i;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LD4/s;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment$n$a;->b(LD4/s;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
