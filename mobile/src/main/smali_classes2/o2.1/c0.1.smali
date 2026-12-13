.class public final Lo2/c0;
.super Ljava/lang/Object;
.source "OutcomeDelivery.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u001d\u0010\u0003\u001a\u00020\u00012\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a+\u0010\r\u001a\u00020\u000c*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\nH\u0000\u00a2\u0006\u0004\u0008\r\u0010\u000e\u001a\'\u0010\u0010\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0000\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u001a\'\u0010\u0012\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\"\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0015\u00a8\u0006\u0017"
    }
    d2 = {
        "Lkotlin/Function0;",
        "Lo2/N0;",
        "write",
        "d",
        "(Lt7/a;)Lo2/N0;",
        "Lo2/t0$f;",
        "Lo2/A0;",
        "key",
        "",
        "enabled",
        "Lo2/z0;",
        "host",
        "Le7/E;",
        "c",
        "(Lo2/t0$f;Lo2/A0;ZLo2/z0;)V",
        "outcome",
        "a",
        "(Lo2/N0;Lo2/A0;Lo2/z0;)V",
        "b",
        "(Lo2/z0;Lo2/A0;Lo2/N0;)V",
        "LC3/a;",
        "LC3/a;",
        "LOG",
        "base_mobileRelease"
    }
    k = 0x2
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final a:LC3/a;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LC3/a;

    .line 2
    .line 3
    sget-object v1, LC3/q;->a:LC3/q;

    .line 4
    .line 5
    const-string v2, "settings-catalog-writes"

    .line 6
    .line 7
    invoke-virtual {v1, v2}, LC3/q;->a(Ljava/lang/String;)LC3/n;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-direct {v0, v1}, LC3/a;-><init>(LC3/n;)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lo2/c0;->a:LC3/a;

    .line 15
    .line 16
    return-void
.end method

.method public static final a(Lo2/N0;Lo2/A0;Lo2/z0;)V
    .locals 3

    .line 1
    const-string v0, "outcome"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "key"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "host"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    instance-of v0, p0, Lo2/N0$a;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-static {p2, p1, p0}, Lo2/c0;->b(Lo2/z0;Lo2/A0;Lo2/N0;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    instance-of v0, p0, Lo2/N0$b;

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    invoke-static {p2, p1, p0}, Lo2/c0;->b(Lo2/z0;Lo2/A0;Lo2/N0;)V

    .line 29
    .line 30
    .line 31
    check-cast p0, Lo2/N0$b;

    .line 32
    .line 33
    invoke-virtual {p0}, Lo2/N0$b;->a()Lo2/w0;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-interface {p2, p0}, Lo2/z0;->d(Lo2/w0;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    instance-of v0, p0, Lo2/N0$c;

    .line 42
    .line 43
    if-eqz v0, :cond_2

    .line 44
    .line 45
    invoke-static {p2, p1, p0}, Lo2/c0;->b(Lo2/z0;Lo2/A0;Lo2/N0;)V

    .line 46
    .line 47
    .line 48
    check-cast p0, Lo2/N0$c;

    .line 49
    .line 50
    invoke-virtual {p0}, Lo2/N0$c;->a()Lo2/w0;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-interface {p2, p0}, Lo2/z0;->d(Lo2/w0;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_2
    instance-of v0, p0, Lo2/N0$d;

    .line 59
    .line 60
    if-eqz v0, :cond_3

    .line 61
    .line 62
    check-cast p0, Lo2/N0$d;

    .line 63
    .line 64
    invoke-virtual {p0}, Lo2/N0$d;->a()Lkotlin/jvm/functions/Function1;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    new-instance v0, Lo2/c0$a;

    .line 69
    .line 70
    invoke-direct {v0, p1, p2}, Lo2/c0$a;-><init>(Lo2/A0;Lo2/z0;)V

    .line 71
    .line 72
    .line 73
    invoke-interface {p0, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_3
    instance-of v0, p0, Lo2/N0$e;

    .line 78
    .line 79
    if-eqz v0, :cond_4

    .line 80
    .line 81
    sget-object v0, Lo2/c0;->a:LC3/a;

    .line 82
    .line 83
    new-instance v1, Ljava/lang/StringBuilder;

    .line 84
    .line 85
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 86
    .line 87
    .line 88
    const-string v2, "The setting "

    .line 89
    .line 90
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    const-string v2, " could not be written"

    .line 97
    .line 98
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    move-object v2, p0

    .line 106
    check-cast v2, Lo2/N0$e;

    .line 107
    .line 108
    invoke-virtual {v2}, Lo2/N0$e;->a()Ljava/lang/Throwable;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    invoke-virtual {v0, v1, v2}, LC3/a;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 113
    .line 114
    .line 115
    invoke-static {p2, p1, p0}, Lo2/c0;->b(Lo2/z0;Lo2/A0;Lo2/N0;)V

    .line 116
    .line 117
    .line 118
    :cond_4
    :goto_0
    return-void
.end method

.method public static final b(Lo2/z0;Lo2/A0;Lo2/N0;)V
    .locals 1

    .line 1
    const-string v0, "host"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "key"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "outcome"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p0}, Lo2/z0;->g()Lm3/e;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    new-instance v0, Lo2/E0;

    .line 21
    .line 22
    invoke-direct {v0, p1, p2}, Lo2/E0;-><init>(Lo2/A0;Lo2/N0;)V

    .line 23
    .line 24
    .line 25
    const-class p1, Lo2/E0;

    .line 26
    .line 27
    invoke-static {p1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-interface {p0, p1, v0}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public static final c(Lo2/t0$f;Lo2/A0;ZLo2/z0;)V
    .locals 2

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "key"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "host"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p3}, Lo2/z0;->j()Lo2/l;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Lo2/l;->b()Lo2/j;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0, p1}, Lo2/j;->b(Lo2/A0;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {p3}, Lo2/z0;->j()Lo2/l;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Lo2/l;->a()Lo2/h;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0, p1, p2}, Lo2/h;->b(Lo2/A0;Z)Lo2/h$a;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {p0}, Lo2/t0$f;->a()Lkotlin/jvm/functions/Function2;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    invoke-interface {p0, p2, p3}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    check-cast p0, Lo2/N0;

    .line 52
    .line 53
    instance-of p2, p0, Lo2/N0$d;

    .line 54
    .line 55
    if-eqz p2, :cond_0

    .line 56
    .line 57
    new-instance p2, Lo2/N0$d;

    .line 58
    .line 59
    new-instance v1, Lo2/c0$b;

    .line 60
    .line 61
    invoke-direct {v1, p0, p3, p1, v0}, Lo2/c0$b;-><init>(Lo2/N0;Lo2/z0;Lo2/A0;Lo2/h$a;)V

    .line 62
    .line 63
    .line 64
    invoke-direct {p2, v1}, Lo2/N0$d;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 65
    .line 66
    .line 67
    invoke-static {p2, p1, p3}, Lo2/c0;->a(Lo2/N0;Lo2/A0;Lo2/z0;)V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_0
    invoke-interface {p3}, Lo2/z0;->j()Lo2/l;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    invoke-virtual {p2}, Lo2/l;->a()Lo2/h;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    invoke-virtual {p2, p1, v0}, Lo2/h;->a(Lo2/A0;Lo2/h$a;)V

    .line 80
    .line 81
    .line 82
    invoke-static {p0, p1, p3}, Lo2/c0;->a(Lo2/N0;Lo2/A0;Lo2/z0;)V

    .line 83
    .line 84
    .line 85
    :goto_0
    return-void
.end method

.method public static final d(Lt7/a;)Lo2/N0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt7/a<",
            "+",
            "Lo2/N0;",
            ">;)",
            "Lo2/N0;"
        }
    .end annotation

    .line 1
    const-string v0, "write"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lo2/N0$d;

    .line 7
    .line 8
    new-instance v1, Lo2/c0$c;

    .line 9
    .line 10
    invoke-direct {v1, p0}, Lo2/c0$c;-><init>(Lt7/a;)V

    .line 11
    .line 12
    .line 13
    invoke-direct {v0, v1}, Lo2/N0$d;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method
