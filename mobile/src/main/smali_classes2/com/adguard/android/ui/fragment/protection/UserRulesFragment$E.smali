.class public final Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$E;
.super Lkotlin/jvm/internal/r;
.source "UserRulesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->A0(LN4/d0;LX2/c$d;)V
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
.field public final synthetic e:LX2/c$d;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

.field public final synthetic j:Lkotlin/jvm/internal/E;


# direct methods
.method public constructor <init>(LX2/c$d;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Lkotlin/jvm/internal/E;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$E;->e:LX2/c$d;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$E;->i:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$E;->j:Lkotlin/jvm/internal/E;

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
    .locals 4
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
    instance-of v0, p1, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    check-cast p1, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    :goto_0
    if-eqz p1, :cond_2

    .line 15
    .line 16
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$E;->e:LX2/c$d;

    .line 17
    .line 18
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$E;->i:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 19
    .line 20
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$E;->j:Lkotlin/jvm/internal/E;

    .line 21
    .line 22
    instance-of v3, v0, LX2/c$d$b;

    .line 23
    .line 24
    if-eqz v3, :cond_1

    .line 25
    .line 26
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->N(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)LX2/c;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iget v1, v2, Lkotlin/jvm/internal/E;->e:I

    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d;->k()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d;->j()Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    invoke-virtual {v0, v1, v2, p1}, LX2/c;->Y(ILjava/lang/String;Z)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    instance-of v0, v0, LX2/c$d$a;

    .line 45
    .line 46
    if-eqz v0, :cond_2

    .line 47
    .line 48
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->N(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)LX2/c;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iget v1, v2, Lkotlin/jvm/internal/E;->e:I

    .line 53
    .line 54
    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d;->k()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d;->j()Z

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    invoke-virtual {v0, v1, v2, p1}, LX2/c;->X(ILjava/lang/String;Z)V

    .line 63
    .line 64
    .line 65
    :cond_2
    :goto_1
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/S;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$E;->a(LN4/S;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
