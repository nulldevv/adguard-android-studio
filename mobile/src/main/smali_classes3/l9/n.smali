.class public final Ll9/n;
.super Ljava/lang/Object;
.source "NodeUtils.java"


# direct methods
.method public static a(Ll9/m;)Ll9/f$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ll9/m;->A()Ll9/f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    :goto_0
    invoke-virtual {p0}, Ll9/f;->R0()Ll9/f$a;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    new-instance p0, Ll9/f;

    .line 13
    .line 14
    const-string v0, ""

    .line 15
    .line 16
    invoke-direct {p0, v0}, Ll9/f;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :goto_1
    return-object p0
.end method

.method public static b(Ll9/m;)Lorg/jsoup/parser/g;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ll9/m;->A()Ll9/f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Ll9/f;->T0()Lorg/jsoup/parser/g;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Ll9/f;->T0()Lorg/jsoup/parser/g;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance p0, Lorg/jsoup/parser/g;

    .line 19
    .line 20
    new-instance v0, Lorg/jsoup/parser/b;

    .line 21
    .line 22
    invoke-direct {v0}, Lorg/jsoup/parser/b;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-direct {p0, v0}, Lorg/jsoup/parser/g;-><init>(Lorg/jsoup/parser/m;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    return-object p0
.end method
