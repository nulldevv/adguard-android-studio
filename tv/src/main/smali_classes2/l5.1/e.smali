.class public final Ll5/e;
.super Ljava/lang/Object;
.source "StreamingAeadHelper.java"

# interfaces
.implements LX4/z;


# instance fields
.field public a:LX4/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LX4/v<",
            "LX4/z;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LX4/v;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LX4/v<",
            "LX4/z;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, LX4/v;->e()LX4/v$c;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iput-object p1, p0, Ll5/e;->a:LX4/v;

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 14
    .line 15
    const-string v0, "Missing primary primitive."

    .line 16
    .line 17
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p1
.end method


# virtual methods
.method public a(Ljava/io/OutputStream;[B)Ljava/io/OutputStream;
    .locals 1

    .line 1
    iget-object v0, p0, Ll5/e;->a:LX4/v;

    .line 2
    .line 3
    invoke-virtual {v0}, LX4/v;->e()LX4/v$c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LX4/v$c;->g()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, LX4/z;

    .line 12
    .line 13
    invoke-interface {v0, p1, p2}, LX4/z;->a(Ljava/io/OutputStream;[B)Ljava/io/OutputStream;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public b(Ljava/io/InputStream;[B)Ljava/io/InputStream;
    .locals 2

    .line 1
    new-instance v0, Ll5/c;

    .line 2
    .line 3
    iget-object v1, p0, Ll5/e;->a:LX4/v;

    .line 4
    .line 5
    invoke-direct {v0, v1, p1, p2}, Ll5/c;-><init>(LX4/v;Ljava/io/InputStream;[B)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
