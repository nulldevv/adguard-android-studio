.class public LF6/g$b;
.super Ljava/lang/Object;
.source "MarkwonConfiguration.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LF6/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public a:LG6/c;

.field public b:LJ6/a;

.field public c:LL6/a;

.field public d:LF6/c;

.field public e:LK6/a;

.field public f:LJ6/d;

.field public g:LF6/j;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(LF6/g$b;)LG6/c;
    .locals 0

    .line 1
    iget-object p0, p0, LF6/g$b;->a:LG6/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(LF6/g$b;)LJ6/a;
    .locals 0

    .line 1
    iget-object p0, p0, LF6/g$b;->b:LJ6/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic c(LF6/g$b;)LL6/a;
    .locals 0

    .line 1
    iget-object p0, p0, LF6/g$b;->c:LL6/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic d(LF6/g$b;)LF6/c;
    .locals 0

    .line 1
    iget-object p0, p0, LF6/g$b;->d:LF6/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic e(LF6/g$b;)LK6/a;
    .locals 0

    .line 1
    iget-object p0, p0, LF6/g$b;->e:LK6/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic f(LF6/g$b;)LJ6/d;
    .locals 0

    .line 1
    iget-object p0, p0, LF6/g$b;->f:LJ6/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic g(LF6/g$b;)LF6/j;
    .locals 0

    .line 1
    iget-object p0, p0, LF6/g$b;->g:LF6/j;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public h(LG6/c;LF6/j;)LF6/g;
    .locals 0
    .param p1    # LG6/c;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # LF6/j;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/NonNull;
    .end annotation

    .line 1
    iput-object p1, p0, LF6/g$b;->a:LG6/c;

    .line 2
    .line 3
    iput-object p2, p0, LF6/g$b;->g:LF6/j;

    .line 4
    .line 5
    iget-object p1, p0, LF6/g$b;->b:LJ6/a;

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    invoke-static {}, LJ6/a;->a()LJ6/a;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, LF6/g$b;->b:LJ6/a;

    .line 14
    .line 15
    :cond_0
    iget-object p1, p0, LF6/g$b;->c:LL6/a;

    .line 16
    .line 17
    if-nez p1, :cond_1

    .line 18
    .line 19
    new-instance p1, LL6/b;

    .line 20
    .line 21
    invoke-direct {p1}, LL6/b;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, LF6/g$b;->c:LL6/a;

    .line 25
    .line 26
    :cond_1
    iget-object p1, p0, LF6/g$b;->d:LF6/c;

    .line 27
    .line 28
    if-nez p1, :cond_2

    .line 29
    .line 30
    new-instance p1, LF6/d;

    .line 31
    .line 32
    invoke-direct {p1}, LF6/d;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, LF6/g$b;->d:LF6/c;

    .line 36
    .line 37
    :cond_2
    iget-object p1, p0, LF6/g$b;->e:LK6/a;

    .line 38
    .line 39
    if-nez p1, :cond_3

    .line 40
    .line 41
    invoke-static {}, LK6/a;->a()LK6/a;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    iput-object p1, p0, LF6/g$b;->e:LK6/a;

    .line 46
    .line 47
    :cond_3
    iget-object p1, p0, LF6/g$b;->f:LJ6/d;

    .line 48
    .line 49
    if-nez p1, :cond_4

    .line 50
    .line 51
    new-instance p1, LJ6/e;

    .line 52
    .line 53
    invoke-direct {p1}, LJ6/e;-><init>()V

    .line 54
    .line 55
    .line 56
    iput-object p1, p0, LF6/g$b;->f:LJ6/d;

    .line 57
    .line 58
    :cond_4
    new-instance p1, LF6/g;

    .line 59
    .line 60
    const/4 p2, 0x0

    .line 61
    invoke-direct {p1, p0, p2}, LF6/g;-><init>(LF6/g$b;LF6/g$a;)V

    .line 62
    .line 63
    .line 64
    return-object p1
.end method
