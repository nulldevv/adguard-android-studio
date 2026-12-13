.class public LN5/g$b;
.super Ljava/lang/Object;
.source "MarkwonConfiguration.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN5/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public a:LO5/c;

.field public b:LR5/a;

.field public c:LT5/a;

.field public d:LN5/c;

.field public e:LS5/a;

.field public f:LR5/d;

.field public g:LN5/j;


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

.method public static synthetic a(LN5/g$b;)LO5/c;
    .locals 0

    .line 1
    iget-object p0, p0, LN5/g$b;->a:LO5/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(LN5/g$b;)LR5/a;
    .locals 0

    .line 1
    iget-object p0, p0, LN5/g$b;->b:LR5/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic c(LN5/g$b;)LT5/a;
    .locals 0

    .line 1
    iget-object p0, p0, LN5/g$b;->c:LT5/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic d(LN5/g$b;)LN5/c;
    .locals 0

    .line 1
    iget-object p0, p0, LN5/g$b;->d:LN5/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic e(LN5/g$b;)LS5/a;
    .locals 0

    .line 1
    iget-object p0, p0, LN5/g$b;->e:LS5/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic f(LN5/g$b;)LR5/d;
    .locals 0

    .line 1
    iget-object p0, p0, LN5/g$b;->f:LR5/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic g(LN5/g$b;)LN5/j;
    .locals 0

    .line 1
    iget-object p0, p0, LN5/g$b;->g:LN5/j;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public h(LO5/c;LN5/j;)LN5/g;
    .locals 0
    .param p1    # LO5/c;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # LN5/j;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/NonNull;
    .end annotation

    .line 1
    iput-object p1, p0, LN5/g$b;->a:LO5/c;

    .line 2
    .line 3
    iput-object p2, p0, LN5/g$b;->g:LN5/j;

    .line 4
    .line 5
    iget-object p1, p0, LN5/g$b;->b:LR5/a;

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    invoke-static {}, LR5/a;->a()LR5/a;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, LN5/g$b;->b:LR5/a;

    .line 14
    .line 15
    :cond_0
    iget-object p1, p0, LN5/g$b;->c:LT5/a;

    .line 16
    .line 17
    if-nez p1, :cond_1

    .line 18
    .line 19
    new-instance p1, LT5/b;

    .line 20
    .line 21
    invoke-direct {p1}, LT5/b;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, LN5/g$b;->c:LT5/a;

    .line 25
    .line 26
    :cond_1
    iget-object p1, p0, LN5/g$b;->d:LN5/c;

    .line 27
    .line 28
    if-nez p1, :cond_2

    .line 29
    .line 30
    new-instance p1, LN5/d;

    .line 31
    .line 32
    invoke-direct {p1}, LN5/d;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, LN5/g$b;->d:LN5/c;

    .line 36
    .line 37
    :cond_2
    iget-object p1, p0, LN5/g$b;->e:LS5/a;

    .line 38
    .line 39
    if-nez p1, :cond_3

    .line 40
    .line 41
    invoke-static {}, LS5/a;->a()LS5/a;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    iput-object p1, p0, LN5/g$b;->e:LS5/a;

    .line 46
    .line 47
    :cond_3
    iget-object p1, p0, LN5/g$b;->f:LR5/d;

    .line 48
    .line 49
    if-nez p1, :cond_4

    .line 50
    .line 51
    new-instance p1, LR5/e;

    .line 52
    .line 53
    invoke-direct {p1}, LR5/e;-><init>()V

    .line 54
    .line 55
    .line 56
    iput-object p1, p0, LN5/g$b;->f:LR5/d;

    .line 57
    .line 58
    :cond_4
    new-instance p1, LN5/g;

    .line 59
    .line 60
    const/4 p2, 0x0

    .line 61
    invoke-direct {p1, p0, p2}, LN5/g;-><init>(LN5/g$b;LN5/g$a;)V

    .line 62
    .line 63
    .line 64
    return-object p1
.end method
