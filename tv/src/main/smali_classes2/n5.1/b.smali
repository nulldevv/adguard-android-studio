.class public final Ln5/b;
.super Ljava/lang/Object;
.source "SecretBytes.java"


# instance fields
.field public final a:Ln5/a;


# direct methods
.method public constructor <init>(Ln5/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ln5/b;->a:Ln5/a;

    .line 5
    .line 6
    return-void
.end method

.method public static a([BLX4/y;)Ln5/b;
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance p1, Ln5/b;

    .line 4
    .line 5
    invoke-static {p0}, Ln5/a;->a([B)Ln5/a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-direct {p1, p0}, Ln5/b;-><init>(Ln5/a;)V

    .line 10
    .line 11
    .line 12
    return-object p1

    .line 13
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 14
    .line 15
    const-string p1, "SecretKeyAccess required"

    .line 16
    .line 17
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p0
.end method


# virtual methods
.method public b()I
    .locals 1

    .line 1
    iget-object v0, p0, Ln5/b;->a:Ln5/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ln5/a;->c()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
