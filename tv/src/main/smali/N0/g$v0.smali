.class public final LN0/g$v0;
.super Lkotlin/jvm/internal/r;
.source "ProtectionManager.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN0/g;->S0(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN0/g$v0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lr2/i;",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lr2/i;",
        "it",
        "",
        "a",
        "(Lr2/i;)Ljava/lang/Boolean;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LN0/g;


# direct methods
.method public constructor <init>(LN0/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN0/g$v0;->e:LN0/g;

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
.method public final a(Lr2/i;)Ljava/lang/Boolean;
    .locals 5

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LN0/g$v0;->e:LN0/g;

    .line 7
    .line 8
    invoke-static {p1}, LN0/g;->o(LN0/g;)LN0/a;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_6

    .line 13
    .line 14
    iget-object v0, p0, LN0/g$v0;->e:LN0/g;

    .line 15
    .line 16
    invoke-static {v0, p1}, LN0/g;->P(LN0/g;LN0/a;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1}, LN0/a;->q()LS0/a$b;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, LS0/a$b;->e()Lcom/adguard/android/storage/RoutingMode;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sget-object v1, LE4/e;->a:LE4/e;

    .line 28
    .line 29
    invoke-virtual {v1}, LE4/e;->e()LE4/b;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    sget-object v2, LE4/b$a;->a:LE4/b$a;

    .line 34
    .line 35
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    const/4 v2, 0x1

    .line 40
    xor-int/2addr v1, v2

    .line 41
    sget-object v3, Lcom/adguard/android/storage/RoutingMode;->AutoProxy:Lcom/adguard/android/storage/RoutingMode;

    .line 42
    .line 43
    if-ne v0, v3, :cond_0

    .line 44
    .line 45
    if-nez v1, :cond_0

    .line 46
    .line 47
    move v3, v2

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    const/4 v3, 0x0

    .line 50
    :goto_0
    sget-object v4, Lcom/adguard/android/storage/RoutingMode;->ManualProxy:Lcom/adguard/android/storage/RoutingMode;

    .line 51
    .line 52
    if-ne v0, v4, :cond_1

    .line 53
    .line 54
    if-nez v1, :cond_1

    .line 55
    .line 56
    sget-object v0, Ln2/a;->a:Ln2/a;

    .line 57
    .line 58
    invoke-virtual {v0}, Ln2/a;->e()Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-eqz v0, :cond_1

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_1
    if-eqz v3, :cond_2

    .line 66
    .line 67
    :goto_1
    iget-object p1, p0, LN0/g$v0;->e:LN0/g;

    .line 68
    .line 69
    sget-object v0, LN0/i$b;->InappropriateRoutingMode:LN0/i$b;

    .line 70
    .line 71
    invoke-static {p1, v0}, LN0/g;->e(LN0/g;LN0/i$b;)V

    .line 72
    .line 73
    .line 74
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 75
    .line 76
    return-object p1

    .line 77
    :cond_2
    invoke-virtual {p1}, LN0/a;->q()LS0/a$b;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {v0}, LS0/a$b;->e()Lcom/adguard/android/storage/RoutingMode;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    sget-object v1, LN0/g$v0$a;->a:[I

    .line 86
    .line 87
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    aget v0, v1, v0

    .line 92
    .line 93
    const/4 v1, 0x2

    .line 94
    if-eq v0, v2, :cond_4

    .line 95
    .line 96
    if-eq v0, v1, :cond_5

    .line 97
    .line 98
    const/4 v1, 0x3

    .line 99
    if-ne v0, v1, :cond_3

    .line 100
    .line 101
    iget-object v0, p0, LN0/g$v0;->e:LN0/g;

    .line 102
    .line 103
    invoke-static {v0, p1}, LN0/g;->R(LN0/g;LN0/a;)LN0/i$b;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-static {v0, p1}, LN0/g;->f(LN0/g;LN0/i$b;)Z

    .line 108
    .line 109
    .line 110
    move-result v2

    .line 111
    goto :goto_2

    .line 112
    :cond_3
    new-instance p1, Lm6/l;

    .line 113
    .line 114
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 115
    .line 116
    .line 117
    throw p1

    .line 118
    :cond_4
    iget-object v0, p0, LN0/g$v0;->e:LN0/g;

    .line 119
    .line 120
    const/4 v2, 0x0

    .line 121
    invoke-static {v0, p1, v2, v1, v2}, LN0/g;->M0(LN0/g;LN0/a;Ly4/c;ILjava/lang/Object;)LN0/i$b;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-static {v0, p1}, LN0/g;->f(LN0/g;LN0/i$b;)Z

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    :cond_5
    :goto_2
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    return-object p1

    .line 134
    :cond_6
    iget-object p1, p0, LN0/g$v0;->e:LN0/g;

    .line 135
    .line 136
    sget-object v0, LN0/i$b;->ConfigurationIsNull:LN0/i$b;

    .line 137
    .line 138
    invoke-static {p1, v0}, LN0/g;->e(LN0/g;LN0/i$b;)V

    .line 139
    .line 140
    .line 141
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 142
    .line 143
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lr2/i;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LN0/g$v0;->a(Lr2/i;)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
