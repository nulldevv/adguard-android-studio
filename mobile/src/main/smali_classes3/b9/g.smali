.class public Lb9/g;
.super Lg9/a;
.source "DocumentBlockParser.java"


# instance fields
.field public final a:Le9/e;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lg9/a;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Le9/e;

    .line 5
    .line 6
    invoke-direct {v0}, Le9/e;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lb9/g;->a:Le9/e;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public b(Le9/a;)Z
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public c()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public e(Lg9/h;)Lg9/c;
    .locals 0

    .line 1
    invoke-interface {p1}, Lg9/h;->f()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-static {p1}, Lg9/c;->b(I)Lg9/c;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public bridge synthetic g()Le9/a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lb9/g;->i()Le9/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public h(Ljava/lang/CharSequence;)V
    .locals 0

    .line 1
    return-void
.end method

.method public i()Le9/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/g;->a:Le9/e;

    .line 2
    .line 3
    return-object v0
.end method
