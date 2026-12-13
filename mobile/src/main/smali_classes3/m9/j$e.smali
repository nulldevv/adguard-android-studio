.class public Lm9/j$e;
.super Lm9/j;
.source "StructuralEvaluator.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm9/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "e"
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
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-ne p1, p2, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p2}, Ll9/h;->y0()Ll9/h;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    :goto_0
    iget-object v1, p0, Lm9/j;->a:Lm9/d;

    .line 10
    .line 11
    invoke-virtual {v1, p1, p2}, Lm9/d;->a(Ll9/h;Ll9/h;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    return p1

    .line 19
    :cond_1
    if-ne p2, p1, :cond_2

    .line 20
    .line 21
    return v0

    .line 22
    :cond_2
    invoke-virtual {p2}, Ll9/h;->y0()Ll9/h;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    goto :goto_0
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
    const-string v1, ":parent%s"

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
