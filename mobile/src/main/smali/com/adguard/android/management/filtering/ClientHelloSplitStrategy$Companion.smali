.class public final Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy$Companion;
.super Lx5/e$a;
.source "ClientHelloSplitStrategy.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy$Companion$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lx5/e$a<",
        "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0086\u0003\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u00020\u0002*\u00020\u0005\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0011\u0010\u0008\u001a\u00020\u0005*\u00020\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\t\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy$Companion;",
        "Lx5/e$a;",
        "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;",
        "<init>",
        "()V",
        "Lcom/adguard/corelibs/proxy/SplitStrategy;",
        "toClientHelloSplitStrategy",
        "(Lcom/adguard/corelibs/proxy/SplitStrategy;)Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;",
        "toSplitStrategy",
        "(Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;)Lcom/adguard/corelibs/proxy/SplitStrategy;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 2
    sget-object v0, Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy$Companion$a;->e:Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy$Companion$a;

    invoke-direct {p0, v0}, Lx5/e$a;-><init>(Lt7/a;)V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final toClientHelloSplitStrategy(Lcom/adguard/corelibs/proxy/SplitStrategy;)Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy$Companion$b;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 13
    .line 14
    packed-switch p1, :pswitch_data_0

    .line 15
    .line 16
    .line 17
    new-instance p1, Le7/l;

    .line 18
    .line 19
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 20
    .line 21
    .line 22
    throw p1

    .line 23
    :pswitch_0
    sget-object p1, Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;->SniRandom:Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :pswitch_1
    sget-object p1, Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;->SniMiddle:Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :pswitch_2
    sget-object p1, Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;->SniEnd:Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :pswitch_3
    sget-object p1, Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;->SniStart:Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :pswitch_4
    sget-object p1, Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;->Fixed:Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :pswitch_5
    sget-object p1, Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;->TcpFixed:Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;

    .line 39
    .line 40
    :goto_0
    return-object p1

    .line 41
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final toSplitStrategy(Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;)Lcom/adguard/corelibs/proxy/SplitStrategy;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy$Companion$b;->b:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 13
    .line 14
    packed-switch p1, :pswitch_data_0

    .line 15
    .line 16
    .line 17
    new-instance p1, Le7/l;

    .line 18
    .line 19
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 20
    .line 21
    .line 22
    throw p1

    .line 23
    :pswitch_0
    sget-object p1, Lcom/adguard/corelibs/proxy/SplitStrategy;->SNI_RANDOM:Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :pswitch_1
    sget-object p1, Lcom/adguard/corelibs/proxy/SplitStrategy;->SNI_MIDDLE:Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :pswitch_2
    sget-object p1, Lcom/adguard/corelibs/proxy/SplitStrategy;->SNI_END:Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :pswitch_3
    sget-object p1, Lcom/adguard/corelibs/proxy/SplitStrategy;->SNI_START:Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :pswitch_4
    sget-object p1, Lcom/adguard/corelibs/proxy/SplitStrategy;->FIXED:Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :pswitch_5
    sget-object p1, Lcom/adguard/corelibs/proxy/SplitStrategy;->TCP_FIXED:Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 39
    .line 40
    :goto_0
    return-object p1

    .line 41
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
