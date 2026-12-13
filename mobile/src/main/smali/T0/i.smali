.class public final LT0/i;
.super Ljava/lang/Object;
.source "StateInfo.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LT0/i$a;,
        LT0/i$b;,
        LT0/i$c;,
        LT0/i$d;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0002\u0008\u0013\u0018\u00002\u00020\u0001:\u0004\u0016\u001f\"%B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0015\u0010\u0008\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0015\u0010\u000c\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00002\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010\u001b\u001a\u0004\u0008\u001c\u0010\u001dR$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00068\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008\u001f\u0010 \u001a\u0004\u0008\u001f\u0010!R$\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000e8\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008\"\u0010#\u001a\u0004\u0008\"\u0010$R(\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0008\u0010\u001e\u001a\u0004\u0018\u00010\n8\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008%\u0010&\u001a\u0004\u0008\'\u0010(R(\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0008\u0010\u001e\u001a\u0004\u0018\u00010\u00128\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008\'\u0010)\u001a\u0004\u0008%\u0010*\u00a8\u0006+"
    }
    d2 = {
        "LT0/i;",
        "",
        "LT0/i$d;",
        "state",
        "<init>",
        "(LT0/i$d;)V",
        "LT0/i$a;",
        "action",
        "g",
        "(LT0/i$a;)LT0/i;",
        "LT0/i$c;",
        "pauseReason",
        "i",
        "(LT0/i$c;)LT0/i;",
        "LT0/i$b;",
        "cause",
        "h",
        "(LT0/i$b;)LT0/i;",
        "Ln0/d;",
        "functionalityState",
        "j",
        "(Ln0/d;)LT0/i;",
        "a",
        "()LT0/i;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "LT0/i$d;",
        "f",
        "()LT0/i$d;",
        "<set-?>",
        "b",
        "LT0/i$a;",
        "()LT0/i$a;",
        "c",
        "LT0/i$b;",
        "()LT0/i$b;",
        "d",
        "LT0/i$c;",
        "e",
        "()LT0/i$c;",
        "Ln0/d;",
        "()Ln0/d;",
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
.field public final a:LT0/i$d;

.field public b:LT0/i$a;

.field public c:LT0/i$b;

.field public d:LT0/i$c;

.field public e:Ln0/d;


# direct methods
.method public constructor <init>(LT0/i$d;)V
    .locals 1

    .line 1
    const-string v0, "state"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LT0/i;->a:LT0/i$d;

    .line 10
    .line 11
    sget-object p1, LT0/i$a;->None:LT0/i$a;

    .line 12
    .line 13
    iput-object p1, p0, LT0/i;->b:LT0/i$a;

    .line 14
    .line 15
    sget-object p1, LT0/i$b;->NoCause:LT0/i$b;

    .line 16
    .line 17
    iput-object p1, p0, LT0/i;->c:LT0/i$b;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final a()LT0/i;
    .locals 3

    .line 1
    new-instance v0, LT0/i;

    .line 2
    .line 3
    iget-object v1, p0, LT0/i;->a:LT0/i$d;

    .line 4
    .line 5
    invoke-direct {v0, v1}, LT0/i;-><init>(LT0/i$d;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, LT0/i;->c:LT0/i$b;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, LT0/i;->h(LT0/i$b;)LT0/i;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, LT0/i;->e:Ln0/d;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, LT0/i;->j(Ln0/d;)LT0/i;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, LT0/i;->b:LT0/i$a;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, LT0/i;->g(LT0/i$a;)LT0/i;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget-object v1, p0, LT0/i;->a:LT0/i$d;

    .line 27
    .line 28
    sget-object v2, LT0/i$d;->Paused:LT0/i$d;

    .line 29
    .line 30
    if-ne v1, v2, :cond_0

    .line 31
    .line 32
    iget-object v1, p0, LT0/i;->d:LT0/i$c;

    .line 33
    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    invoke-virtual {v0, v1}, LT0/i;->i(LT0/i$c;)LT0/i;

    .line 37
    .line 38
    .line 39
    :cond_0
    return-object v0
.end method

.method public final b()LT0/i$a;
    .locals 1

    .line 1
    iget-object v0, p0, LT0/i;->b:LT0/i$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()LT0/i$b;
    .locals 1

    .line 1
    iget-object v0, p0, LT0/i;->c:LT0/i$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d()Ln0/d;
    .locals 1

    .line 1
    iget-object v0, p0, LT0/i;->e:Ln0/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e()LT0/i$c;
    .locals 1

    .line 1
    iget-object v0, p0, LT0/i;->d:LT0/i$c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final f()LT0/i$d;
    .locals 1

    .line 1
    iget-object v0, p0, LT0/i;->a:LT0/i$d;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g(LT0/i$a;)LT0/i;
    .locals 1

    .line 1
    const-string v0, "action"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LT0/i;->b:LT0/i$a;

    .line 7
    .line 8
    return-object p0
.end method

.method public final h(LT0/i$b;)LT0/i;
    .locals 1

    .line 1
    const-string v0, "cause"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LT0/i;->c:LT0/i$b;

    .line 7
    .line 8
    return-object p0
.end method

.method public final i(LT0/i$c;)LT0/i;
    .locals 1

    .line 1
    const-string v0, "pauseReason"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LT0/i;->d:LT0/i$c;

    .line 7
    .line 8
    return-object p0
.end method

.method public final j(Ln0/d;)LT0/i;
    .locals 0

    .line 1
    iput-object p1, p0, LT0/i;->e:Ln0/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public toString()Ljava/lang/String;
    .locals 7

    .line 1
    iget-object v0, p0, LT0/i;->a:LT0/i$d;

    .line 2
    .line 3
    iget-object v1, p0, LT0/i;->b:LT0/i$a;

    .line 4
    .line 5
    iget-object v2, p0, LT0/i;->c:LT0/i$b;

    .line 6
    .line 7
    iget-object v3, p0, LT0/i;->e:Ln0/d;

    .line 8
    .line 9
    iget-object v4, p0, LT0/i;->d:LT0/i$c;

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
