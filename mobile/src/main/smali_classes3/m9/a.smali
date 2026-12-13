.class public Lm9/a;
.super Ljava/lang/Object;
.source "Collector.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lm9/a$a;,
        Lm9/a$b;
    }
.end annotation


# direct methods
.method public static a(Lm9/d;Ll9/h;)Lm9/c;
    .locals 2

    .line 1
    new-instance v0, Lm9/c;

    .line 2
    .line 3
    invoke-direct {v0}, Lm9/c;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lm9/a$a;

    .line 7
    .line 8
    invoke-direct {v1, p1, v0, p0}, Lm9/a$a;-><init>(Ll9/h;Lm9/c;Lm9/d;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v1, p1}, Lm9/f;->b(Lm9/g;Ll9/m;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public static b(Lm9/d;Ll9/h;)Ll9/h;
    .locals 1

    .line 1
    new-instance v0, Lm9/a$b;

    .line 2
    .line 3
    invoke-direct {v0, p1, p0}, Lm9/a$b;-><init>(Ll9/h;Lm9/d;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0, p1}, Lm9/f;->a(Lm9/e;Ll9/m;)Lm9/e$a;

    .line 7
    .line 8
    .line 9
    invoke-static {v0}, Lm9/a$b;->c(Lm9/a$b;)Ll9/h;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
