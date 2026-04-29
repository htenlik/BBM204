import org.w3c.dom.*;
import javax.xml.parsers.*;
import java.io.File;
import java.util.*;

public class AlienFlora {
    private File xmlFile;

    private final Map<String, Genome> all = new HashMap<>();
    private final List<GenomeCluster> components = new ArrayList<>();
    private final Map<String, Integer> compOf = new HashMap<>();

    public AlienFlora(File xmlFile) {
        this.xmlFile = xmlFile;
    }

    public void readGenomes() {
        // TODO:
        // - Parse XML
        // - Read genomes and links
        // - Create clusters
        // - Print number of clusters and their genome IDs
        System.out.println("##Start Reading Flora Genomes##");

        try {
            Document doc = DocumentBuilderFactory.newInstance()
                    .newDocumentBuilder()
                    .parse(xmlFile);
            doc.getDocumentElement().normalize();

            NodeList genomeNodes = doc.getElementsByTagName("genome");
            for (int i = 0; i < genomeNodes.getLength(); i++) {
                Element gEl = (Element) genomeNodes.item(i);
                String id = gEl.getElementsByTagName("id").item(0).getTextContent();
                int evol = Integer.parseInt(
                        gEl.getElementsByTagName("evolutionFactor").item(0).getTextContent());
                Genome g = new Genome(id, evol);

                NodeList linkEls = ((Element) gEl
                        .getElementsByTagName("links").item(0))
                        .getElementsByTagName("link");
                for (int j = 0; j < linkEls.getLength(); j++) {
                    Element lEl = (Element) linkEls.item(j);
                    String target = lEl.getElementsByTagName("target").item(0).getTextContent();
                    int adapt = Integer.parseInt(
                            lEl.getElementsByTagName("adaptationFactor").item(0).getTextContent());
                    g.addLink(target, adapt);
                }

                all.put(id, g);
            }

            Set<String> visited = new HashSet<>();
            for (String id : all.keySet()) {
                if (visited.contains(id)) continue;

                GenomeCluster cluster = new GenomeCluster();
                Deque<String> stack = new ArrayDeque<>();
                stack.push(id);

                while (!stack.isEmpty()) {
                    String cur = stack.pop();
                    if (visited.contains(cur)) continue;
                    visited.add(cur);

                    Genome g = all.get(cur);
                    cluster.addGenome(g);
                    compOf.put(cur, components.size());

                    for (Genome.Link link : g.links) {
                        if (!visited.contains(link.target))
                            stack.push(link.target);
                    }
                    for (Genome other : all.values()) {
                        if (other.links.stream().anyMatch(l -> l.target.equals(cur))
                                && !visited.contains(other.id)) {
                            stack.push(other.id);
                        }
                    }
                }
                components.add(cluster);
            }

            System.out.println("Number of Genome Clusters: " + components.size());

            List<List<String>> clusterStrings = new ArrayList<>();
            for (GenomeCluster c : components) {
                List<String> ids = new ArrayList<>(c.genomeMap.keySet());
                Collections.sort(ids);
                clusterStrings.add(ids);
            }
            System.out.println("For the Genomes: " + clusterStrings);
            System.out.println("##Reading Flora Genomes Completed##");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void evaluateEvolutions() {
        // TODO:
        // - Parse and process possibleEvolutionPairs
        // - Find min evolution genome in each cluster
        // - Calculate and print evolution factors
        System.out.println("##Start Evaluating Possible Evolutions##");

        List<Double> answers = new ArrayList<>();
        int certified = 0;

        try {
            Document doc = DocumentBuilderFactory.newInstance()
                    .newDocumentBuilder()
                    .parse(xmlFile);
            doc.getDocumentElement().normalize();

            NodeList pairNodes = doc.getElementsByTagName("possibleEvolutionPairs")
                    .item(0).getChildNodes();

            for (int i = 0; i < pairNodes.getLength(); i++) {
                if (!(pairNodes.item(i) instanceof Element)) continue;

                Element pairEl = (Element) pairNodes.item(i);
                String id1 = pairEl.getElementsByTagName("firstId").item(0).getTextContent();
                String id2 = pairEl.getElementsByTagName("secondId").item(0).getTextContent();

                int c1 = compOf.get(id1);
                int c2 = compOf.get(id2);

                if (c1 == c2) {
                    answers.add(-1.0);
                } else {
                    certified++;

                    int min1 = components.get(c1).getMinEvolutionGenome().evolutionFactor;
                    int min2 = components.get(c2).getMinEvolutionGenome().evolutionFactor;
                    answers.add((min1 + min2) / 2.0);
                }
            }

            System.out.println("Number of Possible Evolutions: " + answers.size());
            System.out.println("Number of Certified Evolution: " + certified);
            System.out.println("Evolution Factor for Each Evolution Pair: " + answers);
            System.out.println("##Evaluated Possible Evolutions##");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void evaluateAdaptations() {
        // TODO:
        // - Parse and process possibleAdaptationPairs
        // - If genomes in same cluster, use Dijkstra to calculate min path
        // - Print adaptation factors
        System.out.println("##Start Evaluating Possible Adaptations##");

        List<Integer> answers = new ArrayList<>();
        int certified = 0;

        try {
            Document doc = DocumentBuilderFactory.newInstance()
                    .newDocumentBuilder()
                    .parse(xmlFile);
            doc.getDocumentElement().normalize();

            NodeList pairNodes = doc.getElementsByTagName("possibleAdaptationPairs")
                    .item(0).getChildNodes();

            for (int i = 0; i < pairNodes.getLength(); i++) {
                if (!(pairNodes.item(i) instanceof Element)) continue;

                Element pairEl = (Element) pairNodes.item(i);
                String id1 = pairEl.getElementsByTagName("firstId").item(0).getTextContent();
                String id2 = pairEl.getElementsByTagName("secondId").item(0).getTextContent();

                int c1 = compOf.get(id1);
                int c2 = compOf.get(id2);

                if (c1 != c2) {
                    answers.add(-1);
                } else {
                    certified++;
                    int dist = components.get(c1).dijkstra(id1, id2);
                    answers.add(dist);
                }
            }

            System.out.println("Number of Possible Adaptations: " + answers.size());
            System.out.println("Number of Certified Adaptations: " + certified);
            System.out.println("Adaptation Factor for Each Adaptation Pair: " + answers);
            System.out.println("##Evaluated Possible Adaptations##");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
