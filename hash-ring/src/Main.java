import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> nodes = Arrays.asList("node_1", "node_2", "node_3", "node_4");

        Database database = new Database();

        HashRing stringHashRing = new HashRing(3, nodes, database);
        stringHashRing.getNodes();


        String[] keys = {"Ian",
                "Ana",
                "Sandra",
                "Anderson",
                "Raquel",
                "Debora"};
        for (String key : keys) {
            String node = stringHashRing.getNode(key);
            database.addUsers(node, key);

            System.out.println(node);
        }

        for (String node : nodes) {
            System.out.println(stringHashRing.getNodeValues(node));
        }
        System.out.println(stringHashRing.getValue("Ian"));
        stringHashRing.removeNode("node_2");
        System.out.println("----------");
        stringHashRing.getNodes();
//        stringHashRing.removeNode("Node_A");
//        for (String key : keys) {
//            System.out.println("Key '" + key + "' is mapped to node: " + stringHashRing.getNode(key));
//        }
    }
}