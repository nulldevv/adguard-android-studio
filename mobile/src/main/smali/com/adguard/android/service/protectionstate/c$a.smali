.class public final Lcom/adguard/android/service/protectionstate/c$a;
.super Ljava/lang/Object;
.source "State.kt"

# interfaces
.implements LX3/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/service/protectionstate/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LX3/a<",
        "Lcom/adguard/android/service/protectionstate/c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/adguard/android/service/protectionstate/c$a;",
        "LX3/a;",
        "Lcom/adguard/android/service/protectionstate/c;",
        "<init>",
        "()V",
        "Lc4/a;",
        "view",
        "b",
        "(Lc4/a;)Lcom/adguard/android/service/protectionstate/c;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final synthetic e:Lcom/adguard/android/service/protectionstate/c$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/adguard/android/service/protectionstate/c$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/adguard/android/service/protectionstate/c$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/adguard/android/service/protectionstate/c$a;->e:Lcom/adguard/android/service/protectionstate/c$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lc4/a;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/service/protectionstate/c$a;->b(Lc4/a;)Lcom/adguard/android/service/protectionstate/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b(Lc4/a;)Lcom/adguard/android/service/protectionstate/c;
    .locals 2

    .line 1
    const-string/jumbo v0, "view"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-interface {p1}, Lc4/a;->i()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_9

    .line 12
    .line 13
    invoke-static {v0}, Lf7/q;->n0(Ljava/util/List;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Ljava/lang/String;

    .line 18
    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    goto/16 :goto_2

    .line 22
    .line 23
    :cond_0
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    sparse-switch v1, :sswitch_data_0

    .line 28
    .line 29
    .line 30
    goto/16 :goto_0

    .line 31
    .line 32
    :sswitch_0
    const-string p1, "Starting"

    .line 33
    .line 34
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    if-nez p1, :cond_1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    sget-object p1, Lcom/adguard/android/service/protectionstate/c$h;->e:Lcom/adguard/android/service/protectionstate/c$h;

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :sswitch_1
    const-string p1, "PausedByThirdPartyVpn"

    .line 45
    .line 46
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-nez p1, :cond_2

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    sget-object p1, Lcom/adguard/android/service/protectionstate/c$d;->e:Lcom/adguard/android/service/protectionstate/c$d;

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :sswitch_2
    const-string v1, "PausedTimer"

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-nez v1, :cond_3

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_3
    sget-object v1, Lcom/adguard/android/service/protectionstate/c$a$a;->e:Lcom/adguard/android/service/protectionstate/c$a$a;

    .line 66
    .line 67
    invoke-interface {p1, v0, v1}, Lc4/a;->k(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    check-cast p1, Lcom/adguard/android/service/protectionstate/c$e;

    .line 72
    .line 73
    if-nez p1, :cond_8

    .line 74
    .line 75
    new-instance p1, Lcom/adguard/android/service/protectionstate/c$e;

    .line 76
    .line 77
    sget-object v0, Lcom/adguard/android/management/protection/PauseDuration;->Minutes_2:Lcom/adguard/android/management/protection/PauseDuration;

    .line 78
    .line 79
    invoke-direct {p1, v0}, Lcom/adguard/android/service/protectionstate/c$e;-><init>(Lcom/adguard/android/management/protection/PauseDuration;)V

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :sswitch_3
    const-string p1, "Restarting"

    .line 84
    .line 85
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    if-nez p1, :cond_4

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_4
    sget-object p1, Lcom/adguard/android/service/protectionstate/c$f;->e:Lcom/adguard/android/service/protectionstate/c$f;

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :sswitch_4
    const-string p1, "Stopped"

    .line 96
    .line 97
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    if-nez p1, :cond_5

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_5
    sget-object p1, Lcom/adguard/android/service/protectionstate/c$i;->e:Lcom/adguard/android/service/protectionstate/c$i;

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :sswitch_5
    const-string p1, "Started"

    .line 108
    .line 109
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result p1

    .line 113
    if-nez p1, :cond_6

    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_6
    sget-object p1, Lcom/adguard/android/service/protectionstate/c$g;->e:Lcom/adguard/android/service/protectionstate/c$g;

    .line 117
    .line 118
    goto :goto_1

    .line 119
    :sswitch_6
    const-string p1, "Paused"

    .line 120
    .line 121
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result p1

    .line 125
    if-nez p1, :cond_7

    .line 126
    .line 127
    :goto_0
    sget-object p1, Lcom/adguard/android/service/protectionstate/c$i;->e:Lcom/adguard/android/service/protectionstate/c$i;

    .line 128
    .line 129
    goto :goto_1

    .line 130
    :cond_7
    sget-object p1, Lcom/adguard/android/service/protectionstate/c$c;->e:Lcom/adguard/android/service/protectionstate/c$c;

    .line 131
    .line 132
    :cond_8
    :goto_1
    return-object p1

    .line 133
    :cond_9
    :goto_2
    sget-object p1, Lcom/adguard/android/service/protectionstate/c$i;->e:Lcom/adguard/android/service/protectionstate/c$i;

    .line 134
    .line 135
    return-object p1

    .line 136
    nop

    .line 137
    :sswitch_data_0
    .sparse-switch
        -0x71ee7ab2 -> :sswitch_6
        -0xddc279f -> :sswitch_5
        -0xd17d653 -> :sswitch_4
        0xd02e793 -> :sswitch_3
        0x1304b297 -> :sswitch_2
        0x500f6c70 -> :sswitch_1
        0x52574460 -> :sswitch_0
    .end sparse-switch
.end method
