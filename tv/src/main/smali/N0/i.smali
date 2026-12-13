.class public final LN0/i;
.super Ljava/lang/Object;
.source "StateInfo.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN0/i$a;,
        LN0/i$b;,
        LN0/i$c;,
        LN0/i$d;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0002\u0008\u0013\u0018\u00002\u00020\u0001:\u0004\u0016\u001f\"%B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0015\u0010\u0008\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0015\u0010\u000c\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00002\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010\u001b\u001a\u0004\u0008\u001c\u0010\u001dR$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00068\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008\u001f\u0010 \u001a\u0004\u0008\u001f\u0010!R$\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000e8\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008\"\u0010#\u001a\u0004\u0008\"\u0010$R(\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0008\u0010\u001e\u001a\u0004\u0018\u00010\n8\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008%\u0010&\u001a\u0004\u0008\'\u0010(R(\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0008\u0010\u001e\u001a\u0004\u0018\u00010\u00128\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008\'\u0010)\u001a\u0004\u0008%\u0010*\u00a8\u0006+"
    }
    d2 = {
        "LN0/i;",
        "",
        "LN0/i$d;",
        "state",
        "<init>",
        "(LN0/i$d;)V",
        "LN0/i$a;",
        "action",
        "g",
        "(LN0/i$a;)LN0/i;",
        "LN0/i$c;",
        "pauseReason",
        "i",
        "(LN0/i$c;)LN0/i;",
        "LN0/i$b;",
        "cause",
        "h",
        "(LN0/i$b;)LN0/i;",
        "Li0/e;",
        "functionalityState",
        "j",
        "(Li0/e;)LN0/i;",
        "a",
        "()LN0/i;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "LN0/i$d;",
        "f",
        "()LN0/i$d;",
        "<set-?>",
        "b",
        "LN0/i$a;",
        "()LN0/i$a;",
        "c",
        "LN0/i$b;",
        "()LN0/i$b;",
        "d",
        "LN0/i$c;",
        "e",
        "()LN0/i$c;",
        "Li0/e;",
        "()Li0/e;",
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
.field public final a:LN0/i$d;

.field public b:LN0/i$a;

.field public c:LN0/i$b;

.field public d:LN0/i$c;

.field public e:Li0/e;


# direct methods
.method public constructor <init>(LN0/i$d;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "state"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, LN0/i;->a:LN0/i$d;

    .line 11
    .line 12
    sget-object p1, LN0/i$a;->None:LN0/i$a;

    .line 13
    .line 14
    iput-object p1, p0, LN0/i;->b:LN0/i$a;

    .line 15
    .line 16
    sget-object p1, LN0/i$b;->NoCause:LN0/i$b;

    .line 17
    .line 18
    iput-object p1, p0, LN0/i;->c:LN0/i$b;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final a()LN0/i;
    .locals 3

    .line 1
    new-instance v0, LN0/i;

    .line 2
    .line 3
    iget-object v1, p0, LN0/i;->a:LN0/i$d;

    .line 4
    .line 5
    invoke-direct {v0, v1}, LN0/i;-><init>(LN0/i$d;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, LN0/i;->c:LN0/i$b;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, LN0/i;->h(LN0/i$b;)LN0/i;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, LN0/i;->e:Li0/e;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, LN0/i;->j(Li0/e;)LN0/i;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, LN0/i;->b:LN0/i$a;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, LN0/i;->g(LN0/i$a;)LN0/i;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget-object v1, p0, LN0/i;->a:LN0/i$d;

    .line 27
    .line 28
    sget-object v2, LN0/i$d;->Paused:LN0/i$d;

    .line 29
    .line 30
    if-ne v1, v2, :cond_0

    .line 31
    .line 32
    iget-object v1, p0, LN0/i;->d:LN0/i$c;

    .line 33
    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    invoke-virtual {v0, v1}, LN0/i;->i(LN0/i$c;)LN0/i;

    .line 37
    .line 38
    .line 39
    :cond_0
    return-object v0
.end method

.method public final b()LN0/i$a;
    .locals 1

    .line 1
    iget-object v0, p0, LN0/i;->b:LN0/i$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()LN0/i$b;
    .locals 1

    .line 1
    iget-object v0, p0, LN0/i;->c:LN0/i$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d()Li0/e;
    .locals 1

    .line 1
    iget-object v0, p0, LN0/i;->e:Li0/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e()LN0/i$c;
    .locals 1

    .line 1
    iget-object v0, p0, LN0/i;->d:LN0/i$c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final f()LN0/i$d;
    .locals 1

    .line 1
    iget-object v0, p0, LN0/i;->a:LN0/i$d;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g(LN0/i$a;)LN0/i;
    .locals 1

    .line 1
    const-string v0, "action"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LN0/i;->b:LN0/i$a;

    .line 7
    .line 8
    return-object p0
.end method

.method public final h(LN0/i$b;)LN0/i;
    .locals 1

    .line 1
    const-string v0, "cause"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LN0/i;->c:LN0/i$b;

    .line 7
    .line 8
    return-object p0
.end method

.method public final i(LN0/i$c;)LN0/i;
    .locals 1

    .line 1
    const-string v0, "pauseReason"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LN0/i;->d:LN0/i$c;

    .line 7
    .line 8
    return-object p0
.end method

.method public final j(Li0/e;)LN0/i;
    .locals 0

    .line 1
    iput-object p1, p0, LN0/i;->e:Li0/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public toString()Ljava/lang/String;
    .locals 7

    .line 1
    iget-object v0, p0, LN0/i;->a:LN0/i$d;

    .line 2
    .line 3
    iget-object v1, p0, LN0/i;->b:LN0/i$a;

    .line 4
    .line 5
    iget-object v2, p0, LN0/i;->c:LN0/i$b;

    .line 6
    .line 7
    iget-object v3, p0, LN0/i;->e:Li0/e;

    .line 8
    .line 9
    iget-object v4, p0, LN0/i;->d:LN0/i$c;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    new-instance v5, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    const-string v6, ", pause reason="

    .line 19
    .line 20
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    if-nez v4, :cond_1

    .line 31
    .line 32
    :cond_0
    const-string v4, ""

    .line 33
    .line 34
    :cond_1
    new-instance v5, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    const-string v6, "[state="

    .line 40
    .line 41
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v0, " action="

    .line 48
    .line 49
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v0, " cause="

    .line 56
    .line 57
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v0, " functionalityState=("

    .line 64
    .line 65
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    const-string v0, ")"

    .line 72
    .line 73
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    const-string v0, "]"

    .line 80
    .line 81
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    return-object v0
.end method
