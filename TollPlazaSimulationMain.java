import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class TollPlazaSimulationMain extends JPanel implements ActionListener { 
 private javax.swing.Timer timer = new javax.swing.Timer(30, this); 
 private VehicleManager vehicleManager; 
 private JPanel simulationPanel; 
 private JPanel receiptPanel; 
 private JButton[] laneButtons = new JButton[5]; 
 public TollPlazaSimulationMain() { 
  setLayout(new BorderLayout()); 
  vehicleManager = new VehicleManager(); 
  simulationPanel = new JPanel() { 
   protected void paintComponent(Graphics g) { 
    super.paintComponent(g); 
    g.setColor(new Color(60, 60, 60)); 
    g.fillRect(0, 0, getWidth(), getHeight()); 
    for (int i = 0; i <= 5; i++) { 
     g.setColor(Color.WHITE); 
     g.fillRect(100 + i*185, 0, 5, getHeight()); 
    } 
    for (int lane = 0; lane < 5; lane++) { 
     int centerX = 100 + lane*185 + 92; 
     for (int y = 0; y < getHeight(); y += 40) { 
      g.setColor(Color.WHITE); 
      g.fillRect(centerX, y, 4, 20); 
     } 
    } 
    g.setColor(new Color(100, 144, 255)); 
    g.fillRoundRect(0, 250, getWidth(), 100, 20, 20); 
    g.setColor(Color.WHITE); 
    g.setFont(new Font("Arial", Font.BOLD, 48)); 
    g.drawString("TOLL PLAZA", getWidth()/2 - 160, 315); 
    for (int i = 0; i < 5; i++) { 
    g.setColor(vehicleManager.isGateOpen(i) ? Color.GREEN : Color.RED); 
    g.fillRect(95 + i*185 + 100, vehicleManager.getBarrierY(), 10, 10); 
    } 
    vehicleManager.drawVehicles(g); 
   } 
  }; 
  simulationPanel.setPreferredSize(new Dimension(700, 700)); 
  receiptPanel = new JPanel() { 
   protected void paintComponent(Graphics g) { 
    super.paintComponent(g); 
    g.setColor(Color.BLACK); 
    g.setFont(new Font("Times New Roman", Font.BOLD, 25)); 
    g.drawString("Toll Receipts:", 10, 20); 
    g.setFont(new Font("Times New Roman", Font.BOLD, 18)); 
    int y = 45; 
    for (String receipt : vehicleManager.getReceipts()) { 
     for (String line : receipt.split("<br>")) { 
      g.drawString(line.replaceAll("<[^>]*>", ""), 10, y); 
      y += 20; 
     } 
     y += 9; 
    } 
   } 
  }; 
  receiptPanel.setPreferredSize(new Dimension(200, 700)); 
  JPanel buttonPanel = new JPanel(new FlowLayout()); 
  for (int i = 0; i < 5; i++) { 
   final int lane = i; 
   JButton btn = new JButton("Open Lane " + (i+1)); 
   btn.addActionListener(e -> { 
    vehicleManager.toggleGate(lane); 
    btn.setText(vehicleManager.isGateOpen(lane) ? "Close Lane " 
+(lane+1):"Open Lane " + (lane+1)); 
   }); 
   buttonPanel.add(btn); 
   laneButtons[i] = btn; 
  } 
  add(simulationPanel, BorderLayout.CENTER); 
  add(receiptPanel, BorderLayout.EAST); 
  add(buttonPanel, BorderLayout.SOUTH); 
  timer.start(); 
  new javax.swing.Timer(1500, e -> vehicleManager.addRandomVehicle()).start(); 
} 
public void actionPerformed(ActionEvent e) { 
vehicleManager.updateVehicles(); 
simulationPanel.repaint(); 
receiptPanel.repaint(); 
} 
public Statistics getStats() { 
return vehicleManager.getStats(); 
} 
} 