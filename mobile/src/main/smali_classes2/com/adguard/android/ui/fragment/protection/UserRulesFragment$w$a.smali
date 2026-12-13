.class public final Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$w$a;
.super Lkotlin/jvm/internal/r;
.source "UserRulesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$w;->a(LN4/S;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/lang/String;",
        "LX2/c$c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "newRule",
        "LX2/c$c;",
        "a",
        "(Ljava/lang/String;)LX2/c$c;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LX2/c$d;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

.field public final synthetic j:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d;


# direct methods
.method public constructor <init>(LX2/c$d;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$w$a;->e:LX2/c$d;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$w$a;->i:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$w$a;->j:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d;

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
.method public final a(Ljava/lang/String;)LX2/c$c;
    .locals 3

    .line 1
    const-string v0, "newRule"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$w$a;->e:LX2/c$d;

    .line 7
    .line 8
    instance-of v1, v0, LX2/c$d$b;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$w$a;->i:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 13
    .line 14
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->N(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)LX2/c;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$w$a;->j:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d;

    .line 19
    .line 20
    invoke-virtual {v1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d;->k()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$w$a;->j:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d;

    .line 25
    .line 26
    invoke-virtual {v2}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d;->j()Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    invoke-virtual {v0, v1, p1, v2}, LX2/c;->B(Ljava/lang/String;Ljava/lang/String;Z)LX2/c$c;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    instance-of v0, v0, LX2/c$d$a;

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$w$a;->i:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 40
    .line 41
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->N(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)LX2/c;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$w$a;->j:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d;

    .line 46
    .line 47
    invoke-virtual {v1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d;->k()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$w$a;->j:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d;

    .line 52
    .line 53
    invoke-virtual {v2}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d;->j()Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    invoke-virtual {v0, v1, p1, v2}, LX2/c;->A(Ljava/lang/String;Ljava/lang/String;Z)LX2/c$c;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    :goto_0
    return-object p1

    .line 62
    :cond_1
    new-instance p1, Le7/l;

    .line 63
    .line 64
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 65
    .line 66
    .line 67
    throw p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$w$a;->a(Ljava/lang/String;)LX2/c$c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
