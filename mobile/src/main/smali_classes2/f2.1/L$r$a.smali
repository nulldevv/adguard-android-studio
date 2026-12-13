.class public final Lf2/L$r$a;
.super Lkotlin/jvm/internal/r;
.source "TabFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf2/L$r;->a(LM4/e;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;",
        "Le7/E;",
        "a",
        "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lf2/L;

.field public final synthetic i:Lv2/k;

.field public final synthetic j:Ljava/lang/Integer;

.field public final synthetic k:LM4/e;

.field public final synthetic l:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lf2/L;Lv2/k;Ljava/lang/Integer;LM4/e;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lf2/L$r$a;->e:Lf2/L;

    .line 2
    .line 3
    iput-object p2, p0, Lf2/L$r$a;->i:Lv2/k;

    .line 4
    .line 5
    iput-object p3, p0, Lf2/L$r$a;->j:Ljava/lang/Integer;

    .line 6
    .line 7
    iput-object p4, p0, Lf2/L$r$a;->k:LM4/e;

    .line 8
    .line 9
    iput-object p5, p0, Lf2/L$r$a;->l:Ljava/lang/String;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;)V
    .locals 8

    .line 1
    const-string v0, "$this$constructITS"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lf2/L$r$a;->e:Lf2/L;

    .line 7
    .line 8
    iget-object v1, p0, Lf2/L$r$a;->i:Lv2/k;

    .line 9
    .line 10
    invoke-static {v0, v1}, Lf2/L;->m0(Lf2/L;Lv2/k;)Z

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    const/4 v0, 0x0

    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v3, :cond_1

    .line 17
    .line 18
    iget-object v2, p0, Lf2/L$r$a;->e:Lf2/L;

    .line 19
    .line 20
    sget v4, Le/l;->eA:I

    .line 21
    .line 22
    iget-object v5, p0, Lf2/L$r$a;->j:Ljava/lang/Integer;

    .line 23
    .line 24
    if-eqz v5, :cond_0

    .line 25
    .line 26
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move v5, v1

    .line 32
    :goto_0
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    filled-new-array {v5}, [Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    invoke-virtual {v2, v4, v5}, Landroidx/fragment/app/Fragment;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    move-object v2, v0

    .line 46
    :goto_1
    if-nez v3, :cond_2

    .line 47
    .line 48
    iget-object v4, p0, Lf2/L$r$a;->e:Lf2/L;

    .line 49
    .line 50
    sget v5, Le/l;->dA:I

    .line 51
    .line 52
    invoke-virtual {v4, v5}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    goto :goto_2

    .line 57
    :cond_2
    move-object v4, v0

    .line 58
    :goto_2
    sget v5, Le/l;->cA:I

    .line 59
    .line 60
    invoke-virtual {p1, v5}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->setMiddleTitle(I)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1, v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->setMiddleSummary(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1, v4}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->setMiddleNote(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    iget-object v2, p0, Lf2/L$r$a;->e:Lf2/L;

    .line 70
    .line 71
    iget-object v4, p0, Lf2/L$r$a;->i:Lv2/k;

    .line 72
    .line 73
    invoke-static {v2, v4}, Lf2/L;->l0(Lf2/L;Lv2/k;)Z

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    invoke-static {v2, v4, v1}, Lf2/L;->r0(Lf2/L;ZZ)I

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    const/4 v4, 0x2

    .line 82
    invoke-static {p1, v2, v1, v4, v0}, Lp5/l$a;->a(Lp5/l;IZILjava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    iget-object v0, p0, Lf2/L$r$a;->e:Lf2/L;

    .line 86
    .line 87
    iget-object v1, p0, Lf2/L$r$a;->i:Lv2/k;

    .line 88
    .line 89
    invoke-static {v0, v1}, Lf2/L;->l0(Lf2/L;Lv2/k;)Z

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    new-instance v1, Lf2/L$r$a$a;

    .line 94
    .line 95
    iget-object v5, p0, Lf2/L$r$a;->e:Lf2/L;

    .line 96
    .line 97
    iget-object v6, p0, Lf2/L$r$a;->k:LM4/e;

    .line 98
    .line 99
    iget-object v7, p0, Lf2/L$r$a;->l:Ljava/lang/String;

    .line 100
    .line 101
    move-object v2, v1

    .line 102
    move-object v4, p1

    .line 103
    invoke-direct/range {v2 .. v7}, Lf2/L$r$a$a;-><init>(ZLcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lf2/L;LM4/e;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1, v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->w(ZLkotlin/jvm/functions/Function1;)V

    .line 107
    .line 108
    .line 109
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lf2/L$r$a;->a(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
