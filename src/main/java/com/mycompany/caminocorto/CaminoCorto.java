package com.mycompany.caminocorto;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.Line2D;
import java.util.*;
import java.util.List;

public class CaminoCorto {

    static class Edge {
        String u, v;
        int w;
        Edge(String u, String v, int w) { this.u = u; this.v = v; this.w = w; }
    }

    static class Graph {
        Map<String, List<Edge>> adj = new HashMap<>();

        void addNode(String node) { adj.putIfAbsent(node, new ArrayList<>()); }

        void addUndirectedEdge(String a, String b, int w) {
            addNode(a); addNode(b);
            adj.get(a).add(new Edge(a,b,w));
            adj.get(b).add(new Edge(b,a,w));
        }

        List<Edge> neighbors(String node) { return adj.getOrDefault(node, Collections.emptyList()); }

        Set<String> nodes() { return adj.keySet(); }
    }

    static class DijkstraResult {
        Map<String,Integer> dist;
        Map<String,String> prev;
        DijkstraResult(Map<String,Integer> dist, Map<String,String> prev) { this.dist = dist; this.prev = prev; }
    }

    static DijkstraResult dijkstra(Graph g, String src) {
        Map<String,Integer> dist = new HashMap<>();
        Map<String,String> prev = new HashMap<>();
        for (String n : g.nodes()) { dist.put(n, Integer.MAX_VALUE/4); prev.put(n,null); }
        dist.put(src,0);
        PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(dist::get));
        pq.add(src);

        while(!pq.isEmpty()) {
            String u = pq.poll();
            int du = dist.get(u);
            for(Edge e : g.neighbors(u)) {
                String v = e.v;
                int alt = du + e.w;
                if(alt < dist.get(v)) {
                    dist.put(v,alt);
                    prev.put(v,u);
                    pq.remove(v);
                    pq.add(v);
                }
            }
        }
        return new DijkstraResult(dist, prev);
    }

    static List<String> reconstructPath(String src, String target, Map<String,String> prev) {
        LinkedList<String> path = new LinkedList<>();
        String cur = target;
        while(cur!=null) {
            path.addFirst(cur);
            if(cur.equals(src)) break;
            cur = prev.get(cur);
        }
        if(!path.isEmpty() && path.getFirst().equals(src)) return path;
        return Collections.emptyList();
    }

    static List<Integer> edgeWeightsForPath(Graph g, List<String> path) {
        List<Integer> weights = new ArrayList<>();
        for(int i=0;i<path.size()-1;i++) {
            String a=path.get(i), b=path.get(i+1);
            for(Edge e: g.neighbors(a)) if(e.v.equals(b)) { weights.add(e.w); break; }
        }
        return weights;
    }

    public static void main(String[] args) {
        Graph g = new Graph();
        g.addUndirectedEdge("A","B",4);
        g.addUndirectedEdge("A","C",2);
        g.addUndirectedEdge("B","C",5);
        g.addUndirectedEdge("B","D",10);
        g.addUndirectedEdge("C","D",3);
        g.addUndirectedEdge("D","E",1);

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Camino más corto");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(950,450);

            GraphPanel graphPanel = new GraphPanel(g);
            JTextArea infoArea = new JTextArea();
            infoArea.setEditable(false);
            infoArea.setFont(new Font("Monospaced",Font.PLAIN,14));

            // Panel de selección de origen y destino
            JPanel controlPanel = new JPanel();
            controlPanel.setLayout(new FlowLayout());
            controlPanel.add(new JLabel("Origen:"));
            JComboBox<String> cbOrigen = new JComboBox<>(g.nodes().toArray(new String[0]));
            controlPanel.add(cbOrigen);
            controlPanel.add(new JLabel("Destino:"));
            JComboBox<String> cbDestino = new JComboBox<>(g.nodes().toArray(new String[0]));
            controlPanel.add(cbDestino);
            JButton btnCalcular = new JButton("Calcular Camino");
            controlPanel.add(btnCalcular);

            btnCalcular.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    String src = cbOrigen.getSelectedItem().toString();
                    String dest = cbDestino.getSelectedItem().toString();
                    if(src.equals(dest)) {
                        infoArea.setText("Origen y destino son iguales.\n");
                        return;
                    }
                     DijkstraResult rs = dijkstra(g, src);
                    List<String> path = reconstructPath(src, dest, rs.prev);
                    if(path.isEmpty()) { infoArea.setText("No hay camino disponible.\n"); return; }
                    List<Integer> weights = edgeWeightsForPath(g, path);

                    StringBuilder sb = new StringBuilder();
                    sb.append("Camino más corto de ").append(src).append(" a ").append(dest).append(":\n\n");
                    int sum = 0;
                    for(int i=1;i<path.size();i++){
                        List<String> subPath = path.subList(0,i+1);
                        sb.append("Camino: ");
                        for(String n: subPath) sb.append(n);
                        int w = weights.get(i-1);
                        if(i==1){
                            sum = w;
                            sb.append("\nDistancia: ").append(sum).append("\n\n");
                        } else {
                            sb.append("\nDistancia: ").append(sum).append("+").append(w).append("=").append(sum+w).append("\n\n");
                        sum += w;
                        }
                    }
                    infoArea.setText(sb.toString());
                    graphPanel.setPath(path);
                    graphPanel.repaint();
                    }
            });

            JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, graphPanel, new JScrollPane(infoArea));
            splitPane.setDividerLocation(600);

            frame.setLayout(new BorderLayout());
            frame.add(controlPanel,BorderLayout.NORTH);
            frame.add(splitPane,BorderLayout.CENTER);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }

    static class GraphPanel extends JPanel {
        Graph g;
        List<String> path;
        Map<String, Point> positions;

        GraphPanel(Graph g) {
            this.g=g;
            this.path = new ArrayList<>();
            setPreferredSize(new Dimension(600,400));
            setBackground(Color.WHITE);
            positions = new HashMap<>();
            positions.put("A", new Point(100,100));
            positions.put("B", new Point(260,80));
            positions.put("C", new Point(180,180));
            positions.put("D", new Point(360,200));
            positions.put("E", new Point(500,200));
        }

        public void setPath(List<String> path){ this.path=path; }

        boolean isEdgeInPath(String u, String v){
            for(int i=0;i<path.size()-1;i++){
                String a=path.get(i), b=path.get(i+1);
                if((u.equals(a)&&v.equals(b))||(u.equals(b)&&v.equals(a))) return true;
            }
            return false;
        }

        @Override
        protected void paintComponent(Graphics g0){
            super.paintComponent(g0);
            Graphics2D g2 = (Graphics2D) g0;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            Set<String> drawnEdges = new HashSet<>();

            for(String u:g.nodes()){
                for(Edge e: g.neighbors(u)){
                    String v = e.v;
                    String key = u.compareTo(v)<=0 ? u+"-"+v : v+"-"+u;
                    if(drawnEdges.contains(key)) continue;
                    drawnEdges.add(key);
                    Point pu = positions.get(u);
                    Point pv = positions.get(v);
                    if(pu==null||pv==null) continue;

                    boolean highlight = isEdgeInPath(u,v);
                    g2.setStroke(new BasicStroke(highlight?3f:1.5f));
                    g2.setColor(highlight?Color.RED:Color.BLACK);
                    g2.draw(new Line2D.Double(pu.x,pu.y,pv.x,pv.y));

                    int mx=(pu.x+pv.x)/2, my=(pu.y+pv.y)/2;
                    String weight=String.valueOf(e.w);
                    FontMetrics fm = g2.getFontMetrics();
                    int w = fm.stringWidth(weight)+6;
                    int h = fm.getHeight();
                    g2.setColor(new Color(255,255,224,220));
                    g2.fillRoundRect(mx-w/2,my-h/2,w,h,6,6);
                    g2.setColor(Color.BLUE.darker());
                    g2.drawString(weight,mx-fm.stringWidth(weight)/2,my+fm.getAscent()/2-2);
                }
            }

            int radius=24;
            for(Map.Entry<String,Point> en: positions.entrySet()){
                String name = en.getKey();
                Point p = en.getValue();
                g2.setColor(new Color(200,230,255));
                g2.fillOval(p.x-radius/2,p.y-radius/2,radius,radius);
                g2.setColor(Color.DARK_GRAY);
                g2.setStroke(new BasicStroke(2f));
                g2.drawOval(p.x-radius/2,p.y-radius/2,radius,radius);

                FontMetrics fm = g2.getFontMetrics();
                int tx=p.x-fm.stringWidth(name)/2;
                int ty=p.y+fm.getAscent()/2-2;
                g2.setColor(Color.BLACK);
                g2.drawString(name,tx,ty);
            }
        }
    }
}
