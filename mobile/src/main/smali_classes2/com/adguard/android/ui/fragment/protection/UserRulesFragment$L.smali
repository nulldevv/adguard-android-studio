.class public final Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$L;
.super Lkotlin/jvm/internal/r;
.source "UserRulesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->N0(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;IILjava/lang/String;Landroid/view/View;)V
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
.field public final synthetic e:I

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

.field public final synthetic l:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/String;",
            "LX2/c$c;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic m:I


# direct methods
.method public constructor <init>(ILjava/lang/String;Ljava/lang/String;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Lkotlin/jvm/functions/Function1;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "+",
            "LX2/c$c;",
            ">;I)V"
        }
    .end annotation

    .line 1
    iput p1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$L;->e:I

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$L;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$L;->j:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$L;->k:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$L;->l:Lkotlin/jvm/functions/Function1;

    .line 10
    .line 11
    iput p6, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$L;->m:I

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public static synthetic a(Ljava/lang/String;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Ly4/b;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$L;->c(Ljava/lang/String;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Ly4/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Ljava/lang/String;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Ly4/b;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "it"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-static {p0}, LN8/o;->y(Ljava/lang/CharSequence;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_1

    .line 18
    .line 19
    :cond_0
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->N(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)LX2/c;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    sget-object p2, Lz/e;->AddUserRuleDialog:Lz/e;

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->m0()Lz/e;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p0, p2, p1}, LM5/a;->b(LJ3/k;LJ3/k;)V

    .line 30
    .line 31
    .line 32
    :cond_1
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
    iget v1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$L;->e:I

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
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$L$a;

    .line 20
    .line 21
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$L;->i:Ljava/lang/String;

    .line 22
    .line 23
    invoke-direct {v1, v2}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$L$a;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v1}, LC4/f;->j(Lkotlin/jvm/functions/Function1;)V

    .line 27
    .line 28
    .line 29
    new-instance v0, Lkotlin/jvm/internal/G;

    .line 30
    .line 31
    invoke-direct {v0}, Lkotlin/jvm/internal/G;-><init>()V

    .line 32
    .line 33
    .line 34
    sget v1, Le/g;->n:I

    .line 35
    .line 36
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$L$b;

    .line 37
    .line 38
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$L;->j:Ljava/lang/String;

    .line 39
    .line 40
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$L;->k:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 41
    .line 42
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$L;->l:Lkotlin/jvm/functions/Function1;

    .line 43
    .line 44
    invoke-direct {v2, v0, v3, v4, v5}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$L$b;-><init>(Lkotlin/jvm/internal/G;Ljava/lang/String;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Lkotlin/jvm/functions/Function1;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1, v1, v2}, LC4/b;->C(ILkotlin/jvm/functions/Function1;)V

    .line 48
    .line 49
    .line 50
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$L$c;

    .line 51
    .line 52
    iget v2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$L;->m:I

    .line 53
    .line 54
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$L;->k:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 55
    .line 56
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$L;->l:Lkotlin/jvm/functions/Function1;

    .line 57
    .line 58
    invoke-direct {v1, v2, v3, v0, v4}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$L$c;-><init>(ILcom/adguard/android/ui/fragment/protection/UserRulesFragment;Lkotlin/jvm/internal/G;Lkotlin/jvm/functions/Function1;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, v1}, LC4/b;->A(Lkotlin/jvm/functions/Function1;)V

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$L;->j:Ljava/lang/String;

    .line 65
    .line 66
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$L;->k:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 67
    .line 68
    new-instance v2, Ld2/L;

    .line 69
    .line 70
    invoke-direct {v2, v0, v1}, Ld2/L;-><init>(Ljava/lang/String;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1, v2}, LC4/a;->x(Ly4/d$f;)V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$L;->b(LC4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
