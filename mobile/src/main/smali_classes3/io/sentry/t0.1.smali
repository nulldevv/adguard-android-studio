.class public final Lio/sentry/t0;
.super Ljava/lang/Object;
.source "MainEventProcessor.java"

# interfaces
.implements Lio/sentry/y;
.implements Ljava/io/Closeable;


# instance fields
.field public final e:Lio/sentry/q2;

.field public final i:Lio/sentry/x2;

.field public final j:Lio/sentry/b2;

.field public volatile k:Lio/sentry/F;


# direct methods
.method public constructor <init>(Lio/sentry/q2;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lio/sentry/t0;->k:Lio/sentry/F;

    .line 6
    .line 7
    const-string v0, "The SentryOptions is required."

    .line 8
    .line 9
    invoke-static {p1, v0}, Lio/sentry/util/p;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Lio/sentry/q2;

    .line 14
    .line 15
    iput-object p1, p0, Lio/sentry/t0;->e:Lio/sentry/q2;

    .line 16
    .line 17
    new-instance v0, Lio/sentry/w2;

    .line 18
    .line 19
    invoke-direct {v0, p1}, Lio/sentry/w2;-><init>(Lio/sentry/q2;)V

    .line 20
    .line 21
    .line 22
    new-instance v1, Lio/sentry/b2;

    .line 23
    .line 24
    invoke-direct {v1, v0}, Lio/sentry/b2;-><init>(Lio/sentry/w2;)V

    .line 25
    .line 26
    .line 27
    iput-object v1, p0, Lio/sentry/t0;->j:Lio/sentry/b2;

    .line 28
    .line 29
    new-instance v1, Lio/sentry/x2;

    .line 30
    .line 31
    invoke-direct {v1, v0, p1}, Lio/sentry/x2;-><init>(Lio/sentry/w2;Lio/sentry/q2;)V

    .line 32
    .line 33
    .line 34
    iput-object v1, p0, Lio/sentry/t0;->i:Lio/sentry/x2;

    .line 35
    .line 36
    return-void
.end method

.method private D(Lio/sentry/u1;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lio/sentry/u1;->Q()Lio/sentry/protocol/B;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lio/sentry/protocol/B;

    .line 8
    .line 9
    invoke-direct {v0}, Lio/sentry/protocol/B;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, v0}, Lio/sentry/u1;->f0(Lio/sentry/protocol/B;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    invoke-virtual {v0}, Lio/sentry/protocol/B;->l()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-nez p1, :cond_1

    .line 20
    .line 21
    const-string p1, "{{auto}}"

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Lio/sentry/protocol/B;->o(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    return-void
.end method

.method private E0(Lio/sentry/u1;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lio/sentry/u1;->L()Lio/sentry/protocol/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lio/sentry/t0;->e:Lio/sentry/q2;

    .line 8
    .line 9
    invoke-virtual {v0}, Lio/sentry/q2;->getSdkVersion()Lio/sentry/protocol/p;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p1, v0}, Lio/sentry/u1;->b0(Lio/sentry/protocol/p;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method private R(Lio/sentry/u1;)V
    .locals 5

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lio/sentry/t0;->e:Lio/sentry/q2;

    .line 7
    .line 8
    invoke-virtual {v1}, Lio/sentry/q2;->getProguardUuid()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    new-instance v1, Lio/sentry/protocol/DebugImage;

    .line 15
    .line 16
    invoke-direct {v1}, Lio/sentry/protocol/DebugImage;-><init>()V

    .line 17
    .line 18
    .line 19
    const-string v2, "proguard"

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Lio/sentry/protocol/DebugImage;->setType(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iget-object v2, p0, Lio/sentry/t0;->e:Lio/sentry/q2;

    .line 25
    .line 26
    invoke-virtual {v2}, Lio/sentry/q2;->getProguardUuid()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v1, v2}, Lio/sentry/protocol/DebugImage;->setUuid(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    :cond_0
    iget-object v1, p0, Lio/sentry/t0;->e:Lio/sentry/q2;

    .line 37
    .line 38
    invoke-virtual {v1}, Lio/sentry/q2;->getBundleIds()Ljava/util/Set;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-eqz v2, :cond_1

    .line 51
    .line 52
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    check-cast v2, Ljava/lang/String;

    .line 57
    .line 58
    new-instance v3, Lio/sentry/protocol/DebugImage;

    .line 59
    .line 60
    invoke-direct {v3}, Lio/sentry/protocol/DebugImage;-><init>()V

    .line 61
    .line 62
    .line 63
    const-string v4, "jvm"

    .line 64
    .line 65
    invoke-virtual {v3, v4}, Lio/sentry/protocol/DebugImage;->setType(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v3, v2}, Lio/sentry/protocol/DebugImage;->setDebugId(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_1
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-nez v1, :cond_4

    .line 80
    .line 81
    invoke-virtual {p1}, Lio/sentry/u1;->D()Lio/sentry/protocol/d;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    if-nez v1, :cond_2

    .line 86
    .line 87
    new-instance v1, Lio/sentry/protocol/d;

    .line 88
    .line 89
    invoke-direct {v1}, Lio/sentry/protocol/d;-><init>()V

    .line 90
    .line 91
    .line 92
    :cond_2
    invoke-virtual {v1}, Lio/sentry/protocol/d;->c()Ljava/util/List;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    if-nez v2, :cond_3

    .line 97
    .line 98
    invoke-virtual {v1, v0}, Lio/sentry/protocol/d;->d(Ljava/util/List;)V

    .line 99
    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_3
    invoke-virtual {v1}, Lio/sentry/protocol/d;->c()Ljava/util/List;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    invoke-interface {v2, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 107
    .line 108
    .line 109
    :goto_1
    invoke-virtual {p1, v1}, Lio/sentry/u1;->S(Lio/sentry/protocol/d;)V

    .line 110
    .line 111
    .line 112
    :cond_4
    return-void
.end method

.method private X(Lio/sentry/u1;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lio/sentry/u1;->E()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lio/sentry/t0;->e:Lio/sentry/q2;

    .line 8
    .line 9
    invoke-virtual {v0}, Lio/sentry/q2;->getDist()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p1, v0}, Lio/sentry/u1;->T(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method private f0(Lio/sentry/u1;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lio/sentry/u1;->F()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lio/sentry/t0;->e:Lio/sentry/q2;

    .line 8
    .line 9
    invoke-virtual {v0}, Lio/sentry/q2;->getEnvironment()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p1, v0}, Lio/sentry/u1;->U(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method private s0(Lio/sentry/u1;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lio/sentry/u1;->I()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string v0, "java"

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Lio/sentry/u1;->Y(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method private x0(Lio/sentry/u1;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lio/sentry/u1;->J()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lio/sentry/t0;->e:Lio/sentry/q2;

    .line 8
    .line 9
    invoke-virtual {v0}, Lio/sentry/q2;->getRelease()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p1, v0}, Lio/sentry/u1;->Z(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method


# virtual methods
.method public final I0(Lio/sentry/u1;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lio/sentry/u1;->M()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lio/sentry/t0;->e:Lio/sentry/q2;

    .line 8
    .line 9
    invoke-virtual {v0}, Lio/sentry/q2;->getServerName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p1, v0}, Lio/sentry/u1;->c0(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lio/sentry/t0;->e:Lio/sentry/q2;

    .line 17
    .line 18
    invoke-virtual {v0}, Lio/sentry/q2;->isAttachServerName()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {p1}, Lio/sentry/u1;->M()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0}, Lio/sentry/t0;->p()V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lio/sentry/t0;->k:Lio/sentry/F;

    .line 34
    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    iget-object v0, p0, Lio/sentry/t0;->k:Lio/sentry/F;

    .line 38
    .line 39
    invoke-virtual {v0}, Lio/sentry/F;->d()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p1, v0}, Lio/sentry/u1;->c0(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    return-void
.end method

.method public final K(Lio/sentry/u1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lio/sentry/t0;->x0(Lio/sentry/u1;)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1}, Lio/sentry/t0;->f0(Lio/sentry/u1;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lio/sentry/t0;->I0(Lio/sentry/u1;)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0, p1}, Lio/sentry/t0;->X(Lio/sentry/u1;)V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0, p1}, Lio/sentry/t0;->E0(Lio/sentry/u1;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lio/sentry/t0;->P0(Lio/sentry/u1;)V

    .line 17
    .line 18
    .line 19
    invoke-direct {p0, p1}, Lio/sentry/t0;->D(Lio/sentry/u1;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final N(Lio/sentry/u1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lio/sentry/t0;->s0(Lio/sentry/u1;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final P0(Lio/sentry/u1;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Lio/sentry/u1;->N()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/util/HashMap;

    .line 8
    .line 9
    iget-object v1, p0, Lio/sentry/t0;->e:Lio/sentry/q2;

    .line 10
    .line 11
    invoke-virtual {v1}, Lio/sentry/q2;->getTags()Ljava/util/Map;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lio/sentry/u1;->e0(Ljava/util/Map;)V

    .line 19
    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    iget-object v0, p0, Lio/sentry/t0;->e:Lio/sentry/q2;

    .line 23
    .line 24
    invoke-virtual {v0}, Lio/sentry/q2;->getTags()Ljava/util/Map;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_2

    .line 41
    .line 42
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    check-cast v1, Ljava/util/Map$Entry;

    .line 47
    .line 48
    invoke-virtual {p1}, Lio/sentry/u1;->N()Ljava/util/Map;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    invoke-interface {v2, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-nez v2, :cond_1

    .line 61
    .line 62
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    check-cast v2, Ljava/lang/String;

    .line 67
    .line 68
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    check-cast v1, Ljava/lang/String;

    .line 73
    .line 74
    invoke-virtual {p1, v2, v1}, Lio/sentry/u1;->d0(Ljava/lang/String;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_2
    :goto_1
    return-void
.end method

.method public final Q0(Lio/sentry/a2;Lio/sentry/C;)V
    .locals 5

    .line 1
    invoke-virtual {p1}, Lio/sentry/a2;->t0()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_7

    .line 6
    .line 7
    invoke-virtual {p1}, Lio/sentry/a2;->p0()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-nez v2, :cond_2

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-eqz v3, :cond_2

    .line 29
    .line 30
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    check-cast v3, Lio/sentry/protocol/q;

    .line 35
    .line 36
    invoke-virtual {v3}, Lio/sentry/protocol/q;->g()Lio/sentry/protocol/i;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    if-eqz v4, :cond_0

    .line 41
    .line 42
    invoke-virtual {v3}, Lio/sentry/protocol/q;->j()Ljava/lang/Long;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    if-eqz v4, :cond_0

    .line 47
    .line 48
    if-nez v1, :cond_1

    .line 49
    .line 50
    new-instance v1, Ljava/util/ArrayList;

    .line 51
    .line 52
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 53
    .line 54
    .line 55
    :cond_1
    invoke-virtual {v3}, Lio/sentry/protocol/q;->j()Ljava/lang/Long;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_2
    iget-object v2, p0, Lio/sentry/t0;->e:Lio/sentry/q2;

    .line 64
    .line 65
    invoke-virtual {v2}, Lio/sentry/q2;->isAttachThreads()Z

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    if-nez v2, :cond_5

    .line 70
    .line 71
    const-class v2, Lio/sentry/hints/a;

    .line 72
    .line 73
    invoke-static {p2, v2}, Lio/sentry/util/j;->h(Lio/sentry/C;Ljava/lang/Class;)Z

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    if-eqz v2, :cond_3

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_3
    iget-object v1, p0, Lio/sentry/t0;->e:Lio/sentry/q2;

    .line 81
    .line 82
    invoke-virtual {v1}, Lio/sentry/q2;->isAttachStacktrace()Z

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    if-eqz v1, :cond_7

    .line 87
    .line 88
    if-eqz v0, :cond_4

    .line 89
    .line 90
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    if-eqz v0, :cond_7

    .line 95
    .line 96
    :cond_4
    invoke-virtual {p0, p2}, Lio/sentry/t0;->v(Lio/sentry/C;)Z

    .line 97
    .line 98
    .line 99
    move-result p2

    .line 100
    if-nez p2, :cond_7

    .line 101
    .line 102
    iget-object p2, p0, Lio/sentry/t0;->i:Lio/sentry/x2;

    .line 103
    .line 104
    invoke-virtual {p2}, Lio/sentry/x2;->a()Ljava/util/List;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    invoke-virtual {p1, p2}, Lio/sentry/a2;->E0(Ljava/util/List;)V

    .line 109
    .line 110
    .line 111
    goto :goto_3

    .line 112
    :cond_5
    :goto_1
    invoke-static {p2}, Lio/sentry/util/j;->g(Lio/sentry/C;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    instance-of v0, p2, Lio/sentry/hints/a;

    .line 117
    .line 118
    if-eqz v0, :cond_6

    .line 119
    .line 120
    check-cast p2, Lio/sentry/hints/a;

    .line 121
    .line 122
    invoke-interface {p2}, Lio/sentry/hints/a;->d()Z

    .line 123
    .line 124
    .line 125
    move-result p2

    .line 126
    goto :goto_2

    .line 127
    :cond_6
    const/4 p2, 0x0

    .line 128
    :goto_2
    iget-object v0, p0, Lio/sentry/t0;->i:Lio/sentry/x2;

    .line 129
    .line 130
    invoke-virtual {v0, v1, p2}, Lio/sentry/x2;->b(Ljava/util/List;Z)Ljava/util/List;

    .line 131
    .line 132
    .line 133
    move-result-object p2

    .line 134
    invoke-virtual {p1, p2}, Lio/sentry/a2;->E0(Ljava/util/List;)V

    .line 135
    .line 136
    .line 137
    :cond_7
    :goto_3
    return-void
.end method

.method public final R0(Lio/sentry/u1;Lio/sentry/C;)Z
    .locals 2

    .line 1
    invoke-static {p2}, Lio/sentry/util/j;->u(Lio/sentry/C;)Z

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    return p1

    .line 9
    :cond_0
    iget-object p2, p0, Lio/sentry/t0;->e:Lio/sentry/q2;

    .line 10
    .line 11
    invoke-virtual {p2}, Lio/sentry/q2;->getLogger()Lio/sentry/ILogger;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    sget-object v0, Lio/sentry/h2;->DEBUG:Lio/sentry/h2;

    .line 16
    .line 17
    invoke-virtual {p1}, Lio/sentry/u1;->G()Lio/sentry/protocol/r;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const-string v1, "Event was cached so not applying data relevant to the current app execution/version: %s"

    .line 26
    .line 27
    invoke-interface {p2, v0, v1, p1}, Lio/sentry/ILogger;->c(Lio/sentry/h2;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    const/4 p1, 0x0

    .line 31
    return p1
.end method

.method public close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/t0;->k:Lio/sentry/F;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lio/sentry/t0;->k:Lio/sentry/F;

    .line 6
    .line 7
    invoke-virtual {v0}, Lio/sentry/F;->c()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public f(Lio/sentry/r2;Lio/sentry/C;)Lio/sentry/r2;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lio/sentry/t0;->N(Lio/sentry/u1;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1, p2}, Lio/sentry/t0;->R0(Lio/sentry/u1;Lio/sentry/C;)Z

    .line 5
    .line 6
    .line 7
    move-result p2

    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lio/sentry/t0;->K(Lio/sentry/u1;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-object p1
.end method

.method public i(Lio/sentry/a2;Lio/sentry/C;)Lio/sentry/a2;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lio/sentry/t0;->N(Lio/sentry/u1;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lio/sentry/t0;->l0(Lio/sentry/a2;)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0, p1}, Lio/sentry/t0;->R(Lio/sentry/u1;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lio/sentry/t0;->p0(Lio/sentry/a2;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1, p2}, Lio/sentry/t0;->R0(Lio/sentry/u1;Lio/sentry/C;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Lio/sentry/t0;->K(Lio/sentry/u1;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, p1, p2}, Lio/sentry/t0;->Q0(Lio/sentry/a2;Lio/sentry/C;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-object p1
.end method

.method public final l0(Lio/sentry/a2;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lio/sentry/u1;->P()Ljava/lang/Throwable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lio/sentry/t0;->j:Lio/sentry/b2;

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Lio/sentry/b2;->c(Ljava/lang/Throwable;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p1, v0}, Lio/sentry/a2;->z0(Ljava/util/List;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public n(Lio/sentry/protocol/y;Lio/sentry/C;)Lio/sentry/protocol/y;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lio/sentry/t0;->N(Lio/sentry/u1;)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1}, Lio/sentry/t0;->R(Lio/sentry/u1;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1, p2}, Lio/sentry/t0;->R0(Lio/sentry/u1;Lio/sentry/C;)Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-eqz p2, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lio/sentry/t0;->K(Lio/sentry/u1;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-object p1
.end method

.method public final p()V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/t0;->k:Lio/sentry/F;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    monitor-enter p0

    .line 6
    :try_start_0
    iget-object v0, p0, Lio/sentry/t0;->k:Lio/sentry/F;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    invoke-static {}, Lio/sentry/F;->e()Lio/sentry/F;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Lio/sentry/t0;->k:Lio/sentry/F;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    :goto_0
    monitor-exit p0

    .line 20
    goto :goto_2

    .line 21
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    throw v0

    .line 23
    :cond_1
    :goto_2
    return-void
.end method

.method public final p0(Lio/sentry/a2;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lio/sentry/t0;->e:Lio/sentry/q2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/q2;->getModulesLoader()Lio/sentry/internal/modules/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lio/sentry/internal/modules/b;->a()Ljava/util/Map;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-virtual {p1}, Lio/sentry/a2;->s0()Ljava/util/Map;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    if-nez v1, :cond_1

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Lio/sentry/a2;->D0(Ljava/util/Map;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    invoke-interface {v1, v0}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    return-void
.end method

.method public final v(Lio/sentry/C;)Z
    .locals 1

    .line 1
    const-class v0, Lio/sentry/hints/e;

    .line 2
    .line 3
    invoke-static {p1, v0}, Lio/sentry/util/j;->h(Lio/sentry/C;Ljava/lang/Class;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
