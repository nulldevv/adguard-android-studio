.class public final Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A;
.super Lkotlin/jvm/internal/r;
.source "UserRulesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->x0(Landroid/widget/ImageView;LX2/c$d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LL4/e;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LL4/e;",
        "Le7/E;",
        "a",
        "(LL4/e;)V"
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

.field public final synthetic j:Landroid/widget/ImageView;


# direct methods
.method public constructor <init>(LX2/c$d;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A;->e:LX2/c$d;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A;->i:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A;->j:Landroid/widget/ImageView;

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
.method public final a(LL4/e;)V
    .locals 6

    .line 1
    const-string v0, "$this$popup"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A;->e:LX2/c$d;

    .line 7
    .line 8
    instance-of v1, v0, LX2/c$d$b;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    sget-object v1, LX2/a;->HttpsFilter:LX2/a;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    instance-of v1, v0, LX2/c$d$a;

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    sget-object v1, LX2/a;->DnsFilter:LX2/a;

    .line 20
    .line 21
    :goto_0
    sget v2, Le/f;->o3:I

    .line 22
    .line 23
    new-instance v3, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A$a;

    .line 24
    .line 25
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A;->i:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 26
    .line 27
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A;->j:Landroid/widget/ImageView;

    .line 28
    .line 29
    invoke-direct {v3, v0, v4, v5}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A$a;-><init>(LX2/c$d;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Landroid/widget/ImageView;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, v2, v3}, LL4/e;->c(ILkotlin/jvm/functions/Function1;)V

    .line 33
    .line 34
    .line 35
    sget v0, Le/f;->T2:I

    .line 36
    .line 37
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A$b;

    .line 38
    .line 39
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A;->e:LX2/c$d;

    .line 40
    .line 41
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A;->i:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 42
    .line 43
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A;->j:Landroid/widget/ImageView;

    .line 44
    .line 45
    invoke-direct {v2, v3, v4, v5}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A$b;-><init>(LX2/c$d;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Landroid/widget/ImageView;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v0, v2}, LL4/e;->c(ILkotlin/jvm/functions/Function1;)V

    .line 49
    .line 50
    .line 51
    sget v0, Le/f;->g7:I

    .line 52
    .line 53
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A$c;

    .line 54
    .line 55
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A;->i:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 56
    .line 57
    invoke-direct {v2, v3, v1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A$c;-><init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/a;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, v0, v2}, LL4/e;->c(ILkotlin/jvm/functions/Function1;)V

    .line 61
    .line 62
    .line 63
    sget v0, Le/f;->a6:I

    .line 64
    .line 65
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A$d;

    .line 66
    .line 67
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A;->i:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 68
    .line 69
    invoke-direct {v2, v3}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A$d;-><init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, v0, v2}, LL4/e;->c(ILkotlin/jvm/functions/Function1;)V

    .line 73
    .line 74
    .line 75
    sget v0, Le/f;->B3:I

    .line 76
    .line 77
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A$e;

    .line 78
    .line 79
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A;->e:LX2/c$d;

    .line 80
    .line 81
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A;->i:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 82
    .line 83
    invoke-direct {v2, v3, v4, v1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A$e;-><init>(LX2/c$d;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/a;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1, v0, v2}, LL4/e;->c(ILkotlin/jvm/functions/Function1;)V

    .line 87
    .line 88
    .line 89
    sget v0, Le/f;->d2:I

    .line 90
    .line 91
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A$f;

    .line 92
    .line 93
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A;->j:Landroid/widget/ImageView;

    .line 94
    .line 95
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A;->e:LX2/c$d;

    .line 96
    .line 97
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A;->i:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 98
    .line 99
    invoke-direct {v1, v2, v3, v4}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A$f;-><init>(Landroid/widget/ImageView;LX2/c$d;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p1, v0, v1}, LL4/e;->c(ILkotlin/jvm/functions/Function1;)V

    .line 103
    .line 104
    .line 105
    return-void

    .line 106
    :cond_1
    new-instance p1, Le7/l;

    .line 107
    .line 108
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 109
    .line 110
    .line 111
    throw p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LL4/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A;->a(LL4/e;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
