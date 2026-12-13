.class public final Lv2/h;
.super Ljava/lang/Object;
.source "DefaultSuggestionFetcher.kt"

# interfaces
.implements Lv2/z;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lv2/h$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J!\u0010\r\u001a\u0004\u0018\u00010\u000c2\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "Lv2/h;",
        "Lv2/z;",
        "LQ3/a;",
        "httpClient",
        "LX3/c;",
        "jsonSerializer",
        "<init>",
        "(LQ3/a;LX3/c;)V",
        "Lcom/adguard/android/model/private_browser/SearchEngine;",
        "searchEngine",
        "",
        "url",
        "Lv2/B;",
        "a",
        "(Lcom/adguard/android/model/private_browser/SearchEngine;Ljava/lang/String;)Lv2/B;",
        "LQ3/a;",
        "b",
        "LX3/c;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:LQ3/a;

.field public final b:LX3/c;


# direct methods
.method public constructor <init>(LQ3/a;LX3/c;)V
    .locals 1

    .line 1
    const-string v0, "httpClient"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "jsonSerializer"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lv2/h;->a:LQ3/a;

    .line 15
    .line 16
    iput-object p2, p0, Lv2/h;->b:LX3/c;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public a(Lcom/adguard/android/model/private_browser/SearchEngine;Ljava/lang/String;)Lv2/B;
    .locals 3

    .line 1
    const-string v0, "searchEngine"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "url"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lv2/h;->a:LQ3/a;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    const/4 v2, 0x2

    .line 15
    invoke-static {v0, p2, v1, v2, v1}, LQ3/a$a;->f(LQ3/a;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)LQ3/l;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    sget-object v0, Lv2/h$a;->a:[I

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    aget p1, v0, p1

    .line 26
    .line 27
    packed-switch p1, :pswitch_data_0

    .line 28
    .line 29
    .line 30
    new-instance p1, Le7/l;

    .line 31
    .line 32
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 33
    .line 34
    .line 35
    throw p1

    .line 36
    :pswitch_0
    sget-object p1, Lv2/m;->i:Lv2/m$a;

    .line 37
    .line 38
    iget-object v0, p0, Lv2/h;->b:LX3/c;

    .line 39
    .line 40
    invoke-static {p2, p1, v0}, LQ3/m;->a(LQ3/l;LX3/a;LX3/c;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    check-cast p1, Lv2/B;

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :pswitch_1
    sget-object p1, Lv2/j;->i:Lv2/j$a;

    .line 48
    .line 49
    iget-object v0, p0, Lv2/h;->b:LX3/c;

    .line 50
    .line 51
    invoke-static {p2, p1, v0}, LQ3/m;->a(LQ3/l;LX3/a;LX3/c;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    check-cast p1, Lv2/B;

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :pswitch_2
    sget-object p1, Lv2/b;->i:Lv2/b$a;

    .line 59
    .line 60
    iget-object v0, p0, Lv2/h;->b:LX3/c;

    .line 61
    .line 62
    invoke-static {p2, p1, v0}, LQ3/m;->a(LQ3/l;LX3/a;LX3/c;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    check-cast p1, Lv2/B;

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :pswitch_3
    sget-object p1, Lv2/a;->i:Lv2/a$a;

    .line 70
    .line 71
    iget-object v0, p0, Lv2/h;->b:LX3/c;

    .line 72
    .line 73
    invoke-static {p2, p1, v0}, LQ3/m;->a(LQ3/l;LX3/a;LX3/c;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    check-cast p1, Lv2/B;

    .line 78
    .line 79
    :goto_0
    return-object p1

    .line 80
    nop

    .line 81
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method
