.class public Lm9/j$d;
.super Lm9/j;
.source "StructuralEvaluator.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm9/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation


# direct methods
.method public constructor <init>(Lm9/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lm9/j;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm9/j;->a:Lm9/d;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ll9/h;Ll9/h;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lm9/j;->a:Lm9/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lm9/d;->a(Ll9/h;Ll9/h;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    xor-int/lit8 p1, p1, 0x1

    .line 8
    .line 9
    return p1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lm9/j;->a:Lm9/d;

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, ":not%s"

    .line 8
    .line 9
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method
