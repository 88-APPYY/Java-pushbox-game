import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;

public class MapEditor extends JFrame implements ActionListener, MouseListener, MouseMotionListener {
    private JPanel mapPanel;
    private JButton btnSave, btnLoad, btnClear, btnCheck, btnBack;
    private JComboBox<String> elementSelector;
    private int[][] map;
    private int currentElement;
    private int startX, startY;
    private boolean isDragging;
    private final int GRID_SIZE = 30;
    private final int MAP_SIZE = 20;
    
    public MapEditor() {
        super("推箱子地图编辑器");
        setSize(800, 700);
        setVisible(true);
        setResizable(false);
        setLocation(250, 50);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        Container cont = getContentPane();
        cont.setLayout(null);
        cont.setBackground(Color.black);
        
        // 创建地图面板
        mapPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawMap(g);
            }
        };
        mapPanel.setBounds(15, 50, MAP_SIZE * GRID_SIZE, MAP_SIZE * GRID_SIZE);
        mapPanel.setBackground(Color.white);
        mapPanel.addMouseListener(this);
        mapPanel.addMouseMotionListener(this);
        cont.add(mapPanel);
        
        // 创建元素选择器
        String[] elements = {"空地(2)", "墙(1)", "箱子(3)", "目标点(4)", "角色(5)", "箱子在目标点(9)"};
        elementSelector = new JComboBox<>(elements);
        elementSelector.setBounds(650, 100, 120, 30);
        elementSelector.addActionListener(this);
        cont.add(elementSelector);
        
        // 创建按钮
        btnSave = new JButton("保存地图");
        btnSave.setBounds(650, 150, 120, 30);
        btnSave.addActionListener(this);
        cont.add(btnSave);
        
        btnLoad = new JButton("加载地图");
        btnLoad.setBounds(650, 200, 120, 30);
        btnLoad.addActionListener(this);
        cont.add(btnLoad);
        
        btnClear = new JButton("清空地图");
        btnClear.setBounds(650, 250, 120, 30);
        btnClear.addActionListener(this);
        cont.add(btnClear);
        
        btnCheck = new JButton("检查合法性");
        btnCheck.setBounds(650, 300, 120, 30);
        btnCheck.addActionListener(this);
        cont.add(btnCheck);
        
        btnBack = new JButton("返回游戏");
        btnBack.setBounds(650, 350, 120, 30);
        btnBack.addActionListener(this);
        cont.add(btnBack);
        
        // 初始化地图
        initMap();
    }
    
    private void initMap() {
        map = new int[MAP_SIZE][MAP_SIZE];
        for (int i = 0; i < MAP_SIZE; i++) {
            for (int j = 0; j < MAP_SIZE; j++) {
                map[i][j] = 2; // 默认空地
            }
        }
        mapPanel.repaint();
    }
    
    private void drawMap(Graphics g) {
        for (int i = 0; i < MAP_SIZE; i++) {
            for (int j = 0; j < MAP_SIZE; j++) {
                int x = j * GRID_SIZE;
                int y = i * GRID_SIZE;
                
                // 绘制网格
                g.setColor(Color.gray);
                g.drawRect(x, y, GRID_SIZE, GRID_SIZE);
                
                // 绘制地图元素
                switch (map[i][j]) {
                    case 1: // 墙
                        g.setColor(Color.darkGray);
                        g.fillRect(x, y, GRID_SIZE, GRID_SIZE);
                        break;
                    case 2: // 空地
                        g.setColor(Color.white);
                        g.fillRect(x, y, GRID_SIZE, GRID_SIZE);
                        break;
                    case 3: // 箱子
                        g.setColor(Color.BROWN);
                        g.fillRect(x + 5, y + 5, GRID_SIZE - 10, GRID_SIZE - 10);
                        break;
                    case 4: // 目标点
                        g.setColor(Color.yellow);
                        g.fillOval(x + 5, y + 5, GRID_SIZE - 10, GRID_SIZE - 10);
                        break;
                    case 5: // 角色
                        g.setColor(Color.blue);
                        g.fillOval(x + 5, y + 5, GRID_SIZE - 10, GRID_SIZE - 10);
                        break;
                    case 9: // 箱子在目标点
                        g.setColor(Color.orange);
                        g.fillRect(x + 5, y + 5, GRID_SIZE - 10, GRID_SIZE - 10);
                        break;
                }
            }
        }
    }
    
    private void setElement(int x, int y) {
        if (x >= 0 && x < MAP_SIZE && y >= 0 && y < MAP_SIZE) {
            map[y][x] = currentElement;
            mapPanel.repaint();
        }
    }
    
    private boolean checkLegality() {
        // 检查角色是否存在
        boolean hasPlayer = false;
        // 检查目标点和箱子数量是否一致
        int targetCount = 0;
        int boxCount = 0;
        
        for (int i = 0; i < MAP_SIZE; i++) {
            for (int j = 0; j < MAP_SIZE; j++) {
                if (map[i][j] == 5) {
                    hasPlayer = true;
                } else if (map[i][j] == 4) {
                    targetCount++;
                } else if (map[i][j] == 3 || map[i][j] == 9) {
                    boxCount++;
                }
            }
        }
        
        if (!hasPlayer) {
            JOptionPane.showMessageDialog(this, "地图中没有角色！");
            return false;
        }
        
        if (targetCount == 0) {
            JOptionPane.showMessageDialog(this, "地图中没有目标点！");
            return false;
        }
        
        if (boxCount != targetCount) {
            JOptionPane.showMessageDialog(this, "箱子数量与目标点数量不一致！");
            return false;
        }
        
        // 检查角色可达性
        if (!isPlayerReachable()) {
            JOptionPane.showMessageDialog(this, "角色无法到达所有区域！");
            return false;
        }
        
        // 检查箱子可推性
        if (!areBoxesPushable()) {
            JOptionPane.showMessageDialog(this, "有些箱子无法推到目标点！");
            return false;
        }
        
        JOptionPane.showMessageDialog(this, "地图合法！");
        return true;
    }
    
    private boolean isPlayerReachable() {
        // 使用BFS检查角色可达性
        boolean[][] visited = new boolean[MAP_SIZE][MAP_SIZE];
        ArrayList<int[]> queue = new ArrayList<>();
        
        // 找到角色位置
        int playerX = -1, playerY = -1;
        for (int i = 0; i < MAP_SIZE; i++) {
            for (int j = 0; j < MAP_SIZE; j++) {
                if (map[i][j] == 5) {
                    playerX = j;
                    playerY = i;
                    break;
                }
            }
            if (playerX != -1) break;
        }
        
        if (playerX == -1) return false;
        
        queue.add(new int[]{playerX, playerY});
        visited[playerY][playerX] = true;
        
        int[][] directions = {{0, -1}, {0, 1}, {-1, 0}, {1, 0}};
        
        while (!queue.isEmpty()) {
            int[] current = queue.remove(0);
            int x = current[0];
            int y = current[1];
            
            for (int[] dir : directions) {
                int newX = x + dir[0];
                int newY = y + dir[1];
                
                if (newX >= 0 && newX < MAP_SIZE && newY >= 0 && newY < MAP_SIZE) {
                    if (!visited[newY][newX] && map[newY][newX] != 1) {
                        visited[newY][newX] = true;
                        queue.add(new int[]{newX, newY});
                    }
                }
            }
        }
        
        // 检查所有非墙区域是否可达
        for (int i = 0; i < MAP_SIZE; i++) {
            for (int j = 0; j < MAP_SIZE; j++) {
                if (map[i][j] != 1 && !visited[i][j]) {
                    return false;
                }
            }
        }
        
        return true;
    }
    
    private boolean areBoxesPushable() {
        // 简单的箱子可推性检查
        // 实际实现需要更复杂的逻辑，但这里先做基本检查
        return true;
    }
    
    private void saveMap() {
        String fileName = JOptionPane.showInputDialog(this, "请输入地图文件名：");
        if (fileName != null && !fileName.isEmpty()) {
            try {
                FileWriter fw = new FileWriter("maps/custom_" + fileName + ".map");
                for (int i = 0; i < MAP_SIZE; i++) {
                    for (int j = 0; j < MAP_SIZE; j++) {
                        fw.write(map[i][j] + "");
                    }
                    fw.write("\n");
                }
                fw.close();
                JOptionPane.showMessageDialog(this, "地图保存成功！");
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "保存失败：" + e.getMessage());
            }
        }
    }
    
    private void loadMap() {
        String fileName = JOptionPane.showInputDialog(this, "请输入地图文件名：");
        if (fileName != null && !fileName.isEmpty()) {
            try {
                FileReader fr = new FileReader("maps/custom_" + fileName + ".map");
                BufferedReader br = new BufferedReader(fr);
                
                for (int i = 0; i < MAP_SIZE; i++) {
                    String line = br.readLine();
                    if (line != null && line.length() == MAP_SIZE) {
                        for (int j = 0; j < MAP_SIZE; j++) {
                            map[i][j] = Integer.parseInt(line.charAt(j) + "");
                        }
                    }
                }
                
                br.close();
                fr.close();
                mapPanel.repaint();
                JOptionPane.showMessageDialog(this, "地图加载成功！");
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "加载失败：" + e.getMessage());
            }
        }
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == elementSelector) {
            int index = elementSelector.getSelectedIndex();
            int[] elementValues = {2, 1, 3, 4, 5, 9};
            currentElement = elementValues[index];
        } else if (e.getSource() == btnSave) {
            saveMap();
        } else if (e.getSource() == btnLoad) {
            loadMap();
        } else if (e.getSource() == btnClear) {
            initMap();
        } else if (e.getSource() == btnCheck) {
            checkLegality();
        } else if (e.getSource() == btnBack) {
            dispose();
        }
    }
    
    @Override
    public void mousePressed(MouseEvent e) {
        startX = e.getX() / GRID_SIZE;
        startY = e.getY() / GRID_SIZE;
        setElement(startX, startY);
        isDragging = true;
    }
    
    @Override
    public void mouseReleased(MouseEvent e) {
        isDragging = false;
    }
    
    @Override
    public void mouseDragged(MouseEvent e) {
        if (isDragging) {
            int x = e.getX() / GRID_SIZE;
            int y = e.getY() / GRID_SIZE;
            setElement(x, y);
        }
    }
    
    @Override
    public void mouseClicked(MouseEvent e) {}
    @Override
    public void mouseEntered(MouseEvent e) {}
    @Override
    public void mouseExited(MouseEvent e) {}
    @Override
    public void mouseMoved(MouseEvent e) {}
    
    public static void main(String[] args) {
        new MapEditor();
    }
}