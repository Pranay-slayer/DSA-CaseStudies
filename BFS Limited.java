import java.util.*;

public class BFSLimited {

    static class Pair {
        String node;
        int depth;

        Pair(String node, int depth) {
            this.node = node;
            this.depth = depth;
        }
    }

    public static List<String> bfsLimited(
            Map<String, List<String>> adj,
            String source,
            int maxDepth) {

        Queue<Pair> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();
        List<String> result = new ArrayList<>();

        queue.offer(new Pair(source, 0));
        visited.add(source);

        while (!queue.isEmpty()) {

            Pair current = queue.poll();
            String node = current.node;
            int depth = current.depth;

            // TODO: Pruning
            if (depth > maxDepth)
                continue;

            // TODO: Result Accumulation
            if (!node.equals(source))
                result.add(node);

            // TODO: Neighbour Expansion
            if (depth < maxDepth) {
                for (String neighbour : adj.getOrDefault(node,
                        new ArrayList<>())) {

                    if (!visited.contains(neighbour)) {
                        visited.add(neighbour);
                        queue.offer(
                            new Pair(neighbour, depth + 1)
                        );
                    }
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {

        Map<String, List<String>> graph = new HashMap<>();

        graph.put("P", Arrays.asList("Q", "R"));
        graph.put("Q", Arrays.asList("S", "T"));
        graph.put("R", Arrays.asList("T", "U"));
        graph.put("S", Arrays.asList("V"));
        graph.put("T", Arrays.asList("V", "W"));
        graph.put("U", Arrays.asList("W"));

        List<String> reached =
                bfsLimited(graph, "P", 3);

        System.out.println(
                "Users reachable within depth 3:");
        System.out.println(reached);
    }
}