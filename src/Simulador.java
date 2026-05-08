import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.*;
import java.util.List;

/**
 * Simulação de algoritmos de paginação
 */
public class Simulador {

    // --------- 1) FIFO ---------
    public static int fifo(int[] paginas, int molduras) {
        Queue<Integer> fila = new LinkedList<>();
        Set<Integer> memoria = new HashSet<>();
        int faltas = 0;

        for (int p : paginas) {
            if (!memoria.contains(p)) {
                faltas++;
                if (memoria.size() == molduras) {
                    int removida = fila.poll();
                    memoria.remove(removida);
                }
                fila.add(p);
                memoria.add(p);
            }
        }
        return faltas;
    }

    // --------- 2) LRU ---------
    public static int lru(int[] paginas, int molduras) {
        // Lista onde o 
        // inicio = menos recentemente usada, 
        // fim = mais recentemente usada.
        List<Integer> memoria = new LinkedList<>();
        int faltas = 0;

        for (int p : paginas) {
            if (memoria.contains(p)) {
                memoria.remove((Integer) p); // atualiza uso
                memoria.add(p);
            } else {
                faltas++;
                if (memoria.size() == molduras) {
                    memoria.remove(0); // remove a menos recentemente usada
                }
                memoria.add(p);
            }
        }
        return faltas;
    }

    // --------- 3) Relogio (Clock / Segunda chance) ---------
    public static int clock(int[] paginas, int molduras) {
        int[] mem = new int[molduras];
        int[] bitR = new int[molduras];
        Arrays.fill(mem, -1);
        int ponteiro = 0;
        int faltas = 0;

        for (int p : paginas) {
            // verifica se esta na memoria
            int idx = -1;
            for (int i = 0; i < molduras; i++) {
                if (mem[i] == p) { idx = i; break; }
            }

            if (idx != -1) {
                bitR[idx] = 1;
            } else {
                faltas++;
                // procura pagina com bit R = 0
                while (bitR[ponteiro] == 1) {
                    bitR[ponteiro] = 0;
                    ponteiro = (ponteiro + 1) % molduras;
                }
                mem[ponteiro] = p;
                bitR[ponteiro] = 1;
                ponteiro = (ponteiro + 1) % molduras;
            }
        }
        return faltas;
    }

    // --------- 4) Otimo ---------
    public static int otimo(int[] paginas, int molduras) {
        List<Integer> memoria = new ArrayList<>();
        int faltas = 0;

        for (int i = 0; i < paginas.length; i++) {
            int p = paginas[i];
            if (memoria.contains(p)) continue;

            faltas++;
            if (memoria.size() < molduras) {
                memoria.add(p);
            } else {
                // escolhe pagina que o próximo uso esteja mais distante
                int idxRemover = -1;
                int maisDistante = -1;
                for (int j = 0; j < memoria.size(); j++) {
                    int pag = memoria.get(j);
                    int proxUso = Integer.MAX_VALUE;
                    for (int k = i + 1; k < paginas.length; k++) {
                        if (paginas[k] == pag) { proxUso = k; break; }
                    }
                    if (proxUso > maisDistante) {
                        maisDistante = proxUso;
                        idxRemover = j;
                    }
                }
                memoria.set(idxRemover, p);
            }
        }
        return faltas;
    }

    // ---------- Interface grafica (Swing) ----------
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Simulador::criarTela);
    }

    private static void criarTela() {
        JFrame frame = new JFrame("Simulador de Substituicao de Paginas");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 500);
        frame.setLayout(new BorderLayout(10, 10));

        // Painel de entrada
        JPanel entrada = new JPanel(new BorderLayout(5, 5));
        entrada.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel formulario = new JPanel(new GridLayout(3, 2, 5, 5));

        JTextField campoPaginas = new JTextField("7,0,1,2,0,3,0,4,2,3,0,3,2,1,2,0,1,7,0,1");
        JTextField campoMolduras = new JTextField("3");
        JButton botaoSimular = new JButton("Simular");

        String exemplo1 = "7,0,1,2,0,3,0,4,2,3,0,3,2,1,2,0,1,7,0,1";
        String exemplo2 = "1,2,1,2,1,3,1,2,4,1,2,1,5,1,2,1,2,1,3,1";
        String exemplo3 = "0,1,2,3,4,5,6,7,0,1,8,9,2,3,10,11,4,5,12,13";
        JButton botaoExemplo1 = new JButton("Exemplo 1");
        JButton botaoExemplo2 = new JButton("Exemplo 2");
        JButton botaoExemplo3 = new JButton("Exemplo 3");

        formulario.add(new JLabel("Cadeia de paginas (separadas por virgula):"));
        formulario.add(campoPaginas);
        formulario.add(new JLabel("Numero de molduras (frames):"));
        formulario.add(campoMolduras);
        formulario.add(new JLabel(""));
        formulario.add(botaoSimular);

        JPanel exemplos = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        exemplos.add(new JLabel("Testes rapidos:"));
        exemplos.add(botaoExemplo1);
        exemplos.add(botaoExemplo2);
        exemplos.add(botaoExemplo3);

        entrada.add(formulario, BorderLayout.NORTH);
        entrada.add(exemplos, BorderLayout.SOUTH);

        // Tabela de resultados
        DefaultTableModel modelo = new DefaultTableModel(
                new Object[]{"Algoritmo", "Faltas de Pagina"}, 0);
        JTable tabela = new JTable(modelo);

        // Painel de grafico simples
        GraficoBarras grafico = new GraficoBarras();

        JTabbedPane abas = new JTabbedPane();
        abas.addTab("Resultados", new JScrollPane(tabela));
        abas.addTab("Grafico", grafico);

        frame.add(entrada, BorderLayout.NORTH);
        frame.add(abas, BorderLayout.CENTER);

        Runnable simular = () -> {
            try {
                int[] paginas = parsePaginas(campoPaginas.getText());
                int molduras = Integer.parseInt(campoMolduras.getText().trim());
                if (molduras <= 0) throw new NumberFormatException();

                int f1 = fifo(paginas, molduras);
                int f2 = lru(paginas, molduras);
                int f3 = clock(paginas, molduras);
                int f4 = otimo(paginas, molduras);

                modelo.setRowCount(0);
                modelo.addRow(new Object[]{"FIFO", f1});
                modelo.addRow(new Object[]{"LRU", f2});
                modelo.addRow(new Object[]{"Relogio", f3});
                modelo.addRow(new Object[]{"Otimo", f4});

                grafico.setDados(new String[]{"FIFO", "LRU", "Relogio", "Otimo"},
                                 new int[]{f1, f2, f3, f4});
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame,
                        "Entrada invalida. Use numeros inteiros separados por virgula e molduras > 0.",
                        "Erro", JOptionPane.ERROR_MESSAGE);
            }
        };

        botaoSimular.addActionListener(e -> simular.run());

        botaoExemplo1.addActionListener(e -> {
            campoPaginas.setText(exemplo1);
            campoMolduras.setText("3");
            simular.run();
        });

        botaoExemplo2.addActionListener(e -> {
            campoPaginas.setText(exemplo2);
            campoMolduras.setText("3");
            simular.run();
        });

        botaoExemplo3.addActionListener(e -> {
            campoPaginas.setText(exemplo3);
            campoMolduras.setText("3");
            simular.run();
        });

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static int[] parsePaginas(String texto) {
        String[] partes = texto.trim().split("[,\\s]+");
        int[] r = new int[partes.length];
        for (int i = 0; i < partes.length; i++) r[i] = Integer.parseInt(partes[i]);
        return r;
    }

    // Grafico de barras simples
    static class GraficoBarras extends JPanel {
        private String[] rotulos = new String[0];
        private int[] valores = new int[0];

        public void setDados(String[] rotulos, int[] valores) {
            this.rotulos = rotulos;
            this.valores = valores;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (valores.length == 0) {
                g.drawString("Execute uma simulacao para ver o grafico.", 20, 30);
                return;
            }
            int largura = getWidth();
            int altura = getHeight();
            int margem = 40;
            int max = 1;
            for (int v : valores) if (v > max) max = v;

            int larguraBarra = (largura - 2 * margem) / valores.length;

            for (int i = 0; i < valores.length; i++) {
                int alturaBarra = (int) ((altura - 2 * margem) * ((double) valores[i] / max));
                int x = margem + i * larguraBarra + 10;
                int y = altura - margem - alturaBarra;
                g.setColor(new Color(70, 130, 180));
                g.fillRect(x, y, larguraBarra - 20, alturaBarra);
                g.setColor(Color.BLACK);
                g.drawRect(x, y, larguraBarra - 20, alturaBarra);
                g.drawString(rotulos[i], x + 5, altura - margem + 15);
                g.drawString(String.valueOf(valores[i]), x + 5, y - 5);
            }
            g.drawString("Faltas de pagina por algoritmo", margem, 20);
        }
    }
}
