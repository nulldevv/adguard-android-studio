.class public final Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t;
.super Lkotlin/jvm/internal/r;
.source "AppRulesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->i0(LX4/a;Landroid/view/View;)V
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
        "b",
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
.field public final synthetic e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lh/d$d;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;

.field public final synthetic j:LX4/a;

.field public final synthetic k:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/List;Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;LX4/a;Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lh/d$d;",
            ">;",
            "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;",
            "LX4/a;",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t;->e:Ljava/util/List;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t;->i:Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t;->j:LX4/a;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t;->k:Ljava/util/Map;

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

.method public static synthetic a(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;Ly4/b;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t;->c(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;Ly4/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;Ly4/b;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "it"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->I(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;)LI2/B;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    sget-object v0, Lz/e;->AddAppToCustomFirewallRulesDialog:Lz/e;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->Y()Lz/e;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p1, v0, p0}, LM5/a;->b(LJ3/k;LJ3/k;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final b(LC4/b;)V
    .locals 6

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
    sget v1, Le/l;->P8:I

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
    sget v1, Le/l;->O8:I

    .line 20
    .line 21
    invoke-virtual {v0, v1}, LC4/f;->g(I)V

    .line 22
    .line 23
    .line 24
    sget v0, Le/g;->p5:I

    .line 25
    .line 26
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t$a;

    .line 27
    .line 28
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t;->e:Ljava/util/List;

    .line 29
    .line 30
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t;->i:Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;

    .line 31
    .line 32
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t;->j:LX4/a;

    .line 33
    .line 34
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t;->k:Ljava/util/Map;

    .line 35
    .line 36
    invoke-direct {v1, v2, v3, v4, v5}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t$a;-><init>(Ljava/util/List;Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;LX4/a;Ljava/util/Map;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v0, v1}, LC4/b;->C(ILkotlin/jvm/functions/Function1;)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t;->i:Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;

    .line 43
    .line 44
    new-instance v1, Li2/h;

    .line 45
    .line 46
    invoke-direct {v1, v0}, Li2/h;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, v1}, LC4/a;->x(Ly4/d$f;)V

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
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t;->b(LC4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
