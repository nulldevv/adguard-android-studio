.class public final Lcom/adguard/android/management/filtering/a$c$f;
.super Ljava/lang/Object;
.source "FilteringManager.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/management/filtering/a$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "f"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0002\u0008&\u0008\u0086\u0008\u0018\u00002\u00020\u0001B\u007f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000e\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000c\u0012\u0006\u0010\u0010\u001a\u00020\u000c\u0012\u0006\u0010\u0011\u001a\u00020\u000c\u0012\u0006\u0010\u0012\u001a\u00020\u000c\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0017\u001a\u00020\u000c\u0012\u0006\u0010\u0018\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bH\u00d6\u0001\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0015H\u00d6\u0001\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u001a\u0010!\u001a\u00020\u000c2\u0008\u0010 \u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u0008!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008#\u0010$\u001a\u0004\u0008%\u0010&R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\'\u0010(\u001a\u0004\u0008)\u0010*R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008+\u0010,\u001a\u0004\u0008-\u0010.R\u0017\u0010\t\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008/\u00100\u001a\u0004\u0008/\u00101R\u0017\u0010\u000b\u001a\u00020\n8\u0006\u00a2\u0006\u000c\n\u0004\u00082\u00103\u001a\u0004\u00082\u00104R\u0017\u0010\r\u001a\u00020\u000c8\u0006\u00a2\u0006\u000c\n\u0004\u0008-\u00105\u001a\u0004\u0008#\u00106R\u0017\u0010\u000e\u001a\u00020\u000c8\u0006\u00a2\u0006\u000c\n\u0004\u00087\u00105\u001a\u0004\u0008\'\u00106R\u0017\u0010\u000f\u001a\u00020\u000c8\u0006\u00a2\u0006\u000c\n\u0004\u00088\u00105\u001a\u0004\u0008+\u00106R\u0017\u0010\u0010\u001a\u00020\u000c8\u0006\u00a2\u0006\u000c\n\u0004\u0008%\u00105\u001a\u0004\u00088\u00106R\u0017\u0010\u0011\u001a\u00020\u000c8\u0006\u00a2\u0006\u000c\n\u0004\u00089\u00105\u001a\u0004\u00087\u00106R\u0017\u0010\u0012\u001a\u00020\u000c8\u0006\u00a2\u0006\u000c\n\u0004\u0008:\u00105\u001a\u0004\u0008;\u00106R\u0017\u0010\u0014\u001a\u00020\u00138\u0006\u00a2\u0006\u000c\n\u0004\u0008;\u0010<\u001a\u0004\u0008:\u0010=R\u0017\u0010\u0016\u001a\u00020\u00158\u0006\u00a2\u0006\u000c\n\u0004\u0008>\u0010?\u001a\u0004\u0008@\u0010\u001fR\u0017\u0010\u0017\u001a\u00020\u000c8\u0006\u00a2\u0006\u000c\n\u0004\u0008@\u00105\u001a\u0004\u0008>\u00106R\u0017\u0010\u0018\u001a\u00020\u000c8\u0006\u00a2\u0006\u000c\n\u0004\u0008)\u00105\u001a\u0004\u00089\u00106\u00a8\u0006A"
    }
    d2 = {
        "Lcom/adguard/android/management/filtering/a$c$f;",
        "",
        "Lcom/adguard/android/management/filtering/a$c$d;",
        "firstPartyCookieParams",
        "Lcom/adguard/android/management/filtering/a$c$g;",
        "thirdPartyCookieParams",
        "Lcom/adguard/android/management/filtering/a$c$c;",
        "customUserAgentParams",
        "Lcom/adguard/android/management/filtering/a$c$a;",
        "customIPAddressParams",
        "Lcom/adguard/android/management/filtering/a$c$b;",
        "customRefererParams",
        "",
        "blockLocation",
        "blockPushApi",
        "blockWebRtc",
        "disableThirdPartyRequestsAuthorization",
        "disableCacheForThirdPartyRequests",
        "removeXClientDataHeader",
        "Lcom/adguard/android/management/filtering/a$c$e;",
        "protectFromDpiParams",
        "",
        "splitDelayMs",
        "sendDoNotTrackSignals",
        "hideSearchQuery",
        "<init>",
        "(Lcom/adguard/android/management/filtering/a$c$d;Lcom/adguard/android/management/filtering/a$c$g;Lcom/adguard/android/management/filtering/a$c$c;Lcom/adguard/android/management/filtering/a$c$a;Lcom/adguard/android/management/filtering/a$c$b;ZZZZZZLcom/adguard/android/management/filtering/a$c$e;IZZ)V",
        "",
        "toString",
        "()Ljava/lang/String;",
        "hashCode",
        "()I",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "a",
        "Lcom/adguard/android/management/filtering/a$c$d;",
        "i",
        "()Lcom/adguard/android/management/filtering/a$c$d;",
        "b",
        "Lcom/adguard/android/management/filtering/a$c$g;",
        "o",
        "()Lcom/adguard/android/management/filtering/a$c$g;",
        "c",
        "Lcom/adguard/android/management/filtering/a$c$c;",
        "f",
        "()Lcom/adguard/android/management/filtering/a$c$c;",
        "d",
        "Lcom/adguard/android/management/filtering/a$c$a;",
        "()Lcom/adguard/android/management/filtering/a$c$a;",
        "e",
        "Lcom/adguard/android/management/filtering/a$c$b;",
        "()Lcom/adguard/android/management/filtering/a$c$b;",
        "Z",
        "()Z",
        "g",
        "h",
        "j",
        "k",
        "l",
        "Lcom/adguard/android/management/filtering/a$c$e;",
        "()Lcom/adguard/android/management/filtering/a$c$e;",
        "m",
        "I",
        "n",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Lcom/adguard/android/management/filtering/a$c$d;

.field public final b:Lcom/adguard/android/management/filtering/a$c$g;

.field public final c:Lcom/adguard/android/management/filtering/a$c$c;

.field public final d:Lcom/adguard/android/management/filtering/a$c$a;

.field public final e:Lcom/adguard/android/management/filtering/a$c$b;

.field public final f:Z

.field public final g:Z

.field public final h:Z

.field public final i:Z

.field public final j:Z

.field public final k:Z

.field public final l:Lcom/adguard/android/management/filtering/a$c$e;

.field public final m:I

.field public final n:Z

.field public final o:Z


# direct methods
.method public constructor <init>(Lcom/adguard/android/management/filtering/a$c$d;Lcom/adguard/android/management/filtering/a$c$g;Lcom/adguard/android/management/filtering/a$c$c;Lcom/adguard/android/management/filtering/a$c$a;Lcom/adguard/android/management/filtering/a$c$b;ZZZZZZLcom/adguard/android/management/filtering/a$c$e;IZZ)V
    .locals 8

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object/from16 v6, p12

    const-string v7, "firstPartyCookieParams"

    invoke-static {p1, v7}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v7, "thirdPartyCookieParams"

    invoke-static {p2, v7}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v7, "customUserAgentParams"

    invoke-static {p3, v7}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v7, "customIPAddressParams"

    invoke-static {p4, v7}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v7, "customRefererParams"

    invoke-static {p5, v7}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v7, "protectFromDpiParams"

    invoke-static {v6, v7}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object v1, v0, Lcom/adguard/android/management/filtering/a$c$f;->a:Lcom/adguard/android/management/filtering/a$c$d;

    .line 3
    iput-object v2, v0, Lcom/adguard/android/management/filtering/a$c$f;->b:Lcom/adguard/android/management/filtering/a$c$g;

    .line 4
    iput-object v3, v0, Lcom/adguard/android/management/filtering/a$c$f;->c:Lcom/adguard/android/management/filtering/a$c$c;

    .line 5
    iput-object v4, v0, Lcom/adguard/android/management/filtering/a$c$f;->d:Lcom/adguard/android/management/filtering/a$c$a;

    .line 6
    iput-object v5, v0, Lcom/adguard/android/management/filtering/a$c$f;->e:Lcom/adguard/android/management/filtering/a$c$b;

    move v1, p6

    .line 7
    iput-boolean v1, v0, Lcom/adguard/android/management/filtering/a$c$f;->f:Z

    move v1, p7

    .line 8
    iput-boolean v1, v0, Lcom/adguard/android/management/filtering/a$c$f;->g:Z

    move/from16 v1, p8

    .line 9
    iput-boolean v1, v0, Lcom/adguard/android/management/filtering/a$c$f;->h:Z

    move/from16 v1, p9

    .line 10
    iput-boolean v1, v0, Lcom/adguard/android/management/filtering/a$c$f;->i:Z

    move/from16 v1, p10

    .line 11
    iput-boolean v1, v0, Lcom/adguard/android/management/filtering/a$c$f;->j:Z

    move/from16 v1, p11

    .line 12
    iput-boolean v1, v0, Lcom/adguard/android/management/filtering/a$c$f;->k:Z

    .line 13
    iput-object v6, v0, Lcom/adguard/android/management/filtering/a$c$f;->l:Lcom/adguard/android/management/filtering/a$c$e;

    move/from16 v1, p13

    .line 14
    iput v1, v0, Lcom/adguard/android/management/filtering/a$c$f;->m:I

    move/from16 v1, p14

    .line 15
    iput-boolean v1, v0, Lcom/adguard/android/management/filtering/a$c$f;->n:Z

    move/from16 v1, p15

    .line 16
    iput-boolean v1, v0, Lcom/adguard/android/management/filtering/a$c$f;->o:Z

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/android/management/filtering/a$c$f;->f:Z

    .line 2
    .line 3
    return v0
.end method

.method public final b()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/android/management/filtering/a$c$f;->g:Z

    .line 2
    .line 3
    return v0
.end method

.method public final c()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/android/management/filtering/a$c$f;->h:Z

    .line 2
    .line 3
    return v0
.end method

.method public final d()Lcom/adguard/android/management/filtering/a$c$a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/a$c$f;->d:Lcom/adguard/android/management/filtering/a$c$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e()Lcom/adguard/android/management/filtering/a$c$b;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/a$c$f;->e:Lcom/adguard/android/management/filtering/a$c$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/adguard/android/management/filtering/a$c$f;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lcom/adguard/android/management/filtering/a$c$f;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/adguard/android/management/filtering/a$c$f;->a:Lcom/adguard/android/management/filtering/a$c$d;

    .line 14
    .line 15
    iget-object v3, p1, Lcom/adguard/android/management/filtering/a$c$f;->a:Lcom/adguard/android/management/filtering/a$c$d;

    .line 16
    .line 17
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    iget-object v1, p0, Lcom/adguard/android/management/filtering/a$c$f;->b:Lcom/adguard/android/management/filtering/a$c$g;

    .line 25
    .line 26
    iget-object v3, p1, Lcom/adguard/android/management/filtering/a$c$f;->b:Lcom/adguard/android/management/filtering/a$c$g;

    .line 27
    .line 28
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_3

    .line 33
    .line 34
    return v2

    .line 35
    :cond_3
    iget-object v1, p0, Lcom/adguard/android/management/filtering/a$c$f;->c:Lcom/adguard/android/management/filtering/a$c$c;

    .line 36
    .line 37
    iget-object v3, p1, Lcom/adguard/android/management/filtering/a$c$f;->c:Lcom/adguard/android/management/filtering/a$c$c;

    .line 38
    .line 39
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_4

    .line 44
    .line 45
    return v2

    .line 46
    :cond_4
    iget-object v1, p0, Lcom/adguard/android/management/filtering/a$c$f;->d:Lcom/adguard/android/management/filtering/a$c$a;

    .line 47
    .line 48
    iget-object v3, p1, Lcom/adguard/android/management/filtering/a$c$f;->d:Lcom/adguard/android/management/filtering/a$c$a;

    .line 49
    .line 50
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_5

    .line 55
    .line 56
    return v2

    .line 57
    :cond_5
    iget-object v1, p0, Lcom/adguard/android/management/filtering/a$c$f;->e:Lcom/adguard/android/management/filtering/a$c$b;

    .line 58
    .line 59
    iget-object v3, p1, Lcom/adguard/android/management/filtering/a$c$f;->e:Lcom/adguard/android/management/filtering/a$c$b;

    .line 60
    .line 61
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-nez v1, :cond_6

    .line 66
    .line 67
    return v2

    .line 68
    :cond_6
    iget-boolean v1, p0, Lcom/adguard/android/management/filtering/a$c$f;->f:Z

    .line 69
    .line 70
    iget-boolean v3, p1, Lcom/adguard/android/management/filtering/a$c$f;->f:Z

    .line 71
    .line 72
    if-eq v1, v3, :cond_7

    .line 73
    .line 74
    return v2

    .line 75
    :cond_7
    iget-boolean v1, p0, Lcom/adguard/android/management/filtering/a$c$f;->g:Z

    .line 76
    .line 77
    iget-boolean v3, p1, Lcom/adguard/android/management/filtering/a$c$f;->g:Z

    .line 78
    .line 79
    if-eq v1, v3, :cond_8

    .line 80
    .line 81
    return v2

    .line 82
    :cond_8
    iget-boolean v1, p0, Lcom/adguard/android/management/filtering/a$c$f;->h:Z

    .line 83
    .line 84
    iget-boolean v3, p1, Lcom/adguard/android/management/filtering/a$c$f;->h:Z

    .line 85
    .line 86
    if-eq v1, v3, :cond_9

    .line 87
    .line 88
    return v2

    .line 89
    :cond_9
    iget-boolean v1, p0, Lcom/adguard/android/management/filtering/a$c$f;->i:Z

    .line 90
    .line 91
    iget-boolean v3, p1, Lcom/adguard/android/management/filtering/a$c$f;->i:Z

    .line 92
    .line 93
    if-eq v1, v3, :cond_a

    .line 94
    .line 95
    return v2

    .line 96
    :cond_a
    iget-boolean v1, p0, Lcom/adguard/android/management/filtering/a$c$f;->j:Z

    .line 97
    .line 98
    iget-boolean v3, p1, Lcom/adguard/android/management/filtering/a$c$f;->j:Z

    .line 99
    .line 100
    if-eq v1, v3, :cond_b

    .line 101
    .line 102
    return v2

    .line 103
    :cond_b
    iget-boolean v1, p0, Lcom/adguard/android/management/filtering/a$c$f;->k:Z

    .line 104
    .line 105
    iget-boolean v3, p1, Lcom/adguard/android/management/filtering/a$c$f;->k:Z

    .line 106
    .line 107
    if-eq v1, v3, :cond_c

    .line 108
    .line 109
    return v2

    .line 110
    :cond_c
    iget-object v1, p0, Lcom/adguard/android/management/filtering/a$c$f;->l:Lcom/adguard/android/management/filtering/a$c$e;

    .line 111
    .line 112
    iget-object v3, p1, Lcom/adguard/android/management/filtering/a$c$f;->l:Lcom/adguard/android/management/filtering/a$c$e;

    .line 113
    .line 114
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    if-nez v1, :cond_d

    .line 119
    .line 120
    return v2

    .line 121
    :cond_d
    iget v1, p0, Lcom/adguard/android/management/filtering/a$c$f;->m:I

    .line 122
    .line 123
    iget v3, p1, Lcom/adguard/android/management/filtering/a$c$f;->m:I

    .line 124
    .line 125
    if-eq v1, v3, :cond_e

    .line 126
    .line 127
    return v2

    .line 128
    :cond_e
    iget-boolean v1, p0, Lcom/adguard/android/management/filtering/a$c$f;->n:Z

    .line 129
    .line 130
    iget-boolean v3, p1, Lcom/adguard/android/management/filtering/a$c$f;->n:Z

    .line 131
    .line 132
    if-eq v1, v3, :cond_f

    .line 133
    .line 134
    return v2

    .line 135
    :cond_f
    iget-boolean v1, p0, Lcom/adguard/android/management/filtering/a$c$f;->o:Z

    .line 136
    .line 137
    iget-boolean p1, p1, Lcom/adguard/android/management/filtering/a$c$f;->o:Z

    .line 138
    .line 139
    if-eq v1, p1, :cond_10

    .line 140
    .line 141
    return v2

    .line 142
    :cond_10
    return v0
.end method

.method public final f()Lcom/adguard/android/management/filtering/a$c$c;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/a$c$f;->c:Lcom/adguard/android/management/filtering/a$c$c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/android/management/filtering/a$c$f;->j:Z

    .line 2
    .line 3
    return v0
.end method

.method public final h()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/android/management/filtering/a$c$f;->i:Z

    .line 2
    .line 3
    return v0
.end method

.method public hashCode()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/a$c$f;->a:Lcom/adguard/android/management/filtering/a$c$d;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/adguard/android/management/filtering/a$c$d;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-object v1, p0, Lcom/adguard/android/management/filtering/a$c$f;->b:Lcom/adguard/android/management/filtering/a$c$g;

    .line 10
    .line 11
    invoke-virtual {v1}, Lcom/adguard/android/management/filtering/a$c$g;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/2addr v0, v1

    .line 16
    mul-int/lit8 v0, v0, 0x1f

    .line 17
    .line 18
    iget-object v1, p0, Lcom/adguard/android/management/filtering/a$c$f;->c:Lcom/adguard/android/management/filtering/a$c$c;

    .line 19
    .line 20
    invoke-virtual {v1}, Lcom/adguard/android/management/filtering/a$c$c;->hashCode()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    add-int/2addr v0, v1

    .line 25
    mul-int/lit8 v0, v0, 0x1f

    .line 26
    .line 27
    iget-object v1, p0, Lcom/adguard/android/management/filtering/a$c$f;->d:Lcom/adguard/android/management/filtering/a$c$a;

    .line 28
    .line 29
    invoke-virtual {v1}, Lcom/adguard/android/management/filtering/a$c$a;->hashCode()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    add-int/2addr v0, v1

    .line 34
    mul-int/lit8 v0, v0, 0x1f

    .line 35
    .line 36
    iget-object v1, p0, Lcom/adguard/android/management/filtering/a$c$f;->e:Lcom/adguard/android/management/filtering/a$c$b;

    .line 37
    .line 38
    invoke-virtual {v1}, Lcom/adguard/android/management/filtering/a$c$b;->hashCode()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    add-int/2addr v0, v1

    .line 43
    mul-int/lit8 v0, v0, 0x1f

    .line 44
    .line 45
    iget-boolean v1, p0, Lcom/adguard/android/management/filtering/a$c$f;->f:Z

    .line 46
    .line 47
    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    add-int/2addr v0, v1

    .line 52
    mul-int/lit8 v0, v0, 0x1f

    .line 53
    .line 54
    iget-boolean v1, p0, Lcom/adguard/android/management/filtering/a$c$f;->g:Z

    .line 55
    .line 56
    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    add-int/2addr v0, v1

    .line 61
    mul-int/lit8 v0, v0, 0x1f

    .line 62
    .line 63
    iget-boolean v1, p0, Lcom/adguard/android/management/filtering/a$c$f;->h:Z

    .line 64
    .line 65
    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    add-int/2addr v0, v1

    .line 70
    mul-int/lit8 v0, v0, 0x1f

    .line 71
    .line 72
    iget-boolean v1, p0, Lcom/adguard/android/management/filtering/a$c$f;->i:Z

    .line 73
    .line 74
    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    add-int/2addr v0, v1

    .line 79
    mul-int/lit8 v0, v0, 0x1f

    .line 80
    .line 81
    iget-boolean v1, p0, Lcom/adguard/android/management/filtering/a$c$f;->j:Z

    .line 82
    .line 83
    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    add-int/2addr v0, v1

    .line 88
    mul-int/lit8 v0, v0, 0x1f

    .line 89
    .line 90
    iget-boolean v1, p0, Lcom/adguard/android/management/filtering/a$c$f;->k:Z

    .line 91
    .line 92
    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    add-int/2addr v0, v1

    .line 97
    mul-int/lit8 v0, v0, 0x1f

    .line 98
    .line 99
    iget-object v1, p0, Lcom/adguard/android/management/filtering/a$c$f;->l:Lcom/adguard/android/management/filtering/a$c$e;

    .line 100
    .line 101
    invoke-virtual {v1}, Lcom/adguard/android/management/filtering/a$c$e;->hashCode()I

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    add-int/2addr v0, v1

    .line 106
    mul-int/lit8 v0, v0, 0x1f

    .line 107
    .line 108
    iget v1, p0, Lcom/adguard/android/management/filtering/a$c$f;->m:I

    .line 109
    .line 110
    invoke-static {v1}, Ljava/lang/Integer;->hashCode(I)I

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    add-int/2addr v0, v1

    .line 115
    mul-int/lit8 v0, v0, 0x1f

    .line 116
    .line 117
    iget-boolean v1, p0, Lcom/adguard/android/management/filtering/a$c$f;->n:Z

    .line 118
    .line 119
    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 120
    .line 121
    .line 122
    move-result v1

    .line 123
    add-int/2addr v0, v1

    .line 124
    mul-int/lit8 v0, v0, 0x1f

    .line 125
    .line 126
    iget-boolean v1, p0, Lcom/adguard/android/management/filtering/a$c$f;->o:Z

    .line 127
    .line 128
    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 129
    .line 130
    .line 131
    move-result v1

    .line 132
    add-int/2addr v0, v1

    .line 133
    return v0
.end method

.method public final i()Lcom/adguard/android/management/filtering/a$c$d;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/a$c$f;->a:Lcom/adguard/android/management/filtering/a$c$d;

    .line 2
    .line 3
    return-object v0
.end method

.method public final j()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/android/management/filtering/a$c$f;->o:Z

    .line 2
    .line 3
    return v0
.end method

.method public final k()Lcom/adguard/android/management/filtering/a$c$e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/a$c$f;->l:Lcom/adguard/android/management/filtering/a$c$e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final l()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/android/management/filtering/a$c$f;->k:Z

    .line 2
    .line 3
    return v0
.end method

.method public final m()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/android/management/filtering/a$c$f;->n:Z

    .line 2
    .line 3
    return v0
.end method

.method public final n()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/android/management/filtering/a$c$f;->m:I

    .line 2
    .line 3
    return v0
.end method

.method public final o()Lcom/adguard/android/management/filtering/a$c$g;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/filtering/a$c$f;->b:Lcom/adguard/android/management/filtering/a$c$g;

    .line 2
    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/adguard/android/management/filtering/a$c$f;->a:Lcom/adguard/android/management/filtering/a$c$d;

    .line 4
    .line 5
    iget-object v2, v0, Lcom/adguard/android/management/filtering/a$c$f;->b:Lcom/adguard/android/management/filtering/a$c$g;

    .line 6
    .line 7
    iget-object v3, v0, Lcom/adguard/android/management/filtering/a$c$f;->c:Lcom/adguard/android/management/filtering/a$c$c;

    .line 8
    .line 9
    iget-object v4, v0, Lcom/adguard/android/management/filtering/a$c$f;->d:Lcom/adguard/android/management/filtering/a$c$a;

    .line 10
    .line 11
    iget-object v5, v0, Lcom/adguard/android/management/filtering/a$c$f;->e:Lcom/adguard/android/management/filtering/a$c$b;

    .line 12
    .line 13
    iget-boolean v6, v0, Lcom/adguard/android/management/filtering/a$c$f;->f:Z

    .line 14
    .line 15
    iget-boolean v7, v0, Lcom/adguard/android/management/filtering/a$c$f;->g:Z

    .line 16
    .line 17
    iget-boolean v8, v0, Lcom/adguard/android/management/filtering/a$c$f;->h:Z

    .line 18
    .line 19
    iget-boolean v9, v0, Lcom/adguard/android/management/filtering/a$c$f;->i:Z

    .line 20
    .line 21
    iget-boolean v10, v0, Lcom/adguard/android/management/filtering/a$c$f;->j:Z

    .line 22
    .line 23
    iget-boolean v11, v0, Lcom/adguard/android/management/filtering/a$c$f;->k:Z

    .line 24
    .line 25
    iget-object v12, v0, Lcom/adguard/android/management/filtering/a$c$f;->l:Lcom/adguard/android/management/filtering/a$c$e;

    .line 26
    .line 27
    iget v13, v0, Lcom/adguard/android/management/filtering/a$c$f;->m:I

    .line 28
    .line 29
    iget-boolean v14, v0, Lcom/adguard/android/management/filtering/a$c$f;->n:Z

    .line 30
    .line 31
    iget-boolean v15, v0, Lcom/adguard/android/management/filtering/a$c$f;->o:Z

    .line 32
    .line 33
    new-instance v0, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    move/from16 v16, v15

    .line 39
    .line 40
    const-string v15, "StealthModeParams(firstPartyCookieParams="

    .line 41
    .line 42
    invoke-virtual {v0, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string v1, ", thirdPartyCookieParams="

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string v1, ", customUserAgentParams="

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const-string v1, ", customIPAddressParams="

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    const-string v1, ", customRefererParams="

    .line 73
    .line 74
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const-string v1, ", blockLocation="

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    const-string v1, ", blockPushApi="

    .line 89
    .line 90
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    const-string v1, ", blockWebRtc="

    .line 97
    .line 98
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    const-string v1, ", disableThirdPartyRequestsAuthorization="

    .line 105
    .line 106
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    const-string v1, ", disableCacheForThirdPartyRequests="

    .line 113
    .line 114
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    const-string v1, ", removeXClientDataHeader="

    .line 121
    .line 122
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    const-string v1, ", protectFromDpiParams="

    .line 129
    .line 130
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    const-string v1, ", splitDelayMs="

    .line 137
    .line 138
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    const-string v1, ", sendDoNotTrackSignals="

    .line 145
    .line 146
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    const-string v1, ", hideSearchQuery="

    .line 153
    .line 154
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    move/from16 v1, v16

    .line 158
    .line 159
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    const-string v1, ")"

    .line 163
    .line 164
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    return-object v0
.end method
