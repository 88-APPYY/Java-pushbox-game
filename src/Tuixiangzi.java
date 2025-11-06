import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.awt.BasicStroke;
import java.io.*;
import javax.sound.midi.*;
import java.util.Stack;
import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
public class Tuixiangzi
{
	public static void main(String[] args)
	{
		new mainFrame();
	}
}

class mainFrame extends JFrame implements ActionListener,ItemListener
{
	JLabel lb;
	JLabel lb2;
	JButton btnrenew,btnlast,btnnext,btnchoose,btnfirst,btnover,btnmuc,btnback;
	mainpanel panel;
	Sound sound;
	JComboBox jc=new JComboBox();
	MenuItem renew=new MenuItem("    ���¿�ʼ");
	MenuItem back=new MenuItem("    ��һ��");
	MenuItem last=new MenuItem("    ��һ��");
	MenuItem next=new MenuItem("    ��һ��");
	MenuItem choose=new MenuItem("    ѡ��");
	MenuItem exit=new MenuItem("    �˳�");
	MenuItem qin=new MenuItem("    ��������");
	MenuItem po=new MenuItem("    ������");
	MenuItem guang=new MenuItem("    ��������");
	MenuItem nor=new MenuItem("    Ĭ��");
	MenuItem eye=new MenuItem("    eyes on me");
	MenuItem about=new MenuItem("    ����������...");
	mainFrame()
	{
		super("������v2.0");
		setSize(720,720);
		setVisible(true);
		setResizable(false);
		setLocation(300,20);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		Container cont=getContentPane();
		cont.setLayout(null);
		cont.setBackground(Color.black);
		Menu choice=new Menu("    ѡ��");
		choice.add(renew);
		choice.add(last);
		choice.add(next);
		choice.add(choose);
		choice.add(back);
		choice.addSeparator();
		choice.add(exit);
		renew.addActionListener(this);
		last.addActionListener(this);
		next.addActionListener(this);
		choose.addActionListener(this);
		exit.addActionListener(this);
		back.addActionListener(this);
		Menu setmuc=new Menu("    ��������");
		setmuc.add(nor);
		setmuc.add(qin);
		setmuc.add(po);
		setmuc.add(guang);
		setmuc.add(eye);
		nor.addActionListener(this);
		qin.addActionListener(this);
		po.addActionListener(this);
		guang.addActionListener(this);
		eye.addActionListener(this);
		Menu help=new Menu("    ����");
		help.add(about);
		about.addActionListener(this);
		MenuBar bar=new MenuBar();
		bar.add(choice);bar.add(setmuc);bar.add(help);
		setMenuBar(bar);                                        

		nor.setEnabled(false);
		lb=new JLabel("��̫�ǹű������ӣ�",SwingConstants.CENTER);
		lb2=new JLabel("��������",SwingConstants.CENTER);
		add(lb);add(lb2);
		lb.setBounds(100,20,400,20);
		lb.setForeground(Color.white);
		lb2.setBounds(625,500,55,20);
		lb2.setForeground(Color.white);
		btnrenew=new JButton("����");
		btnback=new JButton("��һ��");
		btnlast=new JButton("��һ��");
		btnnext=new JButton("��һ��");
		btnchoose=new JButton("ѡ��");
		btnfirst=new JButton("�ڣ���");
		btnover=new JButton("���չ�");
		btnmuc=new JButton("���ֹ�");
		add(btnrenew);
		add(btnlast);
		add(btnnext);
		add(btnchoose);
		add(btnfirst);
		add(btnover);
		add(btnmuc);
		add(btnback);
		btnrenew.setBounds(625,100,80,30);
		btnrenew.addActionListener(this);
		btnback.setBounds(625,150,80,30);
		btnback.addActionListener(this);
		btnfirst.setBounds(625,200,80,30);
		btnfirst.addActionListener(this);
		btnlast.setBounds(625,250,80,30);
		btnlast.addActionListener(this);
		btnnext.setBounds(625,300,80,30);
		btnnext.addActionListener(this);
		btnover.setBounds(625,350,80,30);
		btnover.addActionListener(this);
		btnchoose.setBounds(625,400,80,30);
		btnchoose.addActionListener(this);
		btnmuc.setBounds(625,450,80,30);
        btnmuc.addActionListener(this);
        
        // 添加地图编辑器按钮
        JButton btnEditor = new JButton("地图编辑器");
        btnEditor.setBounds(625, 500, 80, 30);
        btnEditor.addActionListener(this);
        add(btnEditor);
        
        // 添加自定义地图按钮
        JButton btnCustom = new JButton("自定义地图");
        btnCustom.setBounds(625, 550, 80, 30);
        btnCustom.addActionListener(this);
        add(btnCustom);
        
        jc.setBounds(625,600,80,20);
		jc.addItem("Ĭ��");
		jc.addItem("��������");
		jc.addItem("������");
		jc.addItem("��������");
		jc.addItem("eyes on me");
		jc.addItemListener(this);
		cont.add(jc);
		sound=new Sound();
		sound.loadSound();
		panel=new mainpanel();
		add(panel);
		panel.Tuixiangzi(panel.level);
		panel.requestFocus();
		validate();
	}
	
	public void actionPerformed(ActionEvent e)
	{
		if(e.getSource()==btnrenew||e.getSource()==renew)
		{
			panel.Tuixiangzi(panel.level);
			panel.requestFocus();
			panel.remove();
		}
		else if(e.getSource()==btnlast||e.getSource()==last)
		{
			panel.level--;
			if(panel.level<1)
			{panel.level++;
			JOptionPane.showMessageDialog(this,"�����ǵ�һ��");
			panel.requestFocus();}
			else 
			{
				panel.Tuixiangzi(panel.level);
				panel.requestFocus();
			}
			panel.remove();
		}
		else if(e.getSource()==btnnext||e.getSource()==next)
		{
			panel.level++;
			if(panel.level>panel.maxlevel())
			{panel.level--;
			JOptionPane.showMessageDialog(this,"�����������һ��");
			panel.requestFocus();}
			else 
			{
				panel.Tuixiangzi(panel.level);
				panel.requestFocus();
			}
			panel.remove();
		}
		else if(e.getSource()==exit)System.exit(0);
		else if(e.getSource()==about)
		{
			JOptionPane.showMessageDialog(this, "JAVA��������Ϸ��(version 3.0)");
		}
		else if(e.getSource()==btnchoose||e.getSource()==choose)
		{
			String lel=JOptionPane.showInputDialog(this,"��������Ҫת���Ĺؿ��ţ�(1~50)");
			panel.level=Integer.parseInt(lel);
			panel.remove();
			if(panel.level>panel.maxlevel()||panel.level<1)
			{JOptionPane.showMessageDialog(this, "û����һ�أ�����");panel.requestFocus();}
			else
				{
				panel.Tuixiangzi(panel.level);
				panel.requestFocus();
				}
		}
		
		else if(e.getSource()==btnfirst)
		{
			panel.level=1;
			panel.Tuixiangzi(panel.level);
			panel.requestFocus();
			panel.remove();
		}
		else if(e.getSource()==btnover)
		{
			panel.level=panel.maxlevel();
			panel.Tuixiangzi(panel.level);
			panel.requestFocus();
			panel.remove();
		}
		else if(e.getSource()==btnmuc)
		{
			if(sound.isplay())
			{
				sound.mystop();
				btnmuc.setLabel("���ֿ�");
			}
			else 
			{
				sound.loadSound();
				btnmuc.setLabel("���ֹ�");
			}
			panel.requestFocus();
		}
		else if(e.getSource()==btnback||e.getSource()==back)
		{
			if(panel.isMystackEmpty())JOptionPane.showMessageDialog(this, "����δ�ƶ�������");
			else
			{
				switch(panel.back())
				{
					case 10:panel.backup(10);break;
					case 11:panel.backup(11);break;
					case 20:panel.backdown(20);break;
					case 21:panel.backdown(21);break;
					case 30:panel.backleft(30);break;
					case 31:panel.backleft(31);break;
					case 40:panel.backright(40);break;
					case 41:panel.backright(41);break;
				}
			}
			panel.requestFocus();
		}
		else if(e.getSource() instanceof JButton && ((JButton)e.getSource()).getText().equals("地图编辑器"))
		{
			new MapEditor();
		}
		else if(e.getSource() instanceof JButton && ((JButton)e.getSource()).getText().equals("自定义地图"))
		{
			String fileName = JOptionPane.showInputDialog(this, "请输入自定义地图文件名：");
			if(fileName != null && !fileName.isEmpty())
			{
				panel.loadCustomMap("custom_" + fileName);
				panel.requestFocus();
			}
		}
		else if(e.getSource()==nor)
		{
			jc.setSelectedIndex(0);
		}
		
		else if(e.getSource()==qin)
		{
			jc.setSelectedIndex(1);
		}
		else if(e.getSource()==guang)
		{
			
			jc.setSelectedIndex(3);
			
		}
		else if(e.getSource()==eye)
		{
			jc.setSelectedIndex(4);
		}
		else if(e.getSource()==po)
		{
			jc.setSelectedIndex(2);
		}
	}
	public void itemStateChanged(ItemEvent ie)
	{
		int no=jc.getSelectedIndex();
		switch(no)
		{
			case 0:sound.setMusic("nor.mid");
					 if(sound.isplay())
					 sound.mystop();
					 sound.loadSound();
					 btnmuc.setLabel("���ֹ�");
					 nor.setEnabled(false);
					 qin.setEnabled(true);
					 guang.setEnabled(true);
					 eye.setEnabled(true);
					 po.setEnabled(true);panel.requestFocus();break;
			case 1:sound.setMusic("qin.mid");
					 if(sound.isplay())
					 sound.mystop();
					 sound.loadSound();
					 btnmuc.setLabel("���ֹ�");
					 nor.setEnabled(true);
					 qin.setEnabled(false);
					 guang.setEnabled(true);
					 eye.setEnabled(true);
					 po.setEnabled(true);panel.requestFocus();break;
			case 2:sound.setMusic("popo.mid");
					if(sound.isplay())
					sound.mystop();
					sound.loadSound();
					btnmuc.setLabel("���ֹ�");
					nor.setEnabled(true);
					qin.setEnabled(true);
					guang.setEnabled(true);
					eye.setEnabled(true);
					po.setEnabled(false);panel.requestFocus();break;
			case 3:sound.setMusic("guang.mid");
					if(sound.isplay())
					sound.mystop();
					sound.loadSound();
					btnmuc.setLabel("���ֹ�");
					nor.setEnabled(true);
					qin.setEnabled(true);
					guang.setEnabled(false);
					eye.setEnabled(true);
					po.setEnabled(true);panel.requestFocus();break;
			case 4:sound.setMusic("eyes on me.mid");
					if(sound.isplay())
					sound.mystop();
					sound.loadSound();
					btnmuc.setLabel("���ֹ�");
					nor.setEnabled(true);
					qin.setEnabled(true);
					guang.setEnabled(true);
					eye.setEnabled(false);
					po.setEnabled(true);panel.requestFocus();break;
		}
	}
}

class mainpanel extends JPanel implements KeyListener, MouseListener
{
	int max=50;
	int[][] map,maptmp;
	int manX,manY,boxnum;
	Image[] myImage;
	Readmap Levelmap;
	Readmap Levelmaptmp;
	int len=30;
	public int level=1;
	Stack mystack=new Stack();
	
	// 路径规划相关
	private Timer autoPathTimer;
	private boolean showPath;
	private ArrayList<int[]> path;
	private final int TIMEOUT = 5000; // 5秒超时
	
	mainpanel()
	{	
		setBounds(15,50,600,600);
		setBackground(Color.white);
		addKeyListener(this);
		addMouseListener(this);
		myImage=new Image[10];
		for(int i=0; i<10; i++)
		{
		    myImage[i] = Toolkit.getDefaultToolkit().getImage("pic\\"+i+".gif");
		}
		
		// 初始化自动路径提示定时器
		autoPathTimer = new Timer(TIMEOUT, new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				calculateAndShowPath();
			}
		});
		autoPathTimer.setRepeats(false);
		
		setVisible(true);
	}

	void Tuixiangzi(int i)
	{
		Levelmap=new Readmap(i);
		Levelmaptmp=new Readmap(i);
		map=Levelmap.getmap();
		manX=Levelmap.getmanX();
		manY=Levelmap.getmanY();
		maptmp=Levelmaptmp.getmap();
		repaint();
	}
	
	// 加载自定义地图
	void loadCustomMap(String fileName)
	{
		Levelmap=new Readmap(fileName);
		Levelmaptmp=new Readmap(fileName);
		map=Levelmap.getmap();
		manX=Levelmap.getmanX();
		manY=Levelmap.getmanY();
		maptmp=Levelmaptmp.getmap();
		repaint();
	}
	int maxlevel(){return max;}

	public void paint(Graphics g)
	{
		for(int i=0; i<20; i++)
			for(int j=0; j<20; j++)
		    {
			    g.drawImage(myImage[map[j][i]],i*len,j*len,this);
			}	
		g.setColor(new Color(0,0,0));
		g.setFont(new Font("����_2312",Font.BOLD,30));
		g.drawString("��",240,40);
		g.drawString(String.valueOf(level),310,40);
		g.drawString("��",360,40);
		
		// 绘制路径
		if (showPath && path != null && path.size() > 1) {
			Graphics2D g2d = (Graphics2D) g;
			g2d.setColor(new Color(255, 0, 0, 150));
			g2d.setStroke(new BasicStroke(3, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
			
			for (int i = 0; i < path.size() - 1; i++) {
				int[] current = path.get(i);
				int[] next = path.get(i + 1);
				
				int x1 = current[0] * len + len / 2;
				int y1 = current[1] * len + len / 2;
				int x2 = next[0] * len + len / 2;
				int y2 = next[1] * len + len / 2;
				
				g2d.drawLine(x1, y1, x2, y2);
			}
			
			// 重置路径显示
			showPath = false;
		}
	}

	public void keyPressed(KeyEvent e)
	{
		if(e.getKeyCode()==KeyEvent.VK_UP){moveup();}
		if(e.getKeyCode()==KeyEvent.VK_DOWN){movedown();}
		if(e.getKeyCode()==KeyEvent.VK_LEFT){moveleft();}
		if(e.getKeyCode()==KeyEvent.VK_RIGHT){moveright();}
		if(iswin())
		{
			if(level==max){JOptionPane.showMessageDialog(this, "��ϲ��ͨ�����һ�أ�����");}
			else
			{
				String msg="��ϲ��ͨ����"+level+"��!!!\n�Ƿ�Ҫ������һ�أ�";
				int type=JOptionPane.YES_NO_OPTION;
				String title="��ϲ���أ�";
				int choice=0;
				choice=JOptionPane.showConfirmDialog(null,msg,title,type);
				if(choice==1)System.exit(0);
				else if(choice==0)
				{
					level++;
					Tuixiangzi(level);
				}
			}
			mystack.removeAllElements();
		}
	}
	public void keyTyped(KeyEvent e){}
	public void keyReleased(KeyEvent e){}

	boolean isMystackEmpty(){return mystack.isEmpty();}
	
	int  back(){return (Integer)mystack.pop();}

	void remove(){mystack.removeAllElements();}
	
	void backup(int t)
	{
		int n=t;
		if(n==10)
		{
			if(maptmp[manY][manX]==4||maptmp[manY][manX]==9)
			{
				map[manY][manX]=4;
			}
			else map[manY][manX]=2;
		}
		else if(n==11)
		{
			if(maptmp[manY][manX]==4||maptmp[manY][manX]==9)
			{
				map[manY][manX]=9;
			}
			else map[manY][manX]=3;
			if(maptmp[manY-1][manX]==4||maptmp[manY-1][manX]==9)
			{
				map[manY-1][manX]=4;
			}
			else map[manY-1][manX]=2;
		}
		map[manY+1][manX]=8;
		repaint();manY++;
	}

	void backdown(int t)
	{
		int n=t;
		if(n==20)
		{
			if(maptmp[manY][manX]==4||maptmp[manY][manX]==9)
			{
				map[manY][manX]=4;
			}
			else map[manY][manX]=2;
		}
		else if(n==21)
		{
			if(maptmp[manY][manX]==4||maptmp[manY][manX]==9)
			{
				map[manY][manX]=9;
			}
			else map[manY][manX]=3;
			if(maptmp[manY+1][manX]==4||maptmp[manY+1][manX]==9)
			{
				map[manY+1][manX]=4;
			}
			else map[manY+1][manX]=2;
		}
		map[manY-1][manX]=5;
		repaint();manY--;
	}

	void backleft(int t)
	{
		int n=t;
		if(n==30)
		{
			if(maptmp[manY][manX]==4||maptmp[manY][manX]==9)
			{
				map[manY][manX]=4;
			}
			else map[manY][manX]=2;
		}
		else if(n==31)
		{
			if(maptmp[manY][manX]==4||maptmp[manY][manX]==9)
			{
				map[manY][manX]=9;
			}
			else map[manY][manX]=3;
			if(maptmp[manY][manX-1]==4||maptmp[manY][manX-1]==9)
			{
				map[manY][manX-1]=4;
			}
			else map[manY][manX-1]=2;
		}
		map[manY][manX+1]=6;
		repaint();manX++;
	}

	void backright(int t)
	{
		int n=t;
		if(n==40)
		{
			if(maptmp[manY][manX]==4||maptmp[manY][manX]==9)
			{
				map[manY][manX]=4;
			}
			else map[manY][manX]=2;
		}
		else if(n==41)
		{
			if(maptmp[manY][manX]==4||maptmp[manY][manX]==9)
			{
				map[manY][manX]=9;
			}
			else map[manY][manX]=3;
			if(maptmp[manY][manX+1]==4||maptmp[manY][manX+1]==9)
			{
				map[manY][manX+1]=4;
			}
			else map[manY][manX+1]=2;
		}
		map[manY][manX-1]=7;
		repaint();manX--;
	}

	// 路径规划：A*算法
	private ArrayList<int[]> findPath(int startX, int startY, int endX, int endY) {
		// 方向数组：上、下、左、右
		int[][] directions = {{0, -1}, {0, 1}, {-1, 0}, {1, 0}};
		
		// 优先队列：f值小的节点优先
		PriorityQueue<Node> openList = new PriorityQueue<>(Comparator.comparingInt(n -> n.f));
		Map<String, Node> openMap = new HashMap<>();
		Map<String, Node> closedMap = new HashMap<>();
		
		// 创建起点节点
		Node startNode = new Node(startX, startY, 0, heuristic(startX, startY, endX, endY), null);
		openList.add(startNode);
		openMap.put(startX + "," + startY, startNode);
		
		while (!openList.isEmpty()) {
			Node current = openList.poll();
			openMap.remove(current.x + "," + current.y);
			closedMap.put(current.x + "," + current.y, current);
			
			// 到达终点
			if (current.x == endX && current.y == endY) {
				return reconstructPath(current);
			}
			
			// 探索四个方向
			for (int[] dir : directions) {
				int newX = current.x + dir[0];
				int newY = current.y + dir[1];
				
				// 检查边界和障碍物
				if (newX < 0 || newX >= 20 || newY < 0 || newY >= 20) continue;
				if (map[newY][newX] == 1) continue; // 墙
				if (map[newY][newX] == 3 || map[newY][newX] == 9) continue; // 箱子
				
				String key = newX + "," + newY;
				if (closedMap.containsKey(key)) continue;
				
				int g = current.g + 1;
				int h = heuristic(newX, newY, endX, endY);
				int f = g + h;
				
				Node neighbor = openMap.get(key);
				if (neighbor == null) {
					neighbor = new Node(newX, newY, g, h, current);
					openList.add(neighbor);
					openMap.put(key, neighbor);
				} else if (g < neighbor.g) {
					// 更新更优的路径
					neighbor.g = g;
					neighbor.f = f;
					neighbor.parent = current;
					openList.remove(neighbor);
					openList.add(neighbor);
				}
			}
		}
		
		return null; // 没有找到路径
	}
	
	// 启发函数：曼哈顿距离
	private int heuristic(int x1, int y1, int x2, int y2) {
		return Math.abs(x1 - x2) + Math.abs(y1 - y2);
	}
	
	// 重构路径
	private ArrayList<int[]> reconstructPath(Node node) {
		ArrayList<int[]> path = new ArrayList<>();
		while (node != null) {
			path.add(0, new int[]{node.x, node.y});
			node = node.parent;
		}
		return path;
	}
	
	// 计算并显示最优路径
	private void calculateAndShowPath() {
		// 简单实现：找到最近的箱子并显示路径
		// 实际应实现更智能的路径规划
		int targetX = -1, targetY = -1;
		int minDistance = Integer.MAX_VALUE;
		
		// 找到最近的箱子
		for (int i = 0; i < 20; i++) {
			for (int j = 0; j < 20; j++) {
				if (map[i][j] == 3 || map[i][j] == 9) {
					int distance = heuristic(manX, manY, j, i);
					if (distance < minDistance) {
						minDistance = distance;
						targetX = j;
						targetY = i;
					}
				}
			}
		}
		
		if (targetX != -1 && targetY != -1) {
			path = findPath(manX, manY, targetX, targetY);
			if (path != null && path.size() > 1) {
				showPath = true;
				repaint();
			}
		}
	}
	
	// 自动移动角色
	private void autoMove(ArrayList<int[]> path) {
		if (path == null || path.size() <= 1) return;
		
		// 创建定时器来逐步移动角色
		Timer moveTimer = new Timer(200, new ActionListener() {
			int index = 1;
			
			@Override
			public void actionPerformed(ActionEvent e) {
				if (index >= path.size()) {
					((Timer) e.getSource()).stop();
					return;
				}
				
				int[] nextPos = path.get(index);
				int dx = nextPos[0] - manX;
				int dy = nextPos[1] - manY;
				
				// 模拟按键移动
				if (dx == 1) moveright();
				else if (dx == -1) moveleft();
				else if (dy == 1) movedown();
				else if (dy == -1) moveup();
				
				index++;
				
				// 检查是否胜利
				if (iswin()) {
					((Timer) e.getSource()).stop();
				}
			}
		});
		moveTimer.start();
	}
	
	// 节点类用于A*算法
	private class Node {
		int x, y;
		int g, h, f;
		Node parent;
		
		Node(int x, int y, int g, int h, Node parent) {
			this.x = x;
			this.y = y;
			this.g = g;
			this.h = h;
			this.f = g + h;
			this.parent = parent;
		}
	}
	
	// 修改paint方法以绘制路径
	@Override
	public void paint(Graphics g) {
		for(int i=0; i<20; i++)
			for(int j=0; j<20; j++)
		    {
				g.drawImage(myImage[map[j][i]],i*len,j*len,this);
			}	
		g.setColor(new Color(0,0,0));
		g.setFont(new Font("����_2312",Font.BOLD,30));
		g.drawString("��",240,40);
		g.drawString(String.valueOf(level),310,40);
		g.drawString("��",360,40);
		
		// 绘制路径
		if (showPath && path != null && path.size() > 1) {
			Graphics2D g2d = (Graphics2D) g;
			g2d.setColor(new Color(255, 0, 0, 150));
			g2d.setStroke(new BasicStroke(3, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
			
			for (int i = 0; i < path.size() - 1; i++) {
				int[] current = path.get(i);
				int[] next = path.get(i + 1);
				
				int x1 = current[0] * len + len / 2;
				int y1 = current[1] * len + len / 2;
				int x2 = next[0] * len + len / 2;
				int y2 = next[1] * len + len / 2;
				
				g2d.drawLine(x1, y1, x2, y2);
			}
			
			// 重置路径显示
			showPath = false;
		}
	}
	
	// 鼠标点击事件：自动寻路到点击位置
	@Override
	public void mouseClicked(MouseEvent e) {
		int x = e.getX() / len;
		int y = e.getY() / len;
		
		// 检查点击位置是否可达
		ArrayList<int[]> path = findPath(manX, manY, x, y);
		if (path != null && path.size() > 1) {
			autoMove(path);
		}
	}
	
	// 重置定时器
	private void resetTimer() {
		autoPathTimer.restart();
	}
	
	// 重写移动方法以重置定时器
	void moveup() {
		resetTimer();
		// 原始的moveup代码
		if(map[manY-1][manX]==2||map[manY-1][manX]==4)
		{
			if(maptmp[manY][manX]==4||maptmp[manY][manX]==9)
				map[manY][manX]=4;
			else map[manY][manX]=2;
			map[manY-1][manX]=8;
			repaint();manY--;mystack.push(10);
		}
		else if(map[manY-1][manX]==3)
		{
			if(map[manY-2][manX]==4)
			{
				if(maptmp[manY][manX]==4||maptmp[manY][manX]==9)
					map[manY][manX]=4;
				else map[manY][manX]=2;
				map[manY-1][manX]=8;
				map[manY-2][manX]=9;
				repaint();manY--;mystack.push(11);
			}
			else if(map[manY-2][manX]==2)
			{
				if(maptmp[manY][manX]==4||maptmp[manY][manX]==9)
					map[manY][manX]=4;
				else map[manY][manX]=2;
				map[manY-1][manX]=8;
				map[manY-2][manX]=3;
				repaint();manY--;mystack.push(11);
			}
			else {map[manY][manX]=8;repaint();}
		}
		else if(map[manY-1][manX]==9)
		{
			if(map[manY-2][manX]==4)
			{
				if(maptmp[manY][manX]==4||maptmp[manY][manX]==9)
					map[manY][manX]=4;
				else map[manY][manX]=2;
				map[manY-1][manX]=8;
				map[manY-2][manX]=9;
				repaint();manY--;mystack.push(11);
			}
			else if(map[manY-2][manX]==2)
			{
				if(maptmp[manY][manX]==4||maptmp[manY][manX]==9)
					map[manY][manX]=4;
				else map[manY][manX]=2;
				map[manY-1][manX]=8;
				map[manY-2][manX]=3;
				repaint();manY--;mystack.push(11);
			}
			else {map[manY][manX]=8;repaint();}
		}
		if(map[manY-1][manX]==1)
		{
			map[manY][manX]=8;repaint();
		}
	}
	
	void movedown() {
		resetTimer();
		// 原始的movedown代码
		if(map[manY+1][manX]==2||map[manY+1][manX]==4)
		{
			if(maptmp[manY][manX]==4||maptmp[manY][manX]==9)
				map[manY][manX]=4;
			else map[manY][manX]=2;
			map[manY+1][manX]=5;
			repaint();manY++;mystack.push(20);
		}
		else if(map[manY+1][manX]==3)
		{
			if(map[manY+2][manX]==4)
			{
				if(maptmp[manY][manX]==4||maptmp[manY][manX]==9)
					map[manY][manX]=4;
				else map[manY][manX]=2;
				map[manY+1][manX]=5;
				map[manY+2][manX]=9;
				repaint();manY++;mystack.push(21);
			}
			else if(map[manY+2][manX]==2)
			{
				if(maptmp[manY][manX]==4||maptmp[manY][manX]==9)
					map[manY][manX]=4;
				else map[manY][manX]=2;
				map[manY+1][manX]=5;
				map[manY+2][manX]=3;
				repaint();manY++;mystack.push(21);
			}
			else {map[manY][manX]=5;repaint();}
		}
		else if(map[manY+1][manX]==9)
		{
			if(map[manY+2][manX]==4)
			{
				if(maptmp[manY][manX]==4||maptmp[manY][manX]==9)
					map[manY][manX]=4;
				else map[manY][manX]=2;
				map[manY+1][manX]=5;
				map[manY+2][manX]=9;
				repaint();manY++;mystack.push(21);
			}
			else if(map[manY+2][manX]==2)
			{
				if(maptmp[manY][manX]==4||maptmp[manY][manX]==9)
					map[manY][manX]=4;
				else map[manY][manX]=2;
				map[manY+1][manX]=5;
				map[manY+2][manX]=3;
				repaint();manY++;mystack.push(21);
			}
			else {map[manY][manX]=5;repaint();}
		}
		else if(map[manY+1][manX]==1)
		{
			map[manY][manX]=5;repaint();
		}
	}
	
	void moveleft() {
		resetTimer();
		// 原始的moveleft代码
		if(map[manY][manX-1]==2||map[manY][manX-1]==4)
		{
			if(maptmp[manY][manX]==4||maptmp[manY][manX]==9)
				map[manY][manX]=4;
			else map[manY][manX]=2;
			map[manY][manX-1]=6;			
			repaint();manX--;mystack.push(30);
		}
		else if(map[manY][manX-1]==3)
		{
			if(map[manY][manX-2]==4)
			{
				if(maptmp[manY][manX]==4||maptmp[manY][manX]==9)
					map[manY][manX]=4;
				else map[manY][manX]=2;
				map[manY][manX-1]=6;
				map[manY][manX-2]=9;
				repaint();manX--;mystack.push(31);
			}
			else if(map[manY][manX-2]==2)
			{
				if(maptmp[manY][manX]==4||maptmp[manY][manX]==9)
					map[manY][manX]=4;
				else map[manY][manX]=2;
				map[manY][manX-1]=6;
				map[manY][manX-2]=3;
				repaint();manX--;mystack.push(31);
			}
			else {map[manY][manX]=6;repaint();}
		}
		else if(map[manY][manX-1]==9)
		{
			if(map[manY][manX-2]==4)
			{
				if(maptmp[manY][manX]==4||maptmp[manY][manX]==9)
					map[manY][manX]=4;
				else map[manY][manX]=2;
				map[manY][manX-1]=6;
				map[manY][manX-2]=9;
				repaint();manX--;mystack.push(31);
			}
			else if(map[manY][manX-2]==2)
			{
				if(maptmp[manY][manX]==4||maptmp[manY][manX]==9)
					map[manY][manX]=4;
				else map[manY][manX]=2;
				map[manY][manX-1]=6;
				map[manY][manX-2]=3;
				repaint();manX--;mystack.push(31);
			}
			else {map[manY][manX]=6;repaint();}
		}
		else if(map[manY][manX-1]==1)
		{
			map[manY][manX]=6;repaint();
		}
	}
	
	void moveright() {
		resetTimer();
		// 原始的moveright代码
		if(map[manY][manX+1]==2||map[manY][manX+1]==4)
		{			
			if(maptmp[manY][manX]==4||maptmp[manY][manX]==9)
				map[manY][manX]=4;
			else map[manY][manX]=2;
			map[manY][manX+1]=7;			
			repaint();manX++;mystack.push(40);
		}
		else if(map[manY][manX+1]==3)
		{
			if(map[manY][manX+2]==4)
			{
				if(maptmp[manY][manX]==4)
					map[manY][manX]=4;
				else map[manY][manX]=2;
				map[manY][manX+1]=7;
				map[manY][manX+2]=9;
				repaint();manX++;mystack.push(41);
			}
			else if(map[manY][manX+2]==2)
			{
				if(maptmp[manY][manX]==4)
					map[manY][manX]=4;
				else map[manY][manX]=2;
				map[manY][manX+1]=7;
				map[manY][manX+2]=3;
				repaint();manX++;mystack.push(41);
			}
			else {map[manY][manX]=7;repaint();}
		}
		else if(map[manY][manX+1]==9)
		{
			if(map[manY][manX+2]==4)
			{
				if(maptmp[manY][manX]==4||maptmp[manY][manX]==9)
					map[manY][manX]=4;
				else map[manY][manX]=2;
				map[manY][manX+1]=7;
				map[manY][manX+2]=9;
				repaint();manX++;mystack.push(41);
			}
			else if(map[manY][manX+2]==2)
			{
				if(maptmp[manY][manX]==4||maptmp[manY][manX]==9)
					map[manY][manX]=4;
				else map[manY][manX]=2;
				map[manY][manX+1]=7;
				map[manY][manX+2]=3;
				repaint();manX++;mystack.push(41);
			}
			else {map[manY][manX]=7;repaint();}
		}
		else if(map[manY][manX+1]==1)
		{
			map[manY][manX]=7;repaint();
		}
	}
	
	// 鼠标事件接口方法
	@Override
	public void mousePressed(MouseEvent e) {}
	@Override
	public void mouseReleased(MouseEvent e) {}
	@Override
	public void mouseEntered(MouseEvent e) {}
	@Override
	public void mouseExited(MouseEvent e) {}
	
	boolean iswin()
	{
		boolean num=false;
		out:for(int i=0; i<20; i++)
			for(int j=0; j<20; j++)
		{
			if(maptmp[i][j]==4||maptmp[i][j]==9)
				if(map[i][j]==9)num=true;
			    else {num=false;break out;}
		}
		return num;
	}
}

class Sound
{
	String path=new String("musics\\");
	String  file=new String("nor.mid");
	Sequence seq;
    Sequencer midi;
	boolean sign;
	void loadSound()
	{
		try {
            seq=MidiSystem.getSequence(new File(path+file));
            midi=MidiSystem.getSequencer();
            midi.open();
            midi.setSequence(seq);
			midi.start();
			midi.setLoopCount(Sequencer.LOOP_CONTINUOUSLY);
        }
        catch (Exception ex) {ex.printStackTrace();}
		sign=true;
	}
	void mystop(){midi.stop();midi.close();sign=false;}
	boolean isplay(){return sign;}
	void setMusic(String e){file=e;}
}

class Readmap
{
	private int level,mx,my;
	private int[][] mymap=new int[20][20];
	FileReader r;
	BufferedReader br;
	String bb="";
	int[] x;int c=0;
	
	// 加载内置地图
	Readmap(int k)
	{
		level=k;
		String s;
		try
		{
			File f=new File("maps\\"+level+".map");
			r=new FileReader(f);
			br=new BufferedReader(r);
		}
		catch (IOException e)
		{
			System.out.println(e);
		}
		loadMap();
	}
	
	// 加载自定义地图
	Readmap(String fileName)
	{
		String s;
		try
		{
			File f=new File("maps\\"+fileName+".map");
			r=new FileReader(f);
			br=new BufferedReader(r);
		}
		catch (IOException e)
		{
			System.out.println(e);
		}
		loadMap();
	}
	
	private void loadMap()
	{
		String s;
		try
		{
			while ((s=br.readLine())!=null)
			{
				bb=bb+s;
				
			}
		}
		catch (IOException g)
		{
			System.out.println(g);
		}
		byte[] d=bb.getBytes();
		int len=bb.length();
		int[] x=new int[len];
		for(int i=0;i<bb.length();i++)x[i]=d[i]-48;
		for(int i=0;i<20;i++)
		{
			for(int j=0;j<20;j++)
		    {
				mymap[i][j]=x[c];
		        if(mymap[i][j]==5)
		        {
				mx=j;my=i;
		        }
		        c++;
		    }
	    }
	}
	
	int[][] getmap(){return mymap;}
	int getmanX(){return mx;}
	int getmanY(){return my;}
}