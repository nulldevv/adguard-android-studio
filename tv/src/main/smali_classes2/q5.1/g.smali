.class public abstract Lq5/g;
.super Ljava/lang/Object;
.source "Token.java"


# static fields
.field public static final b:Lq5/g;


# instance fields
.field public final a:Lq5/g;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lq5/e;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v0, v1, v2, v2}, Lq5/e;-><init>(Lq5/g;II)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lq5/g;->b:Lq5/g;

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>(Lq5/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq5/g;->a:Lq5/g;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(II)Lq5/g;
    .locals 1

    .line 1
    new-instance v0, Lq5/e;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lq5/e;-><init>(Lq5/g;II)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final b(II)Lq5/g;
    .locals 1

    .line 1
    new-instance v0, Lq5/b;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lq5/b;-><init>(Lq5/g;II)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public abstract c(Lr5/a;[B)V
.end method

.method public final d()Lq5/g;
    .locals 1

    .line 1
    iget-object v0, p0, Lq5/g;->a:Lq5/g;

    .line 2
    .line 3
    return-object v0
.end method
