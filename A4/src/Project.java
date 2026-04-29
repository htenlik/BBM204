import java.io.Serializable;
import java.util.*;

public class Project implements Serializable {
    static final long serialVersionUID = 33L;
    private final String name;
    private final List<Task> tasks;

    public Project(String name, List<Task> tasks) {
        this.name = name;
        this.tasks = tasks;
    }

    /**
     * @return the total duration of the project in days
     */
    public int getProjectDuration() {

        // TODO: YOUR CODE HERE

        int[] schedule = getEarliestSchedule();
        int projectDuration = 0;

        for (int i = 0; i < tasks.size(); i++) {
            int endTime = schedule[i] + tasks.get(i).getDuration();
            projectDuration = Math.max(projectDuration, endTime);
        }

        return projectDuration;

    }

    /**
     * Schedule all tasks within this project such that they will be completed as early as possible.
     *
     * @return An integer array consisting of the earliest start days for each task.
     */
    public int[] getEarliestSchedule() {
        int n = tasks.size();
        int[] earliestStart = new int[n];
        Arrays.fill(earliestStart, 0);

        boolean[] visited = new boolean[n];
        Stack<Integer> stack = new Stack<>();

        Map<Integer, List<Integer>> graph = new HashMap<>();
        for (int i = 0; i < n; i++) {
            graph.put(i, new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            Task current = tasks.get(i);
            for (int dep : current.getDependencies()) {
                graph.get(dep).add(i);
            }
        }

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                topoSort(i, visited, stack, graph);
            }
        }

        while (!stack.isEmpty()) {
            int i = stack.pop();
            Task task = tasks.get(i);

            int maxEnd = 0;
            for (int dep : task.getDependencies()) {
                int depEnd = earliestStart[dep] + tasks.get(dep).getDuration();
                maxEnd = Math.max(maxEnd, depEnd);
            }

            earliestStart[i] = maxEnd;
        }

        return earliestStart;
    }

    private void topoSort(int v, boolean[] visited, Stack<Integer> stack, Map<Integer, List<Integer>> graph) {
        visited[v] = true;

        for (int i : graph.get(v)) {
            if (!visited[i]) {
                topoSort(i, visited, stack, graph);
            }
        }

        stack.push(v);
    }


    public static void printlnDash(int limit, char symbol) {
        for (int i = 0; i < limit; i++) System.out.print(symbol);
        System.out.println();
    }

    /**
     * Some free code here. YAAAY! 
     */
    public void printSchedule(int[] schedule) {
        int limit = 65;
        char symbol = '-';
        printlnDash(limit, symbol);
        System.out.println(String.format("Project name: %s", name));
        printlnDash(limit, symbol);

        // Print header
        System.out.println(String.format("%-10s%-45s%-7s%-5s","Task ID","Description","Start","End"));
        printlnDash(limit, symbol);
        for (int i = 0; i < schedule.length; i++) {
            Task t = tasks.get(i);
            System.out.println(String.format("%-10d%-45s%-7d%-5d", i, t.getDescription(), schedule[i], schedule[i]+t.getDuration()));
        }
        printlnDash(limit, symbol);
        System.out.println(String.format("Project will be completed in %d days.", tasks.get(schedule.length-1).getDuration() + schedule[schedule.length-1]));
        printlnDash(limit, symbol);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Project project = (Project) o;

        int equal = 0;

        for (Task otherTask : ((Project) o).tasks) {
            if (tasks.stream().anyMatch(t -> t.equals(otherTask))) {
                equal++;
            }
        }

        return name.equals(project.name) && equal == tasks.size();
    }

}
