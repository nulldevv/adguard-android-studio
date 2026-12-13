.class public final Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o$c$a;
.super Lkotlin/jvm/internal/r;
.source "AppRulesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o$c;->a(LN4/b0;)V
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o$c$a;->e:Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(LN4/d0;)V
    .locals 3

    .line 1
    const-string v0, "$this$remove"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LN4/a0;->f()Li5/d;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget v1, Le/l;->U8:I

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Li5/d;->h(I)V

    .line 13
    .line 14
    .line 15
    new-instance v0, Lkotlin/jvm/internal/G;

    .line 16
    .line 17
    invoke-direct {v0}, Lkotlin/jvm/internal/G;-><init>()V

    .line 18
    .line 19
    .line 20
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o$c$a$a;

    .line 21
    .line 22
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o$c$a;->e:Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;

    .line 23
    .line 24
    invoke-direct {v1, v0, v2}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o$c$a$a;-><init>(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v1}, LN4/a0;->a(Lkotlin/jvm/functions/Function1;)V

    .line 28
    .line 29
    .line 30
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o$c$a$b;

    .line 31
    .line 32
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o$c$a;->e:Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;

    .line 33
    .line 34
    invoke-direct {v1, v0, v2}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o$c$a$b;-><init>(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v1}, LN4/a0;->j(Lkotlin/jvm/functions/Function1;)V

    .line 38
    .line 39
    .line 40
    sget-object v0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o$c$a$c;->e:Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o$c$a$c;

    .line 41
    .line 42
    invoke-virtual {p1, v0}, LN4/a0;->i(Lkotlin/jvm/functions/Function1;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/d0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o$c$a;->a(LN4/d0;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
