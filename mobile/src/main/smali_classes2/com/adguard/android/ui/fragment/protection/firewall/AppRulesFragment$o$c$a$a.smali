.class public final Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o$c$a$a;
.super Lkotlin/jvm/internal/r;
.source "AppRulesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o$c$a;->a(LN4/d0;)V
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
.field public final synthetic e:Lkotlin/jvm/internal/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/G<",
            "LH/u;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/G<",
            "LH/u;",
            ">;",
            "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o$c$a$a;->e:Lkotlin/jvm/internal/G;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o$c$a$a;->i:Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;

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
    const-string v0, "$this$action"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o$c$a$a;->e:Lkotlin/jvm/internal/G;

    .line 7
    .line 8
    instance-of v1, p1, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$a;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o$c$a$a;->i:Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;

    .line 13
    .line 14
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->I(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;)LI2/B;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast p1, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$a;

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$a;->l()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    invoke-virtual {v1, p1}, LI2/B;->x(I)LH/u;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    instance-of v1, p1, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$b;

    .line 30
    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o$c$a$a;->i:Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;

    .line 34
    .line 35
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->I(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;)LI2/B;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    check-cast p1, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$b;

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$b;->o()I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    invoke-virtual {v1, v2}, LI2/B;->x(I)LH/u;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$b;->i()V

    .line 50
    .line 51
    .line 52
    move-object p1, v1

    .line 53
    :goto_0
    iput-object p1, v0, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    .line 54
    .line 55
    :cond_1
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/S;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o$c$a$a;->a(LN4/S;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
