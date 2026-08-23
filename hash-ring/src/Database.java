import java.util.*;

public class Database {
    private final Map<String, List<String>> users = new HashMap<>();

    public void addNode(String node) {
        users.putIfAbsent(node, new ArrayList<>());
    }

    public void addUsers(String node, String val) {
        List<String> nodeUsers = users.computeIfAbsent(node, s -> new ArrayList<>());
        if (!nodeUsers.contains(val)) nodeUsers.add(val);
    }

    public List<String> getValues(String node) {
        if (!users.containsKey(node)) return null;
        return users.get(node);
    }

    public Optional<String> getValue(String node, String key) {
        return users.get(node).stream().filter(s -> s.equals(key)).findFirst();
    }

    public void removeNode(String node) {
        users.remove(node);
    }
}
