.class public final LK2/c;
.super LK2/d;
.source "HomeTabAssistant.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK2/c$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0008\r\u0018\u0000 %2\u00020\u0001:\u0001&BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00080\u00070\u0006\u0012\u000c\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u0007\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00132\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\'\u0010\u001c\u001a\u00020\u00132\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u000c\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u001aH\u0014\u00a2\u0006\u0004\u0008\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008 \u0010!R \u0010\t\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00080\u00070\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\"\u0010#R\u001a\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010$\u00a8\u0006\'"
    }
    d2 = {
        "LK2/c;",
        "LK2/d;",
        "Landroid/content/Context;",
        "context",
        "LO0/a;",
        "privateBrowserManager",
        "Lg5/l;",
        "LC5/b;",
        "LK2/a;",
        "configurationLiveData",
        "configurationHolder",
        "Lv2/A;",
        "suggestionProvider",
        "Lm3/N;",
        "threading",
        "<init>",
        "(Landroid/content/Context;LO0/a;Lg5/l;LC5/b;Lv2/A;Lm3/N;)V",
        "",
        "tabsCount",
        "Le7/E;",
        "v",
        "(I)V",
        "",
        "searchQuery",
        "l",
        "(Ljava/lang/String;)V",
        "",
        "suggestions",
        "n",
        "(Ljava/lang/String;Ljava/util/List;)V",
        "i",
        "Landroid/content/Context;",
        "j",
        "LO0/a;",
        "k",
        "Lg5/l;",
        "LC5/b;",
        "m",
        "a",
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
.field public static final m:LK2/c$a;


# instance fields
.field public final i:Landroid/content/Context;

.field public final j:LO0/a;

.field public final k:Lg5/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lg5/l<",
            "LC5/b<",
            "LK2/a;",
            ">;>;"
        }
    .end annotation
.end field

.field public final l:LC5/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/b<",
            "LK2/a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LK2/c$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LK2/c$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LK2/c;->m:LK2/c$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LO0/a;Lg5/l;LC5/b;Lv2/A;Lm3/N;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "LO0/a;",
            "Lg5/l<",
            "LC5/b<",
            "LK2/a;",
            ">;>;",
            "LC5/b<",
            "LK2/a;",
            ">;",
            "Lv2/A;",
            "Lm3/N;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "privateBrowserManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "configurationLiveData"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "configurationHolder"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "suggestionProvider"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "threading"

    .line 27
    .line 28
    invoke-static {p6, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "browser-home"

    .line 32
    .line 33
    invoke-direct {p0, v0, p2, p5, p6}, LK2/d;-><init>(Ljava/lang/String;LO0/a;Lv2/A;Lm3/N;)V

    .line 34
    .line 35
    .line 36
    iput-object p1, p0, LK2/c;->i:Landroid/content/Context;

    .line 37
    .line 38
    iput-object p2, p0, LK2/c;->j:LO0/a;

    .line 39
    .line 40
    iput-object p3, p0, LK2/c;->k:Lg5/l;

    .line 41
    .line 42
    iput-object p4, p0, LK2/c;->l:LC5/b;

    .line 43
    .line 44
    return-void
.end method

.method public static final synthetic r(LK2/c;)LC5/b;
    .locals 0

    .line 1
    iget-object p0, p0, LK2/c;->l:LC5/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic s(LK2/c;)Lg5/l;
    .locals 0

    .line 1
    iget-object p0, p0, LK2/c;->k:Lg5/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic t(LK2/c;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, LK2/c;->i:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic u(LK2/c;)LO0/a;
    .locals 0

    .line 1
    iget-object p0, p0, LK2/c;->j:LO0/a;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public l(Ljava/lang/String;)V
    .locals 11

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const-string v0, ""

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    move-object v0, p1

    .line 7
    :goto_0
    iget-object v1, p0, LK2/c;->l:LC5/b;

    .line 8
    .line 9
    iget-object v2, p0, LK2/c;->j:LO0/a;

    .line 10
    .line 11
    invoke-interface {v2}, LO0/a;->f3()Z

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    invoke-virtual {p0, p1}, LK2/d;->h(Ljava/lang/String;)Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v6

    .line 19
    iget-object p1, p0, LK2/c;->l:LC5/b;

    .line 20
    .line 21
    invoke-virtual {p1}, LC5/b;->a()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    instance-of v2, p1, LK2/a$b;

    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    if-eqz v2, :cond_1

    .line 29
    .line 30
    check-cast p1, LK2/a$b;

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move-object p1, v3

    .line 34
    :goto_1
    const/4 v2, 0x0

    .line 35
    const/4 v5, 0x1

    .line 36
    if-eqz p1, :cond_4

    .line 37
    .line 38
    invoke-virtual {p1}, LK2/a$b;->a()Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    if-eqz p1, :cond_4

    .line 43
    .line 44
    invoke-static {p1, v5}, Lf7/q;->e0(Ljava/util/List;I)Ljava/util/List;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    if-eqz p1, :cond_4

    .line 49
    .line 50
    new-instance v7, Ljava/util/ArrayList;

    .line 51
    .line 52
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 53
    .line 54
    .line 55
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    :cond_2
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 60
    .line 61
    .line 62
    move-result v8

    .line 63
    if-eqz v8, :cond_3

    .line 64
    .line 65
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v8

    .line 69
    move-object v9, v8

    .line 70
    check-cast v9, Ljava/lang/String;

    .line 71
    .line 72
    const/4 v10, 0x2

    .line 73
    invoke-static {v9, v0, v2, v10, v3}, LN8/o;->P(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v9

    .line 77
    if-eqz v9, :cond_2

    .line 78
    .line 79
    invoke-interface {v7, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_3
    invoke-static {v7, v0}, Lf7/q;->I0(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    if-eqz p1, :cond_4

    .line 88
    .line 89
    goto :goto_3

    .line 90
    :cond_4
    invoke-static {v0}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    :goto_3
    iget-object v0, p0, LK2/c;->j:LO0/a;

    .line 95
    .line 96
    invoke-interface {v0}, LO0/a;->x1()Lcom/adguard/android/model/private_browser/SearchEngine;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    iget-object v0, p0, LK2/c;->j:LO0/a;

    .line 105
    .line 106
    invoke-interface {v0}, LO0/a;->g()Z

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    if-nez v0, :cond_6

    .line 111
    .line 112
    iget-object v0, p0, LK2/c;->j:LO0/a;

    .line 113
    .line 114
    invoke-interface {v0}, LO0/a;->f3()Z

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    if-eqz v0, :cond_5

    .line 119
    .line 120
    goto :goto_4

    .line 121
    :cond_5
    move v8, v2

    .line 122
    goto :goto_5

    .line 123
    :cond_6
    :goto_4
    move v8, v5

    .line 124
    :goto_5
    new-instance v0, LK2/a$b;

    .line 125
    .line 126
    move-object v3, v0

    .line 127
    move-object v5, p1

    .line 128
    invoke-direct/range {v3 .. v8}, LK2/a$b;-><init>(ZLjava/util/List;Ljava/util/List;Ljava/lang/String;Z)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v1, v0}, LC5/b;->e(Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    iget-object p1, p0, LK2/c;->k:Lg5/l;

    .line 135
    .line 136
    iget-object v0, p0, LK2/c;->l:LC5/b;

    .line 137
    .line 138
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    return-void
.end method

.method public n(Ljava/lang/String;Ljava/util/List;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "suggestions"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LK2/c;->l:LC5/b;

    .line 7
    .line 8
    iget-object v1, p0, LK2/c;->j:LO0/a;

    .line 9
    .line 10
    invoke-interface {v1}, LO0/a;->f3()Z

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    invoke-virtual {p0, p1}, LK2/d;->h(Ljava/lang/String;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v5

    .line 18
    if-nez p1, :cond_0

    .line 19
    .line 20
    const-string p1, ""

    .line 21
    .line 22
    :cond_0
    invoke-static {p2, p1}, Lf7/q;->I0(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    iget-object p1, p0, LK2/c;->j:LO0/a;

    .line 27
    .line 28
    invoke-interface {p1}, LO0/a;->x1()Lcom/adguard/android/model/private_browser/SearchEngine;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v6

    .line 36
    iget-object p1, p0, LK2/c;->j:LO0/a;

    .line 37
    .line 38
    invoke-interface {p1}, LO0/a;->g()Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-nez p1, :cond_2

    .line 43
    .line 44
    iget-object p1, p0, LK2/c;->j:LO0/a;

    .line 45
    .line 46
    invoke-interface {p1}, LO0/a;->f3()Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_1

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    const/4 p1, 0x0

    .line 54
    :goto_0
    move v7, p1

    .line 55
    goto :goto_2

    .line 56
    :cond_2
    :goto_1
    const/4 p1, 0x1

    .line 57
    goto :goto_0

    .line 58
    :goto_2
    new-instance p1, LK2/a$b;

    .line 59
    .line 60
    move-object v2, p1

    .line 61
    invoke-direct/range {v2 .. v7}, LK2/a$b;-><init>(ZLjava/util/List;Ljava/util/List;Ljava/lang/String;Z)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, p1}, LC5/b;->e(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    iget-object p1, p0, LK2/c;->k:Lg5/l;

    .line 68
    .line 69
    iget-object p2, p0, LK2/c;->l:LC5/b;

    .line 70
    .line 71
    invoke-virtual {p1, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public final v(I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LK2/d;->g()Lm3/L;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LK2/c$b;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1}, LK2/c$b;-><init>(LK2/c;I)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
