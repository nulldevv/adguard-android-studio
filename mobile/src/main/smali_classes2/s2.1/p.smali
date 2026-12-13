.class public final Ls2/p;
.super Ljava/lang/Object;
.source "StoriesViewerSetup.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ls2/p$a;,
        Ls2/p$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\u0018\u00002\u00020\u0001:\u0001\u0016B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\r\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ/\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000fH\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u001b\u00a8\u0006\u001c"
    }
    d2 = {
        "Ls2/p;",
        "",
        "LJ3/t;",
        "eventsManager",
        "LI/a;",
        "homeStoryCardsManager",
        "Ls2/m;",
        "groupMapper",
        "<init>",
        "(LJ3/t;LI/a;Ls2/m;)V",
        "Lc5/r;",
        "e",
        "()Lc5/r;",
        "Ls2/q;",
        "story",
        "",
        "",
        "Ls2/r;",
        "storiesArgs",
        "Landroid/os/Bundle;",
        "f",
        "(Ls2/q;Ljava/util/Map;)Landroid/os/Bundle;",
        "a",
        "LJ3/t;",
        "b",
        "LI/a;",
        "c",
        "Ls2/m;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:LJ3/t;

.field public final b:LI/a;

.field public final c:Ls2/m;


# direct methods
.method public constructor <init>(LJ3/t;LI/a;Ls2/m;)V
    .locals 1

    const-string v0, "eventsManager"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "homeStoryCardsManager"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "groupMapper"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Ls2/p;->a:LJ3/t;

    .line 3
    iput-object p2, p0, Ls2/p;->b:LI/a;

    .line 4
    iput-object p3, p0, Ls2/p;->c:Ls2/m;

    return-void
.end method

.method public synthetic constructor <init>(LJ3/t;LI/a;Ls2/m;ILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    .line 5
    new-instance p3, Ls2/d;

    invoke-direct {p3}, Ls2/d;-><init>()V

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Ls2/p;-><init>(LJ3/t;LI/a;Ls2/m;)V

    return-void
.end method

.method public static final synthetic a(Ls2/p;)LJ3/t;
    .locals 0

    .line 1
    iget-object p0, p0, Ls2/p;->a:LJ3/t;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic b(Ls2/p;)Ls2/m;
    .locals 0

    .line 1
    iget-object p0, p0, Ls2/p;->c:Ls2/m;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c(Ls2/p;)LI/a;
    .locals 0

    .line 1
    iget-object p0, p0, Ls2/p;->b:LI/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d(Ls2/p;Ls2/q;Ljava/util/Map;)Landroid/os/Bundle;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Ls2/p;->f(Ls2/q;Ljava/util/Map;)Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final e()Lc5/r;
    .locals 7

    .line 1
    new-instance v2, Ls2/p$a;

    .line 2
    .line 3
    invoke-direct {v2, p0}, Ls2/p$a;-><init>(Ls2/p;)V

    .line 4
    .line 5
    .line 6
    new-instance v6, Lc5/r;

    .line 7
    .line 8
    new-instance v1, Ls2/p$c;

    .line 9
    .line 10
    invoke-direct {v1, v2}, Ls2/p$c;-><init>(Ls2/p$a;)V

    .line 11
    .line 12
    .line 13
    const/4 v4, 0x4

    .line 14
    const/4 v5, 0x0

    .line 15
    const/4 v3, 0x0

    .line 16
    move-object v0, v6

    .line 17
    invoke-direct/range {v0 .. v5}, Lc5/r;-><init>(Ld5/c;Ld5/d;Le5/d;ILkotlin/jvm/internal/h;)V

    .line 18
    .line 19
    .line 20
    return-object v6
.end method

.method public final f(Ls2/q;Ljava/util/Map;)Landroid/os/Bundle;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls2/q;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ls2/r;",
            ">;)",
            "Landroid/os/Bundle;"
        }
    .end annotation

    .line 1
    sget-object v0, Ls2/p$b;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    const/4 v1, 0x0

    .line 11
    if-eq p1, v0, :cond_3

    .line 12
    .line 13
    const/4 v0, 0x2

    .line 14
    if-eq p1, v0, :cond_2

    .line 15
    .line 16
    const/4 v0, 0x3

    .line 17
    if-eq p1, v0, :cond_1

    .line 18
    .line 19
    const/4 v0, 0x4

    .line 20
    if-eq p1, v0, :cond_0

    .line 21
    .line 22
    return-object v1

    .line 23
    :cond_0
    sget-object p1, Ls2/r$b;->UnlockFeaturesArgKey:Ls2/r$b;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    sget-object p1, Ls2/r$b;->SavedDataArgKey:Ls2/r$b;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    sget-object p1, Ls2/r$b;->TrackersBlockedArgKey:Ls2/r$b;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_3
    sget-object p1, Ls2/r$b;->AdsBlockedArgKey:Ls2/r$b;

    .line 33
    .line 34
    :goto_0
    if-eqz p2, :cond_9

    .line 35
    .line 36
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    check-cast p1, Ls2/r;

    .line 45
    .line 46
    if-nez p1, :cond_4

    .line 47
    .line 48
    goto/16 :goto_2

    .line 49
    .line 50
    :cond_4
    instance-of p2, p1, Ls2/r$a;

    .line 51
    .line 52
    const-string v0, "arg_count"

    .line 53
    .line 54
    if-eqz p2, :cond_5

    .line 55
    .line 56
    check-cast p1, Ls2/r$a;

    .line 57
    .line 58
    invoke-virtual {p1}, Ls2/r$a;->b()J

    .line 59
    .line 60
    .line 61
    move-result-wide p1

    .line 62
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-static {v0, p1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    filled-new-array {p1}, [Le7/n;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-static {p1}, Landroidx/core/os/BundleKt;->bundleOf([Le7/n;)Landroid/os/Bundle;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    goto :goto_1

    .line 79
    :cond_5
    instance-of p2, p1, Ls2/r$d;

    .line 80
    .line 81
    if-eqz p2, :cond_6

    .line 82
    .line 83
    check-cast p1, Ls2/r$d;

    .line 84
    .line 85
    invoke-virtual {p1}, Ls2/r$d;->b()J

    .line 86
    .line 87
    .line 88
    move-result-wide p1

    .line 89
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-static {v0, p1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    filled-new-array {p1}, [Le7/n;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-static {p1}, Landroidx/core/os/BundleKt;->bundleOf([Le7/n;)Landroid/os/Bundle;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    goto :goto_1

    .line 106
    :cond_6
    instance-of p2, p1, Ls2/r$c;

    .line 107
    .line 108
    if-eqz p2, :cond_7

    .line 109
    .line 110
    check-cast p1, Ls2/r$c;

    .line 111
    .line 112
    invoke-virtual {p1}, Ls2/r$c;->b()J

    .line 113
    .line 114
    .line 115
    move-result-wide p1

    .line 116
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    const-string p2, "arg_bytes"

    .line 121
    .line 122
    invoke-static {p2, p1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    filled-new-array {p1}, [Le7/n;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-static {p1}, Landroidx/core/os/BundleKt;->bundleOf([Le7/n;)Landroid/os/Bundle;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    goto :goto_1

    .line 135
    :cond_7
    instance-of p2, p1, Ls2/r$e;

    .line 136
    .line 137
    if-eqz p2, :cond_8

    .line 138
    .line 139
    check-cast p1, Ls2/r$e;

    .line 140
    .line 141
    invoke-virtual {p1}, Ls2/r$e;->b()Ls2/x;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    const-string p2, "arg_unlock_button_variant"

    .line 146
    .line 147
    invoke-static {p2, p1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    filled-new-array {p1}, [Le7/n;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    invoke-static {p1}, Landroidx/core/os/BundleKt;->bundleOf([Le7/n;)Landroid/os/Bundle;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    :goto_1
    return-object p1

    .line 160
    :cond_8
    new-instance p1, Le7/l;

    .line 161
    .line 162
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 163
    .line 164
    .line 165
    throw p1

    .line 166
    :cond_9
    :goto_2
    return-object v1
.end method
