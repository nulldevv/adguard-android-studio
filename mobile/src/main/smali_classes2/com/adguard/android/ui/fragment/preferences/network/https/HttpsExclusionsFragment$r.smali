.class public final Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$r;
.super Lkotlin/jvm/internal/r;
.source "HttpsExclusionsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->g0(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lt7/o;Lkotlin/jvm/functions/Function1;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$r$c;
    }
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
        "a",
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
.field public final synthetic e:Lcom/adguard/android/management/https/HttpsFilteringMode;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Z

.field public final synthetic k:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic l:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;

.field public final synthetic m:Lt7/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/o<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic n:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/String;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;Lt7/o;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/management/https/HttpsFilteringMode;",
            "Ljava/lang/String;",
            "Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;",
            "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;",
            "Lt7/o<",
            "-",
            "Ljava/lang/String;",
            "-",
            "Ljava/lang/String;",
            "-",
            "Ljava/lang/Boolean;",
            "Le7/E;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$r;->e:Lcom/adguard/android/management/https/HttpsFilteringMode;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$r;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$r;->j:Z

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$r;->k:Lkotlin/jvm/functions/Function1;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$r;->l:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$r;->m:Lt7/o;

    .line 12
    .line 13
    iput-object p7, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$r;->n:Lkotlin/jvm/functions/Function1;

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final a(LC4/b;)V
    .locals 10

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
    sget v1, Le/l;->Xd:I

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
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$r;->e:Lcom/adguard/android/management/https/HttpsFilteringMode;

    .line 20
    .line 21
    sget-object v2, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$r$c;->a:[I

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    aget v1, v2, v1

    .line 28
    .line 29
    const/4 v2, 0x1

    .line 30
    if-eq v1, v2, :cond_1

    .line 31
    .line 32
    const/4 v2, 0x2

    .line 33
    if-ne v1, v2, :cond_0

    .line 34
    .line 35
    sget v1, Le/l;->ie:I

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    new-instance p1, Le7/l;

    .line 39
    .line 40
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 41
    .line 42
    .line 43
    throw p1

    .line 44
    :cond_1
    sget v1, Le/l;->he:I

    .line 45
    .line 46
    :goto_0
    invoke-virtual {v0, v1}, LC4/f;->g(I)V

    .line 47
    .line 48
    .line 49
    new-instance v3, Lkotlin/jvm/internal/G;

    .line 50
    .line 51
    invoke-direct {v3}, Lkotlin/jvm/internal/G;-><init>()V

    .line 52
    .line 53
    .line 54
    new-instance v8, Lkotlin/jvm/internal/G;

    .line 55
    .line 56
    invoke-direct {v8}, Lkotlin/jvm/internal/G;-><init>()V

    .line 57
    .line 58
    .line 59
    sget v0, Le/g;->T4:I

    .line 60
    .line 61
    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$r$a;

    .line 62
    .line 63
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$r;->i:Ljava/lang/String;

    .line 64
    .line 65
    iget-boolean v4, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$r;->j:Z

    .line 66
    .line 67
    invoke-direct {v1, v3, v8, v2, v4}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$r$a;-><init>(Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;Ljava/lang/String;Z)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, v0, v1}, LC4/b;->C(ILkotlin/jvm/functions/Function1;)V

    .line 71
    .line 72
    .line 73
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$r$b;

    .line 74
    .line 75
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$r;->i:Ljava/lang/String;

    .line 76
    .line 77
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$r;->k:Lkotlin/jvm/functions/Function1;

    .line 78
    .line 79
    iget-object v6, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$r;->l:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;

    .line 80
    .line 81
    iget-object v7, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$r;->m:Lt7/o;

    .line 82
    .line 83
    iget-object v9, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$r;->n:Lkotlin/jvm/functions/Function1;

    .line 84
    .line 85
    move-object v2, v0

    .line 86
    invoke-direct/range {v2 .. v9}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$r$b;-><init>(Lkotlin/jvm/internal/G;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;Lt7/o;Lkotlin/jvm/internal/G;Lkotlin/jvm/functions/Function1;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1, v0}, LC4/b;->A(Lkotlin/jvm/functions/Function1;)V

    .line 90
    .line 91
    .line 92
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$r;->a(LC4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
