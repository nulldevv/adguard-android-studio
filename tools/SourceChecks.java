import com.adguard.corelibs.network.Protocol;
import com.adguard.corelibs.proxy.RequestStatus;
import com.adguard.corelibs.proxy.FilteringConfig;
import com.adguard.dnslibs.proxy.DnsProxySettings;
import com.adguard.dnslibs.proxy.FilterParams;
import com.adguard.dnslibs.proxy.UpstreamSettings;
import java.util.*;

public class SourceChecks {
    private static int checks;
    private static void require(boolean condition, String name) {
        if (!condition) throw new AssertionError(name);
        checks++;
    }

    // The two builds use different binary names for the same packed JSON entry.
    private static void checkPackedJson(String module) throws ReflectiveOperationException {
        Class<?> entry = Class.forName(switch (module) {
            case "mobile" -> "Z3.b";
            case "tv" -> "c3.b";
            default -> throw new IllegalArgumentException(module);
        });
        var read = entry.getDeclaredMethod("read", String.class, int.class);
        read.setAccessible(true);
        var type = entry.getMethod("a");
        var subtype = entry.getMethod("b");
        var start = entry.getMethod("d");
        var end = entry.getMethod("c");
        String packed = "2:PO3:a:b1:N0:";
        Object first = read.invoke(null, packed, 0);
        require((char) type.invoke(first) == 'P' && (char) subtype.invoke(first) == 'O', "Object type");
        int next = (int) end.invoke(first);
        require("a:b".equals(packed.substring((int) start.invoke(first), next)), "Embedded delimiter");
        Object last = read.invoke(null, packed, next);
        require((char) type.invoke(last) == 'N' && (char) subtype.invoke(last) == 0, "Null type");
        require((int) start.invoke(last) == packed.length() && (int) end.invoke(last) == packed.length(), "Empty payload");
        require(read.invoke(null, "1:S4:abc", 0) == null, "Truncated payload");
        require(read.invoke(null, "1:S4", 0) == null, "Missing length delimiter");
        require(read.invoke(null, "", 0) == null, "Empty input");
        Object longValue = read.invoke(null, "1:S10:0123456789", 0);
        require((int) end.invoke(longValue) - (int) start.invoke(longValue) == 10, "Multi-digit length");
    }

    public static void main(String[] args) throws ReflectiveOperationException {
        checkPackedJson(args[0]);
        for (var value : Protocol.values()) {
            require(Protocol.getByCode(value.getCode()) == value, value.name());
        }
        try {
            Protocol.getByCode(-1);
            throw new AssertionError("Unknown protocol accepted");
        } catch (IllegalArgumentException expected) {
            checks++;
        }

        require(RequestStatus.exactStatus(8) == RequestStatus.BLOCKED, "Exact status");
        require(RequestStatus.exactStatus(3) == RequestStatus.NONE, "Combined flags");
        require(RequestStatus.toEnumSet(3).equals(EnumSet.of(
                RequestStatus.MODIFIED_META, RequestStatus.MODIFIED_CONTENT)), "Status mask");
        require(RequestStatus.toEnumSet(0).isEmpty(), "Empty mask");

        var settings = new DnsProxySettings();
        for (var mode : DnsProxySettings.BlockingMode.values()) {
            require(DnsProxySettings.BlockingMode.fromCode(mode.getCode()) == mode, mode.name());
        }
        settings.setBlockIpv6(true);
        require(settings.isBlockIpv6(), "IPv6 state");
        var source = new ArrayList<>(List.of("192.0.2.1"));
        var upstream = new UpstreamSettings("dns.example", source, null, 42);
        source.clear();
        require(upstream.getBootstrap().size() == 1, "Copy bootstrap list");
        upstream.setBootstrap(null);
        require(upstream.getBootstrap().isEmpty(), "Reset bootstrap list");
        settings.setUpstreams(List.of(upstream));
        require(settings.getUpstreams().get(0).getId() == 42, "Preserve server ID");
        settings.setFilterParams(Map.of(17, "example.test"), true);
        require(settings.getFilterParams().equals(List.of(new FilterParams(17, "example.test", true))), "Filter conversion");
        var filter = new FilteringConfig.FilterConfig();
        filter.setListId(4);
        filter.setName("test");
        filter.setContent("example.test");
        require(filter.getListId() == 4 && "test".equals(filter.getName())
                && "example.test".equals(filter.getContent()), "Filter configuration");
        System.out.println(checks + " source checks passed");
    }
}
