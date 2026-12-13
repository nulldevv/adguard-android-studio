.class public final Lw8/A$a;
.super Lw8/A;
.source "ProtoContainer.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lw8/A;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final d:Ld8/c;

.field public final e:Lw8/A$a;

.field public final f:Li8/b;

.field public final g:Ld8/c$c;

.field public final h:Z


# direct methods
.method public constructor <init>(Ld8/c;Lf8/c;Lf8/g;LJ7/b0;Lw8/A$a;)V
    .locals 1

    .line 1
    const-string v0, "classProto"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "nameResolver"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "typeTable"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-direct {p0, p2, p3, p4, v0}, Lw8/A;-><init>(Lf8/c;Lf8/g;LJ7/b0;Lkotlin/jvm/internal/h;)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lw8/A$a;->d:Ld8/c;

    .line 21
    .line 22
    iput-object p5, p0, Lw8/A$a;->e:Lw8/A$a;

    .line 23
    .line 24
    invoke-virtual {p1}, Ld8/c;->F0()I

    .line 25
    .line 26
    .line 27
    move-result p3

    .line 28
    invoke-static {p2, p3}, Lw8/y;->a(Lf8/c;I)Li8/b;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    iput-object p2, p0, Lw8/A$a;->f:Li8/b;

    .line 33
    .line 34
    sget-object p2, Lf8/b;->f:Lf8/b$d;

    .line 35
    .line 36
    invoke-virtual {p1}, Ld8/c;->E0()I

    .line 37
    .line 38
    .line 39
    move-result p3

    .line 40
    invoke-virtual {p2, p3}, Lf8/b$d;->d(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    check-cast p2, Ld8/c$c;

    .line 45
    .line 46
    if-nez p2, :cond_0

    .line 47
    .line 48
    sget-object p2, Ld8/c$c;->CLASS:Ld8/c$c;

    .line 49
    .line 50
    :cond_0
    iput-object p2, p0, Lw8/A$a;->g:Ld8/c$c;

    .line 51
    .line 52
    sget-object p2, Lf8/b;->g:Lf8/b$b;

    .line 53
    .line 54
    invoke-virtual {p1}, Ld8/c;->E0()I

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    invoke-virtual {p2, p1}, Lf8/b$b;->f(I)Ljava/lang/Boolean;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    const-string p2, "get(...)"

    .line 63
    .line 64
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    iput-boolean p1, p0, Lw8/A$a;->h:Z

    .line 72
    .line 73
    return-void
.end method


# virtual methods
.method public a()Li8/c;
    .locals 2

    .line 1
    iget-object v0, p0, Lw8/A$a;->f:Li8/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Li8/b;->b()Li8/c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "asSingleFqName(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public final e()Li8/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lw8/A$a;->f:Li8/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public final f()Ld8/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lw8/A$a;->d:Ld8/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g()Ld8/c$c;
    .locals 1

    .line 1
    iget-object v0, p0, Lw8/A$a;->g:Ld8/c$c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h()Lw8/A$a;
    .locals 1

    .line 1
    iget-object v0, p0, Lw8/A$a;->e:Lw8/A$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final i()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lw8/A$a;->h:Z

    .line 2
    .line 3
    return v0
.end method
