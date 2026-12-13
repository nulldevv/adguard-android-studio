.class public interface abstract LH/x;
.super Ljava/lang/Object;
.source "FirewallManager.kt"

# interfaces
.implements LX/c;
.implements LX/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LH/x$a;,
        LH/x$b;,
        LH/x$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0010\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0002\u00084\u0008f\u0018\u00002\u00020\u00012\u00020\u0002:\u0003XYZJ\u000f\u0010\u0004\u001a\u00020\u0003H&\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001b\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00080\u0006H&\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001b\u0010\u000c\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b0\u0006H&\u00a2\u0006\u0004\u0008\u000c\u0010\nJ#\u0010\u0011\u001a\u0006\u0012\u0002\u0008\u00030\u00102\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH&\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH&\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0007H&\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\u0007H&\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0007H&\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0007H&\u00a2\u0006\u0004\u0008\u001e\u0010\u001dJ\u001b\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u0006H&\u00a2\u0006\u0004\u0008!\u0010\nJ\u000f\u0010\"\u001a\u00020\u0003H&\u00a2\u0006\u0004\u0008\"\u0010\u0005J\u0019\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\r\u001a\u00020\u0007H&\u00a2\u0006\u0004\u0008$\u0010%J\u001f\u0010(\u001a\u00020\'2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u0008H&\u00a2\u0006\u0004\u0008(\u0010)J\u0019\u0010*\u001a\u0004\u0018\u00010\u00082\u0006\u0010\r\u001a\u00020\u0007H&\u00a2\u0006\u0004\u0008*\u0010+J\u000f\u0010,\u001a\u00020\'H&\u00a2\u0006\u0004\u0008,\u0010-J%\u0010/\u001a\u0006\u0012\u0002\u0008\u00030\u00102\u0006\u0010\r\u001a\u00020\u00072\u0008\u0010.\u001a\u0004\u0018\u00010\u000eH&\u00a2\u0006\u0004\u0008/\u00100J%\u00101\u001a\u0006\u0012\u0002\u0008\u00030\u00102\u0006\u0010\r\u001a\u00020\u00072\u0008\u0010.\u001a\u0004\u0018\u00010\u000eH&\u00a2\u0006\u0004\u00081\u00100J%\u00102\u001a\u0006\u0012\u0002\u0008\u00030\u00102\u0006\u0010\r\u001a\u00020\u00072\u0008\u0010.\u001a\u0004\u0018\u00010\u000eH&\u00a2\u0006\u0004\u00082\u00100J%\u00103\u001a\u0006\u0012\u0002\u0008\u00030\u00102\u0006\u0010\r\u001a\u00020\u00072\u0008\u0010.\u001a\u0004\u0018\u00010\u000eH&\u00a2\u0006\u0004\u00083\u00100J%\u00105\u001a\u0006\u0012\u0002\u0008\u00030\u00102\u0006\u0010\r\u001a\u00020\u00072\u0008\u00104\u001a\u0004\u0018\u00010\u000eH&\u00a2\u0006\u0004\u00085\u00100J\u0017\u00106\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0007H&\u00a2\u0006\u0004\u00086\u0010\u001dJ\u0017\u00107\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0007H&\u00a2\u0006\u0004\u00087\u0010\u001dJ\u0017\u00108\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0007H&\u00a2\u0006\u0004\u00088\u0010\u001dJ\u0017\u00109\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0007H&\u00a2\u0006\u0004\u00089\u0010\u001dJ\u0017\u0010:\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0007H&\u00a2\u0006\u0004\u0008:\u0010\u001dJ\u0017\u0010;\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0007H&\u00a2\u0006\u0004\u0008;\u0010\u0017R\u001c\u0010\u000f\u001a\u00020\u000e8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008<\u0010=\"\u0004\u0008>\u0010?R\u001c\u0010B\u001a\u00020\u000e8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008@\u0010=\"\u0004\u0008A\u0010?R\u001c\u0010E\u001a\u00020\u000e8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008C\u0010=\"\u0004\u0008D\u0010?R\u001c\u0010H\u001a\u00020\u000e8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008F\u0010=\"\u0004\u0008G\u0010?R\u001c\u0010K\u001a\u00020\u000e8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008I\u0010=\"\u0004\u0008J\u0010?R\u001c\u0010N\u001a\u00020\u000e8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008L\u0010=\"\u0004\u0008M\u0010?R\u001c\u0010Q\u001a\u00020\u000e8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008O\u0010=\"\u0004\u0008P\u0010?R\u001c\u0010T\u001a\u00020\u000e8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008R\u0010=\"\u0004\u0008S\u0010?R\u001c\u0010W\u001a\u00020\u000e8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008U\u0010=\"\u0004\u0008V\u0010?\u00a8\u0006["
    }
    d2 = {
        "LH/x;",
        "LX/c;",
        "LX/b;",
        "Le7/E;",
        "a5",
        "()V",
        "",
        "",
        "LH/u;",
        "z8",
        "()Ljava/util/Map;",
        "LH/z;",
        "H6",
        "uid",
        "",
        "enabled",
        "Lm3/s;",
        "M6",
        "(IZ)Lm3/s;",
        "n7",
        "(IZ)V",
        "notificationId",
        "Ta",
        "(I)V",
        "",
        "packageName",
        "D5",
        "(Ljava/lang/String;I)V",
        "m7",
        "(I)Z",
        "y8",
        "LH/C;",
        "",
        "F8",
        "L5",
        "LH/A;",
        "Z6",
        "(I)LH/A;",
        "firewallRule",
        "",
        "y6",
        "(ILH/u;)Ljava/lang/Object;",
        "l5",
        "(I)LH/u;",
        "V9",
        "()Ljava/lang/Object;",
        "allowed",
        "U6",
        "(ILjava/lang/Boolean;)Lm3/s;",
        "e5",
        "T7",
        "k7",
        "state",
        "Z5",
        "J8",
        "N4",
        "gb",
        "R6",
        "Z4",
        "P7",
        "G2",
        "()Z",
        "setEnabled",
        "(Z)V",
        "O1",
        "e8",
        "globalRuleEnabled",
        "Y2",
        "ua",
        "customRulesEnabled",
        "D2",
        "pa",
        "notificationsEnabled",
        "R5",
        "W8",
        "wifiInternetAccessAllowed",
        "lb",
        "da",
        "cellularInternetAccessAllowed",
        "z4",
        "U3",
        "wifiInternetAccessAllowedWhenDeviceScreenTurnedOff",
        "D9",
        "U5",
        "cellularInternetAccessAllowedWhenDeviceScreenTurnedOff",
        "u5",
        "N5",
        "roamingInternetState",
        "a",
        "b",
        "c",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# virtual methods
.method public abstract D2()Z
.end method

.method public abstract D5(Ljava/lang/String;I)V
.end method

.method public abstract D9()Z
.end method

.method public abstract F8()Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "LH/C;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end method

.method public abstract G2()Z
.end method

.method public abstract H6()Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "LH/z;",
            ">;"
        }
    .end annotation
.end method

.method public abstract J8(I)Z
.end method

.method public abstract L5()V
.end method

.method public abstract M6(IZ)Lm3/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IZ)",
            "Lm3/s<",
            "*>;"
        }
    .end annotation
.end method

.method public abstract N4(I)Z
.end method

.method public abstract N5(Z)V
.end method

.method public abstract O1()Z
.end method

.method public abstract P7(I)V
.end method

.method public abstract R5()Z
.end method

.method public abstract R6(I)Z
.end method

.method public abstract T7(ILjava/lang/Boolean;)Lm3/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/Boolean;",
            ")",
            "Lm3/s<",
            "*>;"
        }
    .end annotation
.end method

.method public abstract Ta(I)V
.end method

.method public abstract U3(Z)V
.end method

.method public abstract U5(Z)V
.end method

.method public abstract U6(ILjava/lang/Boolean;)Lm3/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/Boolean;",
            ")",
            "Lm3/s<",
            "*>;"
        }
    .end annotation
.end method

.method public abstract V9()Ljava/lang/Object;
.end method

.method public abstract W8(Z)V
.end method

.method public abstract Y2()Z
.end method

.method public abstract Z4(I)Z
.end method

.method public abstract Z5(ILjava/lang/Boolean;)Lm3/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/Boolean;",
            ")",
            "Lm3/s<",
            "*>;"
        }
    .end annotation
.end method

.method public abstract Z6(I)LH/A;
.end method

.method public abstract a5()V
.end method

.method public abstract da(Z)V
.end method

.method public abstract e5(ILjava/lang/Boolean;)Lm3/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/Boolean;",
            ")",
            "Lm3/s<",
            "*>;"
        }
    .end annotation
.end method

.method public abstract e8(Z)V
.end method

.method public abstract gb(I)Z
.end method

.method public abstract k7(ILjava/lang/Boolean;)Lm3/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/Boolean;",
            ")",
            "Lm3/s<",
            "*>;"
        }
    .end annotation
.end method

.method public abstract l5(I)LH/u;
.end method

.method public abstract lb()Z
.end method

.method public abstract m7(I)Z
.end method

.method public abstract n7(IZ)V
.end method

.method public abstract pa(Z)V
.end method

.method public abstract setEnabled(Z)V
.end method

.method public abstract u5()Z
.end method

.method public abstract ua(Z)V
.end method

.method public abstract y6(ILH/u;)Ljava/lang/Object;
.end method

.method public abstract y8(I)Z
.end method

.method public abstract z4()Z
.end method

.method public abstract z8()Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "LH/u;",
            ">;"
        }
    .end annotation
.end method
