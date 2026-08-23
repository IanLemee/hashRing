import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class HashRing {
    private final TreeMap<Integer, String> hashRing = new TreeMap<>();
    private final int numberOfVirtualNodes;
    private final Database database;

    public HashRing(
            int numberOfVirtualNodes,
            List<String> nodes,
            Database database) {
        this.database = database;
        this.numberOfVirtualNodes = numberOfVirtualNodes;
        for (String node : nodes) {
            addNode(node);
        }
    }

    public void addNode(String node) {
        database.addNode(node);
        for (int i = 0; i < numberOfVirtualNodes; i++) {
            int hash = hash(node + "_" + i);
            System.out.println("Node: " + node + " added at position: " + hash);
            hashRing.put(hash, node);
        }
    }

    public void removeNode(String node) {
        List<String> users = database.getValues(node);
        for (int i = 0; i < numberOfVirtualNodes; i++) {
            int hash = hash(node + "_" + i);
            hashRing.remove(hash);
        }
        database.removeNode(node);
        users.forEach(s -> {
            String n = getNode(s);
            database.addUsers(n, s);
        });
    }

    public String getNode(String key) {
        if (hashRing.isEmpty()) {
            return null;
        }

        int hash = hash(key);
        System.out.println("position of the Key: " + hash);
        Map.Entry<Integer, String> entry = hashRing.ceilingEntry(hash);
        System.out.println(entry);
        if (entry == null) {
            entry = hashRing.firstEntry();
        }

        return entry.getValue();
    }

    public List<String> getNodeValues(String node) {
        return database.getValues(node);
    }

    public String getValue(String key) {
        String node = getNode(key);
        if (node == null) return null;
        return database
                .getValue(node, key)
                .orElse(null);
    }

    public int hash(String key) {
        return (key.hashCode() & 0x7fffffff);
    }

    public void getNodes() {
        hashRing.forEach((integer, s) -> System.out.println(s));
    }
}
