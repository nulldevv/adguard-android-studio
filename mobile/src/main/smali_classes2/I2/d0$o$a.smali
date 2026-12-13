.class public final LI2/d0$o$a;
.super Lkotlin/jvm/internal/r;
.source "UpdatesViewModel.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/d0$o;->invoke()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LM3/d;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LM3/d;",
        "it",
        "Le7/E;",
        "a",
        "(LM3/d;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LI2/d0;


# direct methods
.method public constructor <init>(LI2/d0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/d0$o$a;->e:LI2/d0;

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
.method public final a(LM3/d;)V
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Lcom/adguard/android/management/filtering/a$f;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    check-cast p1, Lcom/adguard/android/management/filtering/a$f;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    :goto_0
    if-nez p1, :cond_1

    .line 15
    .line 16
    sget-object p1, LI2/d0$g$a;->a:LI2/d0$g$a;

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    instance-of v0, p1, Lcom/adguard/android/management/filtering/a$f$b;

    .line 20
    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    sget-object p1, LI2/d0$g$c;->a:LI2/d0$g$c;

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_2
    instance-of v0, p1, Lcom/adguard/android/management/filtering/a$f$a;

    .line 27
    .line 28
    if-eqz v0, :cond_7

    .line 29
    .line 30
    check-cast p1, Lcom/adguard/android/management/filtering/a$f$a;

    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/adguard/android/management/filtering/a$f$a;->a()Lcom/adguard/android/management/filtering/a$e;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    instance-of v0, p1, Lcom/adguard/android/management/filtering/a$e$b;

    .line 37
    .line 38
    if-eqz v0, :cond_3

    .line 39
    .line 40
    sget-object p1, LI2/d0$g$e;->a:LI2/d0$g$e;

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_3
    instance-of v0, p1, Lcom/adguard/android/management/filtering/a$e$c;

    .line 44
    .line 45
    if-eqz v0, :cond_4

    .line 46
    .line 47
    sget-object p1, LI2/d0$g$f;->a:LI2/d0$g$f;

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_4
    sget-object v0, Lcom/adguard/android/management/filtering/a$e$a;->a:Lcom/adguard/android/management/filtering/a$e$a;

    .line 51
    .line 52
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    if-eqz p1, :cond_6

    .line 57
    .line 58
    sget-object p1, LI2/d0$g$a;->a:LI2/d0$g$a;

    .line 59
    .line 60
    :goto_1
    iget-object v0, p0, LI2/d0$o$a;->e:LI2/d0;

    .line 61
    .line 62
    invoke-virtual {v0}, LI2/d0;->B()Lg5/l;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {v0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    instance-of p1, p1, LI2/d0$g$c;

    .line 70
    .line 71
    if-nez p1, :cond_5

    .line 72
    .line 73
    iget-object p1, p0, LI2/d0$o$a;->e:LI2/d0;

    .line 74
    .line 75
    sget-object v0, LI2/d0$i;->Safebrowsing:LI2/d0$i;

    .line 76
    .line 77
    invoke-static {p1, v0}, LI2/d0;->j(LI2/d0;LI2/d0$i;)V

    .line 78
    .line 79
    .line 80
    :cond_5
    return-void

    .line 81
    :cond_6
    new-instance p1, Le7/l;

    .line 82
    .line 83
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 84
    .line 85
    .line 86
    throw p1

    .line 87
    :cond_7
    new-instance p1, Le7/l;

    .line 88
    .line 89
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 90
    .line 91
    .line 92
    throw p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LM3/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LI2/d0$o$a;->a(LM3/d;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
