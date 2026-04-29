import java.util.*;

public class GenomeCluster {
    public Map<String, Genome> genomeMap = new HashMap<>();

    public void addGenome(Genome genome) {
        // TODO: Add genome to the cluster
        genomeMap.put(genome.id, genome);

    }

    public boolean contains(String genomeId) {
        // TODO: Return true if the genome is in the cluster
        return genomeMap.containsKey(genomeId);
    }

    public Genome getMinEvolutionGenome() {
        Genome best = null;
        for (Genome g : genomeMap.values()) {
            if (best == null || g.evolutionFactor < best.evolutionFactor) {
                best = g;
            }
        }
        return best;
    }


    public int dijkstra(String start, String end) {
        if (start.equals(end)) return 0;
        if (!genomeMap.containsKey(start) || !genomeMap.containsKey(end)) return -1;

        Map<String, Integer> costMap = new HashMap<>();
        for (String id : genomeMap.keySet()) {
            costMap.put(id, Integer.MAX_VALUE);
        }
        costMap.put(start, 0);

        class Node implements Comparable<Node> {
            String id; int cost;
            Node(String id, int cost) { this.id = id; this.cost = cost; }
            public int compareTo(Node o) { return Integer.compare(this.cost, o.cost); }
        }

        PriorityQueue<Node> heap = new PriorityQueue<>();
        heap.add(new Node(start, 0));

        while (!heap.isEmpty()) {
            Node cur = heap.poll();
            if (cur.cost > costMap.get(cur.id)) continue;
            if (cur.id.equals(end)) return cur.cost;

            for (Genome.Link link : genomeMap.get(cur.id).links) {
                String neighbor = link.target;
                if (!genomeMap.containsKey(neighbor)) continue;

                int altCost = cur.cost + link.adaptationFactor;
                if (altCost < costMap.get(neighbor)) {
                    costMap.put(neighbor, altCost);
                    heap.add(new Node(neighbor, altCost));
                }
            }
        }

        return -1;
    }

}
