.class public final Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$c$a;
.super Lkotlin/jvm/internal/r;
.source "DnsServersListFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$c;->a(LN4/b0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LN4/d0;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LN4/d0;",
        "Le7/E;",
        "a",
        "(LN4/d0;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;

.field public final synthetic i:LC5/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/b<",
            "LL2/f$e;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;LC5/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;",
            "LC5/b<",
            "LL2/f$e;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$c$a;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$c$a;->i:LC5/b;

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
.method public final a(LN4/d0;)V
    .locals 5

    .line 1
    const-string v0, "$this$remove"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LC5/b;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-direct {v0, v1, v2, v1}, LC5/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 11
    .line 12
    .line 13
    new-instance v1, Lkotlin/jvm/internal/E;

    .line 14
    .line 15
    invoke-direct {v1}, Lkotlin/jvm/internal/E;-><init>()V

    .line 16
    .line 17
    .line 18
    const/4 v2, -0x1

    .line 19
    iput v2, v1, Lkotlin/jvm/internal/E;->e:I

    .line 20
    .line 21
    invoke-virtual {p1}, LN4/a0;->f()Li5/d;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    sget v3, Le/l;->Ou:I

    .line 26
    .line 27
    invoke-virtual {v2, v3}, Li5/d;->h(I)V

    .line 28
    .line 29
    .line 30
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$c$a$a;

    .line 31
    .line 32
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$c$a;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;

    .line 33
    .line 34
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$c$a;->i:LC5/b;

    .line 35
    .line 36
    invoke-direct {v2, v1, v3, v0, v4}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$c$a$a;-><init>(Lkotlin/jvm/internal/E;Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;LC5/b;LC5/b;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v2}, LN4/a0;->a(Lkotlin/jvm/functions/Function1;)V

    .line 40
    .line 41
    .line 42
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$c$a$b;

    .line 43
    .line 44
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$c$a;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;

    .line 45
    .line 46
    invoke-direct {v2, v3, v1, v0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$c$a$b;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;Lkotlin/jvm/internal/E;LC5/b;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, v2}, LN4/a0;->j(Lkotlin/jvm/functions/Function1;)V

    .line 50
    .line 51
    .line 52
    sget-object v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$c$a$c;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$c$a$c;

    .line 53
    .line 54
    invoke-virtual {p1, v0}, LN4/a0;->i(Lkotlin/jvm/functions/Function1;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/d0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$c$a;->a(LN4/d0;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
