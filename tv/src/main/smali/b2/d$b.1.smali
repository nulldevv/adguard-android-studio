.class public final Lb2/d$b;
.super Lkotlin/jvm/internal/r;
.source "TvAddUserRuleViewModel.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/d;->e(Ljava/lang/String;Lc2/a;)Lb2/d$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb2/d$b$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lb2/d$a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lb2/d$a;",
        "a",
        "()Lb2/d$a;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lc2/a;

.field public final synthetic i:Lb2/d;

.field public final synthetic j:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lc2/a;Lb2/d;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb2/d$b;->e:Lc2/a;

    .line 2
    .line 3
    iput-object p2, p0, Lb2/d$b;->i:Lb2/d;

    .line 4
    .line 5
    iput-object p3, p0, Lb2/d$b;->j:Ljava/lang/String;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()Lb2/d$a;
    .locals 5

    .line 1
    iget-object v0, p0, Lb2/d$b;->e:Lc2/a;

    .line 2
    .line 3
    sget-object v1, Lb2/d$b$c;->a:[I

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    aget v0, v1, v0

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq v0, v1, :cond_1

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lb2/d$b;->i:Lb2/d;

    .line 18
    .line 19
    iget-object v1, p0, Lb2/d$b;->j:Ljava/lang/String;

    .line 20
    .line 21
    invoke-static {v0}, Lb2/d;->b(Lb2/d;)Lw/b;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-interface {v2}, Lw/b;->a()Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    new-instance v3, Lb2/d$b$b;

    .line 30
    .line 31
    iget-object v4, p0, Lb2/d$b;->i:Lb2/d;

    .line 32
    .line 33
    invoke-direct {v3, v4}, Lb2/d$b$b;-><init>(Lb2/d;)V

    .line 34
    .line 35
    .line 36
    invoke-static {v0, v1, v2, v3}, Lb2/d;->a(Lb2/d;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;)Lb2/d$a;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    return-object v0

    .line 41
    :cond_0
    new-instance v0, Lm6/l;

    .line 42
    .line 43
    invoke-direct {v0}, Lm6/l;-><init>()V

    .line 44
    .line 45
    .line 46
    throw v0

    .line 47
    :cond_1
    iget-object v0, p0, Lb2/d$b;->i:Lb2/d;

    .line 48
    .line 49
    iget-object v1, p0, Lb2/d$b;->j:Ljava/lang/String;

    .line 50
    .line 51
    invoke-static {v0}, Lb2/d;->c(Lb2/d;)Lcom/adguard/android/management/filtering/a;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-interface {v2}, Lcom/adguard/android/management/filtering/a;->a()Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    new-instance v3, Lb2/d$b$a;

    .line 60
    .line 61
    iget-object v4, p0, Lb2/d$b;->i:Lb2/d;

    .line 62
    .line 63
    invoke-direct {v3, v4}, Lb2/d$b$a;-><init>(Lb2/d;)V

    .line 64
    .line 65
    .line 66
    invoke-static {v0, v1, v2, v3}, Lb2/d;->a(Lb2/d;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;)Lb2/d$a;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lb2/d$b;->a()Lb2/d$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
