.class public final LX4/c;
.super Ljava/lang/Object;
.source "CleartextKeysetHandle.java"


# direct methods
.method public static a(LX4/p;)LX4/n;
    .locals 0

    .line 1
    invoke-interface {p0}, LX4/p;->read()Lk5/I;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, LX4/n;->e(Lk5/I;)LX4/n;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static b(LX4/n;LX4/q;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LX4/n;->h()Lk5/I;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p1, p0}, LX4/q;->a(Lk5/I;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
