.class public final Lj6/e;
.super Lb6/g;
.source "LegacyProtoKey.java"


# instance fields
.field public final a:Lj6/o;


# direct methods
.method public constructor <init>(Lj6/o;Lb6/y;)V
    .locals 0
    .param p2    # Lb6/y;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Lb6/g;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1, p2}, Lj6/e;->a(Lj6/o;Lb6/y;)V

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lj6/e;->a:Lj6/o;

    .line 8
    .line 9
    return-void
.end method

.method public static a(Lj6/o;Lb6/y;)V
    .locals 1
    .param p1    # Lb6/y;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .line 1
    sget-object v0, Lj6/e$a;->b:[I

    .line 2
    .line 3
    invoke-virtual {p0}, Lj6/o;->d()Lo6/E$c;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    aget p0, v0, p0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    if-eq p0, v0, :cond_0

    .line 15
    .line 16
    const/4 v0, 0x2

    .line 17
    if-eq p0, v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-static {p1}, Lb6/y;->b(Lb6/y;)Lb6/y;

    .line 21
    .line 22
    .line 23
    :goto_0
    return-void
.end method
