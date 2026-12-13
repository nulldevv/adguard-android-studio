.class public final Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$c$a$b;
.super Lkotlin/jvm/internal/r;
.source "DnsServersListFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$c$a;->a(LN4/d0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LN4/S<",
        "*>;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\u0008\u00030\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LN4/S;",
        "Le7/E;",
        "a",
        "(LN4/S;)V"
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

.field public final synthetic i:Lkotlin/jvm/internal/E;

.field public final synthetic j:LC5/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/b<",
            "LL2/f$g;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;Lkotlin/jvm/internal/E;LC5/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;",
            "Lkotlin/jvm/internal/E;",
            "LC5/b<",
            "LL2/f$g;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$c$a$b;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$c$a$b;->i:Lkotlin/jvm/internal/E;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$c$a$b;->j:LC5/b;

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


# virtual methods
.method public final a(LN4/S;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN4/S<",
            "*>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "$this$undo"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$d;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$c$a$b;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->G(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;)LL2/f;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast p1, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$d;

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$d;->k()LI3/b;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$c$a$b;->i:Lkotlin/jvm/internal/E;

    .line 24
    .line 25
    iget v2, v2, Lkotlin/jvm/internal/E;->e:I

    .line 26
    .line 27
    invoke-virtual {v0, v1, v2}, LL2/f;->D(LI3/b;I)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$c$a$b;->j:LC5/b;

    .line 31
    .line 32
    invoke-virtual {v0}, LC5/b;->a()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$c$a$b;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;

    .line 39
    .line 40
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->G(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;)LL2/f;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$d;->k()LI3/b;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {v0, p1}, LL2/f;->H(LI3/b;)V

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$c$a$b;->j:LC5/b;

    .line 52
    .line 53
    invoke-virtual {p1}, LC5/b;->d()V

    .line 54
    .line 55
    .line 56
    :cond_1
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/S;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$c$a$b;->a(LN4/S;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
